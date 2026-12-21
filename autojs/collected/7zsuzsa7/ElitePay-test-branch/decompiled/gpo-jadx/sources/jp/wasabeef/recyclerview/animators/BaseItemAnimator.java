package jp.wasabeef.recyclerview.animators;

import android.view.animation.Interpolator;
import androidx.core.view.ViewPropertyAnimatorListener;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseItemAnimator extends SimpleItemAnimator {
    private static final boolean DEBUG = false;
    protected ArrayList<RecyclerView.ViewHolder> mAddAnimations;
    private ArrayList<ArrayList<RecyclerView.ViewHolder>> mAdditionsList;
    private ArrayList<RecyclerView.ViewHolder> mChangeAnimations;
    private ArrayList<ArrayList<ChangeInfo>> mChangesList;
    protected Interpolator mInterpolator;
    private ArrayList<RecyclerView.ViewHolder> mMoveAnimations;
    private ArrayList<ArrayList<MoveInfo>> mMovesList;
    private ArrayList<RecyclerView.ViewHolder> mPendingAdditions;
    private ArrayList<ChangeInfo> mPendingChanges;
    private ArrayList<MoveInfo> mPendingMoves;
    private ArrayList<RecyclerView.ViewHolder> mPendingRemovals;
    protected ArrayList<RecyclerView.ViewHolder> mRemoveAnimations;

    protected abstract void animateAddImpl(RecyclerView.ViewHolder viewHolder);

    protected abstract void animateRemoveImpl(RecyclerView.ViewHolder viewHolder);

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void preAnimateAddImpl(androidx.recyclerview.widget.RecyclerView.ViewHolder r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.preAnimateAddImpl(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void preAnimateRemoveImpl(androidx.recyclerview.widget.RecyclerView.ViewHolder r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.preAnimateRemoveImpl(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.util.ArrayList access$000(jp.wasabeef.recyclerview.animators.BaseItemAnimator r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<java.util.ArrayList<jp.wasabeef.recyclerview.animators.BaseItemAnimator$MoveInfo>> r1 = r1.mMovesList
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.access$000(jp.wasabeef.recyclerview.animators.BaseItemAnimator):java.util.ArrayList");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$100(jp.wasabeef.recyclerview.animators.BaseItemAnimator r1, androidx.recyclerview.widget.RecyclerView.ViewHolder r2, int r3, int r4, int r5, int r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.animateMoveImpl(r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.access$100(jp.wasabeef.recyclerview.animators.BaseItemAnimator, androidx.recyclerview.widget.RecyclerView$ViewHolder, int, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.util.ArrayList access$1100(jp.wasabeef.recyclerview.animators.BaseItemAnimator r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$ViewHolder> r1 = r1.mChangeAnimations
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.access$1100(jp.wasabeef.recyclerview.animators.BaseItemAnimator):java.util.ArrayList");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.util.ArrayList access$200(jp.wasabeef.recyclerview.animators.BaseItemAnimator r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<java.util.ArrayList<jp.wasabeef.recyclerview.animators.BaseItemAnimator$ChangeInfo>> r1 = r1.mChangesList
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.access$200(jp.wasabeef.recyclerview.animators.BaseItemAnimator):java.util.ArrayList");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$300(jp.wasabeef.recyclerview.animators.BaseItemAnimator r1, jp.wasabeef.recyclerview.animators.BaseItemAnimator.ChangeInfo r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.animateChangeImpl(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.access$300(jp.wasabeef.recyclerview.animators.BaseItemAnimator, jp.wasabeef.recyclerview.animators.BaseItemAnimator$ChangeInfo):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.util.ArrayList access$400(jp.wasabeef.recyclerview.animators.BaseItemAnimator r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$ViewHolder>> r1 = r1.mAdditionsList
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.access$400(jp.wasabeef.recyclerview.animators.BaseItemAnimator):java.util.ArrayList");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$500(jp.wasabeef.recyclerview.animators.BaseItemAnimator r1, androidx.recyclerview.widget.RecyclerView.ViewHolder r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.doAnimateAdd(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.access$500(jp.wasabeef.recyclerview.animators.BaseItemAnimator, androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.util.ArrayList access$800(jp.wasabeef.recyclerview.animators.BaseItemAnimator r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$ViewHolder> r1 = r1.mMoveAnimations
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.access$800(jp.wasabeef.recyclerview.animators.BaseItemAnimator):java.util.ArrayList");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$900(jp.wasabeef.recyclerview.animators.BaseItemAnimator r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.dispatchFinishedWhenDone()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.access$900(jp.wasabeef.recyclerview.animators.BaseItemAnimator):void");
    }

    private static class MoveInfo {
        public int fromX;
        public int fromY;
        public RecyclerView.ViewHolder holder;
        public int toX;
        public int toY;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ MoveInfo(androidx.recyclerview.widget.RecyclerView.ViewHolder r2, int r3, int r4, int r5, int r6, jp.wasabeef.recyclerview.animators.BaseItemAnimator.AnonymousClass1 r7) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3, r4, r5, r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.MoveInfo.<init>(androidx.recyclerview.widget.RecyclerView$ViewHolder, int, int, int, int, jp.wasabeef.recyclerview.animators.BaseItemAnimator$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private MoveInfo(androidx.recyclerview.widget.RecyclerView.ViewHolder r2, int r3, int r4, int r5, int r6) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.holder = r2
                r1.fromX = r3
                r1.fromY = r4
                r1.toX = r5
                r1.toY = r6
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.MoveInfo.<init>(androidx.recyclerview.widget.RecyclerView$ViewHolder, int, int, int, int):void");
        }
    }

    private static class ChangeInfo {
        public int fromX;
        public int fromY;
        public RecyclerView.ViewHolder newHolder;
        public RecyclerView.ViewHolder oldHolder;
        public int toX;
        public int toY;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ ChangeInfo(androidx.recyclerview.widget.RecyclerView.ViewHolder r2, androidx.recyclerview.widget.RecyclerView.ViewHolder r3, int r4, int r5, int r6, int r7, jp.wasabeef.recyclerview.animators.BaseItemAnimator.AnonymousClass1 r8) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3, r4, r5, r6, r7)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.ChangeInfo.<init>(androidx.recyclerview.widget.RecyclerView$ViewHolder, androidx.recyclerview.widget.RecyclerView$ViewHolder, int, int, int, int, jp.wasabeef.recyclerview.animators.BaseItemAnimator$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private ChangeInfo(androidx.recyclerview.widget.RecyclerView.ViewHolder r2, androidx.recyclerview.widget.RecyclerView.ViewHolder r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.oldHolder = r2
                r1.newHolder = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.ChangeInfo.<init>(androidx.recyclerview.widget.RecyclerView$ViewHolder, androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private ChangeInfo(androidx.recyclerview.widget.RecyclerView.ViewHolder r2, androidx.recyclerview.widget.RecyclerView.ViewHolder r3, int r4, int r5, int r6, int r7) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3)
                r1.fromX = r4
                r1.fromY = r5
                r1.toX = r6
                r1.toY = r7
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.ChangeInfo.<init>(androidx.recyclerview.widget.RecyclerView$ViewHolder, androidx.recyclerview.widget.RecyclerView$ViewHolder, int, int, int, int):void");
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
                java.lang.String r1 = "ChangeInfo{oldHolder="
                r0.<init>(r1)
                androidx.recyclerview.widget.RecyclerView$ViewHolder r1 = r2.oldHolder
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", newHolder="
                java.lang.StringBuilder r0 = r0.append(r1)
                androidx.recyclerview.widget.RecyclerView$ViewHolder r1 = r2.newHolder
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", fromX="
                java.lang.StringBuilder r0 = r0.append(r1)
                int r1 = r2.fromX
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", fromY="
                java.lang.StringBuilder r0 = r0.append(r1)
                int r1 = r2.fromY
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", toX="
                java.lang.StringBuilder r0 = r0.append(r1)
                int r1 = r2.toX
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", toY="
                java.lang.StringBuilder r0 = r0.append(r1)
                int r1 = r2.toY
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 125(0x7d, float:1.75E-43)
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.ChangeInfo.toString():java.lang.String");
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
    public BaseItemAnimator() {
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
            r1.mPendingRemovals = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.mPendingAdditions = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.mPendingMoves = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.mPendingChanges = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.mAdditionsList = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.mMovesList = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.mChangesList = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.mAddAnimations = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.mMoveAnimations = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.mRemoveAnimations = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.mChangeAnimations = r0
            android.view.animation.DecelerateInterpolator r0 = new android.view.animation.DecelerateInterpolator
            r0.<init>()
            r1.mInterpolator = r0
            r0 = 0
            r1.setSupportsChangeAnimations(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setInterpolator(android.view.animation.Interpolator r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mInterpolator = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.setInterpolator(android.view.animation.Interpolator):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void runPendingAnimations() {
        /*
            Method dump skipped, instruction units count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.runPendingAnimations():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void preAnimateRemove(androidx.recyclerview.widget.RecyclerView.ViewHolder r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r2.itemView
            jp.wasabeef.recyclerview.internal.ViewHelper.clear(r0)
            boolean r0 = r2 instanceof jp.wasabeef.recyclerview.animators.holder.AnimateViewHolder
            if (r0 == 0) goto L15
            r0 = r2
            jp.wasabeef.recyclerview.animators.holder.AnimateViewHolder r0 = (jp.wasabeef.recyclerview.animators.holder.AnimateViewHolder) r0
            r0.preAnimateRemoveImpl(r2)
            goto L18
        L15:
            r1.preAnimateRemoveImpl(r2)
        L18:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.preAnimateRemove(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void preAnimateAdd(androidx.recyclerview.widget.RecyclerView.ViewHolder r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r2.itemView
            jp.wasabeef.recyclerview.internal.ViewHelper.clear(r0)
            boolean r0 = r2 instanceof jp.wasabeef.recyclerview.animators.holder.AnimateViewHolder
            if (r0 == 0) goto L15
            r0 = r2
            jp.wasabeef.recyclerview.animators.holder.AnimateViewHolder r0 = (jp.wasabeef.recyclerview.animators.holder.AnimateViewHolder) r0
            r0.preAnimateAddImpl(r2)
            goto L18
        L15:
            r1.preAnimateAddImpl(r2)
        L18:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.preAnimateAdd(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void doAnimateRemove(androidx.recyclerview.widget.RecyclerView.ViewHolder r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3 instanceof jp.wasabeef.recyclerview.animators.holder.AnimateViewHolder
            if (r0 == 0) goto L15
            r0 = r3
            jp.wasabeef.recyclerview.animators.holder.AnimateViewHolder r0 = (jp.wasabeef.recyclerview.animators.holder.AnimateViewHolder) r0
            jp.wasabeef.recyclerview.animators.BaseItemAnimator$DefaultRemoveVpaListener r1 = new jp.wasabeef.recyclerview.animators.BaseItemAnimator$DefaultRemoveVpaListener
            r1.<init>(r2, r3)
            r0.animateRemoveImpl(r3, r1)
            goto L18
        L15:
            r2.animateRemoveImpl(r3)
        L18:
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$ViewHolder> r0 = r2.mRemoveAnimations
            r0.add(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.doAnimateRemove(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void doAnimateAdd(androidx.recyclerview.widget.RecyclerView.ViewHolder r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3 instanceof jp.wasabeef.recyclerview.animators.holder.AnimateViewHolder
            if (r0 == 0) goto L15
            r0 = r3
            jp.wasabeef.recyclerview.animators.holder.AnimateViewHolder r0 = (jp.wasabeef.recyclerview.animators.holder.AnimateViewHolder) r0
            jp.wasabeef.recyclerview.animators.BaseItemAnimator$DefaultAddVpaListener r1 = new jp.wasabeef.recyclerview.animators.BaseItemAnimator$DefaultAddVpaListener
            r1.<init>(r2, r3)
            r0.animateAddImpl(r3, r1)
            goto L18
        L15:
            r2.animateAddImpl(r3)
        L18:
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$ViewHolder> r0 = r2.mAddAnimations
            r0.add(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.doAnimateAdd(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public boolean animateRemove(androidx.recyclerview.widget.RecyclerView.ViewHolder r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.endAnimation(r2)
            r1.preAnimateRemove(r2)
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$ViewHolder> r0 = r1.mPendingRemovals
            r0.add(r2)
            r2 = 1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.animateRemove(androidx.recyclerview.widget.RecyclerView$ViewHolder):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected long getRemoveDelay(androidx.recyclerview.widget.RecyclerView.ViewHolder r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r5 = r5.getOldPosition()
            long r0 = (long) r5
            long r2 = r4.getRemoveDuration()
            long r0 = r0 * r2
            r2 = 4
            long r0 = r0 / r2
            long r0 = java.lang.Math.abs(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.getRemoveDelay(androidx.recyclerview.widget.RecyclerView$ViewHolder):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public boolean animateAdd(androidx.recyclerview.widget.RecyclerView.ViewHolder r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.endAnimation(r2)
            r1.preAnimateAdd(r2)
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$ViewHolder> r0 = r1.mPendingAdditions
            r0.add(r2)
            r2 = 1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.animateAdd(androidx.recyclerview.widget.RecyclerView$ViewHolder):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected long getAddDelay(androidx.recyclerview.widget.RecyclerView.ViewHolder r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r5 = r5.getAdapterPosition()
            long r0 = (long) r5
            long r2 = r4.getAddDuration()
            long r0 = r0 * r2
            r2 = 4
            long r0 = r0 / r2
            long r0 = java.lang.Math.abs(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.getAddDelay(androidx.recyclerview.widget.RecyclerView$ViewHolder):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public boolean animateMove(androidx.recyclerview.widget.RecyclerView.ViewHolder r9, int r10, int r11, int r12, int r13) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r9.itemView
            float r10 = (float) r10
            android.view.View r1 = r9.itemView
            float r1 = androidx.core.view.ViewCompat.getTranslationX(r1)
            float r10 = r10 + r1
            int r3 = (int) r10
            float r10 = (float) r11
            android.view.View r11 = r9.itemView
            float r11 = androidx.core.view.ViewCompat.getTranslationY(r11)
            float r10 = r10 + r11
            int r4 = (int) r10
            r8.endAnimation(r9)
            int r10 = r12 - r3
            int r11 = r13 - r4
            if (r10 != 0) goto L29
            if (r11 != 0) goto L29
            r8.dispatchMoveFinished(r9)
            r9 = 0
            return r9
        L29:
            if (r10 == 0) goto L30
            int r10 = -r10
            float r10 = (float) r10
            androidx.core.view.ViewCompat.setTranslationX(r0, r10)
        L30:
            if (r11 == 0) goto L37
            int r10 = -r11
            float r10 = (float) r10
            androidx.core.view.ViewCompat.setTranslationY(r0, r10)
        L37:
            java.util.ArrayList<jp.wasabeef.recyclerview.animators.BaseItemAnimator$MoveInfo> r10 = r8.mPendingMoves
            jp.wasabeef.recyclerview.animators.BaseItemAnimator$MoveInfo r11 = new jp.wasabeef.recyclerview.animators.BaseItemAnimator$MoveInfo
            r7 = 0
            r1 = r11
            r2 = r9
            r5 = r12
            r6 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r10.add(r11)
            r9 = 1
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.animateMove(androidx.recyclerview.widget.RecyclerView$ViewHolder, int, int, int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void animateMoveImpl(androidx.recyclerview.widget.RecyclerView.ViewHolder r8, int r9, int r10, int r11, int r12) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r8.itemView
            int r4 = r11 - r9
            int r5 = r12 - r10
            r9 = 0
            if (r4 == 0) goto L15
            androidx.core.view.ViewPropertyAnimatorCompat r10 = androidx.core.view.ViewCompat.animate(r0)
            r10.translationX(r9)
        L15:
            if (r5 == 0) goto L1e
            androidx.core.view.ViewPropertyAnimatorCompat r10 = androidx.core.view.ViewCompat.animate(r0)
            r10.translationY(r9)
        L1e:
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$ViewHolder> r9 = r7.mMoveAnimations
            r9.add(r8)
            androidx.core.view.ViewPropertyAnimatorCompat r6 = androidx.core.view.ViewCompat.animate(r0)
            long r9 = r7.getMoveDuration()
            androidx.core.view.ViewPropertyAnimatorCompat r9 = r6.setDuration(r9)
            jp.wasabeef.recyclerview.animators.BaseItemAnimator$4 r10 = new jp.wasabeef.recyclerview.animators.BaseItemAnimator$4
            r1 = r10
            r2 = r7
            r3 = r8
            r1.<init>(r2, r3, r4, r5, r6)
            androidx.core.view.ViewPropertyAnimatorCompat r8 = r9.setListener(r10)
            r8.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.animateMoveImpl(androidx.recyclerview.widget.RecyclerView$ViewHolder, int, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public boolean animateChange(androidx.recyclerview.widget.RecyclerView.ViewHolder r12, androidx.recyclerview.widget.RecyclerView.ViewHolder r13, int r14, int r15, int r16, int r17) {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r11
            r2 = r12
            r3 = r13
            android.view.View r1 = r2.itemView
            float r1 = androidx.core.view.ViewCompat.getTranslationX(r1)
            android.view.View r4 = r2.itemView
            float r4 = androidx.core.view.ViewCompat.getTranslationY(r4)
            android.view.View r5 = r2.itemView
            float r5 = androidx.core.view.ViewCompat.getAlpha(r5)
            r11.endAnimation(r12)
            int r6 = r16 - r14
            float r6 = (float) r6
            float r6 = r6 - r1
            int r6 = (int) r6
            int r7 = r17 - r15
            float r7 = (float) r7
            float r7 = r7 - r4
            int r7 = (int) r7
            android.view.View r8 = r2.itemView
            androidx.core.view.ViewCompat.setTranslationX(r8, r1)
            android.view.View r1 = r2.itemView
            androidx.core.view.ViewCompat.setTranslationY(r1, r4)
            android.view.View r1 = r2.itemView
            androidx.core.view.ViewCompat.setAlpha(r1, r5)
            if (r3 == 0) goto L53
            android.view.View r1 = r3.itemView
            if (r1 == 0) goto L53
            r11.endAnimation(r13)
            android.view.View r1 = r3.itemView
            int r4 = -r6
            float r4 = (float) r4
            androidx.core.view.ViewCompat.setTranslationX(r1, r4)
            android.view.View r1 = r3.itemView
            int r4 = -r7
            float r4 = (float) r4
            androidx.core.view.ViewCompat.setTranslationY(r1, r4)
            android.view.View r1 = r3.itemView
            r4 = 0
            androidx.core.view.ViewCompat.setAlpha(r1, r4)
        L53:
            java.util.ArrayList<jp.wasabeef.recyclerview.animators.BaseItemAnimator$ChangeInfo> r9 = r0.mPendingChanges
            jp.wasabeef.recyclerview.animators.BaseItemAnimator$ChangeInfo r10 = new jp.wasabeef.recyclerview.animators.BaseItemAnimator$ChangeInfo
            r8 = 0
            r1 = r10
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r9.add(r10)
            r1 = 1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.animateChange(androidx.recyclerview.widget.RecyclerView$ViewHolder, androidx.recyclerview.widget.RecyclerView$ViewHolder, int, int, int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void animateChangeImpl(jp.wasabeef.recyclerview.animators.BaseItemAnimator.ChangeInfo r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r6.oldHolder
            r1 = 0
            if (r0 != 0) goto Lc
            r0 = r1
            goto Le
        Lc:
            android.view.View r0 = r0.itemView
        Le:
            androidx.recyclerview.widget.RecyclerView$ViewHolder r2 = r6.newHolder
            if (r2 == 0) goto L14
            android.view.View r1 = r2.itemView
        L14:
            r2 = 0
            if (r0 == 0) goto L4c
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$ViewHolder> r3 = r5.mChangeAnimations
            androidx.recyclerview.widget.RecyclerView$ViewHolder r4 = r6.oldHolder
            r3.add(r4)
            androidx.core.view.ViewPropertyAnimatorCompat r0 = androidx.core.view.ViewCompat.animate(r0)
            long r3 = r5.getChangeDuration()
            androidx.core.view.ViewPropertyAnimatorCompat r0 = r0.setDuration(r3)
            int r3 = r6.toX
            int r4 = r6.fromX
            int r3 = r3 - r4
            float r3 = (float) r3
            r0.translationX(r3)
            int r3 = r6.toY
            int r4 = r6.fromY
            int r3 = r3 - r4
            float r3 = (float) r3
            r0.translationY(r3)
            androidx.core.view.ViewPropertyAnimatorCompat r3 = r0.alpha(r2)
            jp.wasabeef.recyclerview.animators.BaseItemAnimator$5 r4 = new jp.wasabeef.recyclerview.animators.BaseItemAnimator$5
            r4.<init>(r5, r6, r0)
            androidx.core.view.ViewPropertyAnimatorCompat r0 = r3.setListener(r4)
            r0.start()
        L4c:
            if (r1 == 0) goto L7b
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$ViewHolder> r0 = r5.mChangeAnimations
            androidx.recyclerview.widget.RecyclerView$ViewHolder r3 = r6.newHolder
            r0.add(r3)
            androidx.core.view.ViewPropertyAnimatorCompat r0 = androidx.core.view.ViewCompat.animate(r1)
            androidx.core.view.ViewPropertyAnimatorCompat r3 = r0.translationX(r2)
            androidx.core.view.ViewPropertyAnimatorCompat r2 = r3.translationY(r2)
            long r3 = r5.getChangeDuration()
            androidx.core.view.ViewPropertyAnimatorCompat r2 = r2.setDuration(r3)
            r3 = 1065353216(0x3f800000, float:1.0)
            androidx.core.view.ViewPropertyAnimatorCompat r2 = r2.alpha(r3)
            jp.wasabeef.recyclerview.animators.BaseItemAnimator$6 r3 = new jp.wasabeef.recyclerview.animators.BaseItemAnimator$6
            r3.<init>(r5, r6, r0, r1)
            androidx.core.view.ViewPropertyAnimatorCompat r6 = r2.setListener(r3)
            r6.start()
        L7b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.animateChangeImpl(jp.wasabeef.recyclerview.animators.BaseItemAnimator$ChangeInfo):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void endChangeAnimation(java.util.List<jp.wasabeef.recyclerview.animators.BaseItemAnimator.ChangeInfo> r4, androidx.recyclerview.widget.RecyclerView.ViewHolder r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.size()
            int r0 = r0 + (-1)
        Lb:
            if (r0 < 0) goto L27
            java.lang.Object r1 = r4.get(r0)
            jp.wasabeef.recyclerview.animators.BaseItemAnimator$ChangeInfo r1 = (jp.wasabeef.recyclerview.animators.BaseItemAnimator.ChangeInfo) r1
            boolean r2 = r3.endChangeAnimationIfNecessary(r1, r5)
            if (r2 == 0) goto L24
            androidx.recyclerview.widget.RecyclerView$ViewHolder r2 = r1.oldHolder
            if (r2 != 0) goto L24
            androidx.recyclerview.widget.RecyclerView$ViewHolder r2 = r1.newHolder
            if (r2 != 0) goto L24
            r4.remove(r1)
        L24:
            int r0 = r0 + (-1)
            goto Lb
        L27:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.endChangeAnimation(java.util.List, androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void endChangeAnimationIfNecessary(jp.wasabeef.recyclerview.animators.BaseItemAnimator.ChangeInfo r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r2.oldHolder
            if (r0 == 0) goto Le
            androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r2.oldHolder
            r1.endChangeAnimationIfNecessary(r2, r0)
        Le:
            androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r2.newHolder
            if (r0 == 0) goto L17
            androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r2.newHolder
            r1.endChangeAnimationIfNecessary(r2, r0)
        L17:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.endChangeAnimationIfNecessary(jp.wasabeef.recyclerview.animators.BaseItemAnimator$ChangeInfo):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean endChangeAnimationIfNecessary(jp.wasabeef.recyclerview.animators.BaseItemAnimator.ChangeInfo r5, androidx.recyclerview.widget.RecyclerView.ViewHolder r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r5.newHolder
            r1 = 1
            r2 = 0
            r3 = 0
            if (r0 != r6) goto Lf
            r5.newHolder = r2
            goto L16
        Lf:
            androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r5.oldHolder
            if (r0 != r6) goto L2c
            r5.oldHolder = r2
            r3 = r1
        L16:
            android.view.View r5 = r6.itemView
            r0 = 1065353216(0x3f800000, float:1.0)
            androidx.core.view.ViewCompat.setAlpha(r5, r0)
            android.view.View r5 = r6.itemView
            r0 = 0
            androidx.core.view.ViewCompat.setTranslationX(r5, r0)
            android.view.View r5 = r6.itemView
            androidx.core.view.ViewCompat.setTranslationY(r5, r0)
            r4.dispatchChangeFinished(r6, r3)
            return r1
        L2c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.endChangeAnimationIfNecessary(jp.wasabeef.recyclerview.animators.BaseItemAnimator$ChangeInfo, androidx.recyclerview.widget.RecyclerView$ViewHolder):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void endAnimation(androidx.recyclerview.widget.RecyclerView.ViewHolder r7) {
        /*
            Method dump skipped, instruction units count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.endAnimation(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean isRunning() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$ViewHolder> r0 = r1.mPendingAdditions
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L60
            java.util.ArrayList<jp.wasabeef.recyclerview.animators.BaseItemAnimator$ChangeInfo> r0 = r1.mPendingChanges
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L60
            java.util.ArrayList<jp.wasabeef.recyclerview.animators.BaseItemAnimator$MoveInfo> r0 = r1.mPendingMoves
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L60
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$ViewHolder> r0 = r1.mPendingRemovals
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L60
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$ViewHolder> r0 = r1.mMoveAnimations
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L60
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$ViewHolder> r0 = r1.mRemoveAnimations
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L60
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$ViewHolder> r0 = r1.mAddAnimations
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L60
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$ViewHolder> r0 = r1.mChangeAnimations
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L60
            java.util.ArrayList<java.util.ArrayList<jp.wasabeef.recyclerview.animators.BaseItemAnimator$MoveInfo>> r0 = r1.mMovesList
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L60
            java.util.ArrayList<java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$ViewHolder>> r0 = r1.mAdditionsList
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L60
            java.util.ArrayList<java.util.ArrayList<jp.wasabeef.recyclerview.animators.BaseItemAnimator$ChangeInfo>> r0 = r1.mChangesList
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L5e
            goto L60
        L5e:
            r0 = 0
            goto L61
        L60:
            r0 = 1
        L61:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.isRunning():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void dispatchFinishedWhenDone() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isRunning()
            if (r0 != 0) goto Le
            r1.dispatchAnimationsFinished()
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.dispatchFinishedWhenDone():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void endAnimations() {
        /*
            Method dump skipped, instruction units count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.endAnimations():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void cancelAll(java.util.List<androidx.recyclerview.widget.RecyclerView.ViewHolder> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.size()
            int r0 = r0 + (-1)
        Lb:
            if (r0 < 0) goto L1f
            java.lang.Object r1 = r3.get(r0)
            androidx.recyclerview.widget.RecyclerView$ViewHolder r1 = (androidx.recyclerview.widget.RecyclerView.ViewHolder) r1
            android.view.View r1 = r1.itemView
            androidx.core.view.ViewPropertyAnimatorCompat r1 = androidx.core.view.ViewCompat.animate(r1)
            r1.cancel()
            int r0 = r0 + (-1)
            goto Lb
        L1f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.cancelAll(java.util.List):void");
    }

    private static class VpaListenerAdapter implements ViewPropertyAnimatorListener {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.core.view.ViewPropertyAnimatorListener
        public void onAnimationCancel(android.view.View r2) {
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
            throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.VpaListenerAdapter.onAnimationCancel(android.view.View):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.core.view.ViewPropertyAnimatorListener
        public void onAnimationEnd(android.view.View r2) {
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
            throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.VpaListenerAdapter.onAnimationEnd(android.view.View):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.core.view.ViewPropertyAnimatorListener
        public void onAnimationStart(android.view.View r2) {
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
            throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.VpaListenerAdapter.onAnimationStart(android.view.View):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private VpaListenerAdapter() {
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
            throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.VpaListenerAdapter.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ VpaListenerAdapter(jp.wasabeef.recyclerview.animators.BaseItemAnimator.AnonymousClass1 r2) {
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
            throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.VpaListenerAdapter.<init>(jp.wasabeef.recyclerview.animators.BaseItemAnimator$1):void");
        }
    }

    protected class DefaultAddVpaListener extends VpaListenerAdapter {
        RecyclerView.ViewHolder mViewHolder;
        final /* synthetic */ BaseItemAnimator this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public DefaultAddVpaListener(jp.wasabeef.recyclerview.animators.BaseItemAnimator r2, androidx.recyclerview.widget.RecyclerView.ViewHolder r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.this$0 = r2
                r2 = 0
                r1.<init>(r2)
                r1.mViewHolder = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.DefaultAddVpaListener.<init>(jp.wasabeef.recyclerview.animators.BaseItemAnimator, androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // jp.wasabeef.recyclerview.animators.BaseItemAnimator.VpaListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        public void onAnimationStart(android.view.View r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                jp.wasabeef.recyclerview.animators.BaseItemAnimator r2 = r1.this$0
                androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r1.mViewHolder
                r2.dispatchAddStarting(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.DefaultAddVpaListener.onAnimationStart(android.view.View):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // jp.wasabeef.recyclerview.animators.BaseItemAnimator.VpaListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        public void onAnimationCancel(android.view.View r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                jp.wasabeef.recyclerview.internal.ViewHelper.clear(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.DefaultAddVpaListener.onAnimationCancel(android.view.View):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // jp.wasabeef.recyclerview.animators.BaseItemAnimator.VpaListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        public void onAnimationEnd(android.view.View r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                jp.wasabeef.recyclerview.internal.ViewHelper.clear(r2)
                jp.wasabeef.recyclerview.animators.BaseItemAnimator r2 = r1.this$0
                androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r1.mViewHolder
                r2.dispatchAddFinished(r0)
                jp.wasabeef.recyclerview.animators.BaseItemAnimator r2 = r1.this$0
                java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$ViewHolder> r2 = r2.mAddAnimations
                androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r1.mViewHolder
                r2.remove(r0)
                jp.wasabeef.recyclerview.animators.BaseItemAnimator r2 = r1.this$0
                jp.wasabeef.recyclerview.animators.BaseItemAnimator.access$900(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.DefaultAddVpaListener.onAnimationEnd(android.view.View):void");
        }
    }

    protected class DefaultRemoveVpaListener extends VpaListenerAdapter {
        RecyclerView.ViewHolder mViewHolder;
        final /* synthetic */ BaseItemAnimator this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public DefaultRemoveVpaListener(jp.wasabeef.recyclerview.animators.BaseItemAnimator r2, androidx.recyclerview.widget.RecyclerView.ViewHolder r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.this$0 = r2
                r2 = 0
                r1.<init>(r2)
                r1.mViewHolder = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.DefaultRemoveVpaListener.<init>(jp.wasabeef.recyclerview.animators.BaseItemAnimator, androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // jp.wasabeef.recyclerview.animators.BaseItemAnimator.VpaListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        public void onAnimationStart(android.view.View r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                jp.wasabeef.recyclerview.animators.BaseItemAnimator r2 = r1.this$0
                androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r1.mViewHolder
                r2.dispatchRemoveStarting(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.DefaultRemoveVpaListener.onAnimationStart(android.view.View):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // jp.wasabeef.recyclerview.animators.BaseItemAnimator.VpaListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        public void onAnimationCancel(android.view.View r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                jp.wasabeef.recyclerview.internal.ViewHelper.clear(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.DefaultRemoveVpaListener.onAnimationCancel(android.view.View):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // jp.wasabeef.recyclerview.animators.BaseItemAnimator.VpaListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        public void onAnimationEnd(android.view.View r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                jp.wasabeef.recyclerview.internal.ViewHelper.clear(r2)
                jp.wasabeef.recyclerview.animators.BaseItemAnimator r2 = r1.this$0
                androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r1.mViewHolder
                r2.dispatchRemoveFinished(r0)
                jp.wasabeef.recyclerview.animators.BaseItemAnimator r2 = r1.this$0
                java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$ViewHolder> r2 = r2.mRemoveAnimations
                androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r1.mViewHolder
                r2.remove(r0)
                jp.wasabeef.recyclerview.animators.BaseItemAnimator r2 = r1.this$0
                jp.wasabeef.recyclerview.animators.BaseItemAnimator.access$900(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.recyclerview.animators.BaseItemAnimator.DefaultRemoveVpaListener.onAnimationEnd(android.view.View):void");
        }
    }
}
