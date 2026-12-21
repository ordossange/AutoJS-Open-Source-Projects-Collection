package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods

import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

/**
 * OpenFormula <-> Excel conversion of roadmap P7.1 (D245): references, separators, arrays, function names, strings,
 * errors and numbers both ways, the forms that keep the cached value (null), round trips, and POI accepting every Excel
 * text the import produces.
 *
 * zh-CN: 路线图 P7.1 (D245) 的 OpenFormula <-> Excel 转换: 双向的引用, 分隔符, 数组, 函数名, 字符串, 错误值与数字, 保留缓存值的形式
 * (null), 往返转换, 以及 POI 接受导入产生的每个 Excel 文本.
 */
class OdsFormulaTest {

    /** OpenFormula -> Excel; null means the cached value is kept. zh-CN: OpenFormula -> Excel; null 表示保留缓存值. */
    private val toExcel: List<Pair<String, String?>> = listOf(
        // References. zh-CN: 引用.
        "of:=SUM([.B1];[.B6])" to "SUM(B1,B6)",
        "of:=[\$Values.B1]*2" to "Values!B1*2",
        "of:=[Values.B1]*2" to "Values!B1*2",
        "of:=[\$'My Sheet'.A1]*1.5" to "'My Sheet'!A1*1.5",
        "of:=[\$'It''s'.A1]" to "'It''s'!A1",
        "of:=SUM([.A1:.B2])" to "SUM(A1:B2)",
        "of:=SUM([\$Sheet1.A1:.B2])" to "SUM(Sheet1!A1:B2)",
        "of:=SUM([\$Sheet1.A1:\$Sheet1.B2])" to "SUM(Sheet1!A1:B2)",
        "of:=SUM([.A:.A])" to "SUM(A:A)",
        "of:=SUM([.\$C:.\$D])" to "SUM(\$C:\$D)",
        "of:=SUM([.1:.3])" to "SUM(1:3)",
        "of:=SUM([\$Sheet1.A1:\$Sheet3.A1])" to "SUM(Sheet1:Sheet3!A1:A1)",
        "of:=SUM([\$'Q 1'.A1:\$'Q 4'.B2])" to "SUM('Q 1:Q 4'!A1:B2)",
        "of:=[.\$A\$1]+[.A\$2]+[.\$A3]" to "\$A\$1+A\$2+\$A3",
        "of:=sum([.a1])" to "SUM(A1)",
        "of:=SUM([\$Sheet1.A1:.A3];[\$'Q 2'.B1])" to "SUM(Sheet1!A1:A3,'Q 2'!B1)",
        "of:=[\$Data.A1]&\" \"&[\$Data.B1]" to "Data!A1&\" \"&Data!B1",
        "of:=[.#REF!]+1" to "#REF!+1",
        "of:=SUM([.A1:.B2]![.B1:.C2])" to "SUM(A1:B2 B1:C2)",
        // Separators, arrays, operators. zh-CN: 分隔符, 数组, 运算符.
        "of:={1;2|3;4}" to "{1,2;3,4}",
        "of:=SUM({1;2;3})" to "SUM({1,2,3})",
        "of:=IF([.A1]>0;\"yes\";\"no\")" to "IF(A1>0,\"yes\",\"no\")",
        "of:=-[.A1]^2" to "-A1^2",
        "of:=[.A1]<>[.B1]" to "A1<>B1",
        "of:=[.A1]>=[.B1]" to "A1>=B1",
        "of:=SUMPRODUCT(([.A1:.A3]>1)*([.B1:.B3]))" to "SUMPRODUCT((A1:A3>1)*(B1:B3))",
        "of:=([.A1]+[.B1])*([.C1]-1)/2" to "(A1+B1)*(C1-1)/2",
        "of:=50%*[.A1]" to "50%*A1",
        // Strings, errors, numbers. zh-CN: 字符串, 错误值, 数字.
        "of:=CONCATENATE(\"a;b|c\";[.A1])" to "CONCATENATE(\"a;b|c\",A1)",
        "of:=\"say \"\"hi\"\"\"" to "\"say \"\"hi\"\"\"",
        "of:=\"[.A1]\"&[.A1]" to "\"[.A1]\"&A1",
        "of:=1/0" to "1/0",
        "of:=IFERROR(1/0;#N/A)" to "IFERROR(1/0,#N/A)",
        "of:=ISERROR(#DIV/0!)" to "ISERROR(#DIV/0!)",
        "of:=1.5E+3*2" to "1.5E+3*2",
        "of:=.5+1" to ".5+1",
        "of:=TRUE()" to "TRUE()",
        // Function names. zh-CN: 函数名.
        "of:=COM.MICROSOFT.IFS([.A1]>1;1;TRUE();0)" to "_xlfn.IFS(A1>1,1,TRUE(),0)",
        "of:=COM.MICROSOFT.CONCAT([.A1];[.B1])" to "_xlfn.CONCAT(A1,B1)",
        "of:=COM.MICROSOFT.FILTER([.A1:.A9];[.B1:.B9]>0)" to "_xlfn._xlws.FILTER(A1:A9,B1:B9>0)",
        "of:=COM.MICROSOFT.XLOOKUP(1;[.A1:.A3];[.B1:.B3])" to "_xlfn.XLOOKUP(1,A1:A3,B1:B3)",
        "of:=COM.MICROSOFT.STDEV.S([.A1:.A9])" to "_xlfn.STDEV.S(A1:A9)",
        "of:=COM.MICROSOFT.CEILING([.A1];2)" to "CEILING(A1,2)",
        "of:=LEGACY.NORMSDIST(1)" to "NORMSDIST(1)",
        "of:=FORMULA([.A1])" to "_xlfn.FORMULATEXT(A1)",
        "of:=DAYS([.A1];[.A2])" to "_xlfn.DAYS(A1,A2)",
        "of:=VLOOKUP([.A1];[\$Data.A1:.C9];3;0)" to "VLOOKUP(A1,Data!A1:C9,3,0)",
        // Prefixes. zh-CN: 前缀.
        "oooc:=SUM([.A1];[.A2])" to "SUM(A1,A2)",
        "msoxl:=SUM(A1,A2)" to "SUM(A1,A2)",
        "=SUM([.A1];[.A2])" to "SUM(A1,A2)",
        // Forms that keep the cached value. zh-CN: 保留缓存值的形式.
        "of:=" to null,
        "of:=SUM(" to null,
        "of:=SUM([.A1)" to null,
        "of:=SUM([.A1]~[.A2])" to null,
        "of:=['file:///x.ods'#\$Sheet1.A1]" to null,
        "of:=ORG.OPENOFFICE.STYLE(\"x\")" to null,
        "of:=ORG.LIBREOFFICE.RAWSUBTRACT(1;2)" to null,
        "of:=LEGACY.SOMETHING(1)" to null,
        "of:=[.A1:.B]" to null,
        "of:=[.A]" to null,
        "of:=[.A1:\$Other.B2]" to null,
        "of:={1|2" to null,
        "of:=SUM(1)|2" to null,
        "of:=\"open" to null,
    )

    /** Excel (as POI keeps it) -> OpenFormula. zh-CN: Excel (按 POI 保存的形式) -> OpenFormula. */
    private val toOdf: List<Pair<String, String?>> = listOf(
        "SUM(B1,B6)" to "of:=SUM([.B1];[.B6])",
        "=SUM(A1,A2)" to "of:=SUM([.A1];[.A2])",
        "Values!B1*2" to "of:=[\$Values.B1]*2",
        "'My Sheet'!A1*1.5" to "of:=[\$'My Sheet'.A1]*1.5",
        "'It''s'!A1" to "of:=[\$'It''s'.A1]",
        "SUM(A1:B2)" to "of:=SUM([.A1:.B2])",
        "SUM(Sheet1!A1:B2)" to "of:=SUM([\$Sheet1.A1:.B2])",
        "SUM(A:A)" to "of:=SUM([.A:.A])",
        "SUM(1:1)" to "of:=SUM([.1:.1])",
        "SUM(Sheet1:Sheet3!A1)" to "of:=SUM([\$Sheet1.A1:\$Sheet3.A1])",
        "\$A\$1+A\$2" to "of:=[.\$A\$1]+[.A\$2]",
        "{1,2;3,4}" to "of:={1;2|3;4}",
        "IF(A1>0,\"a,b\",B1)" to "of:=IF([.A1]>0;\"a,b\";[.B1])",
        "SUM((A1,A2))" to "of:=SUM(([.A1]~[.A2]))",
        "_xlfn.IFS(A1>1,1,TRUE,0)" to "of:=COM.MICROSOFT.IFS([.A1]>1;1;TRUE();0)",
        "_xlfn._xlws.FILTER(A1:A9,B1:B9>0)" to "of:=COM.MICROSOFT.FILTER([.A1:.A9];[.B1:.B9]>0)",
        "_xlfn.FORMULATEXT(A1)" to "of:=FORMULA([.A1])",
        "NORMSDIST(1)" to "of:=LEGACY.NORMSDIST(1)",
        "#REF!+1" to "of:=#REF!+1",
        "1.5E+3*.5" to "of:=1.5E+3*.5",
        "IFERROR(1/0,#N/A)" to "of:=IFERROR(1/0;#N/A)",
        "Table1[#This Row]" to null,
        "[1]Sheet1!A1" to null,
        "MyName*2" to null,
        "_xludf.MYFUNC(1)" to null,
        "SUM(A1" to null,
        "A1,B1" to null,
    )

    @Test
    fun `OpenFormula converts to Excel syntax`() {
        for ((odf, excel) in toExcel) assertEquals(odf, excel, OdsFormula.toExcel(odf))
    }

    @Test
    fun `Excel syntax converts to OpenFormula`() {
        for ((excel, odf) in toOdf) assertEquals(excel, odf, OdsFormula.toOdf(excel))
    }

    @Test
    fun `the cases cover more than sixty forms`() {
        assertEquals(true, toExcel.size + toOdf.size >= 60)
    }

    @Test
    fun `formulas survive a round trip through OpenFormula`() {
        val excel = listOf(
            "SUM(B1,B6)", "Values!B1*2", "'My Sheet'!A1*1.5", "SUM(Sheet1!A1:B2)", "SUM(A:A)", "SUM(1:3)", "\$A\$1+A\$2+\$A3",
            "{1,2;3,4}", "IF(A1>0,\"a;b\",\"c|d\")", "_xlfn.IFS(A1>1,1,TRUE(),0)", "_xlfn._xlws.SORT(A1:A9)",
            "_xlfn.FORMULATEXT(A1)", "NORMSDIST(1)", "IFERROR(1/0,#N/A)", "-A1^2%", "VLOOKUP(A1,Data!A1:C9,3,FALSE())",
        )
        for (formula in excel) {
            val odf = OdsFormula.toOdf(formula)
            assertNotNull(formula, odf)
            assertEquals(formula, formula, OdsFormula.toExcel(odf!!))
        }
        assertEquals("of:=[\$Values.B1]*2", OdsFormula.toOdf(OdsFormula.toExcel("of:=[Values.B1]*2")!!))
    }

    @Test
    fun `POI parses every Excel text the import produces`() {
        XSSFWorkbook().use { workbook ->
            for (name in listOf("Values", "Sheet1", "Sheet2", "Sheet3", "My Sheet", "It's", "Data", "Other", "Q 1", "Q 2", "Q 3", "Q 4")) {
                workbook.createSheet(name)
            }
            val cell = workbook.getSheetAt(0).createRow(0).createCell(0)
            for ((odf, excel) in toExcel) {
                excel ?: continue
                try {
                    cell.cellFormula = excel
                } catch (e: RuntimeException) {
                    throw AssertionError("POI rejects $excel (from $odf)", e)
                }
                assertNotNull(odf, cell.cellFormula)
            }
        }
    }

    @Test
    fun `the exporter prefix is the canonical one`() {
        assertEquals("of:=", OdsFormula.PREFIX)
        assertNull(OdsFormula.toOdf("   "))
        assertNull(OdsFormula.toExcel("   "))
    }

}
