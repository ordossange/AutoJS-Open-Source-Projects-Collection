package androidx.viewpager2.widget;

import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;

/* JADX INFO: loaded from: classes.dex */
final class AnimateLayoutChangeDetector {
    private static final ViewGroup.MarginLayoutParams ZERO_MARGIN_LAYOUT_PARAMS;
    private LinearLayoutManager mLayoutManager;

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
            android.view.ViewGroup$MarginLayoutParams r0 = new android.view.ViewGroup$MarginLayoutParams
            r1 = -1
            r0.<init>(r1, r1)
            androidx.viewpager2.widget.AnimateLayoutChangeDetector.ZERO_MARGIN_LAYOUT_PARAMS = r0
            r1 = 0
            r0.setMargins(r1, r1, r1, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager2.widget.AnimateLayoutChangeDetector.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    AnimateLayoutChangeDetector(androidx.recyclerview.widget.LinearLayoutManager r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.mLayoutManager = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager2.widget.AnimateLayoutChangeDetector.<init>(androidx.recyclerview.widget.LinearLayoutManager):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean mayHaveInterferingAnimations() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.arePagesLaidOutContiguously()
            r1 = 1
            if (r0 == 0) goto L14
            androidx.recyclerview.widget.LinearLayoutManager r0 = r2.mLayoutManager
            int r0 = r0.getChildCount()
            if (r0 > r1) goto L1b
        L14:
            boolean r0 = r2.hasRunningChangingLayoutTransition()
            if (r0 == 0) goto L1b
            goto L1c
        L1b:
            r1 = 0
        L1c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager2.widget.AnimateLayoutChangeDetector.mayHaveInterferingAnimations():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean arePagesLaidOutContiguously() {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.LinearLayoutManager r0 = r11.mLayoutManager
            int r0 = r0.getChildCount()
            r1 = 1
            if (r0 != 0) goto Lf
            return r1
        Lf:
            androidx.recyclerview.widget.LinearLayoutManager r2 = r11.mLayoutManager
            int r2 = r2.getOrientation()
            r3 = 0
            if (r2 != 0) goto L1a
            r2 = r1
            goto L1b
        L1a:
            r2 = r3
        L1b:
            r4 = 2
            int[] r5 = new int[r4]
            r5[r1] = r4
            r5[r3] = r0
            java.lang.Class r4 = java.lang.Integer.TYPE
            java.lang.Object r4 = java.lang.reflect.Array.newInstance(r4, r5)
            int[][] r4 = (int[][]) r4
            r5 = r3
        L2b:
            if (r5 >= r0) goto L75
            androidx.recyclerview.widget.LinearLayoutManager r6 = r11.mLayoutManager
            android.view.View r6 = r6.getChildAt(r5)
            if (r6 == 0) goto L6d
            android.view.ViewGroup$LayoutParams r7 = r6.getLayoutParams()
            boolean r8 = r7 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r8 == 0) goto L40
            android.view.ViewGroup$MarginLayoutParams r7 = (android.view.ViewGroup.MarginLayoutParams) r7
            goto L42
        L40:
            android.view.ViewGroup$MarginLayoutParams r7 = androidx.viewpager2.widget.AnimateLayoutChangeDetector.ZERO_MARGIN_LAYOUT_PARAMS
        L42:
            r8 = r4[r5]
            if (r2 == 0) goto L4d
            int r9 = r6.getLeft()
            int r10 = r7.leftMargin
            goto L53
        L4d:
            int r9 = r6.getTop()
            int r10 = r7.topMargin
        L53:
            int r9 = r9 - r10
            r8[r3] = r9
            r8 = r4[r5]
            if (r2 == 0) goto L61
            int r6 = r6.getRight()
            int r7 = r7.rightMargin
            goto L67
        L61:
            int r6 = r6.getBottom()
            int r7 = r7.bottomMargin
        L67:
            int r6 = r6 + r7
            r8[r1] = r6
            int r5 = r5 + 1
            goto L2b
        L6d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "null view contained in the view hierarchy"
            r0.<init>(r1)
            throw r0
        L75:
            androidx.viewpager2.widget.AnimateLayoutChangeDetector$1 r2 = new androidx.viewpager2.widget.AnimateLayoutChangeDetector$1
            r2.<init>(r11)
            java.util.Arrays.sort(r4, r2)
            r2 = r1
        L7e:
            if (r2 >= r0) goto L90
            int r5 = r2 + (-1)
            r5 = r4[r5]
            r5 = r5[r1]
            r6 = r4[r2]
            r6 = r6[r3]
            if (r5 == r6) goto L8d
            return r3
        L8d:
            int r2 = r2 + 1
            goto L7e
        L90:
            r2 = r4[r3]
            r5 = r2[r1]
            r2 = r2[r3]
            int r5 = r5 - r2
            if (r2 > 0) goto La2
            int r0 = r0 - r1
            r0 = r4[r0]
            r0 = r0[r1]
            if (r0 >= r5) goto La1
            goto La2
        La1:
            return r1
        La2:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager2.widget.AnimateLayoutChangeDetector.arePagesLaidOutContiguously():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean hasRunningChangingLayoutTransition() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.LinearLayoutManager r0 = r4.mLayoutManager
            int r0 = r0.getChildCount()
            r1 = 0
            r2 = r1
        Ld:
            if (r2 >= r0) goto L20
            androidx.recyclerview.widget.LinearLayoutManager r3 = r4.mLayoutManager
            android.view.View r3 = r3.getChildAt(r2)
            boolean r3 = hasRunningChangingLayoutTransition(r3)
            if (r3 == 0) goto L1d
            r0 = 1
            return r0
        L1d:
            int r2 = r2 + 1
            goto Ld
        L20:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager2.widget.AnimateLayoutChangeDetector.hasRunningChangingLayoutTransition():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean hasRunningChangingLayoutTransition(android.view.View r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r5 instanceof android.view.ViewGroup
            r1 = 0
            if (r0 == 0) goto L2f
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            android.animation.LayoutTransition r0 = r5.getLayoutTransition()
            r2 = 1
            if (r0 == 0) goto L1a
            boolean r0 = r0.isChangingLayout()
            if (r0 == 0) goto L1a
            return r2
        L1a:
            int r0 = r5.getChildCount()
            r3 = r1
        L1f:
            if (r3 >= r0) goto L2f
            android.view.View r4 = r5.getChildAt(r3)
            boolean r4 = hasRunningChangingLayoutTransition(r4)
            if (r4 == 0) goto L2c
            return r2
        L2c:
            int r3 = r3 + 1
            goto L1f
        L2f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager2.widget.AnimateLayoutChangeDetector.hasRunningChangingLayoutTransition(android.view.View):boolean");
    }
}
