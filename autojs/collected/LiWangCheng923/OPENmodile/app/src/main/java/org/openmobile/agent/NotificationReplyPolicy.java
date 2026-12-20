/* SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent;

import java.util.List;

/** Pure policy used by the notification adapter and host tests. No fuzzy direct replies. */
public final class NotificationReplyPolicy {
    private NotificationReplyPolicy() {}
    public static final long MAX_AGE_MS = 24L * 60L * 60L * 1000L;

    public static boolean eligible(String pkg, String expectedPkg, boolean sameUser, boolean summary,
                                   boolean ongoing, long posted, long now, String requested, String title) {
        return (ReplyIntent.QQ.equals(pkg) || ReplyIntent.WECHAT.equals(pkg))
            && pkg.equals(expectedPkg) && sameUser && !summary && !ongoing
            && posted > 0 && now >= posted && now - posted <= MAX_AGE_MS
            && ContactNameMatcher.rank(requested, title) == 2;
    }

    public static boolean directIdentity(String requested, boolean explicitlyOneToOne,
                                         String conversationTitle, List<String> incomingNames,
                                         boolean latestIsIncoming) {
        if (!explicitlyOneToOne || !latestIsIncoming || incomingNames == null || incomingNames.isEmpty()) return false;
        if (conversationTitle != null && !conversationTitle.trim().isEmpty()
            && ContactNameMatcher.rank(requested, conversationTitle) != 2) return false;
        for (String sender : incomingNames) if (ContactNameMatcher.rank(requested, sender) != 2) return false;
        return true;
    }

    public static boolean replyAction(int semantic, String label, int freeFormCount, int totalInputs,
                                      boolean ownCreator, boolean mutable, boolean authRequired) {
        boolean labeled = "回复".equals(label) || "快捷回复".equals(label) || "直接回复".equals(label)
            || "reply".equalsIgnoreCase(label) || "quick reply".equalsIgnoreCase(label);
        // Android Notification.Action.SEMANTIC_ACTION_REPLY = 1; NONE = 0.
        return ownCreator && mutable && !authRequired && freeFormCount == 1 && totalInputs == 1
            && (semantic == 1 || (semantic == 0 && labeled));
    }

    public static int uniqueIndex(List<Boolean> matches) {
        int found = -1;
        for (int i=0; i<matches.size(); i++) {
            if (!Boolean.TRUE.equals(matches.get(i))) continue;
            if (found != -1) return -2;
            found = i;
        }
        return found;
    }
}
