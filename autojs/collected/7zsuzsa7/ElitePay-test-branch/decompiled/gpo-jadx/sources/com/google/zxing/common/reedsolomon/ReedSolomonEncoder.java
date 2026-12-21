package com.google.zxing.common.reedsolomon;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ReedSolomonEncoder {
    private final List<GenericGFPoly> cachedGenerators;
    private final GenericGF field;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ReedSolomonEncoder(com.google.zxing.common.reedsolomon.GenericGF r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>()
            r3.field = r4
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.cachedGenerators = r0
            com.google.zxing.common.reedsolomon.GenericGFPoly r1 = new com.google.zxing.common.reedsolomon.GenericGFPoly
            r2 = 1
            int[] r2 = new int[]{r2}
            r1.<init>(r4, r2)
            r0.add(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.reedsolomon.ReedSolomonEncoder.<init>(com.google.zxing.common.reedsolomon.GenericGF):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.zxing.common.reedsolomon.GenericGFPoly buildGenerator(int r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<com.google.zxing.common.reedsolomon.GenericGFPoly> r0 = r7.cachedGenerators
            int r0 = r0.size()
            if (r8 < r0) goto L45
            java.util.List<com.google.zxing.common.reedsolomon.GenericGFPoly> r0 = r7.cachedGenerators
            int r1 = r0.size()
            r2 = 1
            int r1 = r1 - r2
            java.lang.Object r0 = r0.get(r1)
            com.google.zxing.common.reedsolomon.GenericGFPoly r0 = (com.google.zxing.common.reedsolomon.GenericGFPoly) r0
            java.util.List<com.google.zxing.common.reedsolomon.GenericGFPoly> r1 = r7.cachedGenerators
            int r1 = r1.size()
        L21:
            if (r1 > r8) goto L45
            com.google.zxing.common.reedsolomon.GenericGFPoly r3 = new com.google.zxing.common.reedsolomon.GenericGFPoly
            com.google.zxing.common.reedsolomon.GenericGF r4 = r7.field
            int r5 = r1 + (-1)
            int r6 = r4.getGeneratorBase()
            int r5 = r5 + r6
            int r5 = r4.exp(r5)
            int[] r5 = new int[]{r2, r5}
            r3.<init>(r4, r5)
            com.google.zxing.common.reedsolomon.GenericGFPoly r0 = r0.multiply(r3)
            java.util.List<com.google.zxing.common.reedsolomon.GenericGFPoly> r3 = r7.cachedGenerators
            r3.add(r0)
            int r1 = r1 + 1
            goto L21
        L45:
            java.util.List<com.google.zxing.common.reedsolomon.GenericGFPoly> r0 = r7.cachedGenerators
            java.lang.Object r8 = r0.get(r8)
            com.google.zxing.common.reedsolomon.GenericGFPoly r8 = (com.google.zxing.common.reedsolomon.GenericGFPoly) r8
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.reedsolomon.ReedSolomonEncoder.buildGenerator(int):com.google.zxing.common.reedsolomon.GenericGFPoly");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void encode(int[] r7, int r8) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r8 == 0) goto L45
            int r0 = r7.length
            int r0 = r0 - r8
            if (r0 <= 0) goto L3d
            com.google.zxing.common.reedsolomon.GenericGFPoly r1 = r6.buildGenerator(r8)
            int[] r2 = new int[r0]
            r3 = 0
            java.lang.System.arraycopy(r7, r3, r2, r3, r0)
            com.google.zxing.common.reedsolomon.GenericGFPoly r4 = new com.google.zxing.common.reedsolomon.GenericGFPoly
            com.google.zxing.common.reedsolomon.GenericGF r5 = r6.field
            r4.<init>(r5, r2)
            r2 = 1
            com.google.zxing.common.reedsolomon.GenericGFPoly r4 = r4.multiplyByMonomial(r8, r2)
            com.google.zxing.common.reedsolomon.GenericGFPoly[] r1 = r4.divide(r1)
            r1 = r1[r2]
            int[] r1 = r1.getCoefficients()
            int r2 = r1.length
            int r8 = r8 - r2
            r2 = r3
        L2e:
            if (r2 >= r8) goto L37
            int r4 = r0 + r2
            r7[r4] = r3
            int r2 = r2 + 1
            goto L2e
        L37:
            int r0 = r0 + r8
            int r8 = r1.length
            java.lang.System.arraycopy(r1, r3, r7, r0, r8)
            return
        L3d:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "No data bytes provided"
            r7.<init>(r8)
            throw r7
        L45:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "No error correction bytes"
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.reedsolomon.ReedSolomonEncoder.encode(int[], int):void");
    }
}
