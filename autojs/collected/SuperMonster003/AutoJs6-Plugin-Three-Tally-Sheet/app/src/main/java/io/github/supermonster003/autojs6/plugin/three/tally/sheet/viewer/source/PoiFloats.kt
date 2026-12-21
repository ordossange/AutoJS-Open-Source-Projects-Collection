package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source

import android.util.Log
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartData
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartModel
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartReader
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartRefs
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartRefs.Kind
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartSource
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartText
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.Charts
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.Images
import org.apache.poi.hssf.usermodel.HSSFChildAnchor
import org.apache.poi.hssf.usermodel.HSSFClientAnchor
import org.apache.poi.hssf.usermodel.HSSFPicture
import org.apache.poi.hssf.usermodel.HSSFShape
import org.apache.poi.hssf.usermodel.HSSFShapeGroup
import org.apache.poi.hssf.usermodel.HSSFSheet
import org.apache.poi.ooxml.util.POIXMLUnits
import org.apache.poi.ss.usermodel.PictureData
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.xssf.usermodel.XSSFChart
import org.apache.poi.xssf.usermodel.XSSFClientAnchor
import org.apache.poi.xssf.usermodel.XSSFDrawing
import org.apache.poi.xssf.usermodel.XSSFGraphicFrame
import org.apache.poi.xssf.usermodel.XSSFPicture
import org.apache.poi.xssf.usermodel.XSSFShape
import org.apache.poi.xssf.usermodel.XSSFShapeGroup
import org.apache.poi.xssf.usermodel.XSSFSheet
import org.openxmlformats.schemas.drawingml.x2006.main.CTPoint2D
import org.openxmlformats.schemas.drawingml.x2006.main.CTPositiveSize2D
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTMarker
import javax.xml.namespace.QName

/**
 * The pictures and charts of one POI sheet (roadmap P8.4, D250), read when the sheet opens; picture data is read only
 * when asked for. Offsets inside cells become fractions of the cell sizes the file sets, so a picture keeps covering the
 * same cells when the viewer measures a column differently. Document thread only.
 *
 * A chart gets its [ChartModel] (roadmap P8.5, D249): the cached points first, read from the cells by reference when a
 * cache is empty (D251), references to other sheets included; while editing ([live]) every point comes from the cells,
 * so an edit reopens the sheet with models that differ only for the charts whose cells changed. Top-level charts carry
 * the index, name and anchor the API gives them (D258); an Excel 2016 chart (chartex) is an unsupported model, drawn as
 * a placeholder; a chart inside a group has index 0, as the API does not count it (D284).
 *
 * Asking an xls sheet for its patriarch while editing is safe: an xls file written after that is byte for byte the one
 * written without it, charts included (checked with xls files of 11 charts written by LibreOffice and by Excel).
 * zh-CN: 一个 POI 工作表的图片与图表 (路线图 P8.4, D250), 在打开工作表时读取; 图片数据只在需要时读取. 单元格内的偏移换算为文件所设单元格尺寸的
 * 比例, 这样查看器对某列测得不同宽度时图片仍覆盖同样的单元格. 只在文档线程上使用.
 *
 * 图表带有其 [ChartModel] (路线图 P8.5, D249): 优先使用缓存的数据点, 缓存为空时按引用从单元格读取 (D251), 包括指向其他工作表的引用;
 * 编辑时 ([live]) 所有数据点都从单元格读取, 因此编辑后重新打开工作表得到的模型只在单元格变了的图表上不同. 顶层图表带有 API 给出的序号, 名称与
 * 锚点 (D258); Excel 2016 图表 (chartex) 是不受支持的模型, 画成占位框; 组合内的图表序号为 0, 因为 API 不计入它 (D284).
 *
 * 编辑时请求 xls 工作表的绘图根对象是安全的: 之后写出的 xls 文件与不请求时逐字节相同, 图表也保留 (已用 LibreOffice 与 Excel 写出的含 11 个图表的
 * xls 文件核对).
 */
internal class PoiFloats(private val poi: Sheet, private val limits: SheetLimits = SheetLimits.XLSX, private val live: Boolean = false) {

    private val list = ArrayList<SheetFloat>()

    private val data = HashMap<String, PictureData>()

    private val defaultRowHeight = Images.defaultRowPoints(poi) * SheetContent.DP_PER_POINT

    /** The models of the top-level charts by relation id, as the API reads them. zh-CN: 顶层图表的模型, 以关系 id 为键, 与 API 读取的一致. */
    private var models: Map<String, ChartModel> = emptyMap()

    private val source by lazy { ChartSource(poi.workbook, poi, limits, cache = true) }

    /** The floats in drawing order. zh-CN: 按绘制顺序排列的浮动对象. */
    val floats: List<SheetFloat> get() = list

    /** The last 1-based row any float covers, 0 without floats. zh-CN: 浮动对象覆盖到的最后一行 (1 基), 没有浮动对象时为 0. */
    var lastRow = 0
        private set

    /** The last 1-based column any float covers, 0 without floats. zh-CN: 浮动对象覆盖到的最后一列 (1 基), 没有浮动对象时为 0. */
    var lastColumn = 0
        private set

    init {
        try {
            when (poi) {
                is XSSFSheet -> readXssf(poi)
                is HSSFSheet -> readHssf(poi)
            }
        } catch (e: Throwable) {
            // A drawing POI cannot read leaves the cells readable. zh-CN: POI 读不了的绘图不影响单元格的读取.
            Log.w(TAG, "floats of ${poi.sheetName} failed", e)
            list.clear()
            data.clear()
        }
        for (float in list) extent(float.anchor)
    }

    /** The data of the picture [float], or null. zh-CN: 图片 [float] 的数据, 或 null. */
    fun pictureData(float: SheetFloat): ByteArray? = float.picture?.let { data[it] }?.data

    // xlsx. zh-CN: xlsx.

    private fun readXssf(sheet: XSSFSheet) {
        val drawing = sheet.drawingPatriarch ?: return
        models = topModels(sheet)
        for (shape in drawing.shapes) {
            val anchor = (shape.anchor as? XSSFClientAnchor)?.let(::anchorOf) ?: continue
            visit(drawing, shape, anchor)
        }
    }

    private fun visit(drawing: XSSFDrawing, shape: XSSFShape, anchor: FloatAnchor) {
        when (shape) {
            is XSSFPicture -> {
                val picture = runCatching { shape.pictureData }.getOrNull()
                val key = picture?.packagePart?.partName?.name
                if (key != null) data[key] = picture
                val format = picture?.let { runCatching { it.suggestFileExtension() }.getOrNull() }?.lowercase()
                list += SheetFloat(list.size, FloatKind.PICTURE, anchor, name(shape), key, format)
            }
            is XSSFGraphicFrame -> {
                val model = chartOf(drawing, shape) ?: return
                list += SheetFloat(list.size, FloatKind.CHART, anchor, name(shape), title = model.title, chart = model)
            }
            is XSSFShapeGroup -> {
                val xfrm = shape.ctGroupShape.grpSpPr?.xfrm ?: return
                if (!xfrm.isSetChOff || !xfrm.isSetChExt) return
                val x0 = length(xfrm.chOff, true)
                val y0 = length(xfrm.chOff, false)
                val cx = xfrm.chExt.cx.toDouble()
                val cy = xfrm.chExt.cy.toDouble()
                if (cx <= 0.0 || cy <= 0.0) return
                for (child in shape) {
                    val box = childBox(child) ?: continue
                    val left = ((box[0] - x0) / cx).toFloat()
                    val top = ((box[1] - y0) / cy).toFloat()
                    val right = ((box[0] + box[2] - x0) / cx).toFloat()
                    val bottom = ((box[1] + box[3] - y0) / cy).toFloat()
                    visit(drawing, child, FloatAnchor.Child(anchor, left, top, right, bottom))
                }
            }
        }
    }

    /** x, y, width, height of a shape inside a group, in the group's child units. zh-CN: 组合内形状的 x, y, 宽, 高, 以组合的子坐标单位计. */
    private fun childBox(shape: XSSFShape): DoubleArray? {
        val (off, ext) = when (shape) {
            is XSSFPicture -> shape.ctPicture.spPr?.xfrm?.let { if (it.isSetOff && it.isSetExt) it.off to it.ext else null }
            is XSSFGraphicFrame -> shape.ctGraphicalObjectFrame.xfrm?.let { if (it.isSetOff && it.isSetExt) it.off to it.ext else null }
            is XSSFShapeGroup -> shape.ctGroupShape.grpSpPr?.xfrm?.let { if (it.isSetOff && it.isSetExt) it.off to it.ext else null }
            else -> null
        } ?: return null
        return doubleArrayOf(length(off, true), length(off, false), ext.cx.toDouble(), ext.cy.toDouble())
    }

    private fun length(point: CTPoint2D, x: Boolean): Double =
        POIXMLUnits.parseLength(if (x) point.xgetX() else point.xgetY()).toDouble()

    /** The model of the chart in [frame], null when the frame holds no chart. zh-CN: [frame] 中图表的模型, 不含图表时为 null. */
    private fun chartOf(drawing: XSSFDrawing, frame: XSSFGraphicFrame): ChartModel? {
        val graphicData = frame.ctGraphicalObjectFrame.graphic?.graphicData ?: return null
        val uri = graphicData.uri
        if (uri != Charts.CHART_NS && uri != Charts.CHARTEX_NS) return null
        val cursor = graphicData.newCursor()
        val id = try {
            if (!cursor.toFirstChild()) return null
            cursor.getAttributeText(RELATION_ID) ?: return null
        } finally {
            cursor.close()
        }
        val model = models[id] ?: when (uri) {
            Charts.CHART_NS -> {
                val chart = runCatching { drawing.getRelationById(id) }.getOrNull() as? XSSFChart ?: return null
                // The workbook theme resolves scheme colors of the series, as `getChart` reads them (roadmap Q162).
                // zh-CN: 工作簿主题解析系列的配色方案颜色, 与 `getChart` 的读取一致 (路线图 Q162).
                val read = ChartReader.read(chart.ctChartSpace, source.theme) { data, kind -> source.filled(data, kind) ?: data }
                read.copy(name = name(frame), groups = read.groups.map { g -> g.copy(series = g.series.map { it.copy(name = source.filled(it.name)) }) })
            }
            else -> ChartReader.unsupported("Excel 2016 chart").copy(name = name(frame))
        }
        // A chart the reader cannot use (one without series, say) keeps the title of its part for the placeholder.
        // zh-CN: 读取器无法使用的图表 (例如没有系列的) 保留其部件里的标题, 供占位框显示.
        val titled = if (model.title != null || uri != Charts.CHART_NS) model else {
            val title = runCatching { (drawing.getRelationById(id) as? XSSFChart)?.titleText?.string }.getOrNull()?.takeIf { it.isNotBlank() }
            if (title == null) model else model.copy(title = title)
        }
        return if (live && titled.supported) fromCells(titled) else titled
    }

    private fun topModels(sheet: XSSFSheet): Map<String, ChartModel> = try {
        Charts.frames(sheet).zip(Charts.read(sheet.workbook, sheet, limits)).mapNotNull { (frame, model) -> frame.relId?.let { it to model } }.toMap()
    } catch (e: Exception) {
        Log.w(TAG, "charts of ${poi.sheetName} failed", e)
        emptyMap()
    } catch (e: LinkageError) {
        Log.w(TAG, "charts of ${poi.sheetName} failed", e)
        emptyMap()
    }

    /**
     * [model] with every point and series name read from the cells its references name; a reference that does not
     * resolve keeps its cached data.
     * zh-CN: 所有数据点与系列名都按引用从单元格读取的 [model]; 无法解析的引用保留其缓存数据.
     */
    private fun fromCells(model: ChartModel): ChartModel {
        fun cells(data: ChartData, kind: Kind): ChartData = if (data.ref == null) data else source.reread(data, kind)
        return model.copy(groups = model.groups.map { group ->
            group.copy(series = group.series.map { s ->
                s.copy(
                    values = cells(s.values, Kind.NUMBERS),
                    name = s.name?.let(::nameFromCell),
                    categories = s.categories?.let { cells(it, Kind.LABELS) },
                    x = s.x?.let { cells(it, Kind.NUMBERS) },
                    size = s.size?.let { cells(it, Kind.NUMBERS) },
                )
            })
        })
    }

    private fun nameFromCell(name: ChartText): ChartText {
        val ref = name.ref?.let { ChartRefs.parseOrNull(it, limits) } ?: return name
        val sheet = runCatching { ChartRefs.resolve(poi.workbook, poi, ref, "") }.getOrNull()?.first ?: return name
        return name.copy(text = ChartRefs.text(sheet, ref.range.firstRow, ref.range.firstColumn))
    }

    private fun name(shape: XSSFShape): String? = runCatching { shape.shapeName }.getOrNull()?.takeIf { it.isNotBlank() }

    private fun anchorOf(anchor: XSSFClientAnchor): FloatAnchor? {
        val position = anchor.position
        val size = anchor.size
        return when {
            position != null && size != null -> FloatAnchor.Absolute(
                dp(POIXMLUnits.parseLength(position.xgetX())), dp(POIXMLUnits.parseLength(position.xgetY())), dp(size), dpHeight(size),
            )
            size != null -> FloatAnchor.OneCell(point(anchor.from ?: return null), dp(size), dpHeight(size))
            else -> FloatAnchor.TwoCell(point(anchor.from ?: return null), point(anchor.to ?: return null))
        }
    }

    private fun point(marker: CTMarker): CellPoint {
        val column = marker.col + 1
        val row = marker.row + 1
        val columnOffset = dp(POIXMLUnits.parseLength(marker.xgetColOff()))
        val rowOffset = dp(POIXMLUnits.parseLength(marker.xgetRowOff()))
        return CellPoint(column, fraction(columnOffset, fileWidth(column)), row, fraction(rowOffset, fileHeight(row)))
    }

    private fun dp(emu: Long): Float = emu / EMU_PER_DP

    private fun dp(size: CTPositiveSize2D): Float = size.cx / EMU_PER_DP

    private fun dpHeight(size: CTPositiveSize2D): Float = size.cy / EMU_PER_DP

    // xls. zh-CN: xls.

    private fun readHssf(sheet: HSSFSheet) {
        val patriarch = sheet.drawingPatriarch ?: return
        for (shape in patriarch.children) {
            val anchor = (shape.anchor as? HSSFClientAnchor)?.let(::anchorOf) ?: continue
            visit(shape, anchor)
        }
    }

    private fun visit(shape: HSSFShape, anchor: FloatAnchor) {
        when (shape) {
            is HSSFPicture -> {
                val index = shape.pictureIndex
                val picture = runCatching { shape.pictureData }.getOrNull()
                val key = if (picture != null) "blip:$index" else null
                if (picture != null && key != null) data[key] = picture
                val format = picture?.let { runCatching { it.suggestFileExtension() }.getOrNull() }?.lowercase()
                val name = runCatching { shape.fileName }.getOrNull()?.takeIf { it.isNotBlank() } ?: runCatching { shape.shapeName }.getOrNull()?.takeIf { it.isNotBlank() }
                list += SheetFloat(list.size, FloatKind.PICTURE, anchor, name, key, format)
            }
            is HSSFShapeGroup -> {
                val width = (shape.x2 - shape.x1).toFloat()
                val height = (shape.y2 - shape.y1).toFloat()
                if (width <= 0f || height <= 0f) return
                for (child in shape.children) {
                    val box = child.anchor as? HSSFChildAnchor ?: continue
                    visit(
                        child, FloatAnchor.Child(
                            anchor, (box.dx1 - shape.x1) / width, (box.dy1 - shape.y1) / height,
                            (box.dx2 - shape.x1) / width, (box.dy2 - shape.y1) / height,
                        ),
                    )
                }
            }
            // Only xlsx / xlsm carry charts (roadmap D248); other shapes are not floats. zh-CN: 只有 xlsx / xlsm 带图表 (路线图 D248); 其他形状不是浮动对象.
            else -> Unit
        }
    }

    private fun anchorOf(anchor: HSSFClientAnchor): FloatAnchor {
        val from = CellPoint(anchor.col1 + 1, anchor.dx1 / HSSF_DX, anchor.row1 + 1, anchor.dy1 / HSSF_DY)
        val to = CellPoint(anchor.col2 + 1, anchor.dx2 / HSSF_DX, anchor.row2 + 1, anchor.dy2 / HSSF_DY)
        return FloatAnchor.TwoCell(clamp(from), clamp(to))
    }

    private fun clamp(point: CellPoint): CellPoint =
        CellPoint(point.column, point.columnFraction.coerceIn(0f, 1f), point.row, point.rowFraction.coerceIn(0f, 1f))

    // Sizes the file sets. zh-CN: 文件设定的尺寸.

    private fun fileWidth(column: Int): Float = if (poi.isColumnHidden(column - 1)) 0f else PoiSource.widthDp(poi.getColumnWidth(column - 1))

    private fun fileHeight(row: Int): Float {
        val poiRow = poi.getRow(row - 1) ?: return defaultRowHeight
        return Images.rowPoints(poi, poiRow) * SheetContent.DP_PER_POINT
    }

    private fun fraction(offset: Float, size: Float): Float = if (size <= 0f) 0f else (offset / size).coerceIn(0f, 1f)

    /** Widens [lastRow] and [lastColumn] to cover [anchor]. zh-CN: 扩大 [lastRow] 与 [lastColumn] 以覆盖 [anchor]. */
    private fun extent(anchor: FloatAnchor) {
        when (anchor) {
            is FloatAnchor.TwoCell -> {
                cover(anchor.from)
                cover(anchor.to)
            }
            is FloatAnchor.OneCell -> {
                cover(anchor.from)
                lastColumn = maxOf(lastColumn, walk(anchor.from.column, anchor.from.columnFraction * fileWidth(anchor.from.column) + anchor.width, ::fileWidth))
                lastRow = maxOf(lastRow, walk(anchor.from.row, anchor.from.rowFraction * fileHeight(anchor.from.row) + anchor.height, ::fileHeight))
            }
            is FloatAnchor.Absolute -> {
                lastColumn = maxOf(lastColumn, walk(1, anchor.x + anchor.width, ::fileWidth))
                lastRow = maxOf(lastRow, walk(1, anchor.y + anchor.height, ::fileHeight))
            }
            is FloatAnchor.Child -> extent(anchor.group)
        }
    }

    private fun cover(point: CellPoint) {
        lastColumn = maxOf(lastColumn, if (point.columnFraction > 0f) point.column else point.column - 1, 1)
        lastRow = maxOf(lastRow, if (point.rowFraction > 0f) point.row else point.row - 1, 1)
    }

    /** The index where a length starting at [first] ends. zh-CN: 从 [first] 开始的长度结束处的索引. */
    private fun walk(first: Int, length: Float, size: (Int) -> Float): Int {
        var index = first
        var rest = length
        var steps = 0
        while (steps < MAX_WALK) {
            val current = size(index)
            if (rest <= current) break
            rest -= current
            index++
            steps++
        }
        return index
    }

    companion object {

        private const val TAG = "TallyFloats"

        /** EMUs per pixel at 96 dpi, which the viewer takes as one dp. zh-CN: 96 dpi 下每像素的 EMU 数, 查看器视为一个 dp. */
        const val EMU_PER_DP = 9525f

        /** An xls anchor offsets in 1/1024 of the column width and 1/256 of the row height. zh-CN: xls 锚点的偏移以列宽的 1/1024 与行高的 1/256 计. */
        private const val HSSF_DX = 1024f

        private const val HSSF_DY = 256f

        /** Steps the extent of a fixed size anchor may take. zh-CN: 固定尺寸锚点计算范围时至多走的步数. */
        private const val MAX_WALK = 100_000

        private val RELATION_ID = QName("http://schemas.openxmlformats.org/officeDocument/2006/relationships", "id")

    }

}
