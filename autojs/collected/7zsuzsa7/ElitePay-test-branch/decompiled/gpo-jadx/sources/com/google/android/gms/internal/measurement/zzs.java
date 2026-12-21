package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzs extends zzai {
    final boolean zza;
    final boolean zzb;
    final /* synthetic */ zzt zzc;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zzs(com.google.android.gms.internal.measurement.zzt r2, boolean r3, boolean r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zzc = r2
            java.lang.String r2 = "log"
            r1.<init>(r2)
            r1.zza = r3
            r1.zzb = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzs.<init>(com.google.android.gms.internal.measurement.zzt, boolean, boolean):void");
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
    public final com.google.android.gms.internal.measurement.zzap zza(com.google.android.gms.internal.measurement.zzg r12, java.util.List r13) {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "log"
            r1 = 1
            com.google.android.gms.internal.measurement.zzh.zzi(r0, r1, r13)
            int r0 = r13.size()
            r2 = 0
            if (r0 != r1) goto L35
            com.google.android.gms.internal.measurement.zzt r0 = r11.zzc
            com.google.android.gms.internal.measurement.zzr r3 = com.google.android.gms.internal.measurement.zzt.zzb(r0)
            java.lang.Object r13 = r13.get(r2)
            com.google.android.gms.internal.measurement.zzap r13 = (com.google.android.gms.internal.measurement.zzap) r13
            com.google.android.gms.internal.measurement.zzap r12 = r12.zzb(r13)
            java.lang.String r5 = r12.zzi()
            java.util.List r6 = java.util.Collections.emptyList()
            boolean r7 = r11.zza
            boolean r8 = r11.zzb
            r4 = 3
            r3.zza(r4, r5, r6, r7, r8)
            com.google.android.gms.internal.measurement.zzap r12 = com.google.android.gms.internal.measurement.zzs.zzf
            return r12
        L35:
            java.lang.Object r0 = r13.get(r2)
            com.google.android.gms.internal.measurement.zzap r0 = (com.google.android.gms.internal.measurement.zzap) r0
            com.google.android.gms.internal.measurement.zzap r0 = r12.zzb(r0)
            java.lang.Double r0 = r0.zzh()
            double r2 = r0.doubleValue()
            int r0 = com.google.android.gms.internal.measurement.zzh.zzb(r2)
            r2 = 5
            r3 = 2
            if (r0 == r3) goto L5e
            r4 = 3
            if (r0 == r4) goto L5c
            if (r0 == r2) goto L5a
            r5 = 6
            if (r0 == r5) goto L58
            goto L5f
        L58:
            r6 = r3
            goto L60
        L5a:
            r6 = r2
            goto L60
        L5c:
            r6 = r1
            goto L60
        L5e:
            r4 = 4
        L5f:
            r6 = r4
        L60:
            java.lang.Object r0 = r13.get(r1)
            com.google.android.gms.internal.measurement.zzap r0 = (com.google.android.gms.internal.measurement.zzap) r0
            com.google.android.gms.internal.measurement.zzap r0 = r12.zzb(r0)
            java.lang.String r7 = r0.zzi()
            int r0 = r13.size()
            if (r0 != r3) goto L88
            com.google.android.gms.internal.measurement.zzt r12 = r11.zzc
            com.google.android.gms.internal.measurement.zzr r5 = com.google.android.gms.internal.measurement.zzt.zzb(r12)
            java.util.List r8 = java.util.Collections.emptyList()
            boolean r9 = r11.zza
            boolean r10 = r11.zzb
            r5.zza(r6, r7, r8, r9, r10)
            com.google.android.gms.internal.measurement.zzap r12 = com.google.android.gms.internal.measurement.zzs.zzf
            return r12
        L88:
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
        L8d:
            int r0 = r13.size()
            int r0 = java.lang.Math.min(r0, r2)
            if (r3 >= r0) goto Lab
            java.lang.Object r0 = r13.get(r3)
            com.google.android.gms.internal.measurement.zzap r0 = (com.google.android.gms.internal.measurement.zzap) r0
            com.google.android.gms.internal.measurement.zzap r0 = r12.zzb(r0)
            java.lang.String r0 = r0.zzi()
            r8.add(r0)
            int r3 = r3 + 1
            goto L8d
        Lab:
            com.google.android.gms.internal.measurement.zzt r12 = r11.zzc
            com.google.android.gms.internal.measurement.zzr r5 = com.google.android.gms.internal.measurement.zzt.zzb(r12)
            boolean r9 = r11.zza
            boolean r10 = r11.zzb
            r5.zza(r6, r7, r8, r9, r10)
            com.google.android.gms.internal.measurement.zzap r12 = com.google.android.gms.internal.measurement.zzs.zzf
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzs.zza(com.google.android.gms.internal.measurement.zzg, java.util.List):com.google.android.gms.internal.measurement.zzap");
    }
}
