package io.github.supermonster003.autojs6.toolsample.ktsample

import android.app.Activity
import android.os.Bundle

/** Started by AutoJs6 to wake the plugin on systems that refuse to bind apps that never ran; it shows nothing. */
class WakeActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        finish()
    }
}
