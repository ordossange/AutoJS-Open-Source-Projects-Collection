package vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9;

import android.view.View;
import androidx.recyclerview.widget.ItemTouchHelper;
import ucu082.tv5zP4.jH2Jx5;
import vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88;
import vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.lRGIu3;
import vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.oQiRb4;

/* JADX INFO: loaded from: classes.dex */
public abstract class tGSpK0<T, K extends mXlE88> extends zvvOD1<T, K> {
    private static final String ERROR_NOT_SAME_ITEMTOUCHHELPER = jH2Jx5.s7Rg00("n9n");
    private static final int NO_TOGGLE_VIEW = 0;
    protected boolean itemDragEnabled;
    protected boolean itemSwipeEnabled;
    protected boolean mDragOnLongPress;
    protected ItemTouchHelper mItemTouchHelper;
    protected oQiRb4 mOnItemDragListener;
    protected lRGIu3 mOnItemSwipeListener;
    protected View.OnLongClickListener mOnToggleViewLongClickListener;
    protected View.OnTouchListener mOnToggleViewTouchListener;
    protected int mToggleViewId;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public tGSpK0(int r2, java.util.List<T> r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3)
            r2 = 0
            r1.mToggleViewId = r2
            r1.itemDragEnabled = r2
            r1.itemSwipeEnabled = r2
            r2 = 1
            r1.mDragOnLongPress = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0.<init>(int, java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public tGSpK0(java.util.List<T> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            r2 = 0
            r1.mToggleViewId = r2
            r1.itemDragEnabled = r2
            r1.itemSwipeEnabled = r2
            r2 = 1
            r1.mDragOnLongPress = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0.<init>(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean qVp8s1(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 < 0) goto L11
            java.util.List<T> r0 = r1.mData
            int r0 = r0.size()
            if (r2 >= r0) goto L11
            r2 = 1
            goto L12
        L11:
            r2 = 0
        L12:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0.qVp8s1(int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void disableDragItem() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.itemDragEnabled = r0
            r0 = 0
            r1.mItemTouchHelper = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0.disableDragItem():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void disableSwipeItem() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.itemSwipeEnabled = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0.disableSwipeItem():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void enableDragItem(androidx.recyclerview.widget.ItemTouchHelper r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = 1
            r2.enableDragItem(r3, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0.enableDragItem(androidx.recyclerview.widget.ItemTouchHelper):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void enableDragItem(androidx.recyclerview.widget.ItemTouchHelper r2, int r3, boolean r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r1.itemDragEnabled = r0
            r1.mItemTouchHelper = r2
            r1.setToggleViewId(r3)
            r1.setToggleDragOnLongPress(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0.enableDragItem(androidx.recyclerview.widget.ItemTouchHelper, int, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void enableSwipeItem() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r1.itemSwipeEnabled = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0.enableSwipeItem():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getViewHolderPosition(androidx.recyclerview.widget.RecyclerView.ViewHolder r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2.getAdapterPosition()
            int r0 = r1.getHeaderLayoutCount()
            int r2 = r2 - r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0.getViewHolderPosition(androidx.recyclerview.widget.RecyclerView$ViewHolder):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isItemDraggable() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.itemDragEnabled
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0.isItemDraggable():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isItemSwipeEnable() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.itemSwipeEnabled
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0.isItemSwipeEnable():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1, androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88 r2 = (vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88) r2
            r1.onBindViewHolder(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1
    public void onBindViewHolder(K r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onBindViewHolder(r2, r3)
            int r3 = r2.getItemViewType()
            androidx.recyclerview.widget.ItemTouchHelper r0 = r1.mItemTouchHelper
            if (r0 == 0) goto L51
            boolean r0 = r1.itemDragEnabled
            if (r0 == 0) goto L51
            r0 = 546(0x222, float:7.65E-43)
            if (r3 == r0) goto L51
            r0 = 273(0x111, float:3.83E-43)
            if (r3 == r0) goto L51
            r0 = 1365(0x555, float:1.913E-42)
            if (r3 == r0) goto L51
            r0 = 819(0x333, float:1.148E-42)
            if (r3 == r0) goto L51
            int r3 = r1.mToggleViewId
            if (r3 == 0) goto L43
            android.view.View r3 = r2.getView(r3)
            if (r3 == 0) goto L51
            int r0 = vUK9P3.hwQPW4.grZ7D8.R.id.BaseQuickAdapter_viewholder_support
            r3.setTag(r0, r2)
            boolean r2 = r1.mDragOnLongPress
            if (r2 == 0) goto L3d
            android.view.View$OnLongClickListener r2 = r1.mOnToggleViewLongClickListener
            r3.setOnLongClickListener(r2)
            goto L51
        L3d:
            android.view.View$OnTouchListener r2 = r1.mOnToggleViewTouchListener
            r3.setOnTouchListener(r2)
            goto L51
        L43:
            android.view.View r3 = r2.itemView
            int r0 = vUK9P3.hwQPW4.grZ7D8.R.id.BaseQuickAdapter_viewholder_support
            r3.setTag(r0, r2)
            android.view.View r2 = r2.itemView
            android.view.View$OnLongClickListener r3 = r1.mOnToggleViewLongClickListener
            r2.setOnLongClickListener(r3)
        L51:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0.onBindViewHolder(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onItemDragEnd(androidx.recyclerview.widget.RecyclerView.ViewHolder r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.oQiRb4 r0 = r2.mOnItemDragListener
            if (r0 == 0) goto L14
            boolean r1 = r2.itemDragEnabled
            if (r1 == 0) goto L14
            int r1 = r2.getViewHolderPosition(r3)
            r0.onItemDragEnd(r3, r1)
        L14:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0.onItemDragEnd(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onItemDragMoving(androidx.recyclerview.widget.RecyclerView.ViewHolder r6, androidx.recyclerview.widget.RecyclerView.ViewHolder r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.getViewHolderPosition(r6)
            int r1 = r5.getViewHolderPosition(r7)
            boolean r2 = r5.qVp8s1(r0)
            if (r2 == 0) goto L3f
            boolean r2 = r5.qVp8s1(r1)
            if (r2 == 0) goto L3f
            if (r0 >= r1) goto L27
            r2 = r0
        L1c:
            if (r2 >= r1) goto L34
            java.util.List<T> r3 = r5.mData
            int r4 = r2 + 1
            java.util.Collections.swap(r3, r2, r4)
            r2 = r4
            goto L1c
        L27:
            r2 = r0
        L28:
            if (r2 <= r1) goto L34
            java.util.List<T> r3 = r5.mData
            int r4 = r2 + (-1)
            java.util.Collections.swap(r3, r2, r4)
            int r2 = r2 + (-1)
            goto L28
        L34:
            int r2 = r6.getAdapterPosition()
            int r3 = r7.getAdapterPosition()
            r5.notifyItemMoved(r2, r3)
        L3f:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.oQiRb4 r2 = r5.mOnItemDragListener
            if (r2 == 0) goto L4a
            boolean r3 = r5.itemDragEnabled
            if (r3 == 0) goto L4a
            r2.onItemDragMoving(r6, r0, r7, r1)
        L4a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0.onItemDragMoving(androidx.recyclerview.widget.RecyclerView$ViewHolder, androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onItemDragStart(androidx.recyclerview.widget.RecyclerView.ViewHolder r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.oQiRb4 r0 = r2.mOnItemDragListener
            if (r0 == 0) goto L14
            boolean r1 = r2.itemDragEnabled
            if (r1 == 0) goto L14
            int r1 = r2.getViewHolderPosition(r3)
            r0.onItemDragStart(r3, r1)
        L14:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0.onItemDragStart(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onItemSwipeClear(androidx.recyclerview.widget.RecyclerView.ViewHolder r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.lRGIu3 r0 = r2.mOnItemSwipeListener
            if (r0 == 0) goto L14
            boolean r1 = r2.itemSwipeEnabled
            if (r1 == 0) goto L14
            int r1 = r2.getViewHolderPosition(r3)
            r0.clearView(r3, r1)
        L14:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0.onItemSwipeClear(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onItemSwipeStart(androidx.recyclerview.widget.RecyclerView.ViewHolder r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.lRGIu3 r0 = r2.mOnItemSwipeListener
            if (r0 == 0) goto L14
            boolean r1 = r2.itemSwipeEnabled
            if (r1 == 0) goto L14
            int r1 = r2.getViewHolderPosition(r3)
            r0.onItemSwipeStart(r3, r1)
        L14:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0.onItemSwipeStart(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onItemSwiped(androidx.recyclerview.widget.RecyclerView.ViewHolder r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.lRGIu3 r0 = r2.mOnItemSwipeListener
            if (r0 == 0) goto L14
            boolean r1 = r2.itemSwipeEnabled
            if (r1 == 0) goto L14
            int r1 = r2.getViewHolderPosition(r3)
            r0.onItemSwiped(r3, r1)
        L14:
            int r0 = r2.getViewHolderPosition(r3)
            boolean r1 = r2.qVp8s1(r0)
            if (r1 == 0) goto L2a
            java.util.List<T> r1 = r2.mData
            r1.remove(r0)
            int r3 = r3.getAdapterPosition()
            r2.notifyItemRemoved(r3)
        L2a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0.onItemSwiped(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onItemSwiping(android.graphics.Canvas r7, androidx.recyclerview.widget.RecyclerView.ViewHolder r8, float r9, float r10, boolean r11) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.lRGIu3 r0 = r6.mOnItemSwipeListener
            if (r0 == 0) goto L15
            boolean r1 = r6.itemSwipeEnabled
            if (r1 == 0) goto L15
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r0.onItemSwipeMoving(r1, r2, r3, r4, r5)
        L15:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0.onItemSwiping(android.graphics.Canvas, androidx.recyclerview.widget.RecyclerView$ViewHolder, float, float, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setOnItemDragListener(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.oQiRb4 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mOnItemDragListener = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0.setOnItemDragListener(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.oQiRb4):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setOnItemSwipeListener(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.lRGIu3 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mOnItemSwipeListener = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0.setOnItemSwipeListener(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.lRGIu3):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setToggleDragOnLongPress(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mDragOnLongPress = r2
            r0 = 0
            if (r2 == 0) goto L14
            r1.mOnToggleViewTouchListener = r0
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0$1 r2 = new vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0$1
            r2.<init>(r1)
            r1.mOnToggleViewLongClickListener = r2
            goto L1d
        L14:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0$2 r2 = new vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0$2
            r2.<init>(r1)
            r1.mOnToggleViewTouchListener = r2
            r1.mOnToggleViewLongClickListener = r0
        L1d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0.setToggleDragOnLongPress(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setToggleViewId(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mToggleViewId = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tGSpK0.setToggleViewId(int):void");
    }
}
