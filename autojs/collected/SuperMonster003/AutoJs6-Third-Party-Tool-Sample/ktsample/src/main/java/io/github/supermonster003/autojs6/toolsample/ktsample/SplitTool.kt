package io.github.supermonster003.autojs6.toolsample.ktsample

import org.autojs.plugin.tool.api.PluginToolCall
import org.autojs.plugin.tool.api.PluginToolErrorCodes
import org.autojs.plugin.tool.api.PluginToolException
import org.autojs.plugin.tool.api.PluginToolResult
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.OutputStream
import java.io.Writer
import java.util.Locale

/** `split` (write): copies a text file parameter into parts of N lines in the directory output `parts`. */
object SplitTool {

    /** Existing parts the result lists by name; the count covers all of them. */
    private const val MAX_LISTED = 20

    private val PREFIX = Regex("[A-Za-z0-9._-]{1,64}")

    fun run(call: PluginToolCall): PluginToolResult {
        val input = call.requireInput("file")
        val linesPerFile = call.arguments.optInt("linesPerFile", 1000)
        val prefix = call.arguments.optString("prefix", "part")
        // The schema subset has no pattern keyword, so the tool checks the rest itself; an IllegalArgumentException
        // reaches the caller as INVALID_ARGUMENTS.
        require(PREFIX.matches(prefix)) { "prefix may only hold letters, digits, '.', '_' and '-'" }
        val parts = call.directoryOutput("parts")
            ?: throw PluginToolException(PluginToolErrorCodes.INVALID_ARGUMENTS, "name a directory for the output parts")

        val stats = split(
            reader = input.openStream().bufferedReader(Charsets.UTF_8),
            linesPerFile = linesPerFile,
            nameOf = { index -> String.format(Locale.ROOT, "%s-%04d.txt", prefix, index) },
            // null: the part exists and the caller did not allow overwriting; the tool skips it.
            open = { name -> parts.openFile(name) },
            checkpoint = call::throwIfCancelled,
        )
        val existing = parts.existing
        val result = JSONObject()
            .put("lines", stats.lines)
            .put("parts", stats.parts)
            .put("written", stats.written)
            .put("skipped", existing.size)
            .put("existing", JSONArray(existing.take(MAX_LISTED)))
        return PluginToolResult(result).withText("${stats.lines} lines in ${stats.parts} parts, ${stats.written} written, ${existing.size} skipped")
    }

    class Stats(var lines: Long = 0, var parts: Int = 0, var written: Int = 0)

    /**
     * Copies the lines of [reader] into parts of [linesPerFile] lines named by [nameOf] (counting from 1); [open] returns
     * null for a part to skip. Lines end with '\n' in the parts. [checkpoint] runs every 1024 lines and may throw to stop.
     */
    fun split(reader: BufferedReader, linesPerFile: Int, nameOf: (Int) -> String, open: (String) -> OutputStream?, checkpoint: () -> Unit): Stats {
        val stats = Stats()
        var writer: Writer? = null
        var linesInPart = 0
        try {
            reader.use {
                while (true) {
                    val line = it.readLine() ?: break
                    if (linesInPart == 0) {
                        stats.parts++
                        writer = open(nameOf(stats.parts))?.bufferedWriter(Charsets.UTF_8)
                        if (writer != null) stats.written++
                    }
                    writer?.apply {
                        write(line)
                        write("\n")
                    }
                    stats.lines++
                    if (++linesInPart == linesPerFile) {
                        writer?.close()
                        writer = null
                        linesInPart = 0
                    }
                    if (stats.lines % 1024 == 0L) checkpoint()
                }
            }
        } finally {
            writer?.close()
        }
        return stats
    }
}
