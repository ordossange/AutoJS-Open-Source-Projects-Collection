package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes.dex */
public class MonotonicCurveFit extends CurveFit {
    private static final String TAG = "MonotonicCurveFit";
    private boolean mExtrapolate;
    double[] mSlopeTemp;
    private double[] mT;
    private double[][] mTangent;
    private double[][] mY;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static double diff(double r10, double r12, double r14, double r16, double r18, double r20) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            double r0 = r12 * r12
            r2 = -4604930618986332160(0xc018000000000000, double:-6.0)
            double r2 = r2 * r0
            double r2 = r2 * r16
            r4 = 4618441417868443648(0x4018000000000000, double:6.0)
            double r6 = r12 * r4
            double r8 = r6 * r16
            double r2 = r2 + r8
            double r4 = r4 * r0
            double r4 = r4 * r14
            double r2 = r2 + r4
            double r6 = r6 * r14
            double r2 = r2 - r6
            r4 = 4613937818241073152(0x4008000000000000, double:3.0)
            double r4 = r4 * r10
            double r6 = r4 * r20
            double r6 = r6 * r0
            double r2 = r2 + r6
            double r4 = r4 * r18
            double r4 = r4 * r0
            double r2 = r2 + r4
            r0 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r0 = r0 * r10
            double r0 = r0 * r20
            double r0 = r0 * r12
            double r2 = r2 - r0
            r0 = 4616189618054758400(0x4010000000000000, double:4.0)
            double r0 = r0 * r10
            double r0 = r0 * r18
            double r0 = r0 * r12
            double r2 = r2 - r0
            double r0 = r10 * r18
            double r2 = r2 + r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.MonotonicCurveFit.diff(double, double, double, double, double, double):double");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static double interpolate(double r12, double r14, double r16, double r18, double r20, double r22) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            double r0 = r14 * r14
            double r2 = r0 * r14
            r4 = -4611686018427387904(0xc000000000000000, double:-2.0)
            double r4 = r4 * r2
            double r4 = r4 * r18
            r6 = 4613937818241073152(0x4008000000000000, double:3.0)
            double r6 = r6 * r0
            double r8 = r6 * r18
            double r4 = r4 + r8
            r8 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r10 = r2 * r8
            double r10 = r10 * r16
            double r4 = r4 + r10
            double r6 = r6 * r16
            double r4 = r4 - r6
            double r4 = r4 + r16
            double r6 = r12 * r22
            double r10 = r6 * r2
            double r4 = r4 + r10
            double r10 = r12 * r20
            double r2 = r2 * r10
            double r4 = r4 + r2
            double r6 = r6 * r0
            double r4 = r4 - r6
            double r2 = r12 * r8
            double r2 = r2 * r20
            double r2 = r2 * r0
            double r4 = r4 - r2
            double r10 = r10 * r14
            double r4 = r4 + r10
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.MonotonicCurveFit.interpolate(double, double, double, double, double, double):double");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public MonotonicCurveFit(double[] r22, double[][] r23) {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.MonotonicCurveFit.<init>(double[], double[][]):void");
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
    public void getPos(double r24, double[] r26) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.MonotonicCurveFit.getPos(double, double[]):void");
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
    public void getPos(double r24, float[] r26) {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.MonotonicCurveFit.getPos(double, float[]):void");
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
    public double getPos(double r23, int r25) {
        /*
            r22 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r22
            r1 = r25
            double[] r2 = r0.mT
            int r3 = r2.length
            boolean r4 = r0.mExtrapolate
            r5 = 0
            if (r4 == 0) goto L3b
            r6 = r2[r5]
            int r4 = (r23 > r6 ? 1 : (r23 == r6 ? 0 : -1))
            if (r4 > 0) goto L26
            double[][] r2 = r0.mY
            r2 = r2[r5]
            r3 = r2[r1]
            double r8 = r23 - r6
            double r1 = r0.getSlope(r6, r1)
        L23:
            double r8 = r8 * r1
            double r3 = r3 + r8
            return r3
        L26:
            int r4 = r3 + (-1)
            r6 = r2[r4]
            int r2 = (r23 > r6 ? 1 : (r23 == r6 ? 0 : -1))
            if (r2 < 0) goto L57
            double[][] r2 = r0.mY
            r2 = r2[r4]
            r3 = r2[r1]
            double r8 = r23 - r6
            double r1 = r0.getSlope(r6, r1)
            goto L23
        L3b:
            r6 = r2[r5]
            int r4 = (r23 > r6 ? 1 : (r23 == r6 ? 0 : -1))
            if (r4 > 0) goto L48
            double[][] r2 = r0.mY
            r2 = r2[r5]
            r1 = r2[r1]
            return r1
        L48:
            int r4 = r3 + (-1)
            r6 = r2[r4]
            int r2 = (r23 > r6 ? 1 : (r23 == r6 ? 0 : -1))
            if (r2 < 0) goto L57
            double[][] r2 = r0.mY
            r2 = r2[r4]
            r1 = r2[r1]
            return r1
        L57:
            int r2 = r3 + (-1)
            if (r5 >= r2) goto L93
            double[] r2 = r0.mT
            r6 = r2[r5]
            int r4 = (r23 > r6 ? 1 : (r23 == r6 ? 0 : -1))
            if (r4 != 0) goto L6a
            double[][] r2 = r0.mY
            r2 = r2[r5]
            r1 = r2[r1]
            return r1
        L6a:
            int r4 = r5 + 1
            r8 = r2[r4]
            int r2 = (r23 > r8 ? 1 : (r23 == r8 ? 0 : -1))
            if (r2 >= 0) goto L91
            double r10 = r8 - r6
            double r2 = r23 - r6
            double r12 = r2 / r10
            double[][] r2 = r0.mY
            r3 = r2[r5]
            r14 = r3[r1]
            r2 = r2[r4]
            r16 = r2[r1]
            double[][] r2 = r0.mTangent
            r3 = r2[r5]
            r18 = r3[r1]
            r2 = r2[r4]
            r20 = r2[r1]
            double r1 = interpolate(r10, r12, r14, r16, r18, r20)
            return r1
        L91:
            r5 = r4
            goto L57
        L93:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.MonotonicCurveFit.getPos(double, int):double");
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
    public void getSlope(double r26, double[] r28) {
        /*
            r25 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r25
            double[] r1 = r0.mT
            int r2 = r1.length
            double[][] r3 = r0.mY
            r4 = 0
            r3 = r3[r4]
            int r3 = r3.length
            r5 = r1[r4]
            int r7 = (r26 > r5 ? 1 : (r26 == r5 ? 0 : -1))
            if (r7 > 0) goto L17
            goto L22
        L17:
            int r5 = r2 + (-1)
            r5 = r1[r5]
            int r1 = (r26 > r5 ? 1 : (r26 == r5 ? 0 : -1))
            if (r1 < 0) goto L20
            goto L22
        L20:
            r5 = r26
        L22:
            r1 = r4
        L23:
            int r7 = r2 + (-1)
            if (r1 >= r7) goto L5a
            double[] r7 = r0.mT
            int r8 = r1 + 1
            r9 = r7[r8]
            int r11 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r11 > 0) goto L58
            r11 = r7[r1]
            double r9 = r9 - r11
            double r5 = r5 - r11
            double r5 = r5 / r9
        L36:
            if (r4 >= r3) goto L5a
            double[][] r2 = r0.mY
            r7 = r2[r1]
            r17 = r7[r4]
            r2 = r2[r8]
            r19 = r2[r4]
            double[][] r2 = r0.mTangent
            r7 = r2[r1]
            r21 = r7[r4]
            r2 = r2[r8]
            r23 = r2[r4]
            r13 = r9
            r15 = r5
            double r11 = diff(r13, r15, r17, r19, r21, r23)
            double r11 = r11 / r9
            r28[r4] = r11
            int r4 = r4 + 1
            goto L36
        L58:
            r1 = r8
            goto L23
        L5a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.MonotonicCurveFit.getSlope(double, double[]):void");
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
    public double getSlope(double r24, int r26) {
        /*
            r23 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r23
            double[] r1 = r0.mT
            int r2 = r1.length
            r3 = 0
            r4 = r1[r3]
            int r6 = (r24 > r4 ? 1 : (r24 == r4 ? 0 : -1))
            if (r6 >= 0) goto L12
            goto L1d
        L12:
            int r4 = r2 + (-1)
            r4 = r1[r4]
            int r1 = (r24 > r4 ? 1 : (r24 == r4 ? 0 : -1))
            if (r1 < 0) goto L1b
            goto L1d
        L1b:
            r4 = r24
        L1d:
            int r1 = r2 + (-1)
            if (r3 >= r1) goto L4e
            double[] r1 = r0.mT
            int r6 = r3 + 1
            r7 = r1[r6]
            int r9 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r9 > 0) goto L4c
            r9 = r1[r3]
            double r7 = r7 - r9
            double r4 = r4 - r9
            double r13 = r4 / r7
            double[][] r1 = r0.mY
            r2 = r1[r3]
            r15 = r2[r26]
            r1 = r1[r6]
            r17 = r1[r26]
            double[][] r1 = r0.mTangent
            r2 = r1[r3]
            r19 = r2[r26]
            r1 = r1[r6]
            r21 = r1[r26]
            r11 = r7
            double r1 = diff(r11, r13, r15, r17, r19, r21)
            double r1 = r1 / r7
            return r1
        L4c:
            r3 = r6
            goto L1d
        L4e:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.MonotonicCurveFit.getSlope(double, int):double");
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.MonotonicCurveFit.getTimePoints():double[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.constraintlayout.core.motion.utils.MonotonicCurveFit buildWave(java.lang.String r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r8.length()
            int r0 = r0 / 2
            double[] r0 = new double[r0]
            r1 = 40
            int r1 = r8.indexOf(r1)
            int r1 = r1 + 1
            r2 = 44
            int r3 = r8.indexOf(r2, r1)
            r4 = 0
        L1c:
            r5 = -1
            if (r3 == r5) goto L37
            java.lang.String r1 = r8.substring(r1, r3)
            java.lang.String r1 = r1.trim()
            int r5 = r4 + 1
            double r6 = java.lang.Double.parseDouble(r1)
            r0[r4] = r6
            int r1 = r3 + 1
            int r3 = r8.indexOf(r2, r1)
            r4 = r5
            goto L1c
        L37:
            r2 = 41
            int r2 = r8.indexOf(r2, r1)
            java.lang.String r8 = r8.substring(r1, r2)
            java.lang.String r8 = r8.trim()
            int r1 = r4 + 1
            double r2 = java.lang.Double.parseDouble(r8)
            r0[r4] = r2
            double[] r8 = java.util.Arrays.copyOf(r0, r1)
            androidx.constraintlayout.core.motion.utils.MonotonicCurveFit r8 = buildWave(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.MonotonicCurveFit.buildWave(java.lang.String):androidx.constraintlayout.core.motion.utils.MonotonicCurveFit");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static androidx.constraintlayout.core.motion.utils.MonotonicCurveFit buildWave(double[] r18) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r18
            int r1 = r0.length
            int r1 = r1 * 3
            r2 = 2
            int r1 = r1 - r2
            int r3 = r0.length
            r4 = 1
            int r3 = r3 - r4
            double r5 = (double) r3
            r7 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r5 = r7 / r5
            int[] r2 = new int[r2]
            r2[r4] = r4
            r4 = 0
            r2[r4] = r1
            java.lang.Class r9 = java.lang.Double.TYPE
            java.lang.Object r2 = java.lang.reflect.Array.newInstance(r9, r2)
            double[][] r2 = (double[][]) r2
            double[] r1 = new double[r1]
            r9 = r4
        L26:
            int r10 = r0.length
            if (r9 >= r10) goto L55
            r10 = r0[r9]
            int r12 = r9 + r3
            r13 = r2[r12]
            r13[r4] = r10
            double r13 = (double) r9
            double r13 = r13 * r5
            r1[r12] = r13
            if (r9 <= 0) goto L52
            int r12 = r3 * 2
            int r12 = r12 + r9
            r15 = r2[r12]
            double r16 = r10 + r7
            r15[r4] = r16
            double r15 = r13 + r7
            r1[r12] = r15
            int r12 = r9 + (-1)
            r15 = r2[r12]
            double r10 = r10 - r7
            double r10 = r10 - r5
            r15[r4] = r10
            r10 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            double r13 = r13 + r10
            double r13 = r13 - r5
            r1[r12] = r13
        L52:
            int r9 = r9 + 1
            goto L26
        L55:
            androidx.constraintlayout.core.motion.utils.MonotonicCurveFit r0 = new androidx.constraintlayout.core.motion.utils.MonotonicCurveFit
            r0.<init>(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.MonotonicCurveFit.buildWave(double[]):androidx.constraintlayout.core.motion.utils.MonotonicCurveFit");
    }
}
