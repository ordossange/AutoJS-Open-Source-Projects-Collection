#pragma once

// ---- 编译期默认值（运行时可被模块目录下的 config.prop 覆盖）----

// 日志 tag（adb logcat -s ZygiskNodeInfo）
#define LOG_TAG "ZygiskNodeInfo"

// 模块内 agent dex 相对路径（运行时由 native 用 getModuleDir() 打开）
#define AGENT_DEX_NAME "agent/classes.dex"

// 运行时配置文件（相对模块目录），用户在此填写目标包名与端口
#define CONFIG_NAME "config.prop"

// agent Java 入口类（点分类名，随 agent 源码包名而定）
#define AGENT_ENTRY_CLASS "com.zygisknode.NodeAgent"

// 未在 config.prop 指定 port 时的默认端口
#define DEFAULT_PORT 28900
