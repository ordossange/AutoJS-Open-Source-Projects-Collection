package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.File
import java.util.Locale

/**
 * Names of tool outputs (roadmap P2.8, D88). A split plan fills its `namePattern` ([fill]: `{name}` the source name
 * without its extension, `{index}` the 1-based output number, `{value}` the sheet name, row span or column value of the
 * output) and makes the file names safe and distinct ([fileName], [Unique]); a sheets-mode merge keeps the copied sheet
 * names distinct ([UniqueSheets]); [sibling] places one output next to its source (appendix D Q2 (a), for the explorer
 * tools of P3.5 and the MCP tools of P4.2).
 * zh-CN: 工具输出的名称 (路线图 P2.8, D88). 拆分计划填充 `namePattern` ([fill]: `{name}` 为去掉扩展名的源文件名, `{index}` 为
 * 1 基输出序号, `{value}` 为该输出的 sheet 名, 行段或列值), 并把文件名处理为安全且互不相同 ([fileName], [Unique]); 按 sheet 合并时
 * 复制来的 sheet 名互不相同 ([UniqueSheets]); [sibling] 把一个输出放在源文件旁边 (附录 D Q2 (a), 供 P3.5 的文件管理器工具与 P4.2 的
 * MCP 工具使用).
 */
object OutputNames {

    /** The formats a tool writes, each also its file extension. zh-CN: 工具写出的格式, 也是各自的扩展名. */
    val FORMATS: List<String> = listOf(
        XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLSM, XlsxContract.FORMAT_XLS, XlsxContract.FORMAT_CSV, XlsxContract.FORMAT_TSV,
        XlsxContract.FORMAT_ODS,
    )

    /** The longest file name in UTF-8 bytes (ext4, FAT long names). zh-CN: UTF-8 字节计的最长文件名 (ext4, FAT 长文件名). */
    const val MAX_NAME_BYTES = 255

    /** `{value}` is cut to this many characters. zh-CN: `{value}` 截到这么多个字符. */
    const val MAX_VALUE_CHARS = 100

    /** The `{value}` of rows whose column cell is blank. zh-CN: 列单元格为空的行的 `{value}`. */
    const val BLANK_VALUE = "(blank)"

    /** The longest sheet name of Excel. zh-CN: Excel 最长的 sheet 名. */
    const val MAX_SHEET_NAME = 31

    private val BACKSLASH = 92.toChar()

    private val PLACEHOLDER = Regex("[A-Za-z]+")

    /** The format of a file [name] by its extension, null when it has none a tool writes. zh-CN: 按扩展名得到文件 [name] 的格式, 不是工具写出的扩展名时为 null. */
    fun formatOf(name: String?): String? = name?.let { lastSegment(it) }?.substringAfterLast('.', "")?.lowercase(Locale.ROOT)?.takeIf { it in FORMATS }

    /** The last segment of a path or display name, without its extension. zh-CN: 路径或显示名的最后一段, 去掉扩展名. */
    fun stem(name: String?): String {
        val base = lastSegment(name.orEmpty())
        val dot = base.lastIndexOf('.')
        return (if (dot > 0) base.substring(0, dot) else base).ifEmpty { "output" }
    }

    /**
     * [pattern] with its placeholders filled; another `{word}` is `INVALID_ARGUMENT`.
     * zh-CN: 填充占位符后的 [pattern]; 其他 `{单词}` 报 `INVALID_ARGUMENT`.
     */
    fun fill(pattern: String, name: String, index: Int, value: String?): String {
        val out = StringBuilder(pattern.length + 32)
        var i = 0
        while (i < pattern.length) {
            val c = pattern[i]
            val end = if (c == '{') pattern.indexOf('}', i) else -1
            if (end > i) {
                val key = pattern.substring(i + 1, end)
                when {
                    key == "name" -> out.append(name)
                    key == "index" -> out.append(index)
                    key == "value" -> out.append(clip(value))
                    PLACEHOLDER.matches(key) -> throw XlsxFailure.invalid("${XlsxContract.KEY_NAME_PATTERN} has an unknown placeholder {$key}; use {name}, {index} or {value}")
                    else -> {
                        out.append(c)
                        i++
                        continue
                    }
                }
                i = end + 1
                continue
            }
            out.append(c)
            i++
        }
        return out.toString()
    }

    /**
     * A safe file name for [filled]: path separators, `: * ? " < > |` and control characters become `_`, the extension
     * of [format] is added unless [filled] ends with a tool format, and the name is cut to [MAX_NAME_BYTES] keeping its
     * extension.
     * zh-CN: [filled] 对应的安全文件名: 路径分隔符, `: * ? " < > |` 与控制字符改为 `_`, [filled] 不以工具格式结尾时加上 [format] 的扩展名,
     * 名称截到 [MAX_NAME_BYTES] 并保留扩展名.
     */
    fun fileName(filled: String, format: String): String {
        val clean = sanitize(filled)
        val extension = formatOf(clean)
        val stem = (if (extension != null) clean.substring(0, clean.length - extension.length - 1) else clean).trimEnd('.', ' ').trim().ifEmpty { "_" }
        return fit(stem, extension ?: format)
    }

    /** `{value}` text: at most [MAX_VALUE_CHARS] characters, [BLANK_VALUE] when blank. zh-CN: `{value}` 文本: 至多 [MAX_VALUE_CHARS] 个字符, 为空时是 [BLANK_VALUE]. */
    fun clip(value: String?): String {
        val text = value?.trim().orEmpty()
        if (text.isEmpty()) return BLANK_VALUE
        if (text.codePointCount(0, text.length) <= MAX_VALUE_CHARS) return text
        return text.substring(0, text.offsetByCodePoints(0, MAX_VALUE_CHARS))
    }

    /**
     * File names distinct ignoring case: a taken name gets `-2`, `-3` and so on before its extension.
     * zh-CN: 忽略大小写互不相同的文件名: 已占用的名称在扩展名前加 `-2`, `-3` 等.
     */
    class Unique {

        private val taken = HashSet<String>()

        fun take(name: String): String {
            if (taken.add(name.lowercase(Locale.ROOT))) return name
            val dot = name.lastIndexOf('.')
            val stem = if (dot > 0) name.substring(0, dot) else name
            val extension = if (dot > 0) name.substring(dot + 1) else ""
            var n = 2
            while (true) {
                val candidate = fit("$stem-$n", extension)
                if (taken.add(candidate.lowercase(Locale.ROOT))) return candidate
                n++
            }
        }

    }

    /**
     * Sheet names distinct ignoring case: characters a sheet name cannot hold become `_`, the name is cut to
     * [MAX_SHEET_NAME] characters, and a taken name gets ` (2)`, ` (3)` and so on.
     * zh-CN: 忽略大小写互不相同的 sheet 名: sheet 名不能包含的字符改为 `_`, 名称截到 [MAX_SHEET_NAME] 个字符, 已占用的名称加 ` (2)`, ` (3)` 等.
     */
    class UniqueSheets {

        private val taken = HashSet<String>()

        fun take(wanted: String): String {
            val clean = sheetName(wanted)
            if (taken.add(clean.lowercase(Locale.ROOT))) return clean
            var n = 2
            while (true) {
                val suffix = " ($n)"
                val candidate = clean.take(MAX_SHEET_NAME - suffix.length).trimEnd() + suffix
                if (taken.add(candidate.lowercase(Locale.ROOT))) return candidate
                n++
            }
        }

    }

    /** [wanted] as a valid sheet name. zh-CN: 把 [wanted] 处理为有效的 sheet 名. */
    fun sheetName(wanted: String): String {
        val clean = wanted.map { if (it == BACKSLASH || it in SHEET_FORBIDDEN || it.code < 32) '_' else it }.joinToString("").trim().trim('\'')
        return clean.take(MAX_SHEET_NAME).trim().ifEmpty { "Sheet" }
    }

    /**
     * Appendix D Q2 (a): `<stem>-<operation>.<format>` in the directory of the source, numbered `-2`, `-3` and so on
     * when the name is taken; [exists] tells whether a name is taken.
     * zh-CN: 附录 D Q2 (a): 在源文件目录中的 `<stem>-<operation>.<format>`, 名称已占用时编号为 `-2`, `-3` 等; [exists] 判断名称是否已被占用.
     */
    fun siblingName(sourceName: String, operation: String, format: String, exists: (String) -> Boolean): String {
        val base = fit(sanitize("${stem(sourceName)}-$operation"), format)
        if (!exists(base)) return base
        val stem = base.substring(0, base.length - format.length - 1)
        var n = 2
        while (true) {
            val candidate = fit("$stem-$n", format)
            if (!exists(candidate)) return candidate
            n++
        }
    }

    /** [siblingName] next to [source] on the file system. zh-CN: 在文件系统中位于 [source] 旁边的 [siblingName]. */
    fun sibling(source: File, operation: String, format: String): File {
        val directory = source.absoluteFile.parentFile ?: File(".")
        return File(directory, siblingName(source.name, operation, format) { File(directory, it).exists() })
    }

    private fun lastSegment(name: String): String = name.substringAfterLast('/').substringAfterLast(BACKSLASH)

    private fun sanitize(text: String): String = buildString(text.length) {
        for (c in text) append(if (c == '/' || c == BACKSLASH || c in FILE_FORBIDDEN || c.code < 32 || c.code == 127) '_' else c)
    }

    /** `stem.extension` within [MAX_NAME_BYTES], the stem cut by code points. zh-CN: [MAX_NAME_BYTES] 以内的 `stem.extension`, 按码点截短主名. */
    private fun fit(stem: String, extension: String): String {
        val tail = if (extension.isEmpty()) "" else ".$extension"
        var cut = stem
        while (cut.isNotEmpty() && (cut + tail).toByteArray(Charsets.UTF_8).size > MAX_NAME_BYTES) {
            cut = cut.substring(0, cut.offsetByCodePoints(cut.length, -1))
        }
        return cut.ifEmpty { "_" } + tail
    }

    private val FILE_FORBIDDEN = setOf(':', '*', '?', '"', '<', '>', '|')

    private val SHEET_FORBIDDEN = setOf('/', '?', '*', '[', ']', ':')

}
