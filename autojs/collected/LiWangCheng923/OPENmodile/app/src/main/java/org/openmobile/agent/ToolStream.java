/*
 * 免责声明：仅供个人学习、技术研究及合法用途。
 * SPDX-License-Identifier: Apache-2.0
 */
package org.openmobile.agent;

import java.util.Set;
import java.util.HashSet;
import java.util.function.Consumer;

public final class ToolStream {
    public static final class Step {
        public final String action;
        public final String pkg;
        Step(String action, String pkg) { this.action = action; this.pkg = pkg; }
    }
    private final Set<String> allowed;
    private final boolean readAllowed, scrollAllowed;
    private final Consumer<Step> sink;
    private final StringBuilder line = new StringBuilder();
    private int count, chars;
    private String active;
    private boolean scrolled, done, failed;
    public ToolStream(Set<String> allowed, boolean readAllowed, boolean scrollAllowed, Consumer<Step> sink) {
        this.allowed = new HashSet<>(allowed);
        this.readAllowed = readAllowed;
        this.scrollAllowed = scrollAllowed;
        this.sink = sink;
    }
    private void require(boolean ok, String reason) {
        if (!ok) { failed = true; throw new IllegalArgumentException(reason); }
    }
    public synchronized void feed(String delta) {
        require(!failed, "Stream already rejected");
        for (int i=0; i<delta.length(); i++) {
            char c=delta.charAt(i);
            require(++chars <= 4096, "Stream size limit");
            if (c=='\n') {
                String frame=line.toString();
                line.setLength(0);
                if (frame.endsWith("\r")) frame=frame.substring(0,frame.length()-1);
                accept(frame);
            } else {
                require(line.length()<384, "Frame too long");
                line.append(c);
            }
        }
    }
    private void accept(String frame) {
        if (frame.isEmpty()) return;
        require(!done, "Data after DONE");
        if ("DONE".equals(frame)) {
            require(count>0, "Empty plan"); done=true; return;
        }
        require(count<6, "Too many steps");
        String[] fields=frame.split("\t",-1);
        require(fields.length==2, "Malformed frame");
        String action=fields[0], pkg=fields[1];
        require(allowed.contains(pkg), "App outside authorization");
        switch(action) {
            case "OPEN": active=pkg; break;
            case "READ": require(readAllowed && pkg.equals(active), "Read outside scope"); break;
            case "SCROLL": require(scrollAllowed && !scrolled && pkg.equals(active), "Scroll outside scope"); scrolled=true; break;
            default: require(false,"Unsupported action"); return;
        }
        require(count!=0 || "OPEN".equals(action),"First step must open");
        count++;
        sink.accept(new Step(action,pkg));
    }
    public synchronized void finish() {
        require(!failed, "Stream rejected");
        // An unterminated action must never execute; only a final DONE may lack a newline.
        if (line.length()>0) {
            String rest=line.toString();
            require("DONE".equals(rest), "Incomplete frame");
            line.setLength(0); accept(rest);
        }
        require(done, "Missing DONE");
    }
}
