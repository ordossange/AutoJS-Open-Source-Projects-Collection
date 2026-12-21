package com.google.android.gms.measurement.internal;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzli {
    com.google.android.gms.internal.measurement.zzgc zza;
    List zzb;
    List zzc;
    long zzd;
    final /* synthetic */ zzll zze;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* synthetic */ zzli(com.google.android.gms.measurement.internal.zzll r2, com.google.android.gms.measurement.internal.zzlh r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zze = r2
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzli.<init>(com.google.android.gms.measurement.internal.zzll, com.google.android.gms.measurement.internal.zzlh):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static final long zzb(com.google.android.gms.internal.measurement.zzfs r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = r4.zzd()
            r2 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 / r2
            r2 = 60
            long r0 = r0 / r2
            long r0 = r0 / r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzli.zzb(com.google.android.gms.internal.measurement.zzfs):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final boolean zza(long r8, com.google.android.gms.internal.measurement.zzfs r10) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r10)
            java.util.List r0 = r7.zzc
            if (r0 != 0) goto L13
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r7.zzc = r0
        L13:
            java.util.List r0 = r7.zzb
            if (r0 != 0) goto L1e
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r7.zzb = r0
        L1e:
            java.util.List r0 = r7.zzc
            boolean r0 = r0.isEmpty()
            r1 = 0
            if (r0 != 0) goto L3d
            java.util.List r0 = r7.zzc
            java.lang.Object r0 = r0.get(r1)
            com.google.android.gms.internal.measurement.zzfs r0 = (com.google.android.gms.internal.measurement.zzfs) r0
            long r2 = zzb(r0)
            long r4 = zzb(r10)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L3c
            goto L3d
        L3c:
            return r1
        L3d:
            long r2 = r7.zzd
            int r0 = r10.zzbz()
            long r4 = (long) r0
            long r2 = r2 + r4
            com.google.android.gms.measurement.internal.zzll r0 = r7.zze
            r0.zzg()
            com.google.android.gms.measurement.internal.zzem r0 = com.google.android.gms.measurement.internal.zzen.zzh
            r4 = 0
            java.lang.Object r0 = r0.zza(r4)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = java.lang.Math.max(r1, r0)
            long r5 = (long) r0
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r0 < 0) goto L61
            return r1
        L61:
            r7.zzd = r2
            java.util.List r0 = r7.zzc
            r0.add(r10)
            java.util.List r10 = r7.zzb
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            r10.add(r8)
            java.util.List r8 = r7.zzc
            int r8 = r8.size()
            com.google.android.gms.measurement.internal.zzll r9 = r7.zze
            r9.zzg()
            com.google.android.gms.measurement.internal.zzem r9 = com.google.android.gms.measurement.internal.zzen.zzi
            java.lang.Object r9 = r9.zza(r4)
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r9 = r9.intValue()
            r10 = 1
            int r9 = java.lang.Math.max(r10, r9)
            if (r8 < r9) goto L90
            return r1
        L90:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzli.zza(long, com.google.android.gms.internal.measurement.zzfs):boolean");
    }
}
