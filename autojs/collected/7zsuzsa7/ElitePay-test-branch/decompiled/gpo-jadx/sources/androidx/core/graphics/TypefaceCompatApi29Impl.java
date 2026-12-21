package androidx.core.graphics;

/* JADX INFO: loaded from: classes.dex */
public class TypefaceCompatApi29Impl extends TypefaceCompatBaseImpl {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public TypefaceCompatApi29Impl() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi29Impl.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int getMatchScore(android.graphics.fonts.FontStyle r2, android.graphics.fonts.FontStyle r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.getWeight()
            int r1 = r3.getWeight()
            int r0 = r0 - r1
            int r0 = java.lang.Math.abs(r0)
            int r0 = r0 / 100
            int r2 = r2.getSlant()
            int r3 = r3.getSlant()
            if (r2 != r3) goto L20
            r2 = 0
            goto L21
        L20:
            r2 = 2
        L21:
            int r0 = r0 + r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi29Impl.getMatchScore(android.graphics.fonts.FontStyle, android.graphics.fonts.FontStyle):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private android.graphics.fonts.Font findBaseFont(android.graphics.fonts.FontFamily r6, int r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.fonts.FontStyle r0 = new android.graphics.fonts.FontStyle
            r1 = r7 & 1
            if (r1 == 0) goto Le
            r1 = 700(0x2bc, float:9.81E-43)
            goto L10
        Le:
            r1 = 400(0x190, float:5.6E-43)
        L10:
            r7 = r7 & 2
            r2 = 0
            r3 = 1
            if (r7 == 0) goto L18
            r7 = r3
            goto L19
        L18:
            r7 = r2
        L19:
            r0.<init>(r1, r7)
            android.graphics.fonts.Font r7 = r6.getFont(r2)
            android.graphics.fonts.FontStyle r1 = r7.getStyle()
            int r1 = getMatchScore(r0, r1)
        L28:
            int r2 = r6.getSize()
            if (r3 >= r2) goto L41
            android.graphics.fonts.Font r2 = r6.getFont(r3)
            android.graphics.fonts.FontStyle r4 = r2.getStyle()
            int r4 = getMatchScore(r0, r4)
            if (r4 >= r1) goto L3e
            r7 = r2
            r1 = r4
        L3e:
            int r3 = r3 + 1
            goto L28
        L41:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi29Impl.findBaseFont(android.graphics.fonts.FontFamily, int):android.graphics.fonts.Font");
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
    protected androidx.core.provider.FontsContractCompat.FontInfo findBestInfo(androidx.core.provider.FontsContractCompat.FontInfo[] r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r3 = "Do not use this function in API 29 or later."
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi29Impl.findBestInfo(androidx.core.provider.FontsContractCompat$FontInfo[], int):androidx.core.provider.FontsContractCompat$FontInfo");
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
    protected android.graphics.Typeface createFromInputStream(android.content.Context r2, java.io.InputStream r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r3 = "Do not use this function in API 29 or later."
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi29Impl.createFromInputStream(android.content.Context, java.io.InputStream):android.graphics.Typeface");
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
    public android.graphics.Typeface createFromFontInfo(android.content.Context r9, android.os.CancellationSignal r10, androidx.core.provider.FontsContractCompat.FontInfo[] r11, int r12) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.ContentResolver r9 = r9.getContentResolver()
            r0 = 0
            int r1 = r11.length     // Catch: java.lang.Exception -> L7f
            r2 = 0
            r3 = r0
        Ld:
            if (r2 >= r1) goto L62
            r4 = r11[r2]     // Catch: java.lang.Exception -> L7f
            android.net.Uri r5 = r4.getUri()     // Catch: java.io.IOException -> L5f java.lang.Exception -> L7f
            java.lang.String r6 = "r"
            android.os.ParcelFileDescriptor r5 = r9.openFileDescriptor(r5, r6, r10)     // Catch: java.io.IOException -> L5f java.lang.Exception -> L7f
            if (r5 != 0) goto L23
            if (r5 == 0) goto L5f
        L1f:
            r5.close()     // Catch: java.io.IOException -> L5f java.lang.Exception -> L7f
            goto L5f
        L23:
            android.graphics.fonts.Font$Builder r6 = new android.graphics.fonts.Font$Builder     // Catch: java.lang.Throwable -> L53
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L53
            int r7 = r4.getWeight()     // Catch: java.lang.Throwable -> L53
            android.graphics.fonts.Font$Builder r6 = r6.setWeight(r7)     // Catch: java.lang.Throwable -> L53
            boolean r7 = r4.isItalic()     // Catch: java.lang.Throwable -> L53
            android.graphics.fonts.Font$Builder r6 = r6.setSlant(r7)     // Catch: java.lang.Throwable -> L53
            int r4 = r4.getTtcIndex()     // Catch: java.lang.Throwable -> L53
            android.graphics.fonts.Font$Builder r4 = r6.setTtcIndex(r4)     // Catch: java.lang.Throwable -> L53
            android.graphics.fonts.Font r4 = r4.build()     // Catch: java.lang.Throwable -> L53
            if (r3 != 0) goto L4d
            android.graphics.fonts.FontFamily$Builder r6 = new android.graphics.fonts.FontFamily$Builder     // Catch: java.lang.Throwable -> L53
            r6.<init>(r4)     // Catch: java.lang.Throwable -> L53
            r3 = r6
            goto L50
        L4d:
            r3.addFont(r4)     // Catch: java.lang.Throwable -> L53
        L50:
            if (r5 == 0) goto L5f
            goto L1f
        L53:
            r4 = move-exception
            if (r5 == 0) goto L5e
            r5.close()     // Catch: java.lang.Throwable -> L5a
            goto L5e
        L5a:
            r5 = move-exception
            r4.addSuppressed(r5)     // Catch: java.io.IOException -> L5f java.lang.Exception -> L7f
        L5e:
            throw r4     // Catch: java.io.IOException -> L5f java.lang.Exception -> L7f
        L5f:
            int r2 = r2 + 1
            goto Ld
        L62:
            if (r3 != 0) goto L65
            return r0
        L65:
            android.graphics.fonts.FontFamily r9 = r3.build()     // Catch: java.lang.Exception -> L7f
            android.graphics.Typeface$CustomFallbackBuilder r10 = new android.graphics.Typeface$CustomFallbackBuilder     // Catch: java.lang.Exception -> L7f
            r10.<init>(r9)     // Catch: java.lang.Exception -> L7f
            android.graphics.fonts.Font r9 = r8.findBaseFont(r9, r12)     // Catch: java.lang.Exception -> L7f
            android.graphics.fonts.FontStyle r9 = r9.getStyle()     // Catch: java.lang.Exception -> L7f
            android.graphics.Typeface$CustomFallbackBuilder r9 = r10.setStyle(r9)     // Catch: java.lang.Exception -> L7f
            android.graphics.Typeface r9 = r9.build()     // Catch: java.lang.Exception -> L7f
            return r9
        L7f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi29Impl.createFromFontInfo(android.content.Context, android.os.CancellationSignal, androidx.core.provider.FontsContractCompat$FontInfo[], int):android.graphics.Typeface");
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
    public android.graphics.Typeface createFromFontFamilyFilesResourceEntry(android.content.Context r7, androidx.core.content.res.FontResourcesParserCompat.FontFamilyFilesResourceEntry r8, android.content.res.Resources r9, int r10) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r7 = 0
            androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry[] r8 = r8.getEntries()     // Catch: java.lang.Exception -> L69
            int r0 = r8.length     // Catch: java.lang.Exception -> L69
            r1 = 0
            r2 = r7
        Ld:
            if (r1 >= r0) goto L4d
            r3 = r8[r1]     // Catch: java.lang.Exception -> L69
            android.graphics.fonts.Font$Builder r4 = new android.graphics.fonts.Font$Builder     // Catch: java.io.IOException -> L4a java.lang.Exception -> L69
            int r5 = r3.getResourceId()     // Catch: java.io.IOException -> L4a java.lang.Exception -> L69
            r4.<init>(r9, r5)     // Catch: java.io.IOException -> L4a java.lang.Exception -> L69
            int r5 = r3.getWeight()     // Catch: java.io.IOException -> L4a java.lang.Exception -> L69
            android.graphics.fonts.Font$Builder r4 = r4.setWeight(r5)     // Catch: java.io.IOException -> L4a java.lang.Exception -> L69
            boolean r5 = r3.isItalic()     // Catch: java.io.IOException -> L4a java.lang.Exception -> L69
            android.graphics.fonts.Font$Builder r4 = r4.setSlant(r5)     // Catch: java.io.IOException -> L4a java.lang.Exception -> L69
            int r5 = r3.getTtcIndex()     // Catch: java.io.IOException -> L4a java.lang.Exception -> L69
            android.graphics.fonts.Font$Builder r4 = r4.setTtcIndex(r5)     // Catch: java.io.IOException -> L4a java.lang.Exception -> L69
            java.lang.String r3 = r3.getVariationSettings()     // Catch: java.io.IOException -> L4a java.lang.Exception -> L69
            android.graphics.fonts.Font$Builder r3 = r4.setFontVariationSettings(r3)     // Catch: java.io.IOException -> L4a java.lang.Exception -> L69
            android.graphics.fonts.Font r3 = r3.build()     // Catch: java.io.IOException -> L4a java.lang.Exception -> L69
            if (r2 != 0) goto L47
            android.graphics.fonts.FontFamily$Builder r4 = new android.graphics.fonts.FontFamily$Builder     // Catch: java.io.IOException -> L4a java.lang.Exception -> L69
            r4.<init>(r3)     // Catch: java.io.IOException -> L4a java.lang.Exception -> L69
            r2 = r4
            goto L4a
        L47:
            r2.addFont(r3)     // Catch: java.io.IOException -> L4a java.lang.Exception -> L69
        L4a:
            int r1 = r1 + 1
            goto Ld
        L4d:
            if (r2 != 0) goto L50
            return r7
        L50:
            android.graphics.fonts.FontFamily r8 = r2.build()     // Catch: java.lang.Exception -> L69
            android.graphics.Typeface$CustomFallbackBuilder r9 = new android.graphics.Typeface$CustomFallbackBuilder     // Catch: java.lang.Exception -> L69
            r9.<init>(r8)     // Catch: java.lang.Exception -> L69
            android.graphics.fonts.Font r8 = r6.findBaseFont(r8, r10)     // Catch: java.lang.Exception -> L69
            android.graphics.fonts.FontStyle r8 = r8.getStyle()     // Catch: java.lang.Exception -> L69
            android.graphics.Typeface$CustomFallbackBuilder r8 = r9.setStyle(r8)     // Catch: java.lang.Exception -> L69
            android.graphics.Typeface r7 = r8.build()     // Catch: java.lang.Exception -> L69
        L69:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi29Impl.createFromFontFamilyFilesResourceEntry(android.content.Context, androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry, android.content.res.Resources, int):android.graphics.Typeface");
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
    public android.graphics.Typeface createFromResourcesFontFile(android.content.Context r2, android.content.res.Resources r3, int r4, java.lang.String r5, int r6) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.fonts.Font$Builder r2 = new android.graphics.fonts.Font$Builder     // Catch: java.lang.Exception -> L29
            r2.<init>(r3, r4)     // Catch: java.lang.Exception -> L29
            android.graphics.fonts.Font r2 = r2.build()     // Catch: java.lang.Exception -> L29
            android.graphics.fonts.FontFamily$Builder r3 = new android.graphics.fonts.FontFamily$Builder     // Catch: java.lang.Exception -> L29
            r3.<init>(r2)     // Catch: java.lang.Exception -> L29
            android.graphics.fonts.FontFamily r3 = r3.build()     // Catch: java.lang.Exception -> L29
            android.graphics.Typeface$CustomFallbackBuilder r4 = new android.graphics.Typeface$CustomFallbackBuilder     // Catch: java.lang.Exception -> L29
            r4.<init>(r3)     // Catch: java.lang.Exception -> L29
            android.graphics.fonts.FontStyle r2 = r2.getStyle()     // Catch: java.lang.Exception -> L29
            android.graphics.Typeface$CustomFallbackBuilder r2 = r4.setStyle(r2)     // Catch: java.lang.Exception -> L29
            android.graphics.Typeface r2 = r2.build()     // Catch: java.lang.Exception -> L29
            return r2
        L29:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi29Impl.createFromResourcesFontFile(android.content.Context, android.content.res.Resources, int, java.lang.String, int):android.graphics.Typeface");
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
            android.graphics.Typeface r2 = android.graphics.Typeface.create(r3, r4, r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi29Impl.createWeightStyle(android.content.Context, android.graphics.Typeface, int, boolean):android.graphics.Typeface");
    }
}
