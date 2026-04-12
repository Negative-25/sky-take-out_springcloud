$nacosRunning = (Test-NetConnection 127.0.0.1 -Port 8848 -WarningAction SilentlyContinue).TcpTestSucceeded
if (-not $nacosRunning) {
    Start-Process -FilePath "C:\develop\nacos\bin\startup.cmd" -ArgumentList "-m standalone" -WorkingDirectory "C:\develop\nacos\bin"
    Start-Sleep -Seconds 8
}

$redisRunning = (Test-NetConnection 127.0.0.1 -Port 6379 -WarningAction SilentlyContinue).TcpTestSucceeded
if (-not $redisRunning) {
    Start-Process -FilePath "C:\develop\Redis\redis-server.exe" -ArgumentList "redis.conf" -WorkingDirectory "C:\develop\Redis"
    Start-Sleep -Seconds 3
}

Write-Host "Infra status:"
& (Join-Path $PSScriptRoot "check-env.ps1")
