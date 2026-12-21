package com.autotreajs.cxx.api

import android.content.Context
import android.media.AudioFormat
import android.media.AudioRecord
import android.media.MediaPlayer
import android.media.MediaRecorder
import android.net.Uri
import android.os.Handler
import android.os.Looper
import java.io.File
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.Executors

/**
 * TreaJsMediaModule - 多媒体 API
 * 对应AutoX的 media 模块
 * 提供录音/音频播放/媒体信息查询
 *
 * 兼容性: Android 7 (API 24) - Android 15
 * 注: 录音需要 RECORD_AUDIO 权限
 */
class TreaJsMediaModule(
    private val context: Context
) {
    private val mainHandler = Handler(Looper.getMainLooper())
    private val executor = Executors.newSingleThreadExecutor { r ->
        Thread(r, "TreaJs-Media").apply { isDaemon = true }
    }

    private var audioRecorder: AudioRecord? = null
    private var mediaRecorder: MediaRecorder? = null
    private var mediaPlayer: MediaPlayer? = null
    private val activePlayers = ConcurrentHashMap<String, MediaPlayer>()

    /** 由 TreaJsRuntime 注入 */
    var onComplete: ((action: String, path: String, durationMs: Long) -> Unit)? = null

    // ---- 录音 (PCM WAV) ----

    @Volatile
    private var isRecording = false
    private var recordingThread: Thread? = null
    private var recordingFilePath: String? = null

    fun startRecording(
        filePath: String,
        sampleRate: Int = 16000,
        channels: Int = 1,
        bitsPerSample: Int = 16
    ): Boolean {
        if (isRecording) return false

        val channelConfig = if (channels == 1) AudioFormat.CHANNEL_IN_MONO else AudioFormat.CHANNEL_IN_STEREO
        val audioFormat = if (bitsPerSample == 16) AudioFormat.ENCODING_PCM_16BIT else AudioFormat.ENCODING_PCM_8BIT
        val minBuf = AudioRecord.getMinBufferSize(sampleRate, channelConfig, audioFormat)
        if (minBuf <= 0) return false

        val recorder = AudioRecord(
            android.media.MediaRecorder.AudioSource.MIC,
            sampleRate, channelConfig, audioFormat,
            minBuf * 2
        )

        val file = File(filePath)
        file.parentFile?.mkdirs()

        try {
            audioRecorder = recorder
            recorder.startRecording()
            isRecording = true
            recordingFilePath = filePath

            recordingThread = Thread {
                val output = java.io.DataOutputStream(java.io.FileOutputStream(file))
                // 写入 WAV 头（占位，后续修复）
                writeWavHeader(output, sampleRate.toLong(), channels, bitsPerSample, 0)

                val buffer = ByteArray(minBuf * 2)
                var totalBytes = 0L
                try {
                    while (isRecording) {
                        val read = recorder.read(buffer, 0, buffer.size)
                        if (read <= 0) break
                        output.write(buffer, 0, read)
                        totalBytes += read
                    }
                } catch (_: Exception) {}
                output.close()
            }
            recordingThread?.start()
            return true
        } catch (e: Exception) {
            recorder.release()
            audioRecorder = null
            return false
        }
    }

    fun stopRecording(): String? {
        if (!isRecording) return recordingFilePath
        isRecording = false

        try { recordingThread?.join(2000) } catch (_: Exception) {}
        try { audioRecorder?.stop() } catch (_: Exception) {}
        try { audioRecorder?.release() } catch (_: Exception) {}
        audioRecorder = null
        recordingThread = null

        val path = recordingFilePath
        recordingFilePath = null
        return path
    }

    /** 使用 MediaRecorder 录音 (AAC/AMR) */
    fun startMediaRecording(
        filePath: String,
        format: String = "aac",
        maxDurationMs: Long = 0
    ): Boolean {
        if (mediaRecorder != null) return false

        val file = File(filePath)
        file.parentFile?.mkdirs()

        val outputFormat = when (format.lowercase()) {
            "amr" -> MediaRecorder.OutputFormat.AMR_NB
            "3gp" -> MediaRecorder.OutputFormat.THREE_GPP
            "mp4" -> MediaRecorder.OutputFormat.MPEG_4
            else -> MediaRecorder.OutputFormat.AAC_ADTS
        }
        val audioEncoder = when (format.lowercase()) {
            "amr" -> MediaRecorder.AudioEncoder.AMR_NB
            else -> MediaRecorder.AudioEncoder.AAC
        }

        return try {
            mediaRecorder = if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.S) {
                MediaRecorder(context)
            } else {
                @Suppress("DEPRECATION")
                MediaRecorder()
            }.apply {
                setAudioSource(MediaRecorder.AudioSource.MIC)
                setOutputFormat(outputFormat)
                setAudioEncoder(audioEncoder)
                setOutputFile(file.absolutePath)
                if (maxDurationMs > 0) setMaxDuration(maxDurationMs.toInt())
                setOnInfoListener { _, what, _ ->
                    if (what == MediaRecorder.MEDIA_RECORDER_INFO_MAX_DURATION_REACHED) {
                        stopMediaRecording()
                    }
                }
                prepare()
                start()
            }
            true
        } catch (e: Exception) {
            mediaRecorder = null
            false
        }
    }

    fun stopMediaRecording(): String? {
        val mr = mediaRecorder ?: return null
        return try {
            mr.stop()
            mr.release()
            mediaRecorder = null
            // 返回文件路径
            null // 由调用方记录
        } catch (_: Exception) {
            null
        }
    }

    // ---- 音频播放 ----

    fun playAudio(filePath: String, volume: Float = 1f, loop: Boolean = false): String {
        val id = java.util.UUID.randomUUID().toString()
        executor.execute {
            try {
                val file = File(filePath)
                if (!file.exists()) return@execute

                val player = if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.S) {
                    MediaPlayer(context)
                } else {
                    @Suppress("DEPRECATION")
                    MediaPlayer()
                }

                player.setDataSource(file.absolutePath)
                player.setVolume(volume.coerceIn(0f, 1f), volume.coerceIn(0f, 1f))
                player.isLooping = loop
                player.prepare()
                val duration = player.duration.toLong()
                player.start()

                activePlayers[id] = player

                player.setOnCompletionListener {
                    player.release()
                    activePlayers.remove(id)
                    onComplete?.invoke("audioPlay", filePath, duration)
                }
            } catch (_: Exception) {}
        }
        return id
    }

    fun stopAudio(playerId: String) {
        activePlayers.remove(playerId)?.let {
            try { it.stop() } catch (_: Exception) {}
            try { it.release() } catch (_: Exception) {}
        }
    }

    fun stopAllAudio() {
        activePlayers.values.toList().forEach {
            try { it.stop() } catch (_: Exception) {}
            try { it.release() } catch (_: Exception) {}
        }
        activePlayers.clear()
    }

    // ---- 音频信息 ----

    fun getAudioDuration(filePath: String): Long {
        return try {
            @Suppress("DEPRECATION")
            val player = MediaPlayer()
            player.setDataSource(filePath)
            player.prepare()
            val duration = player.duration.toLong()
            player.release()
            duration
        } catch (_: Exception) {
            -1L
        }
    }

    // ---- 铃声/通知音 ----

    fun playRingtone(ringtoneType: String = "notification") {
        val type = when (ringtoneType) {
            "alarm" -> android.media.RingtoneManager.TYPE_ALARM
            "ringtone" -> android.media.RingtoneManager.TYPE_RINGTONE
            "all" -> android.media.RingtoneManager.TYPE_ALL
            else -> android.media.RingtoneManager.TYPE_NOTIFICATION
        }
        val uri = android.media.RingtoneManager.getDefaultUri(type)
        val ringtone = android.media.RingtoneManager.getRingtone(context, uri)
        ringtone.play()
    }

    // ---- WAV 头 ----

    private fun writeWavHeader(
        out: java.io.DataOutputStream, sampleRate: Long,
        channels: Int, bitsPerSample: Int, dataSize: Int
    ) {
        val byteRate = sampleRate * channels * bitsPerSample / 8
        val blockAlign = channels * bitsPerSample / 8
        out.writeBytes("RIFF")
        out.writeInt(Integer.reverseBytes(36 + dataSize))
        out.writeBytes("WAVE")
        out.writeBytes("fmt ")
        out.writeInt(Integer.reverseBytes(16))
        out.writeShort(Integer.reverseBytes(1 shl 16) and 0xFFFF)
        out.writeShort(Integer.reverseBytes(channels shl 16) and 0xFFFF)
        out.writeInt(Integer.reverseBytes(sampleRate.toInt()))
        out.writeInt(Integer.reverseBytes(byteRate.toInt()))
        out.writeShort(Integer.reverseBytes(blockAlign shl 16) and 0xFFFF)
        out.writeShort(Integer.reverseBytes(bitsPerSample shl 16) and 0xFFFF)
        out.writeBytes("data")
        out.writeInt(Integer.reverseBytes(dataSize))
    }

    fun destroy() {
        stopRecording()
        stopMediaRecording()
        stopAllAudio()
        executor.shutdownNow()
    }

    // --- JS绑定用 ---

    fun createJsObject(): Any {
        val module = this
        return object {
            fun startRecording(path: String, rate: Int = 16000, channels: Int = 1, bits: Int = 16) =
                module.startRecording(path, rate, channels, bits)
            fun stopRecording() = module.stopRecording()
            fun playAudio(path: String, volume: Float = 1f, loop: Boolean = false) =
                module.playAudio(path, volume, loop)
            fun stopAudio(id: String) = module.stopAudio(id)
            fun stopAllAudio() = module.stopAllAudio()
            fun getDuration(path: String) = module.getAudioDuration(path)
            fun playRingtone(type: String = "notification") = module.playRingtone(type)
        }
    }
}
