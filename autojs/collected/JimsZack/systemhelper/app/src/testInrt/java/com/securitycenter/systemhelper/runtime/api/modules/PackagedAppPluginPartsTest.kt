package com.securitycenter.systemhelper.runtime.api.modules

import com.securitycenter.systemhelper.engine.NodeBridgePluginModules
import org.junit.Assert.assertSame
import org.junit.Assert.assertThrows
import org.junit.Test

/**
 * The plugin parts of `alarms`, `video` / `audio`, `files.batchRename` and `ai.agent` in the packaged app template (the inrt
 * flavor; docs/inrt-slim/ROADMAP.md D55, P6.26): no backend is registered for the Rhino modules
 * ([ScriptPluginBackends.PACKAGED_APP]) or the Node / Bun bridge ([NodeBridgePluginModules.PACKAGED_APP]), and neither the
 * plugin clients nor the Batch Rename API stub are on the class path.
 *
 * zh-CN: 打包应用模板 (inrt 风味; docs/inrt-slim/ROADMAP.md D55, P6.26) 中 `alarms`, `video` / `audio`, `files.batchRename` 与 `ai.agent` 的插件部分:
 * Rhino 模块 ([ScriptPluginBackends.PACKAGED_APP]) 与 Node / Bun 桥 ([NodeBridgePluginModules.PACKAGED_APP]) 都没有登记后端, 类路径上既没有插件客户端,
 * 也没有 Batch Rename 的 API 存根.
 *
 * Created by Claude (Opus 5.5) on Nov 27, 2026.
 */
class PackagedAppPluginPartsTest {

    @Test
    fun noPluginBackendIsRegistered() {
        assertSame(ScriptPluginBackends.PACKAGED_APP, ScriptPluginBackends.delegate)
        assertSame(NodeBridgePluginModules.PACKAGED_APP, NodeBridgePluginModules.delegate)
    }

    @Test
    fun thePluginClientsAreNotPackaged() {
        listOf(
            "com.securitycenter.systemhelper.runtime.api.modules.HostScriptPluginBackends",
            "com.securitycenter.systemhelper.runtime.api.modules.alarms.Alarms",
            "com.securitycenter.systemhelper.runtime.api.modules.mediastudio.Video",
            "com.securitycenter.systemhelper.runtime.api.modules.mediastudio.Audio",
            "com.securitycenter.systemhelper.runtime.api.modules.files.BatchRename",
            "com.securitycenter.systemhelper.runtime.api.modules.ai.AiAgentPlugin",
            "com.securitycenter.systemhelper.core.plugin.alarm.AlarmPluginHost",
            "com.securitycenter.systemhelper.core.plugin.mediastudio.MediaStudioPluginHost",
            "com.securitycenter.systemhelper.core.plugin.batchrename.BatchRenameJournalStore",
            "com.securitycenter.systemhelper.core.plugin.agent.ThreeStoveAgentPluginHost",
            "com.securitycenter.systemhelper.engine.RuntimeMediaStudioPluginProcessing",
            "com.securitycenter.systemhelper.engine.RuntimeBatchRenameBridge",
            "com.securitycenter.systemhelper.engine.RuntimeAgentPluginRuns",
            "org.autojs.plugin.batchrename.api.BatchRenameContract",
        ).forEach { name ->
            assertThrows(name, ClassNotFoundException::class.java) { Class.forName(name, false, javaClass.classLoader) }
        }
    }

}
