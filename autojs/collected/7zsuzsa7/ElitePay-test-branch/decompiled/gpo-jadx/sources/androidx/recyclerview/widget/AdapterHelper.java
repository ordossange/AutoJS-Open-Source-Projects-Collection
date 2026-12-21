package androidx.recyclerview.widget;

import androidx.core.util.Pools;
import androidx.recyclerview.widget.OpReorderer;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class AdapterHelper implements OpReorderer.Callback {
    private static final boolean DEBUG = false;
    static final int POSITION_TYPE_INVISIBLE = 0;
    static final int POSITION_TYPE_NEW_OR_LAID_OUT = 1;
    private static final String TAG = "AHT";
    final Callback mCallback;
    final boolean mDisableRecycler;
    private int mExistingUpdateTypes;
    Runnable mOnItemProcessedCallback;
    final OpReorderer mOpReorderer;
    final ArrayList<UpdateOp> mPendingUpdates;
    final ArrayList<UpdateOp> mPostponedList;
    private Pools.Pool<UpdateOp> mUpdateOpPool;

    interface Callback {
        RecyclerView.ViewHolder findViewHolder(int i);

        void markViewHoldersUpdated(int i, int i2, Object obj);

        void offsetPositionsForAdd(int i, int i2);

        void offsetPositionsForMove(int i, int i2);

        void offsetPositionsForRemovingInvisible(int i, int i2);

        void offsetPositionsForRemovingLaidOutOrNewView(int i, int i2);

        void onDispatchFirstPass(UpdateOp updateOp);

        void onDispatchSecondPass(UpdateOp updateOp);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    AdapterHelper(androidx.recyclerview.widget.AdapterHelper.Callback r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.<init>(androidx.recyclerview.widget.AdapterHelper$Callback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    AdapterHelper(androidx.recyclerview.widget.AdapterHelper.Callback r3, boolean r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            androidx.core.util.Pools$SimplePool r0 = new androidx.core.util.Pools$SimplePool
            r1 = 30
            r0.<init>(r1)
            r2.mUpdateOpPool = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.mPendingUpdates = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.mPostponedList = r0
            r0 = 0
            r2.mExistingUpdateTypes = r0
            r2.mCallback = r3
            r2.mDisableRecycler = r4
            androidx.recyclerview.widget.OpReorderer r3 = new androidx.recyclerview.widget.OpReorderer
            r3.<init>(r2)
            r2.mOpReorderer = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.<init>(androidx.recyclerview.widget.AdapterHelper$Callback, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    androidx.recyclerview.widget.AdapterHelper addUpdateOp(androidx.recyclerview.widget.AdapterHelper.UpdateOp... r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.recyclerview.widget.AdapterHelper$UpdateOp> r0 = r1.mPendingUpdates
            java.util.Collections.addAll(r0, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.addUpdateOp(androidx.recyclerview.widget.AdapterHelper$UpdateOp[]):androidx.recyclerview.widget.AdapterHelper");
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
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.recyclerview.widget.AdapterHelper$UpdateOp> r0 = r1.mPendingUpdates
            r1.recycleUpdateOpsAndClearList(r0)
            java.util.ArrayList<androidx.recyclerview.widget.AdapterHelper$UpdateOp> r0 = r1.mPostponedList
            r1.recycleUpdateOpsAndClearList(r0)
            r0 = 0
            r1.mExistingUpdateTypes = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.reset():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void preProcess() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.OpReorderer r0 = r5.mOpReorderer
            java.util.ArrayList<androidx.recyclerview.widget.AdapterHelper$UpdateOp> r1 = r5.mPendingUpdates
            r0.reorderOps(r1)
            java.util.ArrayList<androidx.recyclerview.widget.AdapterHelper$UpdateOp> r0 = r5.mPendingUpdates
            int r0 = r0.size()
            r1 = 0
        L13:
            if (r1 >= r0) goto L46
            java.util.ArrayList<androidx.recyclerview.widget.AdapterHelper$UpdateOp> r2 = r5.mPendingUpdates
            java.lang.Object r2 = r2.get(r1)
            androidx.recyclerview.widget.AdapterHelper$UpdateOp r2 = (androidx.recyclerview.widget.AdapterHelper.UpdateOp) r2
            int r3 = r2.cmd
            r4 = 1
            if (r3 == r4) goto L39
            r4 = 2
            if (r3 == r4) goto L35
            r4 = 4
            if (r3 == r4) goto L31
            r4 = 8
            if (r3 == r4) goto L2d
            goto L3c
        L2d:
            r5.applyMove(r2)
            goto L3c
        L31:
            r5.applyUpdate(r2)
            goto L3c
        L35:
            r5.applyRemove(r2)
            goto L3c
        L39:
            r5.applyAdd(r2)
        L3c:
            java.lang.Runnable r2 = r5.mOnItemProcessedCallback
            if (r2 == 0) goto L43
            r2.run()
        L43:
            int r1 = r1 + 1
            goto L13
        L46:
            java.util.ArrayList<androidx.recyclerview.widget.AdapterHelper$UpdateOp> r0 = r5.mPendingUpdates
            r0.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.preProcess():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void consumePostponedUpdates() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.recyclerview.widget.AdapterHelper$UpdateOp> r0 = r5.mPostponedList
            int r0 = r0.size()
            r1 = 0
            r2 = r1
        Ld:
            if (r2 >= r0) goto L1f
            androidx.recyclerview.widget.AdapterHelper$Callback r3 = r5.mCallback
            java.util.ArrayList<androidx.recyclerview.widget.AdapterHelper$UpdateOp> r4 = r5.mPostponedList
            java.lang.Object r4 = r4.get(r2)
            androidx.recyclerview.widget.AdapterHelper$UpdateOp r4 = (androidx.recyclerview.widget.AdapterHelper.UpdateOp) r4
            r3.onDispatchSecondPass(r4)
            int r2 = r2 + 1
            goto Ld
        L1f:
            java.util.ArrayList<androidx.recyclerview.widget.AdapterHelper$UpdateOp> r0 = r5.mPostponedList
            r5.recycleUpdateOpsAndClearList(r0)
            r5.mExistingUpdateTypes = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.consumePostponedUpdates():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void applyMove(androidx.recyclerview.widget.AdapterHelper.UpdateOp r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.postponeAndUpdateViewHolders(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.applyMove(androidx.recyclerview.widget.AdapterHelper$UpdateOp):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void applyRemove(androidx.recyclerview.widget.AdapterHelper.UpdateOp r11) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r11.positionStart
            int r1 = r11.positionStart
            int r2 = r11.itemCount
            int r1 = r1 + r2
            int r2 = r11.positionStart
            r3 = 0
            r4 = -1
            r5 = r3
        L11:
            r6 = 0
            r7 = 2
            if (r2 >= r1) goto L4b
            androidx.recyclerview.widget.AdapterHelper$Callback r8 = r10.mCallback
            androidx.recyclerview.widget.RecyclerView$ViewHolder r8 = r8.findViewHolder(r2)
            r9 = 1
            if (r8 != 0) goto L33
            boolean r8 = r10.canFindInPreLayout(r2)
            if (r8 == 0) goto L25
            goto L33
        L25:
            if (r4 != r9) goto L30
            androidx.recyclerview.widget.AdapterHelper$UpdateOp r4 = r10.obtainUpdateOp(r7, r0, r5, r6)
            r10.postponeAndUpdateViewHolders(r4)
            r4 = r9
            goto L31
        L30:
            r4 = r3
        L31:
            r6 = r3
            goto L40
        L33:
            if (r4 != 0) goto L3e
            androidx.recyclerview.widget.AdapterHelper$UpdateOp r4 = r10.obtainUpdateOp(r7, r0, r5, r6)
            r10.dispatchAndUpdateViewHolders(r4)
            r4 = r9
            goto L3f
        L3e:
            r4 = r3
        L3f:
            r6 = r9
        L40:
            if (r4 == 0) goto L46
            int r2 = r2 - r5
            int r1 = r1 - r5
            r5 = r9
            goto L48
        L46:
            int r5 = r5 + 1
        L48:
            int r2 = r2 + r9
            r4 = r6
            goto L11
        L4b:
            int r1 = r11.itemCount
            if (r5 == r1) goto L56
            r10.recycleUpdateOp(r11)
            androidx.recyclerview.widget.AdapterHelper$UpdateOp r11 = r10.obtainUpdateOp(r7, r0, r5, r6)
        L56:
            if (r4 != 0) goto L5c
            r10.dispatchAndUpdateViewHolders(r11)
            goto L5f
        L5c:
            r10.postponeAndUpdateViewHolders(r11)
        L5f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.applyRemove(androidx.recyclerview.widget.AdapterHelper$UpdateOp):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void applyUpdate(androidx.recyclerview.widget.AdapterHelper.UpdateOp r10) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r10.positionStart
            int r1 = r10.positionStart
            int r2 = r10.itemCount
            int r1 = r1 + r2
            int r2 = r10.positionStart
            r3 = 0
            r4 = -1
            r5 = r3
        L11:
            r6 = 4
            if (r2 >= r1) goto L45
            androidx.recyclerview.widget.AdapterHelper$Callback r7 = r9.mCallback
            androidx.recyclerview.widget.RecyclerView$ViewHolder r7 = r7.findViewHolder(r2)
            r8 = 1
            if (r7 != 0) goto L33
            boolean r7 = r9.canFindInPreLayout(r2)
            if (r7 == 0) goto L24
            goto L33
        L24:
            if (r4 != r8) goto L31
            java.lang.Object r4 = r10.payload
            androidx.recyclerview.widget.AdapterHelper$UpdateOp r0 = r9.obtainUpdateOp(r6, r0, r5, r4)
            r9.postponeAndUpdateViewHolders(r0)
            r0 = r2
            r5 = r3
        L31:
            r4 = r3
            goto L41
        L33:
            if (r4 != 0) goto L40
            java.lang.Object r4 = r10.payload
            androidx.recyclerview.widget.AdapterHelper$UpdateOp r0 = r9.obtainUpdateOp(r6, r0, r5, r4)
            r9.dispatchAndUpdateViewHolders(r0)
            r0 = r2
            r5 = r3
        L40:
            r4 = r8
        L41:
            int r5 = r5 + r8
            int r2 = r2 + 1
            goto L11
        L45:
            int r1 = r10.itemCount
            if (r5 == r1) goto L52
            java.lang.Object r1 = r10.payload
            r9.recycleUpdateOp(r10)
            androidx.recyclerview.widget.AdapterHelper$UpdateOp r10 = r9.obtainUpdateOp(r6, r0, r5, r1)
        L52:
            if (r4 != 0) goto L58
            r9.dispatchAndUpdateViewHolders(r10)
            goto L5b
        L58:
            r9.postponeAndUpdateViewHolders(r10)
        L5b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.applyUpdate(androidx.recyclerview.widget.AdapterHelper$UpdateOp):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void dispatchAndUpdateViewHolders(androidx.recyclerview.widget.AdapterHelper.UpdateOp r12) {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r12.cmd
            r1 = 1
            if (r0 == r1) goto L88
            int r0 = r12.cmd
            r2 = 8
            if (r0 == r2) goto L88
            int r0 = r12.positionStart
            int r2 = r12.cmd
            int r0 = r11.updatePositionWithPostponed(r0, r2)
            int r2 = r12.positionStart
            int r3 = r12.cmd
            r4 = 2
            r5 = 4
            if (r3 == r4) goto L39
            if (r3 != r5) goto L24
            r3 = r1
            goto L3a
        L24:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "op should be remove or update."
            r1.<init>(r2)
            java.lang.StringBuilder r12 = r1.append(r12)
            java.lang.String r12 = r12.toString()
            r0.<init>(r12)
            throw r0
        L39:
            r3 = 0
        L3a:
            r6 = r1
            r7 = r6
        L3c:
            int r8 = r12.itemCount
            if (r6 >= r8) goto L74
            int r8 = r12.positionStart
            int r9 = r3 * r6
            int r8 = r8 + r9
            int r9 = r12.cmd
            int r8 = r11.updatePositionWithPostponed(r8, r9)
            int r9 = r12.cmd
            if (r9 == r4) goto L57
            if (r9 == r5) goto L52
            goto L5c
        L52:
            int r9 = r0 + 1
            if (r8 != r9) goto L5c
            goto L59
        L57:
            if (r8 != r0) goto L5c
        L59:
            int r7 = r7 + 1
            goto L71
        L5c:
            int r9 = r12.cmd
            java.lang.Object r10 = r12.payload
            androidx.recyclerview.widget.AdapterHelper$UpdateOp r0 = r11.obtainUpdateOp(r9, r0, r7, r10)
            r11.dispatchFirstPassAndUpdateViewHolders(r0, r2)
            r11.recycleUpdateOp(r0)
            int r0 = r12.cmd
            if (r0 != r5) goto L6f
            int r2 = r2 + r7
        L6f:
            r7 = r1
            r0 = r8
        L71:
            int r6 = r6 + 1
            goto L3c
        L74:
            java.lang.Object r1 = r12.payload
            r11.recycleUpdateOp(r12)
            if (r7 <= 0) goto L87
            int r12 = r12.cmd
            androidx.recyclerview.widget.AdapterHelper$UpdateOp r12 = r11.obtainUpdateOp(r12, r0, r7, r1)
            r11.dispatchFirstPassAndUpdateViewHolders(r12, r2)
            r11.recycleUpdateOp(r12)
        L87:
            return
        L88:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "should not dispatch add or move for pre layout"
            r12.<init>(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.dispatchAndUpdateViewHolders(androidx.recyclerview.widget.AdapterHelper$UpdateOp):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void dispatchFirstPassAndUpdateViewHolders(androidx.recyclerview.widget.AdapterHelper.UpdateOp r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.AdapterHelper$Callback r0 = r2.mCallback
            r0.onDispatchFirstPass(r3)
            int r0 = r3.cmd
            r1 = 2
            if (r0 == r1) goto L24
            r1 = 4
            if (r0 != r1) goto L1c
            androidx.recyclerview.widget.AdapterHelper$Callback r0 = r2.mCallback
            int r1 = r3.itemCount
            java.lang.Object r3 = r3.payload
            r0.markViewHoldersUpdated(r4, r1, r3)
            goto L2b
        L1c:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "only remove and update ops can be dispatched in first pass"
            r3.<init>(r4)
            throw r3
        L24:
            androidx.recyclerview.widget.AdapterHelper$Callback r0 = r2.mCallback
            int r3 = r3.itemCount
            r0.offsetPositionsForRemovingInvisible(r4, r3)
        L2b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.dispatchFirstPassAndUpdateViewHolders(androidx.recyclerview.widget.AdapterHelper$UpdateOp, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int updatePositionWithPostponed(int r7, int r8) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.updatePositionWithPostponed(int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean canFindInPreLayout(int r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.recyclerview.widget.AdapterHelper$UpdateOp> r0 = r7.mPostponedList
            int r0 = r0.size()
            r1 = 0
            r2 = r1
        Ld:
            if (r2 >= r0) goto L45
            java.util.ArrayList<androidx.recyclerview.widget.AdapterHelper$UpdateOp> r3 = r7.mPostponedList
            java.lang.Object r3 = r3.get(r2)
            androidx.recyclerview.widget.AdapterHelper$UpdateOp r3 = (androidx.recyclerview.widget.AdapterHelper.UpdateOp) r3
            int r4 = r3.cmd
            r5 = 8
            r6 = 1
            if (r4 != r5) goto L29
            int r3 = r3.itemCount
            int r4 = r2 + 1
            int r3 = r7.findPositionOffset(r3, r4)
            if (r3 != r8) goto L42
            return r6
        L29:
            int r4 = r3.cmd
            if (r4 != r6) goto L42
            int r4 = r3.positionStart
            int r5 = r3.itemCount
            int r4 = r4 + r5
            int r3 = r3.positionStart
        L34:
            if (r3 >= r4) goto L42
            int r5 = r2 + 1
            int r5 = r7.findPositionOffset(r3, r5)
            if (r5 != r8) goto L3f
            return r6
        L3f:
            int r3 = r3 + 1
            goto L34
        L42:
            int r2 = r2 + 1
            goto Ld
        L45:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.canFindInPreLayout(int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void applyAdd(androidx.recyclerview.widget.AdapterHelper.UpdateOp r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.postponeAndUpdateViewHolders(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.applyAdd(androidx.recyclerview.widget.AdapterHelper$UpdateOp):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void postponeAndUpdateViewHolders(androidx.recyclerview.widget.AdapterHelper.UpdateOp r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.recyclerview.widget.AdapterHelper$UpdateOp> r0 = r3.mPostponedList
            r0.add(r4)
            int r0 = r4.cmd
            r1 = 1
            if (r0 == r1) goto L4e
            r1 = 2
            if (r0 == r1) goto L44
            r1 = 4
            if (r0 == r1) goto L38
            r1 = 8
            if (r0 != r1) goto L23
            androidx.recyclerview.widget.AdapterHelper$Callback r0 = r3.mCallback
            int r1 = r4.positionStart
            int r4 = r4.itemCount
            r0.offsetPositionsForMove(r1, r4)
            goto L57
        L23:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unknown update op type for "
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        L38:
            androidx.recyclerview.widget.AdapterHelper$Callback r0 = r3.mCallback
            int r1 = r4.positionStart
            int r2 = r4.itemCount
            java.lang.Object r4 = r4.payload
            r0.markViewHoldersUpdated(r1, r2, r4)
            goto L57
        L44:
            androidx.recyclerview.widget.AdapterHelper$Callback r0 = r3.mCallback
            int r1 = r4.positionStart
            int r4 = r4.itemCount
            r0.offsetPositionsForRemovingLaidOutOrNewView(r1, r4)
            goto L57
        L4e:
            androidx.recyclerview.widget.AdapterHelper$Callback r0 = r3.mCallback
            int r1 = r4.positionStart
            int r4 = r4.itemCount
            r0.offsetPositionsForAdd(r1, r4)
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.postponeAndUpdateViewHolders(androidx.recyclerview.widget.AdapterHelper$UpdateOp):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean hasPendingUpdates() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.recyclerview.widget.AdapterHelper$UpdateOp> r0 = r1.mPendingUpdates
            int r0 = r0.size()
            if (r0 <= 0) goto Lf
            r0 = 1
            goto L10
        Lf:
            r0 = 0
        L10:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.hasPendingUpdates():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean hasAnyUpdateTypes(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mExistingUpdateTypes
            r2 = r2 & r0
            if (r2 == 0) goto Lc
            r2 = 1
            goto Ld
        Lc:
            r2 = 0
        Ld:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.hasAnyUpdateTypes(int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int findPositionOffset(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            int r2 = r1.findPositionOffset(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.findPositionOffset(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int findPositionOffset(int r5, int r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.recyclerview.widget.AdapterHelper$UpdateOp> r0 = r4.mPostponedList
            int r0 = r0.size()
        Lb:
            if (r6 >= r0) goto L50
            java.util.ArrayList<androidx.recyclerview.widget.AdapterHelper$UpdateOp> r1 = r4.mPostponedList
            java.lang.Object r1 = r1.get(r6)
            androidx.recyclerview.widget.AdapterHelper$UpdateOp r1 = (androidx.recyclerview.widget.AdapterHelper.UpdateOp) r1
            int r2 = r1.cmd
            r3 = 8
            if (r2 != r3) goto L2f
            int r2 = r1.positionStart
            if (r2 != r5) goto L22
            int r5 = r1.itemCount
            goto L4d
        L22:
            int r2 = r1.positionStart
            if (r2 >= r5) goto L28
            int r5 = r5 + (-1)
        L28:
            int r1 = r1.itemCount
            if (r1 > r5) goto L4d
            int r5 = r5 + 1
            goto L4d
        L2f:
            int r2 = r1.positionStart
            if (r2 > r5) goto L4d
            int r2 = r1.cmd
            r3 = 2
            if (r2 != r3) goto L45
            int r2 = r1.positionStart
            int r3 = r1.itemCount
            int r2 = r2 + r3
            if (r5 >= r2) goto L41
            r5 = -1
            return r5
        L41:
            int r1 = r1.itemCount
            int r5 = r5 - r1
            goto L4d
        L45:
            int r2 = r1.cmd
            r3 = 1
            if (r2 != r3) goto L4d
            int r1 = r1.itemCount
            int r5 = r5 + r1
        L4d:
            int r6 = r6 + 1
            goto Lb
        L50:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.findPositionOffset(int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean onItemRangeChanged(int r5, int r6, java.lang.Object r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = 1
            if (r6 >= r1) goto La
            return r0
        La:
            java.util.ArrayList<androidx.recyclerview.widget.AdapterHelper$UpdateOp> r2 = r4.mPendingUpdates
            r3 = 4
            androidx.recyclerview.widget.AdapterHelper$UpdateOp r5 = r4.obtainUpdateOp(r3, r5, r6, r7)
            r2.add(r5)
            int r5 = r4.mExistingUpdateTypes
            r5 = r5 | r3
            r4.mExistingUpdateTypes = r5
            java.util.ArrayList<androidx.recyclerview.widget.AdapterHelper$UpdateOp> r5 = r4.mPendingUpdates
            int r5 = r5.size()
            if (r5 != r1) goto L22
            r0 = r1
        L22:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.onItemRangeChanged(int, int, java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean onItemRangeInserted(int r5, int r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = 1
            if (r6 >= r1) goto La
            return r0
        La:
            java.util.ArrayList<androidx.recyclerview.widget.AdapterHelper$UpdateOp> r2 = r4.mPendingUpdates
            r3 = 0
            androidx.recyclerview.widget.AdapterHelper$UpdateOp r5 = r4.obtainUpdateOp(r1, r5, r6, r3)
            r2.add(r5)
            int r5 = r4.mExistingUpdateTypes
            r5 = r5 | r1
            r4.mExistingUpdateTypes = r5
            java.util.ArrayList<androidx.recyclerview.widget.AdapterHelper$UpdateOp> r5 = r4.mPendingUpdates
            int r5 = r5.size()
            if (r5 != r1) goto L22
            r0 = r1
        L22:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.onItemRangeInserted(int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean onItemRangeRemoved(int r6, int r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = 1
            if (r7 >= r1) goto La
            return r0
        La:
            java.util.ArrayList<androidx.recyclerview.widget.AdapterHelper$UpdateOp> r2 = r5.mPendingUpdates
            r3 = 0
            r4 = 2
            androidx.recyclerview.widget.AdapterHelper$UpdateOp r6 = r5.obtainUpdateOp(r4, r6, r7, r3)
            r2.add(r6)
            int r6 = r5.mExistingUpdateTypes
            r6 = r6 | r4
            r5.mExistingUpdateTypes = r6
            java.util.ArrayList<androidx.recyclerview.widget.AdapterHelper$UpdateOp> r6 = r5.mPendingUpdates
            int r6 = r6.size()
            if (r6 != r1) goto L23
            r0 = r1
        L23:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.onItemRangeRemoved(int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean onItemRangeMoved(int r5, int r6, int r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r5 != r6) goto L9
            return r0
        L9:
            r1 = 1
            if (r7 != r1) goto L27
            java.util.ArrayList<androidx.recyclerview.widget.AdapterHelper$UpdateOp> r7 = r4.mPendingUpdates
            r2 = 0
            r3 = 8
            androidx.recyclerview.widget.AdapterHelper$UpdateOp r5 = r4.obtainUpdateOp(r3, r5, r6, r2)
            r7.add(r5)
            int r5 = r4.mExistingUpdateTypes
            r5 = r5 | r3
            r4.mExistingUpdateTypes = r5
            java.util.ArrayList<androidx.recyclerview.widget.AdapterHelper$UpdateOp> r5 = r4.mPendingUpdates
            int r5 = r5.size()
            if (r5 != r1) goto L26
            r0 = r1
        L26:
            return r0
        L27:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Moving more than 1 item is not supported yet"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.onItemRangeMoved(int, int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void consumeUpdatesInOnePass() {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r7.consumePostponedUpdates()
            java.util.ArrayList<androidx.recyclerview.widget.AdapterHelper$UpdateOp> r0 = r7.mPendingUpdates
            int r0 = r0.size()
            r1 = 0
            r2 = r1
        L10:
            if (r2 >= r0) goto L71
            java.util.ArrayList<androidx.recyclerview.widget.AdapterHelper$UpdateOp> r3 = r7.mPendingUpdates
            java.lang.Object r3 = r3.get(r2)
            androidx.recyclerview.widget.AdapterHelper$UpdateOp r3 = (androidx.recyclerview.widget.AdapterHelper.UpdateOp) r3
            int r4 = r3.cmd
            r5 = 1
            if (r4 == r5) goto L59
            r5 = 2
            if (r4 == r5) goto L4a
            r5 = 4
            if (r4 == r5) goto L39
            r5 = 8
            if (r4 == r5) goto L2a
            goto L67
        L2a:
            androidx.recyclerview.widget.AdapterHelper$Callback r4 = r7.mCallback
            r4.onDispatchSecondPass(r3)
            androidx.recyclerview.widget.AdapterHelper$Callback r4 = r7.mCallback
            int r5 = r3.positionStart
            int r3 = r3.itemCount
            r4.offsetPositionsForMove(r5, r3)
            goto L67
        L39:
            androidx.recyclerview.widget.AdapterHelper$Callback r4 = r7.mCallback
            r4.onDispatchSecondPass(r3)
            androidx.recyclerview.widget.AdapterHelper$Callback r4 = r7.mCallback
            int r5 = r3.positionStart
            int r6 = r3.itemCount
            java.lang.Object r3 = r3.payload
            r4.markViewHoldersUpdated(r5, r6, r3)
            goto L67
        L4a:
            androidx.recyclerview.widget.AdapterHelper$Callback r4 = r7.mCallback
            r4.onDispatchSecondPass(r3)
            androidx.recyclerview.widget.AdapterHelper$Callback r4 = r7.mCallback
            int r5 = r3.positionStart
            int r3 = r3.itemCount
            r4.offsetPositionsForRemovingInvisible(r5, r3)
            goto L67
        L59:
            androidx.recyclerview.widget.AdapterHelper$Callback r4 = r7.mCallback
            r4.onDispatchSecondPass(r3)
            androidx.recyclerview.widget.AdapterHelper$Callback r4 = r7.mCallback
            int r5 = r3.positionStart
            int r3 = r3.itemCount
            r4.offsetPositionsForAdd(r5, r3)
        L67:
            java.lang.Runnable r3 = r7.mOnItemProcessedCallback
            if (r3 == 0) goto L6e
            r3.run()
        L6e:
            int r2 = r2 + 1
            goto L10
        L71:
            java.util.ArrayList<androidx.recyclerview.widget.AdapterHelper$UpdateOp> r0 = r7.mPendingUpdates
            r7.recycleUpdateOpsAndClearList(r0)
            r7.mExistingUpdateTypes = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.consumeUpdatesInOnePass():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int applyPendingUpdatesToPosition(int r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.recyclerview.widget.AdapterHelper$UpdateOp> r0 = r5.mPendingUpdates
            int r0 = r0.size()
            r1 = 0
        Lc:
            if (r1 >= r0) goto L52
            java.util.ArrayList<androidx.recyclerview.widget.AdapterHelper$UpdateOp> r2 = r5.mPendingUpdates
            java.lang.Object r2 = r2.get(r1)
            androidx.recyclerview.widget.AdapterHelper$UpdateOp r2 = (androidx.recyclerview.widget.AdapterHelper.UpdateOp) r2
            int r3 = r2.cmd
            r4 = 1
            if (r3 == r4) goto L48
            r4 = 2
            if (r3 == r4) goto L37
            r4 = 8
            if (r3 == r4) goto L23
            goto L4f
        L23:
            int r3 = r2.positionStart
            if (r3 != r6) goto L2a
            int r6 = r2.itemCount
            goto L4f
        L2a:
            int r3 = r2.positionStart
            if (r3 >= r6) goto L30
            int r6 = r6 + (-1)
        L30:
            int r2 = r2.itemCount
            if (r2 > r6) goto L4f
            int r6 = r6 + 1
            goto L4f
        L37:
            int r3 = r2.positionStart
            if (r3 > r6) goto L4f
            int r3 = r2.positionStart
            int r4 = r2.itemCount
            int r3 = r3 + r4
            if (r3 <= r6) goto L44
            r6 = -1
            return r6
        L44:
            int r2 = r2.itemCount
            int r6 = r6 - r2
            goto L4f
        L48:
            int r3 = r2.positionStart
            if (r3 > r6) goto L4f
            int r2 = r2.itemCount
            int r6 = r6 + r2
        L4f:
            int r1 = r1 + 1
            goto Lc
        L52:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.applyPendingUpdatesToPosition(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean hasUpdates() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.recyclerview.widget.AdapterHelper$UpdateOp> r0 = r1.mPostponedList
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L17
            java.util.ArrayList<androidx.recyclerview.widget.AdapterHelper$UpdateOp> r0 = r1.mPendingUpdates
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L17
            r0 = 1
            goto L18
        L17:
            r0 = 0
        L18:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.hasUpdates():boolean");
    }

    static class UpdateOp {
        static final int ADD = 1;
        static final int MOVE = 8;
        static final int POOL_SIZE = 30;
        static final int REMOVE = 2;
        static final int UPDATE = 4;
        int cmd;
        int itemCount;
        Object payload;
        int positionStart;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        UpdateOp(int r2, int r3, int r4, java.lang.Object r5) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.cmd = r2
                r1.positionStart = r3
                r1.itemCount = r4
                r1.payload = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.UpdateOp.<init>(int, int, int, java.lang.Object):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        java.lang.String cmdToString() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r2.cmd
                r1 = 1
                if (r0 == r1) goto L20
                r1 = 2
                if (r0 == r1) goto L1d
                r1 = 4
                if (r0 == r1) goto L1a
                r1 = 8
                if (r0 == r1) goto L17
                java.lang.String r0 = "??"
                return r0
            L17:
                java.lang.String r0 = "mv"
                return r0
            L1a:
                java.lang.String r0 = "up"
                return r0
            L1d:
                java.lang.String r0 = "rm"
                return r0
            L20:
                java.lang.String r0 = "add"
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.UpdateOp.cmdToString():java.lang.String");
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
                r0.<init>()
                int r1 = java.lang.System.identityHashCode(r2)
                java.lang.String r1 = java.lang.Integer.toHexString(r1)
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = "["
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = r2.cmdToString()
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ",s:"
                java.lang.StringBuilder r0 = r0.append(r1)
                int r1 = r2.positionStart
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = "c:"
                java.lang.StringBuilder r0 = r0.append(r1)
                int r1 = r2.itemCount
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ",p:"
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.Object r1 = r2.payload
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = "]"
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.UpdateOp.toString():java.lang.String");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean equals(java.lang.Object r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 1
                if (r4 != r5) goto L9
                return r0
            L9:
                r1 = 0
                if (r5 == 0) goto L5d
                java.lang.Class r2 = r4.getClass()
                java.lang.Class r3 = r5.getClass()
                if (r2 == r3) goto L17
                goto L5d
            L17:
                androidx.recyclerview.widget.AdapterHelper$UpdateOp r5 = (androidx.recyclerview.widget.AdapterHelper.UpdateOp) r5
                int r2 = r4.cmd
                int r3 = r5.cmd
                if (r2 == r3) goto L20
                return r1
            L20:
                r3 = 8
                if (r2 != r3) goto L3c
                int r2 = r4.itemCount
                int r3 = r4.positionStart
                int r2 = r2 - r3
                int r2 = java.lang.Math.abs(r2)
                if (r2 != r0) goto L3c
                int r2 = r4.itemCount
                int r3 = r5.positionStart
                if (r2 != r3) goto L3c
                int r2 = r4.positionStart
                int r3 = r5.itemCount
                if (r2 != r3) goto L3c
                return r0
            L3c:
                int r2 = r4.itemCount
                int r3 = r5.itemCount
                if (r2 == r3) goto L43
                return r1
            L43:
                int r2 = r4.positionStart
                int r3 = r5.positionStart
                if (r2 == r3) goto L4a
                return r1
            L4a:
                java.lang.Object r2 = r4.payload
                if (r2 == 0) goto L57
                java.lang.Object r5 = r5.payload
                boolean r5 = r2.equals(r5)
                if (r5 != 0) goto L5c
                return r1
            L57:
                java.lang.Object r5 = r5.payload
                if (r5 == 0) goto L5c
                return r1
            L5c:
                return r0
            L5d:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.UpdateOp.equals(java.lang.Object):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int hashCode() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r2.cmd
                int r0 = r0 * 31
                int r1 = r2.positionStart
                int r0 = r0 + r1
                int r0 = r0 * 31
                int r1 = r2.itemCount
                int r0 = r0 + r1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.UpdateOp.hashCode():int");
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
    @Override // androidx.recyclerview.widget.OpReorderer.Callback
    public androidx.recyclerview.widget.AdapterHelper.UpdateOp obtainUpdateOp(int r2, int r3, int r4, java.lang.Object r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.util.Pools$Pool<androidx.recyclerview.widget.AdapterHelper$UpdateOp> r0 = r1.mUpdateOpPool
            java.lang.Object r0 = r0.acquire()
            androidx.recyclerview.widget.AdapterHelper$UpdateOp r0 = (androidx.recyclerview.widget.AdapterHelper.UpdateOp) r0
            if (r0 != 0) goto L15
            androidx.recyclerview.widget.AdapterHelper$UpdateOp r0 = new androidx.recyclerview.widget.AdapterHelper$UpdateOp
            r0.<init>(r2, r3, r4, r5)
            goto L1d
        L15:
            r0.cmd = r2
            r0.positionStart = r3
            r0.itemCount = r4
            r0.payload = r5
        L1d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.obtainUpdateOp(int, int, int, java.lang.Object):androidx.recyclerview.widget.AdapterHelper$UpdateOp");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.OpReorderer.Callback
    public void recycleUpdateOp(androidx.recyclerview.widget.AdapterHelper.UpdateOp r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mDisableRecycler
            if (r0 != 0) goto L11
            r0 = 0
            r2.payload = r0
            androidx.core.util.Pools$Pool<androidx.recyclerview.widget.AdapterHelper$UpdateOp> r0 = r1.mUpdateOpPool
            r0.release(r2)
        L11:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.recycleUpdateOp(androidx.recyclerview.widget.AdapterHelper$UpdateOp):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void recycleUpdateOpsAndClearList(java.util.List<androidx.recyclerview.widget.AdapterHelper.UpdateOp> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.size()
            r1 = 0
        La:
            if (r1 >= r0) goto L18
            java.lang.Object r2 = r4.get(r1)
            androidx.recyclerview.widget.AdapterHelper$UpdateOp r2 = (androidx.recyclerview.widget.AdapterHelper.UpdateOp) r2
            r3.recycleUpdateOp(r2)
            int r1 = r1 + 1
            goto La
        L18:
            r4.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.recycleUpdateOpsAndClearList(java.util.List):void");
    }
}
