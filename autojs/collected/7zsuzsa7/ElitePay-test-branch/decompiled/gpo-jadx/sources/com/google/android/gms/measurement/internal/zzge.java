package com.google.android.gms.measurement.internal;

import java.lang.Thread;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzge implements Thread.UncaughtExceptionHandler {
    final /* synthetic */ zzgh zza;
    private final String zzb;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zzge(com.google.android.gms.measurement.internal.zzgh r2, java.lang.String r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zza = r2
            r1.<init>()
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r3)
            r1.zzb = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzge.<init>(com.google.android.gms.measurement.internal.zzgh, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(java.lang.Thread r2, java.lang.Throwable r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            com.google.android.gms.measurement.internal.zzgh r2 = r1.zza     // Catch: java.lang.Throwable -> L19
            com.google.android.gms.measurement.internal.zzgk r2 = r2.zzs     // Catch: java.lang.Throwable -> L19
            com.google.android.gms.measurement.internal.zzfa r2 = r2.zzay()     // Catch: java.lang.Throwable -> L19
            com.google.android.gms.measurement.internal.zzey r2 = r2.zzd()     // Catch: java.lang.Throwable -> L19
            java.lang.String r0 = r1.zzb     // Catch: java.lang.Throwable -> L19
            r2.zzb(r0, r3)     // Catch: java.lang.Throwable -> L19
            monitor-exit(r1)
            return
        L19:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L19
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzge.uncaughtException(java.lang.Thread, java.lang.Throwable):void");
    }
}
