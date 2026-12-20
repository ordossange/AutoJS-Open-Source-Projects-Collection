package io.github.supermonster003.autojs6.plugin.three.probe.debugger

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Keeps `THIRD_PARTY_NOTICES.md` in step with `locks/runtime-dependencies.lock` (roadmap P0.4, T15). Gradle's
 * verifyRuntimeDependencyLock ties the lock to the resolved release classpath; this test ties the generated notices to
 * the lock, so `test` fails when `.python/generate_third_party_notices.py` was not rerun.
 * zh-CN: 使 `THIRD_PARTY_NOTICES.md` 与 `locks/runtime-dependencies.lock` 同步 (路线图 P0.4, T15). Gradle 的
 * verifyRuntimeDependencyLock 把锁与解析出的 release 类路径绑定; 本测试把生成的声明与锁绑定, 未重跑生成器时 `test` 失败.
 */
class ThirdPartyNoticesTest {

    private val runtime: Map<String, String> by lazy { LockFiles.read(RUNTIME_LOCK) - "format" }

    private val notices: String by lazy { RepositoryFiles.text("THIRD_PARTY_NOTICES.md") }

    @Test
    fun `every locked artifact is listed once with its version`() {
        runtime.forEach { (coordinate, version) ->
            assertTrue("THIRD_PARTY_NOTICES.md must list $coordinate $version", notices.contains("| `$coordinate` | $version |"))
        }
        val listed = Regex("^[|] `([^`/]+:[^`]+)` [|] ", RegexOption.MULTILINE).findAll(notices).map { it.groupValues[1] }.toList()
        assertEquals(runtime.keys.sorted(), listed.sorted())
        assertTrue(notices.contains("packages ${runtime.size} Maven artifacts"))
    }

    @Test
    fun `the lock is sorted and holds release artifacts only`() {
        assertEquals(runtime.keys.sorted(), runtime.keys.toList())
        runtime.keys.forEach { coordinate ->
            assertFalse("$coordinate is a test or debug artifact", TEST_OR_DEBUG.any { coordinate.startsWith(it) })
            assertFalse("$coordinate: BOMs ship nothing", coordinate.endsWith("-bom"))
        }
        assertTrue("the Compose native library dependency (roadmap T15)", runtime.containsKey("androidx.graphics:graphics-path"))
        // Roadmap T14 picked the kotlinx codec (Q30); from roadmap P3.1 on it ships, the lsp4j candidate never does.
        // zh-CN: 路线图 T14 选定 kotlinx 编解码 (Q30); 路线图 P3.1 起它随包发布, lsp4j 候选始终不打包.
        assertTrue("the kotlinx JSON codec (roadmap T14)", runtime.containsKey("org.jetbrains.kotlinx:kotlinx-serialization-json-jvm"))
        assertTrue("no rejected codec library in the release lock", runtime.keys.none { coordinate -> REJECTED_CODEC.any { coordinate.startsWith(it) } })
    }

    @Test
    fun `the notices describe the host contract and the native libraries`() {
        assertTrue(notices.contains("## AutoJs6 host contract libraries"))
        assertTrue(notices.contains("`libs/common-plugin-api.aar`"))
        assertTrue(notices.contains("## Native libraries"))
        assertTrue(notices.contains("`libandroidx.graphics.path.so`"))
        assertTrue(notices.contains("-Pprobe.codecSpike=lsp4j|kotlinx"))
    }

    private companion object {
        const val RUNTIME_LOCK = "locks/runtime-dependencies.lock"
        val TEST_OR_DEBUG = listOf(
            "junit:", "org.hamcrest:", "androidx.test", "androidx.compose.ui:ui-test", "androidx.compose.ui:ui-tooling-android",
            "androidx.compose.ui:ui-tooling-data", "androidx.compose.ui:ui-tooling=", "org.json:",
        )
        // The lsp4j candidate of the codec comparison and its Gson dependency (roadmap P0.3, T14).
        // zh-CN: 编解码对比中的 lsp4j 候选及其 Gson 依赖 (路线图 P0.3, T14).
        val REJECTED_CODEC = listOf("org.eclipse.lsp4j:", "com.google.code.gson:")
    }

}
