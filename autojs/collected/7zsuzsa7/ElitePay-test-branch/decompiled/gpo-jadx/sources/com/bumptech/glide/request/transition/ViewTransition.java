package com.bumptech.glide.request.transition;

import android.content.Context;
import android.view.animation.Animation;

/* JADX INFO: loaded from: classes.dex */
public class ViewTransition<R> implements Transition<R> {
    private final ViewTransitionAnimationFactory viewTransitionAnimationFactory;

    interface ViewTransitionAnimationFactory {
        Animation build(Context context);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    ViewTransition(com.bumptech.glide.request.transition.ViewTransition.ViewTransitionAnimationFactory r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.viewTransitionAnimationFactory = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.transition.ViewTransition.<init>(com.bumptech.glide.request.transition.ViewTransition$ViewTransitionAnimationFactory):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.request.transition.Transition
    public boolean transition(R r2, com.bumptech.glide.request.transition.Transition.ViewAdapter r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r2 = r3.getView()
            if (r2 == 0) goto L1b
            r2.clearAnimation()
            com.bumptech.glide.request.transition.ViewTransition$ViewTransitionAnimationFactory r3 = r1.viewTransitionAnimationFactory
            android.content.Context r0 = r2.getContext()
            android.view.animation.Animation r3 = r3.build(r0)
            r2.startAnimation(r3)
        L1b:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.transition.ViewTransition.transition(java.lang.Object, com.bumptech.glide.request.transition.Transition$ViewAdapter):boolean");
    }
}
