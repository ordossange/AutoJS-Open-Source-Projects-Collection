package androidx.dynamicanimation.animation;

import android.view.View;
import androidx.dynamicanimation.animation.AnimationHandler;
import androidx.dynamicanimation.animation.DynamicAnimation;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class DynamicAnimation<T extends DynamicAnimation<T>> implements AnimationHandler.AnimationFrameCallback {
    public static final ViewProperty ALPHA;
    public static final float MIN_VISIBLE_CHANGE_ALPHA = 0.00390625f;
    public static final float MIN_VISIBLE_CHANGE_PIXELS = 1.0f;
    public static final float MIN_VISIBLE_CHANGE_ROTATION_DEGREES = 0.1f;
    public static final float MIN_VISIBLE_CHANGE_SCALE = 0.002f;
    public static final ViewProperty ROTATION;
    public static final ViewProperty ROTATION_X;
    public static final ViewProperty ROTATION_Y;
    public static final ViewProperty SCALE_X;
    public static final ViewProperty SCALE_Y;
    public static final ViewProperty SCROLL_X;
    public static final ViewProperty SCROLL_Y;
    private static final float THRESHOLD_MULTIPLIER = 0.75f;
    public static final ViewProperty TRANSLATION_X;
    public static final ViewProperty TRANSLATION_Y;
    public static final ViewProperty TRANSLATION_Z;
    private static final float UNSET = Float.MAX_VALUE;
    public static final ViewProperty X;
    public static final ViewProperty Y;
    public static final ViewProperty Z;
    private final ArrayList<OnAnimationEndListener> mEndListeners;
    private long mLastFrameTime;
    float mMaxValue;
    float mMinValue;
    private float mMinVisibleChange;
    final FloatPropertyCompat mProperty;
    boolean mRunning;
    boolean mStartValueIsSet;
    final Object mTarget;
    private final ArrayList<OnAnimationUpdateListener> mUpdateListeners;
    float mValue;
    float mVelocity;

    public interface OnAnimationEndListener {
        void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2);
    }

    public interface OnAnimationUpdateListener {
        void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2);
    }

    abstract float getAcceleration(float f, float f2);

    abstract boolean isAtEquilibrium(float f, float f2);

    abstract void setValueThreshold(float f);

    abstract boolean updateValueAndVelocity(long j);

    public static abstract class ViewProperty extends FloatPropertyCompat<View> {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ ViewProperty(java.lang.String r2, androidx.dynamicanimation.animation.DynamicAnimation.AnonymousClass1 r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.dynamicanimation.animation.DynamicAnimation.ViewProperty.<init>(java.lang.String, androidx.dynamicanimation.animation.DynamicAnimation$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private ViewProperty(java.lang.String r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.dynamicanimation.animation.DynamicAnimation.ViewProperty.<init>(java.lang.String):void");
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
    static {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.dynamicanimation.animation.DynamicAnimation$1 r0 = new androidx.dynamicanimation.animation.DynamicAnimation$1
            java.lang.String r1 = "translationX"
            r0.<init>(r1)
            androidx.dynamicanimation.animation.DynamicAnimation.TRANSLATION_X = r0
            androidx.dynamicanimation.animation.DynamicAnimation$2 r0 = new androidx.dynamicanimation.animation.DynamicAnimation$2
            java.lang.String r1 = "translationY"
            r0.<init>(r1)
            androidx.dynamicanimation.animation.DynamicAnimation.TRANSLATION_Y = r0
            androidx.dynamicanimation.animation.DynamicAnimation$3 r0 = new androidx.dynamicanimation.animation.DynamicAnimation$3
            java.lang.String r1 = "translationZ"
            r0.<init>(r1)
            androidx.dynamicanimation.animation.DynamicAnimation.TRANSLATION_Z = r0
            androidx.dynamicanimation.animation.DynamicAnimation$4 r0 = new androidx.dynamicanimation.animation.DynamicAnimation$4
            java.lang.String r1 = "scaleX"
            r0.<init>(r1)
            androidx.dynamicanimation.animation.DynamicAnimation.SCALE_X = r0
            androidx.dynamicanimation.animation.DynamicAnimation$5 r0 = new androidx.dynamicanimation.animation.DynamicAnimation$5
            java.lang.String r1 = "scaleY"
            r0.<init>(r1)
            androidx.dynamicanimation.animation.DynamicAnimation.SCALE_Y = r0
            androidx.dynamicanimation.animation.DynamicAnimation$6 r0 = new androidx.dynamicanimation.animation.DynamicAnimation$6
            java.lang.String r1 = "rotation"
            r0.<init>(r1)
            androidx.dynamicanimation.animation.DynamicAnimation.ROTATION = r0
            androidx.dynamicanimation.animation.DynamicAnimation$7 r0 = new androidx.dynamicanimation.animation.DynamicAnimation$7
            java.lang.String r1 = "rotationX"
            r0.<init>(r1)
            androidx.dynamicanimation.animation.DynamicAnimation.ROTATION_X = r0
            androidx.dynamicanimation.animation.DynamicAnimation$8 r0 = new androidx.dynamicanimation.animation.DynamicAnimation$8
            java.lang.String r1 = "rotationY"
            r0.<init>(r1)
            androidx.dynamicanimation.animation.DynamicAnimation.ROTATION_Y = r0
            androidx.dynamicanimation.animation.DynamicAnimation$9 r0 = new androidx.dynamicanimation.animation.DynamicAnimation$9
            java.lang.String r1 = "x"
            r0.<init>(r1)
            androidx.dynamicanimation.animation.DynamicAnimation.X = r0
            androidx.dynamicanimation.animation.DynamicAnimation$10 r0 = new androidx.dynamicanimation.animation.DynamicAnimation$10
            java.lang.String r1 = "y"
            r0.<init>(r1)
            androidx.dynamicanimation.animation.DynamicAnimation.Y = r0
            androidx.dynamicanimation.animation.DynamicAnimation$11 r0 = new androidx.dynamicanimation.animation.DynamicAnimation$11
            java.lang.String r1 = "z"
            r0.<init>(r1)
            androidx.dynamicanimation.animation.DynamicAnimation.Z = r0
            androidx.dynamicanimation.animation.DynamicAnimation$12 r0 = new androidx.dynamicanimation.animation.DynamicAnimation$12
            java.lang.String r1 = "alpha"
            r0.<init>(r1)
            androidx.dynamicanimation.animation.DynamicAnimation.ALPHA = r0
            androidx.dynamicanimation.animation.DynamicAnimation$13 r0 = new androidx.dynamicanimation.animation.DynamicAnimation$13
            java.lang.String r1 = "scrollX"
            r0.<init>(r1)
            androidx.dynamicanimation.animation.DynamicAnimation.SCROLL_X = r0
            androidx.dynamicanimation.animation.DynamicAnimation$14 r0 = new androidx.dynamicanimation.animation.DynamicAnimation$14
            java.lang.String r1 = "scrollY"
            r0.<init>(r1)
            androidx.dynamicanimation.animation.DynamicAnimation.SCROLL_Y = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.dynamicanimation.animation.DynamicAnimation.<clinit>():void");
    }

    static class MassState {
        float mValue;
        float mVelocity;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        MassState() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.dynamicanimation.animation.DynamicAnimation.MassState.<init>():void");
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
    DynamicAnimation(androidx.dynamicanimation.animation.FloatValueHolder r3) {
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
            r2.mVelocity = r0
            r0 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r2.mValue = r0
            r1 = 0
            r2.mStartValueIsSet = r1
            r2.mRunning = r1
            r2.mMaxValue = r0
            float r0 = -r0
            r2.mMinValue = r0
            r0 = 0
            r2.mLastFrameTime = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.mEndListeners = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.mUpdateListeners = r0
            r0 = 0
            r2.mTarget = r0
            androidx.dynamicanimation.animation.DynamicAnimation$15 r0 = new androidx.dynamicanimation.animation.DynamicAnimation$15
            java.lang.String r1 = "FloatValueHolder"
            r0.<init>(r2, r1, r3)
            r2.mProperty = r0
            r3 = 1065353216(0x3f800000, float:1.0)
            r2.mMinVisibleChange = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.dynamicanimation.animation.DynamicAnimation.<init>(androidx.dynamicanimation.animation.FloatValueHolder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    <K> DynamicAnimation(K r3, androidx.dynamicanimation.animation.FloatPropertyCompat<K> r4) {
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
            r2.mVelocity = r0
            r0 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r2.mValue = r0
            r1 = 0
            r2.mStartValueIsSet = r1
            r2.mRunning = r1
            r2.mMaxValue = r0
            float r0 = -r0
            r2.mMinValue = r0
            r0 = 0
            r2.mLastFrameTime = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.mEndListeners = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.mUpdateListeners = r0
            r2.mTarget = r3
            r2.mProperty = r4
            androidx.dynamicanimation.animation.DynamicAnimation$ViewProperty r3 = androidx.dynamicanimation.animation.DynamicAnimation.ROTATION
            if (r4 == r3) goto L57
            androidx.dynamicanimation.animation.DynamicAnimation$ViewProperty r3 = androidx.dynamicanimation.animation.DynamicAnimation.ROTATION_X
            if (r4 == r3) goto L57
            androidx.dynamicanimation.animation.DynamicAnimation$ViewProperty r3 = androidx.dynamicanimation.animation.DynamicAnimation.ROTATION_Y
            if (r4 != r3) goto L3d
            goto L57
        L3d:
            androidx.dynamicanimation.animation.DynamicAnimation$ViewProperty r3 = androidx.dynamicanimation.animation.DynamicAnimation.ALPHA
            r0 = 998244352(0x3b800000, float:0.00390625)
            if (r4 != r3) goto L46
            r2.mMinVisibleChange = r0
            goto L5c
        L46:
            androidx.dynamicanimation.animation.DynamicAnimation$ViewProperty r3 = androidx.dynamicanimation.animation.DynamicAnimation.SCALE_X
            if (r4 == r3) goto L54
            androidx.dynamicanimation.animation.DynamicAnimation$ViewProperty r3 = androidx.dynamicanimation.animation.DynamicAnimation.SCALE_Y
            if (r4 != r3) goto L4f
            goto L54
        L4f:
            r3 = 1065353216(0x3f800000, float:1.0)
            r2.mMinVisibleChange = r3
            goto L5c
        L54:
            r2.mMinVisibleChange = r0
            goto L5c
        L57:
            r3 = 1036831949(0x3dcccccd, float:0.1)
            r2.mMinVisibleChange = r3
        L5c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.dynamicanimation.animation.DynamicAnimation.<init>(java.lang.Object, androidx.dynamicanimation.animation.FloatPropertyCompat):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public T setStartValue(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mValue = r2
            r2 = 1
            r1.mStartValueIsSet = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.dynamicanimation.animation.DynamicAnimation.setStartValue(float):androidx.dynamicanimation.animation.DynamicAnimation");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public T setStartVelocity(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mVelocity = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.dynamicanimation.animation.DynamicAnimation.setStartVelocity(float):androidx.dynamicanimation.animation.DynamicAnimation");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public T setMaxValue(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mMaxValue = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.dynamicanimation.animation.DynamicAnimation.setMaxValue(float):androidx.dynamicanimation.animation.DynamicAnimation");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public T setMinValue(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mMinValue = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.dynamicanimation.animation.DynamicAnimation.setMinValue(float):androidx.dynamicanimation.animation.DynamicAnimation");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public T addEndListener(androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener> r0 = r1.mEndListeners
            boolean r0 = r0.contains(r2)
            if (r0 != 0) goto L12
            java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener> r0 = r1.mEndListeners
            r0.add(r2)
        L12:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.dynamicanimation.animation.DynamicAnimation.addEndListener(androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener):androidx.dynamicanimation.animation.DynamicAnimation");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void removeEndListener(androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener> r0 = r1.mEndListeners
            removeEntry(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.dynamicanimation.animation.DynamicAnimation.removeEndListener(androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public T addUpdateListener(androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationUpdateListener r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isRunning()
            if (r0 != 0) goto L19
            java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationUpdateListener> r0 = r1.mUpdateListeners
            boolean r0 = r0.contains(r2)
            if (r0 != 0) goto L18
            java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationUpdateListener> r0 = r1.mUpdateListeners
            r0.add(r2)
        L18:
            return r1
        L19:
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Error: Update listeners must be added beforethe animation."
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.dynamicanimation.animation.DynamicAnimation.addUpdateListener(androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationUpdateListener):androidx.dynamicanimation.animation.DynamicAnimation");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void removeUpdateListener(androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationUpdateListener r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationUpdateListener> r0 = r1.mUpdateListeners
            removeEntry(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.dynamicanimation.animation.DynamicAnimation.removeUpdateListener(androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationUpdateListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public T setMinimumVisibleChange(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L13
            r1.mMinVisibleChange = r2
            r0 = 1061158912(0x3f400000, float:0.75)
            float r2 = r2 * r0
            r1.setValueThreshold(r2)
            return r1
        L13:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Minimum visible change must be positive."
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.dynamicanimation.animation.DynamicAnimation.setMinimumVisibleChange(float):androidx.dynamicanimation.animation.DynamicAnimation");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getMinimumVisibleChange() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mMinVisibleChange
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.dynamicanimation.animation.DynamicAnimation.getMinimumVisibleChange():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static <T> void removeNullEntries(java.util.ArrayList<T> r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.size()
            int r0 = r0 + (-1)
        Lb:
            if (r0 < 0) goto L19
            java.lang.Object r1 = r2.get(r0)
            if (r1 != 0) goto L16
            r2.remove(r0)
        L16:
            int r0 = r0 + (-1)
            goto Lb
        L19:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.dynamicanimation.animation.DynamicAnimation.removeNullEntries(java.util.ArrayList):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static <T> void removeEntry(java.util.ArrayList<T> r1, T r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r1.indexOf(r2)
            if (r2 < 0) goto Lf
            r0 = 0
            r1.set(r2, r0)
        Lf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.dynamicanimation.animation.DynamicAnimation.removeEntry(java.util.ArrayList, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void start() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            if (r0 != r1) goto L17
            boolean r0 = r2.mRunning
            if (r0 != 0) goto L16
            r2.startAnimationInternal()
        L16:
            return
        L17:
            android.util.AndroidRuntimeException r0 = new android.util.AndroidRuntimeException
            java.lang.String r1 = "Animations may only be started on the main thread"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.dynamicanimation.animation.DynamicAnimation.start():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void cancel() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            if (r0 != r1) goto L18
            boolean r0 = r2.mRunning
            if (r0 == 0) goto L17
            r0 = 1
            r2.endAnimationInternal(r0)
        L17:
            return
        L18:
            android.util.AndroidRuntimeException r0 = new android.util.AndroidRuntimeException
            java.lang.String r1 = "Animations may only be canceled on the main thread"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.dynamicanimation.animation.DynamicAnimation.cancel():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isRunning() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mRunning
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.dynamicanimation.animation.DynamicAnimation.isRunning():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void startAnimationInternal() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.mRunning
            if (r0 != 0) goto L36
            r0 = 1
            r3.mRunning = r0
            boolean r0 = r3.mStartValueIsSet
            if (r0 != 0) goto L16
            float r0 = r3.getPropertyValue()
            r3.mValue = r0
        L16:
            float r0 = r3.mValue
            float r1 = r3.mMaxValue
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 > 0) goto L2e
            float r1 = r3.mMinValue
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L2e
            androidx.dynamicanimation.animation.AnimationHandler r0 = androidx.dynamicanimation.animation.AnimationHandler.getInstance()
            r1 = 0
            r0.addAnimationFrameCallback(r3, r1)
            goto L36
        L2e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Starting value need to be in between min value and max value"
            r0.<init>(r1)
            throw r0
        L36:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.dynamicanimation.animation.DynamicAnimation.startAnimationInternal():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.dynamicanimation.animation.AnimationHandler.AnimationFrameCallback
    public boolean doAnimationFrame(long r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = r4.mLastFrameTime
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r3 = 0
            if (r2 != 0) goto L16
            r4.mLastFrameTime = r5
            float r5 = r4.mValue
            r4.setPropertyValue(r5)
            return r3
        L16:
            long r0 = r5 - r0
            r4.mLastFrameTime = r5
            boolean r5 = r4.updateValueAndVelocity(r0)
            float r6 = r4.mValue
            float r0 = r4.mMaxValue
            float r6 = java.lang.Math.min(r6, r0)
            r4.mValue = r6
            float r0 = r4.mMinValue
            float r6 = java.lang.Math.max(r6, r0)
            r4.mValue = r6
            r4.setPropertyValue(r6)
            if (r5 == 0) goto L38
            r4.endAnimationInternal(r3)
        L38:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.dynamicanimation.animation.DynamicAnimation.doAnimationFrame(long):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void endAnimationInternal(boolean r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r4.mRunning = r0
            androidx.dynamicanimation.animation.AnimationHandler r1 = androidx.dynamicanimation.animation.AnimationHandler.getInstance()
            r1.removeCallback(r4)
            r1 = 0
            r4.mLastFrameTime = r1
            r4.mStartValueIsSet = r0
        L15:
            java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener> r1 = r4.mEndListeners
            int r1 = r1.size()
            if (r0 >= r1) goto L37
            java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener> r1 = r4.mEndListeners
            java.lang.Object r1 = r1.get(r0)
            if (r1 == 0) goto L34
            java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener> r1 = r4.mEndListeners
            java.lang.Object r1 = r1.get(r0)
            androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener r1 = (androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener) r1
            float r2 = r4.mValue
            float r3 = r4.mVelocity
            r1.onAnimationEnd(r4, r5, r2, r3)
        L34:
            int r0 = r0 + 1
            goto L15
        L37:
            java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener> r5 = r4.mEndListeners
            removeNullEntries(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.dynamicanimation.animation.DynamicAnimation.endAnimationInternal(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void setPropertyValue(float r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.dynamicanimation.animation.FloatPropertyCompat r0 = r3.mProperty
            java.lang.Object r1 = r3.mTarget
            r0.setValue(r1, r4)
            r4 = 0
        Ld:
            java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationUpdateListener> r0 = r3.mUpdateListeners
            int r0 = r0.size()
            if (r4 >= r0) goto L2f
            java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationUpdateListener> r0 = r3.mUpdateListeners
            java.lang.Object r0 = r0.get(r4)
            if (r0 == 0) goto L2c
            java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationUpdateListener> r0 = r3.mUpdateListeners
            java.lang.Object r0 = r0.get(r4)
            androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationUpdateListener r0 = (androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationUpdateListener) r0
            float r1 = r3.mValue
            float r2 = r3.mVelocity
            r0.onAnimationUpdate(r3, r1, r2)
        L2c:
            int r4 = r4 + 1
            goto Ld
        L2f:
            java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationUpdateListener> r4 = r3.mUpdateListeners
            removeNullEntries(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.dynamicanimation.animation.DynamicAnimation.setPropertyValue(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    float getValueThreshold() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r2.mMinVisibleChange
            r1 = 1061158912(0x3f400000, float:0.75)
            float r0 = r0 * r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.dynamicanimation.animation.DynamicAnimation.getValueThreshold():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private float getPropertyValue() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.dynamicanimation.animation.FloatPropertyCompat r0 = r2.mProperty
            java.lang.Object r1 = r2.mTarget
            float r0 = r0.getValue(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.dynamicanimation.animation.DynamicAnimation.getPropertyValue():float");
    }
}
