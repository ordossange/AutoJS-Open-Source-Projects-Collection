---
name: autojs7-mcp
description: 通过已连接的 AutoJs7 MCP 操作或检查 Android 设备，包括界面、截图、脚本、文件和设备任务；也用于排查该服务的 MCP 连接。不要用于一般 Android 编程或其他 MCP 服务器。
---

# AutoJs7 MCP

使用客户端当前暴露的 AutoJs7 工具，不要假定安装本 skill 就已连接设备。若尚未连接，按需阅读 [连接参考](references/connection.md)；让用户从应用中获取地址和令牌，绝不要求用户在聊天中发送令牌。

## 调用流程

1. 确认任务指向哪台设备、预期变化和授权范围。优先用已连接的 `get_device_info`、`device_state` 或当前客户端的工具列表做只读检查；工具不可见时，先诊断连接，不假装调用成功。
2. 操作界面前，以 `dump_ui_tree` 观察当前页面，用 `ui_find` 定位稳定的文本、描述或控件 ID，再用 `ui_action`。视图树不可用的游戏、画布或视频界面，改用 `screenshot` 配合 `ocr_recognize`、`find_image` 或颜色工具；坐标点击前确认屏幕尺寸和目标位置。
3. 按任务选择最窄的专用工具：脚本用 `list_scripts` / `run_file` / `run_script` / `stop_script`；文件用 `file_list` / `file_read` 等；应用与设备状态用 `list_apps`、`get_current_activity`、`device_state`；日志和通知用 `read_log`、`read_notifications`。参数以实时工具 schema 为准，不照搬旧示例。
4. 对有副作用的调用核对目标与范围；执行后用只读工具或返回结果验证真实设备状态。失败时说明已完成与未完成的部分，不对可能已生效的写入或安装盲目重试。

## 权限与风险

- AutoJs7 服务会暴露全部已注册工具；代码中的风险分类不是服务器端权限拦截，客户端工具列表也不保证显示该分类。只在用户授权范围内操作设备、文件、应用和网络。
- `run_shell`、`shizuku`、`run_script`、`file_write`、`file_delete`、`install_app` 以及可修改数据的 `sqlite_query` 可产生重大或难以恢复的变化。明确目标、预期副作用及授权；删除、覆盖、提权和安装前尤其要核对路径、包名或命令。能用专用工具时不使用 Shell。
- 不在输出、日志、脚本、配置示例或仓库中泄露 Bearer Token。不要把局域网地址当作身份验证；仅在可信网络启用服务。
- `run_shell` 超时后服务会尝试结束进程树，但主动脱离的进程可能仍在运行；Shizuku 底层调用超时后，在旧调用真正结束前可能拒绝新调用。遇到这些情况先检查状态，不连续重试。

## 连接排查

先确认应用中 MCP 服务正在运行、客户端访问的是设备当前 IP 与 `/mcp`、令牌仍有效。HTTP 401 通常表示令牌缺失或错误；404 且已有会话 ID 时，重新初始化会话；405 可能是在对 `/mcp` 使用 GET。通知里的“已连接客户端”按已初始化且未过期的 MCP 会话计算，不是 TCP 连接数；单次探测或没有完成初始化的客户端可以显示为 0。进一步的握手和排错细节见 [连接参考](references/connection.md)。
