# ROR_JS 日常備份腳本 (僅備份程式碼，不觸發版本發布與官網更新)

$TOKEN = "gh_REDACTED"
$REPO_URL = "https://$($TOKEN)@github.com/w8s3suimin/ROR_JS.git"
$TIMESTAMP = Get-Date -Format "yyyy-MM-dd HH:mm:ss"

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "      ROR_JS GitHub 日常進度備份        " -ForegroundColor Yellow
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

git add -A
git commit -m "WIP (日常備份): $TIMESTAMP"
git push $REPO_URL main

if ($LASTEXITCODE -eq 0) {
    Write-Host ""
    Write-Host "✅ 日常備份成功！您的進度已安全儲存至 GitHub。" -ForegroundColor Green
} else {
    Write-Host ""
    Write-Host "❌ 日常備份失敗，請檢查網路狀態或 Token 是否過期。" -ForegroundColor Red
}

Write-Host ""
Read-Host "按下 Enter 鍵退出..."
