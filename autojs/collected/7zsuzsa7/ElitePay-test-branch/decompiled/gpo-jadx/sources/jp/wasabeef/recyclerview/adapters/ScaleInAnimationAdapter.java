package jp.wasabeef.recyclerview.adapters;

/* JADX INFO: loaded from: classes2.dex */
public class ScaleInAnimationAdapter extends AnimationAdapter {
    private static final float DEFAULT_SCALE_FROM = 0.5f;
    private final float mFrom;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ScaleInAnimationAdapter(androidx.recyclerview.widget.RecyclerView.Adapter r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1056964608(0x3f000000, float:0.5)
            r1.<init>(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.adapters.ScaleInAnimationAdapter.<init>(androidx.recyclerview.widget.RecyclerView$Adapter):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ScaleInAnimationAdapter(androidx.recyclerview.widget.RecyclerView.Adapter r2, float r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            r1.mFrom = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.adapters.ScaleInAnimationAdapter.<init>(androidx.recyclerview.widget.RecyclerView$Adapter, float):void");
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
    protected android.animation.Animator[] getAnimators(android.view.View r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r7.mFrom
            r1 = 2
            float[] r2 = new float[r1]
            r3 = 0
            r2[r3] = r0
            r0 = 1
            r4 = 1065353216(0x3f800000, float:1.0)
            r2[r0] = r4
            java.lang.String r5 = "scaleX"
            android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofFloat(r8, r5, r2)
            float r5 = r7.mFrom
            float[] r6 = new float[r1]
            r6[r3] = r5
            r6[r0] = r4
            java.lang.String r4 = "scaleY"
            android.animation.ObjectAnimator r8 = android.animation.ObjectAnimator.ofFloat(r8, r4, r6)
            android.animation.ObjectAnimator[] r1 = new android.animation.ObjectAnimator[r1]
            r1[r3] = r2
            r1[r0] = r8
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.adapters.ScaleInAnimationAdapter.getAnimators(android.view.View):android.animation.Animator[]");
    }
}
