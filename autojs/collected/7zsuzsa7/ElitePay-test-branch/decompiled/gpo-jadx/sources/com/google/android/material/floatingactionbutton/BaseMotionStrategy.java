package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.content.Context;
import com.google.android.material.animation.MotionSpec;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
abstract class BaseMotionStrategy implements MotionStrategy {
    private final Context context;
    private MotionSpec defaultMotionSpec;
    private final ExtendedFloatingActionButton fab;
    private final ArrayList<Animator.AnimatorListener> listeners;
    private MotionSpec motionSpec;
    private final AnimatorTracker tracker;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton access$000(com.google.android.material.floatingactionbutton.BaseMotionStrategy r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r1 = r1.fab
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.floatingactionbutton.BaseMotionStrategy.access$000(com.google.android.material.floatingactionbutton.BaseMotionStrategy):com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    BaseMotionStrategy(com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r2, com.google.android.material.floatingactionbutton.AnimatorTracker r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.listeners = r0
            r1.fab = r2
            android.content.Context r2 = r2.getContext()
            r1.context = r2
            r1.tracker = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.floatingactionbutton.BaseMotionStrategy.<init>(com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton, com.google.android.material.floatingactionbutton.AnimatorTracker):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.material.floatingactionbutton.MotionStrategy
    public final void setMotionSpec(com.google.android.material.animation.MotionSpec r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.motionSpec = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.floatingactionbutton.BaseMotionStrategy.setMotionSpec(com.google.android.material.animation.MotionSpec):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.material.floatingactionbutton.MotionStrategy
    public final com.google.android.material.animation.MotionSpec getCurrentMotionSpec() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.animation.MotionSpec r0 = r2.motionSpec
            if (r0 == 0) goto La
            return r0
        La:
            com.google.android.material.animation.MotionSpec r0 = r2.defaultMotionSpec
            if (r0 != 0) goto L1a
            android.content.Context r0 = r2.context
            int r1 = r2.getDefaultMotionSpecResource()
            com.google.android.material.animation.MotionSpec r0 = com.google.android.material.animation.MotionSpec.createFromResource(r0, r1)
            r2.defaultMotionSpec = r0
        L1a:
            com.google.android.material.animation.MotionSpec r0 = r2.defaultMotionSpec
            java.lang.Object r0 = androidx.core.util.Preconditions.checkNotNull(r0)
            com.google.android.material.animation.MotionSpec r0 = (com.google.android.material.animation.MotionSpec) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.floatingactionbutton.BaseMotionStrategy.getCurrentMotionSpec():com.google.android.material.animation.MotionSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.material.floatingactionbutton.MotionStrategy
    public final void addAnimationListener(android.animation.Animator.AnimatorListener r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<android.animation.Animator$AnimatorListener> r0 = r1.listeners
            r0.add(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.floatingactionbutton.BaseMotionStrategy.addAnimationListener(android.animation.Animator$AnimatorListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.material.floatingactionbutton.MotionStrategy
    public final void removeAnimationListener(android.animation.Animator.AnimatorListener r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<android.animation.Animator$AnimatorListener> r0 = r1.listeners
            r0.remove(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.floatingactionbutton.BaseMotionStrategy.removeAnimationListener(android.animation.Animator$AnimatorListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.material.floatingactionbutton.MotionStrategy
    public final java.util.List<android.animation.Animator.AnimatorListener> getListeners() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<android.animation.Animator$AnimatorListener> r0 = r1.listeners
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.floatingactionbutton.BaseMotionStrategy.getListeners():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.material.floatingactionbutton.MotionStrategy
    public com.google.android.material.animation.MotionSpec getMotionSpec() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.animation.MotionSpec r0 = r1.motionSpec
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.floatingactionbutton.BaseMotionStrategy.getMotionSpec():com.google.android.material.animation.MotionSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.material.floatingactionbutton.MotionStrategy
    public void onAnimationStart(android.animation.Animator r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.floatingactionbutton.AnimatorTracker r0 = r1.tracker
            r0.onNextAnimationStart(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.floatingactionbutton.BaseMotionStrategy.onAnimationStart(android.animation.Animator):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.material.floatingactionbutton.MotionStrategy
    public void onAnimationEnd() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.floatingactionbutton.AnimatorTracker r0 = r1.tracker
            r0.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.floatingactionbutton.BaseMotionStrategy.onAnimationEnd():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.material.floatingactionbutton.MotionStrategy
    public void onAnimationCancel() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.floatingactionbutton.AnimatorTracker r0 = r1.tracker
            r0.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.floatingactionbutton.BaseMotionStrategy.onAnimationCancel():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.material.floatingactionbutton.MotionStrategy
    public android.animation.AnimatorSet createAnimator() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.animation.MotionSpec r0 = r1.getCurrentMotionSpec()
            android.animation.AnimatorSet r0 = r1.createAnimator(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.floatingactionbutton.BaseMotionStrategy.createAnimator():android.animation.AnimatorSet");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    android.animation.AnimatorSet createAnimator(com.google.android.material.animation.MotionSpec r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.String r1 = "opacity"
            boolean r2 = r7.hasPropertyValues(r1)
            if (r2 == 0) goto L1d
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r2 = r6.fab
            android.util.Property r3 = android.view.View.ALPHA
            android.animation.ObjectAnimator r1 = r7.getAnimator(r1, r2, r3)
            r0.add(r1)
        L1d:
            java.lang.String r1 = "scale"
            boolean r2 = r7.hasPropertyValues(r1)
            if (r2 == 0) goto L3b
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r2 = r6.fab
            android.util.Property r3 = android.view.View.SCALE_Y
            android.animation.ObjectAnimator r2 = r7.getAnimator(r1, r2, r3)
            r0.add(r2)
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r2 = r6.fab
            android.util.Property r3 = android.view.View.SCALE_X
            android.animation.ObjectAnimator r1 = r7.getAnimator(r1, r2, r3)
            r0.add(r1)
        L3b:
            java.lang.String r1 = "width"
            boolean r2 = r7.hasPropertyValues(r1)
            if (r2 == 0) goto L4e
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r2 = r6.fab
            android.util.Property<android.view.View, java.lang.Float> r3 = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.WIDTH
            android.animation.ObjectAnimator r1 = r7.getAnimator(r1, r2, r3)
            r0.add(r1)
        L4e:
            java.lang.String r1 = "height"
            boolean r2 = r7.hasPropertyValues(r1)
            if (r2 == 0) goto L61
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r2 = r6.fab
            android.util.Property<android.view.View, java.lang.Float> r3 = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.HEIGHT
            android.animation.ObjectAnimator r1 = r7.getAnimator(r1, r2, r3)
            r0.add(r1)
        L61:
            java.lang.String r1 = "paddingStart"
            boolean r2 = r7.hasPropertyValues(r1)
            if (r2 == 0) goto L74
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r2 = r6.fab
            android.util.Property<android.view.View, java.lang.Float> r3 = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.PADDING_START
            android.animation.ObjectAnimator r1 = r7.getAnimator(r1, r2, r3)
            r0.add(r1)
        L74:
            java.lang.String r1 = "paddingEnd"
            boolean r2 = r7.hasPropertyValues(r1)
            if (r2 == 0) goto L87
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r2 = r6.fab
            android.util.Property<android.view.View, java.lang.Float> r3 = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.PADDING_END
            android.animation.ObjectAnimator r1 = r7.getAnimator(r1, r2, r3)
            r0.add(r1)
        L87:
            java.lang.String r1 = "labelOpacity"
            boolean r2 = r7.hasPropertyValues(r1)
            if (r2 == 0) goto La1
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r2 = r6.fab
            com.google.android.material.floatingactionbutton.BaseMotionStrategy$1 r3 = new com.google.android.material.floatingactionbutton.BaseMotionStrategy$1
            java.lang.Class<java.lang.Float> r4 = java.lang.Float.class
            java.lang.String r5 = "LABEL_OPACITY_PROPERTY"
            r3.<init>(r6, r4, r5)
            android.animation.ObjectAnimator r7 = r7.getAnimator(r1, r2, r3)
            r0.add(r7)
        La1:
            android.animation.AnimatorSet r7 = new android.animation.AnimatorSet
            r7.<init>()
            com.google.android.material.animation.AnimatorSetCompat.playTogether(r7, r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.floatingactionbutton.BaseMotionStrategy.createAnimator(com.google.android.material.animation.MotionSpec):android.animation.AnimatorSet");
    }
}
