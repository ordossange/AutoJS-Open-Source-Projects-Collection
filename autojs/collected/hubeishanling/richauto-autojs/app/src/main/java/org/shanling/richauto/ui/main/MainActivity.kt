package org.shanling.richauto.ui.main

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.Process
import android.view.Menu
import android.view.MenuItem
import android.view.View
import androidx.drawerlayout.widget.DrawerLayout
import androidx.fragment.app.Fragment
import androidx.viewpager.widget.ViewPager
import androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener
import com.google.android.material.tabs.TabLayout
import com.huaban.analysis.jieba.CharsDictionaryDatabase
import com.huaban.analysis.jieba.PhrasesDictionaryDatabase
import com.huaban.analysis.jieba.WordDictionaryDatabase
import org.shanling.richauto.AutoJs
import org.shanling.richauto.app.FragmentPagerAdapterBuilder
import org.shanling.richauto.app.FragmentPagerAdapterBuilder.StoredFragmentPagerAdapter
import org.shanling.richauto.app.OnActivityResultDelegate
import org.shanling.richauto.app.OnActivityResultDelegate.DelegateHost
import org.shanling.richauto.core.accessibility.AccessibilityTool
import org.shanling.richauto.core.image.capture.ScreenCapturerForegroundService
import org.shanling.richauto.core.permission.RequestPermissionCallbacks
import org.shanling.richauto.core.pref.Pref
import org.shanling.richauto.event.BackPressedHandler
import org.shanling.richauto.event.BackPressedHandler.DoublePressExit
import org.shanling.richauto.event.BackPressedHandler.HostActivity
import org.shanling.richauto.model.explorer.Explorers
import org.shanling.richauto.permission.DisplayOverOtherAppsPermission
import org.shanling.richauto.permission.ManageAllFilesPermission
import org.shanling.richauto.permission.PostNotificationsPermission
import org.shanling.richauto.runtime.api.WrappedShizuku
import org.shanling.richauto.service.ForegroundService
import org.shanling.richauto.theme.ThemeColorManager
import org.shanling.richauto.theme.ThemeColorManager.addViewBackground
import org.shanling.richauto.theme.widget.ThemeColorFloatingActionButton
import org.shanling.richauto.ui.BaseActivity
import org.shanling.richauto.ui.enhancedfloaty.FloatyService
import org.shanling.richauto.ui.explorer.ExplorerView
import org.shanling.richauto.ui.floating.FloatyWindowManger
import org.shanling.richauto.ui.log.LogActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import org.shanling.richauto.auth.AuthService
import org.shanling.richauto.ui.main.drawer.DrawerFragment.Companion.Event.OnDrawerClosed
import org.shanling.richauto.ui.main.drawer.DrawerFragment.Companion.Event.OnDrawerOpened
import org.shanling.richauto.ui.main.scripts.ExplorerFragment
import org.shanling.richauto.util.StringUtils.key
import org.shanling.richauto.util.UpdateUtils
import org.shanling.richauto.util.ViewUtils
import org.shanling.richauto.util.ViewUtils.setMenuIconsColorByThemeColorLuminance
import org.shanling.richauto.util.WorkingDirectoryUtils
import org.shanling.richauto.R
import org.shanling.richauto.databinding.ActivityMainBinding
import org.greenrobot.eventbus.EventBus
import com.afollestad.materialdialogs.MaterialDialog
import org.shanling.richauto.auth.VersionCheckData

/**
 * Modified by SuperMonster003 as of Dec 1, 2021.
 * Transformed by SuperMonster003 on May 11, 2023.
 */
class MainActivity : BaseActivity(), DelegateHost, HostActivity {

    override val handleStatusBarThemeColorAutomatically = false

    private lateinit var mViewPager: ViewPager
    private lateinit var mFab: ThemeColorFloatingActionButton
    private lateinit var mTab: TabLayout
    private lateinit var mToolbar: com.google.android.material.appbar.MaterialToolbar
    private lateinit var mPagerAdapter: StoredFragmentPagerAdapter
    private lateinit var mLogMenuItem: MenuItem
    private lateinit var mDrawerLayout: DrawerLayout

    private val mActivityResultMediator = OnActivityResultDelegate.Mediator()
    private val mRequestPermissionCallbacks = RequestPermissionCallbacks()
    private val mBackPressObserver = BackPressedHandler.Observer()
    private val mForeGroundService = ForegroundService(this)
    private val mA11yTool = AccessibilityTool(this)
    private val authService by lazy { AuthService.getInstance(this) }

    private val isCurrentPageDocs: Boolean
        get() {
            val pageTitle = mPagerAdapter.getPageTitle(mViewPager.currentItem)
            return pageTitle != null && getString(R.string.text_documentation).contentEquals(pageTitle)
        }

    private fun checkAppVersionAndMaybeBlock() {
        lifecycleScope.launch {
            authService.checkAppVersion().fold(
                onSuccess = { data ->
                    if (data.needUpdate) {
                        showAppUpdateDialog(data)
                    }
                },
                onFailure = {
                    showUpdateErrorDialog(it)
                }
            )
        }
    }

    private fun showAppUpdateDialog(data: VersionCheckData) {
        val title = data.updateTitle ?: data.message ?: "重要更新"
        val versionLine = data.versionName?.let { "\n版本: $it" } ?: ""
        val content = (data.updateContent ?: data.message ?: "") + versionLine

        val builder = MaterialDialog.Builder(this)
            .title(title)
            .content(content.ifBlank { "发现新版本" })
            .cancelable(false)
            .positiveText("立即更新")
            .onPositive { dialog, _ ->
                data.downloadUrl?.let { UpdateUtils.openUrl(this, it) }
                if (data.forceUpdate) {
                    finish()
                } else {
                    dialog.dismiss()
                }
            }

        if (data.forceUpdate) {
            builder
                .negativeText("退出应用")
                .onNegative { dialog, _ ->
                    dialog.dismiss()
                    finish()
                }
        } else {
            builder
                .negativeText("稍后")
                .onNegative { dialog, _ ->
                    dialog.dismiss()
                }
        }

        builder.show()
    }

    private fun showUpdateErrorDialog(error: Throwable?) {
        val message = error?.message?.takeIf { it.isNotBlank() } ?: "版本更新检查失败"
        MaterialDialog.Builder(this)
            .title("版本更新错误，请稍后再试")
            .content(message)
            .cancelable(false)
            .positiveText("退出应用")
            .onPositive { dialog, _ ->
                dialog.dismiss()
                finish()
            }
            .show()
    }

    val filesItemIndex: Int
        get() = findPageIndexByTitle(R.string.text_file)

    val docsItemIndex: Int
        get() = findPageIndexByTitle(R.string.text_documentation)

    private fun findPageIndexByTitle(titleRes: Int): Int {
        var i = 0
        while (i < mPagerAdapter.count) {
            val pageTitle = mPagerAdapter.getPageTitle(i)
            if (pageTitle != null && getString(titleRes).contentEquals(pageTitle)) {
                return i
            }
            i += 1
        }
        return -1
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        ActivityMainBinding.inflate(layoutInflater).also {
            setContentView(it.root)
            mViewPager = it.viewpager
            mFab = it.fab.apply { ViewUtils.excludeFloatingActionButtonFromBottomNavigationBar(this) }
            mTab = it.tab
            mToolbar = it.toolbar
            mDrawerLayout = findViewById(R.id.drawer_layout)
            addViewBackground(it.appBar)
            setUpToolbar()
            setUpTabViewPager(it)
            registerBackPressHandlers()
            setUpDrawer()
        }

        Pref.registerOnSharedPreferenceChangeListener { _, key ->
            if (key == key(R.string.key_keep_screen_on_when_in_foreground)) {
                ViewUtils.configKeepScreenOnWhenInForeground(this)
            }
        }

        WorkingDirectoryUtils.determineIfNeeded()
        ExplorerView.clearViewStates()

        FloatyWindowManger.refreshCircularMenuIfNeeded(this)

        PostNotificationsPermission(this).urgeIfNeeded()
        ManageAllFilesPermission(this).urgeIfNeeded()
        DisplayOverOtherAppsPermission(this).urgeIfNeeded()
        checkAppVersionAndMaybeBlock()
        
        // 验证用户登录状态
        verifyUserLoginStatus()
    }
    
    /**
     * 验证用户登录状态
     * 如果用户已登录，从服务器获取用户信息验证token是否有效
     * 如果验证失败，自动清除登录状态
     */
    private fun verifyUserLoginStatus() {
        // 只有在用户已登录的情况下才验证
        if (!authService.isLoggedIn()) {
            return
        }
        
        lifecycleScope.launch {
            val isValid = authService.verifyUserLoginStatus()
            if (!isValid) {
                android.util.Log.d("MainActivity", "用户登录状态验证失败，已清除登录状态")
                // 登录状态已被清除，可以触发UI更新（如侧边栏用户信息）
                // 这里可以发送事件通知其他组件更新
            } else {
                android.util.Log.d("MainActivity", "用户登录状态验证成功")
            }
        }
    }

    override fun onPostResume() {
        recreateIfNeeded()
        UpdateUtils.autoCheckForUpdatesIfNeededWithSnackbar(this)
        super.onPostResume()
    }

    override fun onStart() {
        super.onStart()
        WrappedShizuku.bindUserServiceIfNeeded()
    }

    private fun recreateIfNeeded() {
        if (shouldRecreateMainActivity) {
            shouldRecreateMainActivity = false
            recreate()
            Explorers.workspace().refreshAll()
        }
    }

    private fun registerBackPressHandlers() {
        mBackPressObserver.registerHandler(object : BackPressedHandler {
            override fun onBackPressed(activity: android.app.Activity): Boolean {
                if (mDrawerLayout.isDrawerOpen(findViewById(R.id.fragment_drawer))) {
                    mDrawerLayout.closeDrawer(findViewById(R.id.fragment_drawer))
                    return true
                }
                return false
            }
        })
        mBackPressObserver.registerHandler(DoublePressExit(this, R.string.text_press_again_to_exit))
    }

    private fun setUpToolbar() {
        mToolbar.also {
            setSupportActionBar(it)
            // 移除默认标题，使用自定义布局
        }
    }
    
    private fun setUpDrawer() {
        // 设置菜单按钮点击事件
        val menuButton = findViewById<android.widget.ImageButton>(R.id.menu_button)
        menuButton?.setOnClickListener {
            if (mDrawerLayout.isDrawerOpen(findViewById(R.id.fragment_drawer))) {
                mDrawerLayout.closeDrawer(findViewById(R.id.fragment_drawer))
            } else {
                mDrawerLayout.openDrawer(findViewById(R.id.fragment_drawer))
            }
        }
        
        // 设置DrawerLayout监听器
        mDrawerLayout.addDrawerListener(object : DrawerLayout.DrawerListener {
            override fun onDrawerSlide(drawerView: View, slideOffset: Float) {
                // 可以在这里添加滑动动画效果
            }
            
            override fun onDrawerOpened(drawerView: View) {
                EventBus.getDefault().post(object : OnDrawerOpened {})
            }
            
            override fun onDrawerClosed(drawerView: View) {
                EventBus.getDefault().post(object : OnDrawerClosed {})
            }
            
            override fun onDrawerStateChanged(newState: Int) {
                // 状态改变
            }
        })
    }
    
    fun toggleDrawer() {
        if (mDrawerLayout.isDrawerOpen(findViewById(R.id.fragment_drawer))) {
            mDrawerLayout.closeDrawer(findViewById(R.id.fragment_drawer))
        } else {
            mDrawerLayout.openDrawer(findViewById(R.id.fragment_drawer))
        }
    }

    private fun setUpTabViewPager(binding: ActivityMainBinding) {
        mPagerAdapter = FragmentPagerAdapterBuilder(this)
            .add(ExplorerFragment(), R.string.text_file)
            // 文档和任务tab已移除
            .build()
            .apply {
                setOnFragmentInstantiateListener { pos: Int, fragment: Fragment ->
                    val viewPagerFragment = fragment as ViewPagerFragment
                    viewPagerFragment.fab = mFab
                    if (pos == mViewPager.currentItem) {
                        viewPagerFragment.onPageShow()
                    }
                }
            }
        mViewPager.let {
            it.adapter = mPagerAdapter
            binding.tab.setupWithViewPager(it)
            // 只有一个tab时隐藏TabLayout
            binding.tab.visibility = View.GONE
            it.addOnPageChangeListener(object : SimpleOnPageChangeListener() {
                private var mPreviousFragment: ViewPagerFragment? = null
                override fun onPageSelected(position: Int) {
                    val fragment = mPagerAdapter.getStoredFragment(position) ?: return
                    mPreviousFragment?.onPageHide()
                    mPreviousFragment = fragment as ViewPagerFragment
                    mPreviousFragment?.onPageShow()
                }
            })
        }
    }

    override fun initThemeColors() {
        super.initThemeColors()
        setUpToolbarColors()
        setUpTabLayoutColors()
        setUpStatusBarIconLight()
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) {
            setUpStatusBarIconLight()
        }
    }

    private fun setUpToolbarColors() {
        mToolbar.setMenuIconsColorByThemeColorLuminance(this)
        // 移除了导航图标，不再需要设置其颜色
        // mToolbar.setNavigationIconColorByThemeColorLuminance(this)
    }

    private fun setUpTabLayoutColors() {
        val tabNormalColor: Int
        val tabSelectedColor: Int
        val tabSelectedIndicatorColor: Int
        when {
            ThemeColorManager.isLuminanceLight() -> {
                tabNormalColor = getColor(R.color.tab_text_dark)
                tabSelectedColor = getColor(R.color.tab_selected_text_dark)
                tabSelectedIndicatorColor = getColor(R.color.tab_indicator_dark)
            }
            else -> {
                tabNormalColor = getColor(R.color.tab_text_light)
                tabSelectedColor = getColor(R.color.tab_selected_text_light)
                tabSelectedIndicatorColor = getColor(R.color.tab_indicator_light)
            }
        }
        mTab.setTabTextColors(tabNormalColor, tabSelectedColor)
        mTab.setSelectedTabIndicatorColor(tabSelectedIndicatorColor)
    }

    private fun setUpStatusBarIconLight() {
        Handler(Looper.getMainLooper()).post {
            if (mDrawerLayout.isDrawerOpen(findViewById(R.id.fragment_drawer))) {
                setUpStatusBarIconLightByNightMode()
            } else {
                setUpStatusBarIconLightByThemeColor()
            }
        }
    }

    fun rebirth() {
        packageManager.getLaunchIntentForPackage(packageName)?.let {
            startActivity(Intent.makeRestartActivityTask(it.component))
        }
        exitCompletely()
    }

    fun exitCompletely() {
        FloatyWindowManger.hideCircularMenuAndSaveState()

        FloatyService.stopService()
        ScreenCapturerForegroundService.stopService()

        AutoJs.instance.scriptEngineService.stopAll()

        WordDictionaryDatabase.getInstance(applicationContext).close()
        CharsDictionaryDatabase.getInstance(applicationContext).close()
        PhrasesDictionaryDatabase.getInstance(applicationContext).close()

        mA11yTool.stopService(false)
        mForeGroundService.stopIfNeeded()
        WrappedShizuku.onDestroy()

        Process.killProcess(Process.myPid())
    }

    @Suppress("OVERRIDE_DEPRECATION")
    @SuppressLint("MissingSuperCall")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        mActivityResultMediator.onActivityResult(requestCode, resultCode, data)
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (mRequestPermissionCallbacks.onRequestPermissionsResult(requestCode, permissions, grantResults)) {
            return
        }
        if (getReadExternalStoragePermissionResult(permissions, grantResults) == PackageManager.PERMISSION_GRANTED) {
            Explorers.workspace().refreshAll()
        }
    }

    private fun getReadExternalStoragePermissionResult(permissions: Array<String>, grantResults: IntArray): Int {
        val i = permissions.indexOf(Manifest.permission.READ_EXTERNAL_STORAGE)
        return if (i > -1) grantResults[i] else PackageManager.PERMISSION_DENIED
    }

    override fun getOnActivityResultDelegateMediator() = mActivityResultMediator

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        val fragment = mPagerAdapter.getStoredFragment(mViewPager.currentItem)
        if ((fragment as? BackPressedHandler)?.onBackPressed(this) == true) {
            return
        }
        if (!mBackPressObserver.onBackPressed(this)) {
            @Suppress("DEPRECATION")
            super.onBackPressed()
        }
    }

    override fun getBackPressedObserver() = mBackPressObserver

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        mLogMenuItem = menu.findItem(R.id.action_log)
        setUpToolbarColors()
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == R.id.action_log) {
            LogActivity.launch(this)
            return true
        }
        return super.onOptionsItemSelected(item)
    }

    // 搜索功能已移除

    override fun onResume() {
        super.onResume()
        ViewUtils.configKeepScreenOnWhenInForeground(this)
    }

    override fun onDestroy() {
        super.onDestroy()
    }

    companion object {

        var shouldRecreateMainActivity = false

        @JvmStatic
        fun launch(context: Context) = context.startActivity(getIntent(context).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))

        @JvmStatic
        fun getIntent(context: Context?) = Intent(context, MainActivity::class.java)

    }

}
