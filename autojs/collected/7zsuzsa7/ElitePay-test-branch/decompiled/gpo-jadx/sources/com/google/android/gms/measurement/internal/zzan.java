package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzan {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void zza(com.google.android.gms.measurement.internal.zzfa r15, android.database.sqlite.SQLiteDatabase r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String[] r20) throws android.database.sqlite.SQLiteException {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzan.zza(com.google.android.gms.measurement.internal.zzfa, android.database.sqlite.SQLiteDatabase, java.lang.String, java.lang.String, java.lang.String, java.lang.String[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void zzb(com.google.android.gms.measurement.internal.zzfa r3, android.database.sqlite.SQLiteDatabase r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L4f
            java.io.File r0 = new java.io.File
            java.lang.String r4 = r4.getPath()
            r0.<init>(r4)
            r4 = 0
            boolean r1 = r0.setReadable(r4, r4)
            if (r1 != 0) goto L20
            com.google.android.gms.measurement.internal.zzey r1 = r3.zzk()
            java.lang.String r2 = "Failed to turn off database read permission"
            r1.zza(r2)
        L20:
            boolean r4 = r0.setWritable(r4, r4)
            if (r4 != 0) goto L2f
            com.google.android.gms.measurement.internal.zzey r4 = r3.zzk()
            java.lang.String r1 = "Failed to turn off database write permission"
            r4.zza(r1)
        L2f:
            r4 = 1
            boolean r1 = r0.setReadable(r4, r4)
            if (r1 != 0) goto L3f
            com.google.android.gms.measurement.internal.zzey r1 = r3.zzk()
            java.lang.String r2 = "Failed to turn on database read permission for owner"
            r1.zza(r2)
        L3f:
            boolean r4 = r0.setWritable(r4, r4)
            if (r4 != 0) goto L4e
            com.google.android.gms.measurement.internal.zzey r3 = r3.zzk()
            java.lang.String r4 = "Failed to turn on database write permission for owner"
            r3.zza(r4)
        L4e:
            return
        L4f:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Monitor must not be null"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzan.zzb(com.google.android.gms.measurement.internal.zzfa, android.database.sqlite.SQLiteDatabase):void");
    }
}
