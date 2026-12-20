/* SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent;

import java.text.Normalizer;
import java.util.List;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Pattern;

/** Deterministic 80% similarity for contact candidates; never an authorization to send by itself. */
public final class ContactNameMatcher {
    private ContactNameMatcher() {}
    public static final int MIN_SIMILARITY = 80;
    // Only trailing, nonempty parenthesized metadata is eligible for a short-name match.
    private static final Pattern NOTE_SUFFIX = Pattern.compile("(?:\\s*\\([^()]+\\))+\\s*$");
    private static String normalized(String s) {
        if (s == null) return "";
        return Normalizer.normalize(s, Normalizer.Form.NFKC).trim().toLowerCase(Locale.ROOT)
                .replaceAll("\\s+", " ").replaceAll("\\s+\\(", "(").replaceAll("\\)\\s+\\(", ")(");
    }
    private static String baseName(String full) {
        return NOTE_SUFFIX.matcher(full).replaceFirst("").trim();
    }
    /** Normalized edit similarity; adjacent swaps count as a single typo. */
    private static int editSimilarity(String a, String b) {
        int[] left = a.codePoints().toArray(), right = b.codePoints().toArray();
        int n = left.length, m = right.length;
        if (n == 0 || m == 0) return 0;
        int[][] d = new int[n + 1][m + 1];
        for (int i = 0; i <= n; i++) d[i][0] = i;
        for (int j = 0; j <= m; j++) d[0][j] = j;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                int cost = left[i - 1] == right[j - 1] ? 0 : 1;
                d[i][j] = Math.min(Math.min(d[i - 1][j] + 1, d[i][j - 1] + 1), d[i - 1][j - 1] + cost);
                if (i > 1 && j > 1 && left[i - 1] == right[j - 2] && left[i - 2] == right[j - 1])
                    d[i][j] = Math.min(d[i][j], d[i - 2][j - 2] + 1);
            }
        }
        int longest = Math.max(n, m);
        return Math.max(0, (longest - d[n][m]) * 100 / longest);
    }
    /** Scores the full name and optionally its base; explicit metadata must still match. */
    public static int similarity(String requested, String actual) {
        String query = normalized(requested), full = normalized(actual);
        if (query.isEmpty() || full.isEmpty() || query.length() > 80 || full.length() > 160) return 0;
        if (query.equals(full)) return 100;
        String queryBase = baseName(query), actualBase = baseName(full);
        if (!queryBase.equals(query)) {
            // An explicitly supplied remark (e.g. a date distinguishing contacts) must not be silently changed.
            if (actualBase.equals(full) || !query.substring(queryBase.length()).equals(full.substring(actualBase.length()))) return 0;
            return editSimilarity(queryBase, actualBase);
        }
        return Math.max(editSimilarity(query, full), editSimilarity(query, actualBase));
    }
    /** 2 = exact full nickname; 1 = non-exact at or above 80%; 0 = below threshold. */
    public static int rank(String requested, String actual) {
        String query = normalized(requested), full = normalized(actual);
        if (query.isEmpty() || full.isEmpty() || query.length() > 80 || full.length() > 160) return 0;
        if (query.equals(full)) return 2;
        return similarity(requested, actual) >= MIN_SIMILARITY ? 1 : 0;
    }
    /** Bounded fallback search fragments. They only retrieve candidates; score always uses the original request. */
    public static List<String> searchKeys(String requested) {
        String raw = requested == null ? "" : requested.trim();
        if (raw.isEmpty()) return java.util.Collections.emptyList();
        List<String> keys = new ArrayList<>();
        keys.add(raw);
        String normalized = normalized(raw);
        int[] chars = raw.codePoints().toArray();
        if (chars.length >= 4 && chars.length <= 80 && baseName(normalized).equals(normalized)) {
            int size = Math.min(4, chars.length / 2);
            String prefix = new String(chars, 0, size).trim();
            String suffix = new String(chars, chars.length - size, size).trim();
            if (prefix.length() >= 2 && !keys.contains(prefix)) keys.add(prefix);
            if (suffix.length() >= 2 && !keys.contains(suffix)) keys.add(suffix);
        }
        return keys;
    }
    /** Returns index, -1 no match, -2 ambiguity at the highest matching rank. Each row is an independent contact. */
    public static int choose(String requested, List<String> actualRows) {
        if (actualRows == null) return -1;
        int best = 0, chosen = -1;
        for (int i = 0; i < actualRows.size(); i++) {
            int r = rank(requested, actualRows.get(i));
            if (r > best) { best = r; chosen = i; }
            else if (r > 0 && r == best) chosen = -2;
        }
        return chosen;
    }
}
