package androidx.core.graphics;

import androidx.core.content.res.FontResourcesParserCompat;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
class TypefaceCompatBaseImpl {
    private static final int INVALID_KEY = 0;
    private static final String TAG = "TypefaceCompatBaseImpl";
    private ConcurrentHashMap<Long, FontResourcesParserCompat.FontFamilyFilesResourceEntry> mFontFamilies;

    private interface StyleExtractor<T> {
        int getWeight(T t);

        boolean isItalic(T t);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    TypefaceCompatBaseImpl() {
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
            r1.mFontFamilies = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatBaseImpl.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static <T> T findBestFont(T[] r1, int r2, androidx.core.graphics.TypefaceCompatBaseImpl.StyleExtractor<T> r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r2 & 1
            if (r0 != 0) goto Lc
            r0 = 400(0x190, float:5.6E-43)
            goto Le
        Lc:
            r0 = 700(0x2bc, float:9.81E-43)
        Le:
            r2 = r2 & 2
            if (r2 == 0) goto L14
            r2 = 1
            goto L15
        L14:
            r2 = 0
        L15:
            java.lang.Object r1 = findBestFont(r1, r0, r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatBaseImpl.findBestFont(java.lang.Object[], int, androidx.core.graphics.TypefaceCompatBaseImpl$StyleExtractor):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static <T> T findBestFont(T[] r8, int r9, boolean r10, androidx.core.graphics.TypefaceCompatBaseImpl.StyleExtractor<T> r11) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r8.length
            r1 = 0
            r2 = 2147483647(0x7fffffff, float:NaN)
            r3 = 0
            r4 = r3
        Lc:
            if (r4 >= r0) goto L2e
            r5 = r8[r4]
            int r6 = r11.getWeight(r5)
            int r6 = r6 - r9
            int r6 = java.lang.Math.abs(r6)
            int r6 = r6 * 2
            boolean r7 = r11.isItalic(r5)
            if (r7 != r10) goto L23
            r7 = r3
            goto L24
        L23:
            r7 = 1
        L24:
            int r6 = r6 + r7
            if (r1 == 0) goto L29
            if (r2 <= r6) goto L2b
        L29:
            r1 = r5
            r2 = r6
        L2b:
            int r4 = r4 + 1
            goto Lc
        L2e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatBaseImpl.findBestFont(java.lang.Object[], int, boolean, androidx.core.graphics.TypefaceCompatBaseImpl$StyleExtractor):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static long getUniqueKey(android.graphics.Typeface r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Could not retrieve font from family."
            java.lang.String r1 = "TypefaceCompatBaseImpl"
            r2 = 0
            if (r6 != 0) goto Le
            return r2
        Le:
            java.lang.Class<android.graphics.Typeface> r4 = android.graphics.Typeface.class
            java.lang.String r5 = "native_instance"
            java.lang.reflect.Field r4 = r4.getDeclaredField(r5)     // Catch: java.lang.IllegalAccessException -> L25 java.lang.NoSuchFieldException -> L2a
            r5 = 1
            r4.setAccessible(r5)     // Catch: java.lang.IllegalAccessException -> L25 java.lang.NoSuchFieldException -> L2a
            java.lang.Object r6 = r4.get(r6)     // Catch: java.lang.IllegalAccessException -> L25 java.lang.NoSuchFieldException -> L2a
            java.lang.Number r6 = (java.lang.Number) r6     // Catch: java.lang.IllegalAccessException -> L25 java.lang.NoSuchFieldException -> L2a
            long r0 = r6.longValue()     // Catch: java.lang.IllegalAccessException -> L25 java.lang.NoSuchFieldException -> L2a
            return r0
        L25:
            r6 = move-exception
            android.util.Log.e(r1, r0, r6)
            return r2
        L2a:
            r6 = move-exception
            android.util.Log.e(r1, r0, r6)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatBaseImpl.getUniqueKey(android.graphics.Typeface):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected androidx.core.provider.FontsContractCompat.FontInfo findBestInfo(androidx.core.provider.FontsContractCompat.FontInfo[] r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.graphics.TypefaceCompatBaseImpl$1 r0 = new androidx.core.graphics.TypefaceCompatBaseImpl$1
            r0.<init>(r1)
            java.lang.Object r2 = findBestFont(r2, r3, r0)
            androidx.core.provider.FontsContractCompat$FontInfo r2 = (androidx.core.provider.FontsContractCompat.FontInfo) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatBaseImpl.findBestInfo(androidx.core.provider.FontsContractCompat$FontInfo[], int):androidx.core.provider.FontsContractCompat$FontInfo");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected android.graphics.Typeface createFromInputStream(android.content.Context r2, java.io.InputStream r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.File r2 = androidx.core.graphics.TypefaceCompatUtil.getTempFile(r2)
            r0 = 0
            if (r2 != 0) goto Ld
            return r0
        Ld:
            boolean r3 = androidx.core.graphics.TypefaceCompatUtil.copyToFile(r2, r3)     // Catch: java.lang.Throwable -> L23 java.lang.RuntimeException -> L28
            if (r3 != 0) goto L17
            r2.delete()
            return r0
        L17:
            java.lang.String r3 = r2.getPath()     // Catch: java.lang.Throwable -> L23 java.lang.RuntimeException -> L28
            android.graphics.Typeface r3 = android.graphics.Typeface.createFromFile(r3)     // Catch: java.lang.Throwable -> L23 java.lang.RuntimeException -> L28
            r2.delete()
            return r3
        L23:
            r3 = move-exception
            r2.delete()
            throw r3
        L28:
            r2.delete()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatBaseImpl.createFromInputStream(android.content.Context, java.io.InputStream):android.graphics.Typeface");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.graphics.Typeface createFromFontInfo(android.content.Context r3, android.os.CancellationSignal r4, androidx.core.provider.FontsContractCompat.FontInfo[] r5, int r6) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r4 = r5.length
            r0 = 1
            r1 = 0
            if (r4 >= r0) goto Lb
            return r1
        Lb:
            androidx.core.provider.FontsContractCompat$FontInfo r4 = r2.findBestInfo(r5, r6)
            android.content.ContentResolver r5 = r3.getContentResolver()     // Catch: java.lang.Throwable -> L26 java.io.IOException -> L2b
            android.net.Uri r4 = r4.getUri()     // Catch: java.lang.Throwable -> L26 java.io.IOException -> L2b
            java.io.InputStream r4 = r5.openInputStream(r4)     // Catch: java.lang.Throwable -> L26 java.io.IOException -> L2b
            android.graphics.Typeface r3 = r2.createFromInputStream(r3, r4)     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L2c
            androidx.core.graphics.TypefaceCompatUtil.closeQuietly(r4)
            return r3
        L23:
            r3 = move-exception
            r1 = r4
            goto L27
        L26:
            r3 = move-exception
        L27:
            androidx.core.graphics.TypefaceCompatUtil.closeQuietly(r1)
            throw r3
        L2b:
            r4 = r1
        L2c:
            androidx.core.graphics.TypefaceCompatUtil.closeQuietly(r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatBaseImpl.createFromFontInfo(android.content.Context, android.os.CancellationSignal, androidx.core.provider.FontsContractCompat$FontInfo[], int):android.graphics.Typeface");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private androidx.core.content.res.FontResourcesParserCompat.FontFileResourceEntry findBestEntry(androidx.core.content.res.FontResourcesParserCompat.FontFamilyFilesResourceEntry r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry[] r2 = r2.getEntries()
            androidx.core.graphics.TypefaceCompatBaseImpl$2 r0 = new androidx.core.graphics.TypefaceCompatBaseImpl$2
            r0.<init>(r1)
            java.lang.Object r2 = findBestFont(r2, r3, r0)
            androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry r2 = (androidx.core.content.res.FontResourcesParserCompat.FontFileResourceEntry) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatBaseImpl.findBestEntry(androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry, int):androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private androidx.core.content.res.FontResourcesParserCompat.FontFileResourceEntry findBestEntry(androidx.core.content.res.FontResourcesParserCompat.FontFamilyFilesResourceEntry r2, int r3, boolean r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry[] r2 = r2.getEntries()
            androidx.core.graphics.TypefaceCompatBaseImpl$3 r0 = new androidx.core.graphics.TypefaceCompatBaseImpl$3
            r0.<init>(r1)
            java.lang.Object r2 = findBestFont(r2, r3, r4, r0)
            androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry r2 = (androidx.core.content.res.FontResourcesParserCompat.FontFileResourceEntry) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatBaseImpl.findBestEntry(androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry, int, boolean):androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.graphics.Typeface createFromFontFamilyFilesResourceEntry(android.content.Context r7, androidx.core.content.res.FontResourcesParserCompat.FontFamilyFilesResourceEntry r8, android.content.res.Resources r9, int r10) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry r0 = r6.findBestEntry(r8, r10)
            if (r0 != 0) goto Ld
            r7 = 0
            return r7
        Ld:
            int r2 = r0.getResourceId()
            java.lang.String r3 = r0.getFileName()
            r4 = 0
            r0 = r7
            r1 = r9
            r5 = r10
            android.graphics.Typeface r7 = androidx.core.graphics.TypefaceCompat.createFromResourcesFontFile(r0, r1, r2, r3, r4, r5)
            r6.addFontFamily(r7, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatBaseImpl.createFromFontFamilyFilesResourceEntry(android.content.Context, androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry, android.content.res.Resources, int):android.graphics.Typeface");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    android.graphics.Typeface createFromFontFamilyFilesResourceEntry(android.content.Context r7, androidx.core.content.res.FontResourcesParserCompat.FontFamilyFilesResourceEntry r8, android.content.res.Resources r9, int r10, boolean r11) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry r10 = r6.findBestEntry(r8, r10, r11)
            if (r10 != 0) goto Ld
            r7 = 0
            return r7
        Ld:
            int r2 = r10.getResourceId()
            java.lang.String r3 = r10.getFileName()
            r4 = 0
            r5 = 0
            r0 = r7
            r1 = r9
            android.graphics.Typeface r7 = androidx.core.graphics.TypefaceCompat.createFromResourcesFontFile(r0, r1, r2, r3, r4, r5)
            r6.addFontFamily(r7, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatBaseImpl.createFromFontFamilyFilesResourceEntry(android.content.Context, androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry, android.content.res.Resources, int, boolean):android.graphics.Typeface");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.graphics.Typeface createFromResourcesFontFile(android.content.Context r2, android.content.res.Resources r3, int r4, java.lang.String r5, int r6) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.File r2 = androidx.core.graphics.TypefaceCompatUtil.getTempFile(r2)
            r5 = 0
            if (r2 != 0) goto Ld
            return r5
        Ld:
            boolean r3 = androidx.core.graphics.TypefaceCompatUtil.copyToFile(r2, r3, r4)     // Catch: java.lang.Throwable -> L23 java.lang.RuntimeException -> L28
            if (r3 != 0) goto L17
            r2.delete()
            return r5
        L17:
            java.lang.String r3 = r2.getPath()     // Catch: java.lang.Throwable -> L23 java.lang.RuntimeException -> L28
            android.graphics.Typeface r3 = android.graphics.Typeface.createFromFile(r3)     // Catch: java.lang.Throwable -> L23 java.lang.RuntimeException -> L28
            r2.delete()
            return r3
        L23:
            r3 = move-exception
            r2.delete()
            throw r3
        L28:
            r2.delete()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatBaseImpl.createFromResourcesFontFile(android.content.Context, android.content.res.Resources, int, java.lang.String, int):android.graphics.Typeface");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    android.graphics.Typeface createWeightStyle(android.content.Context r2, android.graphics.Typeface r3, int r4, boolean r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Typeface r2 = androidx.core.graphics.WeightTypefaceApi14.createWeightStyle(r1, r2, r3, r4, r5)     // Catch: java.lang.RuntimeException -> La
            goto Lb
        La:
            r2 = 0
        Lb:
            if (r2 != 0) goto Le
            goto Lf
        Le:
            r3 = r2
        Lf:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatBaseImpl.createWeightStyle(android.content.Context, android.graphics.Typeface, int, boolean):android.graphics.Typeface");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    androidx.core.content.res.FontResourcesParserCompat.FontFamilyFilesResourceEntry getFontFamily(android.graphics.Typeface r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = getUniqueKey(r5)
            r2 = 0
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 != 0) goto L11
            r5 = 0
            return r5
        L11:
            java.util.concurrent.ConcurrentHashMap<java.lang.Long, androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry> r5 = r4.mFontFamilies
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.Object r5 = r5.get(r0)
            androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry r5 = (androidx.core.content.res.FontResourcesParserCompat.FontFamilyFilesResourceEntry) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatBaseImpl.getFontFamily(android.graphics.Typeface):androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void addFontFamily(android.graphics.Typeface r5, androidx.core.content.res.FontResourcesParserCompat.FontFamilyFilesResourceEntry r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = getUniqueKey(r5)
            r2 = 0
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 == 0) goto L18
            java.util.concurrent.ConcurrentHashMap<java.lang.Long, androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry> r5 = r4.mFontFamilies
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r5.put(r0, r6)
        L18:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatBaseImpl.addFontFamily(android.graphics.Typeface, androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry):void");
    }
}
