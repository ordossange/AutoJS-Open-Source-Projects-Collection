package androidx.core.graphics;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
class TypefaceCompatApi21Impl extends TypefaceCompatBaseImpl {
    private static final String ADD_FONT_WEIGHT_STYLE_METHOD = "addFontWeightStyle";
    private static final String CREATE_FROM_FAMILIES_WITH_DEFAULT_METHOD = "createFromFamiliesWithDefault";
    private static final String FONT_FAMILY_CLASS = "android.graphics.FontFamily";
    private static final String TAG = "TypefaceCompatApi21Impl";
    private static Method sAddFontWeightStyle;
    private static Method sCreateFromFamiliesWithDefault;
    private static Class<?> sFontFamily;
    private static Constructor<?> sFontFamilyCtor;
    private static boolean sHasInitBeenCalled;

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
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi21Impl.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    TypefaceCompatApi21Impl() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi21Impl.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void init() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = androidx.core.graphics.TypefaceCompatApi21Impl.sHasInitBeenCalled
            if (r0 == 0) goto La
            return
        La:
            r0 = 1
            androidx.core.graphics.TypefaceCompatApi21Impl.sHasInitBeenCalled = r0
            java.lang.String r1 = "android.graphics.FontFamily"
            java.lang.Class r1 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r1)     // Catch: java.lang.NoSuchMethodException -> L45 java.lang.ClassNotFoundException -> L47
            r2 = 0
            java.lang.Class[] r3 = new java.lang.Class[r2]     // Catch: java.lang.NoSuchMethodException -> L45 java.lang.ClassNotFoundException -> L47
            java.lang.reflect.Constructor r3 = r1.getConstructor(r3)     // Catch: java.lang.NoSuchMethodException -> L45 java.lang.ClassNotFoundException -> L47
            java.lang.String r4 = "addFontWeightStyle"
            r5 = 3
            java.lang.Class[] r5 = new java.lang.Class[r5]     // Catch: java.lang.NoSuchMethodException -> L45 java.lang.ClassNotFoundException -> L47
            java.lang.Class<java.lang.String> r6 = java.lang.String.class
            r5[r2] = r6     // Catch: java.lang.NoSuchMethodException -> L45 java.lang.ClassNotFoundException -> L47
            java.lang.Class r6 = java.lang.Integer.TYPE     // Catch: java.lang.NoSuchMethodException -> L45 java.lang.ClassNotFoundException -> L47
            r5[r0] = r6     // Catch: java.lang.NoSuchMethodException -> L45 java.lang.ClassNotFoundException -> L47
            java.lang.Class r6 = java.lang.Boolean.TYPE     // Catch: java.lang.NoSuchMethodException -> L45 java.lang.ClassNotFoundException -> L47
            r7 = 2
            r5[r7] = r6     // Catch: java.lang.NoSuchMethodException -> L45 java.lang.ClassNotFoundException -> L47
            java.lang.reflect.Method r4 = ucu082.y1W6L6.hAAsG3.getMethod(r1, r4, r5)     // Catch: java.lang.NoSuchMethodException -> L45 java.lang.ClassNotFoundException -> L47
            java.lang.Object r5 = java.lang.reflect.Array.newInstance(r1, r0)     // Catch: java.lang.NoSuchMethodException -> L45 java.lang.ClassNotFoundException -> L47
            java.lang.Class<android.graphics.Typeface> r6 = android.graphics.Typeface.class
            java.lang.String r7 = "createFromFamiliesWithDefault"
            java.lang.Class[] r0 = new java.lang.Class[r0]     // Catch: java.lang.NoSuchMethodException -> L45 java.lang.ClassNotFoundException -> L47
            java.lang.Class r5 = r5.getClass()     // Catch: java.lang.NoSuchMethodException -> L45 java.lang.ClassNotFoundException -> L47
            r0[r2] = r5     // Catch: java.lang.NoSuchMethodException -> L45 java.lang.ClassNotFoundException -> L47
            java.lang.reflect.Method r0 = ucu082.y1W6L6.hAAsG3.getMethod(r6, r7, r0)     // Catch: java.lang.NoSuchMethodException -> L45 java.lang.ClassNotFoundException -> L47
            goto L59
        L45:
            r0 = move-exception
            goto L48
        L47:
            r0 = move-exception
        L48:
            java.lang.Class r1 = r0.getClass()
            java.lang.String r1 = r1.getName()
            java.lang.String r2 = "TypefaceCompatApi21Impl"
            android.util.Log.e(r2, r1, r0)
            r1 = 0
            r0 = r1
            r3 = r0
            r4 = r3
        L59:
            androidx.core.graphics.TypefaceCompatApi21Impl.sFontFamilyCtor = r3
            androidx.core.graphics.TypefaceCompatApi21Impl.sFontFamily = r1
            androidx.core.graphics.TypefaceCompatApi21Impl.sAddFontWeightStyle = r4
            androidx.core.graphics.TypefaceCompatApi21Impl.sCreateFromFamiliesWithDefault = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi21Impl.init():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.io.File getFile(android.os.ParcelFileDescriptor r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "/proc/self/fd/"
            r1 = 0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: android.system.ErrnoException -> L2f
            r2.<init>(r0)     // Catch: android.system.ErrnoException -> L2f
            int r4 = r4.getFd()     // Catch: android.system.ErrnoException -> L2f
            java.lang.StringBuilder r4 = r2.append(r4)     // Catch: android.system.ErrnoException -> L2f
            java.lang.String r4 = r4.toString()     // Catch: android.system.ErrnoException -> L2f
            java.lang.String r4 = android.system.Os.readlink(r4)     // Catch: android.system.ErrnoException -> L2f
            android.system.StructStat r0 = android.system.Os.stat(r4)     // Catch: android.system.ErrnoException -> L2f
            int r0 = r0.st_mode     // Catch: android.system.ErrnoException -> L2f
            boolean r0 = android.system.OsConstants.S_ISREG(r0)     // Catch: android.system.ErrnoException -> L2f
            if (r0 == 0) goto L2f
            java.io.File r0 = new java.io.File     // Catch: android.system.ErrnoException -> L2f
            r0.<init>(r4)     // Catch: android.system.ErrnoException -> L2f
            return r0
        L2f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi21Impl.getFile(android.os.ParcelFileDescriptor):java.io.File");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.Object newFamily() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            init()
            java.lang.reflect.Constructor<?> r0 = androidx.core.graphics.TypefaceCompatApi21Impl.sFontFamilyCtor     // Catch: java.lang.reflect.InvocationTargetException -> L12 java.lang.InstantiationException -> L14 java.lang.IllegalAccessException -> L16
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.reflect.InvocationTargetException -> L12 java.lang.InstantiationException -> L14 java.lang.IllegalAccessException -> L16
            java.lang.Object r0 = r0.newInstance(r1)     // Catch: java.lang.reflect.InvocationTargetException -> L12 java.lang.InstantiationException -> L14 java.lang.IllegalAccessException -> L16
            return r0
        L12:
            r0 = move-exception
            goto L17
        L14:
            r0 = move-exception
            goto L17
        L16:
            r0 = move-exception
        L17:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi21Impl.newFamily():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static android.graphics.Typeface createFromFamiliesWithDefault(java.lang.Object r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            init()
            java.lang.Class<?> r0 = androidx.core.graphics.TypefaceCompatApi21Impl.sFontFamily     // Catch: java.lang.reflect.InvocationTargetException -> L21 java.lang.IllegalAccessException -> L23
            r1 = 1
            java.lang.Object r0 = java.lang.reflect.Array.newInstance(r0, r1)     // Catch: java.lang.reflect.InvocationTargetException -> L21 java.lang.IllegalAccessException -> L23
            r1 = 0
            java.lang.reflect.Array.set(r0, r1, r2)     // Catch: java.lang.reflect.InvocationTargetException -> L21 java.lang.IllegalAccessException -> L23
            java.lang.reflect.Method r2 = androidx.core.graphics.TypefaceCompatApi21Impl.sCreateFromFamiliesWithDefault     // Catch: java.lang.reflect.InvocationTargetException -> L21 java.lang.IllegalAccessException -> L23
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch: java.lang.reflect.InvocationTargetException -> L21 java.lang.IllegalAccessException -> L23
            r1 = 0
            java.lang.Object r2 = r2.invoke(r1, r0)     // Catch: java.lang.reflect.InvocationTargetException -> L21 java.lang.IllegalAccessException -> L23
            android.graphics.Typeface r2 = (android.graphics.Typeface) r2     // Catch: java.lang.reflect.InvocationTargetException -> L21 java.lang.IllegalAccessException -> L23
            return r2
        L21:
            r2 = move-exception
            goto L24
        L23:
            r2 = move-exception
        L24:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi21Impl.createFromFamiliesWithDefault(java.lang.Object):android.graphics.Typeface");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean addFontWeightStyle(java.lang.Object r1, java.lang.String r2, int r3, boolean r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            init()
            java.lang.reflect.Method r0 = androidx.core.graphics.TypefaceCompatApi21Impl.sAddFontWeightStyle     // Catch: java.lang.reflect.InvocationTargetException -> L21 java.lang.IllegalAccessException -> L23
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.reflect.InvocationTargetException -> L21 java.lang.IllegalAccessException -> L23
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.reflect.InvocationTargetException -> L21 java.lang.IllegalAccessException -> L23
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r4}     // Catch: java.lang.reflect.InvocationTargetException -> L21 java.lang.IllegalAccessException -> L23
            java.lang.Object r1 = r0.invoke(r1, r2)     // Catch: java.lang.reflect.InvocationTargetException -> L21 java.lang.IllegalAccessException -> L23
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.reflect.InvocationTargetException -> L21 java.lang.IllegalAccessException -> L23
            boolean r1 = r1.booleanValue()     // Catch: java.lang.reflect.InvocationTargetException -> L21 java.lang.IllegalAccessException -> L23
            return r1
        L21:
            r1 = move-exception
            goto L24
        L23:
            r1 = move-exception
        L24:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            r2.<init>(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi21Impl.addFontWeightStyle(java.lang.Object, java.lang.String, int, boolean):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    public android.graphics.Typeface createFromFontInfo(android.content.Context r4, android.os.CancellationSignal r5, androidx.core.provider.FontsContractCompat.FontInfo[] r6, int r7) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.length
            r1 = 1
            r2 = 0
            if (r0 >= r1) goto Lb
            return r2
        Lb:
            androidx.core.provider.FontsContractCompat$FontInfo r6 = r3.findBestInfo(r6, r7)
            android.content.ContentResolver r7 = r4.getContentResolver()
            android.net.Uri r6 = r6.getUri()     // Catch: java.io.IOException -> L68
            java.lang.String r0 = "r"
            android.os.ParcelFileDescriptor r5 = r7.openFileDescriptor(r6, r0, r5)     // Catch: java.io.IOException -> L68
            if (r5 != 0) goto L25
            if (r5 == 0) goto L24
            r5.close()     // Catch: java.io.IOException -> L68
        L24:
            return r2
        L25:
            java.io.File r6 = r3.getFile(r5)     // Catch: java.lang.Throwable -> L5c
            if (r6 == 0) goto L3c
            boolean r7 = r6.canRead()     // Catch: java.lang.Throwable -> L5c
            if (r7 != 0) goto L32
            goto L3c
        L32:
            android.graphics.Typeface r4 = android.graphics.Typeface.createFromFile(r6)     // Catch: java.lang.Throwable -> L5c
            if (r5 == 0) goto L3b
            r5.close()     // Catch: java.io.IOException -> L68
        L3b:
            return r4
        L3c:
            java.io.FileInputStream r6 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L5c
            java.io.FileDescriptor r7 = r5.getFileDescriptor()     // Catch: java.lang.Throwable -> L5c
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L5c
            android.graphics.Typeface r4 = super.createFromInputStream(r4, r6)     // Catch: java.lang.Throwable -> L52
            r6.close()     // Catch: java.lang.Throwable -> L5c
            if (r5 == 0) goto L51
            r5.close()     // Catch: java.io.IOException -> L68
        L51:
            return r4
        L52:
            r4 = move-exception
            r6.close()     // Catch: java.lang.Throwable -> L57
            goto L5b
        L57:
            r6 = move-exception
            r4.addSuppressed(r6)     // Catch: java.lang.Throwable -> L5c
        L5b:
            throw r4     // Catch: java.lang.Throwable -> L5c
        L5c:
            r4 = move-exception
            if (r5 == 0) goto L67
            r5.close()     // Catch: java.lang.Throwable -> L63
            goto L67
        L63:
            r5 = move-exception
            r4.addSuppressed(r5)     // Catch: java.io.IOException -> L68
        L67:
            throw r4     // Catch: java.io.IOException -> L68
        L68:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi21Impl.createFromFontInfo(android.content.Context, android.os.CancellationSignal, androidx.core.provider.FontsContractCompat$FontInfo[], int):android.graphics.Typeface");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    public android.graphics.Typeface createFromFontFamilyFilesResourceEntry(android.content.Context r8, androidx.core.content.res.FontResourcesParserCompat.FontFamilyFilesResourceEntry r9, android.content.res.Resources r10, int r11) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r11 = newFamily()
            androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry[] r9 = r9.getEntries()
            int r0 = r9.length
            r1 = 0
        Lf:
            if (r1 >= r0) goto L4e
            r2 = r9[r1]
            java.io.File r3 = androidx.core.graphics.TypefaceCompatUtil.getTempFile(r8)
            r4 = 0
            if (r3 != 0) goto L1b
            return r4
        L1b:
            int r5 = r2.getResourceId()     // Catch: java.lang.Throwable -> L45 java.lang.RuntimeException -> L4a
            boolean r5 = androidx.core.graphics.TypefaceCompatUtil.copyToFile(r3, r10, r5)     // Catch: java.lang.Throwable -> L45 java.lang.RuntimeException -> L4a
            if (r5 != 0) goto L29
            r3.delete()
            return r4
        L29:
            java.lang.String r5 = r3.getPath()     // Catch: java.lang.Throwable -> L45 java.lang.RuntimeException -> L4a
            int r6 = r2.getWeight()     // Catch: java.lang.Throwable -> L45 java.lang.RuntimeException -> L4a
            boolean r2 = r2.isItalic()     // Catch: java.lang.Throwable -> L45 java.lang.RuntimeException -> L4a
            boolean r2 = addFontWeightStyle(r11, r5, r6, r2)     // Catch: java.lang.Throwable -> L45 java.lang.RuntimeException -> L4a
            if (r2 != 0) goto L3f
            r3.delete()
            return r4
        L3f:
            r3.delete()
            int r1 = r1 + 1
            goto Lf
        L45:
            r8 = move-exception
            r3.delete()
            throw r8
        L4a:
            r3.delete()
            return r4
        L4e:
            android.graphics.Typeface r8 = createFromFamiliesWithDefault(r11)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi21Impl.createFromFontFamilyFilesResourceEntry(android.content.Context, androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry, android.content.res.Resources, int):android.graphics.Typeface");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    android.graphics.Typeface createWeightStyle(android.content.Context r2, android.graphics.Typeface r3, int r4, boolean r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Typeface r0 = androidx.core.graphics.WeightTypefaceApi21.createWeightStyle(r3, r4, r5)     // Catch: java.lang.RuntimeException -> La
            goto Lb
        La:
            r0 = 0
        Lb:
            if (r0 != 0) goto L11
            android.graphics.Typeface r0 = super.createWeightStyle(r2, r3, r4, r5)
        L11:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi21Impl.createWeightStyle(android.content.Context, android.graphics.Typeface, int, boolean):android.graphics.Typeface");
    }
}
