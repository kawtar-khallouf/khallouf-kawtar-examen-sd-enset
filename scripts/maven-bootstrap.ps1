$ErrorActionPreference = 'Stop'
$root = (Resolve-Path (Join-Path $PSScriptRoot '..')).Path
$mvnExe = Join-Path $root '.mvn-cache\apache-maven-3.9.11\bin\mvn.cmd'
if (!(Test-Path $mvnExe)) {
  Write-Host 'Premier lancement: telechargement Maven 3.9.11...' -ForegroundColor Cyan
  $folder = Join-Path $root '.mvn-cache'
  New-Item -ItemType Directory -Force $folder | Out-Null
  $archive = Join-Path $folder 'maven.zip'
  Invoke-WebRequest 'https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/3.9.11/apache-maven-3.9.11-bin.zip' -OutFile $archive
  Expand-Archive $archive $folder -Force
}
Push-Location $root
try { & $mvnExe @args; exit $LASTEXITCODE } finally { Pop-Location }
