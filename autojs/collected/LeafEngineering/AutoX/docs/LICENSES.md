# 第三方许可证说明

> 项目自身的许可证以仓库根 `LICENSE` 为准（GNU General Public License v3.0, Copyright (c) 2026 咕咕鸡）。
> 本文件只记录第三方组件许可，便于分发/再分发时保留原始声明。

## 第三方组件

| 组件 | 位置 | 许可证 |
|---|---|---|
| Dear ImGui | `ui/third_party/imgui/` | MIT（原文件：`ui/third_party/imgui/LICENSE.txt`） |
| Umi-OCR | `engine/Umi-OCR_Paddle/`（不入 Git，按 docs/OCR.md 放置） | MIT（其 `UmiOCR-data/main.py` 头部保留原始版权与许可声明；`UmiOCR-data/runtime/LICENSE.txt` 为 Python 许可） |
| OpenCV | 外部依赖（`OpenCV_DIR` 指向，通常 `D:/VisualStudio/tools/OpenCV`） | Apache-2.0 |
| PaddleOCR-json / Paddle Inference / PySide2 / Python 等 | Umi-OCR 目录内 | 各随附组件自带许可文件 |
| 7-Zip 7zr（内嵌于 Umi 安装器） | `tools/umi_paddle_setup` 编译产物内嵌 `7zr.exe`（不单独分发时仍属 LGPL） | LGPL-2.1+（https://www.7-zip.org/license.txt） |

## 说明

- 本文件不合并、不改写任何第三方许可；分发时请保留上述组件的原始许可文件与版权声明。
- 项目自身许可证见根 `LICENSE`（GPL-3.0）。
