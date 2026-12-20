/*
 * 免责声明：仅供个人学习、技术研究及合法用途。
 * SPDX-License-Identifier: Apache-2.0
 */
package org.openmobile.agent

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.util.Locale

class VoiceInputActivity : ComponentActivity(), RecognitionListener {
    private var recognizer: SpeechRecognizer? = null
    private var listening by mutableStateOf(false)
    private var text by mutableStateOf("")
    private var status by mutableStateOf("")
    private var localOnly by mutableStateOf(true)
    private var started = 0L
    private var firstPartial = false
    private var authorized = false
    private val permission = registerForActivityResult(ActivityResultContracts.RequestPermission()) {
        if (it && authorized) begin() else status = tr("未授权麦克风", "Microphone permission not granted")
    }
    private fun tr(zh: String, en: String) = if (AssistantPreferences.english(this)) en else zh

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.addFlags(android.view.WindowManager.LayoutParams.FLAG_SECURE)
        setContent {
            MaterialTheme {
                Surface(Modifier.fillMaxSize()) {
                    Column(Modifier.padding(22.dp).fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        Text(tr("语音输入", "Voice input"), style = MaterialTheme.typography.headlineMedium)
                        Text(tr("仅点击开始后使用麦克风。优先本地识别；系统语音服务可能联网。",
                            "Microphone runs only after Start. On-device recognition is preferred; the system provider may use a network."))
                        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                            Text(tr("仅使用本地识别", "On-device only"), Modifier.weight(1f))
                            Switch(localOnly, { if (!listening) localOnly = it }, enabled = !listening)
                        }
                        OutlinedTextField(text, { text = it.take(4000) }, label = { Text(tr("识别文字（可编辑）", "Transcript (editable)")) },
                            minLines = 3, modifier = Modifier.fillMaxWidth())
                        Text(status)
                        Button(onClick = {
                            if (listening) recognizer?.stopListening()
                            else {
                                authorized = true
                                if (checkSelfPermission(Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED) begin()
                                else permission.launch(Manifest.permission.RECORD_AUDIO)
                            }
                        }, modifier = Modifier.fillMaxWidth()) { Text(if (listening) tr("结束讲话", "Finish speaking") else tr("开始讲话", "Start speaking")) }
                        Button(onClick = { finishWithText() }, enabled = text.isNotBlank() && !listening,
                            modifier = Modifier.fillMaxWidth()) { Text(tr("使用文字", "Use transcript")) }
                        TextButton(onClick = { finish() }) { Text(tr("取消", "Cancel")) }
                    }
                }
            }
        }
    }

    private fun begin() {
        if (isFinishing || !authorized || listening) return
        closeRecognizer()
        val local = Build.VERSION.SDK_INT >= 31 && SpeechRecognizer.isOnDeviceRecognitionAvailable(this)
        if (localOnly && !local) {
            status = tr("设备没有可用的本地识别服务。可自行开启系统识别。", "No on-device recognizer available. Enable the system recognizer if desired.")
            return
        }
        if (!local && !SpeechRecognizer.isRecognitionAvailable(this)) {
            status = tr("未安装语音识别服务", "No speech recognition service available"); return
        }
        try {
            recognizer = if (local) SpeechRecognizer.createOnDeviceSpeechRecognizer(this)
                else SpeechRecognizer.createSpeechRecognizer(this)
            recognizer?.setRecognitionListener(this)
            val request = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
                putExtra(RecognizerIntent.EXTRA_LANGUAGE, if (AssistantPreferences.english(this@VoiceInputActivity)) "en-US" else "zh-CN")
                putExtra(RecognizerIntent.EXTRA_PREFER_OFFLINE, localOnly)
                putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1)
            }
            started = AgentMetrics.now(); firstPartial = false; listening = true; text = ""
            status = tr("正在聆听…", "Listening…")
            recognizer?.startListening(request)
        } catch (_: Exception) {
            closeRecognizer(); status = tr("无法启动识别", "Recognition could not start")
        }
    }
    private fun transcript(bundle: Bundle?): String =
        bundle?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)?.firstOrNull().orEmpty().take(4000)
    override fun onPartialResults(partialResults: Bundle?) {
        if (!listening) return
        val value = transcript(partialResults)
        if (value.isNotBlank()) {
            text = value
            if (!firstPartial) { firstPartial = true; AgentMetrics.record("Voice start to first partial", AgentMetrics.now() - started) }
        }
    }
    override fun onResults(results: Bundle?) {
        if (!listening) return
        val value = transcript(results)
        if (value.isNotBlank()) text = value
        AgentMetrics.record("Voice start to final transcript", AgentMetrics.now() - started)
        status = tr("识别完成，可修改后使用", "Transcript ready; edit if needed")
        closeRecognizer()
    }
    override fun onError(error: Int) {
        closeRecognizer(); status = tr("语音识别结束或失败：$error", "Recognition ended or failed: $error")
    }
    override fun onReadyForSpeech(params: Bundle?) {}
    override fun onBeginningOfSpeech() {}
    override fun onRmsChanged(rmsdB: Float) {}
    override fun onBufferReceived(buffer: ByteArray?) {}
    override fun onEndOfSpeech() { status = tr("正在完成识别…", "Finishing recognition…") }
    override fun onEvent(eventType: Int, params: Bundle?) {}
    private fun closeRecognizer() {
        listening = false
        recognizer?.let { runCatching { it.cancel() }; runCatching { it.destroy() } }
        recognizer = null
    }
    private fun finishWithText() {
        val value = text.trim()
        if (value.isEmpty()) return
        val ticket = intent.getLongExtra("voice_ticket", -1L)
        if (ticket >= 0) DeviceService.voiceResult(ticket, value)
        else setResult(RESULT_OK, Intent().putExtra("transcript", value))
        finish()
    }
    override fun onStop() { authorized = false; closeRecognizer(); super.onStop() }
    override fun onDestroy() { closeRecognizer(); super.onDestroy() }
}
