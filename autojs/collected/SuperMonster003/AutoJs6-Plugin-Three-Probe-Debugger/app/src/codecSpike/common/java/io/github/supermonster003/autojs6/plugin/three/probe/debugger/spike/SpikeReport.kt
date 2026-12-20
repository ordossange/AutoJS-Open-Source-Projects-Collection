package io.github.supermonster003.autojs6.plugin.three.probe.debugger.spike

/**
 * Runs one codec's round trip and renders the one-line summary that HomeActivity logs under `ProbeCodecSpike`: the
 * result, the failure count and timings, never message bodies. The first run is cold (class loading, reflection
 * caches); the warm figure is the mean of [WARM_RUNS] further runs.
 * zh-CN: 运行一种编解码的回环, 生成 HomeActivity 以 `ProbeCodecSpike` 记录的单行摘要: 结果, 失败数与耗时, 不含消息正文.
 * 首次运行是冷启动 (类加载, 反射缓存); 热运行数字是之后 [WARM_RUNS] 次运行的平均值.
 */
object SpikeReport {

    const val WARM_RUNS = 20

    class Run(val observed: RoundTripScenario.Observed, val wireBytes: Int)

    fun summarize(codec: String, roundTrip: () -> Run): String {
        val coldStart = System.nanoTime()
        val first = roundTrip()
        val coldMicros = (System.nanoTime() - coldStart) / 1_000
        val failures = RoundTripScenario.failures(first.observed)
        var warmMicros = 0L
        var warmFailures = 0
        repeat(WARM_RUNS) {
            val start = System.nanoTime()
            val run = roundTrip()
            warmMicros += (System.nanoTime() - start) / 1_000
            if (RoundTripScenario.failures(run.observed).isNotEmpty()) warmFailures++
        }
        val result = if (failures.isEmpty() && warmFailures == 0) "PASS" else "FAIL"
        return "codec=$codec result=$result failures=${failures.size} warmFailures=$warmFailures wireBytes=${first.wireBytes} " +
            "coldUs=$coldMicros warmMeanUs=${warmMicros / WARM_RUNS}" +
            failures.joinToString(separator = "") { " | $it" }
    }

}
