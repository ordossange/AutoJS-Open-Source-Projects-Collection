/*
 * 免责声明：仅供个人学习、技术研究及合法用途。
 * SPDX-License-Identifier: Apache-2.0
 */
package org.openmobile.agent;
import java.util.function.Consumer;

public final class SpeechChunks {
    private final StringBuilder pending = new StringBuilder();
    private final Consumer<String> emit;
    public SpeechChunks(Consumer<String> emit) { this.emit = emit; }
    public void feed(String delta) {
        for (int i=0; i<delta.length(); i++) {
            char c=delta.charAt(i); pending.append(c);
            if (!Character.isHighSurrogate(c) && (c=='。'||c=='！'||c=='？'||c=='!'||c=='?'||c=='\n'||
                (c=='.' && pending.length()>=16) || pending.length()>=180)) flush();
        }
    }
    public void finish() { flush(); }
    private void flush() {
        String s=pending.toString().trim(); pending.setLength(0);
        if(!s.isEmpty()) emit.accept(s);
    }
}
