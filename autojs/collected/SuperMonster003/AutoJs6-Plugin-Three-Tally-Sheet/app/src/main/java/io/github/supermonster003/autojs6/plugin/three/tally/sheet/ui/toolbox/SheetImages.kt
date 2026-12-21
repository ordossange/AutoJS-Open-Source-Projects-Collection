package io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.RowProgress
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.render.RenderLayout
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.render.RenderOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.render.RenderPlan
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.render.RenderSource
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.render.SheetRenderer
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import java.io.File
import java.io.OutputStream

/**
 * Draws one sheet to images for the screens of roadmap P12 (the file manager tool `to-image`, the toolbox wizard "Convert
 * to image" and the viewer's "Export as image") on the renderer of P10: the layout and plan of [SheetRenderer], then one
 * page at a time into its own output, with the progress counted across the pages. When the plan passes the limits of D252
 * and [scaleDown] is on, the sheet is drawn at the largest scale that fits, with a [scaledDownWarning] (D377).
 * zh-CN: 为路线图 P12 的界面 (文件管理器工具 `to-image`, 工具箱向导 "转为图片", 查看器 "导出为图片") 在 P10 的渲染器上把一个 sheet 绘制为
 * 图片: 先由 [SheetRenderer] 排版与规划, 再逐页画进各自的输出, 进度跨页累计. 规划超出 D252 的上限且 [scaleDown] 开启时, 以可容纳的最大比例
 * 绘制, 并给出 [scaledDownWarning] (D377).
 */
internal object SheetImages {

    /** Pixels per dp of a drawing unless chosen otherwise, the 2x density of the viewer (D378). zh-CN: 未另选时每 dp 的像素数, 即查看器的 2 倍密度 (D378). */
    const val DEFAULT_SCALE = 2.0

    /** The code that starts [scaledDownWarning], in the style of the engine warnings. zh-CN: [scaledDownWarning] 开头的代码, 与引擎警告同一风格. */
    const val SCALED_DOWN = "SCALED_DOWN"

    fun scaledDownWarning(asked: Double, used: Double): String =
        "$SCALED_DOWN: drawn at scale $used instead of $asked to stay within the image limits"

    /**
     * The pages of one drawing: their [names] (the output name of the request for a single page, `<name>-1` and on for
     * more), the [scale] they are drawn at and the [warnings] gathered so far (written pages add theirs).
     * zh-CN: 一次绘制的各页: [names] (单页时为请求的输出名, 多页时为 `<名称>-1` 起), 绘制所用的 [scale], 以及目前收集的 [warnings] (每写一页会加入
     * 该页的警告).
     */
    class Pages internal constructor(
        val names: List<String>,
        val scale: Double,
        val warnings: MutableSet<String>,
        private val writer: (Int, OutputStream) -> Unit,
    ) {

        val count: Int get() = names.size

        /** Draws page [index] (0-based) into [out], which stays open. zh-CN: 把第 [index] 页 (0 基) 画进 [out], [out] 保持打开. */
        fun write(index: Int, out: OutputStream) = writer(index, out)

    }

    /**
     * Draws [source] (a local copy the caller owns, named [displayName]) as [values] say (the contract keys of
     * `renderImage`: `sheetIndex`, `range`, `scale`, `headings`, `imageFormat`, `pages`, `outputName`, `password`,
     * `encoding`) and hands the pages to [block] while the source is open.
     * zh-CN: 按 [values] (`renderImage` 的契约键: `sheetIndex`, `range`, `scale`, `headings`, `imageFormat`, `pages`, `outputName`, `password`,
     * `encoding`) 绘制 [source] (调用方持有的本地副本, 名为 [displayName]), 并在源打开期间把各页交给 [block].
     */
    fun <R> draw(source: File, displayName: String, values: Map<String, Any?>, op: Op, progress: RowProgress, scaleDown: Boolean = true, block: (Pages) -> R): R {
        val options = XlsxOptions(MapValues(values))
        return RenderSource.file(source, options, displayName, op).use { renderSource -> draw(renderSource, values, op, progress, scaleDown, block) }
    }

    /** As [draw] on a file, for a source the caller opened (the viewer's workbook). zh-CN: 同文件版的 [draw], 用于调用方已打开的源 (查看器的工作簿). */
    fun <R> draw(renderSource: RenderSource, values: Map<String, Any?>, op: Op, progress: RowProgress, scaleDown: Boolean = true, block: (Pages) -> R): R {
        val options = XlsxOptions(MapValues(values))
        val renderer = SheetRenderer(op)
        var render = RenderOptions.of(options, MapValues(values))
        val layout: RenderLayout = renderer.layout(renderSource, options, render)
        val warnings = LinkedHashSet<String>()
        val asked = (values[XlsxContract.KEY_SCALE] as? Number)?.toDouble() ?: DEFAULT_SCALE
        val plan = try {
            renderer.plan(layout, render)
        } catch (e: XlsxFailure) {
            val best = e.maxScale?.takeIf { scaleDown && e.code == XlsxErrorCodes.LIMIT_EXCEEDED && it < asked } ?: throw e
            val smaller = LinkedHashMap(values).apply { put(XlsxContract.KEY_SCALE, best) }
            render = RenderOptions.of(XlsxOptions(MapValues(smaller)), MapValues(smaller))
            warnings += scaledDownWarning(asked, best)
            renderer.plan(layout, render)
        }
        op.checkCancelled()
        progress.total(plan.pages.sumOf { (it.last - it.first + 1).toLong() }.takeIf { it > 0 } ?: -1L)
        var base = 0L
        val drawn = render
        val writer: (Int, OutputStream) -> Unit = { index, out ->
            val page = plan.pages[index]
            val offset = base
            val pageProgress = RowProgress { done -> progress.rows(offset + done) }
            val onePage = RenderPlan(plan.scale, plan.width, plan.x0, plan.y0, plan.caption, plan.header, plan.rowHeader, listOf(page))
            warnings += warningsOf(renderer.render(layout, drawn, onePage, listOf(out), pageProgress))
            base += page.last - page.first + 1
            progress.rows(base)
        }
        val single = values[XlsxContract.KEY_OUTPUT_NAME]?.toString()
        val names = if (plan.pages.size == 1 && single != null) listOf(single) else plan.pages.map { it.name }
        return block(Pages(names, plan.scale, warnings, writer))
    }

    private fun warningsOf(result: Map<*, *>): List<String> = (result["warnings"] as? List<*>).orEmpty().mapNotNull { it?.toString() }

}
