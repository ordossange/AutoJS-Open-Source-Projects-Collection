package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartRefs.Kind
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.xssf.usermodel.XSSFChart
import org.apache.poi.xssf.usermodel.XSSFDrawing
import org.apache.poi.xssf.usermodel.XSSFSheet
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.apache.xmlbeans.XmlCursor
import org.apache.xmlbeans.XmlObject
import javax.xml.namespace.QName

/**
 * Rewrites the caches of the chart references of a workbook from its cells (roadmap Q163): every `c:numRef` and
 * `c:strRef` of every chart part (series values, categories, x / y values, bubble sizes, series names, titles) whose
 * `c:f` is one row or one column of an existing sheet gets its `c:numCache` / `c:strCache` read again, so Excel,
 * LibreOffice and the viewer (which reads caches first, D251) show the values just saved. A reference that has no cache,
 * or only the empty one POI leaves for a reference without points, stays so (a chart of the streaming writer keeps its
 * references only, D290); a reference that does not resolve (a missing sheet, a union, a block) and `c:multiLvlStrRef`
 * keep their caches.
 * zh-CN: 按单元格重写工作簿中图表引用的缓存 (路线图 Q163): 每个图表部件中的 `c:numRef` 与 `c:strRef` (系列值, 分类, x / y 值, 气泡大小,
 * 系列名, 标题), 只要其 `c:f` 是现有工作表的一行或一列, 就重新读取其 `c:numCache` / `c:strCache`, 使 Excel, LibreOffice 与查看器
 * (优先读缓存, D251) 显示刚保存的值. 没有缓存, 或只有 POI 给没有数据点的引用留下的空缓存的引用保持原样 (流式写入器的图表只保留引用,
 * D290); 无法解析的引用 (工作表不存在, 联合
 * 引用, 区块) 与 `c:multiLvlStrRef` 保留原缓存.
 */
internal object ChartCaches {

    /**
     * Refreshes the caches of the workbook of [editor] when its values or structure changed since the last refresh
     * ([BookEditor.chartsStale]): before a save ([io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver])
     * and before `getCharts` reads an edited workbook. Answers the number of caches rewritten.
     * zh-CN: 当 [editor] 的工作簿自上次刷新以来值或结构有改动 ([BookEditor.chartsStale]) 时刷新其缓存: 在保存
     * ([io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver]) 之前, 以及 `getCharts` 读取已编辑的工作簿之前.
     * 返回重写的缓存数.
     */
    fun refreshIfStale(editor: BookEditor): Int {
        if (!editor.chartsStale) return 0
        editor.chartsStale = false
        val workbook = editor.workbook as? XSSFWorkbook ?: return 0
        return refresh(workbook, editor.limits)
    }

    /**
     * Refreshes the caches of every chart of [workbook] (charts in worksheets, chart sheets and groups); answers the
     * number of caches rewritten.
     * zh-CN: 刷新 [workbook] 中所有图表 (工作表, 图表工作表与组合中的图表) 的缓存; 返回重写的缓存数.
     */
    fun refresh(workbook: XSSFWorkbook, limits: SheetLimits): Int {
        var count = 0
        for (i in 0 until workbook.numberOfSheets) {
            val sheet = workbook.getSheetAt(i) as? XSSFSheet ?: continue
            for (drawing in sheet.relations.filterIsInstance<XSSFDrawing>()) {
                for (chart in drawing.relations.filterIsInstance<XSSFChart>()) count += refresh(workbook, sheet, chart, limits)
            }
        }
        return count
    }

    /** Refreshes the caches of [chart] on [home]. zh-CN: 刷新 [home] 上 [chart] 的缓存. */
    fun refresh(workbook: XSSFWorkbook, home: Sheet, chart: XSSFChart, limits: SheetLimits): Int {
        val refs = ArrayList<XmlObject>()
        val cursor = chart.ctChartSpace.newCursor()
        try {
            collect(cursor, refs)
        } finally {
            cursor.close()
        }
        var count = 0
        for (ref in refs) if (rewrite(workbook, home, ref, limits)) count++
        return count
    }

    private fun collect(cursor: XmlCursor, out: MutableList<XmlObject>) {
        if (!cursor.toFirstChild()) return
        do {
            val name = cursor.name
            if (name.namespaceURI == ChartWriter.CHART_NS && (name.localPart == NUM_REF || name.localPart == STR_REF)) {
                out += cursor.getObject()
            } else {
                collect(cursor, out)
            }
        } while (cursor.toNextSibling())
        cursor.toParent()
    }

    private fun rewrite(workbook: XSSFWorkbook, home: Sheet, ref: XmlObject, limits: SheetLimits): Boolean {
        val cursor = ref.newCursor()
        try {
            val numbers = cursor.name.localPart == NUM_REF
            if (!cursor.toChild(F)) return false
            val formula = cursor.textValue.trim()
            cursor.toParent()
            if (!cursor.toChild(if (numbers) NUM_CACHE else STR_CACHE)) return false
            if (empty(cursor)) return false
            val parsed = ChartRefs.parseOrNull(formula, limits) ?: return false
            if (parsed.range.rowCount > 1 && parsed.range.columnCount > 1) return false
            val sheet = runCatching { ChartRefs.resolve(workbook, home, parsed, "").first }.getOrNull() ?: return false
            val data = ChartRefs.read(sheet, parsed.range, if (numbers) Kind.NUMBERS else Kind.LABELS)
            // The cache goes where the old one was, before any c:extLst. zh-CN: 新缓存放在旧缓存的位置, 位于 c:extLst 之前.
            cursor.removeXml()
            if (numbers) numCache(cursor, data) else strCache(cursor, texts(sheet, parsed.range, data))
            return true
        } finally {
            cursor.close()
        }
    }

    /**
     * Whether the cache at [cache] is the empty one POI leaves for a reference without points (no point, a count of 0
     * or none), as the charts of the streaming writer have (D290): it stands for no cache, and readers compute the values.
     * zh-CN: [cache] 处的缓存是否为 POI 给没有数据点的引用留下的空缓存 (没有数据点, 点数为 0 或未写), 流式写入器的图表即是如此 (D290):
     * 它等同于没有缓存, 由读取方计算数值.
     */
    private fun empty(cache: XmlCursor): Boolean {
        val cursor = cache.newCursor()
        try {
            if (cursor.toChild(PT)) return false
            if (!cursor.toChild(PT_COUNT)) return true
            return (cursor.getAttributeText(VAL)?.trim()?.toLongOrNull() ?: 0L) == 0L
        } finally {
            cursor.close()
        }
    }

    /** The cached text of each point: numbers as their cells show them. zh-CN: 各数据点的缓存文本: 数字按单元格的显示. */
    private fun texts(sheet: Sheet, range: CellRange, data: ChartData): List<String?> {
        val horizontal = range.firstRow == range.lastRow && range.firstColumn != range.lastColumn
        return data.points.mapIndexed { i, point ->
            when (point) {
                null -> null
                is Double -> if (horizontal) ChartRefs.text(sheet, range.firstRow, range.firstColumn + i) else ChartRefs.text(sheet, range.firstRow + i, range.firstColumn)
                else -> point.toString()
            }
        }
    }

    private fun numCache(cursor: XmlCursor, data: ChartData) {
        cursor.beginElement(NUM_CACHE)
        cursor.insertElementWithText(FORMAT_CODE, data.formatCode ?: ChartRefs.GENERAL)
        count(cursor, data.points.size)
        data.points.forEachIndexed { i, point ->
            val value = (point as? Double)?.takeIf { it.isFinite() } ?: return@forEachIndexed
            point(cursor, i, ChartData(null, listOf(value)).labels().single())
        }
        cursor.toNextToken()
    }

    private fun strCache(cursor: XmlCursor, texts: List<String?>) {
        cursor.beginElement(STR_CACHE)
        count(cursor, texts.size)
        texts.forEachIndexed { i, text -> if (text != null) point(cursor, i, text) }
        cursor.toNextToken()
    }

    private fun count(cursor: XmlCursor, n: Int) {
        cursor.beginElement(PT_COUNT)
        cursor.insertAttributeWithValue("val", n.toString())
        cursor.toNextToken()
    }

    private fun point(cursor: XmlCursor, idx: Int, value: String) {
        cursor.beginElement(PT)
        cursor.insertAttributeWithValue("idx", idx.toString())
        cursor.insertElementWithText(V, value)
        cursor.toNextToken()
    }

    private const val NUM_REF = "numRef"

    private const val STR_REF = "strRef"

    private val F = QName(ChartWriter.CHART_NS, "f")

    private val NUM_CACHE = QName(ChartWriter.CHART_NS, "numCache")

    private val STR_CACHE = QName(ChartWriter.CHART_NS, "strCache")

    private val FORMAT_CODE = QName(ChartWriter.CHART_NS, "formatCode")

    private val PT_COUNT = QName(ChartWriter.CHART_NS, "ptCount")

    private val PT = QName(ChartWriter.CHART_NS, "pt")

    private val VAL = QName("val")

    private val V = QName(ChartWriter.CHART_NS, "v")

}
