package com.autojs.strike.util;

/**
 * 文本安全工具:值截断、清洗。
 */
public final class TextUtil {
    public static final int MAX_VALUE_LENGTH = 2048;

    private TextUtil() {
    }

    /** 截断过长的值,避免 GUI/报告膨胀 */
    public static String truncate(String s, int maxLen) {
        if (s == null) return "";
        if (s.length() <= maxLen) return s;
        return s.substring(0, maxLen) + "...(" + s.length() + " chars)";
    }

    /** 去掉换行/控制字符,单行展示用 */
    public static String safe(String s) {
        if (s == null) return "";
        StringBuilder sb = new StringBuilder(s.length());
        for (char c : s.toCharArray()) {
            if (c == '\r' || c == '\n' || c == '\t' || c == '\0') sb.append(' ');
            else if (c < 0x20) sb.append(' ');
            else sb.append(c);
        }
        return sb.toString();
    }

    /** 单行 + 截断 */
    public static String oneLine(String s, int maxLen) {
        return truncate(safe(s), maxLen);
    }
}
