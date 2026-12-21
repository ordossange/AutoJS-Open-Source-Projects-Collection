package org.shanling.richauto.ui.main.drawer

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import io.reactivex.android.schedulers.AndroidSchedulers
import kotlinx.coroutines.launch
import org.shanling.richauto.app.tool.FloatingButtonTool
import org.shanling.richauto.app.tool.JsonSocketClientTool
import org.shanling.richauto.app.tool.DiscoveryServiceTool
// import org.richauto.richauto.app.tool.JsonSocketServerTool // 服务端模式已移除
import org.shanling.richauto.core.accessibility.AccessibilityTool
import org.shanling.richauto.core.pref.Pref
import org.shanling.richauto.permission.DisplayOverOtherAppsPermission
import org.shanling.richauto.permission.IgnoreBatteryOptimizationsPermission
import org.shanling.richauto.permission.MediaProjectionPermission
import org.shanling.richauto.permission.PostNotificationsPermission
import org.shanling.richauto.permission.ShizukuPermission
import org.shanling.richauto.permission.UsageStatsPermission
import org.shanling.richauto.permission.WriteSecureSettingsPermission
import org.shanling.richauto.permission.WriteSystemSettingsPermission
import org.shanling.richauto.pluginclient.DevPluginService
import org.shanling.richauto.pluginclient.JsonSocketClient
// import org.richauto.richauto.pluginclient.JsonSocketServer // 服务端模式已移除
import org.shanling.richauto.service.AccessibilityService
import org.shanling.richauto.service.ForegroundService
import org.shanling.richauto.service.NotificationService
import org.shanling.richauto.theme.ThemeChangeNotifier
import org.shanling.richauto.theme.app.ColorSelectBaseActivity
import org.shanling.richauto.ui.floating.CircularMenu
import org.shanling.richauto.ui.floating.FloatyWindowManger
import org.shanling.richauto.ui.fragment.BindingDelegates.viewBinding
import org.shanling.richauto.ui.main.MainActivity
import org.shanling.richauto.ui.settings.AboutActivity
import org.shanling.richauto.auth.AuthService
import org.shanling.richauto.auth.LoginActivity
import com.bumptech.glide.Glide
import androidx.drawerlayout.widget.DrawerLayout
// import org.richauto.richauto.util.NetworkUtils // 服务端模式已移除
import org.shanling.richauto.util.ViewUtils
import org.shanling.richauto.util.ViewUtils.MODE
import org.shanling.richauto.BuildConfig
import org.shanling.richauto.R
import org.shanling.richauto.databinding.FragmentDrawerBinding
import org.greenrobot.eventbus.EventBus
import org.greenrobot.eventbus.Subscribe
import java.lang.ref.WeakReference

/**
 * Created by Stardust on Jan 30, 2017.
 * Modified by SuperMonster003 as of Nov 16, 2021.
 * Transformed by SuperMonster003 on Sep 19, 2022.
 */
open class DrawerFragment : Fragment() {

    private val binding by viewBinding(FragmentDrawerBinding::bind)

    private var privateDrawerMenu: RecyclerView? = null
    private var privateContext: WeakReference<Context?>? = null
    private var privateActivity: WeakReference<MainActivity?>? = null

    private var mContext
        set(value) {
            privateContext = WeakReference(value)
        }
        get() = privateContext!!.get()!!

    private var mActivity
        set(value) {
            privateActivity = WeakReference(value)
        }
        get() = privateActivity!!.get()!!

    private var mDrawerMenu
        set(value) {
            privateDrawerMenu = value
        }
        get() = privateDrawerMenu!!

    private lateinit var mAccessibilityServiceItem: DrawerMenuToggleableItem
    private lateinit var mForegroundServiceItem: DrawerMenuToggleableItem
    private lateinit var mFloatingWindowItem: DrawerMenuToggleableItem
    private lateinit var mClientModeItem: DrawerMenuDisposableItem
    // private lateinit var mServerModeItem: DrawerMenuDisposableItem // 服务端模式已移除
    private lateinit var mDiscoveryServiceItem: DrawerMenuToggleableItem
    private lateinit var mNotificationPostItem: DrawerMenuToggleableItem
    private lateinit var mNotificationAccessItem: DrawerMenuToggleableItem
    private lateinit var mUsageStatsPermissionItem: DrawerMenuToggleableItem
    private lateinit var mIgnoreBatteryOptimizationsItem: DrawerMenuToggleableItem
    private lateinit var mDisplayOverOtherAppsItem: DrawerMenuToggleableItem
    private lateinit var mWriteSystemSettingsItem: DrawerMenuToggleableItem
    private lateinit var mWriteSecuritySettingsItem: DrawerMenuToggleableItem
    private lateinit var mProjectMediaAccessItem: DrawerMenuToggleableItem
    private lateinit var mShizukuAccessItem: DrawerMenuToggleableItem
    private lateinit var mNightModeItem: DrawerMenuToggleableItem
    private lateinit var mAutoNightModeItem: DrawerMenuToggleableItem
    private lateinit var mKeepScreenOnWhenInForegroundItem: DrawerMenuToggleableItem
    private lateinit var mThemeColorItem: DrawerMenuShortcutItem
    private lateinit var mAboutAppAndDevItem: DrawerMenuShortcutItem
    private lateinit var mDocumentationItem: DrawerMenuShortcutItem

    private lateinit var mA11yTool: AccessibilityTool
    private val authService: AuthService
        get() = AuthService.getInstance(mContext)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        EventBus.getDefault().register(this)

        @SuppressLint("NotifyDataSetChanged")
        ThemeChangeNotifier.themeChanged.observe(this) {
            updateThemeColorSubtitle()
        }

        mContext = requireContext()

        mActivity = requireActivity() as MainActivity

        mA11yTool = AccessibilityTool(mContext)

        mAccessibilityServiceItem = DrawerMenuToggleableItem(
            object : AccessibilityService(mContext) {

                override fun refreshSubtitle(aimState: Boolean) {
                    val oldSubtitle = mAccessibilityServiceItem.subtitle
                    if (aimState) {
                        if (mA11yTool.serviceExists() && !mA11yTool.isServiceRunning()) {
                            mAccessibilityServiceItem.subtitle = context.getString(R.string.text_malfunctioning)
                        } else {
                            mAccessibilityServiceItem.subtitle = null
                        }
                    } else {
                        mAccessibilityServiceItem.subtitle = null
                    }
                    if (mAccessibilityServiceItem.subtitle != oldSubtitle) {
                        /* To refresh subtitle view. */
                        mAccessibilityServiceItem.isChecked = mAccessibilityServiceItem.isChecked
                    }
                    super.refreshSubtitle(aimState)
                }

            },
            R.drawable.ic_accessibility_black_48dp,
            R.string.text_a11y_service,
            DrawerMenuItem.DEFAULT_DIALOG_CONTENT,
            R.string.key_a11y_service,
        )

        mForegroundServiceItem = DrawerMenuToggleableItem(
            ForegroundService(mContext),
            R.drawable.ic_service_green,
            R.string.text_foreground_service,
            R.string.text_foreground_service_description,
            R.string.key_foreground_service,
        )

        mFloatingWindowItem = DrawerMenuToggleableItem(
            object : FloatingButtonTool(mContext) {
                override fun toggle(aimState: Boolean): Boolean = runCatching {
                    // @BeforeSuper
                    if (!aimState /* is to switch off */) {
                        FloatyWindowManger.getCircularMenu()?.let { circularMenu ->
                            if (circularMenu.isRecording) {
                                circularMenu.stopRecord()
                            }
                        }
                    }

                    super.toggle(aimState)

                    // @AfterSuper
                    // if (aimState /* is to switch on */) {
                    //     if (!mAccessibilityServiceItem.isChecked) {
                    //         mAccessibilityServiceItem.syncDelay()
                    //     }
                    // }
                }.isSuccess
            },
            R.drawable.ic_robot_64,
            R.string.text_floating_button,
            DrawerMenuItem.DEFAULT_DIALOG_CONTENT,
            R.string.key_floating_menu_shown,
        )

        JsonSocketClientTool(mContext).apply {
            mClientModeItem = DrawerMenuDisposableItem(this, R.drawable.ic_computer_black_48dp, R.string.text_client_mode).also {
                setClientModeItem(it)
            }
            setStateDisposable(
                JsonSocketClient.cxnState
                    .observeOn(AndroidSchedulers.mainThread())
                    .subscribe {
                        if (it.state == DevPluginService.State.DISCONNECTED) {
                            mClientModeItem.subtitle = null
                        }
                        consumeJsonSocketItemState(mClientModeItem, it)
                    })
            setOnConnectionException { e: Throwable ->
                mClientModeItem.setCheckedIfNeeded(false)
                ViewUtils.showToast(context, getString(R.string.error_connect_to_remote, e.message), true)
            }
            setOnConnectionDialogDismissed { mClientModeItem.setCheckedIfNeeded(false) }
            connectIfNotNormallyClosed()
        }

        // 服务端模式已移除
        // JsonSocketServerTool(mContext).apply {
        //     setStateDisposable(...)
        //     mServerModeItem = DrawerMenuDisposableItem(this, R.drawable.ic_smartphone_black_48dp, R.string.text_server_mode)
        //     connectIfNotNormallyClosed()
        // }

        mDiscoveryServiceItem = DrawerMenuToggleableItem(
            DiscoveryServiceTool(mContext),
            R.drawable.ic_cast_connected_black_48dp,
            R.string.text_network_discovery_service,
            R.string.text_network_discovery_service_description,
            R.string.key_network_discovery_service,
        ).apply {
            // 应用启动时自动启动服务（如果之前已启用）
            val tool = DiscoveryServiceTool(mContext)
            tool.startIfEnabled()
        }

        mNotificationPostItem = DrawerMenuToggleableItem(
            PostNotificationsPermission(mContext),
            R.drawable.ic_ali_notification,
            R.string.text_post_notifications_permission,
        )

        mNotificationAccessItem = DrawerMenuToggleableItem(
            NotificationService(mContext),
            R.drawable.ic_ali_notification,
            R.string.text_notification_access_permission,
        )

        mUsageStatsPermissionItem = DrawerMenuToggleableItem(
            UsageStatsPermission(mContext),
            R.drawable.ic_assessment_black_48dp,
            R.string.text_usage_stats_permission,
            R.string.text_usage_stats_permission_description,
        )

        mIgnoreBatteryOptimizationsItem = DrawerMenuToggleableItem(
            IgnoreBatteryOptimizationsPermission(mContext),
            R.drawable.ic_battery_std_black_48dp,
            R.string.text_ignore_battery_optimizations,
        )

        mDisplayOverOtherAppsItem = DrawerMenuToggleableItem(
            DisplayOverOtherAppsPermission(mContext),
            R.drawable.ic_layers_black_48dp,
            R.string.text_display_over_other_app,
        )

        mWriteSystemSettingsItem = DrawerMenuToggleableItem(
            WriteSystemSettingsPermission(mContext),
            R.drawable.ic_settings_black_48dp,
            R.string.text_write_system_settings,
        )

        mWriteSecuritySettingsItem = DrawerMenuToggleableItem(
            WriteSecureSettingsPermission(mContext),
            R.drawable.ic_security_black_48dp,
            R.string.text_write_secure_settings,
            R.string.text_write_secure_settings_description,
        )

        mProjectMediaAccessItem = DrawerMenuToggleableItem(
            MediaProjectionPermission(mContext),
            R.drawable.ic_cast_connected_black_48dp,
            R.string.text_project_media_access,
            R.string.text_project_media_access_description,
        )

        mShizukuAccessItem = DrawerMenuToggleableItem(
            ShizukuPermission(mContext),
            R.drawable.ic_app_shizuku_representative,
            R.string.text_shizuku_access,
            R.string.text_shizuku_access_description,
        )

        mAutoNightModeItem = DrawerMenuToggleableItem(
            object : DrawerMenuItemCustomHelper(mContext) {
                override fun toggle(): Boolean = runCatching {
                    val isTurningOn = !isActive
                    val isNightModeYes = ViewUtils.isNightModeYes(resources.configuration)
                    val mode = when {
                        isTurningOn -> MODE.FOLLOW
                        isNightModeYes -> MODE.NIGHT
                        else -> MODE.DAY
                    }
                    ViewUtils.setDefaultNightMode(mode)
                    if (isTurningOn) {
                        ViewUtils.isNightModeEnabled = ViewUtils.isSystemDarkModeEnabled(mContext)
                        Pref.putString(R.string.key_night_mode, MODE.FOLLOW.key)
                    } else {
                        when (isNightModeYes) {
                            true -> MODE.NIGHT.key
                            else -> MODE.DAY.key
                        }.let { Pref.putString(R.string.key_night_mode, it) }
                    }
                }.isSuccess

                override val isActive
                    get() = ViewUtils.isAutoNightModeEnabled

                override val isInMainThread = true
            },
            R.drawable.ic_automatic_brightness,
            R.string.text_auto_night_mode,
            DrawerMenuItem.DEFAULT_DIALOG_CONTENT,
            R.string.key_auto_night_mode_enabled,
        ).apply { isHidden = !ViewUtils.AutoNightMode.isFunctional() }

        mNightModeItem = DrawerMenuToggleableItem(
            object : DrawerMenuItemCustomHelper(mContext) {
                override fun toggle(): Boolean = runCatching {
                    if (!mAutoNightModeItem.isHidden) {
                        ViewUtils.isAutoNightModeEnabled = false
                    }
                    when (/* isTurningOn */ !isActive) {
                        true -> {
                            ViewUtils.setDefaultNightMode(MODE.NIGHT)
                            Pref.putString(R.string.key_night_mode, MODE.NIGHT.key)
                        }
                        else -> {
                            ViewUtils.setDefaultNightMode(MODE.DAY)
                            Pref.putString(R.string.key_night_mode, MODE.DAY.key)
                        }
                    }
                }.isSuccess

                override val isActive
                    get() = ViewUtils.isNightModeEnabled

                override val isInMainThread = true
            },
            R.drawable.ic_night_mode,
            R.string.text_night_mode,
            DrawerMenuItem.DEFAULT_DIALOG_CONTENT,
            R.string.key_night_mode_enabled,
        )

        mKeepScreenOnWhenInForegroundItem = DrawerMenuToggleableItem(
            object : DrawerMenuItemCustomHelper(mContext) {
                override val isActive: Boolean
                    get() = ViewUtils.isKeepScreenOnWhenInForegroundEnabled

                override fun toggle(): Boolean = runCatching {
                    when (/* isTurningOn */ !isActive) {
                        true -> ViewUtils.setKeepScreenOnWhenInForegroundFromLastEnabledState()
                        else -> ViewUtils.setKeepScreenOnWhenInForegroundDisabled()
                    }
                    refreshSubtitle(!isActive)
                }.isSuccess

                override fun refreshSubtitle(aimState: Boolean) {
                    val oldSubtitle = mKeepScreenOnWhenInForegroundItem.subtitle
                    val aimSubtitle = if (ViewUtils.isKeepScreenOnWhenInForegroundDisabled) null else {
                        val i = resources.getStringArray(R.array.keys_keep_screen_on_when_in_foreground).indexOf(Pref.keyKeepScreenOnWhenInForeground)
                        resources.getStringArray(R.array.values_keep_screen_on_when_in_foreground)[i]
                    }
                    if (mKeepScreenOnWhenInForegroundItem.subtitle != aimSubtitle) {
                        mKeepScreenOnWhenInForegroundItem.subtitle = aimSubtitle
                        if (mKeepScreenOnWhenInForegroundItem.subtitle != oldSubtitle) {
                            /* To refresh subtitle view. */
                            mKeepScreenOnWhenInForegroundItem.isChecked = mKeepScreenOnWhenInForegroundItem.isChecked
                        }
                    }
                    super.refreshSubtitle(aimState)
                }
            },
            R.drawable.ic_lightbulb_outline_black_48dp,
            R.string.text_keep_screen_on_when_in_foreground,
            DrawerMenuItem.DEFAULT_DIALOG_CONTENT,
        )

        mThemeColorItem = DrawerMenuShortcutItem(R.drawable.ic_personalize, R.string.text_theme_color)
            .setAction(Runnable { ColorSelectBaseActivity.startActivity(mContext) })
            .apply { subtitle = ColorSelectBaseActivity.getCurrentColorSummary(mContext) }

        mAboutAppAndDevItem = DrawerMenuShortcutItem(R.drawable.ic_about, R.string.text_about_app_and_developer)
            .setAction(Runnable { 
                AboutActivity.startActivity(mContext)
                closeDrawer()
            })
            .apply { subtitle = BuildConfig.VERSION_NAME }

        mDocumentationItem = DrawerMenuShortcutItem(R.drawable.ic_app_shortcut_docs_black, R.string.text_api_documentation)
            .setAction(Runnable {
                val intent = Intent(mContext, org.shanling.richauto.ui.doc.DocumentationActivity::class.java)
                intent.putExtra(org.shanling.richauto.ui.doc.DocumentationActivity.EXTRA_URL, "file:///android_asset/docs-html/index.html")
                mContext.startActivity(intent)
                closeDrawer()
            })
            .apply { subtitle = getString(R.string.text_view_api_docs) }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return FragmentDrawerBinding.inflate(inflater, container, false).root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mDrawerMenu = binding.drawerMenu
        initMenuItems()
        initMenuItemStates()
        setupListeners()
        updateUserInfo()
    }

    private fun setupListeners() {
        // 关于按钮
        binding.aboutMore?.setOnClickListener {
            AboutActivity.startActivity(mContext)
            closeDrawer()
        }
        
        // 设置版本号
        binding.appVersion?.text = "Version ${BuildConfig.VERSION_NAME}"
        
        // 用户信息区域点击事件（仅未登录时可跳转登录）
        binding.userInfoContainer?.setOnClickListener {
            if (!authService.isLoggedIn()) {
                // 未登录，跳转到登录页面
                val intent = Intent(mContext, LoginActivity::class.java)
                startActivity(intent)
                closeDrawer()
            }
        }
        
        // 操作按钮点击事件
        binding.userActionButton?.setOnClickListener {
            if (!authService.isLoggedIn()) {
                val intent = Intent(mContext, LoginActivity::class.java)
                startActivity(intent)
                closeDrawer()
            }
        }
        
        // 退出登录按钮
        binding.logoutButton?.setOnClickListener {
            handleLogout()
        }
    }
    
    /**
     * 处理登出
     */
    private fun handleLogout() {
        // 显示确认对话框
        androidx.appcompat.app.AlertDialog.Builder(mContext)
            .setTitle("确认退出")
            .setMessage("确定要退出登录吗？")
            .setPositiveButton("退出") { _, _ ->
                performLogout()
            }
            .setNegativeButton("取消", null)
            .show()
    }
    
    /**
     * 执行登出
     */
    private fun performLogout() {
        // 在协程中执行登出
        lifecycleScope.launch {
            try {
                val result = authService.logout()
                
                result.onSuccess {
                    ViewUtils.showToast(mContext, "已退出登录", false)
                    // 更新用户信息显示
                    updateUserInfo()
                    // 延迟关闭侧边栏，让用户看到状态更新
                    view?.postDelayed({
                        closeDrawer()
                    }, 500)
                }.onFailure { error ->
                    val errorMessage = error.message ?: "退出登录失败"
                    ViewUtils.showToast(mContext, errorMessage, true)
                    // 即使服务器登出失败，也清除本地数据，所以要更新UI
                    updateUserInfo()
                }
            } catch (e: Exception) {
                ViewUtils.showToast(mContext, "退出登录时发生错误: ${e.message}", true)
                // 发生异常时也更新UI
                updateUserInfo()
            }
        }
    }
    
    /**
     * 关闭侧边栏
     */
    private fun closeDrawer() {
        (mActivity as? MainActivity)?.let { activity ->
            val drawerLayout = activity.findViewById<DrawerLayout>(R.id.drawer_layout)
            drawerLayout?.closeDrawer(activity.findViewById(R.id.fragment_drawer))
        }
    }
    
    /**
     * 更新用户信息显示
     */
    private fun updateUserInfo() {
        val isLoggedIn = authService.isLoggedIn()
        val userInfo = if (isLoggedIn) authService.getUserInfo() else null
        
        // 更新昵称
        binding.userNickname?.text = if (userInfo != null) {
            userInfo.nickName ?: userInfo.userName ?: "用户"
        } else {
            getString(R.string.not_logged_in)
        }
        
        // 更新描述
        binding.userDescription?.text = if (userInfo != null) {
            getString(R.string.logged_in_as)
        } else {
            getString(R.string.click_to_login)
        }
        
        // 更新头像
        binding.userAvatar?.let { avatarView ->
            if (isLoggedIn) {
                // 已登录，使用user_info作为默认头像
                if (userInfo?.avatar != null && userInfo.avatar.isNotEmpty()) {
                    // 使用Glide加载用户自定义头像
                    try {
                        Glide.with(this)
                            .load(userInfo.avatar)
                            .placeholder(R.drawable.user_info)
                            .error(R.drawable.user_info)
                            .into(avatarView)
                    } catch (e: Exception) {
                        avatarView.setImageResource(R.drawable.user_info)
                    }
                } else {
                    // 已登录但无自定义头像，使用user_info
                    avatarView.setImageResource(R.drawable.user_info)
                }
            } else {
                // 未登录，使用profile_avatar_placeholder
                avatarView.setImageResource(R.drawable.profile_avatar_placeholder)
            }
        }
        
        // 显示/隐藏退出登录按钮
        binding.logoutSection?.visibility = if (isLoggedIn) View.VISIBLE else View.GONE
    }

    override fun onResume() {
        super.onResume()
        // 只有在视图创建后才同步菜单状态
        if (privateDrawerMenu != null) {
            syncMenuItemStates()
        }
        // 延迟更新用户信息，确保视图完全初始化
        view?.post {
            updateUserInfo()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        mClientModeItem.dispose()
        // mServerModeItem.dispose() // 服务端模式已移除
        // mActivity.unregisterReceiver(mReceiver)
        EventBus.getDefault().unregister(this)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        privateDrawerMenu = null
        privateContext = null
        privateActivity = null
    }

    @Suppress("unused", "UNUSED_PARAMETER")
    @Subscribe
    fun onCircularMenuStateChange(event: CircularMenu.StateChangeEvent) {
        // mFloatingWindowItem.toggle(event.currentState != CircularMenu.STATE_CLOSED)
    }

    @Subscribe
    @Suppress("unused", "UNUSED_PARAMETER")
    fun onDrawerOpened(event: Event.OnDrawerOpened) {
        // ViewCompat.getWindowInsetsController(mActivity.window.decorView)?.hide(WindowInsets.Type.systemBars())
        // 只有在视图创建后才同步菜单状态
        if (privateDrawerMenu != null) {
            syncMenuItemStates()
        }
        // 延迟更新用户信息，确保侧边栏动画完成后再刷新，避免布局冲突
        view?.postDelayed({
            updateUserInfo()
        }, 100)
    }

    @Subscribe
    @Suppress("unused", "UNUSED_PARAMETER")
    fun onDrawerClosed(event: Event.OnDrawerClosed) {
        // ViewCompat.getWindowInsetsController(mActivity.window.decorView)?.show(WindowInsets.Type.systemBars())
    }

    @Subscribe
    @Suppress("unused", "UNUSED_PARAMETER")
    fun onAccessibilityServiceStateChanged(event: Event.AccessibilityServiceStateChangedEvent) {
        mAccessibilityServiceItem.sync()
    }

    @Subscribe
    @Suppress("unused", "UNUSED_PARAMETER")
    fun onThemeColorLayoutSwitched(event: Event.ThemeColorLayoutSwitchedEvent) {
        updateThemeColorSubtitle()
    }

    private fun updateThemeColorSubtitle() {
        mThemeColorItem.subtitle = ColorSelectBaseActivity.getCurrentColorSummary(mContext)
        (mDrawerMenu.adapter as? DrawerMenuAdapter)?.notifyItemChanged(mThemeColorItem)
    }

    private fun initMenuItems() {
        drawerMenuAdapter = listOf(
            DrawerMenuGroup(R.string.text_service),
            mAccessibilityServiceItem,
            mForegroundServiceItem,
            DrawerMenuGroup(R.string.text_tools),
            mFloatingWindowItem,
            DrawerMenuGroup(R.string.text_connect_to_pc),
            mClientModeItem,
            mDiscoveryServiceItem,
            DrawerMenuGroup(R.string.text_permissions),
            mNotificationPostItem,
            mNotificationAccessItem,
            mUsageStatsPermissionItem,
            mIgnoreBatteryOptimizationsItem,
            mDisplayOverOtherAppsItem,
            mWriteSystemSettingsItem,
            mWriteSecuritySettingsItem,
            mProjectMediaAccessItem,
            mShizukuAccessItem,
            DrawerMenuGroup(R.string.text_about),
            mDocumentationItem,
            mAboutAppAndDevItem,
        ).let { items -> DrawerMenuAdapter(items.filterNot { it.isHidden }) }

        mDrawerMenu.apply {
            adapter = drawerMenuAdapter
            layoutManager = LinearLayoutManager(context)
        }
    }

    private fun initMenuItemStates() = listOf(
        mFloatingWindowItem,
        mForegroundServiceItem,
    ).forEach { it.selfActive() }

    private fun syncMenuItemStates() = listOf(
        mAccessibilityServiceItem,
        mForegroundServiceItem,
        mFloatingWindowItem,
        mClientModeItem,
        mDiscoveryServiceItem,
        // mServerModeItem, // 服务端模式已移除
        mNotificationPostItem,
        mNotificationAccessItem,
        mUsageStatsPermissionItem,
        mIgnoreBatteryOptimizationsItem,
        mDisplayOverOtherAppsItem,
        mWriteSystemSettingsItem,
        mWriteSecuritySettingsItem,
        mProjectMediaAccessItem,
        mShizukuAccessItem,
        mKeepScreenOnWhenInForegroundItem,
    ).forEach { it.sync() }

    private fun consumeJsonSocketItemState(item: DrawerMenuToggleableItem, state: DevPluginService.State) {
        item.setCheckedIfNeeded(state.state == DevPluginService.State.CONNECTED)
        item.isProgress = state.state == DevPluginService.State.CONNECTING
        state.exception?.let { e ->
            item.subtitle = null
            ViewUtils.showToast(mContext, e.message)
        }
    }

    companion object {

        lateinit var drawerMenuAdapter: DrawerMenuAdapter
            private set

        class Event {
            interface OnDrawerOpened
            interface OnDrawerClosed
            interface AccessibilityServiceStateChangedEvent
            interface ThemeColorLayoutSwitchedEvent
        }

    }

}