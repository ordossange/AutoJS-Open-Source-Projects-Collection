package io.github.supermonster003.autojs6.plugin.three.tally.sheet.util

import android.os.Bundle
import android.os.Parcel
import org.autojs.plugin.xlsx.api.XlsxContract

/**
 * Bundle side of the request model (roadmap D30): [values] / [options] wrap a request for [XlsxOptions], [toBundle]
 * builds answers from plain values, and [checkRequestSize] enforces `MAX_OPTIONS_BYTES`, measured as a parcel like
 * the host does (host contract "Conventions").
 * zh-CN: 请求模型的 Bundle 一侧 (路线图 D30): [values] / [options] 把请求包装给 [XlsxOptions], [toBundle] 用普通值构造答复,
 * [checkRequestSize] 按与宿主相同的 Parcel 大小度量执行 `MAX_OPTIONS_BYTES` (宿主契约 "Conventions").
 */
object XlsxBundles {

    fun values(bundle: Bundle?): XlsxValues = BundleValues(bundle)

    fun options(bundle: Bundle?): XlsxOptions = XlsxOptions(values(bundle))

    fun toBundle(map: Map<String, Any?>): Bundle = Bundle(map.size).apply {
        for ((key, value) in map) {
            when (value) {
                null -> Unit
                is Int -> putInt(key, value)
                is Long -> putLong(key, value)
                is Boolean -> putBoolean(key, value)
                is Double -> putDouble(key, value)
                is Float -> putFloat(key, value)
                is String -> putString(key, value)
                is IntArray -> putIntArray(key, value)
                is LongArray -> putLongArray(key, value)
                is FloatArray -> putFloatArray(key, value)
                is DoubleArray -> putDoubleArray(key, value)
                is BooleanArray -> putBooleanArray(key, value)
                is Bundle -> putBundle(key, value)
                is Map<*, *> -> putBundle(key, toBundle(value.entries.associate { (k, v) -> k.toString() to v }))
                is Array<*> -> {
                    require(value.isArrayOf<String>()) { "$key: only String arrays are supported" }
                    @Suppress("UNCHECKED_CAST")
                    putStringArray(key, value as Array<String?>)
                }
                else -> throw IllegalArgumentException("$key: unsupported answer value ${value::class.java.name}")
            }
        }
    }

    fun parcelSize(bundle: Bundle): Int {
        val parcel = Parcel.obtain()
        return try {
            parcel.writeBundle(bundle)
            parcel.dataSize()
        } finally {
            parcel.recycle()
        }
    }

    fun checkRequestSize(bundle: Bundle?) {
        bundle ?: return
        val size = parcelSize(bundle)
        if (size > XlsxContract.MAX_OPTIONS_BYTES) {
            throw XlsxFailure.limitExceeded("request of $size bytes exceeds ${XlsxContract.MAX_OPTIONS_BYTES}")
        }
    }

    private class BundleValues(private val bundle: Bundle?) : XlsxValues {

        override val keys: Set<String> get() = bundle?.keySet().orEmpty()

        // The typed getters need the expected type up front; validation reads the raw value to report a wrong type.
        // zh-CN: 类型化的读取方法要求事先知道类型; 校验读取原始值, 以便报告类型错误.
        @Suppress("DEPRECATION")
        override fun get(key: String): Any? = bundle?.get(key)

    }

}
