package androidx.recyclerview.widget;

import android.animation.TimeInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class DefaultItemAnimator extends SimpleItemAnimator {
    private static final boolean DEBUG = false;
    private static TimeInterpolator sDefaultInterpolator;
    ArrayList<RecyclerView.ViewHolder> mAddAnimations;
    ArrayList<ArrayList<RecyclerView.ViewHolder>> mAdditionsList;
    ArrayList<RecyclerView.ViewHolder> mChangeAnimations;
    ArrayList<ArrayList<ChangeInfo>> mChangesList;
    ArrayList<RecyclerView.ViewHolder> mMoveAnimations;
    ArrayList<ArrayList<MoveInfo>> mMovesList;
    private ArrayList<RecyclerView.ViewHolder> mPendingAdditions;
    private ArrayList<ChangeInfo> mPendingChanges;
    private ArrayList<MoveInfo> mPendingMoves;
    private ArrayList<RecyclerView.ViewHolder> mPendingRemovals;
    ArrayList<RecyclerView.ViewHolder> mRemoveAnimations;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public DefaultItemAnimator() {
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
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DefaultItemAnimator.<init>():void");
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
        MoveInfo(androidx.recyclerview.widget.RecyclerView.ViewHolder r2, int r3, int r4, int r5, int r6) {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DefaultItemAnimator.MoveInfo.<init>(androidx.recyclerview.widget.RecyclerView$ViewHolder, int, int, int, int):void");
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DefaultItemAnimator.ChangeInfo.<init>(androidx.recyclerview.widget.RecyclerView$ViewHolder, androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        ChangeInfo(androidx.recyclerview.widget.RecyclerView.ViewHolder r2, androidx.recyclerview.widget.RecyclerView.ViewHolder r3, int r4, int r5, int r6, int r7) {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DefaultItemAnimator.ChangeInfo.<init>(androidx.recyclerview.widget.RecyclerView$ViewHolder, androidx.recyclerview.widget.RecyclerView$ViewHolder, int, int, int, int):void");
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DefaultItemAnimator.ChangeInfo.toString():java.lang.String");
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
    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void runPendingAnimations() {
        /*
            Method dump skipped, instruction units count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DefaultItemAnimator.runPendingAnimations():void");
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
            r1.resetAnimation(r2)
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$ViewHolder> r0 = r1.mPendingRemovals
            r0.add(r2)
            r2 = 1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DefaultItemAnimator.animateRemove(androidx.recyclerview.widget.RecyclerView$ViewHolder):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void animateRemoveImpl(androidx.recyclerview.widget.RecyclerView.ViewHolder r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r5.itemView
            android.view.ViewPropertyAnimator r1 = r0.animate()
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$ViewHolder> r2 = r4.mRemoveAnimations
            r2.add(r5)
            long r2 = r4.getRemoveDuration()
            android.view.ViewPropertyAnimator r2 = r1.setDuration(r2)
            r3 = 0
            android.view.ViewPropertyAnimator r2 = r2.alpha(r3)
            androidx.recyclerview.widget.DefaultItemAnimator$4 r3 = new androidx.recyclerview.widget.DefaultItemAnimator$4
            r3.<init>(r4, r5, r1, r0)
            android.view.ViewPropertyAnimator r5 = r2.setListener(r3)
            r5.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DefaultItemAnimator.animateRemoveImpl(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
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
    public boolean animateAdd(androidx.recyclerview.widget.RecyclerView.ViewHolder r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.resetAnimation(r3)
            android.view.View r0 = r3.itemView
            r1 = 0
            r0.setAlpha(r1)
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$ViewHolder> r0 = r2.mPendingAdditions
            r0.add(r3)
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DefaultItemAnimator.animateAdd(androidx.recyclerview.widget.RecyclerView$ViewHolder):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void animateAddImpl(androidx.recyclerview.widget.RecyclerView.ViewHolder r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r6.itemView
            android.view.ViewPropertyAnimator r1 = r0.animate()
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$ViewHolder> r2 = r5.mAddAnimations
            r2.add(r6)
            r2 = 1065353216(0x3f800000, float:1.0)
            android.view.ViewPropertyAnimator r2 = r1.alpha(r2)
            long r3 = r5.getAddDuration()
            android.view.ViewPropertyAnimator r2 = r2.setDuration(r3)
            androidx.recyclerview.widget.DefaultItemAnimator$5 r3 = new androidx.recyclerview.widget.DefaultItemAnimator$5
            r3.<init>(r5, r6, r0, r1)
            android.view.ViewPropertyAnimator r6 = r2.setListener(r3)
            r6.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DefaultItemAnimator.animateAddImpl(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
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
            android.view.View r1 = r9.itemView
            float r1 = r1.getTranslationX()
            int r1 = (int) r1
            int r4 = r10 + r1
            android.view.View r10 = r9.itemView
            float r10 = r10.getTranslationY()
            int r10 = (int) r10
            int r5 = r11 + r10
            r8.resetAnimation(r9)
            int r10 = r12 - r4
            int r11 = r13 - r5
            if (r10 != 0) goto L29
            if (r11 != 0) goto L29
            r8.dispatchMoveFinished(r9)
            r9 = 0
            return r9
        L29:
            if (r10 == 0) goto L30
            int r10 = -r10
            float r10 = (float) r10
            r0.setTranslationX(r10)
        L30:
            if (r11 == 0) goto L37
            int r10 = -r11
            float r10 = (float) r10
            r0.setTranslationY(r10)
        L37:
            java.util.ArrayList<androidx.recyclerview.widget.DefaultItemAnimator$MoveInfo> r10 = r8.mPendingMoves
            androidx.recyclerview.widget.DefaultItemAnimator$MoveInfo r11 = new androidx.recyclerview.widget.DefaultItemAnimator$MoveInfo
            r2 = r11
            r3 = r9
            r6 = r12
            r7 = r13
            r2.<init>(r3, r4, r5, r6, r7)
            r10.add(r11)
            r9 = 1
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DefaultItemAnimator.animateMove(androidx.recyclerview.widget.RecyclerView$ViewHolder, int, int, int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void animateMoveImpl(androidx.recyclerview.widget.RecyclerView.ViewHolder r8, int r9, int r10, int r11, int r12) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r4 = r8.itemView
            int r3 = r11 - r9
            int r5 = r12 - r10
            r9 = 0
            if (r3 == 0) goto L15
            android.view.ViewPropertyAnimator r10 = r4.animate()
            r10.translationX(r9)
        L15:
            if (r5 == 0) goto L1e
            android.view.ViewPropertyAnimator r10 = r4.animate()
            r10.translationY(r9)
        L1e:
            android.view.ViewPropertyAnimator r6 = r4.animate()
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$ViewHolder> r9 = r7.mMoveAnimations
            r9.add(r8)
            long r9 = r7.getMoveDuration()
            android.view.ViewPropertyAnimator r9 = r6.setDuration(r9)
            androidx.recyclerview.widget.DefaultItemAnimator$6 r10 = new androidx.recyclerview.widget.DefaultItemAnimator$6
            r0 = r10
            r1 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            android.view.ViewPropertyAnimator r8 = r9.setListener(r10)
            r8.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DefaultItemAnimator.animateMoveImpl(androidx.recyclerview.widget.RecyclerView$ViewHolder, int, int, int, int):void");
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
    public boolean animateChange(androidx.recyclerview.widget.RecyclerView.ViewHolder r10, androidx.recyclerview.widget.RecyclerView.ViewHolder r11, int r12, int r13, int r14, int r15) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r10 != r11) goto L12
            r0 = r9
            r1 = r10
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            boolean r10 = r0.animateMove(r1, r2, r3, r4, r5)
            return r10
        L12:
            android.view.View r0 = r10.itemView
            float r0 = r0.getTranslationX()
            android.view.View r1 = r10.itemView
            float r1 = r1.getTranslationY()
            android.view.View r2 = r10.itemView
            float r2 = r2.getAlpha()
            r9.resetAnimation(r10)
            int r3 = r14 - r12
            float r3 = (float) r3
            float r3 = r3 - r0
            int r3 = (int) r3
            int r4 = r15 - r13
            float r4 = (float) r4
            float r4 = r4 - r1
            int r4 = (int) r4
            android.view.View r5 = r10.itemView
            r5.setTranslationX(r0)
            android.view.View r0 = r10.itemView
            r0.setTranslationY(r1)
            android.view.View r0 = r10.itemView
            r0.setAlpha(r2)
            if (r11 == 0) goto L59
            r9.resetAnimation(r11)
            android.view.View r0 = r11.itemView
            int r1 = -r3
            float r1 = (float) r1
            r0.setTranslationX(r1)
            android.view.View r0 = r11.itemView
            int r1 = -r4
            float r1 = (float) r1
            r0.setTranslationY(r1)
            android.view.View r0 = r11.itemView
            r1 = 0
            r0.setAlpha(r1)
        L59:
            java.util.ArrayList<androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo> r0 = r9.mPendingChanges
            androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo r8 = new androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo
            r1 = r8
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r0.add(r8)
            r10 = 1
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DefaultItemAnimator.animateChange(androidx.recyclerview.widget.RecyclerView$ViewHolder, androidx.recyclerview.widget.RecyclerView$ViewHolder, int, int, int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void animateChangeImpl(androidx.recyclerview.widget.DefaultItemAnimator.ChangeInfo r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r7.oldHolder
            r1 = 0
            if (r0 != 0) goto Lc
            r0 = r1
            goto Le
        Lc:
            android.view.View r0 = r0.itemView
        Le:
            androidx.recyclerview.widget.RecyclerView$ViewHolder r2 = r7.newHolder
            if (r2 == 0) goto L14
            android.view.View r1 = r2.itemView
        L14:
            r2 = 0
            if (r0 == 0) goto L4c
            android.view.ViewPropertyAnimator r3 = r0.animate()
            long r4 = r6.getChangeDuration()
            android.view.ViewPropertyAnimator r3 = r3.setDuration(r4)
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$ViewHolder> r4 = r6.mChangeAnimations
            androidx.recyclerview.widget.RecyclerView$ViewHolder r5 = r7.oldHolder
            r4.add(r5)
            int r4 = r7.toX
            int r5 = r7.fromX
            int r4 = r4 - r5
            float r4 = (float) r4
            r3.translationX(r4)
            int r4 = r7.toY
            int r5 = r7.fromY
            int r4 = r4 - r5
            float r4 = (float) r4
            r3.translationY(r4)
            android.view.ViewPropertyAnimator r4 = r3.alpha(r2)
            androidx.recyclerview.widget.DefaultItemAnimator$7 r5 = new androidx.recyclerview.widget.DefaultItemAnimator$7
            r5.<init>(r6, r7, r3, r0)
            android.view.ViewPropertyAnimator r0 = r4.setListener(r5)
            r0.start()
        L4c:
            if (r1 == 0) goto L7b
            android.view.ViewPropertyAnimator r0 = r1.animate()
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$ViewHolder> r3 = r6.mChangeAnimations
            androidx.recyclerview.widget.RecyclerView$ViewHolder r4 = r7.newHolder
            r3.add(r4)
            android.view.ViewPropertyAnimator r3 = r0.translationX(r2)
            android.view.ViewPropertyAnimator r2 = r3.translationY(r2)
            long r3 = r6.getChangeDuration()
            android.view.ViewPropertyAnimator r2 = r2.setDuration(r3)
            r3 = 1065353216(0x3f800000, float:1.0)
            android.view.ViewPropertyAnimator r2 = r2.alpha(r3)
            androidx.recyclerview.widget.DefaultItemAnimator$8 r3 = new androidx.recyclerview.widget.DefaultItemAnimator$8
            r3.<init>(r6, r7, r0, r1)
            android.view.ViewPropertyAnimator r7 = r2.setListener(r3)
            r7.start()
        L7b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DefaultItemAnimator.animateChangeImpl(androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void endChangeAnimation(java.util.List<androidx.recyclerview.widget.DefaultItemAnimator.ChangeInfo> r4, androidx.recyclerview.widget.RecyclerView.ViewHolder r5) {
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
            androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo r1 = (androidx.recyclerview.widget.DefaultItemAnimator.ChangeInfo) r1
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DefaultItemAnimator.endChangeAnimation(java.util.List, androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void endChangeAnimationIfNecessary(androidx.recyclerview.widget.DefaultItemAnimator.ChangeInfo r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DefaultItemAnimator.endChangeAnimationIfNecessary(androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean endChangeAnimationIfNecessary(androidx.recyclerview.widget.DefaultItemAnimator.ChangeInfo r5, androidx.recyclerview.widget.RecyclerView.ViewHolder r6) {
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
            r5.setAlpha(r0)
            android.view.View r5 = r6.itemView
            r0 = 0
            r5.setTranslationX(r0)
            android.view.View r5 = r6.itemView
            r5.setTranslationY(r0)
            r4.dispatchChangeFinished(r6, r3)
            return r1
        L2c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DefaultItemAnimator.endChangeAnimationIfNecessary(androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo, androidx.recyclerview.widget.RecyclerView$ViewHolder):boolean");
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
    public void endAnimation(androidx.recyclerview.widget.RecyclerView.ViewHolder r8) {
        /*
            Method dump skipped, instruction units count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DefaultItemAnimator.endAnimation(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void resetAnimation(androidx.recyclerview.widget.RecyclerView.ViewHolder r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.animation.TimeInterpolator r0 = androidx.recyclerview.widget.DefaultItemAnimator.sDefaultInterpolator
            if (r0 != 0) goto L14
            android.animation.ValueAnimator r0 = new android.animation.ValueAnimator
            r0.<init>()
            android.animation.TimeInterpolator r0 = r0.getInterpolator()
            androidx.recyclerview.widget.DefaultItemAnimator.sDefaultInterpolator = r0
        L14:
            android.view.View r0 = r3.itemView
            android.view.ViewPropertyAnimator r0 = r0.animate()
            android.animation.TimeInterpolator r1 = androidx.recyclerview.widget.DefaultItemAnimator.sDefaultInterpolator
            r0.setInterpolator(r1)
            r2.endAnimation(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DefaultItemAnimator.resetAnimation(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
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
            java.util.ArrayList<androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo> r0 = r1.mPendingChanges
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L60
            java.util.ArrayList<androidx.recyclerview.widget.DefaultItemAnimator$MoveInfo> r0 = r1.mPendingMoves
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
            java.util.ArrayList<java.util.ArrayList<androidx.recyclerview.widget.DefaultItemAnimator$MoveInfo>> r0 = r1.mMovesList
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L60
            java.util.ArrayList<java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$ViewHolder>> r0 = r1.mAdditionsList
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L60
            java.util.ArrayList<java.util.ArrayList<androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo>> r0 = r1.mChangesList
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DefaultItemAnimator.isRunning():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void dispatchFinishedWhenDone() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DefaultItemAnimator.dispatchFinishedWhenDone():void");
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
            Method dump skipped, instruction units count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DefaultItemAnimator.endAnimations():void");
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
            android.view.ViewPropertyAnimator r1 = r1.animate()
            r1.cancel()
            int r0 = r0 + (-1)
            goto Lb
        L1f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DefaultItemAnimator.cancelAll(java.util.List):void");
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
    public boolean canReuseUpdatedViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r2, java.util.List<java.lang.Object> r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L14
            boolean r2 = super.canReuseUpdatedViewHolder(r2, r3)
            if (r2 == 0) goto L12
            goto L14
        L12:
            r2 = 0
            goto L15
        L14:
            r2 = 1
        L15:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DefaultItemAnimator.canReuseUpdatedViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, java.util.List):boolean");
    }
}
