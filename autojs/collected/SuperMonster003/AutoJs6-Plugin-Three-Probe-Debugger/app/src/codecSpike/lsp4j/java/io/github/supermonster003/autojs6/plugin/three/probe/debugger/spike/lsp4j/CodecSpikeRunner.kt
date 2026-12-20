package io.github.supermonster003.autojs6.plugin.three.probe.debugger.spike.lsp4j

import io.github.supermonster003.autojs6.plugin.three.probe.debugger.spike.SpikeReport

/**
 * Entry HomeActivity calls through reflection in a `-Pprobe.codecSpike=lsp4j` build (roadmap P0.3).
 * zh-CN: `-Pprobe.codecSpike=lsp4j` 构建中 HomeActivity 经反射调用的入口 (路线图 P0.3).
 */
object CodecSpikeRunner {

    @JvmStatic
    fun run(): String = SpikeReport.summarize("lsp4j") { Lsp4jRoundTrip.run() }

}
