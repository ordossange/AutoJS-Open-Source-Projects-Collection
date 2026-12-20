package com.autojs.strike.engine;

import com.autojs.strike.model.Finding;
import com.autojs.strike.util.TextUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;

/**
 * 从文本(body/JS/header/WS)运行 CONTENT 正则规则。
 */
public final class ContentScanner {
    private ContentScanner() {
    }

    public static List<Finding> scanText(String url, String text, String scope) {
        List<Finding> out = new ArrayList<>(8);
        if (text == null || text.isEmpty()) return out;

        for (Rule rule : RuleRegistry.CONTENT) {
            Matcher m = rule.pattern.matcher(text);
            while (m.find()) {
                Finding f = buildFinding(rule, m, url, scope);
                if (f != null) out.add(f);
            }
        }
        return out;
    }

    private static Finding buildFinding(Rule rule, Matcher m, String url, String scope) {
        String value;
        String key;
        if (rule.valueOnly) {
            value = m.group(0);
            key = rule.fixedKey == null ? "value" : rule.fixedKey;
        } else {
            try {
                key = m.group(rule.keyGroup);
                value = m.group(rule.valueGroup);
            } catch (Exception e) {
                return null;
            }
            if (key == null || value == null) return null;
        }
        value = TextUtil.truncate(value, TextUtil.MAX_VALUE_LENGTH);
        if (value.length() < 3) return null;
        // 值校验器:不满足则丢弃(如身份证号需校验出生日期/年龄)
        if (rule.validator != null && !rule.validator.test(value)) {
            return null;
        }
        return new Finding(rule.type, key, value, url, scope, rule.severity);
    }

    /** 对 JS 内容额外扫描注释关键词,命中即标记整行来源 */
    public static List<Finding> scanJsComments(String url, String jsText) {
        List<Finding> out = new ArrayList<>(4);
        if (jsText == null || jsText.isEmpty()) return out;
        String upper = jsText.toUpperCase(Locale.ROOT);
        for (String kw : RuleRegistry.JS_COMMENT_KEYWORDS) {
            int idx = upper.indexOf(kw);
            if (idx >= 0) {
                // 取命中行(截断)
                int lineStart = Math.max(0, jsText.lastIndexOf('\n', idx) + 1);
                int lineEnd = jsText.indexOf('\n', idx);
                if (lineEnd < 0) lineEnd = jsText.length();
                String line = TextUtil.oneLine(jsText.substring(lineStart, Math.min(lineEnd, idx + 120)), 200);
                out.add(new Finding("JS注释泄露", "high", kw + ": " + line, url, "js", "medium"));
            }
        }
        return out;
    }
}
