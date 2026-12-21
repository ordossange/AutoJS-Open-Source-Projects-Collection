package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzao extends zzai implements zzal {
    protected final List zza;
    protected final List zzb;
    protected zzg zzc;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private zzao(com.google.android.gms.internal.measurement.zzao r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r3.zzd
            r2.<init>(r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List r1 = r3.zza
            int r1 = r1.size()
            r0.<init>(r1)
            r2.zza = r0
            java.util.List r1 = r3.zza
            r0.addAll(r1)
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List r1 = r3.zzb
            int r1 = r1.size()
            r0.<init>(r1)
            r2.zzb = r0
            java.util.List r1 = r3.zzb
            r0.addAll(r1)
            com.google.android.gms.internal.measurement.zzg r3 = r3.zzc
            r2.zzc = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzao.<init>(com.google.android.gms.internal.measurement.zzao):void");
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
            com.google.android.gms.internal.measurement.zzg r0 = r4.zzc
            com.google.android.gms.internal.measurement.zzg r0 = r0.zza()
            r1 = 0
        Lc:
            java.util.List r2 = r4.zza
            int r2 = r2.size()
            if (r1 >= r2) goto L40
            int r2 = r6.size()
            if (r1 >= r2) goto L30
            java.util.List r2 = r4.zza
            java.lang.Object r2 = r2.get(r1)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r6.get(r1)
            com.google.android.gms.internal.measurement.zzap r3 = (com.google.android.gms.internal.measurement.zzap) r3
            com.google.android.gms.internal.measurement.zzap r3 = r5.zzb(r3)
            r0.zze(r2, r3)
            goto L3d
        L30:
            java.util.List r2 = r4.zza
            java.lang.Object r2 = r2.get(r1)
            java.lang.String r2 = (java.lang.String) r2
            com.google.android.gms.internal.measurement.zzap r3 = com.google.android.gms.internal.measurement.zzao.zzf
            r0.zze(r2, r3)
        L3d:
            int r1 = r1 + 1
            goto Lc
        L40:
            java.util.List r5 = r4.zzb
            java.util.Iterator r5 = r5.iterator()
        L46:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L69
            java.lang.Object r6 = r5.next()
            com.google.android.gms.internal.measurement.zzap r6 = (com.google.android.gms.internal.measurement.zzap) r6
            com.google.android.gms.internal.measurement.zzap r1 = r0.zzb(r6)
            boolean r2 = r1 instanceof com.google.android.gms.internal.measurement.zzaq
            if (r2 == 0) goto L5e
            com.google.android.gms.internal.measurement.zzap r1 = r0.zzb(r6)
        L5e:
            boolean r6 = r1 instanceof com.google.android.gms.internal.measurement.zzag
            if (r6 == 0) goto L46
            com.google.android.gms.internal.measurement.zzag r1 = (com.google.android.gms.internal.measurement.zzag) r1
            com.google.android.gms.internal.measurement.zzap r5 = r1.zzb()
            return r5
        L69:
            com.google.android.gms.internal.measurement.zzap r5 = com.google.android.gms.internal.measurement.zzap.zzf
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzao.zza(com.google.android.gms.internal.measurement.zzg, java.util.List):com.google.android.gms.internal.measurement.zzap");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.internal.measurement.zzai, com.google.android.gms.internal.measurement.zzap
    public final com.google.android.gms.internal.measurement.zzap zzd() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.internal.measurement.zzao r0 = new com.google.android.gms.internal.measurement.zzao
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzao.zzd():com.google.android.gms.internal.measurement.zzap");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zzao(java.lang.String r2, java.util.List r3, java.util.List r4, com.google.android.gms.internal.measurement.zzg r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.zza = r2
            r1.zzc = r5
            boolean r2 = r3.isEmpty()
            if (r2 != 0) goto L31
            java.util.Iterator r2 = r3.iterator()
        L1b:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L31
            java.lang.Object r3 = r2.next()
            com.google.android.gms.internal.measurement.zzap r3 = (com.google.android.gms.internal.measurement.zzap) r3
            java.util.List r5 = r1.zza
            java.lang.String r3 = r3.zzi()
            r5.add(r3)
            goto L1b
        L31:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>(r4)
            r1.zzb = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzao.<init>(java.lang.String, java.util.List, java.util.List, com.google.android.gms.internal.measurement.zzg):void");
    }
}
