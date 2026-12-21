package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Api;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class zaap extends zaav {
    final /* synthetic */ zaaw zaa;
    private final ArrayList<Api.Client> zac;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zaap(com.google.android.gms.common.api.internal.zaaw r2, java.util.ArrayList<com.google.android.gms.common.api.Api.Client> r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zaa = r2
            r0 = 0
            r1.<init>(r2, r0)
            r1.zac = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zaap.<init>(com.google.android.gms.common.api.internal.zaaw, java.util.ArrayList):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.internal.zaav
    public final void zaa() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.api.internal.zaaw r0 = r6.zaa
            com.google.android.gms.common.api.internal.zabi r1 = com.google.android.gms.common.api.internal.zaaw.zak(r0)
            com.google.android.gms.common.api.internal.zabe r1 = r1.zag
            java.util.Set r0 = com.google.android.gms.common.api.internal.zaaw.zao(r0)
            r1.zad = r0
            java.util.ArrayList<com.google.android.gms.common.api.Api$Client> r0 = r6.zac
            int r1 = r0.size()
            r2 = 0
        L1a:
            if (r2 >= r1) goto L36
            java.lang.Object r3 = r0.get(r2)
            com.google.android.gms.common.api.Api$Client r3 = (com.google.android.gms.common.api.Api.Client) r3
            com.google.android.gms.common.api.internal.zaaw r4 = r6.zaa
            com.google.android.gms.common.internal.IAccountAccessor r5 = com.google.android.gms.common.api.internal.zaaw.zam(r4)
            com.google.android.gms.common.api.internal.zabi r4 = com.google.android.gms.common.api.internal.zaaw.zak(r4)
            com.google.android.gms.common.api.internal.zabe r4 = r4.zag
            java.util.Set<com.google.android.gms.common.api.Scope> r4 = r4.zad
            r3.getRemoteService(r5, r4)
            int r2 = r2 + 1
            goto L1a
        L36:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zaap.zaa():void");
    }
}
