package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
/* JADX INFO: loaded from: classes.dex */
public final class DynamiteModule {
    public static final int LOCAL = -1;
    public static final int NONE = 0;
    public static final int NO_SELECTION = 0;
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION;
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING;
    public static final VersionPolicy PREFER_HIGHEST_OR_REMOTE_VERSION;
    public static final VersionPolicy PREFER_LOCAL;
    public static final VersionPolicy PREFER_REMOTE;
    public static final VersionPolicy PREFER_REMOTE_VERSION_NO_FORCE_STAGING;
    public static final int REMOTE = 1;
    public static final VersionPolicy zza;
    private static Boolean zzb = null;
    private static String zzc = null;
    private static boolean zzd = false;
    private static int zze = -1;
    private static Boolean zzf;
    private static final ThreadLocal zzg;
    private static final ThreadLocal zzh;
    private static final VersionPolicy.IVersions zzi;
    private static zzq zzk;
    private static zzr zzl;
    private final Context zzj;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
    public static class DynamiteLoaderClassLoader {
        public static ClassLoader sClassLoader;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public DynamiteLoaderClassLoader() {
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
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.DynamiteLoaderClassLoader.<init>():void");
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
    public static class LoadingException extends Exception {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ LoadingException(java.lang.String r2, com.google.android.gms.dynamite.zzp r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.LoadingException.<init>(java.lang.String, com.google.android.gms.dynamite.zzp):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ LoadingException(java.lang.String r2, java.lang.Throwable r3, com.google.android.gms.dynamite.zzp r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.LoadingException.<init>(java.lang.String, java.lang.Throwable, com.google.android.gms.dynamite.zzp):void");
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
    public interface VersionPolicy {

        /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
        public interface IVersions {
            int zza(Context context, String str);

            int zzb(Context context, String str, boolean z) throws LoadingException;
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
        public static class SelectionResult {
            public int localVersion;
            public int remoteVersion;
            public int selection;

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            public SelectionResult() {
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
                    r1.localVersion = r0
                    r1.remoteVersion = r0
                    r1.selection = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.VersionPolicy.SelectionResult.<init>():void");
            }
        }

        SelectionResult selectModule(Context context, String str, IVersions iVersions) throws LoadingException;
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
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            com.google.android.gms.dynamite.DynamiteModule.zzg = r0
            com.google.android.gms.dynamite.zzd r0 = new com.google.android.gms.dynamite.zzd
            r0.<init>()
            com.google.android.gms.dynamite.DynamiteModule.zzh = r0
            com.google.android.gms.dynamite.zze r0 = new com.google.android.gms.dynamite.zze
            r0.<init>()
            com.google.android.gms.dynamite.DynamiteModule.zzi = r0
            com.google.android.gms.dynamite.zzf r0 = new com.google.android.gms.dynamite.zzf
            r0.<init>()
            com.google.android.gms.dynamite.DynamiteModule.PREFER_REMOTE = r0
            com.google.android.gms.dynamite.zzg r0 = new com.google.android.gms.dynamite.zzg
            r0.<init>()
            com.google.android.gms.dynamite.DynamiteModule.PREFER_LOCAL = r0
            com.google.android.gms.dynamite.zzh r0 = new com.google.android.gms.dynamite.zzh
            r0.<init>()
            com.google.android.gms.dynamite.DynamiteModule.PREFER_REMOTE_VERSION_NO_FORCE_STAGING = r0
            com.google.android.gms.dynamite.zzi r0 = new com.google.android.gms.dynamite.zzi
            r0.<init>()
            com.google.android.gms.dynamite.DynamiteModule.PREFER_HIGHEST_OR_LOCAL_VERSION = r0
            com.google.android.gms.dynamite.zzj r0 = new com.google.android.gms.dynamite.zzj
            r0.<init>()
            com.google.android.gms.dynamite.DynamiteModule.PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING = r0
            com.google.android.gms.dynamite.zzk r0 = new com.google.android.gms.dynamite.zzk
            r0.<init>()
            com.google.android.gms.dynamite.DynamiteModule.PREFER_HIGHEST_OR_REMOTE_VERSION = r0
            com.google.android.gms.dynamite.zzl r0 = new com.google.android.gms.dynamite.zzl
            r0.<init>()
            com.google.android.gms.dynamite.DynamiteModule.zza = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private DynamiteModule(android.content.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r2)
            r1.zzj = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int getLocalVersion(android.content.Context r6, java.lang.String r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DynamiteModule"
            java.lang.String r1 = "Module descriptor id '"
            java.lang.String r2 = "com.google.android.gms.dynamite.descriptors."
            r3 = 0
            android.content.Context r6 = r6.getApplicationContext()     // Catch: java.lang.Exception -> L6a java.lang.ClassNotFoundException -> L7d
            java.lang.ClassLoader r6 = r6.getClassLoader()     // Catch: java.lang.Exception -> L6a java.lang.ClassNotFoundException -> L7d
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L6a java.lang.ClassNotFoundException -> L7d
            r4.<init>(r2)     // Catch: java.lang.Exception -> L6a java.lang.ClassNotFoundException -> L7d
            r4.append(r7)     // Catch: java.lang.Exception -> L6a java.lang.ClassNotFoundException -> L7d
            java.lang.String r2 = ".ModuleDescriptor"
            r4.append(r2)     // Catch: java.lang.Exception -> L6a java.lang.ClassNotFoundException -> L7d
            java.lang.String r2 = r4.toString()     // Catch: java.lang.Exception -> L6a java.lang.ClassNotFoundException -> L7d
            java.lang.Class r6 = ucu082.hLCCf3.fsTFw1.loadClass(r6, r2)     // Catch: java.lang.Exception -> L6a java.lang.ClassNotFoundException -> L7d
            java.lang.String r2 = "MODULE_ID"
            java.lang.reflect.Field r2 = r6.getDeclaredField(r2)     // Catch: java.lang.Exception -> L6a java.lang.ClassNotFoundException -> L7d
            java.lang.String r4 = "MODULE_VERSION"
            java.lang.reflect.Field r6 = r6.getDeclaredField(r4)     // Catch: java.lang.Exception -> L6a java.lang.ClassNotFoundException -> L7d
            r4 = 0
            java.lang.Object r5 = r2.get(r4)     // Catch: java.lang.Exception -> L6a java.lang.ClassNotFoundException -> L7d
            boolean r5 = com.google.android.gms.common.internal.Objects.equal(r5, r7)     // Catch: java.lang.Exception -> L6a java.lang.ClassNotFoundException -> L7d
            if (r5 != 0) goto L65
            java.lang.Object r6 = r2.get(r4)     // Catch: java.lang.Exception -> L6a java.lang.ClassNotFoundException -> L7d
            java.lang.String r6 = java.lang.String.valueOf(r6)     // Catch: java.lang.Exception -> L6a java.lang.ClassNotFoundException -> L7d
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L6a java.lang.ClassNotFoundException -> L7d
            r2.<init>(r1)     // Catch: java.lang.Exception -> L6a java.lang.ClassNotFoundException -> L7d
            r2.append(r6)     // Catch: java.lang.Exception -> L6a java.lang.ClassNotFoundException -> L7d
            java.lang.String r6 = "' didn't match expected id '"
            r2.append(r6)     // Catch: java.lang.Exception -> L6a java.lang.ClassNotFoundException -> L7d
            r2.append(r7)     // Catch: java.lang.Exception -> L6a java.lang.ClassNotFoundException -> L7d
            java.lang.String r6 = "'"
            r2.append(r6)     // Catch: java.lang.Exception -> L6a java.lang.ClassNotFoundException -> L7d
            java.lang.String r6 = r2.toString()     // Catch: java.lang.Exception -> L6a java.lang.ClassNotFoundException -> L7d
            android.util.Log.e(r0, r6)     // Catch: java.lang.Exception -> L6a java.lang.ClassNotFoundException -> L7d
            return r3
        L65:
            int r6 = r6.getInt(r4)     // Catch: java.lang.Exception -> L6a java.lang.ClassNotFoundException -> L7d
            return r6
        L6a:
            r6 = move-exception
            java.lang.String r6 = r6.getMessage()
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.String r7 = "Failed to load module descriptor class: "
            java.lang.String r6 = r7.concat(r6)
            android.util.Log.e(r0, r6)
            goto L93
        L7d:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r1 = "Local module descriptor class for "
            r6.<init>(r1)
            r6.append(r7)
            java.lang.String r7 = " not found."
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            android.util.Log.w(r0, r6)
        L93:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.getLocalVersion(android.content.Context, java.lang.String):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int getRemoteVersion(android.content.Context r1, java.lang.String r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            int r1 = zza(r1, r2, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.getRemoteVersion(android.content.Context, java.lang.String):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.android.gms.dynamite.DynamiteModule load(android.content.Context r20, com.google.android.gms.dynamite.DynamiteModule.VersionPolicy r21, java.lang.String r22) throws com.google.android.gms.dynamite.DynamiteModule.LoadingException {
        /*
            Method dump skipped, instruction units count: 761
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.load(android.content.Context, com.google.android.gms.dynamite.DynamiteModule$VersionPolicy, java.lang.String):com.google.android.gms.dynamite.DynamiteModule");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int zza(android.content.Context r10, java.lang.String r11, boolean r12) {
        /*
            Method dump skipped, instruction units count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.zza(android.content.Context, java.lang.String, boolean):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int zzb(android.content.Context r10, java.lang.String r11, boolean r12, boolean r13) throws com.google.android.gms.dynamite.DynamiteModule.LoadingException {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.zzb(android.content.Context, java.lang.String, boolean, boolean):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.android.gms.dynamite.DynamiteModule zzc(android.content.Context r1, java.lang.String r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Selected local version of "
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r2 = r0.concat(r2)
            java.lang.String r0 = "DynamiteModule"
            android.util.Log.i(r0, r2)
            com.google.android.gms.dynamite.DynamiteModule r2 = new com.google.android.gms.dynamite.DynamiteModule
            android.content.Context r1 = r1.getApplicationContext()
            r2.<init>(r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.zzc(android.content.Context, java.lang.String):com.google.android.gms.dynamite.DynamiteModule");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void zzd(java.lang.ClassLoader r3) throws com.google.android.gms.dynamite.DynamiteModule.LoadingException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.String r1 = "com.google.android.gms.dynamiteloader.DynamiteLoaderV2"
            java.lang.Class r3 = ucu082.hLCCf3.fsTFw1.loadClass(r3, r1)     // Catch: java.lang.NoSuchMethodException -> L34 java.lang.reflect.InvocationTargetException -> L36 java.lang.InstantiationException -> L38 java.lang.IllegalAccessException -> L3a java.lang.ClassNotFoundException -> L3c
            r1 = 0
            java.lang.Class[] r2 = new java.lang.Class[r1]     // Catch: java.lang.NoSuchMethodException -> L34 java.lang.reflect.InvocationTargetException -> L36 java.lang.InstantiationException -> L38 java.lang.IllegalAccessException -> L3a java.lang.ClassNotFoundException -> L3c
            java.lang.reflect.Constructor r3 = r3.getConstructor(r2)     // Catch: java.lang.NoSuchMethodException -> L34 java.lang.reflect.InvocationTargetException -> L36 java.lang.InstantiationException -> L38 java.lang.IllegalAccessException -> L3a java.lang.ClassNotFoundException -> L3c
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.NoSuchMethodException -> L34 java.lang.reflect.InvocationTargetException -> L36 java.lang.InstantiationException -> L38 java.lang.IllegalAccessException -> L3a java.lang.ClassNotFoundException -> L3c
            java.lang.Object r3 = r3.newInstance(r1)     // Catch: java.lang.NoSuchMethodException -> L34 java.lang.reflect.InvocationTargetException -> L36 java.lang.InstantiationException -> L38 java.lang.IllegalAccessException -> L3a java.lang.ClassNotFoundException -> L3c
            android.os.IBinder r3 = (android.os.IBinder) r3     // Catch: java.lang.NoSuchMethodException -> L34 java.lang.reflect.InvocationTargetException -> L36 java.lang.InstantiationException -> L38 java.lang.IllegalAccessException -> L3a java.lang.ClassNotFoundException -> L3c
            if (r3 != 0) goto L1f
            r1 = r0
            goto L31
        L1f:
            java.lang.String r1 = "com.google.android.gms.dynamite.IDynamiteLoaderV2"
            android.os.IInterface r1 = r3.queryLocalInterface(r1)     // Catch: java.lang.NoSuchMethodException -> L34 java.lang.reflect.InvocationTargetException -> L36 java.lang.InstantiationException -> L38 java.lang.IllegalAccessException -> L3a java.lang.ClassNotFoundException -> L3c
            boolean r2 = r1 instanceof com.google.android.gms.dynamite.zzr     // Catch: java.lang.NoSuchMethodException -> L34 java.lang.reflect.InvocationTargetException -> L36 java.lang.InstantiationException -> L38 java.lang.IllegalAccessException -> L3a java.lang.ClassNotFoundException -> L3c
            if (r2 == 0) goto L2c
            com.google.android.gms.dynamite.zzr r1 = (com.google.android.gms.dynamite.zzr) r1     // Catch: java.lang.NoSuchMethodException -> L34 java.lang.reflect.InvocationTargetException -> L36 java.lang.InstantiationException -> L38 java.lang.IllegalAccessException -> L3a java.lang.ClassNotFoundException -> L3c
            goto L31
        L2c:
            com.google.android.gms.dynamite.zzr r1 = new com.google.android.gms.dynamite.zzr     // Catch: java.lang.NoSuchMethodException -> L34 java.lang.reflect.InvocationTargetException -> L36 java.lang.InstantiationException -> L38 java.lang.IllegalAccessException -> L3a java.lang.ClassNotFoundException -> L3c
            r1.<init>(r3)     // Catch: java.lang.NoSuchMethodException -> L34 java.lang.reflect.InvocationTargetException -> L36 java.lang.InstantiationException -> L38 java.lang.IllegalAccessException -> L3a java.lang.ClassNotFoundException -> L3c
        L31:
            com.google.android.gms.dynamite.DynamiteModule.zzl = r1     // Catch: java.lang.NoSuchMethodException -> L34 java.lang.reflect.InvocationTargetException -> L36 java.lang.InstantiationException -> L38 java.lang.IllegalAccessException -> L3a java.lang.ClassNotFoundException -> L3c
            return
        L34:
            r3 = move-exception
            goto L3d
        L36:
            r3 = move-exception
            goto L3d
        L38:
            r3 = move-exception
            goto L3d
        L3a:
            r3 = move-exception
            goto L3d
        L3c:
            r3 = move-exception
        L3d:
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r1 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException
            java.lang.String r2 = "Failed to instantiate dynamite loader"
            r1.<init>(r2, r3, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.zzd(java.lang.ClassLoader):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean zze(android.database.Cursor r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.ThreadLocal r0 = com.google.android.gms.dynamite.DynamiteModule.zzg
            java.lang.Object r0 = r0.get()
            com.google.android.gms.dynamite.zzn r0 = (com.google.android.gms.dynamite.zzn) r0
            if (r0 == 0) goto L17
            android.database.Cursor r1 = r0.zza
            if (r1 != 0) goto L17
            r0.zza = r2
            r2 = 1
            return r2
        L17:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.zze(android.database.Cursor):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean zzf(android.content.Context r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1 = 0
            boolean r0 = r0.equals(r1)
            r1 = 1
            if (r0 == 0) goto L10
            return r1
        L10:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.lang.Boolean r2 = com.google.android.gms.dynamite.DynamiteModule.zzf
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L1b
            return r1
        L1b:
            java.lang.Boolean r0 = com.google.android.gms.dynamite.DynamiteModule.zzf
            java.lang.String r2 = "DynamiteModule"
            r3 = 0
            if (r0 != 0) goto L67
            android.content.pm.PackageManager r0 = r6.getPackageManager()
            java.lang.String r4 = "com.google.android.gms.chimera"
            android.content.pm.ProviderInfo r0 = r0.resolveContentProvider(r4, r3)
            com.google.android.gms.common.GoogleApiAvailabilityLight r4 = com.google.android.gms.common.GoogleApiAvailabilityLight.getInstance()
            r5 = 10000000(0x989680, float:1.4012985E-38)
            int r6 = r4.isGooglePlayServicesAvailable(r6, r5)
            if (r6 != 0) goto L46
            if (r0 == 0) goto L46
            java.lang.String r6 = "com.google.android.gms"
            java.lang.String r4 = r0.packageName
            boolean r6 = r6.equals(r4)
            if (r6 == 0) goto L46
            r3 = r1
        L46:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r3)
            com.google.android.gms.dynamite.DynamiteModule.zzf = r6
            boolean r3 = r6.booleanValue()
            if (r3 == 0) goto L67
            if (r0 == 0) goto L67
            android.content.pm.ApplicationInfo r6 = r0.applicationInfo
            if (r6 == 0) goto L67
            android.content.pm.ApplicationInfo r6 = r0.applicationInfo
            int r6 = r6.flags
            r6 = r6 & 129(0x81, float:1.81E-43)
            if (r6 != 0) goto L67
            java.lang.String r6 = "Non-system-image GmsCore APK, forcing V1"
            android.util.Log.i(r2, r6)
            com.google.android.gms.dynamite.DynamiteModule.zzd = r1
        L67:
            if (r3 != 0) goto L6e
            java.lang.String r6 = "Invalid GmsCore APK, remote loading disabled."
            android.util.Log.e(r2, r6)
        L6e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.zzf(android.content.Context):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.android.gms.dynamite.zzq zzg(android.content.Context r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Failed to load IDynamiteLoader from GmsCore: "
            java.lang.Class<com.google.android.gms.dynamite.DynamiteModule> r1 = com.google.android.gms.dynamite.DynamiteModule.class
            monitor-enter(r1)
            com.google.android.gms.dynamite.zzq r2 = com.google.android.gms.dynamite.DynamiteModule.zzk     // Catch: java.lang.Throwable -> L5c
            if (r2 == 0) goto L10
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5c
            return r2
        L10:
            r2 = 0
            java.lang.String r3 = "com.google.android.gms"
            r4 = 3
            android.content.Context r5 = r5.createPackageContext(r3, r4)     // Catch: java.lang.Exception -> L44 java.lang.Throwable -> L5c
            java.lang.ClassLoader r5 = r5.getClassLoader()     // Catch: java.lang.Exception -> L44 java.lang.Throwable -> L5c
            java.lang.String r3 = "com.google.android.gms.chimera.container.DynamiteLoaderImpl"
            java.lang.Class r5 = ucu082.hLCCf3.fsTFw1.loadClass(r5, r3)     // Catch: java.lang.Exception -> L44 java.lang.Throwable -> L5c
            java.lang.Object r5 = r5.newInstance()     // Catch: java.lang.Exception -> L44 java.lang.Throwable -> L5c
            android.os.IBinder r5 = (android.os.IBinder) r5     // Catch: java.lang.Exception -> L44 java.lang.Throwable -> L5c
            if (r5 != 0) goto L2c
            r3 = r2
            goto L3e
        L2c:
            java.lang.String r3 = "com.google.android.gms.dynamite.IDynamiteLoader"
            android.os.IInterface r3 = r5.queryLocalInterface(r3)     // Catch: java.lang.Exception -> L44 java.lang.Throwable -> L5c
            boolean r4 = r3 instanceof com.google.android.gms.dynamite.zzq     // Catch: java.lang.Exception -> L44 java.lang.Throwable -> L5c
            if (r4 == 0) goto L39
            com.google.android.gms.dynamite.zzq r3 = (com.google.android.gms.dynamite.zzq) r3     // Catch: java.lang.Exception -> L44 java.lang.Throwable -> L5c
            goto L3e
        L39:
            com.google.android.gms.dynamite.zzq r3 = new com.google.android.gms.dynamite.zzq     // Catch: java.lang.Exception -> L44 java.lang.Throwable -> L5c
            r3.<init>(r5)     // Catch: java.lang.Exception -> L44 java.lang.Throwable -> L5c
        L3e:
            if (r3 == 0) goto L5a
            com.google.android.gms.dynamite.DynamiteModule.zzk = r3     // Catch: java.lang.Exception -> L44 java.lang.Throwable -> L5c
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5c
            return r3
        L44:
            r5 = move-exception
            java.lang.String r5 = r5.getMessage()     // Catch: java.lang.Throwable -> L5c
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5c
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L5c
            r3.append(r5)     // Catch: java.lang.Throwable -> L5c
            java.lang.String r5 = "DynamiteModule"
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L5c
            android.util.Log.e(r5, r0)     // Catch: java.lang.Throwable -> L5c
        L5a:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5c
            return r2
        L5c:
            r5 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5c
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.zzg(android.content.Context):com.google.android.gms.dynamite.zzq");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.content.Context getModuleContext() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r1.zzj
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.getModuleContext():android.content.Context");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.os.IBinder instantiate(java.lang.String r4) throws com.google.android.gms.dynamite.DynamiteModule.LoadingException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r3.zzj     // Catch: java.lang.IllegalAccessException -> L16 java.lang.InstantiationException -> L18 java.lang.ClassNotFoundException -> L1a
            java.lang.ClassLoader r0 = r0.getClassLoader()     // Catch: java.lang.IllegalAccessException -> L16 java.lang.InstantiationException -> L18 java.lang.ClassNotFoundException -> L1a
            java.lang.Class r0 = ucu082.hLCCf3.fsTFw1.loadClass(r0, r4)     // Catch: java.lang.IllegalAccessException -> L16 java.lang.InstantiationException -> L18 java.lang.ClassNotFoundException -> L1a
            java.lang.Object r0 = r0.newInstance()     // Catch: java.lang.IllegalAccessException -> L16 java.lang.InstantiationException -> L18 java.lang.ClassNotFoundException -> L1a
            android.os.IBinder r0 = (android.os.IBinder) r0     // Catch: java.lang.IllegalAccessException -> L16 java.lang.InstantiationException -> L18 java.lang.ClassNotFoundException -> L1a
            return r0
        L16:
            r0 = move-exception
            goto L1b
        L18:
            r0 = move-exception
            goto L1b
        L1a:
            r0 = move-exception
        L1b:
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r1 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException
            java.lang.String r2 = "Failed to instantiate module class: "
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r4 = r2.concat(r4)
            r2 = 0
            r1.<init>(r4, r0, r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.instantiate(java.lang.String):android.os.IBinder");
    }
}
