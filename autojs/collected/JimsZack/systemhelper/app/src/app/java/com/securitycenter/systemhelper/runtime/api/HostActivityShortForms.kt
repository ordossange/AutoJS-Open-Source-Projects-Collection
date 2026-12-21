package com.securitycenter.systemhelper.runtime.api

import android.app.Activity
import com.securitycenter.systemhelper.runtime.api.AppUtils.Companion.ActivityShortForm
import com.securitycenter.systemhelper.ui.doc.DocumentationActivity
import com.securitycenter.systemhelper.ui.log.LogActivity
import com.securitycenter.systemhelper.ui.main.MainActivity
import com.securitycenter.systemhelper.ui.project.BuildActivity
import com.securitycenter.systemhelper.ui.settings.AboutActivity
import com.securitycenter.systemhelper.ui.settings.PreferencesActivity

/**
 * The host pages of the activity short forms (docs/inrt-slim/ROADMAP.md D6, S2), registered by the app flavor in place of
 * [ActivityShortForms.PACKAGED_APP]. The `when` is exhaustive, so a new short form does not compile until it has a page here.
 * zh-CN: 页面简称对应的宿主页面 (docs/inrt-slim/ROADMAP.md D6, S2), 由 app 风味注册以取代 [ActivityShortForms.PACKAGED_APP].
 * `when` 是穷尽的, 新增简称在这里给出页面之前无法编译.
 */
object HostActivityShortForms : ActivityShortForms.Table {

    override fun targetOf(form: ActivityShortForm): Class<out Activity> = when (form) {
        ActivityShortForm.SETTINGS, ActivityShortForm.PREFERENCES, ActivityShortForm.PREF -> PreferencesActivity::class.java
        ActivityShortForm.DOCUMENTATION, ActivityShortForm.DOCS, ActivityShortForm.DOC -> DocumentationActivity::class.java
        ActivityShortForm.CONSOLE, ActivityShortForm.LOG -> LogActivity::class.java
        ActivityShortForm.HOMEPAGE, ActivityShortForm.HOME -> MainActivity::class.java
        ActivityShortForm.ABOUT -> AboutActivity::class.java
        ActivityShortForm.BUILD -> BuildActivity::class.java
    }

}
