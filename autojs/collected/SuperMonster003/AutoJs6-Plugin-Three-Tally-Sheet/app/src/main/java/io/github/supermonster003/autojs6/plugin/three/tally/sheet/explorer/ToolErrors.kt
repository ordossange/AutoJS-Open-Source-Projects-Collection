package io.github.supermonster003.autojs6.plugin.three.tally.sheet.explorer

import android.os.RemoteException
import androidx.annotation.StringRes
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.autojs.plugin.xlsx.api.XlsxErrorCodes

/**
 * Why a tool stopped, for the tool screen: a localized [message] and, when there is one, the engine error [code] with
 * its English [detail] for the details line. [args] fill the placeholders of [message].
 * zh-CN: 工具停止的原因, 供工具界面显示: 本地化的 [message], 以及 (如有) 引擎错误码 [code] 与英文 [detail], 显示在详情行. [args] 填入
 * [message] 的占位符.
 */
internal class ToolFailure(
    @param:StringRes val message: Int,
    val code: String? = null,
    val detail: String? = null,
    val args: List<Any> = emptyList(),
) {

    /** The details line: `CODE: detail`, the code alone or the detail alone. zh-CN: 详情行: `CODE: detail`, 只有错误码或只有说明. */
    val details: String?
        get() = when {
            code != null && !detail.isNullOrBlank() -> "$code: $detail"
            code != null -> code
            !detail.isNullOrBlank() -> detail
            else -> null
        }

    companion object {

        /**
         * The failure of [error]: a refused host call keeps the host's text, a gone host says so, an engine failure is
         * told by its code (`XlsxFailure.of` turns other throwables into `IO_ERROR`, `LIMIT_EXCEEDED` or `INTERNAL`).
         * zh-CN: [error] 对应的失败: 宿主拒绝调用时保留宿主原文, 宿主断开时如实说明, 引擎失败按错误码区分 (其他异常经 `XlsxFailure.of` 转为
         * `IO_ERROR`, `LIMIT_EXCEEDED` 或 `INTERNAL`).
         */
        fun of(error: Throwable): ToolFailure = when (error) {
            is OutputFailure -> ToolFailure(R.string.explorer_error_output, detail = error.message)
            is RemoteException -> ToolFailure(R.string.explorer_error_host_gone, detail = error.javaClass.simpleName)
            else -> XlsxFailure.of(error).let { failure -> ToolFailure(messageOf(failure.code), failure.code, failure.detail) }
        }

        @StringRes
        fun messageOf(code: String): Int = when (code) {
            XlsxErrorCodes.INVALID_FILE -> R.string.explorer_error_invalid_file
            XlsxErrorCodes.UNSUPPORTED_FORMAT -> R.string.explorer_error_unsupported_format
            XlsxErrorCodes.PASSWORD_REQUIRED -> R.string.explorer_error_password_required
            XlsxErrorCodes.WRONG_PASSWORD -> R.string.explorer_error_wrong_password
            XlsxErrorCodes.LIMIT_EXCEEDED -> R.string.explorer_error_too_large
            XlsxErrorCodes.CANCELLED -> R.string.explorer_error_cancelled
            XlsxErrorCodes.IO_ERROR -> R.string.explorer_error_io
            XlsxErrorCodes.UNSUPPORTED -> R.string.explorer_error_unsupported
            XlsxErrorCodes.INVALID_ARGUMENT -> R.string.explorer_error_invalid_options
            XlsxErrorCodes.SHEET_NOT_FOUND -> R.string.explorer_error_sheet_not_found
            XlsxErrorCodes.FILE_NOT_FOUND -> R.string.explorer_error_read
            else -> R.string.explorer_error_internal
        }

    }

}
