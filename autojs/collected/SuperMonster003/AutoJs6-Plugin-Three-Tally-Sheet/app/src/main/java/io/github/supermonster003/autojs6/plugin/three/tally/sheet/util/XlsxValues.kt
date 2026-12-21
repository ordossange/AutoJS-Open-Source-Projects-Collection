package io.github.supermonster003.autojs6.plugin.three.tally.sheet.util

/**
 * Read-only view of a request: a `Bundle` on the device ([XlsxBundles.values]) or a plain map in JVM tests, so the
 * validation in [XlsxOptions] runs without Android.
 * zh-CN: 请求的只读视图: 设备上是 `Bundle` ([XlsxBundles.values]), JVM 测试中是普通 Map, 使 [XlsxOptions] 的校验不依赖
 * Android.
 */
interface XlsxValues {

    val keys: Set<String>

    operator fun get(key: String): Any?

    fun contains(key: String): Boolean = key in keys

}

class MapValues(private val map: Map<String, Any?>) : XlsxValues {

    override val keys: Set<String> get() = map.keys

    override fun get(key: String): Any? = map[key]

}
