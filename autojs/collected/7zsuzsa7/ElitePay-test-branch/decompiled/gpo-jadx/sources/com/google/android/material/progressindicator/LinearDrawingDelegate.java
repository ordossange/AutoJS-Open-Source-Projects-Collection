package com.google.android.material.progressindicator;

/* JADX INFO: loaded from: classes.dex */
final class LinearDrawingDelegate extends DrawingDelegate<LinearProgressIndicatorSpec> {
    private float displayedCornerRadius;
    private float displayedTrackThickness;
    private float trackLength;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public int getPreferredWidth() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = -1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.progressindicator.LinearDrawingDelegate.getPreferredWidth():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public LinearDrawingDelegate(com.google.android.material.progressindicator.LinearProgressIndicatorSpec r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            r2 = 1133903872(0x43960000, float:300.0)
            r1.trackLength = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.progressindicator.LinearDrawingDelegate.<init>(com.google.android.material.progressindicator.LinearProgressIndicatorSpec):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public int getPreferredHeight() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            S extends com.google.android.material.progressindicator.BaseProgressIndicatorSpec r0 = r1.spec
            com.google.android.material.progressindicator.LinearProgressIndicatorSpec r0 = (com.google.android.material.progressindicator.LinearProgressIndicatorSpec) r0
            int r0 = r0.trackThickness
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.progressindicator.LinearDrawingDelegate.getPreferredHeight():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public void adjustCanvas(android.graphics.Canvas r7, android.graphics.Rect r8, float r9) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r8.width()
            float r0 = (float) r0
            r6.trackLength = r0
            S extends com.google.android.material.progressindicator.BaseProgressIndicatorSpec r0 = r6.spec
            com.google.android.material.progressindicator.LinearProgressIndicatorSpec r0 = (com.google.android.material.progressindicator.LinearProgressIndicatorSpec) r0
            int r0 = r0.trackThickness
            float r0 = (float) r0
            int r1 = r8.left
            float r1 = (float) r1
            int r2 = r8.width()
            float r2 = (float) r2
            r3 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r3
            float r1 = r1 + r2
            int r2 = r8.top
            float r2 = (float) r2
            int r4 = r8.height()
            float r4 = (float) r4
            float r4 = r4 / r3
            float r2 = r2 + r4
            int r8 = r8.height()
            S extends com.google.android.material.progressindicator.BaseProgressIndicatorSpec r4 = r6.spec
            com.google.android.material.progressindicator.LinearProgressIndicatorSpec r4 = (com.google.android.material.progressindicator.LinearProgressIndicatorSpec) r4
            int r4 = r4.trackThickness
            int r8 = r8 - r4
            float r8 = (float) r8
            float r8 = r8 / r3
            r4 = 0
            float r8 = java.lang.Math.max(r4, r8)
            float r2 = r2 + r8
            r7.translate(r1, r2)
            S extends com.google.android.material.progressindicator.BaseProgressIndicatorSpec r8 = r6.spec
            com.google.android.material.progressindicator.LinearProgressIndicatorSpec r8 = (com.google.android.material.progressindicator.LinearProgressIndicatorSpec) r8
            boolean r8 = r8.drawHorizontallyInverse
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r8 == 0) goto L4e
            r7.scale(r1, r2)
        L4e:
            com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange r8 = r6.drawable
            boolean r8 = r8.isShowing()
            if (r8 == 0) goto L5f
            S extends com.google.android.material.progressindicator.BaseProgressIndicatorSpec r8 = r6.spec
            com.google.android.material.progressindicator.LinearProgressIndicatorSpec r8 = (com.google.android.material.progressindicator.LinearProgressIndicatorSpec) r8
            int r8 = r8.showAnimationBehavior
            r5 = 1
            if (r8 == r5) goto L70
        L5f:
            com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange r8 = r6.drawable
            boolean r8 = r8.isHiding()
            if (r8 == 0) goto L73
            S extends com.google.android.material.progressindicator.BaseProgressIndicatorSpec r8 = r6.spec
            com.google.android.material.progressindicator.LinearProgressIndicatorSpec r8 = (com.google.android.material.progressindicator.LinearProgressIndicatorSpec) r8
            int r8 = r8.hideAnimationBehavior
            r5 = 2
            if (r8 != r5) goto L73
        L70:
            r7.scale(r2, r1)
        L73:
            com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange r8 = r6.drawable
            boolean r8 = r8.isShowing()
            if (r8 != 0) goto L83
            com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange r8 = r6.drawable
            boolean r8 = r8.isHiding()
            if (r8 == 0) goto L91
        L83:
            S extends com.google.android.material.progressindicator.BaseProgressIndicatorSpec r8 = r6.spec
            com.google.android.material.progressindicator.LinearProgressIndicatorSpec r8 = (com.google.android.material.progressindicator.LinearProgressIndicatorSpec) r8
            int r8 = r8.trackThickness
            float r8 = (float) r8
            float r1 = r9 - r2
            float r8 = r8 * r1
            float r8 = r8 / r3
            r7.translate(r4, r8)
        L91:
            float r8 = r6.trackLength
            float r1 = -r8
            float r1 = r1 / r3
            float r2 = -r0
            float r2 = r2 / r3
            float r8 = r8 / r3
            float r0 = r0 / r3
            r7.clipRect(r1, r2, r8, r0)
            S extends com.google.android.material.progressindicator.BaseProgressIndicatorSpec r7 = r6.spec
            com.google.android.material.progressindicator.LinearProgressIndicatorSpec r7 = (com.google.android.material.progressindicator.LinearProgressIndicatorSpec) r7
            int r7 = r7.trackThickness
            float r7 = (float) r7
            float r7 = r7 * r9
            r6.displayedTrackThickness = r7
            S extends com.google.android.material.progressindicator.BaseProgressIndicatorSpec r7 = r6.spec
            com.google.android.material.progressindicator.LinearProgressIndicatorSpec r7 = (com.google.android.material.progressindicator.LinearProgressIndicatorSpec) r7
            int r7 = r7.trackCornerRadius
            float r7 = (float) r7
            float r7 = r7 * r9
            r6.displayedCornerRadius = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.progressindicator.LinearDrawingDelegate.adjustCanvas(android.graphics.Canvas, android.graphics.Rect, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public void fillIndicator(android.graphics.Canvas r6, android.graphics.Paint r7, float r8, float r9, int r10) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r0 != 0) goto La
            return
        La:
            float r0 = r5.trackLength
            float r1 = -r0
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r2
            float r3 = r5.displayedCornerRadius
            float r4 = r3 * r2
            float r4 = r0 - r4
            float r8 = r8 * r4
            float r1 = r1 + r8
            float r8 = -r0
            float r8 = r8 / r2
            float r4 = r3 * r2
            float r0 = r0 - r4
            float r9 = r9 * r0
            float r8 = r8 + r9
            float r3 = r3 * r2
            float r8 = r8 + r3
            android.graphics.Paint$Style r9 = android.graphics.Paint.Style.FILL
            r7.setStyle(r9)
            r9 = 1
            r7.setAntiAlias(r9)
            r7.setColor(r10)
            android.graphics.RectF r9 = new android.graphics.RectF
            float r10 = r5.displayedTrackThickness
            float r0 = -r10
            float r0 = r0 / r2
            float r10 = r10 / r2
            r9.<init>(r1, r0, r8, r10)
            float r8 = r5.displayedCornerRadius
            r6.drawRoundRect(r9, r8, r8, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.progressindicator.LinearDrawingDelegate.fillIndicator(android.graphics.Canvas, android.graphics.Paint, float, float, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.material.progressindicator.DrawingDelegate
    void fillTrack(android.graphics.Canvas r7, android.graphics.Paint r8) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            S extends com.google.android.material.progressindicator.BaseProgressIndicatorSpec r0 = r6.spec
            com.google.android.material.progressindicator.LinearProgressIndicatorSpec r0 = (com.google.android.material.progressindicator.LinearProgressIndicatorSpec) r0
            int r0 = r0.trackColor
            com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange r1 = r6.drawable
            int r1 = r1.getAlpha()
            int r0 = com.google.android.material.color.MaterialColors.compositeARGBWithAlpha(r0, r1)
            android.graphics.Paint$Style r1 = android.graphics.Paint.Style.FILL
            r8.setStyle(r1)
            r1 = 1
            r8.setAntiAlias(r1)
            r8.setColor(r0)
            android.graphics.RectF r0 = new android.graphics.RectF
            float r1 = r6.trackLength
            float r2 = -r1
            r3 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r3
            float r4 = r6.displayedTrackThickness
            float r5 = -r4
            float r5 = r5 / r3
            float r1 = r1 / r3
            float r4 = r4 / r3
            r0.<init>(r2, r5, r1, r4)
            float r1 = r6.displayedCornerRadius
            r7.drawRoundRect(r0, r1, r1, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.progressindicator.LinearDrawingDelegate.fillTrack(android.graphics.Canvas, android.graphics.Paint):void");
    }
}
