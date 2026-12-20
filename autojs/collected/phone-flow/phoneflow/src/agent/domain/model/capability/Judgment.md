# 判断能力模型（Judgment）

## 类声明
[#Judgment]

## 键与聚合
- 键: 无（无状态基础能力，方法即用即调）
- 角色: 基础能力模型——**判断**（真伪/变化/生效）
- 承载: [!judge] 通用 XML 判定 / [!vision_verify] 视觉复核 / [!ui_diff] 操作前后 diff / [!verify_probe] 探针二次验证

> 定位：底层通用判定能力，不归属任何对象。归位自 algo_judge_by_uixml + algo_vision_verify + algo_ui_diff + algo_verify_probe。

## 方法

### [!judge] 通用 XML 判定
```
[#Judgment].[!judge {device} {judge_condition} {background} > {ok, matched, reason}]
```
- 作用：拿 UIXML，LLM 按给定条件判状态真伪（打开成功/关闭成功/在某处/探针正确）
- 与识别模型区别：识别模型判"当前在哪页"（探针矩阵），本方法按任意条件判状态，不限于页面
- 过程：① 取 UIXML（probe-plane）② LLM 结合 condition+background 判定 ③ 返回 matched+reason

### [!vision_verify] 视觉复核
```
[#Judgment].[!vision_verify {device} {judge_question} {xml_judgment} > {match, vision_answer}]
```
- 作用：对 XML 判定结果的二次复查（Vision LLM 复核），破解"一面之词"
- 开关：VISION_ENHANCE 默认开启（未设置即 true，显式 false 才关）
- **⚠️ 日志铁律（2026-08-28 治理）**：调用后必须打决策日志（可观察性，供复盘断言 vision 确实执行）：
  `[!cmd_log.py DIAGNOSE-DECISION "vision复查" 方法={调用方} vision_answer={vision_answer 摘要} match={match} mode={single|dual} local_path={截图路径}]`
- 失败处理：match=false → 阻断 + 汇报 + 记 issue（不继续/不跳过/不采用）
- 定位：XML 判定结果（现有逻辑）→ Vision 复核 → match=true 采信 / false 阻断。Vision 是 XML 的把关者，非平级双依据

### [!ui_diff] 操作前后 diff
```
[#Judgment].[!ui_diff {device} {app} {before_xml_path} {before_shot_path} > {ok, data, error}]
  data = {level, effect_type, page_before, page_after, changes}
```
- 作用：采集执行前后双通道现场（UI XML + 截图），两级对比判定 fun 操作效果（被 create_fun 执行验证调用）
- 两级对比：**页面级**（是否跳页）+ **页内级**（XML diff + 截图 diff）
  > ⚠️ 命名说明（2026-08-27）：对比层级原用"L1/L2"命名，与感知验证 L1/L2（成本分层）撞名混淆，已改为"页面级/页内级"。本方法为 L2 感知验证（探索/建 fun 用）。
- 四类效果（执行后事实，非生成时预判）：
  - no_change：同页无变化 → 操作未生效
  - page_local：同页局部变化 → 页内操作生效
  - nav_known：跳已知页 → 补 target_page
  - nav_unknown：跳未知页 → 先建页再补 target_page
- **页面级判定显式分层**（感知拆 L1/L2，决策分支归本编排）：
  - Step2 快判（L1）: [#Recognition].[!judge_nav_l1 {device} {app} {before_page} > {hit, nav, app_hit}]
  - Step3 升 L2: `nav=unknown/conflict` → [#Recognition].[!judge_new_page_l2 {device} {app} {before_xml} {before_page} {after_xml} reason="ui_diff判新页"] > {is_new_page, diff_ratio, reason}
  - 决策分支（本方法编排，不埋感知内部）：
    - nav=known → effect_type=nav_known
    - nav=same → 走 Step4 页内级 diff（page_local / no_change）
    - nav=unknown 且 is_new_page=true → effect_type=nav_unknown（建页）
    - nav=unknown 且 is_new_page=false（probe_stale/tab_switch/operation_effect）→ 按 reason 处理（重建探针/同页/页内操作）
    - nav=conflict → 探针冲突兜底（重建探针/记 issue）
    - nav=outapp → back 重试上报
- 过程：Step1 采集操作后现场 → Step2 页面级判定（judge_nav_l1 快判）→ Step3 判新页（judge_new_page_l2，unknown/conflict 才升）→ Step4 页内级 diff（probe-diff + vision 双图）→ Step5 返回

### [!verify_probe] 探针二次验证
```
[#Judgment].[!verify_probe {device} {app} {page_id} > {ok}]
```
- 作用：探针构建后的验证（首选全量互斥验证，设备限制/分页加载时降级穿行验证）
- 穿行验证：① 当前页 probe-point 期望 YES ② 导航到隔壁区分页 probe-point 期望 NO ③ 导航回来 probe-point 期望 YES
- 失败：任一不通过 → 重建探针 → 重新验证；2 次重建不通过 → 上报
