package io.github.supermonster003.autojs6.plugin.three.probe.debugger.dap

import io.github.supermonster003.autojs6.plugin.three.probe.debugger.dap.DapSourcePaths.Entry
import org.autojs.plugin.debug.adapter.api.DebugAdapterContract as C
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Roadmap P3.4, decision T114: source paths between the client and the host broker.
 * zh-CN: 路线图 P3.4, 决策 T114: 客户端与宿主代理之间的源路径换算.
 */
class DapSourcePathsTest {

    @Test
    fun nothingMapsWithoutRootsOrEntries() {
        assertSame(DapSourcePaths.NONE, DapSourcePaths.of(null, null, emptyList()))
        // One root alone maps nothing. zh-CN: 只给一个根目录时不做映射.
        assertSame(DapSourcePaths.NONE, DapSourcePaths.of("D:/work", null, emptyList()))
        assertSame(DapSourcePaths.NONE, DapSourcePaths.of("", "/sdcard/Scripts", emptyList()))
        val none = DapSourcePaths.NONE
        assertTrue(none.isEmpty)
        assertNull(none.remoteOf("D:/work/a.js"))
        assertNull(none.localOf("/sdcard/Scripts/a.js", "a.js", C.SOURCE_ORIGIN_FILE))
        assertNull(none.localOf(null, "a.js", C.SOURCE_ORIGIN_REMOTE))
    }

    @Test
    fun windowsRootsIgnoreCaseAndSeparatorsAndKeepTheRelativeCase() {
        val paths = DapSourcePaths.of(win("C:", "work", "proj"), "/sdcard/Scripts/proj/", emptyList())
        assertEquals("/sdcard/Scripts/proj/lib/a.js", paths.remoteOf("c:/work/proj/lib/a.js"))
        assertEquals("/sdcard/Scripts/proj/Lib/A.js", paths.remoteOf(win("C:", "Work", "PROJ", "Lib", "A.js")))
        assertEquals("/sdcard/Scripts/proj", paths.remoteOf(win("C:", "work", "proj") + B))
        assertEquals("/sdcard/Scripts/proj/x.js", paths.remoteOf("C:/work//proj/x.js"))
        assertNull(paths.remoteOf("C:/work/project/a.js"))
        assertNull(paths.remoteOf("D:/work/proj/a.js"))
        // Back: the host's names use the primary storage; mapped paths use the separator of localRoot.
        // zh-CN: 反向: 宿主的源名使用主存储路径; 换回的路径沿用 localRoot 的分隔符.
        assertEquals(win("C:", "work", "proj", "lib", "a.js"), paths.localOf("/storage/emulated/0/Scripts/proj/lib/a.js", "a.js", C.SOURCE_ORIGIN_FILE))
        assertEquals(win("C:", "work", "proj", "a.js"), paths.localOf("/mnt/sdcard/Scripts/proj/a.js", "a.js", C.SOURCE_ORIGIN_FILE))
        assertEquals(win("C:", "work", "proj"), paths.localOf("/sdcard/Scripts/proj", "proj", C.SOURCE_ORIGIN_FILE))
        assertNull(paths.localOf("/storage/emulated/0/Scripts/other.js", "other.js", C.SOURCE_ORIGIN_FILE))
        // Device paths are case-sensitive. zh-CN: 设备路径区分大小写.
        assertNull(paths.localOf("/storage/emulated/0/scripts/proj/a.js", "a.js", C.SOURCE_ORIGIN_FILE))
        // A pathless source never maps through the roots. zh-CN: 没有路径的源不按根目录换算.
        assertNull(paths.localOf(null, "a.js", C.SOURCE_ORIGIN_REMOTE))
    }

    @Test
    fun posixRootsAreCaseSensitiveAndFollowTheDataAlias() {
        val paths = DapSourcePaths.of("/home/u/proj/", "/data/user/0/org.autojs.autojs6/files/proj", emptyList())
        assertEquals("/data/user/0/org.autojs.autojs6/files/proj/m.js", paths.remoteOf("/home/u/proj/m.js"))
        assertNull(paths.remoteOf("/home/U/proj/m.js"))
        assertEquals("/home/u/proj/sub/m.js", paths.localOf("/data/data/org.autojs.autojs6/files/proj/sub/m.js", "m.js", C.SOURCE_ORIGIN_FILE))
        assertEquals("/home/u/proj/m.js", paths.localOf("/data/user/0/org.autojs.autojs6/files/proj/m.js", "m.js", C.SOURCE_ORIGIN_FILE))
    }

    @Test
    fun aliasesFollowThePrimaryStorageOfTheUser() {
        val paths = DapSourcePaths.of("/w", "/storage/self/primary/Scripts", emptyList(), primaryStorage = "/storage/emulated/10/")
        assertEquals("/w/a.js", paths.localOf("/storage/emulated/10/Scripts/a.js", "a.js", C.SOURCE_ORIGIN_FILE))
        assertNull(paths.localOf("/storage/emulated/0/Scripts/a.js", "a.js", C.SOURCE_ORIGIN_FILE))
        val fallback = DapSourcePaths.of("/w", "/sdcard", emptyList(), primaryStorage = "relative")
        assertEquals("/w/a.js", fallback.localOf("/storage/emulated/0/a.js", "a.js", C.SOURCE_ORIGIN_FILE))
    }

    @Test
    fun uncRootsKeepTheirLeadingSeparators() {
        val paths = DapSourcePaths.of(B + B + "server" + B + "share" + B + "proj", "/sdcard/p", emptyList())
        assertEquals("/sdcard/p/a.js", paths.remoteOf("//server/share/proj/a.js"))
        assertNull(paths.remoteOf("/server/share/proj/a.js"))
        assertEquals(B + B + "server" + B + "share" + B + "proj" + B + "a.js", paths.localOf("/storage/emulated/0/p/a.js", "a.js", C.SOURCE_ORIGIN_FILE))
    }

    @Test
    fun entriesWinOverRootsInBothDirections() {
        val paths = DapSourcePaths.of(
            "D:/work", "/sdcard/Scripts",
            listOf(
                Entry(win("D:", "work", "main.js"), "main.js"),
                Entry("/home/u/x.js", "\$remote/x.js"),
                Entry("D:/work/lib/util.js", "/sdcard/lib/util.js"),
            ),
        )
        assertEquals("main.js", paths.remoteOf("d:/work/main.js"))
        assertEquals("\$remote/x.js", paths.remoteOf("/home/u/x.js"))
        assertEquals("/sdcard/lib/util.js", paths.remoteOf(win("D:", "work", "lib", "util.js")))
        assertEquals("/sdcard/Scripts/other.js", paths.remoteOf("D:/work/other.js"))
        assertEquals(win("D:", "work", "main.js"), paths.localOf(null, "main.js", C.SOURCE_ORIGIN_REMOTE))
        assertEquals("/home/u/x.js", paths.localOf(null, "x.js", C.SOURCE_ORIGIN_REMOTE))
        assertEquals("D:/work/lib/util.js", paths.localOf("/storage/emulated/0/lib/util.js", "util.js", C.SOURCE_ORIGIN_FILE))
        assertEquals("D:/work/a.js", paths.localOf("/storage/emulated/0/Scripts/a.js", "a.js", C.SOURCE_ORIGIN_FILE))
        // Only text sources map by display name: not built-in modules, eval code or cached copies.
        // zh-CN: 只有文本源按显示名换算: 内置模块, eval 代码与缓存副本不换算.
        assertNull(paths.localOf(null, "main.js", C.SOURCE_ORIGIN_BUILTIN))
        assertNull(paths.localOf(null, "main.js", C.SOURCE_ORIGIN_EVAL))
        assertNull(paths.localOf(null, "main.js", C.SOURCE_ORIGIN_CACHE))
        assertNull(paths.localOf(null, "main.js", null))
    }

    @Test
    fun sharedDisplayNamesStayUnmapped() {
        val paths = DapSourcePaths.of(
            null, null,
            listOf(
                Entry("C:/a/main.js", "\$remote/a/main.js"),
                Entry("C:/b/main.js", "\$remote/b/main.js"),
                Entry("C:/a/m.js", "m.js"),
                Entry(win("c:", "a", "m.js"), "\$remote/m.js"),
            ),
        )
        assertEquals("\$remote/a/main.js", paths.remoteOf("C:/a/main.js"))
        assertEquals("\$remote/b/main.js", paths.remoteOf("C:/b/main.js"))
        assertNull(paths.localOf(null, "main.js", C.SOURCE_ORIGIN_REMOTE))
        // The same local file under two names still maps. zh-CN: 同一个本地文件对应两个名称时仍可换回.
        assertEquals("C:/a/m.js", paths.localOf(null, "m.js", C.SOURCE_ORIGIN_REMOTE))
        // A later entry for the same local path wins. zh-CN: 同一本地路径以后出现的条目为准.
        assertEquals("\$remote/m.js", paths.remoteOf("C:/a/m.js"))
    }

    @Test
    fun fullSourceNamesTellSharedDisplayNamesApart() {
        // Roadmap Q104 B: a host with `source_names` gives every source its full name. zh-CN: 路线图 Q104 B: 有 `source_names` 的宿主给每个源完整源名.
        val paths = DapSourcePaths.of(
            null, null,
            listOf(Entry("C:/a/main.js", "\$remote/a/main.js"), Entry("C:/b/main.js", "\$remote/b/main.js")),
            sourceNames = true,
        )
        assertTrue(paths.sourceNames)
        assertEquals("C:/a/main.js", paths.localOf(null, "main.js", C.SOURCE_ORIGIN_REMOTE, "\$remote/a/main.js"))
        assertEquals("C:/b/main.js", paths.localOf(null, "main.js", C.SOURCE_ORIGIN_REMOTE, "\$remote/b/main.js"))
        assertNull("no display-name guess once the full name is known", paths.localOf(null, "main.js", C.SOURCE_ORIGIN_REMOTE, "\$remote/c/main.js"))
        // An older host gives only the display name. zh-CN: 较旧的宿主只给显示名.
        assertNull(paths.localOf(null, "main.js", C.SOURCE_ORIGIN_REMOTE))
        assertFalse(DapSourcePaths.of(null, null, listOf(Entry("C:/a/main.js", "main.js"))).sourceNames)
    }

    private companion object {

        val B = Char(92).toString()

        fun win(vararg parts: String): String = parts.joinToString(B)

    }

}
