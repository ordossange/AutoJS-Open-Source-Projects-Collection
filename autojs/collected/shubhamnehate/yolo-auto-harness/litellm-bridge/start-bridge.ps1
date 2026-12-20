# Starts the LiteLLM -> Yolo-Auto bridge. Prompts for your Yolo-Auto API key
# the first time only; after that it's remembered in ~/.yolo-auto/config.json
# (the same file the `yolo-auto` CLI uses, so setting it once via either tool
# covers both). The local LiteLLM proxy key is generated automatically if
# missing — it's a loopback-only credential, never sent to Yolo-Auto.

$ErrorActionPreference = "Stop"

$configDir = Join-Path $HOME ".yolo-auto"
$configFile = Join-Path $configDir "config.json"

function Get-SavedConfig {
    if (Test-Path $configFile) {
        try {
            return Get-Content $configFile -Raw | ConvertFrom-Json
        } catch {
            return [pscustomobject]@{}
        }
    }
    return [pscustomobject]@{}
}

function Save-Config($config) {
    if (-not (Test-Path $configDir)) {
        New-Item -ItemType Directory -Path $configDir -Force | Out-Null
    }
    $config | ConvertTo-Json | Set-Content -Path $configFile -Encoding utf8
}

function Set-ConfigValue($config, [string]$name, [string]$value) {
    if ($config.PSObject.Properties.Match($name).Count -gt 0) {
        $config.$name = $value
    } else {
        $config | Add-Member -NotePropertyName $name -NotePropertyValue $value -Force
    }
    return $config
}

$config = Get-SavedConfig

if ($env:YOLO_AUTO_API_KEY) {
    # already set for this session — leave it alone
} elseif ($config.apiKey) {
    $env:YOLO_AUTO_API_KEY = $config.apiKey
    Write-Host "Using saved Yolo-Auto API key from $configFile"
} else {
    $secure = Read-Host "Enter your Yolo-Auto API key (from https://yolo-auto.com)" -AsSecureString
    $bstr = [System.Runtime.InteropServices.Marshal]::SecureStringToBSTR($secure)
    $plain = [System.Runtime.InteropServices.Marshal]::PtrToStringAuto($bstr)
    [System.Runtime.InteropServices.Marshal]::ZeroFreeBSTR($bstr)

    if (-not $plain) {
        Write-Host "No key entered — exiting."
        exit 1
    }

    $env:YOLO_AUTO_API_KEY = $plain
    $config = Set-ConfigValue $config "apiKey" $plain
    Save-Config $config
    Write-Host "Saved to $configFile"
}

if ($env:LITELLM_MASTER_KEY) {
    # already set for this session — leave it alone
} elseif ($config.litellmMasterKey) {
    $env:LITELLM_MASTER_KEY = $config.litellmMasterKey
    Write-Host "Using saved local proxy key from $configFile"
} else {
    $bytes = New-Object byte[] 24
    [System.Security.Cryptography.RandomNumberGenerator]::Fill($bytes)
    $generated = "sk-local-" + (($bytes | ForEach-Object { $_.ToString("x2") }) -join "")

    $env:LITELLM_MASTER_KEY = $generated
    $config = Set-ConfigValue $config "litellmMasterKey" $generated
    Save-Config $config
    Write-Host "Generated a local proxy key and saved it to $configFile"
}

Write-Host ""
Write-Host "Starting LiteLLM bridge on http://127.0.0.1:4000 ..."
litellm --config (Join-Path $PSScriptRoot "litellm-yolo-auto.yaml") --host 127.0.0.1 --port 4000
