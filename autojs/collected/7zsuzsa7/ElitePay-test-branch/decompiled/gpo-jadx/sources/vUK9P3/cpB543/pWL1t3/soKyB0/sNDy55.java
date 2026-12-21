package vUK9P3.cpB543.pWL1t3.soKyB0;

import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.core.widget.ScrollerCompat;

/* JADX INFO: loaded from: classes.dex */
public class sNDy55 {
    private static final int BASE_SETTLE_DURATION = 256;
    public static final int DIRECTION_ALL = 3;
    public static final int DIRECTION_HORIZONTAL = 1;
    public static final int DIRECTION_VERTICAL = 2;
    public static final int EDGE_ALL = 15;
    public static final int EDGE_BOTTOM = 8;
    public static final int EDGE_LEFT = 1;
    public static final int EDGE_RIGHT = 2;
    public static final int EDGE_SIZE = 20;
    public static final int EDGE_TOP = 4;
    public static final int INVALID_POINTER = -1;
    private static final int MAX_SETTLE_DURATION = 600;
    public static final int STATE_DRAGGING = 1;
    public static final int STATE_IDLE = 0;
    public static final int STATE_SETTLING = 2;
    private static final String TAG;
    private static final Interpolator sInterpolator;
    private boolean isFull;
    private int mActivePointerId;
    private final havKA1 mCallback;
    private View mCapturedView;
    private int mDragState;
    private int[] mEdgeDragsInProgress;
    private int[] mEdgeDragsLocked;
    private int mEdgeSize;
    private int[] mInitialEdgeTouched;
    private float[] mInitialMotionX;
    private float[] mInitialMotionY;
    private float[] mLastMotionX;
    private float[] mLastMotionY;
    private float mMaxVelocity;
    private float mMinVelocity;
    private final ViewGroup mParentView;
    private int mPointersDown;
    private boolean mReleaseInProgress;
    private ScrollerCompat mScroller;
    private final Runnable mSetIdleRunnable;
    private int mTouchSlop;
    private int mTrackingEdges;
    private VelocityTracker mVelocityTracker;

    public static abstract class havKA1 {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public havKA1() {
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.havKA1.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int clampViewPositionHorizontal(android.view.View r2, int r3, int r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2 = 0
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.havKA1.clampViewPositionHorizontal(android.view.View, int, int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int clampViewPositionVertical(android.view.View r2, int r3, int r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2 = 0
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.havKA1.clampViewPositionVertical(android.view.View, int, int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int getOrderedChildIndex(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.havKA1.getOrderedChildIndex(int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int getViewHorizontalDragRange(android.view.View r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2 = 0
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.havKA1.getViewHorizontalDragRange(android.view.View):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int getViewVerticalDragRange(android.view.View r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2 = 0
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.havKA1.getViewVerticalDragRange(android.view.View):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void onEdgeDragStarted(int r2, int r3) {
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.havKA1.onEdgeDragStarted(int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean onEdgeLock(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2 = 0
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.havKA1.onEdgeLock(int):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void onEdgeTouched(int r2, int r3) {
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.havKA1.onEdgeTouched(int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void onViewCaptured(android.view.View r2, int r3) {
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.havKA1.onViewCaptured(android.view.View, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void onViewDragStateChanged(int r2) {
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.havKA1.onViewDragStateChanged(int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void onViewPositionChanged(android.view.View r2, int r3, int r4, int r5, int r6) {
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.havKA1.onViewPositionChanged(android.view.View, int, int, int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void onViewReleased(android.view.View r2, float r3, float r4) {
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.havKA1.onViewReleased(android.view.View, float, float):void");
        }

        public abstract boolean tryCaptureView(View view, int i);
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
            r1 = 0
            java.lang.String r0 = "npn"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.TAG = r0
            goto Le
        La:
            r0 = 1
            if (r0 == 0) goto La
            goto Le
        Le:
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55$1 r0 = new vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55$1
            r0.<init>()
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.sInterpolator = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private sNDy55(android.content.Context r2, android.view.ViewGroup r3, vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.havKA1 r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = -1
            r1.mActivePointerId = r0
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55$2 r0 = new vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55$2
            r0.<init>(r1)
            r1.mSetIdleRunnable = r0
            if (r3 == 0) goto L5a
            if (r4 == 0) goto L4e
            r1.mParentView = r3
            r1.mCallback = r4
            android.view.ViewConfiguration r3 = android.view.ViewConfiguration.get(r2)
            android.content.res.Resources r4 = r2.getResources()
            android.util.DisplayMetrics r4 = r4.getDisplayMetrics()
            float r4 = r4.density
            r0 = 1101004800(0x41a00000, float:20.0)
            float r4 = r4 * r0
            r0 = 1056964608(0x3f000000, float:0.5)
            float r4 = r4 + r0
            int r4 = (int) r4
            r1.mEdgeSize = r4
            int r4 = r3.getScaledTouchSlop()
            r1.mTouchSlop = r4
            int r4 = r3.getScaledMaximumFlingVelocity()
            float r4 = (float) r4
            r1.mMaxVelocity = r4
            int r3 = r3.getScaledMinimumFlingVelocity()
            float r3 = (float) r3
            r1.mMinVelocity = r3
            android.view.animation.Interpolator r3 = vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.sInterpolator
            androidx.core.widget.ScrollerCompat r2 = androidx.core.widget.ScrollerCompat.create(r2, r3)
            r1.mScroller = r2
            return
        L4e:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "npD"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r2.<init>(r3)
            throw r2
        L5a:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "np7"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.<init>(android.content.Context, android.view.ViewGroup, vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55$havKA1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private sNDy55(android.content.Context r2, android.view.ViewGroup r3, vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.havKA1 r4, boolean r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = -1
            r1.mActivePointerId = r0
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55$2 r0 = new vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55$2
            r0.<init>(r1)
            r1.mSetIdleRunnable = r0
            r1.isFull = r5
            if (r3 == 0) goto L5c
            if (r4 == 0) goto L50
            r1.mParentView = r3
            r1.mCallback = r4
            android.view.ViewConfiguration r3 = android.view.ViewConfiguration.get(r2)
            android.content.res.Resources r4 = r2.getResources()
            android.util.DisplayMetrics r4 = r4.getDisplayMetrics()
            float r4 = r4.density
            r5 = 1101004800(0x41a00000, float:20.0)
            float r4 = r4 * r5
            r5 = 1056964608(0x3f000000, float:0.5)
            float r4 = r4 + r5
            int r4 = (int) r4
            r1.mEdgeSize = r4
            int r4 = r3.getScaledTouchSlop()
            r1.mTouchSlop = r4
            int r4 = r3.getScaledMaximumFlingVelocity()
            float r4 = (float) r4
            r1.mMaxVelocity = r4
            int r3 = r3.getScaledMinimumFlingVelocity()
            float r3 = (float) r3
            r1.mMinVelocity = r3
            android.view.animation.Interpolator r3 = vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.sInterpolator
            androidx.core.widget.ScrollerCompat r2 = androidx.core.widget.ScrollerCompat.create(r2, r3)
            r1.mScroller = r2
            return
        L50:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "np8"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r2.<init>(r3)
            throw r2
        L5c:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "npe"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.<init>(android.content.Context, android.view.ViewGroup, vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55$havKA1, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean checkNewEdgeDrag(float r4, float r5, int r6, int r7) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r4 = java.lang.Math.abs(r4)
            float r5 = java.lang.Math.abs(r5)
            int[] r0 = r3.mInitialEdgeTouched
            r0 = r0[r6]
            r0 = r0 & r7
            r1 = 0
            if (r0 != r7) goto L5b
            int r0 = r3.mTrackingEdges
            r0 = r0 & r7
            if (r0 == 0) goto L5b
            int[] r0 = r3.mEdgeDragsLocked
            r0 = r0[r6]
            r0 = r0 & r7
            if (r0 == r7) goto L5b
            int[] r0 = r3.mEdgeDragsInProgress
            r0 = r0[r6]
            r0 = r0 & r7
            if (r0 == r7) goto L5b
            int r0 = r3.mTouchSlop
            float r2 = (float) r0
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 > 0) goto L35
            float r0 = (float) r0
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 > 0) goto L35
            goto L5b
        L35:
            r0 = 1056964608(0x3f000000, float:0.5)
            float r5 = r5 * r0
            int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r5 >= 0) goto L4c
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55$havKA1 r5 = r3.mCallback
            boolean r5 = r5.onEdgeLock(r7)
            if (r5 == 0) goto L4c
            int[] r4 = r3.mEdgeDragsLocked
            r5 = r4[r6]
            r5 = r5 | r7
            r4[r6] = r5
            return r1
        L4c:
            int[] r5 = r3.mEdgeDragsInProgress
            r5 = r5[r6]
            r5 = r5 & r7
            if (r5 != 0) goto L5b
            int r5 = r3.mTouchSlop
            float r5 = (float) r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L5b
            r1 = 1
        L5b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.checkNewEdgeDrag(float, float, int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean checkTouchSlop(android.view.View r5, float r6, float r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r5 != 0) goto L9
            return r0
        L9:
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55$havKA1 r1 = r4.mCallback
            int r1 = r1.getViewHorizontalDragRange(r5)
            r2 = 1
            if (r1 <= 0) goto L14
            r1 = r2
            goto L15
        L14:
            r1 = r0
        L15:
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55$havKA1 r3 = r4.mCallback
            int r5 = r3.getViewVerticalDragRange(r5)
            if (r5 <= 0) goto L1f
            r5 = r2
            goto L20
        L1f:
            r5 = r0
        L20:
            if (r1 == 0) goto L31
            if (r5 == 0) goto L31
            float r6 = r6 * r6
            float r7 = r7 * r7
            float r6 = r6 + r7
            int r5 = r4.mTouchSlop
            int r5 = r5 * r5
            float r5 = (float) r5
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 <= 0) goto L30
            r0 = r2
        L30:
            return r0
        L31:
            if (r1 == 0) goto L40
            float r5 = java.lang.Math.abs(r6)
            int r6 = r4.mTouchSlop
            float r6 = (float) r6
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 <= 0) goto L3f
            r0 = r2
        L3f:
            return r0
        L40:
            if (r5 == 0) goto L4e
            float r5 = java.lang.Math.abs(r7)
            int r6 = r4.mTouchSlop
            float r6 = (float) r6
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 <= 0) goto L4e
            r0 = r2
        L4e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.checkTouchSlop(android.view.View, float, float):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private float clampMag(float r3, float r4, float r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = java.lang.Math.abs(r3)
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            r1 = 0
            if (r4 >= 0) goto Lf
            return r1
        Lf:
            int r4 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r4 <= 0) goto L1a
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 <= 0) goto L18
            goto L19
        L18:
            float r5 = -r5
        L19:
            return r5
        L1a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.clampMag(float, float, float):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int clampMag(int r2, int r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = java.lang.Math.abs(r2)
            if (r0 >= r3) goto Ld
            r2 = 0
            return r2
        Ld:
            if (r0 <= r4) goto L14
            if (r2 <= 0) goto L12
            goto L13
        L12:
            int r4 = -r4
        L13:
            return r4
        L14:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.clampMag(int, int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void clearMotionHistory() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float[] r0 = r2.mInitialMotionX
            if (r0 != 0) goto La
            return
        La:
            r1 = 0
            java.util.Arrays.fill(r0, r1)
            float[] r0 = r2.mInitialMotionY
            java.util.Arrays.fill(r0, r1)
            float[] r0 = r2.mLastMotionX
            java.util.Arrays.fill(r0, r1)
            float[] r0 = r2.mLastMotionY
            java.util.Arrays.fill(r0, r1)
            int[] r0 = r2.mInitialEdgeTouched
            r1 = 0
            java.util.Arrays.fill(r0, r1)
            int[] r0 = r2.mEdgeDragsInProgress
            java.util.Arrays.fill(r0, r1)
            int[] r0 = r2.mEdgeDragsLocked
            java.util.Arrays.fill(r0, r1)
            r2.mPointersDown = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.clearMotionHistory():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void clearMotionHistory(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float[] r0 = r2.mInitialMotionX
            if (r0 != 0) goto La
            return
        La:
            r1 = 0
            r0[r3] = r1
            float[] r0 = r2.mInitialMotionY
            r0[r3] = r1
            float[] r0 = r2.mLastMotionX
            r0[r3] = r1
            float[] r0 = r2.mLastMotionY
            r0[r3] = r1
            int[] r0 = r2.mInitialEdgeTouched
            r1 = 0
            r0[r3] = r1
            int[] r0 = r2.mEdgeDragsInProgress
            r0[r3] = r1
            int[] r0 = r2.mEdgeDragsLocked
            r0[r3] = r1
            int r0 = r2.mPointersDown
            r1 = 1
            int r3 = r1 << r3
            int r3 = ~r3
            r3 = r3 & r0
            r2.mPointersDown = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.clearMotionHistory(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int computeAxisDuration(int r4, int r5, int r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 != 0) goto L9
            r4 = 0
            return r4
        L9:
            android.view.ViewGroup r0 = r3.mParentView
            int r0 = r0.getWidth()
            int r1 = r0 / 2
            int r2 = java.lang.Math.abs(r4)
            float r2 = (float) r2
            float r0 = (float) r0
            float r2 = r2 / r0
            r0 = 1065353216(0x3f800000, float:1.0)
            float r2 = java.lang.Math.min(r0, r2)
            float r1 = (float) r1
            float r2 = r3.distanceInfluenceForSnapDuration(r2)
            float r2 = r2 * r1
            float r1 = r1 + r2
            int r5 = java.lang.Math.abs(r5)
            if (r5 <= 0) goto L3b
            float r4 = (float) r5
            float r1 = r1 / r4
            float r4 = java.lang.Math.abs(r1)
            r5 = 1148846080(0x447a0000, float:1000.0)
            float r4 = r4 * r5
            int r4 = java.lang.Math.round(r4)
            int r4 = r4 * 4
            goto L47
        L3b:
            int r4 = java.lang.Math.abs(r4)
            float r4 = (float) r4
            float r5 = (float) r6
            float r4 = r4 / r5
            float r4 = r4 + r0
            r5 = 1132462080(0x43800000, float:256.0)
            float r4 = r4 * r5
            int r4 = (int) r4
        L47:
            r5 = 600(0x258, float:8.41E-43)
            int r4 = java.lang.Math.min(r4, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.computeAxisDuration(int, int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int computeSettleDuration(android.view.View r7, int r8, int r9, int r10, int r11) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r6.mMinVelocity
            int r0 = (int) r0
            float r1 = r6.mMaxVelocity
            int r1 = (int) r1
            int r10 = r6.clampMag(r10, r0, r1)
            float r0 = r6.mMinVelocity
            int r0 = (int) r0
            float r1 = r6.mMaxVelocity
            int r1 = (int) r1
            int r11 = r6.clampMag(r11, r0, r1)
            int r0 = java.lang.Math.abs(r8)
            int r1 = java.lang.Math.abs(r9)
            int r2 = java.lang.Math.abs(r10)
            int r3 = java.lang.Math.abs(r11)
            int r4 = r2 + r3
            int r5 = r0 + r1
            if (r10 == 0) goto L32
            float r0 = (float) r2
            float r2 = (float) r4
            goto L34
        L32:
            float r0 = (float) r0
            float r2 = (float) r5
        L34:
            float r0 = r0 / r2
            if (r11 == 0) goto L3a
            float r1 = (float) r3
            float r2 = (float) r4
            goto L3c
        L3a:
            float r1 = (float) r1
            float r2 = (float) r5
        L3c:
            float r1 = r1 / r2
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55$havKA1 r2 = r6.mCallback
            int r2 = r2.getViewHorizontalDragRange(r7)
            int r8 = r6.computeAxisDuration(r8, r10, r2)
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55$havKA1 r10 = r6.mCallback
            int r7 = r10.getViewVerticalDragRange(r7)
            int r7 = r6.computeAxisDuration(r9, r11, r7)
            float r8 = (float) r8
            float r8 = r8 * r0
            float r7 = (float) r7
            float r7 = r7 * r1
            float r8 = r8 + r7
            int r7 = (int) r8
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.computeSettleDuration(android.view.View, int, int, int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55 create(android.view.ViewGroup r1, float r2, vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.havKA1 r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55 r1 = create(r1, r3)
            int r3 = r1.mTouchSlop
            float r3 = (float) r3
            r0 = 1065353216(0x3f800000, float:1.0)
            float r0 = r0 / r2
            float r3 = r3 * r0
            int r2 = (int) r3
            r1.mTouchSlop = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.create(android.view.ViewGroup, float, vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55$havKA1):vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55 create(android.view.ViewGroup r2, vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.havKA1 r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55 r0 = new vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55
            android.content.Context r1 = r2.getContext()
            r0.<init>(r1, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.create(android.view.ViewGroup, vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55$havKA1):vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55 create(android.view.ViewGroup r2, vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.havKA1 r3, boolean r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55 r0 = new vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55
            android.content.Context r1 = r2.getContext()
            r0.<init>(r1, r2, r3, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.create(android.view.ViewGroup, vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55$havKA1, boolean):vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void dispatchViewReleased(float r4, float r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r3.mReleaseInProgress = r0
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55$havKA1 r1 = r3.mCallback
            android.view.View r2 = r3.mCapturedView
            r1.onViewReleased(r2, r4, r5)
            r4 = 0
            r3.mReleaseInProgress = r4
            int r5 = r3.mDragState
            if (r5 != r0) goto L19
            r3.setDragState(r4)
        L19:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.dispatchViewReleased(float, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private float distanceInfluenceForSnapDuration(float r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1056964608(0x3f000000, float:0.5)
            float r5 = r5 - r0
            double r0 = (double) r5
            r2 = 4602160705557665991(0x3fde28c7460698c7, double:0.4712389167638204)
            double r0 = r0 * r2
            float r5 = (float) r0
            double r0 = (double) r5
            double r0 = java.lang.Math.sin(r0)
            float r5 = (float) r0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.distanceInfluenceForSnapDuration(float):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void dragTo(int r11, int r12, int r13, int r14) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r10.mCapturedView
            int r0 = r0.getLeft()
            android.view.View r1 = r10.mCapturedView
            int r1 = r1.getTop()
            if (r13 == 0) goto L22
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55$havKA1 r2 = r10.mCallback
            android.view.View r3 = r10.mCapturedView
            int r11 = r2.clampViewPositionHorizontal(r3, r11, r13)
            android.view.View r2 = r10.mCapturedView
            int r3 = r11 - r0
            r2.offsetLeftAndRight(r3)
        L22:
            r6 = r11
            if (r14 == 0) goto L34
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55$havKA1 r11 = r10.mCallback
            android.view.View r2 = r10.mCapturedView
            int r12 = r11.clampViewPositionVertical(r2, r12, r14)
            android.view.View r11 = r10.mCapturedView
            int r2 = r12 - r1
            r11.offsetTopAndBottom(r2)
        L34:
            r7 = r12
            if (r13 != 0) goto L39
            if (r14 == 0) goto L44
        L39:
            int r8 = r6 - r0
            int r9 = r7 - r1
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55$havKA1 r4 = r10.mCallback
            android.view.View r5 = r10.mCapturedView
            r4.onViewPositionChanged(r5, r6, r7, r8, r9)
        L44:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.dragTo(int, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void ensureMotionHistorySizeForId(int r10) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float[] r0 = r9.mInitialMotionX
            if (r0 == 0) goto Lc
            int r1 = r0.length
            if (r1 > r10) goto L55
        Lc:
            int r10 = r10 + 1
            float[] r1 = new float[r10]
            float[] r2 = new float[r10]
            float[] r3 = new float[r10]
            float[] r4 = new float[r10]
            int[] r5 = new int[r10]
            int[] r6 = new int[r10]
            int[] r10 = new int[r10]
            if (r0 == 0) goto L47
            int r7 = r0.length
            r8 = 0
            java.lang.System.arraycopy(r0, r8, r1, r8, r7)
            float[] r0 = r9.mInitialMotionY
            int r7 = r0.length
            java.lang.System.arraycopy(r0, r8, r2, r8, r7)
            float[] r0 = r9.mLastMotionX
            int r7 = r0.length
            java.lang.System.arraycopy(r0, r8, r3, r8, r7)
            float[] r0 = r9.mLastMotionY
            int r7 = r0.length
            java.lang.System.arraycopy(r0, r8, r4, r8, r7)
            int[] r0 = r9.mInitialEdgeTouched
            int r7 = r0.length
            java.lang.System.arraycopy(r0, r8, r5, r8, r7)
            int[] r0 = r9.mEdgeDragsInProgress
            int r7 = r0.length
            java.lang.System.arraycopy(r0, r8, r6, r8, r7)
            int[] r0 = r9.mEdgeDragsLocked
            int r7 = r0.length
            java.lang.System.arraycopy(r0, r8, r10, r8, r7)
        L47:
            r9.mInitialMotionX = r1
            r9.mInitialMotionY = r2
            r9.mLastMotionX = r3
            r9.mLastMotionY = r4
            r9.mInitialEdgeTouched = r5
            r9.mEdgeDragsInProgress = r6
            r9.mEdgeDragsLocked = r10
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.ensureMotionHistorySizeForId(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean forceSettleCapturedViewAt(int r11, int r12, int r13, int r14) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r10.mCapturedView
            int r2 = r0.getLeft()
            android.view.View r0 = r10.mCapturedView
            int r3 = r0.getTop()
            int r11 = r11 - r2
            int r12 = r12 - r3
            if (r11 != 0) goto L21
            if (r12 != 0) goto L21
            androidx.core.widget.ScrollerCompat r11 = r10.mScroller
            r11.abortAnimation()
            r11 = 0
            r10.setDragState(r11)
            return r11
        L21:
            android.view.View r5 = r10.mCapturedView
            r4 = r10
            r6 = r11
            r7 = r12
            r8 = r13
            r9 = r14
            int r6 = r4.computeSettleDuration(r5, r6, r7, r8, r9)
            androidx.core.widget.ScrollerCompat r1 = r10.mScroller
            r4 = r11
            r5 = r12
            r1.startScroll(r2, r3, r4, r5, r6)
            r11 = 2
            r10.setDragState(r11)
            r11 = 1
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.forceSettleCapturedViewAt(int, int, int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void releaseViewForPointerUp() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.VelocityTracker r0 = r4.mVelocityTracker
            r1 = 1000(0x3e8, float:1.401E-42)
            float r2 = r4.mMaxVelocity
            r0.computeCurrentVelocity(r1, r2)
            android.view.VelocityTracker r0 = r4.mVelocityTracker
            int r1 = r4.mActivePointerId
            float r0 = androidx.core.view.VelocityTrackerCompat.getXVelocity(r0, r1)
            float r1 = r4.mMinVelocity
            float r2 = r4.mMaxVelocity
            float r0 = r4.clampMag(r0, r1, r2)
            android.view.VelocityTracker r1 = r4.mVelocityTracker
            int r2 = r4.mActivePointerId
            float r1 = androidx.core.view.VelocityTrackerCompat.getYVelocity(r1, r2)
            float r2 = r4.mMinVelocity
            float r3 = r4.mMaxVelocity
            float r1 = r4.clampMag(r1, r2, r3)
            r4.dispatchViewReleased(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.releaseViewForPointerUp():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void reportNewEdgeDrags(float r3, float r4, int r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            boolean r0 = r2.checkNewEdgeDrag(r3, r4, r5, r0)
            r1 = 4
            boolean r1 = r2.checkNewEdgeDrag(r4, r3, r5, r1)
            if (r1 == 0) goto L13
            r0 = r0 | 4
        L13:
            r1 = 2
            boolean r1 = r2.checkNewEdgeDrag(r3, r4, r5, r1)
            if (r1 == 0) goto L1c
            r0 = r0 | 2
        L1c:
            r1 = 8
            boolean r3 = r2.checkNewEdgeDrag(r4, r3, r5, r1)
            if (r3 == 0) goto L26
            r0 = r0 | 8
        L26:
            if (r0 == 0) goto L34
            int[] r3 = r2.mEdgeDragsInProgress
            r4 = r3[r5]
            r4 = r4 | r0
            r3[r5] = r4
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55$havKA1 r3 = r2.mCallback
            r3.onEdgeDragStarted(r0, r5)
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.reportNewEdgeDrags(float, float, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void saveInitialMotion(float r3, float r4, int r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.ensureMotionHistorySizeForId(r5)
            float[] r0 = r2.mInitialMotionX
            float[] r1 = r2.mLastMotionX
            r1[r5] = r3
            r0[r5] = r3
            float[] r0 = r2.mInitialMotionY
            float[] r1 = r2.mLastMotionY
            r1[r5] = r4
            r0[r5] = r4
            boolean r0 = r2.isFull
            if (r0 == 0) goto L25
            int[] r3 = r2.mInitialEdgeTouched
            int r4 = r2.tVUys7()
            r3[r5] = r4
            goto L2f
        L25:
            int[] r0 = r2.mInitialEdgeTouched
            int r3 = (int) r3
            int r4 = (int) r4
            int r3 = r2.tVUys7(r3, r4)
            r0[r5] = r3
        L2f:
            int r3 = r2.mPointersDown
            r4 = 1
            int r4 = r4 << r5
            r3 = r3 | r4
            r2.mPointersDown = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.saveInitialMotion(float, float, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void saveLastMotion(android.view.MotionEvent r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = androidx.core.view.MotionEventCompat.getPointerCount(r7)
            r1 = 0
        La:
            if (r1 >= r0) goto L23
            int r2 = androidx.core.view.MotionEventCompat.getPointerId(r7, r1)
            float r3 = androidx.core.view.MotionEventCompat.getX(r7, r1)
            float r4 = androidx.core.view.MotionEventCompat.getY(r7, r1)
            float[] r5 = r6.mLastMotionX
            r5[r2] = r3
            float[] r3 = r6.mLastMotionY
            r3[r2] = r4
            int r1 = r1 + 1
            goto La
        L23:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.saveLastMotion(android.view.MotionEvent):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int tVUys7(int r4, int r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.ViewGroup r0 = r3.mParentView
            int r0 = r0.getLeft()
            int r1 = r3.mEdgeSize
            int r0 = r0 + r1
            if (r4 >= r0) goto L12
            r0 = 1
            goto L13
        L12:
            r0 = 0
        L13:
            android.view.ViewGroup r1 = r3.mParentView
            int r1 = r1.getTop()
            int r2 = r3.mEdgeSize
            int r1 = r1 + r2
            if (r5 >= r1) goto L1f
            r0 = 4
        L1f:
            android.view.ViewGroup r1 = r3.mParentView
            int r1 = r1.getRight()
            int r2 = r3.mEdgeSize
            int r1 = r1 - r2
            if (r4 <= r1) goto L2b
            r0 = 2
        L2b:
            android.view.ViewGroup r4 = r3.mParentView
            int r4 = r4.getBottom()
            int r1 = r3.mEdgeSize
            int r4 = r4 - r1
            if (r5 <= r4) goto L38
            r0 = 8
        L38:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.tVUys7(int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void abort() {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r9.cancel()
            int r0 = r9.mDragState
            r1 = 2
            if (r0 != r1) goto L35
            androidx.core.widget.ScrollerCompat r0 = r9.mScroller
            int r0 = r0.getCurrX()
            androidx.core.widget.ScrollerCompat r1 = r9.mScroller
            int r1 = r1.getCurrY()
            androidx.core.widget.ScrollerCompat r2 = r9.mScroller
            r2.abortAnimation()
            androidx.core.widget.ScrollerCompat r2 = r9.mScroller
            int r5 = r2.getCurrX()
            androidx.core.widget.ScrollerCompat r2 = r9.mScroller
            int r6 = r2.getCurrY()
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55$havKA1 r3 = r9.mCallback
            android.view.View r4 = r9.mCapturedView
            int r7 = r5 - r0
            int r8 = r6 - r1
            r3.onViewPositionChanged(r4, r5, r6, r7, r8)
        L35:
            r0 = 0
            r9.setDragState(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.abort():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected boolean canScroll(android.view.View r14, boolean r15, int r16, int r17, int r18, int r19) {
        /*
            r13 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r14
            boolean r1 = r0 instanceof android.view.ViewGroup
            r2 = 1
            if (r1 == 0) goto L59
            r1 = r0
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            int r3 = r14.getScrollX()
            int r4 = r14.getScrollY()
            int r5 = r1.getChildCount()
            int r5 = r5 - r2
        L1b:
            if (r5 < 0) goto L59
            android.view.View r7 = r1.getChildAt(r5)
            int r6 = r18 + r3
            int r8 = r7.getLeft()
            if (r6 < r8) goto L56
            int r8 = r7.getRight()
            if (r6 >= r8) goto L56
            int r8 = r19 + r4
            int r9 = r7.getTop()
            if (r8 < r9) goto L56
            int r9 = r7.getBottom()
            if (r8 >= r9) goto L56
            int r9 = r7.getLeft()
            int r11 = r6 - r9
            int r6 = r7.getTop()
            int r12 = r8 - r6
            r8 = 1
            r6 = r13
            r9 = r16
            r10 = r17
            boolean r6 = r6.canScroll(r7, r8, r9, r10, r11, r12)
            if (r6 == 0) goto L56
            return r2
        L56:
            int r5 = r5 + (-1)
            goto L1b
        L59:
            if (r15 == 0) goto L6e
            r1 = r16
            int r1 = -r1
            boolean r1 = androidx.core.view.ViewCompat.canScrollHorizontally(r14, r1)
            if (r1 != 0) goto L6f
            r1 = r17
            int r1 = -r1
            boolean r0 = androidx.core.view.ViewCompat.canScrollVertically(r14, r1)
            if (r0 == 0) goto L6e
            goto L6f
        L6e:
            r2 = 0
        L6f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.canScroll(android.view.View, boolean, int, int, int, int):boolean");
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
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = -1
            r1.mActivePointerId = r0
            r1.clearMotionHistory()
            android.view.VelocityTracker r0 = r1.mVelocityTracker
            if (r0 == 0) goto L15
            r0.recycle()
            r0 = 0
            r1.mVelocityTracker = r0
        L15:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.cancel():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void captureChildView(android.view.View r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.ViewParent r0 = r3.getParent()
            android.view.ViewGroup r1 = r2.mParentView
            if (r0 != r1) goto L1b
            r2.mCapturedView = r3
            r2.mActivePointerId = r4
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55$havKA1 r0 = r2.mCallback
            r0.onViewCaptured(r3, r4)
            r3 = 1
            r2.setDragState(r3)
            return
        L1b:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "npm"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r4.<init>(r0)
            android.view.ViewGroup r0 = r2.mParentView
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r0 = "npI"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.captureChildView(android.view.View, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean checkTouchSlop(int r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float[] r0 = r4.mInitialMotionX
            int r0 = r0.length
            r1 = 0
            r2 = r1
        La:
            if (r2 >= r0) goto L17
            boolean r3 = r4.checkTouchSlop(r5, r2)
            if (r3 == 0) goto L14
            r5 = 1
            return r5
        L14:
            int r2 = r2 + 1
            goto La
        L17:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.checkTouchSlop(int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean checkTouchSlop(int r7, int r8) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r6.isPointerDown(r8)
            r1 = 0
            if (r0 != 0) goto Ld
            return r1
        Ld:
            r0 = r7 & 1
            r2 = 1
            if (r0 != r2) goto L14
            r0 = r2
            goto L15
        L14:
            r0 = r1
        L15:
            r3 = 2
            r7 = r7 & r3
            if (r7 != r3) goto L1b
            r7 = r2
            goto L1c
        L1b:
            r7 = r1
        L1c:
            float[] r3 = r6.mLastMotionX
            r3 = r3[r8]
            float[] r4 = r6.mInitialMotionX
            r4 = r4[r8]
            float r3 = r3 - r4
            float[] r4 = r6.mLastMotionY
            r4 = r4[r8]
            float[] r5 = r6.mInitialMotionY
            r8 = r5[r8]
            float r4 = r4 - r8
            if (r0 == 0) goto L3f
            if (r7 == 0) goto L3f
            float r3 = r3 * r3
            float r4 = r4 * r4
            float r3 = r3 + r4
            int r7 = r6.mTouchSlop
            int r7 = r7 * r7
            float r7 = (float) r7
            int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r7 <= 0) goto L3e
            r1 = r2
        L3e:
            return r1
        L3f:
            if (r0 == 0) goto L4e
            float r7 = java.lang.Math.abs(r3)
            int r8 = r6.mTouchSlop
            float r8 = (float) r8
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 <= 0) goto L4d
            r1 = r2
        L4d:
            return r1
        L4e:
            if (r7 == 0) goto L5c
            float r7 = java.lang.Math.abs(r4)
            int r8 = r6.mTouchSlop
            float r8 = (float) r8
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 <= 0) goto L5c
            r1 = r2
        L5c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.checkTouchSlop(int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean continueSettling(boolean r12) {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r11.mDragState
            r1 = 0
            r2 = 2
            if (r0 != r2) goto L74
            androidx.core.widget.ScrollerCompat r0 = r11.mScroller
            boolean r0 = r0.computeScrollOffset()
            androidx.core.widget.ScrollerCompat r3 = r11.mScroller
            int r3 = r3.getCurrX()
            androidx.core.widget.ScrollerCompat r4 = r11.mScroller
            int r10 = r4.getCurrY()
            android.view.View r4 = r11.mCapturedView
            int r4 = r4.getLeft()
            int r8 = r3 - r4
            android.view.View r4 = r11.mCapturedView
            int r4 = r4.getTop()
            int r9 = r10 - r4
            if (r8 == 0) goto L34
            android.view.View r4 = r11.mCapturedView
            r4.offsetLeftAndRight(r8)
        L34:
            if (r9 == 0) goto L3b
            android.view.View r4 = r11.mCapturedView
            r4.offsetTopAndBottom(r9)
        L3b:
            if (r8 != 0) goto L3f
            if (r9 == 0) goto L48
        L3f:
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55$havKA1 r4 = r11.mCallback
            android.view.View r5 = r11.mCapturedView
            r6 = r3
            r7 = r10
            r4.onViewPositionChanged(r5, r6, r7, r8, r9)
        L48:
            if (r0 == 0) goto L65
            androidx.core.widget.ScrollerCompat r4 = r11.mScroller
            int r4 = r4.getFinalX()
            if (r3 != r4) goto L65
            androidx.core.widget.ScrollerCompat r3 = r11.mScroller
            int r3 = r3.getFinalY()
            if (r10 != r3) goto L65
            androidx.core.widget.ScrollerCompat r0 = r11.mScroller
            r0.abortAnimation()
            androidx.core.widget.ScrollerCompat r0 = r11.mScroller
            boolean r0 = r0.isFinished()
        L65:
            if (r0 != 0) goto L74
            if (r12 == 0) goto L71
            android.view.ViewGroup r12 = r11.mParentView
            java.lang.Runnable r0 = r11.mSetIdleRunnable
            r12.post(r0)
            goto L74
        L71:
            r11.setDragState(r1)
        L74:
            int r12 = r11.mDragState
            if (r12 != r2) goto L79
            r1 = 1
        L79:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.continueSettling(boolean):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.view.View findTopChildUnder(int r4, int r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.ViewGroup r0 = r3.mParentView
            int r0 = r0.getChildCount()
            int r0 = r0 + (-1)
        Ld:
            if (r0 < 0) goto L37
            android.view.ViewGroup r1 = r3.mParentView
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55$havKA1 r2 = r3.mCallback
            int r2 = r2.getOrderedChildIndex(r0)
            android.view.View r1 = r1.getChildAt(r2)
            int r2 = r1.getLeft()
            if (r4 < r2) goto L34
            int r2 = r1.getRight()
            if (r4 >= r2) goto L34
            int r2 = r1.getTop()
            if (r5 < r2) goto L34
            int r2 = r1.getBottom()
            if (r5 >= r2) goto L34
            return r1
        L34:
            int r0 = r0 + (-1)
            goto Ld
        L37:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.findTopChildUnder(int, int):android.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void flingCapturedView(int r11, int r12, int r13, int r14) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r10.mReleaseInProgress
            if (r0 == 0) goto L35
            androidx.core.widget.ScrollerCompat r1 = r10.mScroller
            android.view.View r0 = r10.mCapturedView
            int r2 = r0.getLeft()
            android.view.View r0 = r10.mCapturedView
            int r3 = r0.getTop()
            android.view.VelocityTracker r0 = r10.mVelocityTracker
            int r4 = r10.mActivePointerId
            float r0 = androidx.core.view.VelocityTrackerCompat.getXVelocity(r0, r4)
            int r4 = (int) r0
            android.view.VelocityTracker r0 = r10.mVelocityTracker
            int r5 = r10.mActivePointerId
            float r0 = androidx.core.view.VelocityTrackerCompat.getYVelocity(r0, r5)
            int r5 = (int) r0
            r6 = r11
            r7 = r13
            r8 = r12
            r9 = r14
            r1.fling(r2, r3, r4, r5, r6, r7, r8, r9)
            r11 = 2
            r10.setDragState(r11)
            return
        L35:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "np0"
            java.lang.String r12 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r12)
            r11.<init>(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.flingCapturedView(int, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getActivePointerId() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mActivePointerId
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.getActivePointerId():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.view.View getCapturedView() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r1.mCapturedView
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.getCapturedView():android.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getEdgeSize() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mEdgeSize
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.getEdgeSize():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getMinVelocity() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mMinVelocity
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.getMinVelocity():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getTouchSlop() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mTouchSlop
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.getTouchSlop():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getViewDragState() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mDragState
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.getViewDragState():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isCapturedViewUnder(int r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r1.mCapturedView
            boolean r2 = r1.isViewUnder(r0, r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.isCapturedViewUnder(int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isEdgeTouched(int r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r4.mInitialEdgeTouched
            int r0 = r0.length
            r1 = 0
            r2 = r1
        La:
            if (r2 >= r0) goto L17
            boolean r3 = r4.isEdgeTouched(r5, r2)
            if (r3 == 0) goto L14
            r5 = 1
            return r5
        L14:
            int r2 = r2 + 1
            goto La
        L17:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.isEdgeTouched(int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isEdgeTouched(int r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isPointerDown(r3)
            if (r0 == 0) goto L14
            int[] r0 = r1.mInitialEdgeTouched
            r3 = r0[r3]
            r2 = r2 & r3
            if (r2 == 0) goto L14
            r2 = 1
            goto L15
        L14:
            r2 = 0
        L15:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.isEdgeTouched(int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isPointerDown(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.mPointersDown
            r1 = 1
            int r3 = r1 << r3
            r3 = r3 & r0
            if (r3 == 0) goto Le
            goto Lf
        Le:
            r1 = 0
        Lf:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.isPointerDown(int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isViewUnder(android.view.View r3, int r4, int r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r3 != 0) goto L9
            return r0
        L9:
            int r1 = r3.getLeft()
            if (r4 < r1) goto L22
            int r1 = r3.getRight()
            if (r4 >= r1) goto L22
            int r4 = r3.getTop()
            if (r5 < r4) goto L22
            int r3 = r3.getBottom()
            if (r5 >= r3) goto L22
            r0 = 1
        L22:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.isViewUnder(android.view.View, int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void processTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instruction units count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.processTouchEvent(android.view.MotionEvent):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void setDragState(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mDragState
            if (r0 == r2) goto L15
            r1.mDragState = r2
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55$havKA1 r0 = r1.mCallback
            r0.onViewDragStateChanged(r2)
            if (r2 != 0) goto L15
            r2 = 0
            r1.mCapturedView = r2
        L15:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.setDragState(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setEdgeSize(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mEdgeSize = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.setEdgeSize(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setEdgeTrackingEnabled(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mTrackingEdges = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.setEdgeTrackingEnabled(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setMaxVelocity(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mMaxVelocity = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.setMaxVelocity(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setMinVelocity(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mMinVelocity = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.setMinVelocity(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setSensitivity(android.content.Context r3, float r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1065353216(0x3f800000, float:1.0)
            float r4 = java.lang.Math.min(r0, r4)
            r1 = 0
            float r4 = java.lang.Math.max(r1, r4)
            android.view.ViewConfiguration r3 = android.view.ViewConfiguration.get(r3)
            int r3 = r3.getScaledTouchSlop()
            float r3 = (float) r3
            float r0 = r0 / r4
            float r3 = r3 * r0
            int r3 = (int) r3
            r2.mTouchSlop = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.setSensitivity(android.content.Context, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean settleCapturedViewAt(int r4, int r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.mReleaseInProgress
            if (r0 == 0) goto L20
            android.view.VelocityTracker r0 = r3.mVelocityTracker
            int r1 = r3.mActivePointerId
            float r0 = androidx.core.view.VelocityTrackerCompat.getXVelocity(r0, r1)
            int r0 = (int) r0
            android.view.VelocityTracker r1 = r3.mVelocityTracker
            int r2 = r3.mActivePointerId
            float r1 = androidx.core.view.VelocityTrackerCompat.getYVelocity(r1, r2)
            int r1 = (int) r1
            boolean r4 = r3.forceSettleCapturedViewAt(r4, r5, r0, r1)
            return r4
        L20:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "npL"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.settleCapturedViewAt(int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean shouldInterceptTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instruction units count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.shouldInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean smoothSlideViewTo(android.view.View r2, int r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mCapturedView = r2
            r2 = -1
            r1.mActivePointerId = r2
            r2 = 0
            boolean r2 = r1.forceSettleCapturedViewAt(r3, r4, r2, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.smoothSlideViewTo(android.view.View, int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int tVUys7() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.tVUys7():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean tryCaptureViewForDrag(android.view.View r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r2.mCapturedView
            r1 = 1
            if (r3 != r0) goto Lf
            int r0 = r2.mActivePointerId
            if (r0 != r4) goto Lf
            return r1
        Lf:
            if (r3 == 0) goto L1f
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55$havKA1 r0 = r2.mCallback
            boolean r0 = r0.tryCaptureView(r3, r4)
            if (r0 == 0) goto L1f
            r2.mActivePointerId = r4
            r2.captureChildView(r3, r4)
            return r1
        L1f:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.tryCaptureViewForDrag(android.view.View, int):boolean");
    }
}
