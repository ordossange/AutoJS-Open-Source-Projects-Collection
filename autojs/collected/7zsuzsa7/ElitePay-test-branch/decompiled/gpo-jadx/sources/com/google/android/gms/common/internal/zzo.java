package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzo implements ServiceConnection, zzs {
    final /* synthetic */ zzr zza;
    private final Map zzb;
    private int zzc;
    private boolean zzd;
    private IBinder zze;
    private final zzn zzf;
    private ComponentName zzg;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zzo(com.google.android.gms.common.internal.zzr r2, com.google.android.gms.common.internal.zzn r3) {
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
            r1.zzf = r3
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r1.zzb = r2
            r2 = 2
            r1.zzc = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zzo.<init>(com.google.android.gms.common.internal.zzr, com.google.android.gms.common.internal.zzn):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(android.content.ComponentName r5, android.os.IBinder r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.internal.zzr r0 = r4.zza
            java.util.HashMap r0 = com.google.android.gms.common.internal.zzr.zzh(r0)
            monitor-enter(r0)
            com.google.android.gms.common.internal.zzr r1 = r4.zza     // Catch: java.lang.Throwable -> L3a
            android.os.Handler r1 = com.google.android.gms.common.internal.zzr.zzf(r1)     // Catch: java.lang.Throwable -> L3a
            com.google.android.gms.common.internal.zzn r2 = r4.zzf     // Catch: java.lang.Throwable -> L3a
            r3 = 1
            r1.removeMessages(r3, r2)     // Catch: java.lang.Throwable -> L3a
            r4.zze = r6     // Catch: java.lang.Throwable -> L3a
            r4.zzg = r5     // Catch: java.lang.Throwable -> L3a
            java.util.Map r1 = r4.zzb     // Catch: java.lang.Throwable -> L3a
            java.util.Collection r1 = r1.values()     // Catch: java.lang.Throwable -> L3a
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L3a
        L26:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L3a
            if (r2 == 0) goto L36
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L3a
            android.content.ServiceConnection r2 = (android.content.ServiceConnection) r2     // Catch: java.lang.Throwable -> L3a
            r2.onServiceConnected(r5, r6)     // Catch: java.lang.Throwable -> L3a
            goto L26
        L36:
            r4.zzc = r3     // Catch: java.lang.Throwable -> L3a
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3a
            return
        L3a:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3a
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zzo.onServiceConnected(android.content.ComponentName, android.os.IBinder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(android.content.ComponentName r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.internal.zzr r0 = r4.zza
            java.util.HashMap r0 = com.google.android.gms.common.internal.zzr.zzh(r0)
            monitor-enter(r0)
            com.google.android.gms.common.internal.zzr r1 = r4.zza     // Catch: java.lang.Throwable -> L3c
            android.os.Handler r1 = com.google.android.gms.common.internal.zzr.zzf(r1)     // Catch: java.lang.Throwable -> L3c
            com.google.android.gms.common.internal.zzn r2 = r4.zzf     // Catch: java.lang.Throwable -> L3c
            r3 = 1
            r1.removeMessages(r3, r2)     // Catch: java.lang.Throwable -> L3c
            r1 = 0
            r4.zze = r1     // Catch: java.lang.Throwable -> L3c
            r4.zzg = r5     // Catch: java.lang.Throwable -> L3c
            java.util.Map r1 = r4.zzb     // Catch: java.lang.Throwable -> L3c
            java.util.Collection r1 = r1.values()     // Catch: java.lang.Throwable -> L3c
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L3c
        L27:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L3c
            if (r2 == 0) goto L37
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L3c
            android.content.ServiceConnection r2 = (android.content.ServiceConnection) r2     // Catch: java.lang.Throwable -> L3c
            r2.onServiceDisconnected(r5)     // Catch: java.lang.Throwable -> L3c
            goto L27
        L37:
            r5 = 2
            r4.zzc = r5     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3c
            return
        L3c:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3c
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zzo.onServiceDisconnected(android.content.ComponentName):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final int zza() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.zzc
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zzo.zza():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final android.content.ComponentName zzb() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.ComponentName r0 = r1.zzg
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zzo.zzb():android.content.ComponentName");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final android.os.IBinder zzc() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.IBinder r0 = r1.zze
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zzo.zzc():android.os.IBinder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zzd(android.content.ServiceConnection r2, android.content.ServiceConnection r3, java.lang.String r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map r4 = r1.zzb
            r4.put(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zzo.zzd(android.content.ServiceConnection, android.content.ServiceConnection, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zze(java.lang.String r10, java.util.concurrent.Executor r11) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 3
            r9.zzc = r0
            android.os.StrictMode$VmPolicy r0 = android.os.StrictMode.getVmPolicy()
            boolean r1 = com.google.android.gms.common.util.PlatformVersion.isAtLeastS()
            if (r1 == 0) goto L22
            android.os.StrictMode$VmPolicy$Builder r1 = new android.os.StrictMode$VmPolicy$Builder
            r1.<init>(r0)
            android.os.StrictMode$VmPolicy$Builder r1 = r1.permitUnsafeIntentLaunch()
            android.os.StrictMode$VmPolicy r1 = r1.build()
            android.os.StrictMode.setVmPolicy(r1)
        L22:
            com.google.android.gms.common.internal.zzr r1 = r9.zza     // Catch: java.lang.Throwable -> L78
            com.google.android.gms.common.stats.ConnectionTracker r2 = com.google.android.gms.common.internal.zzr.zzg(r1)     // Catch: java.lang.Throwable -> L78
            android.content.Context r3 = com.google.android.gms.common.internal.zzr.zze(r1)     // Catch: java.lang.Throwable -> L78
            com.google.android.gms.common.internal.zzn r4 = r9.zzf     // Catch: java.lang.Throwable -> L78
            android.content.Context r1 = com.google.android.gms.common.internal.zzr.zze(r1)     // Catch: java.lang.Throwable -> L78
            android.content.Intent r5 = r4.zzc(r1)     // Catch: java.lang.Throwable -> L78
            com.google.android.gms.common.internal.zzn r1 = r9.zzf     // Catch: java.lang.Throwable -> L78
            int r7 = r1.zza()     // Catch: java.lang.Throwable -> L78
            r4 = r10
            r6 = r9
            r8 = r11
            boolean r10 = r2.zza(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L78
            r9.zzd = r10     // Catch: java.lang.Throwable -> L78
            if (r10 == 0) goto L64
            com.google.android.gms.common.internal.zzr r10 = r9.zza     // Catch: java.lang.Throwable -> L78
            android.os.Handler r10 = com.google.android.gms.common.internal.zzr.zzf(r10)     // Catch: java.lang.Throwable -> L78
            com.google.android.gms.common.internal.zzn r11 = r9.zzf     // Catch: java.lang.Throwable -> L78
            r1 = 1
            android.os.Message r10 = r10.obtainMessage(r1, r11)     // Catch: java.lang.Throwable -> L78
            com.google.android.gms.common.internal.zzr r11 = r9.zza     // Catch: java.lang.Throwable -> L78
            android.os.Handler r11 = com.google.android.gms.common.internal.zzr.zzf(r11)     // Catch: java.lang.Throwable -> L78
            com.google.android.gms.common.internal.zzr r1 = r9.zza     // Catch: java.lang.Throwable -> L78
            long r1 = com.google.android.gms.common.internal.zzr.zzd(r1)     // Catch: java.lang.Throwable -> L78
            r11.sendMessageDelayed(r10, r1)     // Catch: java.lang.Throwable -> L78
            goto L74
        L64:
            r10 = 2
            r9.zzc = r10     // Catch: java.lang.Throwable -> L78
            com.google.android.gms.common.internal.zzr r10 = r9.zza     // Catch: java.lang.IllegalArgumentException -> L74 java.lang.Throwable -> L78
            com.google.android.gms.common.stats.ConnectionTracker r11 = com.google.android.gms.common.internal.zzr.zzg(r10)     // Catch: java.lang.IllegalArgumentException -> L74 java.lang.Throwable -> L78
            android.content.Context r10 = com.google.android.gms.common.internal.zzr.zze(r10)     // Catch: java.lang.IllegalArgumentException -> L74 java.lang.Throwable -> L78
            r11.unbindService(r10, r9)     // Catch: java.lang.IllegalArgumentException -> L74 java.lang.Throwable -> L78
        L74:
            android.os.StrictMode.setVmPolicy(r0)
            return
        L78:
            r10 = move-exception
            android.os.StrictMode.setVmPolicy(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zzo.zze(java.lang.String, java.util.concurrent.Executor):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zzf(android.content.ServiceConnection r2, java.lang.String r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map r3 = r1.zzb
            r3.remove(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zzo.zzf(android.content.ServiceConnection, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zzg(java.lang.String r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.internal.zzr r3 = r2.zza
            android.os.Handler r3 = com.google.android.gms.common.internal.zzr.zzf(r3)
            r0 = 1
            com.google.android.gms.common.internal.zzn r1 = r2.zzf
            r3.removeMessages(r0, r1)
            com.google.android.gms.common.internal.zzr r3 = r2.zza
            com.google.android.gms.common.stats.ConnectionTracker r0 = com.google.android.gms.common.internal.zzr.zzg(r3)
            android.content.Context r3 = com.google.android.gms.common.internal.zzr.zze(r3)
            r0.unbindService(r3, r2)
            r3 = 0
            r2.zzd = r3
            r3 = 2
            r2.zzc = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zzo.zzg(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final boolean zzh(android.content.ServiceConnection r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map r0 = r1.zzb
            boolean r2 = r0.containsKey(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zzo.zzh(android.content.ServiceConnection):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final boolean zzi() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map r0 = r1.zzb
            boolean r0 = r0.isEmpty()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zzo.zzi():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final boolean zzj() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.zzd
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zzo.zzj():boolean");
    }
}
