package androidx.startup;

import android.content.Context;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class AppInitializer {
    private static final String SECTION_NAME = "Startup";
    private static volatile AppInitializer sInstance;
    private static final Object sLock;
    final Context mContext;
    final Set<Class<? extends Initializer<?>>> mDiscovered;
    final Map<Class<?>, Object> mInitialized;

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
            androidx.startup.AppInitializer.sLock = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.startup.AppInitializer.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    AppInitializer(android.content.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            android.content.Context r2 = r2.getApplicationContext()
            r1.mContext = r2
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            r1.mDiscovered = r2
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r1.mInitialized = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.startup.AppInitializer.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.startup.AppInitializer getInstance(android.content.Context r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.startup.AppInitializer r0 = androidx.startup.AppInitializer.sInstance
            if (r0 != 0) goto L1c
            java.lang.Object r0 = androidx.startup.AppInitializer.sLock
            monitor-enter(r0)
            androidx.startup.AppInitializer r1 = androidx.startup.AppInitializer.sInstance     // Catch: java.lang.Throwable -> L19
            if (r1 != 0) goto L17
            androidx.startup.AppInitializer r1 = new androidx.startup.AppInitializer     // Catch: java.lang.Throwable -> L19
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L19
            androidx.startup.AppInitializer.sInstance = r1     // Catch: java.lang.Throwable -> L19
        L17:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            goto L1c
        L19:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            throw r2
        L1c:
            androidx.startup.AppInitializer r2 = androidx.startup.AppInitializer.sInstance
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.startup.AppInitializer.getInstance(android.content.Context):androidx.startup.AppInitializer");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void setDelegate(androidx.startup.AppInitializer r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = androidx.startup.AppInitializer.sLock
            monitor-enter(r0)
            androidx.startup.AppInitializer.sInstance = r1     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
            return
        Lc:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.startup.AppInitializer.setDelegate(androidx.startup.AppInitializer):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public <T> T initializeComponent(java.lang.Class<? extends androidx.startup.Initializer<T>> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r2 = r1.doInitialize(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.startup.AppInitializer.initializeComponent(java.lang.Class):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isEagerlyInitialized(java.lang.Class<? extends androidx.startup.Initializer<?>> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Set<java.lang.Class<? extends androidx.startup.Initializer<?>>> r0 = r1.mDiscovered
            boolean r2 = r0.contains(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.startup.AppInitializer.isEagerlyInitialized(java.lang.Class):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    <T> T doInitialize(java.lang.Class<? extends androidx.startup.Initializer<?>> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = androidx.startup.AppInitializer.sLock
            monitor-enter(r0)
            java.util.Map<java.lang.Class<?>, java.lang.Object> r1 = r2.mInitialized     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r1 = r1.get(r3)     // Catch: java.lang.Throwable -> L1b
            if (r1 != 0) goto L19
            java.util.HashSet r1 = new java.util.HashSet     // Catch: java.lang.Throwable -> L1b
            r1.<init>()     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r1 = r2.doInitialize(r3, r1)     // Catch: java.lang.Throwable -> L1b
        L19:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1b
            return r1
        L1b:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1b
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.startup.AppInitializer.doInitialize(java.lang.Class):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private <T> T doInitialize(java.lang.Class<? extends androidx.startup.Initializer<?>> r5, java.util.Set<java.lang.Class<?>> r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = androidx.tracing.Trace.isEnabled()
            if (r0 == 0) goto L12
            java.lang.String r0 = r5.getSimpleName()     // Catch: java.lang.Throwable -> L8c
            androidx.tracing.Trace.beginSection(r0)     // Catch: java.lang.Throwable -> L8c
        L12:
            boolean r0 = r6.contains(r5)     // Catch: java.lang.Throwable -> L8c
            if (r0 != 0) goto L78
            java.util.Map<java.lang.Class<?>, java.lang.Object> r0 = r4.mInitialized     // Catch: java.lang.Throwable -> L8c
            boolean r0 = r0.containsKey(r5)     // Catch: java.lang.Throwable -> L8c
            if (r0 != 0) goto L6e
            r6.add(r5)     // Catch: java.lang.Throwable -> L8c
            r0 = 0
            java.lang.Class[] r1 = new java.lang.Class[r0]     // Catch: java.lang.Throwable -> L67
            java.lang.reflect.Constructor r1 = r5.getDeclaredConstructor(r1)     // Catch: java.lang.Throwable -> L67
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L67
            java.lang.Object r0 = r1.newInstance(r0)     // Catch: java.lang.Throwable -> L67
            androidx.startup.Initializer r0 = (androidx.startup.Initializer) r0     // Catch: java.lang.Throwable -> L67
            java.util.List r1 = r0.dependencies()     // Catch: java.lang.Throwable -> L67
            boolean r2 = r1.isEmpty()     // Catch: java.lang.Throwable -> L67
            if (r2 != 0) goto L58
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L67
        L40:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L67
            if (r2 == 0) goto L58
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L67
            java.lang.Class r2 = (java.lang.Class) r2     // Catch: java.lang.Throwable -> L67
            java.util.Map<java.lang.Class<?>, java.lang.Object> r3 = r4.mInitialized     // Catch: java.lang.Throwable -> L67
            boolean r3 = r3.containsKey(r2)     // Catch: java.lang.Throwable -> L67
            if (r3 != 0) goto L40
            r4.doInitialize(r2, r6)     // Catch: java.lang.Throwable -> L67
            goto L40
        L58:
            android.content.Context r1 = r4.mContext     // Catch: java.lang.Throwable -> L67
            java.lang.Object r0 = r0.create(r1)     // Catch: java.lang.Throwable -> L67
            r6.remove(r5)     // Catch: java.lang.Throwable -> L67
            java.util.Map<java.lang.Class<?>, java.lang.Object> r6 = r4.mInitialized     // Catch: java.lang.Throwable -> L67
            r6.put(r5, r0)     // Catch: java.lang.Throwable -> L67
            goto L74
        L67:
            r5 = move-exception
            androidx.startup.StartupException r6 = new androidx.startup.StartupException     // Catch: java.lang.Throwable -> L8c
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L8c
            throw r6     // Catch: java.lang.Throwable -> L8c
        L6e:
            java.util.Map<java.lang.Class<?>, java.lang.Object> r6 = r4.mInitialized     // Catch: java.lang.Throwable -> L8c
            java.lang.Object r0 = r6.get(r5)     // Catch: java.lang.Throwable -> L8c
        L74:
            androidx.tracing.Trace.endSection()
            return r0
        L78:
            java.lang.String r6 = "Cannot initialize %s. Cycle detected."
            java.lang.String r5 = r5.getName()     // Catch: java.lang.Throwable -> L8c
            java.lang.Object[] r5 = new java.lang.Object[]{r5}     // Catch: java.lang.Throwable -> L8c
            java.lang.String r5 = java.lang.String.format(r6, r5)     // Catch: java.lang.Throwable -> L8c
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L8c
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L8c
            throw r6     // Catch: java.lang.Throwable -> L8c
        L8c:
            r5 = move-exception
            androidx.tracing.Trace.endSection()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.startup.AppInitializer.doInitialize(java.lang.Class, java.util.Set):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void discoverAndInitialize() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Startup"
            androidx.tracing.Trace.beginSection(r0)     // Catch: java.lang.Throwable -> L30 android.content.pm.PackageManager.NameNotFoundException -> L32
            android.content.ComponentName r0 = new android.content.ComponentName     // Catch: java.lang.Throwable -> L30 android.content.pm.PackageManager.NameNotFoundException -> L32
            android.content.Context r1 = r3.mContext     // Catch: java.lang.Throwable -> L30 android.content.pm.PackageManager.NameNotFoundException -> L32
            java.lang.String r1 = r1.getPackageName()     // Catch: java.lang.Throwable -> L30 android.content.pm.PackageManager.NameNotFoundException -> L32
            java.lang.Class<androidx.startup.InitializationProvider> r2 = androidx.startup.InitializationProvider.class
            java.lang.String r2 = r2.getName()     // Catch: java.lang.Throwable -> L30 android.content.pm.PackageManager.NameNotFoundException -> L32
            r0.<init>(r1, r2)     // Catch: java.lang.Throwable -> L30 android.content.pm.PackageManager.NameNotFoundException -> L32
            android.content.Context r1 = r3.mContext     // Catch: java.lang.Throwable -> L30 android.content.pm.PackageManager.NameNotFoundException -> L32
            android.content.pm.PackageManager r1 = r1.getPackageManager()     // Catch: java.lang.Throwable -> L30 android.content.pm.PackageManager.NameNotFoundException -> L32
            r2 = 128(0x80, float:1.8E-43)
            android.content.pm.ProviderInfo r0 = r1.getProviderInfo(r0, r2)     // Catch: java.lang.Throwable -> L30 android.content.pm.PackageManager.NameNotFoundException -> L32
            android.os.Bundle r0 = r0.metaData     // Catch: java.lang.Throwable -> L30 android.content.pm.PackageManager.NameNotFoundException -> L32
            r3.discoverAndInitialize(r0)     // Catch: java.lang.Throwable -> L30 android.content.pm.PackageManager.NameNotFoundException -> L32
            androidx.tracing.Trace.endSection()
            return
        L30:
            r0 = move-exception
            goto L39
        L32:
            r0 = move-exception
            androidx.startup.StartupException r1 = new androidx.startup.StartupException     // Catch: java.lang.Throwable -> L30
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L30
            throw r1     // Catch: java.lang.Throwable -> L30
        L39:
            androidx.tracing.Trace.endSection()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.startup.AppInitializer.discoverAndInitialize():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void discoverAndInitialize(android.os.Bundle r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r5.mContext
            int r1 = androidx.startup.R.string.androidx_startup
            java.lang.String r0 = r0.getString(r1)
            if (r6 == 0) goto L62
            java.util.HashSet r1 = new java.util.HashSet     // Catch: java.lang.ClassNotFoundException -> L5b
            r1.<init>()     // Catch: java.lang.ClassNotFoundException -> L5b
            java.util.Set r2 = r6.keySet()     // Catch: java.lang.ClassNotFoundException -> L5b
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.ClassNotFoundException -> L5b
        L1c:
            boolean r3 = r2.hasNext()     // Catch: java.lang.ClassNotFoundException -> L5b
            if (r3 == 0) goto L45
            java.lang.Object r3 = r2.next()     // Catch: java.lang.ClassNotFoundException -> L5b
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.ClassNotFoundException -> L5b
            r4 = 0
            java.lang.String r4 = r6.getString(r3, r4)     // Catch: java.lang.ClassNotFoundException -> L5b
            boolean r4 = r0.equals(r4)     // Catch: java.lang.ClassNotFoundException -> L5b
            if (r4 == 0) goto L1c
            java.lang.Class r3 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r3)     // Catch: java.lang.ClassNotFoundException -> L5b
            java.lang.Class<androidx.startup.Initializer> r4 = androidx.startup.Initializer.class
            boolean r4 = r4.isAssignableFrom(r3)     // Catch: java.lang.ClassNotFoundException -> L5b
            if (r4 == 0) goto L1c
            java.util.Set<java.lang.Class<? extends androidx.startup.Initializer<?>>> r4 = r5.mDiscovered     // Catch: java.lang.ClassNotFoundException -> L5b
            r4.add(r3)     // Catch: java.lang.ClassNotFoundException -> L5b
            goto L1c
        L45:
            java.util.Set<java.lang.Class<? extends androidx.startup.Initializer<?>>> r6 = r5.mDiscovered     // Catch: java.lang.ClassNotFoundException -> L5b
            java.util.Iterator r6 = r6.iterator()     // Catch: java.lang.ClassNotFoundException -> L5b
        L4b:
            boolean r0 = r6.hasNext()     // Catch: java.lang.ClassNotFoundException -> L5b
            if (r0 == 0) goto L62
            java.lang.Object r0 = r6.next()     // Catch: java.lang.ClassNotFoundException -> L5b
            java.lang.Class r0 = (java.lang.Class) r0     // Catch: java.lang.ClassNotFoundException -> L5b
            r5.doInitialize(r0, r1)     // Catch: java.lang.ClassNotFoundException -> L5b
            goto L4b
        L5b:
            r6 = move-exception
            androidx.startup.StartupException r0 = new androidx.startup.StartupException
            r0.<init>(r6)
            throw r0
        L62:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.startup.AppInitializer.discoverAndInitialize(android.os.Bundle):void");
    }
}
