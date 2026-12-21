package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzem {
    private static final Object zza;
    private final String zzb;
    private final zzej zzc;
    private final Object zzd;
    private final Object zze;
    private final Object zzf;
    private volatile Object zzg;
    private volatile Object zzh;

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
            com.google.android.gms.measurement.internal.zzem.zza = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzem.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* synthetic */ zzem(java.lang.String r2, java.lang.Object r3, java.lang.Object r4, com.google.android.gms.measurement.internal.zzej r5, com.google.android.gms.measurement.internal.zzel r6) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.lang.Object r6 = new java.lang.Object
            r6.<init>()
            r1.zzf = r6
            r6 = 0
            r1.zzg = r6
            r1.zzh = r6
            r1.zzb = r2
            r1.zzd = r3
            r1.zze = r4
            r1.zzc = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzem.<init>(java.lang.String, java.lang.Object, java.lang.Object, com.google.android.gms.measurement.internal.zzej, com.google.android.gms.measurement.internal.zzel):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final java.lang.Object zza(java.lang.Object r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r3.zzf
            monitor-enter(r0)
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L72
            if (r4 == 0) goto Lc
            return r4
        Lc:
            com.google.android.gms.measurement.internal.zzab r4 = com.google.android.gms.measurement.internal.zzek.zza
            if (r4 != 0) goto L13
            java.lang.Object r4 = r3.zzd
            return r4
        L13:
            java.lang.Object r4 = com.google.android.gms.measurement.internal.zzem.zza
            monitor-enter(r4)
            boolean r0 = com.google.android.gms.measurement.internal.zzab.zza()     // Catch: java.lang.Throwable -> L6f
            if (r0 == 0) goto L27
            java.lang.Object r0 = r3.zzh     // Catch: java.lang.Throwable -> L6f
            if (r0 != 0) goto L23
            java.lang.Object r0 = r3.zzd     // Catch: java.lang.Throwable -> L6f
            goto L25
        L23:
            java.lang.Object r0 = r3.zzh     // Catch: java.lang.Throwable -> L6f
        L25:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6f
            return r0
        L27:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6f
            java.util.List r4 = com.google.android.gms.measurement.internal.zzen.zzb()     // Catch: java.lang.SecurityException -> L5d
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.SecurityException -> L5d
        L30:
            boolean r0 = r4.hasNext()     // Catch: java.lang.SecurityException -> L5d
            if (r0 == 0) goto L5d
            java.lang.Object r0 = r4.next()     // Catch: java.lang.SecurityException -> L5d
            com.google.android.gms.measurement.internal.zzem r0 = (com.google.android.gms.measurement.internal.zzem) r0     // Catch: java.lang.SecurityException -> L5d
            boolean r1 = com.google.android.gms.measurement.internal.zzab.zza()     // Catch: java.lang.SecurityException -> L5d
            if (r1 != 0) goto L55
            r1 = 0
            com.google.android.gms.measurement.internal.zzej r2 = r0.zzc     // Catch: java.lang.IllegalStateException -> L4b java.lang.SecurityException -> L5d
            if (r2 == 0) goto L4b
            java.lang.Object r1 = r2.zza()     // Catch: java.lang.IllegalStateException -> L4b java.lang.SecurityException -> L5d
        L4b:
            java.lang.Object r2 = com.google.android.gms.measurement.internal.zzem.zza     // Catch: java.lang.SecurityException -> L5d
            monitor-enter(r2)     // Catch: java.lang.SecurityException -> L5d
            r0.zzh = r1     // Catch: java.lang.Throwable -> L52
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L52
            goto L30
        L52:
            r4 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L52
            throw r4     // Catch: java.lang.SecurityException -> L5d
        L55:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.SecurityException -> L5d
            java.lang.String r0 = "Refreshing flag cache must be done on a worker thread."
            r4.<init>(r0)     // Catch: java.lang.SecurityException -> L5d
            throw r4     // Catch: java.lang.SecurityException -> L5d
        L5d:
            com.google.android.gms.measurement.internal.zzej r4 = r3.zzc
            if (r4 != 0) goto L64
            java.lang.Object r4 = r3.zzd
            return r4
        L64:
            java.lang.Object r4 = r4.zza()     // Catch: java.lang.IllegalStateException -> L69 java.lang.SecurityException -> L6c
            return r4
        L69:
            java.lang.Object r4 = r3.zzd
            return r4
        L6c:
            java.lang.Object r4 = r3.zzd
            return r4
        L6f:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6f
            throw r0
        L72:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L72
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzem.zza(java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final java.lang.String zzb() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r1.zzb
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzem.zzb():java.lang.String");
    }
}
