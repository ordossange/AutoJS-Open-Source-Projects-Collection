package io.github.supermonster003.autojs6.plugin.three.tally.sheet.explorer

import android.annotation.SuppressLint
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import java.io.File
import java.io.IOException
import java.io.InputStream

/**
 * Copies of the results for the viewer when this plugin has no all files access (appendix D Q70 (b), D177 -
 * D179). The host session gives a written file back only before it is published (`openPendingOutput`), so the runner
 * copies each result then. A copy is skipped (that result shows no "Open") when the cache lacks room for it plus
 * [RESERVE_BYTES] or the copy fails; a cancellation still stops the run. The copies live in [dir] under the folder of
 * the tool screen and go with it when the screen closes; a folder left by a killed process is swept with the screen
 * folders older than a day.
 * zh-CN: 本插件没有所有文件访问权限时供查看器打开的结果副本 (附录 D Q70 (b), D177 - D179). 宿主会话只在结果发布之前交回写好的文件
 * (`openPendingOutput`), 因此执行器在那时复制每个结果. 缓存放不下副本加 [RESERVE_BYTES] 或复制失败时跳过该副本 (该结果不显示 "打开"),
 * 取消仍会中止执行. 副本位于工具界面目录下的 [dir], 界面关闭时随之删除; 被杀进程留下的目录与超过一天的界面目录一起清理.
 */
internal class ResultCopies(val dir: File) {

    private var next = 0

    /**
     * Copies [input] (the written result [name], [size] bytes or -1 when unknown) into a new file; null when it is
     * skipped. Throws only for a cancellation of [op].
     * zh-CN: 把 [input] (写好的结果 [name], 共 [size] 字节, 未知时为 -1) 复制为新文件; 跳过时返回 null. 只在 [op] 被取消时抛出异常.
     */
    // A rough guard for an optional copy: cached data the system could clear is not counted on, and a copy that runs out
    // of room is dropped anyway. zh-CN: 可有可无的副本只需粗略判断: 不指望系统可清理的缓存, 空间耗尽的副本照样会被丢弃.
    @SuppressLint("UsableSpace")
    fun copy(input: InputStream, size: Long, name: String, op: Op?): File? {
        val folder = File(dir, (next++).toString())
        val target = File(folder, safeName(name))
        try {
            if (!folder.mkdirs() && !folder.isDirectory) return null
            if (size >= 0 && folder.usableSpace < size + RESERVE_BYTES) {
                folder.deleteRecursively()
                return null
            }
            target.outputStream().use { out ->
                val buffer = ByteArray(BUFFER_BYTES)
                while (true) {
                    op?.checkCancelled()
                    val read = input.read(buffer)
                    if (read < 0) break
                    out.write(buffer, 0, read)
                }
            }
            return target
        } catch (e: IOException) {
            folder.deleteRecursively()
            return null
        } catch (e: Throwable) {
            folder.deleteRecursively()
            throw e
        }
    }

    /** Deletes every copy (a failed or cancelled run). zh-CN: 删除全部副本 (执行失败或被取消时). */
    fun discard() {
        dir.deleteRecursively()
    }

    companion object {

        /** The cache room kept free besides a copy. zh-CN: 副本之外保留的缓存空间. */
        const val RESERVE_BYTES = 64L * 1024 * 1024

        private const val BUFFER_BYTES = 64 * 1024

        private val UNSAFE = Regex("[/\\\\:*?\"<>|\\x00-\\x1f]")

        /** [name] as a file name of the cache. zh-CN: 把 [name] 转为缓存中的文件名. */
        fun safeName(name: String): String = name.replace(UNSAFE, "_").trim().take(MAX_NAME).ifEmpty { "result" }

        private const val MAX_NAME = 120

    }

}

/**
 * How a result opens in the viewer: [file] is the result itself when this plugin can read it, else its
 * [copy] (appendix D Q70 (b)); [name] is the name the file manager shows.
 * zh-CN: 结果在查看器中的打开方式: 本插件能读取时 [file] 为结果本身, 否则为其副本 ([copy] 为 true, 附录 D Q70 (b)); [name] 为文件管理器
 * 显示的名称.
 */
internal class ResultView(val name: String, val file: File, val copy: Boolean)
