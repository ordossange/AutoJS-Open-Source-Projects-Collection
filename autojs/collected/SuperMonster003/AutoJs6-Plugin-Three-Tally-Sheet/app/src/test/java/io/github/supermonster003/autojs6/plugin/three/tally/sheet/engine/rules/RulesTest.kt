package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Book
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.expectFailure
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STCfType
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STConditionalFormattingOperator
import java.io.ByteArrayOutputStream
import java.io.File

/**
 * Conditional formats and validations of roadmap P2.5 through the [Rules] facade: every type added, saved and read
 * back from the reopened file (xlsx all types, xls the subset of D86), priorities, the replacement of validations, the
 * cuts of `clearRules`, rules read back as `unknown`, and the refusals.
 * zh-CN: 经 [Rules] 门面验证路线图 P2.5 的条件格式与数据有效性: 每种类型添加, 保存后从重新打开的文件读回 (xlsx 全部类型, xls 为 D86
 * 的子集), 优先级, 有效性的替换, `clearRules` 的裁剪, 读回为 `unknown` 的规则, 以及拒绝情形.
 */
class RulesTest {

    @get:Rule
    val temp = TemporaryFolder()

    private var files = 0

    private val cf = XlsxContract.RULE_CONDITIONAL_FORMAT

    private val dv = XlsxContract.RULE_VALIDATION

    private fun options(vararg entries: Pair<String, Any?>) =
        XlsxOptions(MapValues(mapOf(XlsxContract.KEY_CONTRACT_VERSION to ThreeTallySheetContract.CONTRACT_VERSION, *entries)))

    private fun file(bytes: ByteArray, extension: String) = temp.newFile("rules-${++files}.$extension").apply { writeBytes(bytes) }

    private fun open(file: File): Book = BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = file.name))

    private fun reopen(editor: BookEditor, format: String): Book {
        val out = ByteArrayOutputStream()
        Saver.save(editor, format, null, true, out, temp.newFolder(), null)
        return open(file(out.toByteArray(), format))
    }

    private fun numbers(editor: BookEditor, column: String, values: List<Number>) {
        val entries = values.withIndex().joinToString(",", "[", "]") { (i, v) -> """{"ref":"$column${i + 1}","v":$v}""" }
        editor.setCells(options(XlsxContract.KEY_ENTRIES to entries))
    }

    private fun add(editor: BookEditor, kind: String, range: String, rule: String) =
        Rules.add(editor, options(XlsxContract.KEY_RULE_KIND to kind, XlsxContract.KEY_RANGE to range, XlsxContract.KEY_RULE to rule))

    private fun clear(editor: BookEditor, range: String, kind: String? = null): Int =
        Rules.clear(editor, options(XlsxContract.KEY_RANGE to range, XlsxContract.KEY_RULE_KIND to kind))

    private fun read(editor: BookEditor, kind: String): List<Map<String, Any?>> =
        Rules.read(editor.view, editor.workbook, options(XlsxContract.KEY_RULE_KIND to kind))

    private fun read(book: Book, kind: String): List<Map<String, Any?>> =
        Rules.read(book, (book as PoiBook).workbook, options(XlsxContract.KEY_RULE_KIND to kind))

    private fun rule(entry: Map<String, Any?>): Map<*, *> = entry["rule"] as Map<*, *>

    private val allConditionalFormats = listOf(
        """{"type":"cellIs","operator":"between","value":3,"value2":7,"stopIfTrue":true,"style":{"font":{"color":"#9C0006","bold":true},"fill":"#FFC7CE","border":"thin","numFmt":"0.00"}}""",
        """{"type":"cellIs","operator":"greaterThan","value":"=B1","style":{"font":{"italic":true}}}""",
        """{"type":"expression","formula":"=MOD(A1,2)=0","style":{"fill":"#C6EFCE","border":{"top":{"style":"medium","color":"#FF0000"}}}}""",
        """{"type":"top10","rank":3,"bottom":true,"style":{"fill":"#FFEB9C"}}""",
        """{"type":"top10","rank":20,"percent":true,"style":{"font":{"bold":true}}}""",
        """{"type":"duplicateValues","style":{"fill":"#FFC7CE"}}""",
        """{"type":"uniqueValues","style":{"fill":"#C6EFCE"}}""",
        """{"type":"colorScale","colors":["#F8696B","#FFEB84","#63BE7B"],"points":["min",{"type":"percentile","value":50},"max"]}""",
        """{"type":"dataBar","color":"#638EC6","showValue":false,"points":[{"type":"num","value":0},"max"]}""",
        """{"type":"iconSet","set":"3Arrows","reverse":true,"points":[{"type":"percent","value":0},{"type":"percent","value":33},{"type":"num","value":8,"gte":false}]}""",
    )

    @Test
    fun `xlsx keeps all eight conditional format types through a save`() {
        BookEditor.create(XlsxContract.FORMAT_XLSX).use { editor ->
            numbers(editor, "A", (1..10).toList())
            allConditionalFormats.forEach { add(editor, cf, "A1:A10", it) }
            val before = read(editor, cf)
            val after = reopen(editor, XlsxContract.FORMAT_XLSX).use { read(it, cf) }
            assertEquals(before, after)
            assertEquals(
                listOf("cellIs", "cellIs", "expression", "top10", "top10", "duplicateValues", "uniqueValues", "colorScale", "dataBar", "iconSet"),
                after.map { rule(it)["type"] },
            )
            assertEquals((1..10).toList(), after.map { rule(it)["priority"] })
            assertTrue(after.all { it["range"] == "A1:A10" })
            assertEquals(
                mapOf(
                    "type" to "cellIs", "operator" to "between", "value" to 3.0, "value2" to 7.0, "priority" to 1, "stopIfTrue" to true,
                    "style" to mapOf("font" to mapOf("color" to "#9C0006", "bold" to true), "fill" to "#FFC7CE", "border" to "thin", "numFmt" to "0.00"),
                ),
                rule(after[0]),
            )
            assertEquals("gt", rule(after[1])["operator"])
            assertEquals("=B1", rule(after[1])["value"])
            assertEquals("MOD(A1,2)=0", rule(after[2])["formula"])
            assertEquals(mapOf("top" to mapOf("style" to "medium", "color" to "#FF0000")), (rule(after[2])["style"] as Map<*, *>)["border"])
            assertEquals(listOf(3, true, false), listOf("rank", "bottom", "percent").map { rule(after[3])[it] })
            assertEquals(listOf(20, false, true), listOf("rank", "bottom", "percent").map { rule(after[4])[it] })
            assertEquals(listOf("#F8696B", "#FFEB84", "#63BE7B"), rule(after[7])["colors"])
            assertEquals(listOf("min", mapOf("type" to "percentile", "value" to 50.0), "max"), rule(after[7])["points"])
            assertEquals(listOf("#638EC6", false), listOf("color", "showValue").map { rule(after[8])[it] })
            assertEquals(listOf(mapOf("type" to "num", "value" to 0.0), "max"), rule(after[8])["points"])
            assertEquals(listOf("3Arrows", true, true), listOf("set", "reverse", "showValue").map { rule(after[9])[it] })
            assertEquals(mapOf("type" to "num", "value" to 8.0, "gte" to false), (rule(after[9])["points"] as List<*>)[2])
        }
    }

    @Test
    fun `a given priority goes before the rules at that priority`() {
        BookEditor.create(XlsxContract.FORMAT_XLSX).use { editor ->
            add(editor, cf, "A1:A5", """{"type":"cellIs","operator":"gt","value":1,"style":{"fill":"#FF0000"}}""")
            add(editor, cf, "B1:B5", """{"type":"cellIs","operator":"lt","value":1,"style":{"fill":"#00FF00"}}""")
            add(editor, cf, "C1:C5", """{"type":"expression","formula":"TRUE","priority":1,"style":{"fill":"#0000FF"}}""")
            val read = reopen(editor, XlsxContract.FORMAT_XLSX).use { read(it, cf) }
            assertEquals(listOf("C1:C5" to 1, "A1:A5" to 2, "B1:B5" to 3), read.map { it["range"] to rule(it)["priority"] })
        }
    }

    @Test
    fun `xls keeps cellIs and expression and refuses what it cannot hold`() {
        BookEditor.create(XlsxContract.FORMAT_XLS).use { editor ->
            numbers(editor, "A", (1..10).toList())
            add(editor, cf, "A1:A10", """{"type":"cellIs","operator":"notBetween","value":3,"value2":7,"style":{"font":{"color":"#FF0000","bold":true,"italic":true},"fill":"#FFFF00","border":"thin"}}""")
            // xls has no stop flag: a given stopIfTrue is ignored and every rule reads back true (D86).
            // zh-CN: xls 没有停止标志: 给出的 stopIfTrue 被忽略, 每条规则都读回 true (D86).
            add(editor, cf, "A1:A10 C1:C3", """{"type":"expression","formula":"MOD(A1,2)=0","stopIfTrue":false,"style":{"fill":"#00FF00"}}""")
            for (spec in allConditionalFormats.drop(3)) expectFailure(XlsxErrorCodes.UNSUPPORTED) { add(editor, cf, "B1:B10", spec) }
            expectFailure(XlsxErrorCodes.UNSUPPORTED) { add(editor, cf, "B1", """{"type":"expression","formula":"TRUE","style":{"numFmt":"0.0"}}""") }
            val before = read(editor, cf)
            val after = reopen(editor, XlsxContract.FORMAT_XLS).use { read(it, cf) }
            assertEquals(before, after)
            assertEquals(2, after.size)
            assertEquals(
                mapOf(
                    "type" to "cellIs", "operator" to "notBetween", "value" to 3.0, "value2" to 7.0, "priority" to 1, "stopIfTrue" to true,
                    "style" to mapOf("font" to mapOf("color" to "#FF0000", "bold" to true, "italic" to true), "fill" to "#FFFF00", "border" to "thin"),
                ),
                rule(after[0]),
            )
            assertEquals("A1:A10 C1:C3", after[1]["range"])
            assertEquals("MOD(A1,2)=0", rule(after[1])["formula"])
            assertEquals(true, rule(after[1])["stopIfTrue"])
        }
    }

    private val allValidations = listOf(
        "B1:B5" to """{"type":"list","values":["Yes","No","Maybe"],"showDropdown":false,"prompt":{"title":"Pick","text":"Yes or no"},"error":{"style":"warning","title":"Oops","text":"Not in the list"}}""",
        "C1:C5" to """{"type":"list","formula":"=D1:D3"}""",
        "E1:E5" to """{"type":"whole","operator":"between","min":1,"max":10}""",
        "F1:F5" to """{"type":"decimal","operator":"gt","min":0.5,"error":{"style":"info"}}""",
        "G1:G5" to """{"type":"date","operator":"between","min":"2024-01-01","max":"2024-12-31"}""",
        "H1:H5" to """{"type":"time","operator":"le","max":"18:00"}""",
        "I1:I5" to """{"type":"textLength","operator":"le","max":20,"allowBlank":false}""",
        "J1:J5" to """{"type":"custom","formula":"ISNUMBER(J1)","error":false}""",
        "K1:K5" to """{"type":"any","prompt":{"text":"Anything goes"},"error":false}""",
    )

    @Test
    fun `validations of every type survive a save in xlsx and xls`() {
        for (format in listOf(XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLS)) {
            BookEditor.create(format).use { editor ->
                allValidations.forEach { (range, spec) -> add(editor, dv, range, spec) }
                val before = read(editor, dv)
                val after = reopen(editor, format).use { read(it, dv) }
                assertEquals(format, before, after)
                assertEquals(format, allValidations.map { it.first }, after.map { it["range"] })
                assertEquals(format, listOf("list", "list", "whole", "decimal", "date", "time", "textLength", "custom", "any"), after.map { rule(it)["type"] })
                val list = rule(after[0])
                assertEquals(format, listOf("Yes", "No", "Maybe"), list["values"])
                assertEquals(format, false, list["showDropdown"])
                assertEquals(format, mapOf("title" to "Pick", "text" to "Yes or no"), list["prompt"])
                assertEquals(format, mapOf("title" to "Oops", "text" to "Not in the list", "style" to "warning"), list["error"])
                assertEquals(format, "D1:D3", rule(after[1])["formula"])
                assertEquals(format, listOf("between", 1.0, 10.0), listOf("operator", "min", "max").map { rule(after[2])[it] })
                assertEquals(format, listOf("gt", 0.5), listOf("operator", "min").map { rule(after[3])[it] })
                assertEquals(format, "info", (rule(after[3])["error"] as Map<*, *>)["style"])
                assertEquals(format, listOf("2024-01-01", "2024-12-31"), listOf("min", "max").map { rule(after[4])[it] })
                assertEquals(format, "18:00:00", rule(after[5])["max"])
                assertEquals(format, false, rule(after[6])["allowBlank"])
                assertEquals(format, "ISNUMBER(J1)", rule(after[7])["formula"])
                assertEquals(format, false, rule(after[7])["error"])
                assertEquals(format, false, rule(after[8])["error"])
            }
        }
    }

    @Test
    fun `a validation replaces the validations of its cells`() {
        for (format in listOf(XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLS)) {
            BookEditor.create(format).use { editor ->
                add(editor, dv, "A1:A10", """{"type":"whole","operator":"ge","min":0}""")
                add(editor, dv, "A5:A6", """{"type":"list","values":["a","b"]}""")
                val after = reopen(editor, format).use { read(it, dv) }
                assertEquals(format, listOf("A1:A4 A7:A10" to "whole", "A5:A6" to "list"), after.map { it["range"] to rule(it)["type"] })
            }
        }
    }

    @Test
    fun `clearRules cuts the range out of the rules and counts each rule once`() {
        for (format in listOf(XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLS)) {
            BookEditor.create(format).use { editor ->
                add(editor, cf, "A1:C3 E1:E3", """{"type":"expression","formula":"TRUE","style":{"fill":"#FF0000"}}""")
                add(editor, cf, "G1:G3", """{"type":"cellIs","operator":"gt","value":0,"style":{"fill":"#00FF00"}}""")
                add(editor, dv, "A1:A10", """{"type":"whole","operator":"ge","min":0}""")
                assertEquals(format, 1, clear(editor, "B2 E2"))
                assertEquals(format, listOf("A1:C1 A3:C3 A2 C2 E1 E3", "G1:G3"), read(editor, cf).map { it["range"] })
                assertEquals(format, 0, clear(editor, "Z99"))
                assertEquals(format, 1, clear(editor, "A1:Z100", dv))
                assertEquals(format, emptyList<Any>(), read(editor, dv))
                assertEquals(format, 2, read(editor, cf).size)
                val reopened = reopen(editor, format).use { read(it, cf) }
                assertEquals(format, read(editor, cf), reopened)
                assertEquals(format, 2, clear(editor, "A1:Z100"))
                assertEquals(format, emptyList<Any>(), reopen(editor, format).use { read(it, cf) })
            }
        }
    }

    @Test
    fun `a rule the plugin cannot map reads back as unknown`() {
        val workbook = XSSFWorkbook()
        val sheet = workbook.createSheet("Sheet1")
        sheet.ctWorksheet.addNewConditionalFormatting().apply {
            sqref = listOf("A1:A3")
            addNewCfRule().apply {
                type = STCfType.CONTAINS_TEXT
                operator = STConditionalFormattingOperator.CONTAINS_TEXT
                text = "x"
                priority = 1
                addFormula("NOT(ISERROR(SEARCH(\"x\",A1)))")
            }
        }
        val bytes = ByteArrayOutputStream().also { workbook.write(it) }.toByteArray()
        open(file(bytes, XlsxContract.FORMAT_XLSX)).use { book ->
            val read = read(book, cf)
            assertEquals(1, read.size)
            assertEquals("A1:A3", read[0]["range"])
            assertEquals("unknown", rule(read[0])["type"])
            assertTrue((rule(read[0])["description"] as String).contains("containsText"))
        }
    }

    @Test
    fun `the facade refuses bad requests and text workbooks hold no rules`() {
        BookEditor.create(XlsxContract.FORMAT_XLSX).use { editor ->
            val rule = """{"type":"expression","formula":"TRUE","style":{"fill":"#FF0000"}}"""
            expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { Rules.add(editor, options(XlsxContract.KEY_RANGE to "A1", XlsxContract.KEY_RULE to rule)) }
            expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { add(editor, "chart", "A1", rule) }
            expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { Rules.add(editor, options(XlsxContract.KEY_RULE_KIND to cf, XlsxContract.KEY_RULE to rule)) }
            expectFailure(XlsxErrorCodes.RANGE_INVALID) { add(editor, cf, "A1:", rule) }
            expectFailure(XlsxErrorCodes.RANGE_INVALID) { add(editor, cf, " ", rule) }
            expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { add(editor, cf, "A1", "{") }
            expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { add(editor, cf, "A1", """{"type":"sparkle"}""") }
            expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { add(editor, cf, "A1", """{"type":"expression","formula":"TRUE","colour":1}""") }
            expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { add(editor, dv, "A1", """{"type":"whole","operator":"between","min":1}""") }
            expectFailure(XlsxErrorCodes.SHEET_NOT_FOUND) {
                Rules.add(editor, options(XlsxContract.KEY_RULE_KIND to cf, XlsxContract.KEY_RANGE to "A1", XlsxContract.KEY_RULE to rule, XlsxContract.KEY_SHEET to "Nope"))
            }
            expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { Rules.read(editor.view, editor.workbook, options()) }
            assertEquals(emptyList<Any>(), read(editor, cf))
        }
        val csv = open(file("a,b\n1,2\n".toByteArray(), XlsxContract.FORMAT_CSV))
        BookEditor.of(csv).use { editor ->
            expectFailure(XlsxErrorCodes.UNSUPPORTED) { add(editor, cf, "A1", """{"type":"expression","formula":"TRUE","style":{"fill":"#FF0000"}}""") }
            expectFailure(XlsxErrorCodes.UNSUPPORTED) { add(editor, dv, "A1", """{"type":"any"}""") }
            assertEquals(0, clear(editor, "A1:B2"))
            assertEquals(emptyList<Any>(), Rules.read(editor.view, null, options(XlsxContract.KEY_RULE_KIND to dv)))
        }
    }

}
