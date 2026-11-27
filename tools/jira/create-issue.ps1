# Create a Jira Cloud bug using REST API. Keep token in environment variables, never in source.
# Required: JIRA_BASE_URL, JIRA_EMAIL, JIRA_API_TOKEN, JIRA_PROJECT_KEY
$ErrorActionPreference = 'Stop'
foreach ($v in @('JIRA_BASE_URL','JIRA_EMAIL','JIRA_API_TOKEN','JIRA_PROJECT_KEY')) { if (-not [Environment]::GetEnvironmentVariable($v)) { throw "Set environment variable $v first" } }
$title = Read-Host 'Bug summary'
$details = Read-Host 'Bug description'
$pair = "$env:JIRA_EMAIL`:$env:JIRA_API_TOKEN"
$bytes = [Text.Encoding]::UTF8.GetBytes($pair)
$auth = [Convert]::ToBase64String($bytes)
$body = @{ fields = @{ project = @{ key = $env:JIRA_PROJECT_KEY }; summary = $title; description = @{ type='doc'; version=1; content=@(@{ type='paragraph'; content=@(@{type='text';text=$details}) }) }; issuetype = @{ name='Bug' } } } | ConvertTo-Json -Depth 20
$result = Invoke-RestMethod -Method Post -Uri "$($env:JIRA_BASE_URL.TrimEnd('/'))/rest/api/3/issue" -Headers @{ Authorization="Basic $auth"; Accept='application/json' } -ContentType 'application/json' -Body $body
Write-Host "Created Jira issue: $($env:JIRA_BASE_URL.TrimEnd('/'))/browse/$($result.key)"
