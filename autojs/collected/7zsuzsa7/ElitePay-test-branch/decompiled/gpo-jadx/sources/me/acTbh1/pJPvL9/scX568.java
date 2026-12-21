package me.acTbh1.pJPvL9;

/* JADX INFO: loaded from: classes2.dex */
public class scX568 implements p4I1X0 {
    private final p4I1X0 mAutoAdaptStrategy;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public scX568(me.acTbh1.pJPvL9.p4I1X0 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.mAutoAdaptStrategy = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: me.acTbh1.pJPvL9.scX568.<init>(me.acTbh1.pJPvL9.p4I1X0):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // me.acTbh1.pJPvL9.p4I1X0
    public void applyAdapt(java.lang.Object r3, android.app.Activity r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            me.acTbh1.pJPvL9.yGavH8 r0 = me.acTbh1.pJPvL9.yGavH8.getInstance()
            me.acTbh1.pJPvL9.ehxvL8 r0 = r0.getOnAdaptListener()
            if (r0 == 0) goto L12
            r0.onAdaptBefore(r3, r4)
        L12:
            me.acTbh1.pJPvL9.p4I1X0 r1 = r2.mAutoAdaptStrategy
            if (r1 == 0) goto L19
            r1.applyAdapt(r3, r4)
        L19:
            if (r0 == 0) goto L1e
            r0.onAdaptAfter(r3, r4)
        L1e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: me.acTbh1.pJPvL9.scX568.applyAdapt(java.lang.Object, android.app.Activity):void");
    }
}
