$ErrorActionPreference='Stop'
$root=(Resolve-Path (Join-Path $PSScriptRoot '..')).Path
Set-Location $root
$rib='007810000000000000000109'
$source='007810000000000000000206'
$base='http://localhost:8090/api'
function req($path,$method,$obj){
  if($null -eq $obj){return Invoke-RestMethod -Uri "$base/$path" -Method $method}
  return Invoke-RestMethod -Uri "$base/$path" -Method $method -ContentType 'application/json; charset=utf-8' -Body ($obj|ConvertTo-Json -Depth 6)
}
function refused($title,[scriptblock]$action){try{& $action | Out-Null; Write-Host "ERREUR: $title accepte" -ForegroundColor Red} catch {Write-Host "OK: $title refuse -> $($_.Exception.Message)" -ForegroundColor Green}}
Start-Transcript -Path (Join-Path $root 'rapport/preuves_tests_q3_q5.txt') -Force
try {
 Write-Host 'Q3: creer beneficiaire'; $b=req 'beneficiary-command/beneficiaries' 'POST' @{nom='Benali';prenom='Salma';rib=$rib;type='PHYSIQUE'};$b|Format-List
 Write-Host 'Q3: invalid RIB'; refused 'RIB invalide' {req 'beneficiary-command/beneficiaries' 'POST' @{nom='Test';prenom='Test';rib='123';type='PHYSIQUE'}}
 Start-Sleep -Seconds 3; req 'beneficiary-query/beneficiaries' 'GET' $null|ConvertTo-Json -Depth 5
 Write-Host 'Q4: invalid amount'; refused 'montant 100' {req 'transfer-command/transfers' 'POST' @{beneficiaryId=$b.id;sourceRib=$source;amount=100;description='Test';type='NORMAL'}}
 Write-Host 'Q4: insufficient balance'; refused 'solde insuffisant' {req 'transfer-command/transfers' 'POST' @{beneficiaryId=$b.id;sourceRib=$source;amount=30000;description='Test';type='NORMAL'}}
 Write-Host 'Q4: creation';$t=req 'transfer-command/transfers' 'POST' @{beneficiaryId=$b.id;sourceRib=$source;amount=750;description='Virement POC';type='INSTANTANE'};$t|Format-List
 Start-Sleep -Seconds 3;req 'transfer-query/transfers' 'GET' $null|ConvertTo-Json -Depth 5
 Write-Host 'Q4: status update';req "transfer-command/transfers/$($t.id)/status" 'PATCH' @{status='EXECUTED'}|Format-List
 Start-Sleep -Seconds 2;req "transfer-query/transfers/$($t.id)" 'GET' $null|ConvertTo-Json -Depth 5
 refused 'transition interdite' {req "transfer-command/transfers/$($t.id)/status" 'PATCH' @{status='CANCELED'}}
 Write-Host "BENEFICIARY_ID=$($b.id) TRANSFER_ID=$($t.id)" -ForegroundColor Cyan
} finally {Stop-Transcript}
