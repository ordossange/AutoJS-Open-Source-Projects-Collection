package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzjw implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzq zzc;
    final /* synthetic */ com.google.android.gms.internal.measurement.zzcf zzd;
    final /* synthetic */ zzke zze;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzjw(com.google.android.gms.measurement.internal.zzke r2, java.lang.String r3, java.lang.String r4, com.google.android.gms.measurement.internal.zzq r5, com.google.android.gms.internal.measurement.zzcf r6) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zze = r2
            r1.zza = r3
            r1.zzb = r4
            r1.zzc = r5
            r1.zzd = r6
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzjw.<init>(com.google.android.gms.measurement.internal.zzke, java.lang.String, java.lang.String, com.google.android.gms.measurement.internal.zzq, com.google.android.gms.internal.measurement.zzcf):void");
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
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.google.android.gms.measurement.internal.zzke r1 = r6.zze     // Catch: java.lang.Throwable -> L50 android.os.RemoteException -> L52
            com.google.android.gms.measurement.internal.zzeq r2 = com.google.android.gms.measurement.internal.zzke.zzh(r1)     // Catch: java.lang.Throwable -> L50 android.os.RemoteException -> L52
            if (r2 != 0) goto L33
            com.google.android.gms.measurement.internal.zzgk r1 = r1.zzs     // Catch: java.lang.Throwable -> L50 android.os.RemoteException -> L52
            com.google.android.gms.measurement.internal.zzfa r1 = r1.zzay()     // Catch: java.lang.Throwable -> L50 android.os.RemoteException -> L52
            com.google.android.gms.measurement.internal.zzey r1 = r1.zzd()     // Catch: java.lang.Throwable -> L50 android.os.RemoteException -> L52
            java.lang.String r2 = "Failed to get conditional properties; not connected to service"
            java.lang.String r3 = r6.zza     // Catch: java.lang.Throwable -> L50 android.os.RemoteException -> L52
            java.lang.String r4 = r6.zzb     // Catch: java.lang.Throwable -> L50 android.os.RemoteException -> L52
            r1.zzc(r2, r3, r4)     // Catch: java.lang.Throwable -> L50 android.os.RemoteException -> L52
            com.google.android.gms.measurement.internal.zzke r1 = r6.zze
            com.google.android.gms.measurement.internal.zzgk r1 = r1.zzs
        L29:
            com.google.android.gms.measurement.internal.zzlt r1 = r1.zzv()
            com.google.android.gms.internal.measurement.zzcf r2 = r6.zzd
            r1.zzQ(r2, r0)
            return
        L33:
            com.google.android.gms.measurement.internal.zzq r1 = r6.zzc     // Catch: java.lang.Throwable -> L50 android.os.RemoteException -> L52
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r1)     // Catch: java.lang.Throwable -> L50 android.os.RemoteException -> L52
            java.lang.String r1 = r6.zza     // Catch: java.lang.Throwable -> L50 android.os.RemoteException -> L52
            java.lang.String r3 = r6.zzb     // Catch: java.lang.Throwable -> L50 android.os.RemoteException -> L52
            com.google.android.gms.measurement.internal.zzq r4 = r6.zzc     // Catch: java.lang.Throwable -> L50 android.os.RemoteException -> L52
            java.util.List r1 = r2.zzf(r1, r3, r4)     // Catch: java.lang.Throwable -> L50 android.os.RemoteException -> L52
            java.util.ArrayList r0 = com.google.android.gms.measurement.internal.zzlt.zzH(r1)     // Catch: java.lang.Throwable -> L50 android.os.RemoteException -> L52
            com.google.android.gms.measurement.internal.zzke r1 = r6.zze     // Catch: java.lang.Throwable -> L50 android.os.RemoteException -> L52
            com.google.android.gms.measurement.internal.zzke.zzp(r1)     // Catch: java.lang.Throwable -> L50 android.os.RemoteException -> L52
            com.google.android.gms.measurement.internal.zzke r1 = r6.zze
            com.google.android.gms.measurement.internal.zzgk r1 = r1.zzs
            goto L29
        L50:
            r1 = move-exception
            goto L6d
        L52:
            r1 = move-exception
            com.google.android.gms.measurement.internal.zzke r2 = r6.zze     // Catch: java.lang.Throwable -> L50
            com.google.android.gms.measurement.internal.zzgk r2 = r2.zzs     // Catch: java.lang.Throwable -> L50
            com.google.android.gms.measurement.internal.zzfa r2 = r2.zzay()     // Catch: java.lang.Throwable -> L50
            com.google.android.gms.measurement.internal.zzey r2 = r2.zzd()     // Catch: java.lang.Throwable -> L50
            java.lang.String r3 = "Failed to get conditional properties; remote exception"
            java.lang.String r4 = r6.zza     // Catch: java.lang.Throwable -> L50
            java.lang.String r5 = r6.zzb     // Catch: java.lang.Throwable -> L50
            r2.zzd(r3, r4, r5, r1)     // Catch: java.lang.Throwable -> L50
            com.google.android.gms.measurement.internal.zzke r1 = r6.zze
            com.google.android.gms.measurement.internal.zzgk r1 = r1.zzs
            goto L29
        L6d:
            com.google.android.gms.measurement.internal.zzke r2 = r6.zze
            com.google.android.gms.measurement.internal.zzgk r2 = r2.zzs
            com.google.android.gms.measurement.internal.zzlt r2 = r2.zzv()
            com.google.android.gms.internal.measurement.zzcf r3 = r6.zzd
            r2.zzQ(r3, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzjw.run():void");
    }
}
