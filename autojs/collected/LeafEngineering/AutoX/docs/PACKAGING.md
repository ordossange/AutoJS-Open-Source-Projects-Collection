# 发布打包说明（v1.1）

> 版本：UI v1.1 / AutoXBridge 0.2.2（2026-12）。更新记录见 [`CHANGELOG.md`](CHANGELOG.md)。

## 发布包结构（v1.1）

```
AutoX\
├── AutoX.exe                         # UI 主程序（Release）
├── opencv_world4110.dll              # 3 个 OpenCV DLL 缺一不可
├── opencv_videoio_ffmpeg4110_64.dll
├── opencv_videoio_msmf4110_64.dll
├── SCRIPT.XLSX                       # 空白模板（配置表启动延迟 = 0）
├── VC_redist.x64.exe                 # 可选：VC++ 2015-2022 x64 运行库
├── Umi-OCR_Paddle\                   # 可选 OCR（默认不预装；约 431MB）
│   ├── Umi-OCR.exe
│   └── UmiOCR-data\...
├── 安装Umi-OCR_Paddle.exe             # 可选：Umi 自动下载安装器（内嵌 7zr，无需 7-Zip）
├── 使用说明.txt                      # 面向使用者：逐文件说明 / Umi 安装 / 首次使用 / FAQ
└── MCP\                              # 可选：MCP 桥接
    ├── AutoXBridge.exe
    ├── bridge.json                   # engine_path = engine\AutoX.exe（相对路径）
    ├── bridge.example.json
    ├── README.md                     # 14 工具 / 错误码 / 轮询 / 踩坑
    └── engine\                       # 引擎 + 3 个 OpenCV DLL（必须同目录）
        ├── AutoX.exe
        └── opencv_*.dll
```

## 打包来源

| 内容 | 来源 |
|---|---|
| UI 程序 + DLL | `ui/build/Release/`（`AutoX.exe` + 3 个 `opencv_*.dll`） |
| 引擎 | `engine/build/Release/AutoX.exe`；DLL 用 UI 输出目录的 3 个（放进 `MCP\engine\`） |
| MCP 桥接 | `bridge/build/Release/AutoXBridge.exe`；配置模板 `bridge/bridge.example.json`；文档 `bridge/README.md` |
| 空白模板 | `ui/SCRIPT.XLSX`（配置表启动延迟已预填 0） |
| Umi-OCR（可选） | 用 `安装Umi-OCR_Paddle.exe` 自动下载，或从已有安装复制 `Umi-OCR_Paddle\` |
| 使用说明 | 发布包内 `使用说明.txt`（**不要**含作者机器绝对路径） |

## 打包步骤（PowerShell，仓库根目录执行）

```powershell
$dst = 'C:\Users\<你>\Desktop\AutoX_发布版1.1\AutoX'
New-Item -ItemType Directory -Force $dst | Out-Null

# UI 程序 + DLL + 模板
Copy-Item 'ui\build\Release\AutoX.exe' $dst -Force
Copy-Item 'ui\build\Release\opencv_world4110.dll' $dst -Force
Copy-Item 'ui\build\Release\opencv_videoio_ffmpeg4110_64.dll' $dst -Force
Copy-Item 'ui\build\Release\opencv_videoio_msmf4110_64.dll' $dst -Force
Copy-Item 'ui\SCRIPT.XLSX' $dst -Force

# MCP
$mcp = Join-Path $dst 'MCP'
New-Item -ItemType Directory -Force $mcp | Out-Null
Copy-Item 'bridge\build\Release\AutoXBridge.exe' $mcp -Force
Copy-Item 'bridge\bridge.example.json' $mcp -Force
Copy-Item 'bridge\README.md' $mcp -Force
New-Item -ItemType Directory -Force "$mcp\engine" | Out-Null
Copy-Item 'engine\build\Release\AutoX.exe' "$mcp\engine" -Force
Copy-Item 'ui\build\Release\opencv_world4110.dll' "$mcp\engine" -Force
Copy-Item 'ui\build\Release\opencv_videoio_ffmpeg4110_64.dll' "$mcp\engine" -Force
Copy-Item 'ui\build\Release\opencv_videoio_msmf4110_64.dll' "$mcp\engine" -Force

# bridge.json（相对路径，勿写作者绝对路径）
@'
{
  "engine_path": "engine\\AutoX.exe",
  "state_dir": "",
  "allowed_dirs": [],
  "limits": { "action_timeout_ms": 30000, "run_timeout_ms": 1800000, "shot_max_side": 1280, "shot_quality": 75 },
  "workflows": []
}
'@ | Set-Content "$mcp\bridge.json" -Encoding UTF8

# 使用说明（可选 Umi 安装器）
Copy-Item '使用说明.txt' $dst -Force
# Copy-Item '安装Umi-OCR_Paddle.exe' $dst -Force

# 清理运行时产物（发布包必须干净）
Remove-Item "$dst\Log","$dst\Temp","$dst\MCP\runs","$dst\MCP\audit" -Recurse -Force -ErrorAction SilentlyContinue

# 打 zip
$zip = 'C:\Users\<你>\Desktop\AutoX_发布版1.1.zip'
if (Test-Path $zip) { Remove-Item $zip -Force }
Add-Type -AssemblyName System.IO.Compression.FileSystem
[System.IO.Compression.ZipFile]::CreateFromDirectory('C:\Users\<你>\Desktop\AutoX_发布版1.1', $zip,
    [System.IO.Compression.CompressionLevel]::Optimal, $false)
```

## 打包后验证清单

- [ ] UI 自测：`AutoX.exe --test-schema`、`AutoX.exe --test-excel`、`AutoX.exe --test-prefs` **分别执行**并检查退出码（一次调用只执行第一个命中的自检项）；`--test-schema` 出现 `[FAIL]` 时返回 1
- [ ] 引擎自检：`MCP\engine\AutoX.exe -check SCRIPT.XLSX` 返回 0，配置行「启动延迟秒 = 0」
- [ ] MCP `get_version`：`bridge=0.2.2`、`engine_exists=true`、`config_error=null`
- [ ] 发布包扫描：无 `C:\Users\<作者>`、`D:\C++\AutoX` 等绝对路径
- [ ] 无临时产物：`Log\`、`Temp\`、`MCP\runs\`、`MCP\audit\`
- [ ] `bridge.json` 为相对 `engine_path`，`workflows` 为空或示例
- [ ] 模板 `SCRIPT.XLSX` 配置表「启动延迟秒」= 0
- [ ] `MCP\engine\AutoX.exe` 与 3 个 OpenCV DLL 同目录
- [ ] Umi（若包含）完整：`Umi-OCR.exe` + `UmiOCR-data\`
- [ ] zip 大小合理（当前约 230 MB）

## 注意

- 发布包不要含作者机器路径、个人工作簿、`runs/audit/Log/Temp` 等运行产物。
- 首次运行会自动生成 `Log\`、`Temp\`、`MCP\runs\`、`MCP\audit\`。
- 版本号/更新说明：`SettingsWin.cpp` 的 `kAppVersion`、`bridge/src/main.cpp` 的 `kBridgeVersion`、[`CHANGELOG.md`](CHANGELOG.md)。
- 第三方许可：见 [`LICENSES.md`](LICENSES.md)。
