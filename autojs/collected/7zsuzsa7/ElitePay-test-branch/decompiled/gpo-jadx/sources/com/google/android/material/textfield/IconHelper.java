package com.google.android.material.textfield;

/* JADX INFO: loaded from: classes.dex */
class IconHelper {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void setCompatRippleBackgroundIfNeeded(com.google.android.material.internal.CheckableImageButton r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.IconHelper.setCompatRippleBackgroundIfNeeded(com.google.android.material.internal.CheckableImageButton):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private IconHelper() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.IconHelper.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void setIconOnClickListener(com.google.android.material.internal.CheckableImageButton r1, android.view.View.OnClickListener r2, android.view.View.OnLongClickListener r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.setOnClickListener(r2)
            setIconClickable(r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.IconHelper.setIconOnClickListener(com.google.android.material.internal.CheckableImageButton, android.view.View$OnClickListener, android.view.View$OnLongClickListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void setIconOnLongClickListener(com.google.android.material.internal.CheckableImageButton r1, android.view.View.OnLongClickListener r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.setOnLongClickListener(r2)
            setIconClickable(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.IconHelper.setIconOnLongClickListener(com.google.android.material.internal.CheckableImageButton, android.view.View$OnLongClickListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void setIconClickable(com.google.android.material.internal.CheckableImageButton r3, android.view.View.OnLongClickListener r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = androidx.core.view.ViewCompat.hasOnClickListeners(r3)
            r1 = 0
            r2 = 1
            if (r4 == 0) goto Lf
            r4 = r2
            goto L10
        Lf:
            r4 = r1
        L10:
            if (r0 != 0) goto L14
            if (r4 == 0) goto L15
        L14:
            r1 = r2
        L15:
            r3.setFocusable(r1)
            r3.setClickable(r0)
            r3.setPressable(r0)
            r3.setLongClickable(r4)
            if (r1 == 0) goto L24
            goto L25
        L24:
            r2 = 2
        L25:
            androidx.core.view.ViewCompat.setImportantForAccessibility(r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.IconHelper.setIconClickable(com.google.android.material.internal.CheckableImageButton, android.view.View$OnLongClickListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void applyIconTint(com.google.android.material.textfield.TextInputLayout r2, com.google.android.material.internal.CheckableImageButton r3, android.content.res.ColorStateList r4, android.graphics.PorterDuff.Mode r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.drawable.Drawable r0 = r3.getDrawable()
            if (r0 == 0) goto L37
            android.graphics.drawable.Drawable r0 = androidx.core.graphics.drawable.DrawableCompat.wrap(r0)
            android.graphics.drawable.Drawable r0 = r0.mutate()
            if (r4 == 0) goto L2f
            boolean r1 = r4.isStateful()
            if (r1 == 0) goto L2f
            int[] r2 = mergeIconState(r2, r3)
            int r1 = r4.getDefaultColor()
            int r2 = r4.getColorForState(r2, r1)
            android.content.res.ColorStateList r2 = android.content.res.ColorStateList.valueOf(r2)
            androidx.core.graphics.drawable.DrawableCompat.setTintList(r0, r2)
            goto L32
        L2f:
            androidx.core.graphics.drawable.DrawableCompat.setTintList(r0, r4)
        L32:
            if (r5 == 0) goto L37
            androidx.core.graphics.drawable.DrawableCompat.setTintMode(r0, r5)
        L37:
            android.graphics.drawable.Drawable r2 = r3.getDrawable()
            if (r2 == r0) goto L40
            r3.setImageDrawable(r0)
        L40:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.IconHelper.applyIconTint(com.google.android.material.textfield.TextInputLayout, com.google.android.material.internal.CheckableImageButton, android.content.res.ColorStateList, android.graphics.PorterDuff$Mode):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void refreshIconDrawableState(com.google.android.material.textfield.TextInputLayout r2, com.google.android.material.internal.CheckableImageButton r3, android.content.res.ColorStateList r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.drawable.Drawable r0 = r3.getDrawable()
            android.graphics.drawable.Drawable r1 = r3.getDrawable()
            if (r1 == 0) goto L36
            if (r4 == 0) goto L36
            boolean r1 = r4.isStateful()
            if (r1 != 0) goto L18
            goto L36
        L18:
            int[] r2 = mergeIconState(r2, r3)
            int r1 = r4.getDefaultColor()
            int r2 = r4.getColorForState(r2, r1)
            android.graphics.drawable.Drawable r4 = androidx.core.graphics.drawable.DrawableCompat.wrap(r0)
            android.graphics.drawable.Drawable r4 = r4.mutate()
            android.content.res.ColorStateList r2 = android.content.res.ColorStateList.valueOf(r2)
            androidx.core.graphics.drawable.DrawableCompat.setTintList(r4, r2)
            r3.setImageDrawable(r4)
        L36:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.IconHelper.refreshIconDrawableState(com.google.android.material.textfield.TextInputLayout, com.google.android.material.internal.CheckableImageButton, android.content.res.ColorStateList):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int[] mergeIconState(com.google.android.material.textfield.TextInputLayout r3, com.google.android.material.internal.CheckableImageButton r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r3 = r3.getDrawableState()
            int[] r4 = r4.getDrawableState()
            int r0 = r3.length
            int r1 = r3.length
            int r2 = r4.length
            int r1 = r1 + r2
            int[] r3 = java.util.Arrays.copyOf(r3, r1)
            r1 = 0
            int r2 = r4.length
            java.lang.System.arraycopy(r4, r1, r3, r0, r2)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.IconHelper.mergeIconState(com.google.android.material.textfield.TextInputLayout, com.google.android.material.internal.CheckableImageButton):int[]");
    }
}
