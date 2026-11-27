# Jira Cloud bug creation

Use a Jira Cloud API token with permissions to create issues in your own project. In PowerShell:

```powershell
$env:JIRA_BASE_URL = "https://your-domain.atlassian.net"
$env:JIRA_EMAIL = "your-account-email"
$env:JIRA_API_TOKEN = "your-api-token"
$env:JIRA_PROJECT_KEY = "QA"
.\tools\jira\create-issue.ps1
```

Keep token in environment variables only. The script asks for summary and description, then prints the created issue URL. Verify Jira project permissions and issue type availability first.
