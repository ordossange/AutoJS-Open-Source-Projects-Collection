package com.burp.sensitive.util;

import burp.api.montoya.core.ByteArray;
import burp.api.montoya.http.message.HttpHeader;
import com.autojs.strike.util.EncodingUtil;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;

/**
 * Burp 对象 → AutoJSstrike 可扫描文本 的适配层。
 * 关键坑:Montoya 自带 bodyToString() 只按 UTF-8 解码、不解压 gzip,必须手动解压。
 */
public final class MontoyaUtil {
    private MontoyaUtil() {
    }

    /** List<HttpHeader> → "Name=Value\n" 单行文本(与 AutoJSstrike HttpHeaders.asText() 同构) */
    public static String headersToText(List<HttpHeader> headers) {
        StringBuilder sb = new StringBuilder(128);
        for (HttpHeader h : headers) {
            sb.append(h.name()).append('=').append(h.value()).append('\n');
        }
        return sb.toString();
    }

    /** body ByteArray → 按 Content-Encoding 解压后的 UTF-8 字符串 */
    public static String bodyToString(ByteArray body, String contentEncoding) {
        if (body == null || body.length() == 0) return "";
        byte[] raw = body.getBytes();
        byte[] dec = EncodingUtil.maybeDecompress(raw, contentEncoding);
        return new String(dec, StandardCharsets.UTF_8);
    }

    /** 判定响应体是否按 JS 处理(触发注释关键词扫描) */
    public static boolean isJsContent(String contentType) {
        if (contentType == null) return false;
        String lc = contentType.toLowerCase(Locale.ROOT);
        return lc.contains("javascript") || lc.contains("ecmascript")
                || lc.contains("x-javascript") || lc.contains("/js")
                || lc.contains("application/json")
                || (lc.contains("text/plain") && lc.contains("charset"));
    }
}
