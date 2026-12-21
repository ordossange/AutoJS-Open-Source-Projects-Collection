package androidx.constraintlayout.utils.widget;

import android.graphics.Matrix;
import android.graphics.Paint;
import androidx.constraintlayout.motion.widget.MotionLayout;

/* JADX INFO: loaded from: classes.dex */
public class MotionTelltales extends MockView {
    private static final String TAG = "MotionTelltales";
    Matrix mInvertMatrix;
    MotionLayout mMotionLayout;
    private Paint mPaintTelltales;
    int mTailColor;
    float mTailScale;
    int mVelocityMode;
    float[] velocity;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public MotionTelltales(android.content.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r1.mPaintTelltales = r0
            r0 = 2
            float[] r0 = new float[r0]
            r1.velocity = r0
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            r1.mInvertMatrix = r0
            r0 = 0
            r1.mVelocityMode = r0
            r0 = -65281(0xffffffffffff00ff, float:NaN)
            r1.mTailColor = r0
            r0 = 1048576000(0x3e800000, float:0.25)
            r1.mTailScale = r0
            r0 = 0
            r1.init(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionTelltales.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public MotionTelltales(android.content.Context r2, android.util.AttributeSet r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3)
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r1.mPaintTelltales = r0
            r0 = 2
            float[] r0 = new float[r0]
            r1.velocity = r0
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            r1.mInvertMatrix = r0
            r0 = 0
            r1.mVelocityMode = r0
            r0 = -65281(0xffffffffffff00ff, float:NaN)
            r1.mTailColor = r0
            r0 = 1048576000(0x3e800000, float:0.25)
            r1.mTailScale = r0
            r1.init(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionTelltales.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public MotionTelltales(android.content.Context r2, android.util.AttributeSet r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3, r4)
            android.graphics.Paint r4 = new android.graphics.Paint
            r4.<init>()
            r1.mPaintTelltales = r4
            r4 = 2
            float[] r4 = new float[r4]
            r1.velocity = r4
            android.graphics.Matrix r4 = new android.graphics.Matrix
            r4.<init>()
            r1.mInvertMatrix = r4
            r4 = 0
            r1.mVelocityMode = r4
            r4 = -65281(0xffffffffffff00ff, float:NaN)
            r1.mTailColor = r4
            r4 = 1048576000(0x3e800000, float:0.25)
            r1.mTailScale = r4
            r1.init(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionTelltales.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void init(android.content.Context r4, android.util.AttributeSet r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r5 == 0) goto L44
            int[] r0 = androidx.constraintlayout.widget.R.styleable.MotionTelltales
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r0)
            int r5 = r4.getIndexCount()
            r0 = 0
        L12:
            if (r0 >= r5) goto L41
            int r1 = r4.getIndex(r0)
            int r2 = androidx.constraintlayout.widget.R.styleable.MotionTelltales_telltales_tailColor
            if (r1 != r2) goto L25
            int r2 = r3.mTailColor
            int r1 = r4.getColor(r1, r2)
            r3.mTailColor = r1
            goto L3e
        L25:
            int r2 = androidx.constraintlayout.widget.R.styleable.MotionTelltales_telltales_velocityMode
            if (r1 != r2) goto L32
            int r2 = r3.mVelocityMode
            int r1 = r4.getInt(r1, r2)
            r3.mVelocityMode = r1
            goto L3e
        L32:
            int r2 = androidx.constraintlayout.widget.R.styleable.MotionTelltales_telltales_tailScale
            if (r1 != r2) goto L3e
            float r2 = r3.mTailScale
            float r1 = r4.getFloat(r1, r2)
            r3.mTailScale = r1
        L3e:
            int r0 = r0 + 1
            goto L12
        L41:
            r4.recycle()
        L44:
            android.graphics.Paint r4 = r3.mPaintTelltales
            int r5 = r3.mTailColor
            r4.setColor(r5)
            android.graphics.Paint r4 = r3.mPaintTelltales
            r5 = 1084227584(0x40a00000, float:5.0)
            r4.setStrokeWidth(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionTelltales.init(android.content.Context, android.util.AttributeSet):void");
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
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onAttachedToWindow()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionTelltales.onAttachedToWindow():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setText(java.lang.CharSequence r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r2 = r2.toString()
            r1.mText = r2
            r1.requestLayout()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionTelltales.setText(java.lang.CharSequence):void");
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
            r1.postInvalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionTelltales.onLayout(boolean, int, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.utils.widget.MockView, android.view.View
    public void onDraw(android.graphics.Canvas r23) {
        /*
            r22 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r6 = r22
            super.onDraw(r23)
            android.graphics.Matrix r0 = r22.getMatrix()
            android.graphics.Matrix r1 = r6.mInvertMatrix
            r0.invert(r1)
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r6.mMotionLayout
            if (r0 != 0) goto L24
            android.view.ViewParent r0 = r22.getParent()
            boolean r1 = r0 instanceof androidx.constraintlayout.motion.widget.MotionLayout
            if (r1 == 0) goto L23
            androidx.constraintlayout.motion.widget.MotionLayout r0 = (androidx.constraintlayout.motion.widget.MotionLayout) r0
            r6.mMotionLayout = r0
        L23:
            return
        L24:
            int r7 = r22.getWidth()
            int r8 = r22.getHeight()
            r9 = 5
            float[] r10 = new float[r9]
            r10 = {x007c: FILL_ARRAY_DATA , data: [1036831949, 1048576000, 1056964608, 1061158912, 1063675494} // fill-array
            r11 = 0
            r12 = r11
        L34:
            if (r12 >= r9) goto L7a
            r13 = r10[r12]
            r14 = r11
        L39:
            if (r14 >= r9) goto L77
            r15 = r10[r14]
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r6.mMotionLayout
            float[] r4 = r6.velocity
            int r5 = r6.mVelocityMode
            r1 = r22
            r2 = r15
            r3 = r13
            r0.getViewVelocity(r1, r2, r3, r4, r5)
            android.graphics.Matrix r0 = r6.mInvertMatrix
            float[] r1 = r6.velocity
            r0.mapVectors(r1)
            float r0 = (float) r7
            float r17 = r0 * r15
            float r0 = (float) r8
            float r18 = r0 * r13
            float[] r0 = r6.velocity
            r1 = r0[r11]
            float r2 = r6.mTailScale
            float r1 = r1 * r2
            float r19 = r17 - r1
            r1 = 1
            r1 = r0[r1]
            float r1 = r1 * r2
            float r20 = r18 - r1
            android.graphics.Matrix r1 = r6.mInvertMatrix
            r1.mapVectors(r0)
            android.graphics.Paint r0 = r6.mPaintTelltales
            r16 = r23
            r21 = r0
            r16.drawLine(r17, r18, r19, r20, r21)
            int r14 = r14 + 1
            goto L39
        L77:
            int r12 = r12 + 1
            goto L34
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionTelltales.onDraw(android.graphics.Canvas):void");
    }
}
