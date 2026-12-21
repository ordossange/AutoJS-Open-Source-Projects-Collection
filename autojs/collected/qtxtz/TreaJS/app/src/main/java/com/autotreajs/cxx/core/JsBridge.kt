package com.autotreajs.cxx.core

/**
 * JsBridge - 静态工具集
 *
 * 历史职责：作为 WebView 与 Kotlin 的双向通信桥 (@JavascriptInterface)。
 * 当前架构下，编辑器 WebView 使用的是 EditorScreen 内联的 `TreaJsNative` 匿名对象，
 * 而 Node.js 引擎只用到本文件的 [jsonEncode] 工具方法。
 *
 * 因此原 class 的实例方法已全部删除，避免被误以为在运行；保留静态工具以供 JNI 桥使用。
 */
object JsBridge {

    /**
     * 统一的 JSON 序列化方法。
     * 支持 Map, List, Number, Boolean, String, null 和嵌套结构。
     */
    fun jsonEncode(obj: Any?): String {
        val sb = StringBuilder()
        encodeValue(obj, sb)
        return sb.toString()
    }

    private fun encodeValue(value: Any?, sb: StringBuilder) {
        when (value) {
            null -> sb.append("null")
            is String -> {
                sb.append("\"")
                value.forEach { c ->
                    when (c) {
                        '"' -> sb.append("\\\"")
                        '\\' -> sb.append("\\\\")
                        '\n' -> sb.append("\\n")
                        '\r' -> sb.append("\\r")
                        '\t' -> sb.append("\\t")
                        '\b' -> sb.append("\\b")
                        else -> sb.append(c)
                    }
                }
                sb.append("\"")
            }
            is Number -> sb.append(value)
            is Boolean -> sb.append(value)
            is Map<*, *> -> {
                sb.append("{")
                var first = true
                for ((k, v) in value) {
                    if (!first) sb.append(",")
                    encodeValue(k.toString(), sb)
                    sb.append(":")
                    encodeValue(v, sb)
                    first = false
                }
                sb.append("}")
            }
            is List<*> -> {
                sb.append("[")
                var first = true
                for (item in value) {
                    if (!first) sb.append(",")
                    encodeValue(item, sb)
                    first = false
                }
                sb.append("]")
            }
            is Iterable<*> -> {
                sb.append("[")
                var first = true
                for (item in value) {
                    if (!first) sb.append(",")
                    encodeValue(item, sb)
                    first = false
                }
                sb.append("]")
            }
            else -> sb.append("\"${value}\"")
        }
    }
}
