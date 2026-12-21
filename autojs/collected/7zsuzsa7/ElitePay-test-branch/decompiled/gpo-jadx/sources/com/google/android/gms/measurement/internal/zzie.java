package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzie implements Runnable {
    final /* synthetic */ AtomicReference zza;
    final /* synthetic */ zzip zzb;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzie(com.google.android.gms.measurement.internal.zzip r2, java.util.concurrent.atomic.AtomicReference r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzie.<init>(com.google.android.gms.measurement.internal.zzip, java.util.concurrent.atomic.AtomicReference):void");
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
            java.util.concurrent.atomic.AtomicReference r1 = r5.zza     // Catch: java.lang.Throwable -> L2e
            com.google.android.gms.measurement.internal.zzip r2 = r5.zzb     // Catch: java.lang.Throwable -> L2e
            com.google.android.gms.measurement.internal.zzgk r2 = r2.zzs     // Catch: java.lang.Throwable -> L2e
            com.google.android.gms.measurement.internal.zzag r2 = r2.zzf()     // Catch: java.lang.Throwable -> L2e
            com.google.android.gms.measurement.internal.zzip r3 = r5.zzb     // Catch: java.lang.Throwable -> L2e
            com.google.android.gms.measurement.internal.zzgk r3 = r3.zzs     // Catch: java.lang.Throwable -> L2e
            com.google.android.gms.measurement.internal.zzer r3 = r3.zzh()     // Catch: java.lang.Throwable -> L2e
            java.lang.String r3 = r3.zzl()     // Catch: java.lang.Throwable -> L2e
            com.google.android.gms.measurement.internal.zzem r4 = com.google.android.gms.measurement.internal.zzen.zzK     // Catch: java.lang.Throwable -> L2e
            java.lang.String r2 = r2.zzo(r3, r4)     // Catch: java.lang.Throwable -> L2e
            r1.set(r2)     // Catch: java.lang.Throwable -> L2e
            java.util.concurrent.atomic.AtomicReference r1 = r5.zza     // Catch: java.lang.Throwable -> L35
            r1.notify()     // Catch: java.lang.Throwable -> L35
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L35
            return
        L2e:
            r1 = move-exception
            java.util.concurrent.atomic.AtomicReference r2 = r5.zza     // Catch: java.lang.Throwable -> L35
            r2.notify()     // Catch: java.lang.Throwable -> L35
            throw r1     // Catch: java.lang.Throwable -> L35
        L35:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L35
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzie.run():void");
    }
}
