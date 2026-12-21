package com.google.android.gms.common.wrappers;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
/* JADX INFO: loaded from: classes.dex */
public class InstantApps {
    private static Context zza;
    private static Boolean zzb;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public InstantApps() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.wrappers.InstantApps.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static synchronized boolean isInstantApp(android.content.Context r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.google.android.gms.common.wrappers.InstantApps> r0 = com.google.android.gms.common.wrappers.InstantApps.class
            monitor-enter(r0)
            android.content.Context r1 = r4.getApplicationContext()     // Catch: java.lang.Throwable -> L57
            android.content.Context r2 = com.google.android.gms.common.wrappers.InstantApps.zza     // Catch: java.lang.Throwable -> L57
            if (r2 == 0) goto L1d
            java.lang.Boolean r3 = com.google.android.gms.common.wrappers.InstantApps.zzb     // Catch: java.lang.Throwable -> L57
            if (r3 == 0) goto L1d
            if (r2 == r1) goto L17
            goto L1d
        L17:
            boolean r4 = r3.booleanValue()     // Catch: java.lang.Throwable -> L57
            monitor-exit(r0)
            return r4
        L1d:
            r2 = 0
            com.google.android.gms.common.wrappers.InstantApps.zzb = r2     // Catch: java.lang.Throwable -> L57
            boolean r2 = com.google.android.gms.common.util.PlatformVersion.isAtLeastO()     // Catch: java.lang.Throwable -> L57
            if (r2 == 0) goto L35
            android.content.pm.PackageManager r4 = r1.getPackageManager()     // Catch: java.lang.Throwable -> L57
            boolean r4 = r4.isInstantApp()     // Catch: java.lang.Throwable -> L57
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.Throwable -> L57
            com.google.android.gms.common.wrappers.InstantApps.zzb = r4     // Catch: java.lang.Throwable -> L57
            goto L4d
        L35:
            java.lang.ClassLoader r4 = r4.getClassLoader()     // Catch: java.lang.ClassNotFoundException -> L46 java.lang.Throwable -> L57
            java.lang.String r2 = "com.google.android.instantapps.supervisor.InstantAppsRuntime"
            ucu082.hLCCf3.fsTFw1.loadClass(r4, r2)     // Catch: java.lang.ClassNotFoundException -> L46 java.lang.Throwable -> L57
            r4 = 1
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.ClassNotFoundException -> L46 java.lang.Throwable -> L57
            com.google.android.gms.common.wrappers.InstantApps.zzb = r4     // Catch: java.lang.ClassNotFoundException -> L46 java.lang.Throwable -> L57
            goto L4d
        L46:
            r4 = 0
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.Throwable -> L57
            com.google.android.gms.common.wrappers.InstantApps.zzb = r4     // Catch: java.lang.Throwable -> L57
        L4d:
            com.google.android.gms.common.wrappers.InstantApps.zza = r1     // Catch: java.lang.Throwable -> L57
            java.lang.Boolean r4 = com.google.android.gms.common.wrappers.InstantApps.zzb     // Catch: java.lang.Throwable -> L57
            boolean r4 = r4.booleanValue()     // Catch: java.lang.Throwable -> L57
            monitor-exit(r0)
            return r4
        L57:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L57
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.wrappers.InstantApps.isInstantApp(android.content.Context):boolean");
    }
}
