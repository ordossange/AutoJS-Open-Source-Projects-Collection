package androidx.transition;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class TransitionSet extends Transition {
    private static final int FLAG_CHANGE_EPICENTER = 8;
    private static final int FLAG_CHANGE_INTERPOLATOR = 1;
    private static final int FLAG_CHANGE_PATH_MOTION = 4;
    private static final int FLAG_CHANGE_PROPAGATION = 2;
    public static final int ORDERING_SEQUENTIAL = 1;
    public static final int ORDERING_TOGETHER = 0;
    private int mChangeFlags;
    int mCurrentListeners;
    private boolean mPlayTogether;
    boolean mStarted;
    private ArrayList<Transition> mTransitions;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public /* bridge */ /* synthetic */ androidx.transition.Transition addListener(androidx.transition.Transition.TransitionListener r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.transition.TransitionSet r2 = r1.addListener(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.addListener(androidx.transition.Transition$TransitionListener):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public /* bridge */ /* synthetic */ androidx.transition.Transition addTarget(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.transition.TransitionSet r2 = r1.addTarget(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.addTarget(int):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public /* bridge */ /* synthetic */ androidx.transition.Transition addTarget(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.transition.TransitionSet r2 = r1.addTarget(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.addTarget(android.view.View):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public /* bridge */ /* synthetic */ androidx.transition.Transition addTarget(java.lang.Class r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.transition.TransitionSet r2 = r1.addTarget(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.addTarget(java.lang.Class):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public /* bridge */ /* synthetic */ androidx.transition.Transition addTarget(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.transition.TransitionSet r2 = r1.addTarget(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.addTarget(java.lang.String):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: clone */
    public /* bridge */ /* synthetic */ java.lang.Object mo53clone() throws java.lang.CloneNotSupportedException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.transition.Transition r0 = r1.clone()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.mo53clone():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public /* bridge */ /* synthetic */ androidx.transition.Transition removeListener(androidx.transition.Transition.TransitionListener r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.transition.TransitionSet r2 = r1.removeListener(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.removeListener(androidx.transition.Transition$TransitionListener):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public /* bridge */ /* synthetic */ androidx.transition.Transition removeTarget(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.transition.TransitionSet r2 = r1.removeTarget(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.removeTarget(int):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public /* bridge */ /* synthetic */ androidx.transition.Transition removeTarget(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.transition.TransitionSet r2 = r1.removeTarget(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.removeTarget(android.view.View):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public /* bridge */ /* synthetic */ androidx.transition.Transition removeTarget(java.lang.Class r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.transition.TransitionSet r2 = r1.removeTarget(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.removeTarget(java.lang.Class):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public /* bridge */ /* synthetic */ androidx.transition.Transition removeTarget(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.transition.TransitionSet r2 = r1.removeTarget(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.removeTarget(java.lang.String):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public /* bridge */ /* synthetic */ androidx.transition.Transition setDuration(long r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.transition.TransitionSet r2 = r1.setDuration(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.setDuration(long):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public /* bridge */ /* synthetic */ androidx.transition.Transition setInterpolator(android.animation.TimeInterpolator r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.transition.TransitionSet r2 = r1.setInterpolator(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.setInterpolator(android.animation.TimeInterpolator):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    /* bridge */ /* synthetic */ androidx.transition.Transition setSceneRoot(android.view.ViewGroup r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.transition.TransitionSet r2 = r1.setSceneRoot(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.setSceneRoot(android.view.ViewGroup):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public /* bridge */ /* synthetic */ androidx.transition.Transition setStartDelay(long r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.transition.TransitionSet r2 = r1.setStartDelay(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.setStartDelay(long):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public TransitionSet() {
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
            r1.mTransitions = r0
            r0 = 1
            r1.mPlayTogether = r0
            r0 = 0
            r1.mStarted = r0
            r1.mChangeFlags = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public TransitionSet(android.content.Context r3, android.util.AttributeSet r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>(r3, r4)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.mTransitions = r0
            r0 = 1
            r2.mPlayTogether = r0
            r0 = 0
            r2.mStarted = r0
            r2.mChangeFlags = r0
            int[] r1 = androidx.transition.Styleable.TRANSITION_SET
            android.content.res.TypedArray r3 = r3.obtainStyledAttributes(r4, r1)
            android.content.res.XmlResourceParser r4 = (android.content.res.XmlResourceParser) r4
            java.lang.String r1 = "transitionOrdering"
            int r4 = androidx.core.content.res.TypedArrayUtils.getNamedInt(r3, r4, r1, r0, r0)
            r2.setOrdering(r4)
            r3.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.transition.TransitionSet setOrdering(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r4 == 0) goto L23
            if (r4 != r0) goto Le
            r4 = 0
            r3.mPlayTogether = r4
            goto L25
        Le:
            android.util.AndroidRuntimeException r0 = new android.util.AndroidRuntimeException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Invalid parameter for TransitionSet ordering: "
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        L23:
            r3.mPlayTogether = r0
        L25:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.setOrdering(int):androidx.transition.TransitionSet");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getOrdering() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mPlayTogether
            r0 = r0 ^ 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.getOrdering():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.transition.TransitionSet addTransition(androidx.transition.Transition r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.addTransitionInternal(r5)
            long r0 = r4.mDuration
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L15
            long r0 = r4.mDuration
            r5.setDuration(r0)
        L15:
            int r0 = r4.mChangeFlags
            r0 = r0 & 1
            if (r0 == 0) goto L22
            android.animation.TimeInterpolator r0 = r4.getInterpolator()
            r5.setInterpolator(r0)
        L22:
            int r0 = r4.mChangeFlags
            r0 = r0 & 2
            if (r0 == 0) goto L2f
            androidx.transition.TransitionPropagation r0 = r4.getPropagation()
            r5.setPropagation(r0)
        L2f:
            int r0 = r4.mChangeFlags
            r0 = r0 & 4
            if (r0 == 0) goto L3c
            androidx.transition.PathMotion r0 = r4.getPathMotion()
            r5.setPathMotion(r0)
        L3c:
            int r0 = r4.mChangeFlags
            r0 = r0 & 8
            if (r0 == 0) goto L49
            androidx.transition.Transition$EpicenterCallback r0 = r4.getEpicenterCallback()
            r5.setEpicenterCallback(r0)
        L49:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.addTransition(androidx.transition.Transition):androidx.transition.TransitionSet");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void addTransitionInternal(androidx.transition.Transition r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.transition.Transition> r0 = r1.mTransitions
            r0.add(r2)
            r2.mParent = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.addTransitionInternal(androidx.transition.Transition):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getTransitionCount() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.transition.Transition> r0 = r1.mTransitions
            int r0 = r0.size()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.getTransitionCount():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.transition.Transition getTransitionAt(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 < 0) goto L19
            java.util.ArrayList<androidx.transition.Transition> r0 = r1.mTransitions
            int r0 = r0.size()
            if (r2 < r0) goto L10
            goto L19
        L10:
            java.util.ArrayList<androidx.transition.Transition> r0 = r1.mTransitions
            java.lang.Object r2 = r0.get(r2)
            androidx.transition.Transition r2 = (androidx.transition.Transition) r2
            return r2
        L19:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.getTransitionAt(int):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public androidx.transition.TransitionSet setDuration(long r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.setDuration(r5)
            long r0 = r4.mDuration
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L29
            java.util.ArrayList<androidx.transition.Transition> r0 = r4.mTransitions
            if (r0 == 0) goto L29
            int r0 = r0.size()
            r1 = 0
        L19:
            if (r1 >= r0) goto L29
            java.util.ArrayList<androidx.transition.Transition> r2 = r4.mTransitions
            java.lang.Object r2 = r2.get(r1)
            androidx.transition.Transition r2 = (androidx.transition.Transition) r2
            r2.setDuration(r5)
            int r1 = r1 + 1
            goto L19
        L29:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.setDuration(long):androidx.transition.TransitionSet");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public androidx.transition.TransitionSet setStartDelay(long r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.transition.Transition r2 = super.setStartDelay(r2)
            androidx.transition.TransitionSet r2 = (androidx.transition.TransitionSet) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.setStartDelay(long):androidx.transition.TransitionSet");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public androidx.transition.TransitionSet setInterpolator(android.animation.TimeInterpolator r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.mChangeFlags
            r0 = r0 | 1
            r3.mChangeFlags = r0
            java.util.ArrayList<androidx.transition.Transition> r0 = r3.mTransitions
            if (r0 == 0) goto L24
            int r0 = r0.size()
            r1 = 0
        L14:
            if (r1 >= r0) goto L24
            java.util.ArrayList<androidx.transition.Transition> r2 = r3.mTransitions
            java.lang.Object r2 = r2.get(r1)
            androidx.transition.Transition r2 = (androidx.transition.Transition) r2
            r2.setInterpolator(r4)
            int r1 = r1 + 1
            goto L14
        L24:
            androidx.transition.Transition r4 = super.setInterpolator(r4)
            androidx.transition.TransitionSet r4 = (androidx.transition.TransitionSet) r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.setInterpolator(android.animation.TimeInterpolator):androidx.transition.TransitionSet");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public androidx.transition.TransitionSet addTarget(android.view.View r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            java.util.ArrayList<androidx.transition.Transition> r1 = r2.mTransitions
            int r1 = r1.size()
            if (r0 >= r1) goto L1c
            java.util.ArrayList<androidx.transition.Transition> r1 = r2.mTransitions
            java.lang.Object r1 = r1.get(r0)
            androidx.transition.Transition r1 = (androidx.transition.Transition) r1
            r1.addTarget(r3)
            int r0 = r0 + 1
            goto L6
        L1c:
            androidx.transition.Transition r3 = super.addTarget(r3)
            androidx.transition.TransitionSet r3 = (androidx.transition.TransitionSet) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.addTarget(android.view.View):androidx.transition.TransitionSet");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public androidx.transition.TransitionSet addTarget(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            java.util.ArrayList<androidx.transition.Transition> r1 = r2.mTransitions
            int r1 = r1.size()
            if (r0 >= r1) goto L1c
            java.util.ArrayList<androidx.transition.Transition> r1 = r2.mTransitions
            java.lang.Object r1 = r1.get(r0)
            androidx.transition.Transition r1 = (androidx.transition.Transition) r1
            r1.addTarget(r3)
            int r0 = r0 + 1
            goto L6
        L1c:
            androidx.transition.Transition r3 = super.addTarget(r3)
            androidx.transition.TransitionSet r3 = (androidx.transition.TransitionSet) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.addTarget(int):androidx.transition.TransitionSet");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public androidx.transition.TransitionSet addTarget(java.lang.String r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            java.util.ArrayList<androidx.transition.Transition> r1 = r2.mTransitions
            int r1 = r1.size()
            if (r0 >= r1) goto L1c
            java.util.ArrayList<androidx.transition.Transition> r1 = r2.mTransitions
            java.lang.Object r1 = r1.get(r0)
            androidx.transition.Transition r1 = (androidx.transition.Transition) r1
            r1.addTarget(r3)
            int r0 = r0 + 1
            goto L6
        L1c:
            androidx.transition.Transition r3 = super.addTarget(r3)
            androidx.transition.TransitionSet r3 = (androidx.transition.TransitionSet) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.addTarget(java.lang.String):androidx.transition.TransitionSet");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public androidx.transition.TransitionSet addTarget(java.lang.Class<?> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            java.util.ArrayList<androidx.transition.Transition> r1 = r2.mTransitions
            int r1 = r1.size()
            if (r0 >= r1) goto L1c
            java.util.ArrayList<androidx.transition.Transition> r1 = r2.mTransitions
            java.lang.Object r1 = r1.get(r0)
            androidx.transition.Transition r1 = (androidx.transition.Transition) r1
            r1.addTarget(r3)
            int r0 = r0 + 1
            goto L6
        L1c:
            androidx.transition.Transition r3 = super.addTarget(r3)
            androidx.transition.TransitionSet r3 = (androidx.transition.TransitionSet) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.addTarget(java.lang.Class):androidx.transition.TransitionSet");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public androidx.transition.TransitionSet addListener(androidx.transition.Transition.TransitionListener r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.transition.Transition r2 = super.addListener(r2)
            androidx.transition.TransitionSet r2 = (androidx.transition.TransitionSet) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.addListener(androidx.transition.Transition$TransitionListener):androidx.transition.TransitionSet");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public androidx.transition.TransitionSet removeTarget(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            java.util.ArrayList<androidx.transition.Transition> r1 = r2.mTransitions
            int r1 = r1.size()
            if (r0 >= r1) goto L1c
            java.util.ArrayList<androidx.transition.Transition> r1 = r2.mTransitions
            java.lang.Object r1 = r1.get(r0)
            androidx.transition.Transition r1 = (androidx.transition.Transition) r1
            r1.removeTarget(r3)
            int r0 = r0 + 1
            goto L6
        L1c:
            androidx.transition.Transition r3 = super.removeTarget(r3)
            androidx.transition.TransitionSet r3 = (androidx.transition.TransitionSet) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.removeTarget(int):androidx.transition.TransitionSet");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public androidx.transition.TransitionSet removeTarget(android.view.View r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            java.util.ArrayList<androidx.transition.Transition> r1 = r2.mTransitions
            int r1 = r1.size()
            if (r0 >= r1) goto L1c
            java.util.ArrayList<androidx.transition.Transition> r1 = r2.mTransitions
            java.lang.Object r1 = r1.get(r0)
            androidx.transition.Transition r1 = (androidx.transition.Transition) r1
            r1.removeTarget(r3)
            int r0 = r0 + 1
            goto L6
        L1c:
            androidx.transition.Transition r3 = super.removeTarget(r3)
            androidx.transition.TransitionSet r3 = (androidx.transition.TransitionSet) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.removeTarget(android.view.View):androidx.transition.TransitionSet");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public androidx.transition.TransitionSet removeTarget(java.lang.Class<?> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            java.util.ArrayList<androidx.transition.Transition> r1 = r2.mTransitions
            int r1 = r1.size()
            if (r0 >= r1) goto L1c
            java.util.ArrayList<androidx.transition.Transition> r1 = r2.mTransitions
            java.lang.Object r1 = r1.get(r0)
            androidx.transition.Transition r1 = (androidx.transition.Transition) r1
            r1.removeTarget(r3)
            int r0 = r0 + 1
            goto L6
        L1c:
            androidx.transition.Transition r3 = super.removeTarget(r3)
            androidx.transition.TransitionSet r3 = (androidx.transition.TransitionSet) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.removeTarget(java.lang.Class):androidx.transition.TransitionSet");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public androidx.transition.TransitionSet removeTarget(java.lang.String r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            java.util.ArrayList<androidx.transition.Transition> r1 = r2.mTransitions
            int r1 = r1.size()
            if (r0 >= r1) goto L1c
            java.util.ArrayList<androidx.transition.Transition> r1 = r2.mTransitions
            java.lang.Object r1 = r1.get(r0)
            androidx.transition.Transition r1 = (androidx.transition.Transition) r1
            r1.removeTarget(r3)
            int r0 = r0 + 1
            goto L6
        L1c:
            androidx.transition.Transition r3 = super.removeTarget(r3)
            androidx.transition.TransitionSet r3 = (androidx.transition.TransitionSet) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.removeTarget(java.lang.String):androidx.transition.TransitionSet");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public androidx.transition.Transition excludeTarget(android.view.View r3, boolean r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            java.util.ArrayList<androidx.transition.Transition> r1 = r2.mTransitions
            int r1 = r1.size()
            if (r0 >= r1) goto L1c
            java.util.ArrayList<androidx.transition.Transition> r1 = r2.mTransitions
            java.lang.Object r1 = r1.get(r0)
            androidx.transition.Transition r1 = (androidx.transition.Transition) r1
            r1.excludeTarget(r3, r4)
            int r0 = r0 + 1
            goto L6
        L1c:
            androidx.transition.Transition r3 = super.excludeTarget(r3, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.excludeTarget(android.view.View, boolean):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public androidx.transition.Transition excludeTarget(java.lang.String r3, boolean r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            java.util.ArrayList<androidx.transition.Transition> r1 = r2.mTransitions
            int r1 = r1.size()
            if (r0 >= r1) goto L1c
            java.util.ArrayList<androidx.transition.Transition> r1 = r2.mTransitions
            java.lang.Object r1 = r1.get(r0)
            androidx.transition.Transition r1 = (androidx.transition.Transition) r1
            r1.excludeTarget(r3, r4)
            int r0 = r0 + 1
            goto L6
        L1c:
            androidx.transition.Transition r3 = super.excludeTarget(r3, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.excludeTarget(java.lang.String, boolean):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public androidx.transition.Transition excludeTarget(int r3, boolean r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            java.util.ArrayList<androidx.transition.Transition> r1 = r2.mTransitions
            int r1 = r1.size()
            if (r0 >= r1) goto L1c
            java.util.ArrayList<androidx.transition.Transition> r1 = r2.mTransitions
            java.lang.Object r1 = r1.get(r0)
            androidx.transition.Transition r1 = (androidx.transition.Transition) r1
            r1.excludeTarget(r3, r4)
            int r0 = r0 + 1
            goto L6
        L1c:
            androidx.transition.Transition r3 = super.excludeTarget(r3, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.excludeTarget(int, boolean):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public androidx.transition.Transition excludeTarget(java.lang.Class<?> r3, boolean r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            java.util.ArrayList<androidx.transition.Transition> r1 = r2.mTransitions
            int r1 = r1.size()
            if (r0 >= r1) goto L1c
            java.util.ArrayList<androidx.transition.Transition> r1 = r2.mTransitions
            java.lang.Object r1 = r1.get(r0)
            androidx.transition.Transition r1 = (androidx.transition.Transition) r1
            r1.excludeTarget(r3, r4)
            int r0 = r0 + 1
            goto L6
        L1c:
            androidx.transition.Transition r3 = super.excludeTarget(r3, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.excludeTarget(java.lang.Class, boolean):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public androidx.transition.TransitionSet removeListener(androidx.transition.Transition.TransitionListener r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.transition.Transition r2 = super.removeListener(r2)
            androidx.transition.TransitionSet r2 = (androidx.transition.TransitionSet) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.removeListener(androidx.transition.Transition$TransitionListener):androidx.transition.TransitionSet");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public void setPathMotion(androidx.transition.PathMotion r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.setPathMotion(r3)
            int r0 = r2.mChangeFlags
            r0 = r0 | 4
            r2.mChangeFlags = r0
            java.util.ArrayList<androidx.transition.Transition> r0 = r2.mTransitions
            if (r0 == 0) goto L29
            r0 = 0
        L13:
            java.util.ArrayList<androidx.transition.Transition> r1 = r2.mTransitions
            int r1 = r1.size()
            if (r0 >= r1) goto L29
            java.util.ArrayList<androidx.transition.Transition> r1 = r2.mTransitions
            java.lang.Object r1 = r1.get(r0)
            androidx.transition.Transition r1 = (androidx.transition.Transition) r1
            r1.setPathMotion(r3)
            int r0 = r0 + 1
            goto L13
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.setPathMotion(androidx.transition.PathMotion):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.transition.TransitionSet removeTransition(androidx.transition.Transition r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.transition.Transition> r0 = r1.mTransitions
            r0.remove(r2)
            r0 = 0
            r2.mParent = r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.removeTransition(androidx.transition.Transition):androidx.transition.TransitionSet");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setupStartEndListeners() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.transition.TransitionSet$TransitionSetListener r0 = new androidx.transition.TransitionSet$TransitionSetListener
            r0.<init>(r3)
            java.util.ArrayList<androidx.transition.Transition> r1 = r3.mTransitions
            java.util.Iterator r1 = r1.iterator()
        L10:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L20
            java.lang.Object r2 = r1.next()
            androidx.transition.Transition r2 = (androidx.transition.Transition) r2
            r2.addListener(r0)
            goto L10
        L20:
            java.util.ArrayList<androidx.transition.Transition> r0 = r3.mTransitions
            int r0 = r0.size()
            r3.mCurrentListeners = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.setupStartEndListeners():void");
    }

    static class TransitionSetListener extends TransitionListenerAdapter {
        TransitionSet mTransitionSet;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        TransitionSetListener(androidx.transition.TransitionSet r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.mTransitionSet = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.TransitionSetListener.<init>(androidx.transition.TransitionSet):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        public void onTransitionStart(androidx.transition.Transition r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.transition.TransitionSet r2 = r1.mTransitionSet
                boolean r2 = r2.mStarted
                if (r2 != 0) goto L15
                androidx.transition.TransitionSet r2 = r1.mTransitionSet
                r2.start()
                androidx.transition.TransitionSet r2 = r1.mTransitionSet
                r0 = 1
                r2.mStarted = r0
            L15:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.TransitionSetListener.onTransitionStart(androidx.transition.Transition):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        public void onTransitionEnd(androidx.transition.Transition r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.transition.TransitionSet r0 = r2.mTransitionSet
                int r1 = r0.mCurrentListeners
                int r1 = r1 + (-1)
                r0.mCurrentListeners = r1
                androidx.transition.TransitionSet r0 = r2.mTransitionSet
                int r0 = r0.mCurrentListeners
                if (r0 != 0) goto L1d
                androidx.transition.TransitionSet r0 = r2.mTransitionSet
                r1 = 0
                r0.mStarted = r1
                androidx.transition.TransitionSet r0 = r2.mTransitionSet
                r0.end()
            L1d:
                r3.removeListener(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.TransitionSetListener.onTransitionEnd(androidx.transition.Transition):void");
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
    @Override // androidx.transition.Transition
    protected void createAnimators(android.view.ViewGroup r13, androidx.transition.TransitionValuesMaps r14, androidx.transition.TransitionValuesMaps r15, java.util.ArrayList<androidx.transition.TransitionValues> r16, java.util.ArrayList<androidx.transition.TransitionValues> r17) {
        /*
            r12 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r12
            long r1 = r12.getStartDelay()
            java.util.ArrayList<androidx.transition.Transition> r3 = r0.mTransitions
            int r3 = r3.size()
            r4 = 0
        L11:
            if (r4 >= r3) goto L45
            java.util.ArrayList<androidx.transition.Transition> r5 = r0.mTransitions
            java.lang.Object r5 = r5.get(r4)
            r6 = r5
            androidx.transition.Transition r6 = (androidx.transition.Transition) r6
            r7 = 0
            int r5 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r5 <= 0) goto L38
            boolean r5 = r0.mPlayTogether
            if (r5 != 0) goto L28
            if (r4 != 0) goto L38
        L28:
            long r9 = r6.getStartDelay()
            int r5 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r5 <= 0) goto L35
            long r9 = r9 + r1
            r6.setStartDelay(r9)
            goto L38
        L35:
            r6.setStartDelay(r1)
        L38:
            r7 = r13
            r8 = r14
            r9 = r15
            r10 = r16
            r11 = r17
            r6.createAnimators(r7, r8, r9, r10, r11)
            int r4 = r4 + 1
            goto L11
        L45:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.createAnimators(android.view.ViewGroup, androidx.transition.TransitionValuesMaps, androidx.transition.TransitionValuesMaps, java.util.ArrayList, java.util.ArrayList):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    protected void runAnimators() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.transition.Transition> r0 = r4.mTransitions
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L14
            r4.start()
            r4.end()
            return
        L14:
            r4.setupStartEndListeners()
            boolean r0 = r4.mPlayTogether
            if (r0 != 0) goto L50
            r0 = 1
        L1c:
            java.util.ArrayList<androidx.transition.Transition> r1 = r4.mTransitions
            int r1 = r1.size()
            if (r0 >= r1) goto L41
            java.util.ArrayList<androidx.transition.Transition> r1 = r4.mTransitions
            int r2 = r0 + (-1)
            java.lang.Object r1 = r1.get(r2)
            androidx.transition.Transition r1 = (androidx.transition.Transition) r1
            java.util.ArrayList<androidx.transition.Transition> r2 = r4.mTransitions
            java.lang.Object r2 = r2.get(r0)
            androidx.transition.Transition r2 = (androidx.transition.Transition) r2
            androidx.transition.TransitionSet$1 r3 = new androidx.transition.TransitionSet$1
            r3.<init>(r4, r2)
            r1.addListener(r3)
            int r0 = r0 + 1
            goto L1c
        L41:
            java.util.ArrayList<androidx.transition.Transition> r0 = r4.mTransitions
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            androidx.transition.Transition r0 = (androidx.transition.Transition) r0
            if (r0 == 0) goto L66
            r0.runAnimators()
            goto L66
        L50:
            java.util.ArrayList<androidx.transition.Transition> r0 = r4.mTransitions
            java.util.Iterator r0 = r0.iterator()
        L56:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L66
            java.lang.Object r1 = r0.next()
            androidx.transition.Transition r1 = (androidx.transition.Transition) r1
            r1.runAnimators()
            goto L56
        L66:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.runAnimators():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public void captureStartValues(androidx.transition.TransitionValues r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r4.view
            boolean r0 = r3.isValidTarget(r0)
            if (r0 == 0) goto L30
            java.util.ArrayList<androidx.transition.Transition> r0 = r3.mTransitions
            java.util.Iterator r0 = r0.iterator()
        L13:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L30
            java.lang.Object r1 = r0.next()
            androidx.transition.Transition r1 = (androidx.transition.Transition) r1
            android.view.View r2 = r4.view
            boolean r2 = r1.isValidTarget(r2)
            if (r2 == 0) goto L13
            r1.captureStartValues(r4)
            java.util.ArrayList<androidx.transition.Transition> r2 = r4.mTargetedTransitions
            r2.add(r1)
            goto L13
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.captureStartValues(androidx.transition.TransitionValues):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public void captureEndValues(androidx.transition.TransitionValues r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r4.view
            boolean r0 = r3.isValidTarget(r0)
            if (r0 == 0) goto L30
            java.util.ArrayList<androidx.transition.Transition> r0 = r3.mTransitions
            java.util.Iterator r0 = r0.iterator()
        L13:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L30
            java.lang.Object r1 = r0.next()
            androidx.transition.Transition r1 = (androidx.transition.Transition) r1
            android.view.View r2 = r4.view
            boolean r2 = r1.isValidTarget(r2)
            if (r2 == 0) goto L13
            r1.captureEndValues(r4)
            java.util.ArrayList<androidx.transition.Transition> r2 = r4.mTargetedTransitions
            r2.add(r1)
            goto L13
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.captureEndValues(androidx.transition.TransitionValues):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    void capturePropagationValues(androidx.transition.TransitionValues r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.capturePropagationValues(r4)
            java.util.ArrayList<androidx.transition.Transition> r0 = r3.mTransitions
            int r0 = r0.size()
            r1 = 0
        Lf:
            if (r1 >= r0) goto L1f
            java.util.ArrayList<androidx.transition.Transition> r2 = r3.mTransitions
            java.lang.Object r2 = r2.get(r1)
            androidx.transition.Transition r2 = (androidx.transition.Transition) r2
            r2.capturePropagationValues(r4)
            int r1 = r1 + 1
            goto Lf
        L1f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.capturePropagationValues(androidx.transition.TransitionValues):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public void pause(android.view.View r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.pause(r4)
            java.util.ArrayList<androidx.transition.Transition> r0 = r3.mTransitions
            int r0 = r0.size()
            r1 = 0
        Lf:
            if (r1 >= r0) goto L1f
            java.util.ArrayList<androidx.transition.Transition> r2 = r3.mTransitions
            java.lang.Object r2 = r2.get(r1)
            androidx.transition.Transition r2 = (androidx.transition.Transition) r2
            r2.pause(r4)
            int r1 = r1 + 1
            goto Lf
        L1f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.pause(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public void resume(android.view.View r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.resume(r4)
            java.util.ArrayList<androidx.transition.Transition> r0 = r3.mTransitions
            int r0 = r0.size()
            r1 = 0
        Lf:
            if (r1 >= r0) goto L1f
            java.util.ArrayList<androidx.transition.Transition> r2 = r3.mTransitions
            java.lang.Object r2 = r2.get(r1)
            androidx.transition.Transition r2 = (androidx.transition.Transition) r2
            r2.resume(r4)
            int r1 = r1 + 1
            goto Lf
        L1f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.resume(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    protected void cancel() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.cancel()
            java.util.ArrayList<androidx.transition.Transition> r0 = r3.mTransitions
            int r0 = r0.size()
            r1 = 0
        Lf:
            if (r1 >= r0) goto L1f
            java.util.ArrayList<androidx.transition.Transition> r2 = r3.mTransitions
            java.lang.Object r2 = r2.get(r1)
            androidx.transition.Transition r2 = (androidx.transition.Transition) r2
            r2.cancel()
            int r1 = r1 + 1
            goto Lf
        L1f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.cancel():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    void forceToEnd(android.view.ViewGroup r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.forceToEnd(r4)
            java.util.ArrayList<androidx.transition.Transition> r0 = r3.mTransitions
            int r0 = r0.size()
            r1 = 0
        Lf:
            if (r1 >= r0) goto L1f
            java.util.ArrayList<androidx.transition.Transition> r2 = r3.mTransitions
            java.lang.Object r2 = r2.get(r1)
            androidx.transition.Transition r2 = (androidx.transition.Transition) r2
            r2.forceToEnd(r4)
            int r1 = r1 + 1
            goto Lf
        L1f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.forceToEnd(android.view.ViewGroup):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    androidx.transition.TransitionSet setSceneRoot(android.view.ViewGroup r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.setSceneRoot(r4)
            java.util.ArrayList<androidx.transition.Transition> r0 = r3.mTransitions
            int r0 = r0.size()
            r1 = 0
        Lf:
            if (r1 >= r0) goto L1f
            java.util.ArrayList<androidx.transition.Transition> r2 = r3.mTransitions
            java.lang.Object r2 = r2.get(r1)
            androidx.transition.Transition r2 = (androidx.transition.Transition) r2
            r2.setSceneRoot(r4)
            int r1 = r1 + 1
            goto Lf
        L1f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.setSceneRoot(android.view.ViewGroup):androidx.transition.TransitionSet");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    void setCanRemoveViews(boolean r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.setCanRemoveViews(r4)
            java.util.ArrayList<androidx.transition.Transition> r0 = r3.mTransitions
            int r0 = r0.size()
            r1 = 0
        Lf:
            if (r1 >= r0) goto L1f
            java.util.ArrayList<androidx.transition.Transition> r2 = r3.mTransitions
            java.lang.Object r2 = r2.get(r1)
            androidx.transition.Transition r2 = (androidx.transition.Transition) r2
            r2.setCanRemoveViews(r4)
            int r1 = r1 + 1
            goto Lf
        L1f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.setCanRemoveViews(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public void setPropagation(androidx.transition.TransitionPropagation r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.setPropagation(r4)
            int r0 = r3.mChangeFlags
            r0 = r0 | 2
            r3.mChangeFlags = r0
            java.util.ArrayList<androidx.transition.Transition> r0 = r3.mTransitions
            int r0 = r0.size()
            r1 = 0
        L15:
            if (r1 >= r0) goto L25
            java.util.ArrayList<androidx.transition.Transition> r2 = r3.mTransitions
            java.lang.Object r2 = r2.get(r1)
            androidx.transition.Transition r2 = (androidx.transition.Transition) r2
            r2.setPropagation(r4)
            int r1 = r1 + 1
            goto L15
        L25:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.setPropagation(androidx.transition.TransitionPropagation):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public void setEpicenterCallback(androidx.transition.Transition.EpicenterCallback r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.setEpicenterCallback(r4)
            int r0 = r3.mChangeFlags
            r0 = r0 | 8
            r3.mChangeFlags = r0
            java.util.ArrayList<androidx.transition.Transition> r0 = r3.mTransitions
            int r0 = r0.size()
            r1 = 0
        L15:
            if (r1 >= r0) goto L25
            java.util.ArrayList<androidx.transition.Transition> r2 = r3.mTransitions
            java.lang.Object r2 = r2.get(r1)
            androidx.transition.Transition r2 = (androidx.transition.Transition) r2
            r2.setEpicenterCallback(r4)
            int r1 = r1 + 1
            goto L15
        L25:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.setEpicenterCallback(androidx.transition.Transition$EpicenterCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    java.lang.String toString(java.lang.String r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = super.toString(r6)
            r1 = 0
        La:
            java.util.ArrayList<androidx.transition.Transition> r2 = r5.mTransitions
            int r2 = r2.size()
            if (r1 >= r2) goto L4b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.String r2 = "\n"
            java.lang.StringBuilder r0 = r0.append(r2)
            java.util.ArrayList<androidx.transition.Transition> r2 = r5.mTransitions
            java.lang.Object r2 = r2.get(r1)
            androidx.transition.Transition r2 = (androidx.transition.Transition) r2
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.StringBuilder r3 = r3.append(r6)
            java.lang.String r4 = "  "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.String r2 = r2.toString(r3)
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r0 = r0.toString()
            int r1 = r1 + 1
            goto La
        L4b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.toString(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.Transition
    public androidx.transition.Transition clone() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.transition.Transition r0 = super.clone()
            androidx.transition.TransitionSet r0 = (androidx.transition.TransitionSet) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.mTransitions = r1
            java.util.ArrayList<androidx.transition.Transition> r1 = r4.mTransitions
            int r1 = r1.size()
            r2 = 0
        L19:
            if (r2 >= r1) goto L2d
            java.util.ArrayList<androidx.transition.Transition> r3 = r4.mTransitions
            java.lang.Object r3 = r3.get(r2)
            androidx.transition.Transition r3 = (androidx.transition.Transition) r3
            androidx.transition.Transition r3 = r3.clone()
            r0.addTransitionInternal(r3)
            int r2 = r2 + 1
            goto L19
        L2d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionSet.clone():androidx.transition.Transition");
    }
}
