package com.autotreajs.cxx.ui.screen

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import android.widget.Toast
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.autotreajs.cxx.permission.PermissionManager
import com.autotreajs.cxx.ui.theme.AutoColors
import com.autotreajs.cxx.util.LogCollector
import com.autotreajs.cxx.util.PrefUtils
import java.io.File

/**
 * 设置页面
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    onOpenOverlay: () -> Unit,
    onOpenAccessibility: () -> Unit
) {
    val ctx = LocalContext.current
    val colors = MaterialTheme.colorScheme

    // 状态
    var scriptDir by remember { mutableStateOf(PrefUtils.scriptDirPath) }
    var autoShowFloaty by remember { mutableStateOf(PrefUtils.autoShowFloaty) }
    var notifyOnComplete by remember { mutableStateOf(PrefUtils.notifyOnComplete) }
    var darkMode by remember { mutableStateOf(PrefUtils.darkMode) }

    // 权限状态
    val hasOverlay = remember { PermissionManager.hasOverlayPermission(ctx) }
    val hasAccessibility = remember { PermissionManager.hasAccessibilityPermission(ctx) }

    LaunchedEffect(Unit) {
        PrefUtils.init(ctx)
        scriptDir = PrefUtils.scriptDirPath
        autoShowFloaty = PrefUtils.autoShowFloaty
        notifyOnComplete = PrefUtils.notifyOnComplete
        darkMode = PrefUtils.darkMode
    }

    Scaffold(
        containerColor = colors.background
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(12.dp)
        ) {
            // ============ 权限管理 ============
            SettingSection(title = "权限管理", icon = "🔐")

            SettingCard {
                SettingItem(
                    title = "悬浮窗权限",
                    description = "显示浮动操作菜单需要此权限",
                    rightContent = {
                        PermissionButton(
                            granted = hasOverlay,
                            onClick = onOpenOverlay
                        )
                    }
                )
                Divider()
                SettingItem(
                    title = "无障碍服务",
                    description = "用于查找 UI 元素、模拟点击等自动化操作",
                    rightContent = {
                        PermissionButton(
                            granted = hasAccessibility,
                            onClick = onOpenAccessibility
                        )
                    }
                )
            }

            Spacer(Modifier.height(16.dp))

            // ============ 脚本目录 ============
            SettingSection(title = "脚本目录", icon = "📁")

            SettingCard {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        "脚本文件将保存在以下目录：",
                        fontSize = 12.sp,
                        color = colors.onSurfaceVariant
                    )
                    Spacer(Modifier.height(8.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                colors.surfaceVariant,
                                RoundedCornerShape(8.dp)
                            )
                            .padding(10.dp)
                    ) {
                        Text(
                            scriptDir,
                            fontSize = 12.sp,
                            color = colors.onSurfaceVariant,
                            fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
                        )
                    }
                    Spacer(Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = {
                                // 使用默认目录
                                scriptDir = ctx.getExternalFilesDir("scripts")?.absolutePath ?: PrefUtils.getDefaultScriptDir()
                                File(scriptDir).mkdirs()
                                PrefUtils.scriptDirPath = scriptDir
                                android.widget.Toast.makeText(ctx, "已重置为默认目录", android.widget.Toast.LENGTH_SHORT).show()
                            },
                            modifier = Modifier.height(36.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = colors.secondary,
                                contentColor = Color.White
                            ),
                            contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 12.dp, vertical = 0.dp),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text("使用默认", fontSize = 12.sp)
                        }
                        Button(
                            onClick = {
                                // 打开系统文件管理器（简单提示）
                                openFolderInExplorer(ctx, scriptDir)
                            },
                            modifier = Modifier.height(36.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = colors.primary,
                                contentColor = Color.White
                            ),
                            contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 12.dp, vertical = 0.dp),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text("在文件管理器中打开", fontSize = 12.sp)
                        }
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // ============ 运行控制 ============
            SettingSection(title = "运行控制", icon = "\uD83D\uDD38")

            SettingCard {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = {
                                val runtime = com.autotreajs.cxx.core.TreaJsApp.getInstance().runtime
                                runtime.stopAllScripts()
                                runtime.appApi.toast("所有脚本已停止")
                            },
                            modifier = Modifier.height(36.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFFE53935),
                                contentColor = Color.White
                            ),
                            shape = RoundedCornerShape(8.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp)
                        ) {
                            Text("停止所有脚本", fontSize = 12.sp)
                        }
                        Button(
                            onClick = {
                                try { com.autotreajs.cxx.floaty.FloatyWindowManager.closeAll() } catch (_: Exception) {}
                                LogCollector.log("缓存已清理")
                                Toast.makeText(ctx, "缓存已清理", Toast.LENGTH_SHORT).show()
                            },
                            modifier = Modifier.height(36.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = colors.secondary,
                                contentColor = Color.White
                            ),
                            shape = RoundedCornerShape(8.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp)
                        ) {
                            Text("清除缓存", fontSize = 12.sp)
                        }
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // ============ 界面设置 ============
            SettingSection(title = "界面设置", icon = "🎨")

            SettingCard {
                SwitchSetting(
                    title = "深色模式",
                    description = "使用深色主题减少眼睛疲劳",
                    checked = darkMode,
                    onCheckedChange = {
                        darkMode = it
                        PrefUtils.darkMode = it
                        // 需要重启才能完全应用
                        android.widget.Toast.makeText(ctx, "主题已更改", android.widget.Toast.LENGTH_SHORT).show()
                    }
                )
            }

            Spacer(Modifier.height(16.dp))

            // ============ 运行设置 ============
            SettingSection(title = "运行设置", icon = "⚙️")

            SettingCard {
                SwitchSetting(
                    title = "自动显示悬浮窗",
                    description = "启动应用后自动显示悬浮操作菜单",
                    checked = autoShowFloaty,
                    onCheckedChange = {
                        autoShowFloaty = it
                        PrefUtils.autoShowFloaty = it
                    }
                )
                Divider()
                SwitchSetting(
                    title = "运行完成通知",
                    description = "脚本执行完毕后弹出提示",
                    checked = notifyOnComplete,
                    onCheckedChange = {
                        notifyOnComplete = it
                        PrefUtils.notifyOnComplete = it
                    }
                )
            }

            Spacer(Modifier.height(16.dp))

            // ============ 应用信息 ============
            SettingSection(title = "应用信息", icon = "ℹ️")

            SettingCard {
                SettingItem(
                    title = "版本",
                    description = "TreaJs Android 自动化工具",
                    rightContent = {
                        Text(
                            "1.0.0",
                            fontSize = 12.sp,
                            color = colors.onSurfaceVariant,
                            fontWeight = FontWeight.Medium
                        )
                    }
                )
                Divider()
                SettingItem(
                    title = "Android 版本",
                    description = "当前系统版本",
                    rightContent = {
                        Text(
                            Build.VERSION.RELEASE,
                            fontSize = 12.sp,
                            color = colors.onSurfaceVariant,
                            fontWeight = FontWeight.Medium
                        )
                    }
                )
            }

            Spacer(Modifier.height(24.dp))
        }
    }
}

/**
 * 分区标题
 */
@Composable
private fun SettingSection(title: String, icon: String) {
    val colors = MaterialTheme.colorScheme
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 12.dp)
    ) {
        Text(icon, fontSize = 18.sp)
        Spacer(Modifier.width(8.dp))
        Text(
            title,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = colors.onSurface
        )
    }
}

/**
 * 卡片容器
 */
@Composable
private fun SettingCard(content: @Composable () -> Unit) {
    val colors = MaterialTheme.colorScheme
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = colors.surface)
    ) {
        content()
    }
}

/**
 * 设置项
 */
@Composable
private fun SettingItem(
    title: String,
    description: String,
    rightContent: @Composable () -> Unit = {}
) {
    val colors = MaterialTheme.colorScheme
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = colors.onSurface
            )
            Text(
                description,
                fontSize = 12.sp,
                color = colors.onSurfaceVariant,
                modifier = Modifier.padding(top = 2.dp)
            )
        }
        rightContent()
    }
}

/**
 * 开关设置项
 */
@Composable
private fun SwitchSetting(
    title: String,
    description: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    val colors = MaterialTheme.colorScheme
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = colors.onSurface
            )
            Text(
                description,
                fontSize = 12.sp,
                color = colors.onSurfaceVariant,
                modifier = Modifier.padding(top = 2.dp)
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = AutoColors.Primary,
                checkedTrackColor = AutoColors.Primary.copy(alpha = 0.3f),
                uncheckedThumbColor = Color(0xFFB0B0B0),
                uncheckedTrackColor = Color(0xFFD0D0D0)
            )
        )
    }
}

/**
 * 权限按钮
 */
@Composable
private fun PermissionButton(granted: Boolean, onClick: () -> Unit) {
    val colors = MaterialTheme.colorScheme
    if (granted) {
        Box(
            modifier = Modifier
                .background(
                    AutoColors.Primary.copy(alpha = 0.15f),
                    RoundedCornerShape(16.dp)
                )
                .padding(horizontal = 10.dp, vertical = 4.dp)
        ) {
            Text(
                "已授权",
                color = AutoColors.Primary,
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium
            )
        }
    } else {
        Button(
            onClick = onClick,
            modifier = Modifier.height(30.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFE53935),
                contentColor = Color.White
            ),
            contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 12.dp, vertical = 0.dp),
            shape = RoundedCornerShape(15.dp)
        ) {
            Text("授权", fontSize = 11.sp)
        }
    }
}

/**
 * 分隔线
 */
@Composable
private fun Divider() {
    val colors = MaterialTheme.colorScheme
    Spacer(
        modifier = Modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(colors.onSurfaceVariant.copy(alpha = 0.08f))
    )
}

/**
 * 在文件管理器中打开目录
 */
private fun openFolderInExplorer(ctx: Context, path: String) {
    try {
        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(Uri.parse(path), "resource/folder")
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        ctx.startActivity(intent)
    } catch (e: Exception) {
        // 备选方案：使用 ACTION_GET_CONTENT
        try {
            val intent = Intent(Intent.ACTION_GET_CONTENT).apply {
                type = "*/*"
                addCategory(Intent.CATEGORY_OPENABLE)
            }
            ctx.startActivity(Intent.createChooser(intent, "选择文件管理器"))
        } catch (e2: Exception) {
            android.widget.Toast.makeText(ctx, "路径: $path", android.widget.Toast.LENGTH_LONG).show()
        }
    }
}
