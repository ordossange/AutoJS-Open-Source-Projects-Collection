package com.reflow.reader.ui

import android.Manifest
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import com.reflow.reader.data.RuleScheme
import com.reflow.reader.floating.FloatingBallService
import com.reflow.reader.reader.ReaderEngine
import kotlinx.coroutines.delay

private const val SCREEN_MAIN = "main"
private const val SCREEN_RULES = "rules"

@Composable
fun ReflowApp(vm: MainViewModel) {
    val context = LocalContext.current

    var screen by rememberSaveable { mutableStateOf(SCREEN_MAIN) }
    var settingsOpen by rememberSaveable { mutableStateOf(false) }
    var editorOpen by remember { mutableStateOf(false) }
    var editorTarget by remember { mutableStateOf<RuleScheme?>(null) }
    var notice by remember { mutableStateOf<Notice?>(null) }
    var nextNoticeId by remember { mutableStateOf(0L) }
    var pendingPlay by remember { mutableStateOf(false) }
    var notificationPermissionGranted by remember {
        mutableStateOf(hasNotificationPermission(context))
    }

    val startReadingNow: () -> Unit = {
        val content = vm.text
        if (content.isBlank()) {
            vm.emitMessage("请先输入或粘贴要朗读的文本")
        } else {
            ReaderEngine.play(content)
        }
    }

    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
    ) { granted ->
        notificationPermissionGranted = granted
        if (pendingPlay) {
            pendingPlay = false
            startReadingNow()
        }
    }

    val requestNotificationPermission: () -> Unit = {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }

    val overlayPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult(),
    ) {
        // Close the settings sheet first so the result message is visible on the
        // main window instead of sitting behind the sheet's dialog window.
        settingsOpen = false
        if (Settings.canDrawOverlays(context)) {
            vm.updateFloatyEnabled(true)
            FloatingBallService.prepare(context)
            vm.emitMessage("后台悬浮条已开启 · 切到其他应用后会在屏幕边缘显示")
        } else {
            vm.emitMessage("需要允许「显示在其他应用的上层」才能使用后台悬浮条")
        }
    }

    val requestOverlayPermission: () -> Unit = {
        val packageUri = Uri.parse("package:${context.packageName}")
        val appIntent = Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, packageUri)
        try {
            overlayPermissionLauncher.launch(appIntent)
        } catch (_: ActivityNotFoundException) {
            overlayPermissionLauncher.launch(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION))
        }
    }

    val startReading: () -> Unit = {
        if (vm.text.isBlank()) {
            vm.emitMessage("请先输入或粘贴要朗读的文本")
        } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            !hasNotificationPermission(context)
        ) {
            pendingPlay = true
            notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        } else {
            ReaderEngine.play(vm.text)
        }
    }

    val handleFloatyChange: (Boolean) -> Unit = { enabled ->
        if (enabled) {
            if (Settings.canDrawOverlays(context)) {
                vm.updateFloatyEnabled(true)
                FloatingBallService.prepare(context)
            } else {
                requestOverlayPermission()
            }
        } else {
            vm.updateFloatyEnabled(false)
            FloatingBallService.stop(context)
        }
    }

    LaunchedEffect(vm) {
        vm.events.collect { event ->
            when (event) {
                is UiEvent.Message -> {
                    nextNoticeId += 1L
                    notice = Notice(
                        id = nextNoticeId,
                        text = event.text,
                        action = event.action,
                        tone = if (event.action == MessageAction.EDIT_RULE) {
                            NoticeTone.ERROR
                        } else {
                            NoticeTone.INFO
                        },
                    )
                }
            }
        }
    }

    // Ordinary status messages fade away; an actionable error stays until the
    // reader dismisses it or fixes the rule.
    LaunchedEffect(notice?.id) {
        val current = notice ?: return@LaunchedEffect
        if (current.tone == NoticeTone.ERROR && current.action != null) return@LaunchedEffect
        delay(if (current.action != null) 6_500L else 4_000L)
        if (notice?.id == current.id) notice = null
    }

    val dismissNotice: () -> Unit = { notice = null }
    val handleNoticeAction: () -> Unit = {
        val action = notice?.action
        notice = null
        when (action) {
            MessageAction.UNDO -> vm.undo()
            MessageAction.EDIT_RULE -> {
                screen = SCREEN_RULES
                editorTarget = vm.currentRule
                editorOpen = true
            }

            null -> Unit
        }
    }

    BackHandler(
        enabled = screen == SCREEN_RULES && !editorOpen && !settingsOpen,
    ) {
        screen = SCREEN_MAIN
    }

    Box(modifier = Modifier.fillMaxSize()) {
        ReflowBackdrop()
        when (screen) {
            SCREEN_MAIN -> MainScreen(
                vm = vm,
                notice = notice,
                onNoticeAction = handleNoticeAction,
                onNoticeDismiss = dismissNotice,
                onOpenRules = { screen = SCREEN_RULES },
                onOpenSettings = { settingsOpen = true },
                onStartReading = startReading,
            )

            else -> RulesScreen(
                rules = vm.rules,
                currentRuleId = vm.currentRuleId,
                notice = notice,
                onNoticeAction = handleNoticeAction,
                onNoticeDismiss = dismissNotice,
                onBack = { screen = SCREEN_MAIN },
                onSelect = { rule ->
                    vm.selectRule(rule.id)
                    screen = SCREEN_MAIN
                },
                onEdit = { rule ->
                    editorTarget = rule
                    editorOpen = true
                },
                onNew = {
                    editorTarget = null
                    editorOpen = true
                },
                onDelete = { rule -> vm.deleteRule(rule.id) },
            )
        }
    }

    if (settingsOpen) {
        SettingsSheet(
            floatyEnabled = vm.floatyEnabled,
            onFloatyChange = handleFloatyChange,
            notificationPermissionGranted = notificationPermissionGranted,
            onRequestNotificationPermission = requestNotificationPermission,
            onDismiss = { settingsOpen = false },
        )
    }

    if (editorOpen) {
        RuleEditorDialog(
            rule = editorTarget,
            onDismiss = { editorOpen = false },
            onSave = { ruleId, name, pattern, replacement, mode ->
                vm.saveRule(ruleId, name, pattern, replacement, mode)
            },
        )
    }
}

private fun hasNotificationPermission(context: Context): Boolean =
    Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
        ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) ==
        PackageManager.PERMISSION_GRANTED
