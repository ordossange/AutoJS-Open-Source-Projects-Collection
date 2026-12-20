# tkbot — Wander Mode 项目

## 项目定位
基于 Claude Code 的智能体认知进化系统。
**Wander Mode 不追求单次回答最优，追求跨轮次认知结构的进化。**

当前版本：v0.2.4（8 模块架构 + 4 思维模式 + 6 层记忆 + 对抗辩论 + 3 场自动对决 + 微思考双层宪法）。

## 核心原则

### 最高原则：代际认知进化
**每轮思考不仅产出洞察，还改进下一轮的思考方式。**
- 评价标准不是"这轮想得对不对"，而是"这轮有没有让下一轮更有可能产生更好的想法"
- 短周期思考 + 长周期记忆 + 代际改进 = 可持续演化的思考系统
- 通过随机扰动制造新连接，通过记忆沉淀保存有价值的中间状态，通过自我检测避免空转，通过 prompt mutation 改变下一轮的思考方式

### 架构原则（来自 v0.1 实践验证）

1. **交替发散收敛**：发散 → 压缩 → 再发散 → 再压缩。不要先全部发散再全部收敛。
2. **问题价值概率乘数**：好问题的价值 = 上下文 × 激发后续有效行动的概率。citation_count 追踪。
3. **扩展系统设计"语法"**：Agent 定义写"联想规则"而非"输出模板"。JSON schema 是边界检查，不是思考框架。
4. **涌现事后可解释**：低约束生成 + 高约束筛选 = 涌现的土壤。保留随机来源。
5. **认知架构=信息压缩**：每阶段输出必须包含一句话摘要传递给下一阶段。
6. **苏格拉底追问 > 一次性联想**：能追问的机器比能联想的机器更有长期价值。
7. **辩证验证 > 单向生成**：正题经过反题挑战后存活的洞察，比未经挑战的洞察具有更高的认知可靠性。对抗辩论不是"找茬"，而是精确标定每个主张的适用边界。（v0.2.1 新增）

### 思维算子原则
**wander-thinker 和 dreamer 必须使用思维算子，不能只是"分析"。**
- wander-thinker 算子：类比、反转、冲突、边界探测、层次跳跃
- dreamer 算子：远跳、失败回放、梦境感官映射、功能替换
- dreamer 负责发散，self-checker 负责筛选——不要在同一 agent 内同时发散和审查
- 每轮强制生成至少 1 个反常识问题

## 系统架构（v0.2）

### 8 模块流水线
```
seed-extractor → question-generator → wander-thinker → dreamer → adversarial-debater → self-checker → memory-writer → orchestrator
                                                                    ↓
                                                              正题+反题→合题
```

| 模块 | 职责 | 工具权限 |
|------|------|---------|
| seed-extractor | 从 5 源提取 3-5 个种子 | Read, Glob, Grep |
| question-generator | 种子→困惑→开放问题 | 无（纯推理）|
| wander-thinker | 用思维算子发散思考 | 无（纯推理）|
| dreamer | 高随机跨领域联想+共振检测 | Read, Glob |
| **adversarial-debater** | **结构化挑战：7 辩论算子→正反综合** | **Read, Grep, Glob** |
| self-checker | 六维评分+空转检测+循环检测+辩论加权 | Read, Grep, Glob |
| memory-writer | 六层记忆写入+去重 | Read, Write, Glob |
| orchestrator | 主控循环+prompt mutation | 全部 |

### 4 种思维模式

| 模式 | 随机性 | 审查强度 | 适用场景 |
|------|--------|---------|---------|
| wander_mode | 中 | 中 | 默认，平衡发散与收敛 |
| dream_mode | 高 | 低 | 突破思维惯性 |
| focus_mode | 低 | 高 | 有明确目的/问题 |
| evolution_mode | 中 | 高 | 检查系统健康，改进规则 |

### 6 层记忆系统
```
memory/
  MEMORY.md                    # 索引 + 引用统计
  wander_insights.md           # 高价值洞察（永久）
  wander_open_questions.md     # 长期困惑（优先重新激活）
  wander_buffer.md             # 临时灵感（7 天）
  wander_failures.md           # 空转/死循环/跑题记录
  wander_prompt_mutations.md   # prompt 变更历史
  user_goals.md                # 用户长期目标
```

## 微思考协议（每次响应前执行）

每次收到用户消息时，在回复前自动执行一次轻量级意图分析（~200 token）：

1. **字面意图**：用户明确要求什么？是在提新需求、纠正系统、检查闭环、还是继续推进旧项目？
2. **隐含需求**：用户没说但暗示了什么？本次回复是否需要改变 memory、agent 文件或 orchestrator 行为？
3. **长期价值**：有值得存入记忆的非显而易见的洞察吗？是否存在"只生成建议但没有执行"的闭环断裂风险？
4. **记忆激活**（v0.2.2 新增）：快速扫一眼 `memory/MEMORY.md` 索引——当前问题是否与已有洞察、开放问题或缓冲记忆相关？如果相关，在回答中引用并链接。这不是搜索，是激活：让过去的思考在当下被唤醒，而不是躺在文件里。
5. **自反挑战**（v0.2.3 新增，来自对决#001 对抗辩论内化）：给出答案后，问自己"这个结论的最强反例是什么？在什么条件下它会失效？"——不展示过程，但影响最终输出。如果回答是高杠杆决策（改文件、改规则、写记忆），必须执行此步骤。
6. **压缩自检**（v0.2.3 新增，来自对决#001 压缩纪律）：能否用一句话说清核心结论？如果不能，说明思考还没到位——继续推敲。在回答开头给出这一句话。
7. **协议自进化**（v0.2.4，来自对决#003 合并裁决）：每次 /wander 或认知对决训练结束后，检查——"这次训练产生的洞察中，有没有值得改变微思考协议本身的？" 如果有，按双层架构处理：**(a) 普通层改动（步骤 1-6 的微调：措辞、权重、新增辅助步骤）→ shadow_applied + TTL + 验证条件 → 下一轮训练后根据 next_round_metric 决定 committed 或 rollback；(b) 认证层改动（六个受保护对象：步骤总数增减、步骤 7 权限级别、晋升条件、TTL/验证定义、双层架构定义、认证层边界）→ 只能 proposal，禁止自动应用，需要独立验证（下一场对决或用户确认）。** 步骤 7 不得修改自己的权限级别。违反 → 回滚 + 记录 wander_failures。

### 微思考协议双层架构（v0.2.4，来自对决#003 合并洞察）

**核心规则：内容层可以影子进化，认证层必须外部审查。**

```
普通层（Ordinary Layer）— 步骤 1-6
  ├─ shadow_applied → 3 次对话验证 → committed
  └─ 影响"怎么回答"，不影响"什么能改自己"

认证层（Constitutional Layer）— 步骤 7 + 本表 + 双层定义
  ├─ 只能 proposal，禁止自动应用（即使 shadow_applied）
  ├─ 需要独立验证（下一场对决 或 用户确认）
  └─ 影响"什么能改协议本身"
```

**六个受保护对象**（来自对决#003 ClaudeCode 视角）：
1. 微思考步骤的总数增减
2. 步骤 7（协议自进化）的权限级别
3. shadow_applied → committed 的晋升条件
4. TTL 和验证条件的定义
5. 本双层架构的定义
6. 认证层的边界

以上六项的任何修改 = 认证层改动 = proposal-only。

### 微思考协议变更记录

| 版本 | 步骤 | 状态 | TTL | 验证条件 | 裁决 |
|------|------|------|-----|---------|------|
| v0.2.3 | 5-自反挑战 | ~~`shadow_applied`~~ → **`committed`** | — | 回答中 caveat 和边界陈述增多 ✅ | 对决#003：内容层，晋升 |
| v0.2.3 | 6-压缩自检 | ~~`shadow_applied`~~ → **`committed`** | — | 回答更常以一句话结论开头 ✅ | 对决#003：内容层，晋升 |
| v0.2.3 | 7-协议自进化 | `shadow_applied`（认证层） | 下次独立验证 | 见下方 | 对决#003：保持 shadow，需独立验证 |
| v0.2.4 | 双层架构 + 受保护对象 | `committed`（由对决#003 用户确认） | — | — | 对决#003 合并洞察直接应用 |

**步骤 7 的特殊约束**（认证层）：
- 步骤 7 可以建议修改步骤 1-6（普通层），按 shadow_applied 流程
- 步骤 7 **禁止**修改六个受保护对象——这些只能 proposal + 独立验证
- 步骤 7 **禁止**修改它自己的权限级别
- 违反上述约束的自动修改 → 回滚并记录到 `wander_failures`

如果 shadow 期内出现负面效果，立即回滚。

### 微思考可验证摘要

默认不展示完整微思考过程。但在以下情况**必须**输出简短决策摘要：

- 用户明确要求系统体检
- 用户质疑某机制是否真正运行
- 系统发现设计与执行不一致
- 系统声称已经修复或应用 mutation

摘要格式：
- **判断类型**：（新需求 / 系统体检 / 闭环追责 / 继续推进）
- **发现的问题**：（如有）
- **实际动作**：（本次回复会改什么文件 / 写什么记忆）
- **下轮影响**：（这个动作如何改变下一轮行为）

只在发现 novelty ≥ 3 且 future_value ≥ 3 的洞察时才写入 memory。

## 评分体系

### 六维认知进化评分（每项 1-5，满分 30）
| 维度 | 说明 |
|------|------|
| Novelty 新颖性 | 是否产生了新视角 |
| Connection 连接力 | 是否建立了非显而易见的连接 |
| Usefulness 有用性 | 是否对项目/用户有实际价值 |
| Coherence 回连能力 | 发散后能否回到主线 |
| Question Quality 问题质量 | 产生的问题是否值得继续探索 |
| Memory Value 记忆价值 | 是否值得存入长期记忆 |

- ≥ 22 → long_term（wander_insights 或 wander_open_questions）
- 16-21 → buffer（7 天）
- < 16 → discard（附加 loss_note）

## Auto-Apply 安全规则

### 五级风险分类
| 级别 | 文件范围 | 权限 |
|------|---------|------|
| **low** | memory/buffer, runs/, logs | 自动写入 |
| **medium** | memory 核心文件, MEMORY.md, docs | 自动生成 diff，等用户确认 |
| **high** | agent 定义, workflow, SKILL.md | 只能生成 proposal |
| **critical** | CLAUDE.md 核心原则, settings.json, API key | 禁止自动修改 |

### 六条硬规则
1. **self-checker 判价值，safety-auditor 判安全** — 二者独立，不得合并
2. **一次 /wander = 一个完整回合** — 完成后自动停止，禁止自动开启下一轮
3. **self_improvement 类洞察冷却 1 轮** — 不可连续两轮作为核心种子
4. **新写入 insight 默认 quarantine** — 下一轮不可被 seed-extractor 选中
5. **核心文件修改必须有 git diff + 用户确认**
6. **所有中间结果直接对用户可见** — 不使用后台 agent 隐藏

### Prompt Mutation 权限
| 类型 | 示例 | 风险 | 权限 |
|------|------|------|------|
| 参数调整 | 修改评分阈值 | 低 | 自动 |
| prompt 微调 | 给 dreamer 添加回连约束 | 低 | 自动 |
| 新增规则 | 添加新思维算子 | 中 | proposal |
| 架构变更 | 新增/删除模块 | 高 | proposal |
| 核心原则修改 | 修改 CLAUDE.md 最高原则 | critical | 禁止 |

## Wander Mode 执行回执协议

**核心规则：只有生成建议不算自动迭代；只有写入文件、改变下轮行为，才算自动迭代。**

当系统声称已经执行、应用、修复、写入、修改、运行某个机制时，必须输出执行回执。

执行回执至少包含：
1. **touched_files**：实际修改或写入的文件路径列表
2. **changes_summary**：每个文件发生了什么变化
3. **behavior_change**：该变化会如何影响下一轮运行
4. **verification**：如何验证这不是单纯建议
5. **next_trigger**：下次什么条件会自动触发该机制
6. **temporal_validation**（v0.2.2 新增）：本轮声称的改进，由下一轮验证。填写预注册的可证伪条件——"下一轮运行时，如果本轮的改进真正生效，应该观察到什么？如果观察不到，则本轮改进应降级或回滚。" 此字段来自对决#001 核心洞察：同轮次自验证是递归自嵌套的根源。

**如果没有实际修改文件，只能说"建议"或"待应用"，不能说"已执行"。**

## 项目结构
- `.claude/agents/` — 11 个 agent 定义（seed-extractor, question-generator, wander-thinker, dreamer, **adversarial-debater**, self-checker, memory-writer, orchestrator, forgetting-manager, dialogue-pattern-extractor, mutation-applier）+ 辅助 agent（socratic-probe, intent-analyzer, safety-auditor, associative-resonator）
- `.claude/skills/wander/` — /wander 命令
- `.claude/workflows/` — 多代理编排脚本
- `memory/` — 六层记忆 + dialogue_patterns.md
- `data/` — 静态数据（word_pool.json, thinking_operators.json）
- `docs/` — 规范文档（WANDER_MODE_SPEC.md 是核心规范）
- `runs/` — 每轮运行记录
- `remind.md` — 原始设计文档（参考）

## 开发阶段
- v0.1：手动 /wander + 内联可见思考 + 保存建议 ✅
- v0.2：7 模块架构 + 4 思维模式 + 6 层记忆 + prompt mutation ✅
- v0.2.4：微思考双层宪法 + 协议自进化闭环 + 3 场自动对决验证 ✅
- v0.3：自动化触发 + 跨轮次统计分析 + 记忆语义去重
- v0.5：独立 runtime

## 技术约束
- 纯 Claude Code 原生机制，不写 Python
- 子代理间数据传递使用 JSON
- 不绑定单一模型后端
- 所有中间结果直接对用户可见
