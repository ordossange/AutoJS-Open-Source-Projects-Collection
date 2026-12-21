package vUK9P3.kbFx02.y6gpA7.qCR497;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParentHelper;
import java.util.List;
import vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.yQbaB0;
import vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1;
import vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660;
import vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05;
import vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.ddwTi2;
import vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.xocdz8;
import vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.zmHPS5;
import vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.a6P1Z1;
import vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22;
import vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.fsk3U7;
import vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.nLs2K6;
import vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.rDkYS9;
import vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1;
import vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9;
import vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.xxUSK0;

/* JADX INFO: loaded from: classes2.dex */
public class kccVi3 extends ViewGroup implements anIF22, NestedScrollingParent, NestedScrollingChild {
    protected static a6P1Z1 sFooterCreator;
    protected static nLs2K6 sHeaderCreator;
    protected static boolean sManualFooterCreator;
    protected Runnable animationRunnable;
    protected List<yQbaB0> mDelayedRunnables;
    protected boolean mDisableContentWhenLoading;
    protected boolean mDisableContentWhenRefresh;
    protected char mDragDirection;
    protected float mDragRate;
    protected boolean mEnableAutoLoadMore;
    protected boolean mEnableClipFooterWhenFixedBehind;
    protected boolean mEnableClipHeaderWhenFixedBehind;
    protected boolean mEnableFooterFollowWhenLoadFinished;
    protected boolean mEnableFooterTranslationContent;
    protected boolean mEnableHeaderTranslationContent;
    protected boolean mEnableLoadMore;
    protected boolean mEnableLoadMoreWhenContentNotFull;
    protected boolean mEnableOverScrollBounce;
    protected boolean mEnableOverScrollDrag;
    protected boolean mEnablePreviewInEditMode;
    protected boolean mEnablePureScrollMode;
    protected boolean mEnableRefresh;
    protected boolean mEnableScrollContentWhenLoaded;
    protected boolean mEnableScrollContentWhenRefreshed;
    MotionEvent mFalsifyEvent;
    protected int mFixedFooterViewId;
    protected int mFixedHeaderViewId;
    protected int mFloorDuration;
    protected int mFooterBackgroundColor;
    protected int mFooterExtendHeight;
    protected int mFooterHeight;
    protected qID660 mFooterHeightStatus;
    protected int mFooterInsetStart;
    protected boolean mFooterLocked;
    protected float mFooterMaxDragRate;
    protected boolean mFooterNeedTouchEventWhenLoading;
    protected boolean mFooterNoMoreData;
    protected float mFooterTriggerRate;
    protected Handler mHandler;
    protected int mHeaderBackgroundColor;
    protected int mHeaderExtendHeight;
    protected int mHeaderHeight;
    protected qID660 mHeaderHeightStatus;
    protected int mHeaderInsetStart;
    protected float mHeaderMaxDragRate;
    protected boolean mHeaderNeedTouchEventWhenRefreshing;
    protected float mHeaderTriggerRate;
    protected boolean mIsBeingDragged;
    protected tbT9E9 mKernel;
    protected long mLastLoadingTime;
    protected long mLastRefreshingTime;
    protected int mLastSpinner;
    protected float mLastTouchX;
    protected float mLastTouchY;
    protected xocdz8 mLoadMoreListener;
    protected boolean mManualHeaderTranslationContent;
    protected boolean mManualLoadMore;
    protected boolean mManualNestedScrolling;
    protected int mMaximumVelocity;
    protected int mMinimumVelocity;
    protected boolean mNestedScrollInProgress;
    protected NestedScrollingChildHelper mNestedScrollingChildHelper;
    protected NestedScrollingParentHelper mNestedScrollingParentHelper;
    protected ddwTi2 mOnMultiPurposeListener;
    protected Paint mPaint;
    protected int[] mParentOffsetInWindow;
    protected int[] mPrimaryColors;
    protected int mReboundDuration;
    protected Interpolator mReboundInterpolator;
    protected xxUSK0 mRefreshContent;
    protected tBaOJ1 mRefreshFooter;
    protected fsk3U7 mRefreshHeader;
    protected zmHPS5 mRefreshListener;
    protected int mScreenHeightPixels;
    protected rDkYS9 mScrollBoundaryDecider;
    protected Scroller mScroller;
    protected int mSpinner;
    protected fQTiv1 mState;
    protected boolean mSuperDispatchTouchEvent;
    protected int mTotalUnconsumed;
    protected int mTouchSlop;
    protected int mTouchSpinner;
    protected float mTouchX;
    protected float mTouchY;
    protected VelocityTracker mVelocityTracker;
    protected boolean mVerticalPermit;
    protected fQTiv1 mViceState;
    protected ValueAnimator reboundAnimator;

    /* JADX INFO: renamed from: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$10, reason: invalid class name */
    class AnonymousClass10 implements Runnable {
        final /* synthetic */ kccVi3 this$0;
        final /* synthetic */ boolean val$noMoreData;
        final /* synthetic */ boolean val$success;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        AnonymousClass10(vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2, boolean r3, boolean r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.this$0 = r2
                r1.val$success = r3
                r1.val$noMoreData = r4
                r1.<init>()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.AnonymousClass10.<init>(vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3, boolean, boolean):void");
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
                Method dump skipped, instruction units count: 227
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.AnonymousClass10.run():void");
        }
    }

    /* JADX INFO: renamed from: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$15, reason: invalid class name */
    static /* synthetic */ class AnonymousClass15 {
        static final /* synthetic */ int[] $SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState;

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
                Method dump skipped, instruction units count: 210
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.AnonymousClass15.<clinit>():void");
        }
    }

    public static class cQUAx8 extends ViewGroup.MarginLayoutParams {
        public int backgroundColor;
        public uUkK05 spinnerStyle;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public cQUAx8(int r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3)
                r2 = 0
                r1.backgroundColor = r2
                r2 = 0
                r1.spinnerStyle = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.cQUAx8.<init>(int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public cQUAx8(android.content.Context r3, android.util.AttributeSet r4) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2.<init>(r3, r4)
                r0 = 0
                r2.backgroundColor = r0
                r0 = 0
                r2.spinnerStyle = r0
                int[] r0 = vUK9P3.kbFx02.y6gpA7.qCR497.R.styleable.SmartRefreshLayout_Layout
                android.content.res.TypedArray r3 = r3.obtainStyledAttributes(r4, r0)
                int r4 = vUK9P3.kbFx02.y6gpA7.qCR497.R.styleable.SmartRefreshLayout_Layout_layout_srlBackgroundColor
                int r0 = r2.backgroundColor
                int r4 = r3.getColor(r4, r0)
                r2.backgroundColor = r4
                int r4 = vUK9P3.kbFx02.y6gpA7.qCR497.R.styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle
                boolean r4 = r3.hasValue(r4)
                if (r4 == 0) goto L3a
                vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05[] r4 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05.values()
                int r0 = vUK9P3.kbFx02.y6gpA7.qCR497.R.styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle
                vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05.Translate
                int r1 = r1.ordinal()
                int r0 = r3.getInt(r0, r1)
                r4 = r4[r0]
                r2.spinnerStyle = r4
            L3a:
                r3.recycle()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.cQUAx8.<init>(android.content.Context, android.util.AttributeSet):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public cQUAx8(android.view.ViewGroup.LayoutParams r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2)
                r2 = 0
                r1.backgroundColor = r2
                r2 = 0
                r1.spinnerStyle = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.cQUAx8.<init>(android.view.ViewGroup$LayoutParams):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public cQUAx8(android.view.ViewGroup.MarginLayoutParams r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2)
                r2 = 0
                r1.backgroundColor = r2
                r2 = 0
                r1.spinnerStyle = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.cQUAx8.<init>(android.view.ViewGroup$MarginLayoutParams):void");
        }
    }

    protected class dwP1R5 implements Runnable {
        int mFrame;
        int mFrameDelay;
        long mLastTime;
        float mOffset;
        int mSmoothDistance;
        float mVelocity;
        final /* synthetic */ kccVi3 this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        dwP1R5(vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2, float r3, int r4) {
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
                r0 = 0
                r1.mFrame = r0
                r0 = 10
                r1.mFrameDelay = r0
                r0 = 0
                r1.mOffset = r0
                r1.mVelocity = r3
                r1.mSmoothDistance = r4
                long r3 = android.view.animation.AnimationUtils.currentAnimationTimeMillis()
                r1.mLastTime = r3
                int r3 = r1.mFrameDelay
                long r3 = (long) r3
                r2.postDelayed(r1, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.dwP1R5.<init>(vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3, float, int):void");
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
                Method dump skipped, instruction units count: 219
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.dwP1R5.run():void");
        }
    }

    protected class hdU0B8 implements Runnable {
        float mDamping;
        int mFrame;
        int mFrameDelay;
        long mLastTime;
        int mOffset;
        float mVelocity;
        final /* synthetic */ kccVi3 this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        hdU0B8(vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r3, float r4) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2.this$0 = r3
                r2.<init>()
                r0 = 0
                r2.mFrame = r0
                r0 = 10
                r2.mFrameDelay = r0
                r0 = 1064514355(0x3f733333, float:0.95)
                r2.mDamping = r0
                long r0 = android.view.animation.AnimationUtils.currentAnimationTimeMillis()
                r2.mLastTime = r0
                r2.mVelocity = r4
                int r3 = r3.mSpinner
                r2.mOffset = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.hdU0B8.<init>(vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3, float):void");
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
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r6.this$0
                java.lang.Runnable r0 = r0.animationRunnable
                if (r0 != r6) goto L8c
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r6.this$0
                vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = r0.mState
                boolean r0 = r0.finishing
                if (r0 != 0) goto L8c
                float r0 = r6.mVelocity
                double r0 = (double) r0
                float r2 = r6.mDamping
                double r2 = (double) r2
                int r4 = r6.mFrame
                int r4 = r4 + 1
                r6.mFrame = r4
                double r4 = (double) r4
                double r2 = java.lang.Math.pow(r2, r4)
                double r0 = r0 * r2
                float r0 = (float) r0
                r6.mVelocity = r0
                long r0 = android.view.animation.AnimationUtils.currentAnimationTimeMillis()
                long r2 = r6.mLastTime
                long r2 = r0 - r2
                float r4 = r6.mVelocity
                float r2 = (float) r2
                r3 = 1065353216(0x3f800000, float:1.0)
                float r2 = r2 * r3
                r5 = 1148846080(0x447a0000, float:1000.0)
                float r2 = r2 / r5
                float r4 = r4 * r2
                float r2 = java.lang.Math.abs(r4)
                int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                r3 = 0
                if (r2 <= 0) goto L88
                r6.mLastTime = r0
                int r0 = r6.mOffset
                float r0 = (float) r0
                float r0 = r0 + r4
                int r0 = (int) r0
                r6.mOffset = r0
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r6.this$0
                int r0 = r0.mSpinner
                int r1 = r6.mOffset
                int r0 = r0 * r1
                r2 = 0
                if (r0 <= 0) goto L64
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r6.this$0
                r0.moveSpinner(r1, r2)
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r6.this$0
                int r1 = r6.mFrameDelay
                long r1 = (long) r1
                r0.postDelayed(r6, r1)
                goto L8c
            L64:
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r6.this$0
                r0.animationRunnable = r3
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r6.this$0
                r0.moveSpinner(r2, r2)
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r6.this$0
                vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.xxUSK0 r0 = r0.mRefreshContent
                float r1 = r6.mVelocity
                float r1 = -r1
                int r1 = (int) r1
                r0.fling(r1)
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r6.this$0
                boolean r0 = r0.mFooterLocked
                if (r0 == 0) goto L8c
                r0 = 0
                int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r0 <= 0) goto L8c
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r6.this$0
                r0.mFooterLocked = r2
                goto L8c
            L88:
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r6.this$0
                r0.animationRunnable = r3
            L8c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.hdU0B8.run():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public java.lang.Runnable start() {
            /*
                Method dump skipped, instruction units count: 203
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.hdU0B8.start():java.lang.Runnable");
        }
    }

    public class mipTO2 implements tbT9E9 {
        final /* synthetic */ kccVi3 this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public mipTO2(vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2) {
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
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.mipTO2.<init>(vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9
        public vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 animSpinner(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r1.this$0
                r0.animSpinner(r2)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.mipTO2.animSpinner(int):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9
        public vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 finishTwoLevel() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r3.this$0
                vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = r0.mState
                vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.TwoLevel
                if (r0 != r1) goto L37
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r3.this$0
                vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 r0 = r0.mKernel
                vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.TwoLevelFinish
                r0.setState(r1)
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r3.this$0
                int r0 = r0.mSpinner
                r1 = 0
                if (r0 != 0) goto L29
                r0 = 1
                r3.moveSpinner(r1, r0)
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r3.this$0
                vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.None
                r0.notifyStateChanged(r1)
                goto L37
            L29:
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r3.this$0
                android.animation.ValueAnimator r0 = r0.animSpinner(r1)
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r1 = r3.this$0
                int r1 = r1.mFloorDuration
                long r1 = (long) r1
                r0.setDuration(r1)
            L37:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.mipTO2.finishTwoLevel():vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9
        public vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.xxUSK0 getRefreshContent() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r1.this$0
                vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.xxUSK0 r0 = r0.mRefreshContent
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.mipTO2.getRefreshContent():vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.xxUSK0");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9
        public vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 getRefreshLayout() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r1.this$0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.mipTO2.getRefreshLayout():vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9
        public vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 moveSpinner(int r2, boolean r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r1.this$0
                r0.moveSpinner(r2, r3)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.mipTO2.moveSpinner(int, boolean):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9
        public vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 requestDefaultHeaderTranslationContent(boolean r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r2.this$0
                boolean r0 = r0.mManualHeaderTranslationContent
                if (r0 != 0) goto L14
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r2.this$0
                r1 = 1
                r0.mManualHeaderTranslationContent = r1
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r2.this$0
                r0.mEnableHeaderTranslationContent = r3
            L14:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.mipTO2.requestDefaultHeaderTranslationContent(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9
        public vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 requestDrawBackgroundForFooter(int r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r2.this$0
                android.graphics.Paint r0 = r0.mPaint
                if (r0 != 0) goto L16
                if (r3 == 0) goto L16
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r2.this$0
                android.graphics.Paint r1 = new android.graphics.Paint
                r1.<init>()
                r0.mPaint = r1
            L16:
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r2.this$0
                r0.mFooterBackgroundColor = r3
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.mipTO2.requestDrawBackgroundForFooter(int):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9
        public vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 requestDrawBackgroundForHeader(int r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r2.this$0
                android.graphics.Paint r0 = r0.mPaint
                if (r0 != 0) goto L16
                if (r3 == 0) goto L16
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r2.this$0
                android.graphics.Paint r1 = new android.graphics.Paint
                r1.<init>()
                r0.mPaint = r1
            L16:
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r2.this$0
                r0.mHeaderBackgroundColor = r3
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.mipTO2.requestDrawBackgroundForHeader(int):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9
        public vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 requestFloorDuration(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r1.this$0
                r0.mFloorDuration = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.mipTO2.requestFloorDuration(int):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9
        public vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 requestNeedTouchEventWhenLoading(boolean r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r1.this$0
                r0.mFooterNeedTouchEventWhenLoading = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.mipTO2.requestNeedTouchEventWhenLoading(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9
        public vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 requestNeedTouchEventWhenRefreshing(boolean r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r1.this$0
                r0.mHeaderNeedTouchEventWhenRefreshing = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.mipTO2.requestNeedTouchEventWhenRefreshing(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9
        public vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 requestRemeasureHeightForFooter() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r2.this$0
                vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660 r0 = r0.mFooterHeightStatus
                boolean r0 = r0.notified
                if (r0 == 0) goto L17
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r2.this$0
                vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660 r1 = r0.mFooterHeightStatus
                vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660 r1 = r1.unNotify()
                r0.mFooterHeightStatus = r1
            L17:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.mipTO2.requestRemeasureHeightForFooter():vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9
        public vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 requestRemeasureHeightForHeader() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r2.this$0
                vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660 r0 = r0.mHeaderHeightStatus
                boolean r0 = r0.notified
                if (r0 == 0) goto L17
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r2.this$0
                vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660 r1 = r0.mHeaderHeightStatus
                vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660 r1 = r1.unNotify()
                r0.mHeaderHeightStatus = r1
            L17:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.mipTO2.requestRemeasureHeightForHeader():vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9
        public vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 setState(vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r2) {
            /*
                Method dump skipped, instruction units count: 500
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.mipTO2.setState(vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9
        public vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 startTwoLevel(boolean r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r4 == 0) goto L2f
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$mipTO2$1 r4 = new vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$mipTO2$1
                r4.<init>(r3)
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r3.this$0
                int r1 = r0.getMeasuredHeight()
                android.animation.ValueAnimator r0 = r0.animSpinner(r1)
                if (r0 == 0) goto L2a
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r1 = r3.this$0
                android.animation.ValueAnimator r1 = r1.reboundAnimator
                if (r0 != r1) goto L2a
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r1 = r3.this$0
                int r1 = r1.mFloorDuration
                long r1 = (long) r1
                r0.setDuration(r1)
                r0.addListener(r4)
                goto L3d
            L2a:
                r0 = 0
                r4.onAnimationEnd(r0)
                goto L3d
            L2f:
                r4 = 0
                vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 r4 = r3.animSpinner(r4)
                if (r4 != 0) goto L3d
                vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r4 = r3.this$0
                vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.None
                r4.notifyStateChanged(r0)
            L3d:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.mipTO2.startTwoLevel(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9");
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
    static {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$1 r0 = new vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$1
            r0.<init>()
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.sFooterCreator = r0
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$2 r0 = new vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$2
            r0.<init>()
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.sHeaderCreator = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public kccVi3(android.content.Context r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.<init>(r5)
            r0 = 250(0xfa, float:3.5E-43)
            r4.mFloorDuration = r0
            r4.mReboundDuration = r0
            r0 = 1056964608(0x3f000000, float:0.5)
            r4.mDragRate = r0
            r0 = 110(0x6e, float:1.54E-43)
            r4.mDragDirection = r0
            r0 = 1
            r4.mEnableRefresh = r0
            r1 = 0
            r4.mEnableLoadMore = r1
            r4.mEnableClipHeaderWhenFixedBehind = r0
            r4.mEnableClipFooterWhenFixedBehind = r0
            r4.mEnableHeaderTranslationContent = r0
            r4.mEnableFooterTranslationContent = r0
            r4.mEnableFooterFollowWhenLoadFinished = r1
            r4.mEnablePreviewInEditMode = r0
            r4.mEnableOverScrollBounce = r0
            r4.mEnableOverScrollDrag = r0
            r4.mEnableAutoLoadMore = r0
            r4.mEnablePureScrollMode = r1
            r4.mEnableScrollContentWhenLoaded = r0
            r4.mEnableScrollContentWhenRefreshed = r0
            r4.mEnableLoadMoreWhenContentNotFull = r0
            r4.mDisableContentWhenRefresh = r1
            r4.mDisableContentWhenLoading = r1
            r4.mFooterNoMoreData = r1
            r4.mManualLoadMore = r1
            r4.mManualNestedScrolling = r1
            r4.mManualHeaderTranslationContent = r1
            r0 = 2
            int[] r0 = new int[r0]
            r4.mParentOffsetInWindow = r0
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660 r0 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660.DefaultUnNotify
            r4.mHeaderHeightStatus = r0
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660 r0 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660.DefaultUnNotify
            r4.mFooterHeightStatus = r0
            r0 = 1075838976(0x40200000, float:2.5)
            r4.mHeaderMaxDragRate = r0
            r4.mFooterMaxDragRate = r0
            r0 = 1065353216(0x3f800000, float:1.0)
            r4.mHeaderTriggerRate = r0
            r4.mFooterTriggerRate = r0
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.None
            r4.mState = r0
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.None
            r4.mViceState = r0
            r4.mVerticalPermit = r1
            r2 = 0
            r4.mLastLoadingTime = r2
            r4.mLastRefreshingTime = r2
            r4.mHeaderBackgroundColor = r1
            r4.mFooterBackgroundColor = r1
            r4.mFooterLocked = r1
            r0 = 0
            r4.mFalsifyEvent = r0
            r4.dzBDh8(r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public kccVi3(android.content.Context r5, android.util.AttributeSet r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.<init>(r5, r6)
            r0 = 250(0xfa, float:3.5E-43)
            r4.mFloorDuration = r0
            r4.mReboundDuration = r0
            r0 = 1056964608(0x3f000000, float:0.5)
            r4.mDragRate = r0
            r0 = 110(0x6e, float:1.54E-43)
            r4.mDragDirection = r0
            r0 = 1
            r4.mEnableRefresh = r0
            r1 = 0
            r4.mEnableLoadMore = r1
            r4.mEnableClipHeaderWhenFixedBehind = r0
            r4.mEnableClipFooterWhenFixedBehind = r0
            r4.mEnableHeaderTranslationContent = r0
            r4.mEnableFooterTranslationContent = r0
            r4.mEnableFooterFollowWhenLoadFinished = r1
            r4.mEnablePreviewInEditMode = r0
            r4.mEnableOverScrollBounce = r0
            r4.mEnableOverScrollDrag = r0
            r4.mEnableAutoLoadMore = r0
            r4.mEnablePureScrollMode = r1
            r4.mEnableScrollContentWhenLoaded = r0
            r4.mEnableScrollContentWhenRefreshed = r0
            r4.mEnableLoadMoreWhenContentNotFull = r0
            r4.mDisableContentWhenRefresh = r1
            r4.mDisableContentWhenLoading = r1
            r4.mFooterNoMoreData = r1
            r4.mManualLoadMore = r1
            r4.mManualNestedScrolling = r1
            r4.mManualHeaderTranslationContent = r1
            r0 = 2
            int[] r0 = new int[r0]
            r4.mParentOffsetInWindow = r0
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660 r0 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660.DefaultUnNotify
            r4.mHeaderHeightStatus = r0
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660 r0 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660.DefaultUnNotify
            r4.mFooterHeightStatus = r0
            r0 = 1075838976(0x40200000, float:2.5)
            r4.mHeaderMaxDragRate = r0
            r4.mFooterMaxDragRate = r0
            r0 = 1065353216(0x3f800000, float:1.0)
            r4.mHeaderTriggerRate = r0
            r4.mFooterTriggerRate = r0
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.None
            r4.mState = r0
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.None
            r4.mViceState = r0
            r4.mVerticalPermit = r1
            r2 = 0
            r4.mLastLoadingTime = r2
            r4.mLastRefreshingTime = r2
            r4.mHeaderBackgroundColor = r1
            r4.mFooterBackgroundColor = r1
            r4.mFooterLocked = r1
            r0 = 0
            r4.mFalsifyEvent = r0
            r4.dzBDh8(r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public kccVi3(android.content.Context r4, android.util.AttributeSet r5, int r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>(r4, r5, r6)
            r6 = 250(0xfa, float:3.5E-43)
            r3.mFloorDuration = r6
            r3.mReboundDuration = r6
            r6 = 1056964608(0x3f000000, float:0.5)
            r3.mDragRate = r6
            r6 = 110(0x6e, float:1.54E-43)
            r3.mDragDirection = r6
            r6 = 1
            r3.mEnableRefresh = r6
            r0 = 0
            r3.mEnableLoadMore = r0
            r3.mEnableClipHeaderWhenFixedBehind = r6
            r3.mEnableClipFooterWhenFixedBehind = r6
            r3.mEnableHeaderTranslationContent = r6
            r3.mEnableFooterTranslationContent = r6
            r3.mEnableFooterFollowWhenLoadFinished = r0
            r3.mEnablePreviewInEditMode = r6
            r3.mEnableOverScrollBounce = r6
            r3.mEnableOverScrollDrag = r6
            r3.mEnableAutoLoadMore = r6
            r3.mEnablePureScrollMode = r0
            r3.mEnableScrollContentWhenLoaded = r6
            r3.mEnableScrollContentWhenRefreshed = r6
            r3.mEnableLoadMoreWhenContentNotFull = r6
            r3.mDisableContentWhenRefresh = r0
            r3.mDisableContentWhenLoading = r0
            r3.mFooterNoMoreData = r0
            r3.mManualLoadMore = r0
            r3.mManualNestedScrolling = r0
            r3.mManualHeaderTranslationContent = r0
            r6 = 2
            int[] r6 = new int[r6]
            r3.mParentOffsetInWindow = r6
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660 r6 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660.DefaultUnNotify
            r3.mHeaderHeightStatus = r6
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660 r6 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660.DefaultUnNotify
            r3.mFooterHeightStatus = r6
            r6 = 1075838976(0x40200000, float:2.5)
            r3.mHeaderMaxDragRate = r6
            r3.mFooterMaxDragRate = r6
            r6 = 1065353216(0x3f800000, float:1.0)
            r3.mHeaderTriggerRate = r6
            r3.mFooterTriggerRate = r6
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r6 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.None
            r3.mState = r6
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r6 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.None
            r3.mViceState = r6
            r3.mVerticalPermit = r0
            r1 = 0
            r3.mLastLoadingTime = r1
            r3.mLastRefreshingTime = r1
            r3.mHeaderBackgroundColor = r0
            r3.mFooterBackgroundColor = r0
            r3.mFooterLocked = r0
            r6 = 0
            r3.mFalsifyEvent = r6
            r3.dzBDh8(r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public kccVi3(android.content.Context r3, android.util.AttributeSet r4, int r5, int r6) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>(r3, r4, r5, r6)
            r5 = 250(0xfa, float:3.5E-43)
            r2.mFloorDuration = r5
            r2.mReboundDuration = r5
            r5 = 1056964608(0x3f000000, float:0.5)
            r2.mDragRate = r5
            r5 = 110(0x6e, float:1.54E-43)
            r2.mDragDirection = r5
            r5 = 1
            r2.mEnableRefresh = r5
            r6 = 0
            r2.mEnableLoadMore = r6
            r2.mEnableClipHeaderWhenFixedBehind = r5
            r2.mEnableClipFooterWhenFixedBehind = r5
            r2.mEnableHeaderTranslationContent = r5
            r2.mEnableFooterTranslationContent = r5
            r2.mEnableFooterFollowWhenLoadFinished = r6
            r2.mEnablePreviewInEditMode = r5
            r2.mEnableOverScrollBounce = r5
            r2.mEnableOverScrollDrag = r5
            r2.mEnableAutoLoadMore = r5
            r2.mEnablePureScrollMode = r6
            r2.mEnableScrollContentWhenLoaded = r5
            r2.mEnableScrollContentWhenRefreshed = r5
            r2.mEnableLoadMoreWhenContentNotFull = r5
            r2.mDisableContentWhenRefresh = r6
            r2.mDisableContentWhenLoading = r6
            r2.mFooterNoMoreData = r6
            r2.mManualLoadMore = r6
            r2.mManualNestedScrolling = r6
            r2.mManualHeaderTranslationContent = r6
            r5 = 2
            int[] r5 = new int[r5]
            r2.mParentOffsetInWindow = r5
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660 r5 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660.DefaultUnNotify
            r2.mHeaderHeightStatus = r5
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660 r5 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660.DefaultUnNotify
            r2.mFooterHeightStatus = r5
            r5 = 1075838976(0x40200000, float:2.5)
            r2.mHeaderMaxDragRate = r5
            r2.mFooterMaxDragRate = r5
            r5 = 1065353216(0x3f800000, float:1.0)
            r2.mHeaderTriggerRate = r5
            r2.mFooterTriggerRate = r5
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r5 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.None
            r2.mState = r5
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r5 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.None
            r2.mViceState = r5
            r2.mVerticalPermit = r6
            r0 = 0
            r2.mLastLoadingTime = r0
            r2.mLastRefreshingTime = r0
            r2.mHeaderBackgroundColor = r6
            r2.mFooterBackgroundColor = r6
            r2.mFooterLocked = r6
            r5 = 0
            r2.mFalsifyEvent = r5
            r2.dzBDh8(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ boolean access$001(vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r1, android.view.MotionEvent r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r1 = super.dispatchTouchEvent(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.access$001(vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3, android.view.MotionEvent):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ boolean access$101(vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r1, android.view.MotionEvent r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r1 = super.dispatchTouchEvent(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.access$101(vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3, android.view.MotionEvent):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ boolean access$201(vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r1, android.view.MotionEvent r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r1 = super.dispatchTouchEvent(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.access$201(vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3, android.view.MotionEvent):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void dzBDh8(android.content.Context r5, android.util.AttributeSet r6) {
        /*
            Method dump skipped, instruction units count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.dzBDh8(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void ee1hM7(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.a6P1Z1 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.sFooterCreator = r1
            r1 = 1
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.sManualFooterCreator = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.ee1hM7(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.a6P1Z1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void fOwmd6(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.nLs2K6 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.sHeaderCreator = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.fOwmd6(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.nLs2K6):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @java.lang.Deprecated
    public static void iVrjb3(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.ra4fb8 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.sHeaderCreator = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.iVrjb3(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.ra4fb8):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @java.lang.Deprecated
    public static void nr5cq6(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.hRmlG9 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.sFooterCreator = r1
            r1 = 1
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.sManualFooterCreator = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.nr5cq6(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.hRmlG9):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ boolean uMgWR6$301(vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r1, android.view.MotionEvent r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r1 = super.dispatchTouchEvent(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.uMgWR6$301(vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3, android.view.MotionEvent):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected android.animation.ValueAnimator animSpinner(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.animation.Interpolator r0 = r3.mReboundInterpolator
            int r1 = r3.mReboundDuration
            r2 = 0
            android.animation.ValueAnimator r4 = r3.animSpinner(r4, r2, r0, r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.animSpinner(int):android.animation.ValueAnimator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected android.animation.ValueAnimator animSpinner(int r3, int r4, android.view.animation.Interpolator r5, int r6) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.mSpinner
            r1 = 0
            if (r0 == r3) goto L4a
            android.animation.ValueAnimator r0 = r2.reboundAnimator
            if (r0 == 0) goto L11
            r0.cancel()
        L11:
            r2.animationRunnable = r1
            int r0 = r2.mSpinner
            int[] r3 = new int[]{r0, r3}
            android.animation.ValueAnimator r3 = android.animation.ValueAnimator.ofInt(r3)
            r2.reboundAnimator = r3
            long r0 = (long) r6
            r3.setDuration(r0)
            android.animation.ValueAnimator r3 = r2.reboundAnimator
            r3.setInterpolator(r5)
            android.animation.ValueAnimator r3 = r2.reboundAnimator
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$7 r5 = new vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$7
            r5.<init>(r2)
            r3.addListener(r5)
            android.animation.ValueAnimator r3 = r2.reboundAnimator
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$8 r5 = new vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$8
            r5.<init>(r2)
            r3.addUpdateListener(r5)
            android.animation.ValueAnimator r3 = r2.reboundAnimator
            long r4 = (long) r4
            r3.setStartDelay(r4)
            android.animation.ValueAnimator r3 = r2.reboundAnimator
            r3.start()
            android.animation.ValueAnimator r3 = r2.reboundAnimator
            return r3
        L4a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.animSpinner(int, int, android.view.animation.Interpolator, int):android.animation.ValueAnimator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void animSpinnerBounce(float r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.animation.ValueAnimator r0 = r3.reboundAnimator
            if (r0 != 0) goto L6b
            r0 = 0
            int r1 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r1 <= 0) goto L24
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = r3.mState
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r2 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.Refreshing
            if (r1 == r2) goto L1a
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = r3.mState
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r2 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.TwoLevel
            if (r1 != r2) goto L24
        L1a:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$dwP1R5 r0 = new vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$dwP1R5
            int r1 = r3.mHeaderHeight
            r0.<init>(r3, r4, r1)
            r3.animationRunnable = r0
            goto L6b
        L24:
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 >= 0) goto L5b
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = r3.mState
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.Loading
            if (r0 == r1) goto L50
            boolean r0 = r3.mEnableFooterFollowWhenLoadFinished
            if (r0 == 0) goto L3c
            boolean r0 = r3.mFooterNoMoreData
            if (r0 == 0) goto L3c
            boolean r0 = r3.isEnableLoadMore()
            if (r0 != 0) goto L50
        L3c:
            boolean r0 = r3.mEnableAutoLoadMore
            if (r0 == 0) goto L5b
            boolean r0 = r3.mFooterNoMoreData
            if (r0 != 0) goto L5b
            boolean r0 = r3.isEnableLoadMore()
            if (r0 == 0) goto L5b
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = r3.mState
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.Refreshing
            if (r0 == r1) goto L5b
        L50:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$dwP1R5 r0 = new vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$dwP1R5
            int r1 = r3.mFooterHeight
            int r1 = -r1
            r0.<init>(r3, r4, r1)
            r3.animationRunnable = r0
            goto L6b
        L5b:
            int r0 = r3.mSpinner
            if (r0 != 0) goto L6b
            boolean r0 = r3.mEnableOverScrollBounce
            if (r0 == 0) goto L6b
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$dwP1R5 r0 = new vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$dwP1R5
            r1 = 0
            r0.<init>(r3, r4, r1)
            r3.animationRunnable = r0
        L6b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.animSpinnerBounce(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public boolean autoRefresh() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Handler r0 = r1.mHandler
            if (r0 != 0) goto Lc
            r0 = 400(0x190, float:5.6E-43)
            goto Ld
        Lc:
            r0 = 0
        Ld:
            boolean r0 = r1.autoRefresh(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.autoRefresh():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public boolean autoRefresh(int r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.mReboundDuration
            int r1 = r4.mHeaderHeight
            int r2 = r4.mHeaderExtendHeight
            int r2 = r2 / 2
            int r2 = r2 + r1
            float r2 = (float) r2
            r3 = 1065353216(0x3f800000, float:1.0)
            float r2 = r2 * r3
            if (r1 != 0) goto L15
            r1 = 1
        L15:
            float r1 = (float) r1
            float r2 = r2 / r1
            boolean r5 = r4.autoRefresh(r5, r0, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.autoRefresh(int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public boolean autoRefresh(int r3, int r4, float r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = r2.mState
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.None
            if (r0 != r1) goto L30
            boolean r0 = r2.isEnableRefresh()
            if (r0 == 0) goto L30
            android.animation.ValueAnimator r0 = r2.reboundAnimator
            if (r0 == 0) goto L18
            r0.cancel()
        L18:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$11 r0 = new vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$11
            r0.<init>(r2, r5, r4)
            if (r3 <= 0) goto L2b
            android.animation.ValueAnimator r4 = new android.animation.ValueAnimator
            r4.<init>()
            r2.reboundAnimator = r4
            long r3 = (long) r3
            r2.postDelayed(r0, r3)
            goto L2e
        L2b:
            r0.run()
        L2e:
            r3 = 1
            return r3
        L30:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.autoRefresh(int, int, float):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(android.view.ViewGroup.LayoutParams r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r2 = r2 instanceof vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.cQUAx8
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.checkLayoutParams(android.view.ViewGroup$LayoutParams):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View
    public void computeScroll() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.Scroller r0 = r3.mScroller
            r0.getCurrY()
            android.widget.Scroller r0 = r3.mScroller
            boolean r0 = r0.computeScrollOffset()
            if (r0 == 0) goto L63
            android.widget.Scroller r0 = r3.mScroller
            int r0 = r0.getFinalY()
            r1 = 1
            if (r0 >= 0) goto L2d
            boolean r2 = r3.mEnableOverScrollDrag
            if (r2 != 0) goto L25
            boolean r2 = r3.isEnableRefresh()
            if (r2 == 0) goto L2d
        L25:
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.xxUSK0 r2 = r3.mRefreshContent
            boolean r2 = r2.b0hnV8()
            if (r2 != 0) goto L41
        L2d:
            if (r0 <= 0) goto L5e
            boolean r2 = r3.mEnableOverScrollDrag
            if (r2 != 0) goto L39
            boolean r2 = r3.isEnableLoadMore()
            if (r2 == 0) goto L5e
        L39:
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.xxUSK0 r2 = r3.mRefreshContent
            boolean r2 = r2.g1SXb2()
            if (r2 == 0) goto L5e
        L41:
            boolean r2 = r3.mVerticalPermit
            if (r2 == 0) goto L58
            if (r0 <= 0) goto L4f
            android.widget.Scroller r0 = r3.mScroller
            float r0 = r0.getCurrVelocity()
            float r0 = -r0
            goto L55
        L4f:
            android.widget.Scroller r0 = r3.mScroller
            float r0 = r0.getCurrVelocity()
        L55:
            r3.animSpinnerBounce(r0)
        L58:
            android.widget.Scroller r0 = r3.mScroller
            r0.forceFinished(r1)
            goto L63
        L5e:
            r3.mVerticalPermit = r1
            r3.invalidate()
        L63:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.computeScroll():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedFling(float r2, float r3, boolean r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.view.NestedScrollingChildHelper r0 = r1.mNestedScrollingChildHelper
            boolean r2 = r0.dispatchNestedFling(r2, r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.dispatchNestedFling(float, float, boolean):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreFling(float r2, float r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.view.NestedScrollingChildHelper r0 = r1.mNestedScrollingChildHelper
            boolean r2 = r0.dispatchNestedPreFling(r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.dispatchNestedPreFling(float, float):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreScroll(int r2, int r3, int[] r4, int[] r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.view.NestedScrollingChildHelper r0 = r1.mNestedScrollingChildHelper
            boolean r2 = r0.dispatchNestedPreScroll(r2, r3, r4, r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.dispatchNestedPreScroll(int, int, int[], int[]):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedScroll(int r7, int r8, int r9, int r10, int[] r11) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.view.NestedScrollingChildHelper r0 = r6.mNestedScrollingChildHelper
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            boolean r7 = r0.dispatchNestedScroll(r1, r2, r3, r4, r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.dispatchNestedScroll(int, int, int, int, int[]):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(android.view.MotionEvent r22) {
        /*
            Method dump skipped, instruction units count: 906
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.ViewGroup
    protected boolean drawChild(android.graphics.Canvas r11, android.view.View r12, long r13) {
        /*
            Method dump skipped, instruction units count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 finishLoadMore() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = r4.mLastLoadingTime
            long r0 = r0 - r2
            int r0 = (int) r0
            int r0 = 1000 - r0
            r1 = 0
            int r0 = java.lang.Math.max(r1, r0)
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r4.finishLoadMore(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.finishLoadMore():vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 finishLoadMore(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r1 = 0
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r3 = r2.finishLoadMore(r3, r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.finishLoadMore(int):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 finishLoadMore(int r2, boolean r3, boolean r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$10 r0 = new vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$10
            r0.<init>(r1, r3, r4)
            if (r2 > 0) goto Lf
            r2 = 1
            goto L10
        Lf:
            long r2 = (long) r2
        L10:
            r1.postDelayed(r0, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.finishLoadMore(int, boolean, boolean):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 finishLoadMore(boolean r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = r4.mLastLoadingTime
            long r0 = r0 - r2
            r2 = 0
            if (r5 == 0) goto L17
            int r0 = (int) r0
            int r0 = 1000 - r0
            int r0 = java.lang.Math.max(r2, r0)
            goto L18
        L17:
            r0 = r2
        L18:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r5 = r4.finishLoadMore(r0, r5, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.finishLoadMore(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 finishLoadMore() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r1.finishLoadMore()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.finishLoadMore():vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 finishLoadMore(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.finishLoadMore(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.finishLoadMore(int):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 finishLoadMore(int r2, boolean r3, boolean r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.finishLoadMore(r2, r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.finishLoadMore(int, boolean, boolean):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 finishLoadMore(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.finishLoadMore(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.finishLoadMore(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 finishLoadMoreWithNoMoreData() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = r4.mLastLoadingTime
            long r0 = r0 - r2
            int r0 = (int) r0
            int r0 = 1000 - r0
            r1 = 0
            int r0 = java.lang.Math.max(r1, r0)
            r1 = 1
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r4.finishLoadMore(r0, r1, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.finishLoadMoreWithNoMoreData():vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 finishLoadMoreWithNoMoreData() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r1.finishLoadMoreWithNoMoreData()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.finishLoadMoreWithNoMoreData():vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    @java.lang.Deprecated
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 finishLoadmore() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r1.finishLoadMore()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.finishLoadmore():vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    @java.lang.Deprecated
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 finishLoadmore(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.finishLoadMore(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.finishLoadmore(int):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    @java.lang.Deprecated
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 finishLoadmore(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.finishLoadMore(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.finishLoadmore(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    @java.lang.Deprecated
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 finishLoadmore() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r1.finishLoadmore()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.finishLoadmore():vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    @java.lang.Deprecated
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 finishLoadmore(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.finishLoadmore(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.finishLoadmore(int):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    @java.lang.Deprecated
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 finishLoadmore(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.finishLoadmore(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.finishLoadmore(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    @java.lang.Deprecated
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 finishLoadmoreWithNoMoreData() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r1.finishLoadMoreWithNoMoreData()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.finishLoadmoreWithNoMoreData():vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    @java.lang.Deprecated
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 finishLoadmoreWithNoMoreData() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r1.finishLoadmoreWithNoMoreData()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.finishLoadmoreWithNoMoreData():vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 finishRefresh() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = r4.mLastRefreshingTime
            long r0 = r0 - r2
            int r0 = (int) r0
            int r0 = 1000 - r0
            r1 = 0
            int r0 = java.lang.Math.max(r1, r0)
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r4.finishRefresh(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.finishRefresh():vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 finishRefresh(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.finishRefresh(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.finishRefresh(int):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 finishRefresh(int r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$9 r0 = new vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$9
            r0.<init>(r1, r3)
            if (r2 > 0) goto Lf
            r2 = 1
            goto L10
        Lf:
            long r2 = (long) r2
        L10:
            r1.postDelayed(r0, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.finishRefresh(int, boolean):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 finishRefresh(boolean r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = r4.mLastRefreshingTime
            long r0 = r0 - r2
            r2 = 0
            if (r5 == 0) goto L16
            int r0 = (int) r0
            int r0 = 1000 - r0
            int r2 = java.lang.Math.max(r2, r0)
        L16:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r5 = r4.finishRefresh(r2, r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.finishRefresh(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 finishRefresh() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r1.finishRefresh()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.finishRefresh():vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 finishRefresh(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.finishRefresh(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.finishRefresh(int):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 finishRefresh(int r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.finishRefresh(r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.finishRefresh(int, boolean):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 finishRefresh(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.finishRefresh(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.finishRefresh(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.ViewGroup
    protected /* bridge */ /* synthetic */ android.view.ViewGroup.LayoutParams generateDefaultLayoutParams() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$cQUAx8 r0 = r1.generateDefaultLayoutParams()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.generateDefaultLayoutParams():android.view.ViewGroup$LayoutParams");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.ViewGroup
    protected vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.cQUAx8 generateDefaultLayoutParams() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$cQUAx8 r0 = new vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$cQUAx8
            r1 = -1
            r0.<init>(r1, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.generateDefaultLayoutParams():vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$cQUAx8");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ android.view.ViewGroup.LayoutParams generateLayoutParams(android.util.AttributeSet r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$cQUAx8 r2 = r1.generateLayoutParams(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.generateLayoutParams(android.util.AttributeSet):android.view.ViewGroup$LayoutParams");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.ViewGroup
    protected /* bridge */ /* synthetic */ android.view.ViewGroup.LayoutParams generateLayoutParams(android.view.ViewGroup.LayoutParams r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$cQUAx8 r2 = r1.generateLayoutParams(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.generateLayoutParams(android.view.ViewGroup$LayoutParams):android.view.ViewGroup$LayoutParams");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.ViewGroup
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.cQUAx8 generateLayoutParams(android.util.AttributeSet r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$cQUAx8 r0 = new vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$cQUAx8
            android.content.Context r1 = r2.getContext()
            r0.<init>(r1, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.generateLayoutParams(android.util.AttributeSet):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$cQUAx8");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.ViewGroup
    protected vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.cQUAx8 generateLayoutParams(android.view.ViewGroup.LayoutParams r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$cQUAx8 r0 = new vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$cQUAx8
            r0.<init>(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.generateLayoutParams(android.view.ViewGroup$LayoutParams):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$cQUAx8");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ android.view.ViewGroup getLayout() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r1.getLayout()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.getLayout():android.view.ViewGroup");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 getLayout() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.getLayout():vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.view.NestedScrollingParentHelper r0 = r1.mNestedScrollingParentHelper
            int r0 = r0.getNestedScrollAxes()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.getNestedScrollAxes():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1 getRefreshFooter() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1 r0 = r1.mRefreshFooter
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.getRefreshFooter():vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.fsk3U7 getRefreshHeader() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.fsk3U7 r0 = r1.mRefreshHeader
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.getRefreshHeader():vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.fsk3U7");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 getState() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = r1.mState
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.getState():vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public boolean hX6h53() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            boolean r0 = r1.hX6h53(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.hX6h53():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public boolean hX6h53(int r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.mReboundDuration
            int r1 = r4.mFooterHeight
            int r2 = r4.mFooterExtendHeight
            int r2 = r2 / 2
            int r2 = r2 + r1
            float r2 = (float) r2
            r3 = 1065353216(0x3f800000, float:1.0)
            float r2 = r2 * r3
            if (r1 != 0) goto L15
            r1 = 1
        L15:
            float r1 = (float) r1
            float r2 = r2 / r1
            boolean r5 = r4.hX6h53(r5, r0, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.hX6h53(int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public boolean hX6h53(int r3, int r4, float r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = r2.mState
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.None
            if (r0 != r1) goto L34
            boolean r0 = r2.isEnableLoadMore()
            if (r0 == 0) goto L34
            boolean r0 = r2.mFooterNoMoreData
            if (r0 != 0) goto L34
            android.animation.ValueAnimator r0 = r2.reboundAnimator
            if (r0 == 0) goto L1c
            r0.cancel()
        L1c:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$12 r0 = new vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$12
            r0.<init>(r2, r5, r4)
            if (r3 <= 0) goto L2f
            android.animation.ValueAnimator r4 = new android.animation.ValueAnimator
            r4.<init>()
            r2.reboundAnimator = r4
            long r3 = (long) r3
            r2.postDelayed(r0, r3)
            goto L32
        L2f:
            r0.run()
        L32:
            r3 = 1
            return r3
        L34:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.hX6h53(int, int, float):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean hasNestedScrollingParent() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.view.NestedScrollingChildHelper r0 = r1.mNestedScrollingChildHelper
            boolean r0 = r0.hasNestedScrollingParent()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.hasNestedScrollingParent():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected boolean interceptByAnimator(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r4 != 0) goto L38
            r4 = 0
            r3.animationRunnable = r4
            android.animation.ValueAnimator r1 = r3.reboundAnimator
            if (r1 == 0) goto L38
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = r3.mState
            boolean r1 = r1.finishing
            if (r1 == 0) goto L16
            return r0
        L16:
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = r3.mState
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r2 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.PullDownCanceled
            if (r1 != r2) goto L24
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 r1 = r3.mKernel
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r2 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.PullDownToRefresh
            r1.setState(r2)
            goto L31
        L24:
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = r3.mState
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r2 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.PullUpCanceled
            if (r1 != r2) goto L31
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 r1 = r3.mKernel
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r2 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.PullUpToLoad
            r1.setState(r2)
        L31:
            android.animation.ValueAnimator r1 = r3.reboundAnimator
            r1.cancel()
            r3.reboundAnimator = r4
        L38:
            android.animation.ValueAnimator r4 = r3.reboundAnimator
            if (r4 == 0) goto L3d
            goto L3e
        L3d:
            r0 = 0
        L3e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.interceptByAnimator(int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    @java.lang.Deprecated
    public boolean isEnableAutoLoadMore() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mEnableAutoLoadMore
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.isEnableAutoLoadMore():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public boolean isEnableLoadMore() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mEnableLoadMore
            if (r0 == 0) goto Lf
            boolean r0 = r1.mEnablePureScrollMode
            if (r0 != 0) goto Lf
            r0 = 1
            goto L10
        Lf:
            r0 = 0
        L10:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.isEnableLoadMore():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    @java.lang.Deprecated
    public boolean isEnableOverScrollBounce() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mEnableOverScrollBounce
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.isEnableOverScrollBounce():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    @java.lang.Deprecated
    public boolean isEnablePureScrollMode() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mEnablePureScrollMode
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.isEnablePureScrollMode():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public boolean isEnableRefresh() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mEnableRefresh
            if (r0 == 0) goto Lf
            boolean r0 = r1.mEnablePureScrollMode
            if (r0 != 0) goto Lf
            r0 = 1
            goto L10
        Lf:
            r0 = 0
        L10:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.isEnableRefresh():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    @java.lang.Deprecated
    public boolean isEnableScrollContentWhenLoaded() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mEnableScrollContentWhenLoaded
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.isEnableScrollContentWhenLoaded():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public boolean isLoading() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = r2.mState
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.Loading
            if (r0 != r1) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.isLoading():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    @java.lang.Deprecated
    public boolean isLoadmoreFinished() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mFooterNoMoreData
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.isLoadmoreFinished():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean isNestedScrollingEnabled() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.view.NestedScrollingChildHelper r0 = r1.mNestedScrollingChildHelper
            boolean r0 = r0.isNestedScrollingEnabled()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.isNestedScrollingEnabled():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public boolean isRefreshing() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = r2.mState
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.Refreshing
            if (r0 != r1) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.isRefreshing():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void moveSpinner(int r13, boolean r14) {
        /*
            Method dump skipped, instruction units count: 545
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.moveSpinner(int, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void moveSpinnerInfinitely(float r17) {
        /*
            Method dump skipped, instruction units count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.moveSpinnerInfinitely(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void notifyStateChanged(vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = r2.mState
            if (r0 == r3) goto L22
            r2.mState = r3
            r2.mViceState = r3
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1 r1 = r2.mRefreshFooter
            if (r1 == 0) goto L14
            r1.onStateChanged(r2, r0, r3)
        L14:
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.fsk3U7 r1 = r2.mRefreshHeader
            if (r1 == 0) goto L1b
            r1.onStateChanged(r2, r0, r3)
        L1b:
            vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.ddwTi2 r1 = r2.mOnMultiPurposeListener
            if (r1 == 0) goto L22
            r1.onStateChanged(r2, r0, r3)
        L22:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.notifyStateChanged(vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        /*
            Method dump skipped, instruction units count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.onAttachedToWindow():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onDetachedFromWindow()
            r0 = 0
            r2.moveSpinner(r0, r0)
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.None
            r2.notifyStateChanged(r0)
            android.os.Handler r0 = r2.mHandler
            r1 = 0
            r0.removeCallbacksAndMessages(r1)
            r2.mHandler = r1
            r0 = 1
            r2.mManualLoadMore = r0
            r2.mManualNestedScrolling = r0
            r2.animationRunnable = r1
            android.animation.ValueAnimator r0 = r2.reboundAnimator
            if (r0 == 0) goto L33
            r0.removeAllListeners()
            android.animation.ValueAnimator r0 = r2.reboundAnimator
            r0.removeAllUpdateListeners()
            android.animation.ValueAnimator r0 = r2.reboundAnimator
            r0.cancel()
            r2.reboundAnimator = r1
        L33:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.onDetachedFromWindow():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View
    protected void onFinishInflate() {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.onFinishInflate():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r10, int r11, int r12, int r13, int r14) {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.onLayout(boolean, int, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View
    protected void onMeasure(int r18, int r19) {
        /*
            Method dump skipped, instruction units count: 986
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.onMeasure(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(android.view.View r2, float r3, float r4, boolean r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r2 = r1.dispatchNestedFling(r3, r4, r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.onNestedFling(android.view.View, float, float, boolean):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(android.view.View r2, float r3, float r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r2 = r1.mFooterLocked
            if (r2 == 0) goto Le
            r2 = 0
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 > 0) goto L22
        Le:
            float r2 = -r4
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            boolean r2 = r1.startFlingIfNeed(r2)
            if (r2 != 0) goto L22
            boolean r2 = r1.dispatchNestedPreFling(r3, r4)
            if (r2 == 0) goto L20
            goto L22
        L20:
            r2 = 0
            goto L23
        L22:
            r2 = 1
        L23:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.onNestedPreFling(android.view.View, float, float):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(android.view.View r3, int r4, int r5, int[] r6) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r3 = r2.mTotalUnconsumed
            int r0 = r5 * r3
            r1 = 0
            if (r0 <= 0) goto L4a
            int r3 = java.lang.Math.abs(r5)
            int r0 = r2.mTotalUnconsumed
            int r0 = java.lang.Math.abs(r0)
            if (r3 <= r0) goto L1e
            int r3 = r2.mTotalUnconsumed
            r2.mTotalUnconsumed = r1
            r1 = r3
            goto L24
        L1e:
            int r3 = r2.mTotalUnconsumed
            int r3 = r3 - r5
            r2.mTotalUnconsumed = r3
            r1 = r5
        L24:
            int r3 = r2.mTotalUnconsumed
            float r3 = (float) r3
            r2.moveSpinnerInfinitely(r3)
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r3 = r2.mViceState
            boolean r3 = r3.opening
            if (r3 != 0) goto L36
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r3 = r2.mViceState
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.None
            if (r3 != r0) goto L58
        L36:
            int r3 = r2.mSpinner
            if (r3 <= 0) goto L42
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 r3 = r2.mKernel
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.PullDownToRefresh
            r3.setState(r0)
            goto L58
        L42:
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 r3 = r2.mKernel
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.PullUpToLoad
            r3.setState(r0)
            goto L58
        L4a:
            if (r5 <= 0) goto L58
            boolean r0 = r2.mFooterLocked
            if (r0 == 0) goto L58
            int r3 = r3 - r5
            r2.mTotalUnconsumed = r3
            float r3 = (float) r3
            r2.moveSpinnerInfinitely(r3)
            r1 = r5
        L58:
            int r5 = r5 - r1
            r3 = 0
            r2.dispatchNestedPreScroll(r4, r5, r6, r3)
            r3 = 1
            r4 = r6[r3]
            int r4 = r4 + r1
            r6[r3] = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.onNestedPreScroll(android.view.View, int, int, int[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(android.view.View r7, int r8, int r9, int r10, int r11) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r5 = r6.mParentOffsetInWindow
            r0 = r6
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r0.dispatchNestedScroll(r1, r2, r3, r4, r5)
            int[] r7 = r6.mParentOffsetInWindow
            r8 = 1
            r7 = r7[r8]
            int r11 = r11 + r7
            if (r11 == 0) goto L46
            boolean r7 = r6.mEnableOverScrollDrag
            if (r7 != 0) goto L2b
            if (r11 >= 0) goto L23
            boolean r7 = r6.isEnableRefresh()
            if (r7 != 0) goto L2b
        L23:
            if (r11 <= 0) goto L46
            boolean r7 = r6.isEnableLoadMore()
            if (r7 == 0) goto L46
        L2b:
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r7 = r6.mViceState
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r8 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.None
            if (r7 != r8) goto L3d
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 r7 = r6.mKernel
            if (r11 <= 0) goto L38
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r8 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.PullUpToLoad
            goto L3a
        L38:
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r8 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.PullDownToRefresh
        L3a:
            r7.setState(r8)
        L3d:
            int r7 = r6.mTotalUnconsumed
            int r7 = r7 - r11
            r6.mTotalUnconsumed = r7
            float r7 = (float) r7
            r6.moveSpinnerInfinitely(r7)
        L46:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.onNestedScroll(android.view.View, int, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(android.view.View r2, android.view.View r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.view.NestedScrollingParentHelper r0 = r1.mNestedScrollingParentHelper
            r0.onNestedScrollAccepted(r2, r3, r4)
            r2 = r4 & 2
            r1.startNestedScroll(r2)
            int r2 = r1.mSpinner
            r1.mTotalUnconsumed = r2
            r2 = 1
            r1.mNestedScrollInProgress = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.onNestedScrollAccepted(android.view.View, android.view.View, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(android.view.View r2, android.view.View r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r2 = r1.isEnabled()
            if (r2 == 0) goto L27
            boolean r2 = r1.isNestedScrollingEnabled()
            if (r2 == 0) goto L27
            r2 = r4 & 2
            if (r2 == 0) goto L27
            boolean r2 = r1.mEnableOverScrollDrag
            if (r2 != 0) goto L25
            boolean r2 = r1.isEnableRefresh()
            if (r2 != 0) goto L25
            boolean r2 = r1.isEnableLoadMore()
            if (r2 == 0) goto L27
        L25:
            r2 = 1
            goto L28
        L27:
            r2 = 0
        L28:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.onStartNestedScroll(android.view.View, android.view.View, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.view.NestedScrollingParentHelper r0 = r1.mNestedScrollingParentHelper
            r0.onStopNestedScroll(r2)
            r2 = 0
            r1.mNestedScrollInProgress = r2
            r1.mTotalUnconsumed = r2
            r1.overSpinner()
            r1.stopNestedScroll()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.onStopNestedScroll(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void overSpinner() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = r4.mState
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.TwoLevel
            if (r0 != r1) goto L3e
            android.view.VelocityTracker r0 = r4.mVelocityTracker
            float r0 = r0.getYVelocity()
            r1 = -998637568(0xffffffffc47a0000, float:-1000.0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L33
            int r0 = r4.mSpinner
            int r1 = r4.getMeasuredHeight()
            int r1 = r1 / 2
            if (r0 <= r1) goto L33
            int r0 = r4.getMeasuredHeight()
            android.animation.ValueAnimator r0 = r4.animSpinner(r0)
            if (r0 == 0) goto Lc5
            int r1 = r4.mFloorDuration
            long r1 = (long) r1
            r0.setDuration(r1)
            goto Lc5
        L33:
            boolean r0 = r4.mIsBeingDragged
            if (r0 == 0) goto Lc5
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 r0 = r4.mKernel
            r0.finishTwoLevel()
            goto Lc5
        L3e:
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = r4.mState
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.Loading
            r2 = 0
            if (r0 == r1) goto Lb4
            boolean r0 = r4.mEnableFooterFollowWhenLoadFinished
            if (r0 == 0) goto L58
            boolean r0 = r4.mFooterNoMoreData
            if (r0 == 0) goto L58
            int r0 = r4.mSpinner
            if (r0 >= 0) goto L58
            boolean r0 = r4.isEnableLoadMore()
            if (r0 == 0) goto L58
            goto Lb4
        L58:
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = r4.mState
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.Refreshing
            if (r0 != r1) goto L6e
            int r0 = r4.mSpinner
            int r1 = r4.mHeaderHeight
            if (r0 <= r1) goto L68
            r4.animSpinner(r1)
            goto Lc5
        L68:
            if (r0 >= 0) goto Lc5
            r4.animSpinner(r2)
            goto Lc5
        L6e:
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = r4.mState
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.PullDownToRefresh
            if (r0 != r1) goto L7c
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 r0 = r4.mKernel
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.PullDownCanceled
            r0.setState(r1)
            goto Lc5
        L7c:
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = r4.mState
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.PullUpToLoad
            if (r0 != r1) goto L8a
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 r0 = r4.mKernel
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.PullDownCanceled
            r0.setState(r1)
            goto Lc5
        L8a:
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = r4.mState
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.ReleaseToRefresh
            if (r0 != r1) goto L94
            r4.setStateRefreshing()
            goto Lc5
        L94:
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = r4.mState
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.ReleaseToLoad
            if (r0 != r1) goto L9e
            r4.setStateLoading()
            goto Lc5
        L9e:
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = r4.mState
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.ReleaseToTwoLevel
            if (r0 != r1) goto Lac
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 r0 = r4.mKernel
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.TwoLevelReleased
            r0.setState(r1)
            goto Lc5
        Lac:
            int r0 = r4.mSpinner
            if (r0 == 0) goto Lc5
            r4.animSpinner(r2)
            goto Lc5
        Lb4:
            int r0 = r4.mSpinner
            int r1 = r4.mFooterHeight
            int r3 = -r1
            if (r0 >= r3) goto Lc0
            int r0 = -r1
            r4.animSpinner(r0)
            goto Lc5
        Lc0:
            if (r0 <= 0) goto Lc5
            r4.animSpinner(r2)
        Lc5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.overSpinner():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View
    public boolean post(java.lang.Runnable r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Handler r0 = r2.mHandler
            if (r0 != 0) goto L1e
            java.util.List<vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.yQbaB0> r0 = r2.mDelayedRunnables
            if (r0 != 0) goto L12
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L12:
            r2.mDelayedRunnables = r0
            vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.yQbaB0 r1 = new vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.yQbaB0
            r1.<init>(r3)
            r0.add(r1)
            r3 = 0
            return r3
        L1e:
            vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.yQbaB0 r1 = new vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.yQbaB0
            r1.<init>(r3)
            boolean r3 = r0.post(r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.post(java.lang.Runnable):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View
    public boolean postDelayed(java.lang.Runnable r3, long r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 != 0) goto L15
            vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.yQbaB0 r4 = new vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.yQbaB0
            r4.<init>(r3)
            r4.run()
            r3 = 1
            return r3
        L15:
            android.os.Handler r0 = r2.mHandler
            if (r0 != 0) goto L2e
            java.util.List<vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.yQbaB0> r0 = r2.mDelayedRunnables
            if (r0 != 0) goto L22
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L22:
            r2.mDelayedRunnables = r0
            vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.yQbaB0 r1 = new vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.yQbaB0
            r1.<init>(r3, r4)
            r0.add(r1)
            r3 = 0
            return r3
        L2e:
            vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.yQbaB0 r1 = new vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.yQbaB0
            r1.<init>(r3)
            boolean r3 = r0.postDelayed(r1, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.postDelayed(java.lang.Runnable, long):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.xxUSK0 r0 = r1.mRefreshContent
            android.view.View r0 = r0.getScrollableView()
            if (r0 == 0) goto L13
            boolean r0 = androidx.core.view.ViewCompat.isNestedScrollingEnabled(r0)
            if (r0 == 0) goto L16
        L13:
            super.requestDisallowInterceptTouchEvent(r2)
        L16:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.requestDisallowInterceptTouchEvent(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    @java.lang.Deprecated
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 resetNoMoreData() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r1.setNoMoreData(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.resetNoMoreData():vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    @java.lang.Deprecated
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 resetNoMoreData() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r1.resetNoMoreData()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.resetNoMoreData():vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void resetStatus() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = r2.mState
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.None
            if (r0 == r1) goto L14
            int r0 = r2.mSpinner
            if (r0 != 0) goto L14
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.None
            r2.notifyStateChanged(r0)
        L14:
            int r0 = r2.mSpinner
            if (r0 == 0) goto L1c
            r0 = 0
            r2.animSpinner(r0)
        L1c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.resetStatus():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setDisableContentWhenLoading(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mDisableContentWhenLoading = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setDisableContentWhenLoading(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setDisableContentWhenLoading(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setDisableContentWhenLoading(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setDisableContentWhenLoading(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setDisableContentWhenRefresh(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mDisableContentWhenRefresh = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setDisableContentWhenRefresh(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setDisableContentWhenRefresh(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setDisableContentWhenRefresh(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setDisableContentWhenRefresh(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setDragRate(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mDragRate = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setDragRate(float):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setDragRate(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setDragRate(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setDragRate(float):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setEnableAutoLoadMore(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mEnableAutoLoadMore = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setEnableAutoLoadMore(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setEnableAutoLoadMore(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setEnableAutoLoadMore(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setEnableAutoLoadMore(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setEnableClipFooterWhenFixedBehind(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mEnableClipFooterWhenFixedBehind = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setEnableClipFooterWhenFixedBehind(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setEnableClipFooterWhenFixedBehind(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setEnableClipFooterWhenFixedBehind(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setEnableClipFooterWhenFixedBehind(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setEnableClipHeaderWhenFixedBehind(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mEnableClipHeaderWhenFixedBehind = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setEnableClipHeaderWhenFixedBehind(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setEnableClipHeaderWhenFixedBehind(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setEnableClipHeaderWhenFixedBehind(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setEnableClipHeaderWhenFixedBehind(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setEnableFooterFollowWhenLoadFinished(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mEnableFooterFollowWhenLoadFinished = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setEnableFooterFollowWhenLoadFinished(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setEnableFooterFollowWhenLoadFinished(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setEnableFooterFollowWhenLoadFinished(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setEnableFooterFollowWhenLoadFinished(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setEnableFooterTranslationContent(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mEnableFooterTranslationContent = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setEnableFooterTranslationContent(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setEnableFooterTranslationContent(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setEnableFooterTranslationContent(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setEnableFooterTranslationContent(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setEnableHeaderTranslationContent(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mEnableHeaderTranslationContent = r2
            r2 = 1
            r1.mManualHeaderTranslationContent = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setEnableHeaderTranslationContent(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setEnableHeaderTranslationContent(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setEnableHeaderTranslationContent(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setEnableHeaderTranslationContent(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setEnableLoadMore(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r1.mManualLoadMore = r0
            r1.mEnableLoadMore = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setEnableLoadMore(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setEnableLoadMore(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setEnableLoadMore(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setEnableLoadMore(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setEnableLoadMoreWhenContentNotFull(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mEnableLoadMoreWhenContentNotFull = r2
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.xxUSK0 r0 = r1.mRefreshContent
            if (r0 == 0) goto Le
            r0.setEnableLoadMoreWhenContentNotFull(r2)
        Le:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setEnableLoadMoreWhenContentNotFull(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setEnableLoadMoreWhenContentNotFull(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setEnableLoadMoreWhenContentNotFull(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setEnableLoadMoreWhenContentNotFull(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setEnableNestedScroll(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.setNestedScrollingEnabled(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setEnableNestedScroll(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setEnableOverScrollBounce(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mEnableOverScrollBounce = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setEnableOverScrollBounce(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setEnableOverScrollBounce(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setEnableOverScrollBounce(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setEnableOverScrollBounce(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setEnableOverScrollDrag(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mEnableOverScrollDrag = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setEnableOverScrollDrag(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setEnableOverScrollDrag(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setEnableOverScrollDrag(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setEnableOverScrollDrag(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setEnablePureScrollMode(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mEnablePureScrollMode = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setEnablePureScrollMode(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setEnablePureScrollMode(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setEnablePureScrollMode(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setEnablePureScrollMode(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setEnableRefresh(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mEnableRefresh = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setEnableRefresh(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setEnableRefresh(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setEnableRefresh(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setEnableRefresh(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setEnableScrollContentWhenLoaded(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mEnableScrollContentWhenLoaded = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setEnableScrollContentWhenLoaded(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setEnableScrollContentWhenLoaded(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setEnableScrollContentWhenLoaded(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setEnableScrollContentWhenLoaded(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setEnableScrollContentWhenRefreshed(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mEnableScrollContentWhenRefreshed = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setEnableScrollContentWhenRefreshed(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setEnableScrollContentWhenRefreshed(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setEnableScrollContentWhenRefreshed(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setEnableScrollContentWhenRefreshed(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setFooterHeight(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.piX4i4.z8qBx0(r2)
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setFooterHeightPx(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setFooterHeight(float):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setFooterHeight(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setFooterHeight(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setFooterHeight(float):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setFooterHeightPx(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660 r0 = r2.mFooterHeightStatus
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660.CodeExact
            boolean r0 = r0.canReplaceWith(r1)
            if (r0 == 0) goto L2f
            r2.mFooterHeight = r3
            float r3 = (float) r3
            float r0 = r2.mFooterMaxDragRate
            r1 = 1065353216(0x3f800000, float:1.0)
            float r0 = r0 - r1
            float r3 = r3 * r0
            r0 = 0
            float r3 = java.lang.Math.max(r3, r0)
            int r3 = (int) r3
            r2.mFooterExtendHeight = r3
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660 r3 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660.CodeExactUnNotify
            r2.mFooterHeightStatus = r3
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1 r3 = r2.mRefreshFooter
            if (r3 == 0) goto L2f
            android.view.View r3 = r3.getView()
            r3.requestLayout()
        L2f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setFooterHeightPx(int):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setFooterHeightPx(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setFooterHeightPx(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setFooterHeightPx(int):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setFooterInsetStart(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.piX4i4.z8qBx0(r2)
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setFooterInsetStartPx(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setFooterInsetStart(float):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setFooterInsetStart(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setFooterInsetStart(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setFooterInsetStart(float):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setFooterInsetStartPx(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mFooterInsetStart = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setFooterInsetStartPx(int):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setFooterInsetStartPx(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setFooterInsetStartPx(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setFooterInsetStartPx(int):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setFooterMaxDragRate(float r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.mFooterMaxDragRate = r4
            int r0 = r3.mFooterHeight
            float r0 = (float) r0
            r1 = 1065353216(0x3f800000, float:1.0)
            float r4 = r4 - r1
            float r0 = r0 * r4
            r4 = 0
            float r4 = java.lang.Math.max(r0, r4)
            int r4 = (int) r4
            r3.mFooterExtendHeight = r4
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1 r0 = r3.mRefreshFooter
            if (r0 == 0) goto L26
            android.os.Handler r1 = r3.mHandler
            if (r1 == 0) goto L26
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 r1 = r3.mKernel
            int r2 = r3.mFooterHeight
            r0.onInitialized(r1, r2, r4)
            goto L2e
        L26:
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660 r4 = r3.mFooterHeightStatus
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660 r4 = r4.unNotify()
            r3.mFooterHeightStatus = r4
        L2e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setFooterMaxDragRate(float):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setFooterMaxDragRate(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setFooterMaxDragRate(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setFooterMaxDragRate(float):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setFooterTriggerRate(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mFooterTriggerRate = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setFooterTriggerRate(float):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setFooterTriggerRate(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setFooterTriggerRate(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setFooterTriggerRate(float):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setHeaderHeight(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.piX4i4.z8qBx0(r2)
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setHeaderHeightPx(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setHeaderHeight(float):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setHeaderHeight(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setHeaderHeight(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setHeaderHeight(float):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setHeaderHeightPx(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660 r0 = r2.mHeaderHeightStatus
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660.CodeExact
            boolean r0 = r0.canReplaceWith(r1)
            if (r0 == 0) goto L2f
            r2.mHeaderHeight = r3
            float r3 = (float) r3
            float r0 = r2.mHeaderMaxDragRate
            r1 = 1065353216(0x3f800000, float:1.0)
            float r0 = r0 - r1
            float r3 = r3 * r0
            r0 = 0
            float r3 = java.lang.Math.max(r3, r0)
            int r3 = (int) r3
            r2.mHeaderExtendHeight = r3
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660 r3 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660.CodeExactUnNotify
            r2.mHeaderHeightStatus = r3
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.fsk3U7 r3 = r2.mRefreshHeader
            if (r3 == 0) goto L2f
            android.view.View r3 = r3.getView()
            r3.requestLayout()
        L2f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setHeaderHeightPx(int):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setHeaderHeightPx(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setHeaderHeightPx(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setHeaderHeightPx(int):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setHeaderInsetStart(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.piX4i4.z8qBx0(r2)
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setHeaderInsetStartPx(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setHeaderInsetStart(float):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setHeaderInsetStart(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setHeaderInsetStart(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setHeaderInsetStart(float):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setHeaderInsetStartPx(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mHeaderInsetStart = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setHeaderInsetStartPx(int):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setHeaderInsetStartPx(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setHeaderInsetStartPx(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setHeaderInsetStartPx(int):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setHeaderMaxDragRate(float r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.mHeaderMaxDragRate = r4
            int r0 = r3.mHeaderHeight
            float r0 = (float) r0
            r1 = 1065353216(0x3f800000, float:1.0)
            float r4 = r4 - r1
            float r0 = r0 * r4
            r4 = 0
            float r4 = java.lang.Math.max(r0, r4)
            int r4 = (int) r4
            r3.mHeaderExtendHeight = r4
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.fsk3U7 r0 = r3.mRefreshHeader
            if (r0 == 0) goto L26
            android.os.Handler r1 = r3.mHandler
            if (r1 == 0) goto L26
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 r1 = r3.mKernel
            int r2 = r3.mHeaderHeight
            r0.onInitialized(r1, r2, r4)
            goto L2e
        L26:
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660 r4 = r3.mHeaderHeightStatus
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660 r4 = r4.unNotify()
            r3.mHeaderHeightStatus = r4
        L2e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setHeaderMaxDragRate(float):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setHeaderMaxDragRate(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setHeaderMaxDragRate(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setHeaderMaxDragRate(float):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setHeaderTriggerRate(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mHeaderTriggerRate = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setHeaderTriggerRate(float):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setHeaderTriggerRate(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setHeaderTriggerRate(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setHeaderTriggerRate(float):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    @java.lang.Deprecated
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setLoadmoreFinished(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setNoMoreData(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setLoadmoreFinished(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    @java.lang.Deprecated
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setLoadmoreFinished(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setLoadmoreFinished(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setLoadmoreFinished(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r1.mManualNestedScrolling = r0
            androidx.core.view.NestedScrollingChildHelper r0 = r1.mNestedScrollingChildHelper
            r0.setNestedScrollingEnabled(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setNestedScrollingEnabled(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setNoMoreData(boolean r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.mFooterNoMoreData = r3
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1 r0 = r2.mRefreshFooter
            if (r0 == 0) goto L35
            boolean r3 = r0.setNoMoreData(r3)
            if (r3 != 0) goto L35
            java.io.PrintStream r3 = java.lang.System.out
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DnzD"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.<init>(r1)
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1 r1 = r2.mRefreshFooter
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "Dnz7"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r3.println(r0)
        L35:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setNoMoreData(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setNoMoreData(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setNoMoreData(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setNoMoreData(boolean):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setOnLoadMoreListener(vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.xocdz8 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mLoadMoreListener = r2
            boolean r0 = r1.mEnableLoadMore
            if (r0 != 0) goto L14
            boolean r0 = r1.mManualLoadMore
            if (r0 != 0) goto L12
            if (r2 == 0) goto L12
            goto L14
        L12:
            r2 = 0
            goto L15
        L14:
            r2 = 1
        L15:
            r1.mEnableLoadMore = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setOnLoadMoreListener(vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.xocdz8):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setOnLoadMoreListener(vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.xocdz8 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setOnLoadMoreListener(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setOnLoadMoreListener(vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.xocdz8):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    @java.lang.Deprecated
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setOnLoadmoreListener(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.h2Nty4 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$13 r0 = new vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$13
            r0.<init>(r1, r2)
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setOnLoadMoreListener(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setOnLoadmoreListener(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.h2Nty4):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    @java.lang.Deprecated
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setOnLoadmoreListener(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.h2Nty4 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setOnLoadmoreListener(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setOnLoadmoreListener(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.h2Nty4):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setOnMultiPurposeListener(vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.ddwTi2 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mOnMultiPurposeListener = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setOnMultiPurposeListener(vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.ddwTi2):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setOnMultiPurposeListener(vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.ddwTi2 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setOnMultiPurposeListener(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setOnMultiPurposeListener(vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.ddwTi2):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setOnRefreshListener(vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.zmHPS5 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mRefreshListener = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setOnRefreshListener(vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.zmHPS5):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setOnRefreshListener(vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.zmHPS5 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setOnRefreshListener(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setOnRefreshListener(vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.zmHPS5):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setOnRefreshLoadMoreListener(vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.zeMOV3 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mRefreshListener = r2
            r1.mLoadMoreListener = r2
            boolean r0 = r1.mEnableLoadMore
            if (r0 != 0) goto L16
            boolean r0 = r1.mManualLoadMore
            if (r0 != 0) goto L14
            if (r2 == 0) goto L14
            goto L16
        L14:
            r2 = 0
            goto L17
        L16:
            r2 = 1
        L17:
            r1.mEnableLoadMore = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setOnRefreshLoadMoreListener(vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.zeMOV3):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setOnRefreshLoadMoreListener(vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.zeMOV3 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setOnRefreshLoadMoreListener(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setOnRefreshLoadMoreListener(vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.zeMOV3):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    @java.lang.Deprecated
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setOnRefreshLoadmoreListener(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.h3jWy9 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$14 r0 = new vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$14
            r0.<init>(r1, r2)
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setOnRefreshLoadMoreListener(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setOnRefreshLoadmoreListener(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.h3jWy9):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    @java.lang.Deprecated
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setOnRefreshLoadmoreListener(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.h3jWy9 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setOnRefreshLoadmoreListener(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setOnRefreshLoadmoreListener(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.h3jWy9):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setPrimaryColors(int... r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.fsk3U7 r0 = r1.mRefreshHeader
            if (r0 == 0) goto Lc
            r0.setPrimaryColors(r2)
        Lc:
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1 r0 = r1.mRefreshFooter
            if (r0 == 0) goto L13
            r0.setPrimaryColors(r2)
        L13:
            r1.mPrimaryColors = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setPrimaryColors(int[]):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setPrimaryColors(int[] r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setPrimaryColors(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setPrimaryColors(int[]):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setPrimaryColorsId(int... r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.length
            int[] r0 = new int[r0]
            r1 = 0
        L9:
            int r2 = r5.length
            if (r1 >= r2) goto L1b
            android.content.Context r2 = r4.getContext()
            r3 = r5[r1]
            int r2 = androidx.core.content.ContextCompat.getColor(r2, r3)
            r0[r1] = r2
            int r1 = r1 + 1
            goto L9
        L1b:
            r4.setPrimaryColors(r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setPrimaryColorsId(int[]):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setPrimaryColorsId(int[] r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setPrimaryColorsId(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setPrimaryColorsId(int[]):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setReboundDuration(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mReboundDuration = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setReboundDuration(int):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setReboundDuration(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setReboundDuration(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setReboundDuration(int):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setReboundInterpolator(android.view.animation.Interpolator r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mReboundInterpolator = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setReboundInterpolator(android.view.animation.Interpolator):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setReboundInterpolator(android.view.animation.Interpolator r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setReboundInterpolator(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setReboundInterpolator(android.view.animation.Interpolator):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setRefreshContent(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = -1
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 r2 = r1.setRefreshContent(r2, r0, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setRefreshContent(android.view.View):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setRefreshContent(android.view.View r2, int r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.xxUSK0 r0 = r1.mRefreshContent
            if (r0 == 0) goto L10
            android.view.View r0 = r0.getView()
            r1.removeView(r0)
        L10:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$cQUAx8 r0 = new vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$cQUAx8
            r0.<init>(r3, r4)
            r3 = 0
            r1.addView(r2, r3, r0)
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.fsk3U7 r3 = r1.mRefreshHeader
            if (r3 == 0) goto L3e
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05 r3 = r3.getSpinnerStyle()
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05 r4 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05.FixedBehind
            if (r3 != r4) goto L3e
            r1.bringChildToFront(r2)
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1 r3 = r1.mRefreshFooter
            if (r3 == 0) goto L62
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05 r3 = r3.getSpinnerStyle()
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05 r4 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05.FixedBehind
            if (r3 == r4) goto L62
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1 r3 = r1.mRefreshFooter
            android.view.View r3 = r3.getView()
            r1.bringChildToFront(r3)
            goto L62
        L3e:
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1 r3 = r1.mRefreshFooter
            if (r3 == 0) goto L62
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05 r3 = r3.getSpinnerStyle()
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05 r4 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05.FixedBehind
            if (r3 != r4) goto L62
            r1.bringChildToFront(r2)
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.fsk3U7 r3 = r1.mRefreshHeader
            if (r3 == 0) goto L62
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05 r3 = r3.getSpinnerStyle()
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05 r4 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05.FixedBehind
            if (r3 != r4) goto L62
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.fsk3U7 r3 = r1.mRefreshHeader
            android.view.View r3 = r3.getView()
            r1.bringChildToFront(r3)
        L62:
            vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.d7lgf7 r3 = new vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.d7lgf7
            r3.<init>(r2)
            r1.mRefreshContent = r3
            android.os.Handler r2 = r1.mHandler
            if (r2 == 0) goto L95
            int r2 = r1.mFixedHeaderViewId
            r3 = 0
            if (r2 <= 0) goto L77
            android.view.View r2 = r1.findViewById(r2)
            goto L78
        L77:
            r2 = r3
        L78:
            int r4 = r1.mFixedFooterViewId
            if (r4 <= 0) goto L80
            android.view.View r3 = r1.findViewById(r4)
        L80:
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.xxUSK0 r4 = r1.mRefreshContent
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.rDkYS9 r0 = r1.mScrollBoundaryDecider
            r4.setScrollBoundaryDecider(r0)
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.xxUSK0 r4 = r1.mRefreshContent
            boolean r0 = r1.mEnableLoadMoreWhenContentNotFull
            r4.setEnableLoadMoreWhenContentNotFull(r0)
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.xxUSK0 r4 = r1.mRefreshContent
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 r0 = r1.mKernel
            r4.setUpComponent(r0, r2, r3)
        L95:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setRefreshContent(android.view.View, int, int):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setRefreshFooter(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1 r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = -1
            r1 = -2
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r3 = r2.setRefreshFooter(r3, r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setRefreshFooter(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setRefreshFooter(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1 r3, int r4, int r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1 r0 = r2.mRefreshFooter
            if (r0 == 0) goto L10
            android.view.View r0 = r0.getView()
            r2.removeView(r0)
        L10:
            r2.mRefreshFooter = r3
            r3 = 0
            r2.mFooterBackgroundColor = r3
            r2.mFooterNeedTouchEventWhenLoading = r3
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660 r0 = r2.mFooterHeightStatus
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660 r0 = r0.unNotify()
            r2.mFooterHeightStatus = r0
            boolean r0 = r2.mManualLoadMore
            if (r0 == 0) goto L2a
            boolean r0 = r2.mEnableLoadMore
            if (r0 == 0) goto L28
            goto L2a
        L28:
            r0 = r3
            goto L2b
        L2a:
            r0 = 1
        L2b:
            r2.mEnableLoadMore = r0
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1 r0 = r2.mRefreshFooter
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05 r0 = r0.getSpinnerStyle()
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05.FixedBehind
            if (r0 != r1) goto L46
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1 r0 = r2.mRefreshFooter
            android.view.View r0 = r0.getView()
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$cQUAx8 r1 = new vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$cQUAx8
            r1.<init>(r4, r5)
            r2.addView(r0, r3, r1)
            goto L4f
        L46:
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1 r3 = r2.mRefreshFooter
            android.view.View r3 = r3.getView()
            r2.addView(r3, r4, r5)
        L4f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setRefreshFooter(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1, int, int):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setRefreshFooter(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setRefreshFooter(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setRefreshFooter(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setRefreshFooter(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1 r2, int r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setRefreshFooter(r2, r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setRefreshFooter(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1, int, int):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setRefreshHeader(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.fsk3U7 r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = -1
            r1 = -2
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r3 = r2.setRefreshHeader(r3, r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setRefreshHeader(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.fsk3U7):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 setRefreshHeader(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.fsk3U7 r3, int r4, int r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.fsk3U7 r0 = r2.mRefreshHeader
            if (r0 == 0) goto L10
            android.view.View r0 = r0.getView()
            r2.removeView(r0)
        L10:
            r2.mRefreshHeader = r3
            r0 = 0
            r2.mHeaderBackgroundColor = r0
            r2.mHeaderNeedTouchEventWhenRefreshing = r0
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660 r1 = r2.mHeaderHeightStatus
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.qID660 r1 = r1.unNotify()
            r2.mHeaderHeightStatus = r1
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05 r3 = r3.getSpinnerStyle()
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.uUkK05.FixedBehind
            if (r3 != r1) goto L36
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.fsk3U7 r3 = r2.mRefreshHeader
            android.view.View r3 = r3.getView()
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$cQUAx8 r1 = new vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$cQUAx8
            r1.<init>(r4, r5)
            r2.addView(r3, r0, r1)
            goto L3f
        L36:
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.fsk3U7 r3 = r2.mRefreshHeader
            android.view.View r3 = r3.getView()
            r2.addView(r3, r4, r5)
        L3f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setRefreshHeader(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.fsk3U7, int, int):vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setRefreshHeader(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.fsk3U7 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setRefreshHeader(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setRefreshHeader(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.fsk3U7):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public /* bridge */ /* synthetic */ vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setRefreshHeader(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.fsk3U7 r2, int r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r2 = r1.setRefreshHeader(r2, r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setRefreshHeader(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.fsk3U7, int, int):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22
    public vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 setScrollBoundaryDecider(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.rDkYS9 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mScrollBoundaryDecider = r2
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.xxUSK0 r0 = r1.mRefreshContent
            if (r0 == 0) goto Le
            r0.setScrollBoundaryDecider(r2)
        Le:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setScrollBoundaryDecider(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.rDkYS9):vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void setStateDirectLoading() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = r4.mState
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.Loading
            if (r0 == r1) goto L3d
            long r0 = java.lang.System.currentTimeMillis()
            r4.mLastLoadingTime = r0
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.Loading
            r4.notifyStateChanged(r0)
            r0 = 1
            r4.mFooterLocked = r0
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1 r0 = r4.mRefreshFooter
            if (r0 == 0) goto L24
            int r1 = r4.mFooterHeight
            int r2 = r4.mFooterExtendHeight
            r0.onStartAnimator(r4, r1, r2)
        L24:
            vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.xocdz8 r0 = r4.mLoadMoreListener
            if (r0 == 0) goto L2b
            r0.onLoadMore(r4)
        L2b:
            vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.ddwTi2 r0 = r4.mOnMultiPurposeListener
            if (r0 == 0) goto L3d
            r0.onLoadMore(r4)
            vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.ddwTi2 r0 = r4.mOnMultiPurposeListener
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1 r1 = r4.mRefreshFooter
            int r2 = r4.mFooterHeight
            int r3 = r4.mFooterExtendHeight
            r0.onFooterStartAnimator(r1, r2, r3)
        L3d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setStateDirectLoading():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void setStateLoading() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$5 r0 = new vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$5
            r0.<init>(r6)
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.LoadReleased
            r6.notifyStateChanged(r1)
            int r1 = r6.mFooterHeight
            int r1 = -r1
            android.animation.ValueAnimator r1 = r6.animSpinner(r1)
            if (r1 == 0) goto L1b
            r1.addListener(r0)
        L1b:
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1 r2 = r6.mRefreshFooter
            if (r2 == 0) goto L26
            int r3 = r6.mFooterHeight
            int r4 = r6.mFooterExtendHeight
            r2.onReleased(r6, r3, r4)
        L26:
            vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.ddwTi2 r2 = r6.mOnMultiPurposeListener
            if (r2 == 0) goto L33
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1 r3 = r6.mRefreshFooter
            int r4 = r6.mFooterHeight
            int r5 = r6.mFooterExtendHeight
            r2.onFooterReleased(r3, r4, r5)
        L33:
            if (r1 != 0) goto L39
            r1 = 0
            r0.onAnimationEnd(r1)
        L39:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setStateLoading():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void setStateRefreshing() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$6 r0 = new vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$6
            r0.<init>(r6)
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r1 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.RefreshReleased
            r6.notifyStateChanged(r1)
            int r1 = r6.mHeaderHeight
            android.animation.ValueAnimator r1 = r6.animSpinner(r1)
            if (r1 == 0) goto L1a
            r1.addListener(r0)
        L1a:
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.fsk3U7 r2 = r6.mRefreshHeader
            if (r2 == 0) goto L25
            int r3 = r6.mHeaderHeight
            int r4 = r6.mHeaderExtendHeight
            r2.onReleased(r6, r3, r4)
        L25:
            vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.ddwTi2 r2 = r6.mOnMultiPurposeListener
            if (r2 == 0) goto L32
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.fsk3U7 r3 = r6.mRefreshHeader
            int r4 = r6.mHeaderHeight
            int r5 = r6.mHeaderExtendHeight
            r2.onHeaderReleased(r3, r4, r5)
        L32:
            if (r1 != 0) goto L38
            r1 = 0
            r0.onAnimationEnd(r1)
        L38:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setStateRefreshing():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void setViceState(vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = r2.mState
            boolean r0 = r0.dragging
            if (r0 == 0) goto L1c
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = r2.mState
            boolean r0 = r0.isHeader()
            boolean r1 = r3.isHeader()
            if (r0 == r1) goto L1c
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.None
            r2.notifyStateChanged(r0)
        L1c:
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = r2.mViceState
            if (r0 == r3) goto L22
            r2.mViceState = r3
        L22:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.setViceState(vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected boolean startFlingIfNeed(java.lang.Float r13) {
        /*
            r12 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r13 != 0) goto Le
            android.view.VelocityTracker r13 = r12.mVelocityTracker
            float r13 = r13.getYVelocity()
            goto L12
        Le:
            float r13 = r13.floatValue()
        L12:
            float r0 = java.lang.Math.abs(r13)
            int r1 = r12.mMinimumVelocity
            float r1 = (float) r1
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r1 = 0
            if (r0 <= 0) goto L9e
            r0 = 0
            int r2 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r2 >= 0) goto L45
            boolean r2 = r12.mEnableOverScrollBounce
            if (r2 == 0) goto L31
            boolean r2 = r12.mEnableOverScrollDrag
            if (r2 != 0) goto L61
            boolean r2 = r12.isEnableLoadMore()
            if (r2 != 0) goto L61
        L31:
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r2 = r12.mState
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r3 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.Loading
            if (r2 != r3) goto L3b
            int r2 = r12.mSpinner
            if (r2 >= 0) goto L61
        L3b:
            boolean r2 = r12.mEnableAutoLoadMore
            if (r2 == 0) goto L45
            boolean r2 = r12.isEnableLoadMore()
            if (r2 != 0) goto L61
        L45:
            int r2 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r2 <= 0) goto L7d
            boolean r2 = r12.mEnableOverScrollBounce
            if (r2 == 0) goto L57
            boolean r2 = r12.mEnableOverScrollDrag
            if (r2 != 0) goto L61
            boolean r2 = r12.isEnableRefresh()
            if (r2 != 0) goto L61
        L57:
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r2 = r12.mState
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r3 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.Refreshing
            if (r2 != r3) goto L7d
            int r2 = r12.mSpinner
            if (r2 > 0) goto L7d
        L61:
            r12.mVerticalPermit = r1
            android.widget.Scroller r3 = r12.mScroller
            float r2 = -r13
            int r7 = (int) r2
            r10 = -2147483647(0xffffffff80000001, float:-1.4E-45)
            r11 = 2147483647(0x7fffffff, float:NaN)
            r4 = 0
            r5 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r3.fling(r4, r5, r6, r7, r8, r9, r10, r11)
            android.widget.Scroller r2 = r12.mScroller
            r2.computeScrollOffset()
            r12.invalidate()
        L7d:
            int r2 = r12.mSpinner
            float r2 = (float) r2
            float r2 = r2 * r13
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L9e
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = r12.mState
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r2 = vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1.TwoLevel
            if (r0 == r2) goto L9e
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r0 = r12.mState
            vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1 r2 = r12.mViceState
            if (r0 == r2) goto L9e
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$hdU0B8 r0 = new vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$hdU0B8
            r0.<init>(r12, r13)
            java.lang.Runnable r13 = r0.start()
            r12.animationRunnable = r13
            r13 = 1
            return r13
        L9e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.startFlingIfNeed(java.lang.Float):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean startNestedScroll(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.view.NestedScrollingChildHelper r0 = r1.mNestedScrollingChildHelper
            boolean r2 = r0.startNestedScroll(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.startNestedScroll(int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void stopNestedScroll() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.view.NestedScrollingChildHelper r0 = r1.mNestedScrollingChildHelper
            r0.stopNestedScroll()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.stopNestedScroll():void");
    }
}
