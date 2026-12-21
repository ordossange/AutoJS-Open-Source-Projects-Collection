package com.google.android.material.theme.overlay;

/* JADX INFO: loaded from: classes.dex */
public class MaterialThemeOverlay {
    private static final int[] ANDROID_THEME_OVERLAY_ATTRS;
    private static final int[] MATERIAL_THEME_OVERLAY_ATTR;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private MaterialThemeOverlay() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.theme.overlay.MaterialThemeOverlay.<init>():void");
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
            r0 = 16842752(0x1010000, float:2.3693558E-38)
            int r1 = com.google.android.material.R.attr.theme
            int[] r0 = new int[]{r0, r1}
            com.google.android.material.theme.overlay.MaterialThemeOverlay.ANDROID_THEME_OVERLAY_ATTRS = r0
            int r0 = com.google.android.material.R.attr.materialThemeOverlay
            int[] r0 = new int[]{r0}
            com.google.android.material.theme.overlay.MaterialThemeOverlay.MATERIAL_THEME_OVERLAY_ATTR = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.theme.overlay.MaterialThemeOverlay.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static android.content.Context wrap(android.content.Context r1, android.util.AttributeSet r2, int r3, int r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r3 = obtainMaterialThemeOverlayId(r1, r2, r3, r4)
            boolean r4 = r1 instanceof androidx.appcompat.view.ContextThemeWrapper
            r0 = 1
            if (r4 == 0) goto L19
            r4 = r1
            androidx.appcompat.view.ContextThemeWrapper r4 = (androidx.appcompat.view.ContextThemeWrapper) r4
            int r4 = r4.getThemeResId()
            if (r4 != r3) goto L19
            r4 = r0
            goto L1a
        L19:
            r4 = 0
        L1a:
            if (r3 == 0) goto L32
            if (r4 == 0) goto L1f
            goto L32
        L1f:
            androidx.appcompat.view.ContextThemeWrapper r4 = new androidx.appcompat.view.ContextThemeWrapper
            r4.<init>(r1, r3)
            int r1 = obtainAndroidThemeOverlayId(r1, r2)
            if (r1 == 0) goto L31
            android.content.res.Resources$Theme r2 = r4.getTheme()
            r2.applyStyle(r1, r0)
        L31:
            return r4
        L32:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(android.content.Context, android.util.AttributeSet, int, int):android.content.Context");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int obtainAndroidThemeOverlayId(android.content.Context r2, android.util.AttributeSet r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = com.google.android.material.theme.overlay.MaterialThemeOverlay.ANDROID_THEME_OVERLAY_ATTRS
            android.content.res.TypedArray r2 = r2.obtainStyledAttributes(r3, r0)
            r3 = 0
            int r0 = r2.getResourceId(r3, r3)
            r1 = 1
            int r3 = r2.getResourceId(r1, r3)
            r2.recycle()
            if (r0 == 0) goto L1b
            goto L1c
        L1b:
            r0 = r3
        L1c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.theme.overlay.MaterialThemeOverlay.obtainAndroidThemeOverlayId(android.content.Context, android.util.AttributeSet):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int obtainMaterialThemeOverlayId(android.content.Context r1, android.util.AttributeSet r2, int r3, int r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = com.google.android.material.theme.overlay.MaterialThemeOverlay.MATERIAL_THEME_OVERLAY_ATTR
            android.content.res.TypedArray r1 = r1.obtainStyledAttributes(r2, r0, r3, r4)
            r2 = 0
            int r2 = r1.getResourceId(r2, r2)
            r1.recycle()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.theme.overlay.MaterialThemeOverlay.obtainMaterialThemeOverlayId(android.content.Context, android.util.AttributeSet, int, int):int");
    }
}
