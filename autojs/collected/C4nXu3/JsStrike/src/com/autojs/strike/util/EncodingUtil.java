package com.autojs.strike.util;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.GZIPInputStream;
import java.util.zip.InflaterInputStream;

/**
 * body 解压:按 Content-Encoding 解压为文本(仅提取用副本)。
 * Brotli (br) JDK 不支持,跳过。
 */
public final class EncodingUtil {
    private EncodingUtil() {
    }

    /** 按 Content-Encoding 解压,解压失败返回原字节 */
    public static byte[] maybeDecompress(byte[] body, String contentEncoding) {
        if (body == null || body.length == 0) return body;
        String enc = contentEncoding == null ? "" : contentEncoding.trim().toLowerCase();
        try {
            switch (enc) {
                case "gzip":
                case "x-gzip":
                    return gunzip(body);
                case "deflate":
                    return inflate(body);
                default:
                    return body;
            }
        } catch (IOException e) {
            return body;
        }
    }

    private static byte[] gunzip(byte[] data) throws IOException {
        try (GZIPInputStream in = new GZIPInputStream(new ByteArrayInputStream(data));
             ByteArrayOutputStream out = new ByteArrayOutputStream(Math.max(16, data.length * 2))) {
            copy(in, out);
            return out.toByteArray();
        }
    }

    private static byte[] inflate(byte[] data) throws IOException {
        try (InflaterInputStream in = new InflaterInputStream(new ByteArrayInputStream(data));
             ByteArrayOutputStream out = new ByteArrayOutputStream(Math.max(16, data.length * 2))) {
            copy(in, out);
            return out.toByteArray();
        }
    }

    private static void copy(java.io.InputStream in, ByteArrayOutputStream out) throws IOException {
        byte[] buf = new byte[8192];
        int n;
        while ((n = in.read(buf)) != -1) {
            out.write(buf, 0, n);
            // 解压产物过大时兜底截断,防内存膨胀
            if (out.size() > 32 * 1024 * 1024) {
                out.write('\n');
                break;
            }
        }
    }
}
