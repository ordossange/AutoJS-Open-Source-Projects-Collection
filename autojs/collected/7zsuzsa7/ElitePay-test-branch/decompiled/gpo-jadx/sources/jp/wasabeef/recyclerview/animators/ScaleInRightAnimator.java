package jp.wasabeef.recyclerview.animators;

/* JADX INFO: loaded from: classes2.dex */
public class ScaleInRightAnimator extends BaseItemAnimator {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ScaleInRightAnimator() {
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
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.ScaleInRightAnimator.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ScaleInRightAnimator(android.view.animation.Interpolator r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.mInterpolator = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.ScaleInRightAnimator.<init>(android.view.animation.Interpolator):void");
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
    protected void preAnimateRemoveImpl(androidx.recyclerview.widget.RecyclerView.ViewHolder r2) {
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
            int r2 = r2.getWidth()
            float r2 = (float) r2
            androidx.core.view.ViewCompat.setPivotX(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.ScaleInRightAnimator.preAnimateRemoveImpl(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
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
            r1 = 0
            androidx.core.view.ViewPropertyAnimatorCompat r0 = r0.scaleX(r1)
            androidx.core.view.ViewPropertyAnimatorCompat r0 = r0.scaleY(r1)
            long r1 = r3.getRemoveDuration()
            androidx.core.view.ViewPropertyAnimatorCompat r0 = r0.setDuration(r1)
            android.view.animation.Interpolator r1 = r3.mInterpolator
            androidx.core.view.ViewPropertyAnimatorCompat r0 = r0.setInterpolator(r1)
            jp.wasabeef.recyclerview.animators.BaseItemAnimator$DefaultRemoveVpaListener r1 = new jp.wasabeef.recyclerview.animators.BaseItemAnimator$DefaultRemoveVpaListener
            r1.<init>(r3, r4)
            androidx.core.view.ViewPropertyAnimatorCompat r0 = r0.setListener(r1)
            long r1 = r3.getRemoveDelay(r4)
            androidx.core.view.ViewPropertyAnimatorCompat r4 = r0.setStartDelay(r1)
            r4.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.ScaleInRightAnimator.animateRemoveImpl(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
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
    protected void preAnimateAddImpl(androidx.recyclerview.widget.RecyclerView.ViewHolder r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r3.itemView
            android.view.View r1 = r3.itemView
            int r1 = r1.getWidth()
            float r1 = (float) r1
            androidx.core.view.ViewCompat.setPivotX(r0, r1)
            android.view.View r0 = r3.itemView
            r1 = 0
            androidx.core.view.ViewCompat.setScaleX(r0, r1)
            android.view.View r3 = r3.itemView
            androidx.core.view.ViewCompat.setScaleY(r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.ScaleInRightAnimator.preAnimateAddImpl(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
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
            r1 = 1065353216(0x3f800000, float:1.0)
            androidx.core.view.ViewPropertyAnimatorCompat r0 = r0.scaleX(r1)
            androidx.core.view.ViewPropertyAnimatorCompat r0 = r0.scaleY(r1)
            long r1 = r3.getAddDuration()
            androidx.core.view.ViewPropertyAnimatorCompat r0 = r0.setDuration(r1)
            android.view.animation.Interpolator r1 = r3.mInterpolator
            androidx.core.view.ViewPropertyAnimatorCompat r0 = r0.setInterpolator(r1)
            jp.wasabeef.recyclerview.animators.BaseItemAnimator$DefaultAddVpaListener r1 = new jp.wasabeef.recyclerview.animators.BaseItemAnimator$DefaultAddVpaListener
            r1.<init>(r3, r4)
            androidx.core.view.ViewPropertyAnimatorCompat r0 = r0.setListener(r1)
            long r1 = r3.getAddDelay(r4)
            androidx.core.view.ViewPropertyAnimatorCompat r4 = r0.setStartDelay(r1)
            r4.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.ScaleInRightAnimator.animateAddImpl(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }
}
