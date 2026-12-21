package vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0;

import android.view.MotionEvent;
import android.view.View;
import vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.xxUSK0;

/* JADX INFO: loaded from: classes2.dex */
public class d7lgf7 implements xxUSK0 {
    protected jTfC22 mBoundaryAdapter;
    protected View mContentView;
    protected boolean mEnableLoadMore;
    protected boolean mEnableRefresh;
    protected View mFixedFooter;
    protected View mFixedHeader;
    protected int mFooterHeight;
    protected int mHeaderHeight;
    protected MotionEvent mMotionEvent;
    protected View mRealContentView;
    protected View mScrollableView;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public d7lgf7(android.view.View r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            r0 = 2147483647(0x7fffffff, float:NaN)
            r2.mHeaderHeight = r0
            r1 = 1
            int r0 = r0 - r1
            r2.mFooterHeight = r0
            r2.mEnableRefresh = r1
            r2.mEnableLoadMore = r1
            vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.jTfC22 r0 = new vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.jTfC22
            r0.<init>()
            r2.mBoundaryAdapter = r0
            r2.mRealContentView = r3
            r2.mContentView = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.d7lgf7.<init>(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean aL84p5(android.view.View r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1 instanceof android.widget.AbsListView
            if (r0 != 0) goto L24
            boolean r0 = r1 instanceof android.widget.ScrollView
            if (r0 != 0) goto L24
            boolean r0 = r1 instanceof androidx.core.view.ScrollingView
            if (r0 != 0) goto L24
            boolean r0 = r1 instanceof androidx.core.view.NestedScrollingChild
            if (r0 != 0) goto L24
            boolean r0 = r1 instanceof androidx.core.view.NestedScrollingParent
            if (r0 != 0) goto L24
            boolean r0 = r1 instanceof android.webkit.WebView
            if (r0 != 0) goto L24
            boolean r1 = r1 instanceof androidx.viewpager.widget.ViewPager
            if (r1 == 0) goto L22
            goto L24
        L22:
            r1 = 0
            goto L25
        L24:
            r1 = 1
        L25:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.d7lgf7.aL84p5(android.view.View):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected static int mq5QV7(android.view.View r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.ViewGroup$LayoutParams r0 = r4.getLayoutParams()
            if (r0 != 0) goto L12
            android.view.ViewGroup$LayoutParams r0 = new android.view.ViewGroup$LayoutParams
            r1 = -1
            r2 = -2
            r0.<init>(r1, r2)
        L12:
            int r1 = r0.width
            r2 = 0
            int r1 = android.view.ViewGroup.getChildMeasureSpec(r2, r2, r1)
            int r3 = r0.height
            if (r3 <= 0) goto L26
            int r0 = r0.height
            r2 = 1073741824(0x40000000, float:2.0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r2)
            goto L2a
        L26:
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r2)
        L2a:
            r4.measure(r1, r0)
            int r4 = r4.getMeasuredHeight()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.d7lgf7.mq5QV7(android.view.View):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected static void scrollListBy(android.widget.AbsListView r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.scrollListBy(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.d7lgf7.scrollListBy(android.widget.AbsListView, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.xxUSK0
    public boolean b0hnV8() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.mEnableRefresh
            if (r0 == 0) goto L15
            vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.jTfC22 r0 = r2.mBoundaryAdapter
            android.view.View r1 = r2.mContentView
            boolean r0 = r0.b0hnV8(r1)
            if (r0 == 0) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.d7lgf7.b0hnV8():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void findScrollableView(android.view.View r5, vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r4.mScrollableView = r0
            android.view.View r1 = r4.mContentView
            boolean r1 = r1.isInEditMode()
        Le:
            android.view.View r2 = r4.mScrollableView
            if (r2 == 0) goto L1a
            boolean r3 = r2 instanceof androidx.core.view.NestedScrollingParent
            if (r3 == 0) goto L27
            boolean r3 = r2 instanceof androidx.core.view.NestedScrollingChild
            if (r3 != 0) goto L27
        L1a:
            if (r2 != 0) goto L1e
            r2 = 1
            goto L1f
        L1e:
            r2 = 0
        L1f:
            android.view.View r5 = r4.findScrollableViewInternal(r5, r2)
            android.view.View r2 = r4.mScrollableView
            if (r5 != r2) goto L28
        L27:
            return
        L28:
            if (r1 != 0) goto L34
            if (r0 != 0) goto L31
            vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.d7lgf7$1 r0 = new vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.d7lgf7$1
            r0.<init>(r4)
        L31:
            vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.dTyLY3.tOOG84(r5, r6, r0)
        L34:
            r4.mScrollableView = r5
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.d7lgf7.findScrollableView(android.view.View, vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected android.view.View findScrollableViewByEvent(android.view.View r6, android.view.MotionEvent r7, android.view.View r8) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r6 instanceof android.view.ViewGroup
            if (r0 == 0) goto L4a
            if (r7 == 0) goto L4a
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            int r0 = r6.getChildCount()
            android.graphics.PointF r1 = new android.graphics.PointF
            r1.<init>()
        L16:
            if (r0 <= 0) goto L4a
            int r2 = r0 + (-1)
            android.view.View r2 = r6.getChildAt(r2)
            float r3 = r7.getX()
            float r4 = r7.getY()
            boolean r3 = vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.g0cq95.qDUAX9(r6, r2, r3, r4, r1)
            if (r3 == 0) goto L47
            boolean r6 = r2 instanceof androidx.viewpager.widget.ViewPager
            if (r6 != 0) goto L37
            boolean r6 = aL84p5(r2)
            if (r6 == 0) goto L37
            return r2
        L37:
            android.view.MotionEvent r6 = android.view.MotionEvent.obtain(r7)
            float r7 = r1.x
            float r0 = r1.y
            r6.offsetLocation(r7, r0)
            android.view.View r6 = r5.findScrollableViewByEvent(r2, r6, r8)
            return r6
        L47:
            int r0 = r0 + (-1)
            goto L16
        L4a:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.d7lgf7.findScrollableViewByEvent(android.view.View, android.view.MotionEvent, android.view.View):android.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected android.view.View findScrollableViewInternal(android.view.View r6, boolean r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.LinkedBlockingQueue r0 = new java.util.concurrent.LinkedBlockingQueue
            java.util.List r1 = java.util.Collections.singletonList(r6)
            r0.<init>(r1)
            r1 = 0
        Lf:
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L42
            if (r1 != 0) goto L42
            java.lang.Object r2 = r0.poll()
            android.view.View r2 = (android.view.View) r2
            if (r2 == 0) goto Lf
            if (r7 != 0) goto L23
            if (r2 == r6) goto L2b
        L23:
            boolean r3 = aL84p5(r2)
            if (r3 == 0) goto L2b
            r1 = r2
            goto Lf
        L2b:
            boolean r3 = r2 instanceof android.view.ViewGroup
            if (r3 == 0) goto Lf
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r3 = 0
        L32:
            int r4 = r2.getChildCount()
            if (r3 >= r4) goto Lf
            android.view.View r4 = r2.getChildAt(r3)
            r0.add(r4)
            int r3 = r3 + 1
            goto L32
        L42:
            if (r1 != 0) goto L45
            goto L46
        L45:
            r6 = r1
        L46:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.d7lgf7.findScrollableViewInternal(android.view.View, boolean):android.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.xxUSK0
    public void fling(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r3.mScrollableView
            boolean r1 = r0 instanceof android.widget.ScrollView
            if (r1 == 0) goto L11
            android.widget.ScrollView r0 = (android.widget.ScrollView) r0
            r0.fling(r4)
            goto L3b
        L11:
            boolean r1 = r0 instanceof android.widget.AbsListView
            if (r1 == 0) goto L1d
            android.view.View r0 = r3.mScrollableView
            android.widget.AbsListView r0 = (android.widget.AbsListView) r0
            r0.fling(r4)
            goto L3b
        L1d:
            boolean r1 = r0 instanceof android.webkit.WebView
            r2 = 0
            if (r1 == 0) goto L28
            android.webkit.WebView r0 = (android.webkit.WebView) r0
            r0.flingScroll(r2, r4)
            goto L3b
        L28:
            boolean r1 = r0 instanceof androidx.recyclerview.widget.RecyclerView
            if (r1 == 0) goto L32
            androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
            r0.fling(r2, r4)
            goto L3b
        L32:
            boolean r1 = r0 instanceof androidx.core.widget.NestedScrollView
            if (r1 == 0) goto L3b
            androidx.core.widget.NestedScrollView r0 = (androidx.core.widget.NestedScrollView) r0
            r0.fling(r4)
        L3b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.d7lgf7.fling(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.xxUSK0
    public boolean g1SXb2() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.mEnableLoadMore
            if (r0 == 0) goto L15
            vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.jTfC22 r0 = r2.mBoundaryAdapter
            android.view.View r1 = r2.mContentView
            boolean r0 = r0.g1SXb2(r1)
            if (r0 == 0) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.d7lgf7.g1SXb2():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.xxUSK0
    public android.view.ViewGroup.LayoutParams getLayoutParams() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r1.mContentView
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.d7lgf7.getLayoutParams():android.view.ViewGroup$LayoutParams");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.xxUSK0
    public int getMeasuredHeight() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r1.mContentView
            int r0 = r0.getMeasuredHeight()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.d7lgf7.getMeasuredHeight():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.xxUSK0
    public int getMeasuredWidth() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r1.mContentView
            int r0 = r0.getMeasuredWidth()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.d7lgf7.getMeasuredWidth():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.xxUSK0
    public android.view.View getScrollableView() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r1.mScrollableView
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.d7lgf7.getScrollableView():android.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.xxUSK0
    public android.view.View getView() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r1.mContentView
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.d7lgf7.getView():android.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.xxUSK0
    public void layout(int r2, int r3, int r4, int r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r1.mContentView
            r0.layout(r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.d7lgf7.layout(int, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.xxUSK0
    public void measure(int r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r1.mContentView
            r0.measure(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.d7lgf7.measure(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.xxUSK0
    public void moveSpinner(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r3.mRealContentView
            float r1 = (float) r4
            r0.setTranslationY(r1)
            android.view.View r0 = r3.mFixedHeader
            r1 = 0
            if (r0 == 0) goto L18
            int r2 = java.lang.Math.max(r1, r4)
            float r2 = (float) r2
            r0.setTranslationY(r2)
        L18:
            android.view.View r0 = r3.mFixedFooter
            if (r0 == 0) goto L24
            int r4 = java.lang.Math.min(r1, r4)
            float r4 = (float) r4
            r0.setTranslationY(r4)
        L24:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.d7lgf7.moveSpinner(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.xxUSK0
    public void onActionDown(android.view.MotionEvent r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.MotionEvent r3 = android.view.MotionEvent.obtain(r3)
            r2.mMotionEvent = r3
            android.view.View r0 = r2.mContentView
            int r0 = r0.getLeft()
            int r0 = -r0
            float r0 = (float) r0
            android.view.View r1 = r2.mContentView
            int r1 = r1.getTop()
            int r1 = -r1
            float r1 = (float) r1
            r3.offsetLocation(r0, r1)
            android.view.View r3 = r2.mScrollableView
            android.view.View r0 = r2.mContentView
            if (r3 == r0) goto L2c
            android.view.MotionEvent r1 = r2.mMotionEvent
            android.view.View r3 = r2.findScrollableViewByEvent(r0, r1, r3)
            r2.mScrollableView = r3
        L2c:
            android.view.View r3 = r2.mScrollableView
            android.view.View r0 = r2.mContentView
            if (r3 != r0) goto L39
            vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.jTfC22 r3 = r2.mBoundaryAdapter
            r0 = 0
            r3.setActionEvent(r0)
            goto L40
        L39:
            vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.jTfC22 r3 = r2.mBoundaryAdapter
            android.view.MotionEvent r0 = r2.mMotionEvent
            r3.setActionEvent(r0)
        L40:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.d7lgf7.onActionDown(android.view.MotionEvent):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.xxUSK0
    public void onActionUpOrCancel() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.mMotionEvent = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.d7lgf7.onActionUpOrCancel():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.xxUSK0
    public void onInitialHeaderAndFooter(int r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mHeaderHeight = r2
            r1.mFooterHeight = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.d7lgf7.onInitialHeaderAndFooter(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.xxUSK0
    public android.animation.ValueAnimator.AnimatorUpdateListener scrollContentWhenFinished(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r1.mScrollableView
            if (r0 == 0) goto L23
            if (r2 == 0) goto L23
            if (r2 >= 0) goto L13
            boolean r0 = vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.g0cq95.iTzUj4(r0)
            if (r0 != 0) goto L1d
        L13:
            if (r2 <= 0) goto L23
            android.view.View r0 = r1.mScrollableView
            boolean r0 = vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.g0cq95.qGJ3u7(r0)
            if (r0 == 0) goto L23
        L1d:
            vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.d7lgf7$2 r0 = new vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.d7lgf7$2
            r0.<init>(r1, r2)
            return r0
        L23:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.d7lgf7.scrollContentWhenFinished(int):android.animation.ValueAnimator$AnimatorUpdateListener");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.xxUSK0
    public void setEnableLoadMoreWhenContentNotFull(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.jTfC22 r0 = r1.mBoundaryAdapter
            r0.setEnableLoadMoreWhenContentNotFull(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.d7lgf7.setEnableLoadMoreWhenContentNotFull(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.xxUSK0
    public void setScrollBoundaryDecider(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.rDkYS9 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2 instanceof vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.jTfC22
            if (r0 == 0) goto Le
            vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.jTfC22 r2 = (vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.jTfC22) r2
            r1.mBoundaryAdapter = r2
            goto L13
        Le:
            vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.jTfC22 r0 = r1.mBoundaryAdapter
            r0.setScrollBoundaryDecider(r2)
        L13:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.d7lgf7.setScrollBoundaryDecider(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.rDkYS9):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.xxUSK0
    public void setUpComponent(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 r7, android.view.View r8, android.view.View r9) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r6.mContentView
            r6.findScrollableView(r0, r7)
            if (r8 != 0) goto Le
            if (r9 == 0) goto La7
        Le:
            r6.mFixedHeader = r8
            r6.mFixedFooter = r9
            android.widget.FrameLayout r0 = new android.widget.FrameLayout
            android.view.View r1 = r6.mContentView
            android.content.Context r1 = r1.getContext()
            r0.<init>(r1)
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 r1 = r7.getRefreshLayout()
            android.view.ViewGroup r1 = r1.getLayout()
            android.view.View r2 = r6.mContentView
            r1.removeView(r2)
            android.view.View r1 = r6.mContentView
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            android.view.View r2 = r6.mContentView
            r3 = -1
            r0.addView(r2, r3, r3)
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 r7 = r7.getRefreshLayout()
            android.view.ViewGroup r7 = r7.getLayout()
            r7.addView(r0, r1)
            r6.mContentView = r0
            r7 = 1
            if (r8 == 0) goto L71
            r8.setClickable(r7)
            android.view.ViewGroup$LayoutParams r1 = r8.getLayoutParams()
            android.view.ViewParent r2 = r8.getParent()
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            int r3 = r2.indexOfChild(r8)
            r2.removeView(r8)
            int r4 = mq5QV7(r8)
            r1.height = r4
            androidx.legacy.widget.Space r4 = new androidx.legacy.widget.Space
            android.view.View r5 = r6.mContentView
            android.content.Context r5 = r5.getContext()
            r4.<init>(r5)
            r2.addView(r4, r3, r1)
            r0.addView(r8)
        L71:
            if (r9 == 0) goto La7
            r9.setClickable(r7)
            android.view.ViewGroup$LayoutParams r7 = r9.getLayoutParams()
            android.view.ViewParent r8 = r9.getParent()
            android.view.ViewGroup r8 = (android.view.ViewGroup) r8
            int r1 = r8.indexOfChild(r9)
            r8.removeView(r9)
            android.widget.FrameLayout$LayoutParams r2 = new android.widget.FrameLayout$LayoutParams
            r2.<init>(r7)
            int r3 = mq5QV7(r9)
            r7.height = r3
            androidx.legacy.widget.Space r3 = new androidx.legacy.widget.Space
            android.view.View r4 = r6.mContentView
            android.content.Context r4 = r4.getContext()
            r3.<init>(r4)
            r8.addView(r3, r1, r7)
            r7 = 80
            r2.gravity = r7
            r0.addView(r9, r2)
        La7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.d7lgf7.setUpComponent(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9, android.view.View, android.view.View):void");
    }
}
