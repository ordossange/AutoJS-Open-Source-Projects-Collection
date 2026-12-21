package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzv extends zzai {
    private final zzz zza;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zzv(com.google.android.gms.internal.measurement.zzz r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "internal.registerCallback"
            r1.<init>(r0)
            r1.zza = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzv.<init>(com.google.android.gms.internal.measurement.zzz):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.internal.measurement.zzai
    public final com.google.android.gms.internal.measurement.zzap zza(com.google.android.gms.internal.measurement.zzg r5, java.util.List r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r4.zzd
            r1 = 3
            com.google.android.gms.internal.measurement.zzh.zzh(r0, r1, r6)
            r0 = 0
            java.lang.Object r0 = r6.get(r0)
            com.google.android.gms.internal.measurement.zzap r0 = (com.google.android.gms.internal.measurement.zzap) r0
            com.google.android.gms.internal.measurement.zzap r0 = r5.zzb(r0)
            java.lang.String r0 = r0.zzi()
            r1 = 1
            java.lang.Object r1 = r6.get(r1)
            com.google.android.gms.internal.measurement.zzap r1 = (com.google.android.gms.internal.measurement.zzap) r1
            com.google.android.gms.internal.measurement.zzap r1 = r5.zzb(r1)
            boolean r2 = r1 instanceof com.google.android.gms.internal.measurement.zzao
            if (r2 == 0) goto L7f
            r2 = 2
            java.lang.Object r6 = r6.get(r2)
            com.google.android.gms.internal.measurement.zzap r6 = (com.google.android.gms.internal.measurement.zzap) r6
            com.google.android.gms.internal.measurement.zzap r5 = r5.zzb(r6)
            boolean r6 = r5 instanceof com.google.android.gms.internal.measurement.zzam
            if (r6 == 0) goto L77
            com.google.android.gms.internal.measurement.zzam r5 = (com.google.android.gms.internal.measurement.zzam) r5
            java.lang.String r6 = "type"
            boolean r2 = r5.zzt(r6)
            if (r2 == 0) goto L6f
            com.google.android.gms.internal.measurement.zzap r6 = r5.zzf(r6)
            java.lang.String r6 = r6.zzi()
            java.lang.String r2 = "priority"
            boolean r3 = r5.zzt(r2)
            if (r3 == 0) goto L63
            com.google.android.gms.internal.measurement.zzap r5 = r5.zzf(r2)
            java.lang.Double r5 = r5.zzh()
            double r2 = r5.doubleValue()
            int r5 = com.google.android.gms.internal.measurement.zzh.zzb(r2)
            goto L65
        L63:
            r5 = 1000(0x3e8, float:1.401E-42)
        L65:
            com.google.android.gms.internal.measurement.zzz r2 = r4.zza
            com.google.android.gms.internal.measurement.zzao r1 = (com.google.android.gms.internal.measurement.zzao) r1
            r2.zza(r0, r5, r1, r6)
            com.google.android.gms.internal.measurement.zzap r5 = com.google.android.gms.internal.measurement.zzap.zzf
            return r5
        L6f:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Undefined rule type"
            r5.<init>(r6)
            throw r5
        L77:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Invalid callback params"
            r5.<init>(r6)
            throw r5
        L7f:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Invalid callback type"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzv.zza(com.google.android.gms.internal.measurement.zzg, java.util.List):com.google.android.gms.internal.measurement.zzap");
    }
}
