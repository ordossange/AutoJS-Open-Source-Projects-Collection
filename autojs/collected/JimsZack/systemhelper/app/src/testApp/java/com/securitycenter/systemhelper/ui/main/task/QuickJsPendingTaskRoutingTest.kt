package com.securitycenter.systemhelper.ui.main.task

import com.securitycenter.systemhelper.script.AutoFileSource
import com.securitycenter.systemhelper.script.JavaScriptSource
import com.securitycenter.systemhelper.timing.IntentTask
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

class QuickJsPendingTaskRoutingTest {

    @get:Rule
    val temporaryFolder = TemporaryFolder()

    @Test
    fun missingPendingTaskUsesTheQuickJsMarkerAsItsFailClosedFallback() {
        val script = temporaryFolder.root.resolve("missing.quickjs.mjs")
        val task = Task.PendingTask(null, IntentTask().apply { scriptPath = script.path })

        assertEquals(JavaScriptSource.ENGINE_QUICKJS, task.engineName)
    }

    @Test
    fun fallbackKeepsQuickJsBunNodeRhinoAndAutoRoutesDistinct() {
        assertEquals(
            JavaScriptSource.ENGINE_QUICKJS,
            Task.PendingTask.resolveFallbackEngineName("worker.QUICKJS.JS", null, null),
        )
        assertEquals(
            JavaScriptSource.ENGINE_QUICKJS,
            Task.PendingTask.resolveFallbackEngineName("worker.quickjs.mjs", null, null),
        )
        assertEquals(
            JavaScriptSource.ENGINE_BUN,
            Task.PendingTask.resolveFallbackEngineName("worker.bun.js", null, null),
        )
        assertEquals(
            JavaScriptSource.ENGINE_NODEJS,
            Task.PendingTask.resolveFallbackEngineName("worker.node.js", null, null),
        )
        assertEquals(
            JavaScriptSource.ENGINE,
            Task.PendingTask.resolveFallbackEngineName("worker.js", null, null),
        )
        assertEquals(
            AutoFileSource.ENGINE,
            Task.PendingTask.resolveFallbackEngineName("worker.auto", null, null),
        )
    }
}
