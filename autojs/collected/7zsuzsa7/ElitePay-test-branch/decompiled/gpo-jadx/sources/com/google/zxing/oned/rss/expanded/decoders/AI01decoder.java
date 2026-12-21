package com.google.zxing.oned.rss.expanded.decoders;

/* JADX INFO: loaded from: classes2.dex */
abstract class AI01decoder extends AbstractExpandedDecoder {
    protected static final int GTIN_SIZE = 40;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    AI01decoder(com.google.zxing.common.BitArray r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.decoders.AI01decoder.<init>(com.google.zxing.common.BitArray):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final void encodeCompressedGtin(java.lang.StringBuilder r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "(01)"
            r3.append(r0)
            int r0 = r3.length()
            r1 = 57
            r3.append(r1)
            r2.encodeCompressedGtinWithoutAI(r3, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.decoders.AI01decoder.encodeCompressedGtin(java.lang.StringBuilder, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final void encodeCompressedGtinWithoutAI(java.lang.StringBuilder r5, int r6, int r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            r1 = 4
            if (r0 >= r1) goto L2c
            com.google.zxing.oned.rss.expanded.decoders.GeneralAppIdDecoder r1 = r4.getGeneralDecoder()
            int r2 = r0 * 10
            int r2 = r2 + r6
            r3 = 10
            int r1 = r1.extractNumericValueFromBitArray(r2, r3)
            int r2 = r1 / 100
            r3 = 48
            if (r2 != 0) goto L1f
            r5.append(r3)
        L1f:
            int r2 = r1 / 10
            if (r2 != 0) goto L26
            r5.append(r3)
        L26:
            r5.append(r1)
            int r0 = r0 + 1
            goto L6
        L2c:
            appendCheckDigit(r5, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.decoders.AI01decoder.encodeCompressedGtinWithoutAI(java.lang.StringBuilder, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void appendCheckDigit(java.lang.StringBuilder r5, int r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r0
            r2 = r1
        L8:
            r3 = 13
            if (r1 >= r3) goto L1e
            int r3 = r1 + r6
            char r3 = r5.charAt(r3)
            int r3 = r3 + (-48)
            r4 = r1 & 1
            if (r4 != 0) goto L1a
            int r3 = r3 * 3
        L1a:
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L8
        L1e:
            r6 = 10
            int r2 = r2 % r6
            int r1 = 10 - r2
            if (r1 != r6) goto L26
            goto L27
        L26:
            r0 = r1
        L27:
            r5.append(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.decoders.AI01decoder.appendCheckDigit(java.lang.StringBuilder, int):void");
    }
}
