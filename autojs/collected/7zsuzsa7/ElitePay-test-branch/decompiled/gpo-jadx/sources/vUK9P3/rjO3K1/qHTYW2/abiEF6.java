package vUK9P3.rjO3K1.qHTYW2;

/* JADX INFO: loaded from: classes2.dex */
public final class abiEF6 extends tuIBP4 {
    private static final int BLOCK_SIZE = 8;
    private static final int BLOCK_SIZE_MASK = 7;
    private static final int BLOCK_SIZE_POWER = 3;
    private static final int MINIMUM_DIMENSION = 40;
    private static final int MIN_DYNAMIC_RANGE = 24;
    private fV5820 matrix;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public abiEF6(vUK9P3.rjO3K1.lOBlb2 r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.abiEF6.<init>(vUK9P3.rjO3K1.lOBlb2):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int[][] calculateBlackPoints(byte[] r19, int r20, int r21, int r22, int r23) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r20
            r1 = r21
            r2 = 8
            int r3 = r23 + (-8)
            int r4 = r22 + (-8)
            r5 = 2
            int[] r6 = new int[r5]
            r7 = 1
            r6[r7] = r0
            r8 = 0
            r6[r8] = r1
            java.lang.Class r9 = java.lang.Integer.TYPE
            java.lang.Object r6 = java.lang.reflect.Array.newInstance(r9, r6)
            int[][] r6 = (int[][]) r6
            r9 = r8
        L21:
            if (r9 < r1) goto L24
            return r6
        L24:
            int r10 = r9 << 3
            if (r10 <= r3) goto L29
            r10 = r3
        L29:
            r11 = r8
        L2a:
            if (r11 < r0) goto L2f
            int r9 = r9 + 1
            goto L21
        L2f:
            int r12 = r11 << 3
            if (r12 <= r4) goto L34
            r12 = r4
        L34:
            int r13 = r10 * r22
            int r13 = r13 + r12
            r14 = r8
            r15 = r14
            r16 = r15
            r8 = 255(0xff, float:3.57E-43)
        L3d:
            r7 = 24
            if (r14 < r2) goto L6c
            int r12 = r15 >> 6
            int r13 = r16 - r8
            if (r13 > r7) goto L63
            int r12 = r8 / 2
            if (r9 <= 0) goto L63
            if (r11 <= 0) goto L63
            int r7 = r9 + (-1)
            r7 = r6[r7]
            r13 = r7[r11]
            r14 = r6[r9]
            int r15 = r11 + (-1)
            r14 = r14[r15]
            int r14 = r14 * r5
            int r13 = r13 + r14
            r7 = r7[r15]
            int r13 = r13 + r7
            int r7 = r13 / 4
            if (r8 >= r7) goto L63
            r12 = r7
        L63:
            r7 = r6[r9]
            r7[r11] = r12
            int r11 = r11 + 1
            r7 = 1
            r8 = 0
            goto L2a
        L6c:
            r5 = r16
            r12 = 0
        L6f:
            if (r12 < r2) goto La3
            int r12 = r5 - r8
            if (r12 <= r7) goto L95
            int r14 = r14 + 1
            int r13 = r13 + r22
            r7 = r13
            r12 = r14
        L7b:
            if (r12 < r2) goto L80
            r13 = r7
            r14 = r12
            goto L95
        L80:
            r13 = 0
        L81:
            if (r13 < r2) goto L88
            int r12 = r12 + 1
            int r7 = r7 + r22
            goto L7b
        L88:
            int r14 = r7 + r13
            r14 = r19[r14]
            r2 = 255(0xff, float:3.57E-43)
            r14 = r14 & r2
            int r15 = r15 + r14
            int r13 = r13 + 1
            r2 = 8
            goto L81
        L95:
            r2 = 255(0xff, float:3.57E-43)
            r17 = 1
            int r14 = r14 + 1
            int r13 = r13 + r22
            r16 = r5
            r2 = 8
            r5 = 2
            goto L3d
        La3:
            r2 = 255(0xff, float:3.57E-43)
            r17 = 1
            int r18 = r13 + r12
            r7 = r19[r18]
            r7 = r7 & r2
            int r15 = r15 + r7
            if (r7 >= r8) goto Lb0
            r8 = r7
        Lb0:
            if (r7 <= r5) goto Lb3
            r5 = r7
        Lb3:
            int r12 = r12 + 1
            r2 = 8
            r7 = 24
            goto L6f
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.abiEF6.calculateBlackPoints(byte[], int, int, int, int):int[][]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void calculateThresholdForBlock(byte[] r17, int r18, int r19, int r20, int r21, int[][] r22, vUK9P3.rjO3K1.qHTYW2.fV5820 r23) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r18
            r1 = r19
            int r2 = r21 + (-8)
            int r9 = r20 + (-8)
            r10 = 0
            r11 = r10
        Lf:
            if (r11 < r1) goto L12
            return
        L12:
            int r3 = r11 << 3
            if (r3 <= r2) goto L18
            r12 = r2
            goto L19
        L18:
            r12 = r3
        L19:
            int r3 = r1 + (-3)
            r13 = 2
            int r14 = cap(r11, r13, r3)
            r15 = r10
        L21:
            if (r15 < r0) goto L26
            int r11 = r11 + 1
            goto Lf
        L26:
            int r3 = r15 << 3
            if (r3 <= r9) goto L2c
            r4 = r9
            goto L2d
        L2c:
            r4 = r3
        L2d:
            int r3 = r0 + (-3)
            int r3 = cap(r15, r13, r3)
            r5 = -2
            r6 = r10
        L35:
            if (r5 <= r13) goto L46
            int r6 = r6 / 25
            r3 = r17
            r5 = r12
            r7 = r20
            r8 = r23
            thresholdBlock(r3, r4, r5, r6, r7, r8)
            int r15 = r15 + 1
            goto L21
        L46:
            int r7 = r14 + r5
            r7 = r22[r7]
            int r8 = r3 + (-2)
            r8 = r7[r8]
            int r16 = r3 + (-1)
            r16 = r7[r16]
            int r8 = r8 + r16
            r16 = r7[r3]
            int r8 = r8 + r16
            int r16 = r3 + 1
            r16 = r7[r16]
            int r8 = r8 + r16
            int r16 = r3 + 2
            r7 = r7[r16]
            int r8 = r8 + r7
            int r6 = r6 + r8
            int r5 = r5 + 1
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.abiEF6.calculateThresholdForBlock(byte[], int, int, int, int, int[][], vUK9P3.rjO3K1.qHTYW2.fV5820):void");
    }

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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.abiEF6.cap(int, int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void thresholdBlock(byte[] r7, int r8, int r9, int r10, int r11, vUK9P3.rjO3K1.qHTYW2.fV5820 r12) {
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
            if (r2 < r3) goto Lf
            return
        Lf:
            r4 = r1
        L10:
            if (r4 < r3) goto L16
            int r2 = r2 + 1
            int r0 = r0 + r11
            goto La
        L16:
            int r5 = r0 + r4
            r5 = r7[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            if (r5 > r10) goto L25
            int r5 = r8 + r4
            int r6 = r9 + r2
            r12.set(r5, r6)
        L25:
            int r4 = r4 + 1
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.abiEF6.thresholdBlock(byte[], int, int, int, int, vUK9P3.rjO3K1.qHTYW2.fV5820):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.rjO3K1.qHTYW2.tuIBP4, vUK9P3.rjO3K1.nCmOu5
    public vUK9P3.rjO3K1.nCmOu5 createBinarizer(vUK9P3.rjO3K1.lOBlb2 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.qHTYW2.abiEF6 r0 = new vUK9P3.rjO3K1.qHTYW2.abiEF6
            r0.<init>(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.abiEF6.createBinarizer(vUK9P3.rjO3K1.lOBlb2):vUK9P3.rjO3K1.nCmOu5");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.rjO3K1.qHTYW2.tuIBP4, vUK9P3.rjO3K1.nCmOu5
    public vUK9P3.rjO3K1.qHTYW2.fV5820 getBlackMatrix() throws vUK9P3.rjO3K1.a1Rqz6 {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.qHTYW2.fV5820 r0 = r8.matrix
            if (r0 == 0) goto La
            return r0
        La:
            vUK9P3.rjO3K1.lOBlb2 r0 = r8.getLuminanceSource()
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
            vUK9P3.rjO3K1.qHTYW2.fV5820 r0 = new vUK9P3.rjO3K1.qHTYW2.fV5820
            r0.<init>(r4, r5)
            r7 = r0
            calculateThresholdForBlock(r1, r2, r3, r4, r5, r6, r7)
            r8.matrix = r0
            goto L48
        L42:
            vUK9P3.rjO3K1.qHTYW2.fV5820 r0 = super.getBlackMatrix()
            r8.matrix = r0
        L48:
            vUK9P3.rjO3K1.qHTYW2.fV5820 r0 = r8.matrix
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.qHTYW2.abiEF6.getBlackMatrix():vUK9P3.rjO3K1.qHTYW2.fV5820");
    }
}
