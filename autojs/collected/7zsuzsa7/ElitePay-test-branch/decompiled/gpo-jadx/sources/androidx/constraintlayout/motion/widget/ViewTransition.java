package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.graphics.Rect;
import android.view.animation.Interpolator;
import androidx.constraintlayout.core.motion.utils.KeyCache;
import androidx.constraintlayout.widget.ConstraintSet;

/* JADX INFO: loaded from: classes.dex */
public class ViewTransition {
    static final int ANTICIPATE = 6;
    static final int BOUNCE = 4;
    public static final String CONSTRAINT_OVERRIDE = "ConstraintOverride";
    public static final String CUSTOM_ATTRIBUTE = "CustomAttribute";
    public static final String CUSTOM_METHOD = "CustomMethod";
    static final int EASE_IN = 1;
    static final int EASE_IN_OUT = 0;
    static final int EASE_OUT = 2;
    private static final int INTERPOLATOR_REFERENCE_ID = -2;
    public static final String KEY_FRAME_SET_TAG = "KeyFrameSet";
    static final int LINEAR = 3;
    public static final int ONSTATE_ACTION_DOWN = 1;
    public static final int ONSTATE_ACTION_DOWN_UP = 3;
    public static final int ONSTATE_ACTION_UP = 2;
    public static final int ONSTATE_SHARED_VALUE_SET = 4;
    public static final int ONSTATE_SHARED_VALUE_UNSET = 5;
    static final int OVERSHOOT = 5;
    private static final int SPLINE_STRING = -1;
    private static String TAG = "ViewTransition";
    private static final int UNSET = -1;
    static final int VIEWTRANSITIONMODE_ALLSTATES = 1;
    static final int VIEWTRANSITIONMODE_CURRENTSTATE = 0;
    static final int VIEWTRANSITIONMODE_NOSTATE = 2;
    public static final String VIEW_TRANSITION_TAG = "ViewTransition";
    private int mClearsTag;
    ConstraintSet.Constraint mConstraintDelta;
    Context mContext;
    private int mDefaultInterpolator;
    private int mDefaultInterpolatorID;
    private String mDefaultInterpolatorString;
    private boolean mDisabled;
    private int mDuration;
    private int mId;
    private int mIfTagNotSet;
    private int mIfTagSet;
    KeyFrames mKeyFrames;
    private int mOnStateTransition;
    private int mPathMotionArc;
    private int mSetsTag;
    private int mSharedValueCurrent;
    private int mSharedValueID;
    private int mSharedValueTarget;
    private int mTargetId;
    private String mTargetString;
    private int mUpDuration;
    int mViewTransitionMode;
    ConstraintSet set;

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
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.ViewTransition.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getSharedValueCurrent() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mSharedValueCurrent
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.ViewTransition.getSharedValueCurrent():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setSharedValueCurrent(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mSharedValueCurrent = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.ViewTransition.setSharedValueCurrent(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getStateTransition() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mOnStateTransition
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.ViewTransition.getStateTransition():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setStateTransition(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mOnStateTransition = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.ViewTransition.setStateTransition(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getSharedValue() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mSharedValueTarget
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.ViewTransition.getSharedValue():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setSharedValue(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mSharedValueTarget = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.ViewTransition.setSharedValue(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getSharedValueID() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mSharedValueID
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.ViewTransition.getSharedValueID():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setSharedValueID(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mSharedValueID = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.ViewTransition.setSharedValueID(int):void");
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
            java.lang.String r1 = "ViewTransition("
            r0.<init>(r1)
            android.content.Context r1 = r3.mContext
            int r2 = r3.mId
            java.lang.String r1 = androidx.constraintlayout.motion.widget.Debug.getName(r1, r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ")"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.ViewTransition.toString():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    android.view.animation.Interpolator getInterpolator(android.content.Context r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.mDefaultInterpolator
            r1 = -2
            if (r0 == r1) goto L50
            r3 = -1
            if (r0 == r3) goto L44
            if (r0 == 0) goto L3e
            r3 = 1
            if (r0 == r3) goto L38
            r3 = 2
            if (r0 == r3) goto L32
            r3 = 4
            if (r0 == r3) goto L2c
            r3 = 5
            if (r0 == r3) goto L26
            r3 = 6
            if (r0 == r3) goto L20
            r3 = 0
            return r3
        L20:
            android.view.animation.AnticipateInterpolator r3 = new android.view.animation.AnticipateInterpolator
            r3.<init>()
            return r3
        L26:
            android.view.animation.OvershootInterpolator r3 = new android.view.animation.OvershootInterpolator
            r3.<init>()
            return r3
        L2c:
            android.view.animation.BounceInterpolator r3 = new android.view.animation.BounceInterpolator
            r3.<init>()
            return r3
        L32:
            android.view.animation.DecelerateInterpolator r3 = new android.view.animation.DecelerateInterpolator
            r3.<init>()
            return r3
        L38:
            android.view.animation.AccelerateInterpolator r3 = new android.view.animation.AccelerateInterpolator
            r3.<init>()
            return r3
        L3e:
            android.view.animation.AccelerateDecelerateInterpolator r3 = new android.view.animation.AccelerateDecelerateInterpolator
            r3.<init>()
            return r3
        L44:
            java.lang.String r3 = r2.mDefaultInterpolatorString
            androidx.constraintlayout.core.motion.utils.Easing r3 = androidx.constraintlayout.core.motion.utils.Easing.getInterpolator(r3)
            androidx.constraintlayout.motion.widget.ViewTransition$1 r0 = new androidx.constraintlayout.motion.widget.ViewTransition$1
            r0.<init>(r2, r3)
            return r0
        L50:
            int r0 = r2.mDefaultInterpolatorID
            android.view.animation.Interpolator r3 = android.view.animation.AnimationUtils.loadInterpolator(r3, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.ViewTransition.getInterpolator(android.content.Context):android.view.animation.Interpolator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    ViewTransition(android.content.Context r10, org.xmlpull.v1.XmlPullParser r11) {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.ViewTransition.<init>(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void parseViewTransitionTags(android.content.Context r9, org.xmlpull.v1.XmlPullParser r10) {
        /*
            Method dump skipped, instruction units count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.ViewTransition.parseViewTransitionTags(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void applyIndependentTransition(androidx.constraintlayout.motion.widget.ViewTransitionController r10, androidx.constraintlayout.motion.widget.MotionLayout r11, android.view.View r12) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.motion.widget.MotionController r6 = new androidx.constraintlayout.motion.widget.MotionController
            r6.<init>(r12)
            r6.setBothStates(r12)
            androidx.constraintlayout.motion.widget.KeyFrames r12 = r9.mKeyFrames
            r12.addAllFrames(r6)
            int r1 = r11.getWidth()
            int r2 = r11.getHeight()
            int r12 = r9.mDuration
            float r3 = (float) r12
            long r4 = java.lang.System.nanoTime()
            r0 = r6
            r0.setup(r1, r2, r3, r4)
            androidx.constraintlayout.motion.widget.ViewTransition$Animate r0 = new androidx.constraintlayout.motion.widget.ViewTransition$Animate
            int r3 = r9.mDuration
            int r4 = r9.mUpDuration
            int r5 = r9.mOnStateTransition
            android.content.Context r11 = r11.getContext()
            android.view.animation.Interpolator r11 = r9.getInterpolator(r11)
            int r7 = r9.mSetsTag
            int r8 = r9.mClearsTag
            r1 = r10
            r2 = r6
            r6 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.ViewTransition.applyIndependentTransition(androidx.constraintlayout.motion.widget.ViewTransitionController, androidx.constraintlayout.motion.widget.MotionLayout, android.view.View):void");
    }

    static class Animate {
        boolean hold_at_100;
        KeyCache mCache;
        private final int mClearsTag;
        float mDpositionDt;
        int mDuration;
        Interpolator mInterpolator;
        long mLastRender;
        MotionController mMC;
        float mPosition;
        private final int mSetsTag;
        long mStart;
        Rect mTempRec;
        int mUpDuration;
        ViewTransitionController mVtController;
        boolean reverse;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Animate(androidx.constraintlayout.motion.widget.ViewTransitionController r3, androidx.constraintlayout.motion.widget.MotionController r4, int r5, int r6, int r7, android.view.animation.Interpolator r8, int r9, int r10) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2.<init>()
                androidx.constraintlayout.core.motion.utils.KeyCache r0 = new androidx.constraintlayout.core.motion.utils.KeyCache
                r0.<init>()
                r2.mCache = r0
                r0 = 0
                r2.reverse = r0
                android.graphics.Rect r1 = new android.graphics.Rect
                r1.<init>()
                r2.mTempRec = r1
                r2.hold_at_100 = r0
                r2.mVtController = r3
                r2.mMC = r4
                r2.mDuration = r5
                r2.mUpDuration = r6
                long r3 = java.lang.System.nanoTime()
                r2.mStart = r3
                r2.mLastRender = r3
                androidx.constraintlayout.motion.widget.ViewTransitionController r3 = r2.mVtController
                r3.addAnimation(r2)
                r2.mInterpolator = r8
                r2.mSetsTag = r9
                r2.mClearsTag = r10
                r3 = 3
                if (r7 != r3) goto L3c
                r3 = 1
                r2.hold_at_100 = r3
            L3c:
                if (r5 != 0) goto L42
                r3 = 2139095039(0x7f7fffff, float:3.4028235E38)
                goto L46
            L42:
                r3 = 1065353216(0x3f800000, float:1.0)
                float r4 = (float) r5
                float r3 = r3 / r4
            L46:
                r2.mDpositionDt = r3
                r2.mutate()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.ViewTransition.Animate.<init>(androidx.constraintlayout.motion.widget.ViewTransitionController, androidx.constraintlayout.motion.widget.MotionController, int, int, int, android.view.animation.Interpolator, int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void reverse(boolean r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2.reverse = r3
                if (r3 == 0) goto L1b
                int r3 = r2.mUpDuration
                r0 = -1
                if (r3 == r0) goto L1b
                if (r3 != 0) goto L14
                r3 = 2139095039(0x7f7fffff, float:3.4028235E38)
                goto L19
            L14:
                r0 = 1065353216(0x3f800000, float:1.0)
                float r3 = (float) r3
                float r3 = r0 / r3
            L19:
                r2.mDpositionDt = r3
            L1b:
                androidx.constraintlayout.motion.widget.ViewTransitionController r3 = r2.mVtController
                r3.invalidate()
                long r0 = java.lang.System.nanoTime()
                r2.mLastRender = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.ViewTransition.Animate.reverse(boolean):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void mutate() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r1.reverse
                if (r0 == 0) goto Ld
                r1.mutateReverse()
                goto L10
            Ld:
                r1.mutateForward()
            L10:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.ViewTransition.Animate.mutate():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void mutateReverse() {
            /*
                r7 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                long r3 = java.lang.System.nanoTime()
                long r0 = r7.mLastRender
                long r0 = r3 - r0
                r7.mLastRender = r3
                float r2 = r7.mPosition
                double r0 = (double) r0
                r5 = 4517329193108106637(0x3eb0c6f7a0b5ed8d, double:1.0E-6)
                double r0 = r0 * r5
                float r0 = (float) r0
                float r1 = r7.mDpositionDt
                float r0 = r0 * r1
                float r2 = r2 - r0
                r7.mPosition = r2
                r6 = 0
                int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
                if (r0 >= 0) goto L26
                r7.mPosition = r6
            L26:
                android.view.animation.Interpolator r0 = r7.mInterpolator
                if (r0 != 0) goto L2d
                float r0 = r7.mPosition
                goto L33
            L2d:
                float r1 = r7.mPosition
                float r0 = r0.getInterpolation(r1)
            L33:
                r2 = r0
                androidx.constraintlayout.motion.widget.MotionController r0 = r7.mMC
                android.view.View r1 = r0.mView
                androidx.constraintlayout.core.motion.utils.KeyCache r5 = r7.mCache
                boolean r0 = r0.interpolate(r1, r2, r3, r5)
                float r1 = r7.mPosition
                int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
                if (r1 > 0) goto L71
                int r1 = r7.mSetsTag
                r2 = -1
                if (r1 == r2) goto L5c
                androidx.constraintlayout.motion.widget.MotionController r1 = r7.mMC
                android.view.View r1 = r1.getView()
                int r3 = r7.mSetsTag
                long r4 = java.lang.System.nanoTime()
                java.lang.Long r4 = java.lang.Long.valueOf(r4)
                r1.setTag(r3, r4)
            L5c:
                int r1 = r7.mClearsTag
                if (r1 == r2) goto L6c
                androidx.constraintlayout.motion.widget.MotionController r1 = r7.mMC
                android.view.View r1 = r1.getView()
                int r2 = r7.mClearsTag
                r3 = 0
                r1.setTag(r2, r3)
            L6c:
                androidx.constraintlayout.motion.widget.ViewTransitionController r1 = r7.mVtController
                r1.removeAnimation(r7)
            L71:
                float r1 = r7.mPosition
                int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
                if (r1 > 0) goto L79
                if (r0 == 0) goto L7e
            L79:
                androidx.constraintlayout.motion.widget.ViewTransitionController r0 = r7.mVtController
                r0.invalidate()
            L7e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.ViewTransition.Animate.mutateReverse():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void mutateForward() {
            /*
                r7 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                long r3 = java.lang.System.nanoTime()
                long r0 = r7.mLastRender
                long r0 = r3 - r0
                r7.mLastRender = r3
                float r2 = r7.mPosition
                double r0 = (double) r0
                r5 = 4517329193108106637(0x3eb0c6f7a0b5ed8d, double:1.0E-6)
                double r0 = r0 * r5
                float r0 = (float) r0
                float r1 = r7.mDpositionDt
                float r0 = r0 * r1
                float r2 = r2 + r0
                r7.mPosition = r2
                r6 = 1065353216(0x3f800000, float:1.0)
                int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
                if (r0 < 0) goto L27
                r7.mPosition = r6
            L27:
                android.view.animation.Interpolator r0 = r7.mInterpolator
                if (r0 != 0) goto L2e
                float r0 = r7.mPosition
                goto L34
            L2e:
                float r1 = r7.mPosition
                float r0 = r0.getInterpolation(r1)
            L34:
                r2 = r0
                androidx.constraintlayout.motion.widget.MotionController r0 = r7.mMC
                android.view.View r1 = r0.mView
                androidx.constraintlayout.core.motion.utils.KeyCache r5 = r7.mCache
                boolean r0 = r0.interpolate(r1, r2, r3, r5)
                float r1 = r7.mPosition
                int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
                if (r1 < 0) goto L76
                int r1 = r7.mSetsTag
                r2 = -1
                if (r1 == r2) goto L5d
                androidx.constraintlayout.motion.widget.MotionController r1 = r7.mMC
                android.view.View r1 = r1.getView()
                int r3 = r7.mSetsTag
                long r4 = java.lang.System.nanoTime()
                java.lang.Long r4 = java.lang.Long.valueOf(r4)
                r1.setTag(r3, r4)
            L5d:
                int r1 = r7.mClearsTag
                if (r1 == r2) goto L6d
                androidx.constraintlayout.motion.widget.MotionController r1 = r7.mMC
                android.view.View r1 = r1.getView()
                int r2 = r7.mClearsTag
                r3 = 0
                r1.setTag(r2, r3)
            L6d:
                boolean r1 = r7.hold_at_100
                if (r1 != 0) goto L76
                androidx.constraintlayout.motion.widget.ViewTransitionController r1 = r7.mVtController
                r1.removeAnimation(r7)
            L76:
                float r1 = r7.mPosition
                int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
                if (r1 < 0) goto L7e
                if (r0 == 0) goto L83
            L7e:
                androidx.constraintlayout.motion.widget.ViewTransitionController r0 = r7.mVtController
                r0.invalidate()
            L83:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.ViewTransition.Animate.mutateForward():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void reactTo(int r3, float r4, float r5) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 1
                if (r3 == r0) goto L29
                r1 = 2
                if (r3 == r1) goto Lc
                goto L28
            Lc:
                androidx.constraintlayout.motion.widget.MotionController r3 = r2.mMC
                android.view.View r3 = r3.getView()
                android.graphics.Rect r1 = r2.mTempRec
                r3.getHitRect(r1)
                android.graphics.Rect r3 = r2.mTempRec
                int r4 = (int) r4
                int r5 = (int) r5
                boolean r3 = r3.contains(r4, r5)
                if (r3 != 0) goto L28
                boolean r3 = r2.reverse
                if (r3 != 0) goto L28
                r2.reverse(r0)
            L28:
                return
            L29:
                boolean r3 = r2.reverse
                if (r3 != 0) goto L30
                r2.reverse(r0)
            L30:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.ViewTransition.Animate.reactTo(int, float, float):void");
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
    void applyTransition(androidx.constraintlayout.motion.widget.ViewTransitionController r8, androidx.constraintlayout.motion.widget.MotionLayout r9, int r10, androidx.constraintlayout.widget.ConstraintSet r11, android.view.View... r12) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r7.mDisabled
            if (r0 == 0) goto La
            return
        La:
            int r0 = r7.mViewTransitionMode
            r1 = 2
            r2 = 0
            if (r0 != r1) goto L16
            r10 = r12[r2]
            r7.applyIndependentTransition(r8, r9, r10)
            return
        L16:
            r8 = 1
            if (r0 != r8) goto L4e
            int[] r8 = r9.getConstraintSetIds()
            r0 = r2
        L1e:
            int r1 = r8.length
            if (r0 >= r1) goto L4e
            r1 = r8[r0]
            if (r1 != r10) goto L26
            goto L4b
        L26:
            androidx.constraintlayout.widget.ConstraintSet r1 = r9.getConstraintSet(r1)
            int r3 = r12.length
            r4 = r2
        L2c:
            if (r4 >= r3) goto L4b
            r5 = r12[r4]
            int r5 = r5.getId()
            androidx.constraintlayout.widget.ConstraintSet$Constraint r5 = r1.getConstraint(r5)
            androidx.constraintlayout.widget.ConstraintSet$Constraint r6 = r7.mConstraintDelta
            if (r6 == 0) goto L48
            r6.applyDelta(r5)
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.ConstraintAttribute> r5 = r5.mCustomConstraints
            androidx.constraintlayout.widget.ConstraintSet$Constraint r6 = r7.mConstraintDelta
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.ConstraintAttribute> r6 = r6.mCustomConstraints
            r5.putAll(r6)
        L48:
            int r4 = r4 + 1
            goto L2c
        L4b:
            int r0 = r0 + 1
            goto L1e
        L4e:
            androidx.constraintlayout.widget.ConstraintSet r8 = new androidx.constraintlayout.widget.ConstraintSet
            r8.<init>()
            r8.clone(r11)
            int r0 = r12.length
            r1 = r2
        L58:
            if (r1 >= r0) goto L77
            r3 = r12[r1]
            int r3 = r3.getId()
            androidx.constraintlayout.widget.ConstraintSet$Constraint r3 = r8.getConstraint(r3)
            androidx.constraintlayout.widget.ConstraintSet$Constraint r4 = r7.mConstraintDelta
            if (r4 == 0) goto L74
            r4.applyDelta(r3)
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.ConstraintAttribute> r3 = r3.mCustomConstraints
            androidx.constraintlayout.widget.ConstraintSet$Constraint r4 = r7.mConstraintDelta
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.ConstraintAttribute> r4 = r4.mCustomConstraints
            r3.putAll(r4)
        L74:
            int r1 = r1 + 1
            goto L58
        L77:
            r9.updateState(r10, r8)
            int r8 = androidx.constraintlayout.widget.R.id.view_transition
            r9.updateState(r8, r11)
            int r8 = androidx.constraintlayout.widget.R.id.view_transition
            r11 = -1
            r9.setState(r8, r11, r11)
            androidx.constraintlayout.motion.widget.MotionScene$Transition r8 = new androidx.constraintlayout.motion.widget.MotionScene$Transition
            androidx.constraintlayout.motion.widget.MotionScene r0 = r9.mScene
            int r1 = androidx.constraintlayout.widget.R.id.view_transition
            r8.<init>(r11, r0, r1, r10)
            int r10 = r12.length
        L8f:
            if (r2 >= r10) goto L99
            r11 = r12[r2]
            r7.updateTransition(r8, r11)
            int r2 = r2 + 1
            goto L8f
        L99:
            r9.setTransition(r8)
            androidx.constraintlayout.motion.widget.ViewTransition$$ExternalSyntheticLambda0 r8 = new androidx.constraintlayout.motion.widget.ViewTransition$$ExternalSyntheticLambda0
            r8.<init>(r7, r12)
            r9.transitionToEnd(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.ViewTransition.applyTransition(androidx.constraintlayout.motion.widget.ViewTransitionController, androidx.constraintlayout.motion.widget.MotionLayout, int, androidx.constraintlayout.widget.ConstraintSet, android.view.View[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$applyTransition$0$androidx-constraintlayout-motion-widget-ViewTransition, reason: not valid java name */
    /* synthetic */ void m13x14d7500(android.view.View[] r9) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r8.mSetsTag
            r1 = 0
            r2 = -1
            if (r0 == r2) goto L21
            int r0 = r9.length
            r3 = r1
        Ld:
            if (r3 >= r0) goto L21
            r4 = r9[r3]
            int r5 = r8.mSetsTag
            long r6 = java.lang.System.nanoTime()
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            r4.setTag(r5, r6)
            int r3 = r3 + 1
            goto Ld
        L21:
            int r0 = r8.mClearsTag
            if (r0 == r2) goto L33
            int r0 = r9.length
        L26:
            if (r1 >= r0) goto L33
            r2 = r9[r1]
            int r3 = r8.mClearsTag
            r4 = 0
            r2.setTag(r3, r4)
            int r1 = r1 + 1
            goto L26
        L33:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.ViewTransition.m13x14d7500(android.view.View[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void updateTransition(androidx.constraintlayout.motion.widget.MotionScene.Transition r5, android.view.View r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.mDuration
            r1 = -1
            if (r0 == r1) goto Ld
            r5.setDuration(r0)
        Ld:
            int r0 = r4.mPathMotionArc
            r5.setPathMotionArc(r0)
            int r0 = r4.mDefaultInterpolator
            java.lang.String r2 = r4.mDefaultInterpolatorString
            int r3 = r4.mDefaultInterpolatorID
            r5.setInterpolatorInfo(r0, r2, r3)
            int r6 = r6.getId()
            androidx.constraintlayout.motion.widget.KeyFrames r0 = r4.mKeyFrames
            if (r0 == 0) goto L4b
            java.util.ArrayList r0 = r0.getKeyFramesForView(r1)
            androidx.constraintlayout.motion.widget.KeyFrames r1 = new androidx.constraintlayout.motion.widget.KeyFrames
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L30:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L48
            java.lang.Object r2 = r0.next()
            androidx.constraintlayout.motion.widget.Key r2 = (androidx.constraintlayout.motion.widget.Key) r2
            androidx.constraintlayout.motion.widget.Key r2 = r2.clone()
            androidx.constraintlayout.motion.widget.Key r2 = r2.setViewId(r6)
            r1.addKey(r2)
            goto L30
        L48:
            r5.addKeyFrame(r1)
        L4b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.ViewTransition.updateTransition(androidx.constraintlayout.motion.widget.MotionScene$Transition, android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int getId() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mId
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.ViewTransition.getId():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void setId(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mId = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.ViewTransition.setId(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean matchesView(android.view.View r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r5 != 0) goto L9
            return r0
        L9:
            int r1 = r4.mTargetId
            r2 = -1
            if (r1 != r2) goto L13
            java.lang.String r1 = r4.mTargetString
            if (r1 != 0) goto L13
            return r0
        L13:
            boolean r1 = r4.checkTags(r5)
            if (r1 != 0) goto L1a
            return r0
        L1a:
            int r1 = r5.getId()
            int r2 = r4.mTargetId
            r3 = 1
            if (r1 != r2) goto L24
            return r3
        L24:
            java.lang.String r1 = r4.mTargetString
            if (r1 != 0) goto L29
            return r0
        L29:
            android.view.ViewGroup$LayoutParams r1 = r5.getLayoutParams()
            boolean r1 = r1 instanceof androidx.constraintlayout.widget.ConstraintLayout.LayoutParams
            if (r1 == 0) goto L44
            android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r5 = (androidx.constraintlayout.widget.ConstraintLayout.LayoutParams) r5
            java.lang.String r5 = r5.constraintTag
            if (r5 == 0) goto L44
            java.lang.String r1 = r4.mTargetString
            boolean r5 = r5.matches(r1)
            if (r5 == 0) goto L44
            return r3
        L44:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.ViewTransition.matchesView(android.view.View):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean supports(int r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.mOnStateTransition
            r1 = 0
            r2 = 1
            if (r0 != r2) goto Lf
            if (r5 != 0) goto Le
            r1 = r2
        Le:
            return r1
        Lf:
            r3 = 2
            if (r0 != r3) goto L16
            if (r5 != r2) goto L15
            r1 = r2
        L15:
            return r1
        L16:
            r3 = 3
            if (r0 != r3) goto L1c
            if (r5 != 0) goto L1c
            r1 = r2
        L1c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.ViewTransition.supports(int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean isEnabled() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mDisabled
            r0 = r0 ^ 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.ViewTransition.isEnabled():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void setEnabled(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = r2 ^ 1
            r1.mDisabled = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.ViewTransition.setEnabled(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean checkTags(android.view.View r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.mIfTagSet
            r1 = 0
            r2 = 1
            r3 = -1
            if (r0 != r3) goto Le
        Lc:
            r0 = r2
            goto L16
        Le:
            java.lang.Object r0 = r6.getTag(r0)
            if (r0 == 0) goto L15
            goto Lc
        L15:
            r0 = r1
        L16:
            int r4 = r5.mIfTagNotSet
            if (r4 != r3) goto L1c
        L1a:
            r6 = r2
            goto L24
        L1c:
            java.lang.Object r6 = r6.getTag(r4)
            if (r6 != 0) goto L23
            goto L1a
        L23:
            r6 = r1
        L24:
            if (r0 == 0) goto L29
            if (r6 == 0) goto L29
            r1 = r2
        L29:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.ViewTransition.checkTags(android.view.View):boolean");
    }
}
