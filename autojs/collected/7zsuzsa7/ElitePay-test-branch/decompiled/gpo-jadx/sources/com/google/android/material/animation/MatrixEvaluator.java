package com.google.android.material.animation;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* JADX INFO: loaded from: classes.dex */
public class MatrixEvaluator implements TypeEvaluator<Matrix> {
    private final float[] tempEndValues;
    private final Matrix tempMatrix;
    private final float[] tempStartValues;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public MatrixEvaluator() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            r0 = 9
            float[] r1 = new float[r0]
            r2.tempStartValues = r1
            float[] r0 = new float[r0]
            r2.tempEndValues = r0
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            r2.tempMatrix = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.animation.MatrixEvaluator.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.animation.TypeEvaluator
    public /* bridge */ /* synthetic */ android.graphics.Matrix evaluate(float r2, android.graphics.Matrix r3, android.graphics.Matrix r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Matrix r3 = (android.graphics.Matrix) r3
            android.graphics.Matrix r4 = (android.graphics.Matrix) r4
            android.graphics.Matrix r2 = r1.evaluate2(r2, r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.animation.MatrixEvaluator.evaluate(float, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: evaluate, reason: avoid collision after fix types in other method */
    public android.graphics.Matrix evaluate2(float r3, android.graphics.Matrix r4, android.graphics.Matrix r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float[] r0 = r2.tempStartValues
            r4.getValues(r0)
            float[] r4 = r2.tempEndValues
            r5.getValues(r4)
            r4 = 0
        L10:
            r5 = 9
            if (r4 >= r5) goto L24
            float[] r5 = r2.tempEndValues
            r0 = r5[r4]
            float[] r1 = r2.tempStartValues
            r1 = r1[r4]
            float r0 = r0 - r1
            float r0 = r0 * r3
            float r1 = r1 + r0
            r5[r4] = r1
            int r4 = r4 + 1
            goto L10
        L24:
            android.graphics.Matrix r3 = r2.tempMatrix
            float[] r4 = r2.tempEndValues
            r3.setValues(r4)
            android.graphics.Matrix r3 = r2.tempMatrix
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.animation.MatrixEvaluator.evaluate2(float, android.graphics.Matrix, android.graphics.Matrix):android.graphics.Matrix");
    }
}
