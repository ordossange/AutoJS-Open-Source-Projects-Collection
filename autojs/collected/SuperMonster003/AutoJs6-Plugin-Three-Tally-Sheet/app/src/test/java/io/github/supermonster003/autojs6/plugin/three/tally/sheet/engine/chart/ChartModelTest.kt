package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxWarningCodes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

/** The shared chart model (roadmap D248): the `ChartInfo` document and the warning. zh-CN: 共用图表模型 (路线图 D248): `ChartInfo` 文档与警告. */
class ChartModelTest {

    private val anchor = ChartAnchor(CellRange(2, 5, 20, 12), 320.0, 20.0, 480.0, 288.0)

    @Test
    fun infoIsTheChartInfoOfTheContract() {
        val model = ChartModel(
            type = XlsxContract.CHART_TYPE_COLUMN,
            groups = listOf(
                ChartGroup(
                    XlsxContract.CHART_TYPE_COLUMN,
                    listOf(
                        ChartSeries(
                            values = ChartData("Charts!\$B\$2:\$B\$7", listOf(12.0, 18.0)),
                            name = ChartText("Charts!\$B\$1", "North"),
                            categories = ChartData("Charts!\$A\$2:\$A\$7", listOf("Jan", "Feb")),
                        ),
                        ChartSeries(values = ChartData("Charts!\$C\$2:\$C\$7"), name = ChartText(null, "Target")),
                    ),
                    stacking = ChartStacking.PERCENT,
                ),
            ),
            title = "Sales",
            anchor = anchor,
            index = 2,
            name = "Chart 2",
        )
        val info = model.info(SheetLimits.XLSX)
        assertEquals(listOf("index", "name", "type", "threeD", "title", "anchor", "categories", "series", "supported"), info.keys.toList())
        assertEquals(2, info["index"])
        assertEquals("Chart 2", info["name"])
        assertEquals("column", info["type"])
        assertEquals(false, info["threeD"])
        assertEquals("E2:L20", info["anchor"])
        assertEquals("Charts!\$A\$2:\$A\$7", info["categories"])
        assertEquals(
            listOf(
                mapOf("name" to "Charts!\$B\$1", "values" to "Charts!\$B\$2:\$B\$7", "x" to null, "size" to null),
                mapOf("name" to "Target", "values" to "Charts!\$C\$2:\$C\$7", "x" to null, "size" to null),
            ),
            info["series"],
        )
        assertEquals(true, info["supported"])
        assertEquals(ChartStacking.PERCENT, model.stacking)
        assertEquals(XlsxContract.CHART_STACKED_PERCENT, model.stacking.spec)
        assertNull(model.warning("Charts"))
    }

    @Test
    fun anUnsupportedChartWarnsWithItsCode() {
        val model = ChartModel(XlsxContract.CHART_TYPE_OTHER, emptyList(), supported = false, unsupported = listOf("stockChart"), index = 1, name = "Chart 1", anchor = anchor)
        val (code, detail) = XlsxWarningCodes.decode(model.warning("Data"))!!
        assertEquals(XlsxWarningCodes.CHART_UNSUPPORTED_TYPE, code)
        assertEquals("chart 1 \"Chart 1\" on sheet \"Data\": stockChart", detail)
        assertNull(model.categories)
    }

    @Test
    fun paletteCyclesTheSixOfficeAccents() {
        assertEquals(0x4472C4, ChartModel.paletteColor(0))
        assertEquals(0x70AD47, ChartModel.paletteColor(5))
        assertEquals(0x4472C4, ChartModel.paletteColor(6))
        assertEquals(listOf("1", "2.5", "", "x"), ChartData(null, listOf(1.0, 2.5, null, "x")).labels())
        assertEquals(listOf(1.0, null), ChartData(null, listOf(1.0, "x")).numbers())
    }

}
