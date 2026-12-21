package com.securitycenter.systemhelper.inrt.launch

import android.annotation.SuppressLint
import com.securitycenter.systemhelper.app.GlobalAppContext

/**
 * Created by Stardust on Mar 21, 2018.
 */
@SuppressLint("StaticFieldLeak")
object GlobalProjectLauncher: AssetsProjectLauncher("project", GlobalAppContext.get())
