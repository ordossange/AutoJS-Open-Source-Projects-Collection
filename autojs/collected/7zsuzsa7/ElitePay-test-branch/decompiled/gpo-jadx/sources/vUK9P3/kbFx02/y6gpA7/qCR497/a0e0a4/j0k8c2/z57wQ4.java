package vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2;

import android.graphics.Paint;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class z57wQ4 extends View {
    private float fraction;
    private Paint mPath;
    private float mRadius;
    private int num;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public z57wQ4(android.content.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            r2 = 7
            r1.num = r2
            android.graphics.Paint r2 = new android.graphics.Paint
            r2.<init>()
            r1.mPath = r2
            r0 = 1
            r2.setAntiAlias(r0)
            android.graphics.Paint r2 = r1.mPath
            r0 = -1
            r2.setColor(r0)
            r2 = 1088421888(0x40e00000, float:7.0)
            int r2 = vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.piX4i4.z8qBx0(r2)
            float r2 = (float) r2
            r1.mRadius = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.z57wQ4.<init>(android.content.Context):void");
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
    protected void onDraw(android.graphics.Canvas r19) {
        /*
            r18 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r18
            super.onDraw(r19)
            int r1 = r18.getWidth()
            int r2 = r18.getHeight()
            int r3 = r0.num
            int r4 = r1 / r3
            float r4 = (float) r4
            float r5 = r0.fraction
            float r4 = r4 * r5
            r6 = 1065353216(0x3f800000, float:1.0)
            int r7 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            r8 = 0
            if (r7 <= 0) goto L29
            float r7 = r5 - r6
            int r3 = r1 / r3
            float r3 = (float) r3
            float r7 = r7 * r3
            float r7 = r7 / r5
            goto L2a
        L29:
            r7 = r8
        L2a:
            float r4 = r4 - r7
            float r3 = (float) r2
            int r7 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            r9 = 1073741824(0x40000000, float:2.0)
            if (r7 <= 0) goto L38
            float r7 = r5 - r6
            float r7 = r7 * r3
            float r7 = r7 / r9
            float r8 = r7 / r5
        L38:
            float r3 = r3 - r8
            r5 = 0
        L3a:
            int r7 = r0.num
            if (r5 >= r7) goto L94
            float r8 = (float) r5
            float r8 = r8 + r6
            float r7 = (float) r7
            float r7 = r7 + r6
            float r7 = r7 / r9
            float r8 = r8 - r7
            float r7 = java.lang.Math.abs(r8)
            int r10 = r0.num
            float r10 = (float) r10
            float r7 = r7 / r10
            float r7 = r7 * r9
            float r7 = r6 - r7
            r10 = 1132396544(0x437f0000, float:255.0)
            float r7 = r7 * r10
            float r10 = vUK9P3.kbFx02.y6gpA7.qCR497.q1Dr30.piX4i4.fJpO43(r2)
            android.graphics.Paint r11 = r0.mPath
            double r12 = (double) r7
            double r14 = (double) r10
            r16 = 4650248090236747776(0x4089000000000000, double:800.0)
            double r14 = r14 / r16
            r16 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r14 = r14 + r16
            r6 = 4624633867356078080(0x402e000000000000, double:15.0)
            double r6 = java.lang.Math.pow(r14, r6)
            double r6 = r16 / r6
            double r16 = r16 - r6
            double r12 = r12 * r16
            int r6 = (int) r12
            r11.setAlpha(r6)
            float r6 = r0.mRadius
            r7 = 1092616192(0x41200000, float:10.0)
            float r10 = r10 / r7
            r7 = 1065353216(0x3f800000, float:1.0)
            float r10 = r10 + r7
            float r10 = r7 / r10
            float r10 = r7 - r10
            float r6 = r6 * r10
            int r10 = r1 / 2
            float r10 = (float) r10
            float r11 = r6 / r9
            float r10 = r10 - r11
            float r8 = r8 * r4
            float r10 = r10 + r8
            float r8 = r3 / r9
            android.graphics.Paint r11 = r0.mPath
            r12 = r19
            r12.drawCircle(r10, r8, r6, r11)
            int r5 = r5 + 1
            r6 = r7
            goto L3a
        L94:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.z57wQ4.onDraw(android.graphics.Canvas):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.z57wQ4.onMeasure(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setDotColor(int r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.z57wQ4.setDotColor(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setFraction(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.fraction = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.a0e0a4.j0k8c2.z57wQ4.setFraction(float):void");
    }
}
