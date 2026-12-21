package com.google.zxing.common;

/* JADX INFO: loaded from: classes2.dex */
public final class PerspectiveTransform {
    private final float a11;
    private final float a12;
    private final float a13;
    private final float a21;
    private final float a22;
    private final float a23;
    private final float a31;
    private final float a32;
    private final float a33;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private PerspectiveTransform(float r2, float r3, float r4, float r5, float r6, float r7, float r8, float r9, float r10) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.a11 = r2
            r1.a12 = r5
            r1.a13 = r8
            r1.a21 = r3
            r1.a22 = r6
            r1.a23 = r9
            r1.a31 = r4
            r1.a32 = r7
            r1.a33 = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.PerspectiveTransform.<init>(float, float, float, float, float, float, float, float, float):void");
    }

    public static PerspectiveTransform quadrilateralToQuadrilateral(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        return squareToQuadrilateral(f9, f10, f11, f12, f13, f14, f15, f16).times(quadrilateralToSquare(f, f2, f3, f4, f5, f6, f7, f8));
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void transformPoints(float[] r20) {
        /*
            r19 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r19
            r1 = r20
            int r2 = r1.length
            float r3 = r0.a11
            float r4 = r0.a12
            float r5 = r0.a13
            float r6 = r0.a21
            float r7 = r0.a22
            float r8 = r0.a23
            float r9 = r0.a31
            float r10 = r0.a32
            float r11 = r0.a33
            r12 = 0
        L1d:
            if (r12 >= r2) goto L44
            r13 = r1[r12]
            int r14 = r12 + 1
            r15 = r1[r14]
            float r16 = r5 * r13
            float r17 = r8 * r15
            float r16 = r16 + r17
            float r16 = r16 + r11
            float r17 = r3 * r13
            float r18 = r6 * r15
            float r17 = r17 + r18
            float r17 = r17 + r9
            float r17 = r17 / r16
            r1[r12] = r17
            float r13 = r13 * r4
            float r15 = r15 * r7
            float r13 = r13 + r15
            float r13 = r13 + r10
            float r13 = r13 / r16
            r1[r14] = r13
            int r12 = r12 + 2
            goto L1d
        L44:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.PerspectiveTransform.transformPoints(float[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void transformPoints(float[] r8, float[] r9) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r8.length
            r1 = 0
        L7:
            if (r1 >= r0) goto L34
            r2 = r8[r1]
            r3 = r9[r1]
            float r4 = r7.a13
            float r4 = r4 * r2
            float r5 = r7.a23
            float r5 = r5 * r3
            float r4 = r4 + r5
            float r5 = r7.a33
            float r4 = r4 + r5
            float r5 = r7.a11
            float r5 = r5 * r2
            float r6 = r7.a21
            float r6 = r6 * r3
            float r5 = r5 + r6
            float r6 = r7.a31
            float r5 = r5 + r6
            float r5 = r5 / r4
            r8[r1] = r5
            float r5 = r7.a12
            float r5 = r5 * r2
            float r2 = r7.a22
            float r2 = r2 * r3
            float r5 = r5 + r2
            float r2 = r7.a32
            float r5 = r5 + r2
            float r5 = r5 / r4
            r9[r1] = r5
            int r1 = r1 + 1
            goto L7
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.PerspectiveTransform.transformPoints(float[], float[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.zxing.common.PerspectiveTransform squareToQuadrilateral(float r11, float r12, float r13, float r14, float r15, float r16, float r17, float r18) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r11 - r13
            float r0 = r0 + r15
            float r0 = r0 - r17
            float r1 = r12 - r14
            float r1 = r1 + r16
            float r1 = r1 - r18
            r2 = 0
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r3 != 0) goto L2e
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 != 0) goto L2e
            com.google.zxing.common.PerspectiveTransform r10 = new com.google.zxing.common.PerspectiveTransform
            float r1 = r13 - r11
            float r2 = r15 - r13
            float r4 = r14 - r12
            float r5 = r16 - r14
            r8 = 0
            r9 = 1065353216(0x3f800000, float:1.0)
            r7 = 0
            r0 = r10
            r3 = r11
            r6 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
        L2e:
            float r2 = r13 - r15
            float r3 = r17 - r15
            float r4 = r14 - r16
            float r5 = r18 - r16
            float r6 = r2 * r5
            float r7 = r3 * r4
            float r6 = r6 - r7
            float r5 = r5 * r0
            float r3 = r3 * r1
            float r5 = r5 - r3
            float r7 = r5 / r6
            float r2 = r2 * r1
            float r0 = r0 * r4
            float r2 = r2 - r0
            float r8 = r2 / r6
            com.google.zxing.common.PerspectiveTransform r10 = new com.google.zxing.common.PerspectiveTransform
            float r0 = r13 - r11
            float r1 = r7 * r13
            float r1 = r1 + r0
            float r0 = r17 - r11
            float r2 = r8 * r17
            float r2 = r2 + r0
            float r0 = r14 - r12
            float r3 = r7 * r14
            float r4 = r0 + r3
            float r0 = r18 - r12
            float r3 = r8 * r18
            float r5 = r0 + r3
            r9 = 1065353216(0x3f800000, float:1.0)
            r0 = r10
            r3 = r11
            r6 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.PerspectiveTransform.squareToQuadrilateral(float, float, float, float, float, float, float, float):com.google.zxing.common.PerspectiveTransform");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.zxing.common.PerspectiveTransform quadrilateralToSquare(float r1, float r2, float r3, float r4, float r5, float r6, float r7, float r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.common.PerspectiveTransform r1 = squareToQuadrilateral(r1, r2, r3, r4, r5, r6, r7, r8)
            com.google.zxing.common.PerspectiveTransform r1 = r1.buildAdjoint()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.PerspectiveTransform.quadrilateralToSquare(float, float, float, float, float, float, float, float):com.google.zxing.common.PerspectiveTransform");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.zxing.common.PerspectiveTransform buildAdjoint() {
        /*
            r18 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r18
            com.google.zxing.common.PerspectiveTransform r11 = new com.google.zxing.common.PerspectiveTransform
            float r1 = r0.a22
            float r2 = r0.a33
            float r3 = r1 * r2
            float r4 = r0.a23
            float r5 = r0.a32
            float r6 = r4 * r5
            float r3 = r3 - r6
            float r6 = r0.a31
            float r7 = r4 * r6
            float r8 = r0.a21
            float r9 = r8 * r2
            float r7 = r7 - r9
            float r9 = r8 * r5
            float r10 = r1 * r6
            float r9 = r9 - r10
            float r10 = r0.a13
            float r12 = r10 * r5
            float r13 = r0.a12
            float r14 = r13 * r2
            float r12 = r12 - r14
            float r14 = r0.a11
            float r2 = r2 * r14
            float r15 = r10 * r6
            float r15 = r2 - r15
            float r6 = r6 * r13
            float r5 = r5 * r14
            float r16 = r6 - r5
            float r2 = r13 * r4
            float r5 = r10 * r1
            float r17 = r2 - r5
            float r10 = r10 * r8
            float r4 = r4 * r14
            float r10 = r10 - r4
            float r14 = r14 * r1
            float r13 = r13 * r8
            float r13 = r14 - r13
            r1 = r11
            r2 = r3
            r3 = r7
            r4 = r9
            r5 = r12
            r6 = r15
            r7 = r16
            r8 = r17
            r9 = r10
            r10 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.PerspectiveTransform.buildAdjoint():com.google.zxing.common.PerspectiveTransform");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.zxing.common.PerspectiveTransform times(com.google.zxing.common.PerspectiveTransform r20) {
        /*
            r19 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r19
            r1 = r20
            com.google.zxing.common.PerspectiveTransform r11 = new com.google.zxing.common.PerspectiveTransform
            float r2 = r0.a11
            float r3 = r1.a11
            float r4 = r2 * r3
            float r5 = r0.a21
            float r6 = r1.a12
            float r7 = r5 * r6
            float r4 = r4 + r7
            float r7 = r0.a31
            float r8 = r1.a13
            float r9 = r7 * r8
            float r4 = r4 + r9
            float r9 = r1.a21
            float r10 = r2 * r9
            float r12 = r1.a22
            float r13 = r5 * r12
            float r10 = r10 + r13
            float r13 = r1.a23
            float r14 = r7 * r13
            float r10 = r10 + r14
            float r14 = r1.a31
            float r2 = r2 * r14
            float r15 = r1.a32
            float r5 = r5 * r15
            float r2 = r2 + r5
            float r1 = r1.a33
            float r7 = r7 * r1
            float r5 = r2 + r7
            float r2 = r0.a12
            float r7 = r2 * r3
            r20 = r5
            float r5 = r0.a22
            float r16 = r5 * r6
            float r7 = r7 + r16
            r16 = r10
            float r10 = r0.a32
            float r17 = r10 * r8
            float r7 = r7 + r17
            float r17 = r2 * r9
            float r18 = r5 * r12
            float r17 = r17 + r18
            float r18 = r10 * r13
            float r17 = r17 + r18
            float r2 = r2 * r14
            float r5 = r5 * r15
            float r2 = r2 + r5
            float r10 = r10 * r1
            float r10 = r10 + r2
            float r2 = r0.a13
            float r3 = r3 * r2
            float r5 = r0.a23
            float r6 = r6 * r5
            float r3 = r3 + r6
            float r6 = r0.a33
            float r8 = r8 * r6
            float r8 = r8 + r3
            float r9 = r9 * r2
            float r12 = r12 * r5
            float r9 = r9 + r12
            float r13 = r13 * r6
            float r9 = r9 + r13
            float r2 = r2 * r14
            float r5 = r5 * r15
            float r2 = r2 + r5
            float r6 = r6 * r1
            float r12 = r2 + r6
            r1 = r11
            r2 = r4
            r3 = r16
            r4 = r20
            r5 = r7
            r6 = r17
            r7 = r10
            r10 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.PerspectiveTransform.times(com.google.zxing.common.PerspectiveTransform):com.google.zxing.common.PerspectiveTransform");
    }
}
