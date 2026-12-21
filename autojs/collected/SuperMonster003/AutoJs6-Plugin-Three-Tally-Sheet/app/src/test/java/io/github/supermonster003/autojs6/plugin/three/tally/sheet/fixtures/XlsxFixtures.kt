package io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures.FixtureData.DateSerial
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures.FixtureData.Formula
import org.apache.poi.common.usermodel.HyperlinkType
import org.apache.poi.hssf.record.crypto.Biff8EncryptionKey
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.poifs.crypt.EncryptionInfo
import org.apache.poi.poifs.crypt.EncryptionMode
import org.apache.poi.poifs.filesystem.POIFSFileSystem
import org.apache.poi.ss.usermodel.BorderStyle
import org.apache.poi.ss.usermodel.CellStyle
import org.apache.poi.ss.usermodel.ComparisonOperator
import org.apache.poi.ss.usermodel.DataValidation
import org.apache.poi.ss.usermodel.DataValidationConstraint
import org.apache.poi.ss.usermodel.FillPatternType
import org.apache.poi.ss.usermodel.FormulaError
import org.apache.poi.ss.usermodel.HorizontalAlignment
import org.apache.poi.ss.usermodel.IndexedColors
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.usermodel.SheetVisibility
import org.apache.poi.ss.usermodel.VerticalAlignment
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.ss.util.CellRangeAddress
import org.apache.poi.ss.util.CellRangeAddressList
import org.apache.poi.xssf.streaming.SXSSFWorkbook
import org.apache.poi.xssf.usermodel.XSSFCell
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.apache.poi.xssf.usermodel.XSSFWorkbookType
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.File

/**
 * Workbooks the JVM tests generate at run time with POI instead of committing them (roadmap D43, P0.4). Every builder
 * returns an open [Workbook] (or the bytes, for the encrypted and macro enabled forms); the caller closes it.
 * zh-CN: JVM 测试在运行时用 POI 生成的工作簿, 不入库 (路线图 D43, P0.4). 各构造函数返回打开的 [Workbook] (加密与启用宏的形式返回字节),
 * 由调用方关闭.
 */
internal object XlsxFixtures {

    /** Password of [encrypted]. zh-CN: [encrypted] 的密码. */
    const val PASSWORD = "tally-sheet-p0"

    /** Rows of [bigTable] below the header. zh-CN: [bigTable] 表头以下的行数. */
    const val BIG_TABLE_ROWS = 100_000

    const val BIG_TABLE_COLUMNS = 6

    /**
     * The `WriteAccess` record of an xls file stores `user.name`; the committed samples use this name so the bytes do not
     * depend on the machine.
     * zh-CN: xls 的 `WriteAccess` 记录保存 `user.name`; 入库样例统一用这个名字, 字节因而与机器无关.
     */
    const val XLS_AUTHOR = "AutoJs6"

    fun newWorkbook(format: String): Workbook = when (format) {
        XlsxContract.FORMAT_XLS -> withUserName(XLS_AUTHOR) { HSSFWorkbook() }
        XlsxContract.FORMAT_XLSX -> XSSFWorkbook()
        XlsxContract.FORMAT_XLSM -> XSSFWorkbook(XSSFWorkbookType.XLSM)
        else -> throw IllegalArgumentException("not a workbook format: $format")
    }

    /** The data of the committed `minimal.*` sample. zh-CN: 入库样例 `minimal.*` 的数据. */
    fun minimal(format: String = XlsxContract.FORMAT_XLSX): Workbook = tables(format, FixtureData.MINIMAL)

    /** The data of the committed `multi-sheet.*` sample. zh-CN: 入库样例 `multi-sheet.*` 的数据. */
    fun multiSheet(format: String = XlsxContract.FORMAT_XLSX): Workbook = tables(format, FixtureData.MULTI_SHEET)

    /** Sheets of [FixtureData] tables with evaluated formulas. zh-CN: 由 [FixtureData] 表格组成, 公式已求值. */
    fun tables(format: String, sheets: List<Pair<String, List<List<Any?>>>>): Workbook = newWorkbook(format).also { workbook ->
        val dateStyle = workbook.createCellStyle().apply { dataFormat = FixtureData.DATE_FORMAT_INDEX }
        sheets.forEach { (name, rows) -> fill(workbook.createSheet(name), rows, dateStyle) }
        workbook.creationHelper.createFormulaEvaluator().evaluateAll()
    }

    /**
     * A hidden first sheet, then one row per cell type: text, numbers, booleans, a styled blank, an error, rich text, the
     * four formula result types, dates and times, a hyperlink, a comment and a non-BMP character.
     * zh-CN: 隐藏的首个工作表, 之后每种单元格类型一行: 文本, 数字, 布尔, 带样式的空白, 错误, 富文本, 四种公式结果, 日期与时间, 超链接, 批注与
     * 非 BMP 字符.
     */
    fun mixed(format: String = XlsxContract.FORMAT_XLSX): Workbook = newWorkbook(format).also { workbook ->
        val helper = workbook.creationHelper
        workbook.createSheet("Hidden").createRow(0).createCell(0).setCellValue("not shown")
        workbook.setSheetVisibility(0, SheetVisibility.HIDDEN)
        val sheet = workbook.createSheet("Types")
        workbook.setActiveSheet(1)
        workbook.setFirstVisibleTab(1)
        fun style(pattern: String) = workbook.createCellStyle().apply { dataFormat = helper.createDataFormat().getFormat(pattern) }
        val bold = workbook.createFont().apply { bold = true }
        var index = 0
        fun row(label: String, write: (org.apache.poi.ss.usermodel.Cell) -> Unit) {
            val row = sheet.createRow(index++)
            row.createCell(0).setCellValue(label)
            write(row.createCell(1))
        }
        row("string") { it.setCellValue("plain text") }
        row("integer") { it.setCellValue(42.0) }
        row("negative") { it.setCellValue(-7.25) }
        row("big") { it.setCellValue(9_007_199_254_740_993.0) }
        row("true") { it.setCellValue(true) }
        row("false") { it.setCellValue(false) }
        row("styled blank") { it.cellStyle = style("0.00") }
        row("error") { it.setCellErrorValue(FormulaError.DIV0.code) }
        row("rich text") {
            it.setCellValue(helper.createRichTextString("bold and plain").apply { applyFont(0, 4, bold) })
        }
        row("formula number") { it.cellFormula = "B2*2" }
        row("formula string") { it.cellFormula = "CONCATENATE(\"a\",\"b\")" }
        row("formula boolean") { it.cellFormula = "B2>40" }
        row("formula error") { it.cellFormula = "1/0" }
        row("date") { it.setCellValue(45_000.0); it.cellStyle = style("yyyy-mm-dd") }
        row("date time") { it.setCellValue(45_000.5); it.cellStyle = style("yyyy-mm-dd hh:mm:ss") }
        row("time") { it.setCellValue(0.75); it.cellStyle = style("hh:mm") }
        row("percent") { it.setCellValue(0.25); it.cellStyle = style("0%") }
        row("hyperlink") {
            it.setCellValue("AutoJs6")
            it.hyperlink = helper.createHyperlink(HyperlinkType.URL).apply { address = "https://github.com/SuperMonster003/AutoJs6" }
        }
        row("comment") { cell ->
            cell.setCellValue("noted")
            val anchor = helper.createClientAnchor().apply { setCol1(2); setRow1(index - 1); setCol2(4); setRow2(index + 2) }
            cell.cellComment = sheet.createDrawingPatriarch().createCellComment(anchor).apply {
                string = helper.createRichTextString("a comment")
                author = XLS_AUTHOR
            }
        }
        row("unicode") { it.setCellValue("橙子 🍊") }
        workbook.creationHelper.createFormulaEvaluator().evaluateAll()
    }

    /** Names of the [mixed] rows, in order. zh-CN: [mixed] 各行的名称, 按顺序. */
    val MIXED_ROWS = listOf(
        "string", "integer", "negative", "big", "true", "false", "styled blank", "error", "rich text", "formula number",
        "formula string", "formula boolean", "formula error", "date", "date time", "time", "percent", "hyperlink", "comment",
        "unicode",
    )

    /**
     * Cross sheet references, a defined name, lookups, text and date functions; [cached] = false leaves the results out of
     * an xlsx, as files written by tools that never calculate do (an xls formula record always holds a result, 0 here).
     * zh-CN: 跨工作表引用, 定义名称, 查找, 文本与日期函数; [cached] 为 false 时 xlsx 不写结果, 与从不计算的工具写出的文件相同 (xls 的公式记录
     * 总带结果, 此时为 0).
     */
    fun formulas(format: String = XlsxContract.FORMAT_XLSX, cached: Boolean = true): Workbook = newWorkbook(format).also { workbook ->
        val inputs = workbook.createSheet("Inputs")
        listOf("Rate" to 0.25, "Base" to 200.0, "Count" to 3.0).forEachIndexed { r, (key, value) ->
            inputs.createRow(r).apply { createCell(0).setCellValue(key); createCell(1).setCellValue(value) }
        }
        workbook.createName().apply { nameName = "Rate"; refersToFormula = "Inputs!\$B\$1" }
        val sheet = workbook.createSheet("Formulas")
        listOf(
            "Inputs!B2*(1+Rate)",
            "SUM(Inputs!B1:B3)",
            "AVERAGE(Inputs!B2:B3)",
            "IF(Inputs!B3>2,\"many\",\"few\")",
            "VLOOKUP(\"Base\",Inputs!A1:B3,2,FALSE)",
            "TEXT(Inputs!B1,\"0%\")",
            "DATE(2023,3,15)",
            "ROUND(Inputs!B2/7,2)",
            "LEN(\"tally\")",
            "Inputs!B3=3",
            "NA()",
        ).forEachIndexed { r, formula ->
            sheet.createRow(r).apply { createCell(0).setCellValue(formula); createCell(1).cellFormula = formula }
        }
        if (cached) {
            workbook.creationHelper.createFormulaEvaluator().evaluateAll()
        } else {
            // POI stores 0 as the result of a new formula cell; drop it. zh-CN: POI 给新公式单元格存了结果 0, 去掉它.
            sheet.forEach { row -> (row.getCell(1) as? XSSFCell)?.ctCell?.takeIf { it.isSetV }?.unsetV() }
        }
    }

    /**
     * Fonts, fills, borders, alignment, number formats, merged regions, column widths, row heights, a hidden column and row,
     * a frozen pane at B2 and an auto filter.
     * zh-CN: 字体, 填充, 边框, 对齐, 数字格式, 合并区域, 列宽, 行高, 隐藏列与行, 在 B2 冻结窗格, 自动筛选.
     */
    fun stylesAndMerges(format: String = XlsxContract.FORMAT_XLSX): Workbook = newWorkbook(format).also { workbook ->
        val sheet = workbook.createSheet("Styles")
        val formats = workbook.creationHelper.createDataFormat()
        fun style(block: CellStyle.() -> Unit) = workbook.createCellStyle().apply(block)
        val title = style {
            setFont(workbook.createFont().apply { bold = true; fontHeightInPoints = 14; fontName = "Arial" })
            alignment = HorizontalAlignment.CENTER
            verticalAlignment = VerticalAlignment.CENTER
            fillForegroundColor = IndexedColors.LIGHT_YELLOW.index
            fillPattern = FillPatternType.SOLID_FOREGROUND
        }
        val styles = listOf(
            "italic red" to style { setFont(workbook.createFont().apply { italic = true; color = IndexedColors.RED.index }) },
            "underline strike" to style {
                setFont(workbook.createFont().apply { underline = org.apache.poi.ss.usermodel.Font.U_SINGLE; strikeout = true })
            },
            "borders" to style {
                borderTop = BorderStyle.THIN; borderBottom = BorderStyle.MEDIUM
                borderLeft = BorderStyle.DASHED; borderRight = BorderStyle.DOUBLE
                bottomBorderColor = IndexedColors.BLUE.index
            },
            "wrap rotate" to style { wrapText = true; rotation = 45 },
            "two decimals" to style { this.dataFormat = formats.getFormat("0.00") },
            "thousands" to style { this.dataFormat = formats.getFormat("#,##0") },
            "text format" to style { this.dataFormat = formats.getFormat("@") },
            "indent right" to style { alignment = HorizontalAlignment.RIGHT; indention = 2 },
        )
        sheet.createRow(0).apply {
            heightInPoints = 30f
            createCell(0).apply { setCellValue("Styled sheet"); cellStyle = title }
        }
        sheet.addMergedRegion(CellRangeAddress.valueOf("A1:E1"))
        sheet.createRow(2).apply { listOf("Style", "Value", "Group", "Note", "Extra").forEachIndexed { c, text -> createCell(c).setCellValue(text) } }
        styles.forEachIndexed { i, (name, cellStyle) ->
            sheet.createRow(3 + i).apply {
                createCell(0).setCellValue(name)
                createCell(1).apply { setCellValue(1234.5678 * (i + 1)); this.cellStyle = cellStyle }
                createCell(2).setCellValue(if (i < 3) "first" else "second")
            }
        }
        sheet.addMergedRegion(CellRangeAddress.valueOf("C4:C6"))
        sheet.addMergedRegion(CellRangeAddress.valueOf("D8:E10"))
        sheet.setColumnWidth(0, 20 * 256)
        sheet.setColumnWidth(1, 14 * 256)
        sheet.setColumnHidden(5, true)
        sheet.createRow(12).apply { createCell(0).setCellValue("hidden row"); zeroHeight = true }
        sheet.createFreezePane(1, 1)
        sheet.setAutoFilter(CellRangeAddress.valueOf("A3:C11"))
    }

    /** Merged regions of [stylesAndMerges]. zh-CN: [stylesAndMerges] 的合并区域. */
    val MERGED_REGIONS = listOf("A1:E1", "C4:C6", "D8:E10")

    /**
     * Two conditional formatting rules (and a color scale on xlsx) over A1:A20, and list, whole number, decimal, date, text
     * length and custom formula validations.
     * zh-CN: A1:A20 上两条条件格式规则 (xlsx 另有一条色阶), 以及列表, 整数, 小数, 日期, 文本长度与自定义公式六种有效性.
     */
    fun conditionalAndValidation(format: String = XlsxContract.FORMAT_XLSX): Workbook = newWorkbook(format).also { workbook ->
        val sheet = workbook.createSheet("Rules")
        for (r in 0 until 20) sheet.createRow(r).createCell(0).setCellValue((r + 1).toDouble())
        val formatting = sheet.sheetConditionalFormatting
        val above = formatting.createConditionalFormattingRule(ComparisonOperator.GT, "10").apply {
            createPatternFormatting().apply {
                fillBackgroundColor = IndexedColors.RED.index
                fillPattern = FillPatternType.SOLID_FOREGROUND.code
            }
        }
        val even = formatting.createConditionalFormattingRule("MOD(A1,2)=0").apply {
            createFontFormatting().setFontStyle(false, true)
        }
        formatting.addConditionalFormatting(arrayOf(CellRangeAddress.valueOf("A1:A20")), above, even)
        if (format != XlsxContract.FORMAT_XLS) {
            formatting.addConditionalFormatting(
                arrayOf(CellRangeAddress.valueOf("A1:A20")),
                formatting.createConditionalFormattingColorScaleRule(),
            )
        }
        val helper = sheet.dataValidationHelper
        fun validate(range: String, constraint: DataValidationConstraint, configure: DataValidation.() -> Unit = {}) {
            val list = CellRangeAddressList().apply { addCellRangeAddress(CellRangeAddress.valueOf(range)) }
            sheet.addValidationData(helper.createValidation(constraint, list).apply(configure))
        }
        validate("B1:B20", helper.createExplicitListConstraint(arrayOf("Yes", "No", "Maybe"))) {
            createPromptBox("Answer", "Pick one")
            showPromptBox = true
        }
        validate("C1:C20", helper.createIntegerConstraint(DataValidationConstraint.OperatorType.BETWEEN, "1", "100")) {
            createErrorBox("Out of range", "Whole numbers from 1 to 100")
            showErrorBox = true
            errorStyle = DataValidation.ErrorStyle.STOP
        }
        validate("D1:D20", helper.createDecimalConstraint(DataValidationConstraint.OperatorType.GREATER_OR_EQUAL, "0.5", null))
        validate("E1:E20", helper.createDateConstraint(DataValidationConstraint.OperatorType.BETWEEN, "=DATE(2020,1,1)", "=DATE(2030,12,31)", null))
        validate("F1:F20", helper.createTextLengthConstraint(DataValidationConstraint.OperatorType.LESS_OR_EQUAL, "8", null))
        validate("G1:G20", helper.createCustomConstraint("ISNUMBER(G1)"))
    }

    /** Validations of [conditionalAndValidation], one per column B - G. zh-CN: [conditionalAndValidation] 的有效性, B - G 各一条. */
    const val VALIDATIONS = 6

    /**
     * [minimal] protected by [password]: agile encryption for xlsx (the Excel 2010+ default), RC4 CryptoAPI for xls.
     * zh-CN: 用 [password] 保护的 [minimal]: xlsx 用 agile 加密 (Excel 2010 起的默认方式), xls 用 RC4 CryptoAPI.
     */
    fun encrypted(format: String, password: String = PASSWORD): ByteArray = when (format) {
        XlsxContract.FORMAT_XLS -> {
            Biff8EncryptionKey.setCurrentUserPassword(password)
            try {
                bytes(minimal(XlsxContract.FORMAT_XLS))
            } finally {
                Biff8EncryptionKey.setCurrentUserPassword(null)
            }
        }
        XlsxContract.FORMAT_XLSX -> {
            val plain = bytes(minimal(XlsxContract.FORMAT_XLSX))
            POIFSFileSystem().use { fs ->
                val encryptor = EncryptionInfo(EncryptionMode.agile).encryptor
                encryptor.confirmPassword(password)
                encryptor.getDataStream(fs).use { it.write(plain) }
                ByteArrayOutputStream().also { fs.writeFilesystem(it) }.toByteArray()
            }
        }
        else -> throw IllegalArgumentException("no encrypted fixture for $format")
    }

    /**
     * [BIG_TABLE_ROWS] rows of [BIG_TABLE_COLUMNS] columns under a header, streamed by SXSSF into [file]: index, text,
     * decimal, boolean, date and a formula without a cached result.
     * zh-CN: 表头下 [BIG_TABLE_ROWS] 行 [BIG_TABLE_COLUMNS] 列, 由 SXSSF 流式写入 [file]: 序号, 文本, 小数, 布尔, 日期, 以及无缓存结果的公式.
     */
    fun bigTable(file: File, rows: Int = BIG_TABLE_ROWS): File {
        SXSSFWorkbook(200).use { workbook ->
            val sheet = workbook.createSheet("Big")
            val dateStyle = workbook.createCellStyle().apply { dataFormat = FixtureData.DATE_FORMAT_INDEX }
            sheet.createRow(0).apply {
                listOf("index", "text", "decimal", "even", "date", "double").forEachIndexed { c, name -> createCell(c).setCellValue(name) }
            }
            for (n in 1..rows) {
                sheet.createRow(n).apply {
                    createCell(0).setCellValue(n.toDouble())
                    createCell(1).setCellValue("row $n")
                    createCell(2).setCellValue(n * 0.5)
                    createCell(3).setCellValue(n % 2 == 0)
                    createCell(4).apply { setCellValue((45_000 + n % 3_650).toDouble()); cellStyle = dateStyle }
                    createCell(5).cellFormula = "A${n + 1}*2"
                }
            }
            file.outputStream().buffered().use { workbook.write(it) }
        }
        return file
    }

    /**
     * A macro enabled workbook whose `xl/vbaProject.bin` is an empty OLE2 container: the plugin keeps macros as they are
     * (roadmap D11) and never runs them, so a placeholder is enough.
     * zh-CN: 启用宏的工作簿, `xl/vbaProject.bin` 是空的 OLE2 容器: 插件原样保留宏 (路线图 D11) 且从不运行, 占位即可.
     */
    fun xlsm(): ByteArray {
        val placeholder = POIFSFileSystem().use { fs -> ByteArrayOutputStream().also { fs.writeFilesystem(it) }.toByteArray() }
        val workbook = tables(XlsxContract.FORMAT_XLSM, FixtureData.MINIMAL) as XSSFWorkbook
        workbook.setVBAProject(ByteArrayInputStream(placeholder))
        return bytes(workbook)
    }

    /** Writes and closes [workbook]. zh-CN: 写出并关闭 [workbook]. */
    fun bytes(workbook: Workbook): ByteArray = workbook.use { ByteArrayOutputStream().also(it::write).toByteArray() }

    private fun fill(sheet: Sheet, rows: List<List<Any?>>, dateStyle: CellStyle) {
        rows.forEachIndexed { r, values ->
            val row = sheet.createRow(r)
            values.forEachIndexed { c, value ->
                when (value) {
                    null, "" -> Unit
                    is String -> row.createCell(c).setCellValue(value)
                    is Boolean -> row.createCell(c).setCellValue(value)
                    is Int -> row.createCell(c).setCellValue(value.toDouble())
                    is Double -> row.createCell(c).setCellValue(value)
                    is Formula -> row.createCell(c).cellFormula = value.formula
                    is DateSerial -> row.createCell(c).apply { setCellValue(value.serial.toDouble()); cellStyle = dateStyle }
                    else -> throw IllegalArgumentException("unsupported fixture value $value")
                }
            }
        }
    }

    private fun <T> withUserName(name: String, block: () -> T): T {
        val saved = System.getProperty("user.name")
        System.setProperty("user.name", name)
        try {
            return block()
        } finally {
            if (saved == null) System.clearProperty("user.name") else System.setProperty("user.name", saved)
        }
    }

}
