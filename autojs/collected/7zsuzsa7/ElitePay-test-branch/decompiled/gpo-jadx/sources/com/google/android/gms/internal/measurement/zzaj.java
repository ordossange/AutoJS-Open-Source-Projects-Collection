package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zzaj {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.android.gms.internal.measurement.zzap zza(com.google.android.gms.internal.measurement.zzal r2, com.google.android.gms.internal.measurement.zzap r3, com.google.android.gms.internal.measurement.zzg r4, java.util.List r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r3.zzi()
            boolean r0 = r2.zzt(r0)
            if (r0 == 0) goto L36
            java.lang.String r0 = r3.zzi()
            com.google.android.gms.internal.measurement.zzap r2 = r2.zzf(r0)
            boolean r0 = r2 instanceof com.google.android.gms.internal.measurement.zzai
            if (r0 == 0) goto L22
            com.google.android.gms.internal.measurement.zzai r2 = (com.google.android.gms.internal.measurement.zzai) r2
            com.google.android.gms.internal.measurement.zzap r2 = r2.zza(r4, r5)
            return r2
        L22:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.zzi()
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = "%s is not a function"
            java.lang.String r3 = java.lang.String.format(r4, r3)
            r2.<init>(r3)
            throw r2
        L36:
            java.lang.String r0 = r3.zzi()
            java.lang.String r1 = "hasOwnProperty"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L61
            r3 = 1
            com.google.android.gms.internal.measurement.zzh.zzh(r1, r3, r5)
            r3 = 0
            java.lang.Object r3 = r5.get(r3)
            com.google.android.gms.internal.measurement.zzap r3 = (com.google.android.gms.internal.measurement.zzap) r3
            com.google.android.gms.internal.measurement.zzap r3 = r4.zzb(r3)
            java.lang.String r3 = r3.zzi()
            boolean r2 = r2.zzt(r3)
            if (r2 == 0) goto L5e
            com.google.android.gms.internal.measurement.zzap r2 = com.google.android.gms.internal.measurement.zzap.zzk
            return r2
        L5e:
            com.google.android.gms.internal.measurement.zzap r2 = com.google.android.gms.internal.measurement.zzap.zzl
            return r2
        L61:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.zzi()
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = "Object has no function %s"
            java.lang.String r3 = java.lang.String.format(r4, r3)
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzaj.zza(com.google.android.gms.internal.measurement.zzal, com.google.android.gms.internal.measurement.zzap, com.google.android.gms.internal.measurement.zzg, java.util.List):com.google.android.gms.internal.measurement.zzap");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.util.Iterator zzb(java.util.Map r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Set r1 = r1.keySet()
            java.util.Iterator r1 = r1.iterator()
            com.google.android.gms.internal.measurement.zzak r0 = new com.google.android.gms.internal.measurement.zzak
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzaj.zzb(java.util.Map):java.util.Iterator");
    }
}
