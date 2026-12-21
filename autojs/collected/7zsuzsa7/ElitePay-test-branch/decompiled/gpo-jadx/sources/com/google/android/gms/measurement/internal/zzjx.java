package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzjx implements Runnable {
    final /* synthetic */ AtomicReference zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzq zzd;
    final /* synthetic */ boolean zze;
    final /* synthetic */ zzke zzf;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzjx(com.google.android.gms.measurement.internal.zzke r2, java.util.concurrent.atomic.AtomicReference r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, com.google.android.gms.measurement.internal.zzq r7, boolean r8) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zzf = r2
            r1.zza = r3
            r1.zzb = r5
            r1.zzc = r6
            r1.zzd = r7
            r1.zze = r8
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzjx.<init>(com.google.android.gms.measurement.internal.zzke, java.util.concurrent.atomic.AtomicReference, java.lang.String, java.lang.String, java.lang.String, com.google.android.gms.measurement.internal.zzq, boolean):void");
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
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference r0 = r8.zza
            monitor-enter(r0)
            r1 = 0
            com.google.android.gms.measurement.internal.zzke r2 = r8.zzf     // Catch: java.lang.Throwable -> L6b android.os.RemoteException -> L6d
            com.google.android.gms.measurement.internal.zzeq r3 = com.google.android.gms.measurement.internal.zzke.zzh(r2)     // Catch: java.lang.Throwable -> L6b android.os.RemoteException -> L6d
            if (r3 != 0) goto L34
            com.google.android.gms.measurement.internal.zzgk r2 = r2.zzs     // Catch: java.lang.Throwable -> L6b android.os.RemoteException -> L6d
            com.google.android.gms.measurement.internal.zzfa r2 = r2.zzay()     // Catch: java.lang.Throwable -> L6b android.os.RemoteException -> L6d
            com.google.android.gms.measurement.internal.zzey r2 = r2.zzd()     // Catch: java.lang.Throwable -> L6b android.os.RemoteException -> L6d
            java.lang.String r3 = "(legacy) Failed to get user properties; not connected to service"
            java.lang.String r4 = r8.zzb     // Catch: java.lang.Throwable -> L6b android.os.RemoteException -> L6d
            java.lang.String r5 = r8.zzc     // Catch: java.lang.Throwable -> L6b android.os.RemoteException -> L6d
            r2.zzd(r3, r1, r4, r5)     // Catch: java.lang.Throwable -> L6b android.os.RemoteException -> L6d
            java.util.concurrent.atomic.AtomicReference r2 = r8.zza     // Catch: java.lang.Throwable -> L6b android.os.RemoteException -> L6d
            java.util.List r3 = java.util.Collections.emptyList()     // Catch: java.lang.Throwable -> L6b android.os.RemoteException -> L6d
            r2.set(r3)     // Catch: java.lang.Throwable -> L6b android.os.RemoteException -> L6d
            java.util.concurrent.atomic.AtomicReference r1 = r8.zza     // Catch: java.lang.Throwable -> L95
            r1.notify()     // Catch: java.lang.Throwable -> L95
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L95
            return
        L34:
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L6b android.os.RemoteException -> L6d
            if (r2 == 0) goto L51
            com.google.android.gms.measurement.internal.zzq r2 = r8.zzd     // Catch: java.lang.Throwable -> L6b android.os.RemoteException -> L6d
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r2)     // Catch: java.lang.Throwable -> L6b android.os.RemoteException -> L6d
            java.util.concurrent.atomic.AtomicReference r2 = r8.zza     // Catch: java.lang.Throwable -> L6b android.os.RemoteException -> L6d
            java.lang.String r4 = r8.zzb     // Catch: java.lang.Throwable -> L6b android.os.RemoteException -> L6d
            java.lang.String r5 = r8.zzc     // Catch: java.lang.Throwable -> L6b android.os.RemoteException -> L6d
            boolean r6 = r8.zze     // Catch: java.lang.Throwable -> L6b android.os.RemoteException -> L6d
            com.google.android.gms.measurement.internal.zzq r7 = r8.zzd     // Catch: java.lang.Throwable -> L6b android.os.RemoteException -> L6d
            java.util.List r3 = r3.zzh(r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L6b android.os.RemoteException -> L6d
            r2.set(r3)     // Catch: java.lang.Throwable -> L6b android.os.RemoteException -> L6d
            goto L60
        L51:
            java.util.concurrent.atomic.AtomicReference r2 = r8.zza     // Catch: java.lang.Throwable -> L6b android.os.RemoteException -> L6d
            java.lang.String r4 = r8.zzb     // Catch: java.lang.Throwable -> L6b android.os.RemoteException -> L6d
            java.lang.String r5 = r8.zzc     // Catch: java.lang.Throwable -> L6b android.os.RemoteException -> L6d
            boolean r6 = r8.zze     // Catch: java.lang.Throwable -> L6b android.os.RemoteException -> L6d
            java.util.List r3 = r3.zzi(r1, r4, r5, r6)     // Catch: java.lang.Throwable -> L6b android.os.RemoteException -> L6d
            r2.set(r3)     // Catch: java.lang.Throwable -> L6b android.os.RemoteException -> L6d
        L60:
            com.google.android.gms.measurement.internal.zzke r2 = r8.zzf     // Catch: java.lang.Throwable -> L6b android.os.RemoteException -> L6d
            com.google.android.gms.measurement.internal.zzke.zzp(r2)     // Catch: java.lang.Throwable -> L6b android.os.RemoteException -> L6d
            java.util.concurrent.atomic.AtomicReference r1 = r8.zza     // Catch: java.lang.Throwable -> L95
        L67:
            r1.notify()     // Catch: java.lang.Throwable -> L95
            goto L8d
        L6b:
            r1 = move-exception
            goto L8f
        L6d:
            r2 = move-exception
            com.google.android.gms.measurement.internal.zzke r3 = r8.zzf     // Catch: java.lang.Throwable -> L6b
            com.google.android.gms.measurement.internal.zzgk r3 = r3.zzs     // Catch: java.lang.Throwable -> L6b
            com.google.android.gms.measurement.internal.zzfa r3 = r3.zzay()     // Catch: java.lang.Throwable -> L6b
            com.google.android.gms.measurement.internal.zzey r3 = r3.zzd()     // Catch: java.lang.Throwable -> L6b
            java.lang.String r4 = "(legacy) Failed to get user properties; remote exception"
            java.lang.String r5 = r8.zzb     // Catch: java.lang.Throwable -> L6b
            r3.zzd(r4, r1, r5, r2)     // Catch: java.lang.Throwable -> L6b
            java.util.concurrent.atomic.AtomicReference r1 = r8.zza     // Catch: java.lang.Throwable -> L6b
            java.util.List r2 = java.util.Collections.emptyList()     // Catch: java.lang.Throwable -> L6b
            r1.set(r2)     // Catch: java.lang.Throwable -> L6b
            java.util.concurrent.atomic.AtomicReference r1 = r8.zza     // Catch: java.lang.Throwable -> L95
            goto L67
        L8d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L95
            return
        L8f:
            java.util.concurrent.atomic.AtomicReference r2 = r8.zza     // Catch: java.lang.Throwable -> L95
            r2.notify()     // Catch: java.lang.Throwable -> L95
            throw r1     // Catch: java.lang.Throwable -> L95
        L95:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L95
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzjx.run():void");
    }
}
