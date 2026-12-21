package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes.dex */
public class HyperSpline {
    double[][] mCtl;
    Cubic[][] mCurve;
    double[] mCurveLength;
    int mDimensionality;
    int mPoints;
    double mTotalLength;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public HyperSpline(double[][] r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.setup(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.HyperSpline.<init>(double[][]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public HyperSpline() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.HyperSpline.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setup(double[][] r9) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r9[r0]
            int r1 = r1.length
            r8.mDimensionality = r1
            int r2 = r9.length
            r8.mPoints = r2
            r3 = 2
            int[] r3 = new int[r3]
            r4 = 1
            r3[r4] = r2
            r3[r0] = r1
            java.lang.Class r1 = java.lang.Double.TYPE
            java.lang.Object r1 = java.lang.reflect.Array.newInstance(r1, r3)
            double[][] r1 = (double[][]) r1
            r8.mCtl = r1
            int r1 = r8.mDimensionality
            androidx.constraintlayout.core.motion.utils.HyperSpline$Cubic[][] r1 = new androidx.constraintlayout.core.motion.utils.HyperSpline.Cubic[r1][]
            r8.mCurve = r1
            r1 = r0
        L27:
            int r2 = r8.mDimensionality
            if (r1 >= r2) goto L40
            r2 = r0
        L2c:
            int r3 = r8.mPoints
            if (r2 >= r3) goto L3d
            double[][] r3 = r8.mCtl
            r3 = r3[r1]
            r5 = r9[r2]
            r6 = r5[r1]
            r3[r2] = r6
            int r2 = r2 + 1
            goto L2c
        L3d:
            int r1 = r1 + 1
            goto L27
        L40:
            r9 = r0
        L41:
            int r1 = r8.mDimensionality
            if (r9 >= r1) goto L55
            androidx.constraintlayout.core.motion.utils.HyperSpline$Cubic[][] r1 = r8.mCurve
            double[][] r2 = r8.mCtl
            r2 = r2[r9]
            int r3 = r2.length
            androidx.constraintlayout.core.motion.utils.HyperSpline$Cubic[] r2 = calcNaturalCubic(r3, r2)
            r1[r9] = r2
            int r9 = r9 + 1
            goto L41
        L55:
            int r9 = r8.mPoints
            int r9 = r9 - r4
            double[] r9 = new double[r9]
            r8.mCurveLength = r9
            r2 = 0
            r8.mTotalLength = r2
            androidx.constraintlayout.core.motion.utils.HyperSpline$Cubic[] r9 = new androidx.constraintlayout.core.motion.utils.HyperSpline.Cubic[r1]
            r1 = r0
        L63:
            double[] r2 = r8.mCurveLength
            int r2 = r2.length
            if (r1 >= r2) goto L88
            r2 = r0
        L69:
            int r3 = r8.mDimensionality
            if (r2 >= r3) goto L78
            androidx.constraintlayout.core.motion.utils.HyperSpline$Cubic[][] r3 = r8.mCurve
            r3 = r3[r2]
            r3 = r3[r1]
            r9[r2] = r3
            int r2 = r2 + 1
            goto L69
        L78:
            double r2 = r8.mTotalLength
            double[] r4 = r8.mCurveLength
            double r5 = r8.approxLength(r9)
            r4[r1] = r5
            double r2 = r2 + r5
            r8.mTotalLength = r2
            int r1 = r1 + 1
            goto L63
        L88:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.HyperSpline.setup(double[][]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void getVelocity(double r7, double[] r9) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            double r0 = r6.mTotalLength
            double r7 = r7 * r0
            r0 = 0
            r1 = r0
        La:
            double[] r2 = r6.mCurveLength
            int r3 = r2.length
            int r3 = r3 + (-1)
            if (r1 >= r3) goto L1b
            r3 = r2[r1]
            int r2 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r2 >= 0) goto L1b
            double r7 = r7 - r3
            int r1 = r1 + 1
            goto La
        L1b:
            int r2 = r9.length
            if (r0 >= r2) goto L33
            androidx.constraintlayout.core.motion.utils.HyperSpline$Cubic[][] r2 = r6.mCurve
            r2 = r2[r0]
            r2 = r2[r1]
            double[] r3 = r6.mCurveLength
            r4 = r3[r1]
            double r3 = r7 / r4
            double r2 = r2.vel(r3)
            r9[r0] = r2
            int r0 = r0 + 1
            goto L1b
        L33:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.HyperSpline.getVelocity(double, double[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void getPos(double r7, double[] r9) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            double r0 = r6.mTotalLength
            double r7 = r7 * r0
            r0 = 0
            r1 = r0
        La:
            double[] r2 = r6.mCurveLength
            int r3 = r2.length
            int r3 = r3 + (-1)
            if (r1 >= r3) goto L1b
            r3 = r2[r1]
            int r2 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r2 >= 0) goto L1b
            double r7 = r7 - r3
            int r1 = r1 + 1
            goto La
        L1b:
            int r2 = r9.length
            if (r0 >= r2) goto L33
            androidx.constraintlayout.core.motion.utils.HyperSpline$Cubic[][] r2 = r6.mCurve
            r2 = r2[r0]
            r2 = r2[r1]
            double[] r3 = r6.mCurveLength
            r4 = r3[r1]
            double r3 = r7 / r4
            double r2 = r2.eval(r3)
            r9[r0] = r2
            int r0 = r0 + 1
            goto L1b
        L33:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.HyperSpline.getPos(double, double[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void getPos(double r7, float[] r9) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            double r0 = r6.mTotalLength
            double r7 = r7 * r0
            r0 = 0
            r1 = r0
        La:
            double[] r2 = r6.mCurveLength
            int r3 = r2.length
            int r3 = r3 + (-1)
            if (r1 >= r3) goto L1b
            r3 = r2[r1]
            int r2 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r2 >= 0) goto L1b
            double r7 = r7 - r3
            int r1 = r1 + 1
            goto La
        L1b:
            int r2 = r9.length
            if (r0 >= r2) goto L34
            androidx.constraintlayout.core.motion.utils.HyperSpline$Cubic[][] r2 = r6.mCurve
            r2 = r2[r0]
            r2 = r2[r1]
            double[] r3 = r6.mCurveLength
            r4 = r3[r1]
            double r3 = r7 / r4
            double r2 = r2.eval(r3)
            float r2 = (float) r2
            r9[r0] = r2
            int r0 = r0 + 1
            goto L1b
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.HyperSpline.getPos(double, float[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public double getPos(double r6, int r8) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            double r0 = r5.mTotalLength
            double r6 = r6 * r0
            r0 = 0
        L9:
            double[] r1 = r5.mCurveLength
            int r2 = r1.length
            int r2 = r2 + (-1)
            if (r0 >= r2) goto L1a
            r2 = r1[r0]
            int r4 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r4 >= 0) goto L1a
            double r6 = r6 - r2
            int r0 = r0 + 1
            goto L9
        L1a:
            androidx.constraintlayout.core.motion.utils.HyperSpline$Cubic[][] r2 = r5.mCurve
            r8 = r2[r8]
            r8 = r8[r0]
            r0 = r1[r0]
            double r6 = r6 / r0
            double r6 = r8.eval(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.HyperSpline.getPos(double, int):double");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public double approxLength(androidx.constraintlayout.core.motion.utils.HyperSpline.Cubic[] r17) {
        /*
            r16 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r17
            int r1 = r0.length
            int r1 = r0.length
            double[] r1 = new double[r1]
            r2 = 0
            r4 = r2
            r6 = r4
        Lf:
            r8 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r10 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            r11 = 0
            if (r10 >= 0) goto L3a
            r8 = r2
        L17:
            int r10 = r0.length
            if (r11 >= r10) goto L2a
            r12 = r1[r11]
            r10 = r0[r11]
            double r14 = r10.eval(r4)
            r1[r11] = r14
            double r12 = r12 - r14
            double r12 = r12 * r12
            double r8 = r8 + r12
            int r11 = r11 + 1
            goto L17
        L2a:
            int r10 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r10 <= 0) goto L33
            double r8 = java.lang.Math.sqrt(r8)
            double r6 = r6 + r8
        L33:
            r8 = 4591870180066957722(0x3fb999999999999a, double:0.1)
            double r4 = r4 + r8
            goto Lf
        L3a:
            int r4 = r0.length
            if (r11 >= r4) goto L4d
            r4 = r1[r11]
            r10 = r0[r11]
            double r12 = r10.eval(r8)
            r1[r11] = r12
            double r4 = r4 - r12
            double r4 = r4 * r4
            double r2 = r2 + r4
            int r11 = r11 + 1
            goto L3a
        L4d:
            double r0 = java.lang.Math.sqrt(r2)
            double r6 = r6 + r0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.HyperSpline.approxLength(androidx.constraintlayout.core.motion.utils.HyperSpline$Cubic[]):double");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static androidx.constraintlayout.core.motion.utils.HyperSpline.Cubic[] calcNaturalCubic(int r23, double[] r24) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r23
            double[] r1 = new double[r0]
            double[] r2 = new double[r0]
            double[] r3 = new double[r0]
            int r4 = r0 + (-1)
            r5 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            r7 = 0
            r1[r7] = r5
            r5 = 1
            r6 = r5
        L16:
            r8 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            if (r6 >= r4) goto L27
            int r10 = r6 + (-1)
            r10 = r1[r10]
            r12 = 4616189618054758400(0x4010000000000000, double:4.0)
            double r12 = r12 - r10
            double r8 = r8 / r12
            r1[r6] = r8
            int r6 = r6 + 1
            goto L16
        L27:
            int r0 = r0 + (-2)
            r10 = r1[r0]
            r12 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r10 = r12 - r10
            double r8 = r8 / r10
            r1[r4] = r8
            r8 = r24[r5]
            r10 = r24[r7]
            double r8 = r8 - r10
            r10 = 4613937818241073152(0x4008000000000000, double:3.0)
            double r8 = r8 * r10
            r14 = r1[r7]
            double r8 = r8 * r14
            r2[r7] = r8
        L3f:
            if (r5 >= r4) goto L55
            int r6 = r5 + 1
            r8 = r24[r6]
            int r14 = r5 + (-1)
            r15 = r24[r14]
            double r8 = r8 - r15
            double r8 = r8 * r10
            r14 = r2[r14]
            double r8 = r8 - r14
            r14 = r1[r5]
            double r8 = r8 * r14
            r2[r5] = r8
            r5 = r6
            goto L3f
        L55:
            r5 = r24[r4]
            r8 = r24[r0]
            double r5 = r5 - r8
            double r5 = r5 * r10
            r8 = r2[r0]
            double r5 = r5 - r8
            r8 = r1[r4]
            double r5 = r5 * r8
            r2[r4] = r5
            r3[r4] = r5
        L65:
            if (r0 < 0) goto L76
            r5 = r2[r0]
            r8 = r1[r0]
            int r14 = r0 + 1
            r14 = r3[r14]
            double r8 = r8 * r14
            double r5 = r5 - r8
            r3[r0] = r5
            int r0 = r0 + (-1)
            goto L65
        L76:
            androidx.constraintlayout.core.motion.utils.HyperSpline$Cubic[] r0 = new androidx.constraintlayout.core.motion.utils.HyperSpline.Cubic[r4]
        L78:
            if (r7 >= r4) goto La1
            androidx.constraintlayout.core.motion.utils.HyperSpline$Cubic r1 = new androidx.constraintlayout.core.motion.utils.HyperSpline$Cubic
            r5 = r24[r7]
            float r2 = (float) r5
            double r8 = (double) r2
            r17 = r3[r7]
            int r2 = r7 + 1
            r14 = r24[r2]
            double r19 = r14 - r5
            double r19 = r19 * r10
            double r21 = r17 * r12
            double r19 = r19 - r21
            r21 = r3[r2]
            double r19 = r19 - r21
            double r5 = r5 - r14
            double r5 = r5 * r12
            double r5 = r5 + r17
            double r21 = r5 + r21
            r14 = r1
            r15 = r8
            r14.<init>(r15, r17, r19, r21)
            r0[r7] = r1
            r7 = r2
            goto L78
        La1:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.HyperSpline.calcNaturalCubic(int, double[]):androidx.constraintlayout.core.motion.utils.HyperSpline$Cubic[]");
    }

    public static class Cubic {
        double mA;
        double mB;
        double mC;
        double mD;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public Cubic(double r2, double r4, double r6, double r8) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.mA = r2
                r1.mB = r4
                r1.mC = r6
                r1.mD = r8
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.HyperSpline.Cubic.<init>(double, double, double, double):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public double eval(double r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                double r0 = r4.mD
                double r0 = r0 * r5
                double r2 = r4.mC
                double r0 = r0 + r2
                double r0 = r0 * r5
                double r2 = r4.mB
                double r0 = r0 + r2
                double r0 = r0 * r5
                double r5 = r4.mA
                double r0 = r0 + r5
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.HyperSpline.Cubic.eval(double):double");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public double vel(double r7) {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                double r0 = r6.mD
                r2 = 4613937818241073152(0x4008000000000000, double:3.0)
                double r0 = r0 * r2
                double r0 = r0 * r7
                double r2 = r6.mC
                r4 = 4611686018427387904(0x4000000000000000, double:2.0)
                double r2 = r2 * r4
                double r0 = r0 + r2
                double r0 = r0 * r7
                double r7 = r6.mB
                double r0 = r0 + r7
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.HyperSpline.Cubic.vel(double):double");
        }
    }
}
