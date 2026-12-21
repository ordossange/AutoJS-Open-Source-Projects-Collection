package com.autotreajs.cxx.ui.screen

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.autotreajs.cxx.floaty.ConsoleFloatyWindow
import com.autotreajs.cxx.ui.theme.AutoColors
import com.autotreajs.cxx.util.LogCollector
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * 控制台/日志页面
 * 实时显示脚本运行日志，支持透明悬浮窗模式和日志导出
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConsoleScreen() {
    val ctx = LocalContext.current
    val listState = rememberLazyListState()
    var logs by remember { mutableStateOf(LogCollector.getLogs()) }
    var autoScroll by remember { mutableStateOf(true) }
    val consoleFloaty = remember { mutableStateOf<ConsoleFloatyWindow?>(null) }
    var filterLevel by remember { mutableStateOf<String?>(null) }

    // 共享的 SimpleDateFormat
    val timeFormat = remember { SimpleDateFormat("HH:mm:ss", Locale.getDefault()) }

    // 定期刷新日志
    LaunchedEffect(Unit) {
        var lastSize = logs.size
        while (isActive) {
            delay(500)
            val newLogs = LogCollector.getLogs()
            if (newLogs.size != lastSize) {
                lastSize = newLogs.size
                logs = newLogs
                if (autoScroll && logs.isNotEmpty() && !listState.isScrollInProgress) {
                    listState.animateScrollToItem(logs.size - 1)
                }
            }
        }
    }

    val colors = MaterialTheme.colorScheme
    val floatyActive = consoleFloaty.value != null

    // 过滤后的日志
    val filteredLogs = remember(logs, filterLevel) {
        if (filterLevel == null) logs
        else logs.filter { it.level == filterLevel }
    }

    Scaffold(
        containerColor = colors.background
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            // 标题栏
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(colors.surface)
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "控制台",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = colors.onSurface,
                        modifier = Modifier.weight(1f)
                    )
                    // 透明悬浮窗开关
                    Text(
                        modifier = Modifier
                            .background(
                                if (floatyActive) AutoColors.Primary.copy(alpha = 0.2f) else Color.Transparent,
                                RoundedCornerShape(8.dp)
                            )
                            .padding(horizontal = 10.dp, vertical = 4.dp),
                        text = if (floatyActive) "\u25C9 悬浮中" else "\u25CB 悬浮",
                        fontSize = 11.sp,
                        color = if (floatyActive) AutoColors.Primary else colors.onSurfaceVariant
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "共 ${logs.size} 条日志" + if (filterLevel != null) " (过滤: $filterLevel)" else "",
                        fontSize = 12.sp,
                        color = colors.onSurfaceVariant,
                        modifier = Modifier.weight(1f)
                    )
                    // 日志级别快捷过滤
                    val levels = listOf(null to "全部", "error" to "错误", "warn" to "警告", "info" to "信息", "log" to "普通")
                    levels.forEach { (level, label) ->
                        Text(
                            text = label,
                            fontSize = 10.sp,
                            color = if (filterLevel == level) AutoColors.Primary else colors.onSurfaceVariant,
                            modifier = Modifier
                                .background(
                                    if (filterLevel == level) AutoColors.Primary.copy(alpha = 0.15f) else Color.Transparent,
                                    RoundedCornerShape(4.dp)
                                )
                                .clickable { filterLevel = if (filterLevel == level) null else level }
                                .padding(horizontal = 6.dp, vertical = 2.dp),
                            fontWeight = if (filterLevel == level) FontWeight.Bold else FontWeight.Normal
                        )
                    }
                }
            }

            // 日志列表
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFF1A1A1A))
                    .weight(1f)
            ) {
                if (filteredLogs.isEmpty()) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(
                            if (logs.isEmpty()) "暂无日志\n运行脚本后这里会显示输出"
                            else "没有匹配的日志级别",
                            color = Color(0xFF666666),
                            fontSize = 14.sp
                        )
                    }
                } else {
                    LazyColumn(
                        state = listState,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(8.dp)
                    ) {
                        items(filteredLogs) { log ->
                            LogRow(log = log)
                        }
                    }
                }
            }

            // 底部操作栏 - 支持横向滚动，避免窄屏按钮被截断
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surface)
                    .horizontalScroll(state = rememberScrollState())
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                    // 透明悬浮窗
                    Button(
                        onClick = {
                            toggleConsoleFloaty(ctx, consoleFloaty.value) { newWindow ->
                                consoleFloaty.value = newWindow
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (floatyActive) AutoColors.Primary else Color(0xFF555555),
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                        modifier = Modifier
                            .wrapContentWidth()
                            .height(36.dp)
                    ) {
                        Text(if (floatyActive) "悬浮" else "悬浮窗", fontSize = 12.sp)
                    }

                    // 导出日志
                    Button(
                        onClick = { exportLogs(ctx, logs) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF4CAF50),
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                        modifier = Modifier
                            .wrapContentWidth()
                            .height(36.dp)
                    ) {
                        Text("导出", fontSize = 12.sp)
                    }

                    // 复制全部
                    Button(
                        onClick = { copyAllLogs(ctx, logs) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF2196F3),
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                        modifier = Modifier
                            .wrapContentWidth()
                            .height(36.dp)
                    ) {
                        Text("复制", fontSize = 12.sp)
                    }

                    // 清空
                    Button(
                        onClick = {
                            LogCollector.clear()
                            logs = emptyList()
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFE53935),
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                        modifier = Modifier
                            .wrapContentWidth()
                            .height(36.dp)
                    ) {
                        Text("清空", fontSize = 12.sp)
                    }

                    // 自动滚动
                    Button(
                        onClick = { autoScroll = !autoScroll },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (autoScroll) AutoColors.Primary else Color(0xFF555555),
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                        modifier = Modifier
                            .wrapContentWidth()
                            .height(36.dp)
                    ) {
                        Text(if (autoScroll) "自动滚动" else "滚动", fontSize = 12.sp)
                    }
            }
        }
    }
}

private fun toggleConsoleFloaty(
    ctx: Context,
    current: ConsoleFloatyWindow?,
    setWindow: (ConsoleFloatyWindow?) -> Unit
) {
    if (current != null) {
        current.hide()
        setWindow(null)
        Toast.makeText(ctx, "悬浮窗已关闭", Toast.LENGTH_SHORT).show()
    } else {
        val window = ConsoleFloatyWindow(ctx)
        window.show()
        setWindow(window)
        Toast.makeText(ctx, "半透明悬浮窗已开启", Toast.LENGTH_SHORT).show()
    }
}

/**
 * 导出日志到文件
 */
private fun exportLogs(ctx: Context, logs: List<LogCollector.LogEntry>) {
    if (logs.isEmpty()) {
        Toast.makeText(ctx, "没有日志可导出", Toast.LENGTH_SHORT).show()
        return
    }
    CoroutineScope(Dispatchers.IO).launch {
        try {
            val dir = File(ctx.getExternalFilesDir(null), "exports")
            if (!dir.exists()) dir.mkdirs()
            val fileName = "console_${SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())}.log"
            val file = File(dir, fileName)
            file.bufferedWriter().use { writer ->
                logs.forEach { entry ->
                    writer.write("[${entry.time}] [${entry.level}] ${entry.message}")
                    writer.newLine()
                }
            }
            withContext(Dispatchers.Main) {
                Toast.makeText(ctx, "日志已导出: $fileName\n路径: ${file.parent}", Toast.LENGTH_LONG).show()
                // 共享文件
                try {
                    val intent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_STREAM, androidx.core.content.FileProvider.getUriForFile(
                            ctx, "${ctx.packageName}.fileprovider", file
                        ))
                        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                    }
                    ctx.startActivity(Intent.createChooser(intent, "分享日志"))
                } catch (_: Exception) {}
            }
        } catch (e: Exception) {
            withContext(Dispatchers.Main) {
                Toast.makeText(ctx, "导出失败: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}

/**
 * 复制所有日志到剪贴板
 */
private fun copyAllLogs(ctx: Context, logs: List<LogCollector.LogEntry>) {
    if (logs.isEmpty()) {
        Toast.makeText(ctx, "没有日志可复制", Toast.LENGTH_SHORT).show()
        return
    }
    val text = logs.joinToString("\n") { "[${it.time}] [${it.level}] ${it.message}" }
    val clipboard = ctx.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    clipboard.setPrimaryClip(ClipData.newPlainText("TreaJs Console", text))
    Toast.makeText(ctx, "已复制 ${logs.size} 条日志", Toast.LENGTH_SHORT).show()
}

/**
 * 单条日志显示
 */
@Composable
private fun LogRow(log: LogCollector.LogEntry) {
    val color = when (log.level) {
        "error" -> Color(0xFFFF5252)
        "warn" -> Color(0xFFFFB74D)
        "info" -> Color(0xFF4FC3F7)
        "success" -> Color(0xFF66BB6A)
        else -> Color(0xFFBBBBBB)
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp)
    ) {
        Text(
            log.time,
            color = Color(0xFF555555),
            fontSize = 11.sp,
            fontFamily = FontFamily.Monospace,
            modifier = Modifier.padding(end = 8.dp)
        )
        Text(
            "[${log.level.uppercase()}]",
            color = color,
            fontSize = 11.sp,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(end = 8.dp)
        )
        Text(
            log.message,
            color = Color(0xFFDDDDDD),
            fontSize = 12.sp,
            fontFamily = FontFamily.Monospace
        )
    }
}
