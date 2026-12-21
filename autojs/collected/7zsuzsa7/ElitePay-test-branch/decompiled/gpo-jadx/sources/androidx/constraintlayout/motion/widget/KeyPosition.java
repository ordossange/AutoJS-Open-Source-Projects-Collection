package androidx.constraintlayout.motion.widget;

import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes.dex */
public class KeyPosition extends KeyPositionBase {
    public static final String DRAWPATH = "drawPath";
    static final int KEY_TYPE = 2;
    static final String NAME = "KeyPosition";
    public static final String PERCENT_HEIGHT = "percentHeight";
    public static final String PERCENT_WIDTH = "percentWidth";
    public static final String PERCENT_X = "percentX";
    public static final String PERCENT_Y = "percentY";
    public static final String SIZE_PERCENT = "sizePercent";
    private static final String TAG = "KeyPosition";
    public static final String TRANSITION_EASING = "transitionEasing";
    public static final int TYPE_CARTESIAN = 0;
    public static final int TYPE_PATH = 1;
    public static final int TYPE_SCREEN = 2;
    float mAltPercentX;
    float mAltPercentY;
    private float mCalculatedPositionX;
    private float mCalculatedPositionY;
    int mDrawPath;
    int mPathMotionArc;
    float mPercentHeight;
    float mPercentWidth;
    float mPercentX;
    float mPercentY;
    int mPositionType;
    String mTransitionEasing;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.motion.widget.Key
    public void addValues(java.util.HashMap<java.lang.String, androidx.constraintlayout.motion.utils.ViewSpline> r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyPosition.addValues(java.util.HashMap):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public KeyPosition() {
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
            r2.mTransitionEasing = r0
            int r0 = androidx.constraintlayout.motion.widget.KeyPosition.UNSET
            r2.mPathMotionArc = r0
            r0 = 0
            r2.mDrawPath = r0
            r1 = 2143289344(0x7fc00000, float:NaN)
            r2.mPercentWidth = r1
            r2.mPercentHeight = r1
            r2.mPercentX = r1
            r2.mPercentY = r1
            r2.mAltPercentX = r1
            r2.mAltPercentY = r1
            r2.mPositionType = r0
            r2.mCalculatedPositionX = r1
            r2.mCalculatedPositionY = r1
            r0 = 2
            r2.mType = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyPosition.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: clone */
    public /* bridge */ /* synthetic */ java.lang.Object mo12clone() throws java.lang.CloneNotSupportedException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.motion.widget.Key r0 = r1.clone()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyPosition.mo12clone():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.motion.widget.Key
    public void load(android.content.Context r2, android.util.AttributeSet r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = androidx.constraintlayout.widget.R.styleable.KeyPosition
            android.content.res.TypedArray r2 = r2.obtainStyledAttributes(r3, r0)
            androidx.constraintlayout.motion.widget.KeyPosition.Loader.access$000(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyPosition.load(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setType(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mPositionType = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyPosition.setType(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.motion.widget.KeyPositionBase
    void calcPosition(int r3, int r4, float r5, float r6, float r7, float r8) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.mPositionType
            r1 = 1
            if (r0 == r1) goto L15
            r1 = 2
            if (r0 == r1) goto L11
            r2.calcCartesianPosition(r5, r6, r7, r8)
            return
        L11:
            r2.calcScreenPosition(r3, r4)
            return
        L15:
            r2.calcPathPosition(r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyPosition.calcPosition(int, int, float, float, float, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void calcScreenPosition(int r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r3 = (float) r3
            float r0 = r2.mPercentX
            float r3 = r3 * r0
            r1 = 0
            float r1 = (float) r1
            float r3 = r3 + r1
            r2.mCalculatedPositionX = r3
            float r3 = (float) r4
            float r3 = r3 * r0
            float r3 = r3 + r1
            r2.mCalculatedPositionY = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyPosition.calcScreenPosition(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void calcPathPosition(float r4, float r5, float r6, float r7) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r6 = r6 - r4
            float r7 = r7 - r5
            float r0 = -r7
            float r1 = r3.mPercentX
            float r2 = r6 * r1
            float r4 = r4 + r2
            float r2 = r3.mPercentY
            float r0 = r0 * r2
            float r4 = r4 + r0
            r3.mCalculatedPositionX = r4
            float r7 = r7 * r1
            float r5 = r5 + r7
            float r6 = r6 * r2
            float r5 = r5 + r6
            r3.mCalculatedPositionY = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyPosition.calcPathPosition(float, float, float, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void calcCartesianPosition(float r6, float r7, float r8, float r9) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r8 = r8 - r6
            float r9 = r9 - r7
            float r0 = r5.mPercentX
            boolean r0 = java.lang.Float.isNaN(r0)
            r1 = 0
            if (r0 == 0) goto L12
            r0 = r1
            goto L14
        L12:
            float r0 = r5.mPercentX
        L14:
            float r2 = r5.mAltPercentY
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 == 0) goto L1e
            r2 = r1
            goto L20
        L1e:
            float r2 = r5.mAltPercentY
        L20:
            float r3 = r5.mPercentY
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 == 0) goto L2a
            r3 = r1
            goto L2c
        L2a:
            float r3 = r5.mPercentY
        L2c:
            float r4 = r5.mAltPercentX
            boolean r4 = java.lang.Float.isNaN(r4)
            if (r4 == 0) goto L35
            goto L37
        L35:
            float r1 = r5.mAltPercentX
        L37:
            float r0 = r0 * r8
            float r6 = r6 + r0
            float r1 = r1 * r9
            float r6 = r6 + r1
            int r6 = (int) r6
            float r6 = (float) r6
            r5.mCalculatedPositionX = r6
            float r8 = r8 * r2
            float r7 = r7 + r8
            float r9 = r9 * r3
            float r7 = r7 + r9
            int r6 = (int) r7
            float r6 = (float) r6
            r5.mCalculatedPositionY = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyPosition.calcCartesianPosition(float, float, float, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.motion.widget.KeyPositionBase
    float getPositionX() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mCalculatedPositionX
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyPosition.getPositionX():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.motion.widget.KeyPositionBase
    float getPositionY() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mCalculatedPositionY
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyPosition.getPositionY():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.motion.widget.KeyPositionBase
    public void positionAttributes(android.view.View r8, android.graphics.RectF r9, android.graphics.RectF r10, float r11, float r12, java.lang.String[] r13, float[] r14) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r7.mPositionType
            r1 = 1
            if (r0 == r1) goto L1c
            r1 = 2
            if (r0 == r1) goto L18
            r0 = r7
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r0.positionCartAttributes(r1, r2, r3, r4, r5, r6)
            return
        L18:
            r7.positionScreenAttributes(r8, r9, r10, r11, r12, r13, r14)
            return
        L1c:
            r0 = r7
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r0.positionPathAttributes(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyPosition.positionAttributes(android.view.View, android.graphics.RectF, android.graphics.RectF, float, float, java.lang.String[], float[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void positionPathAttributes(android.graphics.RectF r8, android.graphics.RectF r9, float r10, float r11, java.lang.String[] r12, float[] r13) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r8.centerX()
            float r8 = r8.centerY()
            float r1 = r9.centerX()
            float r9 = r9.centerY()
            float r1 = r1 - r0
            float r9 = r9 - r8
            double r2 = (double) r1
            double r4 = (double) r9
            double r2 = java.lang.Math.hypot(r2, r4)
            float r2 = (float) r2
            double r3 = (double) r2
            r5 = 4547007122018943789(0x3f1a36e2eb1c432d, double:1.0E-4)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r4 = 1
            r5 = 0
            if (r3 >= 0) goto L37
            java.io.PrintStream r8 = java.lang.System.out
            java.lang.String r9 = "distance ~ 0"
            r8.println(r9)
            r8 = 0
            r13[r5] = r8
            r13[r4] = r8
            return
        L37:
            float r1 = r1 / r2
            float r9 = r9 / r2
            float r11 = r11 - r8
            float r8 = r1 * r11
            float r10 = r10 - r0
            float r0 = r10 * r9
            float r8 = r8 - r0
            float r8 = r8 / r2
            float r1 = r1 * r10
            float r9 = r9 * r11
            float r1 = r1 + r9
            float r1 = r1 / r2
            r9 = r12[r5]
            java.lang.String r10 = "percentX"
            if (r9 == 0) goto L56
            boolean r9 = r10.equals(r9)
            if (r9 == 0) goto L60
            r13[r5] = r1
            r13[r4] = r8
            goto L60
        L56:
            r12[r5] = r10
            java.lang.String r9 = "percentY"
            r12[r4] = r9
            r13[r5] = r1
            r13[r4] = r8
        L60:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyPosition.positionPathAttributes(android.graphics.RectF, android.graphics.RectF, float, float, java.lang.String[], float[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void positionScreenAttributes(android.view.View r4, android.graphics.RectF r5, android.graphics.RectF r6, float r7, float r8, java.lang.String[] r9, float[] r10) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5.centerX()
            r5.centerY()
            r6.centerX()
            r6.centerY()
            android.view.ViewParent r4 = r4.getParent()
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            int r5 = r4.getWidth()
            int r4 = r4.getHeight()
            r6 = 0
            r0 = r9[r6]
            java.lang.String r1 = "percentX"
            r2 = 1
            if (r0 == 0) goto L3f
            boolean r9 = r1.equals(r0)
            if (r9 == 0) goto L36
            float r5 = (float) r5
            float r7 = r7 / r5
            r10[r6] = r7
            float r4 = (float) r4
            float r8 = r8 / r4
            r10[r2] = r8
            goto L4d
        L36:
            float r5 = (float) r5
            float r7 = r7 / r5
            r10[r2] = r7
            float r4 = (float) r4
            float r8 = r8 / r4
            r10[r6] = r8
            goto L4d
        L3f:
            r9[r6] = r1
            float r5 = (float) r5
            float r7 = r7 / r5
            r10[r6] = r7
            java.lang.String r5 = "percentY"
            r9[r2] = r5
            float r4 = (float) r4
            float r8 = r8 / r4
            r10[r2] = r8
        L4d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyPosition.positionScreenAttributes(android.view.View, android.graphics.RectF, android.graphics.RectF, float, float, java.lang.String[], float[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void positionCartAttributes(android.graphics.RectF r7, android.graphics.RectF r8, float r9, float r10, java.lang.String[] r11, float[] r12) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r7.centerX()
            float r7 = r7.centerY()
            float r1 = r8.centerX()
            float r8 = r8.centerY()
            float r1 = r1 - r0
            float r8 = r8 - r7
            r2 = 0
            r3 = r11[r2]
            java.lang.String r4 = "percentX"
            r5 = 1
            if (r3 == 0) goto L37
            boolean r11 = r4.equals(r3)
            if (r11 == 0) goto L2e
            float r9 = r9 - r0
            float r9 = r9 / r1
            r12[r2] = r9
            float r10 = r10 - r7
            float r10 = r10 / r8
            r12[r5] = r10
            goto L45
        L2e:
            float r9 = r9 - r0
            float r9 = r9 / r1
            r12[r5] = r9
            float r10 = r10 - r7
            float r10 = r10 / r8
            r12[r2] = r10
            goto L45
        L37:
            r11[r2] = r4
            float r9 = r9 - r0
            float r9 = r9 / r1
            r12[r2] = r9
            java.lang.String r9 = "percentY"
            r11[r5] = r9
            float r10 = r10 - r7
            float r10 = r10 / r8
            r12[r5] = r10
        L45:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyPosition.positionCartAttributes(android.graphics.RectF, android.graphics.RectF, float, float, java.lang.String[], float[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.motion.widget.KeyPositionBase
    public boolean intersects(int r8, int r9, android.graphics.RectF r10, android.graphics.RectF r11, float r12, float r13) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r3 = r10.centerX()
            float r4 = r10.centerY()
            float r5 = r11.centerX()
            float r6 = r11.centerY()
            r0 = r7
            r1 = r8
            r2 = r9
            r0.calcPosition(r1, r2, r3, r4, r5, r6)
            float r8 = r7.mCalculatedPositionX
            float r12 = r12 - r8
            float r8 = java.lang.Math.abs(r12)
            r9 = 1101004800(0x41a00000, float:20.0)
            int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r8 >= 0) goto L35
            float r8 = r7.mCalculatedPositionY
            float r13 = r13 - r8
            float r8 = java.lang.Math.abs(r13)
            int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r8 >= 0) goto L35
            r8 = 1
            return r8
        L35:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyPosition.intersects(int, int, android.graphics.RectF, android.graphics.RectF, float, float):boolean");
    }

    private static class Loader {
        private static final int CURVE_FIT = 4;
        private static final int DRAW_PATH = 5;
        private static final int FRAME_POSITION = 2;
        private static final int PATH_MOTION_ARC = 10;
        private static final int PERCENT_HEIGHT = 12;
        private static final int PERCENT_WIDTH = 11;
        private static final int PERCENT_X = 6;
        private static final int PERCENT_Y = 7;
        private static final int SIZE_PERCENT = 8;
        private static final int TARGET_ID = 1;
        private static final int TRANSITION_EASING = 3;
        private static final int TYPE = 9;
        private static SparseIntArray mAttrMap;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Loader() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyPosition.Loader.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ void access$000(androidx.constraintlayout.motion.widget.KeyPosition r1, android.content.res.TypedArray r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                read(r1, r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyPosition.Loader.access$000(androidx.constraintlayout.motion.widget.KeyPosition, android.content.res.TypedArray):void");
        }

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
                android.util.SparseIntArray r0 = new android.util.SparseIntArray
                r0.<init>()
                androidx.constraintlayout.motion.widget.KeyPosition.Loader.mAttrMap = r0
                int r1 = androidx.constraintlayout.widget.R.styleable.KeyPosition_motionTarget
                r2 = 1
                r0.append(r1, r2)
                android.util.SparseIntArray r0 = androidx.constraintlayout.motion.widget.KeyPosition.Loader.mAttrMap
                int r1 = androidx.constraintlayout.widget.R.styleable.KeyPosition_framePosition
                r2 = 2
                r0.append(r1, r2)
                android.util.SparseIntArray r0 = androidx.constraintlayout.motion.widget.KeyPosition.Loader.mAttrMap
                int r1 = androidx.constraintlayout.widget.R.styleable.KeyPosition_transitionEasing
                r2 = 3
                r0.append(r1, r2)
                android.util.SparseIntArray r0 = androidx.constraintlayout.motion.widget.KeyPosition.Loader.mAttrMap
                int r1 = androidx.constraintlayout.widget.R.styleable.KeyPosition_curveFit
                r2 = 4
                r0.append(r1, r2)
                android.util.SparseIntArray r0 = androidx.constraintlayout.motion.widget.KeyPosition.Loader.mAttrMap
                int r1 = androidx.constraintlayout.widget.R.styleable.KeyPosition_drawPath
                r2 = 5
                r0.append(r1, r2)
                android.util.SparseIntArray r0 = androidx.constraintlayout.motion.widget.KeyPosition.Loader.mAttrMap
                int r1 = androidx.constraintlayout.widget.R.styleable.KeyPosition_percentX
                r2 = 6
                r0.append(r1, r2)
                android.util.SparseIntArray r0 = androidx.constraintlayout.motion.widget.KeyPosition.Loader.mAttrMap
                int r1 = androidx.constraintlayout.widget.R.styleable.KeyPosition_percentY
                r2 = 7
                r0.append(r1, r2)
                android.util.SparseIntArray r0 = androidx.constraintlayout.motion.widget.KeyPosition.Loader.mAttrMap
                int r1 = androidx.constraintlayout.widget.R.styleable.KeyPosition_keyPositionType
                r2 = 9
                r0.append(r1, r2)
                android.util.SparseIntArray r0 = androidx.constraintlayout.motion.widget.KeyPosition.Loader.mAttrMap
                int r1 = androidx.constraintlayout.widget.R.styleable.KeyPosition_sizePercent
                r2 = 8
                r0.append(r1, r2)
                android.util.SparseIntArray r0 = androidx.constraintlayout.motion.widget.KeyPosition.Loader.mAttrMap
                int r1 = androidx.constraintlayout.widget.R.styleable.KeyPosition_percentWidth
                r2 = 11
                r0.append(r1, r2)
                android.util.SparseIntArray r0 = androidx.constraintlayout.motion.widget.KeyPosition.Loader.mAttrMap
                int r1 = androidx.constraintlayout.widget.R.styleable.KeyPosition_percentHeight
                r2 = 12
                r0.append(r1, r2)
                android.util.SparseIntArray r0 = androidx.constraintlayout.motion.widget.KeyPosition.Loader.mAttrMap
                int r1 = androidx.constraintlayout.widget.R.styleable.KeyPosition_pathMotionArc
                r2 = 10
                r0.append(r1, r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyPosition.Loader.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static void read(androidx.constraintlayout.motion.widget.KeyPosition r8, android.content.res.TypedArray r9) {
            /*
                Method dump skipped, instruction units count: 282
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyPosition.Loader.read(androidx.constraintlayout.motion.widget.KeyPosition, android.content.res.TypedArray):void");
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
    @Override // androidx.constraintlayout.motion.widget.Key
    public void setValue(java.lang.String r3, java.lang.Object r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.hashCode()
            int r0 = r3.hashCode()
            r1 = -1
            switch(r0) {
                case -1812823328: goto L53;
                case -1127236479: goto L48;
                case -1017587252: goto L3d;
                case -827014263: goto L32;
                case -200259324: goto L27;
                case 428090547: goto L1c;
                case 428090548: goto L11;
                default: goto L10;
            }
        L10:
            goto L5d
        L11:
            java.lang.String r0 = "percentY"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L1a
            goto L5d
        L1a:
            r1 = 6
            goto L5d
        L1c:
            java.lang.String r0 = "percentX"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L25
            goto L5d
        L25:
            r1 = 5
            goto L5d
        L27:
            java.lang.String r0 = "sizePercent"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L30
            goto L5d
        L30:
            r1 = 4
            goto L5d
        L32:
            java.lang.String r0 = "drawPath"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L3b
            goto L5d
        L3b:
            r1 = 3
            goto L5d
        L3d:
            java.lang.String r0 = "percentHeight"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L46
            goto L5d
        L46:
            r1 = 2
            goto L5d
        L48:
            java.lang.String r0 = "percentWidth"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L51
            goto L5d
        L51:
            r1 = 1
            goto L5d
        L53:
            java.lang.String r0 = "transitionEasing"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L5c
            goto L5d
        L5c:
            r1 = 0
        L5d:
            switch(r1) {
                case 0: goto L8d;
                case 1: goto L86;
                case 2: goto L7f;
                case 3: goto L78;
                case 4: goto L6f;
                case 5: goto L68;
                case 6: goto L61;
                default: goto L60;
            }
        L60:
            goto L93
        L61:
            float r3 = r2.toFloat(r4)
            r2.mPercentY = r3
            goto L93
        L68:
            float r3 = r2.toFloat(r4)
            r2.mPercentX = r3
            goto L93
        L6f:
            float r3 = r2.toFloat(r4)
            r2.mPercentWidth = r3
            r2.mPercentHeight = r3
            goto L93
        L78:
            int r3 = r2.toInt(r4)
            r2.mDrawPath = r3
            goto L93
        L7f:
            float r3 = r2.toFloat(r4)
            r2.mPercentHeight = r3
            goto L93
        L86:
            float r3 = r2.toFloat(r4)
            r2.mPercentWidth = r3
            goto L93
        L8d:
            java.lang.String r3 = r4.toString()
            r2.mTransitionEasing = r3
        L93:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyPosition.setValue(java.lang.String, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.motion.widget.Key
    public androidx.constraintlayout.motion.widget.Key copy(androidx.constraintlayout.motion.widget.Key r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.copy(r2)
            androidx.constraintlayout.motion.widget.KeyPosition r2 = (androidx.constraintlayout.motion.widget.KeyPosition) r2
            java.lang.String r0 = r2.mTransitionEasing
            r1.mTransitionEasing = r0
            int r0 = r2.mPathMotionArc
            r1.mPathMotionArc = r0
            int r0 = r2.mDrawPath
            r1.mDrawPath = r0
            float r0 = r2.mPercentWidth
            r1.mPercentWidth = r0
            r0 = 2143289344(0x7fc00000, float:NaN)
            r1.mPercentHeight = r0
            float r0 = r2.mPercentX
            r1.mPercentX = r0
            float r0 = r2.mPercentY
            r1.mPercentY = r0
            float r0 = r2.mAltPercentX
            r1.mAltPercentX = r0
            float r0 = r2.mAltPercentY
            r1.mAltPercentY = r0
            float r0 = r2.mCalculatedPositionX
            r1.mCalculatedPositionX = r0
            float r2 = r2.mCalculatedPositionY
            r1.mCalculatedPositionY = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyPosition.copy(androidx.constraintlayout.motion.widget.Key):androidx.constraintlayout.motion.widget.Key");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.motion.widget.Key
    public androidx.constraintlayout.motion.widget.Key clone() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.motion.widget.KeyPosition r0 = new androidx.constraintlayout.motion.widget.KeyPosition
            r0.<init>()
            androidx.constraintlayout.motion.widget.Key r0 = r0.copy(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyPosition.clone():androidx.constraintlayout.motion.widget.Key");
    }
}
