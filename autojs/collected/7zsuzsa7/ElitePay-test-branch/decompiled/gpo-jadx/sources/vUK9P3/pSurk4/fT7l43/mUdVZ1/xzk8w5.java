package vUK9P3.pSurk4.fT7l43.mUdVZ1;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class xzk8w5 extends View {
    private int backgroundColor;
    private Paint backgroundPaint;
    private float backgroundStrokeWidth;
    private int color;
    private Paint foregroundPaint;
    private float lastProgress;
    private long mDuration;
    private float progress;
    private RectF rectF;
    private int startAngle;
    private float strokeWidth;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public xzk8w5(android.content.Context r3, android.util.AttributeSet r4) {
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
            r2.progress = r0
            r2.lastProgress = r0
            r0 = 1092616192(0x41200000, float:10.0)
            r2.strokeWidth = r0
            r2.backgroundStrokeWidth = r0
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r2.color = r0
            r0 = -7829368(0xffffffffff888888, float:NaN)
            r2.backgroundColor = r0
            r0 = 300(0x12c, double:1.48E-321)
            r2.mDuration = r0
            r0 = -90
            r2.startAngle = r0
            r2.init(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.xzk8w5.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ float access$002(vUK9P3.pSurk4.fT7l43.mUdVZ1.xzk8w5 r1, float r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.progress = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.xzk8w5.access$002(vUK9P3.pSurk4.fT7l43.mUdVZ1.xzk8w5, float):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void init(android.content.Context r3, android.util.AttributeSet r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r2.rectF = r0
            android.content.res.Resources$Theme r3 = r3.getTheme()
            int[] r0 = vUK9P3.pSurk4.fT7l43.R.styleable.MNHudCircularProgressBar
            r1 = 0
            android.content.res.TypedArray r3 = r3.obtainStyledAttributes(r4, r0, r1, r1)
            int r4 = vUK9P3.pSurk4.fT7l43.R.styleable.MNHudCircularProgressBar_mn_progress     // Catch: java.lang.Throwable -> L82
            float r0 = r2.progress     // Catch: java.lang.Throwable -> L82
            float r4 = r3.getFloat(r4, r0)     // Catch: java.lang.Throwable -> L82
            r2.progress = r4     // Catch: java.lang.Throwable -> L82
            int r4 = vUK9P3.pSurk4.fT7l43.R.styleable.MNHudCircularProgressBar_mn_progressbar_width     // Catch: java.lang.Throwable -> L82
            float r0 = r2.strokeWidth     // Catch: java.lang.Throwable -> L82
            float r4 = r3.getDimension(r4, r0)     // Catch: java.lang.Throwable -> L82
            r2.strokeWidth = r4     // Catch: java.lang.Throwable -> L82
            int r4 = vUK9P3.pSurk4.fT7l43.R.styleable.MNHudCircularProgressBar_mn_background_progressbar_width     // Catch: java.lang.Throwable -> L82
            float r0 = r2.backgroundStrokeWidth     // Catch: java.lang.Throwable -> L82
            float r4 = r3.getDimension(r4, r0)     // Catch: java.lang.Throwable -> L82
            r2.backgroundStrokeWidth = r4     // Catch: java.lang.Throwable -> L82
            int r4 = vUK9P3.pSurk4.fT7l43.R.styleable.MNHudCircularProgressBar_mn_progressbar_color     // Catch: java.lang.Throwable -> L82
            int r0 = r2.color     // Catch: java.lang.Throwable -> L82
            int r4 = r3.getInt(r4, r0)     // Catch: java.lang.Throwable -> L82
            r2.color = r4     // Catch: java.lang.Throwable -> L82
            int r4 = vUK9P3.pSurk4.fT7l43.R.styleable.MNHudCircularProgressBar_mn_background_progressbar_color     // Catch: java.lang.Throwable -> L82
            int r0 = r2.backgroundColor     // Catch: java.lang.Throwable -> L82
            int r4 = r3.getInt(r4, r0)     // Catch: java.lang.Throwable -> L82
            r2.backgroundColor = r4     // Catch: java.lang.Throwable -> L82
            r3.recycle()
            android.graphics.Paint r3 = new android.graphics.Paint
            r4 = 1
            r3.<init>(r4)
            r2.backgroundPaint = r3
            int r0 = r2.backgroundColor
            r3.setColor(r0)
            android.graphics.Paint r3 = r2.backgroundPaint
            android.graphics.Paint$Style r0 = android.graphics.Paint.Style.STROKE
            r3.setStyle(r0)
            android.graphics.Paint r3 = r2.backgroundPaint
            float r0 = r2.backgroundStrokeWidth
            r3.setStrokeWidth(r0)
            android.graphics.Paint r3 = new android.graphics.Paint
            r3.<init>(r4)
            r2.foregroundPaint = r3
            int r4 = r2.color
            r3.setColor(r4)
            android.graphics.Paint r3 = r2.foregroundPaint
            android.graphics.Paint$Style r4 = android.graphics.Paint.Style.STROKE
            r3.setStyle(r4)
            android.graphics.Paint r3 = r2.foregroundPaint
            float r4 = r2.strokeWidth
            r3.setStrokeWidth(r4)
            return
        L82:
            r4 = move-exception
            r3.recycle()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.xzk8w5.init(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getBackgroundColor() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.backgroundColor
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.xzk8w5.getBackgroundColor():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getBackgroundProgressBarWidth() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.backgroundStrokeWidth
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.xzk8w5.getBackgroundProgressBarWidth():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getColor() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.color
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.xzk8w5.getColor():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getProgress() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.progress
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.xzk8w5.getProgress():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getProgressBarWidth() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.strokeWidth
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.xzk8w5.getProgressBarWidth():float");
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
    protected void onDraw(android.graphics.Canvas r9) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onDraw(r9)
            android.graphics.RectF r0 = r8.rectF
            android.graphics.Paint r1 = r8.backgroundPaint
            r9.drawOval(r0, r1)
            r0 = 1135869952(0x43b40000, float:360.0)
            float r1 = r8.progress
            float r1 = r1 * r0
            r0 = 1120403456(0x42c80000, float:100.0)
            float r5 = r1 / r0
            android.graphics.RectF r3 = r8.rectF
            int r0 = r8.startAngle
            float r4 = (float) r0
            r6 = 0
            android.graphics.Paint r7 = r8.foregroundPaint
            r2 = r9
            r2.drawArc(r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.xzk8w5.onDraw(android.graphics.Canvas):void");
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
    protected void onMeasure(int r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.getSuggestedMinimumHeight()
            int r4 = getDefaultSize(r0, r4)
            int r0 = r2.getSuggestedMinimumWidth()
            int r3 = getDefaultSize(r0, r3)
            int r3 = java.lang.Math.min(r3, r4)
            r2.setMeasuredDimension(r3, r3)
            float r4 = r2.strokeWidth
            float r0 = r2.backgroundStrokeWidth
            int r1 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r1 <= 0) goto L25
            goto L26
        L25:
            r4 = r0
        L26:
            android.graphics.RectF r0 = r2.rectF
            r1 = 1073741824(0x40000000, float:2.0)
            float r4 = r4 / r1
            r1 = 0
            float r1 = r1 + r4
            float r3 = (float) r3
            float r3 = r3 - r4
            r0.set(r1, r1, r3, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.xzk8w5.onMeasure(int, int):void");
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
    public void setBackgroundColor(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.backgroundColor = r2
            android.graphics.Paint r0 = r1.backgroundPaint
            r0.setColor(r2)
            r1.invalidate()
            r1.requestLayout()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.xzk8w5.setBackgroundColor(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setBackgroundProgressBarWidth(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.backgroundStrokeWidth = r2
            android.graphics.Paint r0 = r1.backgroundPaint
            r0.setStrokeWidth(r2)
            r1.requestLayout()
            r1.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.xzk8w5.setBackgroundProgressBarWidth(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setColor(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.color = r2
            android.graphics.Paint r0 = r1.foregroundPaint
            r0.setColor(r2)
            r1.invalidate()
            r1.requestLayout()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.xzk8w5.setColor(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setProgress(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r1.setProgress(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.xzk8w5.setProgress(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setProgress(float r3, boolean r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1120403456(0x42c80000, float:100.0)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 > 0) goto Lc
            r0 = r3
        Lc:
            r2.progress = r0
            if (r4 == 0) goto L16
            r2.startAnim()
            r2.lastProgress = r3
            goto L19
        L16:
            r2.invalidate()
        L19:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.xzk8w5.setProgress(float, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setProgressBarWidth(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.strokeWidth = r2
            android.graphics.Paint r0 = r1.foregroundPaint
            r0.setStrokeWidth(r2)
            r1.requestLayout()
            r1.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.xzk8w5.setProgressBarWidth(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setProgressWithAnimation(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1500(0x5dc, float:2.102E-42)
            r1.setProgressWithAnimation(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.xzk8w5.setProgressWithAnimation(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setProgressWithAnimation(float r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            float[] r0 = new float[r0]
            r1 = 0
            r0[r1] = r3
            java.lang.String r3 = "DnZ7"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            android.animation.ObjectAnimator r3 = android.animation.ObjectAnimator.ofFloat(r2, r3, r0)
            long r0 = (long) r4
            r3.setDuration(r0)
            android.view.animation.DecelerateInterpolator r4 = new android.view.animation.DecelerateInterpolator
            r4.<init>()
            r3.setInterpolator(r4)
            r3.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.xzk8w5.setProgressWithAnimation(float, int):void");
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
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r4.lastProgress
            float r1 = r4.progress
            r2 = 2
            float[] r2 = new float[r2]
            r3 = 0
            r2[r3] = r0
            r0 = 1
            r2[r0] = r1
            android.animation.ValueAnimator r0 = android.animation.ValueAnimator.ofFloat(r2)
            android.view.animation.AccelerateDecelerateInterpolator r1 = new android.view.animation.AccelerateDecelerateInterpolator
            r1.<init>()
            r0.setInterpolator(r1)
            long r1 = r4.mDuration
            r0.setDuration(r1)
            vUK9P3.pSurk4.fT7l43.mUdVZ1.xzk8w5$1 r1 = new vUK9P3.pSurk4.fT7l43.mUdVZ1.xzk8w5$1
            r1.<init>(r4)
            r0.addUpdateListener(r1)
            r0.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.xzk8w5.startAnim():void");
    }
}
