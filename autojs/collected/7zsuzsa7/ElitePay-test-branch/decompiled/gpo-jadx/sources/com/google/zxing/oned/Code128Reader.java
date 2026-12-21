package com.google.zxing.oned;

/* JADX INFO: loaded from: classes2.dex */
public final class Code128Reader extends OneDReader {
    private static final int CODE_CODE_A = 101;
    private static final int CODE_CODE_B = 100;
    private static final int CODE_CODE_C = 99;
    private static final int CODE_FNC_1 = 102;
    private static final int CODE_FNC_2 = 97;
    private static final int CODE_FNC_3 = 96;
    private static final int CODE_FNC_4_A = 101;
    private static final int CODE_FNC_4_B = 100;
    static final int[][] CODE_PATTERNS;
    private static final int CODE_SHIFT = 98;
    private static final int CODE_START_A = 103;
    private static final int CODE_START_B = 104;
    private static final int CODE_START_C = 105;
    private static final int CODE_STOP = 106;
    private static final float MAX_AVG_VARIANCE = 0.25f;
    private static final float MAX_INDIVIDUAL_VARIANCE = 0.7f;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Code128Reader() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.Code128Reader.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static {
        /*
            Method dump skipped, instruction units count: 2468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.Code128Reader.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int[] findStartPattern(com.google.zxing.common.BitArray r14) throws com.google.zxing.NotFoundException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r14.getSize()
            r1 = 0
            int r2 = r14.getNextSet(r1)
            r3 = 6
            int[] r3 = new int[r3]
            r5 = r1
            r6 = r5
            r4 = r2
        L14:
            if (r2 >= r0) goto L75
            boolean r7 = r14.get(r2)
            r7 = r7 ^ r5
            r8 = 1
            if (r7 == 0) goto L24
            r7 = r3[r6]
            int r7 = r7 + r8
            r3[r6] = r7
            goto L72
        L24:
            r7 = 5
            if (r6 != r7) goto L6c
            r9 = -1
            r10 = 1048576000(0x3e800000, float:0.25)
            r11 = 103(0x67, float:1.44E-43)
        L2c:
            r12 = 105(0x69, float:1.47E-43)
            if (r11 > r12) goto L44
            int[][] r12 = com.google.zxing.oned.Code128Reader.CODE_PATTERNS
            r12 = r12[r11]
            r13 = 1060320051(0x3f333333, float:0.7)
            float r12 = patternMatchVariance(r3, r12, r13)
            int r13 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r13 >= 0) goto L41
            r9 = r11
            r10 = r12
        L41:
            int r11 = r11 + 1
            goto L2c
        L44:
            r10 = 2
            if (r9 < 0) goto L5b
            int r11 = r2 - r4
            int r11 = r11 / r10
            int r11 = r4 - r11
            int r11 = java.lang.Math.max(r1, r11)
            boolean r11 = r14.isRange(r11, r4, r1)
            if (r11 == 0) goto L5b
            int[] r14 = new int[]{r4, r2, r9}
            return r14
        L5b:
            r9 = r3[r1]
            r11 = r3[r8]
            int r9 = r9 + r11
            int r4 = r4 + r9
            r9 = 4
            java.lang.System.arraycopy(r3, r10, r3, r1, r9)
            r3[r9] = r1
            r3[r7] = r1
            int r6 = r6 + (-1)
            goto L6e
        L6c:
            int r6 = r6 + 1
        L6e:
            r3[r6] = r8
            r5 = r5 ^ 1
        L72:
            int r2 = r2 + 1
            goto L14
        L75:
            com.google.zxing.NotFoundException r14 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.Code128Reader.findStartPattern(com.google.zxing.common.BitArray):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int decodeCode(com.google.zxing.common.BitArray r3, int[] r4, int r5) throws com.google.zxing.NotFoundException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            recordPattern(r3, r5, r4)
            r3 = 1048576000(0x3e800000, float:0.25)
            r5 = -1
            r0 = 0
        Lc:
            int[][] r1 = com.google.zxing.oned.Code128Reader.CODE_PATTERNS
            int r2 = r1.length
            if (r0 >= r2) goto L23
            r1 = r1[r0]
            r2 = 1060320051(0x3f333333, float:0.7)
            float r1 = patternMatchVariance(r4, r1, r2)
            int r2 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r2 >= 0) goto L20
            r5 = r0
            r3 = r1
        L20:
            int r0 = r0 + 1
            goto Lc
        L23:
            if (r5 < 0) goto L26
            return r5
        L26:
            com.google.zxing.NotFoundException r3 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.Code128Reader.decodeCode(com.google.zxing.common.BitArray, int[], int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.oned.OneDReader
    public com.google.zxing.Result decodeRow(int r25, com.google.zxing.common.BitArray r26, java.util.Map<com.google.zxing.DecodeHintType, ?> r27) throws com.google.zxing.NotFoundException, com.google.zxing.FormatException, com.google.zxing.ChecksumException {
        /*
            Method dump skipped, instruction units count: 638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.Code128Reader.decodeRow(int, com.google.zxing.common.BitArray, java.util.Map):com.google.zxing.Result");
    }
}
