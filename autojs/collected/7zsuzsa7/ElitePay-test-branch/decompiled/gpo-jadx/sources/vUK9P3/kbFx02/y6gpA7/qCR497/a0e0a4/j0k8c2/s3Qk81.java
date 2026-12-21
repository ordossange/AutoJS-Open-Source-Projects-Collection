package vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class s3Qk81 extends View {
    private int endAngle;
    private ValueAnimator mAnimator;
    private int mOutsideCircle;
    private Paint mPantR;
    private Paint mPath;
    private int mRadius;
    private RectF mRect;
    private int stratAngle;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public s3Qk81(android.content.Context r2) {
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
            r1.endAngle = r2
            r0 = 270(0x10e, float:3.78E-43)
            r1.stratAngle = r0
            r1.mRadius = r2
            r1.mOutsideCircle = r2
            android.graphics.RectF r2 = new android.graphics.RectF
            r0 = 0
            r2.<init>(r0, r0, r0, r0)
            r1.mRect = r2
            r1.dzBDh8()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.s3Qk81.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ int access$002(vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.s3Qk81 r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.endAngle = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.s3Qk81.access$002(vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.s3Qk81, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void dzBDh8() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r5.mPath = r0
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r5.mPantR = r0
            android.graphics.Paint r0 = r5.mPath
            r1 = 1
            r0.setAntiAlias(r1)
            android.graphics.Paint r0 = r5.mPantR
            r0.setAntiAlias(r1)
            android.graphics.Paint r0 = r5.mPath
            r1 = -1
            r0.setColor(r1)
            android.graphics.Paint r0 = r5.mPantR
            r2 = 1426063360(0x55000000, float:8.796093E12)
            r0.setColor(r2)
            vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.piX4i4 r0 = new vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.piX4i4
            r0.<init>()
            r2 = 1101004800(0x41a00000, float:20.0)
            int r2 = r0.thEMs2(r2)
            r5.mRadius = r2
            r2 = 1088421888(0x40e00000, float:7.0)
            int r2 = r0.thEMs2(r2)
            r5.mOutsideCircle = r2
            android.graphics.Paint r2 = r5.mPath
            r3 = 1077936128(0x40400000, float:3.0)
            int r4 = r0.thEMs2(r3)
            float r4 = (float) r4
            r2.setStrokeWidth(r4)
            android.graphics.Paint r2 = r5.mPantR
            int r0 = r0.thEMs2(r3)
            float r0 = (float) r0
            r2.setStrokeWidth(r0)
            r0 = 0
            r2 = 360(0x168, float:5.04E-43)
            int[] r0 = new int[]{r0, r2}
            android.animation.ValueAnimator r0 = android.animation.ValueAnimator.ofInt(r0)
            r5.mAnimator = r0
            r2 = 720(0x2d0, double:3.557E-321)
            r0.setDuration(r2)
            android.animation.ValueAnimator r0 = r5.mAnimator
            r0.setRepeatCount(r1)
            android.animation.ValueAnimator r0 = r5.mAnimator
            android.view.animation.AccelerateDecelerateInterpolator r1 = new android.view.animation.AccelerateDecelerateInterpolator
            r1.<init>()
            r0.setInterpolator(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.s3Qk81.dzBDh8():void");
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
    protected void onAttachedToWindow() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onAttachedToWindow()
            android.animation.ValueAnimator r0 = r2.mAnimator
            vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.s3Qk81$1 r1 = new vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.s3Qk81$1
            r1.<init>(r2)
            r0.addUpdateListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.s3Qk81.onAttachedToWindow():void");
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
    protected void onDetachedFromWindow() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onDetachedFromWindow()
            android.animation.ValueAnimator r0 = r1.mAnimator
            r0.removeAllUpdateListeners()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.s3Qk81.onDetachedFromWindow():void");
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
    protected void onDraw(android.graphics.Canvas r14) {
        /*
            r13 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onDraw(r14)
            int r0 = r13.getWidth()
            int r1 = r13.getHeight()
            boolean r2 = r13.isInEditMode()
            if (r2 == 0) goto L1d
            r2 = 0
            r13.stratAngle = r2
            r2 = 270(0x10e, float:3.78E-43)
            r13.endAngle = r2
        L1d:
            android.graphics.Paint r2 = r13.mPath
            android.graphics.Paint$Style r3 = android.graphics.Paint.Style.FILL
            r2.setStyle(r3)
            int r0 = r0 / 2
            float r2 = (float) r0
            int r1 = r1 / 2
            float r3 = (float) r1
            int r4 = r13.mRadius
            float r4 = (float) r4
            android.graphics.Paint r5 = r13.mPath
            r14.drawCircle(r2, r3, r4, r5)
            android.graphics.Paint r4 = r13.mPath
            android.graphics.Paint$Style r5 = android.graphics.Paint.Style.STROKE
            r4.setStyle(r5)
            int r4 = r13.mRadius
            int r5 = r13.mOutsideCircle
            int r4 = r4 + r5
            float r4 = (float) r4
            android.graphics.Paint r5 = r13.mPath
            r14.drawCircle(r2, r3, r4, r5)
            android.graphics.Paint r2 = r13.mPantR
            android.graphics.Paint$Style r3 = android.graphics.Paint.Style.FILL
            r2.setStyle(r3)
            android.graphics.RectF r2 = r13.mRect
            int r3 = r13.mRadius
            int r4 = r0 - r3
            float r4 = (float) r4
            int r5 = r1 - r3
            float r5 = (float) r5
            int r6 = r0 + r3
            float r6 = (float) r6
            int r3 = r3 + r1
            float r3 = (float) r3
            r2.set(r4, r5, r6, r3)
            android.graphics.RectF r8 = r13.mRect
            int r2 = r13.stratAngle
            float r9 = (float) r2
            int r2 = r13.endAngle
            float r10 = (float) r2
            r11 = 1
            android.graphics.Paint r12 = r13.mPantR
            r7 = r14
            r7.drawArc(r8, r9, r10, r11, r12)
            int r2 = r13.mRadius
            int r3 = r13.mOutsideCircle
            int r2 = r2 + r3
            r13.mRadius = r2
            android.graphics.Paint r2 = r13.mPantR
            android.graphics.Paint$Style r3 = android.graphics.Paint.Style.STROKE
            r2.setStyle(r3)
            android.graphics.RectF r2 = r13.mRect
            int r3 = r13.mRadius
            int r4 = r0 - r3
            float r4 = (float) r4
            int r5 = r1 - r3
            float r5 = (float) r5
            int r0 = r0 + r3
            float r0 = (float) r0
            int r1 = r1 + r3
            float r1 = (float) r1
            r2.set(r4, r5, r0, r1)
            android.graphics.RectF r7 = r13.mRect
            int r0 = r13.stratAngle
            float r8 = (float) r0
            int r0 = r13.endAngle
            float r9 = (float) r0
            r10 = 0
            android.graphics.Paint r11 = r13.mPantR
            r6 = r14
            r6.drawArc(r7, r8, r9, r10, r11)
            int r14 = r13.mRadius
            int r0 = r13.mOutsideCircle
            int r14 = r14 - r0
            r13.mRadius = r14
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.s3Qk81.onDraw(android.graphics.Canvas):void");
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
    protected void onMeasure(int r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.getSuggestedMinimumWidth()
            int r2 = resolveSize(r0, r2)
            int r0 = r1.getSuggestedMinimumHeight()
            int r3 = resolveSize(r0, r3)
            r1.setMeasuredDimension(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.s3Qk81.onMeasure(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setBackColor(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Paint r0 = r2.mPantR
            r1 = 16777215(0xffffff, float:2.3509886E-38)
            r3 = r3 & r1
            r1 = 1426063360(0x55000000, float:8.796093E12)
            r3 = r3 | r1
            r0.setColor(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.s3Qk81.setBackColor(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setFrontColor(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Paint r0 = r1.mPath
            r0.setColor(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.s3Qk81.setFrontColor(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void startAnim() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.animation.ValueAnimator r0 = r1.mAnimator
            if (r0 == 0) goto Lc
            r0.start()
        Lc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.s3Qk81.startAnim():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void stopAnim() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.animation.ValueAnimator r0 = r1.mAnimator
            if (r0 == 0) goto L14
            boolean r0 = r0.isRunning()
            if (r0 == 0) goto L14
            android.animation.ValueAnimator r0 = r1.mAnimator
            r0.cancel()
        L14:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.s3Qk81.stopAnim():void");
    }
}
