package io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.ClipData
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Handler
import android.os.Looper
import android.widget.Toast
import androidx.core.content.FileProvider
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ThreeTallySheetViewerActivity
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ViewerFiles
import java.io.File
import java.util.Locale
import java.util.UUID

/**
 * Opening and sharing the toolbox's files (roadmap D38, D41, P4.1, P4.2). A spreadsheet opens in the plugin's viewer,
 * the same Activity as the file manager entry and `xlsx.view` (D38): a file of the browser through the viewer's
 * in-process handle (the viewer reads it in place, copying an encrypted workbook first), a document of the system picker
 * as `ACTION_VIEW` with the read grant passed on. Shared files go to other apps through the toolbox FileProvider: files
 * on the primary shared storage in place, the others (another volume) as copies in the share directory of the cache,
 * made on a background thread.
 * zh-CN: 打开与分享工具箱的文件 (路线图 D38, D41, P4.1, P4.2). 表格文件在插件查看器中打开, 与文件管理器入口及 `xlsx.view` 同一个 Activity
 * (D38): 文件浏览器选中的文件经查看器的进程内句柄交出 (查看器原地读取, 加密工作簿先复制), 系统选择器选中的文档以 `ACTION_VIEW` 交出并
 * 转交读取授权. 分享经工具箱的 FileProvider 交给其他应用: 主共享存储上的文件原地交出, 其余 (其他存储卷) 在后台线程复制到缓存的分享目录后交出.
 */
internal object ToolboxFiles {

    /** The share directory of the toolbox (see `toolbox_file_paths.xml`). zh-CN: 工具箱的分享目录 (见 `toolbox_file_paths.xml`). */
    private const val SHARE_DIRECTORY = "toolbox-share"

    private const val STALE_MILLIS = 24L * 60 * 60 * 1000

    private val main = Handler(Looper.getMainLooper())

    /** The extensions the viewer and the tools read (roadmap D3, ods since P12.3). zh-CN: 查看器与工具读取的扩展名 (路线图 D3, ods 自 P12.3 起). */
    val SHEET_EXTENSIONS = setOf("xlsx", "xlsm", "xls", "csv", "tsv", "ods")

    /** The MIME types the system picker offers. zh-CN: 系统选择器提供的 MIME 类型. */
    val PICKER_TYPES = arrayOf(
        "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
        "application/vnd.ms-excel.sheet.macroenabled.12",
        "application/vnd.ms-excel",
        "application/vnd.oasis.opendocument.spreadsheet",
        "text/csv",
        "text/comma-separated-values",
        "text/tab-separated-values",
        "text/plain",
    )

    /**
     * The MIME types the system picker offers for the JSON data of a fill (D382): many providers report a `.json` file
     * as plain text or as unknown bytes.
     * zh-CN: 系统选择器为填充的 JSON 数据提供的 MIME 类型 (D382): 不少提供方把 `.json` 文件报为纯文本或未知字节.
     */
    val DATA_PICKER_TYPES = arrayOf("application/json", "text/plain", "application/octet-stream")

    fun isSheet(file: File) = file.extension.lowercase(Locale.ROOT) in SHEET_EXTENSIONS

    /** A JSON data file for a fill (D382). zh-CN: 供填充使用的 JSON 数据文件 (D382). */
    fun isData(file: File) = file.extension.lowercase(Locale.ROOT) == "json"

    fun mimeOf(file: File): String = when (file.extension.lowercase(Locale.ROOT)) {
        "xlsx" -> "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
        "xlsm" -> "application/vnd.ms-excel.sheet.macroenabled.12"
        "xls" -> "application/vnd.ms-excel"
        "csv" -> "text/csv"
        "tsv" -> "text/tab-separated-values"
        "ods" -> "application/vnd.oasis.opendocument.spreadsheet"
        "txt" -> "text/plain"
        "json" -> "application/json"
        "png" -> "image/png"
        "jpg", "jpeg" -> "image/jpeg"
        "webp" -> "image/webp"
        else -> "application/octet-stream"
    }

    /** The files of a result path: the file itself, or the files of a folder by name. zh-CN: 结果路径中的文件: 文件本身, 或文件夹中按名称排序的文件. */
    fun filesOf(path: File): List<File> = when {
        path.isFile -> listOf(path)
        path.isDirectory -> path.listFiles()?.filter { it.isFile }?.sortedBy { it.name.lowercase(Locale.ROOT) }.orEmpty()
        else -> emptyList()
    }

    /** The FileProvider authority of the toolbox. zh-CN: 工具箱 FileProvider 的 authority. */
    fun authorityOf(context: Context): String = context.packageName + ".toolbox.files"

    /**
     * A new empty folder in the share cache (`toolbox-share/<uuid>` of the cache, served by the FileProvider), for files
     * written only to be shared (the viewer's image export, roadmap P12.1); batches older than a day are removed first.
     * zh-CN: 分享缓存中的一个新空文件夹 (缓存的 `toolbox-share/<uuid>`, 由 FileProvider 提供), 用于只为分享而写的文件 (查看器的图片导出, 路线图
     * P12.1); 先删除一天以前的批次.
     */
    fun shareFolder(context: Context): File {
        val dir = File(context.applicationContext.cacheDir, SHARE_DIRECTORY).apply { mkdirs() }
        val cutoff = System.currentTimeMillis() - STALE_MILLIS
        dir.listFiles()?.forEach { if (it.lastModified() < cutoff) it.deleteRecursively() }
        return File(dir, UUID.randomUUID().toString())
    }

    /** Opens [file] in the plugin's viewer. zh-CN: 在插件查看器中打开 [file]. */
    fun openInViewer(context: Context, file: File) {
        start(context, ViewerFiles.viewIntent(context, file))
    }

    /**
     * Opens a document picked with the system picker in the plugin's viewer, passing the read grant on.
     * zh-CN: 在插件查看器中打开用系统选择器选取的文档, 并转交读取授权.
     */
    fun openUriInViewer(context: Context, uri: Uri) {
        val type = runCatching { context.contentResolver.getType(uri) }.getOrNull()
        val intent = Intent(Intent.ACTION_VIEW)
            .setDataAndType(uri, type)
            .setComponent(ComponentName(context, ThreeTallySheetViewerActivity::class.java))
            .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        start(context, intent)
    }

    /** Opens [file]: a spreadsheet in the viewer, anything else with another app. zh-CN: 打开 [file]: 表格文件用查看器, 其他用其他应用. */
    fun open(context: Context, file: File) {
        if (isSheet(file)) {
            openInViewer(context, file)
            return
        }
        uris(context, listOf(file)) { uris ->
            val uri = uris?.singleOrNull() ?: return@uris toast(context, R.string.toolbox_share_failed)
            val target = Intent(Intent.ACTION_VIEW).setDataAndType(uri, mimeOf(file)).addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            start(context, Intent.createChooser(target, context.getString(R.string.toolbox_open_with)))
        }
    }

    /** Shares [files] (one or more) with another app. zh-CN: 把 [files] (一个或多个) 分享给其他应用. */
    fun share(context: Context, files: List<File>) {
        if (files.isEmpty()) return toast(context, R.string.toolbox_share_failed)
        uris(context, files) { uris ->
            if (uris == null) return@uris toast(context, R.string.toolbox_share_failed)
            val types = files.map(::mimeOf).distinct()
            val type = types.singleOrNull() ?: types.map { it.substringBefore('/') }.distinct().singleOrNull()?.let { "$it/*" } ?: "*/*"
            val target = if (uris.size == 1) {
                Intent(Intent.ACTION_SEND).setType(type).putExtra(Intent.EXTRA_STREAM, uris.single())
            } else {
                Intent(Intent.ACTION_SEND_MULTIPLE).setType(type).putParcelableArrayListExtra(Intent.EXTRA_STREAM, ArrayList(uris))
            }
            target.clipData = ClipData.newRawUri(files.first().name, uris.first()).apply {
                uris.drop(1).forEach { addItem(ClipData.Item(it)) }
            }
            target.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            start(context, Intent.createChooser(target, context.getString(R.string.toolbox_share_title)))
        }
    }

    /** Content URIs of [files] on the main thread, or null when one cannot be handed over. zh-CN: 在主线程给出 [files] 的内容 URI; 有文件无法交出时为 null. */
    private fun uris(context: Context, files: List<File>, done: (List<Uri>?) -> Unit) {
        val app = context.applicationContext
        val authority = authorityOf(app)
        val direct = files.map { file -> runCatching { FileProvider.getUriForFile(app, authority, file) }.getOrNull() }
        if (direct.all { it != null }) return done(direct.filterNotNull())
        Thread({
            val copied = try {
                val dir = File(app.cacheDir, SHARE_DIRECTORY).apply { mkdirs() }
                val cutoff = System.currentTimeMillis() - STALE_MILLIS
                dir.listFiles()?.forEach { if (it.lastModified() < cutoff) it.deleteRecursively() }
                val batch = File(dir, UUID.randomUUID().toString()).apply { mkdirs() }
                files.mapIndexed { index, file ->
                    direct[index] ?: run {
                        val copy = File(batch, file.name)
                        file.copyTo(copy, overwrite = true)
                        FileProvider.getUriForFile(app, authority, copy)
                    }
                }
            } catch (e: Exception) {
                null
            }
            main.post { done(copied) }
        }, "3-tally-share").start()
    }

    private fun start(context: Context, intent: Intent) {
        if (context !is Activity) intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        try {
            context.startActivity(intent)
        } catch (e: ActivityNotFoundException) {
            toast(context, R.string.toolbox_no_app)
        }
    }

    private fun toast(context: Context, message: Int) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
    }

}
