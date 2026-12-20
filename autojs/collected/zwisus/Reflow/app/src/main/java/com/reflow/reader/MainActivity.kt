package com.reflow.reader

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.reflow.reader.floating.FloatingBallService
import com.reflow.reader.reader.ReaderEngine
import com.reflow.reader.ui.MainViewModel
import com.reflow.reader.ui.ReflowApp
import com.reflow.reader.ui.theme.ReflowTheme

class MainActivity : ComponentActivity() {
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        consumeSharedText(intent)
        setContent {
            ReflowTheme {
                ReflowApp(viewModel)
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        consumeSharedText(intent)
    }

    private fun consumeSharedText(intent: Intent?) {
        if (intent?.action != Intent.ACTION_SEND) return
        val sharedText = intent.getStringExtra(Intent.EXTRA_TEXT)
        if (!sharedText.isNullOrBlank()) {
            viewModel.importSharedText(sharedText)
        }
        // Do not re-import the same share payload if Android recreates the task.
        intent.action = Intent.ACTION_MAIN
        intent.removeExtra(Intent.EXTRA_TEXT)
    }

    override fun onStart() {
        super.onStart()
        FloatingBallService.onAppForeground(this)
    }

    override fun onResume() {
        super.onResume()
        ReaderEngine.retryInitializeIfNeeded()
        if (viewModel.floatyEnabled && !Settings.canDrawOverlays(this)) {
            viewModel.updateFloatyEnabled(false)
            FloatingBallService.stop(this)
        }
    }

    override fun onStop() {
        super.onStop()
        if (!isChangingConfigurations) {
            FloatingBallService.onAppBackground(this)
        }
    }
}
