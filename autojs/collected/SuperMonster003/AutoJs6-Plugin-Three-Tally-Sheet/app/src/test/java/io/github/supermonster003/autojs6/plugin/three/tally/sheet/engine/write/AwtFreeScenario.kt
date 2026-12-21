package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.RowDate
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.formula.Recalc
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CellValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.SheetProps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.autojs.plugin.xlsx.api.XlsxContract as C
import java.io.File
import java.util.Base64

/**
 * The write engine end to end (writes, styles, sheet properties, pictures, sheet and row / column operations, saves in
 * every format including conversions, reading the output back, the streaming writer, the layout keys of `writeRows`, formula
 * evaluation and the `recalc` run operation), run by [AwtFreeTest]
 * in a class loader without AWT (roadmap D28, D36). Uses no JUnit so that it runs inside that loader unchanged.
 * zh-CN: 写入引擎的端到端流程 (写入, 样式, 工作表属性, 图片, 工作表与行列操作, 以各种格式保存 (含转换), 读回输出, 流式写入器, `writeRows` 的版式键,
 * 公式计算与 `recalc` run 操作), 由 [AwtFreeTest]
 * 在没有 AWT 的类加载器中运行 (路线图 D28, D36). 不使用 JUnit, 以便在该加载器中原样运行.
 */
object AwtFreeScenario {

    /** A 1 x 1 PNG. zh-CN: 1 x 1 的 PNG. */
    val PNG: ByteArray = Base64.getDecoder().decode("iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAYAAAAfFcSJAAAADUlEQVR42mNkYPhfDwAChwGA60e6kgAAAABJRU5ErkJggg==")

    private fun options(vararg entries: Pair<String, Any?>) =
        XlsxOptions(MapValues(mapOf(C.KEY_CONTRACT_VERSION to ThreeTallySheetContract.CONTRACT_VERSION, *entries)))

    /** Runs the scenario in [dir]; answers the steps done. zh-CN: 在 [dir] 中运行流程; 返回完成的步骤. */
    @JvmStatic
    fun run(dir: File): List<String> {
        val steps = ArrayList<String>()
        for (format in listOf(C.FORMAT_XLSX, C.FORMAT_XLS)) {
            BookEditor.create(format).use { editor ->
                val style = """{"font":{"bold":true,"color":"#336699","underline":"single"},"fill":"#EEEEEE","border":{"top":"thin","bottom":{"style":"double","color":"#FF0000"}}}"""
                editor.writeRows(
                    options(C.KEY_ROW_START to 1, C.KEY_STYLE to style, C.KEY_DATE_FORMAT to "yyyy-mm-dd"),
                    listOf(
                        listOf("Name", "Qty", "When"),
                        listOf("Beta, a longer text", 3.0, RowDate(0.0)),
                        listOf("Alpha", 1.0, RowDate(86_400_000.0)),
                    ),
                )
                editor.setStyles(options(C.KEY_STYLE to """{"numFmt":"0.00%;[Red]-0.00%","rotation":45,"wrap":true,"align":"center"}""", C.KEY_RANGE to "B2:B3"))
                editor.setCells(options(C.KEY_ENTRIES to """[{"ref":"D2","f":"B2*2"},{"ref":"E2","f":"TEXT(B2,\"0.0\")"},{"ref":"F2","v":-1.5}]"""))
                editor.setStyles(options(C.KEY_STYLE to """{"numFmt":"[Red]0.0;[Blue]-0.0"}""", C.KEY_RANGE to "F2"))
                val props = SheetProps(editor)
                props.apply(options(C.KEY_PROP to C.PROP_COLUMN_WIDTH, C.KEY_COLUMN to "A", C.KEY_AUTO_WIDTH to true))
                props.apply(options(C.KEY_PROP to C.PROP_ROW_HEIGHT, C.KEY_ROW to 2, C.KEY_HEIGHT to 24.0))
                props.apply(options(C.KEY_PROP to C.PROP_MERGE, C.KEY_RANGE to "A5:B5"))
                props.apply(options(C.KEY_PROP to C.PROP_FREEZE, C.KEY_ROWS to 1))
                props.apply(options(C.KEY_PROP to C.PROP_AUTO_FILTER, C.KEY_RANGE to "A1:C3"))
                props.apply(options(C.KEY_PROP to C.PROP_HYPERLINK, C.KEY_REF to "A6", C.KEY_URL to "https://example.com", C.KEY_LABEL to "site"))
                props.apply(options(C.KEY_PROP to C.PROP_COMMENT, C.KEY_REF to "B6", C.KEY_TEXT to "note", C.KEY_AUTHOR to "QA"))
                props.addImage(options(C.KEY_ANCHOR_FROM to "D6", C.KEY_WIDTH to 32.0), PNG)
                steps += "$format write"
                SheetOps(editor).apply(options(C.KEY_SHEET_OP to C.SHEET_OP_COPY, C.KEY_SHEET to "Sheet1"))
                SheetOps(editor).apply(options(C.KEY_SHEET_OP to C.SHEET_OP_RENAME, C.KEY_SHEET to "Sheet1", C.KEY_NAME to "Main"))
                val ops = RowColumnOps(editor)
                ops.apply(options(C.KEY_ROW_COLUMN_OP to C.ROW_COLUMN_OP_INSERT_ROWS, C.KEY_AT to 2, C.KEY_COUNT to 1))
                ops.apply(options(C.KEY_ROW_COLUMN_OP to C.ROW_COLUMN_OP_INSERT_COLUMNS, C.KEY_AT to 2))
                ops.apply(options(C.KEY_ROW_COLUMN_OP to C.ROW_COLUMN_OP_SORT, C.KEY_COLUMN to "A", C.KEY_HAS_HEADER to true, C.KEY_RANGE to "A1:G4"))
                ops.apply(options(C.KEY_ROW_COLUMN_OP to C.ROW_COLUMN_OP_DELETE_COLUMNS, C.KEY_AT to 2))
                ops.apply(options(C.KEY_ROW_COLUMN_OP to C.ROW_COLUMN_OP_DELETE_ROWS, C.KEY_AT to 4))
                ops.apply(options(C.KEY_ROW_COLUMN_OP to C.ROW_COLUMN_OP_CLEAR, C.KEY_SHEET_INDEX to 2, C.KEY_RANGE to "A1:B2"))
                steps += "$format edit"
                for (target in listOf(C.FORMAT_XLSX, C.FORMAT_XLS, C.FORMAT_CSV)) {
                    val file = File(dir, "awt-$format-to-$target.$target")
                    file.outputStream().use { Saver.save(editor, target, null, true, it, dir, null) }
                    BookOpener.open(file, BookOpener.Request(mode = C.MODE_FULL, displayName = file.name)).use { book ->
                        val values = CellValues(book.date1904)
                        for (sheet in book.sheets) {
                            book.sheetInfo(sheet)
                            book.cursor(sheet, 1).use { cursor ->
                                while (true) {
                                    val row = cursor.next() ?: break
                                    for (cell in row.cells) {
                                        values.value(cell)
                                        values.text(cell)
                                    }
                                }
                            }
                        }
                    }
                    steps += "$format to $target"
                }
            }
        }
        // The streaming writer: SXSSF with styles, an "auto" column, freeze and the "*" filter (roadmap D79).
        // zh-CN: 流式写入器: 带样式, "auto" 列宽, 冻结与 "*" 筛选的 SXSSF (路线图 D79).
        val streamed = File(dir, "awt-streamed.xlsx")
        val writer = StreamingWriter.create(options()) { throw IllegalStateException("xlsx has no text output") }
        try {
            writer.addSheet(
                options(
                    C.KEY_NAME to "Rows",
                    C.KEY_HEADER_NAMES to listOf("Id", "Name", "When"),
                    C.KEY_COLUMN_WIDTHS to """{"B":"auto","C":12}""",
                    C.KEY_FREEZE to """{"rows":1}""",
                    C.KEY_AUTO_FILTER to C.AUTO_FILTER_USED_RANGE,
                ),
            )
            writer.addRows((1..300).map { listOf(it.toDouble(), "row $it of the streamed sheet", RowDate(it * 86_400_000.0)) }, CellWriter.choice("""{"font":{"bold":true},"fill":"#EEEEEE"}""", null))
            streamed.outputStream().use { writer.finish(it, dir, null) }
        } finally {
            writer.discard()
        }
        BookOpener.open(streamed, BookOpener.Request(mode = C.MODE_STREAM, displayName = streamed.name)).use { book ->
            val values = CellValues(book.date1904)
            book.cursor(book.sheets[0], 1).use { cursor ->
                while (true) {
                    val row = cursor.next() ?: break
                    for (cell in row.cells) values.value(cell)
                }
            }
        }
        steps += "streamed xlsx"
        // The layout keys on the last writeRows chunk, with "auto" widths for the block (appendix D Q22 (b)).
        // zh-CN: 最后一个 writeRows 块上的版式键, 区块列宽为 "auto" (附录 D Q22 (b)).
        for (format in listOf(C.FORMAT_XLSX, C.FORMAT_XLS)) {
            BookEditor.create(format).use { editor ->
                editor.writeRows(options(C.KEY_ROW_START to 1), listOf(listOf("Name", "Qty"), listOf("Beta, a longer text", 3.0)))
                editor.writeRows(
                    options(
                        C.KEY_ROW_START to 3,
                        C.KEY_FROM to 1,
                        C.KEY_HAS_HEADER to true,
                        C.KEY_STYLES to """{"header":{"font":{"bold":true},"fill":"#EEEEEE"},"body":{"font":{"italic":true}},"columns":{"B":{"numFmt":"0.00"}}}""",
                        C.KEY_COLUMN_WIDTHS to """{"*":"auto"}""",
                        C.KEY_ROW_HEIGHTS to """{"1":24}""",
                        C.KEY_MERGES to """["D1:E1"]""",
                        C.KEY_FREEZE to """{"rows":1,"cols":0}""",
                        C.KEY_AUTO_FILTER to C.AUTO_FILTER_USED_RANGE,
                    ),
                    listOf(listOf("Alpha", 1.0)),
                )
                File(dir, "awt-layout.$format").outputStream().use { Saver.save(editor, format, null, true, it, dir, null) }
            }
            steps += "$format layout"
        }
        // The recalc run operation on the saved workbooks (roadmap P2.4). zh-CN: 对保存的工作簿运行 recalc run 操作 (路线图 P2.4).
        for (format in listOf(C.FORMAT_XLSX, C.FORMAT_XLS)) {
            val source = File(dir, "awt-$format-to-$format.$format")
            File(dir, "awt-recalc.$format").outputStream().use { Recalc.run(source, source.name, null, it, dir, null) }
            steps += "$format recalc"
        }
        return steps
    }

}
