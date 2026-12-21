package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules.ConditionalFormats
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules.Rules
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules.Validations
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.ToolSupport
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.apache.poi.hssf.record.SupBookRecord
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.formula.ptg.FuncVarPtg
import org.apache.poi.ss.formula.ptg.IntPtg
import org.apache.poi.ss.formula.ptg.NamePtg
import org.apache.poi.ss.formula.ptg.NameXPtg
import org.apache.poi.ss.formula.ptg.Ptg
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.ComparisonOperator
import org.apache.poi.ss.usermodel.DataValidationConstraint
import org.apache.poi.ss.usermodel.IndexedColors
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.ss.util.CellRangeAddress
import org.apache.poi.ss.util.CellRangeAddressList
import org.apache.poi.ss.util.CellReference
import org.apache.poi.xssf.usermodel.XSSFColor
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract as C
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.File

/**
 * Roadmap Q214 (a), Q234 (a), decisions D408 - D410: functions added since Excel 2007 in the conditional formats, data
 * validations and defined names of a workbook are stored the way Excel 16 stores them. The workbook is the one Excel 16
 * saved for the comparison (`excel_make_future.ps1`, roadmap appendix F); in xls each expected token list is the one of
 * Excel's file, the classes of its tokens included, except the operands of an operator inside a name, which POI gives
 * value class and Excel array class (both compute alike). With `TALLY_XLS_FUTURE_DIR` set, the files are also written
 * there for the recalculation in Excel 16 and LibreOffice.
 * zh-CN: 路线图 Q214 (a), Q234 (a), 决策 D408 - D410: 工作簿条件格式, 数据有效性与定义名称中 Excel 2007 起新增的函数按 Excel 16 的方式保存.
 * 工作簿即 Excel 16 为比对所存的那份 (`excel_make_future.ps1`, 路线图附录 F); xls 中每条期望记号序列都取自 Excel 存的文件, 包括记号的类,
 * 只有名称里运算符的操作数例外: POI 给的是值类, Excel 给的是数组类 (两者计算结果相同). 设置 `TALLY_XLS_FUTURE_DIR` 时, 这些文件还会写到该目录,
 * 供 Excel 16 与 LibreOffice 重算核对.
 */
class XlsFutureRulesTest {

    @get:Rule
    val temp = TemporaryFolder()

    private fun options(vararg entries: Pair<String, Any?>) =
        XlsxOptions(MapValues(mapOf(C.KEY_CONTRACT_VERSION to ThreeTallySheetContract.CONTRACT_VERSION, *entries)))

    private fun rule(editor: BookEditor, kind: String, range: String, json: String) =
        Rules.add(editor, options(C.KEY_RULE_KIND to kind, C.KEY_RANGE to range, C.KEY_RULE to json, C.KEY_SHEET to "Data"))

    /** [text] with `~` for `$` and `'` for `"`, a JSON string. zh-CN: 把 [text] 中的 `~` 换成 `$`, `'` 换成 `"` 的 JSON 字符串. */
    private fun j(text: String): String = text.replace('~', '$').replace("'", "\\\"")

    /**
     * The workbook of excel_make_future.ps1 in [format], written through the plugin; the names, for which the plugin has
     * no call, with their function names stored as the format stores them.
     * zh-CN: 经插件写入的 excel_make_future.ps1 工作簿, 格式为 [format]; 插件没有定义名称的调用, 名称直接写入, 函数名按该格式的写法保存.
     */
    private fun build(format: String): BookEditor = BookEditor.create(format).also { editor ->
        val workbook = editor.workbook
        workbook.createSheet("Data")
        val data = (1..5).joinToString(",") { r -> """{"ref":"A$r","v":${2 * r}},{"ref":"B$r","v":${r - 1}}""" }
        editor.setCells(options(C.KEY_ENTRIES to "[$data]", C.KEY_SHEET to "Data"))
        val dataIndex = workbook.getSheetIndex("Data")
        for ((name, text) in listOf(
            "RatioName" to "IFERROR(Data!~A~1/Data!~B~1,0)",
            "SpreadName" to "STDEV.S(Data!~A~1:~A~5)",
            "LocalName" to "CONCAT(Data!~A~1,Data!~B~1)",
        )) {
            workbook.createName().apply {
                nameName = name
                if (name == "LocalName") sheetIndex = dataIndex
                refersToFormula = XlsFutureFunctions.prepare(workbook, text.replace('~', '$'))
            }
        }
        val cells = """[{"ref":"C1","f":"IFERROR(A1/B1,0)"},{"ref":"C2","f":"STDEV.S(A1:A5)"},
            {"ref":"H1","f":"RatioName"},{"ref":"H2","f":"SpreadName"},{"ref":"H3","f":"LocalName"}]"""
        editor.setCells(options(C.KEY_ENTRIES to cells, C.KEY_SHEET to "Data"))
        val red = """"style":{"fill":"#FF0000"}"""
        rule(editor, C.RULE_CONDITIONAL_FORMAT, "D1:D5", j("""{"type":"expression","formula":"IFERROR(A1/B1,0)>1",$red}"""))
        rule(editor, C.RULE_CONDITIONAL_FORMAT, "E1:E5", j("""{"type":"expression","formula":"STDEV.S(~A~1:~A~5)>A1",$red}"""))
        rule(
            editor, C.RULE_CONDITIONAL_FORMAT, "I1:I5",
            j("""{"type":"cellIs","operator":"between","value":"=IFERROR(A1,0)","value2":"=SUMIFS(~A~1:~A~5,~B~1:~B~5,'>0')",$red}"""),
        )
        rule(editor, C.RULE_VALIDATION, "F1:F5", j("""{"type":"custom","formula":"IFERROR(A1,0)>0"}"""))
        rule(editor, C.RULE_VALIDATION, "G1:G5", j("""{"type":"whole","operator":"between","min":"=IFERROR(A1,0)","max":"=STDEV.S(~A~1:~A~5)"}"""))
    }

    private fun save(editor: BookEditor, format: String): ByteArray {
        val out = ByteArrayOutputStream()
        Saver.save(editor, format, null, true, out, temp.newFolder(), null)
        return out.toByteArray()
    }

    /**
     * [editor]'s workbook copied the way the merge, split and dedupe tools copy it (conditional formats included; a plain
     * save across xls and xlsx leaves them out with a warning) and written as [format].
     * zh-CN: 按合并, 拆分与去重工具的方式复制 [editor] 的工作簿 (含条件格式; 在 xls 与 xlsx 之间直接另存时不带条件格式并给出警告), 写成 [format].
     */
    private fun copied(editor: BookEditor, format: String): ByteArray {
        val copier = WorkbookCopier.start(format == C.FORMAT_XLS, ArrayList())
        copier.add(editor.workbook, WorkbookCopier.Plan.all(editor.workbook, rules = true))
        return copier.finish().use { workbook ->
            val out = ByteArrayOutputStream()
            ToolSupport.writeWorkbook(workbook, format, null, emptyList(), out, temp.newFolder(), null)
            out.toByteArray()
        }
    }

    private fun poi(bytes: ByteArray, format: String): Workbook =
        if (format == C.FORMAT_XLS) HSSFWorkbook(ByteArrayInputStream(bytes)) else XSSFWorkbook(ByteArrayInputStream(bytes))

    /** `kind range formulas` of every rule of Data as the plugin reads them. zh-CN: 插件读到的 Data 中每条规则的 `种类 区域 公式`. */
    private fun texts(workbook: Workbook): List<String> {
        val sheet = workbook.getSheet("Data")
        val limits = if (workbook is HSSFWorkbook) SheetLimits.XLS else SheetLimits.XLSX
        return ConditionalFormats.list(workbook, sheet, limits).map { "CF ${it.rawRange} ${it.rule.formulas.joinToString(" | ")}" } +
            Validations.list(workbook, sheet, limits).map { "DV ${it.rawRange} ${it.rule.formulas.joinToString(" | ")}" }
    }

    /** The names and their formulas. zh-CN: 名称及其公式. */
    private fun names(workbook: Workbook): Map<String, String> =
        workbook.allNames.filter { !it.isFunctionName }.associate { it.nameName to it.refersToFormula }

    /** The formula of the cell [ref] of Data. zh-CN: Data 中单元格 [ref] 的公式. */
    private fun formula(workbook: Workbook, ref: String): String {
        val at = CellReference(ref)
        return workbook.getSheet("Data").getRow(at.row).getCell(at.col.toInt()).cellFormula
    }

    /**
     * Asserts that every defined name of [workbook] calls only names stored before it: Excel 16 reads a name that calls a
     * hidden name stored after it as #N/A (decision D410).
     * zh-CN: 断言 [workbook] 的每个定义名称只调用排在它之前的名称: 调用排在其后的隐藏名称时, Excel 16 把该名称读成 #N/A (决策 D410).
     */
    private fun assertHiddenNamesFirst(workbook: HSSFWorkbook, what: String) {
        val internal = workbook.internalWorkbook
        for (i in 0 until internal.numNames) {
            val record = internal.getNameRecord(i)
            if (record.isFunctionName) continue
            val later = record.nameDefinition.orEmpty().filterIsInstance<NamePtg>().filter { it.index > i }.map { internal.getNameRecord(it.index).nameText }
            assertTrue("$what: ${record.nameText} calls names stored after it: $later", later.isEmpty())
        }
    }

    /** The cached results of the cells that call new functions. zh-CN: 调用新函数的单元格的缓存结果. */
    private fun results(workbook: Workbook): List<Any> = listOf("C1", "C2", "H1", "H2", "H3").map { ref ->
        val at = CellReference(ref)
        val cell = workbook.getSheet("Data").getRow(at.row).getCell(at.col.toInt())
        if (cell.cachedFormulaResultType == CellType.NUMERIC) cell.numericCellValue else cell.stringCellValue
    }

    /**
     * [ptgs] as `token/class`, the class (R, V or A) left out for tokens without one, a name with its text and a variable
     * call with its function and operand count.
     * zh-CN: 把 [ptgs] 写成 `记号/类`, 没有类的记号不写类 (R, V 或 A), 名称带上其文本, 变参调用带上函数与操作数个数.
     */
    private fun signature(workbook: HSSFWorkbook, ptgs: Array<Ptg>?): String = ptgs.orEmpty().joinToString(" ") { p ->
        val name = when (p) {
            is NamePtg -> "Name(${workbook.internalWorkbook.getNameRecord(p.index).nameText})"
            is FuncVarPtg -> "FuncVar(${p.functionIndex},${p.numberOfOperands})"
            is IntPtg -> "Int${p.value}"
            else -> p.javaClass.simpleName.removeSuffix("Ptg")
        }
        if (p.isBaseToken) name else name + "/" + "RVA"[p.ptgClass.toInt() shr 5]
    }

    /** The tokens of every rule and name of an xls, keyed by range or name. zh-CN: xls 中每条规则与名称的记号, 以区域或名称为键. */
    private fun tokens(workbook: HSSFWorkbook): Map<String, List<String>> {
        val sheet = workbook.getSheet("Data")
        val out = LinkedHashMap<String, List<String>>()
        val table = sheet.sheet.conditionalFormattingTable
        for (k in 0 until table.size()) {
            val aggregate = table.get(k)
            val range = aggregate.header.cellRanges.joinToString(" ") { it.formatAsString() }
            out["CF $range"] = (0 until aggregate.numberOfRules).flatMap { r ->
                val rule = aggregate.getRule(r)
                listOf(rule.parsedExpression1, rule.parsedExpression2).filter { !it.isNullOrEmpty() }.map { signature(workbook, it) }
            }
        }
        for (record in Validations.xlsRecords(sheet)) {
            val range = record.cellRangeAddress.cellRangeAddresses.joinToString(" ") { it.formatAsString() }
            out["DV $range"] = listOf(record.formula1, record.formula2).filter { !it.isNullOrEmpty() }.map { signature(workbook, it) }
        }
        val internal = workbook.internalWorkbook
        for (i in 0 until internal.numNames) {
            val record = internal.getNameRecord(i)
            if (record.isFunctionName) {
                assertEquals("${record.nameText} flags", 0x000B, record.optionFlag.toInt())
                continue
            }
            if (record.isBuiltInName) continue
            out["NAME ${record.nameText}"] = listOf(signature(workbook, record.nameDefinition))
        }
        return out
    }

    /** The tokens of excel-future.xls as Excel 16 saved it. zh-CN: Excel 16 所存 excel-future.xls 的记号. */
    private val excelTokens = mapOf(
        "CF D1:D5" to listOf("Name(_xlfn.IFERROR)/R RefN/V RefN/V Divide Int0 FuncVar(255,3)/V Int1 GreaterThan"),
        "CF E1:E5" to listOf("Name(_xlfn.STDEV.S)/R Area/R FuncVar(255,2)/V RefN/V GreaterThan"),
        "CF I1:I5" to listOf(
            "Name(_xlfn.IFERROR)/R RefN/V Int0 FuncVar(255,3)/V",
            "Name(_xlfn.SUMIFS)/R Area/R Area/R String FuncVar(255,4)/V",
        ),
        "DV F1:F5" to listOf("Name(_xlfn.IFERROR)/R RefN/A Int0 FuncVar(255,3)/V Int0 GreaterThan"),
        "DV G1:G5" to listOf("Name(_xlfn.IFERROR)/R RefN/A Int0 FuncVar(255,3)/V", "Name(_xlfn.STDEV.S)/R Area/R FuncVar(255,2)/V"),
        // Excel: Ref3D/A Ref3D/A for the operands of the division. zh-CN: Excel 中除法的操作数为 Ref3D/A Ref3D/A.
        "NAME RatioName" to listOf("Name(_xlfn.IFERROR)/R Ref3D/V Ref3D/V Divide Int0 FuncVar(255,3)/A"),
        "NAME SpreadName" to listOf("Name(_xlfn.STDEV.S)/R Area3D/R FuncVar(255,2)/A"),
        "NAME LocalName" to listOf("Name(_xlfn.CONCAT)/R Ref3D/R Ref3D/R FuncVar(255,3)/A"),
    )

    private val xlsTexts = listOf(
        "CF D1:D5 _xlfn.IFERROR(A1/B1,0)>1",
        "CF E1:E5 _xlfn.STDEV.S(\$A\$1:\$A\$5)>A1",
        "CF I1:I5 _xlfn.IFERROR(A1,0) | _xlfn.SUMIFS(\$A\$1:\$A\$5,\$B\$1:\$B\$5,\">0\")",
        "DV F1:F5 _xlfn.IFERROR(A1,0)>0",
        "DV G1:G5 _xlfn.IFERROR(A1,0) | _xlfn.STDEV.S(\$A\$1:\$A\$5)",
    )

    private val xlsNames = mapOf(
        "RatioName" to "_xlfn.IFERROR(Data!\$A\$1/Data!\$B\$1,0)",
        "SpreadName" to "_xlfn.STDEV.S(Data!\$A\$1:\$A\$5)",
        "LocalName" to "_xlfn.CONCAT(Data!\$A\$1,Data!\$B\$1)",
    )

    /** What Excel 16 computes for C1, C2 and H1:H3. zh-CN: Excel 16 对 C1, C2 与 H1:H3 的计算结果. */
    private val excelResults = listOf(0.0, Math.sqrt(10.0), 0.0, Math.sqrt(10.0), "20")

    /**
     * Asserts the tokens, texts and names of the xls [bytes] against Excel's file, and with [withResults] the cached results
     * too (a copy keeps the results of its source, which the unsaved workbook of [build] has not computed).
     * zh-CN: 按 Excel 的文件核对 xls [bytes] 的记号, 文本与名称; [withResults] 为 true 时还核对缓存结果 (复制保留来源的结果, 而 [build] 未保存的工作簿尚未计算).
     */
    private fun assertExcelEncoding(bytes: ByteArray, what: String, withResults: Boolean = true) = (poi(bytes, C.FORMAT_XLS) as HSSFWorkbook).use { workbook ->
        assertEquals("$what tokens", excelTokens, tokens(workbook))
        assertEquals("$what texts", xlsTexts, texts(workbook))
        assertEquals("$what names", xlsNames, names(workbook))
        assertHiddenNamesFirst(workbook, what)
        assertEquals("$what cells calling names", listOf("RatioName", "SpreadName", "LocalName"), listOf("H1", "H2", "H3").map { formula(workbook, it) })
        if (withResults) assertEquals("$what results", excelResults, results(workbook))
        val rules = (0 until workbook.numberOfSheets).flatMap { i ->
            val table = workbook.getSheetAt(i).sheet.conditionalFormattingTable
            (0 until table.size()).flatMap { k -> (0 until table.get(k).numberOfRules).map { table.get(k).getRule(it) } }
        }
        assertFalse("$what add-in calls in rules", rules.any { r -> listOf(r.parsedExpression1, r.parsedExpression2).any { e -> e.orEmpty().any { it is NameXPtg } } })
    }

    @Test
    fun xlsRulesAndNamesCallNewFunctionsTheWayExcelDoes() {
        build(C.FORMAT_XLS).use { editor -> assertExcelEncoding(save(editor, C.FORMAT_XLS), "xls") }
    }

    @Test
    fun copiesIntoXlsCallNewFunctionsTheWayExcelDoes() {
        // Rules and names copied from an xlsx, where the 2007 functions are bare. zh-CN: 从 xlsx 复制的规则与名称, xlsx 中 2007 的函数不带前缀.
        build(C.FORMAT_XLSX).use { editor ->
            assertExcelEncoding(copied(editor, C.FORMAT_XLS), "xlsx to xls", withResults = false)
            // A plain save as xls carries the validations and names the same way. zh-CN: 直接另存为 xls 时, 有效性与名称同样如此.
            (poi(save(editor, C.FORMAT_XLS), C.FORMAT_XLS) as HSSFWorkbook).use { workbook ->
                assertEquals(excelTokens.filterKeys { !it.startsWith("CF ") }, tokens(workbook))
                assertEquals(xlsNames, names(workbook))
                assertHiddenNamesFirst(workbook, "xlsx saved as xls")
            }
        }
    }

    @Test
    fun xlsxRulesStoreLaterFunctionsPrefixed() {
        build(C.FORMAT_XLSX).use { editor ->
            poi(save(editor, C.FORMAT_XLSX), C.FORMAT_XLSX).use { workbook ->
                assertEquals(
                    listOf(
                        "CF D1:D5 IFERROR(A1/B1,0)>1",
                        "CF E1:E5 _xlfn.STDEV.S(\$A\$1:\$A\$5)>A1",
                        "CF I1:I5 IFERROR(A1,0) | SUMIFS(\$A\$1:\$A\$5,\$B\$1:\$B\$5,\">0\")",
                        "DV F1:F5 IFERROR(A1,0)>0",
                        "DV G1:G5 IFERROR(A1,0) | _xlfn.STDEV.S(\$A\$1:\$A\$5)",
                    ),
                    texts(workbook),
                )
                assertEquals(
                    mapOf(
                        "RatioName" to "IFERROR(Data!\$A\$1/Data!\$B\$1,0)",
                        "SpreadName" to "_xlfn.STDEV.S(Data!\$A\$1:\$A\$5)",
                        "LocalName" to "_xlfn.CONCAT(Data!\$A\$1,Data!\$B\$1)",
                    ),
                    names(workbook),
                )
                assertEquals(excelResults, results(workbook))
            }
        }
        // An xls copied into an xlsx drops the prefix of the 2007 functions. zh-CN: xls 复制为 xlsx 时去掉 2007 函数的前缀.
        build(C.FORMAT_XLS).use { editor ->
            poi(copied(editor, C.FORMAT_XLSX), C.FORMAT_XLSX).use { workbook ->
                assertEquals("IFERROR(A1/B1,0)>1", texts(workbook).first().removePrefix("CF D1:D5 "))
                assertEquals("IFERROR(Data!\$A\$1/Data!\$B\$1,0)", names(workbook)["RatioName"])
            }
        }
    }

    @Test
    fun addInCallsInRulesAndNamesAreEncodedOnSave() {
        // POI alone writes these as calls into an add-in, as version 1.0.0 did. zh-CN: 单用 POI 时这些写成加载项调用, 1.0.0 也是如此.
        val legacy = HSSFWorkbook().use { workbook ->
            val sheet = workbook.createSheet("Data")
            for (r in 0 until 5) sheet.createRow(r).apply {
                createCell(0).setCellValue(2.0 * (r + 1))
                createCell(1).setCellValue(r.toDouble())
            }
            val formatting = sheet.sheetConditionalFormatting
            val rule = formatting.createConditionalFormattingRule(
                ComparisonOperator.BETWEEN, "IFERROR(\$A\$1,0)", "SUMIFS(\$A\$1:\$A\$5,\$B\$1:\$B\$5,\">0\")",
            )
            rule.createPatternFormatting().setFillBackgroundColor(IndexedColors.RED.index)
            formatting.addConditionalFormatting(arrayOf(CellRangeAddress.valueOf("I1:I5")), rule)
            val helper = sheet.dataValidationHelper
            sheet.addValidationData(helper.createValidation(helper.createCustomConstraint("IFERROR(\$A\$1,0)>0"), CellRangeAddressList(0, 4, 5, 5)))
            // A built-in name, which keeps its place when the names are reordered. zh-CN: 内置名称, 调整名称顺序时位置不变.
            workbook.setPrintArea(0, "A1:B5")
            workbook.createName().apply {
                nameName = "RatioName"
                refersToFormula = "IFERROR(Data!\$A\$1/Data!\$B\$1,0)"
            }
            workbook.createName().apply {
                nameName = "SpreadName"
                refersToFormula = "STDEV.S(Data!\$A\$1:\$A\$5)"
            }
            sheet.getRow(1).createCell(7).cellFormula = "SpreadName"
            assertTrue(workbook.internalWorkbook.records.any { it is SupBookRecord && it.isAddInFunctions })
            ByteArrayOutputStream().also { workbook.write(it) }.toByteArray()
        }
        val file = temp.newFile("legacy.xls").apply { writeBytes(legacy) }
        BookEditor.of(BookOpener.open(file, BookOpener.Request(mode = C.MODE_FULL, displayName = file.name))).use { editor ->
            editor.setCells(options(C.KEY_ENTRIES to """[{"ref":"A7","v":1}]""", C.KEY_SHEET to "Data"))
            (poi(save(editor, C.FORMAT_XLS), C.FORMAT_XLS) as HSSFWorkbook).use { workbook ->
                assertEquals(
                    mapOf(
                        "CF I1:I5" to listOf(
                            "Name(_xlfn.IFERROR)/R Ref/V Int0 FuncVar(255,3)/V",
                            "Name(_xlfn.SUMIFS)/R Area/R Area/R String FuncVar(255,4)/V",
                        ),
                        "DV F1:F5" to listOf("Name(_xlfn.IFERROR)/R Ref/A Int0 FuncVar(255,3)/V Int0 GreaterThan"),
                        "NAME RatioName" to listOf("Name(_xlfn.IFERROR)/R Ref3D/V Ref3D/V Divide Int0 FuncVar(255,3)/A"),
                        "NAME SpreadName" to listOf("Name(_xlfn.STDEV.S)/R Area3D/R FuncVar(255,2)/A"),
                    ),
                    tokens(workbook),
                )
                assertEquals("_xlfn.IFERROR(Data!\$A\$1/Data!\$B\$1,0)", names(workbook)["RatioName"])
                assertEquals("_xlfn.STDEV.S(Data!\$A\$1:\$A\$5)", names(workbook)["SpreadName"])
                // The hidden names made on saving come after the names; they are moved in front (D410), and the cell
                // calling a moved name follows it. zh-CN: 保存时新建的隐藏名称排在名称之后, 被移到前面 (D410), 调用被移动名称的单元格随之更新.
                assertHiddenNamesFirst(workbook, "legacy")
                assertEquals("SpreadName", formula(workbook, "H2"))
                assertTrue(workbook.internalWorkbook.getNameRecord(0).isBuiltInName)
                assertEquals("Data!A1:B5", workbook.getPrintArea(0))
            }
        }
    }

    /**
     * Writes the files for the recalculation in Excel 16 and LibreOffice (roadmap appendix F) when
     * `TALLY_XLS_FUTURE_DIR` names a directory: the plugin's xls and xlsx, the xls copied from the xlsx, an xlsx written
     * with POI alone whose rules call STDEV.S without the prefix (what the plugin wrote before Q234), and the same xlsx
     * with the prefix.
     * zh-CN: `TALLY_XLS_FUTURE_DIR` 指向目录时, 写出供 Excel 16 与 LibreOffice 重算核对的文件 (路线图附录 F): 插件的 xls 与 xlsx, 由 xlsx 复制的
     * xls, 单用 POI 写成, 规则中调用 STDEV.S 不带前缀的 xlsx (Q234 之前插件写出的样子), 以及带前缀的同一 xlsx.
     */
    @Test
    fun writeFilesForExcelAndLibreOffice() {
        val dir = System.getenv("TALLY_XLS_FUTURE_DIR")
        assumeTrue("TALLY_XLS_FUTURE_DIR is not set", !dir.isNullOrEmpty())
        val out = File(dir!!).apply { mkdirs() }
        build(C.FORMAT_XLS).use { File(out, "plugin-future.xls").writeBytes(save(it, C.FORMAT_XLS)) }
        build(C.FORMAT_XLSX).use { File(out, "plugin-future.xlsx").writeBytes(save(it, C.FORMAT_XLSX)) }
        build(C.FORMAT_XLSX).use { File(out, "copied-future.xls").writeBytes(copied(it, C.FORMAT_XLS)) }
        // The same file with the prefix, the control for poi-bare.xlsx. zh-CN: 带前缀的同一文件, 作为 poi-bare.xlsx 的对照.
        for ((file, function) in listOf("poi-bare.xlsx" to "STDEV.S", "poi-prefixed.xlsx" to "_xlfn.STDEV.S")) XSSFWorkbook().use { workbook ->
            val sheet = workbook.createSheet("Data")
            for (r in 0 until 5) sheet.createRow(r).apply {
                createCell(0).setCellValue(2.0 * (r + 1))
                createCell(1).setCellValue(r.toDouble())
            }
            val formatting = sheet.sheetConditionalFormatting
            val rule = formatting.createConditionalFormattingRule("$function(\$A\$1:\$A\$5)>A1")
            rule.createPatternFormatting().setFillBackgroundColor(XSSFColor(byteArrayOf(-1, 0, 0)))
            formatting.addConditionalFormatting(arrayOf(CellRangeAddress.valueOf("E1:E5")), rule)
            val helper = sheet.dataValidationHelper
            val constraint = helper.createIntegerConstraint(DataValidationConstraint.OperatorType.BETWEEN, "IFERROR(A1,0)", "$function(\$A\$1:\$A\$5)")
            sheet.addValidationData(helper.createValidation(constraint, CellRangeAddressList(0, 4, 6, 6)))
            File(out, file).outputStream().use { workbook.write(it) }
        }
    }

}
