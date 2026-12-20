/* SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/** Per-task, in-memory progress ledger. Does not retain screen text or message contents. */
public final class DynamicExecutionState {
    private final Map<String, Integer> attempts = new LinkedHashMap<>();
    private final Map<String, Integer> visits = new LinkedHashMap<>();
    private final java.util.HashSet<String> suppressed = new java.util.HashSet<>();
    private int stalls;
    private int observed;
    private int transitions;

    public static String fingerprint(String pkg, Iterable<String> controls) {
        // Length-framing avoids delimiter collisions. Digest avoids retaining UI text.
        try {
            java.security.MessageDigest digest = java.security.MessageDigest.getInstance("SHA-256");
            append(digest, pkg);
            for (String control : controls) append(digest, control);
            return java.util.Base64.getEncoder().encodeToString(digest.digest());
        } catch (java.security.NoSuchAlgorithmException e) { throw new IllegalStateException(e); }
    }
    private static void append(java.security.MessageDigest digest, String value) {
        byte[] data = Objects.toString(value, "").getBytes(java.nio.charset.StandardCharsets.UTF_8);
        digest.update((byte)(data.length >>> 24));
        digest.update((byte)(data.length >>> 16));
        digest.update((byte)(data.length >>> 8));
        digest.update((byte)data.length);
        digest.update(data);
    }
    private static int increment(Map<String, Integer> map, String key) {
        int count = map.getOrDefault(key, 0) + 1;
        map.put(key, count);
        if (map.size() > 512) map.remove(map.keySet().iterator().next());
        return count;
    }
    public boolean observe(String state) {
        observed++;
        // A-B-A-B navigation loops are also bounded, not just consecutive identical pages.
        return increment(visits, state) <= 14 && stalls < 8;
    }
    public boolean allow(String state, String action, String target) {
        String key = fingerprint(state, java.util.Arrays.asList(action, target));
        return !suppressed.contains(key) && increment(attempts, key) <= 2;
    }
    public void suppress(String state, String action, String target) {
        String key = fingerprint(state, java.util.Arrays.asList(action, target));
        suppressed.add(key);
    }
    /** Verified stage progress grants a new navigation budget, never clears unknown effects. */
    public void stageBoundary() {
        visits.clear();
        attempts.clear();
        outcome(true);
    }
    public void outcome(boolean evidence) {
        if (evidence) { transitions++; stalls = 0; }
        else stalls++;
    }
    public int stalls() { return stalls; }
    public int observations() { return observed; }
    public int transitions() { return transitions; }

    /** Unknown side effects must never be retried automatically. */
    public static boolean effectHint(String label, String id) {
        String s = (Objects.toString(label, "") + " " + Objects.toString(id, "")).toLowerCase(java.util.Locale.ROOT);
        for (String term : new String[]{"发送","删除","清空","发布","发表","转发","分享","提交",
                "send","delete","clear_all","publish","share","forward","submit","post_button"}) {
            if (s.contains(term)) return true;
        }
        return false;
    }
}
