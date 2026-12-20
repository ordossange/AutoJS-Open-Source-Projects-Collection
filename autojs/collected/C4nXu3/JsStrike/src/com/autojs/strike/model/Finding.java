package com.autojs.strike.model;

import java.util.Objects;

/**
 * 敏感信息发现条目。
 * signature = type + key + value,作为去重键。
 */
public class Finding {
    /** 敏感信息类型,如 "阿里云AccessKey" / "JWT Token" */
    public final String type;
    /** 键名,valueOnly 规则时为固定常量 */
    public final String key;
    /** 值(截断后的安全副本) */
    public final String value;
    /** 来源:完整 URL(scheme://host:port/path?query),WS 用 ws:///wss:// 前缀 */
    public final String source;
    /** 首次发现时间戳 */
    public final long firstSeenAt;
    /** 来源范围描述:headers / body / js / url / ws */
    public final String scope;
    /** 严重等级:high / medium / low */
    public final String severity;

    public Finding(String type, String key, String value, String source, String scope, String severity) {
        this.type = type;
        this.key = key;
        this.value = value;
        this.source = source;
        this.scope = scope;
        this.severity = severity;
        this.firstSeenAt = System.currentTimeMillis();
    }

    /** 去重签名:同类型同键同值视为同一条发现 */
    public String signature() {
        return type + "" + key + "" + value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Finding)) return false;
        Finding f = (Finding) o;
        return Objects.equals(type, f.type) && Objects.equals(key, f.key) && Objects.equals(value, f.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, key, value);
    }

    @Override
    public String toString() {
        return "[" + type + "] " + key + "=" + value + " @" + source;
    }
}
