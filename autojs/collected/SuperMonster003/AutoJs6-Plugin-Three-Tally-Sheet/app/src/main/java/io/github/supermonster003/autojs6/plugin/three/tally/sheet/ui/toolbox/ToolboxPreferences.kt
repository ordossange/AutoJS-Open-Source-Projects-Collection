package io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.Environment
import androidx.core.content.ContextCompat
import androidx.core.content.edit
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.EncodingDetector
import org.json.JSONArray
import java.io.File
import java.nio.charset.Charset

/**
 * The toolbox settings (roadmap D22, D41, P4.1, appendix D Q74): the output folder (default `Documents/3-Tally Sheet/`
 * of the primary storage), the encoding a csv is read with when detection gives no answer (GB18030 by default, roadmap
 * D121, appendix D Q42 (b)), and the encoding and byte order mark the wizards write csv with by default (UTF-8 with a
 * mark, as the engine's own default). The read encoding is the plugin's: [CsvDefaults.install] makes the viewer, the
 * toolbox and scripts that name no `encoding` use it; the output folder and the write defaults are the toolbox's only.
 * zh-CN: 工具箱设置 (路线图 D22, D41, P4.1, 附录 D Q74): 输出目录 (默认为主存储的 `Documents/3-Tally Sheet/`), 探测没有结论时读取 csv
 * 所用的编码 (默认 GB18030, 路线图 D121, 附录 D Q42 (b)), 以及向导写出 csv 的默认编码与字节顺序标记 (默认带标记的 UTF-8, 与引擎自身的
 * 默认一致). 读取编码属于整个插件: [CsvDefaults.install] 让查看器, 工具箱以及未指定 `encoding` 的脚本都使用它; 输出目录与写出默认值
 * 只用于工具箱.
 */
internal object ToolboxPreferences {

    const val FILE = "toolbox"

    const val KEY_OUTPUT_FOLDER = "outputFolder"

    const val KEY_CSV_READ_ENCODING = "csvReadEncoding"

    const val KEY_CSV_WRITE_ENCODING = "csvWriteEncoding"

    const val KEY_CSV_BOM = "csvBom"

    /** The read encoding until one is chosen (roadmap D121). zh-CN: 未选择时的读取编码 (路线图 D121). */
    const val DEFAULT_READ_ENCODING = "GB18030"

    const val DEFAULT_WRITE_ENCODING = "UTF-8"

    const val DEFAULT_BOM = true

    /**
     * The encodings offered, each with the scripts it is for: Unicode first, then the legacy encodings of the screen
     * languages. A name the runtime does not know is left out.
     * zh-CN: 可选的编码, 按适用文字排列: 先 Unicode, 再是各界面语言的旧编码. 运行时不认识的名称略去.
     */
    val ENCODINGS: List<String> = listOf("UTF-8", "UTF-16LE", "GB18030", "Big5", "Shift_JIS", "EUC-KR", "windows-1252", "windows-1251", "windows-1256")
        .filter { runCatching { Charset.isSupported(it) }.getOrDefault(false) }

    /** The folder name under `Documents`. zh-CN: `Documents` 下的文件夹名. */
    const val DEFAULT_FOLDER_NAME = "3-Tally Sheet"

    fun defaultOutputFolder(): File = File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS), DEFAULT_FOLDER_NAME)

    /** The chosen folder, null for the default. zh-CN: 选定的文件夹, 默认时为 null. */
    fun chosenOutputFolder(context: Context): File? = prefs(context).getString(KEY_OUTPUT_FOLDER, null)?.takeIf { it.isNotBlank() }?.let(::File)

    fun outputFolder(context: Context): File = chosenOutputFolder(context) ?: defaultOutputFolder()

    /** Null restores the default; answers the real result of the write. zh-CN: null 恢复默认; 返回写入的真实结果. */
    @SuppressLint("UseKtx")
    fun setOutputFolder(context: Context, folder: File?): Boolean {
        val editor = prefs(context).edit()
        if (folder == null) editor.remove(KEY_OUTPUT_FOLDER) else editor.putString(KEY_OUTPUT_FOLDER, folder.absolutePath)
        return editor.commit()
    }

    fun csvReadEncoding(context: Context): String = encoding(context, KEY_CSV_READ_ENCODING, DEFAULT_READ_ENCODING)

    fun csvWriteEncoding(context: Context): String = encoding(context, KEY_CSV_WRITE_ENCODING, DEFAULT_WRITE_ENCODING)

    fun csvBom(context: Context): Boolean = prefs(context).getBoolean(KEY_CSV_BOM, DEFAULT_BOM)

    // The KTX edit drops the result of commit, which these answer. zh-CN: KTX 的 edit 丢弃 commit 的结果, 而这里要返回它.
    @SuppressLint("UseKtx")
    fun setCsvReadEncoding(context: Context, name: String): Boolean {
        require(name in ENCODINGS)
        return prefs(context).edit().putString(KEY_CSV_READ_ENCODING, name).commit()
    }

    @SuppressLint("UseKtx")
    fun setCsvWriteEncoding(context: Context, name: String): Boolean {
        require(name in ENCODINGS)
        return prefs(context).edit().putString(KEY_CSV_WRITE_ENCODING, name).commit()
    }

    @SuppressLint("UseKtx")
    fun setCsvBom(context: Context, bom: Boolean): Boolean = prefs(context).edit().putBoolean(KEY_CSV_BOM, bom).commit()

    private fun encoding(context: Context, key: String, default: String): String =
        prefs(context).getString(key, null)?.takeIf { it in ENCODINGS } ?: default

    private fun prefs(context: Context) = context.applicationContext.getSharedPreferences(FILE, Context.MODE_PRIVATE)

}

/**
 * Connects the read encoding of the settings to the csv detector (roadmap D121, appendix D Q42 (b)): installed when the
 * plugin process starts, so the viewer, the toolbox and scripts that name no `encoding` all fall back to it. The source
 * reads the setting on every call (a change applies at once); the detector itself falls back to GB18030 when the
 * source throws.
 * zh-CN: 把设置中的读取编码接到 csv 探测器 (路线图 D121, 附录 D Q42 (b)): 插件进程启动时安装, 查看器, 工具箱与未指定 `encoding` 的脚本
 * 都回落为它. 来源每次调用都读取设置 (修改即时生效); 来源抛出异常时探测器自身回落 GB18030.
 */
internal object CsvDefaults {

    fun install(context: Context) {
        val app = context.applicationContext
        connect { ToolboxPreferences.csvReadEncoding(app) }
    }

    /** Makes the detector fall back to the encoding [setting] names at the time of each call. zh-CN: 让探测器回落为 [setting] 每次调用时给出的编码. */
    fun connect(setting: () -> String) {
        EncodingDetector.defaultEncoding = { Charset.forName(setting()) }
    }

}

/**
 * The files the toolbox opened or wrote, newest first, at most [MAX] (roadmap P4.1); files that no longer exist are
 * left out when read.
 * zh-CN: 工具箱打开或写出的文件, 最新的在前, 至多 [MAX] 个 (路线图 P4.1); 读取时略去已不存在的文件.
 */
internal object RecentFiles {

    const val FILE = "recent-files"

    private const val KEY_PATHS = "paths"

    const val MAX = 20

    fun read(context: Context): List<File> = runCatching {
        val array = JSONArray(prefs(context).getString(KEY_PATHS, "[]"))
        List(array.length()) { File(array.getString(it)) }.filter { it.isFile }
    }.getOrDefault(emptyList())

    @Synchronized
    fun add(context: Context, file: File) {
        val paths = (listOf(file) + read(context)).map { it.absolutePath }.distinct().take(MAX)
        prefs(context).edit { putString(KEY_PATHS, JSONArray(paths).toString()) }
    }

    @Synchronized
    fun remove(context: Context, file: File) {
        val paths = read(context).map { it.absolutePath }.filter { it != file.absolutePath }
        prefs(context).edit { putString(KEY_PATHS, JSONArray(paths).toString()) }
    }

    fun clear(context: Context) {
        prefs(context).edit { remove(KEY_PATHS) }
    }

    private fun prefs(context: Context) = context.applicationContext.getSharedPreferences(FILE, Context.MODE_PRIVATE)

}

/**
 * All files access of the toolbox (roadmap D41, P4.1): `MANAGE_EXTERNAL_STORAGE` on Android 11+, the storage runtime
 * permissions before. Script operations never need it.
 * zh-CN: 工具箱的所有文件访问权限 (路线图 D41, P4.1): Android 11 及以上为 `MANAGE_EXTERNAL_STORAGE`, 之前为存储运行时权限. 脚本操作从不需要它.
 */
internal object StorageAccess {

    val legacyPermissions = arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.WRITE_EXTERNAL_STORAGE)

    fun granted(context: Context): Boolean = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        Environment.isExternalStorageManager()
    } else {
        legacyPermissions.all { ContextCompat.checkSelfPermission(context, it) == PackageManager.PERMISSION_GRANTED }
    }

}
