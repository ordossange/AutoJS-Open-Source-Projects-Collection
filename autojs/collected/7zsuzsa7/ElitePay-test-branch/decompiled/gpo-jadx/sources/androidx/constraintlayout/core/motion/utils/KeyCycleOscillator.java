package androidx.constraintlayout.core.motion.utils;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class KeyCycleOscillator {
    private static final String TAG = "KeyCycleOscillator";
    private CurveFit mCurveFit;
    private CycleOscillator mCycleOscillator;
    private String mType;
    public int mVariesBy;
    ArrayList<WavePoint> mWavePoints;
    private int mWaveShape;
    private String mWaveString;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void setCustom(java.lang.Object r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.setCustom(java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setProperty(androidx.constraintlayout.core.motion.MotionWidget r2, float r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.setProperty(androidx.constraintlayout.core.motion.MotionWidget, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public KeyCycleOscillator() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            r0 = 0
            r2.mWaveShape = r0
            r1 = 0
            r2.mWaveString = r1
            r2.mVariesBy = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.mWavePoints = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.constraintlayout.core.motion.utils.KeyCycleOscillator makeWidgetCycle(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "pathRotate"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L13
            androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$PathRotateSet r0 = new androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$PathRotateSet
            r0.<init>(r1)
            return r0
        L13:
            androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CoreSpline r0 = new androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CoreSpline
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.makeWidgetCycle(java.lang.String):androidx.constraintlayout.core.motion.utils.KeyCycleOscillator");
    }

    private static class CoreSpline extends KeyCycleOscillator {
        String type;
        int typeId;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public CoreSpline(java.lang.String r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.type = r2
                int r2 = androidx.constraintlayout.core.motion.utils.TypedValues.CycleType.getId(r2)
                r1.typeId = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.CoreSpline.<init>(java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.constraintlayout.core.motion.utils.KeyCycleOscillator
        public void setProperty(androidx.constraintlayout.core.motion.MotionWidget r2, float r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.typeId
                float r3 = r1.get(r3)
                r2.setValue(r0, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.CoreSpline.setProperty(androidx.constraintlayout.core.motion.MotionWidget, float):void");
        }
    }

    public static class PathRotateSet extends KeyCycleOscillator {
        String type;
        int typeId;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public PathRotateSet(java.lang.String r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.type = r2
                int r2 = androidx.constraintlayout.core.motion.utils.TypedValues.CycleType.getId(r2)
                r1.typeId = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.PathRotateSet.<init>(java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.constraintlayout.core.motion.utils.KeyCycleOscillator
        public void setProperty(androidx.constraintlayout.core.motion.MotionWidget r2, float r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.typeId
                float r3 = r1.get(r3)
                r2.setValue(r0, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.PathRotateSet.setProperty(androidx.constraintlayout.core.motion.MotionWidget, float):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void setPathRotate(androidx.constraintlayout.core.motion.MotionWidget r2, float r3, double r4, double r6) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                float r3 = r1.get(r3)
                double r4 = java.lang.Math.atan2(r6, r4)
                double r4 = java.lang.Math.toDegrees(r4)
                float r4 = (float) r4
                float r3 = r3 + r4
                r2.setRotationZ(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.PathRotateSet.setPathRotate(androidx.constraintlayout.core.motion.MotionWidget, float, double, double):void");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean variesByPath() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.mVariesBy
            r1 = 1
            if (r0 != r1) goto Lb
            goto Lc
        Lb:
            r1 = 0
        Lc:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.variesByPath():boolean");
    }

    static class WavePoint {
        float mOffset;
        float mPeriod;
        float mPhase;
        int mPosition;
        float mValue;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public WavePoint(int r2, float r3, float r4, float r5, float r6) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.mPosition = r2
                r1.mValue = r6
                r1.mOffset = r4
                r1.mPeriod = r3
                r1.mPhase = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.WavePoint.<init>(int, float, float, float, float):void");
        }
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
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r5.mType
            java.text.DecimalFormat r1 = new java.text.DecimalFormat
            java.lang.String r2 = "##.##"
            r1.<init>(r2)
            java.util.ArrayList<androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$WavePoint> r2 = r5.mWavePoints
            java.util.Iterator r2 = r2.iterator()
        L14:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L51
            java.lang.Object r3 = r2.next()
            androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$WavePoint r3 = (androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.WavePoint) r3
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.StringBuilder r0 = r4.append(r0)
            java.lang.String r4 = "["
            java.lang.StringBuilder r0 = r0.append(r4)
            int r4 = r3.mPosition
            java.lang.StringBuilder r0 = r0.append(r4)
            java.lang.String r4 = " , "
            java.lang.StringBuilder r0 = r0.append(r4)
            float r3 = r3.mValue
            double r3 = (double) r3
            java.lang.String r3 = r1.format(r3)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r3 = "] "
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r0 = r0.toString()
            goto L14
        L51:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.toString():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setType(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mType = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.setType(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float get(float r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator r0 = r2.mCycleOscillator
            double r0 = r0.getValues(r3)
            float r3 = (float) r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.get(float):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getSlope(float r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator r0 = r2.mCycleOscillator
            double r0 = r0.getSlope(r3)
            float r3 = (float) r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.getSlope(float):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.constraintlayout.core.motion.utils.CurveFit getCurveFit() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.motion.utils.CurveFit r0 = r1.mCurveFit
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.getCurveFit():androidx.constraintlayout.core.motion.utils.CurveFit");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setPoint(int r11, int r12, java.lang.String r13, int r14, float r15, float r16, float r17, float r18, java.lang.Object r19) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r10
            r1 = r14
            java.util.ArrayList<androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$WavePoint> r2 = r0.mWavePoints
            androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$WavePoint r9 = new androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$WavePoint
            r3 = r9
            r4 = r11
            r5 = r15
            r6 = r16
            r7 = r17
            r8 = r18
            r3.<init>(r4, r5, r6, r7, r8)
            r2.add(r9)
            r2 = -1
            if (r1 == r2) goto L1f
            r0.mVariesBy = r1
        L1f:
            r1 = r12
            r0.mWaveShape = r1
            r1 = r19
            r10.setCustom(r1)
            r1 = r13
            r0.mWaveString = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.setPoint(int, int, java.lang.String, int, float, float, float, float, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setPoint(int r11, int r12, java.lang.String r13, int r14, float r15, float r16, float r17, float r18) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r10
            r1 = r14
            java.util.ArrayList<androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$WavePoint> r2 = r0.mWavePoints
            androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$WavePoint r9 = new androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$WavePoint
            r3 = r9
            r4 = r11
            r5 = r15
            r6 = r16
            r7 = r17
            r8 = r18
            r3.<init>(r4, r5, r6, r7, r8)
            r2.add(r9)
            r2 = -1
            if (r1 == r2) goto L1f
            r0.mVariesBy = r1
        L1f:
            r1 = r12
            r0.mWaveShape = r1
            r1 = r13
            r0.mWaveString = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.setPoint(int, int, java.lang.String, int, float, float, float, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setup(float r15) {
        /*
            r14 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$WavePoint> r0 = r14.mWavePoints
            int r0 = r0.size()
            if (r0 != 0) goto Le
            return
        Le:
            java.util.ArrayList<androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$WavePoint> r1 = r14.mWavePoints
            androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$1 r2 = new androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$1
            r2.<init>(r14)
            java.util.Collections.sort(r1, r2)
            double[] r1 = new double[r0]
            r2 = 2
            int[] r3 = new int[r2]
            r4 = 1
            r5 = 3
            r3[r4] = r5
            r5 = 0
            r3[r5] = r0
            java.lang.Class r6 = java.lang.Double.TYPE
            java.lang.Object r3 = java.lang.reflect.Array.newInstance(r6, r3)
            double[][] r3 = (double[][]) r3
            androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator r6 = new androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator
            int r7 = r14.mWaveShape
            java.lang.String r8 = r14.mWaveString
            int r9 = r14.mVariesBy
            r6.<init>(r7, r8, r9, r0)
            r14.mCycleOscillator = r6
            java.util.ArrayList<androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$WavePoint> r0 = r14.mWavePoints
            java.util.Iterator r0 = r0.iterator()
            r13 = r5
        L40:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L7f
            java.lang.Object r6 = r0.next()
            androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$WavePoint r6 = (androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.WavePoint) r6
            float r7 = r6.mPeriod
            double r7 = (double) r7
            r9 = 4576918229304087675(0x3f847ae147ae147b, double:0.01)
            double r7 = r7 * r9
            r1[r13] = r7
            r7 = r3[r13]
            float r8 = r6.mValue
            double r8 = (double) r8
            r7[r5] = r8
            r7 = r3[r13]
            float r8 = r6.mOffset
            double r8 = (double) r8
            r7[r4] = r8
            r7 = r3[r13]
            float r8 = r6.mPhase
            double r8 = (double) r8
            r7[r2] = r8
            androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator r7 = r14.mCycleOscillator
            int r8 = r6.mPosition
            float r9 = r6.mPeriod
            float r10 = r6.mOffset
            float r11 = r6.mPhase
            float r12 = r6.mValue
            r6 = r7
            r7 = r13
            r6.setPoint(r7, r8, r9, r10, r11, r12)
            int r13 = r13 + r4
            goto L40
        L7f:
            androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator r0 = r14.mCycleOscillator
            r0.setup(r15)
            androidx.constraintlayout.core.motion.utils.CurveFit r15 = androidx.constraintlayout.core.motion.utils.CurveFit.get(r5, r1, r3)
            r14.mCurveFit = r15
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.setup(float):void");
    }

    private static class IntDoubleSort {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private IntDoubleSort() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.IntDoubleSort.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void sort(int[] r7, float[] r8, int r9, int r10) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r7.length
                int r0 = r0 + 10
                int[] r0 = new int[r0]
                r1 = 0
                r0[r1] = r10
                r10 = 1
                r0[r10] = r9
                r9 = 2
            L11:
                if (r9 <= 0) goto L35
                int r1 = r9 + (-1)
                r1 = r0[r1]
                int r2 = r9 + (-2)
                r3 = r0[r2]
                if (r1 >= r3) goto L33
                int r4 = partition(r7, r8, r1, r3)
                int r5 = r9 + (-1)
                int r6 = r4 + (-1)
                r0[r2] = r6
                r0[r5] = r1
                int r1 = r9 + 1
                r0[r9] = r3
                int r9 = r9 + 2
                int r4 = r4 + r10
                r0[r1] = r4
                goto L11
            L33:
                r9 = r2
                goto L11
            L35:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.IntDoubleSort.sort(int[], float[], int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static int partition(int[] r3, float[] r4, int r5, int r6) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = r3[r6]
                r1 = r5
            L8:
                if (r5 >= r6) goto L16
                r2 = r3[r5]
                if (r2 > r0) goto L13
                swap(r3, r4, r1, r5)
                int r1 = r1 + 1
            L13:
                int r5 = r5 + 1
                goto L8
            L16:
                swap(r3, r4, r1, r6)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.IntDoubleSort.partition(int[], float[], int, int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static void swap(int[] r2, float[] r3, int r4, int r5) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = r2[r4]
                r1 = r2[r5]
                r2[r4] = r1
                r2[r5] = r0
                r2 = r3[r4]
                r0 = r3[r5]
                r3[r4] = r0
                r3[r5] = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.IntDoubleSort.swap(int[], float[], int, int):void");
        }
    }

    private static class IntFloatFloatSort {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private IntFloatFloatSort() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.IntFloatFloatSort.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void sort(int[] r7, float[] r8, float[] r9, int r10, int r11) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r7.length
                int r0 = r0 + 10
                int[] r0 = new int[r0]
                r1 = 0
                r0[r1] = r11
                r11 = 1
                r0[r11] = r10
                r10 = 2
            L11:
                if (r10 <= 0) goto L35
                int r1 = r10 + (-1)
                r1 = r0[r1]
                int r2 = r10 + (-2)
                r3 = r0[r2]
                if (r1 >= r3) goto L33
                int r4 = partition(r7, r8, r9, r1, r3)
                int r5 = r10 + (-1)
                int r6 = r4 + (-1)
                r0[r2] = r6
                r0[r5] = r1
                int r1 = r10 + 1
                r0[r10] = r3
                int r10 = r10 + 2
                int r4 = r4 + r11
                r0[r1] = r4
                goto L11
            L33:
                r10 = r2
                goto L11
            L35:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.IntFloatFloatSort.sort(int[], float[], float[], int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static int partition(int[] r3, float[] r4, float[] r5, int r6, int r7) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = r3[r7]
                r1 = r6
            L8:
                if (r6 >= r7) goto L16
                r2 = r3[r6]
                if (r2 > r0) goto L13
                swap(r3, r4, r5, r1, r6)
                int r1 = r1 + 1
            L13:
                int r6 = r6 + 1
                goto L8
            L16:
                swap(r3, r4, r5, r1, r7)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.IntFloatFloatSort.partition(int[], float[], float[], int, int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static void swap(int[] r2, float[] r3, float[] r4, int r5, int r6) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = r2[r5]
                r1 = r2[r6]
                r2[r5] = r1
                r2[r6] = r0
                r2 = r3[r5]
                r0 = r3[r6]
                r3[r5] = r0
                r3[r6] = r2
                r2 = r4[r5]
                r3 = r4[r6]
                r4[r5] = r3
                r4[r6] = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.IntFloatFloatSort.swap(int[], float[], float[], int, int):void");
        }
    }

    static class CycleOscillator {
        private static final String TAG = "CycleOscillator";
        static final int UNSET = -1;
        private final int OFFST;
        private final int PHASE;
        private final int VALUE;
        CurveFit mCurveFit;
        float[] mOffset;
        Oscillator mOscillator;
        float mPathLength;
        float[] mPeriod;
        float[] mPhase;
        double[] mPosition;
        float[] mScale;
        double[] mSplineSlopeCache;
        double[] mSplineValueCache;
        float[] mValues;
        private final int mVariesBy;
        int mWaveShape;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        CycleOscillator(int r3, java.lang.String r4, int r5, int r6) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2.<init>()
                androidx.constraintlayout.core.motion.utils.Oscillator r0 = new androidx.constraintlayout.core.motion.utils.Oscillator
                r0.<init>()
                r2.mOscillator = r0
                r1 = 0
                r2.OFFST = r1
                r1 = 1
                r2.PHASE = r1
                r1 = 2
                r2.VALUE = r1
                r2.mWaveShape = r3
                r2.mVariesBy = r5
                r0.setType(r3, r4)
                float[] r3 = new float[r6]
                r2.mValues = r3
                double[] r3 = new double[r6]
                r2.mPosition = r3
                float[] r3 = new float[r6]
                r2.mPeriod = r3
                float[] r3 = new float[r6]
                r2.mOffset = r3
                float[] r3 = new float[r6]
                r2.mPhase = r3
                float[] r3 = new float[r6]
                r2.mScale = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.CycleOscillator.<init>(int, java.lang.String, int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public double getValues(float r10) {
            /*
                r9 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.constraintlayout.core.motion.utils.CurveFit r0 = r9.mCurveFit
                r1 = 2
                r2 = 1
                r3 = 0
                if (r0 == 0) goto L13
                double r4 = (double) r10
                double[] r6 = r9.mSplineValueCache
                r0.getPos(r4, r6)
                goto L2a
            L13:
                double[] r0 = r9.mSplineValueCache
                float[] r4 = r9.mOffset
                r4 = r4[r3]
                double r4 = (double) r4
                r0[r3] = r4
                float[] r4 = r9.mPhase
                r4 = r4[r3]
                double r4 = (double) r4
                r0[r2] = r4
                float[] r4 = r9.mValues
                r4 = r4[r3]
                double r4 = (double) r4
                r0[r1] = r4
            L2a:
                double[] r0 = r9.mSplineValueCache
                r3 = r0[r3]
                r5 = r0[r2]
                androidx.constraintlayout.core.motion.utils.Oscillator r0 = r9.mOscillator
                double r7 = (double) r10
                double r5 = r0.getValue(r7, r5)
                double[] r10 = r9.mSplineValueCache
                r0 = r10[r1]
                double r5 = r5 * r0
                double r3 = r3 + r5
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.CycleOscillator.getValues(float):double");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public double getLastPhase() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                double[] r0 = r3.mSplineValueCache
                r1 = 1
                r1 = r0[r1]
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.CycleOscillator.getLastPhase():double");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public double getSlope(float r14) {
            /*
                r13 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.constraintlayout.core.motion.utils.CurveFit r0 = r13.mCurveFit
                r1 = 0
                r2 = 2
                r3 = 1
                if (r0 == 0) goto L1a
                double r4 = (double) r14
                double[] r6 = r13.mSplineSlopeCache
                r0.getSlope(r4, r6)
                androidx.constraintlayout.core.motion.utils.CurveFit r0 = r13.mCurveFit
                double[] r6 = r13.mSplineValueCache
                r0.getPos(r4, r6)
                goto L24
            L1a:
                double[] r0 = r13.mSplineSlopeCache
                r4 = 0
                r0[r1] = r4
                r0[r3] = r4
                r0[r2] = r4
            L24:
                androidx.constraintlayout.core.motion.utils.Oscillator r0 = r13.mOscillator
                double r5 = (double) r14
                double[] r14 = r13.mSplineValueCache
                r7 = r14[r3]
                double r11 = r0.getValue(r5, r7)
                androidx.constraintlayout.core.motion.utils.Oscillator r4 = r13.mOscillator
                double[] r14 = r13.mSplineValueCache
                r7 = r14[r3]
                double[] r14 = r13.mSplineSlopeCache
                r9 = r14[r3]
                double r3 = r4.getSlope(r5, r7, r9)
                double[] r14 = r13.mSplineSlopeCache
                r0 = r14[r1]
                r5 = r14[r2]
                double r11 = r11 * r5
                double r0 = r0 + r11
                double[] r14 = r13.mSplineValueCache
                r5 = r14[r2]
                double r3 = r3 * r5
                double r0 = r0 + r3
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.CycleOscillator.getSlope(float):double");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void setPoint(int r6, int r7, float r8, float r9, float r10, float r11) {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                double[] r0 = r5.mPosition
                double r1 = (double) r7
                r3 = 4636737291354636288(0x4059000000000000, double:100.0)
                double r1 = r1 / r3
                r0[r6] = r1
                float[] r7 = r5.mPeriod
                r7[r6] = r8
                float[] r7 = r5.mOffset
                r7[r6] = r9
                float[] r7 = r5.mPhase
                r7[r6] = r10
                float[] r7 = r5.mValues
                r7[r6] = r11
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.CycleOscillator.setPoint(int, int, float, float, float, float):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void setup(float r10) {
            /*
                r9 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r9.mPathLength = r10
                double[] r10 = r9.mPosition
                int r10 = r10.length
                r0 = 2
                int[] r1 = new int[r0]
                r2 = 1
                r3 = 3
                r1[r2] = r3
                r3 = 0
                r1[r3] = r10
                java.lang.Class r10 = java.lang.Double.TYPE
                java.lang.Object r10 = java.lang.reflect.Array.newInstance(r10, r1)
                double[][] r10 = (double[][]) r10
                float[] r1 = r9.mValues
                int r4 = r1.length
                int r4 = r4 + r0
                double[] r4 = new double[r4]
                r9.mSplineValueCache = r4
                int r1 = r1.length
                int r1 = r1 + r0
                double[] r1 = new double[r1]
                r9.mSplineSlopeCache = r1
                double[] r1 = r9.mPosition
                r4 = r1[r3]
                r6 = 0
                int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r1 <= 0) goto L3d
                androidx.constraintlayout.core.motion.utils.Oscillator r1 = r9.mOscillator
                float[] r4 = r9.mPeriod
                r4 = r4[r3]
                r1.addPoint(r6, r4)
            L3d:
                double[] r1 = r9.mPosition
                int r4 = r1.length
                int r4 = r4 - r2
                r5 = r1[r4]
                r7 = 4607182418800017408(0x3ff0000000000000, double:1.0)
                int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r1 >= 0) goto L52
                androidx.constraintlayout.core.motion.utils.Oscillator r1 = r9.mOscillator
                float[] r5 = r9.mPeriod
                r4 = r5[r4]
                r1.addPoint(r7, r4)
            L52:
                r1 = r3
            L53:
                int r4 = r10.length
                if (r1 >= r4) goto L7d
                r4 = r10[r1]
                float[] r5 = r9.mOffset
                r5 = r5[r1]
                double r5 = (double) r5
                r4[r3] = r5
                float[] r5 = r9.mPhase
                r5 = r5[r1]
                double r5 = (double) r5
                r4[r2] = r5
                float[] r5 = r9.mValues
                r5 = r5[r1]
                double r5 = (double) r5
                r4[r0] = r5
                androidx.constraintlayout.core.motion.utils.Oscillator r4 = r9.mOscillator
                double[] r5 = r9.mPosition
                r6 = r5[r1]
                float[] r5 = r9.mPeriod
                r5 = r5[r1]
                r4.addPoint(r6, r5)
                int r1 = r1 + 1
                goto L53
            L7d:
                androidx.constraintlayout.core.motion.utils.Oscillator r0 = r9.mOscillator
                r0.normalize()
                double[] r0 = r9.mPosition
                int r1 = r0.length
                if (r1 <= r2) goto L8e
                androidx.constraintlayout.core.motion.utils.CurveFit r10 = androidx.constraintlayout.core.motion.utils.CurveFit.get(r3, r0, r10)
                r9.mCurveFit = r10
                goto L91
            L8e:
                r10 = 0
                r9.mCurveFit = r10
            L91:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.CycleOscillator.setup(float):void");
        }
    }
}
