package com.reflow.reader.reader

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFocusRequest
import android.media.AudioManager
import android.media.MediaPlayer
import android.media.PlaybackParams
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.reflow.reader.data.AppPreferences
import com.reflow.reader.domain.TextSegmenter
import java.io.File
import java.util.Locale

/**
 * Process-wide reading state machine. All public methods and all callbacks run
 * on the main thread.
 *
 * Reading is split into two stages:
 *  1. TextToSpeech synthesizes each segment into a local WAV file.
 *  2. MediaPlayer plays that file, applying [ReaderUiState.speechRate] through
 *     PlaybackParams.
 *
 * The Xiaomi engine installed on the verified tablet implements
 * TextToSpeech.setSpeechRate() as `1 - rate / 1200`, which only changes speed
 * by a few percent, and ignores the per-request `rate` bundle parameter.
 * Routing playback through MediaPlayer gives real 0.8x–1.5x speed control on
 * that engine while remaining self-contained in the APK.
 */
object ReaderEngine {
    private const val TAG = "ReflowReader"
    private const val SYNTH_PREFIX = "reflow-synth:"
    private const val AUDIO_DIR = "reflow_tts"
    private const val BASE_RATE = 1.0f
    private enum class EngineStatus { UNINITIALIZED, INITIALIZING, READY, FAILED }

    private val mainHandler = Handler(Looper.getMainLooper())
    private lateinit var appContext: Context
    private lateinit var prefs: AppPreferences
    private var tts: TextToSpeech? = null
    private var engineStatus = EngineStatus.UNINITIALIZED
    private var languageReady = false
    private var pendingPlayText: String? = null
    private var generation = 0L

    private var player: MediaPlayer? = null
    private val filesReady = HashSet<Int>()
    private val synthesisErrors = HashMap<Int, Int>()
    private var synthesizingIndex: Int? = null
    private var waitingToPlayIndex: Int? = null

    private var audioManager: AudioManager? = null
    private var focusRequest: AudioFocusRequest? = null
    private var hasAudioFocus = false
    private var pausedByFocus = false

    var state by mutableStateOf(ReaderUiState())
        private set

    var engineReady by mutableStateOf(false)
        private set

    var engineMessage by mutableStateOf("正在连接系统语音引擎…")
        private set

    fun initialize(context: Context) {
        if (::appContext.isInitialized) return
        appContext = context.applicationContext
        prefs = AppPreferences(appContext)
        state = ReaderUiState(speechRate = prefs.loadSpeechRate())
        cleanupAudioDirectory()
        audioManager = appContext.getSystemService(AudioManager::class.java)
        engineStatus = EngineStatus.INITIALIZING
        engineMessage = "正在连接系统语音引擎…"
        tts = TextToSpeech(appContext) { status ->
            mainHandler.post { handleInit(status) }
        }
    }

    /** Retries engine discovery after the user returns from system TTS settings. */
    fun retryInitializeIfNeeded() {
        if (!::appContext.isInitialized) return
        if (state.phase == ReaderPhase.PLAYING ||
            state.phase == ReaderPhase.PAUSED ||
            state.phase == ReaderPhase.PREPARING
        ) return
        if (engineStatus == EngineStatus.READY && languageReady) return
        if (engineStatus == EngineStatus.INITIALIZING || engineStatus == EngineStatus.UNINITIALIZED) return

        generation++
        pendingPlayText = null
        releasePlayer()
        tts?.stop()
        tts?.shutdown()
        tts = null
        cleanupAudioDirectory()
        filesReady.clear()
        synthesisErrors.clear()
        synthesizingIndex = null
        waitingToPlayIndex = null
        engineStatus = EngineStatus.INITIALIZING
        engineReady = false
        languageReady = false
        engineMessage = "正在重新连接系统语音引擎…"
        tts = TextToSpeech(appContext) { status ->
            mainHandler.post { handleInit(status) }
        }
    }

    private fun handleInit(status: Int) {
        if (status != TextToSpeech.SUCCESS) {
            engineStatus = EngineStatus.FAILED
            engineReady = false
            engineMessage = "语音引擎初始化失败，请在系统设置中检查文字转语音"
            Log.w(TAG, "TTS init failed: $status")
            pendingPlayText?.let {
                pendingPlayText = null
                failReading("系统语音引擎不可用，请在系统「文字转语音」设置中检查语音引擎")
            }
            return
        }

        val engine = tts ?: return
        engine.setOnUtteranceProgressListener(progressListener)
        // Synthesis always uses the engine's baseline rate. User-selected speed
        // is applied by MediaPlayer during playback.
        val baseRateResult = engine.setSpeechRate(BASE_RATE)
        var languageResult = engine.setLanguage(Locale.SIMPLIFIED_CHINESE)
        if (languageResult == TextToSpeech.LANG_MISSING_DATA ||
            languageResult == TextToSpeech.LANG_NOT_SUPPORTED
        ) {
            languageResult = engine.setLanguage(Locale.CHINESE)
        }
        languageReady = languageResult != TextToSpeech.LANG_MISSING_DATA &&
            languageResult != TextToSpeech.LANG_NOT_SUPPORTED
        engineStatus = EngineStatus.READY
        if (languageReady) {
            engineReady = true
            engineMessage = "中文语音已就绪 · ${engine.defaultEngine?.takeIf { it.isNotBlank() } ?: "系统默认引擎"}"
        } else {
            engineReady = false
            engineMessage = "未检测到中文语音数据，请安装中文语音包"
        }
        Log.i(
            TAG,
            "TTS ready: languageReady=$languageReady engine=${engine.defaultEngine} baseRate=$baseRateResult",
        )

        val pending = pendingPlayText
        pendingPlayText = null
        if (pending != null) {
            if (languageReady) {
                startReadingNow(pending)
            } else {
                failReading("系统缺少中文语音数据，请在「文字转语音」设置中安装中文语音包")
            }
        }
    }

    fun play(text: String) {
        if (!::appContext.isInitialized) return
        if (text.isBlank()) {
            failReading("没有可朗读的文本")
            return
        }
        generation++
        pendingPlayText = text
        pausedByFocus = false
        releasePlayer()
        tts?.stop()
        filesReady.clear()
        synthesisErrors.clear()
        synthesizingIndex = null
        waitingToPlayIndex = null
        cleanupAudioDirectory()
        state = state.copy(
            phase = ReaderPhase.PREPARING,
            segments = emptyList(),
            index = 0,
            errorMessage = null,
        )
        ReaderService.onStateChanged(appContext, state)
        when (engineStatus) {
            EngineStatus.READY -> {
                pendingPlayText = null
                if (languageReady) {
                    startReadingNow(text)
                } else {
                    failReading("系统缺少中文语音数据，请在「文字转语音」设置中安装中文语音包")
                }
            }

            EngineStatus.FAILED -> {
                pendingPlayText = null
                failReading("系统语音引擎不可用，请在系统「文字转语音」设置中检查语音引擎")
            }

            else -> Unit
        }
    }

    private fun startReadingNow(text: String) {
        val segments = TextSegmenter.segment(text)
        if (segments.isEmpty()) {
            failReading("没有可朗读的文本")
            return
        }
        beginAudioSession(segments)
    }

    private fun beginAudioSession(segments: List<String>) {
        generation++
        releasePlayer()
        tts?.stop()
        filesReady.clear()
        synthesisErrors.clear()
        synthesizingIndex = null
        waitingToPlayIndex = null
        cleanupAudioDirectory()
        pausedByFocus = false
        acquireAudioFocus()
        state = state.copy(
            phase = ReaderPhase.PREPARING,
            segments = segments,
            index = 0,
            errorMessage = null,
        )
        ReaderService.onStateChanged(appContext, state)
        Log.d(TAG, "session ${generation} preparing ${segments.size} segments")
        requestSynthesis(0)
    }

    // ---------------------------------------------------------------------
    // Synthesis stage
    // ---------------------------------------------------------------------

    private fun requestSynthesis(index: Int) {
        if (index !in state.segments.indices) return
        if (filesReady.contains(index) || synthesizingIndex == index) return
        if (synthesisErrors.containsKey(index)) return
        val engine = tts
        if (engine == null || engineStatus != EngineStatus.READY || !languageReady) {
            handleSynthesisFailure(index, TextToSpeech.ERROR)
            return
        }
        val output = audioFile(index)
        output.parentFile?.mkdirs()
        if (output.exists()) output.delete()
        synthesizingIndex = index
        val params = Bundle().apply { putInt("rate", 100) }
        val utteranceId = "$SYNTH_PREFIX$generation:$index"
        val result = try {
            engine.synthesizeToFile(state.segments[index], params, output, utteranceId)
        } catch (e: RuntimeException) {
            Log.w(TAG, "synthesizeToFile failed", e)
            TextToSpeech.ERROR
        }
        Log.d(TAG, "synth request ${index + 1}/${state.total} result=$result")
        if (result == TextToSpeech.ERROR) {
            synthesizingIndex = null
            handleSynthesisFailure(index, TextToSpeech.ERROR)
        }
    }

    private fun parseSynthId(utteranceId: String?): Pair<Long, Int>? {
        if (utteranceId == null || !utteranceId.startsWith(SYNTH_PREFIX)) return null
        val parts = utteranceId.removePrefix(SYNTH_PREFIX).split(':')
        if (parts.size != 2) return null
        val session = parts[0].toLongOrNull() ?: return null
        val index = parts[1].toIntOrNull() ?: return null
        return session to index
    }

    private fun onSynthesisReady(session: Long, index: Int) {
        if (session != generation) return
        if (synthesizingIndex == index) synthesizingIndex = null
        val output = audioFile(index)
        if (!output.exists() || output.length() <= 44L) {
            handleSynthesisFailure(index, TextToSpeech.ERROR_SYNTHESIS)
            return
        }
        filesReady.add(index)
        Log.d(TAG, "synth ready ${index + 1}/${state.total} bytes=${output.length()}")
        maybeStartReadySegment()
    }

    private fun maybeStartReadySegment() {
        if (player != null) return
        val next = waitingToPlayIndex
        if (next != null && filesReady.contains(next)) {
            startSegmentPlayback(next)
        } else if (state.phase == ReaderPhase.PREPARING && filesReady.contains(0)) {
            startSegmentPlayback(0)
        }
    }

    private fun handleSynthesisFailure(index: Int, errorCode: Int) {
        if (synthesizingIndex == index) synthesizingIndex = null
        synthesisErrors[index] = errorCode
        Log.w(TAG, "synth failed ${index + 1}/${state.total}: $errorCode")
        if (player == null && (waitingToPlayIndex == index || index == 0)) {
            failReading(synthesisErrorMessage(errorCode))
        }
    }

    private fun synthesisErrorMessage(errorCode: Int): String {
        val reason = when (errorCode) {
            TextToSpeech.ERROR_SYNTHESIS -> "语音合成失败"
            TextToSpeech.ERROR_SERVICE -> "语音服务不可用"
            TextToSpeech.ERROR_OUTPUT -> "音频输出失败"
            TextToSpeech.ERROR_NETWORK -> "语音服务需要网络"
            TextToSpeech.ERROR_NETWORK_TIMEOUT -> "语音服务网络超时"
            TextToSpeech.ERROR_INVALID_REQUEST -> "语音请求无效"
            -9 -> "语音引擎资源不足"
            TextToSpeech.ERROR_NOT_INSTALLED_YET -> "语音数据尚未安装完成"
            else -> "语音引擎返回错误"
        }
        return "$reason（$errorCode），可在朗读设置中更换系统语音引擎"
    }

    // ---------------------------------------------------------------------
    // Playback stage
    // ---------------------------------------------------------------------

    private fun startSegmentPlayback(index: Int) {
        if (index !in state.segments.indices) return
        if (!filesReady.contains(index)) {
            val failure = synthesisErrors[index]
            if (failure != null) {
                failReading(synthesisErrorMessage(failure))
            } else {
                waitingToPlayIndex = index
                requestSynthesis(index)
            }
            return
        }
        releasePlayer()
        val mp = MediaPlayer()
        try {
            mp.setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                    .build()
            )
            mp.setDataSource(audioFile(index).absolutePath)
            mp.prepare()
            applyPlaybackRate(mp, state.speechRate)
            mp.setOnCompletionListener {
                mainHandler.post { if (player === mp) handleSegmentCompleted() }
            }
            mp.setOnErrorListener { _, what, extra ->
                mainHandler.post { if (player === mp) failReading("音频播放失败（$what/$extra）") }
                true
            }
            player = mp
            mp.start()
        } catch (e: Exception) {
            if (player === mp) player = null
            runCatching { mp.release() }
            Log.w(TAG, "MediaPlayer start failed", e)
            failReading("无法播放朗读音频：${e.message ?: "未知错误"}")
            return
        }
        waitingToPlayIndex = null
        state = state.copy(phase = ReaderPhase.PLAYING, index = index, errorMessage = null)
        ReaderService.onStateChanged(appContext, state)
        Log.d(TAG, "playing ${index + 1}/${state.total} rate=${state.speechRate} bytes=${audioFile(index).length()}")
        requestSynthesis(index + 1)
    }

    private fun applyPlaybackRate(mp: MediaPlayer, rate: Float) {
        try {
            mp.playbackParams = PlaybackParams().setSpeed(rate).setPitch(1.0f)
        } catch (e: Exception) {
            Log.w(TAG, "Unable to apply playback speed $rate", e)
        }
    }

    private fun handleSegmentCompleted() {
        if (state.phase != ReaderPhase.PLAYING) return
        val completed = state.index
        Log.d(TAG, "segment completed ${completed + 1}/${state.total} rate=${state.speechRate}")
        releasePlayer()
        val next = completed + 1
        if (next >= state.total) {
            finishReading()
            return
        }
        synthesisErrors[next]?.let {
            failReading(synthesisErrorMessage(it))
            return
        }
        if (filesReady.contains(next)) {
            startSegmentPlayback(next)
            return
        }
        waitingToPlayIndex = next
        state = state.copy(phase = ReaderPhase.PREPARING)
        ReaderService.onStateChanged(appContext, state)
        requestSynthesis(next)
    }

    private fun releasePlayer() {
        val mp = player
        player = null
        if (mp != null) {
            runCatching {
                mp.setOnCompletionListener(null)
                mp.setOnErrorListener(null)
                mp.reset()
                mp.release()
            }
        }
    }

    private fun audioRoot(): File = File(appContext.cacheDir, AUDIO_DIR)

    private fun sessionDirectory(): File = File(audioRoot(), "s$generation")

    private fun audioFile(index: Int): File = File(sessionDirectory(), "segment_$index.wav")

    private fun cleanupAudioDirectory() {
        if (!::appContext.isInitialized) return
        runCatching { audioRoot().deleteRecursively() }
    }

    // ---------------------------------------------------------------------
    // Controls
    // ---------------------------------------------------------------------

    fun pause() = pauseInternal(byFocus = false)

    private fun pauseInternal(byFocus: Boolean) {
        if (state.phase != ReaderPhase.PLAYING) return
        val mp = player
        if (mp == null) {
            failReading("朗读音频已释放，请重新开始")
            return
        }
        if (!mp.isPlaying) {
            // The segment is just finishing; let its completion callback advance
            // to the next segment instead of freezing a finished MediaPlayer.
            return
        }
        runCatching { mp.pause() }.onFailure {
            Log.w(TAG, "Unable to pause playback", it)
            failReading("无法暂停朗读音频")
            return
        }
        if (byFocus) {
            pausedByFocus = true
        } else {
            pausedByFocus = false
            abandonAudioFocus()
        }
        state = state.copy(phase = ReaderPhase.PAUSED, errorMessage = null)
        ReaderService.onStateChanged(appContext, state)
        Log.d(TAG, "paused byFocus=$byFocus at ${state.index + 1}/${state.total}")
    }

    fun resume() {
        if (state.phase != ReaderPhase.PAUSED) return
        val mp = player
        if (mp == null) {
            failReading("朗读音频已释放，请重新开始")
            return
        }
        pausedByFocus = false
        acquireAudioFocus()
        try {
            applyPlaybackRate(mp, state.speechRate)
            mp.start()
        } catch (e: Exception) {
            Log.w(TAG, "Unable to resume playback", e)
            failReading("无法继续朗读音频：${e.message ?: "未知错误"}")
            return
        }
        state = state.copy(phase = ReaderPhase.PLAYING, errorMessage = null)
        ReaderService.onStateChanged(appContext, state)
        Log.d(TAG, "resumed at ${state.index + 1}/${state.total} rate=${state.speechRate}")
    }

    fun restart() {
        if (state.segments.isEmpty()) return
        if (engineStatus != EngineStatus.READY || !languageReady) {
            failReading("系统语音引擎当前不可用")
            return
        }
        Log.d(TAG, "restart requested at rate=${state.speechRate}")
        beginAudioSession(state.segments)
    }

    fun stop() {
        if (state.phase == ReaderPhase.IDLE) return
        generation++
        pendingPlayText = null
        pausedByFocus = false
        releasePlayer()
        tts?.stop()
        filesReady.clear()
        synthesisErrors.clear()
        synthesizingIndex = null
        waitingToPlayIndex = null
        cleanupAudioDirectory()
        abandonAudioFocus()
        state = state.copy(
            phase = ReaderPhase.IDLE,
            segments = emptyList(),
            index = 0,
            errorMessage = null,
        )
        ReaderService.onStateChanged(appContext, state)
        Log.d(TAG, "stopped")
    }

    fun setSpeechRate(rate: Float) {
        val clamped = rate.coerceIn(0.6f, 2.0f)
        prefs.saveSpeechRate(clamped)
        state = state.copy(speechRate = clamped)
        val mp = player
        if (mp != null && state.phase == ReaderPhase.PLAYING) {
            // MediaPlayer applies PlaybackParams live, so the current segment
            // immediately continues at the new speed without restarting.
            applyPlaybackRate(mp, clamped)
        }
        Log.d(TAG, "speech rate=$clamped phase=${state.phase} player=${mp != null}")
    }

    private fun finishReading() {
        generation++
        releasePlayer()
        pausedByFocus = false
        abandonAudioFocus()
        filesReady.clear()
        synthesisErrors.clear()
        synthesizingIndex = null
        waitingToPlayIndex = null
        cleanupAudioDirectory()
        val lastIndex = state.segments.lastIndex.coerceAtLeast(0)
        state = state.copy(phase = ReaderPhase.FINISHED, index = lastIndex, errorMessage = null)
        ReaderService.onStateChanged(appContext, state)
        Log.d(TAG, "finished ${state.total} segments")
    }

    private fun failReading(message: String) {
        if (!::appContext.isInitialized) return
        generation++
        pendingPlayText = null
        releasePlayer()
        tts?.stop()
        pausedByFocus = false
        filesReady.clear()
        synthesisErrors.clear()
        synthesizingIndex = null
        waitingToPlayIndex = null
        cleanupAudioDirectory()
        abandonAudioFocus()
        state = state.copy(phase = ReaderPhase.ERROR, errorMessage = message)
        ReaderService.onStateChanged(appContext, state)
        Log.w(TAG, "reader error: $message")
    }

    // ---------------------------------------------------------------------
    // TTS callbacks (synthesis only)
    // ---------------------------------------------------------------------

    private val progressListener = object : UtteranceProgressListener() {
        override fun onStart(utteranceId: String?) {
            mainHandler.post {
                val parsed = parseSynthId(utteranceId) ?: return@post
                if (parsed.first == generation) {
                    Log.d(TAG, "synth started ${parsed.second + 1}/${state.total}")
                }
            }
        }

        override fun onDone(utteranceId: String?) {
            mainHandler.post {
                val parsed = parseSynthId(utteranceId) ?: return@post
                onSynthesisReady(parsed.first, parsed.second)
            }
        }

        @Deprecated("Deprecated in Java")
        override fun onError(utteranceId: String?) {
            handleSynthError(utteranceId, TextToSpeech.ERROR)
        }

        override fun onError(utteranceId: String?, errorCode: Int) {
            handleSynthError(utteranceId, errorCode)
        }

        override fun onStop(utteranceId: String?, interrupted: Boolean) {
            // Stopping a session advances [generation], so late callbacks are stale.
        }
    }

    private fun handleSynthError(utteranceId: String?, errorCode: Int) {
        mainHandler.post {
            val parsed = parseSynthId(utteranceId) ?: return@post
            if (parsed.first != generation) return@post
            handleSynthesisFailure(parsed.second, errorCode)
        }
    }

    // ---------------------------------------------------------------------
    // Audio focus
    // ---------------------------------------------------------------------

    private val focusChangeListener = AudioManager.OnAudioFocusChangeListener { change ->
        mainHandler.post { handleAudioFocusChange(change) }
    }

    private fun acquireAudioFocus() {
        val manager = audioManager ?: return
        val request = focusRequest ?: AudioFocusRequest.Builder(AudioManager.AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK)
            .setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                    .build()
            )
            .setAcceptsDelayedFocusGain(false)
            .setWillPauseWhenDucked(true)
            .setOnAudioFocusChangeListener(focusChangeListener, mainHandler)
            .build()
            .also { focusRequest = it }
        val result = manager.requestAudioFocus(request)
        hasAudioFocus = result == AudioManager.AUDIOFOCUS_REQUEST_GRANTED
    }

    private fun abandonAudioFocus() {
        if (!hasAudioFocus) return
        val manager = audioManager ?: return
        val request = focusRequest ?: return
        manager.abandonAudioFocusRequest(request)
        hasAudioFocus = false
    }

    private fun handleAudioFocusChange(change: Int) {
        when (change) {
            AudioManager.AUDIOFOCUS_LOSS_TRANSIENT -> {
                if (state.phase == ReaderPhase.PLAYING) {
                    pauseInternal(byFocus = true)
                    Log.d(TAG, "paused for transient audio focus loss")
                }
            }

            AudioManager.AUDIOFOCUS_LOSS -> {
                hasAudioFocus = false
                if (state.phase == ReaderPhase.PLAYING) {
                    pauseInternal(byFocus = false)
                    Log.d(TAG, "paused for permanent audio focus loss")
                }
            }

            AudioManager.AUDIOFOCUS_GAIN -> {
                hasAudioFocus = true
                if (pausedByFocus && state.phase == ReaderPhase.PAUSED) {
                    pausedByFocus = false
                    resume()
                    Log.d(TAG, "resumed after audio focus regain")
                }
            }
        }
    }
}
