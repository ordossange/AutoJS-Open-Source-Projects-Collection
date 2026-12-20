# command-catalog — DSL 命令索引

> 命令名 → 命令脚本 → 执行方式。DSL/Pi/web/cron 统一查此表定位命令（解决"路径不解析"）。
> 脚本实际位置：`src/py-work/scripte/<业务域>/<脚本>.py`（逻辑路径）。
> 返回契约统一：`{ok: true/false, data, error}`（stdout JSON）。

## 使用方式

```
DSL 方法: [!<命令> <子命令> <参数>]
  → 查本表拿脚本路径 + 子命令 → python <脚本> <子命令> <参数>
  → 解析 {ok, data, error}
```

## 命令清单

### cmd_meta（元信息, meta/）

| 命令 | 脚本路径 | 执行方式 |
|------|----------|----------|
| add-app | src/py-work/scripte/meta/cmd_meta.py | python src/py-work/scripte/meta/cmd_meta.py add-app |
| get-apps | src/py-work/scripte/meta/cmd_meta.py | python ... get-apps |
| get-app | src/py-work/scripte/meta/cmd_meta.py | python ... get-app |
| add-page | src/py-work/scripte/meta/cmd_meta.py | python ... add-page |
| get-page | src/py-work/scripte/meta/cmd_meta.py | python ... get-page |
| get-funs | src/py-work/scripte/meta/cmd_meta.py | python ... get-funs {fun_id\|page_id\|app} |
| add-fun | src/py-work/scripte/meta/cmd_meta.py | python ... add-fun |
| add-element | src/py-work/scripte/meta/cmd_meta.py | python ... add-element |
| get-elements | src/py-work/scripte/meta/cmd_meta.py | python ... get-elements |
| add-popup | src/py-work/scripte/meta/cmd_meta.py | python ... add-popup |
| get-popup | src/py-work/scripte/meta/cmd_meta.py | python ... get-popup |
| get-funs-by-popup | src/py-work/scripte/meta/cmd_meta.py | python ... get-funs-by-popup {popup_id} |
| get-nav-map | src/py-work/scripte/meta/cmd_meta.py | python ... get-nav-map |
| get-profile | src/py-work/scripte/meta/cmd_meta.py | python ... get-profile |
| set-profile | src/py-work/scripte/meta/cmd_meta.py | python ... set-profile |
| set-app-default-page | src/py-work/scripte/meta/cmd_meta.py | python ... set-app-default-page |
| set-app-desc | src/py-work/scripte/meta/cmd_meta.py | python ... set-app-desc |
| set-app-stage | src/py-work/scripte/meta/cmd_meta.py | python ... set-app-stage |
| set-explore-status | src/py-work/scripte/meta/cmd_meta.py | python ... set-explore-status |
| set-fun-test-status | src/py-work/scripte/meta/cmd_meta.py | python ... set-fun-test-status |
| set-probe | src/py-work/scripte/meta/cmd_meta.py | python ... set-probe |
| probe-plane | src/py-work/scripte/meta/cmd_meta.py | python ... probe-plane |
| probe-point | src/py-work/scripte/meta/cmd_meta.py | python ... probe-point |
| probe-popup-line | src/py-work/scripte/meta/cmd_meta.py | python ... probe-popup-line |

### cmd_action（设备操作, device/）

| 命令 | 脚本路径 | 执行方式 |
|------|----------|----------|
| submit | src/py-work/scripte/device/cmd_action.py | python ... submit |
| lock | src/py-work/scripte/device/cmd_action.py | python ... lock |
| unlock | src/py-work/scripte/device/cmd_action.py | python ... unlock |

### cmd_session（会话/过程, process/）

| 命令 | 脚本路径 | 执行方式 |
|------|----------|----------|
| create | src/py-work/scripte/process/cmd_session.py | python ... create |
| read | src/py-work/scripte/process/cmd_session.py | python ... read |
| write | src/py-work/scripte/process/cmd_session.py | python ... write |
| end | src/py-work/scripte/process/cmd_session.py | python ... end |
| issue-add | src/py-work/scripte/process/cmd_session.py | python ... issue-add |
| issue-get | src/py-work/scripte/process/cmd_session.py | python ... issue-get |
| issue-list | src/py-work/scripte/process/cmd_session.py | python ... issue-list |
| issue-update | src/py-work/scripte/process/cmd_session.py | python ... issue-update |
| issue-delete | src/py-work/scripte/process/cmd_session.py | python ... issue-delete |
| mission-add | src/py-work/scripte/process/cmd_session.py | python ... mission-add |
| mission-list | src/py-work/scripte/process/cmd_session.py | python ... mission-list |
| mission-update | src/py-work/scripte/process/cmd_session.py | python ... mission-update |
| plan-add | src/py-work/scripte/process/cmd_session.py | python ... plan-add |
| plan-list | src/py-work/scripte/process/cmd_session.py | python ... plan-list |
| plan-update | src/py-work/scripte/process/cmd_session.py | python ... plan-update |
| action-update | src/py-work/scripte/process/cmd_session.py | python ... action-update |
| action-add | src/py-work/scripte/process/cmd_session.py | python ... action-add |
| action-list | src/py-work/scripte/process/cmd_session.py | python ... action-list |

### cap_fun_execute（功能执行, fun_exec/）

| 命令 | 脚本路径 | 执行方式 |
|------|----------|----------|
| execute | src/py-work/scripte/fun_exec/cap_fun_execute.py | python ... {device_id} {fun_id} [owner_id] ['{args_json}']（⚠️ 实际无 `execute` 子命令，直接传 device+fun_id， 订正） |

### cmd_log（日志, log/）

| 命令 | 脚本路径 | 执行方式 |
|------|----------|----------|
| PLANNING | src/py-work/scripte/log/cmd_log.py | python ... |

### cmd_script（脚本管理, script/）

| 命令 | 脚本路径 | 执行方式 |
|------|----------|----------|
| create | src/py-work/scripte/script/cmd_script.py | python ... create {name} --app {app} [--type] [--content] |
| update | src/py-work/scripte/script/cmd_script.py | python ... update {name} --app {app} {field} {value} |
| get-path | src/py-work/scripte/script/cmd_script.py | python ... get-path {name} --app {app} |
| info | src/py-work/scripte/script/cmd_script.py | python ... info {name} --app {app} |
| list | src/py-work/scripte/script/cmd_script.py | python ... list |

### cmd_job（定时任务, job/）

| 命令 | 脚本路径 | 执行方式 |
|------|----------|----------|
| create | src/py-work/scripte/job/cmd_job.py | python ... create {name} {type} |
| publish | src/py-work/scripte/job/cmd_job.py | python ... publish {script_name} --app {app} [--job {job_id}] |
| list | src/py-work/scripte/job/cmd_job.py | python ... list |
| enable | src/py-work/scripte/job/cmd_job.py | python ... enable {job_id} |
| disable | src/py-work/scripte/job/cmd_job.py | python ... disable {job_id} |
| run | src/py-work/scripte/job/cmd_job.py | python ... run {job_id} |

## 执行方式说明

- 当前用 `python <脚本> <子命令> <参数>`（沿用旧式，脚本可独立运行）
- 后续 py-work 模块化后再切 `python -m`（业务需要时）
- 返回契约统一 `{ok, data, error}`

## 与 DSL 的桥接

```
agent/domain 方法: [!add-page {params}]   → 写子命令名
agent/infra/command-catalog.md           → 查脚本路径 + 执行方式
src/py-work/scripte/meta/cmd_meta.py add-page ... → 实际执行
```
