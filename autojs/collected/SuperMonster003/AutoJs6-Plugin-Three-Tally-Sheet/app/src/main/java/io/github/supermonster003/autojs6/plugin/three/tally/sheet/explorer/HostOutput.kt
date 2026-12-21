package io.github.supermonster003.autojs6.plugin.three.tally.sheet.explorer

import android.os.Bundle
import android.os.ParcelFileDescriptor
import android.os.RemoteException
import androidx.core.os.BundleCompat
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.OutputNames
import org.autojs.plugin.explorer.api.ExplorerActionHostSessionKeys
import org.autojs.plugin.explorer.api.ExplorerActionHostSessionValues
import org.autojs.plugin.explorer.api.IExplorerActionHostSession
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.BufferedOutputStream
import java.io.File
import java.io.OutputStream

/**
 * A result the host published: its name, the path the file manager shows and, when this plugin has no all files access,
 * its [copy] in the cache (appendix D Q70 (b), D177).
 * zh-CN: 宿主已发布的结果: 名称, 文件管理器显示的路径, 以及本插件没有所有文件访问权限时它在缓存中的副本 [copy] (附录 D Q70 (b), D177).
 */
internal class Published(val name: String, val path: String, val copy: File? = null) {

    fun withCopy(copy: File?): Published = if (copy == null) this else Published(name, path, copy)

}

/**
 * The host refused or failed an output call (the folder is not writable, a name is invalid and so on); [message] is the
 * host's English text.
 * zh-CN: 宿主拒绝或未能完成输出调用 (文件夹不可写, 名称无效等); [message] 为宿主的英文原文.
 */
internal class OutputFailure(message: String, cause: Throwable? = null) : Exception(message, cause)

/**
 * The names a result may take, in order (appendix D Q2 (a)): [base], then `stem-2.ext`, `stem-3.ext` and so on, the
 * numbering of `OutputNames.siblingName` that the script API uses for results next to their source. An empty [format]
 * names a folder.
 * zh-CN: 结果可用的名称, 按顺序 (附录 D Q2 (a)): [base], 然后 `stem-2.ext`, `stem-3.ext` 等, 与脚本 API 把结果放在源文件旁边时所用
 * `OutputNames.siblingName` 的编号方式相同. [format] 为空表示文件夹.
 */
internal object OutputCandidates {

    /** Names tried with `OUTPUT_CONFLICT_FAIL` before the host numbers the name itself. zh-CN: 交给宿主自行编号之前以 `OUTPUT_CONFLICT_FAIL` 尝试的名称数. */
    const val MAX_PROBES = 1000

    fun of(base: String, format: String): Sequence<String> {
        val tail = if (format.isEmpty()) "" else ".$format"
        val stem = if (tail.isNotEmpty() && base.endsWith(tail, ignoreCase = true)) base.dropLast(tail.length) else base
        return sequenceOf(base) + generateSequence(2) { it + 1 }.map { OutputNames.fileName("$stem-$it", format) }
    }

    /** The first name of a result of [operation] made from [sourceName]. zh-CN: 由 [sourceName] 经 [operation] 得到的结果的首选名称. */
    fun sibling(sourceName: String, operation: String, format: String): String =
        OutputNames.siblingName(sourceName, operation, format) { false }

    /**
     * The folder holding the results of [sourceName] (its sheets, or the pages of an image with [operation] `images`)
     * when they are too many for one batch.
     * zh-CN: 结果太多, 无法一批发布时存放 [sourceName] 的结果 (sheet, 或 [operation] 为 `images` 时图片的各页) 的文件夹.
     */
    fun folder(sourceName: String, operation: String = FOLDER_OPERATION): String = OutputNames.fileName("${OutputNames.stem(sourceName)}-$operation", "")

    const val FOLDER_OPERATION = "sheets"

}

/**
 * The results of a tool through the file manager's host session (protocol 28, `ACCESS_CREATE_IN_PARENT`). A name is
 * reserved with `OUTPUT_CONFLICT_FAIL` through [OutputCandidates], so taken names get the numbering of the script API;
 * after [OutputCandidates.MAX_PROBES] names, or when the host refuses for another reason, the host numbers the first
 * name itself (`OUTPUT_CONFLICT_AUTO_RENAME`), which also brings out the real error. Nothing appears in the folder
 * before [commit] or [publish]; [publish] makes several files appear together or not at all (an output batch).
 * zh-CN: 经文件管理器宿主会话写出工具结果 (协议 28, `ACCESS_CREATE_IN_PARENT`). 名称经 [OutputCandidates] 以 `OUTPUT_CONFLICT_FAIL`
 * 预留, 已被占用的名称按脚本 API 的方式编号; 尝试 [OutputCandidates.MAX_PROBES] 个名称之后, 或宿主因其他原因拒绝时, 由宿主为首选名称
 * 编号 (`OUTPUT_CONFLICT_AUTO_RENAME`), 真正的错误也由此暴露. [commit] 或 [publish] 之前文件夹里不出现任何内容; [publish] 让多个文件
 * 同时出现或都不出现 (输出批).
 */
internal class HostOutput(private val session: IExplorerActionHostSession) {

    /** A file being written; [open] gives its stream once. zh-CN: 正在写入的文件; [open] 只给出一次它的流. */
    inner class PendingFile internal constructor(val transaction: String, val name: String, private val descriptor: ParcelFileDescriptor) {

        private var opened = false

        fun open(): OutputStream {
            check(!opened) { "the output $name is already open" }
            opened = true
            return BufferedOutputStream(ParcelFileDescriptor.AutoCloseOutputStream(descriptor), BUFFER_BYTES)
        }

        /** Writes the file with [block] and closes the stream. zh-CN: 用 [block] 写入文件并关闭流. */
        fun <T> write(block: (OutputStream) -> T): T = open().use { out -> block(out).also { out.flush() } }

        internal fun closeQuietly() {
            if (!opened) runCatching { descriptor.close() }
        }

    }

    /** A folder whose files are created one by one. zh-CN: 逐个创建其中文件的文件夹. */
    inner class PendingFolder internal constructor(val transaction: String, val name: String) {

        fun <T> write(fileName: String, block: (OutputStream) -> T): T {
            val descriptor = host { session.openOutputFile(transaction, fileName) } ?: throw OutputFailure("the host gave no descriptor for $fileName")
            return BufferedOutputStream(ParcelFileDescriptor.AutoCloseOutputStream(descriptor), BUFFER_BYTES).use { out -> block(out).also { out.flush() } }
        }

    }

    fun createFile(candidates: Sequence<String>, mimeType: String): PendingFile {
        val prepared = reserve(candidates) { name, policy -> session.prepareOutput(name, mimeType, policy) }
        val transaction = transactionOf(prepared)
        val descriptor = try {
            host { session.openOutput(transaction) } ?: throw OutputFailure("the host gave no output descriptor")
        } catch (e: Throwable) {
            runCatching { session.abortOutput(transaction) }
            throw e
        }
        return PendingFile(transaction, nameOf(prepared), descriptor)
    }

    fun createFolder(candidates: Sequence<String>): PendingFolder {
        val prepared = reserve(candidates) { name, policy -> session.prepareOutputTree(name, policy) }
        return PendingFolder(transactionOf(prepared), nameOf(prepared))
    }

    /** Publishes one written file or folder. zh-CN: 发布一个已写完的文件或文件夹. */
    fun commit(transaction: String, name: String): Published {
        val result = host { session.commitOutput(transaction) }
        return Published(result?.getString(ExplorerActionHostSessionKeys.OUTPUT_DISPLAY_NAME) ?: name, pathOf(result, name))
    }

    fun commit(file: PendingFile): Published = commit(file.transaction, file.name)

    fun commit(folder: PendingFolder): Published = commit(folder.transaction, folder.name)

    /**
     * Hands a written file to the host for verification (`openPendingOutput`), which a batch member needs; with [copies]
     * the read-only descriptor the host gives back is copied there first (appendix D Q70 (b)). Returns the copy.
     * zh-CN: 把写完的文件交给宿主核验 (`openPendingOutput`), 输出批的成员需要这一步; 给出 [copies] 时先把宿主交回的只读描述符复制到那里
     * (附录 D Q70 (b)). 返回副本.
     */
    fun verify(file: PendingFile, copies: ResultCopies? = null, op: Op? = null): File? {
        val descriptor = host { session.openPendingOutput(file.transaction) } ?: return null
        if (copies == null) {
            descriptor.close()
            return null
        }
        return ParcelFileDescriptor.AutoCloseInputStream(descriptor).use { input -> copies.copy(input, descriptor.statSize, file.name, op) }
    }

    /**
     * Copies a written file into [copies] before [commit] (appendix D Q70 (b)); null when the host refuses or the copy is
     * skipped, as a missing copy only hides "Open". A cancellation of [op] and a dead host still throw.
     * zh-CN: 在 [commit] 之前把写好的文件复制到 [copies] (附录 D Q70 (b)); 宿主拒绝或跳过复制时返回 null, 因为缺少副本只是不显示 "打开".
     * [op] 被取消与宿主断开仍会抛出异常.
     */
    fun readBack(file: PendingFile, copies: ResultCopies, op: Op?): File? = try {
        verify(file, copies, op)
    } catch (e: OutputFailure) {
        null
    }

    /**
     * Publishes [files] (2 to `MAX_OUTPUT_BATCH_ENTRIES`, each written and [verify]-ed) together: all appear or, on a
     * failure, none.
     * zh-CN: 一起发布 [files] (2 至 `MAX_OUTPUT_BATCH_ENTRIES` 个, 每个都已写完并经 [verify]): 全部出现, 或在失败时都不出现.
     */
    fun publish(files: List<PendingFile>): List<Published> {
        val prepared = host { session.prepareOutputBatch(files.map { it.transaction }) }
        val batch = prepared?.getString(ExplorerActionHostSessionKeys.OUTPUT_BATCH_ID)?.takeIf { it.isNotEmpty() }
            ?: throw OutputFailure("the host prepared no output batch")
        val result = try {
            host { session.commitOutputBatch(batch) }
        } catch (e: Throwable) {
            runCatching { session.abortOutputBatch(batch) }
            throw e
        }
        val outputs = result?.let { BundleCompat.getParcelableArrayList(it, ExplorerActionHostSessionKeys.OUTPUTS, Bundle::class.java) }.orEmpty()
        return files.mapIndexed { index, file ->
            val bundle = outputs.firstOrNull { it.getString(ExplorerActionHostSessionKeys.OUTPUT_TRANSACTION_ID) == file.transaction } ?: outputs.getOrNull(index)
            Published(bundle?.getString(ExplorerActionHostSessionKeys.OUTPUT_DISPLAY_NAME) ?: file.name, pathOf(bundle, file.name))
        }
    }

    /** Removes what was written; never throws. zh-CN: 删除已写入的内容; 从不抛出异常. */
    fun abort(file: PendingFile) {
        file.closeQuietly()
        runCatching { session.abortOutput(file.transaction) }
    }

    fun abort(folder: PendingFolder) {
        runCatching { session.abortOutput(folder.transaction) }
    }

    private fun reserve(candidates: Sequence<String>, prepare: (String, Int) -> Bundle?): Bundle {
        var first: String? = null
        for (name in candidates.take(OutputCandidates.MAX_PROBES)) {
            if (first == null) first = name
            try {
                return prepare(name, ExplorerActionHostSessionValues.OUTPUT_CONFLICT_FAIL) ?: throw OutputFailure("the host prepared no output")
            } catch (e: RuntimeException) {
                if (!taken(e)) break
            }
        }
        // The host numbers the name itself and reports its own error. zh-CN: 由宿主自行编号, 并报告宿主自己的错误.
        return host { prepare(first ?: "output", ExplorerActionHostSessionValues.OUTPUT_CONFLICT_AUTO_RENAME) } ?: throw OutputFailure("the host prepared no output")
    }

    private fun transactionOf(prepared: Bundle): String =
        prepared.getString(ExplorerActionHostSessionKeys.OUTPUT_TRANSACTION_ID)?.takeIf { it.isNotEmpty() }
            ?: throw OutputFailure("the host prepared no output transaction")

    private fun nameOf(prepared: Bundle): String = prepared.getString(ExplorerActionHostSessionKeys.OUTPUT_DISPLAY_NAME).orEmpty()

    private fun pathOf(result: Bundle?, name: String): String =
        result?.getString(ExplorerActionHostSessionKeys.OUTPUT_DISPLAY_PATH)?.takeIf { it.isNotEmpty() } ?: name

    companion object {

        private const val BUFFER_BYTES = 64 * 1024

        /** The MIME type of a result in [format]. zh-CN: [format] 格式结果的 MIME 类型. */
        fun mimeOf(format: String): String = when (format) {
            XlsxContract.FORMAT_XLSX -> "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
            XlsxContract.FORMAT_XLSM -> "application/vnd.ms-excel.sheet.macroEnabled.12"
            XlsxContract.FORMAT_XLS -> "application/vnd.ms-excel"
            XlsxContract.FORMAT_TSV -> "text/tab-separated-values"
            XlsxContract.FORMAT_ODS -> "application/vnd.oasis.opendocument.spreadsheet"
            XlsxContract.IMAGE_FORMAT_PNG -> "image/png"
            XlsxContract.IMAGE_FORMAT_JPG -> "image/jpeg"
            XlsxContract.IMAGE_FORMAT_WEBP -> "image/webp"
            else -> "text/csv"
        }

        /** The host refused a name because it is taken or reserved. zh-CN: 宿主因名称已被占用或已被预留而拒绝. */
        internal fun taken(e: RuntimeException): Boolean {
            val message = e.message.orEmpty()
            return "already exists" in message || "already reserved" in message
        }

        /**
         * Runs a host call; a refusal (an argument, state or security exception) becomes [OutputFailure], a dead host
         * stays a [RemoteException].
         * zh-CN: 执行一次宿主调用; 拒绝 (参数, 状态或安全异常) 转为 [OutputFailure], 宿主断开仍为 [RemoteException].
         */
        internal inline fun <T> host(call: () -> T): T = try {
            call()
        } catch (e: RemoteException) {
            throw e
        } catch (e: OutputFailure) {
            throw e
        } catch (e: RuntimeException) {
            throw OutputFailure(e.message ?: e.javaClass.simpleName, e)
        }

    }

}
