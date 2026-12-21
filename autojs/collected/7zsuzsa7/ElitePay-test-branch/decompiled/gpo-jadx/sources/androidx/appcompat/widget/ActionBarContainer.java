package androidx.appcompat.widget;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {
    private View mActionBarView;
    Drawable mBackground;
    private View mContextView;
    private int mHeight;
    boolean mIsSplit;
    boolean mIsStacked;
    private boolean mIsTransitioning;
    Drawable mSplitBackground;
    Drawable mStackedBackground;
    private View mTabContainer;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public android.view.ActionMode startActionModeForChild(android.view.View r2, android.view.ActionMode.Callback r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.startActionModeForChild(android.view.View, android.view.ActionMode$Callback):android.view.ActionMode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ActionBarContainer(android.content.Context r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ActionBarContainer(android.content.Context r3, android.util.AttributeSet r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>(r3, r4)
            androidx.appcompat.widget.ActionBarBackgroundDrawable r0 = new androidx.appcompat.widget.ActionBarBackgroundDrawable
            r0.<init>(r2)
            androidx.core.view.ViewCompat.setBackground(r2, r0)
            int[] r0 = androidx.appcompat.R.styleable.ActionBar
            android.content.res.TypedArray r3 = r3.obtainStyledAttributes(r4, r0)
            int r4 = androidx.appcompat.R.styleable.ActionBar_background
            android.graphics.drawable.Drawable r4 = r3.getDrawable(r4)
            r2.mBackground = r4
            int r4 = androidx.appcompat.R.styleable.ActionBar_backgroundStacked
            android.graphics.drawable.Drawable r4 = r3.getDrawable(r4)
            r2.mStackedBackground = r4
            int r4 = androidx.appcompat.R.styleable.ActionBar_height
            r0 = -1
            int r4 = r3.getDimensionPixelSize(r4, r0)
            r2.mHeight = r4
            int r4 = r2.getId()
            int r0 = androidx.appcompat.R.id.split_action_bar
            r1 = 1
            if (r4 != r0) goto L42
            r2.mIsSplit = r1
            int r4 = androidx.appcompat.R.styleable.ActionBar_backgroundSplit
            android.graphics.drawable.Drawable r4 = r3.getDrawable(r4)
            r2.mSplitBackground = r4
        L42:
            r3.recycle()
            boolean r3 = r2.mIsSplit
            r4 = 0
            if (r3 == 0) goto L4f
            android.graphics.drawable.Drawable r3 = r2.mSplitBackground
            if (r3 != 0) goto L58
            goto L59
        L4f:
            android.graphics.drawable.Drawable r3 = r2.mBackground
            if (r3 != 0) goto L58
            android.graphics.drawable.Drawable r3 = r2.mStackedBackground
            if (r3 != 0) goto L58
            goto L59
        L58:
            r1 = r4
        L59:
            r2.setWillNotDraw(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.<init>(android.content.Context, android.util.AttributeSet):void");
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
    public void onFinishInflate() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onFinishInflate()
            int r0 = androidx.appcompat.R.id.action_bar
            android.view.View r0 = r1.findViewById(r0)
            r1.mActionBarView = r0
            int r0 = androidx.appcompat.R.id.action_context_bar
            android.view.View r0 = r1.findViewById(r0)
            r1.mContextView = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.onFinishInflate():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setPrimaryBackground(android.graphics.drawable.Drawable r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.drawable.Drawable r0 = r4.mBackground
            if (r0 == 0) goto L12
            r1 = 0
            r0.setCallback(r1)
            android.graphics.drawable.Drawable r0 = r4.mBackground
            r4.unscheduleDrawable(r0)
        L12:
            r4.mBackground = r5
            if (r5 == 0) goto L38
            r5.setCallback(r4)
            android.view.View r5 = r4.mActionBarView
            if (r5 == 0) goto L38
            android.graphics.drawable.Drawable r0 = r4.mBackground
            int r5 = r5.getLeft()
            android.view.View r1 = r4.mActionBarView
            int r1 = r1.getTop()
            android.view.View r2 = r4.mActionBarView
            int r2 = r2.getRight()
            android.view.View r3 = r4.mActionBarView
            int r3 = r3.getBottom()
            r0.setBounds(r5, r1, r2, r3)
        L38:
            boolean r5 = r4.mIsSplit
            r0 = 1
            r1 = 0
            if (r5 == 0) goto L43
            android.graphics.drawable.Drawable r5 = r4.mSplitBackground
            if (r5 != 0) goto L4c
            goto L4d
        L43:
            android.graphics.drawable.Drawable r5 = r4.mBackground
            if (r5 != 0) goto L4c
            android.graphics.drawable.Drawable r5 = r4.mStackedBackground
            if (r5 != 0) goto L4c
            goto L4d
        L4c:
            r0 = r1
        L4d:
            r4.setWillNotDraw(r0)
            r4.invalidate()
            androidx.appcompat.widget.ActionBarContainer.Api21Impl.invalidateOutline(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.setPrimaryBackground(android.graphics.drawable.Drawable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setStackedBackground(android.graphics.drawable.Drawable r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.drawable.Drawable r0 = r4.mStackedBackground
            if (r0 == 0) goto L12
            r1 = 0
            r0.setCallback(r1)
            android.graphics.drawable.Drawable r0 = r4.mStackedBackground
            r4.unscheduleDrawable(r0)
        L12:
            r4.mStackedBackground = r5
            if (r5 == 0) goto L3c
            r5.setCallback(r4)
            boolean r5 = r4.mIsStacked
            if (r5 == 0) goto L3c
            android.graphics.drawable.Drawable r5 = r4.mStackedBackground
            if (r5 == 0) goto L3c
            android.view.View r0 = r4.mTabContainer
            int r0 = r0.getLeft()
            android.view.View r1 = r4.mTabContainer
            int r1 = r1.getTop()
            android.view.View r2 = r4.mTabContainer
            int r2 = r2.getRight()
            android.view.View r3 = r4.mTabContainer
            int r3 = r3.getBottom()
            r5.setBounds(r0, r1, r2, r3)
        L3c:
            boolean r5 = r4.mIsSplit
            r0 = 1
            r1 = 0
            if (r5 == 0) goto L47
            android.graphics.drawable.Drawable r5 = r4.mSplitBackground
            if (r5 != 0) goto L50
            goto L51
        L47:
            android.graphics.drawable.Drawable r5 = r4.mBackground
            if (r5 != 0) goto L50
            android.graphics.drawable.Drawable r5 = r4.mStackedBackground
            if (r5 != 0) goto L50
            goto L51
        L50:
            r0 = r1
        L51:
            r4.setWillNotDraw(r0)
            r4.invalidate()
            androidx.appcompat.widget.ActionBarContainer.Api21Impl.invalidateOutline(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.setStackedBackground(android.graphics.drawable.Drawable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setSplitBackground(android.graphics.drawable.Drawable r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.drawable.Drawable r0 = r3.mSplitBackground
            if (r0 == 0) goto L12
            r1 = 0
            r0.setCallback(r1)
            android.graphics.drawable.Drawable r0 = r3.mSplitBackground
            r3.unscheduleDrawable(r0)
        L12:
            r3.mSplitBackground = r4
            r0 = 0
            if (r4 == 0) goto L2d
            r4.setCallback(r3)
            boolean r4 = r3.mIsSplit
            if (r4 == 0) goto L2d
            android.graphics.drawable.Drawable r4 = r3.mSplitBackground
            if (r4 == 0) goto L2d
            int r1 = r3.getMeasuredWidth()
            int r2 = r3.getMeasuredHeight()
            r4.setBounds(r0, r0, r1, r2)
        L2d:
            boolean r4 = r3.mIsSplit
            r1 = 1
            if (r4 == 0) goto L38
            android.graphics.drawable.Drawable r4 = r3.mSplitBackground
            if (r4 != 0) goto L41
        L36:
            r0 = r1
            goto L41
        L38:
            android.graphics.drawable.Drawable r4 = r3.mBackground
            if (r4 != 0) goto L41
            android.graphics.drawable.Drawable r4 = r3.mStackedBackground
            if (r4 != 0) goto L41
            goto L36
        L41:
            r3.setWillNotDraw(r0)
            r3.invalidate()
            androidx.appcompat.widget.ActionBarContainer.Api21Impl.invalidateOutline(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.setSplitBackground(android.graphics.drawable.Drawable):void");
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
    public void setVisibility(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.setVisibility(r3)
            r0 = 0
            if (r3 != 0) goto Ld
            r3 = 1
            goto Le
        Ld:
            r3 = r0
        Le:
            android.graphics.drawable.Drawable r1 = r2.mBackground
            if (r1 == 0) goto L15
            r1.setVisible(r3, r0)
        L15:
            android.graphics.drawable.Drawable r1 = r2.mStackedBackground
            if (r1 == 0) goto L1c
            r1.setVisible(r3, r0)
        L1c:
            android.graphics.drawable.Drawable r1 = r2.mSplitBackground
            if (r1 == 0) goto L23
            r1.setVisible(r3, r0)
        L23:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.setVisibility(int):void");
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
            android.graphics.drawable.Drawable r0 = r1.mBackground
            if (r2 != r0) goto Ld
            boolean r0 = r1.mIsSplit
            if (r0 == 0) goto L23
        Ld:
            android.graphics.drawable.Drawable r0 = r1.mStackedBackground
            if (r2 != r0) goto L15
            boolean r0 = r1.mIsStacked
            if (r0 != 0) goto L23
        L15:
            android.graphics.drawable.Drawable r0 = r1.mSplitBackground
            if (r2 != r0) goto L1d
            boolean r0 = r1.mIsSplit
            if (r0 != 0) goto L23
        L1d:
            boolean r2 = super.verifyDrawable(r2)
            if (r2 == 0) goto L25
        L23:
            r2 = 1
            goto L26
        L25:
            r2 = 0
        L26:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.verifyDrawable(android.graphics.drawable.Drawable):boolean");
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
            android.graphics.drawable.Drawable r0 = r2.mBackground
            if (r0 == 0) goto L1b
            boolean r0 = r0.isStateful()
            if (r0 == 0) goto L1b
            android.graphics.drawable.Drawable r0 = r2.mBackground
            int[] r1 = r2.getDrawableState()
            r0.setState(r1)
        L1b:
            android.graphics.drawable.Drawable r0 = r2.mStackedBackground
            if (r0 == 0) goto L2e
            boolean r0 = r0.isStateful()
            if (r0 == 0) goto L2e
            android.graphics.drawable.Drawable r0 = r2.mStackedBackground
            int[] r1 = r2.getDrawableState()
            r0.setState(r1)
        L2e:
            android.graphics.drawable.Drawable r0 = r2.mSplitBackground
            if (r0 == 0) goto L41
            boolean r0 = r0.isStateful()
            if (r0 == 0) goto L41
            android.graphics.drawable.Drawable r0 = r2.mSplitBackground
            int[] r1 = r2.getDrawableState()
            r0.setState(r1)
        L41:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.drawableStateChanged():void");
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
            android.graphics.drawable.Drawable r0 = r1.mBackground
            if (r0 == 0) goto Lf
            r0.jumpToCurrentState()
        Lf:
            android.graphics.drawable.Drawable r0 = r1.mStackedBackground
            if (r0 == 0) goto L16
            r0.jumpToCurrentState()
        L16:
            android.graphics.drawable.Drawable r0 = r1.mSplitBackground
            if (r0 == 0) goto L1d
            r0.jumpToCurrentState()
        L1d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.jumpDrawablesToCurrentState():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTransitioning(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mIsTransitioning = r2
            if (r2 == 0) goto Lc
            r2 = 393216(0x60000, float:5.51013E-40)
            goto Le
        Lc:
            r2 = 262144(0x40000, float:3.67342E-40)
        Le:
            r1.setDescendantFocusability(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.setTransitioning(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(android.view.MotionEvent r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mIsTransitioning
            if (r0 != 0) goto L12
            boolean r2 = super.onInterceptTouchEvent(r2)
            if (r2 == 0) goto L10
            goto L12
        L10:
            r2 = 0
            goto L13
        L12:
            r2 = 1
        L13:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.onInterceptTouchEvent(android.view.MotionEvent):boolean");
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
    public boolean onTouchEvent(android.view.MotionEvent r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onTouchEvent(r2)
            r2 = 1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.onTouchEvent(android.view.MotionEvent):boolean");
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
    public boolean onHoverEvent(android.view.MotionEvent r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onHoverEvent(r2)
            r2 = 1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.onHoverEvent(android.view.MotionEvent):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTabContainer(androidx.appcompat.widget.ScrollingTabContainerView r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r2.mTabContainer
            if (r0 == 0) goto Lc
            r2.removeView(r0)
        Lc:
            r2.mTabContainer = r3
            if (r3 == 0) goto L21
            r2.addView(r3)
            android.view.ViewGroup$LayoutParams r0 = r3.getLayoutParams()
            r1 = -1
            r0.width = r1
            r1 = -2
            r0.height = r1
            r0 = 0
            r3.setAllowCollapse(r0)
        L21:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.setTabContainer(androidx.appcompat.widget.ScrollingTabContainerView):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.view.View getTabContainer() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r1.mTabContainer
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.getTabContainer():android.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public android.view.ActionMode startActionModeForChild(android.view.View r2, android.view.ActionMode.Callback r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 == 0) goto Lc
            android.view.ActionMode r2 = super.startActionModeForChild(r2, r3, r4)
            return r2
        Lc:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.startActionModeForChild(android.view.View, android.view.ActionMode$Callback, int):android.view.ActionMode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean isCollapsed(android.view.View r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L18
            int r0 = r3.getVisibility()
            r1 = 8
            if (r0 == r1) goto L18
            int r3 = r3.getMeasuredHeight()
            if (r3 != 0) goto L16
            goto L18
        L16:
            r3 = 0
            goto L19
        L18:
            r3 = 1
        L19:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.isCollapsed(android.view.View):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int getMeasuredHeightWithMargins(android.view.View r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.ViewGroup$LayoutParams r0 = r3.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r0 = (android.widget.FrameLayout.LayoutParams) r0
            int r3 = r3.getMeasuredHeight()
            int r1 = r0.topMargin
            int r3 = r3 + r1
            int r0 = r0.bottomMargin
            int r3 = r3 + r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.getMeasuredHeightWithMargins(android.view.View):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int r4, int r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r3.mActionBarView
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 != 0) goto L21
            int r0 = android.view.View.MeasureSpec.getMode(r5)
            if (r0 != r1) goto L21
            int r0 = r3.mHeight
            if (r0 < 0) goto L21
            int r5 = android.view.View.MeasureSpec.getSize(r5)
            int r5 = java.lang.Math.min(r0, r5)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r1)
        L21:
            super.onMeasure(r4, r5)
            android.view.View r4 = r3.mActionBarView
            if (r4 != 0) goto L29
            return
        L29:
            int r4 = android.view.View.MeasureSpec.getMode(r5)
            android.view.View r0 = r3.mTabContainer
            if (r0 == 0) goto L78
            int r0 = r0.getVisibility()
            r2 = 8
            if (r0 == r2) goto L78
            r0 = 1073741824(0x40000000, float:2.0)
            if (r4 == r0) goto L78
            android.view.View r0 = r3.mActionBarView
            boolean r0 = r3.isCollapsed(r0)
            if (r0 != 0) goto L4c
            android.view.View r0 = r3.mActionBarView
            int r0 = r3.getMeasuredHeightWithMargins(r0)
            goto L5c
        L4c:
            android.view.View r0 = r3.mContextView
            boolean r0 = r3.isCollapsed(r0)
            if (r0 != 0) goto L5b
            android.view.View r0 = r3.mContextView
            int r0 = r3.getMeasuredHeightWithMargins(r0)
            goto L5c
        L5b:
            r0 = 0
        L5c:
            if (r4 != r1) goto L63
            int r4 = android.view.View.MeasureSpec.getSize(r5)
            goto L66
        L63:
            r4 = 2147483647(0x7fffffff, float:NaN)
        L66:
            int r5 = r3.getMeasuredWidth()
            android.view.View r1 = r3.mTabContainer
            int r1 = r3.getMeasuredHeightWithMargins(r1)
            int r0 = r0 + r1
            int r4 = java.lang.Math.min(r0, r4)
            r3.setMeasuredDimension(r5, r4)
        L78:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.onMeasure(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean r6, int r7, int r8, int r9, int r10) {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.onLayout(boolean, int, int, int, int):void");
    }

    private static class Api21Impl {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Api21Impl() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.Api21Impl.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static void invalidateOutline(androidx.appcompat.widget.ActionBarContainer r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.invalidateOutline()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.Api21Impl.invalidateOutline(androidx.appcompat.widget.ActionBarContainer):void");
        }
    }
}
