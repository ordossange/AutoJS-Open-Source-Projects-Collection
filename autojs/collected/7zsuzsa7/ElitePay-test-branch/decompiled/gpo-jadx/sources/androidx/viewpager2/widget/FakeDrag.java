package androidx.viewpager2.widget;

import android.view.VelocityTracker;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
final class FakeDrag {
    private int mActualDraggedDistance;
    private long mFakeDragBeginTime;
    private int mMaximumVelocity;
    private final RecyclerView mRecyclerView;
    private float mRequestedDragDistance;
    private final ScrollEventAdapter mScrollEventAdapter;
    private VelocityTracker mVelocityTracker;
    private final ViewPager2 mViewPager;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    FakeDrag(androidx.viewpager2.widget.ViewPager2 r2, androidx.viewpager2.widget.ScrollEventAdapter r3, androidx.recyclerview.widget.RecyclerView r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.mViewPager = r2
            r1.mScrollEventAdapter = r3
            r1.mRecyclerView = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager2.widget.FakeDrag.<init>(androidx.viewpager2.widget.ViewPager2, androidx.viewpager2.widget.ScrollEventAdapter, androidx.recyclerview.widget.RecyclerView):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean isFakeDragging() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.viewpager2.widget.ScrollEventAdapter r0 = r1.mScrollEventAdapter
            boolean r0 = r0.isFakeDragging()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager2.widget.FakeDrag.isFakeDragging():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean beginFakeDrag() {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.viewpager2.widget.ScrollEventAdapter r0 = r7.mScrollEventAdapter
            boolean r0 = r0.isDragging()
            r1 = 0
            if (r0 == 0) goto Lf
            return r1
        Lf:
            r7.mActualDraggedDistance = r1
            float r0 = (float) r1
            r7.mRequestedDragDistance = r0
            long r0 = android.os.SystemClock.uptimeMillis()
            r7.mFakeDragBeginTime = r0
            r7.beginFakeVelocityTracker()
            androidx.viewpager2.widget.ScrollEventAdapter r0 = r7.mScrollEventAdapter
            r0.notifyBeginFakeDrag()
            androidx.viewpager2.widget.ScrollEventAdapter r0 = r7.mScrollEventAdapter
            boolean r0 = r0.isIdle()
            if (r0 != 0) goto L2f
            androidx.recyclerview.widget.RecyclerView r0 = r7.mRecyclerView
            r0.stopScroll()
        L2f:
            long r2 = r7.mFakeDragBeginTime
            r5 = 0
            r6 = 0
            r4 = 0
            r1 = r7
            r1.addFakeMotionEvent(r2, r4, r5, r6)
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager2.widget.FakeDrag.beginFakeDrag():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean fakeDragBy(float r10) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.viewpager2.widget.ScrollEventAdapter r0 = r9.mScrollEventAdapter
            boolean r0 = r0.isFakeDragging()
            r1 = 0
            if (r0 != 0) goto Lf
            return r1
        Lf:
            float r0 = r9.mRequestedDragDistance
            float r0 = r0 - r10
            r9.mRequestedDragDistance = r0
            int r10 = r9.mActualDraggedDistance
            float r10 = (float) r10
            float r0 = r0 - r10
            int r10 = java.lang.Math.round(r0)
            int r0 = r9.mActualDraggedDistance
            int r0 = r0 + r10
            r9.mActualDraggedDistance = r0
            long r3 = android.os.SystemClock.uptimeMillis()
            androidx.viewpager2.widget.ViewPager2 r0 = r9.mViewPager
            int r0 = r0.getOrientation()
            r8 = 1
            if (r0 != 0) goto L30
            r0 = r8
            goto L31
        L30:
            r0 = r1
        L31:
            if (r0 == 0) goto L35
            r2 = r10
            goto L36
        L35:
            r2 = r1
        L36:
            if (r0 == 0) goto L39
            goto L3a
        L39:
            r1 = r10
        L3a:
            r10 = 0
            if (r0 == 0) goto L41
            float r5 = r9.mRequestedDragDistance
            r6 = r5
            goto L42
        L41:
            r6 = r10
        L42:
            if (r0 == 0) goto L45
            goto L47
        L45:
            float r10 = r9.mRequestedDragDistance
        L47:
            r7 = r10
            androidx.recyclerview.widget.RecyclerView r10 = r9.mRecyclerView
            r10.scrollBy(r2, r1)
            r5 = 2
            r2 = r9
            r2.addFakeMotionEvent(r3, r5, r6, r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager2.widget.FakeDrag.fakeDragBy(float):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean endFakeDrag() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.viewpager2.widget.ScrollEventAdapter r0 = r3.mScrollEventAdapter
            boolean r0 = r0.isFakeDragging()
            if (r0 != 0) goto Lf
            r0 = 0
            return r0
        Lf:
            androidx.viewpager2.widget.ScrollEventAdapter r0 = r3.mScrollEventAdapter
            r0.notifyEndFakeDrag()
            android.view.VelocityTracker r0 = r3.mVelocityTracker
            int r1 = r3.mMaximumVelocity
            float r1 = (float) r1
            r2 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r2, r1)
            float r1 = r0.getXVelocity()
            int r1 = (int) r1
            float r0 = r0.getYVelocity()
            int r0 = (int) r0
            androidx.recyclerview.widget.RecyclerView r2 = r3.mRecyclerView
            boolean r0 = r2.fling(r1, r0)
            if (r0 != 0) goto L35
            androidx.viewpager2.widget.ViewPager2 r0 = r3.mViewPager
            r0.snapToPage()
        L35:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager2.widget.FakeDrag.endFakeDrag():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void beginFakeVelocityTracker() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.VelocityTracker r0 = r1.mVelocityTracker
            if (r0 != 0) goto L20
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r1.mVelocityTracker = r0
            androidx.viewpager2.widget.ViewPager2 r0 = r1.mViewPager
            android.content.Context r0 = r0.getContext()
            android.view.ViewConfiguration r0 = android.view.ViewConfiguration.get(r0)
            int r0 = r0.getScaledMaximumFlingVelocity()
            r1.mMaximumVelocity = r0
            goto L23
        L20:
            r0.clear()
        L23:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager2.widget.FakeDrag.beginFakeVelocityTracker():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void addFakeMotionEvent(long r9, int r11, float r12, float r13) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = r8.mFakeDragBeginTime
            r7 = 0
            r2 = r9
            r4 = r11
            r5 = r12
            r6 = r13
            android.view.MotionEvent r9 = android.view.MotionEvent.obtain(r0, r2, r4, r5, r6, r7)
            android.view.VelocityTracker r10 = r8.mVelocityTracker
            r10.addMovement(r9)
            r9.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager2.widget.FakeDrag.addFakeMotionEvent(long, int, float, float):void");
    }
}
