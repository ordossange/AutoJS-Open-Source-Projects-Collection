package com.bumptech.glide.request.transition;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public abstract class BitmapContainerTransitionFactory<R> implements TransitionFactory<R> {
    private final TransitionFactory<Drawable> realFactory;

    protected abstract Bitmap getBitmap(R r);

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public BitmapContainerTransitionFactory(com.bumptech.glide.request.transition.TransitionFactory<android.graphics.drawable.Drawable> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.realFactory = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.transition.BitmapContainerTransitionFactory.<init>(com.bumptech.glide.request.transition.TransitionFactory):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.request.transition.TransitionFactory
    public com.bumptech.glide.request.transition.Transition<R> build(com.bumptech.glide.load.DataSource r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.request.transition.TransitionFactory<android.graphics.drawable.Drawable> r0 = r1.realFactory
            com.bumptech.glide.request.transition.Transition r2 = r0.build(r2, r3)
            com.bumptech.glide.request.transition.BitmapContainerTransitionFactory$BitmapGlideAnimation r3 = new com.bumptech.glide.request.transition.BitmapContainerTransitionFactory$BitmapGlideAnimation
            r3.<init>(r1, r2)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.transition.BitmapContainerTransitionFactory.build(com.bumptech.glide.load.DataSource, boolean):com.bumptech.glide.request.transition.Transition");
    }

    private final class BitmapGlideAnimation implements Transition<R> {
        final /* synthetic */ BitmapContainerTransitionFactory this$0;
        private final Transition<Drawable> transition;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        BitmapGlideAnimation(com.bumptech.glide.request.transition.BitmapContainerTransitionFactory r2, com.bumptech.glide.request.transition.Transition<android.graphics.drawable.Drawable> r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.this$0 = r2
                r1.<init>()
                r1.transition = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.transition.BitmapContainerTransitionFactory.BitmapGlideAnimation.<init>(com.bumptech.glide.request.transition.BitmapContainerTransitionFactory, com.bumptech.glide.request.transition.Transition):void");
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
        public boolean transition(R r4, com.bumptech.glide.request.transition.Transition.ViewAdapter r5) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.view.View r0 = r5.getView()
                android.content.res.Resources r0 = r0.getResources()
                android.graphics.drawable.BitmapDrawable r1 = new android.graphics.drawable.BitmapDrawable
                com.bumptech.glide.request.transition.BitmapContainerTransitionFactory r2 = r3.this$0
                android.graphics.Bitmap r4 = r2.getBitmap(r4)
                r1.<init>(r0, r4)
                com.bumptech.glide.request.transition.Transition<android.graphics.drawable.Drawable> r4 = r3.transition
                boolean r4 = r4.transition(r1, r5)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.transition.BitmapContainerTransitionFactory.BitmapGlideAnimation.transition(java.lang.Object, com.bumptech.glide.request.transition.Transition$ViewAdapter):boolean");
        }
    }
}
