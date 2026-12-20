package com.reflow.reader.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.reflow.reader.R
import com.reflow.reader.reader.ReaderEngine
import com.reflow.reader.reader.ReaderPhase
import com.reflow.reader.reader.ReaderUiState

private data class EditorActions(
    val onTextChange: (String) -> Unit,
    val onPaste: () -> Unit,
    val onClear: () -> Unit,
    val onCopy: () -> Unit,
    val onUndo: () -> Unit,
    val onRedo: () -> Unit,
    val onApply: () -> Unit,
    val onOpenRules: () -> Unit,
    val onOpenSettings: () -> Unit,
    val onEnterFocus: () -> Unit,
    val onExitFocus: () -> Unit,
    val onPlayPause: () -> Unit,
    val onReplay: () -> Unit,
    val onStop: () -> Unit,
)

@Composable
fun MainScreen(
    vm: MainViewModel,
    notice: Notice?,
    onNoticeAction: () -> Unit,
    onNoticeDismiss: () -> Unit,
    onOpenRules: () -> Unit,
    onOpenSettings: () -> Unit,
    onStartReading: () -> Unit,
) {
    var focusMode by rememberSaveable { mutableStateOf(false) }
    val clipboard = LocalClipboardManager.current
    val readerState = ReaderEngine.state
    val view = LocalView.current

    val isPlaying = readerState.phase == ReaderPhase.PLAYING
    DisposableEffect(isPlaying) {
        view.keepScreenOn = isPlaying
        onDispose { view.keepScreenOn = false }
    }

    val actions = EditorActions(
        onTextChange = vm::onTextChanged,
        onPaste = {
            val clip = clipboard.getText()?.text
            vm.onClipboardText(clip)
        },
        onClear = vm::clearText,
        onCopy = {
            if (vm.text.isEmpty()) {
                vm.emitMessage("没有可复制的文本")
            } else {
                clipboard.setText(AnnotatedString(vm.text))
                vm.notifyCopied()
            }
        },
        onUndo = vm::undo,
        onRedo = vm::redo,
        onApply = vm::applyCurrentRule,
        onOpenRules = onOpenRules,
        onOpenSettings = onOpenSettings,
        onEnterFocus = { focusMode = true },
        onExitFocus = { focusMode = false },
        onPlayPause = {
            when (readerState.phase) {
                ReaderPhase.PLAYING -> ReaderEngine.pause()
                ReaderPhase.PAUSED -> ReaderEngine.resume()
                ReaderPhase.PREPARING -> Unit
                else -> onStartReading()
            }
        },
        onReplay = { ReaderEngine.restart() },
        onStop = { ReaderEngine.stop() },
    )

    if (focusMode) {
        FocusEditor(
            text = vm.text,
            onTextChange = vm::onTextChanged,
            onExit = { focusMode = false },
            notice = notice,
            onNoticeAction = onNoticeAction,
            onNoticeDismiss = onNoticeDismiss,
        )
        return
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val imeVisible = WindowInsets.ime.getBottom(LocalDensity.current) > 0
        val wide = maxWidth >= 820.dp && maxHeight >= 480.dp && !imeVisible
        if (wide) {
            WideMain(
                vm = vm,
                readerState = readerState,
                actions = actions,
                notice = notice,
                onNoticeAction = onNoticeAction,
                onNoticeDismiss = onNoticeDismiss,
            )
        } else {
            CompactMain(
                vm = vm,
                readerState = readerState,
                actions = actions,
                imeVisible = imeVisible,
                notice = notice,
                onNoticeAction = onNoticeAction,
                onNoticeDismiss = onNoticeDismiss,
            )
        }
    }
}

@Composable
private fun CompactMain(
    vm: MainViewModel,
    readerState: ReaderUiState,
    actions: EditorActions,
    imeVisible: Boolean,
    notice: Notice?,
    onNoticeAction: () -> Unit,
    onNoticeDismiss: () -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding(),
        contentAlignment = Alignment.TopCenter,
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 760.dp)
                .fillMaxSize()
                .padding(horizontal = 18.dp, vertical = 6.dp),
        ) {
            if (!imeVisible) {
                MainHeader(
                    onOpenRules = actions.onOpenRules,
                    onOpenSettings = actions.onOpenSettings,
                )
                NoticeSlot(
                    notice = notice,
                    onAction = onNoticeAction,
                    onDismiss = onNoticeDismiss,
                    modifier = Modifier.fillMaxWidth(),
                )
                Spacer(Modifier.height(13.dp))
                RuleStrip(
                    rule = vm.currentRule,
                    onClick = actions.onOpenRules,
                )
                Spacer(Modifier.height(11.dp))
            } else {
                NoticeSlot(
                    notice = notice,
                    onAction = onNoticeAction,
                    onDismiss = onNoticeDismiss,
                    modifier = Modifier.fillMaxWidth(),
                    topPadding = 4.dp,
                    bottomPadding = 8.dp,
                )
            }
            EditorCard(
                vm = vm,
                actions = actions,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
            )
            if (!imeVisible) {
                Spacer(Modifier.height(11.dp))
                TransformButton(
                    transforming = vm.transforming,
                    onClick = actions.onApply,
                )
                Spacer(Modifier.height(11.dp))
                PlayerCard(
                    state = readerState,
                    onPlayPause = actions.onPlayPause,
                    onReplay = actions.onReplay,
                    onStop = actions.onStop,
                    onSpeedClick = actions.onOpenSettings,
                )
                Spacer(Modifier.height(2.dp))
            }
        }
    }
}

@Composable
private fun WideMain(
    vm: MainViewModel,
    readerState: ReaderUiState,
    actions: EditorActions,
    notice: Notice?,
    onNoticeAction: () -> Unit,
    onNoticeDismiss: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .padding(horizontal = 28.dp, vertical = 10.dp),
    ) {
        MainHeader(
            onOpenRules = actions.onOpenRules,
            onOpenSettings = actions.onOpenSettings,
        )
        NoticeSlot(
            notice = notice,
            onAction = onNoticeAction,
            onDismiss = onNoticeDismiss,
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(Modifier.height(16.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            horizontalArrangement = Arrangement.spacedBy(24.dp),
        ) {
            EditorCard(
                vm = vm,
                actions = actions,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
            )
            Column(
                modifier = Modifier
                    .width(352.dp)
                    .fillMaxHeight()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                RuleStrip(
                    rule = vm.currentRule,
                    onClick = actions.onOpenRules,
                )
                TransformButton(
                    transforming = vm.transforming,
                    onClick = actions.onApply,
                )
                PlayerCard(
                    state = readerState,
                    onPlayPause = actions.onPlayPause,
                    onReplay = actions.onReplay,
                    onStop = actions.onStop,
                    onSpeedClick = actions.onOpenSettings,
                )
                TipsCard()
                Spacer(Modifier.height(4.dp))
            }
        }
    }
}

@Composable
private fun MainHeader(
    onOpenRules: () -> Unit,
    onOpenSettings: () -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        ReflowMark(diameter = 42.dp)
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 11.dp),
        ) {
            Text(
                text = "Reflow",
                style = MaterialTheme.typography.headlineSmall,
                color = colors.onBackground,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = "整理 · 朗读 · 专注",
                style = MaterialTheme.typography.labelSmall,
                color = colors.onSurfaceVariant,
                letterSpacing = 0.5.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        HeaderPillButton(
            icon = R.drawable.ic_tune,
            label = "规则",
            onClick = onOpenRules,
        )
        Spacer(Modifier.width(6.dp))
        RoundIconButton(
            icon = R.drawable.ic_settings,
            contentDescription = "朗读与后台设置",
            onClick = onOpenSettings,
        )
    }
}

@Composable
private fun EditorCard(
    vm: MainViewModel,
    actions: EditorActions,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.colorScheme
    val fieldTextStyle = MaterialTheme.typography.bodyLarge.copy(
        fontFamily = FontFamily.Serif,
        fontSize = 18.sp,
        lineHeight = 31.sp,
        letterSpacing = 0.15.sp,
        color = colors.onSurface,
    )
    val placeholderStyle = fieldTextStyle.copy(color = colors.onSurfaceVariant.copy(alpha = 0.62f))
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(28.dp),
        color = colors.surface,
        border = BorderStroke(1.dp, colors.outlineVariant.copy(alpha = 0.62f)),
        shadowElevation = 1.dp,
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 20.dp, end = 8.dp, top = 7.dp, bottom = 3.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "待处理文本",
                    style = MaterialTheme.typography.titleSmall,
                    color = colors.onSurface,
                )
                Spacer(Modifier.width(8.dp))
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(colors.surfaceVariant.copy(alpha = 0.75f))
                        .padding(horizontal = 8.dp, vertical = 3.dp),
                ) {
                    Text(
                        text = formatCharCount(vm.text.length),
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.onSurfaceVariant,
                    )
                }
                Spacer(Modifier.weight(1f))
                IconButton(
                    onClick = actions.onEnterFocus,
                    modifier = Modifier.size(40.dp),
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_fullscreen),
                        contentDescription = "全屏专注编辑",
                        tint = colors.primary,
                        modifier = Modifier.size(21.dp),
                    )
                }
            }
            HorizontalDivider(
                modifier = Modifier.padding(horizontal = 20.dp),
                color = colors.outlineVariant.copy(alpha = 0.55f),
            )
            BasicTextField(
                value = vm.text,
                onValueChange = actions.onTextChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 20.dp, vertical = 6.dp),
                textStyle = fieldTextStyle,
                cursorBrush = SolidColor(colors.primary),
                decorationBox = { innerTextField ->
                    Box(Modifier.fillMaxSize()) {
                        if (vm.text.isEmpty()) {
                            Text(
                                text = "把文章、笔记或章节粘贴到这里…",
                                style = placeholderStyle,
                                modifier = Modifier.padding(top = 2.dp),
                            )
                        }
                        innerTextField()
                    }
                },
            )
            HorizontalDivider(
                modifier = Modifier.padding(horizontal = 20.dp),
                color = colors.outlineVariant.copy(alpha = 0.55f),
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                QuickActionButton(
                    icon = R.drawable.ic_paste,
                    label = "粘贴",
                    onClick = actions.onPaste,
                )
                QuickActionButton(
                    icon = R.drawable.ic_delete,
                    label = "清空",
                    onClick = actions.onClear,
                    enabled = vm.text.isNotEmpty(),
                )
                QuickActionButton(
                    icon = R.drawable.ic_copy,
                    label = "复制",
                    onClick = actions.onCopy,
                    enabled = vm.text.isNotEmpty(),
                )
                QuickActionButton(
                    icon = R.drawable.ic_undo,
                    label = "撤销",
                    onClick = actions.onUndo,
                    enabled = vm.canUndo,
                )
                QuickActionButton(
                    icon = R.drawable.ic_redo,
                    label = "重做",
                    onClick = actions.onRedo,
                    enabled = vm.canRedo,
                )
            }
        }
    }
}

@Composable
private fun TransformButton(
    transforming: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.colorScheme
    Button(
        onClick = onClick,
        enabled = !transforming,
        modifier = modifier
            .fillMaxWidth()
            .height(54.dp),
        shape = RoundedCornerShape(20.dp),
        contentPadding = PaddingValues(horizontal = 20.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = colors.primary,
            contentColor = colors.onPrimary,
            disabledContainerColor = colors.primary.copy(alpha = 0.58f),
            disabledContentColor = colors.onPrimary,
        ),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 2.dp,
            pressedElevation = 0.dp,
            disabledElevation = 0.dp,
        ),
    ) {
        if (transforming) {
            CircularProgressIndicator(
                modifier = Modifier.size(19.dp),
                color = colors.onPrimary,
                strokeWidth = 2.2.dp,
            )
            Spacer(Modifier.width(9.dp))
            Text(
                text = "正在处理文本…",
                style = MaterialTheme.typography.titleMedium,
            )
        } else {
            Icon(
                painter = painterResource(R.drawable.ic_sparkle),
                contentDescription = null,
                tint = colors.onPrimary,
                modifier = Modifier.size(20.dp),
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = "应用当前规则",
                style = MaterialTheme.typography.titleMedium,
            )
        }
    }
}

@Composable
private fun FocusEditor(
    text: String,
    onTextChange: (String) -> Unit,
    onExit: () -> Unit,
    notice: Notice?,
    onNoticeAction: () -> Unit,
    onNoticeDismiss: () -> Unit,
) {
    BackHandler(onBack = onExit)
    val colors = MaterialTheme.colorScheme
    val fieldTextStyle: TextStyle = MaterialTheme.typography.bodyLarge.copy(
        fontFamily = FontFamily.Serif,
        fontSize = 19.sp,
        lineHeight = 34.sp,
        letterSpacing = 0.15.sp,
        color = colors.onSurface,
    )
    val placeholderStyle = fieldTextStyle.copy(color = colors.onSurfaceVariant.copy(alpha = 0.62f))
    Box(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding(),
        contentAlignment = Alignment.TopCenter,
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 860.dp)
                .fillMaxSize()
                .padding(horizontal = 18.dp, vertical = 6.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                RoundIconButton(
                    icon = R.drawable.ic_fullscreen_exit,
                    contentDescription = "退出专注编辑",
                    onClick = onExit,
                )
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 12.dp),
                ) {
                    Text(
                        text = "专注编辑",
                        style = MaterialTheme.typography.titleLarge,
                        color = colors.onBackground,
                        maxLines = 1,
                    )
                    Text(
                        text = "${formatCharCount(text.length)} · 返回后继续整理与朗读",
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                Spacer(Modifier.width(8.dp))
                Button(
                    onClick = onExit,
                    shape = CircleShape,
                    contentPadding = PaddingValues(horizontal = 15.dp, vertical = 8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = colors.primaryContainer,
                        contentColor = colors.onPrimaryContainer,
                    ),
                    elevation = ButtonDefaults.buttonElevation(0.dp),
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_check),
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(Modifier.width(4.dp))
                    Text("完成", style = MaterialTheme.typography.labelLarge)
                }
            }
            NoticeSlot(
                notice = notice,
                onAction = onNoticeAction,
                onDismiss = onNoticeDismiss,
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(Modifier.height(12.dp))
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                shape = RoundedCornerShape(28.dp),
                color = colors.surface,
                border = BorderStroke(1.dp, colors.outlineVariant.copy(alpha = 0.62f)),
                shadowElevation = 1.dp,
            ) {
                BasicTextField(
                    value = text,
                    onValueChange = onTextChange,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 24.dp, vertical = 18.dp),
                    textStyle = fieldTextStyle,
                    cursorBrush = SolidColor(colors.primary),
                    decorationBox = { innerTextField ->
                        Box(Modifier.fillMaxSize()) {
                            if (text.isEmpty()) {
                                Text(
                                    text = "把文章、笔记或章节粘贴到这里…",
                                    style = placeholderStyle,
                                    modifier = Modifier.padding(top = 1.dp),
                                )
                            }
                            innerTextField()
                        }
                    },
                )
            }
        }
    }
}
