/*
 * 免责声明：仅供个人学习、技术研究及合法用途。
 * SPDX-License-Identifier: Apache-2.0
 */
package org.openmobile.agent;
public final class SendGate {
    private SendGate() {}
    public static boolean allowed(long now, long last, long hourStart, int hourCount,
                                  boolean sameText, long minInterval, int maxPerHour) {
        if (now < 0 || last < 0 || hourStart < 0 || hourCount < 0 ||
            minInterval < 0 || maxPerHour < 1 || last > now || hourStart > now) return false;
        if (last > 0 && now - last < minInterval) return false;
        if (sameText && last > 0 && now - last < 120000L) return false;
        return hourStart == 0 || now - hourStart >= 3600000L || hourCount < maxPerHour;
    }
}
