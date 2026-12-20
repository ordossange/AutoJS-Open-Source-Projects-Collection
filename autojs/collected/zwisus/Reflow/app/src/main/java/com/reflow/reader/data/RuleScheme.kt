package com.reflow.reader.data

enum class RuleMode(val label: String) {
    REGEX("正则"),
    PLAIN("普通"),
}

data class RuleScheme(
    val id: String,
    val name: String,
    val pattern: String,
    val replacement: String,
    val mode: RuleMode,
)
