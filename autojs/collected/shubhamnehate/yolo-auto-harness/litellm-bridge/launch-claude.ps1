# Points Claude Code at the local LiteLLM bridge and launches it against
# Yolo-Auto's qwen3.8-27b model. Run start-bridge.ps1 in another terminal
# first — this script reads the local proxy key it saved, it does not
# generate or prompt for one itself.

$ErrorActionPreference = "Stop"

$configFile = Join-Path $HOME ".yolo-auto\config.json"

if (-not (Test-Path $configFile)) {
    Write-Host "No saved config found at $configFile."
    Write-Host "Run start-bridge.ps1 in another terminal first."
    exit 1
}

$config = Get-Content $configFile -Raw | ConvertFrom-Json
if (-not $config.litellmMasterKey) {
    Write-Host "No local proxy key saved yet. Run start-bridge.ps1 in another terminal first."
    exit 1
}

$env:ANTHROPIC_BASE_URL = "http://127.0.0.1:4000"
$env:ANTHROPIC_AUTH_TOKEN = $config.litellmMasterKey

# Claude Code treats an unrecognized model name (like ours) as a "current"
# Claude model and sends `thinking: {"type": "adaptive"}` accordingly. If
# LiteLLM/Qwen doesn't understand that field, Claude Code's own docs say the
# failure mode is a hard 400 naming the `thinking` field — this is the
# documented way to stop it being sent at all.
$env:CLAUDE_CODE_DISABLE_ADAPTIVE_THINKING = "1"

Write-Host "Launching Claude Code against Yolo-Auto (qwen3.8-27b) via the local bridge..."
Write-Host "If this errors with a 400 mentioning 'context_management', 'output_config', or a tool schema field, try:"
Write-Host '  $env:CLAUDE_CODE_DISABLE_EXPERIMENTAL_BETAS = "1"'
claude --model qwen3.8-27b @args
