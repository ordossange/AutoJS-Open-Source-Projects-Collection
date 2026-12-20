/* SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent;
import java.util.*;
/** Check cached navigation signatures against the fresh page, not coordinates or historical contact text. */
public final class ReplyPathPolicy {
    private ReplyPathPolicy(){}
    public static boolean cacheable(String key){return key!=null&&key.matches("com\\.tencent\\.(?:mm|mobileqq):[1-9][0-9]*:[0-9a-f]{24}");}
    public static boolean locator(List<Integer> expected,String id,String cls,List<Integer> actual,String actualId,String actualCls){
        return expected!=null && !expected.isEmpty() && expected.size()<=40 && expected.equals(actual)
            && Objects.equals(id,actualId)&&cls!=null&&!cls.isEmpty()&&cls.equals(actualCls);
    }
    public static boolean transition(String expected,String observed,boolean changed){
        return changed&&cacheable(expected)&&expected.equals(observed);
    }
}
