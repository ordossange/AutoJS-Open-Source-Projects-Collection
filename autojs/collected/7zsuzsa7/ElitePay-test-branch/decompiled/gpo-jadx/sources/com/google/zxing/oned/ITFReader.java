package com.google.zxing.oned;

/* JADX INFO: loaded from: classes2.dex */
public final class ITFReader extends OneDReader {
    private static final int[] DEFAULT_ALLOWED_LENGTHS;
    private static final int[] END_PATTERN_REVERSED;
    private static final float MAX_AVG_VARIANCE = 0.38f;
    private static final float MAX_INDIVIDUAL_VARIANCE = 0.78f;
    private static final int N = 1;
    static final int[][] PATTERNS;
    private static final int[] START_PATTERN;
    private static final int W = 3;
    private int narrowLineWidth;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ITFReader() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = -1
            r1.narrowLineWidth = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.ITFReader.<init>():void");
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
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 12
            r1 = 14
            r2 = 6
            r3 = 8
            r4 = 10
            int[] r0 = new int[]{r2, r3, r4, r0, r1}
            com.google.zxing.oned.ITFReader.DEFAULT_ALLOWED_LENGTHS = r0
            r0 = 1
            int[] r1 = new int[]{r0, r0, r0, r0}
            com.google.zxing.oned.ITFReader.START_PATTERN = r1
            r1 = 3
            int[] r2 = new int[]{r0, r0, r1}
            com.google.zxing.oned.ITFReader.END_PATTERN_REVERSED = r2
            int[] r3 = new int[]{r0, r0, r1, r1, r0}
            int[] r4 = new int[]{r1, r0, r0, r0, r1}
            int[] r5 = new int[]{r0, r1, r0, r0, r1}
            int[] r6 = new int[]{r1, r1, r0, r0, r0}
            int[] r7 = new int[]{r0, r0, r1, r0, r1}
            int[] r8 = new int[]{r1, r0, r1, r0, r0}
            int[] r9 = new int[]{r0, r1, r1, r0, r0}
            int[] r10 = new int[]{r0, r0, r0, r1, r1}
            int[] r11 = new int[]{r1, r0, r0, r1, r0}
            int[] r12 = new int[]{r0, r1, r0, r1, r0}
            int[][] r0 = new int[][]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12}
            com.google.zxing.oned.ITFReader.PATTERNS = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.ITFReader.<clinit>():void");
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
    public com.google.zxing.Result decodeRow(int r11, com.google.zxing.common.BitArray r12, java.util.Map<com.google.zxing.DecodeHintType, ?> r13) throws com.google.zxing.FormatException, com.google.zxing.NotFoundException {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r10.decodeStart(r12)
            int[] r1 = r10.decodeEnd(r12)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r3 = 20
            r2.<init>(r3)
            r3 = 1
            r4 = r0[r3]
            r5 = 0
            r6 = r1[r5]
            decodeMiddle(r12, r4, r6, r2)
            java.lang.String r12 = r2.toString()
            r2 = 0
            if (r13 == 0) goto L2f
            com.google.zxing.DecodeHintType r4 = com.google.zxing.DecodeHintType.ALLOWED_LENGTHS
            java.lang.Object r13 = r13.get(r4)
            int[] r13 = (int[]) r13
            int[] r13 = (int[]) r13
            goto L30
        L2f:
            r13 = r2
        L30:
            if (r13 != 0) goto L34
            int[] r13 = com.google.zxing.oned.ITFReader.DEFAULT_ALLOWED_LENGTHS
        L34:
            int r4 = r12.length()
            int r6 = r13.length
            r7 = r5
            r8 = r7
        L3b:
            if (r7 >= r6) goto L49
            r9 = r13[r7]
            if (r4 != r9) goto L43
            r13 = r3
            goto L4a
        L43:
            if (r9 <= r8) goto L46
            r8 = r9
        L46:
            int r7 = r7 + 1
            goto L3b
        L49:
            r13 = r5
        L4a:
            if (r13 != 0) goto L4f
            if (r4 <= r8) goto L4f
            r13 = r3
        L4f:
            if (r13 == 0) goto L71
            com.google.zxing.Result r13 = new com.google.zxing.Result
            r4 = 2
            com.google.zxing.ResultPoint[] r4 = new com.google.zxing.ResultPoint[r4]
            com.google.zxing.ResultPoint r6 = new com.google.zxing.ResultPoint
            r0 = r0[r3]
            float r0 = (float) r0
            float r11 = (float) r11
            r6.<init>(r0, r11)
            r4[r5] = r6
            com.google.zxing.ResultPoint r0 = new com.google.zxing.ResultPoint
            r1 = r1[r5]
            float r1 = (float) r1
            r0.<init>(r1, r11)
            r4[r3] = r0
            com.google.zxing.BarcodeFormat r11 = com.google.zxing.BarcodeFormat.ITF
            r13.<init>(r12, r2, r4, r11)
            return r13
        L71:
            com.google.zxing.FormatException r11 = com.google.zxing.FormatException.getFormatInstance()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.ITFReader.decodeRow(int, com.google.zxing.common.BitArray, java.util.Map):com.google.zxing.Result");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void decodeMiddle(com.google.zxing.common.BitArray r9, int r10, int r11, java.lang.StringBuilder r12) throws com.google.zxing.NotFoundException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 10
            int[] r1 = new int[r0]
            r2 = 5
            int[] r3 = new int[r2]
            int[] r4 = new int[r2]
        Le:
            if (r10 >= r11) goto L42
            recordPattern(r9, r10, r1)
            r5 = 0
            r6 = r5
        L15:
            if (r6 >= r2) goto L26
            int r7 = r6 * 2
            r8 = r1[r7]
            r3[r6] = r8
            int r7 = r7 + 1
            r7 = r1[r7]
            r4[r6] = r7
            int r6 = r6 + 1
            goto L15
        L26:
            int r6 = decodeDigit(r3)
            int r6 = r6 + 48
            char r6 = (char) r6
            r12.append(r6)
            int r6 = decodeDigit(r4)
            int r6 = r6 + 48
            char r6 = (char) r6
            r12.append(r6)
        L3a:
            if (r5 >= r0) goto Le
            r6 = r1[r5]
            int r10 = r10 + r6
            int r5 = r5 + 1
            goto L3a
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.ITFReader.decodeMiddle(com.google.zxing.common.BitArray, int, int, java.lang.StringBuilder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int[] decodeStart(com.google.zxing.common.BitArray r4) throws com.google.zxing.NotFoundException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = skipWhiteSpace(r4)
            int[] r1 = com.google.zxing.oned.ITFReader.START_PATTERN
            int[] r0 = findGuardPattern(r4, r0, r1)
            r1 = 1
            r1 = r0[r1]
            r2 = 0
            r2 = r0[r2]
            int r1 = r1 - r2
            int r1 = r1 / 4
            r3.narrowLineWidth = r1
            r3.validateQuietZone(r4, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.ITFReader.decodeStart(com.google.zxing.common.BitArray):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void validateQuietZone(com.google.zxing.common.BitArray r3, int r4) throws com.google.zxing.NotFoundException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.narrowLineWidth
            int r0 = r0 * 10
            if (r0 >= r4) goto Lc
            goto Ld
        Lc:
            r0 = r4
        Ld:
            int r4 = r4 + (-1)
        Lf:
            if (r0 <= 0) goto L1f
            if (r4 < 0) goto L1f
            boolean r1 = r3.get(r4)
            if (r1 == 0) goto L1a
            goto L1f
        L1a:
            int r0 = r0 + (-1)
            int r4 = r4 + (-1)
            goto Lf
        L1f:
            if (r0 != 0) goto L22
            return
        L22:
            com.google.zxing.NotFoundException r3 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.ITFReader.validateQuietZone(com.google.zxing.common.BitArray, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int skipWhiteSpace(com.google.zxing.common.BitArray r2) throws com.google.zxing.NotFoundException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.getSize()
            r1 = 0
            int r2 = r2.getNextSet(r1)
            if (r2 == r0) goto L11
            return r2
        L11:
            com.google.zxing.NotFoundException r2 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.ITFReader.skipWhiteSpace(com.google.zxing.common.BitArray):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int[] decodeEnd(com.google.zxing.common.BitArray r7) throws com.google.zxing.NotFoundException {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r7.reverse()
            int r0 = skipWhiteSpace(r7)     // Catch: java.lang.Throwable -> L2f
            int[] r1 = com.google.zxing.oned.ITFReader.END_PATTERN_REVERSED     // Catch: java.lang.Throwable -> L2f
            int[] r0 = findGuardPattern(r7, r0, r1)     // Catch: java.lang.Throwable -> L2f
            r1 = 0
            r2 = r0[r1]     // Catch: java.lang.Throwable -> L2f
            r6.validateQuietZone(r7, r2)     // Catch: java.lang.Throwable -> L2f
            r2 = r0[r1]     // Catch: java.lang.Throwable -> L2f
            int r3 = r7.getSize()     // Catch: java.lang.Throwable -> L2f
            r4 = 1
            r5 = r0[r4]     // Catch: java.lang.Throwable -> L2f
            int r3 = r3 - r5
            r0[r1] = r3     // Catch: java.lang.Throwable -> L2f
            int r1 = r7.getSize()     // Catch: java.lang.Throwable -> L2f
            int r1 = r1 - r2
            r0[r4] = r1     // Catch: java.lang.Throwable -> L2f
            r7.reverse()
            return r0
        L2f:
            r0 = move-exception
            r7.reverse()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.ITFReader.decodeEnd(com.google.zxing.common.BitArray):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int[] findGuardPattern(com.google.zxing.common.BitArray r11, int r12, int[] r13) throws com.google.zxing.NotFoundException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r13.length
            int[] r1 = new int[r0]
            int r2 = r11.getSize()
            r3 = 0
            r4 = r12
            r5 = r3
            r6 = r5
        L10:
            if (r12 >= r2) goto L53
            boolean r7 = r11.get(r12)
            r7 = r7 ^ r5
            r8 = 1
            if (r7 == 0) goto L20
            r7 = r1[r6]
            int r7 = r7 + r8
            r1[r6] = r7
            goto L50
        L20:
            int r7 = r0 + (-1)
            if (r6 != r7) goto L4a
            r9 = 1061662228(0x3f47ae14, float:0.78)
            float r9 = patternMatchVariance(r1, r13, r9)
            r10 = 1052938076(0x3ec28f5c, float:0.38)
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r9 >= 0) goto L37
            int[] r11 = new int[]{r4, r12}
            return r11
        L37:
            r9 = r1[r3]
            r10 = r1[r8]
            int r9 = r9 + r10
            int r4 = r4 + r9
            int r9 = r0 + (-2)
            r10 = 2
            java.lang.System.arraycopy(r1, r10, r1, r3, r9)
            r1[r9] = r3
            r1[r7] = r3
            int r6 = r6 + (-1)
            goto L4c
        L4a:
            int r6 = r6 + 1
        L4c:
            r1[r6] = r8
            r5 = r5 ^ 1
        L50:
            int r12 = r12 + 1
            goto L10
        L53:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.ITFReader.findGuardPattern(com.google.zxing.common.BitArray, int, int[]):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int decodeDigit(int[] r6) throws com.google.zxing.NotFoundException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[][] r0 = com.google.zxing.oned.ITFReader.PATTERNS
            int r0 = r0.length
            r1 = 1052938076(0x3ec28f5c, float:0.38)
            r2 = -1
            r3 = 0
        Ld:
            if (r3 >= r0) goto L23
            int[][] r4 = com.google.zxing.oned.ITFReader.PATTERNS
            r4 = r4[r3]
            r5 = 1061662228(0x3f47ae14, float:0.78)
            float r4 = patternMatchVariance(r6, r4, r5)
            int r5 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r5 >= 0) goto L20
            r2 = r3
            r1 = r4
        L20:
            int r3 = r3 + 1
            goto Ld
        L23:
            if (r2 < 0) goto L26
            return r2
        L26:
            com.google.zxing.NotFoundException r6 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.ITFReader.decodeDigit(int[]):int");
    }
}
