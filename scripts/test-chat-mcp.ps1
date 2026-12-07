$ErrorActionPreference='Stop'
$uri='http://localhost:8090/api/chat/chat'
$body=@{message='Liste mes bénéficiaires'}|ConvertTo-Json
Invoke-RestMethod -Uri $uri -Method POST -ContentType 'application/json' -Body $body | ConvertTo-Json -Depth 7
Write-Host 'Test MCP terminé. Attendre tool=list_beneficiaries et mode=mcp-demonstration ou ollama+mcp.'
