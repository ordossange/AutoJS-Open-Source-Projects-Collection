# OpenMobile Agent 0.4.2-alpha — 更新日志

- 悬浮机器人增加左右边缘吸附、暂停/继续、状态表情、独立流式对话面板及语音入口；保留旧任务操作、回复、下一条与五秒半透明。
- 新增前台语音识别 Activity、部分识别结果、文字确认与本地 TTS 逐句播报；麦克风权限仅主动请求。
- 新增图片编辑、相机单帧导入、选定图片本地 OCR 与 Android 14+ 默认关闭的单窗口 OCR 兜底。
- 新增 Chat Completions 标准 Function Calling 工具问答、本地时间工具、可配置 HTTPS JSON 搜索及独立只读工具并行调度。
- 保留既有包名、Room schema、Keystore 配置；隐私声明更新至 v5。
- 新增 15 项 host 断言，总计 36 项通过；记录了真实 host 微基准。
- 尚未完成 Gradle/Android 编译、APK、完整真机测试与性能基准。功能限制见 `TEST_REPORT_0.4.2.md`。
