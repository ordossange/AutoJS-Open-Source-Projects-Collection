# DSL 类索引（类名 → 文件路径）

> 由 `system-operation-domain` 的 `[!update_dsl_index]` 生成/维护（归属 DocSpec:MODEL）。改类后手动调用刷新。
> 用法：engine 启动编排时先读本文件预热类位置；方法内 `[!类]` 引用时按此表定位文件 → 读类文件拿方法签名。

## 类索引

| 类 | 层级 | 文件 |
|----|------|------|
| [#ExecuteApp] | application | src/agent/domain/application/ExecuteApp.md |
| [#ExploreApp] | application | src/agent/domain/application/ExploreApp.md |
| [#PlanService] | service | src/agent/domain/service/PlanService.md |
| [#ExecuteService] | service | src/agent/domain/service/ExecuteService.md |
| [#ExploreService] | service | src/agent/domain/service/ExploreService.md |
| [#ProcessService] | service | src/agent/domain/service/ProcessService.md |
| [#ExceptionService] | service | src/agent/domain/service/ExceptionService.md |
| [#App] | object | src/agent/domain/model/object/App.md |
| [#Page] | object | src/agent/domain/model/object/Page.md |
| [#Fun] | object | src/agent/domain/model/object/Fun.md |
| [#Popup] | object | src/agent/domain/model/object/Popup.md |
| [#Session] | object | src/agent/domain/model/object/Session.md |
| [#Mission] | object | src/agent/domain/model/object/Mission.md |
| [#PlanStep] | object | src/agent/domain/model/object/PlanStep.md |
| [#StepAction] | object | src/agent/domain/model/object/StepAction.md |
| [#Issue] | object | src/agent/domain/model/object/Issue.md |
| [#Perception] | capability | src/agent/domain/model/capability/Perception.md |
| [#Recognition] | capability | src/agent/domain/model/capability/Recognition.md |
| [#Generation] | capability | src/agent/domain/model/capability/Generation.md |
| [#Judgment] | capability | src/agent/domain/model/capability/Judgment.md |

## 模式配置索引

> mode = 业务 + 能力绑定（schema.md 规范）。规划器读对应配置执行 S1-S5。

| mode | 文件 |
|------|------|
| schema 规范 | src/agent/domain/modes/schema.md |
| execute | src/agent/domain/modes/mode_execute.md |
| explore | src/agent/domain/modes/mode_explore.md |
| generate | src/agent/domain/modes/mode_generate.md |
| debug | src/agent/domain/modes/mode_debug.md |
| verify | src/agent/domain/modes/mode_verify.md |

## 命令索引

> 命令 `[!命令]` → 脚本路径，见 `src/agent/infra/command-catalog.md`（预热时读该文件，不在此复制）。
