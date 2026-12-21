package com.securitycenter.systemhelper.ui.settings

data class ReleaseHistoryItem(
    val version: String,
    val date: String,
    val lines: List<String>,
    var expanded: Boolean = false,
)