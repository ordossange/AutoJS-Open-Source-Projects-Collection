package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzhe implements zzhj {
    public static final String[] zza;
    private static final Map zzb;
    private final ContentResolver zzc;
    private final Uri zzd;
    private final ContentObserver zze;
    private final Object zzf;
    private volatile Map zzg;
    private final List zzh;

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
            com.google.android.gms.internal.measurement.zzhe.zzb = r0
            r0 = 2
            java.lang.String[] r0 = new java.lang.String[r0]
            r1 = 0
            java.lang.String r2 = "key"
            r0[r1] = r2
            r1 = 1
            java.lang.String r2 = "value"
            r0[r1] = r2
            com.google.android.gms.internal.measurement.zzhe.zza = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzhe.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private zzhe(android.content.ContentResolver r3, android.net.Uri r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            com.google.android.gms.internal.measurement.zzhd r0 = new com.google.android.gms.internal.measurement.zzhd
            r1 = 0
            r0.<init>(r2, r1)
            r2.zze = r0
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r2.zzf = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2.zzh = r1
            r3.getClass()
            r4.getClass()
            r2.zzc = r3
            r2.zzd = r4
            r1 = 0
            r3.registerContentObserver(r4, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzhe.<init>(android.content.ContentResolver, android.net.Uri):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.android.gms.internal.measurement.zzhe zza(android.content.ContentResolver r4, android.net.Uri r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.google.android.gms.internal.measurement.zzhe> r0 = com.google.android.gms.internal.measurement.zzhe.class
            monitor-enter(r0)
            java.util.Map r1 = com.google.android.gms.internal.measurement.zzhe.zzb     // Catch: java.lang.Throwable -> L1d
            java.lang.Object r2 = r1.get(r5)     // Catch: java.lang.Throwable -> L1d
            com.google.android.gms.internal.measurement.zzhe r2 = (com.google.android.gms.internal.measurement.zzhe) r2     // Catch: java.lang.Throwable -> L1d
            if (r2 != 0) goto L1b
            com.google.android.gms.internal.measurement.zzhe r3 = new com.google.android.gms.internal.measurement.zzhe     // Catch: java.lang.SecurityException -> L1b java.lang.Throwable -> L1d
            r3.<init>(r4, r5)     // Catch: java.lang.SecurityException -> L1b java.lang.Throwable -> L1d
            r1.put(r5, r3)     // Catch: java.lang.SecurityException -> L1a java.lang.Throwable -> L1d
        L1a:
            r2 = r3
        L1b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
            return r2
        L1d:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzhe.zza(android.content.ContentResolver, android.net.Uri):com.google.android.gms.internal.measurement.zzhe");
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
            java.lang.Class<com.google.android.gms.internal.measurement.zzhe> r0 = com.google.android.gms.internal.measurement.zzhe.class
            monitor-enter(r0)
            java.util.Map r1 = com.google.android.gms.internal.measurement.zzhe.zzb     // Catch: java.lang.Throwable -> L2d
            java.util.Collection r1 = r1.values()     // Catch: java.lang.Throwable -> L2d
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L2d
        L12:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L2d
            if (r2 == 0) goto L26
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L2d
            com.google.android.gms.internal.measurement.zzhe r2 = (com.google.android.gms.internal.measurement.zzhe) r2     // Catch: java.lang.Throwable -> L2d
            android.content.ContentResolver r3 = r2.zzc     // Catch: java.lang.Throwable -> L2d
            android.database.ContentObserver r2 = r2.zze     // Catch: java.lang.Throwable -> L2d
            r3.unregisterContentObserver(r2)     // Catch: java.lang.Throwable -> L2d
            goto L12
        L26:
            java.util.Map r1 = com.google.android.gms.internal.measurement.zzhe.zzb     // Catch: java.lang.Throwable -> L2d
            r1.clear()     // Catch: java.lang.Throwable -> L2d
            monitor-exit(r0)
            return
        L2d:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2d
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzhe.zze():void");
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
    public final /* bridge */ /* synthetic */ java.lang.Object zzb(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map r0 = r1.zzc()
            java.lang.Object r2 = r0.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzhe.zzb(java.lang.String):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final java.util.Map zzc() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map r0 = r4.zzg
            if (r0 != 0) goto L3d
            java.lang.Object r1 = r4.zzf
            monitor-enter(r1)
            java.util.Map r0 = r4.zzg     // Catch: java.lang.Throwable -> L3a
            if (r0 != 0) goto L38
            android.os.StrictMode$ThreadPolicy r0 = android.os.StrictMode.allowThreadDiskReads()     // Catch: java.lang.Throwable -> L3a
            com.google.android.gms.internal.measurement.zzhc r2 = new com.google.android.gms.internal.measurement.zzhc     // Catch: java.lang.Throwable -> L23 java.lang.Throwable -> L25
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L23 java.lang.Throwable -> L25
            java.lang.Object r2 = com.google.android.gms.internal.measurement.zzhh.zza(r2)     // Catch: java.lang.Throwable -> L23 java.lang.Throwable -> L25
            java.util.Map r2 = (java.util.Map) r2     // Catch: java.lang.Throwable -> L23 java.lang.Throwable -> L25
            android.os.StrictMode.setThreadPolicy(r0)     // Catch: java.lang.Throwable -> L3a
            goto L30
        L23:
            r2 = move-exception
            goto L34
        L25:
            java.lang.String r2 = "ConfigurationContentLoader"
            java.lang.String r3 = "PhenotypeFlag unable to load ContentProvider, using default values"
            android.util.Log.e(r2, r3)     // Catch: java.lang.Throwable -> L23
            android.os.StrictMode.setThreadPolicy(r0)     // Catch: java.lang.Throwable -> L3a
            r2 = 0
        L30:
            r4.zzg = r2     // Catch: java.lang.Throwable -> L3a
            r0 = r2
            goto L38
        L34:
            android.os.StrictMode.setThreadPolicy(r0)     // Catch: java.lang.Throwable -> L3a
            throw r2     // Catch: java.lang.Throwable -> L3a
        L38:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L3a
            goto L3d
        L3a:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L3a
            throw r0
        L3d:
            if (r0 == 0) goto L40
            return r0
        L40:
            java.util.Map r0 = java.util.Collections.emptyMap()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzhe.zzc():java.util.Map");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final /* synthetic */ java.util.Map zzd() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.ContentResolver r0 = r6.zzc
            android.net.Uri r1 = r6.zzd
            java.lang.String[] r2 = com.google.android.gms.internal.measurement.zzhe.zza
            r4 = 0
            r5 = 0
            r3 = 0
            android.database.Cursor r0 = r0.query(r1, r2, r3, r4, r5)
            if (r0 != 0) goto L19
            java.util.Map r0 = java.util.Collections.emptyMap()
            return r0
        L19:
            int r1 = r0.getCount()     // Catch: java.lang.Throwable -> L50
            if (r1 != 0) goto L27
            java.util.Map r1 = java.util.Collections.emptyMap()     // Catch: java.lang.Throwable -> L50
            r0.close()
            return r1
        L27:
            r2 = 256(0x100, float:3.59E-43)
            if (r1 > r2) goto L31
            androidx.collection.ArrayMap r2 = new androidx.collection.ArrayMap     // Catch: java.lang.Throwable -> L50
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L50
            goto L38
        L31:
            java.util.HashMap r2 = new java.util.HashMap     // Catch: java.lang.Throwable -> L50
            r3 = 1065353216(0x3f800000, float:1.0)
            r2.<init>(r1, r3)     // Catch: java.lang.Throwable -> L50
        L38:
            boolean r1 = r0.moveToNext()     // Catch: java.lang.Throwable -> L50
            if (r1 == 0) goto L4c
            r1 = 0
            java.lang.String r1 = r0.getString(r1)     // Catch: java.lang.Throwable -> L50
            r3 = 1
            java.lang.String r3 = r0.getString(r3)     // Catch: java.lang.Throwable -> L50
            r2.put(r1, r3)     // Catch: java.lang.Throwable -> L50
            goto L38
        L4c:
            r0.close()
            return r2
        L50:
            r1 = move-exception
            r0.close()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzhe.zzd():java.util.Map");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zzf() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r2.zzf
            monitor-enter(r0)
            r1 = 0
            r2.zzg = r1     // Catch: java.lang.Throwable -> L2b
            com.google.android.gms.internal.measurement.zzhy.zzd()     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2b
            monitor-enter(r2)
            java.util.List r0 = r2.zzh     // Catch: java.lang.Throwable -> L28
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L28
        L16:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L28
            if (r1 == 0) goto L26
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L28
            com.google.android.gms.internal.measurement.zzhf r1 = (com.google.android.gms.internal.measurement.zzhf) r1     // Catch: java.lang.Throwable -> L28
            r1.zza()     // Catch: java.lang.Throwable -> L28
            goto L16
        L26:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L28
            return
        L28:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L28
            throw r0
        L2b:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2b
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzhe.zzf():void");
    }
}
