package org.bouncycastle.math.ec;

/* JADX INFO: loaded from: classes2.dex */
public abstract class WNafUtil {
    private static int[] DEFAULT_WINDOW_SIZE_CUTOFFS;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public WNafUtil() {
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
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.WNafUtil.<init>():void");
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
            r0 = 6
            int[] r0 = new int[r0]
            r0 = {x000e: FILL_ARRAY_DATA , data: [13, 41, 121, 337, 897, 2305} // fill-array
            org.bouncycastle.math.ec.WNafUtil.DEFAULT_WINDOW_SIZE_CUTOFFS = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.WNafUtil.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int[] generateCompactNaf(java.math.BigInteger r11) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r11.bitLength()
            int r0 = r0 >>> 16
            if (r0 != 0) goto L4a
            r0 = 1
            java.math.BigInteger r1 = r11.shiftLeft(r0)
            java.math.BigInteger r1 = r1.add(r11)
            int r2 = r1.bitLength()
            int r3 = r2 + (-1)
            int r2 = r2 >> r0
            int[] r4 = new int[r2]
            r5 = 0
            r6 = r0
            r7 = r5
            r8 = r7
        L23:
            if (r6 <= r3) goto L2c
            if (r2 <= r7) goto L2b
            int[] r4 = trim(r4, r7)
        L2b:
            return r4
        L2c:
            boolean r9 = r1.testBit(r6)
            boolean r10 = r11.testBit(r6)
            if (r9 != r10) goto L39
            int r8 = r8 + 1
            goto L47
        L39:
            if (r10 == 0) goto L3d
            r9 = -1
            goto L3e
        L3d:
            r9 = r0
        L3e:
            int r10 = r7 + 1
            int r9 = r9 << 16
            r8 = r8 | r9
            r4[r7] = r8
            r8 = r5
            r7 = r10
        L47:
            int r6 = r6 + 1
            goto L23
        L4a:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "'k' must have bitlength < 2^16"
            r11.<init>(r0)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.WNafUtil.generateCompactNaf(java.math.BigInteger):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int[] generateCompactWindowNaf(int r13, java.math.BigInteger r14) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2
            if (r13 != r0) goto Ld
            int[] r13 = generateCompactNaf(r14)
            return r13
        Ld:
            if (r13 < r0) goto L6f
            r0 = 16
            if (r13 > r0) goto L6f
            int r1 = r14.bitLength()
            int r1 = r1 >>> r0
            if (r1 != 0) goto L67
            int r1 = r14.bitLength()
            int r1 = r1 / r13
            r2 = 1
            int r1 = r1 + r2
            int[] r3 = new int[r1]
            int r4 = r2 << r13
            int r5 = r4 + (-1)
            int r6 = r4 >>> 1
            r7 = 0
            r8 = r7
            r9 = r8
            r10 = r9
        L2d:
            int r11 = r14.bitLength()
            if (r8 <= r11) goto L3a
            if (r1 <= r10) goto L39
            int[] r3 = trim(r3, r10)
        L39:
            return r3
        L3a:
            boolean r11 = r14.testBit(r8)
            if (r11 != r9) goto L43
            int r8 = r8 + 1
            goto L2d
        L43:
            java.math.BigInteger r14 = r14.shiftRight(r8)
            int r11 = r14.intValue()
            r11 = r11 & r5
            if (r9 == 0) goto L50
            int r11 = r11 + 1
        L50:
            r9 = r11 & r6
            if (r9 == 0) goto L56
            r9 = r2
            goto L57
        L56:
            r9 = r7
        L57:
            if (r9 == 0) goto L5a
            int r11 = r11 - r4
        L5a:
            if (r10 <= 0) goto L5e
            int r8 = r8 + (-1)
        L5e:
            int r12 = r10 + 1
            int r11 = r11 << r0
            r8 = r8 | r11
            r3[r10] = r8
            r8 = r13
            r10 = r12
            goto L2d
        L67:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "'k' must have bitlength < 2^16"
            r13.<init>(r14)
            throw r13
        L6f:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "'width' must be in the range [2, 16]"
            r13.<init>(r14)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.WNafUtil.generateCompactWindowNaf(int, java.math.BigInteger):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static byte[] generateJSF(java.math.BigInteger r14, java.math.BigInteger r15) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r14.bitLength()
            int r1 = r15.bitLength()
            int r0 = java.lang.Math.max(r0, r1)
            r1 = 1
            int r0 = r0 + r1
            byte[] r2 = new byte[r0]
            r3 = 0
            r4 = r3
            r5 = r4
        L18:
            int r6 = r14.signum()
            if (r6 > 0) goto L2f
            int r6 = r15.signum()
            if (r6 > 0) goto L2f
            if (r3 > 0) goto L2f
            if (r4 > 0) goto L2f
            if (r0 <= r5) goto L2e
            byte[] r2 = trim(r2, r5)
        L2e:
            return r2
        L2f:
            int r6 = r14.intValue()
            int r6 = r6 + r3
            r7 = r6 & 7
            int r8 = r15.intValue()
            int r8 = r8 + r4
            r9 = r8 & 7
            r10 = r6 & 1
            r11 = 4
            r12 = 2
            if (r10 == 0) goto L4e
            r13 = r6 & 2
            int r10 = r10 - r13
            int r7 = r7 + r10
            if (r7 != r11) goto L4e
            r7 = r8 & 3
            if (r7 != r12) goto L4e
            int r10 = -r10
        L4e:
            r7 = r8 & 1
            if (r7 == 0) goto L5d
            r8 = r8 & 2
            int r7 = r7 - r8
            int r9 = r9 + r7
            if (r9 != r11) goto L5d
            r6 = r6 & 3
            if (r6 != r12) goto L5d
            int r7 = -r7
        L5d:
            int r6 = r3 << 1
            int r8 = r10 + 1
            if (r6 != r8) goto L65
            int r3 = 1 - r3
        L65:
            int r6 = r4 << 1
            int r8 = r7 + 1
            if (r6 != r8) goto L6d
            int r4 = 1 - r4
        L6d:
            java.math.BigInteger r14 = r14.shiftRight(r1)
            java.math.BigInteger r15 = r15.shiftRight(r1)
            int r6 = r5 + 1
            int r8 = r10 << 4
            r7 = r7 & 15
            r7 = r7 | r8
            byte r7 = (byte) r7
            r2[r5] = r7
            r5 = r6
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.WNafUtil.generateJSF(java.math.BigInteger, java.math.BigInteger):byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static byte[] generateNaf(java.math.BigInteger r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            java.math.BigInteger r1 = r8.shiftLeft(r0)
            java.math.BigInteger r1 = r1.add(r8)
            int r2 = r1.bitLength()
            int r2 = r2 - r0
            byte[] r3 = new byte[r2]
            r4 = r0
        L16:
            if (r4 <= r2) goto L19
            return r3
        L19:
            boolean r5 = r1.testBit(r4)
            boolean r6 = r8.testBit(r4)
            int r7 = r4 + (-1)
            if (r5 != r6) goto L27
            r5 = 0
            goto L2c
        L27:
            if (r6 == 0) goto L2b
            r5 = -1
            goto L2c
        L2b:
            r5 = r0
        L2c:
            byte r5 = (byte) r5
            r3[r7] = r5
            int r4 = r4 + 1
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.WNafUtil.generateNaf(java.math.BigInteger):byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static byte[] generateWindowNaf(int r11, java.math.BigInteger r12) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2
            if (r11 != r0) goto Ld
            byte[] r11 = generateNaf(r12)
            return r11
        Ld:
            if (r11 < r0) goto L5f
            r0 = 8
            if (r11 > r0) goto L5f
            int r0 = r12.bitLength()
            r1 = 1
            int r0 = r0 + r1
            byte[] r2 = new byte[r0]
            int r3 = r1 << r11
            int r4 = r3 + (-1)
            int r5 = r3 >>> 1
            r6 = 0
            r7 = r6
            r8 = r7
            r9 = r8
        L25:
            int r10 = r12.bitLength()
            if (r7 <= r10) goto L32
            if (r0 <= r9) goto L31
            byte[] r2 = trim(r2, r9)
        L31:
            return r2
        L32:
            boolean r10 = r12.testBit(r7)
            if (r10 != r8) goto L3b
            int r7 = r7 + 1
            goto L25
        L3b:
            java.math.BigInteger r12 = r12.shiftRight(r7)
            int r10 = r12.intValue()
            r10 = r10 & r4
            if (r8 == 0) goto L48
            int r10 = r10 + 1
        L48:
            r8 = r10 & r5
            if (r8 == 0) goto L4e
            r8 = r1
            goto L4f
        L4e:
            r8 = r6
        L4f:
            if (r8 == 0) goto L52
            int r10 = r10 - r3
        L52:
            if (r9 <= 0) goto L56
            int r7 = r7 + (-1)
        L56:
            int r9 = r9 + r7
            int r7 = r9 + 1
            byte r10 = (byte) r10
            r2[r9] = r10
            r9 = r7
            r7 = r11
            goto L25
        L5f:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = "'width' must be in the range [2, 8]"
            r11.<init>(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.WNafUtil.generateWindowNaf(int, java.math.BigInteger):byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static org.bouncycastle.math.ec.WNafPreCompInfo getWNafPreCompInfo(org.bouncycastle.math.ec.PreCompInfo r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r1 == 0) goto Le
            boolean r0 = r1 instanceof org.bouncycastle.math.ec.WNafPreCompInfo
            if (r0 == 0) goto Le
            org.bouncycastle.math.ec.WNafPreCompInfo r1 = (org.bouncycastle.math.ec.WNafPreCompInfo) r1
            return r1
        Le:
            org.bouncycastle.math.ec.WNafPreCompInfo r1 = new org.bouncycastle.math.ec.WNafPreCompInfo
            r1.<init>()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.WNafUtil.getWNafPreCompInfo(org.bouncycastle.math.ec.PreCompInfo):org.bouncycastle.math.ec.WNafPreCompInfo");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int getWindowSize(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = org.bouncycastle.math.ec.WNafUtil.DEFAULT_WINDOW_SIZE_CUTOFFS
            int r1 = getWindowSize(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.WNafUtil.getWindowSize(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int getWindowSize(int r2, int[] r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            int r1 = r3.length
            if (r0 < r1) goto La
            goto Le
        La:
            r1 = r3[r0]
            if (r2 >= r1) goto L11
        Le:
            int r0 = r0 + 2
            return r0
        L11:
            int r0 = r0 + 1
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.WNafUtil.getWindowSize(int, int[]):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static org.bouncycastle.math.ec.WNafPreCompInfo precompute(org.bouncycastle.math.ec.ECPoint r7, int r8, boolean r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECCurve r0 = r7.getCurve()
            org.bouncycastle.math.ec.PreCompInfo r1 = r0.getPreCompInfo(r7)
            org.bouncycastle.math.ec.WNafPreCompInfo r1 = getWNafPreCompInfo(r1)
            org.bouncycastle.math.ec.ECPoint[] r2 = r1.getPreComp()
            r3 = 0
            r4 = 1
            if (r2 != 0) goto L1d
            org.bouncycastle.math.ec.ECPoint[] r2 = new org.bouncycastle.math.ec.ECPoint[r4]
            r2[r3] = r7
        L1d:
            int r5 = r2.length
            int r8 = r8 + (-2)
            int r8 = java.lang.Math.max(r3, r8)
            int r8 = r4 << r8
            if (r5 >= r8) goto L53
            org.bouncycastle.math.ec.ECPoint r4 = r1.getTwiceP()
            if (r4 != 0) goto L3b
            r4 = r2[r3]
            org.bouncycastle.math.ec.ECPoint r4 = r4.twice()
            org.bouncycastle.math.ec.ECPoint r4 = r4.normalize()
            r1.setTwiceP(r4)
        L3b:
            org.bouncycastle.math.ec.ECPoint[] r6 = resizeTable(r2, r8)
        L3f:
            if (r5 < r8) goto L46
            r0.normalizeAll(r6)
            r2 = r6
            goto L53
        L46:
            int r2 = r5 + (-1)
            r2 = r6[r2]
            org.bouncycastle.math.ec.ECPoint r2 = r4.add(r2)
            r6[r5] = r2
            int r5 = r5 + 1
            goto L3f
        L53:
            r1.setPreComp(r2)
            if (r9 == 0) goto L79
            org.bouncycastle.math.ec.ECPoint[] r9 = r1.getPreCompNeg()
            if (r9 != 0) goto L61
            org.bouncycastle.math.ec.ECPoint[] r9 = new org.bouncycastle.math.ec.ECPoint[r8]
            goto L68
        L61:
            int r3 = r9.length
            if (r3 >= r8) goto L68
            org.bouncycastle.math.ec.ECPoint[] r9 = resizeTable(r9, r8)
        L68:
            if (r3 < r8) goto L6e
            r1.setPreCompNeg(r9)
            goto L79
        L6e:
            r4 = r2[r3]
            org.bouncycastle.math.ec.ECPoint r4 = r4.negate()
            r9[r3] = r4
            int r3 = r3 + 1
            goto L68
        L79:
            r0.setPreCompInfo(r7, r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.WNafUtil.precompute(org.bouncycastle.math.ec.ECPoint, int, boolean):org.bouncycastle.math.ec.WNafPreCompInfo");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static byte[] trim(byte[] r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[] r0 = new byte[r3]
            r1 = 0
            java.lang.System.arraycopy(r2, r1, r0, r1, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.WNafUtil.trim(byte[], int):byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int[] trim(int[] r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = new int[r3]
            r1 = 0
            java.lang.System.arraycopy(r2, r1, r0, r1, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.WNafUtil.trim(int[], int):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static org.bouncycastle.math.ec.ECPoint[] resizeTable(org.bouncycastle.math.ec.ECPoint[] r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECPoint[] r3 = new org.bouncycastle.math.ec.ECPoint[r3]
            r0 = 0
            int r1 = r2.length
            java.lang.System.arraycopy(r2, r0, r3, r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.WNafUtil.resizeTable(org.bouncycastle.math.ec.ECPoint[], int):org.bouncycastle.math.ec.ECPoint[]");
    }
}
