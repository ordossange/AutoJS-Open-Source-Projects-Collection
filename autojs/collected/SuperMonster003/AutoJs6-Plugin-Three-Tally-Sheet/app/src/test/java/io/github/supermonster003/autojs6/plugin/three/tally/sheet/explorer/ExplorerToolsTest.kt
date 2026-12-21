package io.github.supermonster003.autojs6.plugin.three.tally.sheet.explorer

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.RepositoryFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.autojs.plugin.explorer.api.ExplorerActionValues
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * The file manager tools of roadmap P3.5 without a device: the tool list, the result names next to the source
 * (appendix D Q2 (a)) and the localized failure messages. The catalog bundle, the host session and the engine runs are
 * covered by the device tests.
 * zh-CN: 不用设备验证路线图 P3.5 的文件管理器工具: 工具列表, 源文件旁边的结果名称 (附录 D Q2 (a)) 与本地化的失败消息. 目录 Bundle,
 * 宿主会话与引擎执行由设备测试覆盖.
 */
class ExplorerToolsTest {

    @Test
    fun `the seven tools keep their ids, ranks and places`() {
        assertEquals(listOf("to-xlsx", "to-ods", "to-csv", "to-image", "merge", "split-sheets", "csv-recode"), ExplorerTool.entries.map { it.id })
        assertEquals(listOf(90, 85, 80, 75, 100, 70, 60), ExplorerTool.entries.map { it.priority })
        assertEquals(ExplorerTool.MERGE, ExplorerTool.of("merge"))
        assertNull(ExplorerTool.of("unknown"))
        assertNull(ExplorerTool.of(null))
        for (tool in ExplorerTool.entries) {
            val multiple = tool == ExplorerTool.MERGE
            assertEquals(tool.id, if (multiple) ExplorerActionValues.CARDINALITY_MULTIPLE else ExplorerActionValues.CARDINALITY_SINGLE, tool.cardinality)
            assertEquals(tool.id, if (multiple) ExplorerActionValues.PLACEMENT_SELECTION_TOOLBAR else ExplorerActionValues.PLACEMENT_OVERFLOW, tool.placement)
            assertTrue(tool.id, tool.extensions.isNotEmpty())
            assertTrue(tool.id, tool.extensions.all { it == it.lowercase() && !it.startsWith(".") })
        }
        // A tool is not offered for the format it produces. zh-CN: 工具不为它产出的格式提供入口.
        assertFalse("xlsx" in ExplorerTool.TO_XLSX.extensions)
        assertFalse("ods" in ExplorerTool.TO_ODS.extensions)
        assertFalse("csv" in ExplorerTool.TO_CSV.extensions)
        assertEquals(listOf("csv", "tsv"), ExplorerTool.CSV_RECODE.extensions)
        // Every tool that reads a workbook reads ods too (roadmap P12.3); the host offers ods targets only while the
        // plugin serves ods. zh-CN: 读工作簿的工具都读 ods (路线图 P12.3); 宿主只在插件提供 ods 时为 ods 目标显示入口.
        for (tool in listOf(ExplorerTool.TO_XLSX, ExplorerTool.TO_CSV, ExplorerTool.TO_IMAGE, ExplorerTool.MERGE, ExplorerTool.SPLIT_SHEETS)) {
            assertTrue(tool.id, "ods" in tool.extensions)
        }
        assertEquals(listOf("xlsx", "xlsm", "xls", "csv", "tsv", "ods"), ExplorerTool.TO_IMAGE.extensions)
    }

    @Test
    fun `every tool label exists in every language and the fallback is the English label`() {
        val english = RepositoryFiles.strings("values")
        for (tool in ExplorerTool.entries) {
            assertEquals(tool.id, english[tool.labelResourceName], tool.labelFallback)
        }
        for (directory in LANGUAGE_DIRECTORIES) {
            val strings = RepositoryFiles.strings(directory)
            for (tool in ExplorerTool.entries) {
                assertTrue("$directory ${tool.labelResourceName}", !strings[tool.labelResourceName].isNullOrBlank())
            }
        }
        // The menu group is named after the plugin (a resValue of the build script). zh-CN: 菜单组以插件命名 (构建脚本的 resValue).
        assertTrue(
            RepositoryFiles.text("app/build.gradle.kts")
                .contains("resValue(\"string\", \"${ExplorerCatalog.MENU_GROUP_LABEL_RESOURCE_NAME}\", \"${ExplorerCatalog.MENU_GROUP_LABEL_FALLBACK}\")"),
        )
    }

    @Test
    fun `a result is named after its source with the operation and numbered when the name is taken`() {
        assertEquals("data-converted.xlsx", OutputCandidates.sibling("data.csv", ExplorerToolRunner.CONVERT_OPERATION, "xlsx"))
        assertEquals("Sales 2026-merged.xls", OutputCandidates.sibling("Sales 2026.xlsx", ExplorerToolRunner.MERGE_OPERATION, "xls"))
        assertEquals("data-gb18030.csv", OutputCandidates.sibling("data.csv", ExplorerToolRunner.recodeOperation("GB18030"), "csv"))
        assertEquals(
            listOf("data-converted.xlsx", "data-converted-2.xlsx", "data-converted-3.xlsx"),
            OutputCandidates.of("data-converted.xlsx", "xlsx").take(3).toList(),
        )
        assertEquals(listOf("book-sheets", "book-sheets-2"), OutputCandidates.of(OutputCandidates.folder("book.xlsx"), "").take(2).toList())
        assertEquals("book-sheets", OutputCandidates.folder("book.xlsx"))
        assertEquals("book-image.png", OutputCandidates.sibling("book.ods", ExplorerToolRunner.IMAGE_OPERATION, "png"))
        assertEquals("book-images", OutputCandidates.folder("book.ods", ExplorerToolRunner.IMAGES_FOLDER_OPERATION))
        assertEquals("book-converted.ods", OutputCandidates.sibling("book.xlsx", ExplorerToolRunner.CONVERT_OPERATION, "ods"))
        // The candidates are endless; the host output stops after MAX_PROBES, the last one probed being a-1000.csv.
        // zh-CN: 候选名称无穷无尽, 宿主输出在 MAX_PROBES 个后停止, 最后尝试的是 a-1000.csv.
        assertEquals("a-1000.csv", OutputCandidates.of("a.csv", "csv").drop(OutputCandidates.MAX_PROBES - 1).first())
    }

    @Test
    fun `the image request pages by default and passes only what it has`() {
        val workbook = ExplorerToolRunner.ImageRequest(sheetIndex = 2, password = "pw", encoding = null).values("book-image.png")
        assertEquals(true, workbook[XlsxContract.KEY_PAGES])
        assertEquals(ExplorerToolRunner.DEFAULT_IMAGE_SCALE, workbook[XlsxContract.KEY_SCALE])
        assertEquals(XlsxContract.IMAGE_FORMAT_PNG, workbook[XlsxContract.KEY_IMAGE_FORMAT])
        assertEquals("book-image.png", workbook[XlsxContract.KEY_OUTPUT_NAME])
        assertEquals(2, workbook[XlsxContract.KEY_SHEET_INDEX])
        assertEquals("pw", workbook[XlsxContract.KEY_PASSWORD])
        assertFalse(XlsxContract.KEY_ENCODING in workbook)
        val text = ExplorerToolRunner.ImageRequest(sheetIndex = null, password = null, encoding = "GB18030").values("a-image.png")
        assertEquals("GB18030", text[XlsxContract.KEY_ENCODING])
        assertFalse(XlsxContract.KEY_SHEET_INDEX in text)
        assertFalse(XlsxContract.KEY_PASSWORD in text)
        assertEquals(
            "SCALED_DOWN: drawn at scale 1.25 instead of 2.0 to stay within the image limits",
            ExplorerToolRunner.scaledDownWarning(2.0, 1.25),
        )
    }

    @Test
    fun `the host output knows the mime types of ods and images`() {
        assertEquals("application/vnd.oasis.opendocument.spreadsheet", HostOutput.mimeOf("ods"))
        assertEquals("image/png", HostOutput.mimeOf("png"))
        assertEquals("image/jpeg", HostOutput.mimeOf("jpg"))
        assertEquals("image/webp", HostOutput.mimeOf("webp"))
    }

    @Test
    fun `a taken name is told from other refusals by the host message`() {
        assertTrue(HostOutput.taken(IllegalStateException("Output a.xlsx already exists")))
        assertTrue(HostOutput.taken(IllegalStateException("Output a.xlsx is already reserved")))
        assertFalse(HostOutput.taken(SecurityException("The parent folder is not writable")))
        assertFalse(HostOutput.taken(IllegalStateException()))
    }

    @Test
    fun `every engine error code has a localized message`() {
        val expected = mapOf(
            XlsxErrorCodes.INVALID_FILE to R.string.explorer_error_invalid_file,
            XlsxErrorCodes.UNSUPPORTED_FORMAT to R.string.explorer_error_unsupported_format,
            XlsxErrorCodes.PASSWORD_REQUIRED to R.string.explorer_error_password_required,
            XlsxErrorCodes.WRONG_PASSWORD to R.string.explorer_error_wrong_password,
            XlsxErrorCodes.LIMIT_EXCEEDED to R.string.explorer_error_too_large,
            XlsxErrorCodes.CANCELLED to R.string.explorer_error_cancelled,
            XlsxErrorCodes.IO_ERROR to R.string.explorer_error_io,
            XlsxErrorCodes.UNSUPPORTED to R.string.explorer_error_unsupported,
            XlsxErrorCodes.INVALID_ARGUMENT to R.string.explorer_error_invalid_options,
            XlsxErrorCodes.SHEET_NOT_FOUND to R.string.explorer_error_sheet_not_found,
            XlsxErrorCodes.FILE_NOT_FOUND to R.string.explorer_error_read,
            XlsxErrorCodes.INTERNAL to R.string.explorer_error_internal,
            XlsxErrorCodes.TIMEOUT to R.string.explorer_error_internal,
        )
        for ((code, message) in expected) {
            assertEquals(code, message, ToolFailure.messageOf(code))
        }
    }

    @Test
    fun `a failure keeps the engine code and the host text for the details line`() {
        val engine = ToolFailure.of(XlsxFailure(XlsxErrorCodes.WRONG_PASSWORD, "the password does not open the package"))
        assertEquals(R.string.explorer_error_wrong_password, engine.message)
        assertEquals("WRONG_PASSWORD: the password does not open the package", engine.details)

        val bare = ToolFailure.of(XlsxFailure(XlsxErrorCodes.CANCELLED))
        assertEquals(R.string.explorer_error_cancelled, bare.message)
        assertEquals("CANCELLED", bare.details)

        val host = ToolFailure.of(OutputFailure("The parent folder is not writable"))
        assertEquals(R.string.explorer_error_output, host.message)
        assertNull(host.code)
        assertEquals("The parent folder is not writable", host.details)

        assertNull(ToolFailure(R.string.explorer_error_no_files).details)
    }

    private companion object {

        val LANGUAGE_DIRECTORIES = listOf(
            "values", "values-en", "values-zh", "values-zh-rHK", "values-zh-rTW", "values-ja", "values-ko", "values-fr", "values-es", "values-ru", "values-ar",
        )

    }

}
