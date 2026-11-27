# OWASP ZAP baseline scan (pass only an app you own/are authorized to test)
param([Parameter(Mandatory=$true)][string]$TargetUrl)
$ErrorActionPreference = 'Stop'
docker run --rm -t -v "${PWD}:/zap/wrk/:rw" ghcr.io/zaproxy/zaproxy:stable zap-baseline.py -t $TargetUrl -r zap-report.html -J zap-report.json
Write-Host "ZAP reports saved in the current folder. Review alerts; baseline scan is not a penetration test."
