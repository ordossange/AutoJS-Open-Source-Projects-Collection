package org.bouncycastle.math.ec;

/* JADX INFO: loaded from: classes2.dex */
class LongArray {
    private static final int[] INTERLEAVE2_TABLE;
    private static final int[] INTERLEAVE3_TABLE;
    private static final int[] INTERLEAVE4_TABLE;
    private static final int[] INTERLEAVE5_TABLE;
    private static final long[] INTERLEAVE7_TABLE;
    private static final String ZEROES = "0000000000000000000000000000000000000000000000000000000000000000";
    static final byte[] bitLengths;
    private long[] m_ints;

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
            Method dump skipped, instruction units count: 10323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public LongArray(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            long[] r2 = new long[r2]
            r1.m_ints = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.<init>(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public LongArray(long[] r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.m_ints = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.<init>(long[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public LongArray(long[] r3, int r4, int r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            if (r4 != 0) goto L10
            int r0 = r3.length
            if (r5 != r0) goto L10
            r2.m_ints = r3
            goto L18
        L10:
            long[] r0 = new long[r5]
            r2.m_ints = r0
            r1 = 0
            java.lang.System.arraycopy(r3, r4, r0, r1, r5)
        L18:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.<init>(long[], int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public LongArray(java.math.BigInteger r13) {
        /*
            r12 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r12.<init>()
            if (r13 == 0) goto L6b
            int r0 = r13.signum()
            if (r0 < 0) goto L6b
            int r0 = r13.signum()
            r1 = 1
            if (r0 != 0) goto L1c
            long[] r13 = new long[r1]
            r12.m_ints = r13
            return
        L1c:
            byte[] r13 = r13.toByteArray()
            int r0 = r13.length
            r2 = 0
            r3 = r13[r2]
            if (r3 != 0) goto L29
            int r0 = r0 + (-1)
            goto L2a
        L29:
            r1 = r2
        L2a:
            int r3 = r0 + 7
            r4 = 8
            int r3 = r3 / r4
            long[] r5 = new long[r3]
            r12.m_ints = r5
            int r5 = r3 + (-1)
            int r0 = r0 % r4
            int r0 = r0 + r1
            r6 = 0
            if (r1 >= r0) goto L50
            r8 = r6
        L3c:
            if (r1 < r0) goto L46
            long[] r0 = r12.m_ints
            int r3 = r3 + (-2)
            r0[r5] = r8
            r5 = r3
            goto L50
        L46:
            long r8 = r8 << r4
            r10 = r13[r1]
            r10 = r10 & 255(0xff, float:3.57E-43)
            long r10 = (long) r10
            long r8 = r8 | r10
            int r1 = r1 + 1
            goto L3c
        L50:
            if (r5 >= 0) goto L53
            return
        L53:
            r0 = r2
            r8 = r6
        L55:
            if (r0 < r4) goto L5e
            long[] r0 = r12.m_ints
            r0[r5] = r8
            int r5 = r5 + (-1)
            goto L50
        L5e:
            long r8 = r8 << r4
            int r3 = r1 + 1
            r1 = r13[r1]
            r1 = r1 & 255(0xff, float:3.57E-43)
            long r10 = (long) r1
            long r8 = r8 | r10
            int r0 = r0 + 1
            r1 = r3
            goto L55
        L6b:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "invalid F2m field value"
            r13.<init>(r0)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.<init>(java.math.BigInteger):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isZero() {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long[] r0 = r7.m_ints
            r1 = 0
            r2 = r1
        L9:
            int r3 = r0.length
            if (r2 < r3) goto Le
            r0 = 1
            return r0
        Le:
            r3 = r0[r2]
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L17
            return r1
        L17:
            int r2 = r2 + 1
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.isZero():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getUsedLength() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long[] r0 = r1.m_ints
            int r0 = r0.length
            int r0 = r1.getUsedLengthFrom(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.getUsedLength():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getUsedLengthFrom(int r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long[] r0 = r7.m_ints
            int r1 = r0.length
            int r8 = java.lang.Math.min(r8, r1)
            r1 = 1
            r2 = 0
            if (r8 >= r1) goto L11
            return r2
        L11:
            r3 = r0[r2]
            r5 = 0
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L24
        L19:
            int r1 = r8 + (-1)
            r2 = r0[r1]
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 == 0) goto L22
            return r8
        L22:
            r8 = r1
            goto L19
        L24:
            int r1 = r8 + (-1)
            r3 = r0[r1]
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L2d
            return r8
        L2d:
            if (r1 > 0) goto L30
            return r2
        L30:
            r8 = r1
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.getUsedLengthFrom(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int degree() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long[] r0 = r6.m_ints
            int r0 = r0.length
        L8:
            if (r0 != 0) goto Lc
            r0 = 0
            return r0
        Lc:
            long[] r1 = r6.m_ints
            int r0 = r0 + (-1)
            r2 = r1[r0]
            r4 = 0
            int r1 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r1 == 0) goto L8
            int r0 = r0 << 6
            int r1 = bitLength(r2)
            int r0 = r0 + r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.degree():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int degreeFrom(int r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r6 = r6 + 62
            int r6 = r6 >>> 6
        L9:
            if (r6 != 0) goto Ld
            r6 = 0
            return r6
        Ld:
            long[] r0 = r5.m_ints
            int r6 = r6 + (-1)
            r1 = r0[r6]
            r3 = 0
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 == 0) goto L9
            int r6 = r6 << 6
            int r0 = bitLength(r1)
            int r6 = r6 + r0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.degreeFrom(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int bitLength(long r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 32
            long r1 = r3 >>> r0
            int r1 = (int) r1
            if (r1 != 0) goto Le
            int r1 = (int) r3
            r0 = 0
        Le:
            int r3 = r1 >>> 16
            if (r3 != 0) goto L22
            int r3 = r1 >>> 8
            if (r3 != 0) goto L1b
            byte[] r3 = org.bouncycastle.math.ec.LongArray.bitLengths
            r3 = r3[r1]
            goto L33
        L1b:
            byte[] r4 = org.bouncycastle.math.ec.LongArray.bitLengths
            r3 = r4[r3]
            int r3 = r3 + 8
            goto L33
        L22:
            int r4 = r1 >>> 24
            if (r4 != 0) goto L2d
            byte[] r4 = org.bouncycastle.math.ec.LongArray.bitLengths
            r3 = r4[r3]
            int r3 = r3 + 16
            goto L33
        L2d:
            byte[] r3 = org.bouncycastle.math.ec.LongArray.bitLengths
            r3 = r3[r4]
            int r3 = r3 + 24
        L33:
            int r0 = r0 + r3
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.bitLength(long):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private long[] resizedInts(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long[] r0 = new long[r4]
            long[] r1 = r3.m_ints
            int r2 = r1.length
            int r4 = java.lang.Math.min(r2, r4)
            r2 = 0
            java.lang.System.arraycopy(r1, r2, r0, r2, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.resizedInts(int):long[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.math.BigInteger toBigInteger() {
        /*
            r14 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r14.getUsedLength()
            if (r0 != 0) goto Le
            java.math.BigInteger r0 = org.bouncycastle.math.ec.ECConstants.ZERO
            return r0
        Le:
            long[] r1 = r14.m_ints
            int r2 = r0 + (-1)
            r3 = r1[r2]
            r1 = 8
            byte[] r5 = new byte[r1]
            r6 = 7
            r7 = 0
            r8 = r6
            r9 = r7
            r10 = r9
        L1d:
            r11 = 1
            if (r8 >= 0) goto L50
            int r2 = r2 * r1
            int r2 = r2 + r10
            byte[] r12 = new byte[r2]
        L24:
            if (r7 < r10) goto L49
            int r0 = r0 + (-2)
            r1 = r0
        L29:
            if (r1 >= 0) goto L31
            java.math.BigInteger r0 = new java.math.BigInteger
            r0.<init>(r11, r12)
            return r0
        L31:
            long[] r0 = r14.m_ints
            r2 = r0[r1]
            r0 = r6
        L36:
            if (r0 >= 0) goto L3b
            int r1 = r1 + (-1)
            goto L29
        L3b:
            int r4 = r10 + 1
            int r5 = r0 * 8
            long r7 = r2 >>> r5
            int r5 = (int) r7
            byte r5 = (byte) r5
            r12[r10] = r5
            int r0 = r0 + (-1)
            r10 = r4
            goto L36
        L49:
            r1 = r5[r7]
            r12[r7] = r1
            int r7 = r7 + 1
            goto L24
        L50:
            int r12 = r8 * 8
            long r12 = r3 >>> r12
            int r12 = (int) r12
            byte r12 = (byte) r12
            if (r9 != 0) goto L5a
            if (r12 == 0) goto L60
        L5a:
            int r9 = r10 + 1
            r5[r10] = r12
            r10 = r9
            r9 = r11
        L60:
            int r8 = r8 + (-1)
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.toBigInteger():java.math.BigInteger");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static long shiftUp(long[] r9, int r10, int r11, int r12) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = 64 - r12
            r1 = 0
            r3 = 0
        La:
            if (r3 < r11) goto Ld
            return r1
        Ld:
            int r4 = r10 + r3
            r5 = r9[r4]
            long r7 = r5 << r12
            long r1 = r1 | r7
            r9[r4] = r1
            long r1 = r5 >>> r0
            int r3 = r3 + 1
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.shiftUp(long[], int, int, int):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static long shiftUp(long[] r9, int r10, long[] r11, int r12, int r13, int r14) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = 64 - r14
            r1 = 0
            r3 = 0
        La:
            if (r3 < r13) goto Ld
            return r1
        Ld:
            int r4 = r10 + r3
            r4 = r9[r4]
            int r6 = r12 + r3
            long r7 = r4 << r14
            long r1 = r1 | r7
            r11[r6] = r1
            long r1 = r4 >>> r0
            int r3 = r3 + 1
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.shiftUp(long[], int, long[], int, int, int):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.bouncycastle.math.ec.LongArray addOne() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long[] r0 = r6.m_ints
            int r0 = r0.length
            r1 = 1
            r3 = 0
            r4 = 1
            if (r0 != 0) goto L18
            org.bouncycastle.math.ec.LongArray r0 = new org.bouncycastle.math.ec.LongArray
            long[] r4 = new long[r4]
            r4[r3] = r1
            r0.<init>(r4)
            return r0
        L18:
            int r0 = r6.getUsedLength()
            int r0 = java.lang.Math.max(r4, r0)
            long[] r0 = r6.resizedInts(r0)
            r4 = r0[r3]
            long r1 = r1 ^ r4
            r0[r3] = r1
            org.bouncycastle.math.ec.LongArray r1 = new org.bouncycastle.math.ec.LongArray
            r1.<init>(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.addOne():org.bouncycastle.math.ec.LongArray");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void addShiftedByBitsSafe(org.bouncycastle.math.ec.LongArray r8, int r9, int r10) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r9 = r9 + 63
            int r9 = r9 >>> 6
            int r6 = r10 >>> 6
            r5 = r10 & 63
            if (r5 != 0) goto L18
            long[] r10 = r7.m_ints
            long[] r8 = r8.m_ints
            r0 = 0
            add(r10, r6, r8, r0, r9)
            return
        L18:
            long[] r0 = r7.m_ints
            long[] r2 = r8.m_ints
            r3 = 0
            r1 = r6
            r4 = r9
            long r0 = addShiftedUp(r0, r1, r2, r3, r4, r5)
            r2 = 0
            int r8 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r8 == 0) goto L31
            long[] r8 = r7.m_ints
            int r9 = r9 + r6
            r2 = r8[r9]
            long r0 = r0 ^ r2
            r8[r9] = r0
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.addShiftedByBitsSafe(org.bouncycastle.math.ec.LongArray, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static long addShiftedUp(long[] r12, int r13, long[] r14, int r15, int r16, int r17) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = 64 - r17
            r1 = 0
            r3 = 0
            r4 = r16
        Lc:
            if (r3 < r4) goto Lf
            return r1
        Lf:
            int r5 = r15 + r3
            r5 = r14[r5]
            int r7 = r13 + r3
            r8 = r12[r7]
            long r10 = r5 << r17
            long r1 = r1 | r10
            long r1 = r1 ^ r8
            r12[r7] = r1
            long r1 = r5 >>> r0
            int r3 = r3 + 1
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.addShiftedUp(long[], int, long[], int, int, int):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static long addShiftedDown(long[] r10, int r11, long[] r12, int r13, int r14, int r15) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = 64 - r15
            r1 = 0
        L9:
            int r14 = r14 + (-1)
            if (r14 >= 0) goto Le
            return r1
        Le:
            int r3 = r13 + r14
            r3 = r12[r3]
            int r5 = r11 + r14
            r6 = r10[r5]
            long r8 = r3 >>> r15
            long r1 = r1 | r8
            long r1 = r1 ^ r6
            r10[r5] = r1
            long r1 = r3 << r0
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.addShiftedDown(long[], int, long[], int, int, int):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addShiftedByWords(org.bouncycastle.math.ec.LongArray r4, int r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.getUsedLength()
            if (r0 != 0) goto Lc
            return
        Lc:
            int r1 = r0 + r5
            long[] r2 = r3.m_ints
            int r2 = r2.length
            if (r1 <= r2) goto L19
            long[] r1 = r3.resizedInts(r1)
            r3.m_ints = r1
        L19:
            long[] r1 = r3.m_ints
            long[] r4 = r4.m_ints
            r2 = 0
            add(r1, r5, r4, r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.addShiftedByWords(org.bouncycastle.math.ec.LongArray, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void add(long[] r6, int r7, long[] r8, int r9, int r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            if (r0 < r10) goto L9
            return
        L9:
            int r1 = r7 + r0
            r2 = r6[r1]
            int r4 = r9 + r0
            r4 = r8[r4]
            long r2 = r2 ^ r4
            r6[r1] = r2
            int r0 = r0 + 1
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.add(long[], int, long[], int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void add(long[] r6, int r7, long[] r8, int r9, long[] r10, int r11, int r12) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            if (r0 < r12) goto L9
            return
        L9:
            int r1 = r11 + r0
            int r2 = r7 + r0
            r2 = r6[r2]
            int r4 = r9 + r0
            r4 = r8[r4]
            long r2 = r2 ^ r4
            r10[r1] = r2
            int r0 = r0 + 1
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.add(long[], int, long[], int, long[], int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void addBoth(long[] r8, int r9, long[] r10, int r11, long[] r12, int r13, int r14) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            if (r0 < r14) goto L9
            return
        L9:
            int r1 = r9 + r0
            r2 = r8[r1]
            int r4 = r11 + r0
            r4 = r10[r4]
            int r6 = r13 + r0
            r6 = r12[r6]
            long r4 = r4 ^ r6
            long r2 = r2 ^ r4
            r8[r1] = r2
            int r0 = r0 + 1
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.addBoth(long[], int, long[], int, long[], int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void distribute(long[] r6, int r7, int r8, int r9, int r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            if (r0 < r10) goto L9
            return
        L9:
            int r1 = r7 + r0
            r1 = r6[r1]
            int r3 = r8 + r0
            r4 = r6[r3]
            long r4 = r4 ^ r1
            r6[r3] = r4
            int r3 = r9 + r0
            r4 = r6[r3]
            long r1 = r1 ^ r4
            r6[r3] = r1
            int r0 = r0 + 1
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.distribute(long[], int, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getLength() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long[] r0 = r1.m_ints
            int r0 = r0.length
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.getLength():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void flipWord(long[] r4, int r5, int r6, long r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6 >>> 6
            int r5 = r5 + r0
            r6 = r6 & 63
            if (r6 != 0) goto L13
            r0 = r4[r5]
            long r6 = r0 ^ r7
            r4[r5] = r6
            goto L2b
        L13:
            r0 = r4[r5]
            long r2 = r7 << r6
            long r0 = r0 ^ r2
            r4[r5] = r0
            int r6 = 64 - r6
            long r6 = r7 >>> r6
            r0 = 0
            int r8 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r8 == 0) goto L2b
            int r5 = r5 + 1
            r0 = r4[r5]
            long r6 = r6 ^ r0
            r4[r5] = r6
        L2b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.flipWord(long[], int, int, long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean testBitZero() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long[] r0 = r5.m_ints
            int r1 = r0.length
            r2 = 0
            if (r1 <= 0) goto L18
            r3 = r0[r2]
            r0 = 1
            long r0 = r0 & r3
            r3 = 0
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 == 0) goto L18
            r0 = 1
            return r0
        L18:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.testBitZero():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean testBit(long[] r3, int r4, int r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5 >>> 6
            r5 = r5 & 63
            r1 = 1
            long r1 = r1 << r5
            int r4 = r4 + r0
            r4 = r3[r4]
            long r3 = r4 & r1
            r0 = 0
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 == 0) goto L19
            r3 = 1
            return r3
        L19:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.testBit(long[], int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void flipBit(long[] r5, int r6, int r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r7 >>> 6
            r7 = r7 & 63
            r1 = 1
            long r1 = r1 << r7
            int r6 = r6 + r0
            r3 = r5[r6]
            long r0 = r3 ^ r1
            r5[r6] = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.flipBit(long[], int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void multiplyWord(long r18, long[] r20, int r21, long[] r22, int r23) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r6 = r21
            r7 = r22
            r8 = r23
            r9 = 1
            long r0 = r18 & r9
            r11 = 0
            int r0 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r0 == 0) goto L1c
            r0 = 0
            r13 = r20
            add(r7, r8, r13, r0, r6)
            goto L1e
        L1c:
            r13 = r20
        L1e:
            r14 = 1
            r0 = r18
            r15 = r14
        L22:
            long r16 = r0 >>> r14
            int r0 = (r16 > r11 ? 1 : (r16 == r11 ? 0 : -1))
            if (r0 != 0) goto L29
            return
        L29:
            long r0 = r16 & r9
            int r0 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r0 == 0) goto L48
            r3 = 0
            r0 = r22
            r1 = r23
            r2 = r20
            r4 = r21
            r5 = r15
            long r0 = addShiftedUp(r0, r1, r2, r3, r4, r5)
            int r2 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r2 == 0) goto L48
            int r2 = r8 + r6
            r3 = r7[r2]
            long r0 = r0 ^ r3
            r7[r2] = r0
        L48:
            int r15 = r15 + 1
            r0 = r16
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.multiplyWord(long, long[], int, long[], int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.bouncycastle.math.ec.LongArray modMultiplyLD(org.bouncycastle.math.ec.LongArray r24, int r25, int[] r26) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.modMultiplyLD(org.bouncycastle.math.ec.LongArray, int, int[]):org.bouncycastle.math.ec.LongArray");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.bouncycastle.math.ec.LongArray modMultiply(org.bouncycastle.math.ec.LongArray r25, int r26, int[] r27) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.modMultiply(org.bouncycastle.math.ec.LongArray, int, int[]):org.bouncycastle.math.ec.LongArray");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.bouncycastle.math.ec.LongArray modMultiplyAlt(org.bouncycastle.math.ec.LongArray r23, int r24, int[] r25) {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.modMultiplyAlt(org.bouncycastle.math.ec.LongArray, int, int[]):org.bouncycastle.math.ec.LongArray");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static org.bouncycastle.math.ec.LongArray reduceResult(long[] r1, int r2, int r3, int r4, int[] r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r3 = reduceInPlace(r1, r2, r3, r4, r5)
            org.bouncycastle.math.ec.LongArray r4 = new org.bouncycastle.math.ec.LongArray
            r4.<init>(r1, r2, r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.reduceResult(long[], int, int, int, int[]):org.bouncycastle.math.ec.LongArray");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int reduceInPlace(long[] r14, int r15, int r16, int r17, int[] r18) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r6 = r14
            r7 = r15
            r0 = r16
            r8 = r17
            r9 = r18
            int r1 = r8 + 63
            int r10 = r1 >>> 6
            if (r0 >= r10) goto L14
            return r0
        L14:
            int r1 = r0 << 6
            int r2 = r8 << 1
            r3 = 1
            int r2 = r2 - r3
            int r2 = java.lang.Math.min(r1, r2)
            int r1 = r1 - r2
            r11 = r0
        L20:
            r0 = 64
            if (r1 >= r0) goto L73
            int r4 = r9.length
            int r5 = r4 + (-1)
            r5 = r9[r5]
            if (r4 <= r3) goto L30
            int r4 = r4 + (-2)
            r4 = r9[r4]
            goto L31
        L30:
            r4 = 0
        L31:
            int r5 = r5 + r0
            int r12 = java.lang.Math.max(r8, r5)
            int r0 = r2 - r12
            int r4 = r8 - r4
            int r0 = java.lang.Math.min(r0, r4)
            int r1 = r1 + r0
            int r0 = r1 >> 6
            if (r0 <= r3) goto L5e
            int r13 = r11 - r0
            r0 = r14
            r1 = r15
            r2 = r11
            r3 = r13
            r4 = r17
            r5 = r18
            reduceVectorWise(r0, r1, r2, r3, r4, r5)
        L50:
            if (r11 > r13) goto L55
            int r2 = r13 << 6
            goto L5e
        L55:
            int r11 = r11 + (-1)
            int r0 = r7 + r11
            r1 = 0
            r6[r0] = r1
            goto L50
        L5e:
            if (r2 <= r12) goto L6c
            r0 = r14
            r1 = r15
            r2 = r11
            r3 = r12
            r4 = r17
            r5 = r18
            reduceWordWise(r0, r1, r2, r3, r4, r5)
            goto L6d
        L6c:
            r12 = r2
        L6d:
            if (r12 <= r8) goto L72
            reduceBitWise(r14, r15, r12, r8, r9)
        L72:
            return r10
        L73:
            int r11 = r11 + (-1)
            int r1 = r1 + (-64)
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.reduceInPlace(long[], int, int, int, int[]):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void reduceBitWise(long[] r1, int r2, int r3, int r4, int[] r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r3 = r3 + (-1)
            if (r3 >= r4) goto La
            return
        La:
            boolean r0 = testBit(r1, r2, r3)
            if (r0 == 0) goto L5
            reduceBit(r1, r2, r3, r4, r5)
            goto L5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.reduceBitWise(long[], int, int, int, int[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void reduceBit(long[] r1, int r2, int r3, int r4, int[] r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            flipBit(r1, r2, r3)
            int r3 = r3 - r4
            int r4 = r5.length
        La:
            int r4 = r4 + (-1)
            if (r4 >= 0) goto L12
            flipBit(r1, r2, r3)
            return
        L12:
            r0 = r5[r4]
            int r0 = r0 + r3
            flipBit(r1, r2, r0)
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.reduceBit(long[], int, int, int, int[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void reduceWordWise(long[] r9, int r10, int r11, int r12, int r13, int[] r14) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r7 = r12 >>> 6
            r0 = r11
        L8:
            int r8 = r0 + (-1)
            r0 = 0
            if (r8 > r7) goto L29
            r2 = r12 & 63
            int r3 = r10 + r7
            r4 = r9[r3]
            long r6 = r4 >>> r2
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 == 0) goto L28
            long r0 = r6 << r2
            long r0 = r0 ^ r4
            r9[r3] = r0
            r0 = r9
            r1 = r10
            r2 = r12
            r3 = r6
            r5 = r13
            r6 = r14
            reduceWord(r0, r1, r2, r3, r5, r6)
        L28:
            return
        L29:
            int r2 = r10 + r8
            r3 = r9[r2]
            int r5 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r5 == 0) goto L3c
            r9[r2] = r0
            int r2 = r8 << 6
            r0 = r9
            r1 = r10
            r5 = r13
            r6 = r14
            reduceWord(r0, r1, r2, r3, r5, r6)
        L3c:
            r0 = r8
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.reduceWordWise(long[], int, int, int, int, int[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void reduceWord(long[] r1, int r2, int r3, long r4, int r6, int[] r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r3 = r3 - r6
            int r6 = r7.length
        L7:
            int r6 = r6 + (-1)
            if (r6 >= 0) goto Lf
            flipWord(r1, r2, r3, r4)
            return
        Lf:
            r0 = r7[r6]
            int r0 = r0 + r3
            flipWord(r1, r2, r0, r4)
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.reduceWord(long[], int, int, long, int, int[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void reduceVectorWise(long[] r8, int r9, int r10, int r11, int r12, int[] r13) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r11 << 6
            int r6 = r0 - r12
            int r0 = r13.length
        La:
            int r7 = r0 + (-1)
            if (r7 >= 0) goto L1a
            int r3 = r9 + r11
            int r4 = r10 - r11
            r0 = r8
            r1 = r9
            r2 = r8
            r5 = r6
            flipVector(r0, r1, r2, r3, r4, r5)
            return
        L1a:
            int r3 = r9 + r11
            int r4 = r10 - r11
            r0 = r13[r7]
            int r5 = r6 + r0
            r0 = r8
            r1 = r9
            r2 = r8
            flipVector(r0, r1, r2, r3, r4, r5)
            r0 = r7
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.reduceVectorWise(long[], int, int, int, int, int[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void flipVector(long[] r6, int r7, long[] r8, int r9, int r10, int r11) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r11 >>> 6
            int r7 = r7 + r0
            r11 = r11 & 63
            if (r11 != 0) goto L10
            add(r6, r7, r8, r9, r10)
            goto L21
        L10:
            int r1 = r7 + 1
            int r5 = 64 - r11
            r0 = r6
            r2 = r8
            r3 = r9
            r4 = r10
            long r8 = addShiftedDown(r0, r1, r2, r3, r4, r5)
            r10 = r6[r7]
            long r8 = r8 ^ r10
            r6[r7] = r8
        L21:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.flipVector(long[], int, long[], int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.bouncycastle.math.ec.LongArray modSquare(int r10, int[] r11) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r9.getUsedLength()
            if (r0 != 0) goto Lc
            return r9
        Lc:
            int r0 = r0 << 1
            long[] r1 = new long[r0]
            r2 = 0
            r3 = r2
        L12:
            if (r3 < r0) goto L1e
            org.bouncycastle.math.ec.LongArray r3 = new org.bouncycastle.math.ec.LongArray
            int r10 = reduceInPlace(r1, r2, r0, r10, r11)
            r3.<init>(r1, r2, r10)
            return r3
        L1e:
            long[] r4 = r9.m_ints
            int r5 = r3 >>> 1
            r5 = r4[r5]
            int r4 = r3 + 1
            int r7 = (int) r5
            long r7 = interleave2_32to64(r7)
            r1[r3] = r7
            int r3 = r3 + 2
            r7 = 32
            long r5 = r5 >>> r7
            int r5 = (int) r5
            long r5 = interleave2_32to64(r5)
            r1[r4] = r5
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.modSquare(int, int[]):org.bouncycastle.math.ec.LongArray");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void interleave(long[] r6, int r7, long[] r8, int r9, int r10, int r11) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 3
            if (r11 == r0) goto L25
            r0 = 5
            if (r11 == r0) goto L21
            r0 = 7
            if (r11 == r0) goto L1d
            byte[] r0 = org.bouncycastle.math.ec.LongArray.bitLengths
            r11 = r0[r11]
            int r5 = r11 + (-1)
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            interleave2_n(r0, r1, r2, r3, r4, r5)
            goto L28
        L1d:
            interleave7(r6, r7, r8, r9, r10)
            goto L28
        L21:
            interleave5(r6, r7, r8, r9, r10)
            goto L28
        L25:
            interleave3(r6, r7, r8, r9, r10)
        L28:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.interleave(long[], int, long[], int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void interleave3(long[] r4, int r5, long[] r6, int r7, int r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            if (r0 < r8) goto L9
            return
        L9:
            int r1 = r7 + r0
            int r2 = r5 + r0
            r2 = r4[r2]
            long r2 = interleave3(r2)
            r6[r1] = r2
            int r0 = r0 + 1
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.interleave3(long[], int, long[], int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static long interleave3(long r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = -9223372036854775808
            long r0 = r0 & r6
            int r2 = (int) r6
            r3 = 2097151(0x1fffff, float:2.938734E-39)
            r2 = r2 & r3
            long r4 = interleave3_21to63(r2)
            long r0 = r0 | r4
            r2 = 21
            long r4 = r6 >>> r2
            int r2 = (int) r4
            r2 = r2 & r3
            long r4 = interleave3_21to63(r2)
            r2 = 1
            long r4 = r4 << r2
            long r0 = r0 | r4
            r2 = 42
            long r6 = r6 >>> r2
            int r6 = (int) r6
            r6 = r6 & r3
            long r6 = interleave3_21to63(r6)
            r2 = 2
            long r6 = r6 << r2
            long r6 = r6 | r0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.interleave3(long):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static long interleave3_21to63(int r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = org.bouncycastle.math.ec.LongArray.INTERLEAVE3_TABLE
            r1 = r9 & 127(0x7f, float:1.78E-43)
            r1 = r0[r1]
            int r2 = r9 >>> 7
            r2 = r2 & 127(0x7f, float:1.78E-43)
            r2 = r0[r2]
            int r9 = r9 >>> 14
            r9 = r0[r9]
            long r3 = (long) r9
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r5
            r9 = 42
            long r3 = r3 << r9
            long r7 = (long) r2
            long r7 = r7 & r5
            r9 = 21
            long r7 = r7 << r9
            long r2 = r3 | r7
            long r0 = (long) r1
            long r0 = r0 & r5
            long r0 = r0 | r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.interleave3_21to63(int):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void interleave5(long[] r4, int r5, long[] r6, int r7, int r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            if (r0 < r8) goto L9
            return
        L9:
            int r1 = r7 + r0
            int r2 = r5 + r0
            r2 = r4[r2]
            long r2 = interleave5(r2)
            r6[r1] = r2
            int r0 = r0 + 1
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.interleave5(long[], int, long[], int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static long interleave5(long r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = (int) r5
            r0 = r0 & 8191(0x1fff, float:1.1478E-41)
            long r0 = interleave3_13to65(r0)
            r2 = 13
            long r2 = r5 >>> r2
            int r2 = (int) r2
            r2 = r2 & 8191(0x1fff, float:1.1478E-41)
            long r2 = interleave3_13to65(r2)
            r4 = 1
            long r2 = r2 << r4
            long r0 = r0 | r2
            r2 = 26
            long r2 = r5 >>> r2
            int r2 = (int) r2
            r2 = r2 & 8191(0x1fff, float:1.1478E-41)
            long r2 = interleave3_13to65(r2)
            r4 = 2
            long r2 = r2 << r4
            long r0 = r0 | r2
            r2 = 39
            long r2 = r5 >>> r2
            int r2 = (int) r2
            r2 = r2 & 8191(0x1fff, float:1.1478E-41)
            long r2 = interleave3_13to65(r2)
            r4 = 3
            long r2 = r2 << r4
            long r0 = r0 | r2
            r2 = 52
            long r5 = r5 >>> r2
            int r5 = (int) r5
            r5 = r5 & 8191(0x1fff, float:1.1478E-41)
            long r5 = interleave3_13to65(r5)
            r2 = 4
            long r5 = r5 << r2
            long r5 = r5 | r0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.interleave5(long):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static long interleave3_13to65(int r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = org.bouncycastle.math.ec.LongArray.INTERLEAVE5_TABLE
            r1 = r6 & 127(0x7f, float:1.78E-43)
            r1 = r0[r1]
            int r6 = r6 >>> 7
            r6 = r0[r6]
            long r2 = (long) r6
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            r6 = 35
            long r2 = r2 << r6
            long r0 = (long) r1
            long r0 = r0 & r4
            long r0 = r0 | r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.interleave3_13to65(int):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void interleave7(long[] r4, int r5, long[] r6, int r7, int r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            if (r0 < r8) goto L9
            return
        L9:
            int r1 = r7 + r0
            int r2 = r5 + r0
            r2 = r4[r2]
            long r2 = interleave7(r2)
            r6[r1] = r2
            int r0 = r0 + 1
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.interleave7(long[], int, long[], int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static long interleave7(long r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = -9223372036854775808
            long r0 = r0 & r6
            long[] r2 = org.bouncycastle.math.ec.LongArray.INTERLEAVE7_TABLE
            int r3 = (int) r6
            r3 = r3 & 511(0x1ff, float:7.16E-43)
            r3 = r2[r3]
            long r0 = r0 | r3
            r3 = 9
            long r3 = r6 >>> r3
            int r3 = (int) r3
            r3 = r3 & 511(0x1ff, float:7.16E-43)
            r3 = r2[r3]
            r5 = 1
            long r3 = r3 << r5
            long r0 = r0 | r3
            r3 = 18
            long r3 = r6 >>> r3
            int r3 = (int) r3
            r3 = r3 & 511(0x1ff, float:7.16E-43)
            r3 = r2[r3]
            r5 = 2
            long r3 = r3 << r5
            long r0 = r0 | r3
            r3 = 27
            long r3 = r6 >>> r3
            int r3 = (int) r3
            r3 = r3 & 511(0x1ff, float:7.16E-43)
            r3 = r2[r3]
            r5 = 3
            long r3 = r3 << r5
            long r0 = r0 | r3
            r3 = 36
            long r3 = r6 >>> r3
            int r3 = (int) r3
            r3 = r3 & 511(0x1ff, float:7.16E-43)
            r3 = r2[r3]
            r5 = 4
            long r3 = r3 << r5
            long r0 = r0 | r3
            r3 = 45
            long r3 = r6 >>> r3
            int r3 = (int) r3
            r3 = r3 & 511(0x1ff, float:7.16E-43)
            r3 = r2[r3]
            r5 = 5
            long r3 = r3 << r5
            long r0 = r0 | r3
            r3 = 54
            long r6 = r6 >>> r3
            int r6 = (int) r6
            r6 = r6 & 511(0x1ff, float:7.16E-43)
            r6 = r2[r6]
            r2 = 6
            long r6 = r6 << r2
            long r6 = r6 | r0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.interleave7(long):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void interleave2_n(long[] r4, int r5, long[] r6, int r7, int r8, int r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            if (r0 < r8) goto L9
            return
        L9:
            int r1 = r7 + r0
            int r2 = r5 + r0
            r2 = r4[r2]
            long r2 = interleave2_n(r2, r9)
            r6[r1] = r2
            int r0 = r0 + 1
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.interleave2_n(long[], int, long[], int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static long interleave2_n(long r8, int r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 32
            r1 = 1
            if (r10 > r1) goto L1a
            if (r10 <= 0) goto L19
            int r10 = (int) r8
            long r2 = interleave2_32to64(r10)
            long r8 = r8 >>> r0
            int r8 = (int) r8
            long r8 = interleave2_32to64(r8)
            long r8 = r8 << r1
            long r8 = r8 | r2
        L19:
            return r8
        L1a:
            int r10 = r10 + (-2)
            int r2 = (int) r8
            r3 = 65535(0xffff, float:9.1834E-41)
            r2 = r2 & r3
            long r4 = interleave4_16to64(r2)
            r2 = 16
            long r6 = r8 >>> r2
            int r2 = (int) r6
            r2 = r2 & r3
            long r6 = interleave4_16to64(r2)
            long r1 = r6 << r1
            long r1 = r1 | r4
            long r4 = r8 >>> r0
            int r0 = (int) r4
            r0 = r0 & r3
            long r4 = interleave4_16to64(r0)
            r0 = 2
            long r4 = r4 << r0
            long r0 = r1 | r4
            r2 = 48
            long r8 = r8 >>> r2
            int r8 = (int) r8
            r8 = r8 & r3
            long r8 = interleave4_16to64(r8)
            r2 = 3
            long r8 = r8 << r2
            long r8 = r8 | r0
            goto L5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.interleave2_n(long, int):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static long interleave4_16to64(int r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = org.bouncycastle.math.ec.LongArray.INTERLEAVE4_TABLE
            r1 = r6 & 255(0xff, float:3.57E-43)
            r1 = r0[r1]
            int r6 = r6 >>> 8
            r6 = r0[r6]
            long r2 = (long) r6
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            r6 = 32
            long r2 = r2 << r6
            long r0 = (long) r1
            long r0 = r0 & r4
            long r0 = r0 | r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.interleave4_16to64(int):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static long interleave2_32to64(int r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = org.bouncycastle.math.ec.LongArray.INTERLEAVE2_TABLE
            r1 = r6 & 255(0xff, float:3.57E-43)
            r1 = r0[r1]
            int r2 = r6 >>> 8
            r2 = r2 & 255(0xff, float:3.57E-43)
            r2 = r0[r2]
            int r2 = r2 << 16
            r1 = r1 | r2
            int r2 = r6 >>> 16
            r2 = r2 & 255(0xff, float:3.57E-43)
            r2 = r0[r2]
            int r6 = r6 >>> 24
            r6 = r0[r6]
            int r6 = r6 << 16
            r6 = r6 | r2
            long r2 = (long) r6
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            r6 = 32
            long r2 = r2 << r6
            long r0 = (long) r1
            long r0 = r0 & r4
            long r0 = r0 | r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.interleave2_32to64(int):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.bouncycastle.math.ec.LongArray modInverse(int r12, int[] r13) {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r11.degree()
            r1 = 1
            if (r0 != r1) goto Ld
            return r11
        Ld:
            java.lang.Object r2 = r11.clone()
            org.bouncycastle.math.ec.LongArray r2 = (org.bouncycastle.math.ec.LongArray) r2
            int r3 = r12 + 63
            int r3 = r3 >>> 6
            org.bouncycastle.math.ec.LongArray r4 = new org.bouncycastle.math.ec.LongArray
            r4.<init>(r3)
            long[] r5 = r4.m_ints
            r6 = 0
            reduceBit(r5, r6, r12, r12, r13)
            org.bouncycastle.math.ec.LongArray r13 = new org.bouncycastle.math.ec.LongArray
            r13.<init>(r3)
            long[] r5 = r13.m_ints
            r7 = 1
            r5[r6] = r7
            org.bouncycastle.math.ec.LongArray r5 = new org.bouncycastle.math.ec.LongArray
            r5.<init>(r3)
            r3 = 2
            int[] r7 = new int[r3]
            r7[r6] = r0
            int r12 = r12 + r1
            r7[r1] = r12
            org.bouncycastle.math.ec.LongArray[] r0 = new org.bouncycastle.math.ec.LongArray[]{r2, r4}
            int[] r2 = new int[r3]
            r2[r6] = r1
            org.bouncycastle.math.ec.LongArray[] r13 = new org.bouncycastle.math.ec.LongArray[]{r13, r5}
            r3 = r2[r1]
            r4 = r7[r6]
            int r4 = r12 - r4
        L4c:
            if (r4 >= 0) goto L5c
            int r4 = -r4
            r7[r1] = r12
            r2[r1] = r3
            int r12 = 1 - r1
            r1 = r7[r12]
            r3 = r2[r12]
            r10 = r1
            r1 = r12
            r12 = r10
        L5c:
            r5 = r0[r1]
            int r6 = 1 - r1
            r8 = r0[r6]
            r9 = r7[r6]
            r5.addShiftedByBitsSafe(r8, r9, r4)
            r5 = r0[r1]
            int r5 = r5.degreeFrom(r12)
            if (r5 != 0) goto L72
            r12 = r13[r6]
            return r12
        L72:
            r8 = r2[r6]
            r9 = r13[r1]
            r6 = r13[r6]
            r9.addShiftedByBitsSafe(r6, r8, r4)
            int r8 = r8 + r4
            if (r8 <= r3) goto L80
            r3 = r8
            goto L88
        L80:
            if (r8 != r3) goto L88
            r6 = r13[r1]
            int r3 = r6.degreeFrom(r3)
        L88:
            int r12 = r5 - r12
            int r4 = r4 + r12
            r12 = r5
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.modInverse(int, int[]):org.bouncycastle.math.ec.LongArray");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean equals(java.lang.Object r9) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r9 instanceof org.bouncycastle.math.ec.LongArray
            r1 = 0
            if (r0 != 0) goto Lb
            return r1
        Lb:
            org.bouncycastle.math.ec.LongArray r9 = (org.bouncycastle.math.ec.LongArray) r9
            int r0 = r8.getUsedLength()
            int r2 = r9.getUsedLength()
            if (r2 == r0) goto L18
            return r1
        L18:
            r2 = r1
        L19:
            if (r2 < r0) goto L1d
            r9 = 1
            return r9
        L1d:
            long[] r3 = r8.m_ints
            r4 = r3[r2]
            long[] r3 = r9.m_ints
            r6 = r3[r2]
            int r3 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r3 == 0) goto L2a
            return r1
        L2a:
            int r2 = r2 + 1
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.equals(java.lang.Object):boolean");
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
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.getUsedLength()
            r1 = 1
            r2 = 0
        Lb:
            if (r2 < r0) goto Le
            return r1
        Le:
            long[] r3 = r6.m_ints
            r4 = r3[r2]
            int r1 = r1 * 31
            int r3 = (int) r4
            r1 = r1 ^ r3
            int r1 = r1 * 31
            r3 = 32
            long r3 = r4 >>> r3
            int r3 = (int) r3
            r1 = r1 ^ r3
            int r2 = r2 + 1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.hashCode():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.Object clone() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.LongArray r0 = new org.bouncycastle.math.ec.LongArray
            long[] r1 = r2.m_ints
            long[] r1 = org.bouncycastle.util.Arrays.clone(r1)
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.clone():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String toString() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.getUsedLength()
            if (r0 != 0) goto Le
            java.lang.String r0 = "0"
            return r0
        Le:
            java.lang.StringBuffer r1 = new java.lang.StringBuffer
            long[] r2 = r5.m_ints
            int r0 = r0 + (-1)
            r3 = r2[r0]
            java.lang.String r2 = java.lang.Long.toBinaryString(r3)
            r1.<init>(r2)
        L1d:
            int r0 = r0 + (-1)
            if (r0 >= 0) goto L26
            java.lang.String r0 = r1.toString()
            return r0
        L26:
            long[] r2 = r5.m_ints
            r3 = r2[r0]
            java.lang.String r2 = java.lang.Long.toBinaryString(r3)
            int r3 = r2.length()
            r4 = 64
            if (r3 >= r4) goto L3f
            java.lang.String r4 = "0000000000000000000000000000000000000000000000000000000000000000"
            java.lang.String r3 = r4.substring(r3)
            r1.append(r3)
        L3f:
            r1.append(r2)
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.LongArray.toString():java.lang.String");
    }
}
