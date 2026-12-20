package io.github.supermonster003.autojs6.toolsample.javasample;

import org.autojs.plugin.tool.api.PluginToolCall;
import org.autojs.plugin.tool.api.PluginToolDirectoryOutput;
import org.autojs.plugin.tool.api.PluginToolErrorCodes;
import org.autojs.plugin.tool.api.PluginToolException;
import org.autojs.plugin.tool.api.PluginToolInput;
import org.autojs.plugin.tool.api.PluginToolResult;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/** {@code split} (write): copies a text file parameter into parts of N lines in the directory output {@code parts}. */
public final class SplitTool {

    /** Existing parts the result lists by name; the count covers all of them. */
    private static final int MAX_LISTED = 20;

    private static final Pattern PREFIX = Pattern.compile("[A-Za-z0-9._-]{1,64}");

    private SplitTool() {
    }

    /** Opens a part for writing, or returns null to skip it. */
    public interface PartOpener {
        OutputStream open(String name) throws IOException;
    }

    /** Names part {@code index}, counting from 1. */
    public interface PartNamer {
        String nameOf(int index);
    }

    public static PluginToolResult run(PluginToolCall call) throws IOException, JSONException {
        PluginToolInput input = call.requireInput("file");
        int linesPerFile = call.getArguments().optInt("linesPerFile", 1000);
        String prefix = call.getArguments().optString("prefix", "part");
        // The schema subset has no pattern keyword, so the tool checks the rest itself; an IllegalArgumentException
        // reaches the caller as INVALID_ARGUMENTS.
        if (!PREFIX.matcher(prefix).matches()) {
            throw new IllegalArgumentException("prefix may only hold letters, digits, '.', '_' and '-'");
        }
        PluginToolDirectoryOutput parts = call.directoryOutput("parts");
        if (parts == null) throw new PluginToolException(PluginToolErrorCodes.INVALID_ARGUMENTS, "name a directory for the output parts");

        Stats stats = split(
                new BufferedReader(new InputStreamReader(input.openStream(), StandardCharsets.UTF_8)),
                linesPerFile,
                index -> String.format(Locale.ROOT, "%s-%04d.txt", prefix, index),
                // null: the part exists and the caller did not allow overwriting; the tool skips it.
                parts::openFile,
                call::throwIfCancelled);
        List<String> existing = parts.getExisting();
        JSONObject result = new JSONObject()
                .put("lines", stats.lines)
                .put("parts", stats.parts)
                .put("written", stats.written)
                .put("skipped", existing.size())
                .put("existing", new JSONArray(existing.subList(0, Math.min(existing.size(), MAX_LISTED))));
        return new PluginToolResult(result).withText(
                stats.lines + " lines in " + stats.parts + " parts, " + stats.written + " written, " + existing.size() + " skipped");
    }

    public static final class Stats {
        public long lines;
        public int parts;
        public int written;
    }

    /**
     * Copies the lines of {@code reader} into parts of {@code linesPerFile} lines named by {@code namer}; {@code opener} returns
     * null for a part to skip. Lines end with '\n' in the parts. {@code checkpoint} runs every 1024 lines and may throw to stop.
     */
    public static Stats split(BufferedReader reader, int linesPerFile, PartNamer namer, PartOpener opener, Runnable checkpoint) throws IOException {
        Stats stats = new Stats();
        Writer writer = null;
        int linesInPart = 0;
        try (BufferedReader in = reader) {
            String line;
            while ((line = in.readLine()) != null) {
                if (linesInPart == 0) {
                    stats.parts++;
                    OutputStream stream = opener.open(namer.nameOf(stats.parts));
                    writer = stream == null ? null : new BufferedWriter(new OutputStreamWriter(stream, StandardCharsets.UTF_8));
                    if (writer != null) stats.written++;
                }
                if (writer != null) {
                    writer.write(line);
                    writer.write('\n');
                }
                stats.lines++;
                if (++linesInPart == linesPerFile) {
                    if (writer != null) writer.close();
                    writer = null;
                    linesInPart = 0;
                }
                if (stats.lines % 1024 == 0) checkpoint.run();
            }
        } finally {
            if (writer != null) writer.close();
        }
        return stats;
    }
}
