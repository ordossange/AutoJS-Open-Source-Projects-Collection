package com.securitycenter.systemhelper.inrt

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import com.securitycenter.systemhelper.core.console.ConsoleImpl
import com.securitycenter.systemhelper.inrt.autojs.AutoJs
import com.securitycenter.systemhelper.inrt.launch.GlobalProjectLauncher
import com.securitycenter.systemhelper.project.ProjectConfig
import com.securitycenter.systemhelper.ui.BaseActivity
import com.securitycenter.systemhelper.util.ViewUtils
import com.securitycenter.systemhelper.R
import com.securitycenter.systemhelper.databinding.ActivityMainInrtBinding

class LogActivity : BaseActivity() {

    override val handleStatusBarThemeColorAutomatically = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setupView()
        if (intent.getBooleanExtra(EXTRA_LAUNCH_SCRIPT, false)) {
            val config = ProjectConfig.fromAssets(this, ProjectConfig.configFileOfDir("project")).launchConfig
            InrtLaunchGate(this, config, { GlobalProjectLauncher.launch(this) }, {}).begin()
        }
    }

    private fun setupView() {
        ActivityMainInrtBinding.inflate(layoutInflater).also { binding ->
            setContentView(binding.root)
            binding.toolbar.apply {
                setSupportActionBar(this)
                ViewUtils.setStatusBarIconLight(this@LogActivity, false)
            }
            binding.console.apply {
                setConsole(AutoJs.instance.globalConsole as ConsoleImpl)
            }
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        startActivity(Intent(this, SettingsActivity::class.java))
        return true
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main_inrt, menu)
        return true
    }

    companion object {

        const val EXTRA_LAUNCH_SCRIPT = "launch_script"

    }

}
