package com.autojs.strike.engine;

import java.util.function.Predicate;
import java.util.regex.Pattern;

/**
 * 敏感信息规则模型。
 * 三种来源模式:
 *  - CONTENT: 对文本(headers/body/JS/WS)运行正则
 *  - PATH:    URL path 包含特定片段
 *  - QUERY_PARAM: query 参数名命中,取参数值
 */
public class Rule {
    public enum Kind { CONTENT, PATH, QUERY_PARAM }

    public final Kind kind;
    public final String type;       // 敏感信息类型
    public final String severity;   // critical/high/medium/low

    // CONTENT 用
    public final Pattern pattern;
    public final int keyGroup;      // key 捕获组(0=无,valueOnly)
    public final int valueGroup;    // value 捕获组
    public final boolean valueOnly; // 整段匹配即 value
    public final String fixedKey;   // valueOnly 时的固定 key
    public final Predicate<String> validator; // 可选:对匹配到的 value 二次校验,不通过则丢弃

    // PATH / QUERY_PARAM 用
    public final String matchFragment; // 子串(忽略大小写)

    private Rule(Kind kind, String type, String severity, Pattern pattern,
                 int keyGroup, int valueGroup, boolean valueOnly, String fixedKey, String matchFragment,
                 Predicate<String> validator) {
        this.kind = kind;
        this.type = type;
        this.severity = severity;
        this.pattern = pattern;
        this.keyGroup = keyGroup;
        this.valueGroup = valueGroup;
        this.valueOnly = valueOnly;
        this.fixedKey = fixedKey;
        this.matchFragment = matchFragment;
        this.validator = validator;
    }

    /** CONTENT key/value 规则:正则第 keyGroup 组为 key,valueGroup 组为 value */
    public static Rule contentKV(String type, String severity, String regex, int keyGroup, int valueGroup) {
        return new Rule(Kind.CONTENT, type, severity, Pattern.compile(regex), keyGroup, valueGroup, false, null, null, null);
    }

    /** CONTENT valueOnly 规则:整段匹配为 value,key 用固定常量 */
    public static Rule contentValue(String type, String severity, String regex, String fixedKey) {
        return new Rule(Kind.CONTENT, type, severity, Pattern.compile(regex), 0, 0, true, fixedKey, null, null);
    }

    /** CONTENT valueOnly 规则 + 值校验器(不满足则丢弃,如身份证号年龄校验) */
    public static Rule contentValue(String type, String severity, String regex, String fixedKey, Predicate<String> validator) {
        return new Rule(Kind.CONTENT, type, severity, Pattern.compile(regex), 0, 0, true, fixedKey, null, validator);
    }

    /** PATH 规则:path 包含 matchFragment(忽略大小写) */
    public static Rule path(String type, String severity, String fragment) {
        return new Rule(Kind.PATH, type, severity, null, 0, 0, true, null, fragment.toLowerCase(java.util.Locale.ROOT), null);
    }

    /** QUERY_PARAM 规则:参数名匹配 matchFragment(忽略大小写),值为 value */
    public static Rule queryParam(String type, String severity, String paramNameRegex) {
        return new Rule(Kind.QUERY_PARAM, type, severity, null, 0, 0, true, null, paramNameRegex, null);
    }
}
