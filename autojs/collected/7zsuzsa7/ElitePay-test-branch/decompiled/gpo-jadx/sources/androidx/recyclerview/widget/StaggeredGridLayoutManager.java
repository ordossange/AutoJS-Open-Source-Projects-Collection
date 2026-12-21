package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.os.Parcelable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.LayoutManager implements RecyclerView.SmoothScroller.ScrollVectorProvider {
    static final boolean DEBUG = false;

    @Deprecated
    public static final int GAP_HANDLING_LAZY = 1;
    public static final int GAP_HANDLING_MOVE_ITEMS_BETWEEN_SPANS = 2;
    public static final int GAP_HANDLING_NONE = 0;
    public static final int HORIZONTAL = 0;
    static final int INVALID_OFFSET = Integer.MIN_VALUE;
    private static final float MAX_SCROLL_FACTOR = 0.33333334f;
    private static final String TAG = "StaggeredGridLManager";
    public static final int VERTICAL = 1;
    private final AnchorInfo mAnchorInfo;
    private final Runnable mCheckForGapsRunnable;
    private int mFullSizeSpec;
    private int mGapStrategy;
    private boolean mLaidOutInvalidFullSpan;
    private boolean mLastLayoutFromEnd;
    private boolean mLastLayoutRTL;
    private final LayoutState mLayoutState;
    LazySpanLookup mLazySpanLookup;
    private int mOrientation;
    private SavedState mPendingSavedState;
    int mPendingScrollPosition;
    int mPendingScrollPositionOffset;
    private int[] mPrefetchDistances;
    OrientationHelper mPrimaryOrientation;
    private BitSet mRemainingSpans;
    boolean mReverseLayout;
    OrientationHelper mSecondaryOrientation;
    boolean mShouldReverseLayout;
    private int mSizePerSpan;
    private boolean mSmoothScrollbarEnabled;
    private int mSpanCount;
    Span[] mSpans;
    private final Rect mTmpRect;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public StaggeredGridLayoutManager(android.content.Context r3, android.util.AttributeSet r4, int r5, int r6) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            r0 = -1
            r2.mSpanCount = r0
            r1 = 0
            r2.mReverseLayout = r1
            r2.mShouldReverseLayout = r1
            r2.mPendingScrollPosition = r0
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2.mPendingScrollPositionOffset = r0
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup
            r0.<init>()
            r2.mLazySpanLookup = r0
            r0 = 2
            r2.mGapStrategy = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r2.mTmpRect = r0
            androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo r0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo
            r0.<init>(r2)
            r2.mAnchorInfo = r0
            r2.mLaidOutInvalidFullSpan = r1
            r0 = 1
            r2.mSmoothScrollbarEnabled = r0
            androidx.recyclerview.widget.StaggeredGridLayoutManager$1 r0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$1
            r0.<init>(r2)
            r2.mCheckForGapsRunnable = r0
            androidx.recyclerview.widget.RecyclerView$LayoutManager$Properties r3 = getProperties(r3, r4, r5, r6)
            int r4 = r3.orientation
            r2.setOrientation(r4)
            int r4 = r3.spanCount
            r2.setSpanCount(r4)
            boolean r3 = r3.reverseLayout
            r2.setReverseLayout(r3)
            androidx.recyclerview.widget.LayoutState r3 = new androidx.recyclerview.widget.LayoutState
            r3.<init>()
            r2.mLayoutState = r3
            r2.createOrientationHelpers()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public StaggeredGridLayoutManager(int r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            r0 = -1
            r2.mSpanCount = r0
            r1 = 0
            r2.mReverseLayout = r1
            r2.mShouldReverseLayout = r1
            r2.mPendingScrollPosition = r0
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2.mPendingScrollPositionOffset = r0
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup
            r0.<init>()
            r2.mLazySpanLookup = r0
            r0 = 2
            r2.mGapStrategy = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r2.mTmpRect = r0
            androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo r0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo
            r0.<init>(r2)
            r2.mAnchorInfo = r0
            r2.mLaidOutInvalidFullSpan = r1
            r0 = 1
            r2.mSmoothScrollbarEnabled = r0
            androidx.recyclerview.widget.StaggeredGridLayoutManager$1 r0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$1
            r0.<init>(r2)
            r2.mCheckForGapsRunnable = r0
            r2.mOrientation = r4
            r2.setSpanCount(r3)
            androidx.recyclerview.widget.LayoutState r3 = new androidx.recyclerview.widget.LayoutState
            r3.<init>()
            r2.mLayoutState = r3
            r2.createOrientationHelpers()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.<init>(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean isAutoMeasureEnabled() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mGapStrategy
            if (r0 == 0) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.isAutoMeasureEnabled():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void createOrientationHelpers() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mOrientation
            androidx.recyclerview.widget.OrientationHelper r0 = androidx.recyclerview.widget.OrientationHelper.createOrientationHelper(r1, r0)
            r1.mPrimaryOrientation = r0
            int r0 = r1.mOrientation
            int r0 = 1 - r0
            androidx.recyclerview.widget.OrientationHelper r0 = androidx.recyclerview.widget.OrientationHelper.createOrientationHelper(r1, r0)
            r1.mSecondaryOrientation = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.createOrientationHelpers():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean checkForGaps() {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r7.getChildCount()
            r1 = 0
            if (r0 == 0) goto L81
            int r0 = r7.mGapStrategy
            if (r0 == 0) goto L81
            boolean r0 = r7.isAttachedToWindow()
            if (r0 != 0) goto L17
            goto L81
        L17:
            boolean r0 = r7.mShouldReverseLayout
            if (r0 == 0) goto L24
            int r0 = r7.getLastChildPosition()
            int r2 = r7.getFirstChildPosition()
            goto L2c
        L24:
            int r0 = r7.getFirstChildPosition()
            int r2 = r7.getLastChildPosition()
        L2c:
            r3 = 1
            if (r0 != 0) goto L41
            android.view.View r4 = r7.hasGapsToFix()
            if (r4 == 0) goto L41
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r0 = r7.mLazySpanLookup
            r0.clear()
            r7.requestSimpleAnimationsInNextLayout()
            r7.requestLayout()
            return r3
        L41:
            boolean r4 = r7.mLaidOutInvalidFullSpan
            if (r4 != 0) goto L46
            return r1
        L46:
            boolean r4 = r7.mShouldReverseLayout
            r5 = -1
            if (r4 == 0) goto L4d
            r4 = r5
            goto L4e
        L4d:
            r4 = r3
        L4e:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r6 = r7.mLazySpanLookup
            int r2 = r2 + r3
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem r6 = r6.getFirstFullSpanItemInRange(r0, r2, r4, r3)
            if (r6 != 0) goto L5f
            r7.mLaidOutInvalidFullSpan = r1
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r0 = r7.mLazySpanLookup
            r0.forceInvalidateAfter(r2)
            return r1
        L5f:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r1 = r7.mLazySpanLookup
            int r2 = r6.mPosition
            int r4 = r4 * r5
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem r0 = r1.getFirstFullSpanItemInRange(r0, r2, r4, r3)
            if (r0 != 0) goto L72
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r0 = r7.mLazySpanLookup
            int r1 = r6.mPosition
            r0.forceInvalidateAfter(r1)
            goto L7a
        L72:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r1 = r7.mLazySpanLookup
            int r0 = r0.mPosition
            int r0 = r0 + r3
            r1.forceInvalidateAfter(r0)
        L7a:
            r7.requestSimpleAnimationsInNextLayout()
            r7.requestLayout()
            return r3
        L81:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.checkForGaps():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onScrollStateChanged(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 != 0) goto La
            r1.checkForGaps()
        La:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.onScrollStateChanged(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(androidx.recyclerview.widget.RecyclerView r2, androidx.recyclerview.widget.RecyclerView.Recycler r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onDetachedFromWindow(r2, r3)
            java.lang.Runnable r3 = r1.mCheckForGapsRunnable
            r1.removeCallbacks(r3)
            r3 = 0
        Le:
            int r0 = r1.mSpanCount
            if (r3 >= r0) goto L1c
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r0 = r1.mSpans
            r0 = r0[r3]
            r0.clear()
            int r3 = r3 + 1
            goto Le
        L1c:
            r2.requestLayout()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.onDetachedFromWindow(androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$Recycler):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    android.view.View hasGapsToFix() {
        /*
            r12 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r12.getChildCount()
            int r1 = r0 + (-1)
            java.util.BitSet r2 = new java.util.BitSet
            int r3 = r12.mSpanCount
            r2.<init>(r3)
            int r3 = r12.mSpanCount
            r4 = 0
            r5 = 1
            r2.set(r4, r3, r5)
            int r3 = r12.mOrientation
            r6 = -1
            if (r3 != r5) goto L26
            boolean r3 = r12.isLayoutRTL()
            if (r3 == 0) goto L26
            r3 = r5
            goto L27
        L26:
            r3 = r6
        L27:
            boolean r7 = r12.mShouldReverseLayout
            if (r7 == 0) goto L2d
            r0 = r6
            goto L2e
        L2d:
            r1 = r4
        L2e:
            if (r1 >= r0) goto L31
            r6 = r5
        L31:
            if (r1 == r0) goto La9
            android.view.View r7 = r12.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r8 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) r8
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span r9 = r8.mSpan
            int r9 = r9.mIndex
            boolean r9 = r2.get(r9)
            if (r9 == 0) goto L57
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span r9 = r8.mSpan
            boolean r9 = r12.checkSpanForGap(r9)
            if (r9 == 0) goto L50
            return r7
        L50:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span r9 = r8.mSpan
            int r9 = r9.mIndex
            r2.clear(r9)
        L57:
            boolean r9 = r8.mFullSpan
            if (r9 == 0) goto L5c
            goto La7
        L5c:
            int r9 = r1 + r6
            if (r9 == r0) goto La7
            android.view.View r9 = r12.getChildAt(r9)
            boolean r10 = r12.mShouldReverseLayout
            if (r10 == 0) goto L7a
            androidx.recyclerview.widget.OrientationHelper r10 = r12.mPrimaryOrientation
            int r10 = r10.getDecoratedEnd(r7)
            androidx.recyclerview.widget.OrientationHelper r11 = r12.mPrimaryOrientation
            int r11 = r11.getDecoratedEnd(r9)
            if (r10 >= r11) goto L77
            return r7
        L77:
            if (r10 != r11) goto La7
            goto L8b
        L7a:
            androidx.recyclerview.widget.OrientationHelper r10 = r12.mPrimaryOrientation
            int r10 = r10.getDecoratedStart(r7)
            androidx.recyclerview.widget.OrientationHelper r11 = r12.mPrimaryOrientation
            int r11 = r11.getDecoratedStart(r9)
            if (r10 <= r11) goto L89
            return r7
        L89:
            if (r10 != r11) goto La7
        L8b:
            android.view.ViewGroup$LayoutParams r9 = r9.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r9 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) r9
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span r8 = r8.mSpan
            int r8 = r8.mIndex
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span r9 = r9.mSpan
            int r9 = r9.mIndex
            int r8 = r8 - r9
            if (r8 >= 0) goto L9e
            r8 = r5
            goto L9f
        L9e:
            r8 = r4
        L9f:
            if (r3 >= 0) goto La3
            r9 = r5
            goto La4
        La3:
            r9 = r4
        La4:
            if (r8 == r9) goto La7
            return r7
        La7:
            int r1 = r1 + r6
            goto L31
        La9:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.hasGapsToFix():android.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean checkSpanForGap(androidx.recyclerview.widget.StaggeredGridLayoutManager.Span r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.mShouldReverseLayout
            r1 = 0
            if (r0 == 0) goto L2f
            int r0 = r4.getEndLine()
            androidx.recyclerview.widget.OrientationHelper r2 = r3.mPrimaryOrientation
            int r2 = r2.getEndAfterPadding()
            if (r0 >= r2) goto L4c
            java.util.ArrayList<android.view.View> r0 = r4.mViews
            java.util.ArrayList<android.view.View> r1 = r4.mViews
            int r1 = r1.size()
            int r1 = r1 + (-1)
            java.lang.Object r0 = r0.get(r1)
            android.view.View r0 = (android.view.View) r0
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r4 = r4.getLayoutParams(r0)
            boolean r4 = r4.mFullSpan
            r4 = r4 ^ 1
            return r4
        L2f:
            int r0 = r4.getStartLine()
            androidx.recyclerview.widget.OrientationHelper r2 = r3.mPrimaryOrientation
            int r2 = r2.getStartAfterPadding()
            if (r0 <= r2) goto L4c
            java.util.ArrayList<android.view.View> r0 = r4.mViews
            java.lang.Object r0 = r0.get(r1)
            android.view.View r0 = (android.view.View) r0
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r4 = r4.getLayoutParams(r0)
            boolean r4 = r4.mFullSpan
            r4 = r4 ^ 1
            return r4
        L4c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.checkSpanForGap(androidx.recyclerview.widget.StaggeredGridLayoutManager$Span):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setSpanCount(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r2.assertNotInLayoutOrScroll(r0)
            int r0 = r2.mSpanCount
            if (r3 == r0) goto L35
            r2.invalidateSpanAssignments()
            r2.mSpanCount = r3
            java.util.BitSet r3 = new java.util.BitSet
            int r0 = r2.mSpanCount
            r3.<init>(r0)
            r2.mRemainingSpans = r3
            int r3 = r2.mSpanCount
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r3 = new androidx.recyclerview.widget.StaggeredGridLayoutManager.Span[r3]
            r2.mSpans = r3
            r3 = 0
        L22:
            int r0 = r2.mSpanCount
            if (r3 >= r0) goto L32
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r0 = r2.mSpans
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span r1 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$Span
            r1.<init>(r2, r3)
            r0[r3] = r1
            int r3 = r3 + 1
            goto L22
        L32:
            r2.requestLayout()
        L35:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.setSpanCount(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setOrientation(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto L13
            r0 = 1
            if (r2 != r0) goto Lb
            goto L13
        Lb:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "invalid orientation."
            r2.<init>(r0)
            throw r2
        L13:
            r0 = 0
            r1.assertNotInLayoutOrScroll(r0)
            int r0 = r1.mOrientation
            if (r2 != r0) goto L1c
            return
        L1c:
            r1.mOrientation = r2
            androidx.recyclerview.widget.OrientationHelper r2 = r1.mPrimaryOrientation
            androidx.recyclerview.widget.OrientationHelper r0 = r1.mSecondaryOrientation
            r1.mPrimaryOrientation = r0
            r1.mSecondaryOrientation = r2
            r1.requestLayout()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.setOrientation(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setReverseLayout(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.assertNotInLayoutOrScroll(r0)
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r0 = r1.mPendingSavedState
            if (r0 == 0) goto L15
            boolean r0 = r0.mReverseLayout
            if (r0 == r2) goto L15
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r0 = r1.mPendingSavedState
            r0.mReverseLayout = r2
        L15:
            r1.mReverseLayout = r2
            r1.requestLayout()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.setReverseLayout(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getGapStrategy() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mGapStrategy
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.getGapStrategy():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setGapStrategy(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.assertNotInLayoutOrScroll(r0)
            int r0 = r1.mGapStrategy
            if (r2 != r0) goto Le
            return
        Le:
            if (r2 == 0) goto L1c
            r0 = 2
            if (r2 != r0) goto L14
            goto L1c
        L14:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "invalid gap strategy. Must be GAP_HANDLING_NONE or GAP_HANDLING_MOVE_ITEMS_BETWEEN_SPANS"
            r2.<init>(r0)
            throw r2
        L1c:
            r1.mGapStrategy = r2
            r1.requestLayout()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.setGapStrategy(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void assertNotInLayoutOrScroll(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r0 = r1.mPendingSavedState
            if (r0 != 0) goto Lc
            super.assertNotInLayoutOrScroll(r2)
        Lc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.assertNotInLayoutOrScroll(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getSpanCount() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mSpanCount
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.getSpanCount():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void invalidateSpanAssignments() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r0 = r1.mLazySpanLookup
            r0.clear()
            r1.requestLayout()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.invalidateSpanAssignments():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void resolveShouldLayoutReverse() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.mOrientation
            r1 = 1
            if (r0 == r1) goto L17
            boolean r0 = r2.isLayoutRTL()
            if (r0 != 0) goto L11
            goto L17
        L11:
            boolean r0 = r2.mReverseLayout
            r0 = r0 ^ r1
            r2.mShouldReverseLayout = r0
            goto L1b
        L17:
            boolean r0 = r2.mReverseLayout
            r2.mShouldReverseLayout = r0
        L1b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.resolveShouldLayoutReverse():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean isLayoutRTL() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.getLayoutDirection()
            r1 = 1
            if (r0 != r1) goto Ld
            goto Le
        Ld:
            r1 = 0
        Le:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.isLayoutRTL():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean getReverseLayout() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mReverseLayout
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.getReverseLayout():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void setMeasuredDimension(android.graphics.Rect r5, int r6, int r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.getPaddingLeft()
            int r1 = r4.getPaddingRight()
            int r0 = r0 + r1
            int r1 = r4.getPaddingTop()
            int r2 = r4.getPaddingBottom()
            int r1 = r1 + r2
            int r2 = r4.mOrientation
            r3 = 1
            if (r2 != r3) goto L38
            int r5 = r5.height()
            int r5 = r5 + r1
            int r1 = r4.getMinimumHeight()
            int r5 = chooseSize(r7, r5, r1)
            int r7 = r4.mSizePerSpan
            int r1 = r4.mSpanCount
            int r7 = r7 * r1
            int r7 = r7 + r0
            int r0 = r4.getMinimumWidth()
            int r6 = chooseSize(r6, r7, r0)
            goto L53
        L38:
            int r5 = r5.width()
            int r5 = r5 + r0
            int r0 = r4.getMinimumWidth()
            int r6 = chooseSize(r6, r5, r0)
            int r5 = r4.mSizePerSpan
            int r0 = r4.mSpanCount
            int r5 = r5 * r0
            int r5 = r5 + r1
            int r0 = r4.getMinimumHeight()
            int r5 = chooseSize(r7, r5, r0)
        L53:
            r4.setMeasuredDimension(r6, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.setMeasuredDimension(android.graphics.Rect, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(androidx.recyclerview.widget.RecyclerView.Recycler r2, androidx.recyclerview.widget.RecyclerView.State r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r1.onLayoutChildren(r2, r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.onLayoutChildren(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void onLayoutChildren(androidx.recyclerview.widget.RecyclerView.Recycler r9, androidx.recyclerview.widget.RecyclerView.State r10, boolean r11) {
        /*
            Method dump skipped, instruction units count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.onLayoutChildren(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(androidx.recyclerview.widget.RecyclerView.State r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onLayoutCompleted(r2)
            r2 = -1
            r1.mPendingScrollPosition = r2
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1.mPendingScrollPositionOffset = r2
            r2 = 0
            r1.mPendingSavedState = r2
            androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo r2 = r1.mAnchorInfo
            r2.reset()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.onLayoutCompleted(androidx.recyclerview.widget.RecyclerView$State):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void repositionToWrapContentIfNecessary() {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.OrientationHelper r0 = r8.mSecondaryOrientation
            int r0 = r0.getMode()
            r1 = 1073741824(0x40000000, float:2.0)
            if (r0 != r1) goto L10
            return
        L10:
            int r0 = r8.getChildCount()
            r1 = 0
            r2 = 0
            r3 = r1
        L17:
            if (r3 >= r0) goto L43
            android.view.View r4 = r8.getChildAt(r3)
            androidx.recyclerview.widget.OrientationHelper r5 = r8.mSecondaryOrientation
            int r5 = r5.getDecoratedMeasurement(r4)
            float r5 = (float) r5
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r6 >= 0) goto L29
            goto L40
        L29:
            android.view.ViewGroup$LayoutParams r4 = r4.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r4 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) r4
            boolean r4 = r4.isFullSpan()
            if (r4 == 0) goto L3c
            r4 = 1065353216(0x3f800000, float:1.0)
            float r5 = r5 * r4
            int r4 = r8.mSpanCount
            float r4 = (float) r4
            float r5 = r5 / r4
        L3c:
            float r2 = java.lang.Math.max(r2, r5)
        L40:
            int r3 = r3 + 1
            goto L17
        L43:
            int r3 = r8.mSizePerSpan
            int r4 = r8.mSpanCount
            float r4 = (float) r4
            float r2 = r2 * r4
            int r2 = java.lang.Math.round(r2)
            androidx.recyclerview.widget.OrientationHelper r4 = r8.mSecondaryOrientation
            int r4 = r4.getMode()
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r4 != r5) goto L61
            androidx.recyclerview.widget.OrientationHelper r4 = r8.mSecondaryOrientation
            int r4 = r4.getTotalSpace()
            int r2 = java.lang.Math.min(r2, r4)
        L61:
            r8.updateMeasureSpecs(r2)
            int r2 = r8.mSizePerSpan
            if (r2 != r3) goto L69
            return
        L69:
            if (r1 >= r0) goto Lbc
            android.view.View r2 = r8.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r4 = r2.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r4 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) r4
            boolean r5 = r4.mFullSpan
            if (r5 == 0) goto L7a
            goto Lb9
        L7a:
            boolean r5 = r8.isLayoutRTL()
            r6 = 1
            if (r5 == 0) goto La0
            int r5 = r8.mOrientation
            if (r5 != r6) goto La0
            int r5 = r8.mSpanCount
            int r5 = r5 - r6
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span r7 = r4.mSpan
            int r7 = r7.mIndex
            int r5 = r5 - r7
            int r5 = -r5
            int r7 = r8.mSizePerSpan
            int r5 = r5 * r7
            int r7 = r8.mSpanCount
            int r7 = r7 - r6
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span r4 = r4.mSpan
            int r4 = r4.mIndex
            int r7 = r7 - r4
            int r4 = -r7
            int r4 = r4 * r3
            int r5 = r5 - r4
            r2.offsetLeftAndRight(r5)
            goto Lb9
        La0:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span r5 = r4.mSpan
            int r5 = r5.mIndex
            int r7 = r8.mSizePerSpan
            int r5 = r5 * r7
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span r4 = r4.mSpan
            int r4 = r4.mIndex
            int r4 = r4 * r3
            int r7 = r8.mOrientation
            if (r7 != r6) goto Lb5
            int r5 = r5 - r4
            r2.offsetLeftAndRight(r5)
            goto Lb9
        Lb5:
            int r5 = r5 - r4
            r2.offsetTopAndBottom(r5)
        Lb9:
            int r1 = r1 + 1
            goto L69
        Lbc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.repositionToWrapContentIfNecessary():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void applyPendingSavedState(androidx.recyclerview.widget.StaggeredGridLayoutManager.AnchorInfo r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r0 = r3.mPendingSavedState
            int r0 = r0.mSpanOffsetsSize
            if (r0 <= 0) goto L52
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r0 = r3.mPendingSavedState
            int r0 = r0.mSpanOffsetsSize
            int r1 = r3.mSpanCount
            if (r0 != r1) goto L47
            r0 = 0
        L14:
            int r1 = r3.mSpanCount
            if (r0 >= r1) goto L52
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r1 = r3.mSpans
            r1 = r1[r0]
            r1.clear()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r1 = r3.mPendingSavedState
            int[] r1 = r1.mSpanOffsets
            r1 = r1[r0]
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 == r2) goto L3d
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r2 = r3.mPendingSavedState
            boolean r2 = r2.mAnchorLayoutFromEnd
            if (r2 == 0) goto L36
            androidx.recyclerview.widget.OrientationHelper r2 = r3.mPrimaryOrientation
            int r2 = r2.getEndAfterPadding()
            goto L3c
        L36:
            androidx.recyclerview.widget.OrientationHelper r2 = r3.mPrimaryOrientation
            int r2 = r2.getStartAfterPadding()
        L3c:
            int r1 = r1 + r2
        L3d:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r2 = r3.mSpans
            r2 = r2[r0]
            r2.setLine(r1)
            int r0 = r0 + 1
            goto L14
        L47:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r0 = r3.mPendingSavedState
            r0.invalidateSpanInfo()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r0 = r3.mPendingSavedState
            int r1 = r0.mVisibleAnchorPosition
            r0.mAnchorPosition = r1
        L52:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r0 = r3.mPendingSavedState
            boolean r0 = r0.mLastLayoutRTL
            r3.mLastLayoutRTL = r0
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r0 = r3.mPendingSavedState
            boolean r0 = r0.mReverseLayout
            r3.setReverseLayout(r0)
            r3.resolveShouldLayoutReverse()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r0 = r3.mPendingSavedState
            int r0 = r0.mAnchorPosition
            r1 = -1
            if (r0 == r1) goto L76
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r0 = r3.mPendingSavedState
            int r0 = r0.mAnchorPosition
            r3.mPendingScrollPosition = r0
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r0 = r3.mPendingSavedState
            boolean r0 = r0.mAnchorLayoutFromEnd
            r4.mLayoutFromEnd = r0
            goto L7a
        L76:
            boolean r0 = r3.mShouldReverseLayout
            r4.mLayoutFromEnd = r0
        L7a:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r4 = r3.mPendingSavedState
            int r4 = r4.mSpanLookupSize
            r0 = 1
            if (r4 <= r0) goto L91
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r4 = r3.mLazySpanLookup
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r0 = r3.mPendingSavedState
            int[] r0 = r0.mSpanLookup
            r4.mData = r0
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r4 = r3.mLazySpanLookup
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r0 = r3.mPendingSavedState
            java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> r0 = r0.mFullSpanItems
            r4.mFullSpanItems = r0
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.applyPendingSavedState(androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void updateAnchorInfoForLayout(androidx.recyclerview.widget.RecyclerView.State r2, androidx.recyclerview.widget.StaggeredGridLayoutManager.AnchorInfo r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.updateAnchorFromPendingData(r2, r3)
            if (r0 == 0) goto Lc
            return
        Lc:
            boolean r2 = r1.updateAnchorFromChildren(r2, r3)
            if (r2 == 0) goto L13
            return
        L13:
            r3.assignCoordinateFromPadding()
            r2 = 0
            r3.mPosition = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.updateAnchorInfoForLayout(androidx.recyclerview.widget.RecyclerView$State, androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean updateAnchorFromChildren(androidx.recyclerview.widget.RecyclerView.State r2, androidx.recyclerview.widget.StaggeredGridLayoutManager.AnchorInfo r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mLastLayoutFromEnd
            if (r0 == 0) goto L12
            int r2 = r2.getItemCount()
            int r2 = r1.findLastReferenceChildPosition(r2)
            goto L1a
        L12:
            int r2 = r2.getItemCount()
            int r2 = r1.findFirstReferenceChildPosition(r2)
        L1a:
            r3.mPosition = r2
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3.mOffset = r2
            r2 = 1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.updateAnchorFromChildren(androidx.recyclerview.widget.RecyclerView$State, androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean updateAnchorFromPendingData(androidx.recyclerview.widget.RecyclerView.State r5, androidx.recyclerview.widget.StaggeredGridLayoutManager.AnchorInfo r6) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.updateAnchorFromPendingData(androidx.recyclerview.widget.RecyclerView$State, androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void updateMeasureSpecs(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mSpanCount
            int r0 = r2 / r0
            r1.mSizePerSpan = r0
            androidx.recyclerview.widget.OrientationHelper r0 = r1.mSecondaryOrientation
            int r0 = r0.getMode()
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r1.mFullSizeSpec = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.updateMeasureSpecs(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean supportsPredictiveItemAnimations() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r0 = r1.mPendingSavedState
            if (r0 != 0) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.supportsPredictiveItemAnimations():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int[] findFirstVisibleItemPositions(int[] r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 != 0) goto Lc
            int r4 = r3.mSpanCount
            int[] r4 = new int[r4]
            goto L11
        Lc:
            int r0 = r4.length
            int r1 = r3.mSpanCount
            if (r0 < r1) goto L24
        L11:
            r0 = 0
        L12:
            int r1 = r3.mSpanCount
            if (r0 >= r1) goto L23
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r1 = r3.mSpans
            r1 = r1[r0]
            int r1 = r1.findFirstVisibleItemPosition()
            r4[r0] = r1
            int r0 = r0 + 1
            goto L12
        L23:
            return r4
        L24:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Provided int[]'s size must be more than or equal to span count. Expected:"
            r1.<init>(r2)
            int r2 = r3.mSpanCount
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", array size:"
            java.lang.StringBuilder r1 = r1.append(r2)
            int r4 = r4.length
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.findFirstVisibleItemPositions(int[]):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int[] findFirstCompletelyVisibleItemPositions(int[] r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 != 0) goto Lc
            int r4 = r3.mSpanCount
            int[] r4 = new int[r4]
            goto L11
        Lc:
            int r0 = r4.length
            int r1 = r3.mSpanCount
            if (r0 < r1) goto L24
        L11:
            r0 = 0
        L12:
            int r1 = r3.mSpanCount
            if (r0 >= r1) goto L23
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r1 = r3.mSpans
            r1 = r1[r0]
            int r1 = r1.findFirstCompletelyVisibleItemPosition()
            r4[r0] = r1
            int r0 = r0 + 1
            goto L12
        L23:
            return r4
        L24:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Provided int[]'s size must be more than or equal to span count. Expected:"
            r1.<init>(r2)
            int r2 = r3.mSpanCount
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", array size:"
            java.lang.StringBuilder r1 = r1.append(r2)
            int r4 = r4.length
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.findFirstCompletelyVisibleItemPositions(int[]):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int[] findLastVisibleItemPositions(int[] r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 != 0) goto Lc
            int r4 = r3.mSpanCount
            int[] r4 = new int[r4]
            goto L11
        Lc:
            int r0 = r4.length
            int r1 = r3.mSpanCount
            if (r0 < r1) goto L24
        L11:
            r0 = 0
        L12:
            int r1 = r3.mSpanCount
            if (r0 >= r1) goto L23
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r1 = r3.mSpans
            r1 = r1[r0]
            int r1 = r1.findLastVisibleItemPosition()
            r4[r0] = r1
            int r0 = r0 + 1
            goto L12
        L23:
            return r4
        L24:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Provided int[]'s size must be more than or equal to span count. Expected:"
            r1.<init>(r2)
            int r2 = r3.mSpanCount
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", array size:"
            java.lang.StringBuilder r1 = r1.append(r2)
            int r4 = r4.length
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.findLastVisibleItemPositions(int[]):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int[] findLastCompletelyVisibleItemPositions(int[] r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 != 0) goto Lc
            int r4 = r3.mSpanCount
            int[] r4 = new int[r4]
            goto L11
        Lc:
            int r0 = r4.length
            int r1 = r3.mSpanCount
            if (r0 < r1) goto L24
        L11:
            r0 = 0
        L12:
            int r1 = r3.mSpanCount
            if (r0 >= r1) goto L23
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r1 = r3.mSpans
            r1 = r1[r0]
            int r1 = r1.findLastCompletelyVisibleItemPosition()
            r4[r0] = r1
            int r0 = r0 + 1
            goto L12
        L23:
            return r4
        L24:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Provided int[]'s size must be more than or equal to span count. Expected:"
            r1.<init>(r2)
            int r2 = r3.mSpanCount
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", array size:"
            java.lang.StringBuilder r1 = r1.append(r2)
            int r4 = r4.length
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.findLastCompletelyVisibleItemPositions(int[]):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(androidx.recyclerview.widget.RecyclerView.State r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r1.computeScrollOffset(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.computeHorizontalScrollOffset(androidx.recyclerview.widget.RecyclerView$State):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int computeScrollOffset(androidx.recyclerview.widget.RecyclerView.State r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r7.getChildCount()
            if (r0 != 0) goto Ld
            r8 = 0
            return r8
        Ld:
            androidx.recyclerview.widget.OrientationHelper r1 = r7.mPrimaryOrientation
            boolean r0 = r7.mSmoothScrollbarEnabled
            r0 = r0 ^ 1
            android.view.View r2 = r7.findFirstVisibleItemClosestToStart(r0)
            boolean r0 = r7.mSmoothScrollbarEnabled
            r0 = r0 ^ 1
            android.view.View r3 = r7.findFirstVisibleItemClosestToEnd(r0)
            boolean r5 = r7.mSmoothScrollbarEnabled
            boolean r6 = r7.mShouldReverseLayout
            r0 = r8
            r4 = r7
            int r8 = androidx.recyclerview.widget.ScrollbarHelper.computeScrollOffset(r0, r1, r2, r3, r4, r5, r6)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.computeScrollOffset(androidx.recyclerview.widget.RecyclerView$State):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(androidx.recyclerview.widget.RecyclerView.State r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r1.computeScrollOffset(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.computeVerticalScrollOffset(androidx.recyclerview.widget.RecyclerView$State):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(androidx.recyclerview.widget.RecyclerView.State r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r1.computeScrollExtent(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.computeHorizontalScrollExtent(androidx.recyclerview.widget.RecyclerView$State):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int computeScrollExtent(androidx.recyclerview.widget.RecyclerView.State r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.getChildCount()
            if (r0 != 0) goto Ld
            r7 = 0
            return r7
        Ld:
            androidx.recyclerview.widget.OrientationHelper r1 = r6.mPrimaryOrientation
            boolean r0 = r6.mSmoothScrollbarEnabled
            r0 = r0 ^ 1
            android.view.View r2 = r6.findFirstVisibleItemClosestToStart(r0)
            boolean r0 = r6.mSmoothScrollbarEnabled
            r0 = r0 ^ 1
            android.view.View r3 = r6.findFirstVisibleItemClosestToEnd(r0)
            boolean r5 = r6.mSmoothScrollbarEnabled
            r0 = r7
            r4 = r6
            int r7 = androidx.recyclerview.widget.ScrollbarHelper.computeScrollExtent(r0, r1, r2, r3, r4, r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.computeScrollExtent(androidx.recyclerview.widget.RecyclerView$State):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(androidx.recyclerview.widget.RecyclerView.State r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r1.computeScrollExtent(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.computeVerticalScrollExtent(androidx.recyclerview.widget.RecyclerView$State):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(androidx.recyclerview.widget.RecyclerView.State r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r1.computeScrollRange(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.computeHorizontalScrollRange(androidx.recyclerview.widget.RecyclerView$State):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int computeScrollRange(androidx.recyclerview.widget.RecyclerView.State r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.getChildCount()
            if (r0 != 0) goto Ld
            r7 = 0
            return r7
        Ld:
            androidx.recyclerview.widget.OrientationHelper r1 = r6.mPrimaryOrientation
            boolean r0 = r6.mSmoothScrollbarEnabled
            r0 = r0 ^ 1
            android.view.View r2 = r6.findFirstVisibleItemClosestToStart(r0)
            boolean r0 = r6.mSmoothScrollbarEnabled
            r0 = r0 ^ 1
            android.view.View r3 = r6.findFirstVisibleItemClosestToEnd(r0)
            boolean r5 = r6.mSmoothScrollbarEnabled
            r0 = r7
            r4 = r6
            int r7 = androidx.recyclerview.widget.ScrollbarHelper.computeScrollRange(r0, r1, r2, r3, r4, r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.computeScrollRange(androidx.recyclerview.widget.RecyclerView$State):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(androidx.recyclerview.widget.RecyclerView.State r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r1.computeScrollRange(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.computeVerticalScrollRange(androidx.recyclerview.widget.RecyclerView$State):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void measureChildWithDecorationsAndMargin(android.view.View r7, androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams r8, boolean r9) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r8.mFullSpan
            r1 = 1
            if (r0 == 0) goto L48
            int r0 = r6.mOrientation
            if (r0 != r1) goto L2b
            int r0 = r6.mFullSizeSpec
            int r2 = r6.getHeight()
            int r3 = r6.getHeightMode()
            int r4 = r6.getPaddingTop()
            int r5 = r6.getPaddingBottom()
            int r4 = r4 + r5
            int r8 = r8.height
            int r8 = getChildMeasureSpec(r2, r3, r4, r8, r1)
            r6.measureChildWithDecorationsAndMargin(r7, r0, r8, r9)
            goto L9a
        L2b:
            int r0 = r6.getWidth()
            int r2 = r6.getWidthMode()
            int r3 = r6.getPaddingLeft()
            int r4 = r6.getPaddingRight()
            int r3 = r3 + r4
            int r8 = r8.width
            int r8 = getChildMeasureSpec(r0, r2, r3, r8, r1)
            int r0 = r6.mFullSizeSpec
            r6.measureChildWithDecorationsAndMargin(r7, r8, r0, r9)
            goto L9a
        L48:
            int r0 = r6.mOrientation
            r2 = 0
            if (r0 != r1) goto L74
            int r0 = r6.mSizePerSpan
            int r3 = r6.getWidthMode()
            int r4 = r8.width
            int r0 = getChildMeasureSpec(r0, r3, r2, r4, r2)
            int r2 = r6.getHeight()
            int r3 = r6.getHeightMode()
            int r4 = r6.getPaddingTop()
            int r5 = r6.getPaddingBottom()
            int r4 = r4 + r5
            int r8 = r8.height
            int r8 = getChildMeasureSpec(r2, r3, r4, r8, r1)
            r6.measureChildWithDecorationsAndMargin(r7, r0, r8, r9)
            goto L9a
        L74:
            int r0 = r6.getWidth()
            int r3 = r6.getWidthMode()
            int r4 = r6.getPaddingLeft()
            int r5 = r6.getPaddingRight()
            int r4 = r4 + r5
            int r5 = r8.width
            int r0 = getChildMeasureSpec(r0, r3, r4, r5, r1)
            int r1 = r6.mSizePerSpan
            int r3 = r6.getHeightMode()
            int r8 = r8.height
            int r8 = getChildMeasureSpec(r1, r3, r2, r8, r2)
            r6.measureChildWithDecorationsAndMargin(r7, r0, r8, r9)
        L9a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.measureChildWithDecorationsAndMargin(android.view.View, androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void measureChildWithDecorationsAndMargin(android.view.View r5, int r6, int r7, boolean r8) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Rect r0 = r4.mTmpRect
            r4.calculateItemDecorationsForChild(r5, r0)
            android.view.ViewGroup$LayoutParams r0 = r5.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r0 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) r0
            int r1 = r0.leftMargin
            android.graphics.Rect r2 = r4.mTmpRect
            int r2 = r2.left
            int r1 = r1 + r2
            int r2 = r0.rightMargin
            android.graphics.Rect r3 = r4.mTmpRect
            int r3 = r3.right
            int r2 = r2 + r3
            int r6 = r4.updateSpecWithExtra(r6, r1, r2)
            int r1 = r0.topMargin
            android.graphics.Rect r2 = r4.mTmpRect
            int r2 = r2.top
            int r1 = r1 + r2
            int r2 = r0.bottomMargin
            android.graphics.Rect r3 = r4.mTmpRect
            int r3 = r3.bottom
            int r2 = r2 + r3
            int r7 = r4.updateSpecWithExtra(r7, r1, r2)
            if (r8 == 0) goto L3b
            boolean r8 = r4.shouldReMeasureChild(r5, r6, r7, r0)
            goto L3f
        L3b:
            boolean r8 = r4.shouldMeasureChild(r5, r6, r7, r0)
        L3f:
            if (r8 == 0) goto L44
            r5.measure(r6, r7)
        L44:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.measureChildWithDecorationsAndMargin(android.view.View, int, int, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int updateSpecWithExtra(int r3, int r4, int r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 != 0) goto La
            if (r5 != 0) goto La
            return r3
        La:
            int r0 = android.view.View.MeasureSpec.getMode(r3)
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 == r1) goto L18
            r1 = 1073741824(0x40000000, float:2.0)
            if (r0 != r1) goto L17
            goto L18
        L17:
            return r3
        L18:
            int r3 = android.view.View.MeasureSpec.getSize(r3)
            int r3 = r3 - r4
            int r3 = r3 - r5
            r4 = 0
            int r3 = java.lang.Math.max(r4, r3)
            int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.updateSpecWithExtra(int, int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(android.os.Parcelable r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager.SavedState
            if (r0 == 0) goto L10
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r2 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.SavedState) r2
            r1.mPendingSavedState = r2
            r1.requestLayout()
        L10:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.onRestoreInstanceState(android.os.Parcelable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public android.os.Parcelable onSaveInstanceState() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r0 = r4.mPendingSavedState
            if (r0 == 0) goto L11
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r1 = r4.mPendingSavedState
            r0.<init>(r1)
            return r0
        L11:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
            r0.<init>()
            boolean r1 = r4.mReverseLayout
            r0.mReverseLayout = r1
            boolean r1 = r4.mLastLayoutFromEnd
            r0.mAnchorLayoutFromEnd = r1
            boolean r1 = r4.mLastLayoutRTL
            r0.mLastLayoutRTL = r1
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r1 = r4.mLazySpanLookup
            r2 = 0
            if (r1 == 0) goto L3d
            int[] r1 = r1.mData
            if (r1 == 0) goto L3d
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r1 = r4.mLazySpanLookup
            int[] r1 = r1.mData
            r0.mSpanLookup = r1
            int[] r1 = r0.mSpanLookup
            int r1 = r1.length
            r0.mSpanLookupSize = r1
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r1 = r4.mLazySpanLookup
            java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> r1 = r1.mFullSpanItems
            r0.mFullSpanItems = r1
            goto L3f
        L3d:
            r0.mSpanLookupSize = r2
        L3f:
            int r1 = r4.getChildCount()
            if (r1 <= 0) goto L97
            boolean r1 = r4.mLastLayoutFromEnd
            if (r1 == 0) goto L4e
            int r1 = r4.getLastChildPosition()
            goto L52
        L4e:
            int r1 = r4.getFirstChildPosition()
        L52:
            r0.mAnchorPosition = r1
            int r1 = r4.findFirstVisibleItemPositionInt()
            r0.mVisibleAnchorPosition = r1
            int r1 = r4.mSpanCount
            r0.mSpanOffsetsSize = r1
            int r1 = r4.mSpanCount
            int[] r1 = new int[r1]
            r0.mSpanOffsets = r1
        L64:
            int r1 = r4.mSpanCount
            if (r2 >= r1) goto L9e
            boolean r1 = r4.mLastLayoutFromEnd
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 == 0) goto L7f
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r1 = r4.mSpans
            r1 = r1[r2]
            int r1 = r1.getEndLine(r3)
            if (r1 == r3) goto L90
            androidx.recyclerview.widget.OrientationHelper r3 = r4.mPrimaryOrientation
            int r3 = r3.getEndAfterPadding()
            goto L8f
        L7f:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r1 = r4.mSpans
            r1 = r1[r2]
            int r1 = r1.getStartLine(r3)
            if (r1 == r3) goto L90
            androidx.recyclerview.widget.OrientationHelper r3 = r4.mPrimaryOrientation
            int r3 = r3.getStartAfterPadding()
        L8f:
            int r1 = r1 - r3
        L90:
            int[] r3 = r0.mSpanOffsets
            r3[r2] = r1
            int r2 = r2 + 1
            goto L64
        L97:
            r1 = -1
            r0.mAnchorPosition = r1
            r0.mVisibleAnchorPosition = r1
            r0.mSpanOffsetsSize = r2
        L9e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.onSaveInstanceState():android.os.Parcelable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onInitializeAccessibilityNodeInfoForItem(androidx.recyclerview.widget.RecyclerView.Recycler r7, androidx.recyclerview.widget.RecyclerView.State r8, android.view.View r9, androidx.core.view.accessibility.AccessibilityNodeInfoCompat r10) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.ViewGroup$LayoutParams r7 = r9.getLayoutParams()
            boolean r8 = r7 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams
            if (r8 != 0) goto L11
            super.onInitializeAccessibilityNodeInfoForItem(r9, r10)
            return
        L11:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r7 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) r7
            int r8 = r6.mOrientation
            r9 = 1
            if (r8 != 0) goto L2f
            int r0 = r7.getSpanIndex()
            boolean r7 = r7.mFullSpan
            if (r7 == 0) goto L22
            int r9 = r6.mSpanCount
        L22:
            r1 = r9
            r4 = 0
            r5 = 0
            r2 = -1
            r3 = -1
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat r7 = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(r0, r1, r2, r3, r4, r5)
            r10.setCollectionItemInfo(r7)
            goto L45
        L2f:
            int r2 = r7.getSpanIndex()
            boolean r7 = r7.mFullSpan
            if (r7 == 0) goto L39
            int r9 = r6.mSpanCount
        L39:
            r3 = r9
            r4 = 0
            r5 = 0
            r0 = -1
            r1 = -1
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat r7 = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(r0, r1, r2, r3, r4, r5)
            r10.setCollectionItemInfo(r7)
        L45:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.onInitializeAccessibilityNodeInfoForItem(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State, android.view.View, androidx.core.view.accessibility.AccessibilityNodeInfoCompat):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onInitializeAccessibilityEvent(android.view.accessibility.AccessibilityEvent r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onInitializeAccessibilityEvent(r3)
            int r0 = r2.getChildCount()
            if (r0 <= 0) goto L34
            r0 = 0
            android.view.View r1 = r2.findFirstVisibleItemClosestToStart(r0)
            android.view.View r0 = r2.findFirstVisibleItemClosestToEnd(r0)
            if (r1 == 0) goto L34
            if (r0 != 0) goto L1c
            goto L34
        L1c:
            int r1 = r2.getPosition(r1)
            int r0 = r2.getPosition(r0)
            if (r1 >= r0) goto L2d
            r3.setFromIndex(r1)
            r3.setToIndex(r0)
            goto L34
        L2d:
            r3.setFromIndex(r0)
            r3.setToIndex(r1)
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.onInitializeAccessibilityEvent(android.view.accessibility.AccessibilityEvent):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int findFirstVisibleItemPositionInt() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.mShouldReverseLayout
            r1 = 1
            if (r0 == 0) goto Lf
            android.view.View r0 = r2.findFirstVisibleItemClosestToEnd(r1)
            goto L13
        Lf:
            android.view.View r0 = r2.findFirstVisibleItemClosestToStart(r1)
        L13:
            if (r0 != 0) goto L17
            r0 = -1
            goto L1b
        L17:
            int r0 = r2.getPosition(r0)
        L1b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.findFirstVisibleItemPositionInt():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int getRowCountForAccessibility(androidx.recyclerview.widget.RecyclerView.Recycler r2, androidx.recyclerview.widget.RecyclerView.State r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mOrientation
            if (r0 != 0) goto Lc
            int r2 = r1.mSpanCount
            return r2
        Lc:
            int r2 = super.getRowCountForAccessibility(r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.getRowCountForAccessibility(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int getColumnCountForAccessibility(androidx.recyclerview.widget.RecyclerView.Recycler r3, androidx.recyclerview.widget.RecyclerView.State r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.mOrientation
            r1 = 1
            if (r0 != r1) goto Ld
            int r3 = r2.mSpanCount
            return r3
        Ld:
            int r3 = super.getColumnCountForAccessibility(r3, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.getColumnCountForAccessibility(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    android.view.View findFirstVisibleItemClosestToStart(boolean r9) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.OrientationHelper r0 = r8.mPrimaryOrientation
            int r0 = r0.getStartAfterPadding()
            androidx.recyclerview.widget.OrientationHelper r1 = r8.mPrimaryOrientation
            int r1 = r1.getEndAfterPadding()
            int r2 = r8.getChildCount()
            r3 = 0
            r4 = 0
        L17:
            if (r4 >= r2) goto L3b
            android.view.View r5 = r8.getChildAt(r4)
            androidx.recyclerview.widget.OrientationHelper r6 = r8.mPrimaryOrientation
            int r6 = r6.getDecoratedStart(r5)
            androidx.recyclerview.widget.OrientationHelper r7 = r8.mPrimaryOrientation
            int r7 = r7.getDecoratedEnd(r5)
            if (r7 <= r0) goto L38
            if (r6 < r1) goto L2e
            goto L38
        L2e:
            if (r6 >= r0) goto L37
            if (r9 != 0) goto L33
            goto L37
        L33:
            if (r3 != 0) goto L38
            r3 = r5
            goto L38
        L37:
            return r5
        L38:
            int r4 = r4 + 1
            goto L17
        L3b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.findFirstVisibleItemClosestToStart(boolean):android.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    android.view.View findFirstVisibleItemClosestToEnd(boolean r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.OrientationHelper r0 = r7.mPrimaryOrientation
            int r0 = r0.getStartAfterPadding()
            androidx.recyclerview.widget.OrientationHelper r1 = r7.mPrimaryOrientation
            int r1 = r1.getEndAfterPadding()
            int r2 = r7.getChildCount()
            int r2 = r2 + (-1)
            r3 = 0
        L18:
            if (r2 < 0) goto L3c
            android.view.View r4 = r7.getChildAt(r2)
            androidx.recyclerview.widget.OrientationHelper r5 = r7.mPrimaryOrientation
            int r5 = r5.getDecoratedStart(r4)
            androidx.recyclerview.widget.OrientationHelper r6 = r7.mPrimaryOrientation
            int r6 = r6.getDecoratedEnd(r4)
            if (r6 <= r0) goto L39
            if (r5 < r1) goto L2f
            goto L39
        L2f:
            if (r6 <= r1) goto L38
            if (r8 != 0) goto L34
            goto L38
        L34:
            if (r3 != 0) goto L39
            r3 = r4
            goto L39
        L38:
            return r4
        L39:
            int r2 = r2 + (-1)
            goto L18
        L3c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.findFirstVisibleItemClosestToEnd(boolean):android.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void fixEndGap(androidx.recyclerview.widget.RecyclerView.Recycler r3, androidx.recyclerview.widget.RecyclerView.State r4, boolean r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            int r1 = r2.getMaxEnd(r0)
            if (r1 != r0) goto Le
            return
        Le:
            androidx.recyclerview.widget.OrientationHelper r0 = r2.mPrimaryOrientation
            int r0 = r0.getEndAfterPadding()
            int r0 = r0 - r1
            if (r0 <= 0) goto L27
            int r1 = -r0
            int r3 = r2.scrollBy(r1, r3, r4)
            int r3 = -r3
            int r0 = r0 - r3
            if (r5 == 0) goto L27
            if (r0 <= 0) goto L27
            androidx.recyclerview.widget.OrientationHelper r3 = r2.mPrimaryOrientation
            r3.offsetChildren(r0)
        L27:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.fixEndGap(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void fixStartGap(androidx.recyclerview.widget.RecyclerView.Recycler r3, androidx.recyclerview.widget.RecyclerView.State r4, boolean r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2147483647(0x7fffffff, float:NaN)
            int r1 = r2.getMinStart(r0)
            if (r1 != r0) goto Lf
            return
        Lf:
            androidx.recyclerview.widget.OrientationHelper r0 = r2.mPrimaryOrientation
            int r0 = r0.getStartAfterPadding()
            int r1 = r1 - r0
            if (r1 <= 0) goto L27
            int r3 = r2.scrollBy(r1, r3, r4)
            int r1 = r1 - r3
            if (r5 == 0) goto L27
            if (r1 <= 0) goto L27
            androidx.recyclerview.widget.OrientationHelper r3 = r2.mPrimaryOrientation
            int r4 = -r1
            r3.offsetChildren(r4)
        L27:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.fixStartGap(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void updateLayoutState(int r5, androidx.recyclerview.widget.RecyclerView.State r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.LayoutState r0 = r4.mLayoutState
            r1 = 0
            r0.mAvailable = r1
            androidx.recyclerview.widget.LayoutState r0 = r4.mLayoutState
            r0.mCurrentPosition = r5
            boolean r0 = r4.isSmoothScrolling()
            r2 = 1
            if (r0 == 0) goto L36
            int r6 = r6.getTargetScrollPosition()
            r0 = -1
            if (r6 == r0) goto L36
            boolean r0 = r4.mShouldReverseLayout
            if (r6 >= r5) goto L22
            r5 = r2
            goto L23
        L22:
            r5 = r1
        L23:
            if (r0 != r5) goto L2d
            androidx.recyclerview.widget.OrientationHelper r5 = r4.mPrimaryOrientation
            int r5 = r5.getTotalSpace()
            r6 = r1
            goto L38
        L2d:
            androidx.recyclerview.widget.OrientationHelper r5 = r4.mPrimaryOrientation
            int r5 = r5.getTotalSpace()
            r6 = r5
            r5 = r1
            goto L38
        L36:
            r5 = r1
            r6 = r5
        L38:
            boolean r0 = r4.getClipToPadding()
            if (r0 == 0) goto L55
            androidx.recyclerview.widget.LayoutState r0 = r4.mLayoutState
            androidx.recyclerview.widget.OrientationHelper r3 = r4.mPrimaryOrientation
            int r3 = r3.getStartAfterPadding()
            int r3 = r3 - r6
            r0.mStartLine = r3
            androidx.recyclerview.widget.LayoutState r6 = r4.mLayoutState
            androidx.recyclerview.widget.OrientationHelper r0 = r4.mPrimaryOrientation
            int r0 = r0.getEndAfterPadding()
            int r0 = r0 + r5
            r6.mEndLine = r0
            goto L65
        L55:
            androidx.recyclerview.widget.LayoutState r0 = r4.mLayoutState
            androidx.recyclerview.widget.OrientationHelper r3 = r4.mPrimaryOrientation
            int r3 = r3.getEnd()
            int r3 = r3 + r5
            r0.mEndLine = r3
            androidx.recyclerview.widget.LayoutState r5 = r4.mLayoutState
            int r6 = -r6
            r5.mStartLine = r6
        L65:
            androidx.recyclerview.widget.LayoutState r5 = r4.mLayoutState
            r5.mStopInFocusable = r1
            androidx.recyclerview.widget.LayoutState r5 = r4.mLayoutState
            r5.mRecycle = r2
            androidx.recyclerview.widget.LayoutState r5 = r4.mLayoutState
            androidx.recyclerview.widget.OrientationHelper r6 = r4.mPrimaryOrientation
            int r6 = r6.getMode()
            if (r6 != 0) goto L80
            androidx.recyclerview.widget.OrientationHelper r6 = r4.mPrimaryOrientation
            int r6 = r6.getEnd()
            if (r6 != 0) goto L80
            r1 = r2
        L80:
            r5.mInfinite = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.updateLayoutState(int, androidx.recyclerview.widget.RecyclerView$State):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setLayoutStateDirection(int r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.LayoutState r0 = r4.mLayoutState
            r0.mLayoutDirection = r5
            androidx.recyclerview.widget.LayoutState r0 = r4.mLayoutState
            boolean r1 = r4.mShouldReverseLayout
            r2 = 1
            r3 = -1
            if (r5 != r3) goto L13
            r5 = r2
            goto L14
        L13:
            r5 = 0
        L14:
            if (r1 != r5) goto L17
            goto L18
        L17:
            r2 = r3
        L18:
            r0.mItemDirection = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.setLayoutStateDirection(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void offsetChildrenHorizontal(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.offsetChildrenHorizontal(r3)
            r0 = 0
        L9:
            int r1 = r2.mSpanCount
            if (r0 >= r1) goto L17
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r1 = r2.mSpans
            r1 = r1[r0]
            r1.onOffset(r3)
            int r0 = r0 + 1
            goto L9
        L17:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.offsetChildrenHorizontal(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void offsetChildrenVertical(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.offsetChildrenVertical(r3)
            r0 = 0
        L9:
            int r1 = r2.mSpanCount
            if (r0 >= r1) goto L17
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r1 = r2.mSpans
            r1 = r1[r0]
            r1.onOffset(r3)
            int r0 = r0 + 1
            goto L9
        L17:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.offsetChildrenVertical(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(androidx.recyclerview.widget.RecyclerView r2, int r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 2
            r1.handleUpdate(r3, r4, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.onItemsRemoved(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsAdded(androidx.recyclerview.widget.RecyclerView r2, int r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 1
            r1.handleUpdate(r3, r4, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.onItemsAdded(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsChanged(androidx.recyclerview.widget.RecyclerView r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r2 = r1.mLazySpanLookup
            r2.clear()
            r1.requestLayout()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.onItemsChanged(androidx.recyclerview.widget.RecyclerView):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsMoved(androidx.recyclerview.widget.RecyclerView r2, int r3, int r4, int r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 8
            r1.handleUpdate(r3, r4, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.onItemsMoved(androidx.recyclerview.widget.RecyclerView, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(androidx.recyclerview.widget.RecyclerView r2, int r3, int r4, java.lang.Object r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 4
            r1.handleUpdate(r3, r4, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.onItemsUpdated(androidx.recyclerview.widget.RecyclerView, int, int, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void handleUpdate(int r7, int r8, int r9) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r6.mShouldReverseLayout
            if (r0 == 0) goto Le
            int r0 = r6.getLastChildPosition()
            goto L12
        Le:
            int r0 = r6.getFirstChildPosition()
        L12:
            r1 = 8
            if (r9 != r1) goto L1f
            if (r7 >= r8) goto L1b
            int r2 = r8 + 1
            goto L21
        L1b:
            int r2 = r7 + 1
            r3 = r8
            goto L22
        L1f:
            int r2 = r7 + r8
        L21:
            r3 = r7
        L22:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r4 = r6.mLazySpanLookup
            r4.invalidateAfter(r3)
            r4 = 1
            if (r9 == r4) goto L41
            r5 = 2
            if (r9 == r5) goto L3b
            if (r9 == r1) goto L30
            goto L46
        L30:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r9 = r6.mLazySpanLookup
            r9.offsetForRemoval(r7, r4)
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r7 = r6.mLazySpanLookup
            r7.offsetForAddition(r8, r4)
            goto L46
        L3b:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r9 = r6.mLazySpanLookup
            r9.offsetForRemoval(r7, r8)
            goto L46
        L41:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r9 = r6.mLazySpanLookup
            r9.offsetForAddition(r7, r8)
        L46:
            if (r2 > r0) goto L49
            return
        L49:
            boolean r7 = r6.mShouldReverseLayout
            if (r7 == 0) goto L52
            int r7 = r6.getFirstChildPosition()
            goto L56
        L52:
            int r7 = r6.getLastChildPosition()
        L56:
            if (r3 > r7) goto L5b
            r6.requestLayout()
        L5b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.handleUpdate(int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int fill(androidx.recyclerview.widget.RecyclerView.Recycler r17, androidx.recyclerview.widget.LayoutState r18, androidx.recyclerview.widget.RecyclerView.State r19) {
        /*
            Method dump skipped, instruction units count: 521
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.fill(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.LayoutState, androidx.recyclerview.widget.RecyclerView$State):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem createFullSpanItemFromEnd(int r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem r0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem
            r0.<init>()
            int r1 = r4.mSpanCount
            int[] r1 = new int[r1]
            r0.mGapPerSpan = r1
            r1 = 0
        L11:
            int r2 = r4.mSpanCount
            if (r1 >= r2) goto L26
            int[] r2 = r0.mGapPerSpan
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r3 = r4.mSpans
            r3 = r3[r1]
            int r3 = r3.getEndLine(r5)
            int r3 = r5 - r3
            r2[r1] = r3
            int r1 = r1 + 1
            goto L11
        L26:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.createFullSpanItemFromEnd(int):androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem createFullSpanItemFromStart(int r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem r0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem
            r0.<init>()
            int r1 = r4.mSpanCount
            int[] r1 = new int[r1]
            r0.mGapPerSpan = r1
            r1 = 0
        L11:
            int r2 = r4.mSpanCount
            if (r1 >= r2) goto L25
            int[] r2 = r0.mGapPerSpan
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r3 = r4.mSpans
            r3 = r3[r1]
            int r3 = r3.getStartLine(r5)
            int r3 = r3 - r5
            r2[r1] = r3
            int r1 = r1 + 1
            goto L11
        L25:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.createFullSpanItemFromStart(int):androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void attachViewToSpans(android.view.View r2, androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams r3, androidx.recyclerview.widget.LayoutState r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r4 = r4.mLayoutDirection
            r0 = 1
            if (r4 != r0) goto L18
            boolean r4 = r3.mFullSpan
            if (r4 == 0) goto L12
            r1.appendViewToAllSpans(r2)
            goto L25
        L12:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span r3 = r3.mSpan
            r3.appendToSpan(r2)
            goto L25
        L18:
            boolean r4 = r3.mFullSpan
            if (r4 == 0) goto L20
            r1.prependViewToAllSpans(r2)
            goto L25
        L20:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span r3 = r3.mSpan
            r3.prependToSpan(r2)
        L25:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.attachViewToSpans(android.view.View, androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams, androidx.recyclerview.widget.LayoutState):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void recycle(androidx.recyclerview.widget.RecyclerView.Recycler r3, androidx.recyclerview.widget.LayoutState r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.mRecycle
            if (r0 == 0) goto L5d
            boolean r0 = r4.mInfinite
            if (r0 == 0) goto Le
            goto L5d
        Le:
            int r0 = r4.mAvailable
            r1 = -1
            if (r0 != 0) goto L23
            int r0 = r4.mLayoutDirection
            if (r0 != r1) goto L1d
            int r4 = r4.mEndLine
            r2.recycleFromEnd(r3, r4)
            goto L5d
        L1d:
            int r4 = r4.mStartLine
            r2.recycleFromStart(r3, r4)
            goto L5d
        L23:
            int r0 = r4.mLayoutDirection
            if (r0 != r1) goto L43
            int r0 = r4.mStartLine
            int r1 = r4.mStartLine
            int r1 = r2.getMaxStart(r1)
            int r0 = r0 - r1
            if (r0 >= 0) goto L35
            int r4 = r4.mEndLine
            goto L3f
        L35:
            int r1 = r4.mEndLine
            int r4 = r4.mAvailable
            int r4 = java.lang.Math.min(r0, r4)
            int r4 = r1 - r4
        L3f:
            r2.recycleFromEnd(r3, r4)
            goto L5d
        L43:
            int r0 = r4.mEndLine
            int r0 = r2.getMinEnd(r0)
            int r1 = r4.mEndLine
            int r0 = r0 - r1
            if (r0 >= 0) goto L51
            int r4 = r4.mStartLine
            goto L5a
        L51:
            int r1 = r4.mStartLine
            int r4 = r4.mAvailable
            int r4 = java.lang.Math.min(r0, r4)
            int r4 = r4 + r1
        L5a:
            r2.recycleFromStart(r3, r4)
        L5d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.recycle(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.LayoutState):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void appendViewToAllSpans(android.view.View r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.mSpanCount
            int r0 = r0 + (-1)
        L9:
            if (r0 < 0) goto L15
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r1 = r2.mSpans
            r1 = r1[r0]
            r1.appendToSpan(r3)
            int r0 = r0 + (-1)
            goto L9
        L15:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.appendViewToAllSpans(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void prependViewToAllSpans(android.view.View r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.mSpanCount
            int r0 = r0 + (-1)
        L9:
            if (r0 < 0) goto L15
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r1 = r2.mSpans
            r1 = r1[r0]
            r1.prependToSpan(r3)
            int r0 = r0 + (-1)
            goto L9
        L15:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.prependViewToAllSpans(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void updateAllRemainingSpans(int r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            int r1 = r2.mSpanCount
            if (r0 >= r1) goto L21
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r1 = r2.mSpans
            r1 = r1[r0]
            java.util.ArrayList<android.view.View> r1 = r1.mViews
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L17
            goto L1e
        L17:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r1 = r2.mSpans
            r1 = r1[r0]
            r2.updateRemainingSpans(r1, r3, r4)
        L1e:
            int r0 = r0 + 1
            goto L6
        L21:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.updateAllRemainingSpans(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void updateRemainingSpans(androidx.recyclerview.widget.StaggeredGridLayoutManager.Span r4, int r5, int r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.getDeletedSize()
            r1 = -1
            r2 = 0
            if (r5 != r1) goto L1c
            int r5 = r4.getStartLine()
            int r5 = r5 + r0
            if (r5 > r6) goto L2a
            java.util.BitSet r5 = r3.mRemainingSpans
            int r4 = r4.mIndex
            r5.set(r4, r2)
            goto L2a
        L1c:
            int r5 = r4.getEndLine()
            int r5 = r5 - r0
            if (r5 < r6) goto L2a
            java.util.BitSet r5 = r3.mRemainingSpans
            int r4 = r4.mIndex
            r5.set(r4, r2)
        L2a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.updateRemainingSpans(androidx.recyclerview.widget.StaggeredGridLayoutManager$Span, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int getMaxStart(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r0 = r3.mSpans
            r1 = 0
            r0 = r0[r1]
            int r0 = r0.getStartLine(r4)
            r1 = 1
        Lf:
            int r2 = r3.mSpanCount
            if (r1 >= r2) goto L21
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r2 = r3.mSpans
            r2 = r2[r1]
            int r2 = r2.getStartLine(r4)
            if (r2 <= r0) goto L1e
            r0 = r2
        L1e:
            int r1 = r1 + 1
            goto Lf
        L21:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.getMaxStart(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int getMinStart(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r0 = r3.mSpans
            r1 = 0
            r0 = r0[r1]
            int r0 = r0.getStartLine(r4)
            r1 = 1
        Lf:
            int r2 = r3.mSpanCount
            if (r1 >= r2) goto L21
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r2 = r3.mSpans
            r2 = r2[r1]
            int r2 = r2.getStartLine(r4)
            if (r2 >= r0) goto L1e
            r0 = r2
        L1e:
            int r1 = r1 + 1
            goto Lf
        L21:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.getMinStart(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean areAllEndsEqual() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r0 = r6.mSpans
            r1 = 0
            r0 = r0[r1]
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            int r0 = r0.getEndLine(r2)
            r3 = 1
            r4 = r3
        L12:
            int r5 = r6.mSpanCount
            if (r4 >= r5) goto L24
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r5 = r6.mSpans
            r5 = r5[r4]
            int r5 = r5.getEndLine(r2)
            if (r5 == r0) goto L21
            return r1
        L21:
            int r4 = r4 + 1
            goto L12
        L24:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.areAllEndsEqual():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean areAllStartsEqual() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r0 = r6.mSpans
            r1 = 0
            r0 = r0[r1]
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            int r0 = r0.getStartLine(r2)
            r3 = 1
            r4 = r3
        L12:
            int r5 = r6.mSpanCount
            if (r4 >= r5) goto L24
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r5 = r6.mSpans
            r5 = r5[r4]
            int r5 = r5.getStartLine(r2)
            if (r5 == r0) goto L21
            return r1
        L21:
            int r4 = r4 + 1
            goto L12
        L24:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.areAllStartsEqual():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int getMaxEnd(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r0 = r3.mSpans
            r1 = 0
            r0 = r0[r1]
            int r0 = r0.getEndLine(r4)
            r1 = 1
        Lf:
            int r2 = r3.mSpanCount
            if (r1 >= r2) goto L21
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r2 = r3.mSpans
            r2 = r2[r1]
            int r2 = r2.getEndLine(r4)
            if (r2 <= r0) goto L1e
            r0 = r2
        L1e:
            int r1 = r1 + 1
            goto Lf
        L21:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.getMaxEnd(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int getMinEnd(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r0 = r3.mSpans
            r1 = 0
            r0 = r0[r1]
            int r0 = r0.getEndLine(r4)
            r1 = 1
        Lf:
            int r2 = r3.mSpanCount
            if (r1 >= r2) goto L21
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r2 = r3.mSpans
            r2 = r2[r1]
            int r2 = r2.getEndLine(r4)
            if (r2 >= r0) goto L1e
            r0 = r2
        L1e:
            int r1 = r1 + 1
            goto Lf
        L21:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.getMinEnd(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void recycleFromStart(androidx.recyclerview.widget.RecyclerView.Recycler r6, int r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.getChildCount()
            if (r0 <= 0) goto L62
            r0 = 0
            android.view.View r1 = r5.getChildAt(r0)
            androidx.recyclerview.widget.OrientationHelper r2 = r5.mPrimaryOrientation
            int r2 = r2.getDecoratedEnd(r1)
            if (r2 > r7) goto L62
            androidx.recyclerview.widget.OrientationHelper r2 = r5.mPrimaryOrientation
            int r2 = r2.getTransformedEndWithDecoration(r1)
            if (r2 > r7) goto L62
            android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r2 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) r2
            boolean r3 = r2.mFullSpan
            r4 = 1
            if (r3 == 0) goto L4e
            r2 = r0
        L2c:
            int r3 = r5.mSpanCount
            if (r2 >= r3) goto L40
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r3 = r5.mSpans
            r3 = r3[r2]
            java.util.ArrayList<android.view.View> r3 = r3.mViews
            int r3 = r3.size()
            if (r3 != r4) goto L3d
            return
        L3d:
            int r2 = r2 + 1
            goto L2c
        L40:
            int r2 = r5.mSpanCount
            if (r0 >= r2) goto L5e
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r2 = r5.mSpans
            r2 = r2[r0]
            r2.popStart()
            int r0 = r0 + 1
            goto L40
        L4e:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span r0 = r2.mSpan
            java.util.ArrayList<android.view.View> r0 = r0.mViews
            int r0 = r0.size()
            if (r0 != r4) goto L59
            return
        L59:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span r0 = r2.mSpan
            r0.popStart()
        L5e:
            r5.removeAndRecycleView(r1, r6)
            goto L5
        L62:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.recycleFromStart(androidx.recyclerview.widget.RecyclerView$Recycler, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void recycleFromEnd(androidx.recyclerview.widget.RecyclerView.Recycler r7, int r8) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.getChildCount()
            r1 = 1
            int r0 = r0 - r1
        Lb:
            if (r0 < 0) goto L65
            android.view.View r2 = r6.getChildAt(r0)
            androidx.recyclerview.widget.OrientationHelper r3 = r6.mPrimaryOrientation
            int r3 = r3.getDecoratedStart(r2)
            if (r3 < r8) goto L65
            androidx.recyclerview.widget.OrientationHelper r3 = r6.mPrimaryOrientation
            int r3 = r3.getTransformedStartWithDecoration(r2)
            if (r3 < r8) goto L65
            android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r3 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) r3
            boolean r4 = r3.mFullSpan
            if (r4 == 0) goto L4f
            r3 = 0
            r4 = r3
        L2d:
            int r5 = r6.mSpanCount
            if (r4 >= r5) goto L41
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r5 = r6.mSpans
            r5 = r5[r4]
            java.util.ArrayList<android.view.View> r5 = r5.mViews
            int r5 = r5.size()
            if (r5 != r1) goto L3e
            return
        L3e:
            int r4 = r4 + 1
            goto L2d
        L41:
            int r4 = r6.mSpanCount
            if (r3 >= r4) goto L5f
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r4 = r6.mSpans
            r4 = r4[r3]
            r4.popEnd()
            int r3 = r3 + 1
            goto L41
        L4f:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span r4 = r3.mSpan
            java.util.ArrayList<android.view.View> r4 = r4.mViews
            int r4 = r4.size()
            if (r4 != r1) goto L5a
            return
        L5a:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span r3 = r3.mSpan
            r3.popEnd()
        L5f:
            r6.removeAndRecycleView(r2, r7)
            int r0 = r0 + (-1)
            goto Lb
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.recycleFromEnd(androidx.recyclerview.widget.RecyclerView$Recycler, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean preferLastSpan(int r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.mOrientation
            r1 = -1
            r2 = 1
            r3 = 0
            if (r0 != 0) goto L18
            if (r5 != r1) goto L10
            r5 = r2
            goto L11
        L10:
            r5 = r3
        L11:
            boolean r0 = r4.mShouldReverseLayout
            if (r5 == r0) goto L16
            goto L17
        L16:
            r2 = r3
        L17:
            return r2
        L18:
            if (r5 != r1) goto L1c
            r5 = r2
            goto L1d
        L1c:
            r5 = r3
        L1d:
            boolean r0 = r4.mShouldReverseLayout
            if (r5 != r0) goto L23
            r5 = r2
            goto L24
        L23:
            r5 = r3
        L24:
            boolean r0 = r4.isLayoutRTL()
            if (r5 != r0) goto L2b
            goto L2c
        L2b:
            r2 = r3
        L2c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.preferLastSpan(int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private androidx.recyclerview.widget.StaggeredGridLayoutManager.Span getNextSpan(androidx.recyclerview.widget.LayoutState r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r8.mLayoutDirection
            boolean r0 = r7.preferLastSpan(r0)
            r1 = 1
            if (r0 == 0) goto L14
            int r0 = r7.mSpanCount
            int r0 = r0 - r1
            r2 = -1
            r3 = r2
            goto L18
        L14:
            int r2 = r7.mSpanCount
            r0 = 0
            r3 = r1
        L18:
            int r8 = r8.mLayoutDirection
            r4 = 0
            if (r8 != r1) goto L37
            androidx.recyclerview.widget.OrientationHelper r8 = r7.mPrimaryOrientation
            int r8 = r8.getStartAfterPadding()
            r1 = 2147483647(0x7fffffff, float:NaN)
        L26:
            if (r0 == r2) goto L36
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r5 = r7.mSpans
            r5 = r5[r0]
            int r6 = r5.getEndLine(r8)
            if (r6 >= r1) goto L34
            r4 = r5
            r1 = r6
        L34:
            int r0 = r0 + r3
            goto L26
        L36:
            return r4
        L37:
            androidx.recyclerview.widget.OrientationHelper r8 = r7.mPrimaryOrientation
            int r8 = r8.getEndAfterPadding()
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
        L3f:
            if (r0 == r2) goto L4f
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r5 = r7.mSpans
            r5 = r5[r0]
            int r6 = r5.getStartLine(r8)
            if (r6 <= r1) goto L4d
            r4 = r5
            r1 = r6
        L4d:
            int r0 = r0 + r3
            goto L3f
        L4f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.getNextSpan(androidx.recyclerview.widget.LayoutState):androidx.recyclerview.widget.StaggeredGridLayoutManager$Span");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.mOrientation
            r1 = 1
            if (r0 != r1) goto Lb
            goto Lc
        Lb:
            r1 = 0
        Lc:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.canScrollVertically():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mOrientation
            if (r0 != 0) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.canScrollHorizontally():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int r2, androidx.recyclerview.widget.RecyclerView.Recycler r3, androidx.recyclerview.widget.RecyclerView.State r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r1.scrollBy(r2, r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.scrollHorizontallyBy(int, androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int r2, androidx.recyclerview.widget.RecyclerView.Recycler r3, androidx.recyclerview.widget.RecyclerView.State r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r1.scrollBy(r2, r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.scrollVerticallyBy(int, androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int calculateScrollDirectionForPosition(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.getChildCount()
            r1 = -1
            r2 = 1
            if (r0 != 0) goto L13
            boolean r4 = r3.mShouldReverseLayout
            if (r4 == 0) goto L12
            r1 = r2
        L12:
            return r1
        L13:
            int r0 = r3.getFirstChildPosition()
            if (r4 >= r0) goto L1b
            r4 = r2
            goto L1c
        L1b:
            r4 = 0
        L1c:
            boolean r0 = r3.mShouldReverseLayout
            if (r4 == r0) goto L21
            goto L22
        L21:
            r1 = r2
        L22:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.calculateScrollDirectionForPosition(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public android.graphics.PointF computeScrollVectorForPosition(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r4 = r3.calculateScrollDirectionForPosition(r4)
            android.graphics.PointF r0 = new android.graphics.PointF
            r0.<init>()
            if (r4 != 0) goto L12
            r4 = 0
            return r4
        L12:
            int r1 = r3.mOrientation
            r2 = 0
            if (r1 != 0) goto L1d
            float r4 = (float) r4
            r0.x = r4
            r0.y = r2
            goto L22
        L1d:
            r0.x = r2
            float r4 = (float) r4
            r0.y = r4
        L22:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.computeScrollVectorForPosition(int):android.graphics.PointF");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(androidx.recyclerview.widget.RecyclerView r2, androidx.recyclerview.widget.RecyclerView.State r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.LinearSmoothScroller r3 = new androidx.recyclerview.widget.LinearSmoothScroller
            android.content.Context r2 = r2.getContext()
            r3.<init>(r2)
            r3.setTargetPosition(r4)
            r1.startSmoothScroll(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.smoothScrollToPosition(androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$State, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r0 = r1.mPendingSavedState
            if (r0 == 0) goto L12
            int r0 = r0.mAnchorPosition
            if (r0 == r2) goto L12
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r0 = r1.mPendingSavedState
            r0.invalidateAnchorPositionInfo()
        L12:
            r1.mPendingScrollPosition = r2
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1.mPendingScrollPositionOffset = r2
            r1.requestLayout()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.scrollToPosition(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void scrollToPositionWithOffset(int r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r0 = r1.mPendingSavedState
            if (r0 == 0) goto Lc
            r0.invalidateAnchorPositionInfo()
        Lc:
            r1.mPendingScrollPosition = r2
            r1.mPendingScrollPositionOffset = r3
            r1.requestLayout()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.scrollToPositionWithOffset(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void collectAdjacentPrefetchPositions(int r5, int r6, androidx.recyclerview.widget.RecyclerView.State r7, androidx.recyclerview.widget.RecyclerView.LayoutManager.LayoutPrefetchRegistry r8) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.mOrientation
            if (r0 != 0) goto La
            goto Lb
        La:
            r5 = r6
        Lb:
            int r6 = r4.getChildCount()
            if (r6 == 0) goto L8a
            if (r5 != 0) goto L15
            goto L8a
        L15:
            r4.prepareLayoutStateForDelta(r5, r7)
            int[] r5 = r4.mPrefetchDistances
            if (r5 == 0) goto L21
            int r5 = r5.length
            int r6 = r4.mSpanCount
            if (r5 >= r6) goto L27
        L21:
            int r5 = r4.mSpanCount
            int[] r5 = new int[r5]
            r4.mPrefetchDistances = r5
        L27:
            r5 = 0
            r6 = r5
            r0 = r6
        L2a:
            int r1 = r4.mSpanCount
            if (r6 >= r1) goto L62
            androidx.recyclerview.widget.LayoutState r1 = r4.mLayoutState
            int r1 = r1.mItemDirection
            r2 = -1
            if (r1 != r2) goto L46
            androidx.recyclerview.widget.LayoutState r1 = r4.mLayoutState
            int r1 = r1.mStartLine
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r2 = r4.mSpans
            r2 = r2[r6]
            androidx.recyclerview.widget.LayoutState r3 = r4.mLayoutState
            int r3 = r3.mStartLine
            int r2 = r2.getStartLine(r3)
            goto L56
        L46:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r1 = r4.mSpans
            r1 = r1[r6]
            androidx.recyclerview.widget.LayoutState r2 = r4.mLayoutState
            int r2 = r2.mEndLine
            int r1 = r1.getEndLine(r2)
            androidx.recyclerview.widget.LayoutState r2 = r4.mLayoutState
            int r2 = r2.mEndLine
        L56:
            int r1 = r1 - r2
            if (r1 < 0) goto L5f
            int[] r2 = r4.mPrefetchDistances
            r2[r0] = r1
            int r0 = r0 + 1
        L5f:
            int r6 = r6 + 1
            goto L2a
        L62:
            int[] r6 = r4.mPrefetchDistances
            java.util.Arrays.sort(r6, r5, r0)
        L67:
            if (r5 >= r0) goto L8a
            androidx.recyclerview.widget.LayoutState r6 = r4.mLayoutState
            boolean r6 = r6.hasMore(r7)
            if (r6 == 0) goto L8a
            androidx.recyclerview.widget.LayoutState r6 = r4.mLayoutState
            int r6 = r6.mCurrentPosition
            int[] r1 = r4.mPrefetchDistances
            r1 = r1[r5]
            r8.addPosition(r6, r1)
            androidx.recyclerview.widget.LayoutState r6 = r4.mLayoutState
            int r1 = r6.mCurrentPosition
            androidx.recyclerview.widget.LayoutState r2 = r4.mLayoutState
            int r2 = r2.mItemDirection
            int r1 = r1 + r2
            r6.mCurrentPosition = r1
            int r5 = r5 + 1
            goto L67
        L8a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.collectAdjacentPrefetchPositions(int, int, androidx.recyclerview.widget.RecyclerView$State, androidx.recyclerview.widget.RecyclerView$LayoutManager$LayoutPrefetchRegistry):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void prepareLayoutStateForDelta(int r5, androidx.recyclerview.widget.RecyclerView.State r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r5 <= 0) goto Le
            int r1 = r4.getLastChildPosition()
            r2 = r0
            goto L13
        Le:
            int r1 = r4.getFirstChildPosition()
            r2 = -1
        L13:
            androidx.recyclerview.widget.LayoutState r3 = r4.mLayoutState
            r3.mRecycle = r0
            r4.updateLayoutState(r1, r6)
            r4.setLayoutStateDirection(r2)
            androidx.recyclerview.widget.LayoutState r6 = r4.mLayoutState
            int r0 = r6.mItemDirection
            int r1 = r1 + r0
            r6.mCurrentPosition = r1
            androidx.recyclerview.widget.LayoutState r6 = r4.mLayoutState
            int r5 = java.lang.Math.abs(r5)
            r6.mAvailable = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.prepareLayoutStateForDelta(int, androidx.recyclerview.widget.RecyclerView$State):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int scrollBy(int r3, androidx.recyclerview.widget.RecyclerView.Recycler r4, androidx.recyclerview.widget.RecyclerView.State r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.getChildCount()
            r1 = 0
            if (r0 == 0) goto L38
            if (r3 != 0) goto Lf
            goto L38
        Lf:
            r2.prepareLayoutStateForDelta(r3, r5)
            androidx.recyclerview.widget.LayoutState r0 = r2.mLayoutState
            int r5 = r2.fill(r4, r0, r5)
            androidx.recyclerview.widget.LayoutState r0 = r2.mLayoutState
            int r0 = r0.mAvailable
            if (r0 >= r5) goto L1f
            goto L24
        L1f:
            if (r3 >= 0) goto L23
            int r3 = -r5
            goto L24
        L23:
            r3 = r5
        L24:
            androidx.recyclerview.widget.OrientationHelper r5 = r2.mPrimaryOrientation
            int r0 = -r3
            r5.offsetChildren(r0)
            boolean r5 = r2.mShouldReverseLayout
            r2.mLastLayoutFromEnd = r5
            androidx.recyclerview.widget.LayoutState r5 = r2.mLayoutState
            r5.mAvailable = r1
            androidx.recyclerview.widget.LayoutState r5 = r2.mLayoutState
            r2.recycle(r4, r5)
            return r3
        L38:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.scrollBy(int, androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int getLastChildPosition() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.getChildCount()
            if (r0 != 0) goto Ld
            r0 = 0
            goto L17
        Ld:
            int r0 = r0 + (-1)
            android.view.View r0 = r1.getChildAt(r0)
            int r0 = r1.getPosition(r0)
        L17:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.getLastChildPosition():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int getFirstChildPosition() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.getChildCount()
            r1 = 0
            if (r0 != 0) goto Ld
            goto L15
        Ld:
            android.view.View r0 = r2.getChildAt(r1)
            int r1 = r2.getPosition(r0)
        L15:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.getFirstChildPosition():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int findFirstReferenceChildPosition(int r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.getChildCount()
            r1 = 0
            r2 = r1
        Lb:
            if (r2 >= r0) goto L1d
            android.view.View r3 = r4.getChildAt(r2)
            int r3 = r4.getPosition(r3)
            if (r3 < 0) goto L1a
            if (r3 >= r5) goto L1a
            return r3
        L1a:
            int r2 = r2 + 1
            goto Lb
        L1d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.findFirstReferenceChildPosition(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int findLastReferenceChildPosition(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.getChildCount()
            int r0 = r0 + (-1)
        Lb:
            if (r0 < 0) goto L1d
            android.view.View r1 = r2.getChildAt(r0)
            int r1 = r2.getPosition(r1)
            if (r1 < 0) goto L1a
            if (r1 >= r3) goto L1a
            return r1
        L1a:
            int r0 = r0 + (-1)
            goto Lb
        L1d:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.findLastReferenceChildPosition(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public androidx.recyclerview.widget.RecyclerView.LayoutParams generateDefaultLayoutParams() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.mOrientation
            r1 = -2
            r2 = -1
            if (r0 != 0) goto L11
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams
            r0.<init>(r1, r2)
            return r0
        L11:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams
            r0.<init>(r2, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.generateDefaultLayoutParams():androidx.recyclerview.widget.RecyclerView$LayoutParams");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public androidx.recyclerview.widget.RecyclerView.LayoutParams generateLayoutParams(android.content.Context r2, android.util.AttributeSet r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams
            r0.<init>(r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.generateLayoutParams(android.content.Context, android.util.AttributeSet):androidx.recyclerview.widget.RecyclerView$LayoutParams");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public androidx.recyclerview.widget.RecyclerView.LayoutParams generateLayoutParams(android.view.ViewGroup.LayoutParams r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto L11
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            r0.<init>(r2)
            return r0
        L11:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams
            r0.<init>(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.generateLayoutParams(android.view.ViewGroup$LayoutParams):androidx.recyclerview.widget.RecyclerView$LayoutParams");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean checkLayoutParams(androidx.recyclerview.widget.RecyclerView.LayoutParams r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r2 = r2 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.checkLayoutParams(androidx.recyclerview.widget.RecyclerView$LayoutParams):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getOrientation() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mOrientation
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.getOrientation():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public android.view.View onFocusSearchFailed(android.view.View r9, int r10, androidx.recyclerview.widget.RecyclerView.Recycler r11, androidx.recyclerview.widget.RecyclerView.State r12) {
        /*
            Method dump skipped, instruction units count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.onFocusSearchFailed(android.view.View, int, androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):android.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int convertFocusDirectionToLayoutDirection(int r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = -1
            r1 = 1
            if (r5 == r1) goto L48
            r2 = 2
            if (r5 == r2) goto L3b
            r2 = 17
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r5 == r2) goto L34
            r2 = 33
            if (r5 == r2) goto L2d
            r0 = 66
            if (r5 == r0) goto L26
            r0 = 130(0x82, float:1.82E-43)
            if (r5 == r0) goto L1f
            return r3
        L1f:
            int r5 = r4.mOrientation
            if (r5 != r1) goto L24
            goto L25
        L24:
            r1 = r3
        L25:
            return r1
        L26:
            int r5 = r4.mOrientation
            if (r5 != 0) goto L2b
            goto L2c
        L2b:
            r1 = r3
        L2c:
            return r1
        L2d:
            int r5 = r4.mOrientation
            if (r5 != r1) goto L32
            goto L33
        L32:
            r0 = r3
        L33:
            return r0
        L34:
            int r5 = r4.mOrientation
            if (r5 != 0) goto L39
            goto L3a
        L39:
            r0 = r3
        L3a:
            return r0
        L3b:
            int r5 = r4.mOrientation
            if (r5 != r1) goto L40
            return r1
        L40:
            boolean r5 = r4.isLayoutRTL()
            if (r5 == 0) goto L47
            return r0
        L47:
            return r1
        L48:
            int r5 = r4.mOrientation
            if (r5 != r1) goto L4d
            return r0
        L4d:
            boolean r5 = r4.isLayoutRTL()
            if (r5 == 0) goto L54
            return r1
        L54:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.convertFocusDirectionToLayoutDirection(int):int");
    }

    public static class LayoutParams extends RecyclerView.LayoutParams {
        public static final int INVALID_SPAN_ID = -1;
        boolean mFullSpan;
        Span mSpan;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public LayoutParams(android.content.Context r2, android.util.AttributeSet r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams.<init>(android.content.Context, android.util.AttributeSet):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public LayoutParams(int r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams.<init>(int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public LayoutParams(android.view.ViewGroup.MarginLayoutParams r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams.<init>(android.view.ViewGroup$MarginLayoutParams):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public LayoutParams(android.view.ViewGroup.LayoutParams r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams.<init>(android.view.ViewGroup$LayoutParams):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public LayoutParams(androidx.recyclerview.widget.RecyclerView.LayoutParams r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams.<init>(androidx.recyclerview.widget.RecyclerView$LayoutParams):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void setFullSpan(boolean r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.mFullSpan = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams.setFullSpan(boolean):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean isFullSpan() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r1.mFullSpan
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams.isFullSpan():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public final int getSpanIndex() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.recyclerview.widget.StaggeredGridLayoutManager$Span r0 = r1.mSpan
                if (r0 != 0) goto Lb
                r0 = -1
                return r0
            Lb:
                int r0 = r0.mIndex
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams.getSpanIndex():int");
        }
    }

    class Span {
        static final int INVALID_LINE = Integer.MIN_VALUE;
        int mCachedEnd;
        int mCachedStart;
        int mDeletedSize;
        final int mIndex;
        ArrayList<View> mViews;
        final /* synthetic */ StaggeredGridLayoutManager this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Span(androidx.recyclerview.widget.StaggeredGridLayoutManager r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.this$0 = r2
                r1.<init>()
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                r1.mViews = r2
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r1.mCachedStart = r2
                r1.mCachedEnd = r2
                r2 = 0
                r1.mDeletedSize = r2
                r1.mIndex = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.Span.<init>(androidx.recyclerview.widget.StaggeredGridLayoutManager, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        int getStartLine(int r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r2.mCachedStart
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                if (r0 == r1) goto Lc
                return r0
            Lc:
                java.util.ArrayList<android.view.View> r0 = r2.mViews
                int r0 = r0.size()
                if (r0 != 0) goto L15
                return r3
            L15:
                r2.calculateCachedStart()
                int r3 = r2.mCachedStart
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.Span.getStartLine(int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void calculateCachedStart() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.ArrayList<android.view.View> r0 = r3.mViews
                r1 = 0
                java.lang.Object r0 = r0.get(r1)
                android.view.View r0 = (android.view.View) r0
                androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r1 = r3.getLayoutParams(r0)
                androidx.recyclerview.widget.StaggeredGridLayoutManager r2 = r3.this$0
                androidx.recyclerview.widget.OrientationHelper r2 = r2.mPrimaryOrientation
                int r0 = r2.getDecoratedStart(r0)
                r3.mCachedStart = r0
                boolean r0 = r1.mFullSpan
                if (r0 == 0) goto L3e
                androidx.recyclerview.widget.StaggeredGridLayoutManager r0 = r3.this$0
                androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r0 = r0.mLazySpanLookup
                int r1 = r1.getViewLayoutPosition()
                androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem r0 = r0.getFullSpanItem(r1)
                if (r0 == 0) goto L3e
                int r1 = r0.mGapDir
                r2 = -1
                if (r1 != r2) goto L3e
                int r1 = r3.mCachedStart
                int r2 = r3.mIndex
                int r0 = r0.getGapForSpan(r2)
                int r1 = r1 - r0
                r3.mCachedStart = r1
            L3e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.Span.calculateCachedStart():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        int getStartLine() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r2.mCachedStart
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                if (r0 == r1) goto Lc
                return r0
            Lc:
                r2.calculateCachedStart()
                int r0 = r2.mCachedStart
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.Span.getStartLine():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        int getEndLine(int r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r2.mCachedEnd
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                if (r0 == r1) goto Lc
                return r0
            Lc:
                java.util.ArrayList<android.view.View> r0 = r2.mViews
                int r0 = r0.size()
                if (r0 != 0) goto L15
                return r3
            L15:
                r2.calculateCachedEnd()
                int r3 = r2.mCachedEnd
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.Span.getEndLine(int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void calculateCachedEnd() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.ArrayList<android.view.View> r0 = r4.mViews
                int r1 = r0.size()
                r2 = 1
                int r1 = r1 - r2
                java.lang.Object r0 = r0.get(r1)
                android.view.View r0 = (android.view.View) r0
                androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r1 = r4.getLayoutParams(r0)
                androidx.recyclerview.widget.StaggeredGridLayoutManager r3 = r4.this$0
                androidx.recyclerview.widget.OrientationHelper r3 = r3.mPrimaryOrientation
                int r0 = r3.getDecoratedEnd(r0)
                r4.mCachedEnd = r0
                boolean r0 = r1.mFullSpan
                if (r0 == 0) goto L42
                androidx.recyclerview.widget.StaggeredGridLayoutManager r0 = r4.this$0
                androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r0 = r0.mLazySpanLookup
                int r1 = r1.getViewLayoutPosition()
                androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem r0 = r0.getFullSpanItem(r1)
                if (r0 == 0) goto L42
                int r1 = r0.mGapDir
                if (r1 != r2) goto L42
                int r1 = r4.mCachedEnd
                int r2 = r4.mIndex
                int r0 = r0.getGapForSpan(r2)
                int r1 = r1 + r0
                r4.mCachedEnd = r1
            L42:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.Span.calculateCachedEnd():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        int getEndLine() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r2.mCachedEnd
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                if (r0 == r1) goto Lc
                return r0
            Lc:
                r2.calculateCachedEnd()
                int r0 = r2.mCachedEnd
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.Span.getEndLine():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void prependToSpan(android.view.View r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r0 = r4.getLayoutParams(r5)
                r0.mSpan = r4
                java.util.ArrayList<android.view.View> r1 = r4.mViews
                r2 = 0
                r1.add(r2, r5)
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r4.mCachedStart = r1
                java.util.ArrayList<android.view.View> r2 = r4.mViews
                int r2 = r2.size()
                r3 = 1
                if (r2 != r3) goto L20
                r4.mCachedEnd = r1
            L20:
                boolean r1 = r0.isItemRemoved()
                if (r1 != 0) goto L2c
                boolean r0 = r0.isItemChanged()
                if (r0 == 0) goto L39
            L2c:
                int r0 = r4.mDeletedSize
                androidx.recyclerview.widget.StaggeredGridLayoutManager r1 = r4.this$0
                androidx.recyclerview.widget.OrientationHelper r1 = r1.mPrimaryOrientation
                int r5 = r1.getDecoratedMeasurement(r5)
                int r0 = r0 + r5
                r4.mDeletedSize = r0
            L39:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.Span.prependToSpan(android.view.View):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void appendToSpan(android.view.View r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r0 = r4.getLayoutParams(r5)
                r0.mSpan = r4
                java.util.ArrayList<android.view.View> r1 = r4.mViews
                r1.add(r5)
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r4.mCachedEnd = r1
                java.util.ArrayList<android.view.View> r2 = r4.mViews
                int r2 = r2.size()
                r3 = 1
                if (r2 != r3) goto L1f
                r4.mCachedStart = r1
            L1f:
                boolean r1 = r0.isItemRemoved()
                if (r1 != 0) goto L2b
                boolean r0 = r0.isItemChanged()
                if (r0 == 0) goto L38
            L2b:
                int r0 = r4.mDeletedSize
                androidx.recyclerview.widget.StaggeredGridLayoutManager r1 = r4.this$0
                androidx.recyclerview.widget.OrientationHelper r1 = r1.mPrimaryOrientation
                int r5 = r1.getDecoratedMeasurement(r5)
                int r0 = r0 + r5
                r4.mDeletedSize = r0
            L38:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.Span.appendToSpan(android.view.View):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void cacheReferenceLineAndClear(boolean r4, int r5) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                if (r4 == 0) goto Le
                int r1 = r3.getEndLine(r0)
                goto L12
            Le:
                int r1 = r3.getStartLine(r0)
            L12:
                r3.clear()
                if (r1 != r0) goto L18
                return
            L18:
                if (r4 == 0) goto L24
                androidx.recyclerview.widget.StaggeredGridLayoutManager r2 = r3.this$0
                androidx.recyclerview.widget.OrientationHelper r2 = r2.mPrimaryOrientation
                int r2 = r2.getEndAfterPadding()
                if (r1 < r2) goto L30
            L24:
                if (r4 != 0) goto L31
                androidx.recyclerview.widget.StaggeredGridLayoutManager r4 = r3.this$0
                androidx.recyclerview.widget.OrientationHelper r4 = r4.mPrimaryOrientation
                int r4 = r4.getStartAfterPadding()
                if (r1 <= r4) goto L31
            L30:
                return
            L31:
                if (r5 == r0) goto L34
                int r1 = r1 + r5
            L34:
                r3.mCachedEnd = r1
                r3.mCachedStart = r1
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.Span.cacheReferenceLineAndClear(boolean, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void clear() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.ArrayList<android.view.View> r0 = r1.mViews
                r0.clear()
                r1.invalidateCache()
                r0 = 0
                r1.mDeletedSize = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.Span.clear():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void invalidateCache() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r1.mCachedStart = r0
                r1.mCachedEnd = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.Span.invalidateCache():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void setLine(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.mCachedStart = r2
                r1.mCachedEnd = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.Span.setLine(int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void popEnd() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.ArrayList<android.view.View> r0 = r4.mViews
                int r0 = r0.size()
                java.util.ArrayList<android.view.View> r1 = r4.mViews
                int r2 = r0 + (-1)
                java.lang.Object r1 = r1.remove(r2)
                android.view.View r1 = (android.view.View) r1
                androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r2 = r4.getLayoutParams(r1)
                r3 = 0
                r2.mSpan = r3
                boolean r3 = r2.isItemRemoved()
                if (r3 != 0) goto L28
                boolean r2 = r2.isItemChanged()
                if (r2 == 0) goto L35
            L28:
                int r2 = r4.mDeletedSize
                androidx.recyclerview.widget.StaggeredGridLayoutManager r3 = r4.this$0
                androidx.recyclerview.widget.OrientationHelper r3 = r3.mPrimaryOrientation
                int r1 = r3.getDecoratedMeasurement(r1)
                int r2 = r2 - r1
                r4.mDeletedSize = r2
            L35:
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = 1
                if (r0 != r2) goto L3c
                r4.mCachedStart = r1
            L3c:
                r4.mCachedEnd = r1
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.Span.popEnd():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void popStart() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.ArrayList<android.view.View> r0 = r4.mViews
                r1 = 0
                java.lang.Object r0 = r0.remove(r1)
                android.view.View r0 = (android.view.View) r0
                androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r1 = r4.getLayoutParams(r0)
                r2 = 0
                r1.mSpan = r2
                java.util.ArrayList<android.view.View> r2 = r4.mViews
                int r2 = r2.size()
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                if (r2 != 0) goto L21
                r4.mCachedEnd = r3
            L21:
                boolean r2 = r1.isItemRemoved()
                if (r2 != 0) goto L2d
                boolean r1 = r1.isItemChanged()
                if (r1 == 0) goto L3a
            L2d:
                int r1 = r4.mDeletedSize
                androidx.recyclerview.widget.StaggeredGridLayoutManager r2 = r4.this$0
                androidx.recyclerview.widget.OrientationHelper r2 = r2.mPrimaryOrientation
                int r0 = r2.getDecoratedMeasurement(r0)
                int r1 = r1 - r0
                r4.mDeletedSize = r1
            L3a:
                r4.mCachedStart = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.Span.popStart():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int getDeletedSize() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.mDeletedSize
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.Span.getDeletedSize():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams getLayoutParams(android.view.View r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
                androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r2 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) r2
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.Span.getLayoutParams(android.view.View):androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void onOffset(int r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r2.mCachedStart
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                if (r0 == r1) goto Le
                int r0 = r0 + r3
                r2.mCachedStart = r0
            Le:
                int r0 = r2.mCachedEnd
                if (r0 == r1) goto L15
                int r0 = r0 + r3
                r2.mCachedEnd = r0
            L15:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.Span.onOffset(int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int findFirstVisibleItemPosition() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.recyclerview.widget.StaggeredGridLayoutManager r0 = r3.this$0
                boolean r0 = r0.mReverseLayout
                r1 = 0
                if (r0 == 0) goto L1a
                java.util.ArrayList<android.view.View> r0 = r3.mViews
                int r0 = r0.size()
                int r0 = r0 + (-1)
                r2 = -1
                int r0 = r3.findOneVisibleChild(r0, r2, r1)
                goto L24
            L1a:
                java.util.ArrayList<android.view.View> r0 = r3.mViews
                int r0 = r0.size()
                int r0 = r3.findOneVisibleChild(r1, r0, r1)
            L24:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.Span.findFirstVisibleItemPosition():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int findFirstPartiallyVisibleItemPosition() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.recyclerview.widget.StaggeredGridLayoutManager r0 = r3.this$0
                boolean r0 = r0.mReverseLayout
                r1 = 1
                if (r0 == 0) goto L19
                java.util.ArrayList<android.view.View> r0 = r3.mViews
                int r0 = r0.size()
                int r0 = r0 - r1
                r2 = -1
                int r0 = r3.findOnePartiallyVisibleChild(r0, r2, r1)
                goto L24
            L19:
                java.util.ArrayList<android.view.View> r0 = r3.mViews
                int r0 = r0.size()
                r2 = 0
                int r0 = r3.findOnePartiallyVisibleChild(r2, r0, r1)
            L24:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.Span.findFirstPartiallyVisibleItemPosition():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int findFirstCompletelyVisibleItemPosition() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.recyclerview.widget.StaggeredGridLayoutManager r0 = r3.this$0
                boolean r0 = r0.mReverseLayout
                r1 = 1
                if (r0 == 0) goto L19
                java.util.ArrayList<android.view.View> r0 = r3.mViews
                int r0 = r0.size()
                int r0 = r0 - r1
                r2 = -1
                int r0 = r3.findOneVisibleChild(r0, r2, r1)
                goto L24
            L19:
                java.util.ArrayList<android.view.View> r0 = r3.mViews
                int r0 = r0.size()
                r2 = 0
                int r0 = r3.findOneVisibleChild(r2, r0, r1)
            L24:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.Span.findFirstCompletelyVisibleItemPosition():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int findLastVisibleItemPosition() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.recyclerview.widget.StaggeredGridLayoutManager r0 = r3.this$0
                boolean r0 = r0.mReverseLayout
                r1 = 0
                if (r0 == 0) goto L17
                java.util.ArrayList<android.view.View> r0 = r3.mViews
                int r0 = r0.size()
                int r0 = r3.findOneVisibleChild(r1, r0, r1)
                goto L24
            L17:
                java.util.ArrayList<android.view.View> r0 = r3.mViews
                int r0 = r0.size()
                int r0 = r0 + (-1)
                r2 = -1
                int r0 = r3.findOneVisibleChild(r0, r2, r1)
            L24:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.Span.findLastVisibleItemPosition():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int findLastPartiallyVisibleItemPosition() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.recyclerview.widget.StaggeredGridLayoutManager r0 = r3.this$0
                boolean r0 = r0.mReverseLayout
                r1 = 1
                if (r0 == 0) goto L18
                java.util.ArrayList<android.view.View> r0 = r3.mViews
                int r0 = r0.size()
                r2 = 0
                int r0 = r3.findOnePartiallyVisibleChild(r2, r0, r1)
                goto L24
            L18:
                java.util.ArrayList<android.view.View> r0 = r3.mViews
                int r0 = r0.size()
                int r0 = r0 - r1
                r2 = -1
                int r0 = r3.findOnePartiallyVisibleChild(r0, r2, r1)
            L24:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.Span.findLastPartiallyVisibleItemPosition():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int findLastCompletelyVisibleItemPosition() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.recyclerview.widget.StaggeredGridLayoutManager r0 = r3.this$0
                boolean r0 = r0.mReverseLayout
                r1 = 1
                if (r0 == 0) goto L18
                java.util.ArrayList<android.view.View> r0 = r3.mViews
                int r0 = r0.size()
                r2 = 0
                int r0 = r3.findOneVisibleChild(r2, r0, r1)
                goto L24
            L18:
                java.util.ArrayList<android.view.View> r0 = r3.mViews
                int r0 = r0.size()
                int r0 = r0 - r1
                r2 = -1
                int r0 = r3.findOneVisibleChild(r0, r2, r1)
            L24:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.Span.findLastCompletelyVisibleItemPosition():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        int findOnePartiallyOrCompletelyVisibleChild(int r11, int r12, boolean r13, boolean r14, boolean r15) {
            /*
                r10 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.recyclerview.widget.StaggeredGridLayoutManager r0 = r10.this$0
                androidx.recyclerview.widget.OrientationHelper r0 = r0.mPrimaryOrientation
                int r0 = r0.getStartAfterPadding()
                androidx.recyclerview.widget.StaggeredGridLayoutManager r1 = r10.this$0
                androidx.recyclerview.widget.OrientationHelper r1 = r1.mPrimaryOrientation
                int r1 = r1.getEndAfterPadding()
                r2 = -1
                r3 = 1
                if (r12 <= r11) goto L1b
                r4 = r3
                goto L1c
            L1b:
                r4 = r2
            L1c:
                if (r11 == r12) goto L72
                java.util.ArrayList<android.view.View> r5 = r10.mViews
                java.lang.Object r5 = r5.get(r11)
                android.view.View r5 = (android.view.View) r5
                androidx.recyclerview.widget.StaggeredGridLayoutManager r6 = r10.this$0
                androidx.recyclerview.widget.OrientationHelper r6 = r6.mPrimaryOrientation
                int r6 = r6.getDecoratedStart(r5)
                androidx.recyclerview.widget.StaggeredGridLayoutManager r7 = r10.this$0
                androidx.recyclerview.widget.OrientationHelper r7 = r7.mPrimaryOrientation
                int r7 = r7.getDecoratedEnd(r5)
                r8 = 0
                if (r15 == 0) goto L3c
                if (r6 > r1) goto L40
                goto L3e
            L3c:
                if (r6 >= r1) goto L40
            L3e:
                r9 = r3
                goto L41
            L40:
                r9 = r8
            L41:
                if (r15 == 0) goto L46
                if (r7 < r0) goto L49
                goto L48
            L46:
                if (r7 <= r0) goto L49
            L48:
                r8 = r3
            L49:
                if (r9 == 0) goto L70
                if (r8 == 0) goto L70
                if (r13 == 0) goto L5c
                if (r14 == 0) goto L5c
                if (r6 < r0) goto L70
                if (r7 > r1) goto L70
                androidx.recyclerview.widget.StaggeredGridLayoutManager r11 = r10.this$0
                int r11 = r11.getPosition(r5)
                return r11
            L5c:
                if (r14 == 0) goto L65
                androidx.recyclerview.widget.StaggeredGridLayoutManager r11 = r10.this$0
                int r11 = r11.getPosition(r5)
                return r11
            L65:
                if (r6 < r0) goto L69
                if (r7 <= r1) goto L70
            L69:
                androidx.recyclerview.widget.StaggeredGridLayoutManager r11 = r10.this$0
                int r11 = r11.getPosition(r5)
                return r11
            L70:
                int r11 = r11 + r4
                goto L1c
            L72:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.Span.findOnePartiallyOrCompletelyVisibleChild(int, int, boolean, boolean, boolean):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        int findOneVisibleChild(int r7, int r8, boolean r9) {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r4 = 1
                r5 = 0
                r0 = r6
                r1 = r7
                r2 = r8
                r3 = r9
                int r7 = r0.findOnePartiallyOrCompletelyVisibleChild(r1, r2, r3, r4, r5)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.Span.findOneVisibleChild(int, int, boolean):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        int findOnePartiallyVisibleChild(int r7, int r8, boolean r9) {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r3 = 0
                r4 = 0
                r0 = r6
                r1 = r7
                r2 = r8
                r5 = r9
                int r7 = r0.findOnePartiallyOrCompletelyVisibleChild(r1, r2, r3, r4, r5)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.Span.findOnePartiallyVisibleChild(int, int, boolean):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public android.view.View getFocusableViewAfter(int r5, int r6) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = -1
                r1 = 0
                if (r6 != r0) goto L41
                java.util.ArrayList<android.view.View> r6 = r4.mViews
                int r6 = r6.size()
                r0 = 0
            L10:
                if (r0 >= r6) goto L7a
                java.util.ArrayList<android.view.View> r2 = r4.mViews
                java.lang.Object r2 = r2.get(r0)
                android.view.View r2 = (android.view.View) r2
                androidx.recyclerview.widget.StaggeredGridLayoutManager r3 = r4.this$0
                boolean r3 = r3.mReverseLayout
                if (r3 == 0) goto L28
                androidx.recyclerview.widget.StaggeredGridLayoutManager r3 = r4.this$0
                int r3 = r3.getPosition(r2)
                if (r3 <= r5) goto L7a
            L28:
                androidx.recyclerview.widget.StaggeredGridLayoutManager r3 = r4.this$0
                boolean r3 = r3.mReverseLayout
                if (r3 != 0) goto L37
                androidx.recyclerview.widget.StaggeredGridLayoutManager r3 = r4.this$0
                int r3 = r3.getPosition(r2)
                if (r3 < r5) goto L37
                goto L7a
            L37:
                boolean r3 = r2.hasFocusable()
                if (r3 == 0) goto L7a
                int r0 = r0 + 1
                r1 = r2
                goto L10
            L41:
                java.util.ArrayList<android.view.View> r6 = r4.mViews
                int r6 = r6.size()
                int r6 = r6 + (-1)
            L49:
                if (r6 < 0) goto L7a
                java.util.ArrayList<android.view.View> r0 = r4.mViews
                java.lang.Object r0 = r0.get(r6)
                android.view.View r0 = (android.view.View) r0
                androidx.recyclerview.widget.StaggeredGridLayoutManager r2 = r4.this$0
                boolean r2 = r2.mReverseLayout
                if (r2 == 0) goto L61
                androidx.recyclerview.widget.StaggeredGridLayoutManager r2 = r4.this$0
                int r2 = r2.getPosition(r0)
                if (r2 >= r5) goto L7a
            L61:
                androidx.recyclerview.widget.StaggeredGridLayoutManager r2 = r4.this$0
                boolean r2 = r2.mReverseLayout
                if (r2 != 0) goto L70
                androidx.recyclerview.widget.StaggeredGridLayoutManager r2 = r4.this$0
                int r2 = r2.getPosition(r0)
                if (r2 > r5) goto L70
                goto L7a
            L70:
                boolean r2 = r0.hasFocusable()
                if (r2 == 0) goto L7a
                int r6 = r6 + (-1)
                r1 = r0
                goto L49
            L7a:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.Span.getFocusableViewAfter(int, int):android.view.View");
        }
    }

    static class LazySpanLookup {
        private static final int MIN_SIZE = 10;
        int[] mData;
        List<FullSpanItem> mFullSpanItems;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        LazySpanLookup() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        int forceInvalidateAfter(int r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> r0 = r2.mFullSpanItems
                if (r0 == 0) goto L25
                int r0 = r0.size()
                int r0 = r0 + (-1)
            Lf:
                if (r0 < 0) goto L25
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> r1 = r2.mFullSpanItems
                java.lang.Object r1 = r1.get(r0)
                androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem r1 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem) r1
                int r1 = r1.mPosition
                if (r1 < r3) goto L22
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> r1 = r2.mFullSpanItems
                r1.remove(r0)
            L22:
                int r0 = r0 + (-1)
                goto Lf
            L25:
                int r3 = r2.invalidateAfter(r3)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.forceInvalidateAfter(int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        int invalidateAfter(int r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int[] r0 = r3.mData
                r1 = -1
                if (r0 != 0) goto Lb
                return r1
            Lb:
                int r0 = r0.length
                if (r4 < r0) goto Lf
                return r1
            Lf:
                int r0 = r3.invalidateFullSpansAfter(r4)
                if (r0 != r1) goto L1f
                int[] r0 = r3.mData
                int r2 = r0.length
                java.util.Arrays.fill(r0, r4, r2, r1)
                int[] r4 = r3.mData
                int r4 = r4.length
                return r4
            L1f:
                int[] r2 = r3.mData
                int r0 = r0 + 1
                java.util.Arrays.fill(r2, r4, r0, r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.invalidateAfter(int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        int getSpan(int r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int[] r0 = r2.mData
                if (r0 == 0) goto L10
                int r1 = r0.length
                if (r3 < r1) goto Ld
                goto L10
            Ld:
                r3 = r0[r3]
                return r3
            L10:
                r3 = -1
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.getSpan(int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void setSpan(int r2, androidx.recyclerview.widget.StaggeredGridLayoutManager.Span r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.ensureSize(r2)
                int[] r0 = r1.mData
                int r3 = r3.mIndex
                r0[r2] = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.setSpan(int, androidx.recyclerview.widget.StaggeredGridLayoutManager$Span):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        int sizeForPosition(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int[] r0 = r1.mData
                int r0 = r0.length
            L8:
                if (r0 > r2) goto Ld
                int r0 = r0 * 2
                goto L8
            Ld:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.sizeForPosition(int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void ensureSize(int r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int[] r0 = r4.mData
                r1 = -1
                if (r0 != 0) goto L1a
                r0 = 10
                int r5 = java.lang.Math.max(r5, r0)
                int r5 = r5 + 1
                int[] r5 = new int[r5]
                r4.mData = r5
                java.util.Arrays.fill(r5, r1)
                goto L31
            L1a:
                int r2 = r0.length
                if (r5 < r2) goto L31
                int r5 = r4.sizeForPosition(r5)
                int[] r5 = new int[r5]
                r4.mData = r5
                int r2 = r0.length
                r3 = 0
                java.lang.System.arraycopy(r0, r3, r5, r3, r2)
                int[] r5 = r4.mData
                int r0 = r0.length
                int r2 = r5.length
                java.util.Arrays.fill(r5, r0, r2, r1)
            L31:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.ensureSize(int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void clear() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int[] r0 = r2.mData
                if (r0 == 0) goto Ld
                r1 = -1
                java.util.Arrays.fill(r0, r1)
            Ld:
                r0 = 0
                r2.mFullSpanItems = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.clear():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void offsetForRemoval(int r5, int r6) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int[] r0 = r4.mData
                if (r0 == 0) goto L26
                int r0 = r0.length
                if (r5 < r0) goto Ld
                goto L26
            Ld:
                int r0 = r5 + r6
                r4.ensureSize(r0)
                int[] r1 = r4.mData
                int r2 = r1.length
                int r2 = r2 - r5
                int r2 = r2 - r6
                java.lang.System.arraycopy(r1, r0, r1, r5, r2)
                int[] r0 = r4.mData
                int r1 = r0.length
                int r1 = r1 - r6
                int r2 = r0.length
                r3 = -1
                java.util.Arrays.fill(r0, r1, r2, r3)
                r4.offsetFullSpansForRemoval(r5, r6)
            L26:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.offsetForRemoval(int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void offsetFullSpansForRemoval(int r5, int r6) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> r0 = r4.mFullSpanItems
                if (r0 != 0) goto La
                return
            La:
                int r1 = r5 + r6
                int r0 = r0.size()
                int r0 = r0 + (-1)
            L12:
                if (r0 < 0) goto L33
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> r2 = r4.mFullSpanItems
                java.lang.Object r2 = r2.get(r0)
                androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem r2 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem) r2
                int r3 = r2.mPosition
                if (r3 >= r5) goto L21
                goto L30
            L21:
                int r3 = r2.mPosition
                if (r3 >= r1) goto L2b
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> r2 = r4.mFullSpanItems
                r2.remove(r0)
                goto L30
            L2b:
                int r3 = r2.mPosition
                int r3 = r3 - r6
                r2.mPosition = r3
            L30:
                int r0 = r0 + (-1)
                goto L12
            L33:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.offsetFullSpansForRemoval(int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void offsetForAddition(int r4, int r5) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int[] r0 = r3.mData
                if (r0 == 0) goto L23
                int r0 = r0.length
                if (r4 < r0) goto Ld
                goto L23
            Ld:
                int r0 = r4 + r5
                r3.ensureSize(r0)
                int[] r1 = r3.mData
                int r2 = r1.length
                int r2 = r2 - r4
                int r2 = r2 - r5
                java.lang.System.arraycopy(r1, r4, r1, r0, r2)
                int[] r1 = r3.mData
                r2 = -1
                java.util.Arrays.fill(r1, r4, r0, r2)
                r3.offsetFullSpansForAddition(r4, r5)
            L23:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.offsetForAddition(int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void offsetFullSpansForAddition(int r4, int r5) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> r0 = r3.mFullSpanItems
                if (r0 != 0) goto La
                return
            La:
                int r0 = r0.size()
                int r0 = r0 + (-1)
            L10:
                if (r0 < 0) goto L27
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> r1 = r3.mFullSpanItems
                java.lang.Object r1 = r1.get(r0)
                androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem r1 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem) r1
                int r2 = r1.mPosition
                if (r2 >= r4) goto L1f
                goto L24
            L1f:
                int r2 = r1.mPosition
                int r2 = r2 + r5
                r1.mPosition = r2
            L24:
                int r0 = r0 + (-1)
                goto L10
            L27:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.offsetFullSpansForAddition(int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private int invalidateFullSpansAfter(int r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> r0 = r4.mFullSpanItems
                r1 = -1
                if (r0 != 0) goto Lb
                return r1
            Lb:
                androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem r0 = r4.getFullSpanItem(r5)
                if (r0 == 0) goto L16
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> r2 = r4.mFullSpanItems
                r2.remove(r0)
            L16:
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> r0 = r4.mFullSpanItems
                int r0 = r0.size()
                r2 = 0
            L1d:
                if (r2 >= r0) goto L2f
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> r3 = r4.mFullSpanItems
                java.lang.Object r3 = r3.get(r2)
                androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem r3 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem) r3
                int r3 = r3.mPosition
                if (r3 < r5) goto L2c
                goto L30
            L2c:
                int r2 = r2 + 1
                goto L1d
            L2f:
                r2 = r1
            L30:
                if (r2 == r1) goto L42
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> r5 = r4.mFullSpanItems
                java.lang.Object r5 = r5.get(r2)
                androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem r5 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem) r5
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> r0 = r4.mFullSpanItems
                r0.remove(r2)
                int r5 = r5.mPosition
                return r5
            L42:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.invalidateFullSpansAfter(int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void addFullSpanItem(androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem r6) {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> r0 = r5.mFullSpanItems
                if (r0 != 0) goto L10
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r5.mFullSpanItems = r0
            L10:
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> r0 = r5.mFullSpanItems
                int r0 = r0.size()
                r1 = 0
            L17:
                if (r1 >= r0) goto L3b
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> r2 = r5.mFullSpanItems
                java.lang.Object r2 = r2.get(r1)
                androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem r2 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem) r2
                int r3 = r2.mPosition
                int r4 = r6.mPosition
                if (r3 != r4) goto L2c
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> r3 = r5.mFullSpanItems
                r3.remove(r1)
            L2c:
                int r2 = r2.mPosition
                int r3 = r6.mPosition
                if (r2 < r3) goto L38
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> r0 = r5.mFullSpanItems
                r0.add(r1, r6)
                return
            L38:
                int r1 = r1 + 1
                goto L17
            L3b:
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> r0 = r5.mFullSpanItems
                r0.add(r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.addFullSpanItem(androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem getFullSpanItem(int r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> r0 = r4.mFullSpanItems
                r1 = 0
                if (r0 != 0) goto Lb
                return r1
            Lb:
                int r0 = r0.size()
                int r0 = r0 + (-1)
            L11:
                if (r0 < 0) goto L23
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> r2 = r4.mFullSpanItems
                java.lang.Object r2 = r2.get(r0)
                androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem r2 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem) r2
                int r3 = r2.mPosition
                if (r3 != r5) goto L20
                return r2
            L20:
                int r0 = r0 + (-1)
                goto L11
            L23:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.getFullSpanItem(int):androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem getFirstFullSpanItemInRange(int r6, int r7, int r8, boolean r9) {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> r0 = r5.mFullSpanItems
                r1 = 0
                if (r0 != 0) goto Lb
                return r1
            Lb:
                int r0 = r0.size()
                r2 = 0
            L10:
                if (r2 >= r0) goto L33
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> r3 = r5.mFullSpanItems
                java.lang.Object r3 = r3.get(r2)
                androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem r3 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem) r3
                int r4 = r3.mPosition
                if (r4 < r7) goto L1f
                return r1
            L1f:
                int r4 = r3.mPosition
                if (r4 < r6) goto L30
                if (r8 == 0) goto L2f
                int r4 = r3.mGapDir
                if (r4 == r8) goto L2f
                if (r9 == 0) goto L30
                boolean r4 = r3.mHasUnwantedGapAfter
                if (r4 == 0) goto L30
            L2f:
                return r3
            L30:
                int r2 = r2 + 1
                goto L10
            L33:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.getFirstFullSpanItemInRange(int, int, int, boolean):androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem");
        }

        static class FullSpanItem implements Parcelable {
            public static final Parcelable.Creator<FullSpanItem> CREATOR;
            int mGapDir;
            int[] mGapPerSpan;
            boolean mHasUnwantedGapAfter;
            int mPosition;

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            @Override // android.os.Parcelable
            public int describeContents() {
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
                throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem.describeContents():int");
            }

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            FullSpanItem(android.os.Parcel r3) {
                /*
                    r2 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    r2.<init>()
                    int r0 = r3.readInt()
                    r2.mPosition = r0
                    int r0 = r3.readInt()
                    r2.mGapDir = r0
                    int r0 = r3.readInt()
                    r1 = 1
                    if (r0 != r1) goto L1c
                    goto L1d
                L1c:
                    r1 = 0
                L1d:
                    r2.mHasUnwantedGapAfter = r1
                    int r0 = r3.readInt()
                    if (r0 <= 0) goto L2c
                    int[] r0 = new int[r0]
                    r2.mGapPerSpan = r0
                    r3.readIntArray(r0)
                L2c:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem.<init>(android.os.Parcel):void");
            }

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            FullSpanItem() {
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
                throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem.<init>():void");
            }

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            int getGapForSpan(int r2) {
                /*
                    r1 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    int[] r0 = r1.mGapPerSpan
                    if (r0 != 0) goto Lb
                    r2 = 0
                    goto Ld
                Lb:
                    r2 = r0[r2]
                Ld:
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem.getGapForSpan(int):int");
            }

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            @Override // android.os.Parcelable
            public void writeToParcel(android.os.Parcel r2, int r3) {
                /*
                    r1 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    int r3 = r1.mPosition
                    r2.writeInt(r3)
                    int r3 = r1.mGapDir
                    r2.writeInt(r3)
                    boolean r3 = r1.mHasUnwantedGapAfter
                    r2.writeInt(r3)
                    int[] r3 = r1.mGapPerSpan
                    if (r3 == 0) goto L25
                    int r0 = r3.length
                    if (r0 <= 0) goto L25
                    int r3 = r3.length
                    r2.writeInt(r3)
                    int[] r3 = r1.mGapPerSpan
                    r2.writeIntArray(r3)
                    goto L29
                L25:
                    r3 = 0
                    r2.writeInt(r3)
                L29:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem.writeToParcel(android.os.Parcel, int):void");
            }

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            public java.lang.String toString() {
                /*
                    r2 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "FullSpanItem{mPosition="
                    r0.<init>(r1)
                    int r1 = r2.mPosition
                    java.lang.StringBuilder r0 = r0.append(r1)
                    java.lang.String r1 = ", mGapDir="
                    java.lang.StringBuilder r0 = r0.append(r1)
                    int r1 = r2.mGapDir
                    java.lang.StringBuilder r0 = r0.append(r1)
                    java.lang.String r1 = ", mHasUnwantedGapAfter="
                    java.lang.StringBuilder r0 = r0.append(r1)
                    boolean r1 = r2.mHasUnwantedGapAfter
                    java.lang.StringBuilder r0 = r0.append(r1)
                    java.lang.String r1 = ", mGapPerSpan="
                    java.lang.StringBuilder r0 = r0.append(r1)
                    int[] r1 = r2.mGapPerSpan
                    java.lang.String r1 = java.util.Arrays.toString(r1)
                    java.lang.StringBuilder r0 = r0.append(r1)
                    r1 = 125(0x7d, float:1.75E-43)
                    java.lang.StringBuilder r0 = r0.append(r1)
                    java.lang.String r0 = r0.toString()
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem.toString():java.lang.String");
            }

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
                    androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem$1 r0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem$1
                    r0.<init>()
                    androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem.CREATOR = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem.<clinit>():void");
            }
        }
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR;
        boolean mAnchorLayoutFromEnd;
        int mAnchorPosition;
        List<LazySpanLookup.FullSpanItem> mFullSpanItems;
        boolean mLastLayoutRTL;
        boolean mReverseLayout;
        int[] mSpanLookup;
        int mSpanLookupSize;
        int[] mSpanOffsets;
        int mSpanOffsetsSize;
        int mVisibleAnchorPosition;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.os.Parcelable
        public int describeContents() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.SavedState.describeContents():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public SavedState() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.SavedState.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        SavedState(android.os.Parcel r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r3.<init>()
                int r0 = r4.readInt()
                r3.mAnchorPosition = r0
                int r0 = r4.readInt()
                r3.mVisibleAnchorPosition = r0
                int r0 = r4.readInt()
                r3.mSpanOffsetsSize = r0
                if (r0 <= 0) goto L23
                int[] r0 = new int[r0]
                r3.mSpanOffsets = r0
                r4.readIntArray(r0)
            L23:
                int r0 = r4.readInt()
                r3.mSpanLookupSize = r0
                if (r0 <= 0) goto L32
                int[] r0 = new int[r0]
                r3.mSpanLookup = r0
                r4.readIntArray(r0)
            L32:
                int r0 = r4.readInt()
                r1 = 0
                r2 = 1
                if (r0 != r2) goto L3c
                r0 = r2
                goto L3d
            L3c:
                r0 = r1
            L3d:
                r3.mReverseLayout = r0
                int r0 = r4.readInt()
                if (r0 != r2) goto L47
                r0 = r2
                goto L48
            L47:
                r0 = r1
            L48:
                r3.mAnchorLayoutFromEnd = r0
                int r0 = r4.readInt()
                if (r0 != r2) goto L51
                r1 = r2
            L51:
                r3.mLastLayoutRTL = r1
                java.lang.Class<androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> r0 = androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem.class
                java.lang.ClassLoader r0 = r0.getClassLoader()
                java.util.ArrayList r4 = r4.readArrayList(r0)
                r3.mFullSpanItems = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.SavedState.<init>(android.os.Parcel):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public SavedState(androidx.recyclerview.widget.StaggeredGridLayoutManager.SavedState r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                int r0 = r2.mSpanOffsetsSize
                r1.mSpanOffsetsSize = r0
                int r0 = r2.mAnchorPosition
                r1.mAnchorPosition = r0
                int r0 = r2.mVisibleAnchorPosition
                r1.mVisibleAnchorPosition = r0
                int[] r0 = r2.mSpanOffsets
                r1.mSpanOffsets = r0
                int r0 = r2.mSpanLookupSize
                r1.mSpanLookupSize = r0
                int[] r0 = r2.mSpanLookup
                r1.mSpanLookup = r0
                boolean r0 = r2.mReverseLayout
                r1.mReverseLayout = r0
                boolean r0 = r2.mAnchorLayoutFromEnd
                r1.mAnchorLayoutFromEnd = r0
                boolean r0 = r2.mLastLayoutRTL
                r1.mLastLayoutRTL = r0
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> r2 = r2.mFullSpanItems
                r1.mFullSpanItems = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.SavedState.<init>(androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void invalidateSpanInfo() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                r2.mSpanOffsets = r0
                r1 = 0
                r2.mSpanOffsetsSize = r1
                r2.mSpanLookupSize = r1
                r2.mSpanLookup = r0
                r2.mFullSpanItems = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.SavedState.invalidateSpanInfo():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void invalidateAnchorPositionInfo() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                r1.mSpanOffsets = r0
                r0 = 0
                r1.mSpanOffsetsSize = r0
                r0 = -1
                r1.mAnchorPosition = r0
                r1.mVisibleAnchorPosition = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.SavedState.invalidateAnchorPositionInfo():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.os.Parcelable
        public void writeToParcel(android.os.Parcel r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r3 = r1.mAnchorPosition
                r2.writeInt(r3)
                int r3 = r1.mVisibleAnchorPosition
                r2.writeInt(r3)
                int r3 = r1.mSpanOffsetsSize
                r2.writeInt(r3)
                int r3 = r1.mSpanOffsetsSize
                if (r3 <= 0) goto L1d
                int[] r3 = r1.mSpanOffsets
                r2.writeIntArray(r3)
            L1d:
                int r3 = r1.mSpanLookupSize
                r2.writeInt(r3)
                int r3 = r1.mSpanLookupSize
                if (r3 <= 0) goto L2b
                int[] r3 = r1.mSpanLookup
                r2.writeIntArray(r3)
            L2b:
                boolean r3 = r1.mReverseLayout
                r2.writeInt(r3)
                boolean r3 = r1.mAnchorLayoutFromEnd
                r2.writeInt(r3)
                boolean r3 = r1.mLastLayoutRTL
                r2.writeInt(r3)
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> r3 = r1.mFullSpanItems
                r2.writeList(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.SavedState.writeToParcel(android.os.Parcel, int):void");
        }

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
                androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState$1 r0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState$1
                r0.<init>()
                androidx.recyclerview.widget.StaggeredGridLayoutManager.SavedState.CREATOR = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.SavedState.<clinit>():void");
        }
    }

    class AnchorInfo {
        boolean mInvalidateOffsets;
        boolean mLayoutFromEnd;
        int mOffset;
        int mPosition;
        int[] mSpanReferenceLines;
        boolean mValid;
        final /* synthetic */ StaggeredGridLayoutManager this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        AnchorInfo(androidx.recyclerview.widget.StaggeredGridLayoutManager r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.this$0 = r2
                r1.<init>()
                r1.reset()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.AnchorInfo.<init>(androidx.recyclerview.widget.StaggeredGridLayoutManager):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void reset() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = -1
                r2.mPosition = r0
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r2.mOffset = r1
                r1 = 0
                r2.mLayoutFromEnd = r1
                r2.mInvalidateOffsets = r1
                r2.mValid = r1
                int[] r1 = r2.mSpanReferenceLines
                if (r1 == 0) goto L1a
                java.util.Arrays.fill(r1, r0)
            L1a:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.AnchorInfo.reset():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void saveSpanReferenceLines(androidx.recyclerview.widget.StaggeredGridLayoutManager.Span[] r6) {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r6.length
                int[] r1 = r5.mSpanReferenceLines
                if (r1 == 0) goto Ld
                int r1 = r1.length
                if (r1 >= r0) goto L16
            Ld:
                androidx.recyclerview.widget.StaggeredGridLayoutManager r1 = r5.this$0
                androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r1 = r1.mSpans
                int r1 = r1.length
                int[] r1 = new int[r1]
                r5.mSpanReferenceLines = r1
            L16:
                r1 = 0
            L17:
                if (r1 >= r0) goto L28
                int[] r2 = r5.mSpanReferenceLines
                r3 = r6[r1]
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                int r3 = r3.getStartLine(r4)
                r2[r1] = r3
                int r1 = r1 + 1
                goto L17
            L28:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.AnchorInfo.saveSpanReferenceLines(androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void assignCoordinateFromPadding() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r1.mLayoutFromEnd
                if (r0 == 0) goto L12
                androidx.recyclerview.widget.StaggeredGridLayoutManager r0 = r1.this$0
                androidx.recyclerview.widget.OrientationHelper r0 = r0.mPrimaryOrientation
                int r0 = r0.getEndAfterPadding()
                goto L1a
            L12:
                androidx.recyclerview.widget.StaggeredGridLayoutManager r0 = r1.this$0
                androidx.recyclerview.widget.OrientationHelper r0 = r0.mPrimaryOrientation
                int r0 = r0.getStartAfterPadding()
            L1a:
                r1.mOffset = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.AnchorInfo.assignCoordinateFromPadding():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void assignCoordinateFromPadding(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r1.mLayoutFromEnd
                if (r0 == 0) goto L15
                androidx.recyclerview.widget.StaggeredGridLayoutManager r0 = r1.this$0
                androidx.recyclerview.widget.OrientationHelper r0 = r0.mPrimaryOrientation
                int r0 = r0.getEndAfterPadding()
                int r0 = r0 - r2
                r1.mOffset = r0
                goto L20
            L15:
                androidx.recyclerview.widget.StaggeredGridLayoutManager r0 = r1.this$0
                androidx.recyclerview.widget.OrientationHelper r0 = r0.mPrimaryOrientation
                int r0 = r0.getStartAfterPadding()
                int r0 = r0 + r2
                r1.mOffset = r0
            L20:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.AnchorInfo.assignCoordinateFromPadding(int):void");
        }
    }
}
