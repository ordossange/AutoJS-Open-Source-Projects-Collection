package com.google.android.material.color;

/* JADX INFO: loaded from: classes.dex */
public class HarmonizedColors {
    private static final String TAG = "HarmonizedColors";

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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.HarmonizedColors.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isColorResource(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 28
            if (r0 > r1) goto Lf
            r0 = 31
            if (r1 > r0) goto Lf
            r1 = 1
            goto L10
        Lf:
            r1 = 0
        L10:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.HarmonizedColors.isColorResource(int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private HarmonizedColors() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.HarmonizedColors.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void applyToContextIfAvailable(android.content.Context r2, com.google.android.material.color.HarmonizedColorsOptions r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = isHarmonizedColorAvailable()
            if (r0 != 0) goto Lc
            return
        Lc:
            java.util.Map r0 = createHarmonizedColorReplacementMap(r2, r3)
            r1 = 0
            int r3 = r3.getThemeOverlayResourceId(r1)
            boolean r0 = addResourcesLoaderToContext(r2, r0)
            if (r0 == 0) goto L20
            if (r3 == 0) goto L20
            com.google.android.material.color.ThemeUtils.applyThemeOverlay(r2, r3)
        L20:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.HarmonizedColors.applyToContextIfAvailable(android.content.Context, com.google.android.material.color.HarmonizedColorsOptions):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static android.content.Context wrapContextIfAvailable(android.content.Context r2, com.google.android.material.color.HarmonizedColorsOptions r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = isHarmonizedColorAvailable()
            if (r0 != 0) goto Lc
            return r2
        Lc:
            java.util.Map r0 = createHarmonizedColorReplacementMap(r2, r3)
            int r1 = com.google.android.material.R.style.ThemeOverlay_Material3_HarmonizedColors_Empty
            int r3 = r3.getThemeOverlayResourceId(r1)
            android.view.ContextThemeWrapper r1 = new android.view.ContextThemeWrapper
            r1.<init>(r2, r3)
            android.content.res.Configuration r3 = new android.content.res.Configuration
            r3.<init>()
            r1.applyOverrideConfiguration(r3)
            boolean r3 = addResourcesLoaderToContext(r1, r0)
            if (r3 == 0) goto L2a
            r2 = r1
        L2a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.HarmonizedColors.wrapContextIfAvailable(android.content.Context, com.google.android.material.color.HarmonizedColorsOptions):android.content.Context");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean isHarmonizedColorAvailable() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 < r1) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.HarmonizedColors.isHarmonizedColorAvailable():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.util.Map<java.lang.Integer, java.lang.Integer> createHarmonizedColorReplacementMap(android.content.Context r7, com.google.android.material.color.HarmonizedColorsOptions r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            int r1 = r8.getColorAttributeToHarmonizeWith()
            java.lang.String r2 = com.google.android.material.color.HarmonizedColors.TAG
            int r1 = com.google.android.material.color.MaterialColors.getColor(r7, r1, r2)
            int[] r2 = r8.getColorResourceIds()
            int r3 = r2.length
            r4 = 0
        L1a:
            if (r4 >= r3) goto L34
            r5 = r2[r4]
            int r6 = androidx.core.content.ContextCompat.getColor(r7, r5)
            int r6 = com.google.android.material.color.MaterialColors.harmonize(r6, r1)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r0.put(r5, r6)
            int r4 = r4 + 1
            goto L1a
        L34:
            com.google.android.material.color.HarmonizedColorAttributes r8 = r8.getColorAttributes()
            if (r8 == 0) goto L61
            int[] r2 = r8.getAttributes()
            int r3 = r2.length
            if (r3 <= 0) goto L61
            int r8 = r8.getThemeOverlay()
            android.content.res.TypedArray r3 = r7.obtainStyledAttributes(r2)
            if (r8 == 0) goto L55
            android.view.ContextThemeWrapper r4 = new android.view.ContextThemeWrapper
            r4.<init>(r7, r8)
            android.content.res.TypedArray r7 = r4.obtainStyledAttributes(r2)
            goto L56
        L55:
            r7 = 0
        L56:
            addHarmonizedColorAttributesToReplacementMap(r0, r3, r7, r1)
            r3.recycle()
            if (r7 == 0) goto L61
            r7.recycle()
        L61:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.HarmonizedColors.createHarmonizedColorReplacementMap(android.content.Context, com.google.android.material.color.HarmonizedColorsOptions):java.util.Map");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean addResourcesLoaderToContext(android.content.Context r3, java.util.Map<java.lang.Integer, java.lang.Integer> r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.res.loader.ResourcesLoader r4 = com.google.android.material.color.ColorResourcesLoaderCreator.create(r3, r4)
            r0 = 0
            if (r4 == 0) goto L19
            android.content.res.Resources r3 = r3.getResources()
            r1 = 1
            android.content.res.loader.ResourcesLoader[] r2 = new android.content.res.loader.ResourcesLoader[r1]
            r2[r0] = r4
            r3.addLoaders(r2)
            return r1
        L19:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.HarmonizedColors.addResourcesLoaderToContext(android.content.Context, java.util.Map):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void addHarmonizedColorAttributesToReplacementMap(java.util.Map<java.lang.Integer, java.lang.Integer> r4, android.content.res.TypedArray r5, android.content.res.TypedArray r6, int r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r6 == 0) goto L8
            goto L9
        L8:
            r6 = r5
        L9:
            r0 = 0
            r1 = r0
        Lb:
            int r2 = r5.getIndexCount()
            if (r1 >= r2) goto L3d
            int r2 = r6.getResourceId(r1, r0)
            if (r2 == 0) goto L3a
            boolean r3 = r5.hasValue(r1)
            if (r3 == 0) goto L3a
            int r3 = r5.getType(r1)
            boolean r3 = isColorResource(r3)
            if (r3 == 0) goto L3a
            int r3 = r5.getColor(r1, r0)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r3 = com.google.android.material.color.MaterialColors.harmonize(r3, r7)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r4.put(r2, r3)
        L3a:
            int r1 = r1 + 1
            goto Lb
        L3d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.HarmonizedColors.addHarmonizedColorAttributesToReplacementMap(java.util.Map, android.content.res.TypedArray, android.content.res.TypedArray, int):void");
    }
}
