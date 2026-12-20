package io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.home

import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.RuntimeSnapshot
import org.autojs.plugin.debug.adapter.api.DebugAdapterContract
import java.util.Locale

/**
 * What the status page can tell about AutoJs6 (roadmap P4.1): installed or not, and its versionCode.
 * zh-CN: 状态页能得知的 AutoJs6 情况 (路线图 P4.1): 是否安装, 以及其 versionCode.
 */
internal data class HostPackage(val installed: Boolean, val versionCode: Long = 0L)

/**
 * The guidance the status page shows above everything else (roadmap P4.1, decision T146), in the order it checks
 * them. [NONE] means the listener runs with AutoJs6 connected.
 * zh-CN: 状态页置顶显示的引导 (路线图 P4.1, 决策 T146), 按检查顺序排列. [NONE] 表示监听在运行且 AutoJs6 已连接.
 */
internal enum class StatusProblem {
    HOST_MISSING,
    HOST_TOO_OLD,
    CONNECTING,
    SERVICE_OFF,
    USER_STOPPED,
    STARTING,
    FAILED,
    HOST_UNAVAILABLE,
    NONE,
}

/**
 * Whose background settings the "Keep it running" block describes (roadmap P7.2): HyperOS / MIUI restricts new apps by
 * default, ColorOS / OxygenOS has a separate "Auto launch" list besides the switches in App info.
 * zh-CN: "保持运行" 一栏按哪种系统的后台设置说明 (路线图 P7.2): HyperOS / MIUI 默认限制新装应用, ColorOS / OxygenOS 在应用信息页的开关之外还有一张
 * 单独的 "自动启动" 总表.
 */
internal enum class PhoneSystem { HYPEROS, COLOROS, OTHER }

/**
 * Pure rules of the status page (roadmap P4.1, decision T146), covered by the JVM tests.
 * zh-CN: 状态页的纯规则 (路线图 P4.1, 决策 T146), 由 JVM 测试覆盖.
 */
internal object StatusRules {

    fun problem(host: HostPackage, snapshot: RuntimeSnapshot?, requiredHostVersion: Long): StatusProblem = when {
        !host.installed -> StatusProblem.HOST_MISSING
        host.versionCode < requiredHostVersion -> StatusProblem.HOST_TOO_OLD
        snapshot == null -> StatusProblem.CONNECTING
        snapshot.state == DebugAdapterContract.STATE_RUNNING -> if (snapshot.hostAvailable) StatusProblem.NONE else StatusProblem.HOST_UNAVAILABLE
        snapshot.state == DebugAdapterContract.STATE_STARTING || snapshot.state == DebugAdapterContract.STATE_STOPPING -> StatusProblem.STARTING
        snapshot.state == DebugAdapterContract.STATE_FAILED -> StatusProblem.FAILED
        snapshot.lastErrorCode == DebugAdapterContract.REASON_USER_REQUEST -> StatusProblem.USER_STOPPED
        else -> StatusProblem.SERVICE_OFF
    }

    /**
     * The LAN endpoints (`host:port`) of a running listener; the loopback one is left out. The QR code shows one of them.
     * zh-CN: 运行中监听的局域网端点 (`主机:端口`); 不含回环端点. 二维码显示其中之一.
     */
    fun lanEndpoints(snapshot: RuntimeSnapshot?): List<String> =
        snapshot?.takeIf { it.isRunning }?.endpoints.orEmpty().filter { !it.startsWith("127.") && !it.startsWith("[") }

    /**
     * `adb forward` commands for the DAP port and, when the relay runs, the Node.js relay port.
     * zh-CN: DAP 端口的 `adb forward` 命令, 中继在运行时另加 Node.js 中继端口的命令.
     */
    fun adbForwardCommands(dapPort: Int, relayPort: Int): List<String> = buildList {
        if (dapPort > 0) add("adb forward tcp:$dapPort tcp:$dapPort")
        if (relayPort > 0) add("adb forward tcp:$relayPort tcp:$relayPort")
    }

    /**
     * Seconds left until a paused UI thread continues by itself, rounded up; null when it never does.
     * zh-CN: 暂停的界面线程距自动继续剩余的秒数 (向上取整); 不会自动继续时为 null.
     */
    fun secondsLeft(autoContinueAt: Long?, now: Long): Long? = autoContinueAt?.let { ((it - now).coerceAtLeast(0L) + 999L) / 1000L }

    /**
     * The system family by `Build.MANUFACTURER` and `Build.BRAND` (roadmap P7.2).
     * zh-CN: 按 `Build.MANUFACTURER` 与 `Build.BRAND` 判断的系统类别 (路线图 P7.2).
     */
    fun phoneSystem(manufacturer: String?, brand: String?): PhoneSystem {
        val names = listOfNotNull(manufacturer, brand).map { it.trim().lowercase(Locale.ROOT) }
        return when {
            names.any { it in XIAOMI_NAMES } -> PhoneSystem.HYPEROS
            names.any { it in OPPO_NAMES } -> PhoneSystem.COLOROS
            else -> PhoneSystem.OTHER
        }
    }

    private val XIAOMI_NAMES = setOf("xiaomi", "redmi", "poco")

    private val OPPO_NAMES = setOf("oppo", "oneplus", "realme")

}
