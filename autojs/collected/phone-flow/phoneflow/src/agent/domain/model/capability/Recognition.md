# 识别能力模型（Recognition）

## 类声明
[#Recognition]

## 键与聚合
- 键: 无（无状态基础能力，方法即用即调）
- 角色: 基础能力模型——**识别**（"是什么"/在哪个页）
- 承载: [!recognize_page_l1] 探针矩阵识别（L1）/ [!recognize_page_l2] 全量感知识别（L2）/ [!detect_popup_l1] 弹窗检测（L1）/ [!detect_popup_l2] 弹窗盲检（L2）/ [!judge_nav_l1] 跳页判定（L1）/ [!judge_new_page_l2] 新页判定（L2）/ [!understand_page] 页面语义理解

> 定位：识别"当前状态是什么"的基础能力。归位自 algo_page_recognition + algo_popup_detection + algo_new_page_judgment + algo_page_semantics。（algo_probe_selection 已废弃，探针设计并入 Generation）

> **L1/L2 感知分层（2026-08-27 拍板）**：
> - **L1 = 缓存级/可信级**（probe-line / probe-point / app probe）：执行态完全信任，快、低成本；只有出问题（multi_hit/no_hit/执行失败）才显式升级 L2 排查
> - **L2 = 灵活级/探索级**（probe-plane + judge(xml) + vision）：探索/排查态使用，慢、高成本；用途是"生成 L1"（建可靠探针/fun）
> - **铁律**：用 L2 生成 L1，执行用 L1，不是用 L2 执行。调用方**显式选择 L1 或 L2**（升级不埋方法内部）。

## 方法

### [!recognize_page_l1] 识别当前页（L1 探针矩阵，执行态）
```
[#Recognition].[!recognize_page_l1 {device} {app} > {ok, app_hit, current_page, hits, popups}]
```
- 作用：用探针矩阵识别当前页（L1，缓存级，快），**完全信任探针结果**；不升级 L2（升级由调用方决策）
- **可执行命令序列**（LLM 按序逐条执行，不现场 grep 实现）：
```
① 弹窗探测:
   [!cmd_meta.py probe-popup-line {device} {app}] > {ok, popups}
   IF popups 非空 → 返回 {popups}（调用方先关弹窗，再重调）
② 页面探针矩阵:
   [!cmd_meta.py probe-line {device} {app}] > {ok, app_hit, hits, matched_pages}
   - hits==1 → 唯一命中 → current_page=matched_pages[0], hit=single, app_hit=true（L1 信任）
   - hits==0 → hit=miss（app_hit 可能 false=不在 app；或 true=未知页）→ 调用方决定是否升 L2
   - hits>=2 → hit=multi（探针冲突）→ 调用方决定是否升 L2
   - **probe-line 返回 ok=false 且 error="app probe not found" → app 零认知（探针缺失）**
     → hit=app_unknown（≠ 不在 app 内）→ 调用方判"app 未认知 → sub_explore_app"（T-CLEAN 验证）
③ 返回 {level:"L1", hit:"single|miss|multi|app_unknown", app_hit, current_page, hits, popups}
```
- **出参判定**：
  - `hit`: single（唯一命中，信任）/ miss（无命中）/ multi（多命中）
  - `app_hit`: 是否在目标 app 内（probe-line 结果）
  - `current_page`: 唯一命中时的页（null = 未命中）
- **升级决策归调用方**：执行态（ExecuteApp 规划/终态/funExecute）用 L1，hit=miss/multi 时**显式**调 `recognize_page_l2` 排查；本方法自身不做 L2 降级

### [!recognize_page_l2] 识别当前页（L2 全量感知，探索/排查态）
```
[#Recognition].[!recognize_page_l2 {device} {app} {reason} > {ok, app_hit, current_page, result}]
```
- 作用：全量感知识别当前页（L2，灵活级，慢），用于探索/排查（不信任缓存探针）
- 入参 `reason`: 升级原因（L1 miss / L1 multi / 探索必用 / 排查），记录可观察性
- **可执行命令序列**（LLM 按序逐条执行）：
```
① 全页感知:
   [!cmd_meta.py probe-plane {device}] > {ok, xmlPath, localPath, xmlPreview, visibleTexts}
② LLM 判定:
   - 包名非目标 app → app_hit=false, current_page=null（在别的 app/桌面）
   - 命中已知页特征 → current_page=已知页
   - 无已知页特征 → 判新页/探针过时(记 issue 重建)/新弹窗
③ Vision 复查（配合 L2，VISION_ENHANCE 强制，编排进执行链路）:
   [!Judgment].[!vision_verify {device} {judge_question} {xml_judgment} > {match, vision_answer}]
   [!cmd_log.py DIAGNOSE-DECISION "vision复查" 方法=recognize_page_l2 vision_answer={vision_answer 摘要} match={match} reason={reason}]
   → match=false → 阻断 + 汇报 + 记 issue（Vision 是 L2 XML 判定的把关者）
④ 返回 {level:"L2", reason, app_hit, current_page, result}
```

### [!detect_popup_l1] 弹窗检测（L1 已注册探针，执行态）
```
[#Recognition].[!detect_popup_l1 {device} {app} > {popup_hits}]
```
- 作用：弹窗检测的 **L1 层级**（探针矩阵，执行态，快），只查已注册弹窗探针（probe-popup-line）
- **可执行命令序列**（LLM 按序逐条执行，不现场 grep 实现）：
```
① [!cmd_meta.py probe-popup-line {device} {app}] > {ok, popup_hits}
   - 命中（popup_hits 非空）→ 返回 {popup_hits}（调用方先关弹窗，再重感知）
   - 无命中 → 返回 {popup_hits: []}（不代表无弹窗——未注册弹窗 L1 看不见，需升 L2）
② 返回 {level:"L1", popup_hits}
```
- **升级决策归调用方**：执行态（ExecuteApp/sub_explore_*）用 L1；L1 空但怀疑有未注册弹窗时显式升 `detect_popup_l2` 盲检

### [!detect_popup_l2] 弹窗盲检（L2 全量感知，探索/排查态）
```
[#Recognition].[!detect_popup_l2 {device} {app} {reason} > {found, candidates}]
```
- 作用：弹窗检测的 **L2 层级**（probe-plane 全量感知，探索/排查态，慢），**盲检未注册弹窗**（解决 不一致#5：probe-popup-line 只查 meta_popup，meta_popup 空则检测失效）
- 入参 `reason`: 升级原因（sub_explore_popup 盲检 / create_popup 建认知 / 排查），记录可观察性
- **可执行命令序列**（LLM 按序逐条执行）：
```
① 全页感知:
   [!cmd_meta.py probe-plane {device}] > {ok, xmlPath, visibleTexts, xmlPreview}
② LLM 判定遮挡:
   - 探测"被遮挡/异常 UI 层"（屏幕中央大尺寸覆盖层 / 非目标 app 内容 / 动态浮层）
   - 有遮挡 → candidates=[{name, bounds, texts}]（候选弹窗）
   - 无遮挡 → found=false
③ Vision 复查（配合 L2，VISION_ENHANCE 强制，编排进执行链路）:
   [!Judgment].[!vision_verify {device} {judge_question} {xml_judgment} > {match, vision_answer}]
   [!cmd_log.py DIAGNOSE-DECISION "vision复查" 方法=detect_popup_l2 vision_answer={vision_answer 摘要} match={match} reason={reason}]
   → match=false → 阻断 + 汇报 + 记 issue
④ 返回 {level:"L2", reason, found, candidates}
```
- 出参判定：`found` 是否有弹窗；`candidates` 盲检候选（供 create_popup 注册）
- **升级决策归调用方**：L1 空且场景需要（探索建认知/执行疑似遮挡）显式调本方法

### [!judge_nav_l1] 跳页判定（L1 探针矩阵，执行态）
```
[#Recognition].[!judge_nav_l1 {device} {app} {before_page} > {hit, nav, app_hit}]
```
- 作用：点击后跳页判定的 **L1 层级**（探针矩阵，执行态，快）——复用 `recognize_page_l1` 结果 + 与点击前页对比，判"跳到哪类页"
- 入参 `before_page`: 点击前所在页（create_fun 执行前记录）
- **可执行命令序列**（LLM 按序逐条执行）：
```
① 页面识别(L1,探针矩阵):
   [!Recognition].[!recognize_page_l1 {device} {app}] > {hit, app_hit, current_page}
   (复用 recognize_page_l1,本方法不重复感知——点击后现场已采集,直接在现场上判)
② 跳页归类:
   - app_hit=false → nav=outapp（跳到目标 app 外 → back 重试上报）
   - hit=single 且 current_page≠before_page → nav=known（导航已知页）
   - hit=single 且 current_page==before_page → nav=same（同页,页内操作 or 未生效）
   - hit=miss → nav=unknown（未知页 → 升 L2 区分新页/探针过时）
   - hit=multi → nav=conflict（探针冲突 → 升 L2 排查）
③ 返回 {level:"L1", hit, nav, app_hit}
```
- **升级决策归调用方**：`nav=unknown/conflict` 时显式升 `judge_new_page_l2`；known/same/outapp 可直接分叉

### [!judge_new_page_l2] 新页判定（L2 内容对比，探索/排查态）
```
[#Recognition].[!judge_new_page_l2 {device} {app} {before_xml} {before_page} {after_xml} {reason} > {is_new_page, diff_ratio, reason}]
```
- 作用：新页判定的 **L2 层级**（内容区对比，探索/排查态，慢）——`judge_nav_l1` 判 unknown/conflict 后升 L2，用内容差异区分"真新页 / 探针过时 / 操作未生效"
- 入参 `reason`: 升级原因（L1 unknown / L1 conflict），记录可观察性
- **可执行命令序列**（LLM 按序逐条执行）：
```
① 内容对比:
   [!cmd_meta.py probe-plane {device}] > 当前现场(after_xml)
   与 before_xml 内容区 diff（复用 ui_diff 页面级对比逻辑,文本集合差集）
② LLM 判定:
   - 内容区差异≥80% 且非 Tab 切换 → is_new_page=true（真新页,调用方建页）
   - 差异≥80% 但容器复用(保留关键按钮/底部操作条) → 判 Tab 切换 → is_new_page=false（同页,不分裂建页,呼应 T-BIKE 骑行 tab）
   - 差异<80% → 页内操作生效 → is_new_page=false（不建页）
   - 探针全不命中但内容像已知页 → 探针过时 → is_new_page=false + reason=probe_stale（记 issue 重建）
③ Vision 复查（配合 L2，VISION_ENHANCE 强制，编排进执行链路）:
   [!Judgment].[!vision_verify {device} {judge_question} {xml_judgment} > {match, vision_answer}]
   [!cmd_log.py DIAGNOSE-DECISION "vision复查" 方法=judge_new_page_l2 vision_answer={vision_answer 摘要} match={match} reason={reason}]
④ 返回 {level:"L2", is_new_page, diff_ratio, reason}
```
- 出参判定：`is_new_page` 是否需建新页；`diff_ratio` 内容区差异比例；`reason`（new_page / tab_switch / operation_effect / probe_stale）
- **升级决策归调用方**：is_new_page=true → create_page 建页；probe_stale → 重建探针；其余按同页处理

### [!understand_page] 页面语义理解
```
[#Recognition].[!understand_page {device} {page} {xml} {screenshot} > {ok, data, error}]
```
- 作用：纯感知只返回，不落库。分层理解页面业务语义（多源融合 XML/vision/LLM）
- 阶段性变量链：layout（页面骨架）→ blocks（功能区块）→ elements（可操作元素）→ operations（操作能力）→ page_semantics（业务场景+能力清单+全局位置价值）
- 写入由上层决定（本方法只感知返回）
