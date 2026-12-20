# The host contract classes (PluginInfo and the AIDL stubs) cross the process boundary by name.
# zh-CN: 宿主契约类 (PluginInfo 与 AIDL 桩) 按类名跨进程传递.
-keep class org.autojs.plugin.** { *; }
-dontwarn kotlinx.parcelize.Parcelize
