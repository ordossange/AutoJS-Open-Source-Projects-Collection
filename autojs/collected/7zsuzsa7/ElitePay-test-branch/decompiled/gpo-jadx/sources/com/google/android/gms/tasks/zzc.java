package com.google.android.gms.tasks;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class zzc implements Runnable {
    final /* synthetic */ Task zza;
    final /* synthetic */ zzd zzb;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzc(com.google.android.gms.tasks.zzd r2, com.google.android.gms.tasks.Task r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tasks.zzc.<init>(com.google.android.gms.tasks.zzd, com.google.android.gms.tasks.Task):void");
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
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.tasks.Task r0 = r2.zza
            boolean r0 = r0.isCanceled()
            if (r0 == 0) goto L17
            com.google.android.gms.tasks.zzd r0 = r2.zzb
            com.google.android.gms.tasks.zzw r0 = com.google.android.gms.tasks.zzd.zzb(r0)
            r0.zzc()
            return
        L17:
            com.google.android.gms.tasks.zzd r0 = r2.zzb     // Catch: java.lang.Exception -> L2d com.google.android.gms.tasks.RuntimeExecutionException -> L38
            com.google.android.gms.tasks.Continuation r0 = com.google.android.gms.tasks.zzd.zza(r0)     // Catch: java.lang.Exception -> L2d com.google.android.gms.tasks.RuntimeExecutionException -> L38
            com.google.android.gms.tasks.Task r1 = r2.zza     // Catch: java.lang.Exception -> L2d com.google.android.gms.tasks.RuntimeExecutionException -> L38
            java.lang.Object r0 = r0.then(r1)     // Catch: java.lang.Exception -> L2d com.google.android.gms.tasks.RuntimeExecutionException -> L38
            com.google.android.gms.tasks.zzd r1 = r2.zzb
            com.google.android.gms.tasks.zzw r1 = com.google.android.gms.tasks.zzd.zzb(r1)
            r1.zzb(r0)
            return
        L2d:
            r0 = move-exception
            com.google.android.gms.tasks.zzd r1 = r2.zzb
            com.google.android.gms.tasks.zzw r1 = com.google.android.gms.tasks.zzd.zzb(r1)
            r1.zza(r0)
            return
        L38:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            boolean r1 = r1 instanceof java.lang.Exception
            if (r1 == 0) goto L51
            com.google.android.gms.tasks.zzd r1 = r2.zzb
            com.google.android.gms.tasks.zzw r1 = com.google.android.gms.tasks.zzd.zzb(r1)
            java.lang.Throwable r0 = r0.getCause()
            java.lang.Exception r0 = (java.lang.Exception) r0
            r1.zza(r0)
            return
        L51:
            com.google.android.gms.tasks.zzd r1 = r2.zzb
            com.google.android.gms.tasks.zzw r1 = com.google.android.gms.tasks.zzd.zzb(r1)
            r1.zza(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tasks.zzc.run():void");
    }
}
