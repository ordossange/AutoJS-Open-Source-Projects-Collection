package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer

import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * The display names the viewer gives copies of `ACTION_VIEW` content (roadmap P3.1, P7.5).
 * zh-CN: 查看器为 `ACTION_VIEW` 内容的副本取的显示名 (路线图 P3.1, P7.5).
 */
class ViewerFilesTest {

    @Test
    fun `a known extension keeps the name and a spreadsheet type adds its extension`() {
        assertEquals("book.ods", ViewerFiles.sniffName("book.ods", "application/octet-stream"))
        assertEquals("book.ods", ViewerFiles.sniffName("book.ods", null))
        assertEquals("book.ods", ViewerFiles.sniffName("book", "application/vnd.oasis.opendocument.spreadsheet"))
        assertEquals("file.ods", ViewerFiles.sniffName(null, "application/vnd.oasis.opendocument.spreadsheet"))
        assertEquals("book.xlsx", ViewerFiles.sniffName("book.xlsx", "application/vnd.oasis.opendocument.spreadsheet"))
        assertEquals("book.xlsm", ViewerFiles.sniffName("book", "application/vnd.ms-excel.sheet.macroEnabled.12"))
        // An ods template is not a spreadsheet the viewer opens; the sniffer refuses it later (roadmap D245).
        // zh-CN: ods 模板不是查看器打开的表格; 之后由格式嗅探拒绝 (路线图 D245).
        assertEquals("book.ots", ViewerFiles.sniffName("book.ots", "application/vnd.oasis.opendocument.spreadsheet-template"))
        assertEquals("notes.bin", ViewerFiles.sniffName("notes.bin", "application/octet-stream"))
    }

}
