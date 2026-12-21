package io.github.supermonster003.autojs6.plugin.three.tally.sheet.util

import org.autojs.plugin.xlsx.api.XlsxErrorCodes

/**
 * A failure carrying one of the plugin-side `XlsxErrorCodes` (host contract "Errors"). Inside the plugin it travels as
 * a checked exception; at the Binder boundary [toBinderException] turns it into one of the three exception types
 * Binder carries, with the message `CODE: detail` that the host decodes with `XlsxErrorCodes.decode`.
 * zh-CN: 携带插件侧 `XlsxErrorCodes` 之一的失败 (宿主契约 "Errors" 一节). 插件内部以受检异常传递; 在 Binder 边界由
 * [toBinderException] 转为 Binder 能携带的三种异常之一, 消息为 `CODE: detail`, 宿主用 `XlsxErrorCodes.decode` 解出错误码.
 */
class XlsxFailure(val code: String, val detail: String? = null, cause: Throwable? = null) : Exception(XlsxErrorCodes.encode(code, detail), cause) {

    /** The sheet the failure is about (`errorSheet`), if any. zh-CN: 失败涉及的工作表 (`errorSheet`). */
    var sheet: String? = null

    /** The cell or range the failure is about (`errorRef`), if any. zh-CN: 失败涉及的单元格或范围 (`errorRef`). */
    var ref: String? = null

    /**
     * In a `LIMIT_EXCEEDED` of a render, the largest `scale` at which it fits (`maxScale`, roadmap D252), if any.
     * zh-CN: 渲染的 `LIMIT_EXCEEDED` 中可容纳的最大 `scale` (`maxScale`, 路线图 D252), 如有.
     */
    var maxScale: Double? = null

    init {
        require(code !in XlsxErrorCodes.HOST_ONLY) { "Host-only XLSX error code: $code" }
    }

    fun at(sheet: String?, ref: String? = null): XlsxFailure = apply {
        this.sheet = sheet
        this.ref = ref
    }

    fun toBinderException(): RuntimeException {
        val text = message.orEmpty()
        return when (code) {
            XlsxErrorCodes.STORAGE_PERMISSION_DENIED -> SecurityException(text)
            XlsxErrorCodes.INVALID_ARGUMENT, XlsxErrorCodes.RANGE_INVALID -> IllegalArgumentException(text)
            else -> IllegalStateException(text)
        }
    }

    companion object {

        fun invalid(detail: String) = XlsxFailure(XlsxErrorCodes.INVALID_ARGUMENT, detail)

        fun rangeInvalid(detail: String) = XlsxFailure(XlsxErrorCodes.RANGE_INVALID, detail)

        fun limitExceeded(detail: String) = XlsxFailure(XlsxErrorCodes.LIMIT_EXCEEDED, detail)

        fun unsupported(detail: String) = XlsxFailure(XlsxErrorCodes.UNSUPPORTED, detail)

        fun internal(detail: String, cause: Throwable? = null) = XlsxFailure(XlsxErrorCodes.INTERNAL, detail, cause)

        fun io(detail: String, cause: Throwable? = null) = XlsxFailure(XlsxErrorCodes.IO_ERROR, detail, cause)

        fun sessionClosed(detail: String) = XlsxFailure(XlsxErrorCodes.SESSION_CLOSED, detail)

        fun cancelled(detail: String) = XlsxFailure(XlsxErrorCodes.CANCELLED, detail)

        fun sheetNotFound(detail: String) = XlsxFailure(XlsxErrorCodes.SHEET_NOT_FOUND, detail)

        fun invalidFile(detail: String, cause: Throwable? = null) = XlsxFailure(XlsxErrorCodes.INVALID_FILE, detail, cause)

        fun unsupportedFormat(detail: String) = XlsxFailure(XlsxErrorCodes.UNSUPPORTED_FORMAT, detail)

        fun readOnly(detail: String) = XlsxFailure(XlsxErrorCodes.READ_ONLY, detail)

        /**
         * Any throwable as a failure: failures stay, out of memory is `LIMIT_EXCEEDED`, a broken stream `IO_ERROR`,
         * the rest `INTERNAL`.
         * zh-CN: 把任意异常转为失败: 失败原样, 内存不足为 `LIMIT_EXCEEDED`, 流错误为 `IO_ERROR`, 其余为 `INTERNAL`.
         */
        fun of(error: Throwable): XlsxFailure = when (error) {
            is XlsxFailure -> error
            is OutOfMemoryError -> limitExceeded("out of memory; open the workbook with mode 'stream' or read fewer rows")
            is java.io.IOException -> io(error.message ?: error.javaClass.simpleName, error)
            else -> internal(error.javaClass.simpleName + (error.message?.let { ": $it" } ?: ""), error)
        }

    }

}
