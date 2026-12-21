package com.google.android.gms.internal.measurement;

import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzba implements Comparator {
    final /* synthetic */ zzai zza;
    final /* synthetic */ zzg zzb;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzba(com.google.android.gms.internal.measurement.zzai r2, com.google.android.gms.internal.measurement.zzg r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zza = r2
            r1.zzb = r3
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzba.<init>(com.google.android.gms.internal.measurement.zzai, com.google.android.gms.internal.measurement.zzg):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(java.lang.Object r6, java.lang.Object r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.internal.measurement.zzap r6 = (com.google.android.gms.internal.measurement.zzap) r6
            com.google.android.gms.internal.measurement.zzap r7 = (com.google.android.gms.internal.measurement.zzap) r7
            com.google.android.gms.internal.measurement.zzai r0 = r5.zza
            com.google.android.gms.internal.measurement.zzg r1 = r5.zzb
            boolean r2 = r6 instanceof com.google.android.gms.internal.measurement.zzau
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L19
            boolean r6 = r7 instanceof com.google.android.gms.internal.measurement.zzau
            if (r6 != 0) goto L18
            goto L4a
        L18:
            return r4
        L19:
            boolean r2 = r7 instanceof com.google.android.gms.internal.measurement.zzau
            if (r2 == 0) goto L1f
            r3 = -1
            goto L4a
        L1f:
            if (r0 != 0) goto L2e
            java.lang.String r6 = r6.zzi()
            java.lang.String r7 = r7.zzi()
            int r3 = r6.compareTo(r7)
            goto L4a
        L2e:
            r2 = 2
            com.google.android.gms.internal.measurement.zzap[] r2 = new com.google.android.gms.internal.measurement.zzap[r2]
            r2[r4] = r6
            r2[r3] = r7
            java.util.List r6 = java.util.Arrays.asList(r2)
            com.google.android.gms.internal.measurement.zzap r6 = r0.zza(r1, r6)
            java.lang.Double r6 = r6.zzh()
            double r6 = r6.doubleValue()
            double r6 = com.google.android.gms.internal.measurement.zzh.zza(r6)
            int r3 = (int) r6
        L4a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzba.compare(java.lang.Object, java.lang.Object):int");
    }
}
