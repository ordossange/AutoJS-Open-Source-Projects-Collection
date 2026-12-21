package androidx.appcompat.view;

import android.view.animation.Interpolator;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListener;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class ViewPropertyAnimatorCompatSet {
    final ArrayList<ViewPropertyAnimatorCompat> mAnimators;
    private long mDuration;
    private Interpolator mInterpolator;
    private boolean mIsStarted;
    ViewPropertyAnimatorListener mListener;
    private final ViewPropertyAnimatorListenerAdapter mProxyListener;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ViewPropertyAnimatorCompatSet() {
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
            r2.mDuration = r0
            androidx.appcompat.view.ViewPropertyAnimatorCompatSet$1 r0 = new androidx.appcompat.view.ViewPropertyAnimatorCompatSet$1
            r0.<init>(r2)
            r2.mProxyListener = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.mAnimators = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.ViewPropertyAnimatorCompatSet.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.appcompat.view.ViewPropertyAnimatorCompatSet play(androidx.core.view.ViewPropertyAnimatorCompat r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mIsStarted
            if (r0 != 0) goto Le
            java.util.ArrayList<androidx.core.view.ViewPropertyAnimatorCompat> r0 = r1.mAnimators
            r0.add(r2)
        Le:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.ViewPropertyAnimatorCompatSet.play(androidx.core.view.ViewPropertyAnimatorCompat):androidx.appcompat.view.ViewPropertyAnimatorCompatSet");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.appcompat.view.ViewPropertyAnimatorCompatSet playSequentially(androidx.core.view.ViewPropertyAnimatorCompat r3, androidx.core.view.ViewPropertyAnimatorCompat r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.core.view.ViewPropertyAnimatorCompat> r0 = r2.mAnimators
            r0.add(r3)
            long r0 = r3.getDuration()
            r4.setStartDelay(r0)
            java.util.ArrayList<androidx.core.view.ViewPropertyAnimatorCompat> r3 = r2.mAnimators
            r3.add(r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.ViewPropertyAnimatorCompatSet.playSequentially(androidx.core.view.ViewPropertyAnimatorCompat, androidx.core.view.ViewPropertyAnimatorCompat):androidx.appcompat.view.ViewPropertyAnimatorCompatSet");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void start() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r6.mIsStarted
            if (r0 == 0) goto La
            return
        La:
            java.util.ArrayList<androidx.core.view.ViewPropertyAnimatorCompat> r0 = r6.mAnimators
            java.util.Iterator r0 = r0.iterator()
        L10:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3b
            java.lang.Object r1 = r0.next()
            androidx.core.view.ViewPropertyAnimatorCompat r1 = (androidx.core.view.ViewPropertyAnimatorCompat) r1
            long r2 = r6.mDuration
            r4 = 0
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 < 0) goto L27
            r1.setDuration(r2)
        L27:
            android.view.animation.Interpolator r2 = r6.mInterpolator
            if (r2 == 0) goto L2e
            r1.setInterpolator(r2)
        L2e:
            androidx.core.view.ViewPropertyAnimatorListener r2 = r6.mListener
            if (r2 == 0) goto L37
            androidx.core.view.ViewPropertyAnimatorListenerAdapter r2 = r6.mProxyListener
            r1.setListener(r2)
        L37:
            r1.start()
            goto L10
        L3b:
            r0 = 1
            r6.mIsStarted = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.ViewPropertyAnimatorCompatSet.start():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void onAnimationsEnded() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.mIsStarted = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.ViewPropertyAnimatorCompatSet.onAnimationsEnded():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void cancel() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.mIsStarted
            if (r0 != 0) goto La
            return
        La:
            java.util.ArrayList<androidx.core.view.ViewPropertyAnimatorCompat> r0 = r2.mAnimators
            java.util.Iterator r0 = r0.iterator()
        L10:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L20
            java.lang.Object r1 = r0.next()
            androidx.core.view.ViewPropertyAnimatorCompat r1 = (androidx.core.view.ViewPropertyAnimatorCompat) r1
            r1.cancel()
            goto L10
        L20:
            r0 = 0
            r2.mIsStarted = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.ViewPropertyAnimatorCompatSet.cancel():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.appcompat.view.ViewPropertyAnimatorCompatSet setDuration(long r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mIsStarted
            if (r0 != 0) goto Lb
            r1.mDuration = r2
        Lb:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.ViewPropertyAnimatorCompatSet.setDuration(long):androidx.appcompat.view.ViewPropertyAnimatorCompatSet");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.appcompat.view.ViewPropertyAnimatorCompatSet setInterpolator(android.view.animation.Interpolator r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mIsStarted
            if (r0 != 0) goto Lb
            r1.mInterpolator = r2
        Lb:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.ViewPropertyAnimatorCompatSet.setInterpolator(android.view.animation.Interpolator):androidx.appcompat.view.ViewPropertyAnimatorCompatSet");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.appcompat.view.ViewPropertyAnimatorCompatSet setListener(androidx.core.view.ViewPropertyAnimatorListener r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mIsStarted
            if (r0 != 0) goto Lb
            r1.mListener = r2
        Lb:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.ViewPropertyAnimatorCompatSet.setListener(androidx.core.view.ViewPropertyAnimatorListener):androidx.appcompat.view.ViewPropertyAnimatorCompatSet");
    }
}
