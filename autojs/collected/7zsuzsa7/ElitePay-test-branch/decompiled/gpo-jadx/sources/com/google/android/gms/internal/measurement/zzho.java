package com.google.android.gms.internal.measurement;

import androidx.collection.ArrayMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzho {
    private static final ArrayMap zza;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.collection.ArrayMap r0 = new androidx.collection.ArrayMap
            r0.<init>()
            com.google.android.gms.internal.measurement.zzho.zza = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzho.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static synchronized android.net.Uri zza(java.lang.String r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.google.android.gms.internal.measurement.zzho> r4 = com.google.android.gms.internal.measurement.zzho.class
            monitor-enter(r4)
            java.lang.String r0 = "com.google.android.gms.measurement"
            androidx.collection.ArrayMap r1 = com.google.android.gms.internal.measurement.zzho.zza     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r2 = r1.get(r0)     // Catch: java.lang.Throwable -> L2d
            android.net.Uri r2 = (android.net.Uri) r2     // Catch: java.lang.Throwable -> L2d
            if (r2 != 0) goto L2b
            java.lang.String r2 = "content://com.google.android.gms.phenotype/"
            java.lang.String r3 = android.net.Uri.encode(r0)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r2 = r2.concat(r3)     // Catch: java.lang.Throwable -> L2d
            android.net.Uri r2 = android.net.Uri.parse(r2)     // Catch: java.lang.Throwable -> L2d
            r1.put(r0, r2)     // Catch: java.lang.Throwable -> L2d
            monitor-exit(r4)
            return r2
        L2b:
            monitor-exit(r4)
            return r2
        L2d:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2d
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzho.zza(java.lang.String):android.net.Uri");
    }
}
