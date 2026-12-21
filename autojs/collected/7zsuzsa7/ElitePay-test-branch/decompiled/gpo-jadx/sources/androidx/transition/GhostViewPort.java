package androidx.transition;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
class GhostViewPort extends ViewGroup implements GhostView {
    private Matrix mMatrix;
    private final ViewTreeObserver.OnPreDrawListener mOnPreDrawListener;
    int mReferences;
    ViewGroup mStartParent;
    View mStartView;
    final View mView;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r2, int r3, int r4, int r5, int r6) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.GhostViewPort.onLayout(boolean, int, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    GhostViewPort(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r2.getContext()
            r1.<init>(r0)
            androidx.transition.GhostViewPort$1 r0 = new androidx.transition.GhostViewPort$1
            r0.<init>(r1)
            r1.mOnPreDrawListener = r0
            r1.mView = r2
            r2 = 0
            r1.setWillNotDraw(r2)
            r2 = 2
            r0 = 0
            r1.setLayerType(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.GhostViewPort.<init>(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View, androidx.transition.GhostView
    public void setVisibility(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.setVisibility(r2)
            android.view.View r0 = r1.mView
            androidx.transition.GhostViewPort r0 = getGhostView(r0)
            if (r0 != r1) goto L1a
            if (r2 != 0) goto L14
            r2 = 4
            goto L15
        L14:
            r2 = 0
        L15:
            android.view.View r0 = r1.mView
            androidx.transition.ViewUtils.setTransitionVisibility(r0, r2)
        L1a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.GhostViewPort.setVisibility(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void setMatrix(android.graphics.Matrix r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mMatrix = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.GhostViewPort.setMatrix(android.graphics.Matrix):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.GhostView
    public void reserveEndViewTransition(android.view.ViewGroup r2, android.view.View r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mStartParent = r2
            r1.mStartView = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.GhostViewPort.reserveEndViewTransition(android.view.ViewGroup, android.view.View):void");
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
    protected void onAttachedToWindow() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onAttachedToWindow()
            android.view.View r0 = r2.mView
            setGhostView(r0, r2)
            android.view.View r0 = r2.mView
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
            android.view.ViewTreeObserver$OnPreDrawListener r1 = r2.mOnPreDrawListener
            r0.addOnPreDrawListener(r1)
            android.view.View r0 = r2.mView
            r1 = 4
            androidx.transition.ViewUtils.setTransitionVisibility(r0, r1)
            android.view.View r0 = r2.mView
            android.view.ViewParent r0 = r0.getParent()
            if (r0 == 0) goto L31
            android.view.View r0 = r2.mView
            android.view.ViewParent r0 = r0.getParent()
            android.view.View r0 = (android.view.View) r0
            r0.invalidate()
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.GhostViewPort.onAttachedToWindow():void");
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
    protected void onDetachedFromWindow() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r2.mView
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
            android.view.ViewTreeObserver$OnPreDrawListener r1 = r2.mOnPreDrawListener
            r0.removeOnPreDrawListener(r1)
            android.view.View r0 = r2.mView
            r1 = 0
            androidx.transition.ViewUtils.setTransitionVisibility(r0, r1)
            android.view.View r0 = r2.mView
            r1 = 0
            setGhostView(r0, r1)
            android.view.View r0 = r2.mView
            android.view.ViewParent r0 = r0.getParent()
            if (r0 == 0) goto L2f
            android.view.View r0 = r2.mView
            android.view.ViewParent r0 = r0.getParent()
            android.view.View r0 = (android.view.View) r0
            r0.invalidate()
        L2f:
            super.onDetachedFromWindow()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.GhostViewPort.onDetachedFromWindow():void");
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
    protected void onDraw(android.graphics.Canvas r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            androidx.transition.CanvasUtils.enableZ(r5, r0)
            android.graphics.Matrix r0 = r4.mMatrix
            r5.setMatrix(r0)
            android.view.View r0 = r4.mView
            r1 = 0
            androidx.transition.ViewUtils.setTransitionVisibility(r0, r1)
            android.view.View r0 = r4.mView
            r0.invalidate()
            android.view.View r0 = r4.mView
            r2 = 4
            androidx.transition.ViewUtils.setTransitionVisibility(r0, r2)
            android.view.View r0 = r4.mView
            long r2 = r4.getDrawingTime()
            r4.drawChild(r5, r0, r2)
            androidx.transition.CanvasUtils.enableZ(r5, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.GhostViewPort.onDraw(android.graphics.Canvas):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void copySize(android.view.View r4, android.view.View r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.getLeft()
            int r1 = r5.getTop()
            int r2 = r5.getLeft()
            int r3 = r4.getWidth()
            int r2 = r2 + r3
            int r3 = r5.getTop()
            int r4 = r4.getHeight()
            int r3 = r3 + r4
            androidx.transition.ViewUtils.setLeftTopRightBottom(r5, r0, r1, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.GhostViewPort.copySize(android.view.View, android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static androidx.transition.GhostViewPort getGhostView(android.view.View r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = androidx.transition.R.id.ghost_view
            java.lang.Object r1 = r1.getTag(r0)
            androidx.transition.GhostViewPort r1 = (androidx.transition.GhostViewPort) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.GhostViewPort.getGhostView(android.view.View):androidx.transition.GhostViewPort");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void setGhostView(android.view.View r1, androidx.transition.GhostViewPort r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = androidx.transition.R.id.ghost_view
            r1.setTag(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.GhostViewPort.setGhostView(android.view.View, androidx.transition.GhostViewPort):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void calculateMatrix(android.view.View r1, android.view.ViewGroup r2, android.graphics.Matrix r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.ViewParent r1 = r1.getParent()
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            r3.reset()
            androidx.transition.ViewUtils.transformMatrixToGlobal(r1, r3)
            int r0 = r1.getScrollX()
            int r0 = -r0
            float r0 = (float) r0
            int r1 = r1.getScrollY()
            int r1 = -r1
            float r1 = (float) r1
            r3.preTranslate(r0, r1)
            androidx.transition.ViewUtils.transformMatrixToLocal(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.GhostViewPort.calculateMatrix(android.view.View, android.view.ViewGroup, android.graphics.Matrix):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static androidx.transition.GhostViewPort addGhost(android.view.View r4, android.view.ViewGroup r5, android.graphics.Matrix r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.ViewParent r0 = r4.getParent()
            boolean r0 = r0 instanceof android.view.ViewGroup
            if (r0 == 0) goto L5e
            androidx.transition.GhostViewHolder r0 = androidx.transition.GhostViewHolder.getHolder(r5)
            androidx.transition.GhostViewPort r1 = getGhostView(r4)
            if (r1 == 0) goto L26
            android.view.ViewParent r2 = r1.getParent()
            androidx.transition.GhostViewHolder r2 = (androidx.transition.GhostViewHolder) r2
            if (r2 == r0) goto L26
            int r3 = r1.mReferences
            r2.removeView(r1)
            r1 = 0
            goto L27
        L26:
            r3 = 0
        L27:
            if (r1 != 0) goto L52
            if (r6 != 0) goto L33
            android.graphics.Matrix r6 = new android.graphics.Matrix
            r6.<init>()
            calculateMatrix(r4, r5, r6)
        L33:
            androidx.transition.GhostViewPort r1 = new androidx.transition.GhostViewPort
            r1.<init>(r4)
            r1.setMatrix(r6)
            if (r0 != 0) goto L43
            androidx.transition.GhostViewHolder r0 = new androidx.transition.GhostViewHolder
            r0.<init>(r5)
            goto L46
        L43:
            r0.popToOverlayTop()
        L46:
            copySize(r5, r0)
            copySize(r5, r1)
            r0.addGhostView(r1)
            r1.mReferences = r3
            goto L57
        L52:
            if (r6 == 0) goto L57
            r1.setMatrix(r6)
        L57:
            int r4 = r1.mReferences
            int r4 = r4 + 1
            r1.mReferences = r4
            return r1
        L5e:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Ghosted views must be parented by a ViewGroup"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.GhostViewPort.addGhost(android.view.View, android.view.ViewGroup, android.graphics.Matrix):androidx.transition.GhostViewPort");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void removeGhost(android.view.View r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.transition.GhostViewPort r1 = getGhostView(r1)
            if (r1 == 0) goto L1c
            int r0 = r1.mReferences
            int r0 = r0 + (-1)
            r1.mReferences = r0
            if (r0 > 0) goto L1c
            android.view.ViewParent r0 = r1.getParent()
            androidx.transition.GhostViewHolder r0 = (androidx.transition.GhostViewHolder) r0
            r0.removeView(r1)
        L1c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.GhostViewPort.removeGhost(android.view.View):void");
    }
}
