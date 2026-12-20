# mode_execute 配置 — 执行业务

## 一、基本信息

```yaml
id: execute
label: 执行业务（达成目标）
目标语义: 把用户目标达成到终态状态（结果可判定）
```

## 二、业务字段

### goal_parser（S1 目标建模）
```
输入: goal（如"导航到公司"）
解析规则: 提取"要达到的终态状态" → 终态条件 + 沿 nav_map/profile 推导期望路径（hop 序列）
示例:
  goal="导航到公司" → 终态条件: page=导航中
  期望路径: [首页→路线规划页→方案页→导航中]（逐 hop 查认知）
  goal="领签到金币" → 终态条件: page=签到成功页 & text=领取成功
产出: {终态条件, 期望路径:[hop...], 子目标序列}
```

### expect_source（S2 期望路径推导）
```
type: 期望路径推导（定向补缺，不追求全量）
口径: 目标终态 + 现状 + nav_map + profile → 推导期望路径 [hop1..hopN]
     沿路径逐 hop 查认知，只补"达成终态"必需的认知（gap 归类 L1-L6）
输入: current_page + nav_map（认知现状）+ profile（语义指引，nav_map 不全时辅助）
⚠️ 路径起点鲁棒: current_page 是未知页（probe-line hits=0 但 app_hit=true）时:
   ① probe-plane 感知未知页内容 → 用 profile 判定功能归属
   ② 在目标路径上 → 继续；与目标无关 → back 回已知页/打开回首页
   （app_open 不保证回首页——高德会记住上次导航态，快路径规划必须带当前页确认）
```

### convergence（S4 收敛判定）
```
done 判定: 终态条件满足（success_condition 判定，外部可验证）
  例: page=导航中 → recognize_page_l1 确认在导航页（L1 信任；hit=miss/multi 显式升 L2） → done=true
附加: 终态未达但认知缺口空 → 继续 replan（补认知后再执行）
不检查: 认知完整度（够用即止，不做全量探针验证）
```

### final_action（S5 收尾）
```
action: finalize_report（汇报目标达成情况 + 遗留 issue）
```

## 三、capability（本模式可派发执行单元，规划器唯一选择面）

> S3 能力选择：gap → 查下表选单元。清单外能力不出现、不可选。

### 3.1 补认知（生产）类 — 带目标探索（sub_explore_*）

> 执行模式探索 = 闭合式寻路（沿目标路径，够用即止），与探索模式（开放扩散）区别见 。
> **探索即执行**：sub_explore_fun 验证通过即视为操作完成，不二次 funExecute。

| 能力 | 作用（做什么） | 调用签名 + 实例 | 触发缺口 | 产出 / 完成判定 |
|------|--------------|----------------|---------|----------------|
| sub_explore_app | 建 app 基础认知（带目标裁剪：身份/打开/关闭/首页/弹窗/探针，不建全量页内 fun） | `[#ExecuteService].[!sub_explore_app device app goal profile]`<br>例: `[!sub_explore_app test0 高德地图 "导航到公司" "地图导航"]` | L1 app 无认知 | `{app_id, home_page_id}` |
| sub_explore_page | 带目标探索页（到达目标页 + 建路径所需 fun；**新页即建**） | `[#ExecuteService].[!sub_explore_page device app path_goal context]`<br>例: `[!sub_explore_page test0 高德地图 "到达公交出行页" {...}]` | L2 目标页不在 / L3 路径不通 | `{page_id, page_funs}` |
| sub_explore_fun | 带目标建操作（探索循环：感知→判接近→候选枚举→试探→验证→回溯） | `[#ExecuteService].[!sub_explore_fun device app page path_goal context]`<br>例: `[!sub_explore_fun test0 高德地图 amap_home "找到首页搜索入口" {...}]` | L4 页在缺操作 | `{ok, reached, deposit, reason}` |
| sub_explore_popup | 处理挡路弹窗（检测→注册→建关闭 fun） | `[#ExecuteService].[!sub_explore_popup device app context]`<br>例: `[!sub_explore_popup test0 高德地图 {...}]` | 弹窗遮挡（含未注册盲检） | `{popup_id}` |

### 3.2 消费认知（执行）类

| 能力 | 作用（做什么） | 调用签名 + 实例 | 触发缺口 | 产出 / 完成判定 |
|------|--------------|----------------|---------|----------------|
| funExecute | 执行预设 fun（按 action 内置验证判断生效） | `[#ExecuteService].[!funExecute device fun_id owner]`<br>例: `[!funExecute test0 32 owner1]` | L5 有现成 fun | `{ok, data, error}`；ok=true 里程碑完成 |
| **候选重排** | funExecute 失败（verified 但失效）→ **先进 sub_explore_fun 候选重排**（页面上找更优候选），重排无更优才转 diagnose | funExecute → ok=false → `[!sub_explore_fun ...]` | verified 失效（不一致#1/#2） | 更优候选命中 或 转 ExceptionService |

### 3.3 循环控制类

| 能力 | 作用（做什么） | 调用签名 + 实例 | 触发缺口 | 产出 / 完成判定 |
|------|--------------|----------------|---------|----------------|
| replan | 刷新 nav_map + 重规划剩余里程碑（认知变化后） | `[#App].[!get_nav_map app]` → `[#PlanService].[!plan ...]`<br>例: `[!get_nav_map 高德地图]` → 重新 plan | 探索后认知大变 / 终态未达 / path_extend | 新 milestones |
| unplanable | 终止（无法达成，反馈用户） | 返回 `{ok=false, reason=...}` | L6 规划期无法达成 | 结束，进 finalize_report |

### 3.4 收尾类

| 能力 | 作用（做什么） | 调用签名 + 实例 | 触发缺口 | 产出 / 完成判定 |
|------|--------------|----------------|---------|----------------|
| finalize_report | 收尾汇报：目标达成/失败里程碑/遗留 issue/建议 | `[#ExecuteService].[!finalize_report session_id]`<br>例: `[!finalize_report session_783763234_58]` | 终态判定 | `{ok, report}` |

## 四、执行编排（ExecuteApp 如何用此配置）

```
[#ExecuteApp].[!run {device} {app} {goal}]
  0. 预热: 读 INDEX.md + command-catalog.md
  1. 启动: session create + lock（失败 → 返回）
  2. 规划: 载入 mode_execute 配置 → [!plan {mode_execute} {goal} {current_page} {nav_map} {profile}]
     → 期望路径推导 + milestones: [{index, type, unit}]
     ⚠️ 路径起点鲁棒: current_page 未知页时先 probe-plane 判定归属再推导
  3. 循环: 逐里程碑按 unit 执行（S3 从本配置 capability 表查调用方法）
     - sub_explore_* → ok=false:
       reason=path_extend → 建中间页 → replan
       reason=unreachable → replan 换路径（预算内 ≤2 轮）→ 预算耗尽/登录墙 → 收尾
     - funExecute → ok=false: 候选重排（sub_explore_fun）→ 无更优 → diagnose
  4. 终态判定: recognize_page_l1 确认终态条件（L1 信任；hit=miss/multi 显式升 L2）
  5. 收尾: unlock + finalize_report
```

## 五、测试用例（本模式）

> E8-E13 = 第一轮真实执行验证；E14-E19 = 第二轮验证点。

| # | 场景 | 输入 | 预期里程碑 |
|---|------|------|-----------|
| E1 | 有现成 fun（快路径） | nav_map 含目标操作 fun | `[funExecute]` |
| E2 | 缺操作（探索即执行） | 页在、缺目标操作 | `[sub_explore_fun]` |
| E3 | 目标页不在 | nav_map 无目标页 | `[sub_explore_page]` |
| E4 | 路径不通 | 当前页→目标页无链路 | 逐 hop sub_explore_page + 中间页 |
| E5 | app 无认知 | nav_map 空 | `[sub_explore_app]` |
| E6 | 终态未达 | 里程碑空但 recognize 未达终态 | `[replan]` 循环 |
| E7 | 无法达成 | 登录墙/环境限制 | `[unplanable] → finalize_report` |
| E8 | 目标页不在，带目标探索（T1 验证） | nav_map 无路线页 | `[sub_explore_page(到达路线页)] → 建页 → replan` |
| E9 | 页在缺操作，渐进试探（T2 验证） | 首页缺搜索入口 | `[sub_explore_fun(找搜索入口)]`（候选排序→试探→命中） |
| E10 | 偏离回溯换候选 | 候选A偏离→back→候选B | `[sub_explore_fun]` 回溯栈记录 |
| E11 | 候选穷尽→扩展路径 | 无直达边 | `{reason:path_extend}` → replan |
| E12 | 登录墙真不可达 | 所有入口弹登录墙 | `[sub_explore_fun]→unreachable → finalize_report` |
| E13 | 弹窗干扰 | 探索中 popup | `[sub_explore_popup] 关闭 → 恢复探索` |
| E14 | 候选重排（verified 失效） | fun 85 失败但页面有"去公司" | funExecute 失败 → `[sub_explore_fun 候选重排]` 发现更优 |
| E15 | 新页即建（未知页锚点） | 点搜索栏进未知搜索页 | 立即 `[create_page]` 建页，后续可识别 |
| E16 | 路径起点鲁棒（未知页起点） | app_open 回到搜索页 | probe-plane 判定归属 → 继续或回首页 |
| E17 | 弹窗盲检（未注册弹窗） | meta_popup 空但真实弹窗 | `[sub_explore_popup]` 盲检命中 → 注册+关闭 |
| E18 | 功能域扩展 | 公交出行页（含子功能+tab） | 逐子功能建页/建 fun + 互斥因子 |
| E19 | 可观察性 | 探索循环执行 | 每步候选/试探/判定落 action 记录，可复盘 |
