package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write

import org.apache.poi.xssf.usermodel.XSSFCell
import org.apache.poi.xssf.usermodel.XSSFRichTextString
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STCellType

/**
 * Text cells kept as inline strings (`t="inlineStr"`, as the plugin's own `createWriter` and some other programs write
 * them) become shared strings when a workbook is opened for writing (roadmap Q229 (a), decision D412). POI writes a new
 * text of such a cell into its `v` element and leaves the `is` element in place, which it and Excel read first, so a
 * `set`, a `fill` or an edit of the viewer saved the old text. Excel itself turns inline strings into shared strings
 * when it saves. Rich text runs and phonetic runs move with the text; formula cells are left alone (their `t` is that
 * of the cached result). The values read before and after are the same, so the workbook does not count as edited.
 * zh-CN: 以内联字符串保存的文字单元格 (`t="inlineStr"`, 插件自己的 `createWriter` 与部分其他程序这样写) 在工作簿为写入而打开时转成共享字符串
 * (路线图 Q229 (a), 决策 D412). POI 给这种单元格写新文字时只写入 `v` 元素并保留 `is` 元素, 而 POI 与 Excel 都先读 `is`, 因此 `set`, `fill`
 * 与查看器中的编辑保存的仍是旧文字. Excel 保存时同样把内联字符串转成共享字符串. 富文本段与注音随文字一起转移; 公式单元格不动 (其 `t` 表示缓存结果
 * 的类型). 转换前后读到的值相同, 因此工作簿不计为已编辑.
 */
internal object InlineStrings {

    /** Turns the inline strings of [workbook] into shared strings; answers how many cells changed. zh-CN: 把 [workbook] 的内联字符串转成共享字符串; 返回改动的单元格数. */
    fun share(workbook: XSSFWorkbook): Int {
        val table = workbook.sharedStringSource ?: return 0
        var count = 0
        for (index in 0 until workbook.numberOfSheets) {
            for (row in workbook.getSheetAt(index)) {
                for (cell in row) {
                    val ct = (cell as XSSFCell).ctCell
                    if (ct.t != STCellType.INLINE_STR || ct.isSetF) continue
                    val text = when {
                        ct.isSetIs -> XSSFRichTextString(ct.`is`)
                        ct.isSetV -> XSSFRichTextString(ct.v)
                        else -> XSSFRichTextString("")
                    }
                    // The table copies the runs before the inline element goes. zh-CN: 字符串表在内联元素删除之前复制各段.
                    val shared = table.addSharedStringItem(text)
                    if (ct.isSetIs) ct.unsetIs()
                    ct.t = STCellType.S
                    ct.v = shared.toString()
                    count++
                }
            }
        }
        return count
    }

}
