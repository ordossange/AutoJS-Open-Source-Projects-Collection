# OCR（文本识别）说明

## 默认引擎：Umi-OCR

- 配置表「文本图像模型」= `0`（或留空）= Umi-OCR（默认）；
- 引擎启动时按需启动 Umi（仅当任务/块列表存在「文本识别」动作）；
- 启动方式：`CreateProcess(Umi-OCR.exe)`，工作目录 = Umi exe 目录，等待 `http://127.0.0.1:1224/api/ocr` 就绪（最多 20 秒）；
- 找不到/启动失败/服务未就绪 → 自动**回退 Win-OCR**（Windows 系统 OCR），日志写明原因。

## Umi 目录放置（不入 Git）

Umi-OCR 目录体积约 435 MB，**不入库**（Git LFS 也不推荐：克隆成本与配额不现实）。放置位置按引擎查找规则（exe 目录起、向上最多 3 层找 `Umi-OCR_Paddle\Umi-OCR.exe`）：

| 项目 | 推荐放置位置 | 命中层级 |
|---|---|---|
| engine | `AutoX/engine/Umi-OCR_Paddle/`（实体） | `engine/build/Release/AutoX.exe` 向上 2 层 = `engine/` |
| ui | `AutoX/ui/Umi-OCR_Paddle/`（手动放置或链接到 `../engine/Umi-OCR_Paddle`） | `ui/build/Release/AutoX.exe` 向上 2 层 = `ui/` |

- 唯一实体建议保存在 `engine/Umi-OCR_Paddle`；UI 侧**不建绝对 Junction**（原项目使用过 `D:\C++\Auto_imgui\Umi-OCR_Paddle` → `D:\C++\Auto\Umi-OCR_Paddle` 的绝对 junction，已不采用）。
- UI 侧可选做法（任选其一）：
  1. 在 `ui/` 下建指向 `../engine/Umi-OCR_Paddle` 的**相对链接**（符号链接可能需要开发者模式/管理员权限）；
  2. 把 Umi 目录复制/移动到 `ui/Umi-OCR_Paddle`（不用链接时）；
  3. 不放置：UI 的文本识别将回退 Win-OCR（功能可用但精度不同）。

## 完整版备份

- 完整版备份：`D:\C++\Auto\Umi-OCR_Paddle`（435.3 MB，与原项目一致）；
- 丢失/损坏时把它复制回 `engine/Umi-OCR_Paddle` 即可。

## 日志关键字（排查）

`<项目输出目录>\Log\AutoN_Log.TXT`：

- 正常启动：`文本识别: 自动启动 Umi-OCR（...）...` → `文本识别: Umi-OCR 服务已就绪`
- 命中：`文本识别: 找到 "..." 共 N 个，取第 1 个 @ X..Y.. 相似度 ...（Umi-OCR，命中 "..."）`
- 找不到：`文本识别: 未找到 Umi-OCR（需 Umi-OCR_Paddle 目录位于 exe 同级或上级），本次回退 Win-OCR`
- 启动失败：`文本识别: 启动 Umi-OCR 失败（...），本次回退 Win-OCR`
- 服务超时：`文本识别: Umi-OCR 启动后服务未就绪（20 秒），本次回退 Win-OCR`

## 验证方法

```powershell
# 1) 正常路径（engine 侧已放置 Umi）：运行含「文本识别」动作的表，日志出现“服务已就绪”且命中
# 2) 回退路径：把引擎复制到不含 Umi 的临时目录运行同一表，日志出现“未找到 Umi-OCR…回退 Win-OCR”
# 3) 注意：测试前确认 127.0.0.1:1224 由预期版本占用（其他目录的 Umi 进程也可能占用 1224）
```
