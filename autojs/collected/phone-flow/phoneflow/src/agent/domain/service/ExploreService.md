# 探索服务（ExploreService）

## 类声明
[#ExploreService]

## 键与聚合
- 键: 无（服务能力聚合）
- 角色: 探索能力——建认知 + 终验
- 承载: [!final_verify] 探针互斥终验 / [!explore_app] [!explore_page] [!explore_fun] [!explore_popup] 建认知

> 定位：探索能力服务（生产认知）。规划归 PlanService（统一 plan 引擎），本服务专注"建认知 + 终验"。**explore_fun 探索即执行**——建 fun 过程中的执行验证就是该操作的正式执行，不二次 funExecute。归位自 algo_explore_final_verify + algo_explore_status + algo_feedback + algo_register_page。

> **⚠️ 日志铁律（2026-08-28 固化，防漂移）**：本服务每个方法执行时必须用 `[!cmd_log.py EXPLORE <message> key=value...]` 记录入参（device/app/page/desc/ref_element...）+ 出参（ok/page_id/fun_id/popup_id/verified_pages/conflicts...），供 `grep EXPLORE logs/service.log` 复盘还原决策轨迹。

## 方法

### [!final_verify] 探针互斥终验
```
[#ExploreService].[!final_verify {device} {app} > {ok, achieved, verified_pages, conflicts, reason}]
```
- 作用：探索收尾统一遍历所有页 + 每页 probe-line，验证探针互斥（本页 YES 其他页 NO）
- 冲突处理：重建探针（主排他因子用内容区独有 resource-id）≤2 次仍冲突 → 记 issue 返回部分失败
- 日志：`[!cmd_log.py EXPLORE "终验开始" app={app}]` → 遍历每页 `[!cmd_log.py EXPLORE "页探针互验" page={page_id} hit={hit} 互斥={yes/no}]` → `[!cmd_log.py EXPLORE "终验结果" achieved={achieved} conflicts={conflicts 摘要}]`

### [!explore_app] 建 app 认知
```
[#ExploreService].[!explore_app {device} {app} {profile} > {app_id, home_page_id}]
```
- 作用：全新 app 建认知（复合）：识别身份 → 生成描述/画像 → 落库 → 建 open/close fun → app 探针三态 → 建首页 → 弹窗 → 标 done
- 内部调：app.identify + app.gen_desc + generation.gen_probe + page/create + fun/create 等
- 日志：`[!cmd_log.py EXPLORE "explore_app开始" app={app} profile={profile 摘要}]` → 关键子步骤（身份/探针三态/首页/弹窗）各打一条 → `[!cmd_log.py EXPLORE "explore_app完成" app_id={app_id} home_page_id={home_page_id}]`

### [!explore_page] 探索页
```
[#ExploreService].[!explore_page {device} {app} {page} > {page_id, page_funs}]
```
- 作用：页内全量探索（提取元素→识别候选→生成 funs→验证→标状态），封装页内完整流程
- 日志：`[!cmd_log.py EXPLORE "explore_page开始" page={page}]` → 元素提取/候选识别/fun 生成/验证各打一条 → `[!cmd_log.py EXPLORE "explore_page完成" page_id={page_id} funs={page_funs 摘要} verified={verified fun数}]`

### [!explore_fun] 建 fun（探索即执行）
```
[#ExploreService].[!explore_fun {device} {app} {page} {desc} {ref_element} > {fun_id}]
```
- 作用：生成 fun（业务设计→生成脚本→执行验证→落库），**探索过程即执行**——验证通过即视为该操作已完成，不二次 funExecute
- 执行：转发到 `[#Fun].[!create_fun device app page desc ref_element]`（唯一生成入口）
- 完成判定：create_fun 验证通过（ok=true）→ 里程碑完成
- 失败：ok=false → 转 ExceptionService 异常闭环（diagnose → triage）
- 日志：`[!cmd_log.py EXPLORE "explore_fun开始" page={page} desc={desc} ref_element={ref_element}]` → `[!cmd_log.py EXPLORE "explore_fun完成" fun_id={fun_id} verified={ok}]`

### [!explore_popup] 建弹窗
```
[#ExploreService].[!explore_popup {device} {app} > {popup_id}]
```
- 作用：检测弹窗→注册→建关闭 fun→验证关闭
- 日志：`[!cmd_log.py EXPLORE "explore_popup开始" app={app}]` → 检测/注册/关闭 fun/验证各打一条 → `[!cmd_log.py EXPLORE "explore_popup完成" popup_id={popup_id} 或 popup_found=false]`
