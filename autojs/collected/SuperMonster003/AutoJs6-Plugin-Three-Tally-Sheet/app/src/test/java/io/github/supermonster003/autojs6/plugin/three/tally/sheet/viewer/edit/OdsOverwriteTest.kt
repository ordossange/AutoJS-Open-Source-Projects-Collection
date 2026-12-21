package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods.OdsExporter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods.OdsImporter
import org.autojs.plugin.xlsx.api.XlsxWarningCodes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * The losses the editor lists before overwriting an ods (roadmap P7.5, D240): the import and the export warnings added
 * up by kind, known kinds in the dialog's order.
 * zh-CN: 编辑器覆盖 ods 前列出的损失 (路线图 P7.5, D240): 导入与导出警告按种类相加, 已知种类按对话框的顺序排列.
 */
class OdsOverwriteTest {

    @Test
    fun `losses add up the import and export warnings by kind`() {
        val warnings = listOf(
            XlsxWarningCodes.encode(XlsxWarningCodes.ODS_LOSSY, "${OdsImporter.HYPERLINKS} 2, ${OdsImporter.NUMBER_FORMATS} 1"),
            "plain text that is not a warning",
            XlsxWarningCodes.encode(XlsxWarningCodes.ODS_FORMULA_KEPT_VALUE, "3 formulas could not be converted and keep their cached values, the first at Sheet1!A1"),
            XlsxWarningCodes.encode(XlsxWarningCodes.ODS_LOSSY, "${OdsExporter.RICH_TEXT} 4, ${OdsImporter.HYPERLINKS} 5, something new 6"),
        )
        val losses = OdsOverwrite.losses(warnings).map { it.kind to it.count }
        assertEquals(
            listOf(
                OdsImporter.NUMBER_FORMATS to 1L,
                OdsImporter.HYPERLINKS to 7L,
                OdsExporter.RICH_TEXT to 4L,
                OdsOverwrite.FORMULAS to 3L,
                "something new" to 6L,
            ),
            losses,
        )
    }

    @Test
    fun `other warnings and zero counts list nothing`() {
        val warnings = listOf(
            XlsxWarningCodes.encode(XlsxWarningCodes.CHART_UNSUPPORTED_TYPE, "${OdsImporter.CHARTS} 2"),
            XlsxWarningCodes.encode(XlsxWarningCodes.ODS_LOSSY, "${OdsImporter.CHARTS} 0, no count here"),
        )
        assertTrue(OdsOverwrite.losses(warnings).isEmpty())
        assertTrue(OdsOverwrite.losses(emptyList()).isEmpty())
    }

    @Test
    fun `every kind the engine counts has a label`() {
        val kinds = listOf(
            OdsImporter.NUMBER_FORMATS, OdsImporter.HYPERLINKS, OdsImporter.VALIDATIONS, OdsImporter.NAMED_RANGES,
            OdsImporter.AUTO_FILTERS, OdsImporter.CONDITIONAL_FORMATS, OdsImporter.PICTURES, OdsImporter.CHARTS,
            OdsImporter.REPEATED_CELLS, OdsImporter.RENAMED_SHEETS, OdsExporter.RICH_TEXT, OdsExporter.ERROR_VALUES,
            OdsExporter.COVERED_VALUES, OdsExporter.OVERLAPPING_MERGES, OdsExporter.DRAWINGS, OdsExporter.SHEET_PROTECTION,
        )
        kinds.forEach { assertTrue(it, OdsOverwrite.label(it) != null) }
        assertTrue(OdsImporter.LOSS_KINDS.all { OdsOverwrite.label(it) != null })
    }

}
