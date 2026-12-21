package io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.warnings

import android.content.res.Resources
import android.view.View
import androidx.annotation.StringRes
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.SheetImages
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.OdsOverwrite
import org.autojs.plugin.xlsx.api.XlsxWarningCodes
import java.math.BigDecimal

/**
 * The warnings of a save or a tool run in the user's language (roadmap appendix D Q188 (a), Q242 (a), D421, D439): the
 * editor's "Saved with notes" dialog, the notes of the toolbox result page, of the viewer's "Export as image" and of the
 * plugin's file manager tool page. The engine writes its warnings as English sentences, which scripts get unchanged in
 * `warnings`; this object recognizes the sentences [Saver.save], the tools (convert, merge, split, dedupe, csv recode),
 * the template fill, the renderer and [SheetImages] can produce and the items of their lists, and shows any other
 * warning, or any item it does not know, as the engine wrote it. `SaveWarningsTest` and `ToolWarningsTest` read the
 * engine sources, so a new sentence or item without a translation here fails them.
 * zh-CN: 把保存或工具执行的警告显示为用户的语言 (路线图附录 D Q188 (a), Q242 (a), D421, D439): 编辑器的 "已保存, 请注意" 对话框, 工具箱结果页,
 * 查看器 "导出为图片" 与插件内文件管理器工具页的注意事项. 引擎以英文句子写出警告, 脚本在 `warnings` 中原样得到它们; 本对象识别 [Saver.save],
 * 各工具 (转换, 合并, 拆分, 去重, csv 转码), 模板填充, 渲染器与 [SheetImages] 可能产生的句子及其列表中的项目, 其他警告或不认识的项目按引擎写出的原文
 * 显示. `SaveWarningsTest` 与 `ToolWarningsTest` 读取引擎源码, 因此新增的句子或项目在这里没有译文时测试失败.
 */
internal object SaveWarnings {

    /**
     * A text to show: the string [id] formatted with [args] (an argument that is a [Text] is formatted first; one that
     * is a [Value] comes from the file and is isolated in a right-to-left language), or [plain] as the engine wrote it.
     * zh-CN: 要显示的文本: 以 [args] 格式化的字符串 [id] (类型为 [Text] 的参数先格式化; 类型为 [Value] 的参数来自文件, 在从右到左的语言中做双向隔离),
     * 或按引擎原文显示的 [plain].
     */
    class Text private constructor(@StringRes val id: Int?, val args: List<Any>, val plain: String?) {

        fun format(resources: Resources): String {
            val id = id ?: return plain!!
            val rtl = resources.configuration.layoutDirection == View.LAYOUT_DIRECTION_RTL
            val values = args.map { arg ->
                when (arg) {
                    is Text -> arg.format(resources)
                    is Value -> if (rtl) FSI + arg.text + PDI else arg.text
                    else -> arg
                }
            }
            return resources.getString(id, *values.toTypedArray())
        }

        override fun equals(other: Any?): Boolean = other is Text && other.id == id && other.args == args && other.plain == plain

        override fun hashCode(): Int = 31 * (31 * (id ?: 0) + args.hashCode()) + plain.hashCode()

        override fun toString(): String = plain ?: "Text($id, $args)"

        companion object {
            fun of(@StringRes id: Int, vararg args: Any): Text = Text(id, args.toList(), null)

            fun plain(text: String): Text = Text(null, emptyList(), text)
        }
    }

    /**
     * Text from the file or the request (a cell, sheet, file, name, function, path or encoding), kept as it is.
     * zh-CN: 来自文件或请求的文本 (单元格, 工作表, 文件, 名称, 函数, 路径或编码), 保持原样.
     */
    data class Value(val text: String)

    /** One warning as it is shown: a [line] and the [items] listed under it. zh-CN: 显示的一条警告: 一行 [line] 及其下列出的 [items]. */
    data class Note(val line: Text, val items: List<Text> = emptyList())

    /** A [Note] formatted for the screen. zh-CN: 为界面格式化后的 [Note]. */
    data class Shown(val line: String, val items: List<String>)

    /** [warning] in the language of [resources]. zh-CN: 以 [resources] 的语言表示的 [warning]. */
    fun show(resources: Resources, warning: String): Shown = note(warning).let { note ->
        Shown(note.line.format(resources), note.items.map { it.format(resources) })
    }

    /** The note of [warning]; an unknown warning is one plain line. zh-CN: [warning] 的说明; 不认识的警告是一行原文. */
    fun note(warning: String): Note = parse(warning) ?: Note(Text.plain(warning))

    /** The note of a warning this object knows, or null. zh-CN: 本对象认识的警告的说明, 否则为 null. */
    fun parse(warning: String): Note? {
        val text = warning.trim()
        XlsxWarningCodes.decode(text)?.let { (code, detail) -> return coded(code, detail) }
        if (text == Saver.ODS_STALE) return Note(Text.of(R.string.viewer_edit_warning_ods_stale))
        return SENTENCES.firstNotNullOfOrNull { (pattern, build) -> pattern.matchEntire(text)?.let { build(it.groupValues) } }
    }

    /**
     * The text of one item of a "not kept in" list, or null for an item this object does not know. Items that name
     * defined names come back one per name; [parse] lists the names of one kind on one line.
     * zh-CN: "未保留" 列表中一个项目的文本, 本对象不认识的项目为 null. 带有定义名称的项目每个名称一项; [parse] 把同一种类的名称列在同一行.
     */
    fun item(item: String): Text? {
        ITEMS[item]?.let { return Text.of(it) }
        CONDITIONAL_FORMATS_FORMAT.matchEntire(item)?.let { return Text.of(R.string.viewer_edit_warning_item_conditional_formats_format, it.groupValues[1]) }
        return named(item)?.let { (id, name) -> Text.of(id, Value(name)) }
    }

    private fun named(item: String): Pair<Int, String>? = NAMED.firstNotNullOfOrNull { (pattern, id) -> pattern.matchEntire(item)?.let { id to it.groupValues[1] } }

    /**
     * The items of a "not kept in" list, in their order; names of the same kind join on the line of the first one.
     * zh-CN: "未保留" 列表中的项目, 保持原有顺序; 同一种类的名称并入第一次出现的那一行.
     */
    private fun items(list: String): List<Text> {
        val entries = ArrayList<Any>()
        val names = LinkedHashMap<Int, MutableList<String>>()
        for (part in list.split(ITEM_SEPARATOR)) {
            val text = part.trim()
            if (text.isEmpty()) continue
            val named = named(text)
            if (named == null) {
                entries += item(text) ?: Text.plain(text)
                continue
            }
            val (id, name) = named
            val group = names[id]
            if (group == null) {
                names[id] = mutableListOf(name)
                entries += id
            } else {
                group += name
            }
        }
        return entries.map { entry -> if (entry is Int) Text.of(entry, Value(names.getValue(entry).joinToString(ITEM_SEPARATOR))) else entry as Text }
    }

    private fun coded(code: String, detail: String): Note? = when (code) {
        XlsxWarningCodes.ODS_LOSSY -> {
            val losses = OdsOverwrite.losses(listOf(XlsxWarningCodes.encode(code, detail)))
            if (losses.isEmpty()) {
                null
            } else {
                Note(
                    Text.of(R.string.viewer_edit_warning_ods_lossy),
                    losses.map { loss -> Text.of(R.string.viewer_edit_ods_loss_item, OdsOverwrite.label(loss.kind)?.let { Text.of(it) } ?: Value(loss.kind), loss.count) },
                )
            }
        }
        XlsxWarningCodes.ODS_FORMULA_KEPT_VALUE -> ODS_FORMULAS.matchEntire(detail)?.groupValues?.let { g ->
            count(g[1])?.let { Note(Text.of(R.string.viewer_edit_warning_ods_formulas, it, Value(g[2]))) }
        }
        XlsxWarningCodes.RENDER_PLACEHOLDER -> PLACEHOLDER.matchEntire(detail)?.groupValues?.let { g ->
            val reason = PLACEHOLDER_REASONS.firstNotNullOfOrNull { (pattern, build) -> pattern.matchEntire(g[5])?.let { build(it.groupValues) } }
            val what = floatLabel(g[1], g[2], g[3])
            if (reason == null || what == null) null else Note(Text.of(R.string.tool_warning_placeholder, what, Value(g[4]), reason))
        }
        XlsxWarningCodes.CHART_UNSUPPORTED_TYPE -> CHART_UNSUPPORTED.matchEntire(detail)?.groupValues?.let { g ->
            floatLabel(CHART, g[1], g[2])?.let { Note(Text.of(R.string.tool_warning_chart_unsupported, it, Value(g[3]), Value(g[4]))) }
        }
        XlsxWarningCodes.TEMPLATE_MISSING_VALUE -> TEMPLATE_MISSING.matchEntire(detail)?.groupValues?.let { g ->
            Note(Text.of(R.string.tool_warning_template_missing, Value(g[1]), place(g[2])))
        }
        XlsxWarningCodes.TEMPLATE_IMAGE_FAILED -> templateImage(detail)
        else -> null
    }

    /** `TEMPLATE_IMAGE_FAILED`: a picture that could not be placed, or a `cover` drawn as `contain` in xls. zh-CN: 无法放置的图片, 或在 xls 中按 `contain` 绘制的 `cover`. */
    private fun templateImage(detail: String): Note? {
        TEMPLATE_COVER.matchEntire(detail)?.groupValues?.let { g -> return Note(Text.of(R.string.tool_warning_template_cover, Value(g[1]), place(g[2]))) }
        val g = TEMPLATE_IMAGE.matchEntire(detail)?.groupValues ?: return null
        val reason = IMAGE_REASONS.firstNotNullOfOrNull { (pattern, build) -> pattern.matchEntire(g[2])?.let { build(it.groupValues) } } ?: Value(g[2])
        return Note(Text.of(R.string.tool_warning_template_image, Value(g[1]), reason, place(g[3])))
    }

    /**
     * Where a template warning happened: a cell like `'Sheet 1'!B2`, or the name of a sheet.
     * zh-CN: 模板警告发生的位置: 形如 `'Sheet 1'!B2` 的单元格, 或工作表的名称.
     */
    private fun place(text: String): Any = SHEET_NAME_PLACE.matchEntire(text)?.let { Text.of(R.string.tool_warning_template_sheet_name, Value(it.groupValues[1])) } ?: Value(text)

    /** "Picture 2", "Chart 1 (\"Sales\")" and the like, or null for an unknown kind. zh-CN: "图片 2", "图表 1 (\"Sales\")" 等, 不认识的种类为 null. */
    private fun floatLabel(kind: String, index: String, name: String): Text? {
        val n = count(index) ?: return null
        return when (kind) {
            PICTURE -> if (name.isEmpty()) Text.of(R.string.tool_warning_object_picture, n) else Text.of(R.string.tool_warning_object_picture_named, n, Value(name))
            CHART -> if (name.isEmpty()) Text.of(R.string.tool_warning_object_chart, n) else Text.of(R.string.tool_warning_object_chart_named, n, Value(name))
            else -> null
        }
    }

    /**
     * The renamed sheets of a merge (`"a" -> "b", "c" -> "d"` and an optional ` and 3 more`), one item each.
     * zh-CN: 合并时改名的 sheet (`"a" -> "b", "c" -> "d"`, 可能带 ` and 3 more`), 每个一项.
     */
    private fun renamed(shown: String, more: String): List<Text> {
        val items = shown.removePrefix("\"").removeSuffix("\"").split(RENAMED_SEPARATOR).map { pair ->
            val parts = pair.split(RENAMED_ARROW)
            if (parts.size == 2) Text.of(R.string.tool_warning_renamed_item, Value(parts[0]), Value(parts[1])) else Text.plain("\"$pair\"")
        }
        val rest = count(more)?.let { listOf(Text.of(R.string.tool_warning_renamed_more, it)) }.orEmpty()
        return items + rest
    }

    /**
     * A scale the engine wrote as the screens label scales (`2.0` is `2x`, `1.5` is `1.5x`, as `scaleLabel` does).
     * zh-CN: 引擎写出的比例, 按界面标注比例的方式显示 (`2.0` 为 `2x`, `1.5` 为 `1.5x`, 与 `scaleLabel` 一致).
     */
    private fun scale(text: String): String = runCatching { BigDecimal(text).stripTrailingZeros().toPlainString() }.getOrDefault(text) + "x"

    private fun count(text: String): Long? = text.toLongOrNull()

    /** First strong isolate, U+2068. zh-CN: 首强隔离符 U+2068. */
    private val FSI = Char(0x2068)

    /** Pop directional isolate, U+2069. zh-CN: 隔离结束符 U+2069. */
    private val PDI = Char(0x2069)

    /** How the engine joins the items of a list. zh-CN: 引擎连接列表项目所用的分隔符. */
    const val ITEM_SEPARATOR = ", "

    private const val PICTURE = "picture"

    private const val CHART = "chart"

    private const val RENAMED_SEPARATOR = "\", \""

    private const val RENAMED_ARROW = "\" -> \""

    private const val FIRST = """\((?:the first )?at (.+)\)"""

    private const val CLEARED = """(?:its cached value was|their cached values were) cleared and Excel recalculates (?:it|them) on open"""

    private const val BY_VALUE = """copied by value: formulas keep their results, number formats stay, other styles, merges and sheet settings were not kept"""

    private val ODS_FORMULAS = Regex("""^(\d+) formulas could not be converted and keep their cached values, the first at (.+)$""")

    private val CONDITIONAL_FORMATS_FORMAT = Regex("""^conditional formats (xls|xlsx) cannot hold$""")

    /** `RENDER_PLACEHOLDER` (`OffscreenFloats`): the kind, index, name, sheet and reason. zh-CN: 种类, 序号, 名称, 工作表与原因. */
    private val PLACEHOLDER = Regex("""^(picture|chart) (\d+)(?: "(.*)")? on sheet "(.*)": (.+)$""")

    /** `CHART_UNSUPPORTED_TYPE` (`ChartModel.warning`): the index, name, sheet and what is not understood. zh-CN: 序号, 名称, 工作表与无法识别的内容. */
    private val CHART_UNSUPPORTED = Regex("""^chart (\d+)(?: "(.*)")? on sheet "(.*)": (.+)$""")

    /** `TEMPLATE_MISSING_VALUE` (`FillReport.missing`): the path and where it is first used. zh-CN: 路径及其第一次使用的位置. */
    private val TEMPLATE_MISSING = Regex("""^(.*) \(first at (.*)\)$""")

    /** `TEMPLATE_IMAGE_FAILED` (`FillReport.imageFailed`): the reference, the reason and where. zh-CN: 引用, 原因与位置. */
    private val TEMPLATE_IMAGE = Regex("""^(.*?): (.*) \(first at (.*)\)$""")

    /** `TEMPLATE_IMAGE_FAILED` for `cover` in xls (`FillImages.place`). zh-CN: xls 中的 `cover` (`FillImages.place`). */
    private val TEMPLATE_COVER = Regex("""^(.*): xls cannot crop a picture, so 'cover' is drawn as 'contain' \((.*)\)$""")

    /** `FillReport.place` for a tag in the name of a sheet. zh-CN: `FillReport.place` 中位于工作表名称的标记. */
    private val SHEET_NAME_PLACE = Regex("""^the name of the sheet (.*)$""")

    /** Why a placeholder was drawn (`OffscreenFloats`). zh-CN: 画出占位框的原因 (`OffscreenFloats`). */
    private val PLACEHOLDER_REASONS: List<Pair<Regex, (List<String>) -> Text>> = listOf(
        Regex("""^unknown pictures are not drawn$""") to { _ -> Text.of(R.string.tool_warning_placeholder_format_unknown) },
        Regex("""^(\S+) pictures are not drawn$""") to { g -> Text.of(R.string.tool_warning_placeholder_format, g[1]) },
        Regex("""^the unknown picture does not decode$""") to { _ -> Text.of(R.string.tool_warning_placeholder_undecodable_unknown) },
        Regex("""^the (\S+) picture does not decode$""") to { g -> Text.of(R.string.tool_warning_placeholder_undecodable, g[1]) },
        Regex("""^the chart type is not supported$""") to { _ -> Text.of(R.string.tool_warning_placeholder_chart_type) },
        Regex("""^the chart could not be read$""") to { _ -> Text.of(R.string.tool_warning_placeholder_chart_unreadable) },
        Regex("""^the chart could not be drawn$""") to { _ -> Text.of(R.string.tool_warning_placeholder_chart_failed) },
    )

    /** Why a template picture could not be placed (`FillImages`, `CellRenderer`). zh-CN: 模板图片无法放置的原因 (`FillImages`, `CellRenderer`). */
    private val IMAGE_REASONS: List<Pair<Regex, (List<String>) -> Text>> = listOf(
        Regex("""^the request gives no images$""") to { _ -> Text.of(R.string.tool_warning_template_image_none) },
        Regex("""^no image input matches it$""") to { _ -> Text.of(R.string.tool_warning_template_image_unmatched) },
        Regex("""^cannot read the image input: (.*)$""") to { g -> Text.of(R.string.tool_warning_template_image_read, Value(g[1])) },
        Regex("""^cannot decode the image: (.*)$""") to { g -> Text.of(R.string.tool_warning_template_image_decode, Value(g[1])) },
    )

    /** The sentences of [Saver.save], the tools, the fill and [SheetImages], by pattern. zh-CN: [Saver.save], 各工具, 填充与 [SheetImages] 的句子, 按模式匹配. */
    private val SENTENCES: List<Pair<Regex, (List<String>) -> Note?>> = listOf(
        // WorkbookCopier
        Regex("""^not kept in the (xls|xlsx) copy: (.+)$""") to { g -> Note(Text.of(R.string.viewer_edit_warning_not_kept, g[1]), items(g[2])) },
        Regex("""^not kept in the merged workbook: (.+)$""") to { g -> Note(Text.of(R.string.tool_warning_not_kept_merged), items(g[1])) },
        Regex("""^not kept in the deduplicated workbook: (.+)$""") to { g -> Note(Text.of(R.string.tool_warning_not_kept_deduplicated), items(g[1])) },
        Regex("""^not kept in the output (.+?): (.+)$""") to { g -> Note(Text.of(R.string.tool_warning_not_kept_output, Value(g[1])), items(g[2])) },
        Regex("""^(\d+) formulas could not be written as (xls|xlsx) formulas and keep their last values \(the first at (.+)\)$""") to { g ->
            count(g[1])?.let { Note(Text.of(R.string.viewer_edit_warning_formulas_lost, g[2], it, Value(g[3]))) }
        },
        Regex("""^(\d+) formulas keep their last values: the rows or sheets they read are not all in this output \(the first at (.+)\)$""") to { g ->
            count(g[1])?.let { Note(Text.of(R.string.viewer_edit_warning_formulas_valued, it, Value(g[2]))) }
        },
        // Saver
        Regex("""^the macros were dropped: they do not carry over between xls and xlsx$""") to { _ -> Note(Text.of(R.string.viewer_edit_warning_macros_between)) },
        Regex("""^the macros were dropped: xlsx cannot hold them; save as xlsm to keep them$""") to { _ -> Note(Text.of(R.string.viewer_edit_warning_macros_xlsx)) },
        Regex("""^only the sheet "(.*)" was written; a (csv|tsv) file holds one sheet$""") to { g -> Note(Text.of(R.string.viewer_edit_warning_one_sheet, Value(g[1]), g[2])) },
        Regex("""^(\d+) characters the encoding (\S+) cannot hold were written as '\?'$""") to { g ->
            count(g[1])?.let { Note(Text.of(R.string.viewer_edit_warning_replaced, Value(g[2]), it)) }
        },
        // CryptoWriter.saveWarning
        Regex("""^the workbook was opened with a password; (csv|tsv) is written as plain text$""") to { g -> Note(Text.of(R.string.viewer_edit_warning_plain_text, g[1])) },
        // Evaluator
        Regex("""^(\d+) formulas? (?:uses or depends|use or depend) on functions the plugin cannot evaluate \((.*)\); $CLEARED $FIRST$""") to { g ->
            count(g[1])?.let { Note(Text.of(R.string.viewer_edit_warning_unsupported_functions, Value(g[2]), it, Value(g[3]))) }
        },
        Regex("""^(\d+) formulas? could not be evaluated \((.*)\); $CLEARED $FIRST$""") to { g ->
            count(g[1])?.let { Note(Text.of(R.string.viewer_edit_warning_unevaluable, Value(g[2]), it, Value(g[3]))) }
        },
        Regex("""^(\d+) formulas? (?:refers|refer) to other workbooks and (?:was|were) not evaluated; (?:it keeps its cached value|they keep their cached values) $FIRST$""") to { g ->
            count(g[1])?.let { Note(Text.of(R.string.viewer_edit_warning_external, it, Value(g[2]))) }
        },
        Regex("""^(\d+) formulas? (?:is part of or depends|are part of or depend) on a circular reference; (?:its cached value is|their cached values are) #VALUE! $FIRST$""") to { g ->
            count(g[1])?.let { Note(Text.of(R.string.viewer_edit_warning_circular, it, Value(g[2]))) }
        },
        // Converter, Deduper, Merger, Splitter
        Regex("""^(\d+) characters cannot be written in the output encoding and were replaced$""") to { g ->
            count(g[1])?.let { Note(Text.of(R.string.tool_warning_replaced_output, it)) }
        },
        Regex("""^(\d+) characters cannot be written in (\S+) and were replaced$""") to { g ->
            count(g[1])?.let { Note(Text.of(R.string.viewer_edit_warning_replaced, Value(g[2]), it)) }
        },
        Regex("""^(\d+) quoted fields were not closed before the end of their record or file$""") to { g ->
            count(g[1])?.let { Note(Text.of(R.string.tool_warning_open_quotes, it)) }
        },
        Regex("""^the workbook is too large to load in full and was $BY_VALUE$""") to { _ -> Note(Text.of(R.string.tool_warning_by_value)) },
        Regex("""^the inputs are too large to load in full together and were $BY_VALUE$""") to { _ -> Note(Text.of(R.string.tool_warning_by_value_inputs)) },
        Regex("""^only the sheet "(.*)" was written; a (csv|tsv) file holds one sheet \(split by sheet writes one file per sheet\)$""") to { g ->
            Note(Text.of(R.string.tool_warning_one_sheet_split, Value(g[1]), g[2]))
        },
        Regex("""^some inputs were opened with a password; (csv|tsv) is written as plain text$""") to { g -> Note(Text.of(R.string.tool_warning_inputs_plain_text, g[1])) },
        Regex("""^the output is encrypted with the password of input (\d+), the first input opened with a password$""") to { g ->
            count(g[1])?.let { Note(Text.of(R.string.tool_warning_output_password, it)) }
        },
        Regex("""^(\d+) sheets were renamed because their names were taken: (.+?)(?: and (\d+) more)?$""") to { g ->
            count(g[1])?.let { Note(Text.of(R.string.tool_warning_renamed, it), renamed(g[2], g[3])) }
        },
        Regex("""^only the macros of input (\d+) were kept; the macros of input ([\d, ]+) were not$""") to { g ->
            count(g[1])?.let { Note(Text.of(R.string.tool_warning_macros_first, it, g[2])) }
        },
        Regex("""^(\w+) holds no macros; the macros of input ([\d, ]+) were not kept$""") to { g -> Note(Text.of(R.string.tool_warning_macros_none, g[1], g[2])) },
        Regex(
            """^the inputs do not share one header: (\d+) columns were added for header texts the first input does not have """ +
                """\(the first: "(.*)" from input (\d+)\), and rows without them leave them empty$""",
        ) to { g ->
            val added = count(g[1])
            val input = count(g[3])
            if (added == null || input == null) null else Note(Text.of(R.string.tool_warning_header_added, added, Value(g[2]), input))
        },
        Regex("""^the inputs do not share one header: columns were matched by header text, and rows of inputs without some of them leave them empty$""") to { _ ->
            Note(Text.of(R.string.tool_warning_header_matched))
        },
        Regex("""^the workbook keeps no macros, so the outputs are xlsx instead of xlsm \(roadmap D2, D33\)$""") to { _ -> Note(Text.of(R.string.tool_warning_split_no_macros)) },
        Regex("""^the sheet has no rows below its header, so the plan has no outputs$""") to { _ -> Note(Text.of(R.string.tool_warning_split_header_only)) },
        Regex("""^the sheet has no rows, so the plan has no outputs$""") to { _ -> Note(Text.of(R.string.tool_warning_split_empty)) },
        // FillReport
        Regex("""^(\d+) more template warnings were dropped$""") to { g -> count(g[1])?.let { Note(Text.of(R.string.tool_warning_template_dropped, it)) } },
        // SheetImages
        Regex("""^${SheetImages.SCALED_DOWN}: drawn at scale (\S+) instead of (\S+) to stay within the image limits$""") to { g ->
            Note(Text.of(R.string.tool_warning_scaled_down, scale(g[1]), scale(g[2])))
        },
    )

    /** The items of [WorkbookCopier]'s "not kept in" list without a value. zh-CN: [WorkbookCopier] "未保留" 列表中不带值的项目. */
    private val ITEMS: Map<String, Int> = mapOf(
        "merges beyond the sheet" to R.string.viewer_edit_warning_item_merges_beyond,
        "conditional formats" to R.string.viewer_edit_warning_item_conditional_formats,
        "sheet protection" to R.string.viewer_edit_warning_item_sheet_protection,
        "tables (their cells are kept)" to R.string.viewer_edit_warning_item_tables,
        "pivot tables" to R.string.viewer_edit_warning_item_pivot_tables,
        "comments beyond the sheet" to R.string.viewer_edit_warning_item_comments_beyond,
        "charts and drawings other than pictures" to R.string.viewer_edit_warning_item_charts_drawings,
        "pictures beyond the sheet" to R.string.viewer_edit_warning_item_pictures_beyond,
        "pictures in formats xls cannot hold" to R.string.viewer_edit_warning_item_pictures_format,
        "data validations the plugin cannot read" to R.string.viewer_edit_warning_item_validations_unreadable,
        "data validations beyond the sheet" to R.string.viewer_edit_warning_item_validations_beyond,
        "data validations that read sheets not in this output" to R.string.viewer_edit_warning_item_validations_other_sheets,
        "data validations whose rule cannot be converted" to R.string.viewer_edit_warning_item_validations_rule,
        "conditional formats the plugin cannot read" to R.string.viewer_edit_warning_item_conditional_formats_unreadable,
        "conditional formats with formulas on sheets whose rows were filtered" to R.string.viewer_edit_warning_item_conditional_formats_filtered,
        "conditional formats that read sheets not in this output" to R.string.viewer_edit_warning_item_conditional_formats_other_sheets,
        "print areas of sheets whose rows were filtered" to R.string.viewer_edit_warning_item_print_areas_filtered,
    )

    /** The items that end with a defined name in parentheses. zh-CN: 以括号中的定义名称结尾的项目. */
    private val NAMED: List<Pair<Regex, Int>> = listOf(
        Regex("""^names that refer to sheets whose rows were filtered \((.+)\)$""") to R.string.viewer_edit_warning_item_names_filtered,
        Regex("""^names that refer to sheets not in this output \((.+)\)$""") to R.string.viewer_edit_warning_item_names_other_sheets,
        Regex("""^names an earlier input already defines \((.+)\)$""") to R.string.viewer_edit_warning_item_names_defined,
        Regex("""^names that cannot be written \((.+)\)$""") to R.string.viewer_edit_warning_item_names_unwritable,
    )

}
