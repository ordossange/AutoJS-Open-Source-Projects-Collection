package com.google.android.gms.tasks;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class zzk implements Runnable {
    final /* synthetic */ Task zza;
    final /* synthetic */ zzl zzb;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzk(com.google.android.gms.tasks.zzl r2, com.google.android.gms.tasks.Task r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zzb = r2
            r1.zza = r3
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tasks.zzk.<init>(com.google.android.gms.tasks.zzl, com.google.android.gms.tasks.Task):void");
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
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.tasks.zzl r0 = r3.zzb
            java.lang.Object r0 = com.google.android.gms.tasks.zzl.zzb(r0)
            monitor-enter(r0)
            com.google.android.gms.tasks.zzl r1 = r3.zzb     // Catch: java.lang.Throwable -> L29
            com.google.android.gms.tasks.OnFailureListener r2 = com.google.android.gms.tasks.zzl.zza(r1)     // Catch: java.lang.Throwable -> L29
            if (r2 == 0) goto L27
            com.google.android.gms.tasks.OnFailureListener r1 = com.google.android.gms.tasks.zzl.zza(r1)     // Catch: java.lang.Throwable -> L29
            com.google.android.gms.tasks.Task r2 = r3.zza     // Catch: java.lang.Throwable -> L29
            java.lang.Exception r2 = r2.getException()     // Catch: java.lang.Throwable -> L29
            java.lang.Object r2 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r2)     // Catch: java.lang.Throwable -> L29
            java.lang.Exception r2 = (java.lang.Exception) r2     // Catch: java.lang.Throwable -> L29
            r1.onFailure(r2)     // Catch: java.lang.Throwable -> L29
        L27:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L29
            return
        L29:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L29
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tasks.zzk.run():void");
    }
}
