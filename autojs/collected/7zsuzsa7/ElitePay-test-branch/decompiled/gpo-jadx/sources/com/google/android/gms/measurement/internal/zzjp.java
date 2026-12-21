package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzjp implements Runnable {
    final /* synthetic */ zzaw zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ com.google.android.gms.internal.measurement.zzcf zzc;
    final /* synthetic */ zzke zzd;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzjp(com.google.android.gms.measurement.internal.zzke r2, com.google.android.gms.measurement.internal.zzaw r3, java.lang.String r4, com.google.android.gms.internal.measurement.zzcf r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zzd = r2
            r1.zza = r3
            r1.zzb = r4
            r1.zzc = r5
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzjp.<init>(com.google.android.gms.measurement.internal.zzke, com.google.android.gms.measurement.internal.zzaw, java.lang.String, com.google.android.gms.internal.measurement.zzcf):void");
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
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            com.google.android.gms.measurement.internal.zzke r1 = r4.zzd     // Catch: java.lang.Throwable -> L3d android.os.RemoteException -> L3f
            com.google.android.gms.measurement.internal.zzeq r2 = com.google.android.gms.measurement.internal.zzke.zzh(r1)     // Catch: java.lang.Throwable -> L3d android.os.RemoteException -> L3f
            if (r2 != 0) goto L2b
            com.google.android.gms.measurement.internal.zzgk r1 = r1.zzs     // Catch: java.lang.Throwable -> L3d android.os.RemoteException -> L3f
            com.google.android.gms.measurement.internal.zzfa r1 = r1.zzay()     // Catch: java.lang.Throwable -> L3d android.os.RemoteException -> L3f
            com.google.android.gms.measurement.internal.zzey r1 = r1.zzd()     // Catch: java.lang.Throwable -> L3d android.os.RemoteException -> L3f
            java.lang.String r2 = "Discarding data. Failed to send event to service to bundle"
            r1.zza(r2)     // Catch: java.lang.Throwable -> L3d android.os.RemoteException -> L3f
            com.google.android.gms.measurement.internal.zzke r1 = r4.zzd
            com.google.android.gms.measurement.internal.zzgk r1 = r1.zzs
        L21:
            com.google.android.gms.measurement.internal.zzlt r1 = r1.zzv()
            com.google.android.gms.internal.measurement.zzcf r2 = r4.zzc
            r1.zzS(r2, r0)
            return
        L2b:
            com.google.android.gms.measurement.internal.zzaw r1 = r4.zza     // Catch: java.lang.Throwable -> L3d android.os.RemoteException -> L3f
            java.lang.String r3 = r4.zzb     // Catch: java.lang.Throwable -> L3d android.os.RemoteException -> L3f
            byte[] r0 = r2.zzu(r1, r3)     // Catch: java.lang.Throwable -> L3d android.os.RemoteException -> L3f
            com.google.android.gms.measurement.internal.zzke r1 = r4.zzd     // Catch: java.lang.Throwable -> L3d android.os.RemoteException -> L3f
            com.google.android.gms.measurement.internal.zzke.zzp(r1)     // Catch: java.lang.Throwable -> L3d android.os.RemoteException -> L3f
            com.google.android.gms.measurement.internal.zzke r1 = r4.zzd
            com.google.android.gms.measurement.internal.zzgk r1 = r1.zzs
            goto L21
        L3d:
            r1 = move-exception
            goto L56
        L3f:
            r1 = move-exception
            com.google.android.gms.measurement.internal.zzke r2 = r4.zzd     // Catch: java.lang.Throwable -> L3d
            com.google.android.gms.measurement.internal.zzgk r2 = r2.zzs     // Catch: java.lang.Throwable -> L3d
            com.google.android.gms.measurement.internal.zzfa r2 = r2.zzay()     // Catch: java.lang.Throwable -> L3d
            com.google.android.gms.measurement.internal.zzey r2 = r2.zzd()     // Catch: java.lang.Throwable -> L3d
            java.lang.String r3 = "Failed to send event to the service to bundle"
            r2.zzb(r3, r1)     // Catch: java.lang.Throwable -> L3d
            com.google.android.gms.measurement.internal.zzke r1 = r4.zzd
            com.google.android.gms.measurement.internal.zzgk r1 = r1.zzs
            goto L21
        L56:
            com.google.android.gms.measurement.internal.zzke r2 = r4.zzd
            com.google.android.gms.measurement.internal.zzgk r2 = r2.zzs
            com.google.android.gms.measurement.internal.zzlt r2 = r2.zzv()
            com.google.android.gms.internal.measurement.zzcf r3 = r4.zzc
            r2.zzS(r3, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzjp.run():void");
    }
}
