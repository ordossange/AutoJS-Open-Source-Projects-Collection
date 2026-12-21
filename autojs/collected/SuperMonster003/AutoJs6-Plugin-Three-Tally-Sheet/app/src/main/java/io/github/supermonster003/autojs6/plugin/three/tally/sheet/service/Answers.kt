package io.github.supermonster003.autojs6.plugin.three.tally.sheet.service

import android.os.Bundle
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxBundles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import java.nio.charset.StandardCharsets

/**
 * The answer forms of the contract (host contract "Conventions" / "Errors"): every Bundle answer carries
 * `contractVersion` (the request's when it is supported, otherwise the plugin's, so the host can read the error); a
 * failed Bundle answer carries `errorCode`, `errorMessage` (the detail, at most `MAX_ERROR_MESSAGE_BYTES` of UTF-8),
 * `errorCause` for internal and I/O failures, and `errorSheet` / `errorRef` when known. Calls that do not answer a
 * Bundle throw one of the Binder exception types with the message `CODE: detail` ([rethrow]).
 * zh-CN: 契约的应答形式 (宿主契约 "Conventions" / "Errors"): 每个 Bundle 应答都带 `contractVersion` (请求的版本受支持时用它, 否则用
 * 插件的版本, 以便宿主读取错误); 失败的 Bundle 应答带 `errorCode`, `errorMessage` (详情, UTF-8 至多 `MAX_ERROR_MESSAGE_BYTES`),
 * 内部与 I/O 失败带 `errorCause`, 已知时带 `errorSheet` / `errorRef`. 不以 Bundle 应答的调用抛出 Binder 异常之一, 消息为
 * `CODE: detail` ([rethrow]).
 */
internal object Answers {

    /** The version an answer to [request] carries. zh-CN: 对 [request] 的应答所带的版本. */
    fun versionOf(request: Bundle?): Int {
        val raw = runCatching { request?.getInt(XlsxContract.KEY_CONTRACT_VERSION, 0) ?: 0 }.getOrDefault(0)
        return if (XlsxContract.supportsContractVersion(raw)) raw else ThreeTallySheetContract.CONTRACT_VERSION
    }

    fun success(version: Int): Bundle = Bundle().apply { putInt(XlsxContract.KEY_CONTRACT_VERSION, version) }

    fun failure(version: Int, error: Throwable): Bundle {
        val failure = XlsxFailure.of(error)
        return Bundle().apply {
            putInt(XlsxContract.KEY_CONTRACT_VERSION, version)
            putString(XlsxContract.KEY_ERROR_CODE, failure.code)
            putString(XlsxContract.KEY_ERROR_MESSAGE, clip(failure.detail?.takeIf { it.isNotEmpty() } ?: failure.code))
            val cause = failure.cause
            if (cause != null && (failure.code == XlsxErrorCodes.INTERNAL || failure.code == XlsxErrorCodes.IO_ERROR)) {
                putString(XlsxContract.KEY_ERROR_CAUSE, clip(cause.javaClass.name + (cause.message?.let { ": $it" } ?: "")))
            }
            failure.sheet?.let { putString(XlsxContract.KEY_ERROR_SHEET, it) }
            failure.ref?.let { putString(XlsxContract.KEY_ERROR_REF, it) }
            failure.maxScale?.let { putDouble(XlsxContract.KEY_MAX_SCALE, it) }
        }
    }

    /**
     * Runs a Bundle call: checks the request size and version, then answers [block]'s Bundle with `contractVersion`, or
     * the failure Bundle. A `SecurityException` is not an answer and propagates.
     * zh-CN: 执行一个 Bundle 调用: 检查请求大小与版本, 然后返回带 `contractVersion` 的 [block] 结果, 或失败 Bundle.
     * `SecurityException` 不是应答, 照常抛出.
     */
    inline fun answer(request: Bundle?, block: (options: XlsxOptions, answer: Bundle) -> Unit): Bundle {
        val version = versionOf(request)
        return try {
            XlsxBundles.checkRequestSize(request)
            val options = XlsxBundles.options(request)
            options.contractVersion()
            success(version).also { block(options, it) }
        } catch (e: SecurityException) {
            throw e
        } catch (e: Throwable) {
            failure(version, e)
        }
    }

    /**
     * The Binder form of a failure of a call that answers no Bundle.
     * zh-CN: 不以 Bundle 应答的调用的失败的 Binder 形式.
     */
    fun rethrow(error: Throwable): RuntimeException = when (error) {
        is SecurityException -> error
        else -> XlsxFailure.of(error).let { failure ->
            val detail = failure.detail?.let(::clip)
            if (detail == failure.detail) failure.toBinderException() else XlsxFailure(failure.code, detail).toBinderException()
        }
    }

    /** At most `MAX_ERROR_MESSAGE_BYTES` of UTF-8, cut at a character boundary. zh-CN: UTF-8 至多 `MAX_ERROR_MESSAGE_BYTES`, 在字符边界截断. */
    fun clip(text: String): String {
        val limit = XlsxContract.MAX_ERROR_MESSAGE_BYTES
        if (text.length * 3 <= limit || text.toByteArray(StandardCharsets.UTF_8).size <= limit) return text
        var bytes = 0
        var end = 0
        while (end < text.length) {
            val codePoint = text.codePointAt(end)
            val size = when {
                codePoint < 0x80 -> 1
                codePoint < 0x800 -> 2
                codePoint < 0x10000 -> 3
                else -> 4
            }
            if (bytes + size > limit) break
            bytes += size
            end += Character.charCount(codePoint)
        }
        return text.substring(0, end)
    }

}
