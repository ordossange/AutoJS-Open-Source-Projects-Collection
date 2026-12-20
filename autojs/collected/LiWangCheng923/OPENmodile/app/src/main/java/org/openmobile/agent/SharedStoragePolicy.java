/* SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent;

/** Pure path policy for the optional public-storage index. Not a replacement for canonical path checks. */
public final class SharedStoragePolicy {
    private SharedStoragePolicy(){}
    public static boolean allowedRelative(String path){
        if(path==null||path.startsWith("/")||path.startsWith("\\")||path.indexOf('\\')>=0)return false;
        if(path.isEmpty())return true;
        String[] parts=path.split("/",-1);
        if(parts[0].equalsIgnoreCase("Android"))return false;
        for(String part:parts)if(part.isEmpty()||part.startsWith(".")||part.indexOf(0)>=0)return false;
        return true;
    }
}
