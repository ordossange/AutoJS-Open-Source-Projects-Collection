package com.autotreajs.cxx.ui

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.autotreajs.cxx.core.TreaJsApp
import com.autotreajs.cxx.util.PrefUtils

class LogViewerActivity : ComponentActivity() {

    private var closeReceiver: BroadcastReceiver? = null
    private var titleReceiver: BroadcastReceiver? = null
    private val titleState = mutableStateOf<String?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // 注册广播接收器以接收关闭和标题更新指令
        closeReceiver = object : BroadcastReceiver() {
            override fun onReceive(context: Context?, intent: Intent?) {
                if (intent?.action == "com.autotreajs.cxx.CLOSE_LOG_VIEWER") {
                    finish()
                }
            }
        }
        registerReceiver(closeReceiver, IntentFilter("com.autotreajs.cxx.CLOSE_LOG_VIEWER"),
            Context.RECEIVER_NOT_EXPORTED)

        titleReceiver = object : BroadcastReceiver() {
            override fun onReceive(context: Context?, intent: Intent?) {
                val title = intent?.getStringExtra("title") ?: return
                titleState.value = title
            }
        }
        registerReceiver(titleReceiver, IntentFilter("com.autotreajs.cxx.UPDATE_LOG_TITLE"),
            Context.RECEIVER_NOT_EXPORTED)

        setContent {
            LogViewerScreen(onBack = { finish() }, externalTitle = titleState)
        }
    }

    override fun onDestroy() {
        closeReceiver?.let { try { unregisterReceiver(it) } catch (e: Exception) {} }
        titleReceiver?.let { try { unregisterReceiver(it) } catch (e: Exception) {} }
        super.onDestroy()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LogViewerScreen(onBack: () -> Unit, externalTitle: MutableState<String?>? = null) {
    val runtime = TreaJsApp.getInstance().runtime
    val logs = remember { mutableStateListOf<com.autotreajs.cxx.api.TreaJsConsoleModule.LogEntry>() }
    var defaultTitle by remember { mutableStateOf(runtime.consoleApi.currentTitle) }
    val consoleTitle = externalTitle?.value ?: defaultTitle
    val listState = rememberLazyListState()
    val isDarkMode = PrefUtils.darkMode
    val logListener: (com.autotreajs.cxx.api.TreaJsConsoleModule.LogEntry) -> Unit = remember {
        { entry -> logs.add(entry) }
    }

    LaunchedEffect(Unit) {
        // 一次性拿到历史日志 + 注册监听器，原子操作避免窗口期丢日志或重复添加
        logs.addAll(runtime.consoleApi.registerListenerAndSnapshot(logListener))
    }

    // 组件销毁时移除监听器，防止泄漏
    DisposableEffect(Unit) {
        onDispose {
            runtime.consoleApi.removeLogListener(logListener)
        }
    }

    // 自动滚动到底部 - 节流：仅在空闲时滚动
    LaunchedEffect(logs.size) {
        if (logs.isNotEmpty() && !listState.isScrollInProgress) {
            listState.animateScrollToItem(logs.size - 1)
        }
    }

    // 共享的 SimpleDateFormat - 避免每行日志重复创建
    val timeFormat = remember { java.text.SimpleDateFormat("HH:mm:ss", java.util.Locale.getDefault()) }

    val colorScheme = if (isDarkMode) {
        darkColorScheme(
            primary = Color(0xFF00BCD4),
            background = Color(0xFF121212),
            surface = Color(0xFF1E1E1E),
            onPrimary = Color.White,
            onBackground = Color.White,
            onSurface = Color.White,
        )
    } else {
        lightColorScheme(
            primary = Color(0xFF0097A7),
            background = Color(0xFFF5F5F5),
            surface = Color.White,
            onPrimary = Color.White,
            onBackground = Color(0xFF212121),
            onSurface = Color(0xFF212121),
        )
    }

    MaterialTheme(colorScheme = colorScheme) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(consoleTitle) },
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, "返回")
                        }
                    },
                    actions = {
                        // 清空
                        TextButton(onClick = {
                            logs.clear()
                            runtime.consoleApi.clear()
                        }) {
                            Text("清空", color = MaterialTheme.colorScheme.primary)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                )
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (logs.isEmpty()) {
                    // 空状态
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            "暂无日志",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            "运行脚本后，console输出将显示在这里",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                        )
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 8.dp),
                        state = listState,
                        contentPadding = PaddingValues(vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        itemsIndexed(logs, key = { idx, entry -> "${entry.timestamp}_$idx" }) { _, entry ->
                            val textColor = when (entry.level) {
                                "ERROR" -> Color(0xFFEF5350)
                                "WARN" -> Color(0xFFFFA726)
                                "INFO" -> Color(0xFF42A5F5)
                                "DEBUG" -> Color(0xFFAB47BC)
                                "VERBOSE" -> Color(0xFF78909C)
                                else -> if (isDarkMode) Color(0xFFBDBDBD) else Color(0xFF424242)
                            }
                            val bgColor = when (entry.level) {
                                "ERROR" -> Color(0x22EF5350)
                                "WARN" -> Color(0x22FFA726)
                                "INFO" -> Color(0x2242A5F5)
                                else -> Color.Transparent
                            }

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        bgColor,
                                        RoundedCornerShape(4.dp)
                                    )
                                    .padding(horizontal = 8.dp, vertical = 3.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                // 时间戳
                                Text(
                                    timeFormat.format(java.util.Date(entry.timestamp)),
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontSize = 9.sp,
                                        fontFamily = FontFamily.Monospace
                                    ),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
                                    modifier = Modifier.width(64.dp)
                                )
                                // 级别标签
                                Text(
                                    entry.level,
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontSize = 9.sp,
                                        fontFamily = FontFamily.Monospace
                                    ),
                                    color = textColor,
                                    modifier = Modifier.width(44.dp)
                                )
                                // 消息内容
                                Text(
                                    entry.message,
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily.Monospace,
                                        lineHeight = 16.sp
                                    ),
                                    color = textColor,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }

                // 日志计数悬浮标签
                Surface(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(16.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(12.dp),
                    shadowElevation = 2.dp
                ) {
                    Text(
                        "${logs.size} 条日志",
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
