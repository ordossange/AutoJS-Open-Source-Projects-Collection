package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRef
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.common.usermodel.HyperlinkType
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.Sheet
import java.net.URI
import java.net.URISyntaxException

/**
 * `setHyperlink(ref, url, { label })` (roadmap D13, D36). The link type follows [url]: `mailto:` an e-mail link, another
 * scheme a URL, `#Sheet!A1` or `Sheet!A1` a place in the workbook, anything else a file path. With `label` the cell
 * shows the label (an empty label empties the cell); without one an empty cell shows the url and a cell with content
 * keeps it. The cell gets the blue underlined font of Excel's hyperlink style over its own style.
 * zh-CN: `setHyperlink(ref, url, { label })` (路线图 D13, D36). 链接类型由 [url] 决定: `mailto:` 为邮件链接, 其他协议为 URL,
 * `#Sheet!A1` 或 `Sheet!A1` 为工作簿内位置, 其余为文件路径. 带 `label` 时单元格显示该文本 (空文本清空单元格); 不带时空单元格显示 url,
 * 有内容的单元格保持原内容. 单元格在自身样式上叠加 Excel 超链接样式的蓝色下划线字体.
 */
object Links {

    /** The font of Excel's built-in Hyperlink style. zh-CN: Excel 内置超链接样式的字体. */
    val LINK_STYLE: StyleSpec = StyleSpec.parse(mapOf("font" to mapOf("color" to "#0563C1", "underline" to "single")), "hyperlink")

    private val PLACE = Regex("""^#?('[^']+'|[^!'#/\\]+)![A-Za-z$]{1,4}\$?\d+(:[A-Za-z$]{1,4}\$?\d+)?$""")

    private val SCHEME = Regex("""^[A-Za-z][A-Za-z0-9+.-]*:.+""")

    fun set(sheet: Sheet, ref: CellRef, url: String, label: String?, styles: StyleCache) {
        val (type, address) = target(url)
        val row = sheet.getRow(ref.row - 1) ?: sheet.createRow(ref.row - 1)
        val cell = row.getCell(ref.column - 1) ?: row.createCell(ref.column - 1)
        cell.removeHyperlink()
        val link = sheet.workbook.creationHelper.createHyperlink(type)
        link.address = address
        cell.hyperlink = link
        when {
            label == null -> if (cell.cellType == CellType.BLANK) cell.setCellValue(url)
            label.isEmpty() -> cell.setBlank()
            else -> cell.setCellValue(label)
        }
        val style = styles.overlay(cell.cellStyle, LINK_STYLE)
        if (style !== cell.cellStyle) cell.cellStyle = style
    }

    /** A hyperlink taken off its cell (0-based [row] and [column]). zh-CN: 从单元格上取下的超链接 (0 基 [row] 与 [column]). */
    class Link(val row: Int, val column: Int, val type: HyperlinkType, val address: String?, val label: String?)

    /**
     * Removes the hyperlinks whose first cell [take] accepts (0-based row and column) and answers them.
     * zh-CN: 删除首个单元格被 [take] 接受的超链接 (0 基行列) 并返回它们.
     */
    fun take(sheet: Sheet, take: (row: Int, column: Int) -> Boolean): List<Link> {
        val links = sheet.hyperlinkList.filter { take(it.firstRow, it.firstColumn) }.map { Link(it.firstRow, it.firstColumn, it.type, it.address, it.label) }
        links.forEach { remove(sheet, it.row, it.column) }
        return links
    }

    /** Puts [link] on the cell at 0-based [row] and [column]. zh-CN: 把 [link] 放到 0 基 [row] 与 [column] 处. */
    fun put(sheet: Sheet, link: Link, row: Int = link.row, column: Int = link.column) {
        val poiRow = sheet.getRow(row) ?: sheet.createRow(row)
        val cell = poiRow.getCell(column) ?: poiRow.createCell(column)
        val created = sheet.workbook.creationHelper.createHyperlink(link.type)
        link.address?.let { created.address = it }
        link.label?.let { created.label = it }
        cell.hyperlink = created
    }

    /** Removes the hyperlink at 0-based [row] and [column]. zh-CN: 删除 0 基 [row] 与 [column] 处的超链接. */
    fun remove(sheet: Sheet, row: Int, column: Int) {
        val rowMissing = sheet.getRow(row) == null
        val poiRow = sheet.getRow(row) ?: sheet.createRow(row)
        val cellMissing = poiRow.getCell(column) == null
        val cell = poiRow.getCell(column) ?: poiRow.createCell(column)
        cell.removeHyperlink()
        if (cellMissing) poiRow.removeCell(cell)
        if (rowMissing) sheet.removeRow(poiRow)
    }

    /** The link type and address of [url]. zh-CN: [url] 的链接类型与地址. */
    fun target(url: String): Pair<HyperlinkType, String> {
        if (url.isBlank()) throw XlsxFailure.invalid("a hyperlink needs a url")
        if (PLACE.matches(url)) return HyperlinkType.DOCUMENT to url.removePrefix("#")
        val scheme = SCHEME.matches(url) && !WINDOWS_DRIVE.matches(url)
        if (!scheme) return HyperlinkType.FILE to url
        try {
            URI(url)
        } catch (e: URISyntaxException) {
            throw XlsxFailure.invalid("'$url' is not a valid URI: ${e.reason}")
        }
        return (if (url.startsWith("mailto:", ignoreCase = true)) HyperlinkType.EMAIL else HyperlinkType.URL) to url
    }

    private val WINDOWS_DRIVE = Regex("""^[A-Za-z]:[\\/].*""")

}
