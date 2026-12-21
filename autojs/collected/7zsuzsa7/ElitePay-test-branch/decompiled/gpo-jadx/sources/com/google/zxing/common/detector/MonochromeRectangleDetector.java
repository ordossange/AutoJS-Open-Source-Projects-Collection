package com.google.zxing.common.detector;

import com.google.zxing.common.BitMatrix;

/* JADX INFO: loaded from: classes2.dex */
public final class MonochromeRectangleDetector {
    private static final int MAX_MODULES = 32;
    private final BitMatrix image;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public MonochromeRectangleDetector(com.google.zxing.common.BitMatrix r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.image = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.detector.MonochromeRectangleDetector.<init>(com.google.zxing.common.BitMatrix):void");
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
            r24 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r10 = r24
            com.google.zxing.common.BitMatrix r0 = r10.image
            int r11 = r0.getHeight()
            com.google.zxing.common.BitMatrix r0 = r10.image
            int r12 = r0.getWidth()
            int r13 = r11 / 2
            int r14 = r12 / 2
            int r0 = r11 / 256
            r15 = 1
            int r9 = java.lang.Math.max(r15, r0)
            int r0 = r12 / 256
            int r8 = java.lang.Math.max(r15, r0)
            int r7 = -r9
            int r16 = r14 / 2
            r2 = 0
            r17 = 0
            r18 = 0
            r0 = r24
            r1 = r14
            r3 = r17
            r4 = r12
            r5 = r13
            r6 = r7
            r19 = r7
            r7 = r18
            r20 = r8
            r8 = r11
            r18 = r9
            r9 = r16
            com.google.zxing.ResultPoint r0 = r0.findCornerFromCenter(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            float r0 = r0.getY()
            int r0 = (int) r0
            int r21 = r0 + (-1)
            r9 = r20
            int r2 = -r9
            int r20 = r13 / 2
            r6 = 0
            r0 = r24
            r7 = r21
            r17 = r9
            r9 = r20
            com.google.zxing.ResultPoint r22 = r0.findCornerFromCenter(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            float r0 = r22.getX()
            int r0 = (int) r0
            int r23 = r0 + (-1)
            r0 = r24
            r2 = r17
            r3 = r23
            com.google.zxing.ResultPoint r12 = r0.findCornerFromCenter(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            float r0 = r12.getX()
            int r0 = (int) r0
            int r17 = r0 + 1
            r2 = 0
            r0 = r24
            r4 = r17
            r6 = r18
            r9 = r16
            com.google.zxing.ResultPoint r11 = r0.findCornerFromCenter(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            float r0 = r11.getY()
            int r0 = (int) r0
            int r8 = r0 + 1
            int r9 = r14 / 4
            r0 = r24
            r6 = r19
            com.google.zxing.ResultPoint r0 = r0.findCornerFromCenter(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r1 = 4
            com.google.zxing.ResultPoint[] r1 = new com.google.zxing.ResultPoint[r1]
            r1[r2] = r0
            r1[r15] = r22
            r0 = 2
            r1[r0] = r12
            r0 = 3
            r1[r0] = r11
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.detector.MonochromeRectangleDetector.detect():com.google.zxing.ResultPoint[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.zxing.ResultPoint findCornerFromCenter(int r16, int r17, int r18, int r19, int r20, int r21, int r22, int r23, int r24) throws com.google.zxing.NotFoundException {
        /*
            r15 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r16
            r1 = r20
            r2 = 0
            r9 = r23
            r11 = r0
            r10 = r1
        Le:
            if (r10 >= r9) goto La7
            r12 = r22
            if (r10 < r12) goto La7
            r13 = r19
            if (r11 >= r13) goto La7
            r14 = r18
            if (r11 < r14) goto La7
            if (r17 != 0) goto L2c
            r8 = 1
            r3 = r15
            r4 = r10
            r5 = r24
            r6 = r18
            r7 = r19
            int[] r3 = r3.blackWhiteRange(r4, r5, r6, r7, r8)
            goto L39
        L2c:
            r8 = 0
            r3 = r15
            r4 = r11
            r5 = r24
            r6 = r22
            r7 = r23
            int[] r3 = r3.blackWhiteRange(r4, r5, r6, r7, r8)
        L39:
            if (r3 != 0) goto La0
            if (r2 == 0) goto L9b
            r3 = 1
            r4 = 0
            if (r17 != 0) goto L6e
            int r10 = r10 - r21
            r1 = r2[r4]
            if (r1 >= r0) goto L64
            r1 = r2[r3]
            if (r1 <= r0) goto L5a
            com.google.zxing.ResultPoint r0 = new com.google.zxing.ResultPoint
            if (r21 <= 0) goto L52
            r1 = r2[r4]
            goto L54
        L52:
            r1 = r2[r3]
        L54:
            float r1 = (float) r1
            float r2 = (float) r10
            r0.<init>(r1, r2)
            return r0
        L5a:
            com.google.zxing.ResultPoint r0 = new com.google.zxing.ResultPoint
            r1 = r2[r4]
            float r1 = (float) r1
            float r2 = (float) r10
            r0.<init>(r1, r2)
            return r0
        L64:
            com.google.zxing.ResultPoint r0 = new com.google.zxing.ResultPoint
            r1 = r2[r3]
            float r1 = (float) r1
            float r2 = (float) r10
            r0.<init>(r1, r2)
            return r0
        L6e:
            int r11 = r11 - r17
            r0 = r2[r4]
            if (r0 >= r1) goto L91
            r0 = r2[r3]
            if (r0 <= r1) goto L87
            com.google.zxing.ResultPoint r0 = new com.google.zxing.ResultPoint
            float r1 = (float) r11
            if (r17 >= 0) goto L80
            r2 = r2[r4]
            goto L82
        L80:
            r2 = r2[r3]
        L82:
            float r2 = (float) r2
            r0.<init>(r1, r2)
            return r0
        L87:
            com.google.zxing.ResultPoint r0 = new com.google.zxing.ResultPoint
            float r1 = (float) r11
            r2 = r2[r4]
            float r2 = (float) r2
            r0.<init>(r1, r2)
            return r0
        L91:
            com.google.zxing.ResultPoint r0 = new com.google.zxing.ResultPoint
            float r1 = (float) r11
            r2 = r2[r3]
            float r2 = (float) r2
            r0.<init>(r1, r2)
            return r0
        L9b:
            com.google.zxing.NotFoundException r0 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r0
        La0:
            int r10 = r10 + r21
            int r11 = r11 + r17
            r2 = r3
            goto Le
        La7:
            com.google.zxing.NotFoundException r0 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.detector.MonochromeRectangleDetector.findCornerFromCenter(int, int, int, int, int, int, int, int, int):com.google.zxing.ResultPoint");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int[] blackWhiteRange(int r6, int r7, int r8, int r9, boolean r10) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r8 + r9
            r1 = 2
            int r0 = r0 / r1
            r2 = r0
        La:
            if (r2 < r8) goto L3f
            com.google.zxing.common.BitMatrix r3 = r5.image
            if (r10 == 0) goto L17
            boolean r3 = r3.get(r2, r6)
            if (r3 == 0) goto L20
            goto L1d
        L17:
            boolean r3 = r3.get(r6, r2)
            if (r3 == 0) goto L20
        L1d:
            int r2 = r2 + (-1)
            goto La
        L20:
            r3 = r2
        L21:
            int r3 = r3 + (-1)
            if (r3 < r8) goto L36
            com.google.zxing.common.BitMatrix r4 = r5.image
            if (r10 == 0) goto L30
            boolean r4 = r4.get(r3, r6)
            if (r4 == 0) goto L21
            goto L36
        L30:
            boolean r4 = r4.get(r6, r3)
            if (r4 == 0) goto L21
        L36:
            int r4 = r2 - r3
            if (r3 < r8) goto L3f
            if (r4 <= r7) goto L3d
            goto L3f
        L3d:
            r2 = r3
            goto La
        L3f:
            r8 = 1
            int r2 = r2 + r8
        L41:
            if (r0 >= r9) goto L75
            com.google.zxing.common.BitMatrix r3 = r5.image
            if (r10 == 0) goto L4e
            boolean r3 = r3.get(r0, r6)
            if (r3 == 0) goto L57
            goto L54
        L4e:
            boolean r3 = r3.get(r6, r0)
            if (r3 == 0) goto L57
        L54:
            int r0 = r0 + 1
            goto L41
        L57:
            r3 = r0
        L58:
            int r3 = r3 + r8
            if (r3 >= r9) goto L6c
            com.google.zxing.common.BitMatrix r4 = r5.image
            if (r10 == 0) goto L66
            boolean r4 = r4.get(r3, r6)
            if (r4 == 0) goto L58
            goto L6c
        L66:
            boolean r4 = r4.get(r6, r3)
            if (r4 == 0) goto L58
        L6c:
            int r4 = r3 - r0
            if (r3 >= r9) goto L75
            if (r4 <= r7) goto L73
            goto L75
        L73:
            r0 = r3
            goto L41
        L75:
            int r0 = r0 + (-1)
            if (r0 <= r2) goto L81
            int[] r6 = new int[r1]
            r7 = 0
            r6[r7] = r2
            r6[r8] = r0
            goto L82
        L81:
            r6 = 0
        L82:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.detector.MonochromeRectangleDetector.blackWhiteRange(int, int, int, int, boolean):int[]");
    }
}
