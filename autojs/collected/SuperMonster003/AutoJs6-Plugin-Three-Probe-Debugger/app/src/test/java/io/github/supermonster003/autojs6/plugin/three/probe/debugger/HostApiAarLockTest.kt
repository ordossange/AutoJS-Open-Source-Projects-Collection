package io.github.supermonster003.autojs6.plugin.three.probe.debugger

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.nio.file.Files
import java.util.zip.ZipFile
import java.util.zip.ZipInputStream

/**
 * The host API lock, the staged binaries and the human-readable records describe the same bytes (roadmap P0.4, T40).
 * Gradle enforces the lock during configuration; this test keeps `libs/README.md` and `THIRD_PARTY_NOTICES.md` honest
 * and pins the artifact set: `common-plugin-api` and, since roadmap P2.1, `debug-adapter-api`, which replaced the
 * provisional AIDL copy of the app module.
 * zh-CN: 宿主 API 锁文件, 暂存的二进制文件与人读记录描述同一份字节 (路线图 P0.4, T40). Gradle 在配置阶段强制锁文件; 本测试保证
 * `libs/README.md` 与 `THIRD_PARTY_NOTICES.md` 如实记录, 并固定产物集合: `common-plugin-api`, 以及路线图 P2.1 起的
 * `debug-adapter-api` (它取代了 app 模块的临时 AIDL 副本).
 */
class HostApiAarLockTest {

    private val lock: Map<String, String> by lazy { LockFiles.read(HOST_LOCK) }

    private val ids: Set<String> get() = lock.keys.filter { it.endsWith(".file") }.map { it.removeSuffix(".file") }.toSet()

    @Test
    fun `the lock lists the staged host AARs with matching digests`() {
        assertEquals(setOf("common-plugin-api", "debug-adapter-api"), ids)
        assertEquals(setOf("format") + ids.flatMap { listOf("$it.file", "$it.sha256") }, lock.keys)
        assertEquals("1", lock.getValue("format"))
        ids.forEach { id ->
            val file = lock.getValue("$id.file")
            assertEquals("$id is staged under its module name", "$id.aar", file)
            assertEquals("$id: digest drifted from the lock", lock.getValue("$id.sha256"), LockFiles.sha256("libs/$file"))
        }
    }

    @Test
    fun `libs holds exactly the locked host AARs`() {
        Files.list(RepositoryFiles.path("libs")).use { files ->
            val staged = files.map { it.fileName.toString() }.filter { it.endsWith(".aar") || it.endsWith(".jar") }.sorted().toList()
            assertEquals(ids.map { lock.getValue("$it.file") }.sorted(), staged)
        }
    }

    @Test
    fun `the staged binaries are release bytecode without native code`() {
        ids.forEach { id ->
            val file = lock.getValue("$id.file")
            // AGP names debug outputs `<module>-debug.aar`; `debug-adapter-api` itself carries "debug" in its module name.
            // zh-CN: AGP 把 debug 产物命名为 `<module>-debug.aar`; `debug-adapter-api` 的模块名本身就含 "debug".
            assertFalse("$id: debug AARs are not accepted", file.endsWith("-debug.aar"))
            val names = ZipFile(RepositoryFiles.path("libs/$file").toFile()).use { zip -> zip.entries().asSequence().map { it.name }.toList() }
            assertTrue("$id must contain classes.jar", "classes.jar" in names)
            assertTrue("$id must not ship native libraries (roadmap T15)", names.none { it.startsWith("jni/") })
        }
    }

    @Test
    fun `the human-readable records repeat every locked binary`() {
        val readme = RepositoryFiles.text("libs/README.md")
        val notices = RepositoryFiles.text("THIRD_PARTY_NOTICES.md")
        ids.forEach { id ->
            val file = lock.getValue("$id.file")
            assertTrue("libs/README.md must describe $file", readme.contains("`$file`"))
            assertTrue("libs/README.md must repeat the digest of $id", readme.contains(lock.getValue("$id.sha256")))
            assertTrue("THIRD_PARTY_NOTICES.md must list $file", notices.contains("`libs/$file`"))
        }
    }

    @Test
    fun `debug-adapter-api replaced the provisional AIDL copy`() {
        val lockText = RepositoryFiles.text(HOST_LOCK)
        val readme = RepositoryFiles.text("libs/README.md")
        assertTrue(lockText.contains("# debug-adapter-api: contract version 1 release from host commit $DEBUG_ADAPTER_HOST_COMMIT"))
        assertTrue(readme.contains("host commit `$DEBUG_ADAPTER_HOST_COMMIT`"))
        // Roadmap T40: the AIDL now comes from the AAR only; a second copy in the app module would shadow it.
        // zh-CN: 路线图 T40: AIDL 只来自 AAR; app 模块里再放一份会遮蔽它.
        assertFalse("the provisional AIDL is gone", Files.exists(RepositoryFiles.path(PROVISIONAL_AIDL)))
        val names = ZipFile(RepositoryFiles.path("libs/debug-adapter-api.aar").toFile()).use { aar ->
            val classes = aar.getInputStream(aar.getEntry("classes.jar")).readBytes()
            ZipInputStream(classes.inputStream()).use { jar -> generateSequence { jar.nextEntry }.map { it.name }.toSet() }
        }
        CONTRACT_CLASSES.forEach { name ->
            assertTrue("debug-adapter-api.aar must carry $name", "org/autojs/plugin/debug/adapter/api/$name.class" in names)
        }
    }

    @Test
    fun `the build script reads the lock instead of listing files`() {
        val build = RepositoryFiles.text("app/build.gradle.kts")
        assertTrue(build.contains("readLock(\"locks/host-api-aars.lock\")"))
        assertTrue(build.contains("implementation(files(hostApiAars))"))
        assertFalse("no sibling repository paths", build.contains("../AutoJs6") || build.contains("flatDir"))
        assertFalse("no fileTree dependencies", build.contains("fileTree("))
        assertFalse("no mavenLocal()", RepositoryFiles.text("settings.gradle.kts").contains("mavenLocal(") || build.contains("mavenLocal("))
    }

    private companion object {
        const val HOST_LOCK = "locks/host-api-aars.lock"
        const val PROVISIONAL_AIDL = "app/src/main/aidl/org/autojs/plugin/debug/adapter/api"
        const val DEBUG_ADAPTER_HOST_COMMIT = "492836cb8"
        val CONTRACT_CLASSES = listOf(
            "IDebugAdapterPlugin", "IDebugAdapterSession", "IDebugAdapterCallback",
            "IDebugHostBroker", "IDebugHostCallback", "IDebugHostEventSink",
            "DebugAdapterContract", "DebugAdapterActions", "DebugAdapterIds", "DebugAdapterCapabilityKeys", "DebugAdapterFields",
        )
    }

}
