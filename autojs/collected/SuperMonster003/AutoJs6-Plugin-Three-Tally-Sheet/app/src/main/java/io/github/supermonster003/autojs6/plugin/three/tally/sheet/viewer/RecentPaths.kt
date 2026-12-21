package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer

import android.content.ContentResolver
import android.content.Context
import android.net.Uri
import android.os.Environment
import android.provider.MediaStore
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.codegen.TallyScripts
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.StorageAccess
import java.io.File
import java.io.InputStream

/**
 * The real path behind a URI the viewer opened, for the recent files (roadmap P12.6, Q265 (a)): a `file` URI, a document
 * of the primary shared storage (the system "Files" app), a `raw:` document of the Downloads provider, or a file of
 * AutoJs6's own provider (its file page); with all files access, [find] also matches the content of another app's
 * provider to a shared storage file. Other content URIs (cloud drives) have no path the plugin could open again later,
 * so they are not recorded.
 * zh-CN: 查看器打开的 URI 背后的真实路径, 用于最近文件 (路线图 P12.6, Q265 (a)): `file` URI, 主共享存储中的文档 (系统 "文件" 应用), 下载内容
 * 提供程序的 `raw:` 文档, 以及 AutoJs6 自己的提供程序中的文件 (其文件页); 有所有文件访问时, [find] 还能把其他应用的提供程序给出的内容对应到共享存储中的文件.
 * 其他 content URI (云盘) 没有插件之后还能再次打开的路径, 所以不记录.
 */
internal object RecentPaths {

    private const val DOWNLOADS = "com.android.providers.downloads.documents"

    private const val RAW = "raw:"

    /** AutoJs6's providers are `org.autojs.autojs6[.<variant>].fileprovider`. zh-CN: AutoJs6 的提供程序为 `org.autojs.autojs6[.<变体>].fileprovider`. */
    private const val HOST_PREFIX = "org.autojs.autojs6"

    private const val HOST_SUFFIX = ".fileprovider"

    /** The roots of the host's `provider_paths.xml`. zh-CN: 宿主 `provider_paths.xml` 中的根. */
    private const val HOST_EXTERNAL = "external_files"

    private const val HOST_ROOT = "root_files"

    /** The most media store files [find] compares. zh-CN: [find] 最多比较的媒体库文件数. */
    private const val MAX_CANDIDATES = 20

    private const val BUFFER = 64 * 1024

    fun of(uri: Uri): File? = runCatching { path(uri) }.getOrNull()?.takeIf { it.startsWith("/") }?.let { File(it).normalize() }

    /**
     * The real path behind a content URI that [of] cannot map (E4 of batch 14, A5): a provider of another app whose URI
     * carries no path, such as Files by Google (`content://com.google.android.apps.nbu.files.provider/2/<id>`). With all
     * files access, the one shared storage file whose bytes equal [copy] (the viewer's copy of the content): the
     * provider's own `_data` column when it has one, else the media store files named [name] (their size is compared
     * on disk: the media store leaves it empty for a non-media file until a scan). Null
     * without the access ([granted]), without a match or with more than one; document thread.
     * zh-CN: [of] 无法对应的 content URI 背后的真实路径 (批次 14 的 E4 A5): URI 不含路径的其他应用的提供程序, 例如 Files by Google
     * (`content://com.google.android.apps.nbu.files.provider/2/<id>`). 有所有文件访问时, 字节与 [copy] (查看器对该内容的副本) 相同的那一个
     * 共享存储文件: 提供程序自己有 `_data` 列时用它, 否则在媒体库中找名为 [name] 的文件 (大小按磁盘上的文件比较: 非媒体文件在扫描之前媒体库里的大小为空). 没有该权限 ([granted]), 没有匹配或匹配多于一个时为 null;
     * 文档线程.
     */
    fun find(context: Context, uri: Uri, name: String?, copy: File, granted: Boolean = StorageAccess.granted(context)): File? {
        if (uri.scheme != ContentResolver.SCHEME_CONTENT || name.isNullOrBlank() || !granted) return null
        return runCatching {
            dataColumn(context, uri)?.let(::File)?.takeIf { same(it, copy) }
                ?: mediaFiles(context, name).map(::File).filter { same(it, copy) }.distinctBy { it.path }.singleOrNull()
        }.getOrNull()?.normalize()
    }

    @Suppress("DEPRECATION")
    private fun dataColumn(context: Context, uri: Uri): String? = runCatching {
        context.contentResolver.query(uri, arrayOf(MediaStore.MediaColumns.DATA), null, null, null)?.use { cursor ->
            if (cursor.moveToFirst() && !cursor.isNull(0)) cursor.getString(0) else null
        }
    }.getOrNull()?.takeIf { it.startsWith("/") }

    @Suppress("DEPRECATION")
    private fun mediaFiles(context: Context, name: String): List<String> {
        val selection = MediaStore.MediaColumns.DISPLAY_NAME + " = ?"
        val paths = context.contentResolver.query(
            MediaStore.Files.getContentUri("external"), arrayOf(MediaStore.MediaColumns.DATA), selection, arrayOf(name), null,
        )?.use { cursor ->
            buildList { while (cursor.moveToNext() && this.size < MAX_CANDIDATES) if (!cursor.isNull(0)) add(cursor.getString(0)) }
        }
        return paths.orEmpty().filter { it.startsWith("/") }
    }

    /** [file] holds the same bytes as [copy]. zh-CN: [file] 的字节与 [copy] 相同. */
    private fun same(file: File, copy: File): Boolean {
        if (!file.isFile || file.length() != copy.length()) return false
        val a = ByteArray(BUFFER)
        val b = ByteArray(BUFFER)
        file.inputStream().use { x ->
            copy.inputStream().use { y ->
                while (true) {
                    val n = fill(x, a)
                    if (n != fill(y, b)) return false
                    for (i in 0 until n) if (a[i] != b[i]) return false
                    if (n < BUFFER) return true
                }
            }
        }
    }

    private fun fill(input: InputStream, buffer: ByteArray): Int {
        var total = 0
        while (total < buffer.size) {
            val read = input.read(buffer, total, buffer.size - total)
            if (read < 0) break
            total += read
        }
        return total
    }

    private fun path(uri: Uri): String? = when (uri.scheme) {
        ContentResolver.SCHEME_FILE -> uri.path
        ContentResolver.SCHEME_CONTENT -> TallyScripts.pathOf(uri.toString()) ?: downloads(uri) ?: host(uri)
        else -> null
    }

    private fun downloads(uri: Uri): String? {
        if (uri.authority != DOWNLOADS) return null
        val id = uri.lastPathSegment ?: return null
        return if (id.startsWith(RAW)) id.removePrefix(RAW) else null
    }

    private fun host(uri: Uri): String? {
        val authority = uri.authority ?: return null
        if (!authority.startsWith(HOST_PREFIX) || !authority.endsWith(HOST_SUFFIX)) return null
        val segments = uri.pathSegments
        if (segments.size < 2) return null
        val rest = segments.drop(1).joinToString("/")
        return when (segments[0]) {
            @Suppress("DEPRECATION")
            HOST_EXTERNAL -> "${Environment.getExternalStorageDirectory().path}/$rest"
            HOST_ROOT -> "/$rest"
            else -> null
        }
    }

}
