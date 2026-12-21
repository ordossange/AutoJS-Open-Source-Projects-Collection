package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.database.ContentObserver;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzhm implements zzhj {
    private static zzhm zza;

    @Nullable
    private final Context zzb;

    @Nullable
    private final ContentObserver zzc;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private zzhm() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = 0
            r1.zzb = r0
            r1.zzc = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzhm.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private zzhm(android.content.Context r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>()
            r3.zzb = r4
            com.google.android.gms.internal.measurement.zzhl r0 = new com.google.android.gms.internal.measurement.zzhl
            r1 = 0
            r0.<init>(r3, r1)
            r3.zzc = r0
            android.content.ContentResolver r4 = r4.getContentResolver()
            android.net.Uri r1 = com.google.android.gms.internal.measurement.zzgz.zza
            r2 = 1
            r4.registerContentObserver(r1, r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzhm.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static com.google.android.gms.internal.measurement.zzhm zza(android.content.Context r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.google.android.gms.internal.measurement.zzhm> r0 = com.google.android.gms.internal.measurement.zzhm.class
            monitor-enter(r0)
            com.google.android.gms.internal.measurement.zzhm r1 = com.google.android.gms.internal.measurement.zzhm.zza     // Catch: java.lang.Throwable -> L25
            if (r1 != 0) goto L21
            java.lang.String r1 = "com.google.android.providers.gsf.permission.READ_GSERVICES"
            int r1 = androidx.core.content.PermissionChecker.checkSelfPermission(r2, r1)     // Catch: java.lang.Throwable -> L25
            if (r1 != 0) goto L1a
            com.google.android.gms.internal.measurement.zzhm r1 = new com.google.android.gms.internal.measurement.zzhm     // Catch: java.lang.Throwable -> L25
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L25
            goto L1f
        L1a:
            com.google.android.gms.internal.measurement.zzhm r1 = new com.google.android.gms.internal.measurement.zzhm     // Catch: java.lang.Throwable -> L25
            r1.<init>()     // Catch: java.lang.Throwable -> L25
        L1f:
            com.google.android.gms.internal.measurement.zzhm.zza = r1     // Catch: java.lang.Throwable -> L25
        L21:
            com.google.android.gms.internal.measurement.zzhm r2 = com.google.android.gms.internal.measurement.zzhm.zza     // Catch: java.lang.Throwable -> L25
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L25
            return r2
        L25:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L25
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzhm.zza(android.content.Context):com.google.android.gms.internal.measurement.zzhm");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static synchronized void zze() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.google.android.gms.internal.measurement.zzhm> r0 = com.google.android.gms.internal.measurement.zzhm.class
            monitor-enter(r0)
            com.google.android.gms.internal.measurement.zzhm r1 = com.google.android.gms.internal.measurement.zzhm.zza     // Catch: java.lang.Throwable -> L24
            if (r1 == 0) goto L1f
            android.content.Context r2 = r1.zzb     // Catch: java.lang.Throwable -> L24
            if (r2 == 0) goto L1f
            android.database.ContentObserver r1 = r1.zzc     // Catch: java.lang.Throwable -> L24
            if (r1 == 0) goto L1f
            android.content.ContentResolver r1 = r2.getContentResolver()     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.internal.measurement.zzhm r2 = com.google.android.gms.internal.measurement.zzhm.zza     // Catch: java.lang.Throwable -> L24
            android.database.ContentObserver r2 = r2.zzc     // Catch: java.lang.Throwable -> L24
            r1.unregisterContentObserver(r2)     // Catch: java.lang.Throwable -> L24
        L1f:
            r1 = 0
            com.google.android.gms.internal.measurement.zzhm.zza = r1     // Catch: java.lang.Throwable -> L24
            monitor-exit(r0)
            return
        L24:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L24
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzhm.zze():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.internal.measurement.zzhj
    @javax.annotation.Nullable
    public final /* bridge */ /* synthetic */ java.lang.Object zzb(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r2 = r1.zzc(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzhm.zzb(java.lang.String):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @javax.annotation.Nullable
    public final java.lang.String zzc(java.lang.String r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r3.zzb
            r1 = 0
            if (r0 != 0) goto Lb
            return r1
        Lb:
            com.google.android.gms.internal.measurement.zzhk r0 = new com.google.android.gms.internal.measurement.zzhk     // Catch: java.lang.NullPointerException -> L17 java.lang.SecurityException -> L19 java.lang.IllegalStateException -> L1b
            r0.<init>(r3, r4)     // Catch: java.lang.NullPointerException -> L17 java.lang.SecurityException -> L19 java.lang.IllegalStateException -> L1b
            java.lang.Object r0 = com.google.android.gms.internal.measurement.zzhh.zza(r0)     // Catch: java.lang.NullPointerException -> L17 java.lang.SecurityException -> L19 java.lang.IllegalStateException -> L1b
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.NullPointerException -> L17 java.lang.SecurityException -> L19 java.lang.IllegalStateException -> L1b
            return r0
        L17:
            r0 = move-exception
            goto L1c
        L19:
            r0 = move-exception
            goto L1c
        L1b:
            r0 = move-exception
        L1c:
            java.lang.String r2 = "Unable to read GServices for: "
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r4 = r2.concat(r4)
            java.lang.String r2 = "GservicesLoader"
            android.util.Log.e(r2, r4, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzhm.zzc(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final /* synthetic */ java.lang.String zzd(java.lang.String r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r2.zzb
            android.content.ContentResolver r0 = r0.getContentResolver()
            r1 = 0
            java.lang.String r3 = com.google.android.gms.internal.measurement.zzgz.zza(r0, r3, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzhm.zzd(java.lang.String):java.lang.String");
    }
}
