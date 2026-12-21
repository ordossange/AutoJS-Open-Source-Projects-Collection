package com.autotreajs.cxx.ui.screen

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.autotreajs.cxx.ui.theme.AutoColors
import com.autotreajs.cxx.util.LogCollector

/**
 * 示例页面 - 提供常用脚本示例，点击查看完整代码并可复制
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SamplesScreen() {
    val colors = MaterialTheme.colorScheme
    val ctx = LocalContext.current

    // 使用 CodeSnippets 的所有片段
    val allSnippets = remember { CodeSnippets.allSnippets }
    var selectedCategory by remember { mutableStateOf("全部") }
    var previewSnippet by remember { mutableStateOf<CodeSnippets.Snippet?>(null) }
    val categories = remember { listOf("全部") + CodeSnippets.allSnippets.map { it.category }.distinct() }

    val filtered = remember(selectedCategory) {
        if (selectedCategory == "全部") allSnippets
        else allSnippets.filter { it.category == selectedCategory }
    }

    Scaffold(
        containerColor = colors.background
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            // 分类选择
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(colors.surface)
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                categories.forEach { cat ->
                    Box(
                        modifier = Modifier
                            .background(
                                if (selectedCategory == cat) AutoColors.Primary else colors.surfaceVariant,
                                RoundedCornerShape(14.dp)
                            )
                            .clickable { selectedCategory = cat }
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(
                            cat,
                            fontSize = 12.sp,
                            color = if (selectedCategory == cat) Color.White else colors.onSurface,
                            fontWeight = if (selectedCategory == cat) FontWeight.Medium else FontWeight.Normal
                        )
                    }
                }
            }

            // 提示
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(colors.surface)
                    .padding(horizontal = 12.dp, vertical = 8.dp)
            ) {
                Text(
                    "共 ${filtered.size} 个示例脚本，点击查看代码示例",
                    fontSize = 12.sp,
                    color = colors.onSurfaceVariant
                )
            }

            // 列表
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp)
            ) {
                items(filtered) { snippet ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .clickable {
                                // 点击示例弹出完整代码预览
                                previewSnippet = snippet
                                LogCollector.add(
                                    LogCollector.LogEntry(
                                        "info",
                                        "查看示例: ${snippet.name}"
                                    )
                                )
                            },
                        shape = RoundedCornerShape(10.dp),
                        colors = CardDefaults.cardColors(containerColor = colors.surface)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .background(
                                            AutoColors.Secondary.copy(alpha = 0.15f),
                                            RoundedCornerShape(8.dp)
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("📝", fontSize = 16.sp)
                                }
                                Spacer(Modifier.width(10.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        snippet.name,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = colors.onSurface
                                    )
                                    Text(
                                        snippet.description,
                                        fontSize = 12.sp,
                                        color = colors.onSurfaceVariant,
                                        modifier = Modifier.padding(top = 2.dp)
                                    )
                                }
                                Box(
                                    modifier = Modifier
                                        .background(
                                            AutoColors.Primary.copy(alpha = 0.15f),
                                            RoundedCornerShape(10.dp)
                                        )
                                        .padding(horizontal = 8.dp, vertical = 3.dp)
                                ) {
                                    Text(
                                        snippet.category,
                                        fontSize = 11.sp,
                                        color = AutoColors.Primary,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }

                            Spacer(Modifier.height(10.dp))

                            // 代码预览
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        Color(0xFF1A1A1A),
                                        RoundedCornerShape(8.dp)
                                    )
                                    .padding(10.dp)
                            ) {
                                Text(
                                    snippet.code.take(300) +
                                            if (snippet.code.length > 300) "..." else "",
                                    fontSize = 11.sp,
                                    color = Color(0xFFDDDDDD),
                                    fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace,
                                    lineHeight = 16.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    // 示例代码预览弹窗
    previewSnippet?.let { snippet ->
        AlertDialog(
            onDismissRequest = { previewSnippet = null },
            title = {
                Column {
                    Text(snippet.name, fontWeight = FontWeight.Bold)
                    Text(
                        snippet.description,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            },
            text = {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(360.dp)
                        .background(Color(0xFF1A1A1A), RoundedCornerShape(8.dp))
                        .verticalScroll(rememberScrollState())
                        .padding(12.dp)
                ) {
                    Text(
                        snippet.code,
                        fontSize = 12.sp,
                        color = Color(0xFFE0E0E0),
                        fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace,
                        lineHeight = 18.sp
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        copyToClipboard(ctx, snippet.name, snippet.code)
                        LogCollector.add(
                            LogCollector.LogEntry("info", "已复制: ${snippet.name}")
                        )
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AutoColors.Primary
                    )
                ) {
                    Text("复制代码")
                }
            },
            dismissButton = {
                TextButton(onClick = { previewSnippet = null }) {
                    Text("关闭")
                }
            }
        )
    }
}

/**
 * 复制到剪贴板
 */
private fun copyToClipboard(ctx: Context, label: String, text: String) {
    val clipboard = ctx.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager ?: return
    clipboard.setPrimaryClip(ClipData.newPlainText(label, text))
}
