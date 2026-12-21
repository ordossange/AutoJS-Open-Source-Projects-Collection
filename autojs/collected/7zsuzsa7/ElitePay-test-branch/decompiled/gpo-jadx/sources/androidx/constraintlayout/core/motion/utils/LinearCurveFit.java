package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes.dex */
public class LinearCurveFit extends CurveFit {
    private static final String TAG = "LinearCurveFit";
    private boolean mExtrapolate;
    double[] mSlopeTemp;
    private double[] mT;
    private double mTotalLength;
    private double[][] mY;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public LinearCurveFit(double[] r12, double[][] r13) {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r11.<init>()
            r0 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            r11.mTotalLength = r0
            r0 = 1
            r11.mExtrapolate = r0
            int r0 = r12.length
            r0 = 0
            r1 = r13[r0]
            int r1 = r1.length
            double[] r2 = new double[r1]
            r11.mSlopeTemp = r2
            r11.mT = r12
            r11.mY = r13
            r2 = 2
            if (r1 <= r2) goto L3a
            r1 = 0
            r3 = r0
            r4 = r1
        L23:
            r6 = r4
            int r8 = r12.length
            if (r3 >= r8) goto L38
            r8 = r13[r3]
            r9 = r8[r0]
            if (r3 <= 0) goto L34
            double r4 = r9 - r4
            double r6 = r9 - r6
            java.lang.Math.hypot(r4, r6)
        L34:
            int r3 = r3 + 1
            r4 = r9
            goto L23
        L38:
            r11.mTotalLength = r1
        L3a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.LinearCurveFit.<init>(double[], double[][]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private double getLength2D(double r23) {
        /*
            r22 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r22
            double r1 = r0.mTotalLength
            boolean r1 = java.lang.Double.isNaN(r1)
            r2 = 0
            if (r1 == 0) goto L12
            return r2
        L12:
            double[] r1 = r0.mT
            int r4 = r1.length
            r5 = 0
            r6 = r1[r5]
            int r6 = (r23 > r6 ? 1 : (r23 == r6 ? 0 : -1))
            if (r6 > 0) goto L1d
            return r2
        L1d:
            r6 = 1
            int r4 = r4 - r6
            r7 = r1[r4]
            int r1 = (r23 > r7 ? 1 : (r23 == r7 ? 0 : -1))
            if (r1 < 0) goto L28
            double r1 = r0.mTotalLength
            return r1
        L28:
            r7 = r2
            r9 = r7
            r11 = r9
            r1 = r5
        L2c:
            if (r1 >= r4) goto L81
            double[][] r13 = r0.mY
            r13 = r13[r1]
            r14 = r13[r5]
            r16 = r13[r6]
            if (r1 <= 0) goto L41
            double r9 = r14 - r9
            double r11 = r16 - r11
            double r9 = java.lang.Math.hypot(r9, r11)
            double r7 = r7 + r9
        L41:
            double[] r9 = r0.mT
            r10 = r9[r1]
            int r12 = (r23 > r10 ? 1 : (r23 == r10 ? 0 : -1))
            if (r12 != 0) goto L4a
            return r7
        L4a:
            int r12 = r1 + 1
            r18 = r9[r12]
            int r9 = (r23 > r18 ? 1 : (r23 == r18 ? 0 : -1))
            if (r9 >= 0) goto L7c
            double r18 = r18 - r10
            double r2 = r23 - r10
            double r2 = r2 / r18
            double[][] r4 = r0.mY
            r1 = r4[r1]
            r9 = r1[r5]
            r4 = r4[r12]
            r11 = r4[r5]
            r18 = r1[r6]
            r5 = r4[r6]
            r20 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r20 = r20 - r2
            double r18 = r18 * r20
            double r5 = r5 * r2
            double r18 = r18 + r5
            double r4 = r16 - r18
            double r9 = r9 * r20
            double r11 = r11 * r2
            double r9 = r9 + r11
            double r14 = r14 - r9
            double r1 = java.lang.Math.hypot(r4, r14)
            double r7 = r7 + r1
            return r7
        L7c:
            r1 = r12
            r9 = r14
            r11 = r16
            goto L2c
        L81:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.LinearCurveFit.getLength2D(double):double");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public void getPos(double r13, double[] r15) {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.LinearCurveFit.getPos(double, double[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public void getPos(double r13, float[] r15) {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.LinearCurveFit.getPos(double, float[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public double getPos(double r9, int r11) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            double[] r0 = r8.mT
            int r1 = r0.length
            boolean r2 = r8.mExtrapolate
            r3 = 0
            if (r2 == 0) goto L35
            r4 = r0[r3]
            int r2 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r2 > 0) goto L21
            double[][] r0 = r8.mY
            r0 = r0[r3]
            r1 = r0[r11]
            double r9 = r9 - r4
            double r3 = r8.getSlope(r4, r11)
        L1e:
            double r9 = r9 * r3
            double r1 = r1 + r9
            return r1
        L21:
            int r2 = r1 + (-1)
            r4 = r0[r2]
            int r0 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r0 < 0) goto L51
            double[][] r0 = r8.mY
            r0 = r0[r2]
            r1 = r0[r11]
            double r9 = r9 - r4
            double r3 = r8.getSlope(r4, r11)
            goto L1e
        L35:
            r4 = r0[r3]
            int r2 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r2 > 0) goto L42
            double[][] r9 = r8.mY
            r9 = r9[r3]
            r10 = r9[r11]
            return r10
        L42:
            int r2 = r1 + (-1)
            r4 = r0[r2]
            int r0 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r0 < 0) goto L51
            double[][] r9 = r8.mY
            r9 = r9[r2]
            r10 = r9[r11]
            return r10
        L51:
            int r0 = r1 + (-1)
            if (r3 >= r0) goto L82
            double[] r0 = r8.mT
            r4 = r0[r3]
            int r2 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r2 != 0) goto L64
            double[][] r9 = r8.mY
            r9 = r9[r3]
            r10 = r9[r11]
            return r10
        L64:
            int r2 = r3 + 1
            r6 = r0[r2]
            int r0 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r0 >= 0) goto L80
            double r6 = r6 - r4
            double r9 = r9 - r4
            double r9 = r9 / r6
            double[][] r0 = r8.mY
            r1 = r0[r3]
            r3 = r1[r11]
            r0 = r0[r2]
            r1 = r0[r11]
            r5 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r5 = r5 - r9
            double r3 = r3 * r5
            double r1 = r1 * r9
            double r3 = r3 + r1
            return r3
        L80:
            r3 = r2
            goto L51
        L82:
            r9 = 0
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.LinearCurveFit.getPos(double, int):double");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public void getSlope(double r13, double[] r15) {
        /*
            r12 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            double[] r0 = r12.mT
            int r1 = r0.length
            double[][] r2 = r12.mY
            r3 = 0
            r2 = r2[r3]
            int r2 = r2.length
            r4 = r0[r3]
            int r6 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r6 > 0) goto L16
        L14:
            r13 = r4
            goto L1f
        L16:
            int r4 = r1 + (-1)
            r4 = r0[r4]
            int r0 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r0 < 0) goto L1f
            goto L14
        L1f:
            r0 = r3
        L20:
            int r4 = r1 + (-1)
            if (r0 >= r4) goto L46
            double[] r4 = r12.mT
            int r5 = r0 + 1
            r6 = r4[r5]
            int r8 = (r13 > r6 ? 1 : (r13 == r6 ? 0 : -1))
            if (r8 > 0) goto L44
            r13 = r4[r0]
            double r6 = r6 - r13
        L31:
            if (r3 >= r2) goto L46
            double[][] r13 = r12.mY
            r14 = r13[r0]
            r8 = r14[r3]
            r13 = r13[r5]
            r10 = r13[r3]
            double r10 = r10 - r8
            double r10 = r10 / r6
            r15[r3] = r10
            int r3 = r3 + 1
            goto L31
        L44:
            r0 = r5
            goto L20
        L46:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.LinearCurveFit.getSlope(double, double[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public double getSlope(double r8, int r10) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            double[] r0 = r7.mT
            int r1 = r0.length
            r2 = 0
            r3 = r0[r2]
            int r5 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r5 >= 0) goto L11
        Lf:
            r8 = r3
            goto L1a
        L11:
            int r3 = r1 + (-1)
            r3 = r0[r3]
            int r0 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r0 < 0) goto L1a
            goto Lf
        L1a:
            int r0 = r1 + (-1)
            if (r2 >= r0) goto L3a
            double[] r0 = r7.mT
            int r3 = r2 + 1
            r4 = r0[r3]
            int r6 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r6 > 0) goto L38
            r8 = r0[r2]
            double r4 = r4 - r8
            double[][] r8 = r7.mY
            r9 = r8[r2]
            r0 = r9[r10]
            r8 = r8[r3]
            r9 = r8[r10]
            double r9 = r9 - r0
            double r9 = r9 / r4
            return r9
        L38:
            r2 = r3
            goto L1a
        L3a:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.LinearCurveFit.getSlope(double, int):double");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public double[] getTimePoints() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            double[] r0 = r1.mT
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.LinearCurveFit.getTimePoints():double[]");
    }
}
