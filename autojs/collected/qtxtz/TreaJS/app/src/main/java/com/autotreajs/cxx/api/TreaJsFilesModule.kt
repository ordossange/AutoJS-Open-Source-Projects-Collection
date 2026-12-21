package com.autotreajs.cxx.api

import android.content.Context
import android.os.Build
import android.os.Environment
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.io.InputStreamReader
import java.nio.charset.Charset

/**
 * TreaJsFilesModule - 文件操作API
 * 对应AutoX的 files 对象
 *
 * 路径解析规则（AutoX/FATJS 兼容）：
 *  1. 绝对路径（以 / 开头）：直接使用，但限制在以下允许的根目录内
 *     - /sdcard/...   -> Environment.getExternalStorageDirectory()
 *     - /storage/emulated/0/... -> 同上
 *     - /data/data/... -> context.filesDir 父级（限制在应用沙箱）
 *     - 其余绝对路径拒绝（防止越权）
 *  2. 相对路径：相对 baseDir
 *
 * 编码处理：
 *  读文件 -> 默认 UTF-8，若 UTF-8 解码后包含替换字符则回退到 GBK
 *  写文件 -> 默认 UTF-8
 */
class TreaJsFilesModule(private val context: Context) {

    private val baseDir: File by lazy {
        val ext = context.getExternalFilesDir(null)
            ?: context.filesDir
        File(ext, "scripts").also { it.mkdirs() }
    }

    /**
     * 应用可写入的根目录白名单。
     * /sdcard 和 /storage/emulated/0 视为同一物理路径，canonical 之后比较。
     */
    private val allowedRoots: List<File> by lazy {
        val list = mutableListOf<File>()
        list.add(baseDir.canonicalFile)
        list.add((context.getExternalFilesDir(null) ?: context.filesDir).canonicalFile)
        // 应用沙箱根（context.filesDir 父目录）
        runCatching { context.filesDir.canonicalFile.parentFile?.canonicalFile }
            .getOrNull()?.let { list.add(it) }
        // 公共外部存储（外部 SD 卡）
        runCatching { Environment.getExternalStorageDirectory().canonicalFile }
            .getOrNull()?.let { list.add(it) }
        list.distinctBy { it.absolutePath }
    }

    /** 解析文件路径，校验白名单。绝对路径在允许根目录下，相对路径相对 baseDir */
    private fun resolveFile(path: String): File {
        if (path.isBlank()) throw IllegalArgumentException("path 不能为空")
        val raw = if (path.startsWith("/")) {
            // 兼容 /sdcard/... 别名
            val normalized = if (path.startsWith("/sdcard/") || path == "/sdcard") {
                Environment.getExternalStorageDirectory().absolutePath +
                        path.removePrefix("/sdcard")
            } else path
            File(normalized)
        } else File(baseDir, path)

        val resolved = runCatching { raw.canonicalFile }.getOrElse { raw.absoluteFile }
        // 必须在白名单某个根目录之下
        val ok = allowedRoots.any { root ->
            val rp = resolved.absolutePath
            val ap = root.absolutePath
            rp == ap || rp.startsWith(ap + File.separator)
        }
        if (!ok) throw SecurityException("路径越界或不允许: $path")
        return resolved
    }

    fun readFile(path: String): String {
        val file = resolveFile(path)
        if (!file.exists()) throw RuntimeException("文件不存在: $path")
        if (file.isDirectory) throw RuntimeException("无法读取目录: $path")
        // 优先 UTF-8，若解码出现替换字符则回退 GBK（兼容老脚本）
        FileInputStream(file).use { fis ->
            val bytes = fis.readBytes()
            val utf8 = String(bytes, Charsets.UTF_8)
            if (!utf8.contains('\uFFFD')) return utf8
            return try {
                String(bytes, Charset.forName("GBK"))
            } catch (_: Exception) {
                utf8
            }
        }
    }

    fun readFileBytes(path: String): ByteArray {
        val file = resolveFile(path)
        if (!file.exists()) throw RuntimeException("文件不存在: $path")
        return FileInputStream(file).use { it.readBytes() }
    }

    fun writeFile(path: String, content: String, encoding: String = "UTF-8") {
        val file = resolveFile(path)
        val parent = file.parentFile
        if (parent != null && !parent.exists() && !parent.mkdirs()) {
            throw RuntimeException("无法创建目录: ${parent.absolutePath}")
        }
        val charset = runCatching { Charset.forName(encoding) }.getOrDefault(Charsets.UTF_8)
        FileOutputStream(file).bufferedWriter(charset).use { it.write(content) }
    }

    fun appendFile(path: String, content: String, encoding: String = "UTF-8") {
        val file = resolveFile(path)
        val parent = file.parentFile
        if (parent != null && !parent.exists() && !parent.mkdirs()) {
            throw RuntimeException("无法创建目录: ${parent.absolutePath}")
        }
        val charset = runCatching { Charset.forName(encoding) }.getOrDefault(Charsets.UTF_8)
        FileOutputStream(file, true).bufferedWriter(charset).use { it.write(content) }
    }

    fun remove(path: String): Boolean {
        val file = resolveFile(path)
        if (!file.exists()) return true
        return file.deleteRecursively()
    }

    fun rename(path: String, newName: String): Boolean {
        val file = resolveFile(path)
        val parent = file.parentFile ?: return false
        if (newName.isBlank() || newName.contains('/') || newName.contains('\\')) return false
        return file.renameTo(File(parent, newName))
    }

    fun exists(path: String): Boolean = runCatching { resolveFile(path).exists() }.getOrDefault(false)

    fun isDir(path: String): Boolean = runCatching { resolveFile(path).isDirectory }.getOrDefault(false)

    fun isFile(path: String): Boolean = runCatching { resolveFile(path).isFile }.getOrDefault(false)

    fun mkdirs(path: String): Boolean = runCatching { resolveFile(path).mkdirs() }.getOrDefault(false)

    fun listDir(path: String): List<Map<String, Any>> {
        return try {
            val dir = resolveFile(path)
            if (dir.isDirectory) {
                dir.listFiles()?.map {
                    mapOf(
                        "name" to it.name,
                        "path" to it.absolutePath,
                        "size" to it.length(),
                        "isDirectory" to it.isDirectory,
                        "lastModified" to it.lastModified()
                    )
                } ?: emptyList()
            } else emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun copy(src: String, dest: String): Boolean {
        return try {
            val srcFile = resolveFile(src)
            if (!srcFile.exists()) return false
            val destFile = resolveFile(dest)
            destFile.parentFile?.mkdirs()
            srcFile.copyTo(destFile, overwrite = true)
            true
        } catch (e: Exception) {
            false
        }
    }

    fun move(src: String, dest: String): Boolean {
        return try {
            val srcFile = resolveFile(src)
            val destFile = resolveFile(dest)
            destFile.parentFile?.mkdirs()
            srcFile.renameTo(destFile)
        } catch (e: Exception) {
            false
        }
    }

    fun getSize(path: String): Long = runCatching { resolveFile(path).length() }.getOrDefault(-1L)

    fun getSdcardPath(): String = Environment.getExternalStorageDirectory().absolutePath

    fun getExtStorageState(): String = Environment.getExternalStorageState()

    fun canWriteSdcard(): Boolean = Environment.getExternalStorageState() == Environment.MEDIA_MOUNTED

    fun joinPath(vararg parts: String): String = parts.joinToString(File.separator)

    fun getBaseDir(): String = baseDir.absolutePath

    /**
     * 公开给 Runtime 用于写二进制（仍走白名单校验）。
     */
    fun resolveFileForWrite(path: String): File = resolveFile(path)

    // --- JS绑定用 ---

    fun createJsObject(engine: com.autotreajs.cxx.core.TreaJsScriptEngine): Any {
        return object {
            fun read(path: String) = this@TreaJsFilesModule.readFile(path)
            fun write(path: String, content: String) = this@TreaJsFilesModule.writeFile(path, content)
            fun append(path: String, content: String) = this@TreaJsFilesModule.appendFile(path, content)
            fun remove(path: String) = this@TreaJsFilesModule.remove(path)
            fun rename(path: String, name: String) = this@TreaJsFilesModule.rename(path, name)
            fun exists(path: String) = this@TreaJsFilesModule.exists(path)
            fun isDir(path: String) = this@TreaJsFilesModule.isDir(path)
            fun isFile(path: String) = this@TreaJsFilesModule.isFile(path)
            fun mkdirs(path: String) = this@TreaJsFilesModule.mkdirs(path)
            fun list(path: String) = this@TreaJsFilesModule.listDir(path)
            fun copy(src: String, dest: String) = this@TreaJsFilesModule.copy(src, dest)
            fun move(src: String, dest: String) = this@TreaJsFilesModule.move(src, dest)
            fun size(path: String) = this@TreaJsFilesModule.getSize(path)
            fun sdcard() = this@TreaJsFilesModule.getSdcardPath()
            fun join(vararg parts: String) = this@TreaJsFilesModule.joinPath(*parts)
            fun getPath(path: String) = this@TreaJsFilesModule.getBaseDir()
        }
    }
}
