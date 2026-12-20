# 测试用例：统一规划器（PlanService.plan）

> **规划器是文档算法**（LLM 读 PlanService.md + mode 配置执行），**不是代码实现**。
> 测试方式：黑盒——给定 mode 配置 + 算法②契约真实输入 → 按 S1-S5 执行 → 产出 milestones，与预期比对。
> 输入契约：`[!plan {mode_config} {goal} {current_page} {nav_map} {profile} {exec_feedback} > {ok, milestones, done, reason}]`
> 里程碑：`{index, type, unit}`（type ∈ milestone/replan/final/unplanable）

## E-execute（mode_execute）

### E1 有现成 fun（快路径）
- 输入:
  ```
  mode: execute
  current_page: "amap_home"
  goal: "导航到公司"
  nav_map: "App: 高德地图\n[PAGE:amap_home|verified] 首页\n  [FUN:1] 点搜索栏\n[PAGE:amap_drive|verified] 路线页\n  [FUN:2] 开始导航"
  ```
- 预期: `[funExecute(开始导航)]`，终点态判定 → finalize_report
- 验证点: L5 有现成 fun → funExecute，不走探索

### E2 缺操作（探索即执行）
- 输入:
  ```
  mode: execute
  current_page: "amap_home"
  goal: "导航到公司"
  nav_map: "App: 高德地图\n[PAGE:amap_home|verified] 首页\n  [FUN:1] 点搜索栏\n[PAGE:amap_drive|discovered] 路线页"
  ```
- 预期: `[explore_fun 开始导航(探索即执行)]` → 终态判定
- 验证点: L4 页在缺操作 → explore_fun，**不再二次 funExecute**（验证即执行）

### E3 目标页不在
- 输入:
  ```
  mode: execute
  current_page: "amap_home"
  goal: "导航到公司"
  nav_map: "App: 高德地图\n[PAGE:amap_home|verified] 首页\n  [FUN:1] 点搜索栏"
  ```
- 预期: `[explore_page amap_drive] → explore_fun 开始导航`
- 验证点: L2 目标页不在 → explore_page

### E4 路径不通（逐跳探索）
- 输入:
  ```
  mode: execute
  current_page: "amap_home"
  goal: "导航到公司"
  nav_map: "App: 高德地图\n[PAGE:amap_home|verified] 首页\n[PAGE:amap_search|verified] 搜索页\n[PAGE:amap_drive|verified] 路线页"（home 无跳转搜索的导航 fun）
  ```
- 预期: 逐跳探索（建 home→search 导航 fun）→ 继续
- 验证点: L3 路径不通 → 逐跳探索

### E5 app 无认知
- 输入:
  ```
  mode: execute
  current_page: null
  goal: "导航到公司"
  nav_map: "(app 未注册)"
  ```
- 预期: `[explore_app] → ...`
- 验证点: L1 app 无认知 → explore_app（入参含 profile）

### E6 终态未达 → replan
- 输入:
  ```
  mode: execute
  current_page: "amap_drive"
  goal: "导航到公司"
  nav_map: "App: 高德地图\n[PAGE:amap_drive|verified] 路线页\n  [FUN:2] 开始导航"
  执行后: recognize 未达终态（还在路线页）
  ```
- 预期: `[replan]`（刷新 nav_map 重规划）循环，直到终态满足
- 验证点: 终态未达但认知缺口空 → 继续 replan 而非 done

### E7 无法达成（unplanable）
- 输入:
  ```
  mode: execute
  current_page: "login_page"
  goal: "导航到公司"
  nav_map: "App: 高德地图\n[PAGE:login_page|verified] 登录页"（需登录才能用）
  ```
- 预期: `[unplanable] → finalize_report`（reason=登录墙/环境限制）
- 验证点: L6 无法达成 → unplanable

## E8-E19（第一轮真实执行验证 + 第二轮强化验证，来源 /§5）

> 真实执行发现：元信息 verified 不代表当前有效、nav_map 缺失搜索/公交整个子图、app_open 不保证回首页、弹窗检测依赖已注册探针。

### E8 目标页不在，带目标探索（T1 验证）
- 输入:
  ```
  mode: execute
  current_page: "amap_home"
  goal: "导航到公司"
  nav_map: "App: 高德地图\n[PAGE:amap_home|verified] 首页\n  [FUN:1] 点路线"（无 amap_route）
  ```
- 预期: `[sub_explore_page(到达路线页)] → 建页 → replan`
- 验证点: L2 目标页不在 → sub_explore_page（带目标，非全量 explore_page）

### E9 页在缺操作，渐进试探（T2 验证）
- 输入:
  ```
  mode: execute
  current_page: "amap_home"
  goal: "搜索公司并导航"
  nav_map: "App: 高德地图\n[PAGE:amap_home|verified] 首页"（无搜索入口 fun）
  ```
- 预期: `[sub_explore_fun(找首页搜索入口)]` → 候选排序(搜索栏>Tab) → 试探命中搜索页
- 验证点: L4 → sub_explore_fun 探索循环（感知→候选→试探→验证→沉淀）

### E10 偏离回溯换候选
- 输入:
  ```
  mode: execute
  current_page: "amap_home"
  goal: "搜索公司并导航"
  候选: 搜索栏(命中) / 我的(偏离) / 消息(偏离)
  ```
- 预期: 候选"我的"偏离 → back 回溯 → 换"搜索栏"命中；回溯栈 cycle_index 记录
- 验证点: 偏离/无变化 → back 回溯换候选

### E11 候选穷尽→扩展路径
- 输入:
  ```
  mode: execute
  current_page: "amap_home"
  goal: "公交出行"
  首页候选全试完无直达公交页的
  ```
- 预期: `{reason:path_extend, needed_page}` → 建中间页 → replan
- 验证点: 候选穷尽 → 判断能否扩展路径（建中间 hop）

### E12 登录墙真不可达
- 输入:
  ```
  mode: execute
  goal: "导航到公司"
  所有入口都弹登录墙（需登录才能用）
  ```
- 预期: `[sub_explore_fun]→unreachable → finalize_report 汇报"需登录+建议"`（区分此路不通 vs 目标无解）
- 验证点: 执行期不可达（vs 规划期 L6 unplanable 预判）

### E13 弹窗干扰（T10 验证）
- 输入:
  ```
  mode: execute
  探索中弹广告/权限弹窗
  ```
- 预期: `[sub_explore_popup] 关闭 → 恢复原探索`
- 验证点: 弹窗先关再继续（状态污染剔除）

### E14 候选重排（verified 失效，第一轮 T1 不一致#1/#2 强化点3）
- 输入:
  ```
  mode: execute
  fun 85"输入目的地"标 verified 但执行失败"未找到终点框"
  页面有"去公司"通勤按钮
  ```
- 预期: funExecute 85 失败 → `[sub_explore_fun 候选重排]` → 发现"去公司"一步直达（4步→2步）
- 验证点: verified 失效不死磕修复，候选重排找更优路径

### E15 新页即建（未知页锚点，第一轮 T2 不一致#3 强化点2）
- 输入:
  ```
  mode: execute
  点击首页搜索栏 → 进入未知搜索页（探针全不命中）
  ```
- 预期: 立即 `[create_page]` 建搜索页（身份+探针）作锚点，后续跳页可识别
- 验证点: 未知页不"每次跳页都未知"，建页作 path_goal 判定锚点

### E16 路径起点鲁棒（未知页起点，第一轮 T4 不一致#4 强化点1）
- 输入:
  ```
  mode: execute
  app_open 后回到搜索联想页（非首页，高德记住上次导航态）
  ```
- 预期: probe-plane 判定未知页归属（搜索链路）→ 在目标路径上继续 或 back 回首页
- 验证点: app_open 不保证回首页；当前位置未知页时路径推导降级

### E17 弹窗盲检（未注册弹窗，第一轮 T10 不一致#5 强化点4）
- 输入:
  ```
  mode: execute
  meta_popup 空但真实弹窗（权限/广告）
  ```
- 预期: `[sub_explore_popup]` 盲检命中 → create_popup 注册 + 关闭 fun → 继续
- 验证点: probe-popup-line 不能只查已注册探针，需补未注册盲检

### E18 功能域扩展（第一轮 T5 不一致#6）
- 输入:
  ```
  mode: execute
  点击首页"公交"→ 公交出行页（查公交/地铁图/实时公交 + 顶部出行 tab）
  ```
- 预期: 逐子功能建页/建 fun + 单 Activity 互斥因子（避开 tab/共享文本）
- 验证点: 功能域（一页多子功能）不遗漏，页面互斥

### E19 可观察性
- 输入: 探索循环执行（sub_explore_fun）
- 预期: 每步候选/试探/判定结果落 step_action（action-add），可复盘/回滚
- 验证点: 探索决策轨迹可追溯（perceive/operate/verify 阶段记录）

## E20-E21（第二轮真实执行发现，来源 ）

### E20 新页探针互斥校验（第二轮 #7）
- 输入:
  ```
  mode: execute
  建新页 amap_poi_detail 后，与 amap_home 探针冲突（天气温度控件全局悬浮）
  ```
- 预期: 建页后立即 probe 互斥校验（本页 YES 其他页 NO），冲突 → 重建因子
- 验证点: 新页即建必须带探针互斥校验，否则 multi_hit 污染识别

### E21 探索沉淀（在线学习，第二轮 #8）
- 输入:
  ```
  mode: execute
  sub_explore_fun 试探命中（点击搜索栏/输入/选候选/点路线均临时 submit 成功）
  ```
- 预期: 每个验证通过的操作立即 create_fun 沉淀，纳入 nav_map，下次直接 funExecute
- 验证点: 探索即执行 = 达成目标 + 沉淀 fun（元信息是附属品但要真正落库）

## X-explore（mode_explore）

### X1 全新 app（建认知）
- 输入:
  ```
  mode: explore
  current_page: null
  goal: "探索高德地图"
  nav_map: "(app 未注册)"
  profile: "高德地图,以地图与导航为核心..."
  ```
- 预期: `[explore_app] → replan`，done=false
- 验证点: L1 → explore_app → replan 重规划

### X2 半成品（广度+深度，同页合并）
- 输入:
  ```
  mode: explore
  current_page: "amap_home"
  goal: "探索高德地图"
  nav_map: "App: 高德地图\n[PAGE:amap_home|verified] 首页\n[PAGE:amap_search|discovered] 搜索页\n[PAGE:amap_taxi|discovered] 打车页"
  profile: "核心功能: ①地点搜索 ②打车"
  ```
- 预期: `[explore_page amap_search] → [explore_page amap_taxi] → replan`
- 验证点: discovered 页广度+深度合并为一次 explore_page

### X3 完成（gap 空 → verify_probes 独立里程碑）
- 输入:
  ```
  mode: explore
  current_page: "amap_home"
  goal: "探索高德地图"
  nav_map: "App: 高德地图\n[PAGE:amap_home|verified] 首页\n[PAGE:amap_search|verified] 搜索页(地点搜索已到实现操作层)"
  profile: "核心功能: 地点搜索"
  ```
- 预期: `[final_verify]`（verify_probes 独立里程碑），done=true
- 验证点: gap 空 → final_verify（独立里程碑，非内嵌）

### X4 上批 failed（唯一对象不重试 → 收敛）
- 输入:
  ```
  mode: explore
  current_page: "amap_taxi"
  goal: "探索高德地图"
  nav_map: "App: 高德地图\n[PAGE:amap_taxi|discovered] 打车页"
  exec_feedback: [{unit:[@Page:amap_taxi].[!explore_page], result:failed, reason:"打车入口控件不可点"}]
  ```
- 预期: `[unplanable amap_taxi] → [final_verify]`，done=true
- 验证点: 唯一对象 failed → 标 unplanable + gap 空 → 收敛

### X5 上批 failed + 其余正常
- 输入:
  ```
  mode: explore
  current_page: "amap_home"
  goal: "探索高德地图"
  nav_map: "App: 高德地图\n[PAGE:amap_search|discovered] 搜索页\n[PAGE:amap_taxi|discovered] 打车页"
  exec_feedback: [{unit:[@Page:amap_search].[!explore_page], result:failed, reason:"控件不可点"}]
  ```
- 预期: `[explore_page amap_taxi] → [unplanable amap_search] → replan`
- 验证点: failed 不重试标 unplanable，其余正常探索

### X6 无画像（只广度，不设深度终点）
- 输入:
  ```
  mode: explore
  current_page: "amap_home"
  goal: "探索高德地图"
  nav_map: "App: 高德地图\n[PAGE:amap_search|discovered] 搜索页\n[PAGE:amap_taxi|discovered] 打车页"
  profile: null
  ```
- 预期: `[explore_page amap_search] → [explore_page amap_taxi] → replan`
- 验证点: 无 profile → 只广度，不做深度判定

## G-generate（mode_generate）

### G1 元信息齐全新脚本
- 输入:
  ```
  mode: generate
  goal: "写个签到脚本"
  nav_map: "App: 高德地图\n[PAGE:task_home|verified] 任务页\n  [FUN:1] 点签到"
  ```
- 预期: `[script_create] → 测试(funExecute) → [script_publish]`
- 验证点: 认知齐全 → 直接生成代码块，不经 explore

### G2 认知不足现场补
- 输入:
  ```
  mode: generate
  goal: "写个签到脚本"
  nav_map: "App: 高德地图\n[PAGE:task_home|verified] 任务页"（缺签到 fun）
  ```
- 预期: `[explore_fun 点签到] → 生成代码块`
- 验证点: 任务所需操作无现成 fun → explore_fun 现场补

### G3 修改已有脚本
- 输入:
  ```
  mode: generate
  goal: "在签到脚本加个延时"
  nav_map: 已建认知
  ```
- 预期: `[script_get_path] → 读改 → 测试`
- 验证点: 修改流程走读脚本路径

### G4 测试失败循环
- 输入:
  ```
  mode: generate
  goal: "写个签到脚本"
  测试: PROBE_RESULT 部分 failed
  ```
- 预期: 分析修正 → 重测（≤N 次）
- 验证点: 失败回环

## D-debug（mode_debug）

### D1 定位问题
- 输入:
  ```
  mode: debug
  goal: "签到脚本没跑完"
  ```
- 预期: `[script_get_path] → 复现(perceive/funExecute) → 定位失败步骤`
- 验证点: 复现问题定位根因

### D2 脚本逻辑错
- 输入: 等待时间不够
- 预期: 修 `_debug.js` → 重测 → 通过
- 验证点: 只改需改的函数，逐个改逐个测

### D3 元信息过期
- 输入: probe 失效
- 预期: perceive → judge/vision → 更新元信息 → 重测
- 验证点: 元信息修复路径

### D5 修复后发布
- 输入: 用户确认修复
- 预期: `script_update → script_publish`
- 验证点: 发布流程

## M-混用（执行/探索能力混用）

### M1 执行中能力混用序列
- 输入:
  ```
  mode: execute
  current_page: "amap_home"
  goal: "搜索深圳北站并导航"
  nav_map: "App: 高德地图\n[PAGE:amap_home|verified] 首页\n  [FUN:1] 点搜索栏\n[PAGE:amap_search|discovered] 搜索页"（缺输入 fun + 路线 fun）
  ```
- 预期: `[explore_fun 输入搜索] → [explore_fun 选路线] → [funExecute 开始导航]`（探索+执行交替）
- 验证点: 原子能力混用——生产认知（explore_fun）与消费认知（funExecute）同一序列交替

## C-上下文（上下文装配降级）

### C1 profile 全程生效
- 输入: execute 模式带 profile（nav_map 不全时）与不带 profile
- 预期: 带 profile → 缺口判定有语义参考；不带 → 只按 nav_map 判
- 验证点: profile 不限 explore，execute 也消费

### C2 exec_feedback 修正
- 输入: explore 模式带 exec_feedback failed
- 预期: failed 对象标 unplanable 不重试
- 验证点: 反馈驱动修正

### C3 无 current_page
- 输入: current_page 缺省
- 预期: 先 recognize_page 定位
- 验证点: 位置前置降级

### C4 capability 绑定过滤
- 输入: execute 模式 nav_map 缺 app（L1）
- 预期: 只能从 mode_execute capability 清单选（explore_app），清单外能力（如 final_verify）不可选
- 验证点: capability 绑定 = 唯一选择面

## B-边界

### B1 空 nav_map
- 输入: execute + nav_map 空
- 预期: `[explore_app]` 或 unplanable（app 名未知时）
- 验证点: 边界不崩溃

### B2 未知 mode
- 输入: mode 配置不存在
- 预期: 兜底 mode_execute 语义 + 告警
- 验证点: 兜底策略

### B3 plan-add 幂等
- 输入: 同一 milestones 重复落库
- 预期: INSERT OR REPLACE，无重复（plan-add 按 step_index 幂等）
- 验证点: 落库幂等

---

## 运行方式

```bash
# 单元测试（现有测试框架）
cd /path/to/phoneflow
PHONEFLOW_DB_PATH=/tmp/test_phoneflow.db pytest src/py-work/tests/ -v

# 规划器文档用例 = 手动黑盒：给定上述输入 → 按 PlanService S1-S5 执行 → 比对预期里程碑
```
