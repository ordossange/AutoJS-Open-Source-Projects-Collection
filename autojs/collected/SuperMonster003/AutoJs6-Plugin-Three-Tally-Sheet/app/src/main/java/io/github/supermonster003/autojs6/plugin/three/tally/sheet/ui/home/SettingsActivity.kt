package io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.home

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.core.net.toUri
import androidx.lifecycle.compose.dropUnlessResumed
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.BuildConfig
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.StandaloneActivity
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.release.ReleaseHistoryAssets
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.release.ReleaseHistoryScreen
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.release.loadReleaseHistory
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.settings.SettingsScreen
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.update.AppUpdateController
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.update.AppUpdateStore
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.update.UpdateDialogs

/**
 * The settings on their own (roadmap P12.6, D45x): "Settings" in the viewer's drawer opens them over the viewer, and
 * Back returns to it. [HomeActivity] is `singleTask`, so opening its settings from a viewer started by the toolbox would
 * close the viewer above it; this Activity holds the same settings and release history destinations instead.
 * zh-CN: 单独的设置页 (路线图 P12.6, D45x): 查看器抽屉的 "设置" 在查看器之上打开它, 返回键回到查看器. [HomeActivity] 是 `singleTask`, 从工具箱启动的
 * 查看器打开它的设置会关闭其上的查看器; 所以本 Activity 提供同样的设置与发行历史目的地.
 */
class SettingsActivity : StandaloneActivity() {

    private lateinit var updates: AppUpdateController

    private var settingsHolds = false

    override fun onCreate(savedInstanceState: Bundle?) {
        updates = AppUpdateController(AppUpdateStore.of(this), BuildConfig.VERSION_CODE.toLong())
        super.onCreate(savedInstanceState)
    }

    override fun onDestroy() {
        if (isFinishing) updates.cancel()
        super.onDestroy()
    }

    override fun holdsAppearance(): Boolean = settingsHolds || updates.state != null

    @Composable
    override fun Content() {
        val navigation = rememberNavController()
        NavHost(navController = navigation, startDestination = HomeActivity.ROUTE_SETTINGS) {
            composable(HomeActivity.ROUTE_SETTINGS) {
                SettingsScreen(
                    activity = this@SettingsActivity,
                    updates = updates,
                    onBack = dropUnlessResumed { finish() },
                    onReleaseHistory = { navigation.navigate(HomeActivity.ROUTE_HISTORY) { launchSingleTop = true } },
                    onHoldChange = { settingsHolds = it },
                )
            }
            composable(HomeActivity.ROUTE_HISTORY) {
                val entries = remember { releaseHistory() }
                ReleaseHistoryScreen(entries, onBack = dropUnlessResumed { navigation.popBackStack() })
            }
        }
        UpdateDialogs(
            updates,
            onOpenRelease = { url -> runCatching { startActivity(Intent(Intent.ACTION_VIEW, url.toUri())) } },
            onReleaseHistory = { navigation.openOnce(HomeActivity.ROUTE_HISTORY) },
        )
    }

    private fun releaseHistory() = loadReleaseHistory(ReleaseHistoryAssets.candidatesFor(resources.configuration.locales[0])) { path ->
        assets.open(path).use { it.readBytes().toString(Charsets.UTF_8) }
    }

    private fun NavHostController.openOnce(route: String) {
        if (currentBackStackEntry?.destination?.route != route) navigate(route) { launchSingleTop = true }
    }

    internal companion object {

        fun intent(context: Context): Intent = Intent(context, SettingsActivity::class.java)

    }

}
