package com.autotreajs.cxx.ui.screen

import android.app.AlertDialog
import android.content.Context
import android.widget.EditText
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.autotreajs.cxx.core.TreaJsRuntimeHolder
import com.autotreajs.cxx.ui.theme.AutoColors
import com.autotreajs.cxx.util.LogCollector
import com.autotreajs.cxx.util.PrefUtils
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * 脚本文件数据模型
 */
data class ScriptFile(
    val file: File,
    val name: String,
    val size: Long,
    val lastModified: Long,
    val preview: String
)

/**
 * 首页 - 脚本文件列表
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onOpenEditor: (String) -> Unit,
    onNewScript: () -> Unit
) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    var scriptList by remember { mutableStateOf(emptyList<ScriptFile>()) }
    var searchQuery by remember { mutableStateOf("") }
    var sortMenuExpanded by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(true) }
    val colors = MaterialTheme.colorScheme

    fun applySort(list: List<ScriptFile>, mode: PrefUtils.SortMode): List<ScriptFile> {
        return when (mode) {
            PrefUtils.SortMode.DATE_DESC -> list.sortedByDescending { it.lastModified }
            PrefUtils.SortMode.DATE_ASC -> list.sortedBy { it.lastModified }
            PrefUtils.SortMode.NAME_ASC -> list.sortedBy { it.name.lowercase() }
            PrefUtils.SortMode.NAME_DESC -> list.sortedByDescending { it.name.lowercase() }
            PrefUtils.SortMode.SIZE_DESC -> list.sortedByDescending { it.size }
            PrefUtils.SortMode.SIZE_ASC -> list.sortedBy { it.size }
        }
    }

    val refresh: () -> Unit = {
        scope.launch {
            isLoading = true
            val list = withContext(Dispatchers.IO) {
                val dir = File(PrefUtils.scriptDirPath)
                if (!dir.exists()) dir.mkdirs()
                val files = dir.listFiles { f ->
                    f.isFile && f.name.endsWith(".js", true)
                }?.toList() ?: emptyList()
                files.map { f ->
                    val preview = try {
                        f.readText().take(200).trim()
                    } catch (_: Exception) {
                        ""
                    }
                    ScriptFile(
                        file = f,
                        name = f.name,
                        size = f.length(),
                        lastModified = f.lastModified(),
                        preview = preview
                    )
                }
            }
            scriptList = applySort(list, PrefUtils.sortMode)
            isLoading = false
        }
    }

    LaunchedEffect(Unit) {
        PrefUtils.init(ctx)
        refresh()
    }

    val filteredList = remember(scriptList, searchQuery) {
        if (searchQuery.isBlank()) scriptList
        else scriptList.filter {
            it.name.contains(searchQuery, ignoreCase = true) ||
                    it.preview.contains(searchQuery, ignoreCase = true)
        }
    }

    Scaffold(
        containerColor = colors.background,
        floatingActionButton = {
            FloatingActionButton(
                onClick = onNewScript,
                containerColor = AutoColors.Primary,
                contentColor = Color.White,
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("+", fontSize = 26.sp, fontWeight = FontWeight.Normal)
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            // 搜索栏
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(colors.surface)
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = {
                        Text("搜索脚本...", color = colors.onSurfaceVariant, fontSize = 13.sp)
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(42.dp),
                    singleLine = true,
                    leadingIcon = { Text("\uD83D\uDD0D", fontSize = 14.sp) },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }, modifier = Modifier.size(20.dp)) {
                                Text("\u2715", fontSize = 12.sp, color = colors.onSurfaceVariant)
                            }
                        }
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = colors.onSurface,
                        unfocusedTextColor = colors.onSurface,
                        focusedBorderColor = colors.primary,
                        unfocusedBorderColor = colors.onSurfaceVariant.copy(alpha = 0.25f),
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent
                    ),
                    shape = RoundedCornerShape(10.dp)
                )

                // 排序
                Box {
                    IconButton(onClick = { sortMenuExpanded = true }, modifier = Modifier.size(36.dp)) {
                        Text("\u21C5", fontSize = 16.sp, color = colors.primary)
                    }
                    DropdownMenu(
                        expanded = sortMenuExpanded,
                        onDismissRequest = { sortMenuExpanded = false },
                        containerColor = colors.surface,
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        val sortOptions = listOf(
                            PrefUtils.SortMode.DATE_DESC to "\u2193 最近修改",
                            PrefUtils.SortMode.DATE_ASC to "\u2191 最早修改",
                            PrefUtils.SortMode.NAME_ASC to "\u2191 名称 A-Z",
                            PrefUtils.SortMode.NAME_DESC to "\u2193 名称 Z-A",
                            PrefUtils.SortMode.SIZE_DESC to "\u2193 文件大小",
                            PrefUtils.SortMode.SIZE_ASC to "\u2191 文件大小"
                        )
                        sortOptions.forEach { (mode, label) ->
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        if (PrefUtils.sortMode == mode) "\u2713 $label" else "   $label",
                                        color = if (PrefUtils.sortMode == mode) colors.primary else colors.onSurface,
                                        fontSize = 13.sp
                                    )
                                },
                                onClick = {
                                    PrefUtils.sortMode = mode
                                    sortMenuExpanded = false
                                    scriptList = applySort(scriptList, mode)
                                }
                            )
                        }
                    }
                }

                IconButton(onClick = refresh, modifier = Modifier.size(36.dp)) {
                    Text("\u21BB", fontSize = 16.sp, color = colors.primary)
                }
            }

            // 统计栏
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(colors.surface)
                    .padding(horizontal = 14.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    if (searchQuery.isNotBlank()) "找到 ${filteredList.size}/${scriptList.size} 个"
                    else "${scriptList.size} 个脚本",
                    fontSize = 11.sp,
                    color = colors.onSurfaceVariant
                )
                Spacer(Modifier.weight(1f))
                if (scriptList.isNotEmpty()) {
                    val totalSize = scriptList.sumOf { it.size }
                    Text(
                        formatFileSize(totalSize),
                        fontSize = 11.sp,
                        color = colors.onSurfaceVariant.copy(alpha = 0.7f)
                    )
                }
            }

            // 列表
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f)
            ) {
                when {
                    isLoading -> {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text("\u23F3 加载中...", color = colors.onSurfaceVariant, fontSize = 14.sp)
                        }
                    }
                    filteredList.isEmpty() && searchQuery.isNotBlank() -> {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("\uD83D\uDD0D", fontSize = 40.sp)
                                Spacer(Modifier.height(8.dp))
                                Text("未找到匹配的脚本", color = colors.onSurfaceVariant, fontSize = 14.sp)
                            }
                        }
                    }
                    filteredList.isEmpty() -> {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.padding(24.dp)
                            ) {
                                Text("\uD83D\uDCC4", fontSize = 56.sp)
                                Spacer(Modifier.height(12.dp))
                                Text(
                                    "还没有脚本",
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = colors.onSurface
                                )
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    "点击 + 创建第一个脚本",
                                    fontSize = 13.sp,
                                    color = colors.onSurfaceVariant
                                )
                                Spacer(Modifier.height(18.dp))
                                Button(
                                    onClick = onNewScript,
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = AutoColors.Primary,
                                        contentColor = Color.White
                                    ),
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Text("创建脚本", fontSize = 14.sp)
                                }
                            }
                        }
                    }
                    else -> {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = androidx.compose.foundation.layout.PaddingValues(
                                horizontal = 10.dp,
                                vertical = 8.dp
                            ),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            items(filteredList) { item ->
                                ScriptCard(
                                item = item,
                                onClick = { onOpenEditor(item.file.absolutePath) },
                                onRun = {
                                    scope.launch(Dispatchers.IO) {
                                        runCatching {
                                            val code = item.file.readText()
                                            TreaJsRuntimeHolder.ensureAndExecute(ctx, code, item.file.absolutePath)
                                        }.onSuccess {
                                            android.os.Handler(android.os.Looper.getMainLooper()).post {
                                                android.widget.Toast.makeText(
                                                    ctx, "已启动: ${item.name}",
                                                    android.widget.Toast.LENGTH_SHORT
                                                ).show()
                                            }
                                        }.onFailure { e ->
                                            LogCollector.add(
                                                LogCollector.LogEntry(
                                                    "error",
                                                    "运行 ${item.name} 失败: ${e.message ?: e::class.java.simpleName}"
                                                )
                                            )
                                            android.os.Handler(android.os.Looper.getMainLooper()).post {
                                                android.widget.Toast.makeText(
                                                    ctx, "运行失败: ${e.message}",
                                                    android.widget.Toast.LENGTH_LONG
                                                ).show()
                                            }
                                        }
                                    }
                                },
                                onCopy = {
                                    scope.launch(Dispatchers.IO) {
                                        val result = copyScript(item.file)
                                        withContext(Dispatchers.Main) {
                                            if (result) {
                                                android.widget.Toast.makeText(ctx, "已复制脚本", android.widget.Toast.LENGTH_SHORT).show()
                                                refresh()
                                            } else {
                                                android.widget.Toast.makeText(ctx, "复制失败", android.widget.Toast.LENGTH_SHORT).show()
                                            }
                                        }
                                    }
                                },
                                onDelete = {
                                    confirmDelete(ctx, item.name) {
                                        item.file.delete()
                                        refresh()
                                    }
                                },
                                onRename = {
                                    showRenameDialog(ctx, item) { refresh() }
                                }
                            )
                            }
                        }
                    }
                }
            }
        }
    }
}

/**
 * 单个脚本卡片 - 紧凑现代风格
 */
@Composable
private fun ScriptCard(
    item: ScriptFile,
    onClick: () -> Unit,
    onRun: () -> Unit,
    onDelete: () -> Unit,
    onRename: () -> Unit,
    onCopy: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    val accentColor = AutoColors.Primary

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = colors.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp)
        ) {
            // 第一行：名称 + 操作
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // JS 标识
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(accentColor.copy(alpha = 0.12f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "JS",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = accentColor,
                        fontFamily = FontFamily.Monospace
                    )
                }
                Spacer(Modifier.width(10.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        item.name,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = colors.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        "${formatFileSize(item.size)}  \u00B7  ${formatDate(item.lastModified)}",
                        fontSize = 11.sp,
                        color = colors.onSurfaceVariant,
                        maxLines = 1
                    )
                }

                // 操作按钮组
                Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                    // 运行
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(accentColor.copy(alpha = 0.1f))
                            .clickable(onClick = onRun),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("\u25B6", fontSize = 13.sp, color = accentColor)
                    }
                    // 复制
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .clickable(onClick = onCopy),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("\uD83D\uDCCB", fontSize = 13.sp)
                    }
                    // 重命名
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .clickable(onClick = onRename),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("\u270E", fontSize = 13.sp, color = colors.onSurfaceVariant)
                    }
                    // 删除
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .clickable(onClick = onDelete),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("\uD83D\uDDD1", fontSize = 13.sp)
                    }
                }
            }

            // 预览行
            if (item.preview.isNotBlank()) {
                Spacer(Modifier.height(8.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(6.dp))
                        .background(colors.surfaceVariant.copy(alpha = 0.6f))
                        .padding(horizontal = 10.dp, vertical = 7.dp)
                ) {
                    Text(
                        item.preview.take(150),
                        fontSize = 11.sp,
                        color = colors.onSurfaceVariant,
                        lineHeight = 15.sp,
                        maxLines = 3,
                        overflow = TextOverflow.Ellipsis,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }
        }
    }
}

// ============ 辅助函数 ============

private fun formatFileSize(bytes: Long): String {
    if (bytes < 1024) return "${bytes}B"
    if (bytes < 1024 * 1024) return "${bytes / 1024}KB"
    return String.format("%.1fMB", bytes / (1024.0 * 1024.0))
}

private fun copyScript(file: File): Boolean {
    return try {
        val newFile = File(file.parentFile, "副本_${file.name}")
        file.copyTo(newFile, overwrite = false)
        true
    } catch (e: Exception) {
        false
    }
}

private fun formatDate(timestamp: Long): String {
    val now = System.currentTimeMillis()
    val diff = now - timestamp
    val oneDay = 24 * 60 * 60 * 1000L
    return when {
        diff < 60 * 1000 -> "刚刚"
        diff < 60 * 60 * 1000 -> "${diff / (60 * 1000)}分钟前"
        diff < oneDay -> "${diff / (60 * 60 * 1000)}小时前"
        diff < oneDay * 7 -> "${diff / oneDay}天前"
        else -> SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date(timestamp))
    }
}

private fun confirmDelete(ctx: Context, name: String, onConfirmed: () -> Unit) {
    AlertDialog.Builder(ctx)
        .setTitle("删除脚本")
        .setMessage("确定要删除 \"$name\" 吗？")
        .setPositiveButton("删除") { _, _ -> onConfirmed() }
        .setNegativeButton("取消", null)
        .show()
}

private fun showRenameDialog(ctx: Context, item: ScriptFile, onRenamed: () -> Unit) {
    val oldName = item.name.removeSuffix(".js")
    val input = EditText(ctx).apply {
        setText(oldName)
        setPadding(48, 32, 48, 32)
    }
    AlertDialog.Builder(ctx)
        .setTitle("重命名")
        .setMessage("输入新文件名（不含 .js 后缀）")
        .setView(input)
        .setPositiveButton("确定") { _, _ ->
            val newName = input.text?.toString()?.trim() ?: return@setPositiveButton
            if (newName.isBlank() || newName == oldName) return@setPositiveButton
            val safeName = if (newName.endsWith(".js")) newName else "$newName.js"
            val newFile = File(item.file.parentFile, safeName)
            if (newFile.exists()) {
                android.widget.Toast.makeText(ctx, "文件名已存在", android.widget.Toast.LENGTH_SHORT).show()
                return@setPositiveButton
            }
            if (item.file.renameTo(newFile)) onRenamed()
            else android.widget.Toast.makeText(ctx, "重命名失败", android.widget.Toast.LENGTH_SHORT).show()
        }
        .setNegativeButton("取消", null)
        .show()
}
