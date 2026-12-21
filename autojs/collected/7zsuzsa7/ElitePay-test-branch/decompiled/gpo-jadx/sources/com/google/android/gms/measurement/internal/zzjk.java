package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzjk implements Runnable {
    final /* synthetic */ zzq zza;
    final /* synthetic */ com.google.android.gms.internal.measurement.zzcf zzb;
    final /* synthetic */ zzke zzc;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzjk(com.google.android.gms.measurement.internal.zzke r2, com.google.android.gms.measurement.internal.zzq r3, com.google.android.gms.internal.measurement.zzcf r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zzc = r2
            r1.zza = r3
            r1.zzb = r4
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzjk.<init>(com.google.android.gms.measurement.internal.zzke, com.google.android.gms.measurement.internal.zzq, com.google.android.gms.internal.measurement.zzcf):void");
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
            java.lang.String r0 = "Failed to get app instance id"
            r1 = 0
            com.google.android.gms.measurement.internal.zzke r2 = r4.zzc     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            com.google.android.gms.measurement.internal.zzgk r2 = r2.zzs     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            com.google.android.gms.measurement.internal.zzfp r2 = r2.zzm()     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            com.google.android.gms.measurement.internal.zzai r2 = r2.zzc()     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            com.google.android.gms.measurement.internal.zzah r3 = com.google.android.gms.measurement.internal.zzah.zzb     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            boolean r2 = r2.zzi(r3)     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            if (r2 != 0) goto L53
            com.google.android.gms.measurement.internal.zzke r2 = r4.zzc     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            com.google.android.gms.measurement.internal.zzgk r2 = r2.zzs     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            com.google.android.gms.measurement.internal.zzfa r2 = r2.zzay()     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            com.google.android.gms.measurement.internal.zzey r2 = r2.zzl()     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            java.lang.String r3 = "Analytics storage consent denied; will not get app instance id"
            r2.zza(r3)     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            com.google.android.gms.measurement.internal.zzke r2 = r4.zzc     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            com.google.android.gms.measurement.internal.zzgk r2 = r2.zzs     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            com.google.android.gms.measurement.internal.zzip r2 = r2.zzq()     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            r2.zzP(r1)     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            com.google.android.gms.measurement.internal.zzke r2 = r4.zzc     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            com.google.android.gms.measurement.internal.zzgk r2 = r2.zzs     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            com.google.android.gms.measurement.internal.zzfp r2 = r2.zzm()     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            com.google.android.gms.measurement.internal.zzfo r2 = r2.zze     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            r2.zzb(r1)     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            com.google.android.gms.measurement.internal.zzke r0 = r4.zzc
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs
        L49:
            com.google.android.gms.measurement.internal.zzlt r0 = r0.zzv()
            com.google.android.gms.internal.measurement.zzcf r2 = r4.zzb
            r0.zzV(r2, r1)
            return
        L53:
            com.google.android.gms.measurement.internal.zzke r2 = r4.zzc     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            com.google.android.gms.measurement.internal.zzeq r3 = com.google.android.gms.measurement.internal.zzke.zzh(r2)     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            if (r3 != 0) goto L6d
            com.google.android.gms.measurement.internal.zzgk r2 = r2.zzs     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            com.google.android.gms.measurement.internal.zzfa r2 = r2.zzay()     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            com.google.android.gms.measurement.internal.zzey r2 = r2.zzd()     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            r2.zza(r0)     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            com.google.android.gms.measurement.internal.zzke r0 = r4.zzc
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs
            goto L49
        L6d:
            com.google.android.gms.measurement.internal.zzq r2 = r4.zza     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r2)     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            com.google.android.gms.measurement.internal.zzq r2 = r4.zza     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            java.lang.String r1 = r3.zzd(r2)     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            if (r1 == 0) goto L92
            com.google.android.gms.measurement.internal.zzke r2 = r4.zzc     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            com.google.android.gms.measurement.internal.zzgk r2 = r2.zzs     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            com.google.android.gms.measurement.internal.zzip r2 = r2.zzq()     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            r2.zzP(r1)     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            com.google.android.gms.measurement.internal.zzke r2 = r4.zzc     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            com.google.android.gms.measurement.internal.zzgk r2 = r2.zzs     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            com.google.android.gms.measurement.internal.zzfp r2 = r2.zzm()     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            com.google.android.gms.measurement.internal.zzfo r2 = r2.zze     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            r2.zzb(r1)     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
        L92:
            com.google.android.gms.measurement.internal.zzke r2 = r4.zzc     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            com.google.android.gms.measurement.internal.zzke.zzp(r2)     // Catch: java.lang.Throwable -> L9c android.os.RemoteException -> L9e
            com.google.android.gms.measurement.internal.zzke r0 = r4.zzc
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs
            goto L49
        L9c:
            r0 = move-exception
            goto Lb3
        L9e:
            r2 = move-exception
            com.google.android.gms.measurement.internal.zzke r3 = r4.zzc     // Catch: java.lang.Throwable -> L9c
            com.google.android.gms.measurement.internal.zzgk r3 = r3.zzs     // Catch: java.lang.Throwable -> L9c
            com.google.android.gms.measurement.internal.zzfa r3 = r3.zzay()     // Catch: java.lang.Throwable -> L9c
            com.google.android.gms.measurement.internal.zzey r3 = r3.zzd()     // Catch: java.lang.Throwable -> L9c
            r3.zzb(r0, r2)     // Catch: java.lang.Throwable -> L9c
            com.google.android.gms.measurement.internal.zzke r0 = r4.zzc
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs
            goto L49
        Lb3:
            com.google.android.gms.measurement.internal.zzke r2 = r4.zzc
            com.google.android.gms.measurement.internal.zzgk r2 = r2.zzs
            com.google.android.gms.measurement.internal.zzlt r2 = r2.zzv()
            com.google.android.gms.internal.measurement.zzcf r3 = r4.zzb
            r2.zzV(r3, r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzjk.run():void");
    }
}
