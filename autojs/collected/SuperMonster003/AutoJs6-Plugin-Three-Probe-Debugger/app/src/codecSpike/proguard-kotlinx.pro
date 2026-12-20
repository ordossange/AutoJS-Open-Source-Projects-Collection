# Keep rules of the kotlinx codec spike (roadmap P0.3, Q30); only `-Pprobe.codecSpike=kotlinx` builds read this file.
# The codec passes every serializer explicitly (`X.serializer()`), so the consumer rules that ship inside
# kotlinx-serialization-core cover the generated serializers and nothing else is kept.
# zh-CN: kotlinx 编解码 spike 的保留规则 (路线图 P0.3, Q30); 只有 `-Pprobe.codecSpike=kotlinx` 构建读取本文件. 编解码处处显式
# 传入序列化器 (`X.serializer()`), 生成的序列化器由 kotlinx-serialization-core 自带的消费者规则覆盖, 此外不保留任何类.

# HomeActivity loads the runner by name. zh-CN: HomeActivity 按类名加载入口.
-keep class io.github.supermonster003.autojs6.plugin.three.probe.debugger.spike.kotlinx.CodecSpikeRunner {
    public static java.lang.String run();
}
