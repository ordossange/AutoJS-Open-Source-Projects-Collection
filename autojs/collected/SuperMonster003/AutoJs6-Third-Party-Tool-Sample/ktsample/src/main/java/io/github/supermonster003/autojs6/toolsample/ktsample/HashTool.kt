package io.github.supermonster003.autojs6.toolsample.ktsample

import org.autojs.plugin.tool.api.PluginToolCall
import org.autojs.plugin.tool.api.PluginToolResult
import org.json.JSONObject
import java.io.InputStream
import java.security.MessageDigest

/** `hash` (readonly): digests of a file parameter, read once through its descriptor without a copy. */
object HashTool {

    /** Argument value to the name MessageDigest knows. */
    private val ALGORITHMS = linkedMapOf("md5" to "MD5", "sha1" to "SHA-1", "sha256" to "SHA-256")

    fun run(call: PluginToolCall): PluginToolResult {
        val input = call.requireInput("file")
        // AutoJs6 has already checked the arguments against the schema of catalog.json, so the names are valid.
        val names = call.arguments.optJSONArray("algorithms")
            ?.let { list -> (0 until list.length()).map { list.getString(it) }.distinct() }
            ?: ALGORITHMS.keys.toList()
        val digests = digest(input.openStream(), names, call::throwIfCancelled)
        val result = JSONObject().put("bytes", digests.bytes)
        input.displayName?.let { result.put("file", it) }
        digests.hex.forEach { (name, hex) -> result.put(name, hex) }
        return PluginToolResult(result).withText(digests.hex.entries.joinToString("\n") { (name, hex) -> "$name  $hex" })
    }

    class Digests(val bytes: Long, val hex: Map<String, String>)

    /** Reads [stream] to its end, feeding every algorithm of [names]; [checkpoint] runs between chunks and may throw to stop. */
    fun digest(stream: InputStream, names: List<String>, checkpoint: () -> Unit): Digests {
        val digests = names.associateWith { MessageDigest.getInstance(ALGORITHMS.getValue(it)) }
        val buffer = ByteArray(64 * 1024)
        var total = 0L
        stream.use {
            while (true) {
                val read = it.read(buffer)
                if (read < 0) break
                digests.values.forEach { digest -> digest.update(buffer, 0, read) }
                total += read
                checkpoint()
            }
        }
        return Digests(total, digests.mapValues { (_, digest) -> digest.digest().joinToString("") { byte -> "%02x".format(byte) } })
    }
}
