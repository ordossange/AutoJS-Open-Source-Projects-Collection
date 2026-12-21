package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzjv implements Runnable {
    final /* synthetic */ AtomicReference zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzq zzd;
    final /* synthetic */ zzke zze;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzjv(com.google.android.gms.measurement.internal.zzke r2, java.util.concurrent.atomic.AtomicReference r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, com.google.android.gms.measurement.internal.zzq r7) {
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
            r1.zzb = r5
            r1.zzc = r6
            r1.zzd = r7
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzjv.<init>(com.google.android.gms.measurement.internal.zzke, java.util.concurrent.atomic.AtomicReference, java.lang.String, java.lang.String, java.lang.String, com.google.android.gms.measurement.internal.zzq):void");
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
            java.util.concurrent.atomic.AtomicReference r0 = r7.zza
            monitor-enter(r0)
            r1 = 0
            com.google.android.gms.measurement.internal.zzke r2 = r7.zze     // Catch: java.lang.Throwable -> L67 android.os.RemoteException -> L69
            com.google.android.gms.measurement.internal.zzeq r3 = com.google.android.gms.measurement.internal.zzke.zzh(r2)     // Catch: java.lang.Throwable -> L67 android.os.RemoteException -> L69
            if (r3 != 0) goto L34
            com.google.android.gms.measurement.internal.zzgk r2 = r2.zzs     // Catch: java.lang.Throwable -> L67 android.os.RemoteException -> L69
            com.google.android.gms.measurement.internal.zzfa r2 = r2.zzay()     // Catch: java.lang.Throwable -> L67 android.os.RemoteException -> L69
            com.google.android.gms.measurement.internal.zzey r2 = r2.zzd()     // Catch: java.lang.Throwable -> L67 android.os.RemoteException -> L69
            java.lang.String r3 = "(legacy) Failed to get conditional properties; not connected to service"
            java.lang.String r4 = r7.zzb     // Catch: java.lang.Throwable -> L67 android.os.RemoteException -> L69
            java.lang.String r5 = r7.zzc     // Catch: java.lang.Throwable -> L67 android.os.RemoteException -> L69
            r2.zzd(r3, r1, r4, r5)     // Catch: java.lang.Throwable -> L67 android.os.RemoteException -> L69
            java.util.concurrent.atomic.AtomicReference r2 = r7.zza     // Catch: java.lang.Throwable -> L67 android.os.RemoteException -> L69
            java.util.List r3 = java.util.Collections.emptyList()     // Catch: java.lang.Throwable -> L67 android.os.RemoteException -> L69
            r2.set(r3)     // Catch: java.lang.Throwable -> L67 android.os.RemoteException -> L69
            java.util.concurrent.atomic.AtomicReference r1 = r7.zza     // Catch: java.lang.Throwable -> L91
            r1.notify()     // Catch: java.lang.Throwable -> L91
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L91
            return
        L34:
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L67 android.os.RemoteException -> L69
            if (r2 == 0) goto L4f
            com.google.android.gms.measurement.internal.zzq r2 = r7.zzd     // Catch: java.lang.Throwable -> L67 android.os.RemoteException -> L69
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r2)     // Catch: java.lang.Throwable -> L67 android.os.RemoteException -> L69
            java.util.concurrent.atomic.AtomicReference r2 = r7.zza     // Catch: java.lang.Throwable -> L67 android.os.RemoteException -> L69
            java.lang.String r4 = r7.zzb     // Catch: java.lang.Throwable -> L67 android.os.RemoteException -> L69
            java.lang.String r5 = r7.zzc     // Catch: java.lang.Throwable -> L67 android.os.RemoteException -> L69
            com.google.android.gms.measurement.internal.zzq r6 = r7.zzd     // Catch: java.lang.Throwable -> L67 android.os.RemoteException -> L69
            java.util.List r3 = r3.zzf(r4, r5, r6)     // Catch: java.lang.Throwable -> L67 android.os.RemoteException -> L69
            r2.set(r3)     // Catch: java.lang.Throwable -> L67 android.os.RemoteException -> L69
            goto L5c
        L4f:
            java.util.concurrent.atomic.AtomicReference r2 = r7.zza     // Catch: java.lang.Throwable -> L67 android.os.RemoteException -> L69
            java.lang.String r4 = r7.zzb     // Catch: java.lang.Throwable -> L67 android.os.RemoteException -> L69
            java.lang.String r5 = r7.zzc     // Catch: java.lang.Throwable -> L67 android.os.RemoteException -> L69
            java.util.List r3 = r3.zzg(r1, r4, r5)     // Catch: java.lang.Throwable -> L67 android.os.RemoteException -> L69
            r2.set(r3)     // Catch: java.lang.Throwable -> L67 android.os.RemoteException -> L69
        L5c:
            com.google.android.gms.measurement.internal.zzke r2 = r7.zze     // Catch: java.lang.Throwable -> L67 android.os.RemoteException -> L69
            com.google.android.gms.measurement.internal.zzke.zzp(r2)     // Catch: java.lang.Throwable -> L67 android.os.RemoteException -> L69
            java.util.concurrent.atomic.AtomicReference r1 = r7.zza     // Catch: java.lang.Throwable -> L91
        L63:
            r1.notify()     // Catch: java.lang.Throwable -> L91
            goto L89
        L67:
            r1 = move-exception
            goto L8b
        L69:
            r2 = move-exception
            com.google.android.gms.measurement.internal.zzke r3 = r7.zze     // Catch: java.lang.Throwable -> L67
            com.google.android.gms.measurement.internal.zzgk r3 = r3.zzs     // Catch: java.lang.Throwable -> L67
            com.google.android.gms.measurement.internal.zzfa r3 = r3.zzay()     // Catch: java.lang.Throwable -> L67
            com.google.android.gms.measurement.internal.zzey r3 = r3.zzd()     // Catch: java.lang.Throwable -> L67
            java.lang.String r4 = "(legacy) Failed to get conditional properties; remote exception"
            java.lang.String r5 = r7.zzb     // Catch: java.lang.Throwable -> L67
            r3.zzd(r4, r1, r5, r2)     // Catch: java.lang.Throwable -> L67
            java.util.concurrent.atomic.AtomicReference r1 = r7.zza     // Catch: java.lang.Throwable -> L67
            java.util.List r2 = java.util.Collections.emptyList()     // Catch: java.lang.Throwable -> L67
            r1.set(r2)     // Catch: java.lang.Throwable -> L67
            java.util.concurrent.atomic.AtomicReference r1 = r7.zza     // Catch: java.lang.Throwable -> L91
            goto L63
        L89:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L91
            return
        L8b:
            java.util.concurrent.atomic.AtomicReference r2 = r7.zza     // Catch: java.lang.Throwable -> L91
            r2.notify()     // Catch: java.lang.Throwable -> L91
            throw r1     // Catch: java.lang.Throwable -> L91
        L91:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L91
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzjv.run():void");
    }
}
