# 迁移说明（原目录 → 本仓库）

## 对照关系

| 原目录 | 仓库内位置 | 说明 |
|---|---|---|
| `D:\C++\Auto` | `engine/` | `src/`、`CMakeLists.txt`；`Umi-OCR_Paddle` 实体已复制到 `engine/Umi-OCR_Paddle`（不入 Git） |
| `D:\C++\Auto_imgui` | `ui/` | `src/`、`third_party/imgui`、`assets`、`AutoX.rc`、`CMakeLists.txt`；`Umi-OCR_Paddle` 原为指向 `D:\C++\Auto\Umi-OCR_Paddle` 的**绝对 Junction**，未复制进仓库（见 docs/OCR.md） |

## 未复制/未入库

- `build/`、`.vs/`、`out/`、`Log/`、`Temp/`、`Save/`、`*.bak`、临时 xlsx/锁文件；
- `Umi-OCR_Paddle`（435 MB 模型/运行时）：仅复制到 `engine/Umi-OCR_Paddle` 作为本地实体，**不入 Git**（`.gitignore` 忽略）。

## 原目录保留与回退

- 迁移验证通过前，**原目录 `D:\C++\Auto`、`D:\C++\Auto_imgui` 保留未删**；
- 回退：本仓库为新建 Git 历史（原目录原本不是 Git 仓库、无旧提交）。如需回到迁移前状态，直接使用原目录即可；本仓库可整体删除，不影响原项目。
- 确认迁移稳定后，可自行删除原目录；原目录中的 `build/`、`Log/`、`Temp/`、`Save/` 等无需保留。

## 已做的路径修正

1. UI `CMakeLists.txt`：`ENGINE_DIR` 由 `D:/C++/Auto/src` → `${CMAKE_CURRENT_SOURCE_DIR}/../engine/src`，并继续排除引擎 `main.cpp`；
2. 两项目 CMake 的 OpenCV 路径：保留本机默认值，同时支持 `OpenCV_DIR` 环境变量 / `-DOpenCV_DIR=...` 覆盖；
3. 启动表：仓库内 `engine/script.xlsx`、`ui/SCRIPT.XLSX`（空白模板），构建时若输出目录缺表则自动复制（不覆盖用户表）；
4. OCR 查找：引擎 `locateUmiExe()` 仍为 "exe 目录 + 向上 3 层找 `Umi-OCR_Paddle\Umi-OCR.exe`"（代码未改），因此：
   - engine 构建产物向上 2 层命中 `engine/Umi-OCR_Paddle`；
   - ui 构建产物需 `ui/Umi-OCR_Paddle`（手动放置/相对链接/复制），否则回退 Win-OCR。

## Git

- 本仓库为**新建 Git 历史**并做首次提交（原目录无旧 Git 提交可迁移）。
- 若需要"迁移旧提交"，可回退方案：原目录未删，可在确认后重新以原目录为基础建历史（本仓库可丢弃）。
