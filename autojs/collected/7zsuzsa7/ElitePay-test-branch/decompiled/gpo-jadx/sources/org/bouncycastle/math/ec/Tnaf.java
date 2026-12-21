package org.bouncycastle.math.ec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
class Tnaf {
    private static final BigInteger MINUS_ONE;
    private static final BigInteger MINUS_THREE;
    private static final BigInteger MINUS_TWO;
    public static final byte POW_2_WIDTH = 16;
    public static final byte WIDTH = 4;
    public static final ZTauElement[] alpha0;
    public static final byte[][] alpha0Tnaf;
    public static final ZTauElement[] alpha1;
    public static final byte[][] alpha1Tnaf;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    Tnaf() {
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
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.Tnaf.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.math.BigInteger r0 = org.bouncycastle.math.ec.ECConstants.ONE
            java.math.BigInteger r0 = r0.negate()
            org.bouncycastle.math.ec.Tnaf.MINUS_ONE = r0
            java.math.BigInteger r1 = org.bouncycastle.math.ec.ECConstants.TWO
            java.math.BigInteger r1 = r1.negate()
            org.bouncycastle.math.ec.Tnaf.MINUS_TWO = r1
            java.math.BigInteger r1 = org.bouncycastle.math.ec.ECConstants.THREE
            java.math.BigInteger r1 = r1.negate()
            org.bouncycastle.math.ec.Tnaf.MINUS_THREE = r1
            r2 = 9
            org.bouncycastle.math.ec.ZTauElement[] r3 = new org.bouncycastle.math.ec.ZTauElement[r2]
            org.bouncycastle.math.ec.ZTauElement r4 = new org.bouncycastle.math.ec.ZTauElement
            java.math.BigInteger r5 = org.bouncycastle.math.ec.ECConstants.ONE
            java.math.BigInteger r6 = org.bouncycastle.math.ec.ECConstants.ZERO
            r4.<init>(r5, r6)
            r5 = 1
            r3[r5] = r4
            org.bouncycastle.math.ec.ZTauElement r4 = new org.bouncycastle.math.ec.ZTauElement
            r4.<init>(r1, r0)
            r6 = 3
            r3[r6] = r4
            org.bouncycastle.math.ec.ZTauElement r4 = new org.bouncycastle.math.ec.ZTauElement
            r4.<init>(r0, r0)
            r7 = 5
            r3[r7] = r4
            org.bouncycastle.math.ec.ZTauElement r4 = new org.bouncycastle.math.ec.ZTauElement
            java.math.BigInteger r8 = org.bouncycastle.math.ec.ECConstants.ONE
            r4.<init>(r8, r0)
            r8 = 7
            r3[r8] = r4
            org.bouncycastle.math.ec.Tnaf.alpha0 = r3
            r3 = 8
            byte[][] r4 = new byte[r3][]
            byte[] r9 = new byte[r5]
            r10 = 0
            r9[r10] = r5
            r4[r5] = r9
            byte[] r9 = new byte[r6]
            r11 = -1
            r9[r10] = r11
            r12 = 2
            r9[r12] = r5
            r4[r6] = r9
            byte[] r9 = new byte[r6]
            r9[r10] = r5
            r9[r12] = r5
            r4[r7] = r9
            r9 = 4
            byte[] r13 = new byte[r9]
            r13[r10] = r11
            r13[r6] = r5
            r4[r8] = r13
            org.bouncycastle.math.ec.Tnaf.alpha0Tnaf = r4
            org.bouncycastle.math.ec.ZTauElement[] r2 = new org.bouncycastle.math.ec.ZTauElement[r2]
            org.bouncycastle.math.ec.ZTauElement r4 = new org.bouncycastle.math.ec.ZTauElement
            java.math.BigInteger r13 = org.bouncycastle.math.ec.ECConstants.ONE
            java.math.BigInteger r14 = org.bouncycastle.math.ec.ECConstants.ZERO
            r4.<init>(r13, r14)
            r2[r5] = r4
            org.bouncycastle.math.ec.ZTauElement r4 = new org.bouncycastle.math.ec.ZTauElement
            java.math.BigInteger r13 = org.bouncycastle.math.ec.ECConstants.ONE
            r4.<init>(r1, r13)
            r2[r6] = r4
            org.bouncycastle.math.ec.ZTauElement r1 = new org.bouncycastle.math.ec.ZTauElement
            java.math.BigInteger r4 = org.bouncycastle.math.ec.ECConstants.ONE
            r1.<init>(r0, r4)
            r2[r7] = r1
            org.bouncycastle.math.ec.ZTauElement r0 = new org.bouncycastle.math.ec.ZTauElement
            java.math.BigInteger r1 = org.bouncycastle.math.ec.ECConstants.ONE
            java.math.BigInteger r4 = org.bouncycastle.math.ec.ECConstants.ONE
            r0.<init>(r1, r4)
            r2[r8] = r0
            org.bouncycastle.math.ec.Tnaf.alpha1 = r2
            byte[][] r0 = new byte[r3][]
            byte[] r1 = new byte[r5]
            r1[r10] = r5
            r0[r5] = r1
            byte[] r1 = new byte[r6]
            r1[r10] = r11
            r1[r12] = r5
            r0[r6] = r1
            byte[] r1 = new byte[r6]
            r1[r10] = r5
            r1[r12] = r5
            r0[r7] = r1
            byte[] r1 = new byte[r9]
            r1[r10] = r11
            r1[r6] = r11
            r0[r8] = r1
            org.bouncycastle.math.ec.Tnaf.alpha1Tnaf = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.Tnaf.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.math.BigInteger norm(byte r3, org.bouncycastle.math.ec.ZTauElement r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.math.BigInteger r0 = r4.u
            java.math.BigInteger r1 = r4.u
            java.math.BigInteger r0 = r0.multiply(r1)
            java.math.BigInteger r1 = r4.u
            java.math.BigInteger r2 = r4.v
            java.math.BigInteger r1 = r1.multiply(r2)
            java.math.BigInteger r2 = r4.v
            java.math.BigInteger r4 = r4.v
            java.math.BigInteger r4 = r2.multiply(r4)
            r2 = 1
            java.math.BigInteger r4 = r4.shiftLeft(r2)
            if (r3 != r2) goto L2d
            java.math.BigInteger r3 = r0.add(r1)
            java.math.BigInteger r3 = r3.add(r4)
            goto L38
        L2d:
            r2 = -1
            if (r3 != r2) goto L39
            java.math.BigInteger r3 = r0.subtract(r1)
            java.math.BigInteger r3 = r3.add(r4)
        L38:
            return r3
        L39:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "mu must be 1 or -1"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.Tnaf.norm(byte, org.bouncycastle.math.ec.ZTauElement):java.math.BigInteger");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static org.bouncycastle.math.ec.SimpleBigDecimal norm(byte r2, org.bouncycastle.math.ec.SimpleBigDecimal r3, org.bouncycastle.math.ec.SimpleBigDecimal r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.SimpleBigDecimal r0 = r3.multiply(r3)
            org.bouncycastle.math.ec.SimpleBigDecimal r3 = r3.multiply(r4)
            org.bouncycastle.math.ec.SimpleBigDecimal r4 = r4.multiply(r4)
            r1 = 1
            org.bouncycastle.math.ec.SimpleBigDecimal r4 = r4.shiftLeft(r1)
            if (r2 != r1) goto L21
            org.bouncycastle.math.ec.SimpleBigDecimal r2 = r0.add(r3)
            org.bouncycastle.math.ec.SimpleBigDecimal r2 = r2.add(r4)
            goto L2c
        L21:
            r1 = -1
            if (r2 != r1) goto L2d
            org.bouncycastle.math.ec.SimpleBigDecimal r2 = r0.subtract(r3)
            org.bouncycastle.math.ec.SimpleBigDecimal r2 = r2.add(r4)
        L2c:
            return r2
        L2d:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "mu must be 1 or -1"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.Tnaf.norm(byte, org.bouncycastle.math.ec.SimpleBigDecimal, org.bouncycastle.math.ec.SimpleBigDecimal):org.bouncycastle.math.ec.SimpleBigDecimal");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static org.bouncycastle.math.ec.ZTauElement round(org.bouncycastle.math.ec.SimpleBigDecimal r7, org.bouncycastle.math.ec.SimpleBigDecimal r8, byte r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r7.getScale()
            int r1 = r8.getScale()
            if (r1 != r0) goto Lae
            r0 = -1
            r1 = 1
            if (r9 == r1) goto L1e
            if (r9 != r0) goto L16
            goto L1e
        L16:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "mu must be 1 or -1"
            r7.<init>(r8)
            throw r7
        L1e:
            java.math.BigInteger r2 = r7.round()
            java.math.BigInteger r3 = r8.round()
            org.bouncycastle.math.ec.SimpleBigDecimal r7 = r7.subtract(r2)
            org.bouncycastle.math.ec.SimpleBigDecimal r8 = r8.subtract(r3)
            org.bouncycastle.math.ec.SimpleBigDecimal r4 = r7.add(r7)
            if (r9 != r1) goto L39
            org.bouncycastle.math.ec.SimpleBigDecimal r4 = r4.add(r8)
            goto L3d
        L39:
            org.bouncycastle.math.ec.SimpleBigDecimal r4 = r4.subtract(r8)
        L3d:
            org.bouncycastle.math.ec.SimpleBigDecimal r5 = r8.add(r8)
            org.bouncycastle.math.ec.SimpleBigDecimal r5 = r5.add(r8)
            org.bouncycastle.math.ec.SimpleBigDecimal r8 = r5.add(r8)
            if (r9 != r1) goto L54
            org.bouncycastle.math.ec.SimpleBigDecimal r5 = r7.subtract(r5)
            org.bouncycastle.math.ec.SimpleBigDecimal r7 = r7.add(r8)
            goto L5c
        L54:
            org.bouncycastle.math.ec.SimpleBigDecimal r5 = r7.add(r5)
            org.bouncycastle.math.ec.SimpleBigDecimal r7 = r7.subtract(r8)
        L5c:
            java.math.BigInteger r8 = org.bouncycastle.math.ec.ECConstants.ONE
            int r8 = r4.compareTo(r8)
            r6 = 0
            if (r8 < 0) goto L6e
            java.math.BigInteger r8 = org.bouncycastle.math.ec.Tnaf.MINUS_ONE
            int r8 = r5.compareTo(r8)
            if (r8 >= 0) goto L7a
            goto L76
        L6e:
            java.math.BigInteger r8 = org.bouncycastle.math.ec.ECConstants.TWO
            int r8 = r7.compareTo(r8)
            if (r8 < 0) goto L79
        L76:
            r1 = r6
            r6 = r9
            goto L7a
        L79:
            r1 = r6
        L7a:
            java.math.BigInteger r8 = org.bouncycastle.math.ec.Tnaf.MINUS_ONE
            int r8 = r4.compareTo(r8)
            if (r8 >= 0) goto L8b
            java.math.BigInteger r7 = org.bouncycastle.math.ec.ECConstants.ONE
            int r7 = r5.compareTo(r7)
            if (r7 < 0) goto L96
            goto L93
        L8b:
            java.math.BigInteger r8 = org.bouncycastle.math.ec.Tnaf.MINUS_TWO
            int r7 = r7.compareTo(r8)
            if (r7 >= 0) goto L95
        L93:
            int r7 = -r9
            byte r6 = (byte) r7
        L95:
            r0 = r1
        L96:
            long r7 = (long) r0
            java.math.BigInteger r7 = java.math.BigInteger.valueOf(r7)
            java.math.BigInteger r7 = r2.add(r7)
            long r8 = (long) r6
            java.math.BigInteger r8 = java.math.BigInteger.valueOf(r8)
            java.math.BigInteger r8 = r3.add(r8)
            org.bouncycastle.math.ec.ZTauElement r9 = new org.bouncycastle.math.ec.ZTauElement
            r9.<init>(r7, r8)
            return r9
        Lae:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "lambda0 and lambda1 do not have same scale"
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.Tnaf.round(org.bouncycastle.math.ec.SimpleBigDecimal, org.bouncycastle.math.ec.SimpleBigDecimal, byte):org.bouncycastle.math.ec.ZTauElement");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static org.bouncycastle.math.ec.SimpleBigDecimal approximateDivisionByN(java.math.BigInteger r2, java.math.BigInteger r3, java.math.BigInteger r4, byte r5, int r6, int r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6 + 5
            int r0 = r0 / 2
            int r0 = r0 + r7
            int r1 = r6 - r0
            int r1 = r1 + (-2)
            int r1 = r1 + r5
            java.math.BigInteger r2 = r2.shiftRight(r1)
            java.math.BigInteger r2 = r3.multiply(r2)
            java.math.BigInteger r3 = r2.shiftRight(r6)
            java.math.BigInteger r3 = r4.multiply(r3)
            java.math.BigInteger r2 = r2.add(r3)
            int r0 = r0 - r7
            java.math.BigInteger r3 = r2.shiftRight(r0)
            int r0 = r0 + (-1)
            boolean r2 = r2.testBit(r0)
            if (r2 == 0) goto L36
            java.math.BigInteger r2 = org.bouncycastle.math.ec.ECConstants.ONE
            java.math.BigInteger r3 = r3.add(r2)
        L36:
            org.bouncycastle.math.ec.SimpleBigDecimal r2 = new org.bouncycastle.math.ec.SimpleBigDecimal
            r2.<init>(r3, r7)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.Tnaf.approximateDivisionByN(java.math.BigInteger, java.math.BigInteger, java.math.BigInteger, byte, int, int):org.bouncycastle.math.ec.SimpleBigDecimal");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static byte[] tauAdicNaf(byte r9, org.bouncycastle.math.ec.ZTauElement r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r9 == r0) goto L14
            r1 = -1
            if (r9 != r1) goto Lc
            goto L14
        Lc:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "mu must be 1 or -1"
            r9.<init>(r10)
            throw r9
        L14:
            java.math.BigInteger r1 = norm(r9, r10)
            int r1 = r1.bitLength()
            r2 = 30
            if (r1 <= r2) goto L23
            int r1 = r1 + 4
            goto L25
        L23:
            r1 = 34
        L25:
            byte[] r1 = new byte[r1]
            java.math.BigInteger r2 = r10.u
            java.math.BigInteger r10 = r10.v
            r3 = 0
            r4 = r3
            r5 = r4
        L2e:
            java.math.BigInteger r6 = org.bouncycastle.math.ec.ECConstants.ZERO
            boolean r6 = r2.equals(r6)
            if (r6 == 0) goto L45
            java.math.BigInteger r6 = org.bouncycastle.math.ec.ECConstants.ZERO
            boolean r6 = r10.equals(r6)
            if (r6 == 0) goto L45
            int r5 = r5 + r0
            byte[] r9 = new byte[r5]
            java.lang.System.arraycopy(r1, r3, r9, r3, r5)
            return r9
        L45:
            boolean r6 = r2.testBit(r3)
            if (r6 == 0) goto L75
            java.math.BigInteger r5 = org.bouncycastle.math.ec.ECConstants.TWO
            java.math.BigInteger r6 = r10.shiftLeft(r0)
            java.math.BigInteger r6 = r2.subtract(r6)
            java.math.BigInteger r7 = org.bouncycastle.math.ec.ECConstants.FOUR
            java.math.BigInteger r6 = r6.mod(r7)
            java.math.BigInteger r5 = r5.subtract(r6)
            int r5 = r5.intValue()
            byte r5 = (byte) r5
            r1[r4] = r5
            if (r5 != r0) goto L6d
            java.math.BigInteger r2 = r2.clearBit(r3)
            goto L73
        L6d:
            java.math.BigInteger r5 = org.bouncycastle.math.ec.ECConstants.ONE
            java.math.BigInteger r2 = r2.add(r5)
        L73:
            r5 = r4
            goto L77
        L75:
            r1[r4] = r3
        L77:
            java.math.BigInteger r6 = r2.shiftRight(r0)
            if (r9 != r0) goto L82
            java.math.BigInteger r10 = r10.add(r6)
            goto L86
        L82:
            java.math.BigInteger r10 = r10.subtract(r6)
        L86:
            java.math.BigInteger r2 = r2.shiftRight(r0)
            java.math.BigInteger r2 = r2.negate()
            int r4 = r4 + 1
            r8 = r2
            r2 = r10
            r10 = r8
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.Tnaf.tauAdicNaf(byte, org.bouncycastle.math.ec.ZTauElement):byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static org.bouncycastle.math.ec.ECPoint.F2m tau(org.bouncycastle.math.ec.ECPoint.F2m r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECPoint$F2m r1 = r1.tau()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.Tnaf.tau(org.bouncycastle.math.ec.ECPoint$F2m):org.bouncycastle.math.ec.ECPoint$F2m");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static byte getMu(org.bouncycastle.math.ec.ECCurve.F2m r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isKoblitz()
            if (r0 == 0) goto L19
            org.bouncycastle.math.ec.ECFieldElement r1 = r1.getA()
            boolean r1 = r1.isZero()
            if (r1 == 0) goto L17
            r1 = -1
            return r1
        L17:
            r1 = 1
            return r1
        L19:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "No Koblitz curve (ABC), TNAF multiplication not possible"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.Tnaf.getMu(org.bouncycastle.math.ec.ECCurve$F2m):byte");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.math.BigInteger[] getLucas(byte r5, int r6, boolean r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r5 == r0) goto L14
            r1 = -1
            if (r5 != r1) goto Lc
            goto L14
        Lc:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "mu must be 1 or -1"
            r5.<init>(r6)
            throw r5
        L14:
            if (r7 == 0) goto L1e
            java.math.BigInteger r7 = org.bouncycastle.math.ec.ECConstants.TWO
            long r1 = (long) r5
            java.math.BigInteger r1 = java.math.BigInteger.valueOf(r1)
            goto L22
        L1e:
            java.math.BigInteger r7 = org.bouncycastle.math.ec.ECConstants.ZERO
            java.math.BigInteger r1 = org.bouncycastle.math.ec.ECConstants.ONE
        L22:
            r2 = r0
        L23:
            if (r2 < r6) goto L2e
            r5 = 2
            java.math.BigInteger[] r5 = new java.math.BigInteger[r5]
            r6 = 0
            r5[r6] = r7
            r5[r0] = r1
            return r5
        L2e:
            if (r5 != r0) goto L32
            r3 = r1
            goto L36
        L32:
            java.math.BigInteger r3 = r1.negate()
        L36:
            java.math.BigInteger r7 = r7.shiftLeft(r0)
            java.math.BigInteger r7 = r3.subtract(r7)
            int r2 = r2 + 1
            r4 = r1
            r1 = r7
            r7 = r4
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.Tnaf.getLucas(byte, int, boolean):java.math.BigInteger[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.math.BigInteger getTw(byte r3, int r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 4
            r1 = 1
            if (r4 != r0) goto L19
            if (r3 != r1) goto L12
            r3 = 6
            java.math.BigInteger r3 = java.math.BigInteger.valueOf(r3)
            return r3
        L12:
            r3 = 10
            java.math.BigInteger r3 = java.math.BigInteger.valueOf(r3)
            return r3
        L19:
            r0 = 0
            java.math.BigInteger[] r3 = getLucas(r3, r4, r0)
            java.math.BigInteger r2 = org.bouncycastle.math.ec.ECConstants.ZERO
            java.math.BigInteger r4 = r2.setBit(r4)
            r1 = r3[r1]
            java.math.BigInteger r1 = r1.modInverse(r4)
            java.math.BigInteger r2 = org.bouncycastle.math.ec.ECConstants.TWO
            r3 = r3[r0]
            java.math.BigInteger r3 = r2.multiply(r3)
            java.math.BigInteger r3 = r3.multiply(r1)
            java.math.BigInteger r3 = r3.mod(r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.Tnaf.getTw(byte, int):java.math.BigInteger");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.math.BigInteger[] getSi(org.bouncycastle.math.ec.ECCurve.F2m r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r7.isKoblitz()
            if (r0 == 0) goto L90
            int r0 = r7.getM()
            org.bouncycastle.math.ec.ECFieldElement r1 = r7.getA()
            java.math.BigInteger r1 = r1.toBigInteger()
            int r1 = r1.intValue()
            byte r2 = r7.getMu()
            java.math.BigInteger r7 = r7.getH()
            int r7 = r7.intValue()
            int r0 = r0 + 3
            int r0 = r0 - r1
            r1 = 0
            java.math.BigInteger[] r0 = getLucas(r2, r0, r1)
            r3 = 1
            if (r2 != r3) goto L43
            java.math.BigInteger r2 = org.bouncycastle.math.ec.ECConstants.ONE
            r4 = r0[r3]
            java.math.BigInteger r2 = r2.subtract(r4)
            java.math.BigInteger r4 = org.bouncycastle.math.ec.ECConstants.ONE
            r0 = r0[r1]
            java.math.BigInteger r0 = r4.subtract(r0)
            goto L56
        L43:
            r4 = -1
            if (r2 != r4) goto L88
            java.math.BigInteger r2 = org.bouncycastle.math.ec.ECConstants.ONE
            r4 = r0[r3]
            java.math.BigInteger r2 = r2.add(r4)
            java.math.BigInteger r4 = org.bouncycastle.math.ec.ECConstants.ONE
            r0 = r0[r1]
            java.math.BigInteger r0 = r4.add(r0)
        L56:
            r4 = 2
            java.math.BigInteger[] r5 = new java.math.BigInteger[r4]
            if (r7 != r4) goto L6c
            java.math.BigInteger r7 = r2.shiftRight(r3)
            r5[r1] = r7
            java.math.BigInteger r7 = r0.shiftRight(r3)
            java.math.BigInteger r7 = r7.negate()
            r5[r3] = r7
            goto L7f
        L6c:
            r6 = 4
            if (r7 != r6) goto L80
            java.math.BigInteger r7 = r2.shiftRight(r4)
            r5[r1] = r7
            java.math.BigInteger r7 = r0.shiftRight(r4)
            java.math.BigInteger r7 = r7.negate()
            r5[r3] = r7
        L7f:
            return r5
        L80:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "h (Cofactor) must be 2 or 4"
            r7.<init>(r0)
            throw r7
        L88:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "mu must be 1 or -1"
            r7.<init>(r0)
            throw r7
        L90:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "si is defined for Koblitz curves only"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.Tnaf.getSi(org.bouncycastle.math.ec.ECCurve$F2m):java.math.BigInteger[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static org.bouncycastle.math.ec.ZTauElement partModReduction(java.math.BigInteger r13, int r14, byte r15, java.math.BigInteger[] r16, byte r17, byte r18) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r17
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L14
            r3 = r16[r1]
            r4 = r16[r2]
            java.math.BigInteger r3 = r3.add(r4)
            goto L1c
        L14:
            r3 = r16[r1]
            r4 = r16[r2]
            java.math.BigInteger r3 = r3.subtract(r4)
        L1c:
            r10 = r14
            java.math.BigInteger[] r4 = getLucas(r0, r14, r2)
            r11 = r4[r2]
            r5 = r16[r1]
            r4 = r13
            r6 = r11
            r7 = r15
            r8 = r14
            r9 = r18
            org.bouncycastle.math.ec.SimpleBigDecimal r12 = approximateDivisionByN(r4, r5, r6, r7, r8, r9)
            r5 = r16[r2]
            org.bouncycastle.math.ec.SimpleBigDecimal r4 = approximateDivisionByN(r4, r5, r6, r7, r8, r9)
            org.bouncycastle.math.ec.ZTauElement r0 = round(r12, r4, r0)
            java.math.BigInteger r4 = r0.u
            java.math.BigInteger r3 = r3.multiply(r4)
            r4 = r13
            java.math.BigInteger r3 = r13.subtract(r3)
            r4 = 2
            java.math.BigInteger r4 = java.math.BigInteger.valueOf(r4)
            r5 = r16[r2]
            java.math.BigInteger r4 = r4.multiply(r5)
            java.math.BigInteger r5 = r0.v
            java.math.BigInteger r4 = r4.multiply(r5)
            java.math.BigInteger r3 = r3.subtract(r4)
            r2 = r16[r2]
            java.math.BigInteger r4 = r0.u
            java.math.BigInteger r2 = r2.multiply(r4)
            r1 = r16[r1]
            java.math.BigInteger r0 = r0.v
            java.math.BigInteger r0 = r1.multiply(r0)
            java.math.BigInteger r0 = r2.subtract(r0)
            org.bouncycastle.math.ec.ZTauElement r1 = new org.bouncycastle.math.ec.ZTauElement
            r1.<init>(r3, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.Tnaf.partModReduction(java.math.BigInteger, int, byte, java.math.BigInteger[], byte, byte):org.bouncycastle.math.ec.ZTauElement");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static org.bouncycastle.math.ec.ECPoint.F2m multiplyRTnaf(org.bouncycastle.math.ec.ECPoint.F2m r7, java.math.BigInteger r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECCurve r0 = r7.getCurve()
            org.bouncycastle.math.ec.ECCurve$F2m r0 = (org.bouncycastle.math.ec.ECCurve.F2m) r0
            int r2 = r0.getM()
            org.bouncycastle.math.ec.ECFieldElement r1 = r0.getA()
            java.math.BigInteger r1 = r1.toBigInteger()
            int r1 = r1.intValue()
            byte r3 = (byte) r1
            byte r5 = r0.getMu()
            java.math.BigInteger[] r4 = r0.getSi()
            r6 = 10
            r1 = r8
            org.bouncycastle.math.ec.ZTauElement r8 = partModReduction(r1, r2, r3, r4, r5, r6)
            org.bouncycastle.math.ec.ECPoint$F2m r7 = multiplyTnaf(r7, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.Tnaf.multiplyRTnaf(org.bouncycastle.math.ec.ECPoint$F2m, java.math.BigInteger):org.bouncycastle.math.ec.ECPoint$F2m");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static org.bouncycastle.math.ec.ECPoint.F2m multiplyTnaf(org.bouncycastle.math.ec.ECPoint.F2m r1, org.bouncycastle.math.ec.ZTauElement r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECCurve r0 = r1.getCurve()
            org.bouncycastle.math.ec.ECCurve$F2m r0 = (org.bouncycastle.math.ec.ECCurve.F2m) r0
            byte r0 = r0.getMu()
            byte[] r2 = tauAdicNaf(r0, r2)
            org.bouncycastle.math.ec.ECPoint$F2m r1 = multiplyFromTnaf(r1, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.Tnaf.multiplyTnaf(org.bouncycastle.math.ec.ECPoint$F2m, org.bouncycastle.math.ec.ZTauElement):org.bouncycastle.math.ec.ECPoint$F2m");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static org.bouncycastle.math.ec.ECPoint.F2m multiplyFromTnaf(org.bouncycastle.math.ec.ECPoint.F2m r5, byte[] r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECCurve r0 = r5.getCurve()
            org.bouncycastle.math.ec.ECCurve$F2m r0 = (org.bouncycastle.math.ec.ECCurve.F2m) r0
            org.bouncycastle.math.ec.ECPoint r0 = r0.getInfinity()
            org.bouncycastle.math.ec.ECPoint$F2m r0 = (org.bouncycastle.math.ec.ECPoint.F2m) r0
            int r1 = r6.length
            r2 = 1
            int r1 = r1 - r2
        L14:
            if (r1 >= 0) goto L17
            return r0
        L17:
            org.bouncycastle.math.ec.ECPoint$F2m r0 = tau(r0)
            r3 = r6[r1]
            if (r3 != r2) goto L24
            org.bouncycastle.math.ec.ECPoint$F2m r0 = r0.addSimple(r5)
            goto L2b
        L24:
            r4 = -1
            if (r3 != r4) goto L2b
            org.bouncycastle.math.ec.ECPoint$F2m r0 = r0.subtractSimple(r5)
        L2b:
            int r1 = r1 + (-1)
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.Tnaf.multiplyFromTnaf(org.bouncycastle.math.ec.ECPoint$F2m, byte[]):org.bouncycastle.math.ec.ECPoint$F2m");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static byte[] tauAdicWNaf(byte r8, org.bouncycastle.math.ec.ZTauElement r9, byte r10, java.math.BigInteger r11, java.math.BigInteger r12, org.bouncycastle.math.ec.ZTauElement[] r13) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r8 == r0) goto L14
            r1 = -1
            if (r8 != r1) goto Lc
            goto L14
        Lc:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "mu must be 1 or -1"
            r8.<init>(r9)
            throw r8
        L14:
            java.math.BigInteger r1 = norm(r8, r9)
            int r1 = r1.bitLength()
            r2 = 30
            if (r1 <= r2) goto L24
            int r1 = r1 + 4
            int r1 = r1 + r10
            goto L26
        L24:
            int r1 = r10 + 34
        L26:
            byte[] r10 = new byte[r1]
            java.math.BigInteger r1 = r11.shiftRight(r0)
            java.math.BigInteger r2 = r9.u
            java.math.BigInteger r9 = r9.v
            r3 = 0
            r4 = r3
        L32:
            java.math.BigInteger r5 = org.bouncycastle.math.ec.ECConstants.ZERO
            boolean r5 = r2.equals(r5)
            if (r5 == 0) goto L43
            java.math.BigInteger r5 = org.bouncycastle.math.ec.ECConstants.ZERO
            boolean r5 = r9.equals(r5)
            if (r5 == 0) goto L43
            return r10
        L43:
            boolean r5 = r2.testBit(r3)
            if (r5 == 0) goto L96
            java.math.BigInteger r5 = r9.multiply(r12)
            java.math.BigInteger r5 = r2.add(r5)
            java.math.BigInteger r5 = r5.mod(r11)
            int r6 = r5.compareTo(r1)
            if (r6 < 0) goto L64
            java.math.BigInteger r5 = r5.subtract(r11)
            int r5 = r5.intValue()
            goto L68
        L64:
            int r5 = r5.intValue()
        L68:
            byte r5 = (byte) r5
            r10[r4] = r5
            if (r5 >= 0) goto L71
            int r5 = -r5
            byte r5 = (byte) r5
            r6 = r3
            goto L72
        L71:
            r6 = r0
        L72:
            if (r6 == 0) goto L85
            r6 = r13[r5]
            java.math.BigInteger r6 = r6.u
            java.math.BigInteger r2 = r2.subtract(r6)
            r5 = r13[r5]
            java.math.BigInteger r5 = r5.v
            java.math.BigInteger r9 = r9.subtract(r5)
            goto L98
        L85:
            r6 = r13[r5]
            java.math.BigInteger r6 = r6.u
            java.math.BigInteger r2 = r2.add(r6)
            r5 = r13[r5]
            java.math.BigInteger r5 = r5.v
            java.math.BigInteger r9 = r9.add(r5)
            goto L98
        L96:
            r10[r4] = r3
        L98:
            if (r8 != r0) goto La3
            java.math.BigInteger r5 = r2.shiftRight(r0)
            java.math.BigInteger r9 = r9.add(r5)
            goto Lab
        La3:
            java.math.BigInteger r5 = r2.shiftRight(r0)
            java.math.BigInteger r9 = r9.subtract(r5)
        Lab:
            java.math.BigInteger r2 = r2.shiftRight(r0)
            java.math.BigInteger r2 = r2.negate()
            int r4 = r4 + 1
            r7 = r2
            r2 = r9
            r9 = r7
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.Tnaf.tauAdicWNaf(byte, org.bouncycastle.math.ec.ZTauElement, byte, java.math.BigInteger, java.math.BigInteger, org.bouncycastle.math.ec.ZTauElement[]):byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static org.bouncycastle.math.ec.ECPoint.F2m[] getPreComp(org.bouncycastle.math.ec.ECPoint.F2m r4, byte r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 16
            org.bouncycastle.math.ec.ECPoint$F2m[] r0 = new org.bouncycastle.math.ec.ECPoint.F2m[r0]
            r1 = 1
            r0[r1] = r4
            if (r5 != 0) goto L11
            byte[][] r5 = org.bouncycastle.math.ec.Tnaf.alpha0Tnaf
            goto L13
        L11:
            byte[][] r5 = org.bouncycastle.math.ec.Tnaf.alpha1Tnaf
        L13:
            int r1 = r5.length
            r2 = 3
        L15:
            if (r2 < r1) goto L1f
            org.bouncycastle.math.ec.ECCurve r4 = r4.getCurve()
            r4.normalizeAll(r0)
            return r0
        L1f:
            r3 = r5[r2]
            org.bouncycastle.math.ec.ECPoint$F2m r3 = multiplyFromTnaf(r4, r3)
            r0[r2] = r3
            int r2 = r2 + 2
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.Tnaf.getPreComp(org.bouncycastle.math.ec.ECPoint$F2m, byte):org.bouncycastle.math.ec.ECPoint$F2m[]");
    }
}
