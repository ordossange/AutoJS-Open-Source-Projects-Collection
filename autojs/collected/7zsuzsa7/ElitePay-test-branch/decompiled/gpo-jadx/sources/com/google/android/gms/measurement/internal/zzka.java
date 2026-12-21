package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzka implements Runnable {
    final /* synthetic */ zzeq zza;
    final /* synthetic */ zzkd zzb;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzka(com.google.android.gms.measurement.internal.zzkd r2, com.google.android.gms.measurement.internal.zzeq r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzka.<init>(com.google.android.gms.measurement.internal.zzkd, com.google.android.gms.measurement.internal.zzeq):void");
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
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzkd r0 = r3.zzb
            monitor-enter(r0)
            com.google.android.gms.measurement.internal.zzkd r1 = r3.zzb     // Catch: java.lang.Throwable -> L36
            r2 = 0
            com.google.android.gms.measurement.internal.zzkd.zza(r1, r2)     // Catch: java.lang.Throwable -> L36
            com.google.android.gms.measurement.internal.zzkd r1 = r3.zzb     // Catch: java.lang.Throwable -> L36
            com.google.android.gms.measurement.internal.zzke r1 = r1.zza     // Catch: java.lang.Throwable -> L36
            boolean r1 = r1.zzL()     // Catch: java.lang.Throwable -> L36
            if (r1 != 0) goto L34
            com.google.android.gms.measurement.internal.zzkd r1 = r3.zzb     // Catch: java.lang.Throwable -> L36
            com.google.android.gms.measurement.internal.zzke r1 = r1.zza     // Catch: java.lang.Throwable -> L36
            com.google.android.gms.measurement.internal.zzgk r1 = r1.zzs     // Catch: java.lang.Throwable -> L36
            com.google.android.gms.measurement.internal.zzfa r1 = r1.zzay()     // Catch: java.lang.Throwable -> L36
            com.google.android.gms.measurement.internal.zzey r1 = r1.zzc()     // Catch: java.lang.Throwable -> L36
            java.lang.String r2 = "Connected to remote service"
            r1.zza(r2)     // Catch: java.lang.Throwable -> L36
            com.google.android.gms.measurement.internal.zzkd r1 = r3.zzb     // Catch: java.lang.Throwable -> L36
            com.google.android.gms.measurement.internal.zzke r1 = r1.zza     // Catch: java.lang.Throwable -> L36
            com.google.android.gms.measurement.internal.zzeq r2 = r3.zza     // Catch: java.lang.Throwable -> L36
            r1.zzJ(r2)     // Catch: java.lang.Throwable -> L36
        L34:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L36
            return
        L36:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L36
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzka.run():void");
    }
}
