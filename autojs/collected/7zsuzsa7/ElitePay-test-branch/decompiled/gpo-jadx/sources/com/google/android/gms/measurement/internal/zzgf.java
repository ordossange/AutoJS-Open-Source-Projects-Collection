package com.google.android.gms.measurement.internal;

import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzgf extends FutureTask implements Comparable {
    final boolean zza;
    final /* synthetic */ zzgh zzb;
    private final long zzc;
    private final String zzd;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzgf(com.google.android.gms.measurement.internal.zzgh r3, java.lang.Runnable r4, boolean r5, java.lang.String r6) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.zzb = r3
            r0 = 0
            r2.<init>(r4, r0)
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r6)
            java.util.concurrent.atomic.AtomicLong r4 = com.google.android.gms.measurement.internal.zzgh.zzk()
            long r0 = r4.getAndIncrement()
            r2.zzc = r0
            r2.zzd = r6
            r2.zza = r5
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 != 0) goto L34
            com.google.android.gms.measurement.internal.zzgk r3 = r3.zzs
            com.google.android.gms.measurement.internal.zzfa r3 = r3.zzay()
            com.google.android.gms.measurement.internal.zzey r3 = r3.zzd()
            java.lang.String r4 = "Tasks index overflow"
            r3.zza(r4)
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzgf.<init>(com.google.android.gms.measurement.internal.zzgh, java.lang.Runnable, boolean, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(java.lang.Object r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzgf r7 = (com.google.android.gms.measurement.internal.zzgf) r7
            boolean r0 = r6.zza
            boolean r1 = r7.zza
            r2 = 1
            r3 = -1
            if (r0 == r1) goto L13
            if (r0 != 0) goto L12
            goto L1f
        L12:
            return r3
        L13:
            long r0 = r6.zzc
            long r4 = r7.zzc
            int r7 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r7 >= 0) goto L1d
            r2 = r3
            goto L1f
        L1d:
            if (r7 <= 0) goto L20
        L1f:
            return r2
        L20:
            com.google.android.gms.measurement.internal.zzgh r7 = r6.zzb
            com.google.android.gms.measurement.internal.zzgk r7 = r7.zzs
            com.google.android.gms.measurement.internal.zzfa r7 = r7.zzay()
            com.google.android.gms.measurement.internal.zzey r7 = r7.zzh()
            long r0 = r6.zzc
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r1 = "Two tasks share the same index. index"
            r7.zzb(r1, r0)
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzgf.compareTo(java.lang.Object):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.concurrent.FutureTask
    protected final void setException(java.lang.Throwable r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzgh r0 = r2.zzb
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs
            com.google.android.gms.measurement.internal.zzfa r0 = r0.zzay()
            com.google.android.gms.measurement.internal.zzey r0 = r0.zzd()
            java.lang.String r1 = r2.zzd
            r0.zzb(r1, r3)
            boolean r0 = r3 instanceof com.google.android.gms.measurement.internal.zzgd
            if (r0 == 0) goto L27
            java.lang.Thread$UncaughtExceptionHandler r0 = java.lang.Thread.getDefaultUncaughtExceptionHandler()
            if (r0 == 0) goto L27
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            r0.uncaughtException(r1, r3)
        L27:
            super.setException(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzgf.setException(java.lang.Throwable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzgf(com.google.android.gms.measurement.internal.zzgh r3, java.util.concurrent.Callable r4, boolean r5, java.lang.String r6) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.zzb = r3
            r2.<init>(r4)
            java.lang.String r4 = "Task exception on worker thread"
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r4)
            java.util.concurrent.atomic.AtomicLong r6 = com.google.android.gms.measurement.internal.zzgh.zzk()
            long r0 = r6.getAndIncrement()
            r2.zzc = r0
            r2.zzd = r4
            r2.zza = r5
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 != 0) goto L35
            com.google.android.gms.measurement.internal.zzgk r3 = r3.zzs
            com.google.android.gms.measurement.internal.zzfa r3 = r3.zzay()
            com.google.android.gms.measurement.internal.zzey r3 = r3.zzd()
            java.lang.String r4 = "Tasks index overflow"
            r3.zza(r4)
        L35:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzgf.<init>(com.google.android.gms.measurement.internal.zzgh, java.util.concurrent.Callable, boolean, java.lang.String):void");
    }
}
