package jp.wasabeef.recyclerview.adapters;

/* JADX INFO: loaded from: classes2.dex */
public class SlideInLeftAnimationAdapter extends AnimationAdapter {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public SlideInLeftAnimationAdapter(androidx.recyclerview.widget.RecyclerView.Adapter r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.adapters.SlideInLeftAnimationAdapter.<init>(androidx.recyclerview.widget.RecyclerView$Adapter):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // jp.wasabeef.recyclerview.adapters.AnimationAdapter
    protected android.animation.Animator[] getAnimators(android.view.View r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            android.animation.Animator[] r1 = new android.animation.Animator[r0]
            android.view.View r2 = r6.getRootView()
            int r2 = r2.getWidth()
            int r2 = -r2
            float r2 = (float) r2
            r3 = 2
            float[] r3 = new float[r3]
            r4 = 0
            r3[r4] = r2
            r2 = 0
            r3[r0] = r2
            java.lang.String r0 = "translationX"
            android.animation.ObjectAnimator r6 = android.animation.ObjectAnimator.ofFloat(r6, r0, r3)
            r1[r4] = r6
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.adapters.SlideInLeftAnimationAdapter.getAnimators(android.view.View):android.animation.Animator[]");
    }
}
