package androidx.constraintlayout.motion.widget;

import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
class MotionConstrainedPoint implements Comparable<MotionConstrainedPoint> {
    static final int CARTESIAN = 2;
    public static final boolean DEBUG = false;
    static final int PERPENDICULAR = 1;
    public static final String TAG = "MotionPaths";
    static String[] names;
    private float alpha;
    private boolean applyElevation;
    LinkedHashMap<String, ConstraintAttribute> attributes;
    private float elevation;
    private float height;
    private int mAnimateRelativeTo;
    private int mDrawPath;
    private Easing mKeyFrameEasing;
    int mMode;
    private float mPathRotate;
    private float mPivotX;
    private float mPivotY;
    private float mProgress;
    double[] mTempDelta;
    double[] mTempValue;
    int mVisibilityMode;
    private float position;
    private float rotation;
    private float rotationX;
    public float rotationY;
    private float scaleX;
    private float scaleY;
    private float translationX;
    private float translationY;
    private float translationZ;
    int visibility;
    private float width;
    private float x;
    private float y;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(androidx.constraintlayout.motion.widget.MotionConstrainedPoint r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.motion.widget.MotionConstrainedPoint r2 = (androidx.constraintlayout.motion.widget.MotionConstrainedPoint) r2
            int r2 = r1.compareTo2(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionConstrainedPoint.compareTo(java.lang.Object):int");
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
            r0 = 6
            java.lang.String[] r0 = new java.lang.String[r0]
            r1 = 0
            java.lang.String r2 = "position"
            r0[r1] = r2
            r1 = 1
            java.lang.String r2 = "x"
            r0[r1] = r2
            r1 = 2
            java.lang.String r2 = "y"
            r0[r1] = r2
            r1 = 3
            java.lang.String r2 = "width"
            r0[r1] = r2
            r1 = 4
            java.lang.String r2 = "height"
            r0[r1] = r2
            r1 = 5
            java.lang.String r2 = "pathRotate"
            r0[r1] = r2
            androidx.constraintlayout.motion.widget.MotionConstrainedPoint.names = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionConstrainedPoint.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public MotionConstrainedPoint() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>()
            r0 = 1065353216(0x3f800000, float:1.0)
            r3.alpha = r0
            r1 = 0
            r3.mVisibilityMode = r1
            r3.applyElevation = r1
            r2 = 0
            r3.elevation = r2
            r3.rotation = r2
            r3.rotationX = r2
            r3.rotationY = r2
            r3.scaleX = r0
            r3.scaleY = r0
            r0 = 2143289344(0x7fc00000, float:NaN)
            r3.mPivotX = r0
            r3.mPivotY = r0
            r3.translationX = r2
            r3.translationY = r2
            r3.translationZ = r2
            r3.mDrawPath = r1
            r3.mPathRotate = r0
            r3.mProgress = r0
            r0 = -1
            r3.mAnimateRelativeTo = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r3.attributes = r0
            r3.mMode = r1
            r0 = 18
            double[] r1 = new double[r0]
            r3.mTempValue = r1
            double[] r0 = new double[r0]
            r3.mTempDelta = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionConstrainedPoint.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean diff(float r4, float r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = java.lang.Float.isNaN(r4)
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L23
            boolean r0 = java.lang.Float.isNaN(r5)
            if (r0 == 0) goto L14
            goto L23
        L14:
            float r4 = r4 - r5
            float r4 = java.lang.Math.abs(r4)
            r5 = 897988541(0x358637bd, float:1.0E-6)
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L21
            goto L22
        L21:
            r1 = r2
        L22:
            return r1
        L23:
            boolean r4 = java.lang.Float.isNaN(r4)
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r4 == r5) goto L2e
            goto L2f
        L2e:
            r1 = r2
        L2f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionConstrainedPoint.diff(float, float):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void different(androidx.constraintlayout.motion.widget.MotionConstrainedPoint r5, java.util.HashSet<java.lang.String> r6) {
        /*
            Method dump skipped, instruction units count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionConstrainedPoint.different(androidx.constraintlayout.motion.widget.MotionConstrainedPoint, java.util.HashSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void different(androidx.constraintlayout.motion.widget.MotionConstrainedPoint r4, boolean[] r5, java.lang.String[] r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r6 = 0
            boolean r0 = r5[r6]
            float r1 = r3.position
            float r2 = r4.position
            boolean r1 = r3.diff(r1, r2)
            r0 = r0 | r1
            r5[r6] = r0
            r6 = 1
            boolean r0 = r5[r6]
            float r1 = r3.x
            float r2 = r4.x
            boolean r1 = r3.diff(r1, r2)
            r0 = r0 | r1
            r5[r6] = r0
            r6 = 2
            boolean r0 = r5[r6]
            float r1 = r3.y
            float r2 = r4.y
            boolean r1 = r3.diff(r1, r2)
            r0 = r0 | r1
            r5[r6] = r0
            r6 = 3
            boolean r0 = r5[r6]
            float r1 = r3.width
            float r2 = r4.width
            boolean r1 = r3.diff(r1, r2)
            r0 = r0 | r1
            r5[r6] = r0
            r6 = 4
            boolean r0 = r5[r6]
            float r1 = r3.height
            float r4 = r4.height
            boolean r4 = r3.diff(r1, r4)
            r4 = r4 | r0
            r5[r6] = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionConstrainedPoint.different(androidx.constraintlayout.motion.widget.MotionConstrainedPoint, boolean[], java.lang.String[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void fillStandard(double[] r22, int[] r23) {
        /*
            r21 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r21
            r1 = r23
            float r2 = r0.position
            float r3 = r0.x
            float r4 = r0.y
            float r5 = r0.width
            float r6 = r0.height
            float r7 = r0.alpha
            float r8 = r0.elevation
            float r9 = r0.rotation
            float r10 = r0.rotationX
            float r11 = r0.rotationY
            float r12 = r0.scaleX
            float r13 = r0.scaleY
            float r14 = r0.mPivotX
            float r15 = r0.mPivotY
            float r1 = r0.translationX
            r16 = r1
            float r1 = r0.translationY
            r17 = r1
            float r1 = r0.translationZ
            r18 = r1
            float r1 = r0.mPathRotate
            r0 = 18
            r19 = r1
            float[] r1 = new float[r0]
            r20 = 0
            r1[r20] = r2
            r2 = 1
            r1[r2] = r3
            r2 = 2
            r1[r2] = r4
            r2 = 3
            r1[r2] = r5
            r2 = 4
            r1[r2] = r6
            r2 = 5
            r1[r2] = r7
            r2 = 6
            r1[r2] = r8
            r2 = 7
            r1[r2] = r9
            r2 = 8
            r1[r2] = r10
            r2 = 9
            r1[r2] = r11
            r2 = 10
            r1[r2] = r12
            r2 = 11
            r1[r2] = r13
            r2 = 12
            r1[r2] = r14
            r2 = 13
            r1[r2] = r15
            r2 = 14
            r1[r2] = r16
            r2 = 15
            r1[r2] = r17
            r2 = 16
            r1[r2] = r18
            r2 = 17
            r1[r2] = r19
            r3 = r23
            r2 = r20
        L7e:
            int r4 = r3.length
            if (r2 >= r4) goto L91
            r4 = r3[r2]
            if (r4 >= r0) goto L8e
            int r5 = r20 + 1
            r4 = r1[r4]
            double r6 = (double) r4
            r22[r20] = r6
            r20 = r5
        L8e:
            int r2 = r2 + 1
            goto L7e
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionConstrainedPoint.fillStandard(double[], int[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean hasCustomData(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.LinkedHashMap<java.lang.String, androidx.constraintlayout.widget.ConstraintAttribute> r0 = r1.attributes
            boolean r2 = r0.containsKey(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionConstrainedPoint.hasCustomData(java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int getCustomDataCount(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.LinkedHashMap<java.lang.String, androidx.constraintlayout.widget.ConstraintAttribute> r0 = r1.attributes
            java.lang.Object r2 = r0.get(r2)
            androidx.constraintlayout.widget.ConstraintAttribute r2 = (androidx.constraintlayout.widget.ConstraintAttribute) r2
            int r2 = r2.numberOfInterpolatedValues()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionConstrainedPoint.getCustomDataCount(java.lang.String):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int getCustomData(java.lang.String r6, double[] r7, int r8) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.LinkedHashMap<java.lang.String, androidx.constraintlayout.widget.ConstraintAttribute> r0 = r5.attributes
            java.lang.Object r6 = r0.get(r6)
            androidx.constraintlayout.widget.ConstraintAttribute r6 = (androidx.constraintlayout.widget.ConstraintAttribute) r6
            int r0 = r6.numberOfInterpolatedValues()
            r1 = 1
            if (r0 != r1) goto L1c
            float r6 = r6.getValueToInterpolate()
            double r2 = (double) r6
            r7[r8] = r2
            return r1
        L1c:
            int r0 = r6.numberOfInterpolatedValues()
            float[] r1 = new float[r0]
            r6.getValuesToInterpolate(r1)
            r6 = 0
        L26:
            if (r6 >= r0) goto L33
            int r2 = r8 + 1
            r3 = r1[r6]
            double r3 = (double) r3
            r7[r8] = r3
            int r6 = r6 + 1
            r8 = r2
            goto L26
        L33:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionConstrainedPoint.getCustomData(java.lang.String, double[], int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void setBounds(float r2, float r3, float r4, float r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.x = r2
            r1.y = r3
            r1.width = r4
            r1.height = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionConstrainedPoint.setBounds(float, float, float, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(androidx.constraintlayout.motion.widget.MotionConstrainedPoint r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.position
            float r2 = r2.position
            int r2 = java.lang.Float.compare(r0, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionConstrainedPoint.compareTo2(androidx.constraintlayout.motion.widget.MotionConstrainedPoint):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void applyParameters(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.getVisibility()
            r1.visibility = r0
            int r0 = r2.getVisibility()
            if (r0 == 0) goto L13
            r0 = 0
            goto L17
        L13:
            float r0 = r2.getAlpha()
        L17:
            r1.alpha = r0
            r0 = 0
            r1.applyElevation = r0
            float r0 = r2.getElevation()
            r1.elevation = r0
            float r0 = r2.getRotation()
            r1.rotation = r0
            float r0 = r2.getRotationX()
            r1.rotationX = r0
            float r0 = r2.getRotationY()
            r1.rotationY = r0
            float r0 = r2.getScaleX()
            r1.scaleX = r0
            float r0 = r2.getScaleY()
            r1.scaleY = r0
            float r0 = r2.getPivotX()
            r1.mPivotX = r0
            float r0 = r2.getPivotY()
            r1.mPivotY = r0
            float r0 = r2.getTranslationX()
            r1.translationX = r0
            float r0 = r2.getTranslationY()
            r1.translationY = r0
            float r2 = r2.getTranslationZ()
            r1.translationZ = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionConstrainedPoint.applyParameters(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void applyParameters(androidx.constraintlayout.widget.ConstraintSet.Constraint r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.widget.ConstraintSet$PropertySet r0 = r5.propertySet
            int r0 = r0.mVisibilityMode
            r4.mVisibilityMode = r0
            androidx.constraintlayout.widget.ConstraintSet$PropertySet r0 = r5.propertySet
            int r0 = r0.visibility
            r4.visibility = r0
            androidx.constraintlayout.widget.ConstraintSet$PropertySet r0 = r5.propertySet
            int r0 = r0.visibility
            if (r0 == 0) goto L1d
            int r0 = r4.mVisibilityMode
            if (r0 != 0) goto L1d
            r0 = 0
            goto L21
        L1d:
            androidx.constraintlayout.widget.ConstraintSet$PropertySet r0 = r5.propertySet
            float r0 = r0.alpha
        L21:
            r4.alpha = r0
            androidx.constraintlayout.widget.ConstraintSet$Transform r0 = r5.transform
            boolean r0 = r0.applyElevation
            r4.applyElevation = r0
            androidx.constraintlayout.widget.ConstraintSet$Transform r0 = r5.transform
            float r0 = r0.elevation
            r4.elevation = r0
            androidx.constraintlayout.widget.ConstraintSet$Transform r0 = r5.transform
            float r0 = r0.rotation
            r4.rotation = r0
            androidx.constraintlayout.widget.ConstraintSet$Transform r0 = r5.transform
            float r0 = r0.rotationX
            r4.rotationX = r0
            androidx.constraintlayout.widget.ConstraintSet$Transform r0 = r5.transform
            float r0 = r0.rotationY
            r4.rotationY = r0
            androidx.constraintlayout.widget.ConstraintSet$Transform r0 = r5.transform
            float r0 = r0.scaleX
            r4.scaleX = r0
            androidx.constraintlayout.widget.ConstraintSet$Transform r0 = r5.transform
            float r0 = r0.scaleY
            r4.scaleY = r0
            androidx.constraintlayout.widget.ConstraintSet$Transform r0 = r5.transform
            float r0 = r0.transformPivotX
            r4.mPivotX = r0
            androidx.constraintlayout.widget.ConstraintSet$Transform r0 = r5.transform
            float r0 = r0.transformPivotY
            r4.mPivotY = r0
            androidx.constraintlayout.widget.ConstraintSet$Transform r0 = r5.transform
            float r0 = r0.translationX
            r4.translationX = r0
            androidx.constraintlayout.widget.ConstraintSet$Transform r0 = r5.transform
            float r0 = r0.translationY
            r4.translationY = r0
            androidx.constraintlayout.widget.ConstraintSet$Transform r0 = r5.transform
            float r0 = r0.translationZ
            r4.translationZ = r0
            androidx.constraintlayout.widget.ConstraintSet$Motion r0 = r5.motion
            java.lang.String r0 = r0.mTransitionEasing
            androidx.constraintlayout.core.motion.utils.Easing r0 = androidx.constraintlayout.core.motion.utils.Easing.getInterpolator(r0)
            r4.mKeyFrameEasing = r0
            androidx.constraintlayout.widget.ConstraintSet$Motion r0 = r5.motion
            float r0 = r0.mPathRotate
            r4.mPathRotate = r0
            androidx.constraintlayout.widget.ConstraintSet$Motion r0 = r5.motion
            int r0 = r0.mDrawPath
            r4.mDrawPath = r0
            androidx.constraintlayout.widget.ConstraintSet$Motion r0 = r5.motion
            int r0 = r0.mAnimateRelativeTo
            r4.mAnimateRelativeTo = r0
            androidx.constraintlayout.widget.ConstraintSet$PropertySet r0 = r5.propertySet
            float r0 = r0.mProgress
            r4.mProgress = r0
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.ConstraintAttribute> r0 = r5.mCustomConstraints
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        L97:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lb7
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.ConstraintAttribute> r2 = r5.mCustomConstraints
            java.lang.Object r2 = r2.get(r1)
            androidx.constraintlayout.widget.ConstraintAttribute r2 = (androidx.constraintlayout.widget.ConstraintAttribute) r2
            boolean r3 = r2.isContinuous()
            if (r3 == 0) goto L97
            java.util.LinkedHashMap<java.lang.String, androidx.constraintlayout.widget.ConstraintAttribute> r3 = r4.attributes
            r3.put(r1, r2)
            goto L97
        Lb7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionConstrainedPoint.applyParameters(androidx.constraintlayout.widget.ConstraintSet$Constraint):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addValues(java.util.HashMap<java.lang.String, androidx.constraintlayout.motion.utils.ViewSpline> r8, int r9) {
        /*
            Method dump skipped, instruction units count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionConstrainedPoint.addValues(java.util.HashMap, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setState(android.view.View r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r5.getX()
            float r1 = r5.getY()
            int r2 = r5.getWidth()
            float r2 = (float) r2
            int r3 = r5.getHeight()
            float r3 = (float) r3
            r4.setBounds(r0, r1, r2, r3)
            r4.applyParameters(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionConstrainedPoint.setState(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setState(android.graphics.Rect r4, android.view.View r5, int r6, float r7) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.left
            float r0 = (float) r0
            int r1 = r4.top
            float r1 = (float) r1
            int r2 = r4.width()
            float r2 = (float) r2
            int r4 = r4.height()
            float r4 = (float) r4
            r3.setBounds(r0, r1, r2, r4)
            r3.applyParameters(r5)
            r4 = 2143289344(0x7fc00000, float:NaN)
            r3.mPivotX = r4
            r3.mPivotY = r4
            r4 = 1
            r5 = 1119092736(0x42b40000, float:90.0)
            if (r6 == r4) goto L2e
            r4 = 2
            if (r6 == r4) goto L2a
            goto L31
        L2a:
            float r7 = r7 + r5
            r3.rotation = r7
            goto L31
        L2e:
            float r7 = r7 - r5
            r3.rotation = r7
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionConstrainedPoint.setState(android.graphics.Rect, android.view.View, int, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setState(android.graphics.Rect r4, androidx.constraintlayout.widget.ConstraintSet r5, int r6, int r7) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.left
            float r0 = (float) r0
            int r1 = r4.top
            float r1 = (float) r1
            int r2 = r4.width()
            float r2 = (float) r2
            int r4 = r4.height()
            float r4 = (float) r4
            r3.setBounds(r0, r1, r2, r4)
            androidx.constraintlayout.widget.ConstraintSet$Constraint r4 = r5.getParameters(r7)
            r3.applyParameters(r4)
            r4 = 1
            r5 = 1119092736(0x42b40000, float:90.0)
            if (r6 == r4) goto L3f
            r4 = 2
            if (r6 == r4) goto L2e
            r4 = 3
            if (r6 == r4) goto L3f
            r4 = 4
            if (r6 == r4) goto L2e
            goto L44
        L2e:
            float r4 = r3.rotation
            float r4 = r4 + r5
            r3.rotation = r4
            r5 = 1127481344(0x43340000, float:180.0)
            int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r5 <= 0) goto L44
            r5 = 1135869952(0x43b40000, float:360.0)
            float r4 = r4 - r5
            r3.rotation = r4
            goto L44
        L3f:
            float r4 = r3.rotation
            float r4 = r4 - r5
            r3.rotation = r4
        L44:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionConstrainedPoint.setState(android.graphics.Rect, androidx.constraintlayout.widget.ConstraintSet, int, int):void");
    }
}
