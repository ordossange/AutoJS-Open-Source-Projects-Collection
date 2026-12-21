package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzjm implements Runnable {
    final /* synthetic */ zziw zza;
    final /* synthetic */ zzke zzb;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzjm(com.google.android.gms.measurement.internal.zzke r2, com.google.android.gms.measurement.internal.zziw r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzjm.<init>(com.google.android.gms.measurement.internal.zzke, com.google.android.gms.measurement.internal.zziw):void");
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
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzke r0 = r7.zzb
            com.google.android.gms.measurement.internal.zzeq r1 = com.google.android.gms.measurement.internal.zzke.zzh(r0)
            if (r1 != 0) goto L1d
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs
            com.google.android.gms.measurement.internal.zzfa r0 = r0.zzay()
            com.google.android.gms.measurement.internal.zzey r0 = r0.zzd()
            java.lang.String r1 = "Failed to send current screen to service"
            r0.zza(r1)
            return
        L1d:
            com.google.android.gms.measurement.internal.zziw r2 = r7.zza     // Catch: android.os.RemoteException -> L50
            if (r2 != 0) goto L33
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs     // Catch: android.os.RemoteException -> L50
            android.content.Context r0 = r0.zzau()     // Catch: android.os.RemoteException -> L50
            java.lang.String r6 = r0.getPackageName()     // Catch: android.os.RemoteException -> L50
            r2 = 0
            r4 = 0
            r5 = 0
            r1.zzq(r2, r4, r5, r6)     // Catch: android.os.RemoteException -> L50
            goto L4a
        L33:
            long r3 = r2.zzc     // Catch: android.os.RemoteException -> L50
            java.lang.String r5 = r2.zza     // Catch: android.os.RemoteException -> L50
            java.lang.String r6 = r2.zzb     // Catch: android.os.RemoteException -> L50
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs     // Catch: android.os.RemoteException -> L50
            android.content.Context r0 = r0.zzau()     // Catch: android.os.RemoteException -> L50
            java.lang.String r0 = r0.getPackageName()     // Catch: android.os.RemoteException -> L50
            r2 = r3
            r4 = r5
            r5 = r6
            r6 = r0
            r1.zzq(r2, r4, r5, r6)     // Catch: android.os.RemoteException -> L50
        L4a:
            com.google.android.gms.measurement.internal.zzke r0 = r7.zzb     // Catch: android.os.RemoteException -> L50
            com.google.android.gms.measurement.internal.zzke.zzp(r0)     // Catch: android.os.RemoteException -> L50
            return
        L50:
            r0 = move-exception
            com.google.android.gms.measurement.internal.zzke r1 = r7.zzb
            com.google.android.gms.measurement.internal.zzgk r1 = r1.zzs
            com.google.android.gms.measurement.internal.zzfa r1 = r1.zzay()
            com.google.android.gms.measurement.internal.zzey r1 = r1.zzd()
            java.lang.String r2 = "Failed to send current screen to the service"
            r1.zzb(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzjm.run():void");
    }
}
