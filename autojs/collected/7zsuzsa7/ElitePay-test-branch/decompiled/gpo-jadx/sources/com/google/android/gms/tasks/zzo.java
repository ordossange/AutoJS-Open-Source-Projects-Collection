package com.google.android.gms.tasks;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class zzo implements Runnable {
    final /* synthetic */ Task zza;
    final /* synthetic */ zzp zzb;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzo(com.google.android.gms.tasks.zzp r2, com.google.android.gms.tasks.Task r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tasks.zzo.<init>(com.google.android.gms.tasks.zzp, com.google.android.gms.tasks.Task):void");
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
            com.google.android.gms.tasks.zzp r0 = r3.zzb     // Catch: java.lang.Exception -> L3a java.util.concurrent.CancellationException -> L41 com.google.android.gms.tasks.RuntimeExecutionException -> L47
            com.google.android.gms.tasks.SuccessContinuation r0 = com.google.android.gms.tasks.zzp.zza(r0)     // Catch: java.lang.Exception -> L3a java.util.concurrent.CancellationException -> L41 com.google.android.gms.tasks.RuntimeExecutionException -> L47
            com.google.android.gms.tasks.Task r1 = r3.zza     // Catch: java.lang.Exception -> L3a java.util.concurrent.CancellationException -> L41 com.google.android.gms.tasks.RuntimeExecutionException -> L47
            java.lang.Object r1 = r1.getResult()     // Catch: java.lang.Exception -> L3a java.util.concurrent.CancellationException -> L41 com.google.android.gms.tasks.RuntimeExecutionException -> L47
            com.google.android.gms.tasks.Task r0 = r0.then(r1)     // Catch: java.lang.Exception -> L3a java.util.concurrent.CancellationException -> L41 com.google.android.gms.tasks.RuntimeExecutionException -> L47
            if (r0 != 0) goto L24
            com.google.android.gms.tasks.zzp r0 = r3.zzb
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Continuation returned null"
            r1.<init>(r2)
            r0.onFailure(r1)
            return
        L24:
            java.util.concurrent.Executor r1 = com.google.android.gms.tasks.TaskExecutors.zza
            com.google.android.gms.tasks.zzp r2 = r3.zzb
            r0.addOnSuccessListener(r1, r2)
            java.util.concurrent.Executor r1 = com.google.android.gms.tasks.TaskExecutors.zza
            com.google.android.gms.tasks.zzp r2 = r3.zzb
            r0.addOnFailureListener(r1, r2)
            java.util.concurrent.Executor r1 = com.google.android.gms.tasks.TaskExecutors.zza
            com.google.android.gms.tasks.zzp r2 = r3.zzb
            r0.addOnCanceledListener(r1, r2)
            return
        L3a:
            r0 = move-exception
            com.google.android.gms.tasks.zzp r1 = r3.zzb
            r1.onFailure(r0)
            return
        L41:
            com.google.android.gms.tasks.zzp r0 = r3.zzb
            r0.onCanceled()
            return
        L47:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            boolean r1 = r1 instanceof java.lang.Exception
            if (r1 == 0) goto L5c
            com.google.android.gms.tasks.zzp r1 = r3.zzb
            java.lang.Throwable r0 = r0.getCause()
            java.lang.Exception r0 = (java.lang.Exception) r0
            r1.onFailure(r0)
            return
        L5c:
            com.google.android.gms.tasks.zzp r1 = r3.zzb
            r1.onFailure(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tasks.zzo.run():void");
    }
}
