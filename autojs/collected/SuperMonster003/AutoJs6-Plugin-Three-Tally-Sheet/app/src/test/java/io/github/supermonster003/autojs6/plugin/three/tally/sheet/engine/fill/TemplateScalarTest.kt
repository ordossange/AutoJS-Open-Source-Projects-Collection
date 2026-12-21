package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill.FillTestSupport.Companion.FORMATS
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill.FillTestSupport.Companion.cell
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill.FillTestSupport.Companion.date
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill.FillTestSupport.Companion.set
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill.FillTestSupport.Companion.value
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.expectFailure
import org.apache.poi.hssf.usermodel.HSSFRichTextString
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.DateUtil
import org.apache.poi.xssf.usermodel.XSSFRichTextString
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

/**
 * Template parsing and scalar values (roadmap P9.1): the lexer, paths, scopes, value types, the three `missing`
 * policies, escapes, in-cell conditions, rich text, sheet names and the checks of the scanner.
 * zh-CN: 模板解析与标量 (路线图 P9.1): 词法, 路径, 作用域, 值类型, 三种 `missing` 策略, 转义, 单元格内条件, 富文本, sheet 名与扫描器的检查.
 */
class TemplateScalarTest {

    @get:Rule
    val temp = TemporaryFolder()

    private val support by lazy { FillTestSupport(temp) }

    private fun tags(text: String): List<Tag> = TemplateLexer.lex(text) { "" }.filterIsInstance<Tag>()

    private fun path(text: String) = FillPath.parse(text) { "" }

    private fun invalid(block: () -> Any?): XlsxFailure = expectFailure(XlsxErrorCodes.INVALID_ARGUMENT, block)

    /** Fills a one-cell template in [format] and answers the sheet. zh-CN: 填充单单元格模板并返回工作表. */
    private fun one(text: Any?, data: Map<String, Any?>, format: String = XlsxContract.FORMAT_XLSX, missing: String = XlsxContract.MISSING_BLANK, dateFormat: String? = null) =
        support.cells(format, "Sheet1", "A1" to text).let { editor ->
            support.fill(editor, data, missing, dateFormat)
            editor.workbook.getSheetAt(0)
        }

    private fun filledText(text: String, data: Map<String, Any?>, missing: String = XlsxContract.MISSING_BLANK): Any? = value(one(text, data, missing = missing), "A1")

    // Lexer. zh-CN: 词法.

    @Test
    fun plainTextHasNoTags() {
        assertTrue(TemplateLexer.plain("Total: 3"))
        assertEquals(1, TemplateLexer.lex("Total") { "" }.size)
    }

    @Test
    fun singleValueTag() {
        val tag = tags("{{name}}").single()
        assertEquals(TagKind.VALUE, tag.kind)
        assertEquals("name", tag.path.source)
    }

    @Test
    fun textAndTagPiecesKeepTheirSourceRanges() {
        val pieces = TemplateLexer.lex("Hi {{name}}!") { "" }
        assertEquals(3, pieces.size)
        assertEquals(listOf(0 to 3, 3 to 11, 11 to 12), pieces.map { it.start to it.end })
    }

    @Test
    fun spacesInsideBracesAreTrimmed() {
        assertEquals("user.name", tags("{{  user.name  }}").single().path.source)
        assertEquals(TagKind.ROWS, tags("{{ #items }}").single().kind)
    }

    @Test
    fun everySigilHasItsKind() {
        val kinds = tags("{{#a}}{{>b}}{{?c}}{{^d}}{{?>e}}{{^>f}}{{/g}}{{image:h}}{{i}}").map { it.kind }
        assertEquals(
            listOf(TagKind.ROWS, TagKind.COLUMNS, TagKind.WHEN, TagKind.UNLESS, TagKind.COLUMN_WHEN, TagKind.COLUMN_UNLESS, TagKind.CLOSE, TagKind.IMAGE, TagKind.VALUE),
            kinds,
        )
    }

    @Test
    fun escapedBracesAreText() {
        val pieces = TemplateLexer.lex("a \\{{b}} c") { "" }
        assertTrue(pieces.all { it is Text })
        assertEquals("a {{b}} c", pieces.joinToString("") { (it as Text).text })
    }

    @Test
    fun escapeThenTag() {
        val pieces = TemplateLexer.lex("\\{{x}}={{x}}") { "" }
        assertEquals(1, pieces.count { it is Tag })
        assertEquals("{{x}}=", pieces.filterIsInstance<Text>().joinToString("") { it.text })
    }

    @Test
    fun unclosedBracesFailWithThePosition() {
        val e = invalid { TemplateLexer.lex("ab {{name") { "" } }
        assertTrue(e.message!!, e.message!!.contains("character 4"))
    }

    @Test
    fun emptyPlaceholderFails() {
        invalid { TemplateLexer.lex("{{  }}") { "" } }
    }

    @Test
    fun sigilWithoutPathFails() {
        invalid { TemplateLexer.lex("{{#}}") { "" } }
        invalid { TemplateLexer.lex("{{image:}}") { "" } }
    }

    @Test
    fun closingBracesAloneAreText() {
        assertTrue(TemplateLexer.lex("a }} b") { "" }.all { it is Text })
    }

    @Test
    fun bracesInsideAPathFail() {
        invalid { TemplateLexer.lex("{{{a}}}") { "" } }
    }

    // Paths. zh-CN: 路径.

    @Test
    fun dottedPath() {
        val p = path("user.address.city")
        assertEquals("user", (p.head as FillPath.Head.Key).name)
        assertEquals(listOf("address", "city"), p.steps.map { (it as FillPath.Step.Key).name })
    }

    @Test
    fun indexPath() {
        val p = path("list[2].id")
        assertEquals(2, (p.steps[0] as FillPath.Step.Index).index)
        assertEquals("id", (p.steps[1] as FillPath.Step.Key).name)
    }

    @Test
    fun negativeIndexCountsFromTheEnd() {
        val scope = DataScope(mapOf("list" to listOf(1.0, 2.0, 3.0)), null)
        assertEquals(3.0, scope.lookup(path("list[-1]")).value)
    }

    @Test
    fun quotedKeys() {
        val scope = DataScope(mapOf("map" to mapOf("a.b" to "dot", "c]d" to "bracket")), null)
        assertEquals("dot", scope.lookup(path("map[\"a.b\"]")).value)
        assertEquals("bracket", scope.lookup(path("map['c]d']")).value)
    }

    @Test
    fun loopVariableAsIndex() {
        val root = DataScope(mapOf("other" to listOf("x", "y", "z")), null)
        val item = root.child("b", 1, 3)
        assertEquals("y", item.lookup(path("other[\$index]")).value)
    }

    @Test
    fun leadingSubscriptIndexesTheCurrentItem() {
        val scope = DataScope(null, null).child(listOf("a", "b"), 0, 1)
        assertEquals("b", scope.lookup(path("[1]")).value)
    }

    @Test
    fun dotIsTheCurrentItem() {
        val scope = DataScope(mapOf("x" to 1.0), null).child("item", 0, 1)
        assertEquals("item", scope.lookup(path(".")).value)
    }

    @Test
    fun loopVariableTakesNoMembers() {
        invalid { path("\$index.x") }
    }

    @Test
    fun badSubscriptFails() {
        invalid { path("list[x]") }
        invalid { path("list[1") }
        invalid { path("list['a]") }
    }

    @Test
    fun emptyNameAfterDotFails() {
        invalid { path("user..name") }
        invalid { path("user.") }
    }

    @Test
    fun keysMayHoldSpaces() {
        assertEquals("first name", (path("first name").head as FillPath.Head.Key).name)
    }

    // Scopes. zh-CN: 作用域.

    @Test
    fun lookupWalksTheScopeChain() {
        val root = DataScope(mapOf("company" to "Acme", "name" to "root"), null)
        val item = root.child(mapOf("name" to "Ann"), 0, 1)
        assertEquals("Ann", item.lookup(path("name")).value)
        assertEquals("Acme", item.lookup(path("company")).value)
    }

    @Test
    fun explicitNullIsFound() {
        val lookup = DataScope(mapOf("x" to null), null).lookup(path("x"))
        assertTrue(lookup.found)
        assertNull(lookup.value)
    }

    @Test
    fun missingKeysAndIndexesAreNotFound() {
        val scope = DataScope(mapOf("list" to listOf(1.0), "user" to mapOf("a" to 1.0)), null)
        assertFalse(scope.lookup(path("nope")).found)
        assertFalse(scope.lookup(path("list[3]")).found)
        assertFalse(scope.lookup(path("user.b")).found)
        assertFalse(scope.lookup(path("user.a.b")).found)
    }

    @Test
    fun loopVariables() {
        val root = DataScope(mapOf<String, Any?>(), null)
        val first = root.child("a", 0, 3)
        val last = root.child("c", 2, 3)
        assertEquals(0.0, first.lookup(path("\$index")).value)
        assertEquals(1.0, first.lookup(path("\$number")).value)
        assertEquals(true, first.lookup(path("\$first")).value)
        assertEquals(false, first.lookup(path("\$last")).value)
        assertEquals(true, last.lookup(path("\$last")).value)
        assertEquals(3.0, last.lookup(path("\$number")).value)
    }

    @Test
    fun loopVariablesOutsideLoopsAreMissing() {
        assertFalse(DataScope(mapOf<String, Any?>(), null).lookup(path("\$index")).found)
    }

    @Test
    fun loopVariablesOfANestedLoopAreTheInnerOnes() {
        val outer = DataScope(mapOf<String, Any?>(), null).child("o", 4, 5)
        val inner = outer.child("i", 1, 2)
        assertEquals(1.0, inner.lookup(path("\$index")).value)
        assertEquals(true, inner.lookup(path("\$last")).value)
    }

    @Test
    fun truthiness() {
        listOf(null, false, 0.0, Double.NaN, "", emptyList<Any?>()).forEach { assertFalse("$it", DataScope.truthy(it)) }
        listOf(true, 1.0, -2.0, "0", listOf(0.0), emptyMap<String, Any?>(), date(2026, 1, 1)).forEach { assertTrue("$it", DataScope.truthy(it)) }
    }

    @Test
    fun itemsOfABlock() {
        assertEquals(listOf(1.0, 2.0), DataScope.items(listOf(1.0, 2.0)))
        assertEquals(1, DataScope.items(mapOf("a" to 1.0)).size)
        assertEquals(0, DataScope.items(false).size)
        assertEquals(0, DataScope.items(null).size)
    }

    // Values by type. zh-CN: 按类型写入的值.

    @Test
    fun loneNumberIsNumeric() {
        for (format in FORMATS) {
            val sheet = one("{{n}}", mapOf("n" to 12.5), format)
            assertEquals(CellType.NUMERIC, cell(sheet, "A1")!!.cellType)
            assertEquals(12.5, value(sheet, "A1"))
        }
    }

    @Test
    fun loneStringIsText() {
        for (format in FORMATS) assertEquals("Ann", value(one("{{name}}", mapOf("name" to "Ann"), format), "A1"))
    }

    @Test
    fun loneBooleanIsBoolean() {
        for (format in FORMATS) {
            val sheet = one("{{ok}}", mapOf("ok" to true), format)
            assertEquals(CellType.BOOLEAN, cell(sheet, "A1")!!.cellType)
        }
    }

    @Test
    fun loneDateGetsTheDefaultDateFormat() {
        for (format in FORMATS) {
            val sheet = one("{{when}}", mapOf("when" to date(2026, 3, 4, 5, 6)), format)
            val c = cell(sheet, "A1")!!
            assertTrue(DateUtil.isCellDateFormatted(c))
            assertEquals("yyyy-mm-dd hh:mm:ss", c.cellStyle.dataFormatString)
        }
    }

    @Test
    fun loneDateKeepsTheDateFormatOfTheTemplate() {
        for (format in FORMATS) {
            val editor = support.editor(format) { workbook ->
                val sheet = workbook.createSheet("Sheet1")
                set(sheet, "A1", "{{when}}")
                val style = workbook.createCellStyle()
                style.dataFormat = workbook.createDataFormat().getFormat("dd/mm/yyyy")
                cell(sheet, "A1")!!.cellStyle = style
            }
            support.fill(editor, mapOf("when" to date(2026, 3, 4)), dateFormat = "yyyy")
            assertEquals("dd/mm/yyyy", cell(editor.workbook.getSheetAt(0), "A1")!!.cellStyle.dataFormatString)
        }
    }

    @Test
    fun loneDateTakesTheDateFormatOption() {
        val sheet = one("{{when}}", mapOf("when" to date(2026, 3, 4)), dateFormat = "yyyy/mm/dd")
        assertEquals("yyyy/mm/dd", cell(sheet, "A1")!!.cellStyle.dataFormatString)
    }

    @Test
    fun loneNullClearsTheCellAndKeepsTheStyle() {
        for (format in FORMATS) {
            val editor = support.editor(format) { workbook ->
                val sheet = workbook.createSheet("Sheet1")
                set(sheet, "A1", "{{x}}")
                val style = workbook.createCellStyle()
                style.wrapText = true
                cell(sheet, "A1")!!.cellStyle = style
            }
            val report = support.fill(editor, mapOf("x" to null))
            val c = cell(editor.workbook.getSheetAt(0), "A1")!!
            assertEquals(CellType.BLANK, c.cellType)
            assertTrue(c.cellStyle.wrapText)
            assertTrue(report.all().isEmpty())
        }
    }

    @Test
    fun formulaObjectWritesAFormula() {
        for (format in FORMATS) {
            val sheet = one("{{total}}", mapOf("total" to mapOf("f" to "SUM(1,2)")), format)
            assertEquals("=SUM(1,2)", value(sheet, "A1"))
        }
    }

    @Test
    fun formulaObjectIsEvaluatedOnSave() {
        val editor = support.cells(XlsxContract.FORMAT_XLSX, "Sheet1", "A1" to "{{t}}")
        support.fill(editor, mapOf("t" to mapOf("f" to "2*21")))
        assertEquals(42.0, support.saved(editor).getSheetAt(0).getRow(0).getCell(0).numericCellValue, 0.0)
    }

    @Test
    fun stringsStartingWithEqualsStayText() {
        assertEquals("=1+1", filledText("{{x}}", mapOf("x" to "=1+1")))
    }

    @Test
    fun unknownKeysOfACellObjectFail() {
        invalid { one("{{x}}", mapOf("x" to mapOf("name" to "Ann"))) }
    }

    @Test
    fun loneArrayFails() {
        val e = invalid { one("{{list}}", mapOf("list" to listOf(1.0))) }
        assertEquals("Sheet1", e.sheet)
        assertEquals("A1", e.ref)
    }

    // Mixed text. zh-CN: 混排文本.

    @Test
    fun wholeNumbersInTextHaveNoFraction() {
        assertEquals("Qty 3", filledText("Qty {{n}}", mapOf("n" to 3.0)))
    }

    @Test
    fun fractionsInTextArePlain() {
        assertEquals("0.1 / 1.25 / 0.00001", filledText("{{a}} / {{b}} / {{c}}", mapOf("a" to 0.1, "b" to 1.25, "c" to 0.00001)))
    }

    @Test
    fun largeNumbersInTextArePlain() {
        assertEquals("x 12345678901234567000", filledText("x {{n}}", mapOf("n" to 1.2345678901234567e19)))
    }

    @Test
    fun booleansInText() {
        assertEquals("ok: true", filledText("ok: {{b}}", mapOf("b" to true)))
    }

    @Test
    fun nullInTextIsNothing() {
        assertEquals("[]", filledText("[{{x}}]", mapOf("x" to null)))
    }

    @Test
    fun datesInTextAtMidnight() {
        assertEquals("on 2026-03-04", filledText("on {{d}}", mapOf("d" to date(2026, 3, 4))))
    }

    @Test
    fun datesInTextWithTime() {
        assertEquals("at 2026-03-04 05:06:00", filledText("at {{d}}", mapOf("d" to date(2026, 3, 4, 5, 6))))
    }

    @Test
    fun datesInTextFollowTheDateFormat() {
        val sheet = one("on {{d}}", mapOf("d" to date(2026, 3, 4)), dateFormat = "dd.mm.yyyy")
        assertEquals("on 04.03.2026", value(sheet, "A1"))
    }

    @Test
    fun objectsInTextFail() {
        val e = invalid { one("x {{o}}", mapOf("o" to mapOf("a" to 1.0))) }
        assertEquals("A1", e.ref)
    }

    @Test
    fun severalTagsInOneCell() {
        assertEquals("Ann Lee (42)", filledText("{{first}} {{last}} ({{age}})", mapOf("first" to "Ann", "last" to "Lee", "age" to 42.0)))
    }

    @Test
    fun aLoneTagWithSpacesAroundIsText() {
        val sheet = one(" {{n}}", mapOf("n" to 5.0))
        assertEquals(" 5", value(sheet, "A1"))
    }

    @Test
    fun nestedPathsInText() {
        assertEquals("Paris, FR", filledText("{{a.city}}, {{a.country}}", mapOf("a" to mapOf("city" to "Paris", "country" to "FR"))))
    }

    @Test
    fun cellsWithoutTagsStayAsTheyAre() {
        for (format in FORMATS) {
            val editor = support.cells(format, "Sheet1", "A1" to "plain", "A2" to 3.0, "A3" to "=1+2", "A4" to true)
            support.fill(editor, mapOf())
            val sheet = editor.workbook.getSheetAt(0)
            assertEquals("plain", value(sheet, "A1"))
            assertEquals(3.0, value(sheet, "A2"))
            assertEquals("=1+2", value(sheet, "A3"))
            assertEquals(true, value(sheet, "A4"))
        }
    }

    @Test
    fun escapedTagsInCells() {
        assertEquals("{{name}} is Ann", filledText("\\{{name}} is {{name}}", mapOf("name" to "Ann")))
    }

    @Test
    fun textAboveTheCellLimitFails() {
        expectFailure(XlsxErrorCodes.LIMIT_EXCEEDED) { one("x{{s}}", mapOf("s" to "a".repeat(32_767))) }
    }

    @Test
    fun valuesFromTheWholeDataPath() {
        assertEquals(7.0, value(one("{{a.b[1].c}}", mapOf("a" to mapOf("b" to listOf(mapOf("c" to 1.0), mapOf("c" to 7.0))))), "A1"))
    }

    // Missing values. zh-CN: 缺失值.

    @Test
    fun missingBlankClearsALoneTag() {
        val editor = support.cells(XlsxContract.FORMAT_XLSX, "Sheet1", "A1" to "{{nope}}")
        val report = support.fill(editor, mapOf())
        assertNull(value(editor.workbook.getSheetAt(0), "A1"))
        assertEquals(listOf("TEMPLATE_MISSING_VALUE: nope (first at 'Sheet1'!A1)"), report.all())
    }

    @Test
    fun missingBlankDropsTheTagFromText() {
        assertEquals("Hi !", filledText("Hi {{nope}}!", mapOf()))
    }

    @Test
    fun missingKeepKeepsALoneTag() {
        assertEquals("{{nope}}", filledText("{{nope}}", mapOf(), XlsxContract.MISSING_KEEP))
    }

    @Test
    fun missingKeepKeepsTheTagInText() {
        assertEquals("Hi {{ nope }} and Ann", filledText("Hi {{ nope }} and {{name}}", mapOf("name" to "Ann"), XlsxContract.MISSING_KEEP))
    }

    @Test
    fun missingKeepStillWarns() {
        val editor = support.cells(XlsxContract.FORMAT_XLSX, "Sheet1", "B2" to "{{nope}}")
        val report = support.fill(editor, mapOf(), XlsxContract.MISSING_KEEP)
        assertEquals(1, report.all().size)
    }

    @Test
    fun missingErrorNamesTheSheetAndCell() {
        for (format in FORMATS) {
            val editor = support.cells(format, "Data", "C7" to "x {{nope}}")
            val e = invalid { support.fill(editor, mapOf(), XlsxContract.MISSING_ERROR) }
            assertEquals("Data", e.sheet)
            assertEquals("C7", e.ref)
            assertTrue(e.message!!, e.message!!.contains("nope"))
        }
    }

    @Test
    fun missingWarningsComeOncePerPath() {
        val editor = support.cells(XlsxContract.FORMAT_XLSX, "Sheet1", "A1" to "{{a}}", "A2" to "{{a}}", "A3" to "{{b}}")
        val report = support.fill(editor, mapOf())
        assertEquals(2, report.all().size)
        assertTrue(report.all()[0].endsWith("'Sheet1'!A1)"))
    }

    @Test
    fun missingWarningsStopAtAHundred() {
        val cells = (1..150).map { "A$it" to "{{k$it}}" }.toTypedArray()
        val editor = support.cells(XlsxContract.FORMAT_XLSX, "Sheet1", *cells)
        val report = support.fill(editor, mapOf())
        assertEquals(101, report.all().size)
        assertEquals("50 more template warnings were dropped", report.all().last())
    }

    @Test
    fun explicitNullIsNotMissing() {
        val editor = support.cells(XlsxContract.FORMAT_XLSX, "Sheet1", "A1" to "x{{a}}")
        assertTrue(support.fill(editor, mapOf("a" to null), XlsxContract.MISSING_ERROR).all().isEmpty())
    }

    @Test
    fun unknownMissingPolicyIsRejected() {
        try {
            FillReport("skip")
            throw AssertionError("expected a failure")
        } catch (e: IllegalArgumentException) {
            assertTrue(e.message!!.contains("skip"))
        }
    }

    // In-cell conditions. zh-CN: 单元格内条件.

    @Test
    fun inCellConditionKeepsTextWhenTrue() {
        assertEquals("Total (paid)", filledText("Total{{?paid}} (paid){{/paid}}", mapOf("paid" to true)))
    }

    @Test
    fun inCellConditionDropsTextWhenFalse() {
        assertEquals("Total", filledText("Total{{?paid}} (paid){{/paid}}", mapOf("paid" to false)))
    }

    @Test
    fun invertedInCellCondition() {
        assertEquals("Total (due)", filledText("Total{{^paid}} (due){{/paid}}{{?paid}} (paid){{/paid}}", mapOf("paid" to 0.0)))
    }

    @Test
    fun inCellConditionWithAMissingPathUnderKeep() {
        assertEquals("a{{?x}}b{{/x}}", filledText("a{{?x}}b{{/x}}", mapOf(), XlsxContract.MISSING_KEEP))
    }

    @Test
    fun inCellConditionWithAMissingPathUnderBlankIsFalse() {
        assertEquals("a", filledText("a{{?x}}b{{/x}}", mapOf()))
        assertEquals("ab", filledText("a{{^x}}b{{/x}}", mapOf()))
    }

    @Test
    fun inCellConditionAroundALoneValueWritesItsType() {
        val sheet = one("{{?show}}{{n}}{{/show}}", mapOf("show" to true, "n" to 9.0))
        assertEquals(9.0, value(sheet, "A1"))
    }

    @Test
    fun inCellConditionThatDropsEverythingBlanksTheCell() {
        assertNull(filledText("{{?show}}x{{/show}}", mapOf("show" to "")))
    }

    @Test
    fun nestedInCellConditions() {
        assertEquals("ab", filledText("{{?a}}a{{?b}}b{{/b}}{{^c}}{{/c}}{{/a}}", mapOf("a" to 1.0, "b" to "y", "c" to true)))
    }

    // Rich text. zh-CN: 富文本.

    @Test
    fun richTextKeepsTheRunsInXlsx() {
        val editor = support.editor(XlsxContract.FORMAT_XLSX) { workbook ->
            val sheet = workbook.createSheet("Sheet1")
            val bold = workbook.createFont().apply { bold = true }
            val rich = XSSFRichTextString("Hi {{name}}!")
            rich.applyFont(3, 11, bold)
            sheet.createRow(0).createCell(0).setCellValue(rich)
        }
        support.fill(editor, mapOf("name" to "Ann"))
        val rich = cell(editor.workbook.getSheetAt(0), "A1")!!.richStringCellValue as XSSFRichTextString
        assertEquals("Hi Ann!", rich.string)
        assertFalse(rich.getFontAtIndex(0)?.bold == true)
        assertTrue(rich.getFontAtIndex(3)!!.bold)
        assertTrue(rich.getFontAtIndex(5)!!.bold)
        assertFalse(rich.getFontAtIndex(6)?.bold == true)
    }

    @Test
    fun richTextLiteralRunsSurviveAroundValues() {
        val editor = support.editor(XlsxContract.FORMAT_XLSX) { workbook ->
            val sheet = workbook.createSheet("Sheet1")
            val italic = workbook.createFont().apply { italic = true }
            val rich = XSSFRichTextString("ab{{x}}cd")
            rich.applyFont(0, 1, italic)
            rich.applyFont(8, 9, italic)
            sheet.createRow(0).createCell(0).setCellValue(rich)
        }
        support.fill(editor, mapOf("x" to "XYZ"))
        val rich = cell(editor.workbook.getSheetAt(0), "A1")!!.richStringCellValue as XSSFRichTextString
        assertEquals("abXYZcd", rich.string)
        assertTrue(rich.getFontAtIndex(0)!!.italic)
        assertFalse(rich.getFontAtIndex(1)?.italic == true)
        assertTrue(rich.getFontAtIndex(6)!!.italic)
    }

    @Test
    fun richTextKeepsTheRunsInXls() {
        var boldIndex = -1
        val editor = support.editor(XlsxContract.FORMAT_XLS) { workbook ->
            val sheet = workbook.createSheet("Sheet1")
            val bold = workbook.createFont().apply { bold = true }
            boldIndex = bold.index
            val rich = HSSFRichTextString("Hi {{name}}!")
            rich.applyFont(3, 11, bold)
            sheet.createRow(0).createCell(0).setCellValue(rich)
        }
        support.fill(editor, mapOf("name" to "Ann"))
        val rich = cell(editor.workbook.getSheetAt(0), "A1")!!.richStringCellValue as HSSFRichTextString
        assertEquals("Hi Ann!", rich.string)
        assertEquals(boldIndex, rich.getFontAtIndex(4).toInt())
        assertTrue(rich.getFontAtIndex(0).toInt() != boldIndex)
    }

    @Test
    fun plainCellsStayPlain() {
        val sheet = one("Hi {{name}}", mapOf("name" to "Ann"))
        assertEquals(0, cell(sheet, "A1")!!.richStringCellValue.numFormattingRuns())
    }

    // Sheet names. zh-CN: sheet 名.

    @Test
    fun sheetNameValues() {
        for (format in FORMATS) {
            val editor = support.cells(format, "Report {{year}}", "A1" to "x")
            support.fill(editor, mapOf("year" to 2026.0))
            assertEquals("Report 2026", editor.workbook.getSheetName(0))
        }
    }

    @Test
    fun sheetNamesLoseInvalidCharacters() {
        val editor = support.cells(XlsxContract.FORMAT_XLSX, "{{n}}", "A1" to "x")
        support.fill(editor, mapOf("n" to "'a/b:c?'"))
        assertEquals("_a_b_c__", editor.workbook.getSheetName(0))
    }

    @Test
    fun sheetNamesAreCutTo31Characters() {
        val editor = support.cells(XlsxContract.FORMAT_XLSX, "{{n}}", "A1" to "x")
        support.fill(editor, mapOf("n" to "x".repeat(40)))
        assertEquals(31, editor.workbook.getSheetName(0).length)
    }

    @Test
    fun takenSheetNamesGetANumber() {
        val editor = support.editor(XlsxContract.FORMAT_XLSX) { workbook ->
            workbook.createSheet("Data")
            workbook.createSheet("{{n}}")
        }
        support.fill(editor, mapOf("n" to "data"))
        assertEquals("data (2)", editor.workbook.getSheetName(1))
    }

    @Test
    fun emptySheetNamesBecomeSheet() {
        val editor = support.cells(XlsxContract.FORMAT_XLSX, "{{n}}", "A1" to "x")
        support.fill(editor, mapOf("n" to ""))
        assertEquals("Sheet", editor.workbook.getSheetName(0))
    }

    @Test
    fun missingSheetNameValueWarnsWithoutACell() {
        val editor = support.cells(XlsxContract.FORMAT_XLSX, "T {{n}}", "A1" to "x")
        val report = support.fill(editor, mapOf())
        assertEquals("T", editor.workbook.getSheetName(0))
        assertEquals(listOf("TEMPLATE_MISSING_VALUE: n (first at the name of the sheet 'T {{n}}')"), report.all())
    }

    @Test
    fun sheetNamesTakeOnlyValues() {
        val e = invalid { support.fill(support.cells(XlsxContract.FORMAT_XLSX, "a{{^x}}", "A1" to "x"), mapOf()) }
        assertEquals("a{{^x}}", e.sheet)
    }

    // Checks of the scanner. zh-CN: 扫描器的检查.

    private fun scanFails(vararg cells: Pair<String, Any?>): XlsxFailure =
        invalid { support.fill(support.cells(XlsxContract.FORMAT_XLSX, "S", *cells), mapOf("a" to listOf(1.0))) }

    @Test
    fun unclosedBlockFailsAtItsCell() {
        val e = scanFails("B3" to "{{#a}}")
        assertEquals("S", e.sheet)
        assertEquals("B3", e.ref)
    }

    @Test
    fun mismatchedCloseFails() {
        val e = scanFails("A1" to "{{#a}}", "A2" to "{{/b}}")
        assertEquals("A2", e.ref)
    }

    @Test
    fun closeWithoutOpenFails() {
        assertEquals("C1", scanFails("C1" to "{{/a}}").ref)
    }

    @Test
    fun blocksNestAtMostFourDeep() {
        val e = scanFails("A1" to "{{#a}}", "A2" to "{{#b}}", "A3" to "{{#c}}", "A4" to "{{#d}}", "A5" to "{{#e}}{{/e}}", "A6" to "{{/d}}{{/c}}{{/b}}{{/a}}")
        assertEquals("A5", e.ref)
        assertTrue(e.message!!.contains("5 deep"))
    }

    @Test
    fun fourNestedBlocksAreAllowed() {
        val editor = support.cells(XlsxContract.FORMAT_XLSX, "S", "A1" to "{{#a}}", "A2" to "{{#b}}", "A3" to "{{#c}}", "A4" to "{{#d}}x{{/d}}", "A5" to "{{/c}}{{/b}}{{/a}}")
        support.fill(editor, mapOf())
    }

    @Test
    fun syntaxErrorsNameTheirCell() {
        assertEquals("D4", scanFails("D4" to "x {{a").ref)
    }

    @Test
    fun imagesStandAlone() {
        assertEquals("A1", scanFails("A1" to "Logo: {{image:logo}}").ref)
        scanFails("A1" to "{{image:a}}{{b}}")
    }

    @Test
    fun columnBlocksCloseOnTheirRow() {
        assertEquals("A2", scanFails("A1" to "{{>a}}", "A2" to "{{/a}}").ref)
    }

    @Test
    fun overlappingColumnBlocksFail() {
        scanFails("A1" to "{{>a}}", "C1" to "{{/a}}", "B2" to "{{>b}}", "D2" to "{{/b}}")
    }

    @Test
    fun columnBlocksDoNotNest() {
        scanFails("A1" to "{{>a}}", "B1" to "{{>b}}{{/b}}", "C1" to "{{/a}}")
    }

    @Test
    fun siblingRowBlocksDoNotShareARow() {
        assertEquals("B1", scanFails("A1" to "{{#a}}", "B1" to "{{/a}}{{#b}}", "A2" to "{{/b}}").ref)
    }

    @Test
    fun inCellConditionsHoldNoBlocks() {
        scanFails("A1" to "{{?x}}{{#a}}{{/a}}{{/x}}")
    }

    @Test
    fun columnBlocksHoldNoRowBlocks() {
        scanFails("A1" to "{{>a}}", "B1" to "{{#b}}{{/b}}", "C1" to "{{/a}}")
    }

    @Test
    fun theWholeWorkbookIsCheckedBeforeAnyChange() {
        val editor = support.editor(XlsxContract.FORMAT_XLSX) { workbook ->
            set(workbook.createSheet("One"), "A1", "{{name}}")
            set(workbook.createSheet("Two"), "A1", "{{#bad}}")
        }
        val e = invalid { support.fill(editor, mapOf("name" to "Ann")) }
        assertEquals("Two", e.sheet)
        assertEquals("{{name}}", value(editor.workbook.getSheetAt(0), "A1"))
    }

}
