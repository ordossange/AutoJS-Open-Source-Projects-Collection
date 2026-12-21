package androidx.transition;

import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
class GhostViewHolder extends FrameLayout {
    private boolean mAttached;
    private ViewGroup mParent;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    GhostViewHolder(android.view.ViewGroup r2) {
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
            r0 = 0
            r1.setClipChildren(r0)
            r1.mParent = r2
            int r0 = androidx.transition.R.id.ghost_view_holder
            r2.setTag(r0, r1)
            android.view.ViewGroup r2 = r1.mParent
            androidx.transition.ViewGroupOverlayImpl r2 = androidx.transition.ViewGroupUtils.getOverlay(r2)
            r2.add(r1)
            r2 = 1
            r1.mAttached = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.GhostViewHolder.<init>(android.view.ViewGroup):void");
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
    public void onViewAdded(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mAttached
            if (r0 == 0) goto Ld
            super.onViewAdded(r2)
            return
        Ld:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "This GhostViewHolder is detached!"
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.GhostViewHolder.onViewAdded(android.view.View):void");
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
    public void onViewRemoved(android.view.View r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onViewRemoved(r4)
            int r0 = r3.getChildCount()
            r1 = 1
            r2 = 0
            if (r0 != r1) goto L16
            android.view.View r0 = r3.getChildAt(r2)
            if (r0 == r4) goto L1c
        L16:
            int r4 = r3.getChildCount()
            if (r4 != 0) goto L2f
        L1c:
            android.view.ViewGroup r4 = r3.mParent
            int r0 = androidx.transition.R.id.ghost_view_holder
            r1 = 0
            r4.setTag(r0, r1)
            android.view.ViewGroup r4 = r3.mParent
            androidx.transition.ViewGroupOverlayImpl r4 = androidx.transition.ViewGroupUtils.getOverlay(r4)
            r4.remove(r3)
            r3.mAttached = r2
        L2f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.GhostViewHolder.onViewRemoved(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static androidx.transition.GhostViewHolder getHolder(android.view.ViewGroup r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = androidx.transition.R.id.ghost_view_holder
            java.lang.Object r1 = r1.getTag(r0)
            androidx.transition.GhostViewHolder r1 = (androidx.transition.GhostViewHolder) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.GhostViewHolder.getHolder(android.view.ViewGroup):androidx.transition.GhostViewHolder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void popToOverlayTop() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.mAttached
            if (r0 == 0) goto L1c
            android.view.ViewGroup r0 = r2.mParent
            androidx.transition.ViewGroupOverlayImpl r0 = androidx.transition.ViewGroupUtils.getOverlay(r0)
            r0.remove(r2)
            android.view.ViewGroup r0 = r2.mParent
            androidx.transition.ViewGroupOverlayImpl r0 = androidx.transition.ViewGroupUtils.getOverlay(r0)
            r0.add(r2)
            return
        L1c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "This GhostViewHolder is detached!"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.GhostViewHolder.popToOverlayTop():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void addGhostView(androidx.transition.GhostViewPort r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            android.view.View r1 = r3.mView
            getParents(r1, r0)
            int r0 = r2.getInsertIndex(r0)
            if (r0 < 0) goto L20
            int r1 = r2.getChildCount()
            if (r0 < r1) goto L1c
            goto L20
        L1c:
            r2.addView(r3, r0)
            goto L23
        L20:
            r2.addView(r3)
        L23:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.GhostViewHolder.addGhostView(androidx.transition.GhostViewPort):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int getInsertIndex(java.util.ArrayList<android.view.View> r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r1 = r5.getChildCount()
            int r1 = r1 + (-1)
            r2 = 0
        L11:
            if (r2 > r1) goto L33
            int r3 = r2 + r1
            int r3 = r3 / 2
            android.view.View r4 = r5.getChildAt(r3)
            androidx.transition.GhostViewPort r4 = (androidx.transition.GhostViewPort) r4
            android.view.View r4 = r4.mView
            getParents(r4, r0)
            boolean r4 = isOnTop(r6, r0)
            if (r4 == 0) goto L2c
            int r3 = r3 + 1
            r2 = r3
            goto L2f
        L2c:
            int r3 = r3 + (-1)
            r1 = r3
        L2f:
            r0.clear()
            goto L11
        L33:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.GhostViewHolder.getInsertIndex(java.util.ArrayList):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isOnTop(java.util.ArrayList<android.view.View> r6, java.util.ArrayList<android.view.View> r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r6.isEmpty()
            r1 = 1
            if (r0 != 0) goto L4b
            boolean r0 = r7.isEmpty()
            if (r0 != 0) goto L4b
            r0 = 0
            java.lang.Object r2 = r6.get(r0)
            java.lang.Object r3 = r7.get(r0)
            if (r2 == r3) goto L1e
            goto L4b
        L1e:
            int r2 = r6.size()
            int r3 = r7.size()
            int r2 = java.lang.Math.min(r2, r3)
            r3 = r1
        L2b:
            if (r3 >= r2) goto L43
            java.lang.Object r4 = r6.get(r3)
            android.view.View r4 = (android.view.View) r4
            java.lang.Object r5 = r7.get(r3)
            android.view.View r5 = (android.view.View) r5
            if (r4 == r5) goto L40
            boolean r6 = isOnTop(r4, r5)
            return r6
        L40:
            int r3 = r3 + 1
            goto L2b
        L43:
            int r6 = r7.size()
            if (r6 != r2) goto L4a
            goto L4b
        L4a:
            r1 = r0
        L4b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.GhostViewHolder.isOnTop(java.util.ArrayList, java.util.ArrayList):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void getParents(android.view.View r2, java.util.ArrayList<android.view.View> r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.ViewParent r0 = r2.getParent()
            boolean r1 = r0 instanceof android.view.ViewGroup
            if (r1 == 0) goto L12
            android.view.View r0 = (android.view.View) r0
            getParents(r0, r3)
        L12:
            r3.add(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.GhostViewHolder.getParents(android.view.View, java.util.ArrayList):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isOnTop(android.view.View r6, android.view.View r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.ViewParent r0 = r6.getParent()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            int r1 = r0.getChildCount()
            float r2 = r6.getZ()
            float r3 = r7.getZ()
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L2b
            float r6 = r6.getZ()
            float r7 = r7.getZ()
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 <= 0) goto L2a
            r3 = r4
        L2a:
            return r3
        L2b:
            r2 = r3
        L2c:
            if (r2 >= r1) goto L3f
            int r5 = androidx.transition.ViewGroupUtils.getChildDrawingOrder(r0, r2)
            android.view.View r5 = r0.getChildAt(r5)
            if (r5 != r6) goto L39
            goto L40
        L39:
            if (r5 != r7) goto L3c
            goto L3f
        L3c:
            int r2 = r2 + 1
            goto L2c
        L3f:
            r3 = r4
        L40:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.GhostViewHolder.isOnTop(android.view.View, android.view.View):boolean");
    }
}
