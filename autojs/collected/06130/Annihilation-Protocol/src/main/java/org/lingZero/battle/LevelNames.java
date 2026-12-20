package org.lingZero.battle;

import java.util.Set;

/**
 * 关卡名的规范化与去重（纯逻辑，可被 `/ap selftest` 覆盖）。
 *
 * <p>决策 3 = 命令面"仅显式"：所有 `/ap` 命令都必须带关卡名，所以名字必须是安全、稳定、可打字的标识符，
 * 且在同一注册表内唯一。
 */
public final class LevelNames {
    private static final String FALLBACK = "level";

    private LevelNames() {
    }

    /** 小写化；非 `[a-z0-9_]` 一律替换为 `_`；空或全空白时返回 `level`。 */
    public static String normalize(String raw) {
        if (raw == null || raw.isBlank()) {
            return FALLBACK;
        }
        StringBuilder builder = new StringBuilder(raw.length());
        for (int i = 0; i < raw.length(); i++) {
            char c = Character.toLowerCase(raw.charAt(i));
            boolean allowed = (c >= 'a' && c <= 'z') || (c >= '0' && c <= '9') || c == '_';
            builder.append(allowed ? c : '_');
        }
        return builder.toString();
    }

    /** 与已有名字冲突时追加 `_2`、`_3`…（比较忽略大小写）。 */
    public static String unique(String candidate, Set<String> taken) {
        String base = normalize(candidate);
        if (!containsIgnoreCase(taken, base)) {
            return base;
        }
        for (int suffix = 2; suffix < Integer.MAX_VALUE; suffix++) {
            String next = base + "_" + suffix;
            if (!containsIgnoreCase(taken, next)) {
                return next;
            }
        }
        throw new IllegalStateException("无法为 " + base + " 生成唯一名");
    }

    private static boolean containsIgnoreCase(Set<String> taken, String name) {
        for (String existing : taken) {
            if (existing.equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }
}
