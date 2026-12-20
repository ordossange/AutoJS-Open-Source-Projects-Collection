package com.autojs.strike.engine;

import com.autojs.strike.model.Finding;
import com.autojs.strike.util.TextUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/**
 * 从 URL path / query 提取:敏感路径命中、查询参数名+值扫描。
 */
public final class UrlScanner {
    private UrlScanner() {
    }

    /** 扫描 URL(含 scheme),产出 PATH + QUERY_PARAM 发现 */
    public static List<Finding> scanUrl(String url) {
        List<Finding> out = new ArrayList<>(4);
        if (url == null || url.isEmpty()) return out;

        String path = url;
        String query = null;
        int q = url.indexOf('?');
        if (q >= 0) {
            path = url.substring(0, q);
            query = url.substring(q + 1);
        }
        String pathLower = path.toLowerCase(Locale.ROOT);

        // PATH 规则
        for (Rule rule : RuleRegistry.PATH) {
            if (pathLower.contains(rule.matchFragment)) {
                out.add(new Finding(rule.type, rule.fixedKey, path, url, "url", rule.severity));
            }
        }

        // QUERY_PARAM 规则
        if (query != null && !query.isEmpty()) {
            for (String pair : query.split("&")) {
                int eq = pair.indexOf('=');
                if (eq <= 0) continue;
                String name = pair.substring(0, eq);
                String value = pair.substring(eq + 1);
                if (value.isEmpty() || value.length() > 2048) continue;
                for (Rule rule : RuleRegistry.QUERY_PARAM) {
                    if (rule.matchFragment != null && Pattern.matches(rule.matchFragment, name)) {
                        out.add(new Finding(rule.type, name, TextUtil.truncate(value, TextUtil.MAX_VALUE_LENGTH), url, "url", rule.severity));
                    }
                }
            }
        }
        return out;
    }
}
