package com.google.zxing.common;

/* JADX INFO: loaded from: classes2.dex */
public final class HybridBinarizer extends GlobalHistogramBinarizer {
    private static final int BLOCK_SIZE = 8;
    private static final int BLOCK_SIZE_MASK = 7;
    private static final int BLOCK_SIZE_POWER = 3;
    private static final int MINIMUM_DIMENSION = 40;
    private static final int MIN_DYNAMIC_RANGE = 24;
    private BitMatrix matrix;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int cap(int r1, int r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r1 >= r2) goto L9
            r1 = r2
            goto Lc
        L9:
            if (r1 <= r3) goto Lc
            r1 = r3
        Lc:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.HybridBinarizer.cap(int, int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public HybridBinarizer(com.google.zxing.LuminanceSource r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.HybridBinarizer.<init>(com.google.zxing.LuminanceSource):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.common.GlobalHistogramBinarizer, com.google.zxing.Binarizer
    public com.google.zxing.common.BitMatrix getBlackMatrix() throws com.google.zxing.NotFoundException {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.common.BitMatrix r0 = r8.matrix
            if (r0 == 0) goto La
            return r0
        La:
            com.google.zxing.LuminanceSource r0 = r8.getLuminanceSource()
            int r4 = r0.getWidth()
            int r5 = r0.getHeight()
            r1 = 40
            if (r4 < r1) goto L42
            if (r5 < r1) goto L42
            byte[] r1 = r0.getMatrix()
            int r0 = r4 >> 3
            r2 = r4 & 7
            if (r2 == 0) goto L28
            int r0 = r0 + 1
        L28:
            r2 = r0
            int r0 = r5 >> 3
            r3 = r5 & 7
            if (r3 == 0) goto L31
            int r0 = r0 + 1
        L31:
            r3 = r0
            int[][] r6 = calculateBlackPoints(r1, r2, r3, r4, r5)
            com.google.zxing.common.BitMatrix r0 = new com.google.zxing.common.BitMatrix
            r0.<init>(r4, r5)
            r7 = r0
            calculateThresholdForBlock(r1, r2, r3, r4, r5, r6, r7)
            r8.matrix = r0
            goto L48
        L42:
            com.google.zxing.common.BitMatrix r0 = super.getBlackMatrix()
            r8.matrix = r0
        L48:
            com.google.zxing.common.BitMatrix r0 = r8.matrix
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.HybridBinarizer.getBlackMatrix():com.google.zxing.common.BitMatrix");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.common.GlobalHistogramBinarizer, com.google.zxing.Binarizer
    public com.google.zxing.Binarizer createBinarizer(com.google.zxing.LuminanceSource r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.common.HybridBinarizer r0 = new com.google.zxing.common.HybridBinarizer
            r0.<init>(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.HybridBinarizer.createBinarizer(com.google.zxing.LuminanceSource):com.google.zxing.Binarizer");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void calculateThresholdForBlock(byte[] r15, int r16, int r17, int r18, int r19, int[][] r20, com.google.zxing.common.BitMatrix r21) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r16
            r1 = r17
            r2 = 0
            r3 = r2
        Lb:
            if (r3 >= r1) goto L5f
            int r4 = r3 << 3
            int r5 = r19 + (-8)
            if (r4 <= r5) goto L14
            r4 = r5
        L14:
            r5 = r2
        L15:
            if (r5 >= r0) goto L5c
            int r6 = r5 << 3
            int r7 = r18 + (-8)
            if (r6 <= r7) goto L1e
            goto L1f
        L1e:
            r7 = r6
        L1f:
            int r6 = r0 + (-3)
            r8 = 2
            int r6 = cap(r5, r8, r6)
            int r9 = r1 + (-3)
            int r9 = cap(r3, r8, r9)
            r10 = -2
            r11 = r2
        L2e:
            if (r10 > r8) goto L4e
            int r12 = r9 + r10
            r12 = r20[r12]
            int r13 = r6 + (-2)
            r13 = r12[r13]
            int r14 = r6 + (-1)
            r14 = r12[r14]
            int r13 = r13 + r14
            r14 = r12[r6]
            int r13 = r13 + r14
            int r14 = r6 + 1
            r14 = r12[r14]
            int r13 = r13 + r14
            int r14 = r6 + 2
            r12 = r12[r14]
            int r13 = r13 + r12
            int r11 = r11 + r13
            int r10 = r10 + 1
            goto L2e
        L4e:
            int r9 = r11 / 25
            r6 = r15
            r8 = r4
            r10 = r18
            r11 = r21
            thresholdBlock(r6, r7, r8, r9, r10, r11)
            int r5 = r5 + 1
            goto L15
        L5c:
            int r3 = r3 + 1
            goto Lb
        L5f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.HybridBinarizer.calculateThresholdForBlock(byte[], int, int, int, int, int[][], com.google.zxing.common.BitMatrix):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void thresholdBlock(byte[] r7, int r8, int r9, int r10, int r11, com.google.zxing.common.BitMatrix r12) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r9 * r11
            int r0 = r0 + r8
            r1 = 0
            r2 = r1
        La:
            r3 = 8
            if (r2 >= r3) goto L27
            r4 = r1
        Lf:
            if (r4 >= r3) goto L23
            int r5 = r0 + r4
            r5 = r7[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            if (r5 > r10) goto L20
            int r5 = r8 + r4
            int r6 = r9 + r2
            r12.set(r5, r6)
        L20:
            int r4 = r4 + 1
            goto Lf
        L23:
            int r2 = r2 + 1
            int r0 = r0 + r11
            goto La
        L27:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.HybridBinarizer.thresholdBlock(byte[], int, int, int, int, com.google.zxing.common.BitMatrix):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int[][] calculateBlackPoints(byte[] r17, int r18, int r19, int r20, int r21) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r18
            r1 = r19
            r2 = 2
            int[] r3 = new int[r2]
            r4 = 1
            r3[r4] = r0
            r5 = 0
            r3[r5] = r1
            java.lang.Class r6 = java.lang.Integer.TYPE
            java.lang.Object r3 = java.lang.reflect.Array.newInstance(r6, r3)
            int[][] r3 = (int[][]) r3
            r6 = r5
        L1b:
            if (r6 >= r1) goto La4
            int r7 = r6 << 3
            r8 = 8
            int r9 = r21 + (-8)
            if (r7 <= r9) goto L26
            r7 = r9
        L26:
            r9 = r5
        L27:
            if (r9 >= r0) goto L9c
            int r10 = r9 << 3
            int r11 = r20 + (-8)
            if (r10 <= r11) goto L30
            r10 = r11
        L30:
            int r11 = r7 * r20
            int r11 = r11 + r10
            r10 = 255(0xff, float:3.57E-43)
            r12 = r5
            r13 = r12
            r14 = r13
            r15 = r10
        L39:
            r5 = 24
            if (r12 >= r8) goto L6d
            r2 = 0
        L3e:
            if (r2 >= r8) goto L50
            int r16 = r11 + r2
            r4 = r17[r16]
            r4 = r4 & r10
            int r13 = r13 + r4
            if (r4 >= r15) goto L49
            r15 = r4
        L49:
            if (r4 <= r14) goto L4c
            r14 = r4
        L4c:
            int r2 = r2 + 1
            r4 = 1
            goto L3e
        L50:
            int r2 = r14 - r15
            if (r2 <= r5) goto L66
        L54:
            int r12 = r12 + 1
            int r11 = r11 + r20
            if (r12 >= r8) goto L66
            r2 = 0
        L5b:
            if (r2 >= r8) goto L54
            int r4 = r11 + r2
            r4 = r17[r4]
            r4 = r4 & r10
            int r13 = r13 + r4
            int r2 = r2 + 1
            goto L5b
        L66:
            r2 = 1
            int r12 = r12 + r2
            int r11 = r11 + r20
            r4 = r2
            r2 = 2
            goto L39
        L6d:
            r2 = r4
            int r4 = r13 >> 6
            int r14 = r14 - r15
            if (r14 > r5) goto L91
            int r4 = r15 / 2
            if (r6 <= 0) goto L91
            if (r9 <= 0) goto L91
            int r5 = r6 + (-1)
            r5 = r3[r5]
            r10 = r5[r9]
            r11 = r3[r6]
            int r12 = r9 + (-1)
            r11 = r11[r12]
            r13 = 2
            int r11 = r11 * r13
            int r10 = r10 + r11
            r5 = r5[r12]
            int r10 = r10 + r5
            int r5 = r10 / 4
            if (r15 >= r5) goto L92
            r4 = r5
            goto L92
        L91:
            r13 = 2
        L92:
            r5 = r3[r6]
            r5[r9] = r4
            int r9 = r9 + 1
            r4 = r2
            r2 = r13
            r5 = 0
            goto L27
        L9c:
            r13 = r2
            r2 = r4
            int r6 = r6 + 1
            r2 = r13
            r5 = 0
            goto L1b
        La4:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.HybridBinarizer.calculateBlackPoints(byte[], int, int, int, int):int[][]");
    }
}
