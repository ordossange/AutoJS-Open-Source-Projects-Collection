package com.google.android.gms.common.internal;

import android.os.Handler;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzq implements Handler.Callback {
    final /* synthetic */ zzr zza;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* synthetic */ zzq(com.google.android.gms.common.internal.zzr r2, com.google.android.gms.common.internal.zzp r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zza = r2
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zzq.<init>(com.google.android.gms.common.internal.zzr, com.google.android.gms.common.internal.zzp):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(android.os.Message r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Timeout waiting for ServiceConnection callback "
            int r1 = r7.what
            r2 = 1
            if (r1 == 0) goto L6c
            if (r1 == r2) goto L10
            r7 = 0
            return r7
        L10:
            com.google.android.gms.common.internal.zzr r1 = r6.zza
            java.util.HashMap r1 = com.google.android.gms.common.internal.zzr.zzh(r1)
            monitor-enter(r1)
            java.lang.Object r7 = r7.obj     // Catch: java.lang.Throwable -> L69
            com.google.android.gms.common.internal.zzn r7 = (com.google.android.gms.common.internal.zzn) r7     // Catch: java.lang.Throwable -> L69
            com.google.android.gms.common.internal.zzr r3 = r6.zza     // Catch: java.lang.Throwable -> L69
            java.util.HashMap r3 = com.google.android.gms.common.internal.zzr.zzh(r3)     // Catch: java.lang.Throwable -> L69
            java.lang.Object r3 = r3.get(r7)     // Catch: java.lang.Throwable -> L69
            com.google.android.gms.common.internal.zzo r3 = (com.google.android.gms.common.internal.zzo) r3     // Catch: java.lang.Throwable -> L69
            if (r3 == 0) goto L67
            int r4 = r3.zza()     // Catch: java.lang.Throwable -> L69
            r5 = 3
            if (r4 != r5) goto L67
            java.lang.String r4 = java.lang.String.valueOf(r7)     // Catch: java.lang.Throwable -> L69
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L69
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L69
            r5.append(r4)     // Catch: java.lang.Throwable -> L69
            java.lang.Exception r0 = new java.lang.Exception     // Catch: java.lang.Throwable -> L69
            r0.<init>()     // Catch: java.lang.Throwable -> L69
            java.lang.String r4 = "GmsClientSupervisor"
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L69
            android.util.Log.e(r4, r5, r0)     // Catch: java.lang.Throwable -> L69
            android.content.ComponentName r0 = r3.zzb()     // Catch: java.lang.Throwable -> L69
            if (r0 != 0) goto L54
            android.content.ComponentName r0 = r7.zzb()     // Catch: java.lang.Throwable -> L69
        L54:
            if (r0 != 0) goto L64
            android.content.ComponentName r0 = new android.content.ComponentName     // Catch: java.lang.Throwable -> L69
            java.lang.String r7 = r7.zzd()     // Catch: java.lang.Throwable -> L69
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r7)     // Catch: java.lang.Throwable -> L69
            java.lang.String r4 = "unknown"
            r0.<init>(r7, r4)     // Catch: java.lang.Throwable -> L69
        L64:
            r3.onServiceDisconnected(r0)     // Catch: java.lang.Throwable -> L69
        L67:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L69
            return r2
        L69:
            r7 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L69
            throw r7
        L6c:
            com.google.android.gms.common.internal.zzr r0 = r6.zza
            java.util.HashMap r0 = com.google.android.gms.common.internal.zzr.zzh(r0)
            monitor-enter(r0)
            java.lang.Object r7 = r7.obj     // Catch: java.lang.Throwable -> La1
            com.google.android.gms.common.internal.zzn r7 = (com.google.android.gms.common.internal.zzn) r7     // Catch: java.lang.Throwable -> La1
            com.google.android.gms.common.internal.zzr r1 = r6.zza     // Catch: java.lang.Throwable -> La1
            java.util.HashMap r1 = com.google.android.gms.common.internal.zzr.zzh(r1)     // Catch: java.lang.Throwable -> La1
            java.lang.Object r1 = r1.get(r7)     // Catch: java.lang.Throwable -> La1
            com.google.android.gms.common.internal.zzo r1 = (com.google.android.gms.common.internal.zzo) r1     // Catch: java.lang.Throwable -> La1
            if (r1 == 0) goto L9f
            boolean r3 = r1.zzi()     // Catch: java.lang.Throwable -> La1
            if (r3 == 0) goto L9f
            boolean r3 = r1.zzj()     // Catch: java.lang.Throwable -> La1
            if (r3 == 0) goto L96
            java.lang.String r3 = "GmsClientSupervisor"
            r1.zzg(r3)     // Catch: java.lang.Throwable -> La1
        L96:
            com.google.android.gms.common.internal.zzr r1 = r6.zza     // Catch: java.lang.Throwable -> La1
            java.util.HashMap r1 = com.google.android.gms.common.internal.zzr.zzh(r1)     // Catch: java.lang.Throwable -> La1
            r1.remove(r7)     // Catch: java.lang.Throwable -> La1
        L9f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La1
            return r2
        La1:
            r7 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La1
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zzq.handleMessage(android.os.Message):boolean");
    }
}
