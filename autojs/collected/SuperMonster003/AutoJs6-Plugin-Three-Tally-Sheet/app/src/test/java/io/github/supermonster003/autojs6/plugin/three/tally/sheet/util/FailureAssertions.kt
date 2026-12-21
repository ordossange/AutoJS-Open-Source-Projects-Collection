package io.github.supermonster003.autojs6.plugin.three.tally.sheet.util

import org.junit.Assert.assertEquals
import org.junit.Assert.fail

/**
 * Runs [block] and answers the [XlsxFailure] it throws, asserting its error code.
 * zh-CN: 运行 [block], 断言其抛出的 [XlsxFailure] 的错误码并返回该失败.
 */
internal inline fun expectFailure(code: String, block: () -> Any?): XlsxFailure {
    val result = try {
        block()
    } catch (e: XlsxFailure) {
        assertEquals("unexpected code in \"${e.message}\"", code, e.code)
        return e
    }
    fail("expected $code, got $result")
    throw AssertionError()
}
