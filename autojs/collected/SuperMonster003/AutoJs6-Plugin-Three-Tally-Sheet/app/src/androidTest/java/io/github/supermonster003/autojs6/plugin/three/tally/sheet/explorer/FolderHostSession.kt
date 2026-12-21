package io.github.supermonster003.autojs6.plugin.three.tally.sheet.explorer

import android.os.Binder
import android.os.Bundle
import android.os.IBinder
import android.os.ParcelFileDescriptor
import org.autojs.plugin.explorer.api.ExplorerActionHostSessionKeys
import org.autojs.plugin.explorer.api.ExplorerActionHostSessionValues
import org.autojs.plugin.explorer.api.IExplorerActionHostSession
import java.io.File

/**
 * A host session over a local folder: a name is reserved until it is committed or aborted, `OUTPUT_CONFLICT_FAIL`
 * refuses a taken or reserved name with the host's message, `OUTPUT_CONFLICT_AUTO_RENAME` numbers it as `name (2)`,
 * the written bytes stay in [staging] until a commit moves them into [folder], and `openPendingOutput` gives them back
 * read-only before that (counted in [pendingReads], refused with [refusePendingReads]). [binder] passes it to the tool
 * screen in process.
 * zh-CN: 基于本地文件夹的宿主会话: 名称在提交或放弃之前保持预留, `OUTPUT_CONFLICT_FAIL` 以宿主的消息拒绝已占用或已预留的名称,
 * `OUTPUT_CONFLICT_AUTO_RENAME` 按 `名称 (2)` 编号, 写入的字节留在 [staging], 提交时才移入 [folder]; 提交之前 `openPendingOutput` 以只读
 * 方式交回它们 (计入 [pendingReads], [refusePendingReads] 时拒绝). [binder] 用于在进程内把它交给工具界面.
 */
internal class FolderHostSession(private val folder: File, val staging: File) : IExplorerActionHostSession.Default() {

    private class Pending(val name: String, val file: File)

    private val pending = LinkedHashMap<String, Pending>()

    private val prepared = HashMap<String, List<String>>()

    private var next = 0

    @Volatile
    var refused = 0

    @Volatile
    var aborted = 0

    @Volatile
    var batches = 0

    @Volatile
    var pendingReads = 0

    @Volatile
    var refuseCommits = false

    @Volatile
    var refusePendingReads = false

    @Volatile
    var closed = false

    /** This session as the tool screen gets it from the host (`HOST_SESSION`). zh-CN: 工具界面从宿主得到的本会话 (`HOST_SESSION`). */
    fun binder(): IBinder = Binder().apply { attachInterface(this@FolderHostSession, IExplorerActionHostSession.DESCRIPTOR) }

    override fun prepareOutput(displayName: String?, mimeType: String?, conflictPolicy: Int): Bundle = prepare(displayName!!, conflictPolicy, tree = false)

    override fun prepareOutputTree(displayName: String?, conflictPolicy: Int): Bundle = prepare(displayName!!, conflictPolicy, tree = true)

    override fun openOutput(transactionId: String?): ParcelFileDescriptor = write(pending(transactionId).file)

    override fun openPendingOutput(transactionId: String?): ParcelFileDescriptor {
        if (refusePendingReads) throw IllegalStateException(READ_REFUSED)
        val file = pending(transactionId).file
        pendingReads++
        return ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY)
    }

    override fun openOutputFile(transactionId: String?, relativePath: String?): ParcelFileDescriptor =
        write(File(pending(transactionId).file, relativePath!!).apply { parentFile?.mkdirs() })

    @Synchronized
    override fun commitOutput(transactionId: String?): Bundle {
        if (refuseCommits) throw IllegalStateException(FULL)
        val output = pending.remove(transactionId) ?: throw IllegalStateException("Unknown output $transactionId")
        val target = File(folder, output.name)
        check(output.file.renameTo(target)) { "could not move ${output.name}" }
        return Bundle().apply {
            putString(ExplorerActionHostSessionKeys.OUTPUT_TRANSACTION_ID, transactionId)
            putString(ExplorerActionHostSessionKeys.OUTPUT_DISPLAY_NAME, output.name)
            putString(ExplorerActionHostSessionKeys.OUTPUT_DISPLAY_PATH, target.absolutePath)
        }
    }

    @Synchronized
    override fun abortOutput(transactionId: String?) {
        aborted++
        pending.remove(transactionId)?.file?.deleteRecursively()
    }

    @Synchronized
    override fun prepareOutputBatch(transactionIds: MutableList<String>?): Bundle {
        val id = "batch-${++next}"
        prepared[id] = transactionIds.orEmpty().toList().onEach { pending(it) }
        return Bundle().apply { putString(ExplorerActionHostSessionKeys.OUTPUT_BATCH_ID, id) }
    }

    @Synchronized
    override fun commitOutputBatch(batchId: String?): Bundle {
        val ids = prepared.remove(batchId) ?: throw IllegalStateException("Unknown batch $batchId")
        batches++
        return Bundle().apply { putParcelableArrayList(ExplorerActionHostSessionKeys.OUTPUTS, ArrayList(ids.map(::commitOutput))) }
    }

    @Synchronized
    override fun abortOutputBatch(batchId: String?) {
        prepared.remove(batchId)
    }

    override fun attachClient(client: IBinder?) = Unit

    override fun close() {
        closed = true
    }

    @Synchronized
    private fun prepare(name: String, policy: Int, tree: Boolean): Bundle {
        var actual = name
        if (taken(name)) {
            if (policy == ExplorerActionHostSessionValues.OUTPUT_CONFLICT_FAIL) {
                refused++
                throw IllegalStateException(if (File(folder, name).exists()) "Output $name already exists" else "Output $name is already reserved")
            }
            val dot = name.lastIndexOf('.').takeIf { it > 0 && !tree } ?: name.length
            actual = generateSequence(2) { it + 1 }.map { "${name.substring(0, dot)} ($it)${name.substring(dot)}" }.first { !taken(it) }
        }
        val id = "output-${++next}"
        val file = File(staging, id).also { if (tree) it.mkdirs() }
        pending[id] = Pending(actual, file)
        return Bundle().apply {
            putString(ExplorerActionHostSessionKeys.OUTPUT_TRANSACTION_ID, id)
            putString(ExplorerActionHostSessionKeys.OUTPUT_DISPLAY_NAME, actual)
        }
    }

    private fun taken(name: String) = File(folder, name).exists() || pending.values.any { it.name == name }

    @Synchronized
    private fun pending(id: String?): Pending = pending[id] ?: throw IllegalStateException("Unknown output $id")

    private fun write(file: File): ParcelFileDescriptor =
        ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_WRITE_ONLY or ParcelFileDescriptor.MODE_CREATE or ParcelFileDescriptor.MODE_TRUNCATE)

    companion object {

        /** The message of a refused commit. zh-CN: 提交被拒时的消息. */
        const val FULL = "The folder is full"

        /** The message of a refused `openPendingOutput`. zh-CN: `openPendingOutput` 被拒时的消息. */
        const val READ_REFUSED = "The output cannot be read back"

    }

}
