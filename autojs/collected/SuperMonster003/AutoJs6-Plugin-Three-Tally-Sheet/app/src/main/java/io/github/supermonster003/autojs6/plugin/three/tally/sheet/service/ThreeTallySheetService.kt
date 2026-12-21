package io.github.supermonster003.autojs6.plugin.three.tally.sheet.service

import android.app.Service
import android.content.Intent
import android.os.Binder
import android.os.Bundle
import android.os.IBinder
import android.os.ParcelFileDescriptor
import android.system.Os
import android.system.OsConstants
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.BuildConfig
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.HostToken
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.StreamingWriter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxBundles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.session.SessionFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.session.SessionOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.session.ViewerSession
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.session.ViewerSessionBinder
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.session.ViewerSessions
import org.autojs.plugin.common.api.PluginInfo
import org.autojs.plugin.xlsx.api.IXlsxPlugin
import org.autojs.plugin.xlsx.api.IXlsxProgressCallback
import org.autojs.plugin.xlsx.api.IXlsxViewerCallback
import org.autojs.plugin.xlsx.api.IXlsxViewerSession
import org.autojs.plugin.xlsx.api.IXlsxWorkbook
import org.autojs.plugin.xlsx.api.IXlsxWriter
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.util.Collections

/**
 * Answers `org.autojs.plugin.XLSX` (category `xlsx`), guarded by `org.autojs.permission.PLUGIN` and [CallerGuard]
 * (roadmap P2.1). `open` copies the host's descriptor into `cache/xlsx/<token>/` and answers a [WorkbookBinder]; `create`
 * answers a [WorkbookBinder] over an empty in-memory workbook (roadmap P2.3); `createWriter` answers a [WriterBinder]
 * (roadmap P2.3); `run` starts the operations of [RunOps]; `openViewer` starts a [ViewerSession] the viewer Activity
 * claims (roadmap P3.4). The handles, operations and worker pool live in the process-wide [TallyEngine], shared with
 * [ThreeTallySheetPackagedService]; unbinding closes the handles and cancels the operations of the hosts that used
 * this entry, and detaches their viewer session, which stays on screen. The host owns the descriptors it passes; the copies this process receives are closed before the call
 * returns.
 * zh-CN: 响应 `org.autojs.plugin.XLSX` (category `xlsx`), 受 `org.autojs.permission.PLUGIN` 与 [CallerGuard] 保护 (路线图 P2.1).
 * `open` 把宿主的描述符复制到 `cache/xlsx/<token>/` 并返回 [WorkbookBinder]; `create` 返回基于空的内存工作簿的 [WorkbookBinder]
 * (路线图 P2.3); `createWriter` 返回 [WriterBinder] (路线图 P2.3); `run` 启动 [RunOps] 的操作; `openViewer` 启动由查看器 Activity
 * 认领的 [ViewerSession] (路线图 P3.4). 句柄, 操作与工作池位于进程级的 [TallyEngine], 与
 * [ThreeTallySheetPackagedService] 共用; 解除绑定时关闭经本入口使用过的宿主的句柄并取消其操作, 并断开其查看器会话 (查看器留在
 * 屏幕上). 描述符归宿主所有; 本进程收到的
 * 副本在调用返回前关闭.
 */
open class ThreeTallySheetService : Service() {

    /** True for the packaged entry (roadmap Q20 (b)). zh-CN: 打包入口为 true (路线图 Q20 (b)). */
    protected open val packagedEntry: Boolean = false

    private val engine: TallyEngine by lazy { TallyEngine.get(this) }

    private val guard: CallerGuard by lazy { CallerGuard(this, allowOwnUid = BuildConfig.DEBUG, packaged = packagedEntry) }

    private val runOps: RunOps by lazy { RunOps(engine) }

    /** Tokens that called through this entry since the last bind. zh-CN: 自上次绑定以来经本入口调用过的令牌. */
    private val tokens: MutableSet<String> = Collections.synchronizedSet(LinkedHashSet())

    private fun callerToken(): String = HostToken.of(Binder.getCallingUid(), Binder.getCallingPid(), packagedEntry).also { tokens += it }

    private val binder = object : IXlsxPlugin.Stub() {

        override fun getInfo(): PluginInfo {
            guard.check()
            return pluginRuntimeFields().toPluginInfo()
        }

        override fun getCapabilities(): Bundle {
            guard.check()
            return pluginRuntimeFields().capabilities().apply {
                putInt(XlsxContract.KEY_CONTRACT_VERSION, ThreeTallySheetContract.CONTRACT_VERSION)
            }
        }

        override fun open(source: ParcelFileDescriptor?, options: Bundle?): IXlsxWorkbook {
            try {
                val owner = guard.forCaller()
                val token = callerToken()
                return openWorkbook(token, owner, source, options)
            } catch (e: Throwable) {
                throw Answers.rethrow(e)
            } finally {
                source.closeQuietly()
            }
        }

        override fun create(options: Bundle?): IXlsxWorkbook {
            try {
                val owner = guard.forCaller()
                return createWorkbook(callerToken(), owner, options)
            } catch (e: Throwable) {
                throw Answers.rethrow(e)
            }
        }

        override fun createWriter(output: ParcelFileDescriptor?, options: Bundle?): IXlsxWriter {
            try {
                val owner = guard.forCaller()
                return openWriter(callerToken(), owner, output, options)
            } catch (e: Throwable) {
                throw Answers.rethrow(e)
            } finally {
                output.closeQuietly()
            }
        }

        override fun run(
            request: Bundle?,
            inputs: Array<out ParcelFileDescriptor?>?,
            outputs: Array<out ParcelFileDescriptor?>?,
            callback: IXlsxProgressCallback?,
        ): Long {
            try {
                guard.check()
            } catch (e: SecurityException) {
                inputs?.forEach { it.closeQuietly() }
                outputs?.forEach { it.closeQuietly() }
                throw e
            }
            return runOps.start(callerToken(), request, inputs, outputs, callback)
        }

        override fun cancel(opId: Long) {
            guard.check()
            engine.ops.cancel(opId, callerToken())
        }

        override fun openViewer(source: ParcelFileDescriptor?, options: Bundle?, callback: IXlsxViewerCallback?): IXlsxViewerSession {
            try {
                val owner = guard.forCaller()
                return openSession(callerToken(), owner, source, options, callback)
            } catch (e: Throwable) {
                throw Answers.rethrow(e)
            } finally {
                source.closeQuietly()
            }
        }

    }

    /**
     * Copies [source] into the token's directory without moving the host's offset, opens it and registers the handle.
     * zh-CN: 不移动宿主偏移地把 [source] 复制到令牌目录, 打开并登记句柄.
     */
    private fun openWorkbook(token: String, owner: CallerGuard, source: ParcelFileDescriptor?, options: Bundle?): IXlsxWorkbook {
        XlsxBundles.checkRequestSize(options)
        val opts = XlsxBundles.options(options)
        val version = opts.contractVersion()
        source ?: throw XlsxFailure.invalid("open needs a source descriptor")
        engine.registry.checkCapacity(token)
        val file = File.createTempFile("wb-", ".bin", engine.registry.tempDirectory(token))
        try {
            FileInputStream(source.fileDescriptor).channel.use { input ->
                FileOutputStream(file).channel.use { output ->
                    val size = runCatching { input.size() }.getOrDefault(-1L)
                    var position = 0L
                    while (size < 0 || position < size) {
                        val moved = input.transferTo(position, if (size < 0) COPY_STEP else size - position, output)
                        if (moved <= 0L) break
                        position += moved
                    }
                }
            }
            val book = BookOpener.open(file, BookOpener.Request.of(opts))
            val workbook = WorkbookBinder(engine, token, owner, book, file, version, displayName = opts.string(XlsxContract.KEY_DISPLAY_NAME))
            try {
                engine.registry.register(token, workbook)
            } catch (e: Throwable) {
                workbook.closeHandle()
                throw e
            }
            return workbook
        } catch (e: Throwable) {
            file.delete()
            throw e
        }
    }

    /**
     * An empty in-memory workbook of `format` (default xlsx) with one sheet (roadmap P2.3); `save` writes it out.
     * zh-CN: `format` 格式 (默认 xlsx) 的空内存工作簿, 含一个工作表 (路线图 P2.3); 由 `save` 写出.
     */
    private fun createWorkbook(token: String, owner: CallerGuard, options: Bundle?): IXlsxWorkbook {
        XlsxBundles.checkRequestSize(options)
        val opts = XlsxBundles.options(options)
        val version = opts.contractVersion()
        val format = opts.format() ?: XlsxContract.FORMAT_XLSX
        engine.registry.checkCapacity(token)
        val editor = BookEditor.create(format)
        val workbook = WorkbookBinder(engine, token, owner, editor.view, null, version, editor)
        try {
            engine.registry.register(token, workbook)
        } catch (e: Throwable) {
            workbook.closeHandle()
            throw e
        }
        return workbook
    }

    /**
     * A [WriterBinder] over a duplicate of [output], emptied first (roadmap P2.3, D79).
     * zh-CN: 基于 [output] 副本的 [WriterBinder], 副本先被清空 (路线图 P2.3, D79).
     */
    private fun openWriter(token: String, owner: CallerGuard, output: ParcelFileDescriptor?, options: Bundle?): IXlsxWriter {
        XlsxBundles.checkRequestSize(options)
        val opts = XlsxBundles.options(options)
        val version = opts.contractVersion()
        output ?: throw XlsxFailure.invalid("createWriter needs an output descriptor")
        engine.registry.checkCapacity(token)
        val target = output.dup()
        try {
            runCatching {
                Os.ftruncate(target.fileDescriptor, 0)
                Os.lseek(target.fileDescriptor, 0, OsConstants.SEEK_SET)
            }
            val writer = StreamingWriter.create(opts) { FileOutputStream(target.fileDescriptor) }
            val binder = WriterBinder(engine, token, owner, writer, target, version)
            try {
                engine.registry.register(token, binder)
            } catch (e: Throwable) {
                binder.closeHandle()
                throw e
            }
            return binder
        } catch (e: Throwable) {
            runCatching { target.close() }
            throw e
        }
    }

    /**
     * A viewer session of rows or of a copy of [source] (roadmap P3.4). The file opens before the call returns, so its
     * failures answer `openViewer`; the session replaces the current one and waits `VIEWER_CLAIM_TIMEOUT_MS` for the
     * Activity the host starts. With `replaceToken` (roadmap Q36 (b), D114) it takes over the viewer on screen of that
     * session at once instead, or fails with `SESSION_CLOSED` and changes nothing.
     * zh-CN: 由行或 [source] 的副本组成的查看器会话 (路线图 P3.4). 文件在调用返回前打开, 其失败作为 `openViewer` 的应答; 会话取代当前
     * 会话, 并等待宿主启动的 Activity `VIEWER_CLAIM_TIMEOUT_MS`. 带 `replaceToken` 时 (路线图 Q36 (b), D114) 改为立即接管该会话在屏幕
     * 上的查看器, 否则报 `SESSION_CLOSED` 且不改动任何会话.
     */
    private fun openSession(
        token: String,
        owner: CallerGuard,
        source: ParcelFileDescriptor?,
        options: Bundle?,
        callback: IXlsxViewerCallback?,
    ): IXlsxViewerSession {
        XlsxBundles.checkRequestSize(options)
        val opts = XlsxBundles.options(options)
        val version = opts.contractVersion()
        callback ?: throw XlsxFailure.invalid("openViewer needs a callback")
        val sessionOptions = SessionOptions.of(options, opts, source != null)
        val replace = opts.string(XlsxContract.KEY_REPLACE_TOKEN)
        // Refuse early, before copying the file. zh-CN: 在复制文件之前尽早拒绝.
        if (replace != null && !ViewerSessions.canTakeOver(replace)) throw takeOverRefused()
        val file = source?.let { SessionFiles.open(this, it, opts, sessionOptions.file, sessionOptions) }
        val session = try {
            ViewerSession(token, version, sessionOptions, callback, file)
        } catch (e: Throwable) {
            file?.release()
            throw e
        }
        if (replace == null) {
            ViewerSessions.open(session)
        } else if (!ViewerSessions.takeOver(replace, session)) {
            session.discard()
            throw takeOverRefused()
        }
        return ViewerSessionBinder(applicationContext, owner, session)
    }

    override fun onBind(intent: Intent?): IBinder = binder

    override fun onUnbind(intent: Intent?): Boolean {
        val closing = synchronized(tokens) { tokens.toList().also { tokens.clear() } }
        closing.forEach(engine::closeToken)
        closing.forEach(ViewerSessions::detachHost)
        return false
    }

    internal companion object {

        private const val COPY_STEP = 8L * 1024 * 1024

        private fun takeOverRefused(): XlsxFailure =
            XlsxFailure.sessionClosed("the viewer session to replace is closed or not on screen")

        fun notImplemented(op: String): XlsxFailure =
            XlsxFailure.unsupported(listOf(ThreeTallySheetContract.NOT_IMPLEMENTED, op).filter { it.isNotEmpty() }.joinToString(": "))

        /** The skeleton form, kept for the error code check of the tests. zh-CN: 骨架形式, 供测试核对错误码. */
        fun notImplementedMessage(op: String): String = XlsxErrorCodes.encode(XlsxErrorCodes.UNSUPPORTED, notImplemented(op).detail)

        private fun ParcelFileDescriptor?.closeQuietly() {
            runCatching { this?.close() }
        }

    }

}

/**
 * The packaged-app entry (roadmap Q20 (b), D60): `org.autojs.plugin.XLSX_PACKAGED` behind the normal permission
 * `org.autojs.plugin.xlsx.permission.RUNTIME`; returned handles stay scoped to their caller uid.
 * zh-CN: 打包应用入口 (路线图 Q20 (b), D60): 受普通权限 `org.autojs.plugin.xlsx.permission.RUNTIME` 保护的
 * `org.autojs.plugin.XLSX_PACKAGED`; 返回的句柄限于其调用方 uid.
 */
class ThreeTallySheetPackagedService : ThreeTallySheetService() {

    override val packagedEntry: Boolean = true

}
