package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class zabt implements Runnable {
    final /* synthetic */ ConnectionResult zaa;
    final /* synthetic */ zabu zab;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zabt(com.google.android.gms.common.api.internal.zabu r2, com.google.android.gms.common.ConnectionResult r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zab = r2
            r1.zaa = r3
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabt.<init>(com.google.android.gms.common.api.internal.zabu, com.google.android.gms.common.ConnectionResult):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.lang.Runnable
    public final void run() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.api.internal.zabu r0 = r5.zab
            com.google.android.gms.common.api.internal.GoogleApiManager r1 = r0.zaa
            java.util.Map r1 = com.google.android.gms.common.api.internal.GoogleApiManager.zat(r1)
            com.google.android.gms.common.api.internal.ApiKey r0 = com.google.android.gms.common.api.internal.zabu.zab(r0)
            java.lang.Object r0 = r1.get(r0)
            com.google.android.gms.common.api.internal.zabq r0 = (com.google.android.gms.common.api.internal.zabq) r0
            if (r0 != 0) goto L1a
            return
        L1a:
            com.google.android.gms.common.ConnectionResult r1 = r5.zaa
            boolean r1 = r1.isSuccess()
            r2 = 0
            if (r1 == 0) goto L6b
            com.google.android.gms.common.api.internal.zabu r1 = r5.zab
            r3 = 1
            com.google.android.gms.common.api.internal.zabu.zac(r1, r3)
            com.google.android.gms.common.api.internal.zabu r1 = r5.zab
            com.google.android.gms.common.api.Api$Client r1 = com.google.android.gms.common.api.internal.zabu.zaa(r1)
            boolean r1 = r1.requiresSignIn()
            if (r1 == 0) goto L3b
            com.google.android.gms.common.api.internal.zabu r0 = r5.zab
            com.google.android.gms.common.api.internal.zabu.zad(r0)
            return
        L3b:
            com.google.android.gms.common.api.internal.zabu r1 = r5.zab     // Catch: java.lang.SecurityException -> L4d
            com.google.android.gms.common.api.Api$Client r3 = com.google.android.gms.common.api.internal.zabu.zaa(r1)     // Catch: java.lang.SecurityException -> L4d
            com.google.android.gms.common.api.Api$Client r1 = com.google.android.gms.common.api.internal.zabu.zaa(r1)     // Catch: java.lang.SecurityException -> L4d
            java.util.Set r1 = r1.getScopesForConnectionlessNonSignIn()     // Catch: java.lang.SecurityException -> L4d
            r3.getRemoteService(r2, r1)     // Catch: java.lang.SecurityException -> L4d
            return
        L4d:
            r1 = move-exception
            java.lang.String r3 = "GoogleApiManager"
            java.lang.String r4 = "Failed to get service from broker. "
            android.util.Log.e(r3, r4, r1)
            com.google.android.gms.common.api.internal.zabu r1 = r5.zab
            com.google.android.gms.common.api.Api$Client r1 = com.google.android.gms.common.api.internal.zabu.zaa(r1)
            java.lang.String r3 = "Failed to get service from broker."
            r1.disconnect(r3)
            com.google.android.gms.common.ConnectionResult r1 = new com.google.android.gms.common.ConnectionResult
            r3 = 10
            r1.<init>(r3)
            r0.zar(r1, r2)
            return
        L6b:
            com.google.android.gms.common.ConnectionResult r1 = r5.zaa
            r0.zar(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabt.run():void");
    }
}
