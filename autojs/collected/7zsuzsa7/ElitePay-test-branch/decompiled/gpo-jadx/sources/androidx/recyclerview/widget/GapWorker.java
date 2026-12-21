package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
final class GapWorker implements Runnable {
    static final ThreadLocal<GapWorker> sGapWorker;
    static Comparator<Task> sTaskComparator;
    long mFrameIntervalNs;
    long mPostTimeNs;
    ArrayList<RecyclerView> mRecyclerViews;
    private ArrayList<Task> mTasks;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    GapWorker() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.mRecyclerViews = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.mTasks = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GapWorker.<init>():void");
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
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            androidx.recyclerview.widget.GapWorker.sGapWorker = r0
            androidx.recyclerview.widget.GapWorker$1 r0 = new androidx.recyclerview.widget.GapWorker$1
            r0.<init>()
            androidx.recyclerview.widget.GapWorker.sTaskComparator = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GapWorker.<clinit>():void");
    }

    static class Task {
        public int distanceToItem;
        public boolean immediate;
        public int position;
        public RecyclerView view;
        public int viewVelocity;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Task() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GapWorker.Task.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void clear() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                r2.immediate = r0
                r2.viewVelocity = r0
                r2.distanceToItem = r0
                r1 = 0
                r2.view = r1
                r2.position = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GapWorker.Task.clear():void");
        }
    }

    static class LayoutPrefetchRegistryImpl implements RecyclerView.LayoutManager.LayoutPrefetchRegistry {
        int mCount;
        int[] mPrefetchArray;
        int mPrefetchDx;
        int mPrefetchDy;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        LayoutPrefetchRegistryImpl() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GapWorker.LayoutPrefetchRegistryImpl.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void setPrefetchVector(int r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.mPrefetchDx = r2
                r1.mPrefetchDy = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GapWorker.LayoutPrefetchRegistryImpl.setPrefetchVector(int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void collectPrefetchPositionsFromView(androidx.recyclerview.widget.RecyclerView r5, boolean r6) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                r4.mCount = r0
                int[] r0 = r4.mPrefetchArray
                if (r0 == 0) goto L10
                r1 = -1
                java.util.Arrays.fill(r0, r1)
            L10:
                androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r5.mLayout
                androidx.recyclerview.widget.RecyclerView$Adapter r1 = r5.mAdapter
                if (r1 == 0) goto L52
                if (r0 == 0) goto L52
                boolean r1 = r0.isItemPrefetchEnabled()
                if (r1 == 0) goto L52
                if (r6 == 0) goto L32
                androidx.recyclerview.widget.AdapterHelper r1 = r5.mAdapterHelper
                boolean r1 = r1.hasPendingUpdates()
                if (r1 != 0) goto L41
                androidx.recyclerview.widget.RecyclerView$Adapter r1 = r5.mAdapter
                int r1 = r1.getItemCount()
                r0.collectInitialPrefetchPositions(r1, r4)
                goto L41
            L32:
                boolean r1 = r5.hasPendingAdapterUpdates()
                if (r1 != 0) goto L41
                int r1 = r4.mPrefetchDx
                int r2 = r4.mPrefetchDy
                androidx.recyclerview.widget.RecyclerView$State r3 = r5.mState
                r0.collectAdjacentPrefetchPositions(r1, r2, r3, r4)
            L41:
                int r1 = r4.mCount
                int r2 = r0.mPrefetchMaxCountObserved
                if (r1 <= r2) goto L52
                int r1 = r4.mCount
                r0.mPrefetchMaxCountObserved = r1
                r0.mPrefetchMaxObservedInInitialPrefetch = r6
                androidx.recyclerview.widget.RecyclerView$Recycler r5 = r5.mRecycler
                r5.updateViewCacheSize()
            L52:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GapWorker.LayoutPrefetchRegistryImpl.collectPrefetchPositionsFromView(androidx.recyclerview.widget.RecyclerView, boolean):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager.LayoutPrefetchRegistry
        public void addPosition(int r6, int r7) {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r6 < 0) goto L3f
                if (r7 < 0) goto L37
                int r0 = r5.mCount
                int r1 = r0 * 2
                int[] r2 = r5.mPrefetchArray
                r3 = 4
                if (r2 != 0) goto L1b
                int[] r0 = new int[r3]
                r5.mPrefetchArray = r0
                r2 = -1
                java.util.Arrays.fill(r0, r2)
                goto L28
            L1b:
                int r4 = r2.length
                if (r1 < r4) goto L28
                int r0 = r0 * r3
                int[] r0 = new int[r0]
                r5.mPrefetchArray = r0
                int r3 = r2.length
                r4 = 0
                java.lang.System.arraycopy(r2, r4, r0, r4, r3)
            L28:
                int[] r0 = r5.mPrefetchArray
                r0[r1] = r6
                int r1 = r1 + 1
                r0[r1] = r7
                int r6 = r5.mCount
                int r6 = r6 + 1
                r5.mCount = r6
                return
            L37:
                java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
                java.lang.String r7 = "Pixel distance must be non-negative"
                r6.<init>(r7)
                throw r6
            L3f:
                java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
                java.lang.String r7 = "Layout positions must be non-negative"
                r6.<init>(r7)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GapWorker.LayoutPrefetchRegistryImpl.addPosition(int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        boolean lastPrefetchIncludedPosition(int r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int[] r0 = r4.mPrefetchArray
                r1 = 0
                if (r0 == 0) goto L1c
                int r0 = r4.mCount
                int r0 = r0 * 2
                r2 = r1
            Lf:
                if (r2 >= r0) goto L1c
                int[] r3 = r4.mPrefetchArray
                r3 = r3[r2]
                if (r3 != r5) goto L19
                r5 = 1
                return r5
            L19:
                int r2 = r2 + 2
                goto Lf
            L1c:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GapWorker.LayoutPrefetchRegistryImpl.lastPrefetchIncludedPosition(int):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void clearPrefetchPositions() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int[] r0 = r2.mPrefetchArray
                if (r0 == 0) goto Ld
                r1 = -1
                java.util.Arrays.fill(r0, r1)
            Ld:
                r0 = 0
                r2.mCount = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GapWorker.LayoutPrefetchRegistryImpl.clearPrefetchPositions():void");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void add(androidx.recyclerview.widget.RecyclerView r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView> r0 = r1.mRecyclerViews
            r0.add(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GapWorker.add(androidx.recyclerview.widget.RecyclerView):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void remove(androidx.recyclerview.widget.RecyclerView r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView> r0 = r1.mRecyclerViews
            r0.remove(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GapWorker.remove(androidx.recyclerview.widget.RecyclerView):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void postFromTraversal(androidx.recyclerview.widget.RecyclerView r5, int r6, int r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r5.isAttachedToWindow()
            if (r0 == 0) goto L1c
            long r0 = r4.mPostTimeNs
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L1c
            long r0 = r5.getNanoTime()
            r4.mPostTimeNs = r0
            r5.post(r4)
        L1c:
            androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl r5 = r5.mPrefetchRegistry
            r5.setPrefetchVector(r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GapWorker.postFromTraversal(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void buildTaskList() {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView> r0 = r11.mRecyclerViews
            int r0 = r0.size()
            r1 = 0
            r2 = r1
            r3 = r2
        Le:
            if (r2 >= r0) goto L2b
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView> r4 = r11.mRecyclerViews
            java.lang.Object r4 = r4.get(r2)
            androidx.recyclerview.widget.RecyclerView r4 = (androidx.recyclerview.widget.RecyclerView) r4
            int r5 = r4.getWindowVisibility()
            if (r5 != 0) goto L28
            androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl r5 = r4.mPrefetchRegistry
            r5.collectPrefetchPositionsFromView(r4, r1)
            androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl r4 = r4.mPrefetchRegistry
            int r4 = r4.mCount
            int r3 = r3 + r4
        L28:
            int r2 = r2 + 1
            goto Le
        L2b:
            java.util.ArrayList<androidx.recyclerview.widget.GapWorker$Task> r2 = r11.mTasks
            r2.ensureCapacity(r3)
            r2 = r1
            r3 = r2
        L32:
            if (r2 >= r0) goto L95
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView> r4 = r11.mRecyclerViews
            java.lang.Object r4 = r4.get(r2)
            androidx.recyclerview.widget.RecyclerView r4 = (androidx.recyclerview.widget.RecyclerView) r4
            int r5 = r4.getWindowVisibility()
            if (r5 == 0) goto L43
            goto L92
        L43:
            androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl r5 = r4.mPrefetchRegistry
            int r6 = r5.mPrefetchDx
            int r6 = java.lang.Math.abs(r6)
            int r7 = r5.mPrefetchDy
            int r7 = java.lang.Math.abs(r7)
            int r6 = r6 + r7
            r7 = r1
        L53:
            int r8 = r5.mCount
            int r8 = r8 * 2
            if (r7 >= r8) goto L92
            java.util.ArrayList<androidx.recyclerview.widget.GapWorker$Task> r8 = r11.mTasks
            int r8 = r8.size()
            if (r3 < r8) goto L6c
            androidx.recyclerview.widget.GapWorker$Task r8 = new androidx.recyclerview.widget.GapWorker$Task
            r8.<init>()
            java.util.ArrayList<androidx.recyclerview.widget.GapWorker$Task> r9 = r11.mTasks
            r9.add(r8)
            goto L74
        L6c:
            java.util.ArrayList<androidx.recyclerview.widget.GapWorker$Task> r8 = r11.mTasks
            java.lang.Object r8 = r8.get(r3)
            androidx.recyclerview.widget.GapWorker$Task r8 = (androidx.recyclerview.widget.GapWorker.Task) r8
        L74:
            int[] r9 = r5.mPrefetchArray
            int r10 = r7 + 1
            r9 = r9[r10]
            if (r9 > r6) goto L7e
            r10 = 1
            goto L7f
        L7e:
            r10 = r1
        L7f:
            r8.immediate = r10
            r8.viewVelocity = r6
            r8.distanceToItem = r9
            r8.view = r4
            int[] r9 = r5.mPrefetchArray
            r9 = r9[r7]
            r8.position = r9
            int r3 = r3 + 1
            int r7 = r7 + 2
            goto L53
        L92:
            int r2 = r2 + 1
            goto L32
        L95:
            java.util.ArrayList<androidx.recyclerview.widget.GapWorker$Task> r0 = r11.mTasks
            java.util.Comparator<androidx.recyclerview.widget.GapWorker$Task> r1 = androidx.recyclerview.widget.GapWorker.sTaskComparator
            java.util.Collections.sort(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GapWorker.buildTaskList():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static boolean isPrefetchPositionAttached(androidx.recyclerview.widget.RecyclerView r5, int r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.ChildHelper r0 = r5.mChildHelper
            int r0 = r0.getUnfilteredChildCount()
            r1 = 0
            r2 = r1
        Ld:
            if (r2 >= r0) goto L28
            androidx.recyclerview.widget.ChildHelper r3 = r5.mChildHelper
            android.view.View r3 = r3.getUnfilteredChildAt(r2)
            androidx.recyclerview.widget.RecyclerView$ViewHolder r3 = androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(r3)
            int r4 = r3.mPosition
            if (r4 != r6) goto L25
            boolean r3 = r3.isInvalid()
            if (r3 != 0) goto L25
            r5 = 1
            return r5
        L25:
            int r2 = r2 + 1
            goto Ld
        L28:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GapWorker.isPrefetchPositionAttached(androidx.recyclerview.widget.RecyclerView, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private androidx.recyclerview.widget.RecyclerView.ViewHolder prefetchPositionWithDeadline(androidx.recyclerview.widget.RecyclerView r3, int r4, long r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = isPrefetchPositionAttached(r3, r4)
            if (r0 == 0) goto Ld
            r3 = 0
            return r3
        Ld:
            androidx.recyclerview.widget.RecyclerView$Recycler r0 = r3.mRecycler
            r1 = 0
            r3.onEnterLayoutOrScroll()     // Catch: java.lang.Throwable -> L32
            androidx.recyclerview.widget.RecyclerView$ViewHolder r4 = r0.tryGetViewHolderForPositionByDeadline(r4, r1, r5)     // Catch: java.lang.Throwable -> L32
            if (r4 == 0) goto L2e
            boolean r5 = r4.isBound()     // Catch: java.lang.Throwable -> L32
            if (r5 == 0) goto L2b
            boolean r5 = r4.isInvalid()     // Catch: java.lang.Throwable -> L32
            if (r5 != 0) goto L2b
            android.view.View r5 = r4.itemView     // Catch: java.lang.Throwable -> L32
            r0.recycleView(r5)     // Catch: java.lang.Throwable -> L32
            goto L2e
        L2b:
            r0.addViewHolderToRecycledViewPool(r4, r1)     // Catch: java.lang.Throwable -> L32
        L2e:
            r3.onExitLayoutOrScroll(r1)
            return r4
        L32:
            r4 = move-exception
            r3.onExitLayoutOrScroll(r1)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GapWorker.prefetchPositionWithDeadline(androidx.recyclerview.widget.RecyclerView, int, long):androidx.recyclerview.widget.RecyclerView$ViewHolder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void prefetchInnerRecyclerViewWithDeadline(androidx.recyclerview.widget.RecyclerView r4, long r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 != 0) goto L8
            return
        L8:
            boolean r0 = r4.mDataSetHasChangedAfterLayout
            if (r0 == 0) goto L17
            androidx.recyclerview.widget.ChildHelper r0 = r4.mChildHelper
            int r0 = r0.getUnfilteredChildCount()
            if (r0 == 0) goto L17
            r4.removeAndRecycleViews()
        L17:
            androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl r0 = r4.mPrefetchRegistry
            r1 = 1
            r0.collectPrefetchPositionsFromView(r4, r1)
            int r1 = r0.mCount
            if (r1 == 0) goto L47
            java.lang.String r1 = "RV Nested Prefetch"
            androidx.core.os.TraceCompat.beginSection(r1)     // Catch: java.lang.Throwable -> L42
            androidx.recyclerview.widget.RecyclerView$State r1 = r4.mState     // Catch: java.lang.Throwable -> L42
            androidx.recyclerview.widget.RecyclerView$Adapter r2 = r4.mAdapter     // Catch: java.lang.Throwable -> L42
            r1.prepareForNestedPrefetch(r2)     // Catch: java.lang.Throwable -> L42
            r1 = 0
        L2e:
            int r2 = r0.mCount     // Catch: java.lang.Throwable -> L42
            int r2 = r2 * 2
            if (r1 >= r2) goto L3e
            int[] r2 = r0.mPrefetchArray     // Catch: java.lang.Throwable -> L42
            r2 = r2[r1]     // Catch: java.lang.Throwable -> L42
            r3.prefetchPositionWithDeadline(r4, r2, r5)     // Catch: java.lang.Throwable -> L42
            int r1 = r1 + 2
            goto L2e
        L3e:
            androidx.core.os.TraceCompat.endSection()
            goto L47
        L42:
            r4 = move-exception
            androidx.core.os.TraceCompat.endSection()
            throw r4
        L47:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GapWorker.prefetchInnerRecyclerViewWithDeadline(androidx.recyclerview.widget.RecyclerView, long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void flushTaskWithDeadline(androidx.recyclerview.widget.GapWorker.Task r4, long r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.immediate
            if (r0 == 0) goto Lf
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            goto L10
        Lf:
            r0 = r5
        L10:
            androidx.recyclerview.widget.RecyclerView r2 = r4.view
            int r4 = r4.position
            androidx.recyclerview.widget.RecyclerView$ViewHolder r4 = r3.prefetchPositionWithDeadline(r2, r4, r0)
            if (r4 == 0) goto L35
            java.lang.ref.WeakReference<androidx.recyclerview.widget.RecyclerView> r0 = r4.mNestedRecyclerView
            if (r0 == 0) goto L35
            boolean r0 = r4.isBound()
            if (r0 == 0) goto L35
            boolean r0 = r4.isInvalid()
            if (r0 != 0) goto L35
            java.lang.ref.WeakReference<androidx.recyclerview.widget.RecyclerView> r4 = r4.mNestedRecyclerView
            java.lang.Object r4 = r4.get()
            androidx.recyclerview.widget.RecyclerView r4 = (androidx.recyclerview.widget.RecyclerView) r4
            r3.prefetchInnerRecyclerViewWithDeadline(r4, r5)
        L35:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GapWorker.flushTaskWithDeadline(androidx.recyclerview.widget.GapWorker$Task, long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void flushTasksWithDeadline(long r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            java.util.ArrayList<androidx.recyclerview.widget.GapWorker$Task> r1 = r3.mTasks
            int r1 = r1.size()
            if (r0 >= r1) goto L24
            java.util.ArrayList<androidx.recyclerview.widget.GapWorker$Task> r1 = r3.mTasks
            java.lang.Object r1 = r1.get(r0)
            androidx.recyclerview.widget.GapWorker$Task r1 = (androidx.recyclerview.widget.GapWorker.Task) r1
            androidx.recyclerview.widget.RecyclerView r2 = r1.view
            if (r2 != 0) goto L1b
            goto L24
        L1b:
            r3.flushTaskWithDeadline(r1, r4)
            r1.clear()
            int r0 = r0 + 1
            goto L6
        L24:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GapWorker.flushTasksWithDeadline(long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void prefetch(long r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.buildTaskList()
            r1.flushTasksWithDeadline(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GapWorker.prefetch(long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.lang.Runnable
    public void run() {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.String r2 = "RV Prefetch"
            androidx.core.os.TraceCompat.beginSection(r2)     // Catch: java.lang.Throwable -> L54
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView> r2 = r8.mRecyclerViews     // Catch: java.lang.Throwable -> L54
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L54
            if (r2 == 0) goto L1a
        L14:
            r8.mPostTimeNs = r0
            androidx.core.os.TraceCompat.endSection()
            return
        L1a:
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView> r2 = r8.mRecyclerViews     // Catch: java.lang.Throwable -> L54
            int r2 = r2.size()     // Catch: java.lang.Throwable -> L54
            r3 = 0
            r4 = r0
        L22:
            if (r3 >= r2) goto L3d
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView> r6 = r8.mRecyclerViews     // Catch: java.lang.Throwable -> L54
            java.lang.Object r6 = r6.get(r3)     // Catch: java.lang.Throwable -> L54
            androidx.recyclerview.widget.RecyclerView r6 = (androidx.recyclerview.widget.RecyclerView) r6     // Catch: java.lang.Throwable -> L54
            int r7 = r6.getWindowVisibility()     // Catch: java.lang.Throwable -> L54
            if (r7 != 0) goto L3a
            long r6 = r6.getDrawingTime()     // Catch: java.lang.Throwable -> L54
            long r4 = java.lang.Math.max(r6, r4)     // Catch: java.lang.Throwable -> L54
        L3a:
            int r3 = r3 + 1
            goto L22
        L3d:
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 != 0) goto L42
            goto L14
        L42:
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L54
            long r2 = r2.toNanos(r4)     // Catch: java.lang.Throwable -> L54
            long r4 = r8.mFrameIntervalNs     // Catch: java.lang.Throwable -> L54
            long r2 = r2 + r4
            r8.prefetch(r2)     // Catch: java.lang.Throwable -> L54
            r8.mPostTimeNs = r0
            androidx.core.os.TraceCompat.endSection()
            return
        L54:
            r2 = move-exception
            r8.mPostTimeNs = r0
            androidx.core.os.TraceCompat.endSection()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GapWorker.run():void");
    }
}
