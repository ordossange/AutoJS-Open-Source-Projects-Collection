package com.google.android.material.internal;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.LinearLayoutCompat;

/* JADX INFO: loaded from: classes.dex */
public class ForegroundLinearLayout extends LinearLayoutCompat {
    private Drawable foreground;
    boolean foregroundBoundsChanged;
    private int foregroundGravity;
    protected boolean mForegroundInPadding;
    private final Rect overlayBounds;
    private final Rect selfBounds;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ForegroundLinearLayout(android.content.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.<init>(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.ForegroundLinearLayout.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ForegroundLinearLayout(android.content.Context r2, android.util.AttributeSet r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.ForegroundLinearLayout.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ForegroundLinearLayout(android.content.Context r9, android.util.AttributeSet r10, int r11) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r8.<init>(r9, r10, r11)
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r8.selfBounds = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r8.overlayBounds = r0
            r0 = 119(0x77, float:1.67E-43)
            r8.foregroundGravity = r0
            r0 = 1
            r8.mForegroundInPadding = r0
            r1 = 0
            r8.foregroundBoundsChanged = r1
            int[] r4 = com.google.android.material.R.styleable.ForegroundLinearLayout
            r6 = 0
            int[] r7 = new int[r1]
            r2 = r9
            r3 = r10
            r5 = r11
            android.content.res.TypedArray r9 = com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(r2, r3, r4, r5, r6, r7)
            int r10 = com.google.android.material.R.styleable.ForegroundLinearLayout_android_foregroundGravity
            int r11 = r8.foregroundGravity
            int r10 = r9.getInt(r10, r11)
            r8.foregroundGravity = r10
            int r10 = com.google.android.material.R.styleable.ForegroundLinearLayout_android_foreground
            android.graphics.drawable.Drawable r10 = r9.getDrawable(r10)
            if (r10 == 0) goto L41
            r8.setForeground(r10)
        L41:
            int r10 = com.google.android.material.R.styleable.ForegroundLinearLayout_foregroundInsidePadding
            boolean r10 = r9.getBoolean(r10, r0)
            r8.mForegroundInPadding = r10
            r9.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.ForegroundLinearLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View
    public int getForegroundGravity() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.foregroundGravity
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.ForegroundLinearLayout.getForegroundGravity():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View
    public void setForegroundGravity(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.foregroundGravity
            if (r0 == r2) goto L30
            r0 = 8388615(0x800007, float:1.1754953E-38)
            r0 = r0 & r2
            if (r0 != 0) goto L13
            r0 = 8388611(0x800003, float:1.1754948E-38)
            r2 = r2 | r0
        L13:
            r0 = r2 & 112(0x70, float:1.57E-43)
            if (r0 != 0) goto L19
            r2 = r2 | 48
        L19:
            r1.foregroundGravity = r2
            r0 = 119(0x77, float:1.67E-43)
            if (r2 != r0) goto L2d
            android.graphics.drawable.Drawable r2 = r1.foreground
            if (r2 == 0) goto L2d
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            android.graphics.drawable.Drawable r0 = r1.foreground
            r0.getPadding(r2)
        L2d:
            r1.requestLayout()
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.ForegroundLinearLayout.setForegroundGravity(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View
    protected boolean verifyDrawable(android.graphics.drawable.Drawable r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = super.verifyDrawable(r2)
            if (r0 != 0) goto L12
            android.graphics.drawable.Drawable r0 = r1.foreground
            if (r2 != r0) goto L10
            goto L12
        L10:
            r2 = 0
            goto L13
        L12:
            r2 = 1
        L13:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.ForegroundLinearLayout.verifyDrawable(android.graphics.drawable.Drawable):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.jumpDrawablesToCurrentState()
            android.graphics.drawable.Drawable r0 = r1.foreground
            if (r0 == 0) goto Lf
            r0.jumpToCurrentState()
        Lf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.ForegroundLinearLayout.jumpDrawablesToCurrentState():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.drawableStateChanged()
            android.graphics.drawable.Drawable r0 = r2.foreground
            if (r0 == 0) goto L1b
            boolean r0 = r0.isStateful()
            if (r0 == 0) goto L1b
            android.graphics.drawable.Drawable r0 = r2.foreground
            int[] r1 = r2.getDrawableState()
            r0.setState(r1)
        L1b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.ForegroundLinearLayout.drawableStateChanged():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View
    public void setForeground(android.graphics.drawable.Drawable r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.drawable.Drawable r0 = r2.foreground
            if (r0 == r3) goto L47
            if (r0 == 0) goto L14
            r1 = 0
            r0.setCallback(r1)
            android.graphics.drawable.Drawable r0 = r2.foreground
            r2.unscheduleDrawable(r0)
        L14:
            r2.foreground = r3
            r0 = 1
            r2.foregroundBoundsChanged = r0
            if (r3 == 0) goto L3e
            r0 = 0
            r2.setWillNotDraw(r0)
            r3.setCallback(r2)
            boolean r0 = r3.isStateful()
            if (r0 == 0) goto L2f
            int[] r0 = r2.getDrawableState()
            r3.setState(r0)
        L2f:
            int r0 = r2.foregroundGravity
            r1 = 119(0x77, float:1.67E-43)
            if (r0 != r1) goto L41
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r3.getPadding(r0)
            goto L41
        L3e:
            r2.setWillNotDraw(r0)
        L41:
            r2.requestLayout()
            r2.invalidate()
        L47:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.ForegroundLinearLayout.setForeground(android.graphics.drawable.Drawable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View
    public android.graphics.drawable.Drawable getForeground() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.drawable.Drawable r0 = r1.foreground
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.ForegroundLinearLayout.getForeground():android.graphics.drawable.Drawable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r2, int r3, int r4, int r5, int r6) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onLayout(r2, r3, r4, r5, r6)
            boolean r3 = r1.foregroundBoundsChanged
            r2 = r2 | r3
            r1.foregroundBoundsChanged = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.ForegroundLinearLayout.onLayout(boolean, int, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View
    protected void onSizeChanged(int r2, int r3, int r4, int r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onSizeChanged(r2, r3, r4, r5)
            r2 = 1
            r1.foregroundBoundsChanged = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.ForegroundLinearLayout.onSizeChanged(int, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View
    public void draw(android.graphics.Canvas r9) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.draw(r9)
            android.graphics.drawable.Drawable r0 = r8.foreground
            if (r0 == 0) goto L59
            boolean r1 = r8.foregroundBoundsChanged
            if (r1 == 0) goto L56
            r1 = 0
            r8.foregroundBoundsChanged = r1
            android.graphics.Rect r2 = r8.selfBounds
            android.graphics.Rect r3 = r8.overlayBounds
            int r4 = r8.getRight()
            int r5 = r8.getLeft()
            int r4 = r4 - r5
            int r5 = r8.getBottom()
            int r6 = r8.getTop()
            int r5 = r5 - r6
            boolean r6 = r8.mForegroundInPadding
            if (r6 == 0) goto L31
            r2.set(r1, r1, r4, r5)
            goto L46
        L31:
            int r1 = r8.getPaddingLeft()
            int r6 = r8.getPaddingTop()
            int r7 = r8.getPaddingRight()
            int r4 = r4 - r7
            int r7 = r8.getPaddingBottom()
            int r5 = r5 - r7
            r2.set(r1, r6, r4, r5)
        L46:
            int r1 = r8.foregroundGravity
            int r4 = r0.getIntrinsicWidth()
            int r5 = r0.getIntrinsicHeight()
            android.view.Gravity.apply(r1, r4, r5, r2, r3)
            r0.setBounds(r3)
        L56:
            r0.draw(r9)
        L59:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.ForegroundLinearLayout.draw(android.graphics.Canvas):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View
    public void drawableHotspotChanged(float r2, float r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.drawableHotspotChanged(r2, r3)
            android.graphics.drawable.Drawable r0 = r1.foreground
            if (r0 == 0) goto Lf
            r0.setHotspot(r2, r3)
        Lf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.ForegroundLinearLayout.drawableHotspotChanged(float, float):void");
    }
}
