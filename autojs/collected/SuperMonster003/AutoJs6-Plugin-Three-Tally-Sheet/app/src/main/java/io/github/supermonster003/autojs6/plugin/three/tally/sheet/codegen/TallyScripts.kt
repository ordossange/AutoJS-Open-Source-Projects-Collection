package io.github.supermonster003.autojs6.plugin.three.tally.sheet.codegen

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.codegen.ScriptCode.Raw
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.Ranges
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.CsvText
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.OutputNames
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.SheetImages
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.ToolOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.ToolResult
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.ToolRunner
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.ToolSource
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.SheetSelector
import org.autojs.plugin.xlsx.api.XlsxContract
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.net.URI
import java.net.URLDecoder
import java.nio.charset.Charset

/**
 * The comment texts of a generated script, in the language of the screen (roadmap D254, D384).
 * zh-CN: 生成脚本的注释文本, 使用界面语言 (路线图 D254, D384).
 */
internal interface ScriptTexts {

    /** The title line of a script of [tool] (the wizard or dialog name). zh-CN: [tool] (向导或对话框名称) 脚本的标题行. */
    fun title(tool: String): String

    /** [name] was picked with the system picker, so its path is not known. zh-CN: [name] 由系统选择器选取, 路径未知. */
    fun picked(name: String): String

    /** The constant of the password of [name] is empty in the code (Q217 (a)). zh-CN: [name] 的密码常量在代码中留空 (Q217 (a)). */
    fun password(name: String): String

    /** The constant of the output password is empty in the code (Q217 (a)). zh-CN: 输出密码的常量在代码中留空 (Q217 (a)). */
    fun outputPassword(): String

    /** The viewer drew values only (large file mode), the script draws the formats too. zh-CN: 查看器只画值 (大文件模式), 脚本连同格式一起绘制. */
    fun valuesOnly(): String

    /** The script works on the saved file, without the editor's unsaved changes. zh-CN: 脚本处理已保存的文件, 不含编辑器中未保存的修改. */
    fun savedFile(): String

}

/**
 * A file a script reads: where it is ([location]: a path, a `file` URI or the `content` URI of a document; null when
 * unknown), its name and whether it was opened with a password.
 * zh-CN: 脚本读取的文件: 位置 ([location]: 路径, `file` URI 或文档的 `content` URI; 未知时为 null), 名称, 以及打开时是否用了密码.
 */
internal class ScriptInput(val location: String?, val displayName: String, val encrypted: Boolean = false) {

    companion object {

        fun of(source: ToolSource) = ScriptInput(source.location, source.displayName, !source.password.isNullOrEmpty())

    }

}

/**
 * Where a script writes: [path] is the file, the folder of a split, or for a drawing by [pages] the name the pages are
 * numbered from (`<name>-<n>.<format>` next to it).
 * zh-CN: 脚本写到哪里: [path] 为文件, 拆分时为文件夹, 按 [pages] 分页绘制时为各页编号所依据的名称 (同目录的 `<名称>-<n>.<格式>`).
 */
internal class ScriptOutput(val path: String, val pages: Boolean = false)

/**
 * The scripts equivalent to a toolbox run, the viewer's image export and the editor's chart insertion (roadmap P12.4,
 * D254, D384): a comment line, then one `xlsx.*` call with the real paths and only the options that differ from the
 * defaults of the script API, logging what the call returns. A document picked with the system picker has no path: the
 * script names it under [PICKED_FOLDER] and says so; a document of the shared storage (external storage provider)
 * gets its path back. Passwords are not written: each is an empty constant for the person to fill in (Q217 (a)).
 * zh-CN: 与一次工具箱执行, 查看器图片导出, 编辑器插入图表等价的脚本 (路线图 P12.4, D254, D384): 一行注释, 然后是一次 `xlsx.*` 调用, 使用真实路径,
 * 只写与脚本 API 默认值不同的选项, 并输出调用的返回值. 用系统选择器选取的文档没有路径: 脚本把它写成 [PICKED_FOLDER] 下的同名文件并加以说明;
 * 共享存储中的文档 (外部存储提供程序) 还原出路径. 密码不写入代码: 每个密码对应一个留空的常量, 由使用者填写 (Q217 (a)).
 */
internal object TallyScripts {

    /** The primary shared storage. zh-CN: 主共享存储. */
    const val SHARED_ROOT = "/storage/emulated/0"

    /** Where a document picked with the system picker is assumed to be. zh-CN: 假定系统选择器选取的文档所在的位置. */
    const val PICKED_FOLDER = "$SHARED_ROOT/Download"

    /** The brand at the start of the title line, so the line reads left to right everywhere. zh-CN: 标题行开头的品牌名, 使该行在任何语言下都从左向右排列. */
    const val BRAND = "3-Tally Sheet"

    private const val EXTERNAL_STORAGE_DOCUMENTS = "content://com.android.externalstorage.documents/"

    private const val DEFAULT_ENCODING = "UTF-8"

    /** The default scale of `xlsx.renderImage` (1 dp is 1 pixel, D252), not the 2 of the screens (D378). zh-CN: `xlsx.renderImage` 的默认比例 (D252), 不是界面的 2 (D378). */
    private const val SCRIPT_SCALE = 1.0

    private val SCALED_DOWN = Regex("^${SheetImages.SCALED_DOWN}: drawn at scale ([0-9.]+) ")

    /** Keys of chart specs in the order of the documentation. zh-CN: 图表规格的键, 按文档中的顺序. */
    private val CHART_KEYS = listOf(
        "type", "title", "categories", "series", "name", "values", "x", "size", "color", "anchor", "from", "width", "height",
        "stacked", "legend", "dataLabels", "axes", "smooth", "holeSize", "varyColors",
    )

    /**
     * The path of [location]: a path, a `file` URI, or a document of the primary shared storage; null otherwise.
     * zh-CN: [location] 的路径: 路径, `file` URI, 或主共享存储中的文档; 其他情况为 null.
     */
    fun pathOf(location: String?): String? {
        if (location == null) return null
        if (location.startsWith("/")) return location
        if (location.startsWith("file:")) return runCatching { URI(location).path }.getOrNull()?.takeIf { it.startsWith("/") }
        if (location.startsWith(EXTERNAL_STORAGE_DOCUMENTS)) {
            val id = location.substringAfterLast("/document/", "").takeIf { it.isNotEmpty() } ?: return null
            val decoded = runCatching { URLDecoder.decode(id.replace("+", "%2B"), "UTF-8") }.getOrNull() ?: return null
            if (!decoded.startsWith("primary:")) return null
            val relative = decoded.removePrefix("primary:").trim('/')
            return if (relative.isEmpty()) null else "$SHARED_ROOT/$relative"
        }
        return null
    }

    /**
     * The output a toolbox run of [options] on [sources] would write into [folder] if it started now, named as
     * [ToolRunner] names it (appendix D Q2 (a), D380); a drawing by pages goes into a new folder `<stem>-images`.
     * zh-CN: 若现在开始, 对 [sources] 按 [options] 执行的工具箱任务写进 [folder] 的输出, 命名与 [ToolRunner] 相同 (附录 D Q2 (a), D380); 分页绘制写进
     * 新文件夹 `<stem>-images`.
     */
    fun plannedOutput(sources: List<ToolSource>, options: ToolOptions, folder: File): ScriptOutput {
        val name = sources.first().displayName
        fun sibling(operation: String, format: String) = ScriptOutput(
            File(folder, OutputNames.siblingName(name, operation, format) { File(folder, it).exists() || ToolRunner.temporaryOf(File(folder, it)).exists() }).absolutePath,
        )
        return when (options) {
            is ToolOptions.Convert -> sibling(ToolRunner.CONVERT_OPERATION, options.format)
            is ToolOptions.Recode -> sibling(ToolRunner.recodeOperation(options.encoding), ToolRunner.recodeFormat(name))
            is ToolOptions.Merge -> sibling(ToolRunner.MERGE_OPERATION, options.format)
            is ToolOptions.Dedupe -> sibling(ToolRunner.DEDUPE_OPERATION, formatOf(name))
            is ToolOptions.Fill -> sibling(ToolRunner.FILL_OPERATION, options.format ?: formatOf(name))
            is ToolOptions.Split -> ScriptOutput(uniqueFolder(folder, OutputNames.stem(name) + ToolRunner.SPLIT_SUFFIX).absolutePath)
            is ToolOptions.Render -> plannedImage(folder, name, options.format, options.pages)
        }
    }

    /**
     * The image a drawing of [displayName] in [format] would write into [folder] now (D380): one image next to the others,
     * or with [pages] the pages in a new folder `<stem>-images`.
     * zh-CN: 现在把 [displayName] 绘制为 [format] 时写进 [folder] 的图片 (D380): 单张图片与其他文件同目录, [pages] 时各页放进新文件夹 `<stem>-images`.
     */
    fun plannedImage(folder: File, displayName: String, format: String, pages: Boolean): ScriptOutput {
        val image = ToolRunner.imageName(folder, displayName, format)
        if (!pages) return ScriptOutput(File(folder, image).absolutePath)
        return ScriptOutput(File(uniqueFolder(folder, OutputNames.stem(displayName) + ToolRunner.IMAGES_SUFFIX), image).absolutePath, pages = true)
    }

    /**
     * The output a finished run wrote: the file, the folder of a split, or the pages of a drawing (named from their
     * first page, `<name>-1.<format>`).
     * zh-CN: 已完成的执行写出的输出: 文件, 拆分的文件夹, 或绘制的各页 (由第一页 `<名称>-1.<格式>` 得出名称).
     */
    fun resultOutput(options: ToolOptions, result: ToolResult): ScriptOutput {
        val folder = result.folder
        return when {
            options is ToolOptions.Split && folder != null -> ScriptOutput(folder.absolutePath)
            options is ToolOptions.Render && folder != null -> {
                val first = result.files.first()
                val stem = first.name.substringBeforeLast('.')
                val extension = first.name.substringAfterLast('.', "")
                val base = if (stem.endsWith("-1")) stem.dropLast(2) else stem
                ScriptOutput(File(folder, if (extension.isEmpty()) base else "$base.$extension").absolutePath, pages = true)
            }
            else -> ScriptOutput(result.files.first().absolutePath)
        }
    }

    /**
     * The script of a toolbox run of [tool] (its title): [sources] as the wizard took them (for a fill the template, then
     * the JSON data file), [options], [output], and the [warnings] of a finished run (a drawing scaled down by D377 is
     * written at the scale it was drawn at).
     * zh-CN: [tool] (标题) 的一次工具箱执行的脚本: [sources] 与向导取得的一致 (填充时为模板, 然后是 JSON 数据文件), [options], [output], 以及已完成执行的
     * [warnings] (按 D377 缩小的绘制以实际比例写出).
     */
    fun wizard(tool: String, sources: List<ToolSource>, options: ToolOptions, output: ScriptOutput, texts: ScriptTexts, warnings: List<String> = emptyList()): GeneratedScript {
        val script = Script(texts, tool)
        val first = ScriptInput.of(sources.first())
        val input = script.path(first)
        when (options) {
            is ToolOptions.Convert -> script.call("xlsx.convert", input, output.path, convertOptions(options, script.password(first)))
            is ToolOptions.Recode -> script.call("xlsx.convert", input, output.path, recodeOptions(options, sources.first().displayName))
            is ToolOptions.Merge -> {
                val inputs = sources.map { ScriptInput.of(it) }
                val paths = inputs.map { script.path(it) }
                val passwords = inputs.map { script.password(it) }
                val values = linkedMapOf<String, Any?>()
                if (options.mode != XlsxContract.MERGE_MODE_SHEETS) values["mode"] = options.mode
                if (options.mode == XlsxContract.MERGE_MODE_ROWS && !options.header) values["header"] = false
                if (passwords.any { it != null }) values["passwords"] = passwords.map { it ?: Raw("null") }
                if (options.ownPassword) values["outputPassword"] = if (options.password.isNullOrEmpty()) Raw("null") else script.outputPassword()
                script.call("xlsx.merge", paths, output.path, values)
            }
            is ToolOptions.Split -> {
                val values = linkedMapOf<String, Any?>()
                when (options.by) {
                    XlsxContract.SPLIT_BY_ROWS -> values["by"] = linkedMapOf("rows" to options.count)
                    XlsxContract.SPLIT_BY_COLUMN -> values["by"] = linkedMapOf("column" to Ranges.columnLetters(options.column))
                }
                if (options.by != XlsxContract.SPLIT_BY_SHEET) {
                    sheetOf(options.sheet)?.let { values["sheet"] = it }
                    if (!options.header) values["header"] = false
                }
                script.password(first)?.let { values["password"] = it }
                script.call("xlsx.split", input, output.path, values)
            }
            is ToolOptions.Dedupe -> {
                val values = linkedMapOf<String, Any?>()
                sheetOf(options.sheet)?.let { values["sheet"] = it }
                options.columns?.let { columns -> values["columns"] = columns.map { Ranges.columnLetters(it) } }
                if (options.keep != XlsxContract.KEEP_FIRST) values["keep"] = options.keep
                if (!options.header) values["header"] = false
                script.password(first)?.let { values["password"] = it }
                script.call("xlsx.dedupe", input, output.path, values)
            }
            is ToolOptions.Fill -> {
                val data = sources.getOrNull(1) ?: throw IllegalArgumentException("a fill takes a template and a data file")
                script.line("let data = JSON.parse(files.read(${ScriptCode.literal(script.path(ScriptInput.of(data)))}));")
                val values = linkedMapOf<String, Any?>()
                script.password(first)?.let { values["password"] = it }
                if (options.ownPassword) values["outputPassword"] = if (options.password.isNullOrEmpty()) Raw("null") else script.outputPassword()
                if (options.missing != XlsxContract.MISSING_BLANK) values["missing"] = options.missing
                script.call("xlsx.fill", input, output.path, Raw("data"), values)
            }
            is ToolOptions.Render -> {
                val scale = scaledDown(warnings) ?: options.scale
                script.call("xlsx.renderImage", input, output.path, renderOptions(options.sheetIndex, options.range, scale, options.headings, output.pages, script.password(first)))
            }
        }
        return script.result(output.path)
    }

    /**
     * The script of the viewer's image export (roadmap P12.1, D383): sheet [sheetIndex] (1-based) of [input], [range]
     * (null for the used range from A1), written to [output]. [valuesOnly]: the viewer drew values only.
     * zh-CN: 查看器图片导出的脚本 (路线图 P12.1, D383): [input] 的第 [sheetIndex] 个工作表 (1 基), [range] (null 为从 A1 起的已用范围), 写到 [output].
     * [valuesOnly]: 查看器只画了值.
     */
    fun export(
        tool: String,
        input: ScriptInput,
        sheetIndex: Int,
        range: String?,
        scale: Double,
        headings: Boolean,
        output: ScriptOutput,
        valuesOnly: Boolean,
        texts: ScriptTexts,
    ): GeneratedScript {
        val script = Script(texts, tool)
        val path = script.path(input)
        if (valuesOnly) script.note(texts.valuesOnly())
        script.call("xlsx.renderImage", path, output.path, renderOptions(sheetIndex, range, scale, headings, output.pages, script.password(input)))
        return script.result(output.path)
    }

    /**
     * The script of the editor's chart insertion (roadmap P8.6, D239): the chart [spec] (the JSON of the dialog, the keys
     * of `addChart`) added to sheet [sheet] of [input], then a save in place.
     * zh-CN: 编辑器插入图表的脚本 (路线图 P8.6, D239): 把图表规格 [spec] (对话框给出的 JSON, 即 `addChart` 的键) 加到 [input] 的工作表 [sheet] 上, 然后原地保存.
     */
    fun chart(tool: String, input: ScriptInput, sheet: String, spec: String, texts: ScriptTexts): GeneratedScript {
        val script = Script(texts, tool)
        val path = script.path(input)
        script.note(texts.savedFile())
        val password = script.password(input)
        script.line(ScriptCode.statement("let workbook = ", "xlsx.open", if (password == null) listOf(path) else listOf(path, linkedMapOf("password" to password))))
        script.line(ScriptCode.statement("let chart = ", "workbook.sheet(${ScriptCode.literal(sheet)}).addChart", listOf(ordered(JSONObject(spec)))))
        script.line("workbook.save();")
        script.line("workbook.close();")
        script.line("console.log(JSON.stringify(chart));")
        return GeneratedScript(script.text(), scriptName(path), "sheet.addChart")
    }

    // ---- Options. zh-CN: 选项. ----

    private fun convertOptions(options: ToolOptions.Convert, password: Any?): Map<String, Any?> = linkedMapOf<String, Any?>().apply {
        sheetOf(options.sheet)?.let { put("sheet", it) }
        options.sourceEncoding?.let { put("sourceEncoding", it) }
        // A csv / tsv output takes UTF-8 by default; for a workbook output `encoding` would describe the source.
        // zh-CN: csv / tsv 输出默认 UTF-8; 工作簿输出时 `encoding` 描述的是源.
        options.encoding?.takeIf { !(isText(options.format) && it.equals(DEFAULT_ENCODING, ignoreCase = true)) }?.let { put("encoding", it) }
        options.delimiter?.takeIf { it != CsvText.defaultDelimiter(options.format).toString() }?.let { put("delimiter", it) }
        if (!options.bom && isText(options.format) && marked(options.encoding)) put("bom", false)
        password?.let { put("password", it) }
    }

    private fun recodeOptions(options: ToolOptions.Recode, sourceName: String): Map<String, Any?> = linkedMapOf<String, Any?>().apply {
        val format = ToolRunner.recodeFormat(sourceName)
        options.sourceEncoding?.let { put("sourceEncoding", it) }
        // The target encoding is the point of a recoding, so it is written even when it is the default.
        // zh-CN: 目标编码是转码的目的, 即使是默认值也写出.
        put("encoding", options.encoding)
        options.delimiter?.takeIf { it != CsvText.defaultDelimiter(format).toString() }?.let { put("delimiter", it) }
        if (!options.bom && marked(options.encoding)) put("bom", false)
        // The wizard reads the source as the format of the output (csv unless it is a tsv). zh-CN: 向导按输出的格式读源 (除 tsv 外都是 csv).
        if (OutputNames.formatOf(sourceName) != format) put("sourceFormat", format)
    }

    private fun renderOptions(sheetIndex: Int?, range: String?, scale: Double, headings: Boolean, pages: Boolean, password: Any?): Map<String, Any?> = linkedMapOf<String, Any?>().apply {
        sheetIndex?.takeIf { it != 1 }?.let { put("sheet", it) }
        range?.trim()?.takeIf { it.isNotEmpty() }?.let { put("range", it) }
        if (scale != SCRIPT_SCALE) put("scale", scale)
        if (headings) put("headers", true)
        if (pages) put("pages", true)
        password?.let { put("password", it) }
    }

    /** The scale of a drawing the screens scaled down (D377), from its warning. zh-CN: 界面缩小绘制 (D377) 时的实际比例, 取自其警告. */
    private fun scaledDown(warnings: List<String>): Double? = warnings.firstNotNullOfOrNull { SCALED_DOWN.find(it)?.groupValues?.get(1)?.toDoubleOrNull() }

    private fun sheetOf(selector: SheetSelector): Any? = when (selector) {
        is SheetSelector.Name -> selector.name
        is SheetSelector.Index -> selector.index
        SheetSelector.FirstVisible -> null
    }

    /**
     * Whether a csv written in [encoding] (UTF-8 when null) starts with a byte order mark unless `bom: false` is given:
     * UTF-8, UTF-16LE and UTF-16BE (`CsvWriter`); for other encodings the option changes nothing and is left out.
     * zh-CN: 以 [encoding] (null 时为 UTF-8) 写出的 csv 在不给 `bom: false` 时是否以字节顺序标记开头: UTF-8, UTF-16LE 与 UTF-16BE (`CsvWriter`);
     * 其他编码下该选项不起作用, 不写出.
     */
    private fun marked(encoding: String?): Boolean {
        val charset = runCatching { Charset.forName(encoding ?: DEFAULT_ENCODING) }.getOrNull() ?: return false
        return charset == Charsets.UTF_8 || charset == Charsets.UTF_16LE || charset == Charsets.UTF_16BE
    }

    private fun isText(format: String) = format == XlsxContract.FORMAT_CSV || format == XlsxContract.FORMAT_TSV

    private fun formatOf(name: String): String = OutputNames.formatOf(name) ?: XlsxContract.FORMAT_XLSX

    /** A folder name not taken in [parent], as [ToolRunner] picks it. zh-CN: [parent] 中未被占用的文件夹名, 与 [ToolRunner] 的选取方式相同. */
    private fun uniqueFolder(parent: File, name: String): File {
        var candidate = File(parent, name)
        var number = 2
        while (candidate.exists()) candidate = File(parent, "$name-${number++}")
        return candidate
    }

    /** The JSON [value] as maps and lists, chart keys in the documented order. zh-CN: 把 JSON [value] 转为映射与列表, 图表键按文档顺序排列. */
    private fun ordered(value: Any?): Any? = when (value) {
        is JSONObject -> {
            val keys = value.keys().asSequence().toList().sortedWith(compareBy({ CHART_KEYS.indexOf(it).let { index -> if (index < 0) Int.MAX_VALUE else index } }, { it }))
            keys.associateWithTo(LinkedHashMap()) { ordered(value.opt(it)) }
        }
        is JSONArray -> (0 until value.length()).map { ordered(value.opt(it)) }
        JSONObject.NULL -> Raw("null")
        else -> value
    }

    private fun scriptName(path: String): String = OutputNames.stem(path.substringAfterLast('/')).ifBlank { "sheet" } + ".js"

    /** A script being written: the comments and constants first, then the statements. zh-CN: 正在编写的脚本: 先是注释与常量, 然后是语句. */
    private class Script(private val texts: ScriptTexts, tool: String) {

        private val head = arrayListOf(ScriptCode.comment("$BRAND: " + texts.title(tool)))

        private val constants = ArrayList<String>()

        private val body = ArrayList<String>()

        private var api = ""

        private val passwords = LinkedHashMap<String, Raw>()

        fun line(text: String) {
            body += text
        }

        fun note(text: String) {
            val comment = ScriptCode.comment(text)
            if (comment !in head) head += comment
        }

        /** The path of [input]; an unknown one is named under [PICKED_FOLDER] with a note. zh-CN: [input] 的路径; 未知时写成 [PICKED_FOLDER] 下的同名文件并加说明. */
        fun path(input: ScriptInput): String {
            pathOf(input.location)?.let { return it }
            note(texts.picked(input.displayName))
            return "$PICKED_FOLDER/" + input.displayName.substringAfterLast('/')
        }

        /** The constant of the password of [input], if it was opened with one (Q217 (a)). zh-CN: [input] 打开时用了密码时对应的常量 (Q217 (a)). */
        fun password(input: ScriptInput): Raw? {
            if (!input.encrypted) return null
            val key = input.location ?: input.displayName
            passwords[key]?.let { return it }
            val name = if (passwords.isEmpty()) "PASSWORD" else "PASSWORD_${passwords.size + 1}"
            constants += "const $name = ''; " + ScriptCode.comment(texts.password(input.displayName))
            return Raw(name).also { passwords[key] = it }
        }

        fun outputPassword(): Raw {
            constants += "const OUTPUT_PASSWORD = ''; " + ScriptCode.comment(texts.outputPassword())
            return Raw("OUTPUT_PASSWORD")
        }

        fun call(callee: String, vararg arguments: Any?) {
            api = callee
            val list = arguments.toMutableList()
            // An empty options object is left out. zh-CN: 省略空的选项对象.
            if ((list.lastOrNull() as? Map<*, *>)?.values?.all { it == null } == true) list.removeAt(list.size - 1)
            body += ScriptCode.statement("let result = ", callee, list)
            body += "console.log(JSON.stringify(result));"
        }

        fun text(): String = (head + constants + body).joinToString("\n", postfix = "\n")

        fun result(output: String): GeneratedScript = GeneratedScript(text(), scriptName(output), api)

    }

}
