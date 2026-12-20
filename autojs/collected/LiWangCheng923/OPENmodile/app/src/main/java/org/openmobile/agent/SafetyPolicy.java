/*
 * 免责声明：仅供个人学习、技术研究及合法用途。
 * SPDX-License-Identifier: Apache-2.0
 */
package org.openmobile.agent;
import java.util.Set;
public final class SafetyPolicy {
    public static boolean allowed(AgentOrchestrator.Step s, Set<String> scope){
        if(s==null||scope==null||!scope.contains(s.pkg))return false;
        if(!s.pkg.matches("[A-Za-z][A-Za-z0-9_]*(\\.[A-Za-z0-9_]+)+"))return false;
        String p=s.pkg.toLowerCase(java.util.Locale.ROOT);
        for(String word:new String[]{"systemui","permissioncontroller","packageinstaller","authenticator","wallet","bank","alipay","password","settings","launcher","pay"})
            if(p.contains(word))return false;
        return !p.startsWith("com.android.")&&!p.equals("org.openmobile.agent");
    }
}
