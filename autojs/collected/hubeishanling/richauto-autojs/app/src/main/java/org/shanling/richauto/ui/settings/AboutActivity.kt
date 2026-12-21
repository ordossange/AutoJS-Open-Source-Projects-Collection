package org.shanling.richauto.ui.settings

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.view.View
import android.view.animation.AlphaAnimation
import com.afollestad.materialdialogs.MaterialDialog
import com.jaredrummler.android.widget.AnimatedSvgView
import org.shanling.richauto.ui.BaseActivity
import org.shanling.richauto.util.ClipboardUtils
import org.shanling.richauto.util.DeviceUtils
import org.shanling.richauto.util.ViewUtils
import org.shanling.richauto.BuildConfig
import org.shanling.richauto.R
import org.shanling.richauto.databinding.ActivityAboutBinding

/**
 * Created by Stardust on Feb 2, 2017.
 * Modified by SuperMonster003 as of Dec 1, 2021.
 */
open class AboutActivity : BaseActivity() {

    override val handleContentViewFromHorizontalNavigationBarAutomatically = false

    private lateinit var activityBinding: ActivityAboutBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        activityBinding = ActivityAboutBinding.inflate(layoutInflater).also {
            setContentView(it.root)
            it.version.text = BuildConfig.VERSION_NAME
            it.since.text = BuildConfig.VERSION_DATE
        }
        setToolbarAsBack(R.string.text_about)
        setupBindingListeners()
    }

    private fun setupBindingListeners() {
        // 点击GitHub链接复制地址
        activityBinding.githubUrl?.setOnClickListener {
            ClipboardUtils.setClip(this, getString(R.string.url_github_autojs6))
            ViewUtils.showToast(this, R.string.text_already_copied_to_clip)
        }

        // 点击QQ群号复制群号
        activityBinding.qqGroup?.setOnClickListener {
            copyQQGroupToClipboard()
        }

        activityBinding.iconAboutAppSvgView.setOnClickListener { showDeviceInfo() }
        activityBinding.iconAboutAppSvgView.setOnLongClickListener { true.also { launchDeveloperOptions() } }

        activityBinding.iconAboutApp.setOnClickListener { showDeviceInfo() }
        activityBinding.iconAboutApp.setOnLongClickListener { true.also { launchDeveloperOptions() } }
    }

    override fun onResume() {
        super.onResume()

        val appIconView = activityBinding.iconAboutApp
        val animatedSvgView = activityBinding.iconAboutAppSvgView

        val animationDuration: Long = 500

        val onStateChangeListener: (state: Int) -> Unit = { state ->
            if (state == AnimatedSvgView.STATE_FINISHED) {
                AlphaAnimation(0f, 1f).also {
                    it.duration = animationDuration
                    appIconView.apply { visibility = View.VISIBLE }.startAnimation(it)
                }
                AlphaAnimation(1f, 0f).also {
                    it.duration = animationDuration
                    animatedSvgView.apply { visibility = View.INVISIBLE }.startAnimation(it)
                }
            }
        }

        Handler(mainLooper).postDelayed({
            animatedSvgView.run {
                setOnStateChangeListener(onStateChangeListener)
                start()
            }
        }, 100)
    }

    //    @Click(R.id.github_1)
    //    void openGitHub() {
    //        IntentUtils.browse(this, getString(R.string.my_github));
    //    }

    //    @Click(R.id.email_1)
    //    void openEmailToSendMe() {
    //        String email = getString(R.string.email);
    //        IntentUtils.sendMailTo(this, email);
    //    }

    //    @Click(R.id.share)
    //    void share() {
    //        IntentUtils.shareText(this, getString(R.string.share_app));
    //    }


    private fun showDeviceInfo() {
        MaterialDialog.Builder(this)
            .title(R.string.text_app_and_device_info)
            .content(DeviceUtils.getDeviceSummaryWithSimpleAppInfo(this))
            .neutralText(R.string.dialog_button_copy)
            .onNeutral { d, _ ->
                ClipboardUtils.setClip(this, d.contentView?.text)
                ViewUtils.showToast(this, R.string.text_already_copied_to_clip)
            }
            .neutralColorRes(R.color.dialog_button_hint)
            .negativeText(R.string.dialog_button_dismiss)
            .build()
            .apply { window?.setBackgroundDrawableResource(R.color.about_app_dev_info_dialog_background) }
            .show()
    }

    private fun launchDeveloperOptions() {
        startActivity(Intent(this, DeveloperOptionsActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
    }

    private fun copyQQGroupToClipboard() {
        val qqGroupNumber = getString(R.string.developer_qq_group)
        ClipboardUtils.setClip(this, qqGroupNumber)
        ViewUtils.showToast(this, R.string.text_qq_group_copied)
    }

    companion object {

        fun startActivity(context: Context) {
            Intent(context, AboutActivity::class.java)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                .let { context.startActivity(it) }
        }

    }

}