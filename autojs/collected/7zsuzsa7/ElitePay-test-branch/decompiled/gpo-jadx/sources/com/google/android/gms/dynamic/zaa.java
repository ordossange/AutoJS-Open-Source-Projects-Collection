package com.google.android.gms.dynamic;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class zaa implements OnDelegateCreatedListener {
    final /* synthetic */ DeferredLifecycleHelper zaa;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zaa(com.google.android.gms.dynamic.DeferredLifecycleHelper r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zaa = r2
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamic.zaa.<init>(com.google.android.gms.dynamic.DeferredLifecycleHelper):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.dynamic.OnDelegateCreatedListener
    public final void onDelegateCreated(com.google.android.gms.dynamic.LifecycleDelegate r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.dynamic.DeferredLifecycleHelper r0 = r2.zaa
            com.google.android.gms.dynamic.DeferredLifecycleHelper.zac(r0, r3)
            com.google.android.gms.dynamic.DeferredLifecycleHelper r3 = r2.zaa
            java.util.LinkedList r3 = com.google.android.gms.dynamic.DeferredLifecycleHelper.zab(r3)
            java.util.Iterator r3 = r3.iterator()
        L14:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r3.next()
            com.google.android.gms.dynamic.zah r0 = (com.google.android.gms.dynamic.zah) r0
            com.google.android.gms.dynamic.DeferredLifecycleHelper r1 = r2.zaa
            com.google.android.gms.dynamic.LifecycleDelegate r1 = com.google.android.gms.dynamic.DeferredLifecycleHelper.zaa(r1)
            r0.zab(r1)
            goto L14
        L2a:
            com.google.android.gms.dynamic.DeferredLifecycleHelper r3 = r2.zaa
            java.util.LinkedList r3 = com.google.android.gms.dynamic.DeferredLifecycleHelper.zab(r3)
            r3.clear()
            com.google.android.gms.dynamic.DeferredLifecycleHelper r3 = r2.zaa
            r0 = 0
            com.google.android.gms.dynamic.DeferredLifecycleHelper.zad(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamic.zaa.onDelegateCreated(com.google.android.gms.dynamic.LifecycleDelegate):void");
    }
}
