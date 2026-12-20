/*
 * 免责声明：仅供个人学习、技术研究及合法用途。
 * SPDX-License-Identifier: Apache-2.0
 */
package org.openmobile.agent;
public final class FunctionToolGate {
    private FunctionToolGate() {}
    public static boolean validSearch(String query, String approved, boolean enabled) {
        return enabled && query != null && approved != null && query.length() >= 1 &&
            query.length() <= 1000 && query.equals(approved) &&
            !query.contains("\u0000") && !query.contains("\r") && !query.contains("\n");
    }
    public static boolean allowedName(String name, boolean searchEnabled) {
        return "local_time".equals(name) || (searchEnabled && "search_web".equals(name));
    }
}
