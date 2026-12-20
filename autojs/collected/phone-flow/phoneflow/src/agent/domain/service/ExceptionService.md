# 异常处理服务（ExceptionService）

## 类声明
[#ExceptionService]

## 键与聚合
- 键: 无（服务能力聚合，跨用例复用）
- 角色: 异常处理——排查 + 收敛（探索/执行遇异常都调本服务）
- 承载: [!diagnose] 异常排查 / [!triage] 异常收敛

> 定位：跨用例复用的异常处理两环节。归位自 algo_exception_diagnose + algo_exception_triage。
> 铁律：先排查（diagnose），排查不了才收敛（triage）；不自由 submit 盲试；禁硬编码坐标；可观察性（query_log 拿完整错误）。

## 方法

### [!diagnose] 异常排查
```
[#ExceptionService].[!diagnose {device} {app} {step} {problem} {error} > {ok, cause, fix}]
```
- 作用：受控排查循环定位根因，解决→恢复；达上限未解决→转 triage
- 排查循环（每轮基于根因与方案，可回 S2 换方案，达上限才收敛）：
  - S1 收集现场：probe_plane + screenshot + query_log（完整错误，不被回传截断）
  - S2 定位根因：对照 autojs-knowledge + 单变量假设 + 记根因判定依据（DECISION 日志）
  - S2.5 检索经验：get-experiences 分页+游标+LLM 判断，命中旧经验复用；无则转通用规则
  - S3 制定方案：据根因+经验产修复方案 + 记方案选择理由（DECISION 日志）
  - S4 尝试解决（LOOP 1..5 硬上限）：T1 生成(gen_action) → T2 执行(受控 submit) → T3 验证(probe_plane)，每步记尝试日志
  - S5 复盘反馈：解决 → 返回 {ok:true, cause, fix}；未解决 ≤3 轮 → 转 triage
- 正常流程失败 → 直接升级 diagnose（不先正常重试），重试上限在 S4 内部

### [!triage] 异常收敛
```
[#ExceptionService].[!triage {device} {app} {step} {problem} > {issue_report}]
```
- 作用：排查失败后收敛——只收集现场 + 报告 issue，不自行排查解决，快速失败人工介入
- 过程：Step1 收集现场（probe_plane + screenshot）→ Step2 组织 issue（类型/层/ref/context/screen/doc_ref）→ Step3 报告 issue（add_issue 挂 planstep + 写复盘文档）→ Step4 收敛停止
- 铁律：不调 submit（彻底收敛），只 Device 收集 + 报告
