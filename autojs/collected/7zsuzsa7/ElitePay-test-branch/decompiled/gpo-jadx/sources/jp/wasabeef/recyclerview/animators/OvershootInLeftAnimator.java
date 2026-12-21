package jp.wasabeef.recyclerview.animators;

/* JADX INFO: loaded from: classes2.dex */
public class OvershootInLeftAnimator extends BaseItemAnimator {
    private final float mTension;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public OvershootInLeftAnimator() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = 1073741824(0x40000000, float:2.0)
            r1.mTension = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.OvershootInLeftAnimator.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public OvershootInLeftAnimator(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.mTension = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.OvershootInLeftAnimator.<init>(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // jp.wasabeef.recyclerview.animators.BaseItemAnimator
    protected void animateRemoveImpl(androidx.recyclerview.widget.RecyclerView.ViewHolder r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r4.itemView
            androidx.core.view.ViewPropertyAnimatorCompat r0 = androidx.core.view.ViewCompat.animate(r0)
            android.view.View r1 = r4.itemView
            android.view.View r1 = r1.getRootView()
            int r1 = r1.getWidth()
            int r1 = -r1
            float r1 = (float) r1
            androidx.core.view.ViewPropertyAnimatorCompat r0 = r0.translationX(r1)
            long r1 = r3.getRemoveDuration()
            androidx.core.view.ViewPropertyAnimatorCompat r0 = r0.setDuration(r1)
            jp.wasabeef.recyclerview.animators.BaseItemAnimator$DefaultRemoveVpaListener r1 = new jp.wasabeef.recyclerview.animators.BaseItemAnimator$DefaultRemoveVpaListener
            r1.<init>(r3, r4)
            androidx.core.view.ViewPropertyAnimatorCompat r0 = r0.setListener(r1)
            long r1 = r3.getRemoveDelay(r4)
            androidx.core.view.ViewPropertyAnimatorCompat r4 = r0.setStartDelay(r1)
            r4.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.OvershootInLeftAnimator.animateRemoveImpl(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // jp.wasabeef.recyclerview.animators.BaseItemAnimator
    protected void preAnimateAddImpl(androidx.recyclerview.widget.RecyclerView.ViewHolder r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r2.itemView
            android.view.View r2 = r2.itemView
            android.view.View r2 = r2.getRootView()
            int r2 = r2.getWidth()
            int r2 = -r2
            float r2 = (float) r2
            androidx.core.view.ViewCompat.setTranslationX(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.OvershootInLeftAnimator.preAnimateAddImpl(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // jp.wasabeef.recyclerview.animators.BaseItemAnimator
    protected void animateAddImpl(androidx.recyclerview.widget.RecyclerView.ViewHolder r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r4.itemView
            androidx.core.view.ViewPropertyAnimatorCompat r0 = androidx.core.view.ViewCompat.animate(r0)
            r1 = 0
            androidx.core.view.ViewPropertyAnimatorCompat r0 = r0.translationX(r1)
            long r1 = r3.getAddDuration()
            androidx.core.view.ViewPropertyAnimatorCompat r0 = r0.setDuration(r1)
            jp.wasabeef.recyclerview.animators.BaseItemAnimator$DefaultAddVpaListener r1 = new jp.wasabeef.recyclerview.animators.BaseItemAnimator$DefaultAddVpaListener
            r1.<init>(r3, r4)
            androidx.core.view.ViewPropertyAnimatorCompat r0 = r0.setListener(r1)
            android.view.animation.OvershootInterpolator r1 = new android.view.animation.OvershootInterpolator
            float r2 = r3.mTension
            r1.<init>(r2)
            androidx.core.view.ViewPropertyAnimatorCompat r0 = r0.setInterpolator(r1)
            long r1 = r3.getAddDelay(r4)
            androidx.core.view.ViewPropertyAnimatorCompat r4 = r0.setStartDelay(r1)
            r4.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.OvershootInLeftAnimator.animateAddImpl(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }
}
