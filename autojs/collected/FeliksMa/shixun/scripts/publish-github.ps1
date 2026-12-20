param([string]$Owner = 'FeliksMa', [string]$Repo = 'shixun')
$ErrorActionPreference = 'Stop'
if (-not (Get-Command gh -ErrorAction SilentlyContinue)) { throw '请先安装官方 GitHub CLI，并运行 gh auth login。' }
$projectDirectory = (Resolve-Path (Join-Path $PSScriptRoot '..')).Path
Push-Location $projectDirectory
try {
    $actor = (& gh api user --jq '.login').Trim()
    if ($LASTEXITCODE -ne 0 -or $actor -ne $Owner) { throw 'GitHub 登录账号与目标 Owner 不匹配，未发布。' }
    if (& git status --porcelain) { throw '请先提交已检查的源码，再发布。' }
    $version = (Get-Content -LiteralPath 'VERSION' -Raw).Trim()
    if ($version -notmatch '^\d+\.\d+\.\d+$') { throw 'VERSION 格式不正确。' }
    & gh repo view "$Owner/$Repo" --json name *> $null
    if ($LASTEXITCODE -ne 0) {
        & gh repo create "$Owner/$Repo" --public --description '拾讯：可插拔消息采集、待办整理与定期通知实验框架' --source . --remote github --push
        if ($LASTEXITCODE -ne 0) { throw '创建或推送失败，未继续发布。' }
    } else {
        $remote = & git remote get-url github 2>$null
        if ($LASTEXITCODE -ne 0 -or $remote -ne "https://github.com/$Owner/$Repo.git") { throw '同名仓库已存在但未绑定本地 github remote，停止以避免改动无关仓库。' }
        & git push github main
        if ($LASTEXITCODE -ne 0) { throw '推送失败，未强制覆盖。' }
    }
    & git rev-parse --verify "refs/tags/v$version" *> $null
    if ($LASTEXITCODE -ne 0) { & git tag "v$version" }
    & git push github "v$version"
    if ($LASTEXITCODE -ne 0) { throw '标签推送失败。' }
    & gh release view "v$version" --repo "$Owner/$Repo" *> $null
    if ($LASTEXITCODE -ne 0) {
        & gh release create "v$version" --repo "$Owner/$Repo" --title "拾讯 v$version" --notes-file 'CHANGELOG.md' --prerelease
        if ($LASTEXITCODE -ne 0) { throw '版本发布失败。' }
    }
    Write-Output "https://github.com/$Owner/$Repo"
} finally { Pop-Location }
