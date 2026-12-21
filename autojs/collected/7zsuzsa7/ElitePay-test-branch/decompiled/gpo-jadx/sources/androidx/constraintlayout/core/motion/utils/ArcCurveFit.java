package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes.dex */
public class ArcCurveFit extends CurveFit {
    public static final int ARC_START_FLIP = 3;
    public static final int ARC_START_HORIZONTAL = 2;
    public static final int ARC_START_LINEAR = 0;
    public static final int ARC_START_VERTICAL = 1;
    private static final int START_HORIZONTAL = 2;
    private static final int START_LINEAR = 3;
    private static final int START_VERTICAL = 1;
    Arc[] mArcs;
    private boolean mExtrapolate;
    private final double[] mTime;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public void getPos(double r11, double[] r13) {
        /*
            Method dump skipped, instruction units count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.ArcCurveFit.getPos(double, double[]):void");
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
    public void getPos(double r11, float[] r13) {
        /*
            Method dump skipped, instruction units count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.ArcCurveFit.getPos(double, float[]):void");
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
    public void getSlope(double r6, double[] r8) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc[] r0 = r5.mArcs
            r1 = 0
            r0 = r0[r1]
            double r2 = r0.mTime1
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            r2 = 1
            if (r0 >= 0) goto L18
            androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc[] r6 = r5.mArcs
            r6 = r6[r1]
            double r6 = r6.mTime1
            goto L2c
        L18:
            androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc[] r0 = r5.mArcs
            int r3 = r0.length
            int r3 = r3 - r2
            r0 = r0[r3]
            double r3 = r0.mTime2
            int r0 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r0 <= 0) goto L2c
            androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc[] r6 = r5.mArcs
            int r7 = r6.length
            int r7 = r7 - r2
            r6 = r6[r7]
            double r6 = r6.mTime2
        L2c:
            r0 = r1
        L2d:
            androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc[] r3 = r5.mArcs
            int r4 = r3.length
            if (r0 >= r4) goto L76
            r3 = r3[r0]
            double r3 = r3.mTime2
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 > 0) goto L73
            androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc[] r3 = r5.mArcs
            r3 = r3[r0]
            boolean r3 = r3.linear
            if (r3 == 0) goto L57
            androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc[] r3 = r5.mArcs
            r3 = r3[r0]
            double r3 = r3.getLinearDX(r6)
            r8[r1] = r3
            androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc[] r1 = r5.mArcs
            r0 = r1[r0]
            double r6 = r0.getLinearDY(r6)
            r8[r2] = r6
            return
        L57:
            androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc[] r3 = r5.mArcs
            r3 = r3[r0]
            r3.setPoint(r6)
            androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc[] r6 = r5.mArcs
            r6 = r6[r0]
            double r6 = r6.getDX()
            r8[r1] = r6
            androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc[] r6 = r5.mArcs
            r6 = r6[r0]
            double r6 = r6.getDY()
            r8[r2] = r6
            return
        L73:
            int r0 = r0 + 1
            goto L2d
        L76:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.ArcCurveFit.getSlope(double, double[]):void");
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
    public double getPos(double r7, int r9) {
        /*
            Method dump skipped, instruction units count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.ArcCurveFit.getPos(double, int):double");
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
    public double getSlope(double r5, int r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc[] r0 = r4.mArcs
            r1 = 0
            r0 = r0[r1]
            double r2 = r0.mTime1
            int r0 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r0 >= 0) goto L16
            androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc[] r5 = r4.mArcs
            r5 = r5[r1]
            double r5 = r5.mTime1
        L16:
            androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc[] r0 = r4.mArcs
            int r2 = r0.length
            int r2 = r2 + (-1)
            r0 = r0[r2]
            double r2 = r0.mTime2
            int r0 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r0 <= 0) goto L2c
            androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc[] r5 = r4.mArcs
            int r6 = r5.length
            int r6 = r6 + (-1)
            r5 = r5[r6]
            double r5 = r5.mTime2
        L2c:
            androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc[] r0 = r4.mArcs
            int r2 = r0.length
            if (r1 >= r2) goto L73
            r0 = r0[r1]
            double r2 = r0.mTime2
            int r0 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r0 > 0) goto L70
            androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc[] r0 = r4.mArcs
            r0 = r0[r1]
            boolean r0 = r0.linear
            if (r0 == 0) goto L55
            if (r7 != 0) goto L4c
            androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc[] r7 = r4.mArcs
            r7 = r7[r1]
            double r5 = r7.getLinearDX(r5)
            return r5
        L4c:
            androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc[] r7 = r4.mArcs
            r7 = r7[r1]
            double r5 = r7.getLinearDY(r5)
            return r5
        L55:
            androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc[] r0 = r4.mArcs
            r0 = r0[r1]
            r0.setPoint(r5)
            if (r7 != 0) goto L67
            androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc[] r5 = r4.mArcs
            r5 = r5[r1]
            double r5 = r5.getDX()
            return r5
        L67:
            androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc[] r5 = r4.mArcs
            r5 = r5[r1]
            double r5 = r5.getDY()
            return r5
        L70:
            int r1 = r1 + 1
            goto L2c
        L73:
            r5 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.ArcCurveFit.getSlope(double, int):double");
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
            double[] r0 = r1.mTime
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.ArcCurveFit.getTimePoints():double[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ArcCurveFit(int[] r25, double[] r26, double[][] r27) {
        /*
            r24 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r24
            r1 = r26
            r24.<init>()
            r2 = 1
            r0.mExtrapolate = r2
            r0.mTime = r1
            int r3 = r1.length
            int r3 = r3 - r2
            androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc[] r3 = new androidx.constraintlayout.core.motion.utils.ArcCurveFit.Arc[r3]
            r0.mArcs = r3
            r3 = 0
            r5 = r2
            r6 = r5
            r4 = r3
        L1b:
            androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc[] r7 = r0.mArcs
            int r8 = r7.length
            if (r4 >= r8) goto L54
            r8 = r25[r4]
            r9 = 3
            if (r8 == 0) goto L34
            if (r8 == r2) goto L31
            r10 = 2
            if (r8 == r10) goto L2f
            if (r8 == r9) goto L2d
            goto L35
        L2d:
            if (r5 != r2) goto L31
        L2f:
            r5 = r10
            goto L32
        L31:
            r5 = r2
        L32:
            r6 = r5
            goto L35
        L34:
            r6 = r9
        L35:
            androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc r22 = new androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc
            r10 = r1[r4]
            int r23 = r4 + 1
            r12 = r1[r23]
            r8 = r27[r4]
            r14 = r8[r3]
            r16 = r8[r2]
            r8 = r27[r23]
            r18 = r8[r3]
            r20 = r8[r2]
            r8 = r22
            r9 = r6
            r8.<init>(r9, r10, r12, r14, r16, r18, r20)
            r7[r4] = r22
            r4 = r23
            goto L1b
        L54:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.ArcCurveFit.<init>(int[], double[], double[][]):void");
    }

    private static class Arc {
        private static final double EPSILON = 0.001d;
        private static final String TAG = "Arc";
        private static double[] ourPercent;
        boolean linear;
        double mArcDistance;
        double mArcVelocity;
        double mEllipseA;
        double mEllipseB;
        double mEllipseCenterX;
        double mEllipseCenterY;
        double[] mLut;
        double mOneOverDeltaTime;
        double mTime1;
        double mTime2;
        double mTmpCosAngle;
        double mTmpSinAngle;
        boolean mVertical;
        double mX1;
        double mX2;
        double mY1;
        double mY2;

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
                r0 = 91
                double[] r0 = new double[r0]
                androidx.constraintlayout.core.motion.utils.ArcCurveFit.Arc.ourPercent = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.ArcCurveFit.Arc.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Arc(int r21, double r22, double r24, double r26, double r28, double r30, double r32) {
            /*
                r20 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r9 = r20
                r0 = r21
                r1 = r22
                r3 = r24
                r5 = r26
                r7 = r28
                r10 = r30
                r12 = r32
                r20.<init>()
                r14 = 0
                r9.linear = r14
                r15 = 1
                if (r0 != r15) goto L1f
                r14 = r15
            L1f:
                r9.mVertical = r14
                r9.mTime1 = r1
                r9.mTime2 = r3
                r16 = 4607182418800017408(0x3ff0000000000000, double:1.0)
                double r1 = r3 - r1
                double r1 = r16 / r1
                r9.mOneOverDeltaTime = r1
                r1 = 3
                if (r1 != r0) goto L32
                r9.linear = r15
            L32:
                double r0 = r10 - r5
                double r2 = r12 - r7
                boolean r4 = r9.linear
                if (r4 != 0) goto L8d
                double r16 = java.lang.Math.abs(r0)
                r18 = 4562254508917369340(0x3f50624dd2f1a9fc, double:0.001)
                int r4 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
                if (r4 < 0) goto L8d
                double r16 = java.lang.Math.abs(r2)
                int r4 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
                if (r4 >= 0) goto L50
                goto L8d
            L50:
                r4 = 101(0x65, float:1.42E-43)
                double[] r4 = new double[r4]
                r9.mLut = r4
                boolean r4 = r9.mVertical
                if (r4 == 0) goto L5c
                r14 = -1
                goto L5d
            L5c:
                r14 = r15
            L5d:
                double r12 = (double) r14
                double r0 = r0 * r12
                r9.mEllipseA = r0
                if (r4 == 0) goto L64
                goto L65
            L64:
                r15 = -1
            L65:
                double r0 = (double) r15
                double r2 = r2 * r0
                r9.mEllipseB = r2
                if (r4 == 0) goto L6d
                r0 = r10
                goto L6e
            L6d:
                r0 = r5
            L6e:
                r9.mEllipseCenterX = r0
                if (r4 == 0) goto L74
                r0 = r7
                goto L76
            L74:
                r0 = r32
            L76:
                r9.mEllipseCenterY = r0
                r0 = r20
                r1 = r26
                r3 = r28
                r5 = r30
                r7 = r32
                r0.buildTable(r1, r3, r5, r7)
                double r0 = r9.mArcDistance
                double r2 = r9.mOneOverDeltaTime
                double r0 = r0 * r2
                r9.mArcVelocity = r0
                return
            L8d:
                r9.linear = r15
                r9.mX1 = r5
                r9.mX2 = r10
                r9.mY1 = r7
                r4 = r32
                r9.mY2 = r4
                double r4 = java.lang.Math.hypot(r2, r0)
                r9.mArcDistance = r4
                double r6 = r9.mOneOverDeltaTime
                double r4 = r4 * r6
                r9.mArcVelocity = r4
                double r4 = r9.mTime2
                double r6 = r9.mTime1
                double r10 = r4 - r6
                double r0 = r0 / r10
                r9.mEllipseCenterX = r0
                double r4 = r4 - r6
                double r2 = r2 / r4
                r9.mEllipseCenterY = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.ArcCurveFit.Arc.<init>(int, double, double, double, double, double, double):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void setPoint(double r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r2.mVertical
                if (r0 == 0) goto Ld
                double r0 = r2.mTime2
                double r0 = r0 - r3
                goto L11
            Ld:
                double r0 = r2.mTime1
                double r0 = r3 - r0
            L11:
                double r3 = r2.mOneOverDeltaTime
                double r0 = r0 * r3
                r3 = 4609753056924675352(0x3ff921fb54442d18, double:1.5707963267948966)
                double r0 = r2.lookup(r0)
                double r0 = r0 * r3
                double r3 = java.lang.Math.sin(r0)
                r2.mTmpSinAngle = r3
                double r3 = java.lang.Math.cos(r0)
                r2.mTmpCosAngle = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.ArcCurveFit.Arc.setPoint(double):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        double getX() {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                double r0 = r6.mEllipseCenterX
                double r2 = r6.mEllipseA
                double r4 = r6.mTmpSinAngle
                double r2 = r2 * r4
                double r0 = r0 + r2
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.ArcCurveFit.Arc.getX():double");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        double getY() {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                double r0 = r6.mEllipseCenterY
                double r2 = r6.mEllipseB
                double r4 = r6.mTmpCosAngle
                double r2 = r2 * r4
                double r0 = r0 + r2
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.ArcCurveFit.Arc.getY():double");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        double getDX() {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                double r0 = r6.mEllipseA
                double r2 = r6.mTmpCosAngle
                double r0 = r0 * r2
                double r2 = r6.mEllipseB
                double r2 = -r2
                double r4 = r6.mTmpSinAngle
                double r2 = r2 * r4
                double r4 = r6.mArcVelocity
                double r2 = java.lang.Math.hypot(r0, r2)
                double r4 = r4 / r2
                boolean r2 = r6.mVertical
                if (r2 == 0) goto L1c
                double r0 = -r0
            L1c:
                double r0 = r0 * r4
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.ArcCurveFit.Arc.getDX():double");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        double getDY() {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                double r0 = r6.mEllipseA
                double r2 = r6.mTmpCosAngle
                double r0 = r0 * r2
                double r2 = r6.mEllipseB
                double r2 = -r2
                double r4 = r6.mTmpSinAngle
                double r2 = r2 * r4
                double r4 = r6.mArcVelocity
                double r0 = java.lang.Math.hypot(r0, r2)
                double r4 = r4 / r0
                boolean r0 = r6.mVertical
                if (r0 == 0) goto L1e
                double r0 = -r2
                double r0 = r0 * r4
                goto L20
            L1e:
                double r0 = r2 * r4
            L20:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.ArcCurveFit.Arc.getDY():double");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public double getLinearX(double r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                double r0 = r4.mTime1
                double r5 = r5 - r0
                double r0 = r4.mOneOverDeltaTime
                double r5 = r5 * r0
                double r0 = r4.mX1
                double r2 = r4.mX2
                double r2 = r2 - r0
                double r5 = r5 * r2
                double r0 = r0 + r5
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.ArcCurveFit.Arc.getLinearX(double):double");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public double getLinearY(double r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                double r0 = r4.mTime1
                double r5 = r5 - r0
                double r0 = r4.mOneOverDeltaTime
                double r5 = r5 * r0
                double r0 = r4.mY1
                double r2 = r4.mY2
                double r2 = r2 - r0
                double r5 = r5 * r2
                double r0 = r0 + r5
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.ArcCurveFit.Arc.getLinearY(double):double");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public double getLinearDX(double r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                double r2 = r1.mEllipseCenterX
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.ArcCurveFit.Arc.getLinearDX(double):double");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public double getLinearDY(double r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                double r2 = r1.mEllipseCenterY
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.ArcCurveFit.Arc.getLinearDY(double):double");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        double lookup(double r7) {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                int r2 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
                if (r2 > 0) goto Lc
                return r0
            Lc:
                r0 = 4607182418800017408(0x3ff0000000000000, double:1.0)
                int r2 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
                if (r2 < 0) goto L13
                return r0
            L13:
                double[] r0 = r6.mLut
                int r1 = r0.length
                int r1 = r1 + (-1)
                double r1 = (double) r1
                double r7 = r7 * r1
                int r1 = (int) r7
                double r2 = (double) r1
                double r7 = r7 - r2
                r2 = r0[r1]
                int r1 = r1 + 1
                r4 = r0[r1]
                double r4 = r4 - r2
                double r7 = r7 * r4
                double r2 = r2 + r7
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.ArcCurveFit.Arc.lookup(double):double");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void buildTable(double r21, double r23, double r25, double r27) {
            /*
                r20 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = r20
                double r1 = r25 - r21
                double r3 = r23 - r27
                r8 = 0
                r9 = 0
                r11 = 0
                r13 = 0
            L12:
                double[] r15 = androidx.constraintlayout.core.motion.utils.ArcCurveFit.Arc.ourPercent
                int r7 = r15.length
                if (r8 >= r7) goto L52
                r16 = 4636033603912859648(0x4056800000000000, double:90.0)
                double r5 = (double) r8
                double r5 = r5 * r16
                int r7 = r15.length
                int r7 = r7 + (-1)
                r24 = r9
                double r9 = (double) r7
                double r5 = r5 / r9
                double r5 = java.lang.Math.toRadians(r5)
                double r9 = java.lang.Math.sin(r5)
                double r5 = java.lang.Math.cos(r5)
                double r9 = r9 * r1
                double r5 = r5 * r3
                if (r8 <= 0) goto L46
                double r11 = r9 - r11
                double r13 = r5 - r13
                double r11 = java.lang.Math.hypot(r11, r13)
                r13 = r24
                double r11 = r11 + r13
                double[] r7 = androidx.constraintlayout.core.motion.utils.ArcCurveFit.Arc.ourPercent
                r7[r8] = r11
                goto L49
            L46:
                r13 = r24
                r11 = r13
            L49:
                int r8 = r8 + 1
                r13 = r5
                r18 = r9
                r9 = r11
                r11 = r18
                goto L12
            L52:
                r13 = r9
                r0.mArcDistance = r13
                r1 = 0
            L56:
                double[] r2 = androidx.constraintlayout.core.motion.utils.ArcCurveFit.Arc.ourPercent
                int r3 = r2.length
                if (r1 >= r3) goto L63
                r3 = r2[r1]
                double r3 = r3 / r13
                r2[r1] = r3
                int r1 = r1 + 1
                goto L56
            L63:
                r7 = 0
            L64:
                double[] r1 = r0.mLut
                int r2 = r1.length
                if (r7 >= r2) goto Lae
                double r2 = (double) r7
                int r1 = r1.length
                int r1 = r1 + (-1)
                double r4 = (double) r1
                double r2 = r2 / r4
                double[] r1 = androidx.constraintlayout.core.motion.utils.ArcCurveFit.Arc.ourPercent
                int r1 = java.util.Arrays.binarySearch(r1, r2)
                if (r1 < 0) goto L86
                double[] r2 = r0.mLut
                double r3 = (double) r1
                double[] r1 = androidx.constraintlayout.core.motion.utils.ArcCurveFit.Arc.ourPercent
                int r1 = r1.length
                int r1 = r1 + (-1)
                double r5 = (double) r1
                double r3 = r3 / r5
                r2[r7] = r3
                r4 = 0
                goto Lab
            L86:
                r4 = -1
                if (r1 != r4) goto L90
                double[] r1 = r0.mLut
                r4 = 0
                r1[r7] = r4
                goto Lab
            L90:
                r4 = 0
                int r1 = -r1
                int r6 = r1 + (-2)
                int r1 = r1 + (-1)
                double r8 = (double) r6
                double[] r10 = androidx.constraintlayout.core.motion.utils.ArcCurveFit.Arc.ourPercent
                r11 = r10[r6]
                double r2 = r2 - r11
                r13 = r10[r1]
                double r13 = r13 - r11
                double r2 = r2 / r13
                double r8 = r8 + r2
                int r1 = r10.length
                int r1 = r1 + (-1)
                double r1 = (double) r1
                double r8 = r8 / r1
                double[] r1 = r0.mLut
                r1[r7] = r8
            Lab:
                int r7 = r7 + 1
                goto L64
            Lae:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.ArcCurveFit.Arc.buildTable(double, double, double, double):void");
        }
    }
}
