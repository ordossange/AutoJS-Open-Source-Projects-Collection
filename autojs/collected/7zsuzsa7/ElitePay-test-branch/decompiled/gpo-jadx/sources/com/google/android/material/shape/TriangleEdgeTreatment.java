package com.google.android.material.shape;

/* JADX INFO: loaded from: classes.dex */
public class TriangleEdgeTreatment extends EdgeTreatment {
    private final boolean inside;
    private final float size;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public TriangleEdgeTreatment(float r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.size = r2
            r1.inside = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.shape.TriangleEdgeTreatment.<init>(float, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.material.shape.EdgeTreatment
    public void getEdgePath(float r4, float r5, float r6, com.google.android.material.shape.ShapePath r7) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.inside
            r1 = 0
            if (r0 == 0) goto L1f
            float r0 = r3.size
            float r0 = r0 * r6
            float r0 = r5 - r0
            r7.lineTo(r0, r1)
            float r0 = r3.size
            float r2 = r0 * r6
            float r0 = r0 * r6
            float r0 = r0 + r5
            r7.lineTo(r5, r2, r0, r1)
            r7.lineTo(r4, r1)
            goto L31
        L1f:
            float r0 = r3.size
            float r2 = r0 * r6
            float r2 = r5 - r2
            float r0 = -r0
            float r0 = r0 * r6
            r7.lineTo(r2, r1, r5, r0)
            float r0 = r3.size
            float r0 = r0 * r6
            float r5 = r5 + r0
            r7.lineTo(r5, r1, r4, r1)
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.shape.TriangleEdgeTreatment.getEdgePath(float, float, float, com.google.android.material.shape.ShapePath):void");
    }
}
