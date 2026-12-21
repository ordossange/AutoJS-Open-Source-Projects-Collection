package org.bouncycastle.math.ec;

/* JADX INFO: loaded from: classes2.dex */
public class ECAlgorithms {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ECAlgorithms() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECAlgorithms.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static org.bouncycastle.math.ec.ECPoint sumOfTwoMultiplies(org.bouncycastle.math.ec.ECPoint r2, java.math.BigInteger r3, org.bouncycastle.math.ec.ECPoint r4, java.math.BigInteger r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECCurve r0 = r2.getCurve()
            org.bouncycastle.math.ec.ECPoint r4 = importPoint(r0, r4)
            boolean r1 = r0 instanceof org.bouncycastle.math.ec.ECCurve.F2m
            if (r1 == 0) goto L26
            org.bouncycastle.math.ec.ECCurve$F2m r0 = (org.bouncycastle.math.ec.ECCurve.F2m) r0
            boolean r0 = r0.isKoblitz()
            if (r0 == 0) goto L26
            org.bouncycastle.math.ec.ECPoint r2 = r2.multiply(r3)
            org.bouncycastle.math.ec.ECPoint r3 = r4.multiply(r5)
            org.bouncycastle.math.ec.ECPoint r2 = r2.add(r3)
            return r2
        L26:
            org.bouncycastle.math.ec.ECPoint r2 = implShamirsTrick(r2, r3, r4, r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECAlgorithms.sumOfTwoMultiplies(org.bouncycastle.math.ec.ECPoint, java.math.BigInteger, org.bouncycastle.math.ec.ECPoint, java.math.BigInteger):org.bouncycastle.math.ec.ECPoint");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static org.bouncycastle.math.ec.ECPoint shamirsTrick(org.bouncycastle.math.ec.ECPoint r1, java.math.BigInteger r2, org.bouncycastle.math.ec.ECPoint r3, java.math.BigInteger r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECCurve r0 = r1.getCurve()
            org.bouncycastle.math.ec.ECPoint r3 = importPoint(r0, r3)
            org.bouncycastle.math.ec.ECPoint r1 = implShamirsTrick(r1, r2, r3, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECAlgorithms.shamirsTrick(org.bouncycastle.math.ec.ECPoint, java.math.BigInteger, org.bouncycastle.math.ec.ECPoint, java.math.BigInteger):org.bouncycastle.math.ec.ECPoint");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static org.bouncycastle.math.ec.ECPoint importPoint(org.bouncycastle.math.ec.ECCurve r1, org.bouncycastle.math.ec.ECPoint r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECCurve r0 = r2.getCurve()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L14
            org.bouncycastle.math.ec.ECPoint r1 = r1.importPoint(r2)
            return r1
        L14:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Point must be on the same curve"
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECAlgorithms.importPoint(org.bouncycastle.math.ec.ECCurve, org.bouncycastle.math.ec.ECPoint):org.bouncycastle.math.ec.ECPoint");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void implMontgomeryTrick(org.bouncycastle.math.ec.ECFieldElement[] r5, int r6, int r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECFieldElement[] r0 = new org.bouncycastle.math.ec.ECFieldElement[r7]
            r1 = r5[r6]
            r2 = 0
            r0[r2] = r1
        Lc:
            int r1 = r2 + 1
            if (r1 < r7) goto L2e
            r7 = r0[r2]
            org.bouncycastle.math.ec.ECFieldElement r7 = r7.invert()
        L16:
            if (r2 > 0) goto L1b
            r5[r6] = r7
            return
        L1b:
            int r1 = r2 + (-1)
            int r2 = r2 + r6
            r3 = r5[r2]
            r4 = r0[r1]
            org.bouncycastle.math.ec.ECFieldElement r4 = r4.multiply(r7)
            r5[r2] = r4
            org.bouncycastle.math.ec.ECFieldElement r7 = r7.multiply(r3)
            r2 = r1
            goto L16
        L2e:
            r2 = r0[r2]
            int r3 = r6 + r1
            r3 = r5[r3]
            org.bouncycastle.math.ec.ECFieldElement r2 = r2.multiply(r3)
            r0[r1] = r2
            r2 = r1
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECAlgorithms.implMontgomeryTrick(org.bouncycastle.math.ec.ECFieldElement[], int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static org.bouncycastle.math.ec.ECPoint implShamirsTrick(org.bouncycastle.math.ec.ECPoint r7, java.math.BigInteger r8, org.bouncycastle.math.ec.ECPoint r9, java.math.BigInteger r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECCurve r0 = r7.getCurve()
            org.bouncycastle.math.ec.ECPoint r1 = r0.getInfinity()
            org.bouncycastle.math.ec.ECPoint r2 = r7.add(r9)
            org.bouncycastle.math.ec.ECPoint r3 = r7.subtract(r9)
            r4 = 4
            org.bouncycastle.math.ec.ECPoint[] r5 = new org.bouncycastle.math.ec.ECPoint[r4]
            r6 = 0
            r5[r6] = r9
            r9 = 1
            r5[r9] = r3
            r3 = 2
            r5[r3] = r7
            r7 = 3
            r5[r7] = r2
            r0.normalizeAll(r5)
            r0 = 9
            org.bouncycastle.math.ec.ECPoint[] r0 = new org.bouncycastle.math.ec.ECPoint[r0]
            r2 = r5[r7]
            org.bouncycastle.math.ec.ECPoint r2 = r2.negate()
            r0[r6] = r2
            r2 = r5[r3]
            org.bouncycastle.math.ec.ECPoint r2 = r2.negate()
            r0[r9] = r2
            r2 = r5[r9]
            org.bouncycastle.math.ec.ECPoint r2 = r2.negate()
            r0[r3] = r2
            r2 = r5[r6]
            org.bouncycastle.math.ec.ECPoint r2 = r2.negate()
            r0[r7] = r2
            r0[r4] = r1
            r2 = 5
            r6 = r5[r6]
            r0[r2] = r6
            r2 = 6
            r9 = r5[r9]
            r0[r2] = r9
            r9 = 7
            r2 = r5[r3]
            r0[r9] = r2
            r9 = 8
            r2 = r5[r7]
            r0[r9] = r2
            byte[] r8 = org.bouncycastle.math.ec.WNafUtil.generateJSF(r8, r10)
            int r9 = r8.length
        L67:
            int r9 = r9 + (-1)
            if (r9 >= 0) goto L6c
            return r1
        L6c:
            r10 = r8[r9]
            int r2 = r10 >> 4
            int r10 = r10 << 28
            int r10 = r10 >> 28
            int r2 = r2 * r7
            int r2 = r2 + r4
            int r2 = r2 + r10
            r10 = r0[r2]
            org.bouncycastle.math.ec.ECPoint r1 = r1.twicePlus(r10)
            goto L67
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECAlgorithms.implShamirsTrick(org.bouncycastle.math.ec.ECPoint, java.math.BigInteger, org.bouncycastle.math.ec.ECPoint, java.math.BigInteger):org.bouncycastle.math.ec.ECPoint");
    }
}
