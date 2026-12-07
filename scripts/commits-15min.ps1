#requires -Version 5.1
<#
.SYNOPSIS
  Enregistre des commits Git reels toutes les 15 minutes, ou une seule fois avec -Once.
.DESCRIPTION
  N'invente pas d'historique : chaque commit correspond uniquement a des fichiers changes.
  Les captures, sources et documents connus sont pris en compte; secrets et artefacts build exclus.
.EXAMPLE
  powershell -ExecutionPolicy Bypass -File .\scripts\commits-15min.ps1 -Once -Push
.EXAMPLE
  powershell -ExecutionPolicy Bypass -File .\scripts\commits-15min.ps1 -Push
#>
param(
    [ValidateRange(1,1440)][int]$IntervalMinutes = 15,
    [switch]$Once,
    [switch]$Push
)

$ErrorActionPreference = 'Stop'
$root = (Resolve-Path (Join-Path $PSScriptRoot '..')).Path
Set-Location $root

if (-not (Get-Command git -ErrorAction SilentlyContinue)) {
    throw 'Git est introuvable. Installe Git for Windows ou active git dans PATH.'
}
$isRepo = & git rev-parse --is-inside-work-tree 2>$null
if ($LASTEXITCODE -ne 0 -or $isRepo -ne 'true') {
    throw 'Ce dossier n est pas un depot Git. Execute git init -b main d abord.'
}

$validPaths = @(
    'README.md', 'pom.xml', 'mvnw.cmd', 'mvnw', '.gitignore', '.dockerignore',
    '.github', 'docs', 'rapport', 'scripts', 'docker-compose.yml',
    'bank-contracts', 'beneficiary-command-service', 'beneficiary-query-service',
    'transfer-command-service', 'transfer-query-service',
    'mcp-tools-service', 'chat-bot-service', 'gateway-service',
    'discovery-service', 'config-service', 'frontend'
)
$paths = @($validPaths | Where-Object { Test-Path -LiteralPath $_ })

function Save-Checkpoint {
    Write-Host "`n===== Verification : $(Get-Date -Format 'yyyy-MM-dd HH:mm:ss') =====" -ForegroundColor Cyan

    # git add only curated paths. .gitignore must exclude target, node_modules, data, .env.
    & git add -A -- @paths
    if ($LASTEXITCODE -ne 0) { throw 'git add a echoue.' }

    $staged = @(& git diff --cached --name-only)
    if ($LASTEXITCODE -ne 0) { throw 'git diff a echoue.' }

    # Refuse les secrets, backups et outputs generes meme s ils etaient suivis avant.
    $blocked = @($staged | Where-Object {
        $_ -match '(^|/)(\.env(?:\..*)?|node_modules|target|\.mvn-cache|data)(/|$)' -or
        $_ -match '\.(bak|original|log|class|jar|zip|exe)$' -or
        $_ -match '(^|/)id_rsa(?:\.pub)?$'
    })
    if ($blocked.Count -gt 0) {
        foreach ($path in $blocked) {
            & git reset -q -- $path
        }
        Write-Warning ("Fichiers sensibles/generes non ajoutes : " + ($blocked -join ', '))
        $staged = @(& git diff --cached --name-only)
    }
    if ($staged.Count -eq 0) {
        Write-Host 'Aucun changement a committer, pas de commit vide.' -ForegroundColor Yellow
        return
    }

    Write-Host 'Fichiers du checkpoint :' -ForegroundColor Cyan
    $staged | ForEach-Object { Write-Host "  $_" }
    & git diff --cached --check
    if ($LASTEXITCODE -ne 0) { throw 'git diff --check detecte une erreur (espaces/conflits). Corrige avant commit.' }

    $msg = 'progress(examen): mise a jour reelle ' + (Get-Date -Format 'yyyy-MM-dd HH:mm')
    & git commit -m $msg
    if ($LASTEXITCODE -ne 0) { throw 'git commit echoue. Verifie git config user.name et user.email.' }
    Write-Host 'Commit cree avec les fichiers modifies.' -ForegroundColor Green

    if ($Push) {
        & git remote get-url origin *> $null
        if ($LASTEXITCODE -ne 0) {
            Write-Warning 'Pas de remote origin : commit cree localement, push non effectue.'
        } else {
            & git push origin HEAD:main
            if ($LASTEXITCODE -ne 0) {
                Write-Warning 'Commit local OK, mais push a echoue. Verifie reseau, droits, branche et URL du remote.'
            } else {
                Write-Host 'Push vers origin/main reussi.' -ForegroundColor Green
            }
        }
    }
}

Write-Host "Projet : $root" -ForegroundColor Cyan
Write-Host 'Intervalle : 15 minutes par defaut. Aucune date Git ne sera manipulee.'
if ($Once) {
    Save-Checkpoint
} else {
    Write-Host 'Suivi actif : Ctrl+C pour arreter. Un checkpoint est effectue immediatement puis toutes les 15 min.'
    while ($true) {
        try {
            Save-Checkpoint
        } catch {
            Write-Warning $_.Exception.Message
        }
        Write-Host "Prochain controle dans $IntervalMinutes minutes. Laisser cette fenetre ouverte."
        Start-Sleep -Seconds ($IntervalMinutes * 60)
    }
}