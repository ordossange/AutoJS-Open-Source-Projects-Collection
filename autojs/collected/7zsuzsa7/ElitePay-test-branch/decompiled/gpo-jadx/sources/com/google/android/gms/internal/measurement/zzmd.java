package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzmd implements Iterator {
    final /* synthetic */ zzmh zza;
    private int zzb;
    private boolean zzc;
    private Iterator zzd;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* synthetic */ zzmd(com.google.android.gms.internal.measurement.zzmh r2, com.google.android.gms.internal.measurement.zzmc r3) {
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
            r2 = -1
            r1.zzb = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzmd.<init>(com.google.android.gms.internal.measurement.zzmh, com.google.android.gms.internal.measurement.zzmc):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final java.util.Iterator zza() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Iterator r0 = r1.zzd
            if (r0 != 0) goto L19
            com.google.android.gms.internal.measurement.zzmh r0 = r1.zza
            java.util.Map r0 = com.google.android.gms.internal.measurement.zzmh.zzh(r0)
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
            r1.zzd = r0
        L19:
            java.util.Iterator r0 = r1.zzd
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzmd.zza():java.util.Iterator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.zzb
            r1 = 1
            int r0 = r0 + r1
            com.google.android.gms.internal.measurement.zzmh r2 = r3.zza
            java.util.List r2 = com.google.android.gms.internal.measurement.zzmh.zzf(r2)
            int r2 = r2.size()
            if (r0 < r2) goto L2f
            com.google.android.gms.internal.measurement.zzmh r0 = r3.zza
            java.util.Map r0 = com.google.android.gms.internal.measurement.zzmh.zzh(r0)
            boolean r0 = r0.isEmpty()
            r2 = 0
            if (r0 != 0) goto L2e
            java.util.Iterator r0 = r3.zza()
            boolean r0 = r0.hasNext()
            if (r0 == 0) goto L2d
            goto L2f
        L2d:
            return r2
        L2e:
            r1 = r2
        L2f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzmd.hasNext():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ java.lang.Object next() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r2.zzc = r0
            int r1 = r2.zzb
            int r1 = r1 + r0
            r2.zzb = r1
            com.google.android.gms.internal.measurement.zzmh r0 = r2.zza
            java.util.List r0 = com.google.android.gms.internal.measurement.zzmh.zzf(r0)
            int r0 = r0.size()
            if (r1 >= r0) goto L28
            com.google.android.gms.internal.measurement.zzmh r0 = r2.zza
            java.util.List r0 = com.google.android.gms.internal.measurement.zzmh.zzf(r0)
            int r1 = r2.zzb
            java.lang.Object r0 = r0.get(r1)
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            goto L32
        L28:
            java.util.Iterator r0 = r2.zza()
            java.lang.Object r0 = r0.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
        L32:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzmd.next():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.Iterator
    public final void remove() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.zzc
            if (r0 == 0) goto L33
            r0 = 0
            r3.zzc = r0
            com.google.android.gms.internal.measurement.zzmh r0 = r3.zza
            com.google.android.gms.internal.measurement.zzmh.zzi(r0)
            int r0 = r3.zzb
            com.google.android.gms.internal.measurement.zzmh r1 = r3.zza
            java.util.List r1 = com.google.android.gms.internal.measurement.zzmh.zzf(r1)
            int r1 = r1.size()
            if (r0 >= r1) goto L2b
            com.google.android.gms.internal.measurement.zzmh r0 = r3.zza
            int r1 = r3.zzb
            int r2 = r1 + (-1)
            r3.zzb = r2
            com.google.android.gms.internal.measurement.zzmh.zzd(r0, r1)
            return
        L2b:
            java.util.Iterator r0 = r3.zza()
            r0.remove()
            return
        L33:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "remove() was called before next()"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzmd.remove():void");
    }
}
