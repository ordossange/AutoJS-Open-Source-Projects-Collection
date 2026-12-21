package com.google.android.gms.internal.measurement;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzhy {
    public static final /* synthetic */ int zzc = 0;
    private static final Object zzd;

    @Nullable
    private static volatile zzhw zze;
    private static volatile boolean zzf;
    private static final AtomicReference zzg;
    private static final zzia zzh;
    private static final AtomicInteger zzi;
    final zzhv zza;
    final String zzb;
    private final Object zzj;
    private volatile int zzk;
    private volatile Object zzl;
    private final boolean zzm;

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
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            com.google.android.gms.internal.measurement.zzhy.zzd = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            com.google.android.gms.internal.measurement.zzhy.zzg = r0
            com.google.android.gms.internal.measurement.zzia r0 = new com.google.android.gms.internal.measurement.zzia
            com.google.android.gms.internal.measurement.zzhq r1 = com.google.android.gms.internal.measurement.zzhq.zza
            r2 = 0
            r0.<init>(r1, r2)
            com.google.android.gms.internal.measurement.zzhy.zzh = r0
            java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger
            r0.<init>()
            com.google.android.gms.internal.measurement.zzhy.zzi = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzhy.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* synthetic */ zzhy(com.google.android.gms.internal.measurement.zzhv r2, java.lang.String r3, java.lang.Object r4, boolean r5, com.google.android.gms.internal.measurement.zzhx r6) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r5 = -1
            r1.zzk = r5
            android.net.Uri r5 = r2.zzb
            if (r5 == 0) goto L19
            r1.zza = r2
            r1.zzb = r3
            r1.zzj = r4
            r2 = 1
            r1.zzm = r2
            return
        L19:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Must pass a valid SharedPreferences file name or ContentProvider URI"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzhy.<init>(com.google.android.gms.internal.measurement.zzhv, java.lang.String, java.lang.Object, boolean, com.google.android.gms.internal.measurement.zzhx):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void zzd() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicInteger r0 = com.google.android.gms.internal.measurement.zzhy.zzi
            r0.incrementAndGet()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzhy.zzd():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void zze(android.content.Context r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.internal.measurement.zzhw r0 = com.google.android.gms.internal.measurement.zzhy.zze
            if (r0 != 0) goto L4a
            java.lang.Object r0 = com.google.android.gms.internal.measurement.zzhy.zzd
            monitor-enter(r0)
            com.google.android.gms.internal.measurement.zzhw r1 = com.google.android.gms.internal.measurement.zzhy.zze     // Catch: java.lang.Throwable -> L47
            if (r1 != 0) goto L45
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L47
            com.google.android.gms.internal.measurement.zzhw r1 = com.google.android.gms.internal.measurement.zzhy.zze     // Catch: java.lang.Throwable -> L42
            android.content.Context r2 = r3.getApplicationContext()     // Catch: java.lang.Throwable -> L42
            if (r2 == 0) goto L1a
            r3 = r2
        L1a:
            if (r1 == 0) goto L22
            android.content.Context r1 = r1.zza()     // Catch: java.lang.Throwable -> L42
            if (r1 == r3) goto L40
        L22:
            com.google.android.gms.internal.measurement.zzhe.zze()     // Catch: java.lang.Throwable -> L42
            com.google.android.gms.internal.measurement.zzhz.zzc()     // Catch: java.lang.Throwable -> L42
            com.google.android.gms.internal.measurement.zzhm.zze()     // Catch: java.lang.Throwable -> L42
            com.google.android.gms.internal.measurement.zzhp r1 = new com.google.android.gms.internal.measurement.zzhp     // Catch: java.lang.Throwable -> L42
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L42
            com.google.android.gms.internal.measurement.zzif r1 = com.google.android.gms.internal.measurement.zzij.zza(r1)     // Catch: java.lang.Throwable -> L42
            com.google.android.gms.internal.measurement.zzhb r2 = new com.google.android.gms.internal.measurement.zzhb     // Catch: java.lang.Throwable -> L42
            r2.<init>(r3, r1)     // Catch: java.lang.Throwable -> L42
            com.google.android.gms.internal.measurement.zzhy.zze = r2     // Catch: java.lang.Throwable -> L42
            java.util.concurrent.atomic.AtomicInteger r3 = com.google.android.gms.internal.measurement.zzhy.zzi     // Catch: java.lang.Throwable -> L42
            r3.incrementAndGet()     // Catch: java.lang.Throwable -> L42
        L40:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L42
            goto L45
        L42:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L42
            throw r3     // Catch: java.lang.Throwable -> L47
        L45:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L47
            return
        L47:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L47
            throw r3
        L4a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzhy.zze(android.content.Context):void");
    }

    abstract Object zza(Object obj);

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final java.lang.Object zzb() {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzhy.zzb():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final java.lang.String zzc() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.internal.measurement.zzhv r0 = r1.zza
            java.lang.String r0 = r0.zzd
            java.lang.String r0 = r1.zzb
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzhy.zzc():java.lang.String");
    }
}
