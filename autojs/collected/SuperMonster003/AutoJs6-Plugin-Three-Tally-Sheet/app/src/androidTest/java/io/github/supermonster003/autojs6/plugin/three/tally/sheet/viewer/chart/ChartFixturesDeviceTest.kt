package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.chart

import android.graphics.Bitmap
import android.graphics.Color
import android.util.Log
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartModel
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.FloatKind
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.PoiSource
import java.io.File
import org.autojs.plugin.xlsx.api.XlsxContract
import org.json.JSONArray
import org.json.JSONObject
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Test
import org.junit.runner.RunWith

/**
 * The charts of the office fixtures (roadmap P6.4) as the viewer reads and draws them (roadmap P8.5): every chart float
 * of every sheet gets a model and draws something; the drawings go to `files/floats-check/charts/` on the device for
 * the comparison with LibreOffice (shared notes of batch 10), with a report of types, series and points.
 * zh-CN: 查看器读取并绘制的 office 夹具图表 (路线图 P6.4, P8.5): 每个工作表的每个图表浮动对象都有模型并画出内容; 图画到设备的
 * `files/floats-check/charts/`, 供与 LibreOffice 对照 (批次 10 的共享笔记), 并附类型, 系列与数据点的报告.
 */
@RunWith(AndroidJUnit4::class)
class ChartFixturesDeviceTest {

    private val instrumentation = InstrumentationRegistry.getInstrumentation()

    @Test
    fun fixtureChartsAreReadAndDrawn() {
        val out = File(instrumentation.targetContext.getExternalFilesDir(null), "floats-check/charts").apply {
            deleteRecursively()
            mkdirs()
        }
        val report = JSONArray()
        val renderer = ChartRenderer(DENSITY)
        var charts = 0
        for (name in FIXTURES) {
            val file = File(instrumentation.targetContext.cacheDir, "fixture-$name").apply {
                instrumentation.context.assets.open("office/$name").use { input -> outputStream().use { input.copyTo(it) } }
            }
            val source = PoiSource(BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL)) as PoiBook)
            try {
                for (sheet in source.sheets) {
                    source.open(sheet).use { content ->
                        for (float in content.floats().filter { it.kind == FloatKind.CHART }) {
                            val model = float.chart as? ChartModel
                            assumeTrue("chart models arrive with roadmap P8.2", model != null)
                            model!!
                            val bitmap = renderer.render(model, WIDTH, HEIGHT)
                            val stem = "${name.substringBefore('.')}-s${sheet.index}-${float.index + 1}"
                            File(out, "$stem.png").outputStream().use { bitmap.compress(Bitmap.CompressFormat.PNG, 100, it) }
                            assertTrue("$stem draws nothing", inked(bitmap) > INK_MIN)
                            bitmap.recycle()
                            charts++
                            report.put(JSONObject()
                                .put("file", stem)
                                .put("title", model.title ?: float.title)
                                .put("type", model.type)
                                .put("threeD", model.threeD)
                                .put("supported", model.supported)
                                .put("unsupported", JSONArray(model.unsupported))
                                .put("legend", model.legend)
                                .put("groups", JSONArray(model.groups.map { group ->
                                    JSONObject()
                                        .put("type", group.type)
                                        .put("stacking", group.stacking.toString())
                                        .put("series", JSONArray(group.series.map { s -> "${s.name?.text}: ${s.values.points.size} points" }))
                                })))
                        }
                    }
                }
            } finally {
                source.close()
                file.delete()
            }
        }
        assertTrue("no charts in the fixtures", charts > 0)
        File(out, "charts.json").writeText(report.toString(2))
        Log.i(TAG, "$charts charts drawn to $out")
    }

    private fun inked(bitmap: Bitmap): Int {
        var count = 0
        for (y in 0 until bitmap.height step 2) for (x in 0 until bitmap.width step 2) {
            val p = bitmap.getPixel(x, y)
            if (Color.red(p) + Color.green(p) + Color.blue(p) < INK_SUM) count++
        }
        return count
    }

    private companion object {

        const val TAG = "ChartFixturesDeviceTest"

        val FIXTURES = listOf("lo-charts.xlsx", "lo-charts-3d.xlsx", "excel-charts.xlsx", "excel-charts-3d.xlsx")

        /** Excel's default chart of 480 x 288 dp at density 2. zh-CN: Excel 默认的 480 x 288 dp 图表, 密度 2. */
        const val DENSITY = 2f

        const val WIDTH = 960

        const val HEIGHT = 576

        const val INK_SUM = 600

        const val INK_MIN = 200

    }

}
