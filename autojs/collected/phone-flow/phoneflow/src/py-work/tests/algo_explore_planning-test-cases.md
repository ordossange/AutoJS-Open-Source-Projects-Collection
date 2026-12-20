# 测试用例：algo_explore_planning（规划器）

> **规划器是文档算法**（skill），由 LLM 按 `algo_explore_planning.md` ③算法过程执行，**不是代码实现**。
> 被测算法：`domain/service/explore-service.md [!plan]`
> 测试方式：黑盒，给定**算法②契约的真实输入** → 按算法③执行 → 产出 milestones，与预期比对。

## 输入契约（对齐算法②）

```
调用: [!algo_explore_planning {current_page} {user_goal} {nav_map} {profile} {exec_feedback} > milestones]
```

| 参数 | 类型 | 说明 |
|------|------|------|
| current_page | string\|null | 当前位置（[@Page].[!recognize] 产出） |
| user_goal | string | 探索意图（长期目标/方向） |
| nav_map | string | 认知存量索引（**文本**，含 `[PAGE:xxx|状态]`/`[FUN:xxx]`，状态=verified/discovered/broken） |
| profile | string\|null | App 画像/语义先验（仅 profile_confirmed 生效） |
| exec_feedback | array\|null | 上批执行结果 [{index,type,unit,result:success/failed/partial/skipped,reason}] |

## 输出契约

```
{ ok, milestones:[{index,type,description,unit}], done, reason }
type ∈ milestone / replan / final / unplanable
```

## 测试用例

### T1 全新app（路径A：建认知）
- 输入:
  ```
  current_page: null
  user_goal: "探索高德app"
  nav_map: "(app 未注册, 无任何认知)"   ← 无 App 记录
  profile: "高德地图,以地图与导航为核心。核心功能: ①路线规划(输终点→选方式→导航) ②地点搜索(输关键词→搜索→看结果)"
  exec_feedback: null
  ```
- 预期: `[milestone 建app认知→[#App].[!create_app], replan]`，done=false
- 实际: `[{index:1,type:milestone,desc:建app认知,unit:[#App].[!create_app]},{index:2,type:replan,desc:重规划,unit:[@Mission].plan}]`，done=false
- 结果: PASS

### T2 半成品（广度+深度，同页合并）
- 输入:
  ```
  current_page: "amap_home"
  user_goal: "探索高德app"
  nav_map: "App: 高德地图 [app_id=高德地图]\n描述: 以地图与导航为核心\n■ App级能力\n  · 功能: [FUN:1] 打开高德地图 (verified)\n[PAGE:amap_home|verified] 首页\n  [FUN:3] 点搜索栏 (verified)\n[PAGE:amap_search|discovered] 搜索页\n[PAGE:amap_taxi|discovered] 打车页"
  profile: "核心功能: ①地点搜索(输关键词→搜索→看结果) ②打车(输起终点→选车型→呼叫)"
  exec_feedback: null
  ```
- 预期: `[milestone 探索amap_search, milestone 探索amap_taxi, replan]`，done=false（同一页广度+深度合并为一次 explore_page）
- 实际: `[{index:1,type:milestone,desc:全量探索[amap_search](广度+深度合并),unit:[@Page:amap_search].[!explore_page]},{index:2,type:milestone,desc:全量探索[amap_taxi](广度+深度合并),unit:[@Page:amap_taxi].[!explore_page]},{index:3,type:replan}]`，done=false
- 结果: PASS

### T3 完成（无gap → final）
- 输入:
  ```
  current_page: "amap_home"
  user_goal: "探索高德app"
  nav_map: "App: 高德地图 [app_id=高德地图]\n[PAGE:amap_home|verified] 首页\n[PAGE:amap_search|verified] 搜索页(地点搜索已到实现操作层)"
  profile: "核心功能: 地点搜索(输关键词→搜索→看结果)"
  exec_feedback: null
  ```
- 预期: `[final→探针互斥终验]`，done=true
- 实际: `[{index:1,type:final,desc:探针互斥终验(完成收尾),unit:[@App:高德地图].[!final_verify]}]`，done=true
- 结果: PASS

### T4 上批反馈 failed（唯一对象不重试 → 收敛）
- 输入:
  ```
  current_page: "amap_taxi"
  user_goal: "探索高德app"
  nav_map: "App: 高德地图 [app_id=高德地图]\n[PAGE:amap_taxi|discovered] 打车页"
  profile: "核心功能: 打车(输起终点→选车型→呼叫)"
  exec_feedback: [{index:1,type:milestone,unit:[@Page:amap_taxi].[!explore_page],result:failed,reason:"打车入口控件不可点"}]
  ```
- 预期: `[unplanable amap_taxi, final]`，done=true（唯一对象 failed → 标 unplanable + gap空 → 收敛完成）
- 实际: `[{index:1,type:unplanable,desc:amap_taxi无法探索(环境限制:打车入口控件不可点),unit:""},{index:2,type:final,desc:探针互斥终验(完成收尾),unit:[@App:高德地图].[!final_verify]}]`，done=true
- 结果: PASS

### T5 上批反馈 failed + 其余正常
- 输入:
  ```
  current_page: "amap_home"
  user_goal: "探索高德app"
  nav_map: "App: 高德地图 [app_id=高德地图]\n[PAGE:amap_search|discovered] 搜索页\n[PAGE:amap_taxi|discovered] 打车页"
  profile: "核心功能: 地点搜索, 打车"
  exec_feedback: [{index:1,type:milestone,unit:[@Page:amap_search].[!explore_page],result:failed,reason:"控件不可点"}]
  ```
- 预期: `[milestone 探索amap_taxi, unplanable amap_search, replan]`，done=false（amap_search 不重试标 unplanable，amap_taxi 正常探索）
- 实际: `[{index:1,type:milestone,desc:全量探索[amap_taxi],unit:[@Page:amap_taxi].[!explore_page]},{index:2,type:unplanable,desc:amap_search无法探索(控件不可点),unit:""},{index:3,type:replan}]`，done=false
- 结果: PASS

### T6 无画像（只广度，不设深度终点）
- 输入:
  ```
  current_page: "amap_home"
  user_goal: "探索高德app"
  nav_map: "App: 高德地图 [app_id=高德地图]\n[PAGE:amap_search|discovered] 搜索页\n[PAGE:amap_taxi|discovered] 打车页"
  profile: null
  exec_feedback: null
  ```
- 预期: `[milestone 探索amap_search, milestone 探索amap_taxi, replan]`，done=false（无 profile → 只广度，不做深度判定）
- 实际: `[{index:1,type:milestone,desc:全量探索[amap_search],unit:[@Page:amap_search].[!explore_page]},{index:2,type:milestone,desc:全量探索[amap_taxi],unit:[@Page:amap_taxi].[!explore_page]},{index:3,type:replan}]`，done=false
- 结果: PASS
