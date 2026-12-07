param([switch]$SkipBuild)
$ErrorActionPreference='Stop'
$root=(Resolve-Path (Join-Path $PSScriptRoot '..')).Path
Set-Location $root
New-Item -ItemType Directory -Force (Join-Path $root 'data') | Out-Null
if(!$SkipBuild){ & .\mvnw.cmd -DskipTests install; if($LASTEXITCODE -ne 0){throw 'Build Maven en erreur'} }
Write-Host 'Demarrer Axon Server au besoin :' -ForegroundColor Cyan
Write-Host 'docker compose up -d axon-server'
$apps=@(
 'discovery-service','config-service','beneficiary-query-service','beneficiary-command-service',
 'transfer-query-service','transfer-command-service','mcp-tools-service','chat-bot-service','gateway-service'
)
foreach($name in $apps){
  $jar=Join-Path $root "$name\target\$name-1.0.0.jar"
  if(!(Test-Path $jar)){throw "JAR absent: $jar"}
  $script="Set-Location '$root'; Write-Host 'RUN $name'; java -jar '$jar'"
  Start-Process powershell -ArgumentList '-NoExit','-Command',$script -WorkingDirectory $root
  if($name -eq 'discovery-service'){Start-Sleep -Seconds 7}
  elseif($name -eq 'config-service'){Start-Sleep -Seconds 4}
  else {Start-Sleep -Seconds 2}
}
Write-Host 'Services lances dans des fenetres distinctes. Ne pas fermer.' -ForegroundColor Green
Write-Host 'Pour React : cd frontend; npm install; npm run dev'
