package com.google.android.material.progressindicator;

import android.animation.ObjectAnimator;
import android.util.Property;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;

/* JADX INFO: loaded from: classes.dex */
final class CircularIndeterminateAnimatorDelegate extends IndeterminateAnimatorDelegate<ObjectAnimator> {
    private static final Property<CircularIndeterminateAnimatorDelegate, Float> ANIMATION_FRACTION;
    private static final Property<CircularIndeterminateAnimatorDelegate, Float> COMPLETE_END_FRACTION;
    private static final int CONSTANT_ROTATION_DEGREES = 1520;
    private static final int[] DELAY_TO_COLLAPSE_IN_MS;
    private static final int[] DELAY_TO_EXPAND_IN_MS;
    private static final int[] DELAY_TO_FADE_IN_MS;
    private static final int DURATION_TO_COLLAPSE_IN_MS = 667;
    private static final int DURATION_TO_COMPLETE_END_IN_MS = 333;
    private static final int DURATION_TO_EXPAND_IN_MS = 667;
    private static final int DURATION_TO_FADE_IN_MS = 333;
    private static final int EXTRA_DEGREES_PER_CYCLE = 250;
    private static final int TAIL_DEGREES_OFFSET = -20;
    private static final int TOTAL_CYCLES = 4;
    private static final int TOTAL_DURATION_IN_MS = 5400;
    private float animationFraction;
    private ObjectAnimator animator;
    Animatable2Compat.AnimationCallback animatorCompleteCallback;
    private final BaseProgressIndicatorSpec baseSpec;
    private ObjectAnimator completeEndAnimator;
    private float completeEndFraction;
    private int indicatorColorIndexOffset;
    private final FastOutSlowInInterpolator interpolator;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ int access$000(com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = r1.indicatorColorIndexOffset
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.access$000(com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ int access$002(com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.indicatorColorIndexOffset = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.access$002(com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.android.material.progressindicator.BaseProgressIndicatorSpec access$100(com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.progressindicator.BaseProgressIndicatorSpec r1 = r1.baseSpec
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.access$100(com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate):com.google.android.material.progressindicator.BaseProgressIndicatorSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ float access$200(com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r1 = r1.getAnimationFraction()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.access$200(com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ float access$300(com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r1 = r1.getCompleteEndFraction()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.access$300(com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$400(com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate r1, float r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.setCompleteEndFraction(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.access$400(com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate, float):void");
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
            r0 = 2700(0xa8c, float:3.784E-42)
            r1 = 4050(0xfd2, float:5.675E-42)
            r2 = 0
            r3 = 1350(0x546, float:1.892E-42)
            int[] r0 = new int[]{r2, r3, r0, r1}
            com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.DELAY_TO_EXPAND_IN_MS = r0
            r0 = 3367(0xd27, float:4.718E-42)
            r1 = 4717(0x126d, float:6.61E-42)
            r2 = 667(0x29b, float:9.35E-43)
            r3 = 2017(0x7e1, float:2.826E-42)
            int[] r0 = new int[]{r2, r3, r0, r1}
            com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.DELAY_TO_COLLAPSE_IN_MS = r0
            r0 = 3700(0xe74, float:5.185E-42)
            r1 = 5050(0x13ba, float:7.077E-42)
            r2 = 1000(0x3e8, float:1.401E-42)
            r3 = 2350(0x92e, float:3.293E-42)
            int[] r0 = new int[]{r2, r3, r0, r1}
            com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.DELAY_TO_FADE_IN_MS = r0
            com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate$3 r0 = new com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate$3
            java.lang.Class<java.lang.Float> r1 = java.lang.Float.class
            java.lang.String r2 = "animationFraction"
            r0.<init>(r1, r2)
            com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.ANIMATION_FRACTION = r0
            com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate$4 r0 = new com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate$4
            java.lang.Class<java.lang.Float> r1 = java.lang.Float.class
            java.lang.String r2 = "completeEndFraction"
            r0.<init>(r1, r2)
            com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.COMPLETE_END_FRACTION = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public CircularIndeterminateAnimatorDelegate(com.google.android.material.progressindicator.CircularProgressIndicatorSpec r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r1.<init>(r0)
            r0 = 0
            r1.indicatorColorIndexOffset = r0
            r0 = 0
            r1.animatorCompleteCallback = r0
            r1.baseSpec = r2
            androidx.interpolator.view.animation.FastOutSlowInInterpolator r2 = new androidx.interpolator.view.animation.FastOutSlowInInterpolator
            r2.<init>()
            r1.interpolator = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.<init>(com.google.android.material.progressindicator.CircularProgressIndicatorSpec):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    void startAnimator() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.maybeInitializeAnimators()
            r1.resetPropertiesForNewStart()
            android.animation.ObjectAnimator r0 = r1.animator
            r0.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.startAnimator():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void maybeInitializeAnimators() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.animation.ObjectAnimator r0 = r4.animator
            r1 = 2
            if (r0 != 0) goto L32
            android.util.Property<com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate, java.lang.Float> r0 = com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.ANIMATION_FRACTION
            float[] r2 = new float[r1]
            r2 = {x005a: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ObjectAnimator r0 = android.animation.ObjectAnimator.ofFloat(r4, r0, r2)
            r4.animator = r0
            r2 = 5400(0x1518, double:2.668E-320)
            r0.setDuration(r2)
            android.animation.ObjectAnimator r0 = r4.animator
            r2 = 0
            r0.setInterpolator(r2)
            android.animation.ObjectAnimator r0 = r4.animator
            r2 = -1
            r0.setRepeatCount(r2)
            android.animation.ObjectAnimator r0 = r4.animator
            com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate$1 r2 = new com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate$1
            r2.<init>(r4)
            r0.addListener(r2)
        L32:
            android.animation.ObjectAnimator r0 = r4.completeEndAnimator
            if (r0 != 0) goto L59
            android.util.Property<com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate, java.lang.Float> r0 = com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.COMPLETE_END_FRACTION
            float[] r1 = new float[r1]
            r1 = {x0062: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ObjectAnimator r0 = android.animation.ObjectAnimator.ofFloat(r4, r0, r1)
            r4.completeEndAnimator = r0
            r1 = 333(0x14d, double:1.645E-321)
            r0.setDuration(r1)
            android.animation.ObjectAnimator r0 = r4.completeEndAnimator
            androidx.interpolator.view.animation.FastOutSlowInInterpolator r1 = r4.interpolator
            r0.setInterpolator(r1)
            android.animation.ObjectAnimator r0 = r4.completeEndAnimator
            com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate$2 r1 = new com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate$2
            r1.<init>(r4)
            r0.addListener(r1)
        L59:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.maybeInitializeAnimators():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    void cancelAnimatorImmediately() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.animation.ObjectAnimator r0 = r1.animator
            if (r0 == 0) goto Lc
            r0.cancel()
        Lc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.cancelAnimatorImmediately():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    void requestCancelAnimatorAfterCurrentCycle() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.animation.ObjectAnimator r0 = r1.completeEndAnimator
            if (r0 == 0) goto L21
            boolean r0 = r0.isRunning()
            if (r0 == 0) goto L10
            goto L21
        L10:
            com.google.android.material.progressindicator.IndeterminateDrawable r0 = r1.drawable
            boolean r0 = r0.isVisible()
            if (r0 == 0) goto L1e
            android.animation.ObjectAnimator r0 = r1.completeEndAnimator
            r0.start()
            goto L21
        L1e:
            r1.cancelAnimatorImmediately()
        L21:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.requestCancelAnimatorAfterCurrentCycle():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    public void invalidateSpecValues() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.resetPropertiesForNewStart()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.invalidateSpecValues():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    public void registerAnimatorsCompleteCallback(androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.animatorCompleteCallback = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.registerAnimatorsCompleteCallback(androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    public void unregisterAnimatorsCompleteCallback() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.animatorCompleteCallback = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.unregisterAnimatorsCompleteCallback():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void updateSegmentPositions(int r9) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float[] r0 = r8.segmentPositions
            float r1 = r8.animationFraction
            r2 = 1153302528(0x44be0000, float:1520.0)
            float r1 = r1 * r2
            r3 = -1046478848(0xffffffffc1a00000, float:-20.0)
            float r1 = r1 + r3
            r3 = 0
            r0[r3] = r1
            float[] r0 = r8.segmentPositions
            float r1 = r8.animationFraction
            float r1 = r1 * r2
            r2 = 1
            r0[r2] = r1
            r0 = r3
        L1b:
            r1 = 4
            if (r0 >= r1) goto L51
            int[] r1 = com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.DELAY_TO_EXPAND_IN_MS
            r1 = r1[r0]
            r4 = 667(0x29b, float:9.35E-43)
            float r1 = r8.getFractionInRange(r9, r1, r4)
            float[] r5 = r8.segmentPositions
            r6 = r5[r2]
            androidx.interpolator.view.animation.FastOutSlowInInterpolator r7 = r8.interpolator
            float r1 = r7.getInterpolation(r1)
            r7 = 1132068864(0x437a0000, float:250.0)
            float r1 = r1 * r7
            float r6 = r6 + r1
            r5[r2] = r6
            int[] r1 = com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.DELAY_TO_COLLAPSE_IN_MS
            r1 = r1[r0]
            float r1 = r8.getFractionInRange(r9, r1, r4)
            float[] r4 = r8.segmentPositions
            r5 = r4[r3]
            androidx.interpolator.view.animation.FastOutSlowInInterpolator r6 = r8.interpolator
            float r1 = r6.getInterpolation(r1)
            float r1 = r1 * r7
            float r5 = r5 + r1
            r4[r3] = r5
            int r0 = r0 + 1
            goto L1b
        L51:
            float[] r9 = r8.segmentPositions
            r0 = r9[r3]
            float[] r1 = r8.segmentPositions
            r1 = r1[r2]
            float[] r4 = r8.segmentPositions
            r4 = r4[r3]
            float r1 = r1 - r4
            float r4 = r8.completeEndFraction
            float r1 = r1 * r4
            float r0 = r0 + r1
            r9[r3] = r0
            float[] r9 = r8.segmentPositions
            r0 = r9[r3]
            r1 = 1135869952(0x43b40000, float:360.0)
            float r0 = r0 / r1
            r9[r3] = r0
            float[] r9 = r8.segmentPositions
            r0 = r9[r2]
            float r0 = r0 / r1
            r9[r2] = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.updateSegmentPositions(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void maybeUpdateSegmentColors(int r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r0
        L7:
            r2 = 4
            if (r1 >= r2) goto L72
            int[] r2 = com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.DELAY_TO_FADE_IN_MS
            r2 = r2[r1]
            r3 = 333(0x14d, float:4.67E-43)
            float r2 = r5.getFractionInRange(r6, r2, r3)
            r3 = 0
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 < 0) goto L6f
            r3 = 1065353216(0x3f800000, float:1.0)
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 > 0) goto L6f
            int r6 = r5.indicatorColorIndexOffset
            int r1 = r1 + r6
            com.google.android.material.progressindicator.BaseProgressIndicatorSpec r6 = r5.baseSpec
            int[] r6 = r6.indicatorColors
            int r6 = r6.length
            int r1 = r1 % r6
            int r6 = r1 + 1
            com.google.android.material.progressindicator.BaseProgressIndicatorSpec r3 = r5.baseSpec
            int[] r3 = r3.indicatorColors
            int r3 = r3.length
            int r6 = r6 % r3
            com.google.android.material.progressindicator.BaseProgressIndicatorSpec r3 = r5.baseSpec
            int[] r3 = r3.indicatorColors
            r1 = r3[r1]
            com.google.android.material.progressindicator.IndeterminateDrawable r3 = r5.drawable
            int r3 = r3.getAlpha()
            int r1 = com.google.android.material.color.MaterialColors.compositeARGBWithAlpha(r1, r3)
            com.google.android.material.progressindicator.BaseProgressIndicatorSpec r3 = r5.baseSpec
            int[] r3 = r3.indicatorColors
            r6 = r3[r6]
            com.google.android.material.progressindicator.IndeterminateDrawable r3 = r5.drawable
            int r3 = r3.getAlpha()
            int r6 = com.google.android.material.color.MaterialColors.compositeARGBWithAlpha(r6, r3)
            androidx.interpolator.view.animation.FastOutSlowInInterpolator r3 = r5.interpolator
            float r2 = r3.getInterpolation(r2)
            int[] r3 = r5.segmentColors
            com.google.android.material.animation.ArgbEvaluatorCompat r4 = com.google.android.material.animation.ArgbEvaluatorCompat.getInstance()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Integer r6 = r4.evaluate2(r2, r1, r6)
            int r6 = r6.intValue()
            r3[r0] = r6
            goto L72
        L6f:
            int r1 = r1 + 1
            goto L7
        L72:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.maybeUpdateSegmentColors(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void resetPropertiesForNewStart() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r4.indicatorColorIndexOffset = r0
            int[] r1 = r4.segmentColors
            com.google.android.material.progressindicator.BaseProgressIndicatorSpec r2 = r4.baseSpec
            int[] r2 = r2.indicatorColors
            r2 = r2[r0]
            com.google.android.material.progressindicator.IndeterminateDrawable r3 = r4.drawable
            int r3 = r3.getAlpha()
            int r2 = com.google.android.material.color.MaterialColors.compositeARGBWithAlpha(r2, r3)
            r1[r0] = r2
            r0 = 0
            r4.completeEndFraction = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.resetPropertiesForNewStart():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private float getAnimationFraction() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.animationFraction
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.getAnimationFraction():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void setAnimationFraction(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.animationFraction = r2
            r0 = 1168687104(0x45a8c000, float:5400.0)
            float r2 = r2 * r0
            int r2 = (int) r2
            r1.updateSegmentPositions(r2)
            r1.maybeUpdateSegmentColors(r2)
            com.google.android.material.progressindicator.IndeterminateDrawable r2 = r1.drawable
            r2.invalidateSelf()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.setAnimationFraction(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private float getCompleteEndFraction() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.completeEndFraction
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.getCompleteEndFraction():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setCompleteEndFraction(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.completeEndFraction = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.setCompleteEndFraction(float):void");
    }
}
