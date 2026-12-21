package com.google.zxing.pdf417.detector;

/* JADX INFO: loaded from: classes2.dex */
public final class Detector {
    private static final int BARCODE_MIN_HEIGHT = 10;
    private static final int[] INDEXES_START_PATTERN;
    private static final int[] INDEXES_STOP_PATTERN;
    private static final float MAX_AVG_VARIANCE = 0.42f;
    private static final float MAX_INDIVIDUAL_VARIANCE = 0.8f;
    private static final int MAX_PATTERN_DRIFT = 5;
    private static final int MAX_PIXEL_DRIFT = 3;
    private static final int ROW_STEP = 5;
    private static final int SKIPPED_ROW_COUNT_MAX = 25;
    private static final int[] START_PATTERN;
    private static final int[] STOP_PATTERN;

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
            r0 = 1
            r1 = 5
            r2 = 0
            r3 = 4
            int[] r0 = new int[]{r2, r3, r0, r1}
            com.google.zxing.pdf417.detector.Detector.INDEXES_START_PATTERN = r0
            r0 = 7
            r1 = 3
            r2 = 6
            r3 = 2
            int[] r0 = new int[]{r2, r3, r0, r1}
            com.google.zxing.pdf417.detector.Detector.INDEXES_STOP_PATTERN = r0
            r0 = 8
            int[] r0 = new int[r0]
            r0 = {x002c: FILL_ARRAY_DATA , data: [8, 1, 1, 1, 1, 1, 1, 3} // fill-array
            com.google.zxing.pdf417.detector.Detector.START_PATTERN = r0
            r0 = 9
            int[] r0 = new int[r0]
            r0 = {x0040: FILL_ARRAY_DATA , data: [7, 1, 1, 3, 1, 1, 1, 2, 1} // fill-array
            com.google.zxing.pdf417.detector.Detector.STOP_PATTERN = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.detector.Detector.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private Detector() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.detector.Detector.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.zxing.pdf417.detector.PDF417DetectorResult detect(com.google.zxing.BinaryBitmap r1, java.util.Map<com.google.zxing.DecodeHintType, ?> r2, boolean r3) throws com.google.zxing.NotFoundException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.common.BitMatrix r1 = r1.getBlackMatrix()
            java.util.List r2 = detect(r3, r1)
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L1e
            com.google.zxing.common.BitMatrix r1 = r1.clone()
            r1.rotate180()
            java.util.List r2 = detect(r3, r1)
        L1e:
            com.google.zxing.pdf417.detector.PDF417DetectorResult r3 = new com.google.zxing.pdf417.detector.PDF417DetectorResult
            r3.<init>(r1, r2)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.detector.Detector.detect(com.google.zxing.BinaryBitmap, java.util.Map, boolean):com.google.zxing.pdf417.detector.PDF417DetectorResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.util.List<com.google.zxing.ResultPoint[]> detect(boolean r8, com.google.zxing.common.BitMatrix r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            r2 = r1
            r3 = r2
        Ld:
            r4 = r3
        Le:
            int r5 = r9.getHeight()
            if (r2 >= r5) goto L7e
            com.google.zxing.ResultPoint[] r3 = findVertices(r9, r2, r3)
            r5 = r3[r1]
            r6 = 1
            if (r5 != 0) goto L55
            r5 = 3
            r7 = r3[r5]
            if (r7 != 0) goto L55
            if (r4 != 0) goto L25
            goto L7e
        L25:
            java.util.Iterator r3 = r0.iterator()
        L29:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L51
            java.lang.Object r4 = r3.next()
            com.google.zxing.ResultPoint[] r4 = (com.google.zxing.ResultPoint[]) r4
            r7 = r4[r6]
            if (r7 == 0) goto L43
            float r2 = (float) r2
            float r7 = r7.getY()
            float r2 = java.lang.Math.max(r2, r7)
            int r2 = (int) r2
        L43:
            r4 = r4[r5]
            if (r4 == 0) goto L29
            float r4 = r4.getY()
            int r4 = (int) r4
            int r2 = java.lang.Math.max(r2, r4)
            goto L29
        L51:
            int r2 = r2 + 5
            r3 = r1
            goto Ld
        L55:
            r0.add(r3)
            if (r8 != 0) goto L5b
            goto L7e
        L5b:
            r2 = 2
            r4 = r3[r2]
            if (r4 == 0) goto L6c
            float r4 = r4.getX()
            int r4 = (int) r4
            r2 = r3[r2]
            float r2 = r2.getY()
            goto L7a
        L6c:
            r2 = 4
            r4 = r3[r2]
            float r4 = r4.getX()
            int r4 = (int) r4
            r2 = r3[r2]
            float r2 = r2.getY()
        L7a:
            int r2 = (int) r2
            r3 = r4
            r4 = r6
            goto Le
        L7e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.detector.Detector.detect(boolean, com.google.zxing.common.BitMatrix):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.ResultPoint[] findVertices(com.google.zxing.common.BitMatrix r9, int r10, int r11) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r6 = r9.getHeight()
            int r7 = r9.getWidth()
            r0 = 8
            com.google.zxing.ResultPoint[] r8 = new com.google.zxing.ResultPoint[r0]
            int[] r5 = com.google.zxing.pdf417.detector.Detector.START_PATTERN
            r0 = r9
            r1 = r6
            r2 = r7
            r3 = r10
            r4 = r11
            com.google.zxing.ResultPoint[] r0 = findRowsWithPattern(r0, r1, r2, r3, r4, r5)
            int[] r1 = com.google.zxing.pdf417.detector.Detector.INDEXES_START_PATTERN
            copyToResult(r8, r0, r1)
            r0 = 4
            r1 = r8[r0]
            if (r1 == 0) goto L32
            float r10 = r1.getX()
            int r11 = (int) r10
            r10 = r8[r0]
            float r10 = r10.getY()
            int r10 = (int) r10
        L32:
            r3 = r10
            r4 = r11
            int[] r5 = com.google.zxing.pdf417.detector.Detector.STOP_PATTERN
            r0 = r9
            r1 = r6
            r2 = r7
            com.google.zxing.ResultPoint[] r9 = findRowsWithPattern(r0, r1, r2, r3, r4, r5)
            int[] r10 = com.google.zxing.pdf417.detector.Detector.INDEXES_STOP_PATTERN
            copyToResult(r8, r9, r10)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.detector.Detector.findVertices(com.google.zxing.common.BitMatrix, int, int):com.google.zxing.ResultPoint[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void copyToResult(com.google.zxing.ResultPoint[] r3, com.google.zxing.ResultPoint[] r4, int[] r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            int r1 = r5.length
            if (r0 >= r1) goto L12
            r1 = r5[r0]
            r2 = r4[r0]
            r3[r1] = r2
            int r0 = r0 + 1
            goto L6
        L12:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.detector.Detector.copyToResult(com.google.zxing.ResultPoint[], com.google.zxing.ResultPoint[], int[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.ResultPoint[] findRowsWithPattern(com.google.zxing.common.BitMatrix r18, int r19, int r20, int r21, int r22, int[] r23) {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.detector.Detector.findRowsWithPattern(com.google.zxing.common.BitMatrix, int, int, int, int, int[]):com.google.zxing.ResultPoint[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int[] findGuardPattern(com.google.zxing.common.BitMatrix r8, int r9, int r10, int r11, boolean r12, int[] r13, int[] r14) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r14.length
            r1 = 0
            java.util.Arrays.fill(r14, r1, r0, r1)
            int r0 = r13.length
            r2 = r1
        Lc:
            boolean r3 = r8.get(r9, r10)
            if (r3 == 0) goto L1d
            if (r9 <= 0) goto L1d
            int r3 = r2 + 1
            r4 = 3
            if (r2 >= r4) goto L1d
            int r9 = r9 + (-1)
            r2 = r3
            goto Lc
        L1d:
            r2 = r12
            r3 = r1
            r12 = r9
        L20:
            r4 = 1054280253(0x3ed70a3d, float:0.42)
            r5 = 1061997773(0x3f4ccccd, float:0.8)
            r6 = 1
            if (r9 >= r11) goto L63
            boolean r7 = r8.get(r9, r10)
            r7 = r7 ^ r2
            if (r7 == 0) goto L36
            r4 = r14[r3]
            int r4 = r4 + r6
            r14[r3] = r4
            goto L60
        L36:
            int r7 = r0 + (-1)
            if (r3 != r7) goto L5a
            float r5 = patternMatchVariance(r14, r13, r5)
            int r4 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r4 >= 0) goto L47
            int[] r8 = new int[]{r12, r9}
            return r8
        L47:
            r4 = r14[r1]
            r5 = r14[r6]
            int r4 = r4 + r5
            int r12 = r12 + r4
            int r4 = r0 + (-2)
            r5 = 2
            java.lang.System.arraycopy(r14, r5, r14, r1, r4)
            r14[r4] = r1
            r14[r7] = r1
            int r3 = r3 + (-1)
            goto L5c
        L5a:
            int r3 = r3 + 1
        L5c:
            r14[r3] = r6
            r2 = r2 ^ 1
        L60:
            int r9 = r9 + 1
            goto L20
        L63:
            int r0 = r0 - r6
            if (r3 != r0) goto L74
            float r8 = patternMatchVariance(r14, r13, r5)
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r8 >= 0) goto L74
            int r9 = r9 - r6
            int[] r8 = new int[]{r12, r9}
            return r8
        L74:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.detector.Detector.findGuardPattern(com.google.zxing.common.BitMatrix, int, int, int, boolean, int[], int[]):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static float patternMatchVariance(int[] r9, int[] r10, float r11) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r9.length
            r1 = 0
            r2 = r1
            r3 = r2
            r4 = r3
        La:
            if (r2 >= r0) goto L15
            r5 = r9[r2]
            int r3 = r3 + r5
            r5 = r10[r2]
            int r4 = r4 + r5
            int r2 = r2 + 1
            goto La
        L15:
            r2 = 2139095040(0x7f800000, float:Infinity)
            if (r3 >= r4) goto L1a
            return r2
        L1a:
            float r3 = (float) r3
            float r4 = (float) r4
            float r4 = r3 / r4
            float r11 = r11 * r4
            r5 = 0
        L20:
            if (r1 >= r0) goto L3a
            r6 = r9[r1]
            r7 = r10[r1]
            float r7 = (float) r7
            float r7 = r7 * r4
            float r6 = (float) r6
            int r8 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r8 <= 0) goto L2f
            float r6 = r6 - r7
            goto L31
        L2f:
            float r6 = r7 - r6
        L31:
            int r7 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
            if (r7 <= 0) goto L36
            return r2
        L36:
            float r5 = r5 + r6
            int r1 = r1 + 1
            goto L20
        L3a:
            float r5 = r5 / r3
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.detector.Detector.patternMatchVariance(int[], int[], float):float");
    }
}
