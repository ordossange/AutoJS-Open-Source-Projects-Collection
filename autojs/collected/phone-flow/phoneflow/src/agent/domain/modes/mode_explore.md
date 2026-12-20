# mode_explore 配置 — 探索业务

## 一、基本信息

```yaml
id: explore
label: 探索业务（认识范围）
目标语义: 系统性建立目标范围内 App 的认知（结果不可直接判定，探完才知道）
```

## 二、业务字段

### goal_parser（S1 目标建模）
```
输入: goal（如"探索高德地图"）
解析规则: 提取"要认识的业务范围" → 认知范围 + profile 边界
示例:
  goal="探索高德地图" → 认知范围: 高德全部核心功能（搜索/导航/打车/...）
  goal="认识导航功能" → 认知范围: 导航相关页/操作
产出: {认知范围, 探索边界}
```

### expect_source（S2 期望认知来源）
```
type: profile 展开的认知全貌（能力链主干 + 广度页 + 深度操作）
口径: 长期目标 → 现状+反馈 → 差异(gap) → 本阶段目标 → 里程碑
gap 维度: 能力链补齐 / 广度 / 深度 / 新对象 / 合并 / 反馈修正
输入: current_page + nav_map（认知现状）+ profile（先验边界）+ exec_feedback（反馈修正）
```

### convergence（S4 收敛判定）
```
done 判定: 认知 gap 空（无新缺口） + verify_probes 独立里程碑通过（final_verify 探针互验）
  例: 无待探索页 + 全页探针互斥 ✓ → done=true
附加: replan 循环检测 gap（每批探索后重规划，直到无新缺口）
```

### final_action（S5 收尾）
```
action: final_verify（全量探针互验）→ final（汇报探索了哪些对象/发现哪些元信息/哪些 broken）
```

## 三、capability（本模式可派发执行单元，规划器唯一选择面）

> S3 能力选择：gap → 查下表选单元。清单外能力不出现、不可选。

### 3.1 建认知（生产）类

| 能力 | 作用（做什么） | 调用签名 + 实例 | 触发缺口 | 产出 / 完成判定 |
|------|--------------|----------------|---------|----------------|
| explore_app | 建 app 认知（身份/画像/首页/弹窗/open/close fun） | `[#App].[!create_app device app_name profile]`<br>例: `[#App].[!create_app device=test0 app_name=高德地图 profile="以地图与导航为核心"]` | L1 app 无认知 | `{app_id, home_page_id}` |
| explore_page | 全量探索页（建页+元素+识别候选+多fun+验证+标状态） | `[#ExploreService].[!explore_page device app page]`<br>例: `[!explore_page test0 高德地图 amap_search]` | L2 目标页不在/未探全（广度+深度合并） | `{page_id, page_funs}` |
| explore_fun | 建 fun（业务设计→生成脚本→执行验证→落库），**探索过程即执行** | `[#Fun].[!create_fun device app page desc ref_element]`<br>例: `[#Fun].[!create_fun device=test0 app=高德地图 page=amap_home desc="点路线进路线规划页" ref_element=grid_路线]` | L4 页在缺操作 | `{fun_id}`；验证通过即完成 |
| explore_popup | 检测/注册弹窗 + 建关闭 fun | `[#Popup].[!create_popup device app]`<br>例: `[!create_popup test0 高德地图]` | 弹窗未注册/遮挡 | `{popup_id}` |

### 3.2 收尾验证类

| 能力 | 作用（做什么） | 调用签名 + 实例 | 触发缺口 | 产出 / 完成判定 |
|------|--------------|----------------|---------|----------------|
| final_verify | 全量探针互验终验（遍历所有页+每页probe-line，验证互斥） | `[#ExploreService].[!final_verify device app]`<br>例: `[!final_verify test0 高德地图]` | 收敛收尾（verify_probes 独立里程碑） | `{ok, achieved, verified_pages, conflicts}` |

### 3.3 循环控制类

| 能力 | 作用（做什么） | 调用签名 + 实例 | 触发缺口 | 产出 / 完成判定 |
|------|--------------|----------------|---------|----------------|
| replan | 刷新 nav_map + 重规划剩余（认知变化后） | `[#App].[!get_nav_map app]` → `[#PlanService].[!plan ...]`<br>例: `[!get_nav_map 高德地图]` → 重新 plan | 每批探索后 / gap 未空 | 新 milestones |
| unplanable | 终止单个对象（无法探索，标 issue） | 返回 `{done=false, reason=环境限制}` | 对象无法探索（反馈 failed 不重试） | 标 unplanable + gap 空则收敛 |

## 四、执行编排（ExploreApp 如何用此配置）

```
[#ExploreApp].[!run {device} {app} {goal}]
  0. 预热: 读 INDEX.md + command-catalog.md
  1. 启动: session create + lock（失败 → 返回）
  2. 门禁: [!App].[!exists] + gen_profile 先验确认 → 确认后继续
  3. 规划: 载入 mode_explore 配置 → [!plan {mode_explore} {goal} {current_page} {nav_map} {profile} {exec_feedback}]
     → milestones: [{index, type, unit}]
  4. 循环: 逐里程碑按 unit 执行（S3 从本配置 capability 表查调用方法）
     - 认知变化 → replan（刷新 nav_map 重规划）
     - unplanable → 标 issue 继续
     - gap 空 → 收敛
  5. 收尾: verify_probes 独立里程碑（final_verify）→ unlock + 汇报
```

### 日志模块名约定（防漂移，2026-08-28 固化）

```
PLANNING            → 门禁/规划/收敛节点（goal/app/current_page/nav_map摘要/里程碑/gap/终验）
EXPLORE             → 探索/建认知节点（explore_app/page/fun/popup 入参+出参+关键子步骤）
DIAGNOSE-DECISION   → 异常/排查/决策依据（根因/方案/收敛依据）
复盘命令: grep -E "PLANNING|EXPLORE|DIAGNOSE-DECISION" logs/service.log
```

## 五、测试用例（本模式）

| # | 场景 | 输入 | 预期里程碑 |
|---|------|------|-----------|
| X1 | 全新 app（建认知） | nav_map 空 + profile | `[explore_app] → replan` |
| X2 | 半成品（广度+深度，同页合并） | discovered 页 | `[explore_page] × N → replan` |
| X3 | 完成（无 gap → 终验） | 全部 verified | `[final_verify]`（verify_probes 独立里程碑）|
| X4 | 上批 failed（唯一对象不重试 → 收敛） | feedback failed 唯一对象 | `[unplanable] → [final_verify]` |
| X5 | 上批 failed + 其余正常 | feedback failed 单对象 | `[explore_page 其余] + [unplanable 失败对象] + [replan]` |
| X6 | 无画像（只广度） | profile=null | `[explore_page] × discovered → replan`（不深度判定） |
