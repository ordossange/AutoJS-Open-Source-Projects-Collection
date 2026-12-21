package com.google.zxing.datamatrix.detector;

import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.detector.WhiteRectangleDetector;
import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public final class Detector {
    private final BitMatrix image;
    private final WhiteRectangleDetector rectangleDetector;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Detector(com.google.zxing.common.BitMatrix r2) throws com.google.zxing.NotFoundException {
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
            com.google.zxing.common.detector.WhiteRectangleDetector r0 = new com.google.zxing.common.detector.WhiteRectangleDetector
            r0.<init>(r2)
            r1.rectangleDetector = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.detector.Detector.<init>(com.google.zxing.common.BitMatrix):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.zxing.common.DetectorResult detect() throws com.google.zxing.NotFoundException {
        /*
            Method dump skipped, instruction units count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.detector.Detector.detect():com.google.zxing.common.DetectorResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.zxing.ResultPoint correctTopRightRectangular(com.google.zxing.ResultPoint r6, com.google.zxing.ResultPoint r7, com.google.zxing.ResultPoint r8, com.google.zxing.ResultPoint r9, int r10, int r11) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = distance(r6, r7)
            float r0 = (float) r0
            float r1 = (float) r10
            float r0 = r0 / r1
            int r1 = distance(r8, r9)
            float r2 = r9.getX()
            float r3 = r8.getX()
            float r2 = r2 - r3
            float r1 = (float) r1
            float r2 = r2 / r1
            float r3 = r9.getY()
            float r4 = r8.getY()
            float r3 = r3 - r4
            float r3 = r3 / r1
            com.google.zxing.ResultPoint r1 = new com.google.zxing.ResultPoint
            float r4 = r9.getX()
            float r2 = r2 * r0
            float r4 = r4 + r2
            float r2 = r9.getY()
            float r0 = r0 * r3
            float r2 = r2 + r0
            r1.<init>(r4, r2)
            int r6 = distance(r6, r8)
            float r6 = (float) r6
            float r0 = (float) r11
            float r6 = r6 / r0
            int r0 = distance(r7, r9)
            float r2 = r9.getX()
            float r3 = r7.getX()
            float r2 = r2 - r3
            float r0 = (float) r0
            float r2 = r2 / r0
            float r3 = r9.getY()
            float r4 = r7.getY()
            float r3 = r3 - r4
            float r3 = r3 / r0
            com.google.zxing.ResultPoint r0 = new com.google.zxing.ResultPoint
            float r4 = r9.getX()
            float r2 = r2 * r6
            float r4 = r4 + r2
            float r9 = r9.getY()
            float r6 = r6 * r3
            float r9 = r9 + r6
            r0.<init>(r4, r9)
            boolean r6 = r5.isValid(r1)
            if (r6 != 0) goto L76
            boolean r6 = r5.isValid(r0)
            if (r6 == 0) goto L74
            return r0
        L74:
            r6 = 0
            return r6
        L76:
            boolean r6 = r5.isValid(r0)
            if (r6 != 0) goto L7d
            return r1
        L7d:
            com.google.zxing.datamatrix.detector.Detector$ResultPointsAndTransitions r6 = r5.transitionsBetween(r8, r1)
            int r6 = r6.getTransitions()
            int r6 = r10 - r6
            int r6 = java.lang.Math.abs(r6)
            com.google.zxing.datamatrix.detector.Detector$ResultPointsAndTransitions r9 = r5.transitionsBetween(r7, r1)
            int r9 = r9.getTransitions()
            int r9 = r11 - r9
            int r9 = java.lang.Math.abs(r9)
            int r6 = r6 + r9
            com.google.zxing.datamatrix.detector.Detector$ResultPointsAndTransitions r8 = r5.transitionsBetween(r8, r0)
            int r8 = r8.getTransitions()
            int r10 = r10 - r8
            int r8 = java.lang.Math.abs(r10)
            com.google.zxing.datamatrix.detector.Detector$ResultPointsAndTransitions r7 = r5.transitionsBetween(r7, r0)
            int r7 = r7.getTransitions()
            int r11 = r11 - r7
            int r7 = java.lang.Math.abs(r11)
            int r8 = r8 + r7
            if (r6 > r8) goto Lb8
            return r1
        Lb8:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.detector.Detector.correctTopRightRectangular(com.google.zxing.ResultPoint, com.google.zxing.ResultPoint, com.google.zxing.ResultPoint, com.google.zxing.ResultPoint, int, int):com.google.zxing.ResultPoint");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.zxing.ResultPoint correctTopRight(com.google.zxing.ResultPoint r6, com.google.zxing.ResultPoint r7, com.google.zxing.ResultPoint r8, com.google.zxing.ResultPoint r9, int r10) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = distance(r6, r7)
            float r0 = (float) r0
            float r10 = (float) r10
            float r0 = r0 / r10
            int r1 = distance(r8, r9)
            float r2 = r9.getX()
            float r3 = r8.getX()
            float r2 = r2 - r3
            float r1 = (float) r1
            float r2 = r2 / r1
            float r3 = r9.getY()
            float r4 = r8.getY()
            float r3 = r3 - r4
            float r3 = r3 / r1
            com.google.zxing.ResultPoint r1 = new com.google.zxing.ResultPoint
            float r4 = r9.getX()
            float r2 = r2 * r0
            float r4 = r4 + r2
            float r2 = r9.getY()
            float r0 = r0 * r3
            float r2 = r2 + r0
            r1.<init>(r4, r2)
            int r6 = distance(r6, r8)
            float r6 = (float) r6
            float r6 = r6 / r10
            int r10 = distance(r7, r9)
            float r0 = r9.getX()
            float r2 = r7.getX()
            float r0 = r0 - r2
            float r10 = (float) r10
            float r0 = r0 / r10
            float r2 = r9.getY()
            float r3 = r7.getY()
            float r2 = r2 - r3
            float r2 = r2 / r10
            com.google.zxing.ResultPoint r10 = new com.google.zxing.ResultPoint
            float r3 = r9.getX()
            float r0 = r0 * r6
            float r3 = r3 + r0
            float r9 = r9.getY()
            float r6 = r6 * r2
            float r9 = r9 + r6
            r10.<init>(r3, r9)
            boolean r6 = r5.isValid(r1)
            if (r6 != 0) goto L75
            boolean r6 = r5.isValid(r10)
            if (r6 == 0) goto L73
            return r10
        L73:
            r6 = 0
            return r6
        L75:
            boolean r6 = r5.isValid(r10)
            if (r6 != 0) goto L7c
            return r1
        L7c:
            com.google.zxing.datamatrix.detector.Detector$ResultPointsAndTransitions r6 = r5.transitionsBetween(r8, r1)
            int r6 = r6.getTransitions()
            com.google.zxing.datamatrix.detector.Detector$ResultPointsAndTransitions r9 = r5.transitionsBetween(r7, r1)
            int r9 = r9.getTransitions()
            int r6 = r6 - r9
            int r6 = java.lang.Math.abs(r6)
            com.google.zxing.datamatrix.detector.Detector$ResultPointsAndTransitions r8 = r5.transitionsBetween(r8, r10)
            int r8 = r8.getTransitions()
            com.google.zxing.datamatrix.detector.Detector$ResultPointsAndTransitions r7 = r5.transitionsBetween(r7, r10)
            int r7 = r7.getTransitions()
            int r8 = r8 - r7
            int r7 = java.lang.Math.abs(r8)
            if (r6 > r7) goto La9
            goto Laa
        La9:
            r1 = r10
        Laa:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.detector.Detector.correctTopRight(com.google.zxing.ResultPoint, com.google.zxing.ResultPoint, com.google.zxing.ResultPoint, com.google.zxing.ResultPoint, int):com.google.zxing.ResultPoint");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean isValid(com.google.zxing.ResultPoint r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r4.getX()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L36
            float r0 = r4.getX()
            com.google.zxing.common.BitMatrix r2 = r3.image
            int r2 = r2.getWidth()
            float r2 = (float) r2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L36
            float r0 = r4.getY()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L36
            float r4 = r4.getY()
            com.google.zxing.common.BitMatrix r0 = r3.image
            int r0 = r0.getHeight()
            float r0 = (float) r0
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 >= 0) goto L36
            r4 = 1
            goto L37
        L36:
            r4 = 0
        L37:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.detector.Detector.isValid(com.google.zxing.ResultPoint):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int distance(com.google.zxing.ResultPoint r1, com.google.zxing.ResultPoint r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r1 = com.google.zxing.ResultPoint.distance(r1, r2)
            int r1 = com.google.zxing.common.detector.MathUtils.round(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.detector.Detector.distance(com.google.zxing.ResultPoint, com.google.zxing.ResultPoint):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void increment(java.util.Map<com.google.zxing.ResultPoint, java.lang.Integer> r2, com.google.zxing.ResultPoint r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r2.get(r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            r1 = 1
            if (r0 != 0) goto Lf
            goto L14
        Lf:
            int r0 = r0.intValue()
            int r1 = r1 + r0
        L14:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r2.put(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.detector.Detector.increment(java.util.Map, com.google.zxing.ResultPoint):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.common.BitMatrix sampleGrid(com.google.zxing.common.BitMatrix r20, com.google.zxing.ResultPoint r21, com.google.zxing.ResultPoint r22, com.google.zxing.ResultPoint r23, com.google.zxing.ResultPoint r24, int r25, int r26) throws com.google.zxing.NotFoundException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1 = r20
            r2 = r25
            r3 = r26
            com.google.zxing.common.GridSampler r0 = com.google.zxing.common.GridSampler.getInstance()
            r4 = r25
            float r4 = (float) r4
            r5 = 1056964608(0x3f000000, float:0.5)
            float r6 = r4 - r5
            r8 = r6
            r4 = r26
            float r4 = (float) r4
            float r11 = r4 - r5
            r9 = r11
            float r12 = r21.getX()
            float r13 = r21.getY()
            float r14 = r24.getX()
            float r15 = r24.getY()
            float r16 = r23.getX()
            float r17 = r23.getY()
            float r18 = r22.getX()
            float r19 = r22.getY()
            r4 = 1056964608(0x3f000000, float:0.5)
            r7 = 1056964608(0x3f000000, float:0.5)
            r10 = 1056964608(0x3f000000, float:0.5)
            com.google.zxing.common.BitMatrix r0 = r0.sampleGrid(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.detector.Detector.sampleGrid(com.google.zxing.common.BitMatrix, com.google.zxing.ResultPoint, com.google.zxing.ResultPoint, com.google.zxing.ResultPoint, com.google.zxing.ResultPoint, int, int):com.google.zxing.common.BitMatrix");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.zxing.datamatrix.detector.Detector.ResultPointsAndTransitions transitionsBetween(com.google.zxing.ResultPoint r19, com.google.zxing.ResultPoint r20) {
        /*
            r18 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r18
            float r1 = r19.getX()
            int r1 = (int) r1
            float r2 = r19.getY()
            int r2 = (int) r2
            float r3 = r20.getX()
            int r3 = (int) r3
            float r4 = r20.getY()
            int r4 = (int) r4
            int r5 = r4 - r2
            int r5 = java.lang.Math.abs(r5)
            int r6 = r3 - r1
            int r6 = java.lang.Math.abs(r6)
            r7 = 0
            r8 = 1
            if (r5 <= r6) goto L2d
            r5 = r8
            goto L2e
        L2d:
            r5 = r7
        L2e:
            if (r5 == 0) goto L3a
            r16 = r2
            r2 = r1
            r1 = r16
            r17 = r4
            r4 = r3
            r3 = r17
        L3a:
            int r6 = r3 - r1
            int r6 = java.lang.Math.abs(r6)
            int r9 = r4 - r2
            int r9 = java.lang.Math.abs(r9)
            int r10 = -r6
            int r10 = r10 / 2
            r11 = -1
            if (r2 >= r4) goto L4e
            r12 = r8
            goto L4f
        L4e:
            r12 = r11
        L4f:
            if (r1 >= r3) goto L52
            goto L53
        L52:
            r8 = r11
        L53:
            com.google.zxing.common.BitMatrix r11 = r0.image
            if (r5 == 0) goto L59
            r13 = r2
            goto L5a
        L59:
            r13 = r1
        L5a:
            if (r5 == 0) goto L5e
            r14 = r1
            goto L5f
        L5e:
            r14 = r2
        L5f:
            boolean r11 = r11.get(r13, r14)
        L63:
            if (r1 == r3) goto L84
            com.google.zxing.common.BitMatrix r13 = r0.image
            if (r5 == 0) goto L6b
            r14 = r2
            goto L6c
        L6b:
            r14 = r1
        L6c:
            if (r5 == 0) goto L70
            r15 = r1
            goto L71
        L70:
            r15 = r2
        L71:
            boolean r13 = r13.get(r14, r15)
            if (r13 == r11) goto L7a
            int r7 = r7 + 1
            r11 = r13
        L7a:
            int r10 = r10 + r9
            if (r10 <= 0) goto L82
            if (r2 != r4) goto L80
            goto L84
        L80:
            int r2 = r2 + r12
            int r10 = r10 - r6
        L82:
            int r1 = r1 + r8
            goto L63
        L84:
            com.google.zxing.datamatrix.detector.Detector$ResultPointsAndTransitions r1 = new com.google.zxing.datamatrix.detector.Detector$ResultPointsAndTransitions
            r2 = 0
            r3 = r19
            r4 = r20
            r1.<init>(r3, r4, r7, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.detector.Detector.transitionsBetween(com.google.zxing.ResultPoint, com.google.zxing.ResultPoint):com.google.zxing.datamatrix.detector.Detector$ResultPointsAndTransitions");
    }

    private static final class ResultPointsAndTransitions {
        private final ResultPoint from;
        private final ResultPoint to;
        private final int transitions;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ ResultPointsAndTransitions(com.google.zxing.ResultPoint r2, com.google.zxing.ResultPoint r3, int r4, com.google.zxing.datamatrix.detector.Detector.AnonymousClass1 r5) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.detector.Detector.ResultPointsAndTransitions.<init>(com.google.zxing.ResultPoint, com.google.zxing.ResultPoint, int, com.google.zxing.datamatrix.detector.Detector$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private ResultPointsAndTransitions(com.google.zxing.ResultPoint r2, com.google.zxing.ResultPoint r3, int r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.from = r2
                r1.to = r3
                r1.transitions = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.detector.Detector.ResultPointsAndTransitions.<init>(com.google.zxing.ResultPoint, com.google.zxing.ResultPoint, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        com.google.zxing.ResultPoint getFrom() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.zxing.ResultPoint r0 = r1.from
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.detector.Detector.ResultPointsAndTransitions.getFrom():com.google.zxing.ResultPoint");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        com.google.zxing.ResultPoint getTo() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.zxing.ResultPoint r0 = r1.to
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.detector.Detector.ResultPointsAndTransitions.getTo():com.google.zxing.ResultPoint");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int getTransitions() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.transitions
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.detector.Detector.ResultPointsAndTransitions.getTransitions():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public java.lang.String toString() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                com.google.zxing.ResultPoint r1 = r2.from
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = "/"
                java.lang.StringBuilder r0 = r0.append(r1)
                com.google.zxing.ResultPoint r1 = r2.to
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 47
                java.lang.StringBuilder r0 = r0.append(r1)
                int r1 = r2.transitions
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.detector.Detector.ResultPointsAndTransitions.toString():java.lang.String");
        }
    }

    private static final class ResultPointsAndTransitionsComparator implements Comparator<ResultPointsAndTransitions>, Serializable {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private ResultPointsAndTransitionsComparator() {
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
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.detector.Detector.ResultPointsAndTransitionsComparator.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ ResultPointsAndTransitionsComparator(com.google.zxing.datamatrix.detector.Detector.AnonymousClass1 r2) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.detector.Detector.ResultPointsAndTransitionsComparator.<init>(com.google.zxing.datamatrix.detector.Detector$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(com.google.zxing.datamatrix.detector.Detector.ResultPointsAndTransitions r2, com.google.zxing.datamatrix.detector.Detector.ResultPointsAndTransitions r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.zxing.datamatrix.detector.Detector$ResultPointsAndTransitions r2 = (com.google.zxing.datamatrix.detector.Detector.ResultPointsAndTransitions) r2
                com.google.zxing.datamatrix.detector.Detector$ResultPointsAndTransitions r3 = (com.google.zxing.datamatrix.detector.Detector.ResultPointsAndTransitions) r3
                int r2 = r1.compare2(r2, r3)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.detector.Detector.ResultPointsAndTransitionsComparator.compare(java.lang.Object, java.lang.Object):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
        public int compare2(com.google.zxing.datamatrix.detector.Detector.ResultPointsAndTransitions r2, com.google.zxing.datamatrix.detector.Detector.ResultPointsAndTransitions r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r2 = r2.getTransitions()
                int r3 = r3.getTransitions()
                int r2 = r2 - r3
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.detector.Detector.ResultPointsAndTransitionsComparator.compare2(com.google.zxing.datamatrix.detector.Detector$ResultPointsAndTransitions, com.google.zxing.datamatrix.detector.Detector$ResultPointsAndTransitions):int");
        }
    }
}
