package org.apache.commons.lang3.text.translate;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class UnicodeUnescaper extends CharSequenceTranslator {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public UnicodeUnescaper() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.text.translate.UnicodeUnescaper.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.apache.commons.lang3.text.translate.CharSequenceTranslator
    public int translate(java.lang.CharSequence r5, int r6, java.io.Writer r7) throws java.io.IOException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            char r0 = r5.charAt(r6)
            r1 = 92
            if (r0 != r1) goto L97
            int r0 = r6 + 1
            int r1 = r5.length()
            if (r0 >= r1) goto L97
            char r0 = r5.charAt(r0)
            r1 = 117(0x75, float:1.64E-43)
            if (r0 != r1) goto L97
            r0 = 2
        L1e:
            int r2 = r6 + r0
            int r3 = r5.length()
            if (r2 >= r3) goto L2f
            char r3 = r5.charAt(r2)
            if (r3 != r1) goto L2f
            int r0 = r0 + 1
            goto L1e
        L2f:
            int r1 = r5.length()
            if (r2 >= r1) goto L3f
            char r1 = r5.charAt(r2)
            r2 = 43
            if (r1 != r2) goto L3f
            int r0 = r0 + 1
        L3f:
            int r1 = r6 + r0
            int r2 = r1 + 4
            int r3 = r5.length()
            if (r2 > r3) goto L74
            java.lang.CharSequence r5 = r5.subSequence(r1, r2)
            java.lang.String r6 = r5.toString()     // Catch: java.lang.NumberFormatException -> L5e
            r1 = 16
            int r6 = java.lang.Integer.parseInt(r6, r1)     // Catch: java.lang.NumberFormatException -> L5e
            char r6 = (char) r6     // Catch: java.lang.NumberFormatException -> L5e
            r7.write(r6)     // Catch: java.lang.NumberFormatException -> L5e
            int r0 = r0 + 4
            return r0
        L5e:
            r6 = move-exception
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unable to parse unicode value: "
            r0.<init>(r1)
            java.lang.StringBuilder r5 = r0.append(r5)
            java.lang.String r5 = r5.toString()
            r7.<init>(r5, r6)
            throw r7
        L74:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Less than 4 hex digits in unicode value: '"
            r0.<init>(r1)
            int r1 = r5.length()
            java.lang.CharSequence r5 = r5.subSequence(r6, r1)
            java.lang.StringBuilder r5 = r0.append(r5)
            java.lang.String r6 = "' due to end of CharSequence"
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r5 = r5.toString()
            r7.<init>(r5)
            throw r7
        L97:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.text.translate.UnicodeUnescaper.translate(java.lang.CharSequence, int, java.io.Writer):int");
    }
}
