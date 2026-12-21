package com.securitycenter.systemhelper.runtime.memory

import com.securitycenter.systemhelper.core.accessibility.AccessibilityService
import com.securitycenter.systemhelper.core.broadcast.Broadcast
import com.securitycenter.systemhelper.core.console.ConsoleImpl
import com.securitycenter.systemhelper.core.image.capture.ScreenCaptureFrames
import com.securitycenter.systemhelper.core.image.capture.ScreenCaptureSessions
import com.securitycenter.systemhelper.core.looper.LooperHelper
import com.securitycenter.systemhelper.core.plugin.bun.BunRuntimePluginClient
import com.securitycenter.systemhelper.core.web.WebSocket
import com.securitycenter.systemhelper.engine.HostEngines
import com.securitycenter.systemhelper.engine.NodeAudioRecordingService
import com.securitycenter.systemhelper.engine.NodeBridgeEngineDispatchService
import com.securitycenter.systemhelper.engine.NodeBridgeUiSessionStore
import com.securitycenter.systemhelper.engine.NodeDialogActivity
import com.securitycenter.systemhelper.engine.NodeJsRuntimePluginBridge
import com.securitycenter.systemhelper.engine.NodeJsRuntimePluginHost
import com.securitycenter.systemhelper.engine.RuntimeWebActionActivity
import com.securitycenter.systemhelper.engine.RuntimeWebFileAccess
import com.securitycenter.systemhelper.engine.RuntimeWebLocalDownloads
import com.securitycenter.systemhelper.engine.RuntimeWebMediaService
import com.securitycenter.systemhelper.engine.ScriptEngineService
import com.securitycenter.systemhelper.ui.enhancedfloaty.FloatyService

/**
 * Sizes of the process-wide registries that script runtimes add to (docs/memory/ROADMAP.md T7 / P4.2, appendix B.1), for the memory
 * gate: after a scenario every count must be back where it was at the end of its warm-ups, so an entry a finished script leaves
 * behind shows up even when it does not keep the runtime itself reachable.
 * zh-CN: 脚本运行时会写入的进程级注册表的大小 (docs/memory/ROADMAP.md T7 / P4.2, 附录 B.1), 供内存门禁使用: 场景结束后每项计数都必须回到预热结束时的值,
 * 因此已结束的脚本留下的条目即使没有让运行时本身保持可达也会被发现.
 */
object StaticRegistries {

    fun counts(): Map<String, Int> {
        val counts = linkedMapOf(
            "LooperHelper.loopers" to LooperHelper.size(),
            "FloatyService.windows" to FloatyService.windowCount(),
            "ConsoleImpl.showingConsoles" to ConsoleImpl.showingConsoleCount(),
            "WebSocket.instances" to WebSocket.instanceCount(),
            "Broadcast.emitters" to Broadcast.listenerCount(),
        )
        ScriptEngineService.getInstance()?.let { service ->
            counts["ScriptEngineService.executionListeners"] = service.globalScriptExecutionListenerCount
            counts["ScriptEngineService.lifecycleCallbacks"] = service.engineLifecycleCallbackCount
        }
        AccessibilityService.busCounts().forEach { (bus, count) -> counts["AccessibilityService.$bus"] = count }
        // The shared screen capture sessions (docs/screen-capture/ROADMAP.md T12): released with their last lease.
        // zh-CN: 共享屏幕捕获会话 (docs/screen-capture/ROADMAP.md T12): 随最后一个租约释放.
        counts["ScreenCaptureSessions.sessions"] = ScreenCaptureSessions.sessionCount()
        counts["ScreenCaptureSessions.leases"] = ScreenCaptureSessions.leaseCount()
        counts["ScreenCaptureSessions.pending"] = ScreenCaptureSessions.pendingCount()
        // The frames held open by the frame slots (docs/screen-capture/ROADMAP.md T22): closed with the session, or after an idle slot.
        // zh-CN: 帧槽保持打开的帧 (docs/screen-capture/ROADMAP.md T22): 随会话关闭, 或在帧槽空闲后关闭.
        counts["ScreenCaptureFrames.frames"] = ScreenCaptureFrames.frameCount()
        return counts
    }

    /**
     * Sizes of the process-wide tables of the plugin engine bridges (docs/memory-phase2/ROADMAP.md T1 (h)), kept apart from [counts]
     * so that the first gate judges what it always did. Node, the Bun / QuickJS connection pools (P2.2), the Lua Binder call lane
     * and the Python admission queue and long-running registry (P3).
     * zh-CN: 插件引擎桥接的进程级表的大小 (docs/memory-phase2/ROADMAP.md T1 (h)), 与 [counts] 分开, 使第一期门禁的判定保持不变.
     * 包含 Node, Bun / QuickJS 的连接池 (P2.2), Lua 的 Binder 调用通道, 以及 Python 的准入队列与长时运行登记表 (P3).
     */
    fun bridgeCounts(): Map<String, Int> {
        val counts = linkedMapOf(
            "NodeJsRuntimePluginHost.connectionPool" to NodeJsRuntimePluginHost.pooledConnectionCount(),
            "NodeJsRuntimePluginHost.executionRegistry" to NodeJsRuntimePluginHost.registeredExecutionCount(),
        )
        NodeJsRuntimePluginBridge.registryCounts().forEach { (name, count) -> counts["NodeJsRuntimePluginBridge.$name"] = count }
        counts["NodeBridgeUiSessionStore.sessions"] = NodeBridgeUiSessionStore.sessionCount()
        counts["NodeDialogActivity.sessions"] = NodeDialogActivity.sessions.size
        counts["RuntimeWebActionActivity.actions"] = RuntimeWebActionActivity.actionCount()
        counts["RuntimeWebFileAccess.grants"] = RuntimeWebFileAccess.grantCount()
        counts["RuntimeWebFileAccess.captures"] = RuntimeWebFileAccess.captureCount()
        counts["RuntimeWebLocalDownloads.active"] = RuntimeWebLocalDownloads.activeCount()
        counts["RuntimeWebMediaService.entries"] = RuntimeWebMediaService.entryCount()
        counts["NodeAudioRecordingService.entries"] = NodeAudioRecordingService.entryCount()
        counts["NodeBridgeEngineDispatchService.registeredExecutions"] = NodeBridgeEngineDispatchService.registeredExecutionCount()
        counts["BunRuntimePluginClient.connectionPool"] = BunRuntimePluginClient.pooledConnectionCount()
        // The QuickJS, Lua and Python Runtime clients are in the app flavor (P6.12, P6.23); it adds their tables.
        // zh-CN: QuickJS, Lua 与 Python Runtime 的客户端在 app 风味中 (P6.12, P6.23), 由它加入其表.
        HostEngines.delegate.addBridgeCounts(counts)
        return counts
    }
}
