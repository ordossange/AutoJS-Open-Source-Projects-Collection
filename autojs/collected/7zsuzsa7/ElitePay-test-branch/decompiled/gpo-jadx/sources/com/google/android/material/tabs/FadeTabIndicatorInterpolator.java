package com.google.android.material.tabs;

/* JADX INFO: loaded from: classes.dex */
class FadeTabIndicatorInterpolator extends TabIndicatorInterpolator {
    private static final float FADE_THRESHOLD = 0.5f;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    FadeTabIndicatorInterpolator() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.FadeTabIndicatorInterpolator.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.material.tabs.TabIndicatorInterpolator
    void updateIndicatorForOffset(com.google.android.material.tabs.TabLayout r3, android.view.View r4, android.view.View r5, float r6, android.graphics.drawable.Drawable r7) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1056964608(0x3f000000, float:0.5)
            int r1 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r1 >= 0) goto Lc
            goto Ld
        Lc:
            r4 = r5
        Ld:
            android.graphics.RectF r3 = calculateIndicatorWidthForTab(r3, r4)
            r4 = 1065353216(0x3f800000, float:1.0)
            r5 = 0
            if (r1 >= 0) goto L1b
            float r4 = com.google.android.material.animation.AnimationUtils.lerp(r4, r5, r5, r0, r6)
            goto L1f
        L1b:
            float r4 = com.google.android.material.animation.AnimationUtils.lerp(r5, r4, r0, r4, r6)
        L1f:
            float r5 = r3.left
            int r5 = (int) r5
            android.graphics.Rect r6 = r7.getBounds()
            int r6 = r6.top
            float r3 = r3.right
            int r3 = (int) r3
            android.graphics.Rect r0 = r7.getBounds()
            int r0 = r0.bottom
            r7.setBounds(r5, r6, r3, r0)
            r3 = 1132396544(0x437f0000, float:255.0)
            float r4 = r4 * r3
            int r3 = (int) r4
            r7.setAlpha(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.FadeTabIndicatorInterpolator.updateIndicatorForOffset(com.google.android.material.tabs.TabLayout, android.view.View, android.view.View, float, android.graphics.drawable.Drawable):void");
    }
}
