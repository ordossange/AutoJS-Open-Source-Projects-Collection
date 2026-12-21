package com.google.zxing.common.detector;

import com.google.zxing.common.BitMatrix;

/* JADX INFO: loaded from: classes2.dex */
public final class WhiteRectangleDetector {
    private static final int CORR = 1;
    private static final int INIT_SIZE = 10;
    private final int downInit;
    private final int height;
    private final BitMatrix image;
    private final int leftInit;
    private final int rightInit;
    private final int upInit;
    private final int width;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public WhiteRectangleDetector(com.google.zxing.common.BitMatrix r4) throws com.google.zxing.NotFoundException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.getWidth()
            int r0 = r0 / 2
            int r1 = r4.getHeight()
            int r1 = r1 / 2
            r2 = 10
            r3.<init>(r4, r2, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.detector.WhiteRectangleDetector.<init>(com.google.zxing.common.BitMatrix):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public WhiteRectangleDetector(com.google.zxing.common.BitMatrix r4, int r5, int r6, int r7) throws com.google.zxing.NotFoundException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>()
            r3.image = r4
            int r0 = r4.getHeight()
            r3.height = r0
            int r4 = r4.getWidth()
            r3.width = r4
            int r5 = r5 / 2
            int r1 = r6 - r5
            r3.leftInit = r1
            int r6 = r6 + r5
            r3.rightInit = r6
            int r2 = r7 - r5
            r3.upInit = r2
            int r7 = r7 + r5
            r3.downInit = r7
            if (r2 < 0) goto L2f
            if (r1 < 0) goto L2f
            if (r7 >= r0) goto L2f
            if (r6 >= r4) goto L2f
            return
        L2f:
            com.google.zxing.NotFoundException r4 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.detector.WhiteRectangleDetector.<init>(com.google.zxing.common.BitMatrix, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.zxing.ResultPoint[] detect() throws com.google.zxing.NotFoundException {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.detector.WhiteRectangleDetector.detect():com.google.zxing.ResultPoint[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.zxing.ResultPoint getBlackPointOnSegment(float r6, float r7, float r8, float r9) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = com.google.zxing.common.detector.MathUtils.distance(r6, r7, r8, r9)
            int r0 = com.google.zxing.common.detector.MathUtils.round(r0)
            float r8 = r8 - r6
            float r1 = (float) r0
            float r8 = r8 / r1
            float r9 = r9 - r7
            float r9 = r9 / r1
            r1 = 0
        L13:
            if (r1 >= r0) goto L36
            float r2 = (float) r1
            float r3 = r2 * r8
            float r3 = r3 + r6
            int r3 = com.google.zxing.common.detector.MathUtils.round(r3)
            float r2 = r2 * r9
            float r2 = r2 + r7
            int r2 = com.google.zxing.common.detector.MathUtils.round(r2)
            com.google.zxing.common.BitMatrix r4 = r5.image
            boolean r4 = r4.get(r3, r2)
            if (r4 == 0) goto L33
            com.google.zxing.ResultPoint r6 = new com.google.zxing.ResultPoint
            float r7 = (float) r3
            float r8 = (float) r2
            r6.<init>(r7, r8)
            return r6
        L33:
            int r1 = r1 + 1
            goto L13
        L36:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.detector.WhiteRectangleDetector.getBlackPointOnSegment(float, float, float, float):com.google.zxing.ResultPoint");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.zxing.ResultPoint[] centerEdges(com.google.zxing.ResultPoint r12, com.google.zxing.ResultPoint r13, com.google.zxing.ResultPoint r14, com.google.zxing.ResultPoint r15) {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r12.getX()
            float r12 = r12.getY()
            float r1 = r13.getX()
            float r13 = r13.getY()
            float r2 = r14.getX()
            float r14 = r14.getY()
            float r3 = r15.getX()
            float r15 = r15.getY()
            int r4 = r11.width
            float r4 = (float) r4
            r5 = 1073741824(0x40000000, float:2.0)
            float r4 = r4 / r5
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            r5 = 3
            r6 = 2
            r7 = 1
            r8 = 0
            r9 = 4
            r10 = 1065353216(0x3f800000, float:1.0)
            if (r4 >= 0) goto L5d
            com.google.zxing.ResultPoint[] r4 = new com.google.zxing.ResultPoint[r9]
            com.google.zxing.ResultPoint r9 = new com.google.zxing.ResultPoint
            float r3 = r3 - r10
            float r15 = r15 + r10
            r9.<init>(r3, r15)
            r4[r8] = r9
            com.google.zxing.ResultPoint r15 = new com.google.zxing.ResultPoint
            float r1 = r1 + r10
            float r13 = r13 + r10
            r15.<init>(r1, r13)
            r4[r7] = r15
            com.google.zxing.ResultPoint r13 = new com.google.zxing.ResultPoint
            float r2 = r2 - r10
            float r14 = r14 - r10
            r13.<init>(r2, r14)
            r4[r6] = r13
            com.google.zxing.ResultPoint r13 = new com.google.zxing.ResultPoint
            float r0 = r0 + r10
            float r12 = r12 - r10
            r13.<init>(r0, r12)
            r4[r5] = r13
            return r4
        L5d:
            com.google.zxing.ResultPoint[] r4 = new com.google.zxing.ResultPoint[r9]
            com.google.zxing.ResultPoint r9 = new com.google.zxing.ResultPoint
            float r3 = r3 + r10
            float r15 = r15 + r10
            r9.<init>(r3, r15)
            r4[r8] = r9
            com.google.zxing.ResultPoint r15 = new com.google.zxing.ResultPoint
            float r1 = r1 + r10
            float r13 = r13 - r10
            r15.<init>(r1, r13)
            r4[r7] = r15
            com.google.zxing.ResultPoint r13 = new com.google.zxing.ResultPoint
            float r2 = r2 - r10
            float r14 = r14 + r10
            r13.<init>(r2, r14)
            r4[r6] = r13
            com.google.zxing.ResultPoint r13 = new com.google.zxing.ResultPoint
            float r0 = r0 - r10
            float r12 = r12 - r10
            r13.<init>(r0, r12)
            r4[r5] = r13
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.detector.WhiteRectangleDetector.centerEdges(com.google.zxing.ResultPoint, com.google.zxing.ResultPoint, com.google.zxing.ResultPoint, com.google.zxing.ResultPoint):com.google.zxing.ResultPoint[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean containsBlackPoint(int r2, int r3, int r4, boolean r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r5 == 0) goto L16
        L8:
            if (r2 > r3) goto L24
            com.google.zxing.common.BitMatrix r5 = r1.image
            boolean r5 = r5.get(r2, r4)
            if (r5 == 0) goto L13
            return r0
        L13:
            int r2 = r2 + 1
            goto L8
        L16:
            if (r2 > r3) goto L24
            com.google.zxing.common.BitMatrix r5 = r1.image
            boolean r5 = r5.get(r4, r2)
            if (r5 == 0) goto L21
            return r0
        L21:
            int r2 = r2 + 1
            goto L16
        L24:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.detector.WhiteRectangleDetector.containsBlackPoint(int, int, int, boolean):boolean");
    }
}
