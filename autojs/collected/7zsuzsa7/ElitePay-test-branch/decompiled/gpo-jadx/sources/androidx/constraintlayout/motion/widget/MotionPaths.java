package androidx.constraintlayout.motion.widget;

import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
class MotionPaths implements Comparable<MotionPaths> {
    static final int CARTESIAN = 0;
    public static final boolean DEBUG = false;
    static final int OFF_HEIGHT = 4;
    static final int OFF_PATH_ROTATE = 5;
    static final int OFF_POSITION = 0;
    static final int OFF_WIDTH = 3;
    static final int OFF_X = 1;
    static final int OFF_Y = 2;
    public static final boolean OLD_WAY = false;
    static final int PERPENDICULAR = 1;
    static final int SCREEN = 2;
    public static final String TAG = "MotionPaths";
    static String[] names;
    LinkedHashMap<String, ConstraintAttribute> attributes;
    float height;
    int mAnimateCircleAngleTo;
    int mAnimateRelativeTo;
    int mDrawPath;
    Easing mKeyFrameEasing;
    int mMode;
    int mPathMotionArc;
    float mPathRotate;
    float mProgress;
    float mRelativeAngle;
    MotionController mRelativeToController;
    double[] mTempDelta;
    double[] mTempValue;
    float position;
    float time;
    float width;
    float x;
    float y;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static final float xRotate(float r1, float r2, float r3, float r4, float r5, float r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r5 = r5 - r3
            float r6 = r6 - r4
            float r5 = r5 * r2
            float r6 = r6 * r1
            float r5 = r5 - r6
            float r5 = r5 + r3
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionPaths.xRotate(float, float, float, float, float, float):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static final float yRotate(float r1, float r2, float r3, float r4, float r5, float r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r5 = r5 - r3
            float r6 = r6 - r4
            float r5 = r5 * r1
            float r6 = r6 * r2
            float r5 = r5 + r6
            float r5 = r5 + r4
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionPaths.yRotate(float, float, float, float, float, float):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(androidx.constraintlayout.motion.widget.MotionPaths r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.motion.widget.MotionPaths r2 = (androidx.constraintlayout.motion.widget.MotionPaths) r2
            int r2 = r1.compareTo2(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionPaths.compareTo(java.lang.Object):int");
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
            androidx.constraintlayout.motion.widget.MotionPaths.names = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionPaths.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public MotionPaths() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>()
            r0 = 0
            r3.mDrawPath = r0
            r1 = 2143289344(0x7fc00000, float:NaN)
            r3.mPathRotate = r1
            r3.mProgress = r1
            int r2 = androidx.constraintlayout.motion.widget.Key.UNSET
            r3.mPathMotionArc = r2
            int r2 = androidx.constraintlayout.motion.widget.Key.UNSET
            r3.mAnimateRelativeTo = r2
            r3.mRelativeAngle = r1
            r1 = 0
            r3.mRelativeToController = r1
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r3.attributes = r1
            r3.mMode = r0
            r0 = 18
            double[] r1 = new double[r0]
            r3.mTempValue = r1
            double[] r0 = new double[r0]
            r3.mTempDelta = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionPaths.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void initCartesian(androidx.constraintlayout.motion.widget.KeyPosition r18, androidx.constraintlayout.motion.widget.MotionPaths r19, androidx.constraintlayout.motion.widget.MotionPaths r20) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionPaths.initCartesian(androidx.constraintlayout.motion.widget.KeyPosition, androidx.constraintlayout.motion.widget.MotionPaths, androidx.constraintlayout.motion.widget.MotionPaths):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public MotionPaths(int r4, int r5, androidx.constraintlayout.motion.widget.KeyPosition r6, androidx.constraintlayout.motion.widget.MotionPaths r7, androidx.constraintlayout.motion.widget.MotionPaths r8) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>()
            r0 = 0
            r3.mDrawPath = r0
            r1 = 2143289344(0x7fc00000, float:NaN)
            r3.mPathRotate = r1
            r3.mProgress = r1
            int r2 = androidx.constraintlayout.motion.widget.Key.UNSET
            r3.mPathMotionArc = r2
            int r2 = androidx.constraintlayout.motion.widget.Key.UNSET
            r3.mAnimateRelativeTo = r2
            r3.mRelativeAngle = r1
            r1 = 0
            r3.mRelativeToController = r1
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r3.attributes = r1
            r3.mMode = r0
            r0 = 18
            double[] r1 = new double[r0]
            r3.mTempValue = r1
            double[] r0 = new double[r0]
            r3.mTempDelta = r0
            int r0 = r7.mAnimateRelativeTo
            int r1 = androidx.constraintlayout.motion.widget.Key.UNSET
            if (r0 == r1) goto L3b
            r3.initPolar(r4, r5, r6, r7, r8)
            return
        L3b:
            int r0 = r6.mPositionType
            r1 = 1
            if (r0 == r1) goto L4b
            r1 = 2
            if (r0 == r1) goto L47
            r3.initCartesian(r6, r7, r8)
            return
        L47:
            r3.initScreen(r4, r5, r6, r7, r8)
            return
        L4b:
            r3.initPath(r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionPaths.<init>(int, int, androidx.constraintlayout.motion.widget.KeyPosition, androidx.constraintlayout.motion.widget.MotionPaths, androidx.constraintlayout.motion.widget.MotionPaths):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void initPolar(int r7, int r8, androidx.constraintlayout.motion.widget.KeyPosition r9, androidx.constraintlayout.motion.widget.MotionPaths r10, androidx.constraintlayout.motion.widget.MotionPaths r11) {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionPaths.initPolar(int, int, androidx.constraintlayout.motion.widget.KeyPosition, androidx.constraintlayout.motion.widget.MotionPaths, androidx.constraintlayout.motion.widget.MotionPaths):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setupRelative(androidx.constraintlayout.motion.widget.MotionController r6, androidx.constraintlayout.motion.widget.MotionPaths r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r5.x
            float r1 = r5.width
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r2
            float r0 = r0 + r1
            float r1 = r7.x
            float r0 = r0 - r1
            float r1 = r7.width
            float r1 = r1 / r2
            float r0 = r0 - r1
            double r0 = (double) r0
            float r3 = r5.y
            float r4 = r5.height
            float r4 = r4 / r2
            float r3 = r3 + r4
            float r4 = r7.y
            float r3 = r3 - r4
            float r7 = r7.height
            float r7 = r7 / r2
            float r3 = r3 - r7
            double r2 = (double) r3
            r5.mRelativeToController = r6
            double r6 = java.lang.Math.hypot(r2, r0)
            float r6 = (float) r6
            r5.x = r6
            float r6 = r5.mRelativeAngle
            boolean r6 = java.lang.Float.isNaN(r6)
            if (r6 == 0) goto L42
            double r6 = java.lang.Math.atan2(r2, r0)
            r0 = 4609753056924675352(0x3ff921fb54442d18, double:1.5707963267948966)
            double r6 = r6 + r0
            float r6 = (float) r6
            r5.y = r6
            goto L4c
        L42:
            float r6 = r5.mRelativeAngle
            double r6 = (double) r6
            double r6 = java.lang.Math.toRadians(r6)
            float r6 = (float) r6
            r5.y = r6
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionPaths.setupRelative(androidx.constraintlayout.motion.widget.MotionController, androidx.constraintlayout.motion.widget.MotionPaths):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void initScreen(int r18, int r19, androidx.constraintlayout.motion.widget.KeyPosition r20, androidx.constraintlayout.motion.widget.MotionPaths r21, androidx.constraintlayout.motion.widget.MotionPaths r22) {
        /*
            r17 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r17
            r1 = r20
            r2 = r21
            r3 = r22
            int r4 = r1.mFramePosition
            float r4 = (float) r4
            r5 = 1120403456(0x42c80000, float:100.0)
            float r4 = r4 / r5
            r0.time = r4
            int r5 = r1.mDrawPath
            r0.mDrawPath = r5
            float r5 = r1.mPercentWidth
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 == 0) goto L23
            r5 = r4
            goto L25
        L23:
            float r5 = r1.mPercentWidth
        L25:
            float r6 = r1.mPercentHeight
            boolean r6 = java.lang.Float.isNaN(r6)
            if (r6 == 0) goto L2f
            r6 = r4
            goto L31
        L2f:
            float r6 = r1.mPercentHeight
        L31:
            float r7 = r3.width
            float r8 = r2.width
            float r9 = r7 - r8
            float r10 = r3.height
            float r11 = r2.height
            float r12 = r10 - r11
            float r13 = r0.time
            r0.position = r13
            float r13 = r2.x
            r14 = 1073741824(0x40000000, float:2.0)
            float r15 = r8 / r14
            float r15 = r15 + r13
            float r2 = r2.y
            float r16 = r11 / r14
            float r16 = r2 + r16
            float r1 = r3.x
            float r7 = r7 / r14
            float r1 = r1 + r7
            float r3 = r3.y
            float r10 = r10 / r14
            float r3 = r3 + r10
            float r1 = r1 - r15
            float r3 = r3 - r16
            float r1 = r1 * r4
            float r13 = r13 + r1
            float r9 = r9 * r5
            float r1 = r9 / r14
            float r13 = r13 - r1
            int r1 = (int) r13
            float r1 = (float) r1
            r0.x = r1
            float r3 = r3 * r4
            float r2 = r2 + r3
            float r12 = r12 * r6
            float r1 = r12 / r14
            float r2 = r2 - r1
            int r1 = (int) r2
            float r1 = (float) r1
            r0.y = r1
            float r8 = r8 + r9
            int r1 = (int) r8
            float r1 = (float) r1
            r0.width = r1
            float r11 = r11 + r12
            int r1 = (int) r11
            float r1 = (float) r1
            r0.height = r1
            r1 = 2
            r0.mMode = r1
            r1 = r20
            float r2 = r1.mPercentX
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 != 0) goto L93
            r2 = r18
            float r2 = (float) r2
            float r3 = r0.width
            float r2 = r2 - r3
            int r2 = (int) r2
            float r3 = r1.mPercentX
            float r2 = (float) r2
            float r3 = r3 * r2
            int r2 = (int) r3
            float r2 = (float) r2
            r0.x = r2
        L93:
            float r2 = r1.mPercentY
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 != 0) goto Laa
            r2 = r19
            float r2 = (float) r2
            float r3 = r0.height
            float r2 = r2 - r3
            int r2 = (int) r2
            float r3 = r1.mPercentY
            float r2 = (float) r2
            float r3 = r3 * r2
            int r2 = (int) r3
            float r2 = (float) r2
            r0.y = r2
        Laa:
            int r2 = r0.mAnimateRelativeTo
            r0.mAnimateRelativeTo = r2
            java.lang.String r2 = r1.mTransitionEasing
            androidx.constraintlayout.core.motion.utils.Easing r2 = androidx.constraintlayout.core.motion.utils.Easing.getInterpolator(r2)
            r0.mKeyFrameEasing = r2
            int r1 = r1.mPathMotionArc
            r0.mPathMotionArc = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionPaths.initScreen(int, int, androidx.constraintlayout.motion.widget.KeyPosition, androidx.constraintlayout.motion.widget.MotionPaths, androidx.constraintlayout.motion.widget.MotionPaths):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void initPath(androidx.constraintlayout.motion.widget.KeyPosition r17, androidx.constraintlayout.motion.widget.MotionPaths r18, androidx.constraintlayout.motion.widget.MotionPaths r19) {
        /*
            r16 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r16
            r1 = r17
            r2 = r18
            r3 = r19
            int r4 = r1.mFramePosition
            float r4 = (float) r4
            r5 = 1120403456(0x42c80000, float:100.0)
            float r4 = r4 / r5
            r0.time = r4
            int r5 = r1.mDrawPath
            r0.mDrawPath = r5
            float r5 = r1.mPercentWidth
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 == 0) goto L23
            r5 = r4
            goto L25
        L23:
            float r5 = r1.mPercentWidth
        L25:
            float r6 = r1.mPercentHeight
            boolean r6 = java.lang.Float.isNaN(r6)
            if (r6 == 0) goto L2f
            r6 = r4
            goto L31
        L2f:
            float r6 = r1.mPercentHeight
        L31:
            float r7 = r3.width
            float r8 = r2.width
            float r7 = r7 - r8
            float r8 = r3.height
            float r9 = r2.height
            float r8 = r8 - r9
            float r9 = r0.time
            r0.position = r9
            float r9 = r1.mPercentX
            boolean r9 = java.lang.Float.isNaN(r9)
            if (r9 == 0) goto L48
            goto L4a
        L48:
            float r4 = r1.mPercentX
        L4a:
            float r9 = r2.x
            float r10 = r2.width
            r11 = 1073741824(0x40000000, float:2.0)
            float r12 = r10 / r11
            float r12 = r12 + r9
            float r13 = r2.y
            float r14 = r2.height
            float r15 = r14 / r11
            float r15 = r15 + r13
            float r2 = r3.x
            float r1 = r3.width
            float r1 = r1 / r11
            float r2 = r2 + r1
            float r1 = r3.y
            float r3 = r3.height
            float r3 = r3 / r11
            float r1 = r1 + r3
            float r2 = r2 - r12
            float r1 = r1 - r15
            float r3 = r2 * r4
            float r9 = r9 + r3
            float r7 = r7 * r5
            float r5 = r7 / r11
            float r9 = r9 - r5
            int r9 = (int) r9
            float r9 = (float) r9
            r0.x = r9
            float r4 = r4 * r1
            float r13 = r13 + r4
            float r8 = r8 * r6
            float r6 = r8 / r11
            float r13 = r13 - r6
            int r9 = (int) r13
            float r9 = (float) r9
            r0.y = r9
            float r10 = r10 + r7
            int r7 = (int) r10
            float r7 = (float) r7
            r0.width = r7
            float r14 = r14 + r8
            int r7 = (int) r14
            float r7 = (float) r7
            r0.height = r7
            r7 = r17
            float r8 = r7.mPercentY
            boolean r8 = java.lang.Float.isNaN(r8)
            if (r8 == 0) goto L93
            r8 = 0
            goto L95
        L93:
            float r8 = r7.mPercentY
        L95:
            float r1 = -r1
            float r1 = r1 * r8
            float r2 = r2 * r8
            r8 = 1
            r0.mMode = r8
            r8 = r18
            float r9 = r8.x
            float r9 = r9 + r3
            float r9 = r9 - r5
            int r3 = (int) r9
            float r3 = (float) r3
            r0.x = r3
            float r5 = r8.y
            float r5 = r5 + r4
            float r5 = r5 - r6
            int r4 = (int) r5
            float r4 = (float) r4
            float r3 = r3 + r1
            r0.x = r3
            float r4 = r4 + r2
            r0.y = r4
            int r1 = r0.mAnimateRelativeTo
            r0.mAnimateRelativeTo = r1
            java.lang.String r1 = r7.mTransitionEasing
            androidx.constraintlayout.core.motion.utils.Easing r1 = androidx.constraintlayout.core.motion.utils.Easing.getInterpolator(r1)
            r0.mKeyFrameEasing = r1
            int r1 = r7.mPathMotionArc
            r0.mPathMotionArc = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionPaths.initPath(androidx.constraintlayout.motion.widget.KeyPosition, androidx.constraintlayout.motion.widget.MotionPaths, androidx.constraintlayout.motion.widget.MotionPaths):void");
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionPaths.diff(float, float):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void different(androidx.constraintlayout.motion.widget.MotionPaths r6, boolean[] r7, java.lang.String[] r8, boolean r9) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r8 = r5.x
            float r0 = r6.x
            boolean r8 = r5.diff(r8, r0)
            float r0 = r5.y
            float r1 = r6.y
            boolean r0 = r5.diff(r0, r1)
            r1 = 0
            boolean r2 = r7[r1]
            float r3 = r5.position
            float r4 = r6.position
            boolean r3 = r5.diff(r3, r4)
            r2 = r2 | r3
            r7[r1] = r2
            r1 = 1
            boolean r2 = r7[r1]
            r8 = r8 | r0
            r8 = r8 | r9
            r9 = r2 | r8
            r7[r1] = r9
            r9 = 2
            boolean r0 = r7[r9]
            r8 = r8 | r0
            r7[r9] = r8
            r8 = 3
            boolean r9 = r7[r8]
            float r0 = r5.width
            float r1 = r6.width
            boolean r0 = r5.diff(r0, r1)
            r9 = r9 | r0
            r7[r8] = r9
            r8 = 4
            boolean r9 = r7[r8]
            float r0 = r5.height
            float r6 = r6.height
            boolean r6 = r5.diff(r0, r6)
            r6 = r6 | r9
            r7[r8] = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionPaths.different(androidx.constraintlayout.motion.widget.MotionPaths, boolean[], java.lang.String[], boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void getCenter(double r16, int[] r18, double[] r19, float[] r20, int r21) {
        /*
            r15 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r15
            r1 = r18
            float r2 = r0.x
            float r3 = r0.y
            float r4 = r0.width
            float r5 = r0.height
            r6 = 0
            r7 = r6
        L12:
            int r8 = r1.length
            r9 = 2
            r10 = 1
            if (r7 >= r8) goto L31
            r11 = r19[r7]
            float r8 = (float) r11
            r11 = r1[r7]
            if (r11 == r10) goto L2d
            if (r11 == r9) goto L2b
            r9 = 3
            if (r11 == r9) goto L29
            r9 = 4
            if (r11 == r9) goto L27
            goto L2e
        L27:
            r5 = r8
            goto L2e
        L29:
            r4 = r8
            goto L2e
        L2b:
            r3 = r8
            goto L2e
        L2d:
            r2 = r8
        L2e:
            int r7 = r7 + 1
            goto L12
        L31:
            androidx.constraintlayout.motion.widget.MotionController r1 = r0.mRelativeToController
            r7 = 1073741824(0x40000000, float:2.0)
            if (r1 == 0) goto L60
            float[] r8 = new float[r9]
            float[] r9 = new float[r9]
            r11 = r16
            r1.getCenter(r11, r8, r9)
            r1 = r8[r6]
            r6 = r8[r10]
            double r8 = (double) r1
            double r1 = (double) r2
            double r11 = (double) r3
            double r13 = java.lang.Math.sin(r11)
            double r13 = r13 * r1
            double r8 = r8 + r13
            float r3 = r4 / r7
            double r13 = (double) r3
            double r8 = r8 - r13
            float r3 = (float) r8
            double r8 = (double) r6
            double r11 = java.lang.Math.cos(r11)
            double r1 = r1 * r11
            double r8 = r8 - r1
            float r1 = r5 / r7
            double r1 = (double) r1
            double r8 = r8 - r1
            float r1 = (float) r8
            r2 = r3
            r3 = r1
        L60:
            float r4 = r4 / r7
            float r2 = r2 + r4
            r1 = 0
            float r2 = r2 + r1
            r20[r21] = r2
            int r2 = r21 + 1
            float r5 = r5 / r7
            float r3 = r3 + r5
            float r3 = r3 + r1
            r20[r2] = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionPaths.getCenter(double, int[], double[], float[], int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void getCenter(double r20, int[] r22, double[] r23, float[] r24, double[] r25, float[] r26) {
        /*
            r19 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r19
            r1 = r22
            float r2 = r0.x
            float r3 = r0.y
            float r4 = r0.width
            float r5 = r0.height
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
        L16:
            int r13 = r1.length
            r15 = 1
            if (r8 >= r13) goto L3c
            r6 = r23[r8]
            float r6 = (float) r6
            r13 = r25[r8]
            float r13 = (float) r13
            r14 = r1[r8]
            if (r14 == r15) goto L37
            r7 = 2
            if (r14 == r7) goto L34
            r7 = 3
            if (r14 == r7) goto L31
            r7 = 4
            if (r14 == r7) goto L2e
            goto L39
        L2e:
            r5 = r6
            r12 = r13
            goto L39
        L31:
            r4 = r6
            r10 = r13
            goto L39
        L34:
            r3 = r6
            r11 = r13
            goto L39
        L37:
            r2 = r6
            r9 = r13
        L39:
            int r8 = r8 + 1
            goto L16
        L3c:
            r1 = 1073741824(0x40000000, float:2.0)
            float r10 = r10 / r1
            float r10 = r10 + r9
            float r12 = r12 / r1
            float r12 = r12 + r11
            androidx.constraintlayout.motion.widget.MotionController r6 = r0.mRelativeToController
            if (r6 == 0) goto La9
            r7 = 2
            float[] r8 = new float[r7]
            float[] r7 = new float[r7]
            r12 = r20
            r6.getCenter(r12, r8, r7)
            r6 = 0
            r10 = r8[r6]
            r8 = r8[r15]
            r12 = r7[r6]
            r6 = r7[r15]
            double r13 = (double) r10
            double r1 = (double) r2
            r20 = r6
            double r6 = (double) r3
            double r16 = java.lang.Math.sin(r6)
            double r16 = r16 * r1
            double r13 = r13 + r16
            r3 = 1073741824(0x40000000, float:2.0)
            float r10 = r4 / r3
            r16 = r4
            double r3 = (double) r10
            double r13 = r13 - r3
            float r3 = (float) r13
            double r13 = (double) r8
            double r17 = java.lang.Math.cos(r6)
            double r1 = r1 * r17
            double r13 = r13 - r1
            r1 = 1073741824(0x40000000, float:2.0)
            float r2 = r5 / r1
            double r1 = (double) r2
            double r13 = r13 - r1
            float r1 = (float) r13
            double r12 = (double) r12
            double r8 = (double) r9
            double r17 = java.lang.Math.sin(r6)
            double r17 = r17 * r8
            double r12 = r12 + r17
            double r17 = java.lang.Math.cos(r6)
            double r10 = (double) r11
            double r17 = r17 * r10
            double r12 = r12 + r17
            float r2 = (float) r12
            r4 = r20
            double r12 = (double) r4
            double r17 = java.lang.Math.cos(r6)
            double r8 = r8 * r17
            double r12 = r12 - r8
            double r6 = java.lang.Math.sin(r6)
            double r6 = r6 * r10
            double r12 = r12 + r6
            float r12 = (float) r12
            r10 = r2
            r2 = r3
            r3 = r1
            r1 = 1073741824(0x40000000, float:2.0)
            goto Lab
        La9:
            r16 = r4
        Lab:
            float r4 = r16 / r1
            float r2 = r2 + r4
            r4 = 0
            float r2 = r2 + r4
            r6 = 0
            r24[r6] = r2
            float r5 = r5 / r1
            float r3 = r3 + r5
            float r3 = r3 + r4
            r24[r15] = r3
            r26[r6] = r10
            r26[r15] = r12
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionPaths.getCenter(double, int[], double[], float[], double[], float[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void getCenterVelocity(double r16, int[] r18, double[] r19, float[] r20, int r21) {
        /*
            r15 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r15
            r1 = r18
            float r2 = r0.x
            float r3 = r0.y
            float r4 = r0.width
            float r5 = r0.height
            r6 = 0
            r7 = r6
        L12:
            int r8 = r1.length
            r9 = 2
            r10 = 1
            if (r7 >= r8) goto L31
            r11 = r19[r7]
            float r8 = (float) r11
            r11 = r1[r7]
            if (r11 == r10) goto L2d
            if (r11 == r9) goto L2b
            r9 = 3
            if (r11 == r9) goto L29
            r9 = 4
            if (r11 == r9) goto L27
            goto L2e
        L27:
            r5 = r8
            goto L2e
        L29:
            r4 = r8
            goto L2e
        L2b:
            r3 = r8
            goto L2e
        L2d:
            r2 = r8
        L2e:
            int r7 = r7 + 1
            goto L12
        L31:
            androidx.constraintlayout.motion.widget.MotionController r1 = r0.mRelativeToController
            r7 = 1073741824(0x40000000, float:2.0)
            if (r1 == 0) goto L60
            float[] r8 = new float[r9]
            float[] r9 = new float[r9]
            r11 = r16
            r1.getCenter(r11, r8, r9)
            r1 = r8[r6]
            r6 = r8[r10]
            double r8 = (double) r1
            double r1 = (double) r2
            double r11 = (double) r3
            double r13 = java.lang.Math.sin(r11)
            double r13 = r13 * r1
            double r8 = r8 + r13
            float r3 = r4 / r7
            double r13 = (double) r3
            double r8 = r8 - r13
            float r3 = (float) r8
            double r8 = (double) r6
            double r11 = java.lang.Math.cos(r11)
            double r1 = r1 * r11
            double r8 = r8 - r1
            float r1 = r5 / r7
            double r1 = (double) r1
            double r8 = r8 - r1
            float r1 = (float) r8
            r2 = r3
            r3 = r1
        L60:
            float r4 = r4 / r7
            float r2 = r2 + r4
            r1 = 0
            float r2 = r2 + r1
            r20[r21] = r2
            int r2 = r21 + 1
            float r5 = r5 / r7
            float r3 = r3 + r5
            float r3 = r3 + r1
            r20[r2] = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionPaths.getCenterVelocity(double, int[], double[], float[], int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void getBounds(int[] r7, double[] r8, float[] r9, int r10) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r6.width
            float r1 = r6.height
            r2 = 0
        La:
            int r3 = r7.length
            if (r2 >= r3) goto L1f
            r3 = r8[r2]
            float r3 = (float) r3
            r4 = r7[r2]
            r5 = 3
            if (r4 == r5) goto L1b
            r5 = 4
            if (r4 == r5) goto L19
            goto L1c
        L19:
            r1 = r3
            goto L1c
        L1b:
            r0 = r3
        L1c:
            int r2 = r2 + 1
            goto La
        L1f:
            r9[r10] = r0
            int r10 = r10 + 1
            r9[r10] = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionPaths.getBounds(int[], double[], float[], int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void setView(float r21, android.view.View r22, int[] r23, double[] r24, double[] r25, double[] r26, boolean r27) {
        /*
            Method dump skipped, instruction units count: 433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionPaths.setView(float, android.view.View, int[], double[], double[], double[], boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void getRect(int[] r11, double[] r12, float[] r13, int r14) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r10.x
            float r1 = r10.y
            float r2 = r10.width
            float r3 = r10.height
            r4 = 0
        Le:
            int r5 = r11.length
            if (r4 >= r5) goto L2d
            r5 = r12[r4]
            float r5 = (float) r5
            r6 = r11[r4]
            r7 = 1
            if (r6 == r7) goto L29
            r7 = 2
            if (r6 == r7) goto L27
            r7 = 3
            if (r6 == r7) goto L25
            r7 = 4
            if (r6 == r7) goto L23
            goto L2a
        L23:
            r3 = r5
            goto L2a
        L25:
            r2 = r5
            goto L2a
        L27:
            r1 = r5
            goto L2a
        L29:
            r0 = r5
        L2a:
            int r4 = r4 + 1
            goto Le
        L2d:
            androidx.constraintlayout.motion.widget.MotionController r11 = r10.mRelativeToController
            if (r11 == 0) goto L58
            float r11 = r11.getCenterX()
            androidx.constraintlayout.motion.widget.MotionController r12 = r10.mRelativeToController
            float r12 = r12.getCenterY()
            double r4 = (double) r11
            double r6 = (double) r0
            double r0 = (double) r1
            double r8 = java.lang.Math.sin(r0)
            double r8 = r8 * r6
            double r4 = r4 + r8
            r11 = 1073741824(0x40000000, float:2.0)
            float r8 = r2 / r11
            double r8 = (double) r8
            double r4 = r4 - r8
            float r4 = (float) r4
            double r8 = (double) r12
            double r0 = java.lang.Math.cos(r0)
            double r6 = r6 * r0
            double r8 = r8 - r6
            float r11 = r3 / r11
            double r11 = (double) r11
            double r8 = r8 - r11
            float r1 = (float) r8
            r0 = r4
        L58:
            float r2 = r2 + r0
            float r3 = r3 + r1
            r11 = 2143289344(0x7fc00000, float:NaN)
            java.lang.Float.isNaN(r11)
            java.lang.Float.isNaN(r11)
            r11 = 0
            float r12 = r0 + r11
            float r4 = r1 + r11
            float r5 = r2 + r11
            float r1 = r1 + r11
            float r2 = r2 + r11
            float r6 = r3 + r11
            float r0 = r0 + r11
            float r3 = r3 + r11
            int r11 = r14 + 1
            r13[r14] = r12
            int r12 = r14 + 2
            r13[r11] = r4
            int r11 = r14 + 3
            r13[r12] = r5
            int r12 = r14 + 4
            r13[r11] = r1
            int r11 = r14 + 5
            r13[r12] = r2
            int r12 = r14 + 6
            r13[r11] = r6
            int r14 = r14 + 7
            r13[r12] = r0
            r13[r14] = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionPaths.getRect(int[], double[], float[], int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void setDpDt(float r13, float r14, float[] r15, int[] r16, double[] r17, double[] r18) {
        /*
            r12 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r16
            r1 = 0
            r2 = 0
            r4 = r1
            r5 = r4
            r6 = r5
            r7 = r6
            r3 = r2
        Le:
            int r8 = r0.length
            r9 = 1
            if (r3 >= r8) goto L2f
            r10 = r17[r3]
            float r8 = (float) r10
            r10 = r18[r3]
            r10 = r0[r3]
            if (r10 == r9) goto L2b
            r9 = 2
            if (r10 == r9) goto L29
            r9 = 3
            if (r10 == r9) goto L27
            r9 = 4
            if (r10 == r9) goto L25
            goto L2c
        L25:
            r7 = r8
            goto L2c
        L27:
            r5 = r8
            goto L2c
        L29:
            r6 = r8
            goto L2c
        L2b:
            r4 = r8
        L2c:
            int r3 = r3 + 1
            goto Le
        L2f:
            float r0 = r1 * r5
            r3 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r3
            float r4 = r4 - r0
            float r0 = r1 * r7
            float r0 = r0 / r3
            float r6 = r6 - r0
            r0 = 1065353216(0x3f800000, float:1.0)
            float r5 = r5 * r0
            float r7 = r7 * r0
            float r5 = r5 + r4
            float r7 = r7 + r6
            float r3 = r0 - r13
            float r4 = r4 * r3
            float r5 = r5 * r13
            float r4 = r4 + r5
            float r4 = r4 + r1
            r15[r2] = r4
            float r0 = r0 - r14
            float r6 = r6 * r0
            float r7 = r7 * r14
            float r6 = r6 + r7
            float r6 = r6 + r1
            r15[r9] = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionPaths.setDpDt(float, float, float[], int[], double[], double[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void fillStandard(double[] r10, int[] r11) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r9.position
            float r1 = r9.x
            float r2 = r9.y
            float r3 = r9.width
            float r4 = r9.height
            float r5 = r9.mPathRotate
            r6 = 6
            float[] r7 = new float[r6]
            r8 = 0
            r7[r8] = r0
            r0 = 1
            r7[r0] = r1
            r0 = 2
            r7[r0] = r2
            r0 = 3
            r7[r0] = r3
            r0 = 4
            r7[r0] = r4
            r0 = 5
            r7[r0] = r5
            r0 = r8
        L27:
            int r1 = r11.length
            if (r8 >= r1) goto L39
            r1 = r11[r8]
            if (r1 >= r6) goto L36
            int r2 = r0 + 1
            r1 = r7[r1]
            double r3 = (double) r1
            r10[r0] = r3
            r0 = r2
        L36:
            int r8 = r8 + 1
            goto L27
        L39:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionPaths.fillStandard(double[], int[]):void");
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionPaths.hasCustomData(java.lang.String):boolean");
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
            if (r2 != 0) goto L11
            r2 = 0
            return r2
        L11:
            int r2 = r2.numberOfInterpolatedValues()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionPaths.getCustomDataCount(java.lang.String):int");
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
            r0 = 0
            if (r6 != 0) goto L11
            return r0
        L11:
            int r1 = r6.numberOfInterpolatedValues()
            r2 = 1
            if (r1 != r2) goto L20
            float r6 = r6.getValueToInterpolate()
            double r0 = (double) r6
            r7[r8] = r0
            return r2
        L20:
            int r1 = r6.numberOfInterpolatedValues()
            float[] r2 = new float[r1]
            r6.getValuesToInterpolate(r2)
        L29:
            if (r0 >= r1) goto L36
            int r6 = r8 + 1
            r3 = r2[r0]
            double r3 = (double) r3
            r7[r8] = r3
            int r0 = r0 + 1
            r8 = r6
            goto L29
        L36:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionPaths.getCustomData(java.lang.String, double[], int):int");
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionPaths.setBounds(float, float, float, float):void");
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
    public int compareTo2(androidx.constraintlayout.motion.widget.MotionPaths r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionPaths.compareTo2(androidx.constraintlayout.motion.widget.MotionPaths):int");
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
            androidx.constraintlayout.widget.ConstraintSet$Motion r0 = r5.motion
            java.lang.String r0 = r0.mTransitionEasing
            androidx.constraintlayout.core.motion.utils.Easing r0 = androidx.constraintlayout.core.motion.utils.Easing.getInterpolator(r0)
            r4.mKeyFrameEasing = r0
            androidx.constraintlayout.widget.ConstraintSet$Motion r0 = r5.motion
            int r0 = r0.mPathMotionArc
            r4.mPathMotionArc = r0
            androidx.constraintlayout.widget.ConstraintSet$Motion r0 = r5.motion
            int r0 = r0.mAnimateRelativeTo
            r4.mAnimateRelativeTo = r0
            androidx.constraintlayout.widget.ConstraintSet$Motion r0 = r5.motion
            float r0 = r0.mPathRotate
            r4.mPathRotate = r0
            androidx.constraintlayout.widget.ConstraintSet$Motion r0 = r5.motion
            int r0 = r0.mDrawPath
            r4.mDrawPath = r0
            androidx.constraintlayout.widget.ConstraintSet$Motion r0 = r5.motion
            int r0 = r0.mAnimateCircleAngleTo
            r4.mAnimateCircleAngleTo = r0
            androidx.constraintlayout.widget.ConstraintSet$PropertySet r0 = r5.propertySet
            float r0 = r0.mProgress
            r4.mProgress = r0
            androidx.constraintlayout.widget.ConstraintSet$Layout r0 = r5.layout
            float r0 = r0.circleAngle
            r4.mRelativeAngle = r0
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.ConstraintAttribute> r0 = r5.mCustomConstraints
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        L43:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L65
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.ConstraintAttribute> r2 = r5.mCustomConstraints
            java.lang.Object r2 = r2.get(r1)
            androidx.constraintlayout.widget.ConstraintAttribute r2 = (androidx.constraintlayout.widget.ConstraintAttribute) r2
            if (r2 == 0) goto L43
            boolean r3 = r2.isContinuous()
            if (r3 == 0) goto L43
            java.util.LinkedHashMap<java.lang.String, androidx.constraintlayout.widget.ConstraintAttribute> r3 = r4.attributes
            r3.put(r1, r2)
            goto L43
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionPaths.applyParameters(androidx.constraintlayout.widget.ConstraintSet$Constraint):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void configureRelativeTo(androidx.constraintlayout.motion.widget.MotionController r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r2.mProgress
            double r0 = (double) r0
            r3.getPos(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionPaths.configureRelativeTo(androidx.constraintlayout.motion.widget.MotionController):void");
    }
}
