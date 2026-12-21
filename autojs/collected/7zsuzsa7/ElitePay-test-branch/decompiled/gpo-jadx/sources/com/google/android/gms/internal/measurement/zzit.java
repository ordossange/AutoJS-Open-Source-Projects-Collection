package com.google.android.gms.internal.measurement;

import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzit implements Comparator {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzit() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzit.<init>():void");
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
    public final /* synthetic */ int compare(java.lang.Object r5, java.lang.Object r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.internal.measurement.zzjb r5 = (com.google.android.gms.internal.measurement.zzjb) r5
            com.google.android.gms.internal.measurement.zzjb r6 = (com.google.android.gms.internal.measurement.zzjb) r6
            com.google.android.gms.internal.measurement.zzis r0 = new com.google.android.gms.internal.measurement.zzis
            r0.<init>(r5)
            com.google.android.gms.internal.measurement.zzis r1 = new com.google.android.gms.internal.measurement.zzis
            r1.<init>(r6)
        L13:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L3a
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L3a
            byte r2 = r0.zza()
            r2 = r2 & 255(0xff, float:3.57E-43)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            byte r3 = r1.zza()
            r3 = r3 & 255(0xff, float:3.57E-43)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r2 = r2.compareTo(r3)
            if (r2 == 0) goto L13
            goto L4e
        L3a:
            int r5 = r5.zzd()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            int r6 = r6.zzd()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            int r2 = r5.compareTo(r6)
        L4e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzit.compare(java.lang.Object, java.lang.Object):int");
    }
}
