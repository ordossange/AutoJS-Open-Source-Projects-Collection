package io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.pairing

import android.app.KeyguardManager
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.lifecycleScope
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.R
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.DebugAdapterRuntime
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.PairingAnswer
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.PairingRequest
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.ProbeTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * The confirmation screen of roadmap P3.5 (not exported, `:debug_adapter` process): who asks, from where, and the three
 * answers with the time left. It refuses touches through overlays and closes itself once the request is answered
 * elsewhere, runs out, or its connection leaves. Q160 A (decision T173): on Android 8.1+ it turns the screen on and shows
 * over the lock screen, so the full-screen intent wakes a sleeping phone; while the phone is locked, Deny answers at
 * once, but both Allow answers first ask the system to unlock and answer only after the unlock succeeded.
 * zh-CN: 路线图 P3.5 的确认页 (不导出, `:debug_adapter` 进程): 谁在请求, 来自哪里, 三个回答与剩余时间. 它拒绝透过叠加层的触摸, 请求在别处
 * 被回答, 超时或其连接离开后自行关闭. Q160 A (决策 T173): Android 8.1+ 上它点亮屏幕并显示在锁屏之上, 全屏意图因此能唤醒熄屏的手机; 手机锁定时
 * "拒绝" 立即回答, 两个 "允许" 先请系统解锁, 解锁成功后才回答.
 */
class PairingActivity : ComponentActivity() {

    private var requestId = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.decorView.filterTouchesWhenObscured = true
        val request = requestOf(intent)
        if (request == null || NotificationPairingPrompter.active.value?.id != request.id) {
            finish()
            return
        }
        requestId = request.id
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O_MR1) {
            setShowWhenLocked(true)
            setTurnScreenOn(true)
        }
        lifecycleScope.launch {
            NotificationPairingPrompter.active.collect { if (it?.id != requestId) finish() }
        }
        enableEdgeToEdge()
        setContent {
            ProbeTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    PairingScreen(request, ::answer)
                }
            }
        }
    }

    private fun answer(answer: PairingAnswer) {
        val keyguard = getSystemService(KeyguardManager::class.java)
        if (answer != PairingAnswer.DENY && Build.VERSION.SDK_INT >= Build.VERSION_CODES.O_MR1 && keyguard?.isKeyguardLocked == true) {
            // Allowing a computer to debug this phone needs the owner: unlock first (decision T173).
            // zh-CN: 允许电脑调试本机需要机主本人: 先解锁 (决策 T173).
            keyguard.requestDismissKeyguard(this, object : KeyguardManager.KeyguardDismissCallback() {
                override fun onDismissSucceeded() = deliver(answer)
            })
            return
        }
        deliver(answer)
    }

    private fun deliver(answer: PairingAnswer) {
        if (isFinishing || NotificationPairingPrompter.active.value?.id != requestId) return
        DebugAdapterRuntime.get(this).answerPairing(requestId, answer)
        finish()
    }

    internal companion object {

        private const val EXTRA_ID = "requestId"
        private const val EXTRA_CLIENT = "clientName"
        private const val EXTRA_ADDRESS = "address"
        private const val EXTRA_DEADLINE = "deadlineAt"

        fun intent(context: Context, request: PairingRequest): Intent = Intent(context, PairingActivity::class.java)
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_EXCLUDE_FROM_RECENTS)
            .putExtra(EXTRA_ID, request.id)
            .putExtra(EXTRA_CLIENT, request.clientName)
            .putExtra(EXTRA_ADDRESS, request.address)
            .putExtra(EXTRA_DEADLINE, request.deadlineAt)

        private fun requestOf(intent: Intent?): PairingRequest? {
            val id = intent?.getIntExtra(EXTRA_ID, 0) ?: 0
            if (id <= 0) return null
            return PairingRequest(
                id,
                intent?.getStringExtra(EXTRA_CLIENT).orEmpty(),
                intent?.getStringExtra(EXTRA_ADDRESS).orEmpty(),
                intent?.getLongExtra(EXTRA_DEADLINE, 0L) ?: 0L,
            )
        }

    }

}

@Composable
private fun PairingScreen(request: PairingRequest, onAnswer: (PairingAnswer) -> Unit) {
    var secondsLeft by remember { mutableLongStateOf(secondsUntil(request.deadlineAt)) }
    LaunchedEffect(request.id) {
        while (secondsLeft > 0) {
            delay(1_000L)
            secondsLeft = secondsUntil(request.deadlineAt)
        }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(stringResource(R.string.pairing_notification_title), style = MaterialTheme.typography.headlineSmall)
        Text(stringResource(R.string.pairing_screen_client, request.clientName), style = MaterialTheme.typography.bodyLarge)
        Text(stringResource(R.string.pairing_screen_address, request.address), style = MaterialTheme.typography.bodyLarge)
        Text(stringResource(R.string.pairing_screen_warning), style = MaterialTheme.typography.bodyMedium)
        Text(stringResource(R.string.pairing_screen_countdown, secondsLeft.toInt()), style = MaterialTheme.typography.bodyMedium)
        Button(onClick = { onAnswer(PairingAnswer.ALLOW_AND_REMEMBER) }, modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(R.string.pairing_action_allow_remember))
        }
        OutlinedButton(onClick = { onAnswer(PairingAnswer.ALLOW_ONCE) }, modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(R.string.pairing_action_allow_once))
        }
        TextButton(onClick = { onAnswer(PairingAnswer.DENY) }, modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(R.string.pairing_action_deny))
        }
    }
}

private fun secondsUntil(deadlineAt: Long): Long = ((deadlineAt - System.currentTimeMillis() + 999L) / 1_000L).coerceAtLeast(0L)
