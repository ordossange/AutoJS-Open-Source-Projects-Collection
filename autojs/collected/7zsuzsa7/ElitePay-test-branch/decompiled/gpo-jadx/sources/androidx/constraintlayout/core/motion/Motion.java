package androidx.constraintlayout.core.motion;

import androidx.constraintlayout.core.motion.key.MotionKey;
import androidx.constraintlayout.core.motion.key.MotionKeyTrigger;
import androidx.constraintlayout.core.motion.utils.CurveFit;
import androidx.constraintlayout.core.motion.utils.DifferentialInterpolator;
import androidx.constraintlayout.core.motion.utils.KeyCycleOscillator;
import androidx.constraintlayout.core.motion.utils.Rect;
import androidx.constraintlayout.core.motion.utils.SplineSet;
import androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class Motion implements TypedValues {
    static final int BOUNCE = 4;
    private static final boolean DEBUG = false;
    public static final int DRAW_PATH_AS_CONFIGURED = 4;
    public static final int DRAW_PATH_BASIC = 1;
    public static final int DRAW_PATH_CARTESIAN = 3;
    public static final int DRAW_PATH_NONE = 0;
    public static final int DRAW_PATH_RECTANGLE = 5;
    public static final int DRAW_PATH_RELATIVE = 2;
    public static final int DRAW_PATH_SCREEN = 6;
    static final int EASE_IN = 1;
    static final int EASE_IN_OUT = 0;
    static final int EASE_OUT = 2;
    private static final boolean FAVOR_FIXED_SIZE_VIEWS = false;
    public static final int HORIZONTAL_PATH_X = 2;
    public static final int HORIZONTAL_PATH_Y = 3;
    private static final int INTERPOLATOR_REFERENCE_ID = -2;
    private static final int INTERPOLATOR_UNDEFINED = -3;
    static final int LINEAR = 3;
    static final int OVERSHOOT = 5;
    public static final int PATH_PERCENT = 0;
    public static final int PATH_PERPENDICULAR = 1;
    public static final int ROTATION_LEFT = 2;
    public static final int ROTATION_RIGHT = 1;
    private static final int SPLINE_STRING = -1;
    private static final String TAG = "MotionController";
    public static final int VERTICAL_PATH_X = 4;
    public static final int VERTICAL_PATH_Y = 5;
    private int MAX_DIMENSION;
    String[] attributeTable;
    private CurveFit mArcSpline;
    private int[] mAttributeInterpolatorCount;
    private String[] mAttributeNames;
    private HashMap<String, SplineSet> mAttributesMap;
    String mConstraintTag;
    float mCurrentCenterX;
    float mCurrentCenterY;
    private int mCurveFitType;
    private HashMap<String, KeyCycleOscillator> mCycleMap;
    private MotionPaths mEndMotionPath;
    private MotionConstrainedPoint mEndPoint;
    int mId;
    private double[] mInterpolateData;
    private int[] mInterpolateVariables;
    private double[] mInterpolateVelocity;
    private ArrayList<MotionKey> mKeyList;
    private MotionKeyTrigger[] mKeyTriggers;
    private ArrayList<MotionPaths> mMotionPaths;
    float mMotionStagger;
    private boolean mNoMovement;
    private int mPathMotionArc;
    private DifferentialInterpolator mQuantizeMotionInterpolator;
    private float mQuantizeMotionPhase;
    private int mQuantizeMotionSteps;
    private CurveFit[] mSpline;
    float mStaggerOffset;
    float mStaggerScale;
    private MotionPaths mStartMotionPath;
    private MotionConstrainedPoint mStartPoint;
    Rect mTempRect;
    private HashMap<String, TimeCycleSplineSet> mTimeCycleAttributesMap;
    private int mTransformPivotTarget;
    private MotionWidget mTransformPivotView;
    private float[] mValuesBuff;
    private float[] mVelocity;
    MotionWidget mView;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void endTrigger(boolean r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.endTrigger(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public int getId(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.getId(java.lang.String):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int r2, float r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.setValue(int, float):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.setValue(int, boolean):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getTransformPivotTarget() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mTransformPivotTarget
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.getTransformPivotTarget():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTransformPivotTarget(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mTransformPivotTarget = r2
            r2 = 0
            r1.mTransformPivotView = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.setTransformPivotTarget(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.constraintlayout.core.motion.MotionPaths getKeyFrame(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.constraintlayout.core.motion.MotionPaths> r0 = r1.mMotionPaths
            java.lang.Object r2 = r0.get(r2)
            androidx.constraintlayout.core.motion.MotionPaths r2 = (androidx.constraintlayout.core.motion.MotionPaths) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.getKeyFrame(int):androidx.constraintlayout.core.motion.MotionPaths");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Motion(androidx.constraintlayout.core.motion.MotionWidget r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>()
            androidx.constraintlayout.core.motion.utils.Rect r0 = new androidx.constraintlayout.core.motion.utils.Rect
            r0.<init>()
            r3.mTempRect = r0
            r0 = -1
            r3.mCurveFitType = r0
            androidx.constraintlayout.core.motion.MotionPaths r1 = new androidx.constraintlayout.core.motion.MotionPaths
            r1.<init>()
            r3.mStartMotionPath = r1
            androidx.constraintlayout.core.motion.MotionPaths r1 = new androidx.constraintlayout.core.motion.MotionPaths
            r1.<init>()
            r3.mEndMotionPath = r1
            androidx.constraintlayout.core.motion.MotionConstrainedPoint r1 = new androidx.constraintlayout.core.motion.MotionConstrainedPoint
            r1.<init>()
            r3.mStartPoint = r1
            androidx.constraintlayout.core.motion.MotionConstrainedPoint r1 = new androidx.constraintlayout.core.motion.MotionConstrainedPoint
            r1.<init>()
            r3.mEndPoint = r1
            r1 = 2143289344(0x7fc00000, float:NaN)
            r3.mMotionStagger = r1
            r2 = 0
            r3.mStaggerOffset = r2
            r2 = 1065353216(0x3f800000, float:1.0)
            r3.mStaggerScale = r2
            r2 = 4
            r3.MAX_DIMENSION = r2
            float[] r2 = new float[r2]
            r3.mValuesBuff = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r3.mMotionPaths = r2
            r2 = 1
            float[] r2 = new float[r2]
            r3.mVelocity = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r3.mKeyList = r2
            r3.mPathMotionArc = r0
            r3.mTransformPivotTarget = r0
            r2 = 0
            r3.mTransformPivotView = r2
            r3.mQuantizeMotionSteps = r0
            r3.mQuantizeMotionPhase = r1
            r3.mQuantizeMotionInterpolator = r2
            r0 = 0
            r3.mNoMovement = r0
            r3.setView(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.<init>(androidx.constraintlayout.core.motion.MotionWidget):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getStartX() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.motion.MotionPaths r0 = r1.mStartMotionPath
            float r0 = r0.x
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.getStartX():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getStartY() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.motion.MotionPaths r0 = r1.mStartMotionPath
            float r0 = r0.y
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.getStartY():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getFinalX() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.motion.MotionPaths r0 = r1.mEndMotionPath
            float r0 = r0.x
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.getFinalX():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getFinalY() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.motion.MotionPaths r0 = r1.mEndMotionPath
            float r0 = r0.y
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.getFinalY():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getStartWidth() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.motion.MotionPaths r0 = r1.mStartMotionPath
            float r0 = r0.width
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.getStartWidth():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getStartHeight() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.motion.MotionPaths r0 = r1.mStartMotionPath
            float r0 = r0.height
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.getStartHeight():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getFinalWidth() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.motion.MotionPaths r0 = r1.mEndMotionPath
            float r0 = r0.width
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.getFinalWidth():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getFinalHeight() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.motion.MotionPaths r0 = r1.mEndMotionPath
            float r0 = r0.height
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.getFinalHeight():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getAnimateRelativeTo() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.motion.MotionPaths r0 = r1.mStartMotionPath
            int r0 = r0.mAnimateRelativeTo
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.getAnimateRelativeTo():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setupRelative(androidx.constraintlayout.core.motion.Motion r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.motion.MotionPaths r0 = r2.mStartMotionPath
            androidx.constraintlayout.core.motion.MotionPaths r1 = r3.mStartMotionPath
            r0.setupRelative(r3, r1)
            androidx.constraintlayout.core.motion.MotionPaths r0 = r2.mEndMotionPath
            androidx.constraintlayout.core.motion.MotionPaths r1 = r3.mEndMotionPath
            r0.setupRelative(r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.setupRelative(androidx.constraintlayout.core.motion.Motion):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getCenterX() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mCurrentCenterX
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.getCenterX():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getCenterY() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mCurrentCenterY
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.getCenterY():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void getCenter(double r10, float[] r12, float[] r13) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 4
            double[] r5 = new double[r0]
            double[] r7 = new double[r0]
            androidx.constraintlayout.core.motion.utils.CurveFit[] r0 = r9.mSpline
            r1 = 0
            r0 = r0[r1]
            r0.getPos(r10, r5)
            androidx.constraintlayout.core.motion.utils.CurveFit[] r0 = r9.mSpline
            r0 = r0[r1]
            r0.getSlope(r10, r7)
            r0 = 0
            java.util.Arrays.fill(r13, r0)
            androidx.constraintlayout.core.motion.MotionPaths r1 = r9.mStartMotionPath
            int[] r4 = r9.mInterpolateVariables
            r2 = r10
            r6 = r12
            r8 = r13
            r1.getCenter(r2, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.getCenter(double, float[], float[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void buildPath(float[] r19, int r20) {
        /*
            Method dump skipped, instruction units count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.buildPath(float[], int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    double[] getPos(double r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.motion.utils.CurveFit[] r0 = r3.mSpline
            r1 = 0
            r0 = r0[r1]
            double[] r1 = r3.mInterpolateData
            r0.getPos(r4, r1)
            androidx.constraintlayout.core.motion.utils.CurveFit r0 = r3.mArcSpline
            if (r0 == 0) goto L1b
            double[] r1 = r3.mInterpolateData
            int r2 = r1.length
            if (r2 <= 0) goto L1b
            r0.getPos(r4, r1)
        L1b:
            double[] r4 = r3.mInterpolateData
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.getPos(double):double[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void buildBounds(float[] r17, int r18) {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.buildBounds(float[], int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private float getPreCycleDistance() {
        /*
            r20 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r20
            r1 = 2
            float[] r1 = new float[r1]
            r2 = 99
            float r2 = (float) r2
            r9 = 1065353216(0x3f800000, float:1.0)
            float r10 = r9 / r2
            r2 = 0
            r12 = 0
            r13 = r2
            r15 = r13
            r8 = r12
            r7 = 0
        L18:
            r2 = 100
            if (r8 >= r2) goto Laf
            float r2 = (float) r8
            float r2 = r2 * r10
            double r3 = (double) r2
            androidx.constraintlayout.core.motion.MotionPaths r5 = r0.mStartMotionPath
            androidx.constraintlayout.core.motion.utils.Easing r5 = r5.mKeyFrameEasing
            java.util.ArrayList<androidx.constraintlayout.core.motion.MotionPaths> r6 = r0.mMotionPaths
            java.util.Iterator r6 = r6.iterator()
            r17 = 2143289344(0x7fc00000, float:NaN)
            r18 = 0
        L2d:
            boolean r19 = r6.hasNext()
            if (r19 == 0) goto L59
            java.lang.Object r19 = r6.next()
            r9 = r19
            androidx.constraintlayout.core.motion.MotionPaths r9 = (androidx.constraintlayout.core.motion.MotionPaths) r9
            androidx.constraintlayout.core.motion.utils.Easing r11 = r9.mKeyFrameEasing
            if (r11 == 0) goto L56
            float r11 = r9.time
            int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r11 >= 0) goto L4c
            androidx.constraintlayout.core.motion.utils.Easing r5 = r9.mKeyFrameEasing
            float r9 = r9.time
            r18 = r9
            goto L56
        L4c:
            boolean r11 = java.lang.Float.isNaN(r17)
            if (r11 == 0) goto L56
            float r9 = r9.time
            r17 = r9
        L56:
            r9 = 1065353216(0x3f800000, float:1.0)
            goto L2d
        L59:
            if (r5 == 0) goto L75
            boolean r3 = java.lang.Float.isNaN(r17)
            if (r3 == 0) goto L63
            r17 = 1065353216(0x3f800000, float:1.0)
        L63:
            float r2 = r2 - r18
            float r17 = r17 - r18
            float r2 = r2 / r17
            double r2 = (double) r2
            double r2 = r5.get(r2)
            float r2 = (float) r2
            float r2 = r2 * r17
            float r2 = r2 + r18
            double r2 = (double) r2
            r3 = r2
        L75:
            androidx.constraintlayout.core.motion.utils.CurveFit[] r2 = r0.mSpline
            r2 = r2[r12]
            double[] r5 = r0.mInterpolateData
            r2.getPos(r3, r5)
            androidx.constraintlayout.core.motion.MotionPaths r2 = r0.mStartMotionPath
            int[] r5 = r0.mInterpolateVariables
            double[] r6 = r0.mInterpolateData
            r9 = 0
            r11 = r7
            r7 = r1
            r17 = r8
            r8 = r9
            r2.getCenter(r3, r5, r6, r7, r8)
            r2 = 1
            if (r17 <= 0) goto La1
            double r3 = (double) r11
            r5 = r1[r2]
            double r5 = (double) r5
            double r5 = r15 - r5
            r7 = r1[r12]
            double r7 = (double) r7
            double r13 = r13 - r7
            double r5 = java.lang.Math.hypot(r5, r13)
            double r3 = r3 + r5
            float r7 = (float) r3
            goto La2
        La1:
            r7 = r11
        La2:
            r3 = r1[r12]
            double r13 = (double) r3
            r2 = r1[r2]
            double r2 = (double) r2
            int r8 = r17 + 1
            r15 = r2
            r9 = 1065353216(0x3f800000, float:1.0)
            goto L18
        Laf:
            r11 = r7
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.getPreCycleDistance():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    androidx.constraintlayout.core.motion.key.MotionKeyPosition getPositionKeyframe(int r12, int r13, float r14, float r15) {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.motion.utils.FloatRect r7 = new androidx.constraintlayout.core.motion.utils.FloatRect
            r7.<init>()
            androidx.constraintlayout.core.motion.MotionPaths r0 = r11.mStartMotionPath
            float r0 = r0.x
            r7.left = r0
            androidx.constraintlayout.core.motion.MotionPaths r0 = r11.mStartMotionPath
            float r0 = r0.y
            r7.top = r0
            float r0 = r7.left
            androidx.constraintlayout.core.motion.MotionPaths r1 = r11.mStartMotionPath
            float r1 = r1.width
            float r0 = r0 + r1
            r7.right = r0
            float r0 = r7.top
            androidx.constraintlayout.core.motion.MotionPaths r1 = r11.mStartMotionPath
            float r1 = r1.height
            float r0 = r0 + r1
            r7.bottom = r0
            androidx.constraintlayout.core.motion.utils.FloatRect r8 = new androidx.constraintlayout.core.motion.utils.FloatRect
            r8.<init>()
            androidx.constraintlayout.core.motion.MotionPaths r0 = r11.mEndMotionPath
            float r0 = r0.x
            r8.left = r0
            androidx.constraintlayout.core.motion.MotionPaths r0 = r11.mEndMotionPath
            float r0 = r0.y
            r8.top = r0
            float r0 = r8.left
            androidx.constraintlayout.core.motion.MotionPaths r1 = r11.mEndMotionPath
            float r1 = r1.width
            float r0 = r0 + r1
            r8.right = r0
            float r0 = r8.top
            androidx.constraintlayout.core.motion.MotionPaths r1 = r11.mEndMotionPath
            float r1 = r1.height
            float r0 = r0 + r1
            r8.bottom = r0
            java.util.ArrayList<androidx.constraintlayout.core.motion.key.MotionKey> r0 = r11.mKeyList
            java.util.Iterator r9 = r0.iterator()
        L51:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L72
            java.lang.Object r0 = r9.next()
            androidx.constraintlayout.core.motion.key.MotionKey r0 = (androidx.constraintlayout.core.motion.key.MotionKey) r0
            boolean r1 = r0 instanceof androidx.constraintlayout.core.motion.key.MotionKeyPosition
            if (r1 == 0) goto L51
            r10 = r0
            androidx.constraintlayout.core.motion.key.MotionKeyPosition r10 = (androidx.constraintlayout.core.motion.key.MotionKeyPosition) r10
            r0 = r10
            r1 = r12
            r2 = r13
            r3 = r7
            r4 = r8
            r5 = r14
            r6 = r15
            boolean r0 = r0.intersects(r1, r2, r3, r4, r5, r6)
            if (r0 == 0) goto L51
            return r10
        L72:
            r12 = 0
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.getPositionKeyframe(int, int, float, float):androidx.constraintlayout.core.motion.key.MotionKeyPosition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int buildKeyFrames(float[] r10, int[] r11, int[] r12) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r10 == 0) goto L73
            androidx.constraintlayout.core.motion.utils.CurveFit[] r1 = r9.mSpline
            r1 = r1[r0]
            double[] r1 = r1.getTimePoints()
            if (r11 == 0) goto L2d
            java.util.ArrayList<androidx.constraintlayout.core.motion.MotionPaths> r2 = r9.mMotionPaths
            java.util.Iterator r2 = r2.iterator()
            r3 = r0
        L19:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L2d
            java.lang.Object r4 = r2.next()
            androidx.constraintlayout.core.motion.MotionPaths r4 = (androidx.constraintlayout.core.motion.MotionPaths) r4
            int r5 = r3 + 1
            int r4 = r4.mMode
            r11[r3] = r4
            r3 = r5
            goto L19
        L2d:
            if (r12 == 0) goto L4e
            java.util.ArrayList<androidx.constraintlayout.core.motion.MotionPaths> r11 = r9.mMotionPaths
            java.util.Iterator r11 = r11.iterator()
            r2 = r0
        L36:
            boolean r3 = r11.hasNext()
            if (r3 == 0) goto L4e
            java.lang.Object r3 = r11.next()
            androidx.constraintlayout.core.motion.MotionPaths r3 = (androidx.constraintlayout.core.motion.MotionPaths) r3
            int r4 = r2 + 1
            r5 = 1120403456(0x42c80000, float:100.0)
            float r3 = r3.position
            float r3 = r3 * r5
            int r3 = (int) r3
            r12[r2] = r3
            r2 = r4
            goto L36
        L4e:
            r11 = r0
            r12 = r11
        L50:
            int r2 = r1.length
            if (r11 >= r2) goto L70
            androidx.constraintlayout.core.motion.utils.CurveFit[] r2 = r9.mSpline
            r2 = r2[r0]
            r3 = r1[r11]
            double[] r5 = r9.mInterpolateData
            r2.getPos(r3, r5)
            androidx.constraintlayout.core.motion.MotionPaths r2 = r9.mStartMotionPath
            r3 = r1[r11]
            int[] r5 = r9.mInterpolateVariables
            double[] r6 = r9.mInterpolateData
            r7 = r10
            r8 = r12
            r2.getCenter(r3, r5, r6, r7, r8)
            int r12 = r12 + 2
            int r11 = r11 + 1
            goto L50
        L70:
            int r12 = r12 / 2
            return r12
        L73:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.buildKeyFrames(float[], int[], int[]):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int buildKeyBounds(float[] r8, int[] r9) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r8 == 0) goto L4e
            androidx.constraintlayout.core.motion.utils.CurveFit[] r1 = r7.mSpline
            r1 = r1[r0]
            double[] r1 = r1.getTimePoints()
            if (r9 == 0) goto L2d
            java.util.ArrayList<androidx.constraintlayout.core.motion.MotionPaths> r2 = r7.mMotionPaths
            java.util.Iterator r2 = r2.iterator()
            r3 = r0
        L19:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L2d
            java.lang.Object r4 = r2.next()
            androidx.constraintlayout.core.motion.MotionPaths r4 = (androidx.constraintlayout.core.motion.MotionPaths) r4
            int r5 = r3 + 1
            int r4 = r4.mMode
            r9[r3] = r4
            r3 = r5
            goto L19
        L2d:
            r9 = r0
            r2 = r9
        L2f:
            int r3 = r1.length
            if (r9 >= r3) goto L4b
            androidx.constraintlayout.core.motion.utils.CurveFit[] r3 = r7.mSpline
            r3 = r3[r0]
            r4 = r1[r9]
            double[] r6 = r7.mInterpolateData
            r3.getPos(r4, r6)
            androidx.constraintlayout.core.motion.MotionPaths r3 = r7.mStartMotionPath
            int[] r4 = r7.mInterpolateVariables
            double[] r5 = r7.mInterpolateData
            r3.getBounds(r4, r5, r8, r2)
            int r2 = r2 + 2
            int r9 = r9 + 1
            goto L2f
        L4b:
            int r2 = r2 / 2
            return r2
        L4e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.buildKeyBounds(float[], int[]):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int getAttributeValues(java.lang.String r2, float[] r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashMap<java.lang.String, androidx.constraintlayout.core.motion.utils.SplineSet> r4 = r1.mAttributesMap
            java.lang.Object r2 = r4.get(r2)
            androidx.constraintlayout.core.motion.utils.SplineSet r2 = (androidx.constraintlayout.core.motion.utils.SplineSet) r2
            if (r2 != 0) goto L11
            r2 = -1
            return r2
        L11:
            r4 = 0
        L12:
            int r0 = r3.length
            if (r4 >= r0) goto L24
            int r0 = r3.length
            int r0 = r0 + (-1)
            int r0 = r4 / r0
            float r0 = (float) r0
            float r0 = r2.get(r0)
            r3[r4] = r0
            int r4 = r4 + 1
            goto L12
        L24:
            int r2 = r3.length
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.getAttributeValues(java.lang.String, float[], int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void buildRect(float r4, float[] r5, int r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            float r4 = r3.getAdjustedPosition(r4, r0)
            androidx.constraintlayout.core.motion.utils.CurveFit[] r0 = r3.mSpline
            r1 = 0
            r0 = r0[r1]
            double r1 = (double) r4
            double[] r4 = r3.mInterpolateData
            r0.getPos(r1, r4)
            androidx.constraintlayout.core.motion.MotionPaths r4 = r3.mStartMotionPath
            int[] r0 = r3.mInterpolateVariables
            double[] r1 = r3.mInterpolateData
            r4.getRect(r0, r1, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.buildRect(float, float[], int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void buildRectangles(float[] r8, int r9) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r9 + (-1)
            float r0 = (float) r0
            r1 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1 / r0
            r0 = 0
            r2 = r0
        Ld:
            if (r2 >= r9) goto L2e
            float r3 = (float) r2
            float r3 = r3 * r1
            r4 = 0
            float r3 = r7.getAdjustedPosition(r3, r4)
            androidx.constraintlayout.core.motion.utils.CurveFit[] r4 = r7.mSpline
            r4 = r4[r0]
            double r5 = (double) r3
            double[] r3 = r7.mInterpolateData
            r4.getPos(r5, r3)
            androidx.constraintlayout.core.motion.MotionPaths r3 = r7.mStartMotionPath
            int[] r4 = r7.mInterpolateVariables
            double[] r5 = r7.mInterpolateData
            int r6 = r2 * 8
            r3.getRect(r4, r5, r8, r6)
            int r2 = r2 + 1
            goto Ld
        L2e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.buildRectangles(float[], int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    float getKeyFrameParameter(int r10, float r11, float r12) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.motion.MotionPaths r0 = r9.mEndMotionPath
            float r0 = r0.x
            androidx.constraintlayout.core.motion.MotionPaths r1 = r9.mStartMotionPath
            float r1 = r1.x
            float r0 = r0 - r1
            androidx.constraintlayout.core.motion.MotionPaths r1 = r9.mEndMotionPath
            float r1 = r1.y
            androidx.constraintlayout.core.motion.MotionPaths r2 = r9.mStartMotionPath
            float r2 = r2.y
            float r1 = r1 - r2
            androidx.constraintlayout.core.motion.MotionPaths r2 = r9.mStartMotionPath
            float r2 = r2.x
            androidx.constraintlayout.core.motion.MotionPaths r3 = r9.mStartMotionPath
            float r3 = r3.width
            r4 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r4
            float r2 = r2 + r3
            androidx.constraintlayout.core.motion.MotionPaths r3 = r9.mStartMotionPath
            float r3 = r3.y
            androidx.constraintlayout.core.motion.MotionPaths r5 = r9.mStartMotionPath
            float r5 = r5.height
            float r5 = r5 / r4
            float r3 = r3 + r5
            double r4 = (double) r0
            double r6 = (double) r1
            double r4 = java.lang.Math.hypot(r4, r6)
            float r4 = (float) r4
            double r5 = (double) r4
            r7 = 4502148214488346440(0x3e7ad7f29abcaf48, double:1.0E-7)
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 >= 0) goto L41
            r10 = 2143289344(0x7fc00000, float:NaN)
            return r10
        L41:
            float r11 = r11 - r2
            float r12 = r12 - r3
            double r2 = (double) r11
            double r5 = (double) r12
            double r2 = java.lang.Math.hypot(r2, r5)
            float r2 = (float) r2
            r3 = 0
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L50
            return r3
        L50:
            float r2 = r11 * r0
            float r5 = r12 * r1
            float r2 = r2 + r5
            if (r10 == 0) goto L79
            r5 = 1
            if (r10 == r5) goto L6f
            r2 = 2
            if (r10 == r2) goto L6d
            r2 = 3
            if (r10 == r2) goto L6b
            r0 = 4
            if (r10 == r0) goto L69
            r11 = 5
            if (r10 == r11) goto L67
            return r3
        L67:
            float r12 = r12 / r1
            return r12
        L69:
            float r11 = r11 / r1
            return r11
        L6b:
            float r12 = r12 / r0
            return r12
        L6d:
            float r11 = r11 / r0
            return r11
        L6f:
            float r4 = r4 * r4
            float r2 = r2 * r2
            float r4 = r4 - r2
            double r10 = (double) r4
            double r10 = java.lang.Math.sqrt(r10)
            float r10 = (float) r10
            return r10
        L79:
            float r2 = r2 / r4
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.getKeyFrameParameter(int, float, float):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void insertKey(androidx.constraintlayout.core.motion.MotionPaths r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.constraintlayout.core.motion.MotionPaths> r0 = r5.mMotionPaths
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        Lc:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L22
            java.lang.Object r2 = r0.next()
            androidx.constraintlayout.core.motion.MotionPaths r2 = (androidx.constraintlayout.core.motion.MotionPaths) r2
            float r3 = r6.position
            float r4 = r2.position
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 != 0) goto Lc
            r1 = r2
            goto Lc
        L22:
            if (r1 == 0) goto L29
            java.util.ArrayList<androidx.constraintlayout.core.motion.MotionPaths> r0 = r5.mMotionPaths
            r0.remove(r1)
        L29:
            java.util.ArrayList<androidx.constraintlayout.core.motion.MotionPaths> r0 = r5.mMotionPaths
            int r0 = java.util.Collections.binarySearch(r0, r6)
            if (r0 != 0) goto L4d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = " KeyPath position \""
            r1.<init>(r2)
            float r2 = r6.position
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = "\" outside of range"
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "MotionController"
            androidx.constraintlayout.core.motion.utils.Utils.loge(r2, r1)
        L4d:
            java.util.ArrayList<androidx.constraintlayout.core.motion.MotionPaths> r1 = r5.mMotionPaths
            int r0 = -r0
            int r0 = r0 + (-1)
            r1.add(r0, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.insertKey(androidx.constraintlayout.core.motion.MotionPaths):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void addKeys(java.util.ArrayList<androidx.constraintlayout.core.motion.key.MotionKey> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.constraintlayout.core.motion.key.MotionKey> r0 = r1.mKeyList
            r0.addAll(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.addKeys(java.util.ArrayList):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addKey(androidx.constraintlayout.core.motion.key.MotionKey r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.constraintlayout.core.motion.key.MotionKey> r0 = r1.mKeyList
            r0.add(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.addKey(androidx.constraintlayout.core.motion.key.MotionKey):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setPathMotionArc(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mPathMotionArc = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.setPathMotionArc(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setup(int r20, int r21, float r22, long r23) {
        /*
            Method dump skipped, instruction units count: 1282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.setup(int, int, float, long):void");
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
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = " start: x: "
            r0.<init>(r1)
            androidx.constraintlayout.core.motion.MotionPaths r1 = r3.mStartMotionPath
            float r1 = r1.x
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = " y: "
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.constraintlayout.core.motion.MotionPaths r2 = r3.mStartMotionPath
            float r2 = r2.y
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r2 = " end: x: "
            java.lang.StringBuilder r0 = r0.append(r2)
            androidx.constraintlayout.core.motion.MotionPaths r2 = r3.mEndMotionPath
            float r2 = r2.x
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.constraintlayout.core.motion.MotionPaths r1 = r3.mEndMotionPath
            float r1 = r1.y
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.toString():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void readView(androidx.constraintlayout.core.motion.MotionPaths r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.motion.MotionWidget r0 = r4.mView
            int r0 = r0.getX()
            float r0 = (float) r0
            androidx.constraintlayout.core.motion.MotionWidget r1 = r4.mView
            int r1 = r1.getY()
            float r1 = (float) r1
            androidx.constraintlayout.core.motion.MotionWidget r2 = r4.mView
            int r2 = r2.getWidth()
            float r2 = (float) r2
            androidx.constraintlayout.core.motion.MotionWidget r3 = r4.mView
            int r3 = r3.getHeight()
            float r3 = (float) r3
            r5.setBounds(r0, r1, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.readView(androidx.constraintlayout.core.motion.MotionPaths):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setView(androidx.constraintlayout.core.motion.MotionWidget r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mView = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.setView(androidx.constraintlayout.core.motion.MotionWidget):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.constraintlayout.core.motion.MotionWidget getView() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.motion.MotionWidget r0 = r1.mView
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.getView():androidx.constraintlayout.core.motion.MotionWidget");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setStart(androidx.constraintlayout.core.motion.MotionWidget r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.motion.MotionPaths r0 = r5.mStartMotionPath
            r1 = 0
            r0.time = r1
            androidx.constraintlayout.core.motion.MotionPaths r0 = r5.mStartMotionPath
            r0.position = r1
            androidx.constraintlayout.core.motion.MotionPaths r0 = r5.mStartMotionPath
            int r1 = r6.getX()
            float r1 = (float) r1
            int r2 = r6.getY()
            float r2 = (float) r2
            int r3 = r6.getWidth()
            float r3 = (float) r3
            int r4 = r6.getHeight()
            float r4 = (float) r4
            r0.setBounds(r1, r2, r3, r4)
            androidx.constraintlayout.core.motion.MotionPaths r0 = r5.mStartMotionPath
            r0.applyParameters(r6)
            androidx.constraintlayout.core.motion.MotionConstrainedPoint r0 = r5.mStartPoint
            r0.setState(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.setStart(androidx.constraintlayout.core.motion.MotionWidget):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setEnd(androidx.constraintlayout.core.motion.MotionWidget r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.motion.MotionPaths r0 = r5.mEndMotionPath
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.time = r1
            androidx.constraintlayout.core.motion.MotionPaths r0 = r5.mEndMotionPath
            r0.position = r1
            androidx.constraintlayout.core.motion.MotionPaths r0 = r5.mEndMotionPath
            r5.readView(r0)
            androidx.constraintlayout.core.motion.MotionPaths r0 = r5.mEndMotionPath
            int r1 = r6.getLeft()
            float r1 = (float) r1
            int r2 = r6.getTop()
            float r2 = (float) r2
            int r3 = r6.getWidth()
            float r3 = (float) r3
            int r4 = r6.getHeight()
            float r4 = (float) r4
            r0.setBounds(r1, r2, r3, r4)
            androidx.constraintlayout.core.motion.MotionPaths r0 = r5.mEndMotionPath
            r0.applyParameters(r6)
            androidx.constraintlayout.core.motion.MotionConstrainedPoint r0 = r5.mEndPoint
            r0.setState(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.setEnd(androidx.constraintlayout.core.motion.MotionWidget):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setStartState(androidx.constraintlayout.core.motion.utils.ViewState r5, androidx.constraintlayout.core.motion.MotionWidget r6, int r7, int r8, int r9) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.motion.MotionPaths r0 = r4.mStartMotionPath
            r1 = 0
            r0.time = r1
            androidx.constraintlayout.core.motion.MotionPaths r0 = r4.mStartMotionPath
            r0.position = r1
            androidx.constraintlayout.core.motion.utils.Rect r0 = new androidx.constraintlayout.core.motion.utils.Rect
            r0.<init>()
            r1 = 1
            r2 = 2
            if (r7 == r1) goto L48
            if (r7 == r2) goto L1a
            goto L75
        L1a:
            int r8 = r5.left
            int r1 = r5.right
            int r8 = r8 + r1
            int r1 = r5.top
            int r3 = r5.bottom
            int r1 = r1 + r3
            int r3 = r5.width()
            int r1 = r1 + r3
            int r1 = r1 / r2
            int r9 = r9 - r1
            r0.left = r9
            int r9 = r5.height()
            int r8 = r8 - r9
            int r8 = r8 / r2
            r0.top = r8
            int r8 = r0.left
            int r9 = r5.width()
            int r8 = r8 + r9
            r0.right = r8
            int r8 = r0.top
            int r9 = r5.height()
            int r8 = r8 + r9
            r0.bottom = r8
            goto L75
        L48:
            int r9 = r5.left
            int r1 = r5.right
            int r9 = r9 + r1
            int r1 = r5.top
            int r3 = r5.bottom
            int r1 = r1 + r3
            int r3 = r5.width()
            int r1 = r1 - r3
            int r1 = r1 / r2
            r0.left = r1
            int r1 = r5.height()
            int r9 = r9 + r1
            int r9 = r9 / r2
            int r8 = r8 - r9
            r0.top = r8
            int r8 = r0.left
            int r9 = r5.width()
            int r8 = r8 + r9
            r0.right = r8
            int r8 = r0.top
            int r9 = r5.height()
            int r8 = r8 + r9
            r0.bottom = r8
        L75:
            androidx.constraintlayout.core.motion.MotionPaths r8 = r4.mStartMotionPath
            int r9 = r0.left
            float r9 = (float) r9
            int r1 = r0.top
            float r1 = (float) r1
            int r2 = r0.width()
            float r2 = (float) r2
            int r3 = r0.height()
            float r3 = (float) r3
            r8.setBounds(r9, r1, r2, r3)
            androidx.constraintlayout.core.motion.MotionConstrainedPoint r8 = r4.mStartPoint
            float r5 = r5.rotation
            r8.setState(r0, r6, r7, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.setStartState(androidx.constraintlayout.core.motion.utils.ViewState, androidx.constraintlayout.core.motion.MotionWidget, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void rotate(androidx.constraintlayout.core.motion.utils.Rect r3, androidx.constraintlayout.core.motion.utils.Rect r4, int r5, int r6, int r7) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.rotate(androidx.constraintlayout.core.motion.utils.Rect, androidx.constraintlayout.core.motion.utils.Rect, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static androidx.constraintlayout.core.motion.utils.DifferentialInterpolator getInterpolator(int r1, java.lang.String r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3 = -1
            if (r1 == r3) goto La
            r1 = 0
            return r1
        La:
            androidx.constraintlayout.core.motion.utils.Easing r1 = androidx.constraintlayout.core.motion.utils.Easing.getInterpolator(r2)
            androidx.constraintlayout.core.motion.Motion$1 r2 = new androidx.constraintlayout.core.motion.Motion$1
            r2.<init>(r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.getInterpolator(int, java.lang.String, int):androidx.constraintlayout.core.motion.utils.DifferentialInterpolator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void setBothStates(androidx.constraintlayout.core.motion.MotionWidget r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.motion.MotionPaths r0 = r5.mStartMotionPath
            r1 = 0
            r0.time = r1
            androidx.constraintlayout.core.motion.MotionPaths r0 = r5.mStartMotionPath
            r0.position = r1
            r0 = 1
            r5.mNoMovement = r0
            androidx.constraintlayout.core.motion.MotionPaths r0 = r5.mStartMotionPath
            int r1 = r6.getX()
            float r1 = (float) r1
            int r2 = r6.getY()
            float r2 = (float) r2
            int r3 = r6.getWidth()
            float r3 = (float) r3
            int r4 = r6.getHeight()
            float r4 = (float) r4
            r0.setBounds(r1, r2, r3, r4)
            androidx.constraintlayout.core.motion.MotionPaths r0 = r5.mEndMotionPath
            int r1 = r6.getX()
            float r1 = (float) r1
            int r2 = r6.getY()
            float r2 = (float) r2
            int r3 = r6.getWidth()
            float r3 = (float) r3
            int r4 = r6.getHeight()
            float r4 = (float) r4
            r0.setBounds(r1, r2, r3, r4)
            androidx.constraintlayout.core.motion.MotionConstrainedPoint r0 = r5.mStartPoint
            r0.setState(r6)
            androidx.constraintlayout.core.motion.MotionConstrainedPoint r0 = r5.mEndPoint
            r0.setState(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.setBothStates(androidx.constraintlayout.core.motion.MotionWidget):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private float getAdjustedPosition(float r12, float[] r13) {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = 0
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r13 == 0) goto Le
            r13[r1] = r2
            goto L2d
        Le:
            float r3 = r11.mStaggerScale
            double r4 = (double) r3
            r6 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 == 0) goto L2d
            float r4 = r11.mStaggerOffset
            int r5 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r5 >= 0) goto L1e
            r12 = r0
        L1e:
            int r5 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r5 <= 0) goto L2d
            double r8 = (double) r12
            int r5 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r5 >= 0) goto L2d
            float r12 = r12 - r4
            float r12 = r12 * r3
            float r12 = java.lang.Math.min(r12, r2)
        L2d:
            androidx.constraintlayout.core.motion.MotionPaths r3 = r11.mStartMotionPath
            androidx.constraintlayout.core.motion.utils.Easing r3 = r3.mKeyFrameEasing
            java.util.ArrayList<androidx.constraintlayout.core.motion.MotionPaths> r4 = r11.mMotionPaths
            java.util.Iterator r4 = r4.iterator()
            r5 = 2143289344(0x7fc00000, float:NaN)
        L39:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L60
            java.lang.Object r6 = r4.next()
            androidx.constraintlayout.core.motion.MotionPaths r6 = (androidx.constraintlayout.core.motion.MotionPaths) r6
            androidx.constraintlayout.core.motion.utils.Easing r7 = r6.mKeyFrameEasing
            if (r7 == 0) goto L39
            float r7 = r6.time
            int r7 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            if (r7 >= 0) goto L57
            androidx.constraintlayout.core.motion.utils.Easing r0 = r6.mKeyFrameEasing
            float r3 = r6.time
            r10 = r3
            r3 = r0
            r0 = r10
            goto L39
        L57:
            boolean r7 = java.lang.Float.isNaN(r5)
            if (r7 == 0) goto L39
            float r5 = r6.time
            goto L39
        L60:
            if (r3 == 0) goto L7e
            boolean r4 = java.lang.Float.isNaN(r5)
            if (r4 == 0) goto L69
            goto L6a
        L69:
            r2 = r5
        L6a:
            float r12 = r12 - r0
            float r2 = r2 - r0
            float r12 = r12 / r2
            double r4 = (double) r12
            double r6 = r3.get(r4)
            float r12 = (float) r6
            float r12 = r12 * r2
            float r12 = r12 + r0
            if (r13 == 0) goto L7e
            double r2 = r3.getDiff(r4)
            float r0 = (float) r2
            r13[r1] = r0
        L7e:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.getAdjustedPosition(float, float[]):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean interpolate(androidx.constraintlayout.core.motion.MotionWidget r18, float r19, long r20, androidx.constraintlayout.core.motion.utils.KeyCache r22) {
        /*
            Method dump skipped, instruction units count: 485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.interpolate(androidx.constraintlayout.core.motion.MotionWidget, float, long, androidx.constraintlayout.core.motion.utils.KeyCache):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void getDpDt(float r12, float r13, float r14, float[] r15) {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float[] r0 = r11.mVelocity
            float r12 = r11.getAdjustedPosition(r12, r0)
            androidx.constraintlayout.core.motion.utils.CurveFit[] r0 = r11.mSpline
            r1 = 0
            if (r0 == 0) goto L62
            r0 = r0[r1]
            double r2 = (double) r12
            double[] r12 = r11.mInterpolateVelocity
            r0.getSlope(r2, r12)
            androidx.constraintlayout.core.motion.utils.CurveFit[] r12 = r11.mSpline
            r12 = r12[r1]
            double[] r0 = r11.mInterpolateData
            r12.getPos(r2, r0)
            float[] r12 = r11.mVelocity
            r12 = r12[r1]
        L25:
            double[] r9 = r11.mInterpolateVelocity
            int r0 = r9.length
            if (r1 >= r0) goto L33
            r4 = r9[r1]
            double r6 = (double) r12
            double r4 = r4 * r6
            r9[r1] = r4
            int r1 = r1 + 1
            goto L25
        L33:
            androidx.constraintlayout.core.motion.utils.CurveFit r12 = r11.mArcSpline
            if (r12 == 0) goto L55
            double[] r0 = r11.mInterpolateData
            int r1 = r0.length
            if (r1 <= 0) goto L54
            r12.getPos(r2, r0)
            androidx.constraintlayout.core.motion.utils.CurveFit r12 = r11.mArcSpline
            double[] r0 = r11.mInterpolateVelocity
            r12.getSlope(r2, r0)
            androidx.constraintlayout.core.motion.MotionPaths r4 = r11.mStartMotionPath
            int[] r8 = r11.mInterpolateVariables
            double[] r9 = r11.mInterpolateVelocity
            double[] r10 = r11.mInterpolateData
            r5 = r13
            r6 = r14
            r7 = r15
            r4.setDpDt(r5, r6, r7, r8, r9, r10)
        L54:
            return
        L55:
            androidx.constraintlayout.core.motion.MotionPaths r4 = r11.mStartMotionPath
            int[] r8 = r11.mInterpolateVariables
            double[] r10 = r11.mInterpolateData
            r5 = r13
            r6 = r14
            r7 = r15
            r4.setDpDt(r5, r6, r7, r8, r9, r10)
            return
        L62:
            androidx.constraintlayout.core.motion.MotionPaths r12 = r11.mEndMotionPath
            float r12 = r12.x
            androidx.constraintlayout.core.motion.MotionPaths r0 = r11.mStartMotionPath
            float r0 = r0.x
            float r12 = r12 - r0
            androidx.constraintlayout.core.motion.MotionPaths r0 = r11.mEndMotionPath
            float r0 = r0.y
            androidx.constraintlayout.core.motion.MotionPaths r2 = r11.mStartMotionPath
            float r2 = r2.y
            float r0 = r0 - r2
            androidx.constraintlayout.core.motion.MotionPaths r2 = r11.mEndMotionPath
            float r2 = r2.width
            androidx.constraintlayout.core.motion.MotionPaths r3 = r11.mStartMotionPath
            float r3 = r3.width
            float r2 = r2 - r3
            androidx.constraintlayout.core.motion.MotionPaths r3 = r11.mEndMotionPath
            float r3 = r3.height
            androidx.constraintlayout.core.motion.MotionPaths r4 = r11.mStartMotionPath
            float r4 = r4.height
            float r3 = r3 - r4
            float r2 = r2 + r12
            float r3 = r3 + r0
            r4 = 1065353216(0x3f800000, float:1.0)
            float r5 = r4 - r13
            float r12 = r12 * r5
            float r2 = r2 * r13
            float r12 = r12 + r2
            r15[r1] = r12
            float r4 = r4 - r14
            float r0 = r0 * r4
            float r3 = r3 * r14
            float r0 = r0 + r3
            r12 = 1
            r15[r12] = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.getDpDt(float, float, float, float[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void getPostLayoutDvDp(float r20, int r21, int r22, float r23, float r24, float[] r25) {
        /*
            Method dump skipped, instruction units count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.getPostLayoutDvDp(float, int, int, float, float, float[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getDrawPath() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.motion.MotionPaths r0 = r3.mStartMotionPath
            int r0 = r0.mDrawPath
            java.util.ArrayList<androidx.constraintlayout.core.motion.MotionPaths> r1 = r3.mMotionPaths
            java.util.Iterator r1 = r1.iterator()
        Lf:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L22
            java.lang.Object r2 = r1.next()
            androidx.constraintlayout.core.motion.MotionPaths r2 = (androidx.constraintlayout.core.motion.MotionPaths) r2
            int r2 = r2.mDrawPath
            int r0 = java.lang.Math.max(r0, r2)
            goto Lf
        L22:
            androidx.constraintlayout.core.motion.MotionPaths r1 = r3.mEndMotionPath
            int r1 = r1.mDrawPath
            int r0 = java.lang.Math.max(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.getDrawPath():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setDrawPath(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.motion.MotionPaths r0 = r1.mStartMotionPath
            r0.mDrawPath = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.setDrawPath(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    java.lang.String name() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.motion.MotionWidget r0 = r1.mView
            java.lang.String r0 = r0.getName()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.name():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void positionKeyframe(androidx.constraintlayout.core.motion.MotionWidget r9, androidx.constraintlayout.core.motion.key.MotionKeyPosition r10, float r11, float r12, java.lang.String[] r13, float[] r14) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.motion.utils.FloatRect r2 = new androidx.constraintlayout.core.motion.utils.FloatRect
            r2.<init>()
            androidx.constraintlayout.core.motion.MotionPaths r0 = r8.mStartMotionPath
            float r0 = r0.x
            r2.left = r0
            androidx.constraintlayout.core.motion.MotionPaths r0 = r8.mStartMotionPath
            float r0 = r0.y
            r2.top = r0
            float r0 = r2.left
            androidx.constraintlayout.core.motion.MotionPaths r1 = r8.mStartMotionPath
            float r1 = r1.width
            float r0 = r0 + r1
            r2.right = r0
            float r0 = r2.top
            androidx.constraintlayout.core.motion.MotionPaths r1 = r8.mStartMotionPath
            float r1 = r1.height
            float r0 = r0 + r1
            r2.bottom = r0
            androidx.constraintlayout.core.motion.utils.FloatRect r3 = new androidx.constraintlayout.core.motion.utils.FloatRect
            r3.<init>()
            androidx.constraintlayout.core.motion.MotionPaths r0 = r8.mEndMotionPath
            float r0 = r0.x
            r3.left = r0
            androidx.constraintlayout.core.motion.MotionPaths r0 = r8.mEndMotionPath
            float r0 = r0.y
            r3.top = r0
            float r0 = r3.left
            androidx.constraintlayout.core.motion.MotionPaths r1 = r8.mEndMotionPath
            float r1 = r1.width
            float r0 = r0 + r1
            r3.right = r0
            float r0 = r3.top
            androidx.constraintlayout.core.motion.MotionPaths r1 = r8.mEndMotionPath
            float r1 = r1.height
            float r0 = r0 + r1
            r3.bottom = r0
            r0 = r10
            r1 = r9
            r4 = r11
            r5 = r12
            r6 = r13
            r7 = r14
            r0.positionAttributes(r1, r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.positionKeyframe(androidx.constraintlayout.core.motion.MotionWidget, androidx.constraintlayout.core.motion.key.MotionKeyPosition, float, float, java.lang.String[], float[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getKeyFramePositions(int[] r13, float[] r14) {
        /*
            r12 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.constraintlayout.core.motion.key.MotionKey> r0 = r12.mKeyList
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
            r2 = r1
            r10 = r2
        Le:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L44
            java.lang.Object r3 = r0.next()
            androidx.constraintlayout.core.motion.key.MotionKey r3 = (androidx.constraintlayout.core.motion.key.MotionKey) r3
            int r11 = r2 + 1
            int r4 = r3.mFramePosition
            int r5 = r3.mType
            int r5 = r5 * 1000
            int r4 = r4 + r5
            r13[r2] = r4
            int r2 = r3.mFramePosition
            float r2 = (float) r2
            r3 = 1120403456(0x42c80000, float:100.0)
            float r2 = r2 / r3
            androidx.constraintlayout.core.motion.utils.CurveFit[] r3 = r12.mSpline
            r3 = r3[r1]
            double r4 = (double) r2
            double[] r2 = r12.mInterpolateData
            r3.getPos(r4, r2)
            androidx.constraintlayout.core.motion.MotionPaths r3 = r12.mStartMotionPath
            int[] r6 = r12.mInterpolateVariables
            double[] r7 = r12.mInterpolateData
            r8 = r14
            r9 = r10
            r3.getCenter(r4, r6, r7, r8, r9)
            int r10 = r10 + 2
            r2 = r11
            goto Le
        L44:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.getKeyFramePositions(int[], float[]):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getKeyFrameInfo(int r14, int[] r15) {
        /*
            r13 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2
            float[] r0 = new float[r0]
            java.util.ArrayList<androidx.constraintlayout.core.motion.key.MotionKey> r1 = r13.mKeyList
            java.util.Iterator r8 = r1.iterator()
            r9 = 0
            r10 = r9
            r11 = r10
        L11:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L90
            java.lang.Object r1 = r8.next()
            r12 = r1
            androidx.constraintlayout.core.motion.key.MotionKey r12 = (androidx.constraintlayout.core.motion.key.MotionKey) r12
            int r1 = r12.mType
            if (r1 == r14) goto L26
            r1 = -1
            if (r14 != r1) goto L26
            goto L11
        L26:
            r15[r11] = r9
            int r1 = r11 + 1
            int r2 = r12.mType
            r15[r1] = r2
            int r1 = r11 + 2
            int r2 = r12.mFramePosition
            r15[r1] = r2
            int r1 = r12.mFramePosition
            float r1 = (float) r1
            r2 = 1120403456(0x42c80000, float:100.0)
            float r1 = r1 / r2
            androidx.constraintlayout.core.motion.utils.CurveFit[] r2 = r13.mSpline
            r2 = r2[r9]
            double r3 = (double) r1
            double[] r1 = r13.mInterpolateData
            r2.getPos(r3, r1)
            androidx.constraintlayout.core.motion.MotionPaths r1 = r13.mStartMotionPath
            int[] r5 = r13.mInterpolateVariables
            double[] r6 = r13.mInterpolateData
            r7 = 0
            r2 = r3
            r4 = r5
            r5 = r6
            r6 = r0
            r1.getCenter(r2, r4, r5, r6, r7)
            int r1 = r11 + 3
            r2 = r0[r9]
            int r2 = java.lang.Float.floatToIntBits(r2)
            r15[r1] = r2
            int r1 = r11 + 4
            r2 = 1
            r3 = r0[r2]
            int r3 = java.lang.Float.floatToIntBits(r3)
            r15[r1] = r3
            boolean r3 = r12 instanceof androidx.constraintlayout.core.motion.key.MotionKeyPosition
            if (r3 == 0) goto L87
            androidx.constraintlayout.core.motion.key.MotionKeyPosition r12 = (androidx.constraintlayout.core.motion.key.MotionKeyPosition) r12
            int r1 = r11 + 5
            int r3 = r12.mPositionType
            r15[r1] = r3
            int r1 = r11 + 6
            float r3 = r12.mPercentX
            int r3 = java.lang.Float.floatToIntBits(r3)
            r15[r1] = r3
            int r1 = r11 + 7
            float r3 = r12.mPercentY
            int r3 = java.lang.Float.floatToIntBits(r3)
            r15[r1] = r3
        L87:
            int r1 = r1 + r2
            int r2 = r1 - r11
            r15[r11] = r2
            int r10 = r10 + 1
            r11 = r1
            goto L11
        L90:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.getKeyFrameInfo(int, int[]):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 509(0x1fd, float:7.13E-43)
            r1 = 1
            if (r3 == r0) goto L11
            r4 = 704(0x2c0, float:9.87E-43)
            if (r3 == r4) goto L10
            r3 = 0
            return r3
        L10:
            return r1
        L11:
            r2.setPathMotionArc(r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.setValue(int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int r4, java.lang.String r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 705(0x2c1, float:9.88E-43)
            r1 = 0
            if (r0 != r4) goto L25
            java.io.PrintStream r4 = java.lang.System.out
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "TYPE_INTERPOLATOR  "
            r0.<init>(r2)
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r0 = r0.toString()
            r4.println(r0)
            r4 = -1
            androidx.constraintlayout.core.motion.utils.DifferentialInterpolator r4 = getInterpolator(r4, r5, r1)
            r3.mQuantizeMotionInterpolator = r4
        L25:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.Motion.setValue(int, java.lang.String):boolean");
    }
}
