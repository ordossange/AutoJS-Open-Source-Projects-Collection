$ErrorActionPreference = 'Stop'
try { [Console]::OutputEncoding = [Text.Encoding]::UTF8 } catch { }
try { [Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12 } catch { }
try { $Host.UI.RawUI.WindowTitle = '急救教育在线自测 - 一键助手' } catch { }

$BASE = 'https://jijiu.jshvc.edu.cn'
$script:KEY = 'B5B40C6EF9B9187D'
$script:HEADERS = @{
    'User-Agent'       = 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/122.0.0.0 Safari/537.36'
    'Referer'          = $BASE + '/Home/testOnline'
    'X-Requested-With' = 'XMLHttpRequest'
    'Accept'           = 'application/json, text/javascript, */*; q=0.01'
}

function New-Cipher([string]$plain) {
    $a = [System.Security.Cryptography.Aes]::Create()
    try {
        $a.Mode = [System.Security.Cryptography.CipherMode]::ECB
        $a.Padding = [System.Security.Cryptography.PaddingMode]::PKCS7
        $a.Key = [Text.Encoding]::UTF8.GetBytes($script:KEY)
        $enc = $a.CreateEncryptor()
        try {
            $bytes = [Text.Encoding]::UTF8.GetBytes($plain)
            try {
                return [Convert]::ToBase64String($enc.TransformFinalBlock($bytes, 0, $bytes.Length))
            } finally { [Array]::Clear($bytes, 0, $bytes.Length) }
        } finally { $enc.Dispose() }
    } finally { $a.Dispose() }
}

# 服务端错误字段名不统一，按常见候选依次取，避免提示为空
function Get-ApiReason($resp) {
    foreach ($n in 'msg', 'message', 'Message', 'error', 'othermsg') {
        $v = [string]$resp.$n
        if (-not [string]::IsNullOrWhiteSpace($v)) { return $v }
    }
    if ($null -eq $resp) { return '响应为空' }
    if ($resp -is [string]) { return '服务端返回了非 JSON 内容' }
    return ('code=' + [string]$resp.code)
}

function Invoke-Api([string]$path, [string]$method, $body, [string]$contentType) {
    $p = @{
        Uri        = $BASE + $path
        Method     = $method
        Headers    = $script:HEADERS
        WebSession = $script:SESSION
        TimeoutSec = 20
    }
    if ($null -ne $body) {
        $p['Body'] = $body
        $p['ContentType'] = $contentType
    }
    try {
        $resp = Invoke-RestMethod @p
    } catch [System.Net.WebException] {
        $ex = $_.Exception
        if ($null -ne $ex.Response) {
            $status = [int]$ex.Response.StatusCode
            $raw = ''
            try {
                $sr = New-Object IO.StreamReader($ex.Response.GetResponseStream())
                $raw = $sr.ReadToEnd()
                $sr.Close()
            } catch { }
            $reason = ''
            if (-not [string]::IsNullOrWhiteSpace($raw)) {
                try { $reason = Get-ApiReason ($raw | ConvertFrom-Json) } catch { }
            }
            if ([string]::IsNullOrWhiteSpace($reason) -or $reason -like 'code=*') {
                $reason = 'HTTP ' + $status
            }
            throw ('服务器返回错误：' + $reason)
        }
        throw '连不上服务器，请检查网络后重试'
    }

    if ($null -eq $resp) { throw '服务端返回为空' }
    if ($resp -is [string] -or $resp -is [System.Xml.XmlDocument]) {
        throw '服务端返回了非 JSON 内容，可能被网关拦截'
    }
    return $resp
}

function Invoke-Round([string]$user, [string]$pass) {
    $script:SESSION = New-Object Microsoft.PowerShell.Commands.WebRequestSession

    $form = 'UserName=' + [Uri]::EscapeDataString((New-Cipher $user)) + '&UserPwd=' + [Uri]::EscapeDataString((New-Cipher $pass))
    $login = Invoke-Api '/ApiTheory/UserCheckLogin' 'Post' $form 'application/x-www-form-urlencoded; charset=UTF-8'
    if ([string]$login.code -ne '200') { throw ('登录失败：' + (Get-ApiReason $login)) }

    $who = ''
    if ($login.data) {
        $sn = [string]$login.data.SchoolName
        $rn = [string]$login.data.RealName
        $who = ($sn + ' ' + $rn).Trim()
    }
    Write-Host ('  [OK] 登录成功  ' + $who) -ForegroundColor Green

    $paper = Invoke-Api '/ApiTheory/getTheoryPractice' 'Get' $null $null
    if ([string]$paper.code -ne '200') { throw ('取题失败：' + (Get-ApiReason $paper)) }
    if ($null -eq $paper.data) { throw '取题失败：服务端没有返回题目' }

    if ($paper.data -isnot [array]) { throw '取题失败：题目数据不是有效数组' }
    $qs = @($paper.data)
    if ($qs.Count -eq 0) { throw '取题失败：题目为空' }
    for ($k = 0; $k -lt $qs.Count; $k++) {
        if ($null -eq $qs[$k] -or $null -eq $qs[$k].Id) {
            throw ('取题失败：第 ' + ($k + 1) + ' 题结构异常，已中止未提交')
        }
    }

    $paperId = $paper.otherdata
    if ($paperId -is [array]) { $paperId = $paperId[0] }
    if ([string]::IsNullOrWhiteSpace([string]$paperId)) { throw '取题失败：没有拿到试卷编号' }
    Write-Host ('  [OK] 取到 ' + $qs.Count + ' 道题') -ForegroundColor Green

    $list = New-Object System.Collections.ArrayList
    $missing = 0
    for ($i = 0; $i -lt $qs.Count; $i++) {
        $q = $qs[$i]
        $ans = ''
        if ($q.TrueAnswer) { $ans = ([string]$q.TrueAnswer).ToUpper() -replace '[^A-E]', '' }
        if ([string]::IsNullOrEmpty($ans)) { $ans = 'A'; $missing++ }
        [void]$list.Add(@{ Id = $q.Id; index = $i + 1; Answer = $ans })
    }
    if ($missing -gt 0) {
        Write-Host ('  [注意] 有 ' + $missing + ' 道题没取到答案，这次可能不满分') -ForegroundColor Yellow
    }

    $payload = @{ Id = $paperId; submitPaper = $list } | ConvertTo-Json -Depth 5 -Compress
    $bytes = [Text.Encoding]::UTF8.GetBytes($payload)
    $done = Invoke-Api '/ApiTheory/TheoryPracticeSubmit' 'Post' $bytes 'application/json;charset=UTF-8'
    if ([string]$done.code -ne '1') { throw ('交卷失败：' + (Get-ApiReason $done)) }

    return $done.data
}

# 调试/批量入口：helper.ps1 用户名 密码
# 注意：密码会以明文出现在进程命令行里，普通用户请直接用交互模式，别用这个。
if ($args.Count -ge 2) {
    try {
        $res = Invoke-Round ([string]$args[0]) ([string]$args[1])
        if ([int]$res.Score -ge 100) {
            Write-Host ('  [完成] 得分 ' + $res.Score + ' 分   错题 ' + $res.ErrorCount + ' 道') -ForegroundColor Green
            exit 0
        }
        Write-Host ('  [未满分] 得分 ' + $res.Score + ' 分   错题 ' + $res.ErrorCount + ' 道，请再跑一次') -ForegroundColor Yellow
        exit 2
    } catch {
        Write-Host ('  [失败] ' + $_.Exception.Message) -ForegroundColor Red
        exit 1
    }
}

Write-Host ''
Write-Host '  ============================================' -ForegroundColor Cyan
Write-Host '        急救教育在线自测 · 一键助手' -ForegroundColor Cyan
Write-Host '  ============================================' -ForegroundColor Cyan
Write-Host '  直接输入平台账号密码，回车开始。' -ForegroundColor Gray
Write-Host '  用户名留空直接回车 = 退出。' -ForegroundColor Gray
Write-Host ''

if ([Console]::IsInputRedirected) {
    Write-Host '  [提示] 当前不是交互窗口，读不到键盘输入。' -ForegroundColor Yellow
    Write-Host '         请直接双击「启动.bat」运行。' -ForegroundColor Yellow
    exit 1
}

$count = 0
while ($true) {
    Write-Host ''
    $user = Read-Host '  用户名'
    if ([string]::IsNullOrWhiteSpace($user)) { break }

    $sec = Read-Host '  密码' -AsSecureString
    $pass = $null
    $bstr = [Runtime.InteropServices.Marshal]::SecureStringToBSTR($sec)
    try { $pass = [Runtime.InteropServices.Marshal]::PtrToStringBSTR($bstr) }
    finally {
        [Runtime.InteropServices.Marshal]::ZeroFreeBSTR($bstr)
        $sec.Dispose()
    }
    if ([string]::IsNullOrWhiteSpace($pass)) { Write-Host '  密码为空，跳过' -ForegroundColor Yellow; continue }

    Write-Host '  正在答题，请稍候...' -ForegroundColor Gray
    try {
        $res = Invoke-Round $user.Trim() $pass
        if ([int]$res.Score -ge 100) {
            Write-Host ('  [完成] 得分 ' + $res.Score + ' 分   错题 ' + $res.ErrorCount + ' 道') -ForegroundColor Green
            $count++
        } else {
            Write-Host ('  [未满分] 得分 ' + $res.Score + ' 分   错题 ' + $res.ErrorCount + ' 道，可以再输一次这个账号重跑') -ForegroundColor Yellow
        }
    } catch {
        Write-Host ('  [失败] ' + $_.Exception.Message) -ForegroundColor Red
    }
}

Write-Host ''
if ($count -gt 0) { Write-Host ('  本次一共完成 ' + $count + ' 个账号。') -ForegroundColor Green }
Write-Host '  按任意键关闭窗口...' -ForegroundColor Gray
