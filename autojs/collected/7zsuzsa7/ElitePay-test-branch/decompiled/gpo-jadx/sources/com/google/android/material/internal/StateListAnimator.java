package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.ValueAnimator;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class StateListAnimator {
    private final Animator.AnimatorListener animationListener;
    private Tuple lastMatch;
    ValueAnimator runningAnimator;
    private final ArrayList<Tuple> tuples;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public StateListAnimator() {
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
            r1.tuples = r0
            r0 = 0
            r1.lastMatch = r0
            r1.runningAnimator = r0
            com.google.android.material.internal.StateListAnimator$1 r0 = new com.google.android.material.internal.StateListAnimator$1
            r0.<init>(r1)
            r1.animationListener = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.StateListAnimator.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addState(int[] r2, android.animation.ValueAnimator r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.internal.StateListAnimator$Tuple r0 = new com.google.android.material.internal.StateListAnimator$Tuple
            r0.<init>(r2, r3)
            android.animation.Animator$AnimatorListener r2 = r1.animationListener
            r3.addListener(r2)
            java.util.ArrayList<com.google.android.material.internal.StateListAnimator$Tuple> r2 = r1.tuples
            r2.add(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.StateListAnimator.addState(int[], android.animation.ValueAnimator):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setState(int[] r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<com.google.android.material.internal.StateListAnimator$Tuple> r0 = r4.tuples
            int r0 = r0.size()
            r1 = 0
        Lc:
            if (r1 >= r0) goto L22
            java.util.ArrayList<com.google.android.material.internal.StateListAnimator$Tuple> r2 = r4.tuples
            java.lang.Object r2 = r2.get(r1)
            com.google.android.material.internal.StateListAnimator$Tuple r2 = (com.google.android.material.internal.StateListAnimator.Tuple) r2
            int[] r3 = r2.specs
            boolean r3 = android.util.StateSet.stateSetMatches(r3, r5)
            if (r3 == 0) goto L1f
            goto L23
        L1f:
            int r1 = r1 + 1
            goto Lc
        L22:
            r2 = 0
        L23:
            com.google.android.material.internal.StateListAnimator$Tuple r5 = r4.lastMatch
            if (r2 != r5) goto L28
            return
        L28:
            if (r5 == 0) goto L2d
            r4.cancel()
        L2d:
            r4.lastMatch = r2
            if (r2 == 0) goto L34
            r4.start(r2)
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.StateListAnimator.setState(int[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void start(com.google.android.material.internal.StateListAnimator.Tuple r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.animation.ValueAnimator r2 = r2.animator
            r1.runningAnimator = r2
            r2.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.StateListAnimator.start(com.google.android.material.internal.StateListAnimator$Tuple):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void cancel() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.animation.ValueAnimator r0 = r1.runningAnimator
            if (r0 == 0) goto Lf
            r0.cancel()
            r0 = 0
            r1.runningAnimator = r0
        Lf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.StateListAnimator.cancel():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void jumpToCurrentState() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.animation.ValueAnimator r0 = r1.runningAnimator
            if (r0 == 0) goto Lf
            r0.end()
            r0 = 0
            r1.runningAnimator = r0
        Lf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.StateListAnimator.jumpToCurrentState():void");
    }

    static class Tuple {
        final ValueAnimator animator;
        final int[] specs;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Tuple(int[] r2, android.animation.ValueAnimator r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.specs = r2
                r1.animator = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.StateListAnimator.Tuple.<init>(int[], android.animation.ValueAnimator):void");
        }
    }
}
