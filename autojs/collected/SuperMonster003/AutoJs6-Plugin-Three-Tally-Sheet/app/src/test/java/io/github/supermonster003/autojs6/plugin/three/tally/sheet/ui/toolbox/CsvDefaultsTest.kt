package io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.EncodingDetector
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.nio.charset.Charset

/**
 * The read encoding of the settings is the fallback of the csv detector (roadmap D121, P4.1, appendix D Q42 (b), Q74):
 * changing the setting changes the encoding a short csv without a clear encoding is read with, at once; a name the
 * runtime does not know falls back to GB18030; a csv whose encoding is clear is never affected. The device test of the
 * settings checks the same through the real preferences.
 * zh-CN: 设置中的读取编码是 csv 探测器的回落编码 (路线图 D121, P4.1, 附录 D Q42 (b), Q74): 修改设置即时改变编码不明确的短 csv 的读取编码;
 * 运行时不认识的名称回落 GB18030; 编码明确的 csv 不受影响. 设置的设备测试经真实的偏好设置检查同一件事.
 */
class CsvDefaultsTest {

    private val short = "名称,数量\n苹果,12\n香蕉,300\n".toByteArray(Charset.forName("GB18030"))

    @Test
    fun `changing the setting changes the fallback encoding`() {
        val replaced = EncodingDetector.defaultEncoding
        try {
            var setting = ToolboxPreferences.DEFAULT_READ_ENCODING
            CsvDefaults.connect { setting }
            assertEquals("GB18030", detect())
            setting = "Big5"
            assertEquals("Big5", detect())
            setting = "Shift_JIS"
            assertEquals("Shift_JIS", detect())
            setting = "no-such-encoding"
            assertEquals("an unknown name falls back to GB18030", "GB18030", detect())
            setting = "Big5"
            val utf8 = "名称,数量\n".toByteArray(Charsets.UTF_8)
            assertEquals("a clear encoding is not replaced", "UTF-8", EncodingDetector.detect(utf8, utf8.size, complete = true).name)
        } finally {
            EncodingDetector.defaultEncoding = replaced
        }
    }

    @Test
    fun `every offered encoding is known to the runtime and both defaults are offered`() {
        assertTrue(ToolboxPreferences.DEFAULT_READ_ENCODING in ToolboxPreferences.ENCODINGS)
        assertTrue(ToolboxPreferences.DEFAULT_WRITE_ENCODING in ToolboxPreferences.ENCODINGS)
        assertEquals(9, ToolboxPreferences.ENCODINGS.size)
        ToolboxPreferences.ENCODINGS.forEach { assertTrue(it, Charset.isSupported(it)) }
    }

    private fun detect(): String {
        val detected = EncodingDetector.detect(short, short.size, complete = true)
        assertEquals(EncodingDetector.CONFIDENCE_FALLBACK, detected.confidence, 0.0)
        return detected.name
    }

}
