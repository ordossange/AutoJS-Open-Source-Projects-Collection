package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.ParcelFileDescriptor
import android.provider.OpenableColumns
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.CsvParse
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.FormatSniffer
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.HeapBudget
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.SaveTarget
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.PagedSource
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.PoiSource
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.ViewerSource
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.io.IOException
import java.util.Locale
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap

/**
 * A file the viewer shows: the [file] it reads, the [displayName] of the original (its extension tells csv from tsv
 * and xlsm from xlsx), whether the viewer [owns] the file (a copy it deletes when done) and whether it is a [copy] of a
 * file manager result that this plugin cannot read in place (appendix D Q70 (b), D178): the viewer marks it, it opens
 * editable like any file (D460) and "Save" never writes back.
 * zh-CN: 查看器显示的文件: 读取的 [file], 原文件的显示名 [displayName] (扩展名用于区分 csv 与 tsv, xlsm 与 xlsx), 查看器是否拥有
 * 该文件 [owns] (用完即删的副本), 以及它是否为本插件无法直接读取的文件管理器结果的副本 [copy] (附录 D Q70 (b), D178): 查看器会标明,
 * 与其他文件一样打开即可编辑 (D460), "保存" 从不回写.
 */
internal class ViewerEntry(val file: File, val displayName: String?, val owns: Boolean, val copy: Boolean = false, val readOnly: Boolean = false)

/**
 * Files behind the three viewer entries (roadmap P3.1): `ACTION_VIEW` copies the content (or file) URI into the cache
 * first, because an encrypted xlsx is decrypted over the file it opens and a provider stream cannot be read twice; the
 * toolbox result page hands over a file of the plugin through an in-process handle that other apps cannot forge.
 * zh-CN: 三个查看器入口背后的文件 (路线图 P3.1): `ACTION_VIEW` 先把 content (或 file) URI 复制到缓存, 因为加密的 xlsx 会在打开的文件上
 * 原地解密, 提供方的流也不能读两遍; 工具箱结果页经进程内句柄交出插件自己的文件, 其他应用无法伪造该句柄.
 */
internal object ViewerFiles {

    /** The in-process handle extra of the toolbox entry. zh-CN: 工具箱入口的进程内句柄 extra. */
    const val EXTRA_LOCAL = "io.github.supermonster003.autojs6.plugin.three.tally.sheet.extra.VIEWER_LOCAL"

    private const val DIRECTORY = "viewer"

    private const val STALE_MILLIS = 24L * 60 * 60 * 1000

    private const val COPY_BUFFER = 256 * 1024

    private const val COPY_STEP = 8L * 1024 * 1024

    /** The share of the free Java heap a full load may take; the rest is for the grid, sorting and the page. zh-CN: 整载可占剩余 Java 堆的比例; 其余留给网格, 排序与页面. */
    private const val HEAP_SHARE = 0.6

    private val MIME_EXTENSIONS = mapOf(
        "text/csv" to "csv",
        "text/comma-separated-values" to "csv",
        "text/tab-separated-values" to "tsv",
        "application/vnd.ms-excel" to "xls",
        "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet" to "xlsx",
        "application/vnd.ms-excel.sheet.macroenabled.12" to "xlsm",
        "application/vnd.oasis.opendocument.spreadsheet" to "ods",
    )

    private val KNOWN_EXTENSIONS = setOf("csv", "tsv", "txt", "xls", "xlsx", "xlsm", "ods")

    private val locals = ConcurrentHashMap<String, ViewerEntry>()

    private val active: MutableSet<String> = ConcurrentHashMap.newKeySet()

    /**
     * The intent the toolbox result page starts the viewer with for [file], a file of this plugin; the viewer does not
     * delete it. [copy]: [file] is the copy of a file manager result (appendix D Q70 (b)); [readOnly]: it opens in
     * "Read-only mode" (roadmap P12.5).
     * zh-CN: 工具箱结果页为本插件的文件 [file] 启动查看器所用的 intent; 查看器不会删除该文件. [copy]: [file] 是文件管理器结果的副本
     * (附录 D Q70 (b)); [readOnly]: 以 "只读模式" 打开 (路线图 P12.5).
     */
    fun viewIntent(context: Context, file: File, displayName: String? = file.name, copy: Boolean = false, readOnly: Boolean = false): Intent {
        val handle = UUID.randomUUID().toString()
        locals[handle] = ViewerEntry(file, displayName, owns = false, copy = copy, readOnly = readOnly)
        return Intent(context, ThreeTallySheetViewerActivity::class.java).putExtra(EXTRA_LOCAL, handle)
    }

    fun local(handle: String?): ViewerEntry? = handle?.let { locals[it] }

    /** The display name of [uri], from the provider or the last path segment. zh-CN: [uri] 的显示名, 取自提供方或路径的最后一段. */
    fun displayName(context: Context, uri: Uri): String? {
        if (uri.scheme == "content") {
            runCatching {
                context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { cursor ->
                    if (cursor.moveToFirst() && !cursor.isNull(0)) return cursor.getString(0).takeIf { it.isNotBlank() }
                }
            }
        }
        return uri.lastPathSegment?.substringAfterLast('/')?.takeIf { it.isNotBlank() }
    }

    /**
     * Where "Save" writes for [uri] (E4 of batch 14, A5): the URI itself, unless it is a content URI granted for reading
     * only (a file the system "Files" app opens with the plugin) while its [real] path is a file the plugin can write
     * (all files access); then that file, so "Save" overwrites it instead of asking for a copy.
     * zh-CN: [uri] 的 "保存" 写入位置 (批次 14 的 E4 A5): URI 本身; 但它是只授予读取的 content URI (系统 "文件" 应用用插件打开的文件),
     * 而其真实路径 [real] 是插件能写入的文件 (所有文件访问) 时, 写入该文件, 使 "保存" 直接覆盖它, 不再要求另存.
     */
    fun saveTarget(context: Context, uri: Uri, real: File?): SaveTarget {
        val remote = SaveTarget.Remote(uri)
        if (uri.scheme != "content" || real == null) return remote
        if (context.checkCallingOrSelfUriPermission(uri, Intent.FLAG_GRANT_WRITE_URI_PERMISSION) == PackageManager.PERMISSION_GRANTED) return remote
        return if (real.isFile && real.canWrite()) SaveTarget.Local(real) else remote
    }

    /**
     * Copies [uri] into the viewer cache (on the document thread). A file URI inside the data directory of this plugin
     * is refused, so another app cannot make the exported viewer show private files.
     * zh-CN: 把 [uri] 复制到查看器缓存 (在文档线程上). 指向本插件数据目录内的 file URI 会被拒绝, 以免其他应用借导出的查看器显示私有文件.
     */
    fun copy(context: Context, uri: Uri, mime: String?): ViewerEntry {
        val directory = directory(context)
        sweep(directory)
        val name = sniffName(displayName(context, uri), mime)
        val input = when (uri.scheme) {
            "content" -> context.contentResolver.openInputStream(uri)
            "file" -> {
                val path = uri.path ?: throw XlsxFailure.invalid("the file URI has no path")
                val source = File(path).canonicalFile
                val data = File(context.applicationInfo.dataDir).canonicalPath
                if (source.path == data || source.path.startsWith(data + File.separator)) {
                    throw XlsxFailure.invalid("the viewer does not open files of the plugin data directory")
                }
                source.inputStream()
            }
            else -> throw XlsxFailure.invalid("unsupported URI scheme: " + uri.scheme)
        } ?: throw XlsxFailure.io("the provider returned no stream")
        val target = File(directory, UUID.randomUUID().toString() + extension(name)?.let { ".$it" }.orEmpty())
        try {
            input.use { stream -> target.outputStream().use { stream.copyTo(it, COPY_BUFFER) } }
        } catch (e: IOException) {
            target.delete()
            throw XlsxFailure.io("copying the file failed", e)
        }
        return ViewerEntry(target, name, owns = true).also { active += it.file.path }
    }

    /**
     * [entry] ready to open: an encrypted workbook the viewer does not own is copied first, because opening decrypts
     * it in place, and so is a result [copy][ViewerEntry.copy], which the file manager tool deletes when its screen
     * closes while the viewer may still read it (D178).
     * zh-CN: 可以打开的 [entry]: 查看器不拥有的加密工作簿先复制一份, 因为打开时会原地解密; 结果副本 ([ViewerEntry.copy]) 也先复制,
     * 因为文件管理器工具在其界面关闭时删除它, 而查看器可能仍在读取 (D178).
     */
    fun writable(context: Context, entry: ViewerEntry): ViewerEntry {
        if (entry.owns) return entry
        if (!entry.file.isFile) throw XlsxFailure.io("the file is missing: " + entry.file.name)
        if (!entry.copy && !FormatSniffer.sniff(entry.file, null, entry.displayName).encrypted) return entry
        val target = File(directory(context), UUID.randomUUID().toString() + extension(entry.displayName)?.let { ".$it" }.orEmpty())
        try {
            entry.file.copyTo(target, overwrite = true, bufferSize = COPY_BUFFER)
        } catch (e: IOException) {
            target.delete()
            throw XlsxFailure.io("copying the file failed", e)
        }
        return ViewerEntry(target, entry.displayName, owns = true, copy = entry.copy).also { active += it.file.path }
    }

    /**
     * Opens [entry]: the POI user model within [fullLoadCells] cells, a paged source beyond and for every csv; csv cells
     * keep their text (roadmap D101).
     * zh-CN: 打开 [entry]: [fullLoadCells] 个单元格以内载入 POI 用户模型, 超出时以及所有 csv 使用分页源; csv 单元格保留原文 (路线图 D101).
     */
    fun open(entry: ViewerEntry, password: String?, format: String? = null, encoding: String? = null, delimiter: String? = null): ViewerSource {
        val request = BookOpener.Request(
            format = format, displayName = entry.displayName, password = password, encoding = encoding, delimiter = delimiter,
            parse = CsvParse(numbers = false), maxCells = fullLoadCells(),
        )
        val book = BookOpener.open(entry.file, request)
        return if (book is PoiBook) PoiSource(book) else PagedSource(book)
    }

    /**
     * The most cells the viewer loads whole now (roadmap D110): `MAX_CELLS_FULL_LOAD`, or fewer when the free Java heap
     * holds less at `HeapBudget.BYTES_PER_CELL` bytes a cell with [HEAP_SHARE] of it for the workbook. A larger workbook opens
     * paged at once; trying the full load first would end in an `OutOfMemoryError` after a long GC that stalls the main
     * thread too (16.9 s for 1,000,000 cells under the 192 MB heap of an API 28 phone).
     * zh-CN: 查看器当前整载的单元格上限 (路线图 D110): `MAX_CELLS_FULL_LOAD`, 当剩余的 Java 堆按每个单元格 `HeapBudget.BYTES_PER_CELL` 字节,
     * 其中 [HEAP_SHARE] 给工作簿计算放不下时更少. 更大的工作簿直接分页打开; 先尝试整载会在长时间 GC 之后以 `OutOfMemoryError` 结束,
     * GC 期间主线程同样停顿 (API 28 手机 192 MB 堆上 100 万单元格停顿 16.9 秒).
     */
    fun fullLoadCells(): Long {
        val runtime = Runtime.getRuntime()
        return fullLoadCells(runtime.maxMemory(), runtime.totalMemory() - runtime.freeMemory())
    }

    /** [fullLoadCells] for a Java heap of [maxMemory] bytes with [used] bytes taken. zh-CN: Java 堆共 [maxMemory] 字节, 已用 [used] 字节时的 [fullLoadCells]. */
    fun fullLoadCells(maxMemory: Long, used: Long): Long =
        HeapBudget.cells(maxMemory, used, HEAP_SHARE)

    /**
     * Copies the descriptor of a viewer session into the viewer cache without moving the host's offset (roadmap P3.4).
     * zh-CN: 不移动宿主偏移地把查看器会话的描述符复制到查看器缓存 (路线图 P3.4).
     */
    fun copy(context: Context, source: ParcelFileDescriptor, displayName: String?): ViewerEntry {
        val directory = directory(context)
        sweep(directory)
        val target = File(directory, UUID.randomUUID().toString() + extension(displayName)?.let { ".$it" }.orEmpty())
        try {
            FileInputStream(source.fileDescriptor).channel.use { input ->
                FileOutputStream(target).channel.use { output ->
                    val size = runCatching { input.size() }.getOrDefault(-1L)
                    var position = 0L
                    while (size < 0 || position < size) {
                        val moved = input.transferTo(position, if (size < 0) COPY_STEP else size - position, output)
                        if (moved <= 0L) break
                        position += moved
                    }
                }
            }
        } catch (e: IOException) {
            target.delete()
            throw XlsxFailure.io("copying the file failed", e)
        }
        return ViewerEntry(target, displayName, owns = true).also { active += it.file.path }
    }

    /**
     * A new file in the viewer cache for a save of the editor (roadmap P3.2); [displayName] gives its extension. The
     * viewer owns it.
     * zh-CN: 查看器缓存中供编辑器保存使用的新文件 (路线图 P3.2); 扩展名取自 [displayName]. 该文件归查看器所有.
     */
    fun temp(context: Context, displayName: String?): ViewerEntry {
        val target = File(directory(context), UUID.randomUUID().toString() + extension(displayName)?.let { ".$it" }.orEmpty())
        return ViewerEntry(target, displayName, owns = true).also { active += it.file.path }
    }

    /** Deletes [entry] when the viewer owns it. zh-CN: 查看器拥有 [entry] 时删除它. */
    fun release(entry: ViewerEntry?) {
        if (entry == null || !entry.owns) return
        active -= entry.file.path
        entry.file.delete()
    }

    private fun directory(context: Context): File = File(context.cacheDir, DIRECTORY).apply { mkdirs() }

    /** Removes copies left by a viewer that did not finish (a killed process). zh-CN: 删除未正常结束的查看器 (进程被杀) 留下的副本. */
    private fun sweep(directory: File) {
        val now = System.currentTimeMillis()
        directory.listFiles()?.forEach { file ->
            if (file.path !in active && now - file.lastModified() > STALE_MILLIS) file.delete()
        }
    }

    /**
     * The display name the copy of an `ACTION_VIEW` keeps: [name] when its extension is one the viewer knows, else [name]
     * (or "file") with the extension of [mime] when that is a spreadsheet type.
     * zh-CN: `ACTION_VIEW` 副本保留的显示名: [name] 的扩展名是查看器认识的扩展名时用 [name], 否则在 [name] (或 "file") 后加上 [mime]
     * 对应的扩展名 (该类型是表格类型时).
     */
    internal fun sniffName(name: String?, mime: String?): String? {
        val byMime = mime?.lowercase(Locale.ROOT)?.let { MIME_EXTENSIONS[it] }
        if (name != null && extension(name) in KNOWN_EXTENSIONS) return name
        if (byMime == null) return name
        return (name ?: "file") + "." + byMime
    }

    private fun extension(name: String?): String? =
        name?.substringAfterLast('.', "")?.lowercase(Locale.ROOT)?.takeIf { it.isNotEmpty() && it.length <= 5 && it.all(Char::isLetterOrDigit) }

}
