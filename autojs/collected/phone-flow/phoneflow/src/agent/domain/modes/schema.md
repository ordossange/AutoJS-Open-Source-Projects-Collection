# mode 配置规范（schema）

> mode = 业务 + 能力绑定。规划器（PlanService.plan）读 mode 配置执行通用流程 S1-S5。
> 业务字段是注入给 LLM 规划器的决策规则（不是代码读取的参数）；capability 是规划器 S3 唯一选择面（清单外能力不出现、不可选）。

## 一、配置结构

```markdown
id: string              # 唯一标识（execute/explore/generate/debug/verify/...）
label: string           # 业务类型说明（北极星）
goal_parser:            # S1 目标建模规则
expect_source:          # S2 期望认知来源
convergence:            # S4 收敛判定
final_action:           # S5 收尾动作
capability: [条目]       # S3 唯一选择面（每条契约卡）
```

## 二、字段含义

| 字段 | 规划器步骤 | 作用 | 示例 |
|------|-----------|------|------|
| `goal_parser` | S1 | 把 goal 解析成目标模型（终态条件 / 认知范围） | "提取要达到的终态状态" |
| `expect_source` | S2 | 定"期望认知"，与 nav_map 现状求差得缺口 | "达成终态的最短认知集" |
| `convergence` | S4 | 判断 done 与否的判据 | "终态条件满足" |
| `final_action` | S5 | 收尾动作 | "finalize_report" |
| `capability` | S3 | 可派发执行单元清单（含契约卡） | 见 §三 |

## 三、capability 契约卡格式（每条能力 6 字段）

| 字段 | 作用 | 规划器怎么用 |
|------|------|-------------|
| `name` | 能力名（与能力定义文档一致） | 识别 |
| `purpose` | 作用：解决什么业务问题 | 判断是否匹配当前缺口 |
| `call` | 调用签名（含全部入参） | 照着签名调用 |
| `example` | 调用实例（真实参数值） | 照着实例调用 |
| `trigger` | 触发缺口（gap_level / 业务场景） | S3 反查选择 |
| `output` | 产出 + 完成判定 | 判断调用成功 = 里程碑完成 |

## 四、缺口层级（S2 判定，全 mode 通用）

```
L1 app 无认知      → sub_explore_app
L2 目标页不在      → sub_explore_page
L3 路径不通        → 逐 hop sub_explore_page + 中间页
L4 页在缺操作      → sub_explore_fun
L5 有现成 fun     → funExecute（失败 → 候选重排）
L6 无法达成        → unplanable
```

## 五、路径（期望路径）

```
路径 = 从"现状"到"目标终态"的 hop 序列（每个 hop = 一个子状态/子操作）
推导: 规划器 S2（goal_parser + expect_source），目标 + 现状 + nav_map + profile → gap → 路径
落库: 路径 = 里程碑序列（session_plan_step），无新数据结构
推进: 沿路径逐 hop 执行（funExecute 快 / sub_explore_* 探索补）
⚠️ 路径起点鲁棒: 当前位置是未知页时先 probe-plane 判定归属，再决定继续或回已知页
预算: 探索预算（budget）默认 ≤3 候选/hop，换路径 replan ≤2 轮（可配置）
```

## 五、里程碑结构

```
milestone = {index, type, unit}
  index → plan-add step_index（落库）
  type  → milestone / replan / final / unplanable（落库）
  unit  → 执行单元完整引用 + 参数内嵌（desc/ref_element/target_page 全在 unit 调用里）
```

## 六、新增 mode 流程

1. 本目录新建 `mode_<id>.md`（按 schema 写业务字段 + capability 清单）
2. 从能力定义文档（service/*.md、object/*.md、capability/*.md）提取契约卡（不新造）
3. 架构文档同步（03/07）
4. test_plan.md 加该 mode 测试分组
