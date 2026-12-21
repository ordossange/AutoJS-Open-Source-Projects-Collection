package com.google.android.gms.common.stats;

import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
/* JADX INFO: loaded from: classes.dex */
public class ConnectionTracker {
    private static final Object zzb;

    @Nullable
    private static volatile ConnectionTracker zzc;
    public ConcurrentHashMap zza;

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
            com.google.android.gms.common.stats.ConnectionTracker.zzb = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.stats.ConnectionTracker.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private ConnectionTracker() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r1.zza = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.stats.ConnectionTracker.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.android.gms.common.stats.ConnectionTracker getInstance() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.stats.ConnectionTracker r0 = com.google.android.gms.common.stats.ConnectionTracker.zzc
            if (r0 != 0) goto L1c
            java.lang.Object r0 = com.google.android.gms.common.stats.ConnectionTracker.zzb
            monitor-enter(r0)
            com.google.android.gms.common.stats.ConnectionTracker r1 = com.google.android.gms.common.stats.ConnectionTracker.zzc     // Catch: java.lang.Throwable -> L19
            if (r1 != 0) goto L17
            com.google.android.gms.common.stats.ConnectionTracker r1 = new com.google.android.gms.common.stats.ConnectionTracker     // Catch: java.lang.Throwable -> L19
            r1.<init>()     // Catch: java.lang.Throwable -> L19
            com.google.android.gms.common.stats.ConnectionTracker.zzc = r1     // Catch: java.lang.Throwable -> L19
        L17:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            goto L1c
        L19:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            throw r1
        L1c:
            com.google.android.gms.common.stats.ConnectionTracker r0 = com.google.android.gms.common.stats.ConnectionTracker.zzc
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.stats.ConnectionTracker.getInstance():com.google.android.gms.common.stats.ConnectionTracker");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void zzb(android.content.Context r1, android.content.ServiceConnection r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.unbindService(r2)     // Catch: java.lang.Throwable -> L8
        L8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.stats.ConnectionTracker.zzb(android.content.Context, android.content.ServiceConnection):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final boolean zzc(android.content.Context r4, java.lang.String r5, android.content.Intent r6, android.content.ServiceConnection r7, int r8, boolean r9, @javax.annotation.Nullable java.util.concurrent.Executor r10) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.ComponentName r9 = r6.getComponent()
            java.lang.String r0 = "ConnectionTracker"
            r1 = 0
            if (r9 != 0) goto Lf
            goto L2d
        Lf:
            java.lang.String r9 = r9.getPackageName()
            java.lang.String r2 = "com.google.android.gms"
            r2.equals(r9)
            com.google.android.gms.common.wrappers.PackageManagerWrapper r2 = com.google.android.gms.common.wrappers.Wrappers.packageManager(r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2d
            android.content.pm.ApplicationInfo r9 = r2.getApplicationInfo(r9, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2d
            int r9 = r9.flags     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2d
            r2 = 2097152(0x200000, float:2.938736E-39)
            r9 = r9 & r2
            if (r9 == 0) goto L2d
            java.lang.String r4 = "Attempted to bind to a service in a STOPPED package."
            android.util.Log.w(r0, r4)
            return r1
        L2d:
            boolean r9 = zzd(r7)
            if (r9 == 0) goto L64
            java.util.concurrent.ConcurrentHashMap r9 = r3.zza
            java.lang.Object r9 = r9.putIfAbsent(r7, r7)
            android.content.ServiceConnection r9 = (android.content.ServiceConnection) r9
            if (r9 == 0) goto L50
            if (r7 == r9) goto L50
            java.lang.String r9 = r6.getAction()
            java.lang.Object[] r5 = new java.lang.Object[]{r7, r5, r9}
            java.lang.String r9 = "Duplicate binding with the same ServiceConnection: %s, %s, %s."
            java.lang.String r5 = java.lang.String.format(r9, r5)
            android.util.Log.w(r0, r5)
        L50:
            boolean r4 = zze(r4, r6, r7, r8, r10)     // Catch: java.lang.Throwable -> L5d
            if (r4 == 0) goto L57
            goto L68
        L57:
            java.util.concurrent.ConcurrentHashMap r4 = r3.zza
            r4.remove(r7, r7)
            return r1
        L5d:
            r4 = move-exception
            java.util.concurrent.ConcurrentHashMap r5 = r3.zza
            r5.remove(r7, r7)
            throw r4
        L64:
            boolean r4 = zze(r4, r6, r7, r8, r10)
        L68:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.stats.ConnectionTracker.zzc(android.content.Context, java.lang.String, android.content.Intent, android.content.ServiceConnection, int, boolean, java.util.concurrent.Executor):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean zzd(android.content.ServiceConnection r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r1 = r1 instanceof com.google.android.gms.common.internal.zzs
            if (r1 != 0) goto Lb
            r1 = 1
            return r1
        Lb:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.stats.ConnectionTracker.zzd(android.content.ServiceConnection):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean bindService(android.content.Context r10, android.content.Intent r11, android.content.ServiceConnection r12, int r13) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class r0 = r10.getClass()
            java.lang.String r3 = r0.getName()
            r7 = 1
            r8 = 0
            r1 = r9
            r2 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            boolean r10 = r1.zzc(r2, r3, r4, r5, r6, r7, r8)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.stats.ConnectionTracker.bindService(android.content.Context, android.content.Intent, android.content.ServiceConnection, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void unbindService(android.content.Context r2, android.content.ServiceConnection r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = zzd(r3)
            if (r0 == 0) goto L2b
            java.util.concurrent.ConcurrentHashMap r0 = r1.zza
            boolean r0 = r0.containsKey(r3)
            if (r0 == 0) goto L2b
            java.util.concurrent.ConcurrentHashMap r0 = r1.zza     // Catch: java.lang.Throwable -> L24
            java.lang.Object r0 = r0.get(r3)     // Catch: java.lang.Throwable -> L24
            android.content.ServiceConnection r0 = (android.content.ServiceConnection) r0     // Catch: java.lang.Throwable -> L24
            zzb(r2, r0)     // Catch: java.lang.Throwable -> L24
            java.util.concurrent.ConcurrentHashMap r2 = r1.zza
            r2.remove(r3)
            return
        L24:
            r2 = move-exception
            java.util.concurrent.ConcurrentHashMap r0 = r1.zza
            r0.remove(r3)
            throw r2
        L2b:
            zzb(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.stats.ConnectionTracker.unbindService(android.content.Context, android.content.ServiceConnection):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void unbindServiceSafe(android.content.Context r2, android.content.ServiceConnection r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.unbindService(r2, r3)     // Catch: java.lang.IllegalArgumentException -> L8
        L8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.stats.ConnectionTracker.unbindServiceSafe(android.content.Context, android.content.ServiceConnection):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final boolean zza(android.content.Context r9, java.lang.String r10, android.content.Intent r11, android.content.ServiceConnection r12, int r13, @javax.annotation.Nullable java.util.concurrent.Executor r14) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r6 = 1
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r7 = r14
            boolean r9 = r0.zzc(r1, r2, r3, r4, r5, r6, r7)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.stats.ConnectionTracker.zza(android.content.Context, java.lang.String, android.content.Intent, android.content.ServiceConnection, int, java.util.concurrent.Executor):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static final boolean zze(android.content.Context r1, android.content.Intent r2, android.content.ServiceConnection r3, int r4, @javax.annotation.Nullable java.util.concurrent.Executor r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = com.google.android.gms.common.util.PlatformVersion.isAtLeastQ()
            if (r0 == 0) goto L12
            if (r5 == 0) goto L12
            boolean r1 = r1.bindService(r2, r4, r5, r3)
            return r1
        L12:
            boolean r1 = r1.bindService(r2, r3, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.stats.ConnectionTracker.zze(android.content.Context, android.content.Intent, android.content.ServiceConnection, int, java.util.concurrent.Executor):boolean");
    }
}
