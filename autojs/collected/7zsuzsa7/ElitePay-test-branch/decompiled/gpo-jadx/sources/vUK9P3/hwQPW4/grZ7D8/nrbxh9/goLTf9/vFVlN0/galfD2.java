package vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.vFVlN0;

import androidx.recyclerview.widget.ItemTouchHelper;
import vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0;

/* JADX INFO: loaded from: classes.dex */
public class galfD2 extends ItemTouchHelper.Callback {
    private tGSpK0 mAdapter;
    private int mDragMoveFlags;
    private float mMoveThreshold;
    private int mSwipeMoveFlags;
    private float mSwipeThreshold;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public galfD2(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = 1036831949(0x3dcccccd, float:0.1)
            r1.mMoveThreshold = r0
            r0 = 1060320051(0x3f333333, float:0.7)
            r1.mSwipeThreshold = r0
            r0 = 15
            r1.mDragMoveFlags = r0
            r0 = 32
            r1.mSwipeMoveFlags = r0
            r1.mAdapter = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.vFVlN0.galfD2.<init>(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean pSRjz4(androidx.recyclerview.widget.RecyclerView.ViewHolder r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2.getItemViewType()
            r0 = 273(0x111, float:3.83E-43)
            if (r2 == r0) goto L1c
            r0 = 546(0x222, float:7.65E-43)
            if (r2 == r0) goto L1c
            r0 = 819(0x333, float:1.148E-42)
            if (r2 == r0) goto L1c
            r0 = 1365(0x555, float:1.913E-42)
            if (r2 != r0) goto L1a
            goto L1c
        L1a:
            r2 = 0
            goto L1d
        L1c:
            r2 = 1
        L1d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.vFVlN0.galfD2.pSRjz4(androidx.recyclerview.widget.RecyclerView$ViewHolder):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void clearView(androidx.recyclerview.widget.RecyclerView r4, androidx.recyclerview.widget.RecyclerView.ViewHolder r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.clearView(r4, r5)
            boolean r4 = r3.pSRjz4(r5)
            if (r4 == 0) goto Lf
            return
        Lf:
            android.view.View r4 = r5.itemView
            int r0 = vUK9P3.hwQPW4.grZ7D8.R.id.BaseQuickAdapter_dragging_support
            java.lang.Object r4 = r4.getTag(r0)
            r0 = 0
            if (r4 == 0) goto L3a
            android.view.View r4 = r5.itemView
            int r1 = vUK9P3.hwQPW4.grZ7D8.R.id.BaseQuickAdapter_dragging_support
            java.lang.Object r4 = r4.getTag(r1)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L3a
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0 r4 = r3.mAdapter
            r4.onItemDragEnd(r5)
            android.view.View r4 = r5.itemView
            int r1 = vUK9P3.hwQPW4.grZ7D8.R.id.BaseQuickAdapter_dragging_support
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
            r4.setTag(r1, r2)
        L3a:
            android.view.View r4 = r5.itemView
            int r1 = vUK9P3.hwQPW4.grZ7D8.R.id.BaseQuickAdapter_swiping_support
            java.lang.Object r4 = r4.getTag(r1)
            if (r4 == 0) goto L64
            android.view.View r4 = r5.itemView
            int r1 = vUK9P3.hwQPW4.grZ7D8.R.id.BaseQuickAdapter_swiping_support
            java.lang.Object r4 = r4.getTag(r1)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L64
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0 r4 = r3.mAdapter
            r4.onItemSwipeClear(r5)
            android.view.View r4 = r5.itemView
            int r5 = vUK9P3.hwQPW4.grZ7D8.R.id.BaseQuickAdapter_swiping_support
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r4.setTag(r5, r0)
        L64:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.vFVlN0.galfD2.clearView(androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public float getMoveThreshold(androidx.recyclerview.widget.RecyclerView.ViewHolder r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r2 = r1.mMoveThreshold
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.vFVlN0.galfD2.getMoveThreshold(androidx.recyclerview.widget.RecyclerView$ViewHolder):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public int getMovementFlags(androidx.recyclerview.widget.RecyclerView r2, androidx.recyclerview.widget.RecyclerView.ViewHolder r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r2 = r1.pSRjz4(r3)
            if (r2 == 0) goto L11
            r2 = 0
            int r2 = makeMovementFlags(r2, r2)
            return r2
        L11:
            int r2 = r1.mDragMoveFlags
            int r3 = r1.mSwipeMoveFlags
            int r2 = makeMovementFlags(r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.vFVlN0.galfD2.getMovementFlags(androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$ViewHolder):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public float getSwipeThreshold(androidx.recyclerview.widget.RecyclerView.ViewHolder r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r2 = r1.mSwipeThreshold
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.vFVlN0.galfD2.getSwipeThreshold(androidx.recyclerview.widget.RecyclerView$ViewHolder):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public boolean isItemViewSwipeEnabled() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0 r0 = r1.mAdapter
            boolean r0 = r0.isItemSwipeEnable()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.vFVlN0.galfD2.isItemViewSwipeEnabled():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public boolean isLongPressDragEnabled() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.vFVlN0.galfD2.isLongPressDragEnabled():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onChildDrawOver(android.graphics.Canvas r7, androidx.recyclerview.widget.RecyclerView r8, androidx.recyclerview.widget.RecyclerView.ViewHolder r9, float r10, float r11, int r12, boolean r13) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onChildDrawOver(r7, r8, r9, r10, r11, r12, r13)
            r8 = 1
            if (r12 != r8) goto L74
            boolean r8 = r6.pSRjz4(r9)
            if (r8 != 0) goto L74
            android.view.View r8 = r9.itemView
            r7.save()
            r12 = 0
            int r12 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r12 <= 0) goto L41
            int r12 = r8.getLeft()
            float r12 = (float) r12
            int r0 = r8.getTop()
            float r0 = (float) r0
            int r1 = r8.getLeft()
            float r1 = (float) r1
            float r1 = r1 + r10
            int r2 = r8.getBottom()
            float r2 = (float) r2
            r7.clipRect(r12, r0, r1, r2)
            int r12 = r8.getLeft()
            float r12 = (float) r12
            int r8 = r8.getTop()
            float r8 = (float) r8
            r7.translate(r12, r8)
            goto L67
        L41:
            int r12 = r8.getRight()
            float r12 = (float) r12
            float r12 = r12 + r10
            int r0 = r8.getTop()
            float r0 = (float) r0
            int r1 = r8.getRight()
            float r1 = (float) r1
            int r2 = r8.getBottom()
            float r2 = (float) r2
            r7.clipRect(r12, r0, r1, r2)
            int r12 = r8.getRight()
            float r12 = (float) r12
            float r12 = r12 + r10
            int r8 = r8.getTop()
            float r8 = (float) r8
            r7.translate(r12, r8)
        L67:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0 r0 = r6.mAdapter
            r1 = r7
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r13
            r0.onItemSwiping(r1, r2, r3, r4, r5)
            r7.restore()
        L74:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.vFVlN0.galfD2.onChildDrawOver(android.graphics.Canvas, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$ViewHolder, float, float, int, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public boolean onMove(androidx.recyclerview.widget.RecyclerView r2, androidx.recyclerview.widget.RecyclerView.ViewHolder r3, androidx.recyclerview.widget.RecyclerView.ViewHolder r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r3.getItemViewType()
            int r3 = r4.getItemViewType()
            if (r2 != r3) goto L11
            r2 = 1
            goto L12
        L11:
            r2 = 0
        L12:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.vFVlN0.galfD2.onMove(androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$ViewHolder, androidx.recyclerview.widget.RecyclerView$ViewHolder):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onMoved(androidx.recyclerview.widget.RecyclerView r2, androidx.recyclerview.widget.RecyclerView.ViewHolder r3, int r4, androidx.recyclerview.widget.RecyclerView.ViewHolder r5, int r6, int r7, int r8) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onMoved(r2, r3, r4, r5, r6, r7, r8)
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0 r2 = r1.mAdapter
            r2.onItemDragMoving(r3, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.vFVlN0.galfD2.onMoved(androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$ViewHolder, int, androidx.recyclerview.widget.RecyclerView$ViewHolder, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onSelectedChanged(androidx.recyclerview.widget.RecyclerView.ViewHolder r4, int r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2
            r1 = 1
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            if (r5 != r0) goto L20
            boolean r0 = r3.pSRjz4(r4)
            if (r0 != 0) goto L20
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0 r0 = r3.mAdapter
            r0.onItemDragStart(r4)
            android.view.View r0 = r4.itemView
            int r1 = vUK9P3.hwQPW4.grZ7D8.R.id.BaseQuickAdapter_dragging_support
            r0.setTag(r1, r2)
            goto L34
        L20:
            if (r5 != r1) goto L34
            boolean r0 = r3.pSRjz4(r4)
            if (r0 != 0) goto L34
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0 r0 = r3.mAdapter
            r0.onItemSwipeStart(r4)
            android.view.View r0 = r4.itemView
            int r1 = vUK9P3.hwQPW4.grZ7D8.R.id.BaseQuickAdapter_swiping_support
            r0.setTag(r1, r2)
        L34:
            super.onSelectedChanged(r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.vFVlN0.galfD2.onSelectedChanged(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onSwiped(androidx.recyclerview.widget.RecyclerView.ViewHolder r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r3 = r1.pSRjz4(r2)
            if (r3 != 0) goto L10
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0 r3 = r1.mAdapter
            r3.onItemSwiped(r2)
        L10:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.vFVlN0.galfD2.onSwiped(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setDragMoveFlags(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mDragMoveFlags = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.vFVlN0.galfD2.setDragMoveFlags(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setMoveThreshold(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mMoveThreshold = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.vFVlN0.galfD2.setMoveThreshold(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setSwipeMoveFlags(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mSwipeMoveFlags = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.vFVlN0.galfD2.setSwipeMoveFlags(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setSwipeThreshold(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mSwipeThreshold = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.vFVlN0.galfD2.setSwipeThreshold(float):void");
    }
}
