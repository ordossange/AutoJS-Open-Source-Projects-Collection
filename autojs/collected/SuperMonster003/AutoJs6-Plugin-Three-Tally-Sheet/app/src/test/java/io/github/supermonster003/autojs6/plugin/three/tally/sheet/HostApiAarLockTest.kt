package io.github.supermonster003.autojs6.plugin.three.tally.sheet

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.nio.file.Files
import java.util.zip.ZipFile

/**
 * The host API lock, the staged binaries and the human-readable records describe the same bytes (roadmap 5.5, P0.2).
 * Gradle enforces the lock and `libs/poi-shaded.sha256` during configuration; this test keeps `libs/README.md` and
 * `THIRD_PARTY_NOTICES.md` honest and pins the artifact set (`common-plugin-api`, `explorer-action-api`, the `xlsx-api`
 * of roadmap P1.1 and the POI jar of P0.1).
 * zh-CN: 宿主 API 锁文件, 暂存的二进制文件与人读记录描述同一份字节 (路线图 5.5 节, P0.2). Gradle 在配置阶段强制锁文件与
 * `libs/poi-shaded.sha256`; 本测试保证 `libs/README.md` 与 `THIRD_PARTY_NOTICES.md` 如实记录, 并固定产物集合
 * (`common-plugin-api`, `explorer-action-api`, 路线图 P1.1 的 `xlsx-api` 与 P0.1 的 POI jar).
 */
class HostApiAarLockTest {

    private val lock: Map<String, String> by lazy { LockFiles.read(HOST_LOCK) }

    private val ids: Set<String> get() = lock.keys.filter { it.endsWith(".file") }.map { it.removeSuffix(".file") }.toSet()

    private val poiShaded: Pair<String, String> by lazy { digestLine(POI_DIGEST, "poi-shaded") }

    private val sodsShaded: Pair<String, String> by lazy { digestLine(SODS_DIGEST, "sods-shaded") }

    private fun digestLine(path: String, module: String): Pair<String, String> {
        val line = RepositoryFiles.text(path).trim()
        assertTrue("$path holds one `<sha256>  <file>` line", line.matches(Regex("[0-9a-f]{64}  $module-[0-9.]+\\.jar")))
        return line.substringAfter("  ") to line.substringBefore("  ")
    }

    @Test
    fun `the lock lists the staged host AARs with matching digests`() {
        assertEquals(setOf("common-plugin-api", "explorer-action-api", "xlsx-api"), ids)
        assertEquals(setOf("format") + ids.flatMap { listOf("$it.file", "$it.sha256") }, lock.keys)
        ids.forEach { id ->
            val file = lock.getValue("$id.file")
            assertEquals("$id is staged under its module name", "$id.aar", file)
            assertEquals("$id: digest drifted from the lock", lock.getValue("$id.sha256"), LockFiles.sha256("libs/$file"))
        }
    }

    @Test
    fun `the POI jar matches its digest file`() {
        val (file, digest) = poiShaded
        assertEquals("roadmap D26: Apache POI 5.5.1", "poi-shaded-5.5.1.jar", file)
        assertEquals("$file: digest drifted from $POI_DIGEST", digest, LockFiles.sha256("libs/$file"))
    }

    @Test
    fun `the SODS jar matches its digest file`() {
        val (file, digest) = sodsShaded
        assertEquals("roadmap D233: SODS 1.10.1", "sods-shaded-1.10.1.jar", file)
        assertEquals("$file: digest drifted from $SODS_DIGEST", digest, LockFiles.sha256("libs/$file"))
    }

    @Test
    fun `libs holds exactly the locked host AARs and the POI jar`() {
        Files.list(RepositoryFiles.path("libs")).use { files ->
            val staged = files.map { it.fileName.toString() }.filter { it.endsWith(".aar") || it.endsWith(".jar") }.sorted().toList()
            assertEquals((ids.map { lock.getValue("$it.file") } + poiShaded.first + sodsShaded.first).sorted(), staged)
        }
    }

    @Test
    fun `the staged binaries are release bytecode without native code`() {
        ids.forEach { id ->
            val file = lock.getValue("$id.file")
            assertFalse("$id: debug AARs are not accepted", file.contains("debug"))
            val names = ZipFile(RepositoryFiles.path("libs/$file").toFile()).use { zip -> zip.entries().asSequence().map { it.name }.toList() }
            assertTrue("$id must contain classes.jar", "classes.jar" in names)
            assertTrue("$id must not ship native libraries (roadmap D48)", names.none { it.startsWith("jni/") })
        }
        val poiNames = ZipFile(RepositoryFiles.path("libs/${poiShaded.first}").toFile()).use { zip -> zip.entries().asSequence().map { it.name }.toList() }
        assertTrue("POI is pure Java (roadmap D48)", poiNames.none { it.endsWith(".so") })
        assertTrue("roadmap D27: the StAX API is relocated", poiNames.none { it.startsWith("javax/xml/stream/") })
        assertTrue(poiNames.any { it.startsWith("io/github/supermonster003/shaded/javax/xml/stream/") })
        val sodsNames = ZipFile(RepositoryFiles.path("libs/${sodsShaded.first}").toFile()).use { zip -> zip.entries().asSequence().map { it.name }.toList() }
        assertTrue("SODS is pure Java (roadmap D48)", sodsNames.none { it.endsWith(".so") })
        assertTrue("roadmap D244: the StAX classes come from the POI jar", sodsNames.none { it.startsWith("javax/") || it.startsWith("io/github/supermonster003/shaded/") })
        assertTrue(sodsNames.any { it.startsWith("com/github/miachm/sods/") })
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
        assertTrue("libs/README.md must describe ${poiShaded.first}", readme.contains("`${poiShaded.first}`"))
        assertTrue("THIRD_PARTY_NOTICES.md must name ${poiShaded.first}", notices.contains("`libs/${poiShaded.first}`"))
        assertTrue("libs/README.md must describe ${sodsShaded.first}", readme.contains("`${sodsShaded.first}`"))
        assertTrue("THIRD_PARTY_NOTICES.md must name ${sodsShaded.first}", notices.contains("`libs/${sodsShaded.first}`"))
    }

    @Test
    fun `xlsx-api is the P6_1 release recorded with its host commit`() {
        val lockText = RepositoryFiles.text(HOST_LOCK)
        val readme = RepositoryFiles.text("libs/README.md")
        assertFalse("the temporary stand-in was replaced", lockText.contains("TEMPORARY") || readme.contains("**temporary stand-in**"))
        assertTrue(lockText.contains("# xlsx-api: contract version 2 release from host commit $XLSX_API_HOST_COMMIT"))
        assertTrue(readme.contains("release build of host commit `$XLSX_API_HOST_COMMIT`"))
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
        const val POI_DIGEST = "libs/poi-shaded.sha256"
        const val SODS_DIGEST = "libs/sods-shaded.sha256"
        const val XLSX_API_HOST_COMMIT = "25b62ebdf"
    }

}
