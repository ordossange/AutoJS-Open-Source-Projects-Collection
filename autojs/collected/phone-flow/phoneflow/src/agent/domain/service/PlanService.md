# 规划服务（PlanService）

## 类声明
[#PlanService]

## 键与聚合
- 键: 无（服务能力聚合）
- 角色: **通用规划引擎（唯一规划器）** —— 读 mode 配置执行目标分解，产出里程碑
- 承载: [!plan] 唯一规划入口
- 规划职责: 归 PlanService 独占。Mission/Session 等过程对象**不规划**，只做过程记录。
- mode 配置: 见 `src/agent/domain/modes/`（schema.md 规范 + mode_execute/explore/generate/debug/verify）

> 定位：规划器读 mode 配置（业务字段 = 决策规则，capability = 唯一选择面），执行通用流程 S1-S5，产出里程碑并 plan-add 落库。业务扩展 = 新增 mode 配置，引擎零改动。

## 方法

### [!plan] 目标分解（唯一规划入口）
```
[#PlanService].[!plan {mode_config} {goal} {current_page?} {nav_map} {profile?} {exec_feedback?} > {ok, milestones, done, reason, final_success_condition?}]
```

- 作用：读 mode 配置，把目标分解为里程碑序列（{index, type, unit}），统一 plan-add 落库
- mode_config：`src/agent/domain/modes/mode_<id>.md`（规划器必须先载入对应配置）

**决策内核 S1-S5**（读 mode_config 业务字段执行）：
```
S1 目标建模（读 mode_config.goal_parser）:
   按规则解析 goal → 目标模型（终态条件 / 期望路径 / 认知范围 / 任务清单）
S2 期望路径 + 缺口（读 mode_config.expect_source）:
   目标终态 + 现状(current_page) + nav_map + profile → 推导期望路径 [hop1..hopN]
   沿路径逐 hop 查认知，归类缺口（L1-L6）:
     L1 app 无认知      → sub_explore_app
     L2 目标页不在      → sub_explore_page
     L3 路径不通        → 逐 hop sub_explore_page + 中间页
     L4 页在缺操作      → sub_explore_fun
     L5 有现成 fun     → funExecute
     L6 无法达成        → unplanable
   ⚠️ 路径起点鲁棒（强化点1）:
     current_page 是未知页（probe-line hits=0 但 app_hit=true）时:
       ① probe-plane 感知 → profile 判定功能归属
       ② 在目标路径上 → 继续；无关 → back 回已知页/打开回首页
     （app_open 不保证回首页——高德记住上次导航态，快路径必须带当前页确认）
S3 能力选择（查 mode_config.capability 清单，强制）:
   对每个 gap → 在 capability 清单内选执行单元（清单外能力不可选）
   里程碑 = {index, type=里程碑, unit=<能力调用+参数>}
   unit 内嵌 desc/path_goal/context/budget 等全部参数
S4 收敛判定（读 mode_config.convergence）:
   execute:  终态条件满足（success_condition 判定）
   explore:  gap 空 + verify_probes 独立里程碑通过
   终态未达但缺口空 → 补 replan 里程碑
S5 收尾（读 mode_config.final_action）:
   产出收尾里程碑（final_verify / finalize_report / 问题报告）
S6 落库:
   [!cmd_session.py plan-add {session_id} {index} "{unit}" {type} {target_page}] 批量写入
   → 返回 milestones（含 step_id 回填）
```

- **上下文装配**（缺省降级）：
  | 上下文 | 生效 | 降级 |
  |--------|------|------|
  | goal / nav_map | 必填 | — |
  | profile | 全程语义指引 | 空 → 按 nav_map 缺口判 |
  | current_page | 缺省 | 空 → 先 recognize_page_l1（执行态 L1；hit=miss/multi 显式升 L2） |
  | exec_feedback | 循环 | 空 → 不修正 |
  | mode_config | 必填 | 空 → 默认 mode_execute |

- **执行单元选择规则**（S3 反查表，来自 mode 配置 capability）：
  | gap | 选择执行单元 |
  |-----|-------------|
  | L1 | sub_explore_app |
  | L2 | sub_explore_page |
  | L3 | 逐 hop sub_explore_page（建中间页） |
  | L4 | sub_explore_fun（探索即执行，不二次 funExecute） |
  | L5 | funExecute（失败 → 候选重排 sub_explore_fun） |
  | L6 | unplanable |
  | path_extend | replan（建中间页后重规划） |
  | 认知变化 | replan |
  | 收尾 | 按 mode_config.final_action（final_verify / finalize_report / 问题报告） |

## 测试用例

> 文档黑盒测试：给定 mode 配置 + 算法②契约输入 → 按 S1-S5 执行 → 产出 milestones 与预期比对。
> 完整用例见 `src/py-work/tests/test_plan.md`。

| 分组 | 用例 | 验证点 |
|------|------|--------|
| E-execute | E1-E7 | 终态判定、快路径、缺操作/页/路径/app、终态未达→replan、unplanable |
| X-explore | X1-X6 | 建认知、广度+深度合并、final_verify 独立里程碑、feedback 修正、profile 降级 |
| G-generate | G1-G4 | 脚本生成流程、认知不足现场补、脚本修改、测试失败循环 |
| D-debug | D1-D5 | 定位问题、三类根因、修复发布 |
| M-混用 | M1 | 执行/探索能力混用序列（explore_fun + funExecute 交替） |
| C-上下文 | C1-C4 | profile 全程、exec_feedback、current_page、capability 绑定过滤 |
| B-边界 | B1-B3 | 空 nav_map、未知 mode、plan-add 幂等 |
