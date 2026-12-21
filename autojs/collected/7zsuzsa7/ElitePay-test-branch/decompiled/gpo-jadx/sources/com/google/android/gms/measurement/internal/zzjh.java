package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzjh implements Runnable {
    final /* synthetic */ AtomicReference zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ boolean zzc;
    final /* synthetic */ zzke zzd;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzjh(com.google.android.gms.measurement.internal.zzke r2, java.util.concurrent.atomic.AtomicReference r3, com.google.android.gms.measurement.internal.zzq r4, boolean r5) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzjh.<init>(com.google.android.gms.measurement.internal.zzke, java.util.concurrent.atomic.AtomicReference, com.google.android.gms.measurement.internal.zzq, boolean):void");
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
            java.util.concurrent.atomic.AtomicReference r0 = r5.zza
            monitor-enter(r0)
            com.google.android.gms.measurement.internal.zzke r1 = r5.zzd     // Catch: java.lang.Throwable -> L43 android.os.RemoteException -> L45
            com.google.android.gms.measurement.internal.zzeq r2 = com.google.android.gms.measurement.internal.zzke.zzh(r1)     // Catch: java.lang.Throwable -> L43 android.os.RemoteException -> L45
            if (r2 != 0) goto L26
            com.google.android.gms.measurement.internal.zzgk r1 = r1.zzs     // Catch: java.lang.Throwable -> L43 android.os.RemoteException -> L45
            com.google.android.gms.measurement.internal.zzfa r1 = r1.zzay()     // Catch: java.lang.Throwable -> L43 android.os.RemoteException -> L45
            com.google.android.gms.measurement.internal.zzey r1 = r1.zzd()     // Catch: java.lang.Throwable -> L43 android.os.RemoteException -> L45
            java.lang.String r2 = "Failed to get all user properties; not connected to service"
            r1.zza(r2)     // Catch: java.lang.Throwable -> L43 android.os.RemoteException -> L45
            java.util.concurrent.atomic.AtomicReference r1 = r5.zza     // Catch: java.lang.Throwable -> L62
            r1.notify()     // Catch: java.lang.Throwable -> L62
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L62
            return
        L26:
            com.google.android.gms.measurement.internal.zzq r1 = r5.zzb     // Catch: java.lang.Throwable -> L43 android.os.RemoteException -> L45
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r1)     // Catch: java.lang.Throwable -> L43 android.os.RemoteException -> L45
            java.util.concurrent.atomic.AtomicReference r1 = r5.zza     // Catch: java.lang.Throwable -> L43 android.os.RemoteException -> L45
            com.google.android.gms.measurement.internal.zzq r3 = r5.zzb     // Catch: java.lang.Throwable -> L43 android.os.RemoteException -> L45
            boolean r4 = r5.zzc     // Catch: java.lang.Throwable -> L43 android.os.RemoteException -> L45
            java.util.List r2 = r2.zze(r3, r4)     // Catch: java.lang.Throwable -> L43 android.os.RemoteException -> L45
            r1.set(r2)     // Catch: java.lang.Throwable -> L43 android.os.RemoteException -> L45
            com.google.android.gms.measurement.internal.zzke r1 = r5.zzd     // Catch: java.lang.Throwable -> L43 android.os.RemoteException -> L45
            com.google.android.gms.measurement.internal.zzke.zzp(r1)     // Catch: java.lang.Throwable -> L43 android.os.RemoteException -> L45
            java.util.concurrent.atomic.AtomicReference r1 = r5.zza     // Catch: java.lang.Throwable -> L62
        L3f:
            r1.notify()     // Catch: java.lang.Throwable -> L62
            goto L5a
        L43:
            r1 = move-exception
            goto L5c
        L45:
            r1 = move-exception
            com.google.android.gms.measurement.internal.zzke r2 = r5.zzd     // Catch: java.lang.Throwable -> L43
            com.google.android.gms.measurement.internal.zzgk r2 = r2.zzs     // Catch: java.lang.Throwable -> L43
            com.google.android.gms.measurement.internal.zzfa r2 = r2.zzay()     // Catch: java.lang.Throwable -> L43
            com.google.android.gms.measurement.internal.zzey r2 = r2.zzd()     // Catch: java.lang.Throwable -> L43
            java.lang.String r3 = "Failed to get all user properties; remote exception"
            r2.zzb(r3, r1)     // Catch: java.lang.Throwable -> L43
            java.util.concurrent.atomic.AtomicReference r1 = r5.zza     // Catch: java.lang.Throwable -> L62
            goto L3f
        L5a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L62
            return
        L5c:
            java.util.concurrent.atomic.AtomicReference r2 = r5.zza     // Catch: java.lang.Throwable -> L62
            r2.notify()     // Catch: java.lang.Throwable -> L62
            throw r1     // Catch: java.lang.Throwable -> L62
        L62:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L62
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzjh.run():void");
    }
}
