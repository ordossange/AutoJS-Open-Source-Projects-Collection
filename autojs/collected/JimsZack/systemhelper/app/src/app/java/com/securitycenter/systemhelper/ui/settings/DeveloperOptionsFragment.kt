package com.securitycenter.systemhelper.ui.settings

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.preference.Preference
import androidx.preference.PreferenceFragmentCompat
import com.securitycenter.systemhelper.leakcanary.LeakCanarySetup
import com.securitycenter.systemhelper.ui.error.HangReportActivity
import com.securitycenter.systemhelper.ui.error.ProcessExitHistoryActivity
import com.securitycenter.systemhelper.util.ViewUtils.excludePaddingClippableViewFromBottomNavigationBar
import com.securitycenter.systemhelper.BuildConfig
import com.securitycenter.systemhelper.R

class DeveloperOptionsFragment : PreferenceFragmentCompat() {

    override fun onCreatePreferences(savedInstanceState: Bundle?, rootKey: String?) {
        setPreferencesFromResource(R.xml.fragment_developer_options, rootKey)
        findPreference<Preference>("process_exit_history")?.setOnPreferenceClickListener {
            startActivity(Intent(requireContext(), ProcessExitHistoryActivity::class.java))
            true
        }
        findPreference<Preference>("hang_reports")?.setOnPreferenceClickListener {
            HangReportActivity.launch(requireContext())
            true
        }
        // LeakCanary exists in debug builds only (docs/memory/ROADMAP.md T5).
        // zh-CN: LeakCanary 只存在于 debug 构建 (docs/memory/ROADMAP.md T5).
        findPreference<Preference>(getString(R.string.key_leakcanary_enabled))?.apply {
            isVisible = BuildConfig.DEBUG
            setOnPreferenceChangeListener { _, newValue ->
                LeakCanarySetup.apply(newValue == true)
                true
            }
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        listView.excludePaddingClippableViewFromBottomNavigationBar()
    }

}