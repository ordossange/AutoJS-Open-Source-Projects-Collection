package io.github.supermonster003.autojs6.toolsample.javasample;

import org.autojs.plugin.tool.api.PluginToolCall;
import org.autojs.plugin.tool.api.PluginToolInput;
import org.autojs.plugin.tool.api.PluginToolResult;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** {@code hash} (readonly): digests of a file parameter, read once through its descriptor without a copy. */
public final class HashTool {

    /** Argument value to the name MessageDigest knows. */
    private static final Map<String, String> ALGORITHMS = new LinkedHashMap<>();

    static {
        ALGORITHMS.put("md5", "MD5");
        ALGORITHMS.put("sha1", "SHA-1");
        ALGORITHMS.put("sha256", "SHA-256");
    }

    private HashTool() {
    }

    public static PluginToolResult run(PluginToolCall call) throws IOException, JSONException, NoSuchAlgorithmException {
        PluginToolInput input = call.requireInput("file");
        // AutoJs6 has already checked the arguments against the schema of catalog.json, so the names are valid.
        List<String> names = new ArrayList<>();
        JSONArray list = call.getArguments().optJSONArray("algorithms");
        if (list == null) {
            names.addAll(ALGORITHMS.keySet());
        } else {
            for (int i = 0; i < list.length(); i++) {
                String name = list.getString(i);
                if (!names.contains(name)) names.add(name);
            }
        }
        Digests digests = digest(input.openStream(), names, call::throwIfCancelled);
        JSONObject result = new JSONObject().put("bytes", digests.bytes);
        if (input.getDisplayName() != null) result.put("file", input.getDisplayName());
        StringBuilder text = new StringBuilder();
        for (Map.Entry<String, String> entry : digests.hex.entrySet()) {
            result.put(entry.getKey(), entry.getValue());
            if (text.length() > 0) text.append('\n');
            text.append(entry.getKey()).append("  ").append(entry.getValue());
        }
        return new PluginToolResult(result).withText(text.toString());
    }

    public static final class Digests {
        public final long bytes;
        public final Map<String, String> hex;

        Digests(long bytes, Map<String, String> hex) {
            this.bytes = bytes;
            this.hex = hex;
        }
    }

    /** Reads {@code stream} to its end, feeding every algorithm of {@code names}; {@code checkpoint} runs between chunks and may throw to stop. */
    public static Digests digest(InputStream stream, List<String> names, Runnable checkpoint) throws IOException, NoSuchAlgorithmException {
        Map<String, MessageDigest> digests = new LinkedHashMap<>();
        for (String name : names) digests.put(name, MessageDigest.getInstance(ALGORITHMS.get(name)));
        byte[] buffer = new byte[64 * 1024];
        long total = 0;
        try (InputStream in = stream) {
            int read;
            while ((read = in.read(buffer)) >= 0) {
                for (MessageDigest digest : digests.values()) digest.update(buffer, 0, read);
                total += read;
                checkpoint.run();
            }
        }
        Map<String, String> hex = new LinkedHashMap<>();
        for (Map.Entry<String, MessageDigest> entry : digests.entrySet()) {
            StringBuilder builder = new StringBuilder();
            for (byte b : entry.getValue().digest()) builder.append(String.format("%02x", b));
            hex.put(entry.getKey(), builder.toString());
        }
        return new Digests(total, hex);
    }
}
