package com.google.android.gms.common.internal;

import android.content.Context;
import android.os.Handler;
import com.google.android.gms.common.stats.ConnectionTracker;
import java.util.HashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzr extends GmsClientSupervisor {
    private final HashMap zzb;
    private final Context zzc;
    private volatile Handler zzd;
    private final zzq zze;
    private final ConnectionTracker zzf;
    private final long zzg;
    private final long zzh;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzr(android.content.Context r3, android.os.Looper r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r2.zzb = r0
            com.google.android.gms.common.internal.zzq r0 = new com.google.android.gms.common.internal.zzq
            r1 = 0
            r0.<init>(r2, r1)
            r2.zze = r0
            android.content.Context r3 = r3.getApplicationContext()
            r2.zzc = r3
            com.google.android.gms.internal.common.zzi r3 = new com.google.android.gms.internal.common.zzi
            r3.<init>(r4, r0)
            r2.zzd = r3
            com.google.android.gms.common.stats.ConnectionTracker r3 = com.google.android.gms.common.stats.ConnectionTracker.getInstance()
            r2.zzf = r3
            r3 = 5000(0x1388, double:2.4703E-320)
            r2.zzg = r3
            r3 = 300000(0x493e0, double:1.482197E-318)
            r2.zzh = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zzr.<init>(android.content.Context, android.os.Looper):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* bridge */ /* synthetic */ long zzd(com.google.android.gms.common.internal.zzr r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = r2.zzh
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zzr.zzd(com.google.android.gms.common.internal.zzr):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* bridge */ /* synthetic */ android.content.Context zze(com.google.android.gms.common.internal.zzr r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r1 = r1.zzc
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zzr.zze(com.google.android.gms.common.internal.zzr):android.content.Context");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* bridge */ /* synthetic */ android.os.Handler zzf(com.google.android.gms.common.internal.zzr r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Handler r1 = r1.zzd
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zzr.zzf(com.google.android.gms.common.internal.zzr):android.os.Handler");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* bridge */ /* synthetic */ com.google.android.gms.common.stats.ConnectionTracker zzg(com.google.android.gms.common.internal.zzr r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.stats.ConnectionTracker r1 = r1.zzf
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zzr.zzg(com.google.android.gms.common.internal.zzr):com.google.android.gms.common.stats.ConnectionTracker");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* bridge */ /* synthetic */ java.util.HashMap zzh(com.google.android.gms.common.internal.zzr r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashMap r1 = r1.zzb
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zzr.zzh(com.google.android.gms.common.internal.zzr):java.util.HashMap");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.internal.GmsClientSupervisor
    protected final void zza(com.google.android.gms.common.internal.zzn r5, android.content.ServiceConnection r6, java.lang.String r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Trying to unbind a GmsServiceConnection  that was not bound before.  config="
            java.lang.String r1 = "Nonexistent connection status for service config: "
            java.lang.String r2 = "ServiceConnection must not be null"
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r6, r2)
            java.util.HashMap r2 = r4.zzb
            monitor-enter(r2)
            java.util.HashMap r3 = r4.zzb     // Catch: java.lang.Throwable -> L66
            java.lang.Object r3 = r3.get(r5)     // Catch: java.lang.Throwable -> L66
            com.google.android.gms.common.internal.zzo r3 = (com.google.android.gms.common.internal.zzo) r3     // Catch: java.lang.Throwable -> L66
            if (r3 == 0) goto L50
            boolean r1 = r3.zzh(r6)     // Catch: java.lang.Throwable -> L66
            if (r1 == 0) goto L3a
            r3.zzf(r6, r7)     // Catch: java.lang.Throwable -> L66
            boolean r6 = r3.zzi()     // Catch: java.lang.Throwable -> L66
            if (r6 == 0) goto L38
            android.os.Handler r6 = r4.zzd     // Catch: java.lang.Throwable -> L66
            r7 = 0
            android.os.Message r5 = r6.obtainMessage(r7, r5)     // Catch: java.lang.Throwable -> L66
            android.os.Handler r6 = r4.zzd     // Catch: java.lang.Throwable -> L66
            long r0 = r4.zzg     // Catch: java.lang.Throwable -> L66
            r6.sendMessageDelayed(r5, r0)     // Catch: java.lang.Throwable -> L66
        L38:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L66
            return
        L3a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L66
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L66
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L66
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L66
            r7.append(r5)     // Catch: java.lang.Throwable -> L66
            java.lang.String r5 = r7.toString()     // Catch: java.lang.Throwable -> L66
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L66
            throw r6     // Catch: java.lang.Throwable -> L66
        L50:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L66
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L66
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L66
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L66
            r7.append(r5)     // Catch: java.lang.Throwable -> L66
            java.lang.String r5 = r7.toString()     // Catch: java.lang.Throwable -> L66
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L66
            throw r6     // Catch: java.lang.Throwable -> L66
        L66:
            r5 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L66
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zzr.zza(com.google.android.gms.common.internal.zzn, android.content.ServiceConnection, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.internal.GmsClientSupervisor
    protected final boolean zzc(com.google.android.gms.common.internal.zzn r6, android.content.ServiceConnection r7, java.lang.String r8, java.util.concurrent.Executor r9) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Trying to bind a GmsServiceConnection that was already connected before.  config="
            java.lang.String r1 = "ServiceConnection must not be null"
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r7, r1)
            java.util.HashMap r1 = r5.zzb
            monitor-enter(r1)
            java.util.HashMap r2 = r5.zzb     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r2 = r2.get(r6)     // Catch: java.lang.Throwable -> L6f
            com.google.android.gms.common.internal.zzo r2 = (com.google.android.gms.common.internal.zzo) r2     // Catch: java.lang.Throwable -> L6f
            if (r2 != 0) goto L2a
            com.google.android.gms.common.internal.zzo r2 = new com.google.android.gms.common.internal.zzo     // Catch: java.lang.Throwable -> L6f
            r2.<init>(r5, r6)     // Catch: java.lang.Throwable -> L6f
            r2.zzd(r7, r7, r8)     // Catch: java.lang.Throwable -> L6f
            r2.zze(r8, r9)     // Catch: java.lang.Throwable -> L6f
            java.util.HashMap r7 = r5.zzb     // Catch: java.lang.Throwable -> L6f
            r7.put(r6, r2)     // Catch: java.lang.Throwable -> L6f
            goto L53
        L2a:
            android.os.Handler r3 = r5.zzd     // Catch: java.lang.Throwable -> L6f
            r4 = 0
            r3.removeMessages(r4, r6)     // Catch: java.lang.Throwable -> L6f
            boolean r3 = r2.zzh(r7)     // Catch: java.lang.Throwable -> L6f
            if (r3 != 0) goto L59
            r2.zzd(r7, r7, r8)     // Catch: java.lang.Throwable -> L6f
            int r6 = r2.zza()     // Catch: java.lang.Throwable -> L6f
            r0 = 1
            if (r6 == r0) goto L48
            r7 = 2
            if (r6 == r7) goto L44
            goto L53
        L44:
            r2.zze(r8, r9)     // Catch: java.lang.Throwable -> L6f
            goto L53
        L48:
            android.content.ComponentName r6 = r2.zzb()     // Catch: java.lang.Throwable -> L6f
            android.os.IBinder r8 = r2.zzc()     // Catch: java.lang.Throwable -> L6f
            r7.onServiceConnected(r6, r8)     // Catch: java.lang.Throwable -> L6f
        L53:
            boolean r6 = r2.zzj()     // Catch: java.lang.Throwable -> L6f
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L6f
            return r6
        L59:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L6f
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L6f
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6f
            r8.<init>(r0)     // Catch: java.lang.Throwable -> L6f
            r8.append(r6)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r6 = r8.toString()     // Catch: java.lang.Throwable -> L6f
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L6f
            throw r7     // Catch: java.lang.Throwable -> L6f
        L6f:
            r6 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L6f
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zzr.zzc(com.google.android.gms.common.internal.zzn, android.content.ServiceConnection, java.lang.String, java.util.concurrent.Executor):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final void zzi(android.os.Looper r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashMap r0 = r3.zzb
            monitor-enter(r0)
            com.google.android.gms.internal.common.zzi r1 = new com.google.android.gms.internal.common.zzi     // Catch: java.lang.Throwable -> L13
            com.google.android.gms.common.internal.zzq r2 = r3.zze     // Catch: java.lang.Throwable -> L13
            r1.<init>(r4, r2)     // Catch: java.lang.Throwable -> L13
            r3.zzd = r1     // Catch: java.lang.Throwable -> L13
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            return
        L13:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zzr.zzi(android.os.Looper):void");
    }
}
