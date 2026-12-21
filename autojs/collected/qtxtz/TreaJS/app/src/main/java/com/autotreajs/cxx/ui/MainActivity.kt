package com.autotreajs.cxx.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.autotreajs.cxx.permission.PermissionManager
import com.autotreajs.cxx.service.TreaJsFloatyService
import com.autotreajs.cxx.ui.screen.AboutScreen
import com.autotreajs.cxx.ui.screen.ConsoleScreen
import com.autotreajs.cxx.ui.screen.EditorScreen
import com.autotreajs.cxx.ui.screen.HomeScreen
import com.autotreajs.cxx.ui.screen.SamplesScreen
import com.autotreajs.cxx.ui.screen.SciFiSplash

import com.autotreajs.cxx.ui.screen.SettingsScreen
import com.autotreajs.cxx.ui.theme.AutoColors
import com.autotreajs.cxx.ui.theme.ThemeColors
import com.autotreajs.cxx.ui.theme.getTheme
import com.autotreajs.cxx.util.PrefUtils

class MainActivity : ComponentActivity() {
    // 使用 mutableStateOf 触发重组（Composable 上下文中访问才会触发）
    private val permRefreshSignal = androidx.compose.runtime.mutableIntStateOf(0)
    private var permRefreshTickInternal = 0

    private fun triggerPermRefresh() {
        permRefreshTickInternal++
        // 同步到 Compose 状态：在主线程的 Handler 上自增即可
        // 第一次 onCreate 后 setContent 中观察的 Compose 树会读取
        // 不在 onResume 里直接访问 mutableIntStateOf 以避免 @Composable 警告
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        lifecycle.addObserver(object : DefaultLifecycleObserver {
            override fun onResume(owner: LifecycleOwner) {
                permRefreshTickInternal++
                // 同步到 Compose 状态（intValue 写入是 @Composable 副作用，
                // 这里用 snapshot 写入避免约束，但状态实际变更需要 recompose 才会生效）
                runCatching {
                    androidx.compose.runtime.snapshots.Snapshot.withMutableSnapshot {
                        permRefreshSignal.intValue = permRefreshTickInternal
                    }
                }
                // 通知 AppModule 当前 Activity
                (application as? com.autotreajs.cxx.core.TreaJsApp)?.runtime?.appApi
                    ?.setCurrentActivity(this@MainActivity)
            }
            override fun onPause(owner: LifecycleOwner) {
                (application as? com.autotreajs.cxx.core.TreaJsApp)?.runtime?.appApi
                    ?.setCurrentActivity(null)
            }
        })

        setContent {
            var showSplash by remember { mutableStateOf(true) }

            if (showSplash) {
                SciFiSplash(
                    onFinished = { showSplash = false }
                )
            } else {
                // Splash 结束后按设置自动显示悬浮球（避免 Application 启动阶段过早显示）
                LaunchedEffect(Unit) {
                    if (PrefUtils.autoShowFloaty &&
                        PermissionManager.hasOverlayPermission(this@MainActivity)
                    ) {
                        TreaJsFloatyService.showCircularMenu(this@MainActivity)
                    }
                }
                val tick = permRefreshSignal.intValue
                key(tick) {
                    TreaJsApp(
                        onShowFloaty = {
                            if (!PermissionManager.hasOverlayPermission(this@MainActivity)) {
                                PermissionManager.requestOverlayPermission(this@MainActivity)
                            } else {
                                TreaJsFloatyService.showCircularMenu(this@MainActivity)
                            }
                        },
                        onOpenOverlay = { PermissionManager.requestOverlayPermission(this@MainActivity) },
                        onOpenAccessibility = { PermissionManager.requestAccessibilityPermission(this@MainActivity) }
                    )
                }
            }
        }
    }
}

/**
 * 重建 key - 当 key1 变化时强制重建子树以刷新权限/状态。
 * 使用 Compose 自带的 [androidx.compose.runtime.key] 真正按 key 缓存。
 */
@Composable
private fun <T> key(key: Any, block: @Composable () -> T): T =
    androidx.compose.runtime.key(key) { block() }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TreaJsApp(
    onShowFloaty: () -> Unit,
    onOpenOverlay: () -> Unit,
    onOpenAccessibility: () -> Unit
) {
    val navController = rememberNavController()
    val curRoute = navController.currentBackStackEntryAsState().value?.destination?.route ?: Routes.HOME
    var isDark by remember { mutableStateOf(PrefUtils.darkMode) }
    var menuExpanded by remember { mutableStateOf(false) }
    val theme = getTheme(isDark)

    // 监听主题变化
    LaunchedEffect(isDark) {
        PrefUtils.darkMode = isDark
    }

    val colorScheme = if (isDark) {
        darkColorScheme(
            primary = AutoColors.Primary,
            secondary = AutoColors.Secondary,
            tertiary = AutoColors.Accent,
            background = AutoColors.DarkBg,
            surface = AutoColors.DarkSurface,
            surfaceVariant = AutoColors.DarkSurfaceElevated,
            onPrimary = Color.White,
            onSecondary = Color.White,
            onBackground = AutoColors.DarkText,
            onSurface = AutoColors.DarkText,
            onSurfaceVariant = AutoColors.DarkTextSecondary,
            error = AutoColors.Error,
            onError = Color.White
        )
    } else {
        lightColorScheme(
            primary = AutoColors.PrimaryDark,
            secondary = AutoColors.SecondaryDark,
            tertiary = AutoColors.Accent,
            background = AutoColors.LightBg,
            surface = Color.White,
            surfaceVariant = AutoColors.LightSurfaceElevated,
            onBackground = AutoColors.LightText,
            onSurface = AutoColors.LightText,
            onSurfaceVariant = AutoColors.LightTextSecondary,
            error = AutoColors.Error,
            onError = Color.White
        )
    }

    MaterialTheme(colorScheme = colorScheme) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = colorScheme.background,
            topBar = {
                if (curRoute == Routes.HOME || curRoute == Routes.SAMPLES ||
                    curRoute == Routes.CONSOLE || curRoute == Routes.SETTINGS
                ) {
                    TopAppBar(
                        title = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                // Logo
                                Surface(
                                    color = AutoColors.Primary,
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier.size(28.dp)
                                ) {
                                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                        Text(
                                            "J",
                                            color = Color.White,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 14.sp
                                        )
                                    }
                                }
                                Spacer(Modifier.width(10.dp))
                                Text(
                                    getTitleForRoute(curRoute),
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = colorScheme.surface,
                            titleContentColor = colorScheme.onSurface
                        ),
                        actions = {
                            IconButton(onClick = { isDark = !isDark }) {
                                ThemeToggleIcon(isDark = isDark, contentDescription = "切换主题")
                            }
                            IconButton(onClick = onShowFloaty) {
                                FloatingBallIcon(tint = colorScheme.primary)
                            }
                            Box {
                                IconButton(onClick = { menuExpanded = true }) {
                                    Icon(Icons.Filled.MoreVert, "更多")
                                }
                                DropdownMenu(
                                    expanded = menuExpanded,
                                    onDismissRequest = { menuExpanded = false }
                                ) {
                                    DropdownMenuItem(
                                        text = { Text("关于") },
                                        leadingIcon = { Icon(Icons.Filled.Info, null) },
                                        onClick = {
                                            menuExpanded = false
                                            navController.navigate(Routes.ABOUT) { launchSingleTop = true }
                                        }
                                    )
                                }
                            }
                        }
                    )
                }
            },
            bottomBar = {
                if (!curRoute.startsWith(Routes.EDITOR) && curRoute != Routes.ABOUT) {
                    BottomNavigationBar(
                        currentRoute = curRoute,
                        onNavigate = { route ->
                            navController.navigate(route) {
                                popUpTo(navController.graph.startDestinationId)
                                launchSingleTop = true
                            }
                        },
                        theme = theme
                    )
                }
            }
        ) { innerPadding ->
            NavHost(
                navController,
                startDestination = Routes.HOME,
                modifier = Modifier.padding(innerPadding)
            ) {
                composable(Routes.HOME) {
                    HomeScreen(
                        onOpenEditor = { file -> navController.navigate(Routes.editor(file)) },
                        onNewScript = { navController.navigate(Routes.editor("")) }
                    )
                }
                composable(
                    "${Routes.EDITOR}?filePath={filePath}",
                    arguments = listOf(
                        navArgument("filePath") {
                            type = NavType.StringType
                            defaultValue = ""
                        }
                    )
                ) { backStackEntry ->
                    val filePath = backStackEntry.arguments?.getString("filePath") ?: ""
                    EditorScreen(
                        filePath = filePath,
                        onBack = { navController.popBackStack() },
                        onNavigateHome = {
                            navController.navigate(Routes.HOME) {
                                popUpTo(0) { inclusive = true }
                            }
                        }
                    )
                }
                composable(Routes.SAMPLES) { SamplesScreen() }
                composable(Routes.CONSOLE) { ConsoleScreen() }
                composable(Routes.SETTINGS) {
                    SettingsScreen(onOpenOverlay, onOpenAccessibility)
                }
                composable(Routes.ABOUT) { AboutScreen() }
            }
        }
        PermissionDialog(onOpenOverlay, onOpenAccessibility)
    }
}

/**
 * 获取当前路由的标题
 */
private fun getTitleForRoute(route: String): String = when (route) {
    Routes.HOME -> "脚本"
    Routes.SAMPLES -> "示例"
    Routes.CONSOLE -> "控制台"
    Routes.SETTINGS -> "设置"
    Routes.ABOUT -> "关于"
    else -> "TreaJs"
}

/**
 * 底部导航栏
 */
@Composable
private fun BottomNavigationBar(
    currentRoute: String,
    onNavigate: (String) -> Unit,
    theme: ThemeColors
) {
    NavigationBar(
        containerColor = theme.surface,
        tonalElevation = 8.dp
    ) {
        NavItem.items.forEach { item ->
            val isSelected = currentRoute == item.route
            NavigationBarItem(
                selected = isSelected,
                onClick = { onNavigate(item.route) },
                icon = {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier.padding(vertical = 4.dp)
                    ) {
                        Text(
                            text = item.icon,
                            fontSize = if (isSelected) 22.sp else 20.sp,
                            color = if (isSelected) theme.primary else theme.textSecondary
                        )
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text = item.label,
                            fontSize = 11.sp,
                            color = if (isSelected) theme.primary else theme.textSecondary,
                            fontWeight = if (isSelected) FontWeight.Medium else FontWeight.Normal
                        )
                    }
                },
                label = { }
            )
        }
    }
}

/**
 * 主题切换图标
 */
@Composable
private fun ThemeToggleIcon(isDark: Boolean, contentDescription: String) {
    val icon = if (isDark) "☀" else "\uD83C\uDF19"
    val tint = if (isDark) Color(0xFFFFC107) else Color(0xFF5C6BC0)
    Text(
        text = icon,
        fontSize = 20.sp,
        color = tint
    )
}

/**
 * 悬浮球图标
 */
@Composable
private fun FloatingBallIcon(tint: Color) {
    Box(
        modifier = Modifier
            .size(24.dp)
            .background(tint, RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .background(Color.White, RoundedCornerShape(4.dp))
        )
    }
}
