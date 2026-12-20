@echo off
echo ========================================
echo Iniciando servidor HTTP na porta 8000...
echo ========================================
echo.
echo Acesse: http://localhost:8000
echo.
echo Pressione Ctrl+C para parar o servidor
echo ========================================
echo.

powershell -ExecutionPolicy Bypass -Command "$listener = New-Object System.Net.HttpListener; $listener.Prefixes.Add('http://localhost:8000/'); $listener.Start(); Write-Host 'Servidor iniciado com sucesso!' -ForegroundColor Green; Write-Host ''; while ($listener.IsListening) { $context = $listener.GetContext(); $request = $context.Request; $response = $context.Response; $localPath = $request.Url.LocalPath; if ($localPath -eq '/' -or $localPath -eq '') { $localPath = '/index.html' }; $filePath = Join-Path (Get-Location) $localPath.TrimStart('/'); if (Test-Path $filePath) { $content = [System.IO.File]::ReadAllBytes($filePath); $response.ContentType = 'text/html; charset=utf-8'; $response.ContentLength64 = $content.Length; $response.StatusCode = 200; $response.OutputStream.Write($content, 0, $content.Length); Write-Host \"$(Get-Date -Format 'HH:mm:ss') - $localPath - 200 OK\" -ForegroundColor Green } else { $response.StatusCode = 404; $buffer = [System.Text.Encoding]::UTF8.GetBytes('404 Not Found'); $response.ContentLength64 = $buffer.Length; $response.OutputStream.Write($buffer, 0, $buffer.Length); Write-Host \"$(Get-Date -Format 'HH:mm:ss') - $localPath - 404\" -ForegroundColor Red }; $response.Close() }; $listener.Stop()"

