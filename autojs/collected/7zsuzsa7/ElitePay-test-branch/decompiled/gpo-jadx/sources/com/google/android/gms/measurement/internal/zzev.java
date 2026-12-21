package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzev {
    protected static final AtomicReference zza;
    protected static final AtomicReference zzb;
    protected static final AtomicReference zzc;
    private final zzeu zzd;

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
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            com.google.android.gms.measurement.internal.zzev.zza = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            com.google.android.gms.measurement.internal.zzev.zzb = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            com.google.android.gms.measurement.internal.zzev.zzc = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzev.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zzev(com.google.android.gms.measurement.internal.zzeu r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.zzd = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzev.<init>(com.google.android.gms.measurement.internal.zzeu):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static final java.lang.String zzg(java.lang.String r3, java.lang.String[] r4, java.lang.String[] r5, java.util.concurrent.atomic.AtomicReference r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r4)
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r5)
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r6)
            int r0 = r4.length
            int r1 = r5.length
            r2 = 0
            if (r0 != r1) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = r2
        L16:
            com.google.android.gms.common.internal.Preconditions.checkArgument(r0)
        L19:
            int r0 = r4.length
            if (r2 >= r0) goto L61
            r0 = r4[r2]
            if (r3 == r0) goto L2a
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L27
            goto L2a
        L27:
            int r2 = r2 + 1
            goto L19
        L2a:
            monitor-enter(r6)
            java.lang.Object r3 = r6.get()     // Catch: java.lang.Throwable -> L5e
            java.lang.String[] r3 = (java.lang.String[]) r3     // Catch: java.lang.Throwable -> L5e
            if (r3 != 0) goto L39
            int r3 = r5.length     // Catch: java.lang.Throwable -> L5e
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L5e
            r6.set(r3)     // Catch: java.lang.Throwable -> L5e
        L39:
            r0 = r3[r2]     // Catch: java.lang.Throwable -> L5e
            if (r0 != 0) goto L5c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5e
            r0.<init>()     // Catch: java.lang.Throwable -> L5e
            r5 = r5[r2]     // Catch: java.lang.Throwable -> L5e
            r0.append(r5)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r5 = "("
            r0.append(r5)     // Catch: java.lang.Throwable -> L5e
            r4 = r4[r2]     // Catch: java.lang.Throwable -> L5e
            r0.append(r4)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r4 = ")"
            r0.append(r4)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L5e
            r3[r2] = r0     // Catch: java.lang.Throwable -> L5e
        L5c:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L5e
            return r0
        L5e:
            r3 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L5e
            throw r3
        L61:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzev.zzg(java.lang.String, java.lang.String[], java.lang.String[], java.util.concurrent.atomic.AtomicReference):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final java.lang.String zza(java.lang.Object[] r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r7 != 0) goto La
            java.lang.String r7 = "[]"
            return r7
        La:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "["
            r0.append(r1)
            int r1 = r7.length
            r2 = 0
        L16:
            if (r2 >= r1) goto L3d
            r3 = r7[r2]
            boolean r4 = r3 instanceof android.os.Bundle
            if (r4 == 0) goto L25
            android.os.Bundle r3 = (android.os.Bundle) r3
            java.lang.String r3 = r6.zzb(r3)
            goto L29
        L25:
            java.lang.String r3 = java.lang.String.valueOf(r3)
        L29:
            if (r3 == 0) goto L3a
            int r4 = r0.length()
            r5 = 1
            if (r4 == r5) goto L37
            java.lang.String r4 = ", "
            r0.append(r4)
        L37:
            r0.append(r3)
        L3a:
            int r2 = r2 + 1
            goto L16
        L3d:
            java.lang.String r7 = "]"
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzev.zza(java.lang.Object[]):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final java.lang.String zzb(android.os.Bundle r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r6 != 0) goto L9
            r6 = 0
            return r6
        L9:
            com.google.android.gms.measurement.internal.zzeu r0 = r5.zzd
            boolean r0 = r0.zza()
            if (r0 != 0) goto L16
            java.lang.String r6 = r6.toString()
            return r6
        L16:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Bundle[{"
            r0.append(r1)
            java.util.Set r1 = r6.keySet()
            java.util.Iterator r1 = r1.iterator()
        L28:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L80
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            int r3 = r0.length()
            r4 = 8
            if (r3 == r4) goto L41
            java.lang.String r3 = ", "
            r0.append(r3)
        L41:
            java.lang.String r3 = r5.zze(r2)
            r0.append(r3)
            java.lang.String r3 = "="
            r0.append(r3)
            java.lang.Object r2 = r6.get(r2)
            boolean r3 = r2 instanceof android.os.Bundle
            if (r3 == 0) goto L5e
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r2 = r5.zza(r2)
            goto L7c
        L5e:
            boolean r3 = r2 instanceof java.lang.Object[]
            if (r3 == 0) goto L69
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            java.lang.String r2 = r5.zza(r2)
            goto L7c
        L69:
            boolean r3 = r2 instanceof java.util.ArrayList
            if (r3 == 0) goto L78
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.lang.Object[] r2 = r2.toArray()
            java.lang.String r2 = r5.zza(r2)
            goto L7c
        L78:
            java.lang.String r2 = java.lang.String.valueOf(r2)
        L7c:
            r0.append(r2)
            goto L28
        L80:
            java.lang.String r6 = "}]"
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzev.zzb(android.os.Bundle):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final java.lang.String zzc(com.google.android.gms.measurement.internal.zzaw r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzeu r0 = r2.zzd
            boolean r0 = r0.zza()
            if (r0 != 0) goto L12
            java.lang.String r3 = r3.toString()
            return r3
        L12:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "origin="
            r0.<init>(r1)
            java.lang.String r1 = r3.zzc
            r0.append(r1)
            java.lang.String r1 = ",name="
            r0.append(r1)
            java.lang.String r1 = r3.zza
            java.lang.String r1 = r2.zzd(r1)
            r0.append(r1)
            java.lang.String r1 = ",params="
            r0.append(r1)
            com.google.android.gms.measurement.internal.zzau r3 = r3.zzb
            if (r3 != 0) goto L37
            r3 = 0
            goto L4c
        L37:
            com.google.android.gms.measurement.internal.zzeu r1 = r2.zzd
            boolean r1 = r1.zza()
            if (r1 != 0) goto L44
            java.lang.String r3 = r3.toString()
            goto L4c
        L44:
            android.os.Bundle r3 = r3.zzc()
            java.lang.String r3 = r2.zzb(r3)
        L4c:
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzev.zzc(com.google.android.gms.measurement.internal.zzaw):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final java.lang.String zzd(java.lang.String r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 != 0) goto L9
            r4 = 0
            return r4
        L9:
            com.google.android.gms.measurement.internal.zzeu r0 = r3.zzd
            boolean r0 = r0.zza()
            if (r0 != 0) goto L12
            return r4
        L12:
            java.lang.String[] r0 = com.google.android.gms.measurement.internal.zzhh.zzc
            java.lang.String[] r1 = com.google.android.gms.measurement.internal.zzhh.zza
            java.util.concurrent.atomic.AtomicReference r2 = com.google.android.gms.measurement.internal.zzev.zza
            java.lang.String r4 = zzg(r4, r0, r1, r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzev.zzd(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final java.lang.String zze(java.lang.String r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 != 0) goto L9
            r4 = 0
            return r4
        L9:
            com.google.android.gms.measurement.internal.zzeu r0 = r3.zzd
            boolean r0 = r0.zza()
            if (r0 != 0) goto L12
            return r4
        L12:
            java.lang.String[] r0 = com.google.android.gms.measurement.internal.zzhi.zzb
            java.lang.String[] r1 = com.google.android.gms.measurement.internal.zzhi.zza
            java.util.concurrent.atomic.AtomicReference r2 = com.google.android.gms.measurement.internal.zzev.zzb
            java.lang.String r4 = zzg(r4, r0, r1, r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzev.zze(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final java.lang.String zzf(java.lang.String r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 != 0) goto L9
            r4 = 0
            return r4
        L9:
            com.google.android.gms.measurement.internal.zzeu r0 = r3.zzd
            boolean r0 = r0.zza()
            if (r0 != 0) goto L12
            return r4
        L12:
            java.lang.String r0 = "_exp_"
            boolean r0 = r4.startsWith(r0)
            if (r0 == 0) goto L2e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "experiment_id("
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = ")"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            return r4
        L2e:
            java.lang.String[] r0 = com.google.android.gms.measurement.internal.zzhj.zzb
            java.lang.String[] r1 = com.google.android.gms.measurement.internal.zzhj.zza
            java.util.concurrent.atomic.AtomicReference r2 = com.google.android.gms.measurement.internal.zzev.zzc
            java.lang.String r4 = zzg(r4, r0, r1, r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzev.zzf(java.lang.String):java.lang.String");
    }
}
