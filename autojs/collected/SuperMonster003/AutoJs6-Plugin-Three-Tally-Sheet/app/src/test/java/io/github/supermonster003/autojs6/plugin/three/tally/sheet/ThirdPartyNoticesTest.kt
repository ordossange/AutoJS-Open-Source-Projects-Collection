package io.github.supermonster003.autojs6.plugin.three.tally.sheet

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Keeps `THIRD_PARTY_NOTICES.md` in step with `locks/runtime-dependencies.lock`, `locks/poi-shaded-modules.lock` and
 * `locks/sods-shaded-modules.lock` (roadmap D26, D46, D244, P0.2, P6.2). Gradle's verifyRuntimeDependencyLock,
 * verifyPoiShadedModulesLock and verifySodsShadedModulesLock tie the locks to the resolved classpaths; this test ties
 * the generated notices to the locks, so `test` fails when the generator was not rerun.
 * zh-CN: 使 `THIRD_PARTY_NOTICES.md` 与 `locks/runtime-dependencies.lock`, `locks/poi-shaded-modules.lock` 及
 * `locks/sods-shaded-modules.lock` 同步 (路线图 D26, D46, D244, P0.2, P6.2). Gradle 的 verifyRuntimeDependencyLock,
 * verifyPoiShadedModulesLock 与 verifySodsShadedModulesLock 把锁与解析出的类路径绑定; 本测试把生成的声明与锁绑定,
 * 未重跑生成器时 `test` 失败.
 */
class ThirdPartyNoticesTest {

    private val runtime: Map<String, String> by lazy { LockFiles.read(RUNTIME_LOCK) - "format" }

    private val poiModules: Map<String, String> by lazy { LockFiles.read(POI_LOCK) - "format" }

    private val sodsModules: Map<String, String> by lazy { LockFiles.read(SODS_LOCK) - "format" }

    private val locked: List<Map<String, String>> get() = listOf(runtime, poiModules, sodsModules)

    private val notices: String by lazy { RepositoryFiles.text("THIRD_PARTY_NOTICES.md") }

    @Test
    fun `every locked artifact is listed once with its version`() {
        (runtime + poiModules + sodsModules).forEach { (coordinate, version) ->
            assertTrue("THIRD_PARTY_NOTICES.md must list $coordinate $version", notices.contains("| `$coordinate` | $version |"))
        }
        val coordinates = locked.flatMap { it.keys }
        assertEquals("the locks do not overlap", coordinates.size, coordinates.toSet().size)
        val listed = Regex("""^\| `([^`/]+:[^`]+)` \| """, RegexOption.MULTILINE).findAll(notices).map { it.groupValues[1] }.toList()
        assertEquals(coordinates.sorted(), listed.sorted())
        assertTrue(notices.contains("packages ${runtime.size} further Maven artifacts"))
        assertTrue(notices.contains("The ${poiModules.size} Maven modules below"))
    }

    @Test
    fun `the locks are sorted and hold release artifacts only`() {
        locked.forEach { lock ->
            assertEquals(lock.keys.sorted(), lock.keys.toList())
            lock.keys.forEach { coordinate ->
                assertFalse("$coordinate is a test or debug artifact", TEST_OR_DEBUG.any { coordinate.startsWith(it) })
                assertFalse("$coordinate: BOMs ship nothing", coordinate.endsWith("-bom"))
            }
        }
        assertTrue("the Compose native library dependency (roadmap D48)", runtime.containsKey("androidx.graphics:graphics-path"))
        assertTrue("POI lives only in the shaded jar (roadmap D26)", runtime.keys.none { it.startsWith("org.apache.poi:") })
        assertEquals("roadmap D26: Apache POI 5.5.1", "5.5.1", poiModules["org.apache.poi:poi"])
        assertEquals("5.5.1", poiModules["org.apache.poi:poi-ooxml"])
        assertEquals("roadmap D27: the Aalto XML StAX implementation", "1.3.3", poiModules["com.fasterxml:aalto-xml"])
        assertEquals("roadmap D233, D244: the SODS jar merges SODS only", mapOf("com.github.miachm.sods:SODS" to "1.10.1"), sodsModules)
    }

    @Test
    fun `the notices describe the shaded jar and the native libraries`() {
        assertTrue(notices.contains("## Apache POI and its dependencies"))
        assertTrue(notices.contains("`libs/poi-shaded-5.5.1.jar`"))
        assertTrue(notices.contains("relocated to `io.github.supermonster003.shaded.javax.xml.stream`"))
        assertTrue(notices.contains("CleanerUtil"))
        assertTrue(notices.contains("ZipArchiveEntry"))
        assertTrue(notices.contains("## Native libraries"))
        assertTrue(notices.contains("`libandroidx.graphics.path.so`"))
        assertTrue(notices.contains("`org.apache.logging.log4j:log4j-api` carries the following `NOTICE`"))
        assertTrue(notices.contains("## SODS"))
        assertTrue(notices.contains("`libs/sods-shaded-1.10.1.jar`"))
        assertTrue(notices.contains("rewritten to `io.github.supermonster003.shaded.javax.xml.stream`"))
    }

    private companion object {
        const val RUNTIME_LOCK = "locks/runtime-dependencies.lock"
        const val POI_LOCK = "locks/poi-shaded-modules.lock"
        const val SODS_LOCK = "locks/sods-shaded-modules.lock"
        val TEST_OR_DEBUG = listOf(
            "junit:", "org.hamcrest:", "androidx.test", "androidx.compose.ui:ui-test", "androidx.compose.ui:ui-tooling-android",
            "androidx.compose.ui:ui-tooling-data", "androidx.compose.ui:ui-tooling=",
        )
    }

}
