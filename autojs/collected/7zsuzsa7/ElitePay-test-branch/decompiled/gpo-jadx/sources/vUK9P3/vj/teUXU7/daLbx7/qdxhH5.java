package vUK9P3.vj.teUXU7.daLbx7;

import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes2.dex */
public class qdxhH5 extends LinearLayout implements Runnable {
    private int INVALIDATE_DURATION;
    private float mCenterX;
    private float mCenterY;
    private eBAw60 mDispatchUpTouchEventRunnable;
    private boolean mIsPressed;
    private int[] mLocationInScreen;
    private int mMaxBetweenWidthAndHeight;
    private int mMaxRevealRadius;
    private int mMinBetweenWidthAndHeight;
    private Paint mPaint;
    private int mRevealRadius;
    private int mRevealRadiusGap;
    private boolean mShouldDoAnimation;
    private int mTargetHeight;
    private int mTargetWidth;
    private View mTouchTarget;

    private class eBAw60 implements Runnable {
        public MotionEvent event;
        final /* synthetic */ qdxhH5 this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private eBAw60(vUK9P3.vj.teUXU7.daLbx7.qdxhH5 r2) {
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.qdxhH5.eBAw60.<init>(vUK9P3.vj.teUXU7.daLbx7.qdxhH5):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ eBAw60(vUK9P3.vj.teUXU7.daLbx7.qdxhH5 r2, vUK9P3.vj.teUXU7.daLbx7.qdxhH5.AnonymousClass1 r3) {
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.qdxhH5.eBAw60.<init>(vUK9P3.vj.teUXU7.daLbx7.qdxhH5, vUK9P3.vj.teUXU7.daLbx7.qdxhH5$1):void");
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
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.vj.teUXU7.daLbx7.qdxhH5 r0 = r4.this$0
                android.view.View r0 = vUK9P3.vj.teUXU7.daLbx7.qdxhH5.access$100(r0)
                if (r0 == 0) goto L3d
                vUK9P3.vj.teUXU7.daLbx7.qdxhH5 r0 = r4.this$0
                android.view.View r0 = vUK9P3.vj.teUXU7.daLbx7.qdxhH5.access$100(r0)
                boolean r0 = r0.isEnabled()
                if (r0 != 0) goto L1a
                goto L3d
            L1a:
                vUK9P3.vj.teUXU7.daLbx7.qdxhH5 r0 = r4.this$0
                android.view.View r1 = vUK9P3.vj.teUXU7.daLbx7.qdxhH5.access$100(r0)
                android.view.MotionEvent r2 = r4.event
                float r2 = r2.getRawX()
                int r2 = (int) r2
                android.view.MotionEvent r3 = r4.event
                float r3 = r3.getRawY()
                int r3 = (int) r3
                boolean r0 = vUK9P3.vj.teUXU7.daLbx7.qdxhH5.access$200(r0, r1, r2, r3)
                if (r0 == 0) goto L3d
                vUK9P3.vj.teUXU7.daLbx7.qdxhH5 r0 = r4.this$0
                android.view.View r0 = vUK9P3.vj.teUXU7.daLbx7.qdxhH5.access$100(r0)
                r0.performClick()
            L3d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.qdxhH5.eBAw60.run():void");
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
    public qdxhH5(android.content.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            android.graphics.Paint r2 = new android.graphics.Paint
            r0 = 1
            r2.<init>(r0)
            r1.mPaint = r2
            r2 = 0
            r1.mRevealRadius = r2
            r0 = 2
            int[] r0 = new int[r0]
            r1.mLocationInScreen = r0
            r1.mShouldDoAnimation = r2
            r1.mIsPressed = r2
            r2 = 50
            r1.INVALIDATE_DURATION = r2
            vUK9P3.vj.teUXU7.daLbx7.qdxhH5$eBAw60 r2 = new vUK9P3.vj.teUXU7.daLbx7.qdxhH5$eBAw60
            r0 = 0
            r2.<init>(r1, r0)
            r1.mDispatchUpTouchEventRunnable = r2
            r1.init()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.qdxhH5.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public qdxhH5(android.content.Context r2, android.util.AttributeSet r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3)
            android.graphics.Paint r2 = new android.graphics.Paint
            r3 = 1
            r2.<init>(r3)
            r1.mPaint = r2
            r2 = 0
            r1.mRevealRadius = r2
            r3 = 2
            int[] r3 = new int[r3]
            r1.mLocationInScreen = r3
            r1.mShouldDoAnimation = r2
            r1.mIsPressed = r2
            r2 = 50
            r1.INVALIDATE_DURATION = r2
            vUK9P3.vj.teUXU7.daLbx7.qdxhH5$eBAw60 r2 = new vUK9P3.vj.teUXU7.daLbx7.qdxhH5$eBAw60
            r3 = 0
            r2.<init>(r1, r3)
            r1.mDispatchUpTouchEventRunnable = r2
            r1.init()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.qdxhH5.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public qdxhH5(android.content.Context r2, android.util.AttributeSet r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3, r4)
            android.graphics.Paint r2 = new android.graphics.Paint
            r3 = 1
            r2.<init>(r3)
            r1.mPaint = r2
            r2 = 0
            r1.mRevealRadius = r2
            r3 = 2
            int[] r3 = new int[r3]
            r1.mLocationInScreen = r3
            r1.mShouldDoAnimation = r2
            r1.mIsPressed = r2
            r2 = 50
            r1.INVALIDATE_DURATION = r2
            vUK9P3.vj.teUXU7.daLbx7.qdxhH5$eBAw60 r2 = new vUK9P3.vj.teUXU7.daLbx7.qdxhH5$eBAw60
            r3 = 0
            r2.<init>(r1, r3)
            r1.mDispatchUpTouchEventRunnable = r2
            r1.init()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.qdxhH5.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private android.view.View aUZf97(android.view.View r3, int r4, int r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r3 = r3.getTouchables()
            java.util.Iterator r3 = r3.iterator()
        Ld:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L20
            java.lang.Object r0 = r3.next()
            android.view.View r0 = (android.view.View) r0
            boolean r1 = r2.al0pT1(r0, r4, r5)
            if (r1 == 0) goto Ld
            goto L21
        L20:
            r0 = 0
        L21:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.qdxhH5.aUZf97(android.view.View, int, int):android.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ android.view.View access$100(vUK9P3.vj.teUXU7.daLbx7.qdxhH5 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r1 = r1.mTouchTarget
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.qdxhH5.access$100(vUK9P3.vj.teUXU7.daLbx7.qdxhH5):android.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ boolean access$200(vUK9P3.vj.teUXU7.daLbx7.qdxhH5 r1, android.view.View r2, int r3, int r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r1 = r1.al0pT1(r2, r3, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.qdxhH5.access$200(vUK9P3.vj.teUXU7.daLbx7.qdxhH5, android.view.View, int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean al0pT1(android.view.View r7, int r8, int r9) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2
            int[] r0 = new int[r0]
            r7.getLocationOnScreen(r0)
            r1 = 0
            r2 = r0[r1]
            r3 = 1
            r0 = r0[r3]
            int r4 = r7.getMeasuredWidth()
            int r4 = r4 + r2
            int r5 = r7.getMeasuredHeight()
            int r5 = r5 + r0
            boolean r7 = r7.isClickable()
            if (r7 == 0) goto L2a
            if (r9 < r0) goto L2a
            if (r9 > r5) goto L2a
            if (r8 < r2) goto L2a
            if (r8 > r4) goto L2a
            return r3
        L2a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.qdxhH5.al0pT1(android.view.View, int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void bN2JY4(android.view.MotionEvent r2, android.view.View r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r2.getX()
            r1.mCenterX = r0
            float r2 = r2.getY()
            r1.mCenterY = r2
            int r2 = r3.getMeasuredWidth()
            r1.mTargetWidth = r2
            int r2 = r3.getMeasuredHeight()
            r1.mTargetHeight = r2
            int r0 = r1.mTargetWidth
            int r2 = java.lang.Math.min(r0, r2)
            r1.mMinBetweenWidthAndHeight = r2
            int r2 = r1.mTargetWidth
            int r0 = r1.mTargetHeight
            int r2 = java.lang.Math.max(r2, r0)
            r1.mMaxBetweenWidthAndHeight = r2
            r2 = 0
            r1.mRevealRadius = r2
            r0 = 1
            r1.mShouldDoAnimation = r0
            r1.mIsPressed = r0
            int r0 = r1.mMinBetweenWidthAndHeight
            int r0 = r0 / 8
            r1.mRevealRadiusGap = r0
            r0 = 2
            int[] r0 = new int[r0]
            r3.getLocationOnScreen(r0)
            r3 = r0[r2]
            int[] r0 = r1.mLocationInScreen
            r2 = r0[r2]
            int r3 = r3 - r2
            float r2 = r1.mCenterX
            int r2 = (int) r2
            int r2 = r2 - r3
            int r3 = r1.mTargetWidth
            int r3 = r3 - r2
            int r2 = java.lang.Math.max(r2, r3)
            r1.mMaxRevealRadius = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.qdxhH5.bN2JY4(android.view.MotionEvent, android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void init() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r3.setWillNotDraw(r0)
            android.graphics.Paint r0 = r3.mPaint
            android.content.res.Resources r1 = r3.getResources()
            r2 = 2131034850(0x7f0502e2, float:1.768023E38)
            int r1 = r1.getColor(r2)
            r0.setColor(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.qdxhH5.init():void");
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
    protected void dispatchDraw(android.graphics.Canvas r13) {
        /*
            r12 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.dispatchDraw(r13)
            boolean r0 = r12.mShouldDoAnimation
            if (r0 == 0) goto L86
            int r0 = r12.mTargetWidth
            if (r0 <= 0) goto L86
            android.view.View r0 = r12.mTouchTarget
            if (r0 != 0) goto L15
            goto L86
        L15:
            int r0 = r12.mRevealRadius
            int r1 = r12.mMinBetweenWidthAndHeight
            r2 = 2
            int r1 = r1 / r2
            if (r0 <= r1) goto L25
            int r1 = r12.mRevealRadiusGap
            int r1 = r1 * 4
            int r0 = r0 + r1
            r12.mRevealRadius = r0
            goto L2a
        L25:
            int r1 = r12.mRevealRadiusGap
            int r0 = r0 + r1
            r12.mRevealRadius = r0
        L2a:
            int[] r0 = r12.mLocationInScreen
            r12.getLocationOnScreen(r0)
            int[] r0 = new int[r2]
            android.view.View r1 = r12.mTouchTarget
            r1.getLocationOnScreen(r0)
            r1 = 0
            r2 = r0[r1]
            int[] r3 = r12.mLocationInScreen
            r4 = r3[r1]
            int r8 = r2 - r4
            r2 = 1
            r0 = r0[r2]
            r2 = r3[r2]
            int r9 = r0 - r2
            android.view.View r0 = r12.mTouchTarget
            int r0 = r0.getMeasuredWidth()
            int r10 = r8 + r0
            android.view.View r0 = r12.mTouchTarget
            int r0 = r0.getMeasuredHeight()
            int r11 = r9 + r0
            r13.save()
            r13.clipRect(r8, r9, r10, r11)
            float r0 = r12.mCenterX
            float r2 = r12.mCenterY
            int r3 = r12.mRevealRadius
            float r3 = (float) r3
            android.graphics.Paint r4 = r12.mPaint
            r13.drawCircle(r0, r2, r3, r4)
            r13.restore()
            int r13 = r12.mRevealRadius
            int r0 = r12.mMaxRevealRadius
            if (r13 > r0) goto L79
            int r13 = r12.INVALIDATE_DURATION
            long r6 = (long) r13
            r5 = r12
            r5.postInvalidateDelayed(r6, r8, r9, r10, r11)
            goto L86
        L79:
            boolean r13 = r12.mIsPressed
            if (r13 != 0) goto L86
            r12.mShouldDoAnimation = r1
            int r13 = r12.INVALIDATE_DURATION
            long r6 = (long) r13
            r5 = r12
            r5.postInvalidateDelayed(r6, r8, r9, r10, r11)
        L86:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.qdxhH5.dispatchDraw(android.graphics.Canvas):void");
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
    public boolean dispatchTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r5.getRawX()
            int r0 = (int) r0
            float r1 = r5.getRawY()
            int r1 = (int) r1
            int r2 = r5.getAction()
            if (r2 != 0) goto L33
            android.view.View r0 = r4.aUZf97(r4, r0, r1)
            if (r0 == 0) goto L56
            boolean r1 = r0.isClickable()
            if (r1 == 0) goto L56
            boolean r1 = r0.isEnabled()
            if (r1 == 0) goto L56
            r4.mTouchTarget = r0
            r4.bN2JY4(r5, r0)
            int r0 = r4.INVALIDATE_DURATION
            long r0 = (long) r0
            r4.postInvalidateDelayed(r0)
            goto L56
        L33:
            r0 = 0
            r1 = 1
            if (r2 != r1) goto L4b
            r4.mIsPressed = r0
            int r0 = r4.INVALIDATE_DURATION
            long r2 = (long) r0
            r4.postInvalidateDelayed(r2)
            vUK9P3.vj.teUXU7.daLbx7.qdxhH5$eBAw60 r0 = r4.mDispatchUpTouchEventRunnable
            r0.event = r5
            vUK9P3.vj.teUXU7.daLbx7.qdxhH5$eBAw60 r5 = r4.mDispatchUpTouchEventRunnable
            r2 = 40
            r4.postDelayed(r5, r2)
            return r1
        L4b:
            r1 = 3
            if (r2 != r1) goto L56
            r4.mIsPressed = r0
            int r0 = r4.INVALIDATE_DURATION
            long r0 = (long) r0
            r4.postInvalidateDelayed(r0)
        L56:
            boolean r5 = super.dispatchTouchEvent(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.qdxhH5.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r2, int r3, int r4, int r5, int r6) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onLayout(r2, r3, r4, r5, r6)
            int[] r2 = r1.mLocationInScreen
            r1.getLocationOnScreen(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.qdxhH5.onLayout(boolean, int, int, int, int):void");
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
    public boolean performClick() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 400(0x190, double:1.976E-321)
            r2.postDelayed(r2, r0)
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.qdxhH5.performClick():boolean");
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
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.performClick()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.qdxhH5.run():void");
    }
}
