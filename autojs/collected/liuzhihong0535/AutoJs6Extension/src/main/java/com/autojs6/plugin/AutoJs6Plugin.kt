package com.autojs6.plugin

import com.autojs6.plugin.connection.ConnectionMode
import com.autojs6.plugin.connection.ConnectionState
import com.autojs6.plugin.protocol.FrameReader
import com.autojs6.plugin.protocol.FrameWriter
import com.autojs6.plugin.protocol.Message
import com.autojs6.plugin.protocol.MessageType
import com.autojs6.plugin.settings.AutoJs6SettingsState
import com.autojs6.plugin.util.AppDispatchers
import com.intellij.openapi.Disposable
import com.intellij.openapi.application.ApplicationManager
import kotlinx.coroutines.*
import java.net.InetSocketAddress
import java.net.ServerSocket
import java.net.Socket
import java.util.concurrent.atomic.AtomicInteger

class AutoJs6Plugin : Disposable {
    private val scope = CoroutineScope(SupervisorJob() + AppDispatchers.io)
    private val messageId = AtomicInteger(0)
    private var socket: Socket? = null
    private var readJob: Job? = null
    private var _state = ConnectionState.DISCONNECTED

    val state: ConnectionState get() = _state
    private val stateListeners = mutableListOf<(ConnectionState) -> Unit>()

    fun addStateListener(listener: (ConnectionState) -> Unit) {
        synchronized(stateListeners) { stateListeners.add(listener) }
    }

    fun removeStateListener(listener: (ConnectionState) -> Unit) {
        synchronized(stateListeners) { stateListeners.remove(listener) }
    }

    private fun updateState(newState: ConnectionState) {
        _state = newState
        synchronized(stateListeners) { stateListeners.forEach { it(newState) } }
    }

    private val logListeners = mutableListOf<(String, String) -> Unit>()

    fun addLogListener(listener: (String, String) -> Unit) {
        synchronized(logListeners) { logListeners.add(listener) }
    }

    fun removeLogListener(listener: (String, String) -> Unit) {
        synchronized(logListeners) { logListeners.remove(listener) }
    }

    fun log(level: String, text: String) = notifyLogListeners(level, text)

    private fun notifyLogListeners(level: String, text: String) {
        synchronized(logListeners) { logListeners.forEach { it(level, text) } }
    }

    val settings: AutoJs6SettingsState
        get() = ApplicationManager.getApplication().getService(AutoJs6SettingsState::class.java)

    fun connect() {
        if (_state != ConnectionState.DISCONNECTED) return
        updateState(ConnectionState.CONNECTING)
        scope.launch {
            try {
                val s = settings
                notifyLogListeners("info", "[Plugin] Connecting to ${s.connectionMode.displayName} (${s.deviceIp}:${s.port})...")
                val newSocket: Socket = when (s.connectionMode) {
                    ConnectionMode.CLIENT_LAN -> {
                        notifyLogListeners("info", "[Plugin] Listening on port ${s.port}, waiting for device...")
                        val server = ServerSocket(s.port)
                        server.soTimeout = 30_000
                        try {
                            server.accept()
                        } finally {
                            server.close()
                        }
                    }
                    ConnectionMode.SERVER_LAN -> {
                        val sock = Socket()
                        sock.connect(InetSocketAddress(s.deviceIp, s.port), 10_000)
                        sock
                    }
                    ConnectionMode.ADB -> {
                        val sock = Socket()
                        sock.connect(InetSocketAddress("127.0.0.1", s.port), 10_000)
                        sock
                    }
                }
                socket = newSocket
                notifyLogListeners("info", "[Plugin] TCP connected. Waiting for hello handshake...")
                updateState(ConnectionState.CONNECTED)
                startReading(newSocket)
            } catch (e: Exception) {
                notifyLogListeners("error", "[Plugin] Connection failed: ${e.message}")
                disconnectInternal()
            }
        }
    }

    private fun startReading(sock: Socket) {
        readJob = scope.launch {
            val reader = FrameReader(sock.getInputStream())
            try {
                while (isActive) {
                    val frame = reader.readFrame()
                    if (frame.type == 1) {
                        val raw = String(frame.payload, Charsets.UTF_8)
                        notifyLogListeners("info", "[Plugin] << $raw")
                        val msg = Message.fromJson(raw)
                        handleMessage(msg)
                    }
                }
            } catch (e: Exception) {
                notifyLogListeners("error", "[Plugin] Connection lost: ${e.message}")
            } finally {
                disconnectInternal()
            }
        }
    }

    private fun handleMessage(msg: Message) {
        when (msg.type) {
            MessageType.HELLO -> sendHello()
            MessageType.LOG -> {
                val logData = msg.data
                val level = logData["level"] as? String ?: "log"
                val text = logData["log"] as? String ?: ""
                notifyLogListeners(level, text)
            }
            else -> notifyLogListeners("warn", "[Plugin] Unknown message type: ${msg.type}")
        }
    }

    private fun sendHello() {
        val msg = Message(
            id = messageId.incrementAndGet(),
            type = MessageType.HELLO,
            data = mapOf("extensionVersion" to "1.0.0")
        )
        val json = msg.toJson()
        notifyLogListeners("info", "[Plugin] >> $json")
        sendFrame(FrameWriter.buildJsonFrame(msg))
    }

    fun runScript(scriptContent: String, fileName: String, filePath: String = "") {
        val data = mutableMapOf<String, Any>(
            "command" to "run",
            "script" to scriptContent,
            "name" to fileName
        )
        if (filePath.isNotEmpty()) data["id"] = filePath
        val msg = Message(
            id = messageId.incrementAndGet(),
            type = MessageType.COMMAND,
            data = data
        )
        val json = msg.toJson()
        notifyLogListeners("info", "[Plugin] >> $json")
        sendFrame(FrameWriter.buildJsonFrame(msg))
    }

    fun stopScript() = sendCommand("stop")

    fun stopAllScripts() = sendCommand("stopAll")

    fun rerunScript(scriptContent: String, fileName: String) {
        val msg = Message(
            id = messageId.incrementAndGet(),
            type = MessageType.COMMAND,
            data = mapOf(
                "command" to "rerun",
                "script" to scriptContent,
                "name" to fileName
            )
        )
        sendFrame(FrameWriter.buildJsonFrame(msg))
    }

    fun saveScript(scriptContent: String, fileName: String) {
        val msg = Message(
            id = messageId.incrementAndGet(),
            type = MessageType.COMMAND,
            data = mapOf(
                "command" to "save",
                "script" to scriptContent,
                "name" to fileName
            )
        )
        sendFrame(FrameWriter.buildJsonFrame(msg))
    }

    private fun sendCommand(command: String) {
        val msg = Message(
            id = messageId.incrementAndGet(),
            type = MessageType.COMMAND,
            data = mapOf("command" to command)
        )
        sendFrame(FrameWriter.buildJsonFrame(msg))
    }

    private fun sendFrame(frame: ByteArray) {
        val sock = socket ?: run {
            notifyLogListeners("error", "[Plugin] sendFrame failed: socket is null (not connected)")
            return
        }
        scope.launch {
            try {
                FrameWriter.writeFrame(sock.getOutputStream(), frame)
                notifyLogListeners("info", "[Plugin] Frame sent (${frame.size} bytes)")
            } catch (e: Exception) {
                notifyLogListeners("error", "[Plugin] sendFrame failed: ${e.message}")
                disconnectInternal()
            }
        }
    }

    fun disconnect() {
        scope.launch { disconnectInternal() }
    }

    private fun disconnectInternal() {
        try { socket?.close() } catch (_: Exception) {}
        socket = null
        readJob?.cancel()
        readJob = null
        updateState(ConnectionState.DISCONNECTED)
    }

    override fun dispose() {
        disconnectInternal()
        scope.cancel()
    }

    companion object {
        fun getInstance(): AutoJs6Plugin =
            ApplicationManager.getApplication().getService(AutoJs6Plugin::class.java)
    }
}
