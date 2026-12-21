package com.google.android.gms.security;

import android.content.Intent;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
/* JADX INFO: loaded from: classes.dex */
public class ProviderInstaller {
    public static final String PROVIDER_NAME = "GmsCore_OpenSSL";
    private static final GoogleApiAvailabilityLight zza;
    private static final Object zzb;
    private static Method zzc;
    private static Method zzd;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
    public interface ProviderInstallListener {
        void onProviderInstallFailed(int i, Intent intent);

        void onProviderInstalled();
    }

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
            com.google.android.gms.common.GoogleApiAvailabilityLight r0 = com.google.android.gms.common.GoogleApiAvailabilityLight.getInstance()
            com.google.android.gms.security.ProviderInstaller.zza = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            com.google.android.gms.security.ProviderInstaller.zzb = r0
            r0 = 0
            com.google.android.gms.security.ProviderInstaller.zzc = r0
            com.google.android.gms.security.ProviderInstaller.zzd = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.security.ProviderInstaller.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ProviderInstaller() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.security.ProviderInstaller.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void installIfNeeded(android.content.Context r10) throws com.google.android.gms.common.GooglePlayServicesRepairableException, com.google.android.gms.common.GooglePlayServicesNotAvailableException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Context must not be null"
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r10, r0)
            com.google.android.gms.common.GoogleApiAvailabilityLight r0 = com.google.android.gms.security.ProviderInstaller.zza
            r1 = 11925000(0xb5f608, float:1.6710484E-38)
            r0.verifyGooglePlayServicesIsAvailable(r10, r1)
            java.lang.Object r0 = com.google.android.gms.security.ProviderInstaller.zzb
            monitor-enter(r0)
            long r1 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> Lad
            r3 = 0
            com.google.android.gms.dynamite.DynamiteModule$VersionPolicy r4 = com.google.android.gms.dynamite.DynamiteModule.PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING     // Catch: com.google.android.gms.dynamite.DynamiteModule.LoadingException -> L27 java.lang.Throwable -> Lad
            java.lang.String r5 = "com.google.android.gms.providerinstaller.dynamite"
            com.google.android.gms.dynamite.DynamiteModule r4 = com.google.android.gms.dynamite.DynamiteModule.load(r10, r4, r5)     // Catch: com.google.android.gms.dynamite.DynamiteModule.LoadingException -> L27 java.lang.Throwable -> Lad
            android.content.Context r4 = r4.getModuleContext()     // Catch: com.google.android.gms.dynamite.DynamiteModule.LoadingException -> L27 java.lang.Throwable -> Lad
            goto L3c
        L27:
            r4 = move-exception
            java.lang.String r5 = "ProviderInstaller"
            java.lang.String r6 = "Failed to load providerinstaller module: "
            java.lang.String r4 = r4.getMessage()     // Catch: java.lang.Throwable -> Lad
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch: java.lang.Throwable -> Lad
            java.lang.String r4 = r6.concat(r4)     // Catch: java.lang.Throwable -> Lad
            android.util.Log.w(r5, r4)     // Catch: java.lang.Throwable -> Lad
            r4 = r3
        L3c:
            if (r4 != 0) goto La6
            long r4 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> Lad
            android.content.Context r6 = com.google.android.gms.common.GooglePlayServicesUtilLight.getRemoteContext(r10)     // Catch: java.lang.Throwable -> Lad
            if (r6 == 0) goto L8e
            java.lang.reflect.Method r7 = com.google.android.gms.security.ProviderInstaller.zzd     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> Lad
            if (r7 != 0) goto L68
            r7 = 3
            java.lang.Class[] r7 = new java.lang.Class[r7]     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> Lad
            java.lang.Class<android.content.Context> r8 = android.content.Context.class
            r9 = 0
            r7[r9] = r8     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> Lad
            java.lang.Class r8 = java.lang.Long.TYPE     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> Lad
            r9 = 1
            r7[r9] = r8     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> Lad
            java.lang.Class r8 = java.lang.Long.TYPE     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> Lad
            r9 = 2
            r7[r9] = r8     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> Lad
            java.lang.String r8 = "com.google.android.gms.common.security.ProviderInstallerImpl"
            java.lang.String r9 = "reportRequestStats"
            java.lang.reflect.Method r7 = zzb(r6, r8, r9, r7)     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> Lad
            com.google.android.gms.security.ProviderInstaller.zzd = r7     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> Lad
        L68:
            java.lang.reflect.Method r7 = com.google.android.gms.security.ProviderInstaller.zzd     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> Lad
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> Lad
            java.lang.Long r2 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> Lad
            java.lang.Object[] r1 = new java.lang.Object[]{r10, r1, r2}     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> Lad
            r7.invoke(r3, r1)     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> Lad
            goto L8e
        L7a:
            r1 = move-exception
            java.lang.String r2 = "ProviderInstaller"
            java.lang.String r3 = "Failed to report request stats: "
            java.lang.String r1 = r1.getMessage()     // Catch: java.lang.Throwable -> Lad
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch: java.lang.Throwable -> Lad
            java.lang.String r1 = r3.concat(r1)     // Catch: java.lang.Throwable -> Lad
            android.util.Log.w(r2, r1)     // Catch: java.lang.Throwable -> Lad
        L8e:
            if (r6 == 0) goto L97
            java.lang.String r1 = "com.google.android.gms.common.security.ProviderInstallerImpl"
            zzc(r6, r10, r1)     // Catch: java.lang.Throwable -> Lad
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lad
            return
        L97:
            java.lang.String r10 = "ProviderInstaller"
            java.lang.String r1 = "Failed to get remote context"
            android.util.Log.e(r10, r1)     // Catch: java.lang.Throwable -> Lad
            com.google.android.gms.common.GooglePlayServicesNotAvailableException r10 = new com.google.android.gms.common.GooglePlayServicesNotAvailableException     // Catch: java.lang.Throwable -> Lad
            r1 = 8
            r10.<init>(r1)     // Catch: java.lang.Throwable -> Lad
            throw r10     // Catch: java.lang.Throwable -> Lad
        La6:
            java.lang.String r1 = "com.google.android.gms.providerinstaller.ProviderInstallerImpl"
            zzc(r4, r10, r1)     // Catch: java.lang.Throwable -> Lad
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lad
            return
        Lad:
            r10 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lad
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.security.ProviderInstaller.installIfNeeded(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void installIfNeededAsync(android.content.Context r1, com.google.android.gms.security.ProviderInstaller.ProviderInstallListener r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Context must not be null"
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r1, r0)
            java.lang.String r0 = "Listener must not be null"
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r2, r0)
            java.lang.String r0 = "Must be called on the UI thread"
            com.google.android.gms.common.internal.Preconditions.checkMainThread(r0)
            com.google.android.gms.security.zza r0 = new com.google.android.gms.security.zza
            r0.<init>(r1, r2)
            r1 = 0
            java.lang.Void[] r1 = new java.lang.Void[r1]
            r0.execute(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.security.ProviderInstaller.installIfNeededAsync(android.content.Context, com.google.android.gms.security.ProviderInstaller$ProviderInstallListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* bridge */ /* synthetic */ com.google.android.gms.common.GoogleApiAvailabilityLight zza() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.GoogleApiAvailabilityLight r0 = com.google.android.gms.security.ProviderInstaller.zza
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.security.ProviderInstaller.zza():com.google.android.gms.common.GoogleApiAvailabilityLight");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.reflect.Method zzb(android.content.Context r1, java.lang.String r2, java.lang.String r3, java.lang.Class[] r4) throws java.lang.ClassNotFoundException, java.lang.NoSuchMethodException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.ClassLoader r1 = r1.getClassLoader()
            java.lang.Class r1 = ucu082.hLCCf3.fsTFw1.loadClass(r1, r2)
            java.lang.reflect.Method r1 = ucu082.y1W6L6.hAAsG3.getMethod(r1, r3, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.security.ProviderInstaller.zzb(android.content.Context, java.lang.String, java.lang.String, java.lang.Class[]):java.lang.reflect.Method");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void zzc(android.content.Context r2, android.content.Context r3, java.lang.String r4) throws com.google.android.gms.common.GooglePlayServicesNotAvailableException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.reflect.Method r3 = com.google.android.gms.security.ProviderInstaller.zzc     // Catch: java.lang.Exception -> L24
            if (r3 != 0) goto L19
            r3 = 1
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch: java.lang.Exception -> L24
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            r1 = 0
            r3[r1] = r0     // Catch: java.lang.Exception -> L24
            java.lang.String r0 = "insertProvider"
            java.lang.reflect.Method r3 = zzb(r2, r4, r0, r3)     // Catch: java.lang.Exception -> L24
            com.google.android.gms.security.ProviderInstaller.zzc = r3     // Catch: java.lang.Exception -> L24
        L19:
            java.lang.reflect.Method r3 = com.google.android.gms.security.ProviderInstaller.zzc     // Catch: java.lang.Exception -> L24
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.Exception -> L24
            r4 = 0
            r3.invoke(r4, r2)     // Catch: java.lang.Exception -> L24
            return
        L24:
            r2 = move-exception
            java.lang.Throwable r3 = r2.getCause()
            r4 = 6
            java.lang.String r0 = "ProviderInstaller"
            boolean r4 = android.util.Log.isLoggable(r0, r4)
            if (r4 == 0) goto L4a
            if (r3 != 0) goto L39
            java.lang.String r2 = r2.getMessage()
            goto L3d
        L39:
            java.lang.String r2 = r3.getMessage()
        L3d:
            java.lang.String r3 = "Failed to install provider: "
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r2 = r3.concat(r2)
            android.util.Log.e(r0, r2)
        L4a:
            com.google.android.gms.common.GooglePlayServicesNotAvailableException r2 = new com.google.android.gms.common.GooglePlayServicesNotAvailableException
            r3 = 8
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.security.ProviderInstaller.zzc(android.content.Context, android.content.Context, java.lang.String):void");
    }
}
