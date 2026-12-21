package com.google.android.gms.internal.measurement;

import java.util.TreeMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzz {
    final TreeMap zza;
    final TreeMap zzb;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zzz() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.util.TreeMap r0 = new java.util.TreeMap
            r0.<init>()
            r1.zza = r0
            java.util.TreeMap r0 = new java.util.TreeMap
            r0.<init>()
            r1.zzb = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzz.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static final int zzc(com.google.android.gms.internal.measurement.zzg r1, com.google.android.gms.internal.measurement.zzao r2, com.google.android.gms.internal.measurement.zzap r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r3 = java.util.Collections.singletonList(r3)
            com.google.android.gms.internal.measurement.zzap r1 = r2.zza(r1, r3)
            boolean r2 = r1 instanceof com.google.android.gms.internal.measurement.zzah
            if (r2 == 0) goto L1e
            java.lang.Double r1 = r1.zzh()
            double r1 = r1.doubleValue()
            int r1 = com.google.android.gms.internal.measurement.zzh.zzb(r1)
            return r1
        L1e:
            r1 = -1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzz.zzc(com.google.android.gms.internal.measurement.zzg, com.google.android.gms.internal.measurement.zzao, com.google.android.gms.internal.measurement.zzap):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zza(java.lang.String r2, int r3, com.google.android.gms.internal.measurement.zzao r4, java.lang.String r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r2 = "create"
            boolean r2 = r2.equals(r5)
            if (r2 == 0) goto L10
            java.util.TreeMap r2 = r1.zzb
            goto L1a
        L10:
            java.lang.String r2 = "edit"
            boolean r2 = r2.equals(r5)
            if (r2 == 0) goto L38
            java.util.TreeMap r2 = r1.zza
        L1a:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
            boolean r5 = r2.containsKey(r5)
            if (r5 == 0) goto L30
            java.lang.Object r3 = r2.lastKey()
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            int r3 = r3 + 1
        L30:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.put(r3, r4)
            return
        L38:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Unknown callback type: "
            java.lang.String r4 = java.lang.String.valueOf(r5)
            java.lang.String r3 = r3.concat(r4)
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzz.zza(java.lang.String, int, com.google.android.gms.internal.measurement.zzao, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zzb(com.google.android.gms.internal.measurement.zzg r6, com.google.android.gms.internal.measurement.zzab r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.internal.measurement.zzl r0 = new com.google.android.gms.internal.measurement.zzl
            r0.<init>(r7)
            java.util.TreeMap r1 = r5.zza
            java.util.Set r1 = r1.keySet()
            java.util.Iterator r1 = r1.iterator()
        L14:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L3e
            java.lang.Object r2 = r1.next()
            java.lang.Integer r2 = (java.lang.Integer) r2
            com.google.android.gms.internal.measurement.zzaa r3 = r7.zzb()
            com.google.android.gms.internal.measurement.zzaa r3 = r3.zzb()
            java.util.TreeMap r4 = r5.zza
            java.lang.Object r2 = r4.get(r2)
            com.google.android.gms.internal.measurement.zzao r2 = (com.google.android.gms.internal.measurement.zzao) r2
            int r2 = zzc(r6, r2, r0)
            r4 = 2
            if (r2 == r4) goto L3a
            r4 = -1
            if (r2 != r4) goto L14
        L3a:
            r7.zzf(r3)
            goto L14
        L3e:
            java.util.TreeMap r7 = r5.zzb
            java.util.Set r7 = r7.keySet()
            java.util.Iterator r7 = r7.iterator()
        L48:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L60
            java.lang.Object r1 = r7.next()
            java.lang.Integer r1 = (java.lang.Integer) r1
            java.util.TreeMap r2 = r5.zzb
            java.lang.Object r1 = r2.get(r1)
            com.google.android.gms.internal.measurement.zzao r1 = (com.google.android.gms.internal.measurement.zzao) r1
            zzc(r6, r1, r0)
            goto L48
        L60:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzz.zzb(com.google.android.gms.internal.measurement.zzg, com.google.android.gms.internal.measurement.zzab):void");
    }
}
