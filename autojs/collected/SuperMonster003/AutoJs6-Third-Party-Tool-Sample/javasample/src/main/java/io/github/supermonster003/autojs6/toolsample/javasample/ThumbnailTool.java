package io.github.supermonster003.autojs6.toolsample.javasample;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import org.autojs.plugin.tool.api.PluginToolCall;
import org.autojs.plugin.tool.api.PluginToolErrorCodes;
import org.autojs.plugin.tool.api.PluginToolException;
import org.autojs.plugin.tool.api.PluginToolInput;
import org.autojs.plugin.tool.api.PluginToolLimits;
import org.autojs.plugin.tool.api.PluginToolResult;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/** {@code thumbnail} (write): scales an image parameter (a file or the screen) down and returns it as the file output {@code thumbnail}. */
public final class ThumbnailTool {

    private ThumbnailTool() {
    }

    public static PluginToolResult run(PluginToolCall call) throws IOException, JSONException {
        PluginToolInput input = call.requireInput("image");
        // AutoJs6 fills in the defaults of catalog.json; the fallback only keeps the tool usable on its own.
        int maxSize = call.getArguments().optInt("maxSize", 256);
        // Image inputs stay below the 8 MiB descriptor ceiling, so the bytes fit in memory and can be decoded twice.
        byte[] bytes = input.readBytes(PluginToolLimits.MAX_DESCRIPTOR_BYTES);
        BitmapFactory.Options bounds = new BitmapFactory.Options();
        bounds.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bytes, 0, bytes.length, bounds);
        if (bounds.outWidth <= 0 || bounds.outHeight <= 0) throw unreadable();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = sampleSize(bounds.outWidth, bounds.outHeight, maxSize);
        Bitmap decoded = BitmapFactory.decodeByteArray(bytes, 0, bytes.length, options);
        if (decoded == null) throw unreadable();
        call.throwIfCancelled();

        int[] size = fit(bounds.outWidth, bounds.outHeight, maxSize);
        JSONObject result = new JSONObject()
                .put("width", size[0])
                .put("height", size[1])
                .put("sourceWidth", bounds.outWidth)
                .put("sourceHeight", bounds.outHeight)
                .put("source", input.getSource());
        // Callers name the outputs they want; encoding a PNG nobody asked for would be wasted work.
        byte[] png = null;
        if (call.wantsOutput("thumbnail")) {
            Bitmap scaled = Bitmap.createScaledBitmap(decoded, size[0], size[1], true);
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            scaled.compress(Bitmap.CompressFormat.PNG, 100, out);
            if (scaled != decoded) scaled.recycle();
            png = out.toByteArray();
            result.put("bytes", png.length);
        }
        decoded.recycle();
        PluginToolResult answer = new PluginToolResult(result)
                .withText(size[0] + "x" + size[1] + " thumbnail of a " + bounds.outWidth + "x" + bounds.outHeight + " image");
        return png == null ? answer : answer.withOutput("thumbnail", "image/png", png);
    }

    /** The size that fits {@code width} x {@code height} into {@code maxSize} on its longest side, keeping the aspect ratio; never larger. */
    public static int[] fit(int width, int height, int maxSize) {
        int longest = Math.max(width, height);
        if (longest <= maxSize) return new int[]{width, height};
        double scale = (double) maxSize / longest;
        return new int[]{Math.max(1, (int) Math.round(width * scale)), Math.max(1, (int) Math.round(height * scale))};
    }

    /** The largest power of two that still decodes at least {@code maxSize} pixels on the longest side. */
    public static int sampleSize(int width, int height, int maxSize) {
        int size = 1;
        while (Math.max(width, height) / (size * 2) >= maxSize) size *= 2;
        return size;
    }

    private static PluginToolException unreadable() {
        return new PluginToolException(PluginToolErrorCodes.INPUT_UNREADABLE, "the image could not be decoded");
    }
}
