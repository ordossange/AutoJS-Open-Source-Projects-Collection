package com.google.zxing.oned;

/* JADX INFO: loaded from: classes2.dex */
public final class EAN8Reader extends UPCEANReader {
    private final int[] decodeMiddleCounters;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public EAN8Reader() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = 4
            int[] r0 = new int[r0]
            r1.decodeMiddleCounters = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.EAN8Reader.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.oned.UPCEANReader
    protected int decodeMiddle(com.google.zxing.common.BitArray r9, int[] r10, java.lang.StringBuilder r11) throws com.google.zxing.NotFoundException {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r8.decodeMiddleCounters
            r1 = 0
            r0[r1] = r1
            r2 = 1
            r0[r2] = r1
            r3 = 2
            r0[r3] = r1
            r3 = 3
            r0[r3] = r1
            int r3 = r9.getSize()
            r10 = r10[r2]
            r4 = r1
        L1a:
            r5 = 4
            if (r4 >= r5) goto L38
            if (r10 >= r3) goto L38
            int[][] r5 = com.google.zxing.oned.EAN8Reader.L_PATTERNS
            int r5 = decodeDigit(r9, r0, r10, r5)
            int r5 = r5 + 48
            char r5 = (char) r5
            r11.append(r5)
            int r5 = r0.length
            r6 = r1
        L2d:
            if (r6 >= r5) goto L35
            r7 = r0[r6]
            int r10 = r10 + r7
            int r6 = r6 + 1
            goto L2d
        L35:
            int r4 = r4 + 1
            goto L1a
        L38:
            int[] r4 = com.google.zxing.oned.EAN8Reader.MIDDLE_PATTERN
            int[] r10 = findGuardPattern(r9, r10, r2, r4)
            r10 = r10[r2]
            r2 = r1
        L41:
            if (r2 >= r5) goto L5e
            if (r10 >= r3) goto L5e
            int[][] r4 = com.google.zxing.oned.EAN8Reader.L_PATTERNS
            int r4 = decodeDigit(r9, r0, r10, r4)
            int r4 = r4 + 48
            char r4 = (char) r4
            r11.append(r4)
            int r4 = r0.length
            r6 = r1
        L53:
            if (r6 >= r4) goto L5b
            r7 = r0[r6]
            int r10 = r10 + r7
            int r6 = r6 + 1
            goto L53
        L5b:
            int r2 = r2 + 1
            goto L41
        L5e:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.EAN8Reader.decodeMiddle(com.google.zxing.common.BitArray, int[], java.lang.StringBuilder):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.oned.UPCEANReader
    com.google.zxing.BarcodeFormat getBarcodeFormat() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.BarcodeFormat r0 = com.google.zxing.BarcodeFormat.EAN_8
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.EAN8Reader.getBarcodeFormat():com.google.zxing.BarcodeFormat");
    }
}
