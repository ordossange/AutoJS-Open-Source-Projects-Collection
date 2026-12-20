# Vision 增强验证算法（algo_vision_verify）

> 定位：**视觉增强验证**——调用本地 ollama Vision 模型（默认 `minicpm-v4.5`）验证 UI XML 的判断结果，作为第二判断依据。增强逻辑，有统一开关，不影响现有逻辑。

## ① 标识

| 字段 | 值 |
|------|-----|
| 算法名 | algo_vision_verify |
| 所属领域 | 验证增强（Vision LLM）|
| 触发条件 | `VISION_ENHANCE=true` 时，在探索/执行的关键判断点（页面识别/探针验证/fun生效/自绘控件/异常/弹窗）验证 XML 判断 |

## ② 输入/输出契约

```
调用: [!algo_vision_verify {device_id} {scene} {xml_judgment} {judge_question} > {vision_result}]
```

| 输入 | 说明 |
|------|------|
| device_id | 设备 |
| scene | 验证场景: page_recognition / probe_verify / fun_effect / self_draw_control / exception / popup |
| xml_judgment | XML 侧的判断结果（如 "页面=amap_home" / "probe=YES"）|
| judge_question | 给 Vision LLM 的具体问题（如"当前是什么页面？"）|

| 输出 | 说明 |
|------|------|
| vision_result | {ok, match, vision_answer, reason} |
| ok | 调用是否成功 |
| match | Vision 判断与 XML 是否一致（true=通过 / false=卡掉记issue）|
| vision_answer | Vision LLM 的原始回答 |
| reason | 不通过时的原因 |

## ③ 前置条件（开关控制）

```
VISION_ENHANCE 环境变量（默认开启）：
  - 未设置 / true（默认开启）：本算法生效，验证 XML 判断
  - 显式 false/0/off：本算法返回 {enabled:false}，调用方走现有逻辑（零影响）
```

实现：`_is_enhance_enabled()` 默认返回 True，仅显式 false/0/off 才关闭。

## ④ 算法过程

```
Step1: 读开关 VISION_ENHANCE
  - 显式 false → 返回 {enabled:false}，调用方走现有逻辑（跳过 Vision）
  - 默认/true → 继续

Step2: 截图（与获取 UIXML 同链路，区别是上传截图）
  - WS 提交 AutoJS 脚本：requestScreenCapture → captureScreen → compressImage(1080)
    → 打包 7z / 直接 PNG → 上传网关文件服务（PHONEFLOW_FILE_HOST /modeltest/upload-file）→ 返回文件路径

Step3: 调 Vision LLM（ollama）
  - 下载图片 → base64 → POST {OLLAMA_URL}/api/generate
  - body: {model: VISION_MODEL, prompt: judge_question, images: [base64], stream: false}
  - 拿 vision_answer

Step4: 统一决策（Vision 验证 XML）
  - LLM 判断 vision_answer 是否与 xml_judgment 一致
  - match=true（Vision 确认 XML）→ 通过，返回 {ok:true, match:true, vision_answer}
  - match=false（Vision 不确认 XML）→ 阻断 + 汇报（见⑤）

Step5: 返回 {ok, match, vision_answer, reason}
```

## ⑤ 统一决策（Vision = XML 的验证者/把关者）

```
XML 判断（现有逻辑执行）→ VISION_ENHANCE=true 时：
  → Vision 验证 XML 判断
    → Vision 确认通过 → 继续
    → Vision 不通过 → 阻断 + 汇报（见⑤-1）
```

**不是平级双依据**，Vision 是 XML 的验证者/把关者。XML 始终执行，Vision 增强验证。

### ⑤-1 验证不通过处理（先阻断 + 汇报）

```
match=false（XML 与 Vision 不一致）:
  1. 阻断当前业务（暂停里程碑，不继续/不跳过/不擅自采用任何一侧）
  2. 汇报: XML判断=X, Vision判断=Y, 差异=？
  3. 记录案例（issue/复盘）
  4. 由人分析后决定: 继续 / 跳过 / 采用某侧 / 修正探针
  5. 积累多个案例后 → 总结处理规则（沉淀为经验/规范）
```

**关键**：match=false 原因多样（XML错 / Vision错 / 自绘控件盲区 / 环境），不擅自决策——先阻断记录，分析后定规则。宁停勿错。

## ⑥ 接入点（V1-V6，统一二次复查模式）

> **统一原则**：Vision 是对 XML 判定结果的二次复查，不是独立环节。必须嵌入各算法判定步骤内——XML 判定产出结果后，紧跟 Vision 复查确认。

**通用复查模板**（嵌入所有判定步骤）：
```
判定步骤: [XML 判定] → 产出结果 X
↓ 二次复查(VISION_ENHANCE=true 强制,对判定结果 X 复查):
[!algo_vision_verify {device} "{复查问题}" "XML判断=X" > result]
├─ match=true → 采信 X,继续
└─ match=false → 阻断 + 汇报 + 记 issue
```

| 接入点 | 所在算法 | 复查什么(XML 判定后) |
|--------|---------|---------------------|
| V1 页面识别 | algo_page_recognition | 复查"当前是什么页"与 probe-line 判定一致 |
| V2 fun生效 | fun-target-list T3/T6 | 复查"操作后页面状态"与探针判定一致 |
| V3 自绘控件 | algo_page_recognition no_hit 分支 | 复查"屏幕真实内容"(XML 盲区) |
| V4 探针验证 | algo_gen_autojs ④ | 复查"页面真实状态"与探针一致 |
| V5 异常排查 | 探索循环异常处理 | 复查"当前屏幕真实状态"定位异常 |
| V6 弹窗检测 | algo_popup_detection | 复查"是否有弹窗" |

## ⑦ 实现（cap_vision_verify.py）

> 可执行脚本：`src/py-work/scripte/vision/cap_vision_verify.py`。用法：
> `python3 cap_vision_verify.py {device_id} {judge_question} [xml_judgment]`
> 单元测试：`src/py-work/tests/test_vision.py`

### 截图链路（复用现有 Web 截图）

```
WS 提交 AutoJS 脚本 → requestScreenCapture → captureScreen → compressImage(1080)
→ 存 capture.jpg → 打包 7z / 直接 PNG → uploadFile 上传网关文件服务 → 文件路径
→ get-file 下载 → py7zr 解压 → capture.jpg → base64 → ollama API
```

### 缓存唯一性

- 截图/UIXML 等缓存必须每次用唯一路径落盘，禁止复用固定文件名（否则读到旧缓存 → 判断错误）
- 截图：解压后存 `data/vision/{uuid4().hex[:12]}.jpg`，返回 `{b64, local_path}`（local_path 可追溯实际图片）
- UIXML：probe-plane 已用 `md5(content)[:12]` 内容 hash 命名（`data/probe/{hash}.xml`），同内容同路径可复用
- `data/vision/` 已被 .gitignore（缓存不入库）

### 关键配置

- 上传/下载地址用 `PHONEFLOW_FILE_HOST` 配置（不硬编码）；网关在项目内，端口 8889
- `OLLAMA_URL`（默认 `http://localhost:11434`）、`VISION_MODEL`（默认 `minicpm-v4.5`）可用环境变量覆盖
- 截图脚本用 `fileType:"txt"` + `fileName:"capture.7z"` 上传 7z 包（打包结构 `vision_cache/capture.jpg`）
- get-file 下载的是 7z 包，需 py7zr 解压拿 capture.jpg
- 首次截图需设备授权录屏（requestScreenCapture 弹窗，一次性授权）

### 图片质量

- 低清图（~20KB）识别质量差；高清图（~70-120KB）识别质量好。优先用高清截图。
