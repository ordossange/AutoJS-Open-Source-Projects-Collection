# Keep rules of the lsp4j codec spike (roadmap P0.3, Q30); only `-Pprobe.codecSpike=lsp4j` builds read this file.
# zh-CN: lsp4j 编解码 spike 的保留规则 (路线图 P0.3, Q30); 只有 `-Pprobe.codecSpike=lsp4j` 构建读取本文件.

# HomeActivity loads the runner by name. zh-CN: HomeActivity 按类名加载入口.
-keep class io.github.supermonster003.autojs6.plugin.three.probe.debugger.spike.lsp4j.CodecSpikeRunner {
    public static java.lang.String run();
}

# lsp4j finds the requests and notifications through the annotations of the service interfaces, calls the local service
# through reflection and talks to the remote side through a java.lang.reflect.Proxy of the remote interface.
# zh-CN: lsp4j 通过服务接口上的注解查找请求与通知, 经反射调用本地服务, 并通过远端接口的 java.lang.reflect.Proxy 与对端通信.
-keepattributes Signature, *Annotation*, InnerClasses, EnclosingMethod
-keep interface org.eclipse.lsp4j.debug.services.** { *; }
-keep class * implements org.eclipse.lsp4j.debug.services.IDebugProtocolServer { public *; }
-keep class * implements org.eclipse.lsp4j.debug.services.IDebugProtocolClient { public *; }

# Gson reads and writes every protocol type through its fields, picked at run time from the method signatures above;
# the JSON-RPC layer registers its type adapters reflectively as well.
# zh-CN: Gson 通过字段读写每个协议类型, 具体类型在运行时由上面的方法签名决定; JSON-RPC 层也以反射注册类型适配器.
-keep class org.eclipse.lsp4j.debug.** { *; }
-keep class org.eclipse.lsp4j.jsonrpc.** { *; }
-dontwarn org.eclipse.lsp4j.**
