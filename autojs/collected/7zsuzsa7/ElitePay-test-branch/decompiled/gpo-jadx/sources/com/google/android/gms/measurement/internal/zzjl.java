package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzjl implements Runnable {
    final /* synthetic */ zzq zza;
    final /* synthetic */ zzke zzb;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzjl(com.google.android.gms.measurement.internal.zzke r2, com.google.android.gms.measurement.internal.zzq r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzjl.<init>(com.google.android.gms.measurement.internal.zzke, com.google.android.gms.measurement.internal.zzq):void");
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
            com.google.android.gms.measurement.internal.zzke r0 = r4.zzb
            com.google.android.gms.measurement.internal.zzeq r1 = com.google.android.gms.measurement.internal.zzke.zzh(r0)
            if (r1 != 0) goto L1d
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs
            com.google.android.gms.measurement.internal.zzfa r0 = r0.zzay()
            com.google.android.gms.measurement.internal.zzey r0 = r0.zzd()
            java.lang.String r1 = "Discarding data. Failed to send app launch"
            r0.zza(r1)
            return
        L1d:
            com.google.android.gms.measurement.internal.zzq r0 = r4.zza     // Catch: android.os.RemoteException -> L40
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r0)     // Catch: android.os.RemoteException -> L40
            com.google.android.gms.measurement.internal.zzq r0 = r4.zza     // Catch: android.os.RemoteException -> L40
            r1.zzj(r0)     // Catch: android.os.RemoteException -> L40
            com.google.android.gms.measurement.internal.zzke r0 = r4.zzb     // Catch: android.os.RemoteException -> L40
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs     // Catch: android.os.RemoteException -> L40
            com.google.android.gms.measurement.internal.zzet r0 = r0.zzi()     // Catch: android.os.RemoteException -> L40
            r0.zzm()     // Catch: android.os.RemoteException -> L40
            com.google.android.gms.measurement.internal.zzke r0 = r4.zzb     // Catch: android.os.RemoteException -> L40
            com.google.android.gms.measurement.internal.zzq r2 = r4.zza     // Catch: android.os.RemoteException -> L40
            r3 = 0
            r0.zzD(r1, r3, r2)     // Catch: android.os.RemoteException -> L40
            com.google.android.gms.measurement.internal.zzke r0 = r4.zzb     // Catch: android.os.RemoteException -> L40
            com.google.android.gms.measurement.internal.zzke.zzp(r0)     // Catch: android.os.RemoteException -> L40
            return
        L40:
            r0 = move-exception
            com.google.android.gms.measurement.internal.zzke r1 = r4.zzb
            com.google.android.gms.measurement.internal.zzgk r1 = r1.zzs
            com.google.android.gms.measurement.internal.zzfa r1 = r1.zzay()
            com.google.android.gms.measurement.internal.zzey r1 = r1.zzd()
            java.lang.String r2 = "Failed to send app launch to the service"
            r1.zzb(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzjl.run():void");
    }
}
