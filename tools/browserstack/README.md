# BrowserStack setup

1. Create/use your BrowserStack account and copy the username/access key from account settings.
2. In PowerShell, set credentials for the current session only:

```powershell
$env:BROWSERSTACK_USERNAME = "your_username"
$env:BROWSERSTACK_ACCESS_KEY = "your_access_key"
mvn -Dtestng.suite=src/test/resources/testng-ui.xml test
```

3. Do not put real values in `.env.example`, Git, screenshots, or shared ZIPs. DriverFactory automatically uses BrowserStack when both environment variables are present; otherwise it uses local browser or `SELENIUM_REMOTE_URL`. Billing/account limits may apply.
