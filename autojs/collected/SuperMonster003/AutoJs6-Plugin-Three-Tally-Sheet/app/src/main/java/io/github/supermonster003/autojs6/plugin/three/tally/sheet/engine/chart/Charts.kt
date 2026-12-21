package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRef
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.Images
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.ooxml.PartRelations
import org.apache.poi.openxml4j.opc.OPCPackage
import org.apache.poi.openxml4j.opc.PackagePart
import org.apache.poi.openxml4j.opc.PackagePartName
import org.apache.poi.openxml4j.opc.TargetMode
import org.apache.poi.ss.usermodel.ClientAnchor
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.util.Units
import org.apache.poi.xssf.usermodel.XSSFChart
import org.apache.poi.xssf.usermodel.XSSFClientAnchor
import org.apache.poi.xssf.usermodel.XSSFDrawing
import org.apache.poi.xssf.usermodel.XSSFSheet
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.apache.xmlbeans.XmlCursor
import org.autojs.plugin.xlsx.api.XlsxContract
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTTwoCellAnchor

/**
 * The charts of a sheet (roadmap P8.1, P8.2, D248, D258): the chart frames of its drawing in drawing order (index 1 is
 * the first), read into [ChartModel]s, added, removed and updated. A frame is a `graphicFrame` holding a chart, directly
 * in an anchor or in the `mc:Choice` of an `mc:AlternateContent` (the Excel 2016 `cx:chart` types, read as unsupported);
 * charts inside group shapes are not counted (D284).
 * zh-CN: 工作表的图表 (路线图 P8.1, P8.2, D248, D258): 其绘图中按绘制顺序排列的图表框 (index 1 为第一个), 读成 [ChartModel], 以及增加, 删除与
 * 更新. 图表框是含图表的 `graphicFrame`, 直接位于锚点中, 或位于 `mc:AlternateContent` 的 `mc:Choice` 中 (Excel 2016 的 `cx:chart` 类型,
 * 读作不受支持); 组合形状中的图表不计 (D284).
 */
internal object Charts {

    const val CHART_NS = "http://schemas.openxmlformats.org/drawingml/2006/chart"

    const val CHARTEX_NS = "http://schemas.microsoft.com/office/drawing/2014/chartex"

    private val ANCHORS = setOf("twoCellAnchor", "oneCellAnchor", "absoluteAnchor")

    /** The default size of a chart in pixels (D285). zh-CN: 图表的默认像素大小 (D285). */
    const val DEFAULT_WIDTH = 480.0

    const val DEFAULT_HEIGHT = 288.0

    /**
     * A chart frame: [slot] is the position of its top-level element (the anchor or the `mc:AlternateContent` around it)
     * among the children of the drawing.
     * zh-CN: 图表框: [slot] 是其顶层元素 (锚点, 或包着锚点的 `mc:AlternateContent`) 在绘图子元素中的位置.
     */
    class Frame(val slot: Int, val anchor: XNode, val relId: String?, val name: String?, val chartex: Boolean, val wrapped: Boolean)

    /** The chart frames of [sheet] in drawing order. zh-CN: [sheet] 的图表框, 按绘制顺序. */
    fun frames(sheet: XSSFSheet): List<Frame> {
        val drawing = sheet.drawingPatriarch ?: return emptyList()
        return frames(XNode.of(drawing.ctDrawing))
    }

    private fun frames(root: XNode): List<Frame> {
        val out = ArrayList<Frame>()
        root.children.forEachIndexed { slot, top ->
            val wrapped = top.name == "AlternateContent"
            val anchor = if (wrapped) top.child("Choice")?.children?.firstOrNull { it.name in ANCHORS } else top.takeIf { it.name in ANCHORS }
            anchor ?: return@forEachIndexed
            val frame = anchor.child("graphicFrame")
                ?: anchor.child("AlternateContent")?.child("Choice")?.child("graphicFrame")
                ?: return@forEachIndexed
            val target = frame.child("graphic")?.child("graphicData")?.children?.firstOrNull { it.name == "chart" } ?: return@forEachIndexed
            if (target.ns != CHART_NS && target.ns != CHARTEX_NS) return@forEachIndexed
            val name = frame.child("nvGraphicFramePr")?.child("cNvPr")?.attr("name")
            out += Frame(slot, anchor, target.attr("r:id"), name, target.ns == CHARTEX_NS, wrapped)
        }
        return out
    }

    /**
     * The models of the charts of [sheet], with their index, name and anchor; empty caches (Writer charts, D251) are
     * read from the cells.
     * zh-CN: [sheet] 上图表的模型, 带序号, 名称与锚点; 空缓存 (Writer 图表, D251) 从单元格读取.
     */
    fun read(workbook: XSSFWorkbook, sheet: XSSFSheet, limits: SheetLimits): List<ChartModel> {
        val drawing = sheet.drawingPatriarch ?: return emptyList()
        val source = ChartSource(workbook, sheet, limits, cache = true)
        return frames(sheet).mapIndexed { i, frame -> model(drawing, sheet, frame, source, limits).copy(index = i + 1) }
    }

    private fun model(drawing: XSSFDrawing, sheet: Sheet, frame: Frame, source: ChartSource, limits: SheetLimits): ChartModel {
        val part = frame.relId?.let { runCatching { drawing.getRelationById(it) }.getOrNull() }
        val model = when {
            frame.chartex -> ChartReader.unsupported("Excel 2016 chart${part?.let { chartexLayout(it.packagePart) }?.let { " ($it)" } ?: ""}")
            part !is XSSFChart -> ChartReader.unsupported("missing chart part")
            else -> ChartReader.read(part.ctChartSpace, source.theme) { data, kind -> source.filled(data, kind) ?: data }.let { read ->
                read.copy(groups = read.groups.map { g -> g.copy(series = g.series.map { it.copy(name = source.filled(it.name)) }) })
            }
        }
        return model.copy(name = frame.name, anchor = geometry(sheet, frame.anchor, limits))
    }

    /** The `layoutId` of the first series of a `cx:chartSpace` part (waterfall, treemap and so on). zh-CN: `cx:chartSpace` 部件第一个系列的 `layoutId`. */
    private fun chartexLayout(part: PackagePart): String? = runCatching {
        part.inputStream.use { stream -> XNode.of(org.apache.xmlbeans.XmlObject.Factory.parse(stream)).find("series")?.attr("layoutId") }
    }.getOrNull()

    // ---- add ---------------------------------------------------------------------------------------------------------

    /**
     * `addChart`: builds [spec] on [sheet] and adds the chart last in drawing order (D258); answers its model with
     * index and name. The streaming writer passes [cache] false (its rows are flushed, D251) and the [usedColumns] it
     * has written, since its XSSF sheet holds no rows.
     * zh-CN: `addChart`: 在 [sheet] 上构建 [spec] 并把图表加到绘制顺序的最后 (D258); 返回带序号与名称的模型. 流式写入器传入 [cache] 为
     * false (其行已被冲刷, D251) 以及已写的列数 [usedColumns], 因为其 XSSF 工作表上没有行.
     */
    fun add(workbook: XSSFWorkbook, sheet: XSSFSheet, spec: ChartSpec, limits: SheetLimits, cache: Boolean = true, usedColumns: Int? = null): ChartModel {
        val source = ChartSource(workbook, sheet, limits, cache)
        val model = spec.build(null, source)
        val existing = frames(sheet)
        val drawing = sheet.createDrawingPatriarch()
        val anchor = spec.anchor?.let { anchor(drawing, sheet, it) }
            ?: defaultAnchor(drawing, sheet, source.rightmost.takeIf { it > 0 } ?: usedColumns ?: usedLastColumn(sheet), existing, limits)
        val chart = drawing.createChart(anchor)
        ChartWriter.write(chart, model, limits)
        val name = rename(drawing)
        return model.copy(index = existing.size + 1, name = name, anchor = anchorOf(sheet, anchor, limits))
    }

    /** The anchor of [spec] on [sheet]. zh-CN: [spec] 在 [sheet] 上的锚点. */
    private fun anchor(drawing: XSSFDrawing, sheet: Sheet, spec: ChartSpec.AnchorSpec): XSSFClientAnchor {
        val version = sheet.workbook.spreadsheetVersion
        return when (spec) {
            is ChartSpec.AnchorSpec.Cells -> {
                val r = spec.range
                drawing.createAnchor(0, 0, 0, 0, r.firstColumn - 1, r.firstRow - 1, minOf(r.lastColumn, version.lastColumnIndex), minOf(r.lastRow, version.lastRowIndex))
            }
            is ChartSpec.AnchorSpec.Pixels -> pixels(drawing, sheet, spec.from, spec.width, spec.height)
        }.apply { anchorType = ClientAnchor.AnchorType.MOVE_AND_RESIZE }
    }

    private fun pixels(drawing: XSSFDrawing, sheet: Sheet, from: CellRef, width: Double, height: Double): XSSFClientAnchor {
        val anchor = drawing.createAnchor(0, 0, 0, 0, from.column - 1, from.row - 1, from.column - 1, from.row - 1)
        Images.place(sheet, anchor, from, width, height)
        return anchor
    }

    /**
     * The default place of a new chart (D285): 480 x 288 pixels from row 2, two columns right of the rightmost column
     * the spec references on the sheet (else of the used range, else column B), moved below every chart it would cover.
     * zh-CN: 新图表的默认位置 (D285): 480 x 288 像素, 从第 2 行开始, 位于规格在本表引用的最右列 (没有时为已用范围的最后一列, 再没有时为 B 列)
     * 右侧两列处; 会盖住已有图表时移到其下方.
     */
    private fun defaultAnchor(drawing: XSSFDrawing, sheet: XSSFSheet, lastUsed: Int, existing: List<Frame>, limits: SheetLimits): XSSFClientAnchor {
        val column = if (lastUsed > 0) minOf(lastUsed + 2, limits.maxColumns) else 2
        val taken = existing.mapNotNull { geometry(sheet, it.anchor, limits)?.range }
        var row = 2
        var anchor: XSSFClientAnchor
        var guard = 0
        while (true) {
            anchor = pixels(drawing, sheet, CellRef(row, column), DEFAULT_WIDTH, DEFAULT_HEIGHT)
            val range = covered(anchor, limits)
            val hit = taken.filter { overlaps(it, range) }.maxOfOrNull { it.lastRow } ?: break
            if (hit + 2 > limits.maxRows || ++guard > taken.size) break
            row = hit + 2
        }
        anchor.anchorType = ClientAnchor.AnchorType.MOVE_AND_RESIZE
        return anchor
    }

    private fun usedLastColumn(sheet: Sheet): Int {
        var last = 0
        for (row in sheet) last = maxOf(last, row.lastCellNum.toInt())
        return last
    }

    private fun overlaps(a: CellRange, b: CellRange): Boolean =
        a.firstRow <= b.lastRow && b.firstRow <= a.lastRow && a.firstColumn <= b.lastColumn && b.firstColumn <= a.lastColumn

    /** Names the frame [XSSFDrawing.createChart] just added `Chart N` with a fresh id. zh-CN: 把刚由 createChart 加入的框命名为 `Chart N` 并给出新的 id. */
    private fun rename(drawing: XSSFDrawing): String {
        val ct = drawing.ctDrawing
        val props = ct.getTwoCellAnchorArray(ct.sizeOfTwoCellAnchorArray() - 1).graphicFrame.nvGraphicFramePr.cNvPr
        val all = ArrayList<XNode>()
        collect(XNode.of(ct), "cNvPr", all)
        val names = all.filter { it !== all.last() }.mapNotNull { it.attr("name") }.toSet()
        val maxId = all.mapNotNull { it.attr("id")?.toLongOrNull() }.maxOrNull() ?: 0L
        var n = frames(XNode.of(ct)).size
        while ("Chart $n" in names) n++
        props.name = "Chart $n"
        props.id = maxId + 1
        return props.name
    }

    private fun collect(node: XNode, name: String, out: MutableList<XNode>) {
        if (node.name == name) out += node
        node.children.forEach { collect(it, name, out) }
    }

    // ---- remove ------------------------------------------------------------------------------------------------------

    /**
     * `removeChart`: deletes the chart at 1-based [index] with its parts (styles, colors, user shapes and embedded data
     * no other part uses); the charts after it move up (D258).
     * zh-CN: `removeChart`: 删除 1 基 [index] 处的图表及其部件 (没有其他部件使用的样式, 配色, 用户形状与嵌入数据); 其后的图表前移 (D258).
     */
    fun remove(sheet: XSSFSheet, index: Int) {
        val frames = frames(sheet)
        val frame = frameAt(frames, index)
        val drawing = sheet.drawingPatriarch!!
        removeSlot(drawing, frame.slot)
        val shared = frames.any { it !== frame && it.relId == frame.relId }
        val part = frame.relId?.takeUnless { shared }?.let { runCatching { drawing.getRelationById(it) }.getOrNull() } ?: return
        val packagePart = part.packagePart
        PartRelations.remove(drawing, part)
        prune(packagePart.`package`, listOf(packagePart))
    }

    private fun frameAt(frames: List<Frame>, index: Int): Frame {
        if (index !in 1..frames.size) {
            throw XlsxFailure.invalid(if (frames.isEmpty()) "the sheet has no chart" else "${XlsxContract.KEY_INDEX} $index is outside 1..${frames.size}")
        }
        return frames[index - 1]
    }

    private fun removeSlot(drawing: XSSFDrawing, slot: Int) {
        val cursor = drawing.ctDrawing.newCursor()
        try {
            moveTo(cursor, slot)
            cursor.removeXml()
        } finally {
            cursor.close()
        }
    }

    /** Moves [cursor] from the drawing to its child element at [slot]. zh-CN: 把 [cursor] 从绘图移到其第 [slot] 个子元素. */
    private fun moveTo(cursor: XmlCursor, slot: Int) {
        check(cursor.toFirstChild()) { "the drawing has no element $slot" }
        repeat(slot) { check(cursor.toNextSibling()) { "the drawing has no element $slot" } }
    }

    /**
     * Removes [candidates] from [pkg] when no relationship of a remaining part targets them, then their children in
     * turn, so a removed chart takes its own parts with it.
     * zh-CN: [pkg] 中剩余部件的关系都不指向 [candidates] 时删除它们, 再依次处理其子部件, 因此删除的图表会带走自己的部件.
     */
    private fun prune(pkg: OPCPackage, candidates: List<PackagePart>) {
        var pending = candidates
        while (pending.isNotEmpty()) {
            val referenced = referenced(pkg)
            val next = ArrayList<PackagePart>()
            for (part in pending) {
                if (part.partName in referenced || !pkg.containPart(part.partName)) continue
                next += children(part)
                pkg.removePart(part)
            }
            pending = next
        }
    }

    private fun referenced(pkg: OPCPackage): Set<PackagePartName> {
        val out = HashSet<PackagePartName>()
        for (part in pkg.parts) {
            if (part.isRelationshipPart) continue
            children(part).forEach { out += it.partName }
        }
        return out
    }

    private fun children(part: PackagePart): List<PackagePart> = runCatching {
        part.relationships.filter { it.targetMode != TargetMode.EXTERNAL }.mapNotNull { runCatching { part.getRelatedPart(it) }.getOrNull() }
    }.getOrDefault(emptyList())

    // ---- update ------------------------------------------------------------------------------------------------------

    /**
     * `updateChart`: the keys of [spec] overlay the chart at [index] (D288); an unsupported chart is `UNSUPPORTED`.
     * zh-CN: `updateChart`: [spec] 给出的键覆盖 [index] 处的图表 (D288); 不受支持的图表报 `UNSUPPORTED`.
     */
    fun update(workbook: XSSFWorkbook, sheet: XSSFSheet, index: Int, spec: ChartSpec, limits: SheetLimits): ChartModel {
        val frames = frames(sheet)
        val frame = frameAt(frames, index)
        val drawing = sheet.drawingPatriarch!!
        val source = ChartSource(workbook, sheet, limits, cache = true)
        val base = model(drawing, sheet, frame, source, limits)
        if (!base.supported) {
            throw XlsxFailure.unsupported("chart $index${frame.name?.let { " \"$it\"" } ?: ""} cannot be updated: ${base.unsupported.joinToString(", ").ifEmpty { "unsupported" }}")
        }
        val chart = drawing.getRelationById(frame.relId!!) as XSSFChart
        val model = spec.build(base, source)
        var anchor = base.anchor
        spec.anchor?.let { given ->
            val target = typedAnchor(drawing, frame) ?: throw XlsxFailure.unsupported("the anchor of chart $index is a ${frame.anchor.name}; only a two-cell anchor can be moved")
            val next = anchor(drawing, sheet, given)
            target.from = next.from
            target.to = next.to
            anchor = anchorOf(sheet, next, limits)
        }
        chart.clear()
        ChartWriter.write(chart, model, limits)
        return model.copy(index = index, name = frame.name, anchor = anchor)
    }

    private fun typedAnchor(drawing: XSSFDrawing, frame: Frame): CTTwoCellAnchor? {
        if (frame.anchor.name != "twoCellAnchor") return null
        val cursor = drawing.ctDrawing.newCursor()
        try {
            moveTo(cursor, frame.slot)
            if (frame.wrapped) {
                if (!cursor.toChild(MC_NS, "Choice")) return null
                if (!cursor.toChild(XDR_NS, "twoCellAnchor")) return null
            }
            return cursor.`object` as? CTTwoCellAnchor
        } finally {
            cursor.close()
        }
    }

    private const val MC_NS = "http://schemas.openxmlformats.org/markup-compatibility/2006"

    private const val XDR_NS = "http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing"

    // ---- geometry ----------------------------------------------------------------------------------------------------

    private fun anchorOf(sheet: Sheet, anchor: XSSFClientAnchor, limits: SheetLimits): ChartAnchor {
        val x = x(sheet, anchor.col1.toInt(), anchor.dx1.toLong())
        val y = y(sheet, anchor.row1, anchor.dy1.toLong())
        val x2 = x(sheet, anchor.col2.toInt(), anchor.dx2.toLong())
        val y2 = y(sheet, anchor.row2, anchor.dy2.toLong())
        return ChartAnchor(covered(anchor, limits), x, y, x2 - x, y2 - y)
    }

    private fun covered(anchor: XSSFClientAnchor, limits: SheetLimits): CellRange =
        covered(anchor.col1.toInt(), anchor.row1, anchor.col2.toInt(), anchor.dx2.toLong(), anchor.row2, anchor.dy2.toLong(), limits)

    /** The 1-based cells a two-cell anchor covers. zh-CN: 双单元格锚点覆盖的单元格 (1 基). */
    private fun covered(col1: Int, row1: Int, col2: Int, dx2: Long, row2: Int, dy2: Long, limits: SheetLimits): CellRange {
        val lastColumn = if (dx2 <= 0 && col2 > col1) col2 else col2 + 1
        val lastRow = if (dy2 <= 0 && row2 > row1) row2 else row2 + 1
        return CellRange(
            (row1 + 1).coerceIn(1, limits.maxRows),
            (col1 + 1).coerceIn(1, limits.maxColumns),
            lastRow.coerceIn(1, limits.maxRows),
            lastColumn.coerceIn(1, limits.maxColumns),
        )
    }

    /**
     * The pixel rectangle and covered cells of an anchor element (two-cell, one-cell or absolute), null for a malformed
     * one.
     * zh-CN: 锚点元素 (双单元格, 单单元格或绝对) 的像素矩形与覆盖的单元格, 格式不对时为 null.
     */
    fun geometry(sheet: Sheet, anchor: XNode, limits: SheetLimits): ChartAnchor? {
        fun marker(node: XNode?): LongArray? {
            node ?: return null
            val col = node.child("col")?.text?.trim()?.toLongOrNull() ?: return null
            val colOff = node.child("colOff")?.text?.trim()?.toLongOrNull() ?: 0L
            val row = node.child("row")?.text?.trim()?.toLongOrNull() ?: return null
            val rowOff = node.child("rowOff")?.text?.trim()?.toLongOrNull() ?: 0L
            return longArrayOf(col.coerceIn(0, Int.MAX_VALUE.toLong()), colOff, row.coerceIn(0, Int.MAX_VALUE.toLong()), rowOff)
        }
        fun ext(node: XNode?): Pair<Double, Double>? {
            node ?: return null
            val cx = node.attr("cx")?.toLongOrNull() ?: return null
            val cy = node.attr("cy")?.toLongOrNull() ?: return null
            return cx.toDouble() / Units.EMU_PER_PIXEL to cy.toDouble() / Units.EMU_PER_PIXEL
        }
        return when (anchor.name) {
            "twoCellAnchor" -> {
                val from = marker(anchor.child("from")) ?: return null
                val to = marker(anchor.child("to")) ?: return null
                val x = x(sheet, from[0].toInt(), from[1])
                val y = y(sheet, from[2].toInt(), from[3])
                val range = covered(from[0].toInt(), from[2].toInt(), to[0].toInt(), to[1], to[2].toInt(), to[3], limits)
                ChartAnchor(range, x, y, x(sheet, to[0].toInt(), to[1]) - x, y(sheet, to[2].toInt(), to[3]) - y)
            }
            "oneCellAnchor" -> {
                val from = marker(anchor.child("from")) ?: return null
                val (w, h) = ext(anchor.child("ext")) ?: return null
                rectangle(sheet, x(sheet, from[0].toInt(), from[1]), y(sheet, from[2].toInt(), from[3]), w, h, limits)
            }
            "absoluteAnchor" -> {
                val pos = anchor.child("pos") ?: return null
                val px = (pos.attr("x")?.toLongOrNull() ?: return null).toDouble() / Units.EMU_PER_PIXEL
                val py = (pos.attr("y")?.toLongOrNull() ?: return null).toDouble() / Units.EMU_PER_PIXEL
                val (w, h) = ext(anchor.child("ext")) ?: return null
                rectangle(sheet, px, py, w, h, limits)
            }
            else -> null
        }
    }

    private fun rectangle(sheet: Sheet, x: Double, y: Double, w: Double, h: Double, limits: SheetLimits): ChartAnchor {
        val (c1, _) = walk(x, limits.maxColumns) { Images.columnPixels(sheet, it) }
        val (r1, _) = walk(y, limits.maxRows) { Images.rowPixels(sheet, it) }
        val (c2, dx) = walk(x + w, limits.maxColumns) { Images.columnPixels(sheet, it) }
        val (r2, dy) = walk(y + h, limits.maxRows) { Images.rowPixels(sheet, it) }
        return ChartAnchor(covered(c1, r1, c2, if (dx > 0) 1 else 0, r2, if (dy > 0) 1 else 0, limits), x, y, w, h)
    }

    /** The 0-based cell at [pixels] from the origin and the pixels left inside it. zh-CN: 距原点 [pixels] 处的 0 基单元格与其中剩余的像素. */
    private inline fun walk(pixels: Double, count: Int, size: (Int) -> Double): Pair<Int, Double> {
        var index = 0
        var left = pixels
        while (index < count - 1 && left >= size(index)) {
            left -= size(index)
            index++
        }
        return index to left
    }

    private fun x(sheet: Sheet, column: Int, offset: Long): Double {
        var px = 0.0
        for (c in 0 until column) px += Images.columnPixels(sheet, c)
        return px + offset.toDouble() / Units.EMU_PER_PIXEL
    }

    private fun y(sheet: Sheet, row: Int, offset: Long): Double {
        var px = 0.0
        for (r in 0 until row) px += Images.rowPixels(sheet, r)
        return px + offset.toDouble() / Units.EMU_PER_PIXEL
    }

}
