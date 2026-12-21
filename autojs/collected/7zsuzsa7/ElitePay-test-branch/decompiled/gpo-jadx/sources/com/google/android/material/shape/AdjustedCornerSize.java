package com.google.android.material.shape;

/* JADX INFO: loaded from: classes.dex */
public final class AdjustedCornerSize implements CornerSize {
    private final float adjustment;
    private final CornerSize other;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public AdjustedCornerSize(float r2, com.google.android.material.shape.CornerSize r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
        L8:
            boolean r0 = r3 instanceof com.google.android.material.shape.AdjustedCornerSize
            if (r0 == 0) goto L17
            com.google.android.material.shape.AdjustedCornerSize r3 = (com.google.android.material.shape.AdjustedCornerSize) r3
            com.google.android.material.shape.CornerSize r3 = r3.other
            r0 = r3
            com.google.android.material.shape.AdjustedCornerSize r0 = (com.google.android.material.shape.AdjustedCornerSize) r0
            float r0 = r0.adjustment
            float r2 = r2 + r0
            goto L8
        L17:
            r1.other = r3
            r1.adjustment = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.shape.AdjustedCornerSize.<init>(float, com.google.android.material.shape.CornerSize):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.material.shape.CornerSize
    public float getCornerSize(android.graphics.RectF r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.shape.CornerSize r0 = r1.other
            float r2 = r0.getCornerSize(r2)
            float r0 = r1.adjustment
            float r2 = r2 + r0
            r0 = 0
            float r2 = java.lang.Math.max(r0, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.shape.AdjustedCornerSize.getCornerSize(android.graphics.RectF):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r4 != r5) goto L9
            return r0
        L9:
            boolean r1 = r5 instanceof com.google.android.material.shape.AdjustedCornerSize
            r2 = 0
            if (r1 != 0) goto Lf
            return r2
        Lf:
            com.google.android.material.shape.AdjustedCornerSize r5 = (com.google.android.material.shape.AdjustedCornerSize) r5
            com.google.android.material.shape.CornerSize r1 = r4.other
            com.google.android.material.shape.CornerSize r3 = r5.other
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L24
            float r1 = r4.adjustment
            float r5 = r5.adjustment
            int r5 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r5 != 0) goto L24
            goto L25
        L24:
            r0 = r2
        L25:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.shape.AdjustedCornerSize.equals(java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int hashCode() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.shape.CornerSize r0 = r2.other
            float r1 = r2.adjustment
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1}
            int r0 = java.util.Arrays.hashCode(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.shape.AdjustedCornerSize.hashCode():int");
    }
}
