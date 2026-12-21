package com.bumptech.glide.module;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class ManifestParser {
    private static final String GLIDE_MODULE_VALUE = "GlideModule";
    private static final String TAG = "ManifestParser";
    private final Context context;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ManifestParser(android.content.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.context = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.module.ManifestParser.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<com.bumptech.glide.module.GlideModule> parse() {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Got app info metadata: "
            java.lang.String r1 = "ManifestParser"
            r2 = 3
            boolean r3 = android.util.Log.isLoggable(r1, r2)
            if (r3 == 0) goto L15
            java.lang.String r3 = "Loading Glide modules"
            android.util.Log.d(r1, r3)
        L15:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            android.content.Context r4 = r8.context     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
            android.content.pm.PackageManager r4 = r4.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
            android.content.Context r5 = r8.context     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
            java.lang.String r5 = r5.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
            r6 = 128(0x80, float:1.8E-43)
            android.content.pm.ApplicationInfo r4 = r4.getApplicationInfo(r5, r6)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
            android.os.Bundle r5 = r4.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
            if (r5 != 0) goto L3c
            boolean r0 = android.util.Log.isLoggable(r1, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
            if (r0 == 0) goto L3b
            java.lang.String r0 = "Got null app info metadata"
            android.util.Log.d(r1, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
        L3b:
            return r3
        L3c:
            r5 = 2
            boolean r5 = android.util.Log.isLoggable(r1, r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
            if (r5 == 0) goto L55
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
            r5.<init>(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
            android.os.Bundle r0 = r4.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
            java.lang.StringBuilder r0 = r5.append(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
            java.lang.String r0 = r0.toString()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
            android.util.Log.v(r1, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
        L55:
            android.os.Bundle r0 = r4.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
            java.util.Set r0 = r0.keySet()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
            java.util.Iterator r0 = r0.iterator()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
        L5f:
            boolean r5 = r0.hasNext()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
            if (r5 == 0) goto L9d
            java.lang.Object r5 = r0.next()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
            java.lang.String r5 = (java.lang.String) r5     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
            java.lang.String r6 = "GlideModule"
            android.os.Bundle r7 = r4.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
            java.lang.Object r7 = r7.get(r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
            boolean r6 = r6.equals(r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
            if (r6 == 0) goto L5f
            com.bumptech.glide.module.GlideModule r6 = parseModule(r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
            r3.add(r6)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
            boolean r6 = android.util.Log.isLoggable(r1, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
            if (r6 == 0) goto L5f
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
            r6.<init>()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
            java.lang.String r7 = "Loaded Glide module: "
            java.lang.StringBuilder r6 = r6.append(r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
            java.lang.StringBuilder r5 = r6.append(r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
            java.lang.String r5 = r5.toString()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
            android.util.Log.d(r1, r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
            goto L5f
        L9d:
            boolean r0 = android.util.Log.isLoggable(r1, r2)
            if (r0 == 0) goto La8
            java.lang.String r0 = "Finished loading Glide modules"
            android.util.Log.d(r1, r0)
        La8:
            return r3
        La9:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Unable to find metadata to parse GlideModules"
            r1.<init>(r2, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.module.ManifestParser.parse():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.bumptech.glide.module.GlideModule parseModule(java.lang.String r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class r3 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r3)     // Catch: java.lang.ClassNotFoundException -> L47
            r0 = 0
            java.lang.Class[] r1 = new java.lang.Class[r0]     // Catch: java.lang.reflect.InvocationTargetException -> L17 java.lang.NoSuchMethodException -> L1c java.lang.IllegalAccessException -> L21 java.lang.InstantiationException -> L26
            java.lang.reflect.Constructor r1 = r3.getDeclaredConstructor(r1)     // Catch: java.lang.reflect.InvocationTargetException -> L17 java.lang.NoSuchMethodException -> L1c java.lang.IllegalAccessException -> L21 java.lang.InstantiationException -> L26
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: java.lang.reflect.InvocationTargetException -> L17 java.lang.NoSuchMethodException -> L1c java.lang.IllegalAccessException -> L21 java.lang.InstantiationException -> L26
            java.lang.Object r3 = r1.newInstance(r0)     // Catch: java.lang.reflect.InvocationTargetException -> L17 java.lang.NoSuchMethodException -> L1c java.lang.IllegalAccessException -> L21 java.lang.InstantiationException -> L26
            goto L2b
        L17:
            r0 = move-exception
            throwInstantiateGlideModuleException(r3, r0)
            goto L2a
        L1c:
            r0 = move-exception
            throwInstantiateGlideModuleException(r3, r0)
            goto L2a
        L21:
            r0 = move-exception
            throwInstantiateGlideModuleException(r3, r0)
            goto L2a
        L26:
            r0 = move-exception
            throwInstantiateGlideModuleException(r3, r0)
        L2a:
            r3 = 0
        L2b:
            boolean r0 = r3 instanceof com.bumptech.glide.module.GlideModule
            if (r0 == 0) goto L32
            com.bumptech.glide.module.GlideModule r3 = (com.bumptech.glide.module.GlideModule) r3
            return r3
        L32:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected instanceof GlideModule, but found: "
            r1.<init>(r2)
            java.lang.StringBuilder r3 = r1.append(r3)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
        L47:
            r3 = move-exception
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Unable to find GlideModule implementation"
            r0.<init>(r1, r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.module.ManifestParser.parseModule(java.lang.String):com.bumptech.glide.module.GlideModule");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void throwInstantiateGlideModuleException(java.lang.Class<?> r3, java.lang.Exception r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unable to instantiate GlideModule implementation for "
            r1.<init>(r2)
            java.lang.StringBuilder r3 = r1.append(r3)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3, r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.module.ManifestParser.throwInstantiateGlideModuleException(java.lang.Class, java.lang.Exception):void");
    }
}
