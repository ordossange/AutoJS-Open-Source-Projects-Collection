package com.autotreajs.cxx.ui.screen

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.text.Editable
import android.text.InputType
import android.text.TextWatcher
import android.view.Gravity
import android.view.ViewGroup
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color as ComposeColor
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import com.autotreajs.cxx.core.TreaJsRuntimeHolder
import com.autotreajs.cxx.ui.theme.AutoColors
import com.autotreajs.cxx.util.LogCollector
import com.autotreajs.cxx.util.PrefUtils
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

/**
 * 编辑器状态持有者
 */
@SuppressLint("MutableCollectionMutableState")
class EditorStateHolder {
    var fileName by mutableStateOf("")
    var filePath by mutableStateOf("")
    var content by mutableStateOf("")
    var isDirty by mutableStateOf(false)
    var isRunning by mutableStateOf(false)
    var showTemplateDialog by mutableStateOf(false)
    var showSaveDialog by mutableStateOf(false)
    var showRunConfirm by mutableStateOf(false)
    var cursorLine by mutableStateOf(1)
    var cursorCol by mutableStateOf(1)
}

/**
 * 编辑器主题颜色常量
 */
private object EditorColors {
    val bg = 0xFF1E1E1E.toInt()
    val gutterBg = 0xFF252525.toInt()
    val text = 0xFFD4D4D4.toInt()
    val gutterText = 0xFF858585.toInt()
    val cursorLineBg = 0xFF2A2A2A.toInt()
}

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("ClickableViewAccessibility")
@Composable
fun EditorScreen(
    filePath: String,
    onBack: () -> Unit,
    onNavigateHome: () -> Unit
) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    val state = remember { EditorStateHolder() }
    val colors = MaterialTheme.colorScheme
    val lifecycleOwner = LocalLifecycleOwner.current
    val toolbarScrollState = rememberScrollState()

    // 持有 EditText 引用，用于模板替换等操作
    var editTextRef by remember { mutableStateOf<EditText?>(null) }

    // 初始化加载文件内容
    LaunchedEffect(filePath) {
        PrefUtils.init(ctx)
        if (filePath.isNotBlank()) {
            state.filePath = filePath
            state.fileName = File(filePath).name
            withContext(Dispatchers.IO) {
                runCatching {
                    state.content = File(filePath).readText()
                }.onFailure {
                    state.content = "// 读取文件失败: ${it.message}"
                }
            }
            // 文件内容已加载，推送到 EditText
            editTextRef?.post {
                editTextRef?.setText(state.content)
                editTextRef?.setSelection(0)
            }
        } else {
            state.filePath = ""
            state.fileName = ""
            state.content = ""
        }
    }

    // 预热 Node.js 引擎
    LaunchedEffect(Unit) {
        withContext(Dispatchers.IO) {
            runCatching { TreaJsRuntimeHolder.init(ctx) }
        }
    }

    // 生命周期 - 自动保存
    LaunchedEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_STOP && state.isDirty && PrefUtils.editorAutoSave) {
                val code = editTextRef?.text?.toString() ?: return@LifecycleEventObserver
                scope.launch(Dispatchers.IO) {
                    runCatching {
                        if (state.filePath.isNotBlank() && code.isNotBlank()) {
                            val target = File(state.filePath)
                            target.parentFile?.mkdirs()
                            target.writeText(code)
                            state.isDirty = false
                        }
                    }
                }
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
    }

    BackHandler {
        if (state.isDirty) {
            state.showSaveDialog = true
        } else {
            onBack()
        }
    }

    // 保存对话框
    if (state.showSaveDialog) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { state.showSaveDialog = false },
            title = { Text("保存更改?") },
            text = { Text("是否保存当前编辑的内容?") },
            confirmButton = {
                TextButton(onClick = {
                    state.showSaveDialog = false
                    saveFileDirect(ctx, state, editTextRef) { onBack() }
                }) { Text("保存") }
            },
            dismissButton = {
                TextButton(onClick = { state.showSaveDialog = false; onBack() }) {
                    Text("不保存")
                }
            }
        )
    }

    // 运行确认对话框
    if (state.showRunConfirm) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { state.showRunConfirm = false },
            title = { Text("运行脚本") },
            text = { Text("确认运行当前脚本?") },
            confirmButton = {
                TextButton(onClick = {
                    state.showRunConfirm = false
                    val code = editTextRef?.text?.toString() ?: ""
                    executeScript(ctx, state, code, scope)
                }) { Text("运行") }
            },
            dismissButton = {
                TextButton(onClick = { state.showRunConfirm = false }) { Text("取消") }
            }
        )
    }

    Scaffold(
        containerColor = colors.background,
        topBar = {
            Column {
                TopAppBar(
                    title = {
                        Column {
                            Text(
                                if (state.fileName.isBlank()) "新脚本" else state.fileName,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = colors.onSurface
                            )
                            Text(
                                buildString {
                                    if (state.isDirty) append("● 未保存 ")
                                    append("Ln ${state.cursorLine}, Col ${state.cursorCol}")
                                },
                                fontSize = 11.sp,
                                color = if (state.isDirty) ComposeColor(0xFFFF9800) else colors.onSurfaceVariant,
                                modifier = Modifier.padding(top = 2.dp)
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = colors.surface,
                        titleContentColor = colors.onSurface
                    ),
                    navigationIcon = {
                        IconButton(onClick = {
                            if (state.isDirty) state.showSaveDialog = true else onBack()
                        }) {
                            Text("←", fontSize = 24.sp, color = colors.primary)
                        }
                    },
                    actions = {
                        IconButton(onClick = { state.showTemplateDialog = !state.showTemplateDialog }) {
                            Text("◈", fontSize = 18.sp, color = colors.primary)
                        }
                        IconButton(
                            onClick = {
                                val code = editTextRef?.text?.toString() ?: ""
                                if (code.isBlank()) {
                                    Toast.makeText(ctx, "无代码可运行", Toast.LENGTH_SHORT).show()
                                    return@IconButton
                                }
                                if (PrefUtils.confirmBeforeRun) {
                                    state.showRunConfirm = true
                                } else {
                                    executeScript(ctx, state, code, scope)
                                }
                            },
                            enabled = !state.isRunning
                        ) {
                            Text(
                                if (state.isRunning) "⏹" else "▶",
                                fontSize = 22.sp,
                                color = if (state.isRunning) ComposeColor(0xFFE53935) else AutoColors.Primary
                            )
                        }
                        IconButton(onClick = {
                            saveFileDirect(ctx, state, editTextRef) { state.isDirty = false }
                        }) {
                            Text("💾", fontSize = 18.sp, color = colors.primary)
                        }
                    }
                )

                // 工具栏
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(colors.surface)
                        .horizontalScroll(state = toolbarScrollState)
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ToolButton("撤销") { editTextRef?.post { editTextRef?.onTextContextMenuItem(android.R.id.undo) } }
                    ToolButton("重做") { editTextRef?.post { editTextRef?.onTextContextMenuItem(android.R.id.redo) } }
                    ToolButton("全选") { editTextRef?.post { editTextRef?.selectAll() } }
                    ToolButton("注释") { toggleComment(editTextRef) }
                    ToolButton("跳转") { showGotoLineDialog(ctx, editTextRef) }
                    ToolButton("查找") { showFindDialog(ctx, editTextRef) }
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            // 原生代码编辑器
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .background(ComposeColor(EditorColors.bg))
            ) {
                NativeCodeEditor(
                    initialContent = state.content,
                    onEditorCreated = { editText ->
                        editTextRef = editText
                        // 如果 LaunchedEffect 已加载文件内容但 EditText 刚创建，重新设置
                        if (state.content.isNotBlank() && editText.text.isNullOrEmpty()) {
                            editText.setText(state.content)
                            editText.setSelection(0)
                        }
                    },
                    onContentChanged = { code, line, col ->
                        state.content = code
                        state.isDirty = true
                        state.cursorLine = line
                        state.cursorCol = col
                    }
                )
            }

            // 模板选择器
            if (state.showTemplateDialog) {
                TemplateDialog(
                    onSelect = { code ->
                        editTextRef?.setText(code)
                        editTextRef?.setSelection(0)
                        state.content = code
                        state.isDirty = true
                        state.showTemplateDialog = false
                    },
                    onDismiss = { state.showTemplateDialog = false }
                )
            }
        }
    }
}

/**
 * 原生代码编辑器 - 使用 Android 原生 ScrollView + EditText
 * 高性能、即时加载、无 WebView 开销
 */
@SuppressLint("ClickableViewAccessibility")
@Composable
private fun NativeCodeEditor(
    initialContent: String,
    onEditorCreated: (EditText) -> Unit,
    onContentChanged: (code: String, line: Int, col: Int) -> Unit
) {
    val ctx = LocalContext.current
    val density = ctx.resources.displayMetrics.density

    AndroidView(
        factory = { context ->
            val root = FrameLayout(context).apply {
                setBackgroundColor(EditorColors.bg)
                clipChildren = true
            }

            val scrollView = ScrollView(context).apply {
                isFillViewport = true
                setBackgroundColor(EditorColors.bg)
                isVerticalScrollBarEnabled = true
                scrollBarStyle = ScrollView.SCROLLBARS_INSIDE_OVERLAY
                scrollBarFadeDuration = 300
            }

            val rowLayout = android.widget.LinearLayout(context).apply {
                orientation = android.widget.LinearLayout.HORIZONTAL
            }

            // 行号栏
            val gutter = TextView(context).apply {
                setBackgroundColor(EditorColors.gutterBg)
                setTextColor(EditorColors.gutterText)
                setTypeface(Typeface.MONOSPACE)
                textSize = PrefUtils.editorFontSize.toFloat()
                gravity = Gravity.END
                setPadding(
                    (6 * density).toInt(),
                    (14 * density).toInt(),
                    (10 * density).toInt(),
                    (14 * density).toInt()
                )
                setLineSpacing((PrefUtils.editorFontSize * 0.6f), 1.0f)
                minWidth = (40 * density).toInt()
                // 初始行号
                text = buildLineNumbers(initialContent)
            }

            // 代码编辑器
            val editor = EditText(context).apply {
                setBackgroundColor(EditorColors.bg)
                setTextColor(EditorColors.text)
                setTypeface(Typeface.MONOSPACE)
                textSize = PrefUtils.editorFontSize.toFloat()
                gravity = Gravity.TOP or Gravity.START
                setPadding(
                    (12 * density).toInt(),
                    (14 * density).toInt(),
                    (16 * density).toInt(),
                    (14 * density).toInt()
                )
                setLineSpacing((PrefUtils.editorFontSize * 0.6f), 1.0f)
                minLines = 20

                // 代码编辑器输入配置
                inputType = InputType.TYPE_CLASS_TEXT or
                        InputType.TYPE_TEXT_FLAG_MULTI_LINE or
                        InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS or
                        InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    isSingleLine = false
                }
                setHorizontallyScrolling(true)
                // 允许 Tab 键插入（通过 KeyEvent 处理）
                isFocusableInTouchMode = true

                // 初始内容：新建脚本时保持空白，已有内容时恢复
                if (initialContent.isNotBlank()) {
                    setText(initialContent)
                    setSelection(0)
                }

                // 监听内容变化，更新行号
                addTextChangedListener(object : TextWatcher {
                    override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                    override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
                    override fun afterTextChanged(s: Editable?) {
                        val text = s?.toString() ?: return
                        gutter.text = buildLineNumbers(text)
                        // 更新光标位置
                        val line = layout?.getLineForOffset(selectionStart)?.plus(1) ?: 1
                        val lineStart = layout?.getLineStart(line - 1) ?: 0
                        val col = selectionStart - lineStart + 1
                        onContentChanged(text, line, col)
                    }
                })

                // 监听光标位置变化
                setOnTouchListener { _, _ ->
                    post {
                        val line = layout?.getLineForOffset(selectionStart)?.plus(1) ?: 1
                        val lineStart = layout?.getLineStart(line - 1) ?: 0
                        val col = selectionStart - lineStart + 1
                        onContentChanged(text.toString(), line, col)
                    }
                    false
                }

                onEditorCreated(this)
            }

            // 行号栏宽度根据内容自适应
            val gutterLp = android.widget.LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
            rowLayout.addView(gutter, gutterLp)

            val editorLp = android.widget.LinearLayout.LayoutParams(
                0,
                ViewGroup.LayoutParams.MATCH_PARENT,
                1f
            )
            rowLayout.addView(editor, editorLp)

            scrollView.addView(rowLayout)
            root.addView(scrollView, FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            ))
            root
        },
        modifier = Modifier.fillMaxSize()
    )
}

/**
 * 构建行号文本
 */
private fun buildLineNumbers(text: String): String {
    if (text.isEmpty()) return "1"
    val count = text.count { it == '\n' } + 1
    return buildString {
        for (i in 1..count) {
            if (i > 1) append('\n')
            append(i)
        }
    }
}

// ==================== 文件操作 ====================

/** 直接从 EditText 保存文件 - 无 WebView 桥接，无竞态条件 */
private fun saveFileDirect(
    ctx: Context,
    state: EditorStateHolder,
    editText: EditText?,
    onSaved: () -> Unit
) {
    val code = editText?.text?.toString() ?: state.content
    if (code.isBlank()) {
        Toast.makeText(ctx, "无内容可保存", Toast.LENGTH_SHORT).show()
        return
    }

    val mainHandler = Handler(Looper.getMainLooper())

    if (state.filePath.isNotBlank()) {
        Thread {
            runCatching {
                val target = File(state.filePath)
                // 确保父目录存在
                target.parentFile?.mkdirs()
                target.writeText(code)
                state.content = code
                state.isDirty = false
            }.onSuccess {
                mainHandler.post {
                    Toast.makeText(ctx, "已保存", Toast.LENGTH_SHORT).show()
                    onSaved()
                }
            }.onFailure { e ->
                android.util.Log.e("EditorScreen", "保存失败: ${state.filePath}", e)
                mainHandler.post {
                    Toast.makeText(ctx, "保存失败: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }.start()
        return
    }

    // 新文件：弹出命名对话框
    showNewFileDialog(ctx) { name ->
        if (name.isBlank()) return@showNewFileDialog
        val safeName = if (name.endsWith(".js")) name else "$name.js"
        val scriptDir = PrefUtils.scriptDirPath
        val dir = File(scriptDir)
        if (!dir.exists()) {
            dir.mkdirs()
            android.util.Log.d("EditorScreen", "创建脚本目录: $scriptDir, 结果=${dir.exists()}")
        }
        val newFile = File(scriptDir, safeName)
        Thread {
            runCatching {
                newFile.writeText(code)
                state.filePath = newFile.absolutePath
                state.fileName = safeName
                state.content = code
                state.isDirty = false
            }.onSuccess {
                mainHandler.post {
                    Toast.makeText(ctx, "已保存", Toast.LENGTH_SHORT).show()
                    onSaved()
                }
            }.onFailure { e ->
                android.util.Log.e("EditorScreen", "保存新文件失败: ${newFile.absolutePath}", e)
                mainHandler.post {
                    Toast.makeText(ctx, "保存失败: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }.start()
    }
}

/** 执行脚本 — 等待 Node.js 回传 scriptResult 后才更新 UI */
private fun executeScript(
    ctx: Context,
    state: EditorStateHolder,
    code: String,
    scope: CoroutineScope
) {
    if (code.isBlank()) return
    scope.launch(Dispatchers.Main) {
        state.isRunning = true
        LogCollector.add(LogCollector.LogEntry("info", "━━━━━━━━━━ 开始运行脚本 ━━━━━━━━"))
        val startMs = System.currentTimeMillis()
        try {
            val scriptId = state.filePath.ifBlank { "untitled.js" }
            val error = TreaJsRuntimeHolder.init(ctx).executeScriptAndWait(scriptId, code)
            if (error != null) {
                LogCollector.add(
                    LogCollector.LogEntry("error", error)
                )
            }
        } catch (e: Exception) {
            LogCollector.add(
                LogCollector.LogEntry(
                    "error",
                    "执行异常: ${e.message ?: e::class.java.simpleName}"
                )
            )
        } finally {
            state.isRunning = false
            val elapsed = System.currentTimeMillis() - startMs
            LogCollector.add(
                LogCollector.LogEntry("info", "━━━━━━━━━━ 脚本运行结束 (${elapsed}ms) ━━━━━━━━")
            )
        }
    }
}

// ==================== 工具栏操作 ====================

/** 切换当前行/选中行的注释 */
private fun toggleComment(editText: EditText?) {
    editText?.post {
        val et = editText ?: return@post
        val text = et.text ?: return@post
        val start = et.selectionStart
        val end = et.selectionEnd
        val lineStart = et.layout?.getLineForOffset(start) ?: 0
        val lineEnd = et.layout?.getLineForOffset(
            if (end > start) end - 1 else start
        ) ?: lineStart

        val sb = StringBuilder(text)
        var offsetShift = 0
        for (i in lineStart..lineEnd) {
            val ls = et.layout.getLineStart(i) + offsetShift
            val le = et.layout.getLineEnd(i) + offsetShift
            val line = sb.substring(ls, le)
            if (line.startsWith("//")) {
                // 取消注释
                val trimmed = line.removePrefix("//")
                // count leading spaces
                val leading = trimmed.takeWhile { it == ' ' }.length
                sb.replace(ls, le, trimmed.substring(leading.coerceAtMost(2)))
                offsetShift -= 2 + leading.coerceAtMost(2)
            } else {
                // 添加注释
                sb.insert(ls, "//")
                offsetShift += 2
            }
        }
        et.setText(sb.toString())
        et.setSelection(
            (start + offsetShift).coerceIn(0, sb.length),
            (end + offsetShift).coerceIn(0, sb.length)
        )
    }
}

/** 跳转到指定行 */
private fun showGotoLineDialog(ctx: Context, editText: EditText?) {
    val et = editText ?: return
    val maxLine = et.lineCount
    val input = EditText(ctx).apply {
        inputType = InputType.TYPE_CLASS_NUMBER
        hint = "输入行号 (1-$maxLine)"
        setPadding(48, 32, 48, 32)
    }
    AlertDialog.Builder(ctx)
        .setTitle("跳转到行")
        .setView(input)
        .setPositiveButton("跳转") { _, _ ->
            val line = input.text.toString().toIntOrNull()?.minus(1) ?: return@setPositiveButton
            if (line in 0 until maxLine) {
                val offset = et.layout?.getLineStart(line) ?: return@setPositiveButton
                et.setSelection(offset)
                // 滚动到可见区域
                val scrollY = et.layout.getLineTop(line) - et.height / 2
                (et.parent?.parent as? ScrollView)?.smoothScrollTo(0, scrollY.coerceAtLeast(0))
            }
        }
        .setNegativeButton("取消", null)
        .show()
}

/** 查找文本 */
private fun showFindDialog(ctx: Context, editText: EditText?) {
    val et = editText ?: return
    val input = EditText(ctx).apply {
        hint = "搜索文本"
        setPadding(48, 32, 48, 32)
        inputType = InputType.TYPE_CLASS_TEXT
    }
    AlertDialog.Builder(ctx)
        .setTitle("查找")
        .setView(input)
        .setPositiveButton("查找") { _, _ ->
            val query = input.text.toString()
            if (query.isBlank()) return@setPositiveButton
            val text = et.text.toString()
            val startFrom = et.selectionEnd.coerceAtMost(text.length - 1)
            val found = text.indexOf(query, startFrom, ignoreCase = true)
            if (found >= 0) {
                et.setSelection(found, found + query.length)
                val line = et.layout?.getLineForOffset(found) ?: 0
                val scrollY = et.layout.getLineTop(line) - et.height / 3
                (et.parent?.parent as? ScrollView)?.smoothScrollTo(0, scrollY.coerceAtLeast(0))
            } else {
                // 从开头再搜一次
                val found2 = text.indexOf(query, 0, ignoreCase = true)
                if (found2 >= 0) {
                    et.setSelection(found2, found2 + query.length)
                    val line = et.layout?.getLineForOffset(found2) ?: 0
                    val scrollY = et.layout.getLineTop(line) - et.height / 3
                    (et.parent?.parent as? ScrollView)?.smoothScrollTo(0, scrollY.coerceAtLeast(0))
                    Toast.makeText(ctx, "已从开头重新搜索", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(ctx, "未找到: $query", Toast.LENGTH_SHORT).show()
                }
            }
        }
        .setNegativeButton("取消", null)
        .show()
}

// ==================== UI 组件 ====================

@Composable
private fun ToolButton(label: String, onClick: () -> Unit) {
    val colors = MaterialTheme.colorScheme
    Button(
        onClick = onClick,
        modifier = Modifier
            .wrapContentWidth()
            .height(32.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = colors.surfaceVariant,
            contentColor = colors.onSurfaceVariant
        ),
        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 0.dp),
        shape = RoundedCornerShape(6.dp)
    ) {
        Text(label, fontSize = 12.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun TemplateDialog(
    onSelect: (String) -> Unit,
    onDismiss: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("全部") }
    val colors = MaterialTheme.colorScheme

    val categories = remember {
        listOf("全部") + CodeSnippets.allSnippets.map { it.category }.distinct()
    }

    val filteredSnippets = remember(searchQuery, selectedCategory) {
        CodeSnippets.allSnippets.filter { s ->
            (selectedCategory == "全部" || s.category == selectedCategory) &&
                    (searchQuery.isBlank() ||
                            s.name.contains(searchQuery, ignoreCase = true) ||
                            s.description.contains(searchQuery, ignoreCase = true))
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(colors.surface)
            .padding(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("代码模板", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.weight(1f))
            TextButton(onClick = onDismiss) { Text("关闭", color = colors.primary) }
        }

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text("搜索模板...", color = colors.onSurfaceVariant, fontSize = 14.sp) },
            textStyle = androidx.compose.ui.text.TextStyle(fontSize = 14.sp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
                .height(44.dp),
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = colors.onSurface,
                unfocusedTextColor = colors.onSurface,
                focusedBorderColor = colors.primary,
                unfocusedBorderColor = colors.onSurfaceVariant.copy(alpha = 0.3f)
            )
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
                .horizontalScroll(state = androidx.compose.foundation.rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            categories.forEach { cat ->
                Button(
                    onClick = { selectedCategory = cat },
                    modifier = Modifier
                        .height(32.dp)
                        .wrapContentWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (selectedCategory == cat)
                            colors.primary else colors.surfaceVariant,
                        contentColor = if (selectedCategory == cat)
                            ComposeColor.White else colors.onSurfaceVariant
                    ),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(cat, fontSize = 12.sp)
                }
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(280.dp)
                .background(colors.background, RoundedCornerShape(8.dp))
        ) {
            if (filteredSnippets.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("没有匹配的模板", color = colors.onSurfaceVariant)
                }
            } else {
                LazyColumn {
                    items(filteredSnippets) { snippet ->
                        androidx.compose.material3.Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 8.dp, vertical = 4.dp),
                            onClick = { onSelect(snippet.code) },
                            colors = androidx.compose.material3.CardDefaults.cardColors(
                                containerColor = colors.surface
                            )
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        snippet.name,
                                        fontWeight = FontWeight.Bold,
                                        color = colors.onSurface
                                    )
                                    Spacer(Modifier.width(8.dp))
                                    Box(
                                        modifier = Modifier
                                            .background(
                                                colors.primary.copy(alpha = 0.15f),
                                                RoundedCornerShape(4.dp)
                                            )
                                            .padding(horizontal = 6.dp, vertical = 2.dp)
                                    ) {
                                        Text(
                                            snippet.category,
                                            fontSize = 10.sp,
                                            color = colors.primary,
                                            fontWeight = FontWeight.Medium
                                        )
                                    }
                                }
                                Text(
                                    snippet.description,
                                    fontSize = 12.sp,
                                    color = colors.onSurfaceVariant,
                                    modifier = Modifier.padding(top = 4.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        Text(
            "点击模板可替换编辑器内容",
            fontSize = 11.sp,
            color = colors.onSurfaceVariant,
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}

private fun showNewFileDialog(ctx: Context, onConfirmed: (String) -> Unit) {
    val input = EditText(ctx).apply {
        hint = "输入文件名（如: myscript）"
        setPadding(48, 32, 48, 32)
    }
    AlertDialog.Builder(ctx)
        .setTitle("保存脚本")
        .setMessage("文件名会自动添加 .js 后缀")
        .setView(input)
        .setPositiveButton("保存") { _, _ -> onConfirmed(input.text?.toString()?.trim() ?: "") }
        .setNegativeButton("取消", null)
        .show()
}
