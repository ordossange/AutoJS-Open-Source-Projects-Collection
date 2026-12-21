package androidx.multidex;

import dalvik.system.DexFile;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class MultiDex {
    private static final String CODE_CACHE_NAME = "code_cache";
    private static final String CODE_CACHE_SECONDARY_FOLDER_NAME = "secondary-dexes";
    private static final boolean IS_VM_MULTIDEX_CAPABLE;
    private static final int MAX_SUPPORTED_SDK_VERSION = 20;
    private static final int MIN_SDK_VERSION = 4;
    private static final String NO_KEY_PREFIX = "";
    private static final String OLD_SECONDARY_FOLDER_NAME = "secondary-dexes";
    static final String TAG = "MultiDex";
    private static final int VM_WITH_MULTIDEX_VERSION_MAJOR = 2;
    private static final int VM_WITH_MULTIDEX_VERSION_MINOR = 1;
    private static final Set<File> installedApk;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.lang.reflect.Field access$000(java.lang.Object r1, java.lang.String r2) throws java.lang.NoSuchFieldException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.reflect.Field r1 = findField(r1, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.access$000(java.lang.Object, java.lang.String):java.lang.reflect.Field");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$100(java.lang.Object r1, java.lang.String r2, java.lang.Object[] r3) throws java.lang.NoSuchFieldException, java.lang.IllegalArgumentException, java.lang.IllegalAccessException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            expandFieldArray(r1, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.access$100(java.lang.Object, java.lang.String, java.lang.Object[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.lang.reflect.Method access$200(java.lang.Object r1, java.lang.String r2, java.lang.Class[] r3) throws java.lang.NoSuchMethodException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.reflect.Method r1 = findMethod(r1, r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.access$200(java.lang.Object, java.lang.String, java.lang.Class[]):java.lang.reflect.Method");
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
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            androidx.multidex.MultiDex.installedApk = r0
            java.lang.String r0 = "java.vm.version"
            java.lang.String r0 = java.lang.System.getProperty(r0)
            boolean r0 = isVMMultidexCapable(r0)
            androidx.multidex.MultiDex.IS_VM_MULTIDEX_CAPABLE = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private MultiDex() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void install(android.content.Context r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Installing application"
            java.lang.String r1 = "MultiDex"
            android.util.Log.i(r1, r0)
            boolean r0 = androidx.multidex.MultiDex.IS_VM_MULTIDEX_CAPABLE
            if (r0 == 0) goto L16
            java.lang.String r8 = "VM has multidex support, MultiDex support library is disabled."
            android.util.Log.i(r1, r8)
            return
        L16:
            android.content.pm.ApplicationInfo r0 = getApplicationInfo(r8)     // Catch: java.lang.Exception -> L3f
            if (r0 != 0) goto L22
            java.lang.String r8 = "No ApplicationInfo available, i.e. running on a test Context: MultiDex support library is disabled."
            android.util.Log.i(r1, r8)     // Catch: java.lang.Exception -> L3f
            return
        L22:
            java.io.File r3 = new java.io.File     // Catch: java.lang.Exception -> L3f
            java.lang.String r2 = r0.sourceDir     // Catch: java.lang.Exception -> L3f
            r3.<init>(r2)     // Catch: java.lang.Exception -> L3f
            java.io.File r4 = new java.io.File     // Catch: java.lang.Exception -> L3f
            java.lang.String r0 = r0.dataDir     // Catch: java.lang.Exception -> L3f
            r4.<init>(r0)     // Catch: java.lang.Exception -> L3f
            java.lang.String r5 = "secondary-dexes"
            java.lang.String r6 = ""
            r7 = 1
            r2 = r8
            doInstallation(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> L3f
            java.lang.String r8 = "install done"
            android.util.Log.i(r1, r8)
            return
        L3f:
            r8 = move-exception
            java.lang.String r0 = "MultiDex installation failure"
            android.util.Log.e(r1, r0, r8)
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "MultiDex installation failed ("
            r1.<init>(r2)
            java.lang.String r8 = r8.getMessage()
            java.lang.StringBuilder r8 = r1.append(r8)
            java.lang.String r1 = ")."
            java.lang.StringBuilder r8 = r8.append(r1)
            java.lang.String r8 = r8.toString()
            r0.<init>(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.install(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void installInstrumentation(android.content.Context r14, android.content.Context r15) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Installing instrumentation"
            java.lang.String r1 = "MultiDex"
            android.util.Log.i(r1, r0)
            boolean r0 = androidx.multidex.MultiDex.IS_VM_MULTIDEX_CAPABLE
            if (r0 == 0) goto L16
            java.lang.String r14 = "VM has multidex support, MultiDex support library is disabled."
            android.util.Log.i(r1, r14)
            return
        L16:
            android.content.pm.ApplicationInfo r0 = getApplicationInfo(r14)     // Catch: java.lang.Exception -> L82
            if (r0 != 0) goto L22
            java.lang.String r14 = "No ApplicationInfo available for instrumentation, i.e. running on a test Context: MultiDex support library is disabled."
            android.util.Log.i(r1, r14)     // Catch: java.lang.Exception -> L82
            return
        L22:
            android.content.pm.ApplicationInfo r2 = getApplicationInfo(r15)     // Catch: java.lang.Exception -> L82
            if (r2 != 0) goto L2e
            java.lang.String r14 = "No ApplicationInfo available, i.e. running on a test Context: MultiDex support library is disabled."
            android.util.Log.i(r1, r14)     // Catch: java.lang.Exception -> L82
            return
        L2e:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L82
            r3.<init>()     // Catch: java.lang.Exception -> L82
            java.lang.String r14 = r14.getPackageName()     // Catch: java.lang.Exception -> L82
            java.lang.StringBuilder r14 = r3.append(r14)     // Catch: java.lang.Exception -> L82
            java.lang.String r3 = "."
            java.lang.StringBuilder r14 = r14.append(r3)     // Catch: java.lang.Exception -> L82
            java.lang.String r7 = r14.toString()     // Catch: java.lang.Exception -> L82
            java.io.File r10 = new java.io.File     // Catch: java.lang.Exception -> L82
            java.lang.String r14 = r2.dataDir     // Catch: java.lang.Exception -> L82
            r10.<init>(r14)     // Catch: java.lang.Exception -> L82
            java.io.File r4 = new java.io.File     // Catch: java.lang.Exception -> L82
            java.lang.String r14 = r0.sourceDir     // Catch: java.lang.Exception -> L82
            r4.<init>(r14)     // Catch: java.lang.Exception -> L82
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L82
            r14.<init>()     // Catch: java.lang.Exception -> L82
            java.lang.StringBuilder r14 = r14.append(r7)     // Catch: java.lang.Exception -> L82
            java.lang.String r0 = "secondary-dexes"
            java.lang.StringBuilder r14 = r14.append(r0)     // Catch: java.lang.Exception -> L82
            java.lang.String r6 = r14.toString()     // Catch: java.lang.Exception -> L82
            r8 = 0
            r3 = r15
            r5 = r10
            doInstallation(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L82
            java.io.File r9 = new java.io.File     // Catch: java.lang.Exception -> L82
            java.lang.String r14 = r2.sourceDir     // Catch: java.lang.Exception -> L82
            r9.<init>(r14)     // Catch: java.lang.Exception -> L82
            java.lang.String r11 = "secondary-dexes"
            java.lang.String r12 = ""
            r13 = 0
            r8 = r15
            doInstallation(r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Exception -> L82
            java.lang.String r14 = "Installation done"
            android.util.Log.i(r1, r14)
            return
        L82:
            r14 = move-exception
            java.lang.String r15 = "MultiDex installation failure"
            android.util.Log.e(r1, r15, r14)
            java.lang.RuntimeException r15 = new java.lang.RuntimeException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MultiDex installation failed ("
            r0.<init>(r1)
            java.lang.String r14 = r14.getMessage()
            java.lang.StringBuilder r14 = r0.append(r14)
            java.lang.String r0 = ")."
            java.lang.StringBuilder r14 = r14.append(r0)
            java.lang.String r14 = r14.toString()
            r15.<init>(r14)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.installInstrumentation(android.content.Context, android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void doInstallation(android.content.Context r5, java.io.File r6, java.io.File r7, java.lang.String r8, java.lang.String r9, boolean r10) throws java.io.IOException, java.lang.IllegalArgumentException, java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.reflect.InvocationTargetException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.ClassNotFoundException, java.lang.InstantiationException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = ": SDK version higher than 20 should be backed by runtime with built-in multidex capabilty but it's not the case here: java.vm.version=\""
            java.lang.String r1 = "MultiDex is not guaranteed to work in SDK version "
            java.util.Set<java.io.File> r2 = androidx.multidex.MultiDex.installedApk
            monitor-enter(r2)
            boolean r3 = r2.contains(r6)     // Catch: java.lang.Throwable -> L88
            if (r3 == 0) goto L14
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L88
            return
        L14:
            r2.add(r6)     // Catch: java.lang.Throwable -> L88
            java.lang.String r3 = "MultiDex"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L88
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L88
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L88
            java.lang.StringBuilder r1 = r4.append(r1)     // Catch: java.lang.Throwable -> L88
            java.lang.StringBuilder r0 = r1.append(r0)     // Catch: java.lang.Throwable -> L88
            java.lang.String r1 = "java.vm.version"
            java.lang.String r1 = java.lang.System.getProperty(r1)     // Catch: java.lang.Throwable -> L88
            java.lang.StringBuilder r0 = r0.append(r1)     // Catch: java.lang.Throwable -> L88
            java.lang.String r1 = "\""
            java.lang.StringBuilder r0 = r0.append(r1)     // Catch: java.lang.Throwable -> L88
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L88
            android.util.Log.w(r3, r0)     // Catch: java.lang.Throwable -> L88
            java.lang.ClassLoader r0 = getDexClassloader(r5)     // Catch: java.lang.Throwable -> L88
            if (r0 != 0) goto L47
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L88
            return
        L47:
            clearOldDexDir(r5)     // Catch: java.lang.Throwable -> L4b
            goto L53
        L4b:
            r1 = move-exception
            java.lang.String r3 = "MultiDex"
            java.lang.String r4 = "Something went wrong when trying to clear old MultiDex extraction, continuing without cleaning."
            android.util.Log.w(r3, r4, r1)     // Catch: java.lang.Throwable -> L88
        L53:
            java.io.File r7 = getDexDir(r5, r7, r8)     // Catch: java.lang.Throwable -> L88
            androidx.multidex.MultiDexExtractor r8 = new androidx.multidex.MultiDexExtractor     // Catch: java.lang.Throwable -> L88
            r8.<init>(r6, r7)     // Catch: java.lang.Throwable -> L88
            r6 = 0
            java.util.List r6 = r8.load(r5, r9, r6)     // Catch: java.lang.Throwable -> L83
            installSecondaryDexes(r0, r7, r6)     // Catch: java.io.IOException -> L65 java.lang.Throwable -> L83
            goto L77
        L65:
            r6 = move-exception
            if (r10 == 0) goto L82
            java.lang.String r10 = "MultiDex"
            java.lang.String r1 = "Failed to install extracted secondary dex files, retrying with forced extraction"
            android.util.Log.w(r10, r1, r6)     // Catch: java.lang.Throwable -> L83
            r6 = 1
            java.util.List r5 = r8.load(r5, r9, r6)     // Catch: java.lang.Throwable -> L83
            installSecondaryDexes(r0, r7, r5)     // Catch: java.lang.Throwable -> L83
        L77:
            r8.close()     // Catch: java.io.IOException -> L7c java.lang.Throwable -> L88
            r5 = 0
            goto L7d
        L7c:
            r5 = move-exception
        L7d:
            if (r5 != 0) goto L81
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L88
            return
        L81:
            throw r5     // Catch: java.lang.Throwable -> L88
        L82:
            throw r6     // Catch: java.lang.Throwable -> L83
        L83:
            r5 = move-exception
            r8.close()     // Catch: java.io.IOException -> L87 java.lang.Throwable -> L88
        L87:
            throw r5     // Catch: java.lang.Throwable -> L88
        L88:
            r5 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L88
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.doInstallation(android.content.Context, java.io.File, java.io.File, java.lang.String, java.lang.String, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.ClassLoader getDexClassloader(android.content.Context r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "MultiDex"
            r1 = 0
            java.lang.ClassLoader r3 = r3.getClassLoader()     // Catch: java.lang.RuntimeException -> L17
            boolean r2 = r3 instanceof dalvik.system.BaseDexClassLoader
            if (r2 == 0) goto L11
            return r3
        L11:
            java.lang.String r3 = "Context class loader is null or not dex-capable. Must be running in test mode. Skip patching."
            android.util.Log.e(r0, r3)
            return r1
        L17:
            r3 = move-exception
            java.lang.String r2 = "Failure while trying to obtain Context class loader. Must be running in test mode. Skip patching."
            android.util.Log.w(r0, r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.getDexClassloader(android.content.Context):java.lang.ClassLoader");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static android.content.pm.ApplicationInfo getApplicationInfo(android.content.Context r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.pm.ApplicationInfo r2 = r2.getApplicationInfo()     // Catch: java.lang.RuntimeException -> La
            return r2
        La:
            r2 = move-exception
            java.lang.String r0 = "MultiDex"
            java.lang.String r1 = "Failure while trying to obtain ApplicationInfo from Context. Must be running in test mode. Skip patching."
            android.util.Log.w(r0, r1, r2)
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.getApplicationInfo(android.content.Context):android.content.pm.ApplicationInfo");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static boolean isVMMultidexCapable(java.lang.String r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r5 == 0) goto L3b
            java.util.StringTokenizer r1 = new java.util.StringTokenizer
            java.lang.String r2 = "."
            r1.<init>(r5, r2)
            boolean r2 = r1.hasMoreTokens()
            r3 = 0
            if (r2 == 0) goto L1b
            java.lang.String r2 = r1.nextToken()
            goto L1c
        L1b:
            r2 = r3
        L1c:
            boolean r4 = r1.hasMoreTokens()
            if (r4 == 0) goto L26
            java.lang.String r3 = r1.nextToken()
        L26:
            if (r2 == 0) goto L3b
            if (r3 == 0) goto L3b
            int r1 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.NumberFormatException -> L3b
            int r2 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.NumberFormatException -> L3b
            r3 = 1
            r4 = 2
            if (r1 > r4) goto L3a
            if (r1 != r4) goto L3b
            if (r2 < r3) goto L3b
        L3a:
            r0 = r3
        L3b:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "VM with version "
            r1.<init>(r2)
            java.lang.StringBuilder r5 = r1.append(r5)
            if (r0 == 0) goto L4b
            java.lang.String r1 = " has multidex support"
            goto L4d
        L4b:
            java.lang.String r1 = " does not have multidex support"
        L4d:
            java.lang.StringBuilder r5 = r5.append(r1)
            java.lang.String r5 = r5.toString()
            java.lang.String r1 = "MultiDex"
            android.util.Log.i(r1, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.isVMMultidexCapable(java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void installSecondaryDexes(java.lang.ClassLoader r1, java.io.File r2, java.util.List<? extends java.io.File> r3) throws java.lang.IllegalArgumentException, java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.reflect.InvocationTargetException, java.lang.NoSuchMethodException, java.io.IOException, java.lang.SecurityException, java.lang.ClassNotFoundException, java.lang.InstantiationException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto Le
            androidx.multidex.MultiDex.V19.install(r1, r3, r2)
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.installSecondaryDexes(java.lang.ClassLoader, java.io.File, java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.reflect.Field findField(java.lang.Object r3, java.lang.String r4) throws java.lang.NoSuchFieldException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class r0 = r3.getClass()
        L9:
            if (r0 == 0) goto L1f
            java.lang.reflect.Field r1 = r0.getDeclaredField(r4)     // Catch: java.lang.NoSuchFieldException -> L1a
            boolean r2 = r1.isAccessible()     // Catch: java.lang.NoSuchFieldException -> L1a
            if (r2 != 0) goto L19
            r2 = 1
            r1.setAccessible(r2)     // Catch: java.lang.NoSuchFieldException -> L1a
        L19:
            return r1
        L1a:
            java.lang.Class r0 = r0.getSuperclass()
            goto L9
        L1f:
            java.lang.NoSuchFieldException r0 = new java.lang.NoSuchFieldException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Field "
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r1 = " not found in "
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.Class r3 = r3.getClass()
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.findField(java.lang.Object, java.lang.String):java.lang.reflect.Field");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.reflect.Method findMethod(java.lang.Object r3, java.lang.String r4, java.lang.Class<?>... r5) throws java.lang.NoSuchMethodException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class r0 = r3.getClass()
        L9:
            if (r0 == 0) goto L1f
            java.lang.reflect.Method r1 = ucu082.y1W6L6.hAAsG3.f6ISi2(r0, r4, r5)     // Catch: java.lang.NoSuchMethodException -> L1a
            boolean r2 = r1.isAccessible()     // Catch: java.lang.NoSuchMethodException -> L1a
            if (r2 != 0) goto L19
            r2 = 1
            r1.setAccessible(r2)     // Catch: java.lang.NoSuchMethodException -> L1a
        L19:
            return r1
        L1a:
            java.lang.Class r0 = r0.getSuperclass()
            goto L9
        L1f:
            java.lang.NoSuchMethodException r0 = new java.lang.NoSuchMethodException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Method "
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r1 = " with parameters "
            java.lang.StringBuilder r4 = r4.append(r1)
            java.util.List r5 = java.util.Arrays.asList(r5)
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r5 = " not found in "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.Class r3 = r3.getClass()
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.findMethod(java.lang.Object, java.lang.String, java.lang.Class[]):java.lang.reflect.Method");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void expandFieldArray(java.lang.Object r4, java.lang.String r5, java.lang.Object[] r6) throws java.lang.NoSuchFieldException, java.lang.IllegalArgumentException, java.lang.IllegalAccessException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.reflect.Field r5 = findField(r4, r5)
            java.lang.Object r0 = r5.get(r4)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            java.lang.Class r1 = r0.getClass()
            java.lang.Class r1 = r1.getComponentType()
            int r2 = r0.length
            int r3 = r6.length
            int r2 = r2 + r3
            java.lang.Object r1 = java.lang.reflect.Array.newInstance(r1, r2)
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            int r2 = r0.length
            r3 = 0
            java.lang.System.arraycopy(r0, r3, r1, r3, r2)
            int r0 = r0.length
            int r2 = r6.length
            java.lang.System.arraycopy(r6, r3, r1, r0, r2)
            r5.set(r4, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.expandFieldArray(java.lang.Object, java.lang.String, java.lang.Object[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void clearOldDexDir(android.content.Context r8) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.clearOldDexDir(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.io.File getDexDir(android.content.Context r2, java.io.File r3, java.lang.String r4) throws java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.File r0 = new java.io.File
            java.lang.String r1 = "code_cache"
            r0.<init>(r3, r1)
            mkdirChecked(r0)     // Catch: java.io.IOException -> L10
            goto L1c
        L10:
            java.io.File r0 = new java.io.File
            java.io.File r2 = r2.getFilesDir()
            r0.<init>(r2, r1)
            mkdirChecked(r0)
        L1c:
            java.io.File r2 = new java.io.File
            r2.<init>(r0, r4)
            mkdirChecked(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.getDexDir(android.content.Context, java.io.File, java.lang.String):java.io.File");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void mkdirChecked(java.io.File r4) throws java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.mkdir()
            boolean r0 = r4.isDirectory()
            if (r0 != 0) goto La6
            java.io.File r0 = r4.getParentFile()
            java.lang.String r1 = "Failed to create dir "
            java.lang.String r2 = "MultiDex"
            if (r0 != 0) goto L33
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            java.lang.String r1 = r4.getPath()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ". Parent file is null."
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            android.util.Log.e(r2, r0)
            goto L8d
        L33:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r1)
            java.lang.String r1 = r4.getPath()
            java.lang.StringBuilder r1 = r3.append(r1)
            java.lang.String r3 = ". parent file is a dir "
            java.lang.StringBuilder r1 = r1.append(r3)
            boolean r3 = r0.isDirectory()
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r3 = ", a file "
            java.lang.StringBuilder r1 = r1.append(r3)
            boolean r3 = r0.isFile()
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r3 = ", exists "
            java.lang.StringBuilder r1 = r1.append(r3)
            boolean r3 = r0.exists()
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r3 = ", readable "
            java.lang.StringBuilder r1 = r1.append(r3)
            boolean r3 = r0.canRead()
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r3 = ", writable "
            java.lang.StringBuilder r1 = r1.append(r3)
            boolean r0 = r0.canWrite()
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r0 = r0.toString()
            android.util.Log.e(r2, r0)
        L8d:
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Failed to create directory "
            r1.<init>(r2)
            java.lang.String r4 = r4.getPath()
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        La6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.mkdirChecked(java.io.File):void");
    }

    private static final class V19 {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private V19() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.V19.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void install(java.lang.ClassLoader r5, java.util.List<? extends java.io.File> r6, java.io.File r7) throws java.lang.IllegalArgumentException, java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.reflect.InvocationTargetException, java.lang.NoSuchMethodException, java.io.IOException {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = "pathList"
                java.lang.reflect.Field r0 = androidx.multidex.MultiDex.access$000(r5, r0)
                java.lang.Object r5 = r0.get(r5)
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>(r6)
                java.lang.Object[] r6 = makeDexElements(r5, r1, r7, r0)
                java.lang.String r7 = "dexElements"
                androidx.multidex.MultiDex.access$100(r5, r7, r6)
                int r6 = r0.size()
                if (r6 <= 0) goto L86
                java.util.Iterator r6 = r0.iterator()
            L2c:
                boolean r7 = r6.hasNext()
                if (r7 == 0) goto L40
                java.lang.Object r7 = r6.next()
                java.io.IOException r7 = (java.io.IOException) r7
                java.lang.String r1 = "MultiDex"
                java.lang.String r2 = "Exception in makeDexElement"
                android.util.Log.w(r1, r2, r7)
                goto L2c
            L40:
                java.lang.String r6 = "dexElementsSuppressedExceptions"
                java.lang.reflect.Field r6 = androidx.multidex.MultiDex.access$000(r5, r6)
                java.lang.Object r7 = r6.get(r5)
                java.io.IOException[] r7 = (java.io.IOException[]) r7
                java.io.IOException[] r7 = (java.io.IOException[]) r7
                r1 = 0
                if (r7 != 0) goto L5e
                int r7 = r0.size()
                java.io.IOException[] r7 = new java.io.IOException[r7]
                java.lang.Object[] r7 = r0.toArray(r7)
                java.io.IOException[] r7 = (java.io.IOException[]) r7
                goto L72
            L5e:
                int r2 = r0.size()
                int r3 = r7.length
                int r2 = r2 + r3
                java.io.IOException[] r2 = new java.io.IOException[r2]
                r0.toArray(r2)
                int r3 = r0.size()
                int r4 = r7.length
                java.lang.System.arraycopy(r7, r1, r2, r3, r4)
                r7 = r2
            L72:
                r6.set(r5, r7)
                java.io.IOException r5 = new java.io.IOException
                java.lang.String r6 = "I/O exception during makeDexElement"
                r5.<init>(r6)
                java.lang.Object r6 = r0.get(r1)
                java.lang.Throwable r6 = (java.lang.Throwable) r6
                r5.initCause(r6)
                throw r5
            L86:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.V19.install(java.lang.ClassLoader, java.util.List, java.io.File):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static java.lang.Object[] makeDexElements(java.lang.Object r3, java.util.ArrayList<java.io.File> r4, java.io.File r5, java.util.ArrayList<java.io.IOException> r6) throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException, java.lang.NoSuchMethodException {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 3
                java.lang.Class[] r0 = new java.lang.Class[r0]
                r1 = 0
                java.lang.Class<java.util.ArrayList> r2 = java.util.ArrayList.class
                r0[r1] = r2
                r1 = 1
                java.lang.Class<java.io.File> r2 = java.io.File.class
                r0[r1] = r2
                r1 = 2
                java.lang.Class<java.util.ArrayList> r2 = java.util.ArrayList.class
                r0[r1] = r2
                java.lang.String r1 = "makeDexElements"
                java.lang.reflect.Method r0 = androidx.multidex.MultiDex.access$200(r3, r1, r0)
                java.lang.Object[] r4 = new java.lang.Object[]{r4, r5, r6}
                java.lang.Object r3 = r0.invoke(r3, r4)
                java.lang.Object[] r3 = (java.lang.Object[]) r3
                java.lang.Object[] r3 = (java.lang.Object[]) r3
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.V19.makeDexElements(java.lang.Object, java.util.ArrayList, java.io.File, java.util.ArrayList):java.lang.Object[]");
        }
    }

    private static final class V14 {
        private static final int EXTRACTED_SUFFIX_LENGTH;
        private final ElementConstructor elementConstructor;

        private interface ElementConstructor {
            Object newInstance(File file, DexFile dexFile) throws IllegalAccessException, InstantiationException, IOException, IllegalArgumentException, InvocationTargetException;
        }

        private static class ICSElementConstructor implements ElementConstructor {
            private final Constructor<?> elementConstructor;

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            ICSElementConstructor(java.lang.Class<?> r5) throws java.lang.SecurityException, java.lang.NoSuchMethodException {
                /*
                    r4 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    r4.<init>()
                    r0 = 3
                    java.lang.Class[] r0 = new java.lang.Class[r0]
                    r1 = 0
                    java.lang.Class<java.io.File> r2 = java.io.File.class
                    r0[r1] = r2
                    java.lang.Class<java.util.zip.ZipFile> r1 = java.util.zip.ZipFile.class
                    r2 = 1
                    r0[r2] = r1
                    r1 = 2
                    java.lang.Class<dalvik.system.DexFile> r3 = dalvik.system.DexFile.class
                    r0[r1] = r3
                    java.lang.reflect.Constructor r5 = r5.getConstructor(r0)
                    r4.elementConstructor = r5
                    r5.setAccessible(r2)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.V14.ICSElementConstructor.<init>(java.lang.Class):void");
            }

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            @Override // androidx.multidex.MultiDex.V14.ElementConstructor
            public java.lang.Object newInstance(java.io.File r3, dalvik.system.DexFile r4) throws java.lang.IllegalArgumentException, java.lang.InstantiationException, java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException, java.io.IOException {
                /*
                    r2 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    java.lang.reflect.Constructor<?> r0 = r2.elementConstructor
                    java.util.zip.ZipFile r1 = new java.util.zip.ZipFile
                    r1.<init>(r3)
                    java.lang.Object[] r3 = new java.lang.Object[]{r3, r1, r4}
                    java.lang.Object r3 = r0.newInstance(r3)
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.V14.ICSElementConstructor.newInstance(java.io.File, dalvik.system.DexFile):java.lang.Object");
            }
        }

        private static class JBMR11ElementConstructor implements ElementConstructor {
            private final Constructor<?> elementConstructor;

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            JBMR11ElementConstructor(java.lang.Class<?> r5) throws java.lang.SecurityException, java.lang.NoSuchMethodException {
                /*
                    r4 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    r4.<init>()
                    r0 = 3
                    java.lang.Class[] r0 = new java.lang.Class[r0]
                    r1 = 0
                    java.lang.Class<java.io.File> r2 = java.io.File.class
                    r0[r1] = r2
                    java.lang.Class<java.io.File> r1 = java.io.File.class
                    r2 = 1
                    r0[r2] = r1
                    r1 = 2
                    java.lang.Class<dalvik.system.DexFile> r3 = dalvik.system.DexFile.class
                    r0[r1] = r3
                    java.lang.reflect.Constructor r5 = r5.getConstructor(r0)
                    r4.elementConstructor = r5
                    r5.setAccessible(r2)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.V14.JBMR11ElementConstructor.<init>(java.lang.Class):void");
            }

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            @Override // androidx.multidex.MultiDex.V14.ElementConstructor
            public java.lang.Object newInstance(java.io.File r2, dalvik.system.DexFile r3) throws java.lang.IllegalArgumentException, java.lang.InstantiationException, java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
                /*
                    r1 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    java.lang.reflect.Constructor<?> r0 = r1.elementConstructor
                    java.lang.Object[] r2 = new java.lang.Object[]{r2, r2, r3}
                    java.lang.Object r2 = r0.newInstance(r2)
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.V14.JBMR11ElementConstructor.newInstance(java.io.File, dalvik.system.DexFile):java.lang.Object");
            }
        }

        private static class JBMR2ElementConstructor implements ElementConstructor {
            private final Constructor<?> elementConstructor;

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            JBMR2ElementConstructor(java.lang.Class<?> r5) throws java.lang.SecurityException, java.lang.NoSuchMethodException {
                /*
                    r4 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    r4.<init>()
                    r0 = 4
                    java.lang.Class[] r0 = new java.lang.Class[r0]
                    r1 = 0
                    java.lang.Class<java.io.File> r2 = java.io.File.class
                    r0[r1] = r2
                    java.lang.Class r1 = java.lang.Boolean.TYPE
                    r2 = 1
                    r0[r2] = r1
                    r1 = 2
                    java.lang.Class<java.io.File> r3 = java.io.File.class
                    r0[r1] = r3
                    r1 = 3
                    java.lang.Class<dalvik.system.DexFile> r3 = dalvik.system.DexFile.class
                    r0[r1] = r3
                    java.lang.reflect.Constructor r5 = r5.getConstructor(r0)
                    r4.elementConstructor = r5
                    r5.setAccessible(r2)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.V14.JBMR2ElementConstructor.<init>(java.lang.Class):void");
            }

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            @Override // androidx.multidex.MultiDex.V14.ElementConstructor
            public java.lang.Object newInstance(java.io.File r3, dalvik.system.DexFile r4) throws java.lang.IllegalArgumentException, java.lang.InstantiationException, java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
                /*
                    r2 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    java.lang.reflect.Constructor<?> r0 = r2.elementConstructor
                    java.lang.Boolean r1 = java.lang.Boolean.FALSE
                    java.lang.Object[] r3 = new java.lang.Object[]{r3, r1, r3, r4}
                    java.lang.Object r3 = r0.newInstance(r3)
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.V14.JBMR2ElementConstructor.newInstance(java.io.File, dalvik.system.DexFile):java.lang.Object");
            }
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
                java.lang.String r0 = ".zip"
                int r0 = r0.length()
                androidx.multidex.MultiDex.V14.EXTRACTED_SUFFIX_LENGTH = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.V14.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void install(java.lang.ClassLoader r3, java.util.List<? extends java.io.File> r4) throws java.io.IOException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.ClassNotFoundException, java.lang.NoSuchMethodException, java.lang.InstantiationException, java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException, java.lang.NoSuchFieldException {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = "pathList"
                java.lang.reflect.Field r0 = androidx.multidex.MultiDex.access$000(r3, r0)
                java.lang.Object r3 = r0.get(r3)
                androidx.multidex.MultiDex$V14 r0 = new androidx.multidex.MultiDex$V14
                r0.<init>()
                java.lang.Object[] r4 = r0.makeDexElements(r4)
                java.lang.String r0 = "dexElements"
                androidx.multidex.MultiDex.access$100(r3, r0, r4)     // Catch: java.lang.NoSuchFieldException -> L1e
                goto L2b
            L1e:
                r0 = move-exception
                java.lang.String r1 = "MultiDex"
                java.lang.String r2 = "Failed find field 'dexElements' attempting 'pathElements'"
                android.util.Log.w(r1, r2, r0)
                java.lang.String r0 = "pathElements"
                androidx.multidex.MultiDex.access$100(r3, r0, r4)
            L2b:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.V14.install(java.lang.ClassLoader, java.util.List):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private V14() throws java.lang.ClassNotFoundException, java.lang.SecurityException, java.lang.NoSuchMethodException {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2.<init>()
                java.lang.String r0 = "dalvik.system.DexPathList$Element"
                java.lang.Class r0 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r0)
                androidx.multidex.MultiDex$V14$ICSElementConstructor r1 = new androidx.multidex.MultiDex$V14$ICSElementConstructor     // Catch: java.lang.NoSuchMethodException -> L14
                r1.<init>(r0)     // Catch: java.lang.NoSuchMethodException -> L14
                goto L1f
            L14:
                androidx.multidex.MultiDex$V14$JBMR11ElementConstructor r1 = new androidx.multidex.MultiDex$V14$JBMR11ElementConstructor     // Catch: java.lang.NoSuchMethodException -> L1a
                r1.<init>(r0)     // Catch: java.lang.NoSuchMethodException -> L1a
                goto L1f
            L1a:
                androidx.multidex.MultiDex$V14$JBMR2ElementConstructor r1 = new androidx.multidex.MultiDex$V14$JBMR2ElementConstructor
                r1.<init>(r0)
            L1f:
                r2.elementConstructor = r1
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.V14.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private java.lang.Object[] makeDexElements(java.util.List<? extends java.io.File> r9) throws java.io.IOException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.InstantiationException, java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
            /*
                r8 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r9.size()
                java.lang.Object[] r1 = new java.lang.Object[r0]
                r2 = 0
                r3 = r2
            Ld:
                if (r3 >= r0) goto L2c
                java.lang.Object r4 = r9.get(r3)
                java.io.File r4 = (java.io.File) r4
                androidx.multidex.MultiDex$V14$ElementConstructor r5 = r8.elementConstructor
                java.lang.String r6 = r4.getPath()
                java.lang.String r7 = optimizedPathFor(r4)
                dalvik.system.DexFile r6 = dalvik.system.DexFile.loadDex(r6, r7, r2)
                java.lang.Object r4 = r5.newInstance(r4, r6)
                r1[r3] = r4
                int r3 = r3 + 1
                goto Ld
            L2c:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.V14.makeDexElements(java.util.List):java.lang.Object[]");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static java.lang.String optimizedPathFor(java.io.File r4) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.io.File r0 = r4.getParentFile()
                java.lang.String r4 = r4.getName()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                int r2 = r4.length()
                int r3 = androidx.multidex.MultiDex.V14.EXTRACTED_SUFFIX_LENGTH
                int r2 = r2 - r3
                r3 = 0
                java.lang.String r4 = r4.substring(r3, r2)
                java.lang.StringBuilder r4 = r1.append(r4)
                java.lang.String r1 = ".dex"
                java.lang.StringBuilder r4 = r4.append(r1)
                java.lang.String r4 = r4.toString()
                java.io.File r1 = new java.io.File
                r1.<init>(r0, r4)
                java.lang.String r4 = r1.getPath()
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.V14.optimizedPathFor(java.io.File):java.lang.String");
        }
    }

    private static final class V4 {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private V4() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.V4.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void install(java.lang.ClassLoader r10, java.util.List<? extends java.io.File> r11) throws java.lang.IllegalArgumentException, java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.io.IOException {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r11.size()
                java.lang.String r1 = "path"
                java.lang.reflect.Field r1 = androidx.multidex.MultiDex.access$000(r10, r1)
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.Object r3 = r1.get(r10)
                java.lang.String r3 = (java.lang.String) r3
                r2.<init>(r3)
                java.lang.String[] r3 = new java.lang.String[r0]
                java.io.File[] r4 = new java.io.File[r0]
                java.util.zip.ZipFile[] r5 = new java.util.zip.ZipFile[r0]
                dalvik.system.DexFile[] r0 = new dalvik.system.DexFile[r0]
                java.util.ListIterator r11 = r11.listIterator()
            L26:
                boolean r6 = r11.hasNext()
                if (r6 == 0) goto L69
                java.lang.Object r6 = r11.next()
                java.io.File r6 = (java.io.File) r6
                java.lang.String r7 = r6.getAbsolutePath()
                r8 = 58
                java.lang.StringBuilder r8 = r2.append(r8)
                r8.append(r7)
                int r8 = r11.previousIndex()
                r3[r8] = r7
                r4[r8] = r6
                java.util.zip.ZipFile r9 = new java.util.zip.ZipFile
                r9.<init>(r6)
                r5[r8] = r9
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                r6.<init>()
                java.lang.StringBuilder r6 = r6.append(r7)
                java.lang.String r9 = ".dex"
                java.lang.StringBuilder r6 = r6.append(r9)
                java.lang.String r6 = r6.toString()
                r9 = 0
                dalvik.system.DexFile r6 = dalvik.system.DexFile.loadDex(r7, r6, r9)
                r0[r8] = r6
                goto L26
            L69:
                java.lang.String r11 = r2.toString()
                r1.set(r10, r11)
                java.lang.String r11 = "mPaths"
                androidx.multidex.MultiDex.access$100(r10, r11, r3)
                java.lang.String r11 = "mFiles"
                androidx.multidex.MultiDex.access$100(r10, r11, r4)
                java.lang.String r11 = "mZips"
                androidx.multidex.MultiDex.access$100(r10, r11, r5)
                java.lang.String r11 = "mDexs"
                androidx.multidex.MultiDex.access$100(r10, r11, r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.multidex.MultiDex.V4.install(java.lang.ClassLoader, java.util.List):void");
        }
    }
}
