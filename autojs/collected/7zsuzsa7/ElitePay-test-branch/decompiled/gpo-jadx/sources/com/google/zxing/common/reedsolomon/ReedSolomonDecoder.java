package com.google.zxing.common.reedsolomon;

/* JADX INFO: loaded from: classes2.dex */
public final class ReedSolomonDecoder {
    private final GenericGF field;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ReedSolomonDecoder(com.google.zxing.common.reedsolomon.GenericGF r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.field = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.reedsolomon.ReedSolomonDecoder.<init>(com.google.zxing.common.reedsolomon.GenericGF):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void decode(int[] r9, int r10) throws com.google.zxing.common.reedsolomon.ReedSolomonException {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.common.reedsolomon.GenericGFPoly r0 = new com.google.zxing.common.reedsolomon.GenericGFPoly
            com.google.zxing.common.reedsolomon.GenericGF r1 = r8.field
            r0.<init>(r1, r9)
            int[] r1 = new int[r10]
            r2 = 1
            r3 = 0
            r5 = r2
            r4 = r3
        L12:
            if (r4 >= r10) goto L2e
            com.google.zxing.common.reedsolomon.GenericGF r6 = r8.field
            int r7 = r6.getGeneratorBase()
            int r7 = r7 + r4
            int r6 = r6.exp(r7)
            int r6 = r0.evaluateAt(r6)
            int r7 = r10 + (-1)
            int r7 = r7 - r4
            r1[r7] = r6
            if (r6 == 0) goto L2b
            r5 = r3
        L2b:
            int r4 = r4 + 1
            goto L12
        L2e:
            if (r5 == 0) goto L31
            return
        L31:
            com.google.zxing.common.reedsolomon.GenericGFPoly r0 = new com.google.zxing.common.reedsolomon.GenericGFPoly
            com.google.zxing.common.reedsolomon.GenericGF r4 = r8.field
            r0.<init>(r4, r1)
            com.google.zxing.common.reedsolomon.GenericGF r1 = r8.field
            com.google.zxing.common.reedsolomon.GenericGFPoly r1 = r1.buildMonomial(r10, r2)
            com.google.zxing.common.reedsolomon.GenericGFPoly[] r10 = r8.runEuclideanAlgorithm(r1, r0, r10)
            r0 = r10[r3]
            r10 = r10[r2]
            int[] r0 = r8.findErrorLocations(r0)
            int[] r10 = r8.findErrorMagnitudes(r10, r0)
        L4e:
            int r1 = r0.length
            if (r3 >= r1) goto L73
            int r1 = r9.length
            int r1 = r1 - r2
            com.google.zxing.common.reedsolomon.GenericGF r4 = r8.field
            r5 = r0[r3]
            int r4 = r4.log(r5)
            int r1 = r1 - r4
            if (r1 < 0) goto L6b
            r4 = r9[r1]
            r5 = r10[r3]
            int r4 = com.google.zxing.common.reedsolomon.GenericGF.addOrSubtract(r4, r5)
            r9[r1] = r4
            int r3 = r3 + 1
            goto L4e
        L6b:
            com.google.zxing.common.reedsolomon.ReedSolomonException r9 = new com.google.zxing.common.reedsolomon.ReedSolomonException
            java.lang.String r10 = "Bad error location"
            r9.<init>(r10)
            throw r9
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.reedsolomon.ReedSolomonDecoder.decode(int[], int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.zxing.common.reedsolomon.GenericGFPoly[] runEuclideanAlgorithm(com.google.zxing.common.reedsolomon.GenericGFPoly r10, com.google.zxing.common.reedsolomon.GenericGFPoly r11, int r12) throws com.google.zxing.common.reedsolomon.ReedSolomonException {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.reedsolomon.ReedSolomonDecoder.runEuclideanAlgorithm(com.google.zxing.common.reedsolomon.GenericGFPoly, com.google.zxing.common.reedsolomon.GenericGFPoly, int):com.google.zxing.common.reedsolomon.GenericGFPoly[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int[] findErrorLocations(com.google.zxing.common.reedsolomon.GenericGFPoly r6) throws com.google.zxing.common.reedsolomon.ReedSolomonException {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.getDegree()
            r1 = 1
            if (r0 != r1) goto L15
            int r6 = r6.getCoefficient(r1)
            int[] r6 = new int[]{r6}
            return r6
        L15:
            int[] r2 = new int[r0]
            r3 = 0
        L18:
            com.google.zxing.common.reedsolomon.GenericGF r4 = r5.field
            int r4 = r4.getSize()
            if (r1 >= r4) goto L35
            if (r3 >= r0) goto L35
            int r4 = r6.evaluateAt(r1)
            if (r4 != 0) goto L32
            com.google.zxing.common.reedsolomon.GenericGF r4 = r5.field
            int r4 = r4.inverse(r1)
            r2[r3] = r4
            int r3 = r3 + 1
        L32:
            int r1 = r1 + 1
            goto L18
        L35:
            if (r3 != r0) goto L38
            return r2
        L38:
            com.google.zxing.common.reedsolomon.ReedSolomonException r6 = new com.google.zxing.common.reedsolomon.ReedSolomonException
            java.lang.String r0 = "Error locator degree does not match number of roots"
            r6.<init>(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.reedsolomon.ReedSolomonDecoder.findErrorLocations(com.google.zxing.common.reedsolomon.GenericGFPoly):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int[] findErrorMagnitudes(com.google.zxing.common.reedsolomon.GenericGFPoly r10, int[] r11) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r11.length
            int[] r1 = new int[r0]
            r2 = 0
            r3 = r2
        La:
            if (r3 >= r0) goto L5b
            com.google.zxing.common.reedsolomon.GenericGF r4 = r9.field
            r5 = r11[r3]
            int r4 = r4.inverse(r5)
            r5 = 1
            r6 = r2
        L16:
            if (r6 >= r0) goto L34
            if (r3 == r6) goto L31
            com.google.zxing.common.reedsolomon.GenericGF r7 = r9.field
            r8 = r11[r6]
            int r7 = r7.multiply(r8, r4)
            r8 = r7 & 1
            if (r8 != 0) goto L29
            r7 = r7 | 1
            goto L2b
        L29:
            r7 = r7 & (-2)
        L2b:
            com.google.zxing.common.reedsolomon.GenericGF r8 = r9.field
            int r5 = r8.multiply(r5, r7)
        L31:
            int r6 = r6 + 1
            goto L16
        L34:
            com.google.zxing.common.reedsolomon.GenericGF r6 = r9.field
            int r7 = r10.evaluateAt(r4)
            com.google.zxing.common.reedsolomon.GenericGF r8 = r9.field
            int r5 = r8.inverse(r5)
            int r5 = r6.multiply(r7, r5)
            r1[r3] = r5
            com.google.zxing.common.reedsolomon.GenericGF r5 = r9.field
            int r5 = r5.getGeneratorBase()
            if (r5 == 0) goto L58
            com.google.zxing.common.reedsolomon.GenericGF r5 = r9.field
            r6 = r1[r3]
            int r4 = r5.multiply(r6, r4)
            r1[r3] = r4
        L58:
            int r3 = r3 + 1
            goto La
        L5b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.reedsolomon.ReedSolomonDecoder.findErrorMagnitudes(com.google.zxing.common.reedsolomon.GenericGFPoly, int[]):int[]");
    }
}
