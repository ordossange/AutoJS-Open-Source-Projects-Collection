package com.google.zxing.oned.rss.expanded;

/* JADX INFO: loaded from: classes2.dex */
final class BitArrayBuilder {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private BitArrayBuilder() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.BitArrayBuilder.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static com.google.zxing.common.BitArray buildBitArray(java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair> r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r9.size()
            int r0 = r0 * 2
            int r1 = r0 + (-1)
            int r2 = r9.size()
            r3 = 1
            int r2 = r2 - r3
            java.lang.Object r2 = r9.get(r2)
            com.google.zxing.oned.rss.expanded.ExpandedPair r2 = (com.google.zxing.oned.rss.expanded.ExpandedPair) r2
            com.google.zxing.oned.rss.DataCharacter r2 = r2.getRightChar()
            if (r2 != 0) goto L21
            int r1 = r0 + (-2)
        L21:
            int r1 = r1 * 12
            com.google.zxing.common.BitArray r0 = new com.google.zxing.common.BitArray
            r0.<init>(r1)
            r1 = 0
            java.lang.Object r2 = r9.get(r1)
            com.google.zxing.oned.rss.expanded.ExpandedPair r2 = (com.google.zxing.oned.rss.expanded.ExpandedPair) r2
            com.google.zxing.oned.rss.DataCharacter r2 = r2.getRightChar()
            int r2 = r2.getValue()
            r4 = 11
            r5 = r4
        L3a:
            if (r5 < 0) goto L49
            int r6 = r3 << r5
            r6 = r6 & r2
            if (r6 == 0) goto L44
            r0.set(r1)
        L44:
            int r1 = r1 + 1
            int r5 = r5 + (-1)
            goto L3a
        L49:
            r2 = r3
        L4a:
            int r5 = r9.size()
            if (r2 >= r5) goto L8f
            java.lang.Object r5 = r9.get(r2)
            com.google.zxing.oned.rss.expanded.ExpandedPair r5 = (com.google.zxing.oned.rss.expanded.ExpandedPair) r5
            com.google.zxing.oned.rss.DataCharacter r6 = r5.getLeftChar()
            int r6 = r6.getValue()
            r7 = r4
        L5f:
            if (r7 < 0) goto L6e
            int r8 = r3 << r7
            r8 = r8 & r6
            if (r8 == 0) goto L69
            r0.set(r1)
        L69:
            int r1 = r1 + 1
            int r7 = r7 + (-1)
            goto L5f
        L6e:
            com.google.zxing.oned.rss.DataCharacter r6 = r5.getRightChar()
            if (r6 == 0) goto L8c
            com.google.zxing.oned.rss.DataCharacter r5 = r5.getRightChar()
            int r5 = r5.getValue()
            r6 = r4
        L7d:
            if (r6 < 0) goto L8c
            int r7 = r3 << r6
            r7 = r7 & r5
            if (r7 == 0) goto L87
            r0.set(r1)
        L87:
            int r1 = r1 + 1
            int r6 = r6 + (-1)
            goto L7d
        L8c:
            int r2 = r2 + 1
            goto L4a
        L8f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.BitArrayBuilder.buildBitArray(java.util.List):com.google.zxing.common.BitArray");
    }
}
