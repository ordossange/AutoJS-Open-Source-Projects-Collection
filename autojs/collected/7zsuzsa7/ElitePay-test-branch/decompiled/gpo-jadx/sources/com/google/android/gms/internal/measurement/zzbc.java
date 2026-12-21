package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzbc extends zzaw {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected zzbc() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            java.util.List r0 = r2.zza
            com.google.android.gms.internal.measurement.zzbl r1 = com.google.android.gms.internal.measurement.zzbl.zzb
            r0.add(r1)
            java.util.List r0 = r2.zza
            com.google.android.gms.internal.measurement.zzbl r1 = com.google.android.gms.internal.measurement.zzbl.zzV
            r0.add(r1)
            java.util.List r0 = r2.zza
            com.google.android.gms.internal.measurement.zzbl r1 = com.google.android.gms.internal.measurement.zzbl.zzY
            r0.add(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzbc.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.internal.measurement.zzaw
    public final com.google.android.gms.internal.measurement.zzap zza(java.lang.String r6, com.google.android.gms.internal.measurement.zzg r7, java.util.List r8) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.internal.measurement.zzbl r0 = com.google.android.gms.internal.measurement.zzbl.zza
            com.google.android.gms.internal.measurement.zzbl r0 = com.google.android.gms.internal.measurement.zzh.zze(r6)
            int r0 = r0.ordinal()
            r1 = 2
            r2 = 0
            r3 = 1
            if (r0 == r3) goto L70
            r4 = 47
            if (r0 == r4) goto L4a
            r4 = 50
            if (r0 == r4) goto L21
            com.google.android.gms.internal.measurement.zzap r6 = super.zzb(r6)
            return r6
        L21:
            com.google.android.gms.internal.measurement.zzbl r6 = com.google.android.gms.internal.measurement.zzbl.zzY
            java.lang.String r6 = r6.name()
            com.google.android.gms.internal.measurement.zzh.zzh(r6, r1, r8)
            java.lang.Object r6 = r8.get(r2)
            com.google.android.gms.internal.measurement.zzap r6 = (com.google.android.gms.internal.measurement.zzap) r6
            com.google.android.gms.internal.measurement.zzap r6 = r7.zzb(r6)
            java.lang.Boolean r0 = r6.zzg()
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L3f
            return r6
        L3f:
            java.lang.Object r6 = r8.get(r3)
            com.google.android.gms.internal.measurement.zzap r6 = (com.google.android.gms.internal.measurement.zzap) r6
            com.google.android.gms.internal.measurement.zzap r6 = r7.zzb(r6)
            return r6
        L4a:
            com.google.android.gms.internal.measurement.zzbl r6 = com.google.android.gms.internal.measurement.zzbl.zzV
            java.lang.String r6 = r6.name()
            com.google.android.gms.internal.measurement.zzh.zzh(r6, r3, r8)
            java.lang.Object r6 = r8.get(r2)
            com.google.android.gms.internal.measurement.zzap r6 = (com.google.android.gms.internal.measurement.zzap) r6
            com.google.android.gms.internal.measurement.zzap r6 = r7.zzb(r6)
            com.google.android.gms.internal.measurement.zzaf r7 = new com.google.android.gms.internal.measurement.zzaf
            java.lang.Boolean r6 = r6.zzg()
            boolean r6 = r6.booleanValue()
            r6 = r6 ^ r3
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            r7.<init>(r6)
            return r7
        L70:
            com.google.android.gms.internal.measurement.zzbl r6 = com.google.android.gms.internal.measurement.zzbl.zzb
            java.lang.String r6 = r6.name()
            com.google.android.gms.internal.measurement.zzh.zzh(r6, r1, r8)
            java.lang.Object r6 = r8.get(r2)
            com.google.android.gms.internal.measurement.zzap r6 = (com.google.android.gms.internal.measurement.zzap) r6
            com.google.android.gms.internal.measurement.zzap r6 = r7.zzb(r6)
            java.lang.Boolean r0 = r6.zzg()
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L8e
            return r6
        L8e:
            java.lang.Object r6 = r8.get(r3)
            com.google.android.gms.internal.measurement.zzap r6 = (com.google.android.gms.internal.measurement.zzap) r6
            com.google.android.gms.internal.measurement.zzap r6 = r7.zzb(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzbc.zza(java.lang.String, com.google.android.gms.internal.measurement.zzg, java.util.List):com.google.android.gms.internal.measurement.zzap");
    }
}
