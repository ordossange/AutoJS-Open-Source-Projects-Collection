package org.apache.commons.lang3.math;

/* JADX INFO: loaded from: classes2.dex */
public final class Fraction extends Number implements Comparable<Fraction> {
    public static final Fraction FOUR_FIFTHS;
    public static final Fraction ONE;
    public static final Fraction ONE_FIFTH;
    public static final Fraction ONE_HALF;
    public static final Fraction ONE_QUARTER;
    public static final Fraction ONE_THIRD;
    public static final Fraction THREE_FIFTHS;
    public static final Fraction THREE_QUARTERS;
    public static final Fraction TWO_FIFTHS;
    public static final Fraction TWO_QUARTERS;
    public static final Fraction TWO_THIRDS;
    public static final Fraction ZERO;
    private static final long serialVersionUID = 65382027393090L;
    private final int denominator;
    private transient int hashCode;
    private final int numerator;
    private transient String toProperString;
    private transient String toString;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(org.apache.commons.lang3.math.Fraction r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.apache.commons.lang3.math.Fraction r2 = (org.apache.commons.lang3.math.Fraction) r2
            int r2 = r1.compareTo2(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.compareTo(java.lang.Object):int");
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
            org.apache.commons.lang3.math.Fraction r0 = new org.apache.commons.lang3.math.Fraction
            r1 = 0
            r2 = 1
            r0.<init>(r1, r2)
            org.apache.commons.lang3.math.Fraction.ZERO = r0
            org.apache.commons.lang3.math.Fraction r0 = new org.apache.commons.lang3.math.Fraction
            r0.<init>(r2, r2)
            org.apache.commons.lang3.math.Fraction.ONE = r0
            org.apache.commons.lang3.math.Fraction r0 = new org.apache.commons.lang3.math.Fraction
            r1 = 2
            r0.<init>(r2, r1)
            org.apache.commons.lang3.math.Fraction.ONE_HALF = r0
            org.apache.commons.lang3.math.Fraction r0 = new org.apache.commons.lang3.math.Fraction
            r3 = 3
            r0.<init>(r2, r3)
            org.apache.commons.lang3.math.Fraction.ONE_THIRD = r0
            org.apache.commons.lang3.math.Fraction r0 = new org.apache.commons.lang3.math.Fraction
            r0.<init>(r1, r3)
            org.apache.commons.lang3.math.Fraction.TWO_THIRDS = r0
            org.apache.commons.lang3.math.Fraction r0 = new org.apache.commons.lang3.math.Fraction
            r4 = 4
            r0.<init>(r2, r4)
            org.apache.commons.lang3.math.Fraction.ONE_QUARTER = r0
            org.apache.commons.lang3.math.Fraction r0 = new org.apache.commons.lang3.math.Fraction
            r0.<init>(r1, r4)
            org.apache.commons.lang3.math.Fraction.TWO_QUARTERS = r0
            org.apache.commons.lang3.math.Fraction r0 = new org.apache.commons.lang3.math.Fraction
            r0.<init>(r3, r4)
            org.apache.commons.lang3.math.Fraction.THREE_QUARTERS = r0
            org.apache.commons.lang3.math.Fraction r0 = new org.apache.commons.lang3.math.Fraction
            r5 = 5
            r0.<init>(r2, r5)
            org.apache.commons.lang3.math.Fraction.ONE_FIFTH = r0
            org.apache.commons.lang3.math.Fraction r0 = new org.apache.commons.lang3.math.Fraction
            r0.<init>(r1, r5)
            org.apache.commons.lang3.math.Fraction.TWO_FIFTHS = r0
            org.apache.commons.lang3.math.Fraction r0 = new org.apache.commons.lang3.math.Fraction
            r0.<init>(r3, r5)
            org.apache.commons.lang3.math.Fraction.THREE_FIFTHS = r0
            org.apache.commons.lang3.math.Fraction r0 = new org.apache.commons.lang3.math.Fraction
            r0.<init>(r4, r5)
            org.apache.commons.lang3.math.Fraction.FOUR_FIFTHS = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private Fraction(int r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = 0
            r1.hashCode = r0
            r0 = 0
            r1.toString = r0
            r1.toProperString = r0
            r1.numerator = r2
            r1.denominator = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.<init>(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static org.apache.commons.lang3.math.Fraction getFraction(int r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto L20
            if (r2 >= 0) goto L1a
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 == r0) goto L12
            if (r2 == r0) goto L12
            int r1 = -r1
            int r2 = -r2
            goto L1a
        L12:
            java.lang.ArithmeticException r1 = new java.lang.ArithmeticException
            java.lang.String r2 = "overflow: can't negate"
            r1.<init>(r2)
            throw r1
        L1a:
            org.apache.commons.lang3.math.Fraction r0 = new org.apache.commons.lang3.math.Fraction
            r0.<init>(r1, r2)
            return r0
        L20:
            java.lang.ArithmeticException r1 = new java.lang.ArithmeticException
            java.lang.String r2 = "The denominator must not be zero"
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.getFraction(int, int):org.apache.commons.lang3.math.Fraction");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static org.apache.commons.lang3.math.Fraction getFraction(int r4, int r5, int r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r6 == 0) goto L45
            if (r6 < 0) goto L3d
            if (r5 < 0) goto L35
            if (r4 >= 0) goto L13
            long r0 = (long) r4
            long r2 = (long) r6
            long r0 = r0 * r2
            long r4 = (long) r5
            long r0 = r0 - r4
            goto L18
        L13:
            long r0 = (long) r4
            long r2 = (long) r6
            long r0 = r0 * r2
            long r4 = (long) r5
            long r0 = r0 + r4
        L18:
            r4 = -2147483648(0xffffffff80000000, double:NaN)
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 < 0) goto L2d
            r4 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 > 0) goto L2d
            org.apache.commons.lang3.math.Fraction r4 = new org.apache.commons.lang3.math.Fraction
            int r5 = (int) r0
            r4.<init>(r5, r6)
            return r4
        L2d:
            java.lang.ArithmeticException r4 = new java.lang.ArithmeticException
            java.lang.String r5 = "Numerator too large to represent as an Integer."
            r4.<init>(r5)
            throw r4
        L35:
            java.lang.ArithmeticException r4 = new java.lang.ArithmeticException
            java.lang.String r5 = "The numerator must not be negative"
            r4.<init>(r5)
            throw r4
        L3d:
            java.lang.ArithmeticException r4 = new java.lang.ArithmeticException
            java.lang.String r5 = "The denominator must not be negative"
            r4.<init>(r5)
            throw r4
        L45:
            java.lang.ArithmeticException r4 = new java.lang.ArithmeticException
            java.lang.String r5 = "The denominator must not be zero"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.getFraction(int, int, int):org.apache.commons.lang3.math.Fraction");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static org.apache.commons.lang3.math.Fraction getReducedFraction(int r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L35
            if (r2 != 0) goto Lc
            org.apache.commons.lang3.math.Fraction r2 = org.apache.commons.lang3.math.Fraction.ZERO
            return r2
        Lc:
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r3 != r0) goto L18
            r1 = r2 & 1
            if (r1 != 0) goto L18
            int r2 = r2 / 2
            int r3 = r3 / 2
        L18:
            if (r3 >= 0) goto L29
            if (r2 == r0) goto L21
            if (r3 == r0) goto L21
            int r2 = -r2
            int r3 = -r3
            goto L29
        L21:
            java.lang.ArithmeticException r2 = new java.lang.ArithmeticException
            java.lang.String r3 = "overflow: can't negate"
            r2.<init>(r3)
            throw r2
        L29:
            int r0 = greatestCommonDivisor(r2, r3)
            int r2 = r2 / r0
            int r3 = r3 / r0
            org.apache.commons.lang3.math.Fraction r0 = new org.apache.commons.lang3.math.Fraction
            r0.<init>(r2, r3)
            return r0
        L35:
            java.lang.ArithmeticException r2 = new java.lang.ArithmeticException
            java.lang.String r3 = "The denominator must not be zero"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.getReducedFraction(int, int):org.apache.commons.lang3.math.Fraction");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static org.apache.commons.lang3.math.Fraction getFraction(double r21) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            int r0 = (r21 > r0 ? 1 : (r21 == r0 ? 0 : -1))
            if (r0 >= 0) goto Ld
            r0 = -1
            goto Le
        Ld:
            r0 = 1
        Le:
            double r2 = java.lang.Math.abs(r21)
            r4 = 4746794007244308480(0x41dfffffffc00000, double:2.147483647E9)
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 > 0) goto L89
            boolean r4 = java.lang.Double.isNaN(r2)
            if (r4 != 0) goto L89
            int r4 = (int) r2
            double r5 = (double) r4
            double r2 = r2 - r5
            int r5 = (int) r2
            double r6 = (double) r5
            double r6 = r2 - r6
            r8 = 0
            r9 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r11 = 9218868437227405311(0x7fefffffffffffff, double:1.7976931348623157E308)
            r21 = r2
            r13 = r11
            r15 = 1
            r16 = 1
            r11 = r9
            r9 = r8
            r10 = r9
            r8 = 1
        L3a:
            double r1 = r11 / r6
            int r1 = (int) r1
            double r2 = (double) r1
            double r2 = r2 * r6
            double r2 = r11 - r2
            int r11 = r5 * r8
            int r11 = r11 + r9
            int r5 = r5 * r10
            int r5 = r5 + r15
            r9 = r1
            r17 = r2
            double r1 = (double) r11
            r19 = r6
            double r6 = (double) r5
            double r1 = r1 / r6
            r6 = r21
            double r2 = r6 - r1
            double r1 = java.lang.Math.abs(r2)
            r3 = 1
            int r12 = r16 + 1
            int r13 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1))
            r14 = 25
            if (r13 <= 0) goto L77
            r13 = 10000(0x2710, float:1.4013E-41)
            if (r5 > r13) goto L77
            if (r5 <= 0) goto L77
            if (r12 < r14) goto L68
            goto L77
        L68:
            r13 = r1
            r21 = r6
            r15 = r10
            r16 = r12
            r6 = r17
            r10 = r5
            r5 = r9
            r9 = r8
            r8 = r11
            r11 = r19
            goto L3a
        L77:
            if (r12 == r14) goto L81
            int r4 = r4 * r10
            int r8 = r8 + r4
            int r8 = r8 * r0
            org.apache.commons.lang3.math.Fraction r0 = getReducedFraction(r8, r10)
            return r0
        L81:
            java.lang.ArithmeticException r0 = new java.lang.ArithmeticException
            java.lang.String r1 = "Unable to convert double to fraction"
            r0.<init>(r1)
            throw r0
        L89:
            java.lang.ArithmeticException r0 = new java.lang.ArithmeticException
            java.lang.String r1 = "The value must not be greater than Integer.MAX_VALUE or NaN"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.getFraction(double):org.apache.commons.lang3.math.Fraction");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static org.apache.commons.lang3.math.Fraction getFraction(java.lang.String r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r2 = "The string must not be null"
            org.apache.commons.lang3.Validate.notNull(r5, r2, r1)
            r1 = 46
            int r1 = r5.indexOf(r1)
            if (r1 < 0) goto L1e
            double r0 = java.lang.Double.parseDouble(r5)
            org.apache.commons.lang3.math.Fraction r5 = getFraction(r0)
            return r5
        L1e:
            r1 = 32
            int r1 = r5.indexOf(r1)
            r2 = 47
            r3 = 1
            if (r1 <= 0) goto L5a
            java.lang.String r4 = r5.substring(r0, r1)
            int r4 = java.lang.Integer.parseInt(r4)
            int r1 = r1 + r3
            java.lang.String r5 = r5.substring(r1)
            int r1 = r5.indexOf(r2)
            if (r1 < 0) goto L52
            java.lang.String r0 = r5.substring(r0, r1)
            int r0 = java.lang.Integer.parseInt(r0)
            int r1 = r1 + r3
            java.lang.String r5 = r5.substring(r1)
            int r5 = java.lang.Integer.parseInt(r5)
            org.apache.commons.lang3.math.Fraction r5 = getFraction(r4, r0, r5)
            return r5
        L52:
            java.lang.NumberFormatException r5 = new java.lang.NumberFormatException
            java.lang.String r0 = "The fraction could not be parsed as the format X Y/Z"
            r5.<init>(r0)
            throw r5
        L5a:
            int r1 = r5.indexOf(r2)
            if (r1 >= 0) goto L69
            int r5 = java.lang.Integer.parseInt(r5)
            org.apache.commons.lang3.math.Fraction r5 = getFraction(r5, r3)
            return r5
        L69:
            java.lang.String r0 = r5.substring(r0, r1)
            int r0 = java.lang.Integer.parseInt(r0)
            int r1 = r1 + r3
            java.lang.String r5 = r5.substring(r1)
            int r5 = java.lang.Integer.parseInt(r5)
            org.apache.commons.lang3.math.Fraction r5 = getFraction(r0, r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.getFraction(java.lang.String):org.apache.commons.lang3.math.Fraction");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getNumerator() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.numerator
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.getNumerator():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getDenominator() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.denominator
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.getDenominator():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getProperNumerator() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.numerator
            int r1 = r2.denominator
            int r0 = r0 % r1
            int r0 = java.lang.Math.abs(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.getProperNumerator():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getProperWhole() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.numerator
            int r1 = r2.denominator
            int r0 = r0 / r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.getProperWhole():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.lang.Number
    public int intValue() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.numerator
            int r1 = r2.denominator
            int r0 = r0 / r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.intValue():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.lang.Number
    public long longValue() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.numerator
            long r0 = (long) r0
            int r2 = r4.denominator
            long r2 = (long) r2
            long r0 = r0 / r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.longValue():long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.lang.Number
    public float floatValue() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.numerator
            float r0 = (float) r0
            int r1 = r2.denominator
            float r1 = (float) r1
            float r0 = r0 / r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.floatValue():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.lang.Number
    public double doubleValue() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.numerator
            double r0 = (double) r0
            int r2 = r4.denominator
            double r2 = (double) r2
            double r0 = r0 / r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.doubleValue():double");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.math.Fraction reduce() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.numerator
            if (r0 != 0) goto L13
            org.apache.commons.lang3.math.Fraction r0 = org.apache.commons.lang3.math.Fraction.ZERO
            boolean r1 = r3.equals(r0)
            if (r1 == 0) goto L12
            r0 = r3
        L12:
            return r0
        L13:
            int r0 = java.lang.Math.abs(r0)
            int r1 = r3.denominator
            int r0 = greatestCommonDivisor(r0, r1)
            r1 = 1
            if (r0 != r1) goto L21
            return r3
        L21:
            int r1 = r3.numerator
            int r1 = r1 / r0
            int r2 = r3.denominator
            int r2 = r2 / r0
            org.apache.commons.lang3.math.Fraction r0 = getFraction(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.reduce():org.apache.commons.lang3.math.Fraction");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.math.Fraction invert() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.numerator
            if (r0 == 0) goto L29
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 == r1) goto L21
            if (r0 >= 0) goto L19
            org.apache.commons.lang3.math.Fraction r1 = new org.apache.commons.lang3.math.Fraction
            int r2 = r3.denominator
            int r2 = -r2
            int r0 = -r0
            r1.<init>(r2, r0)
            return r1
        L19:
            org.apache.commons.lang3.math.Fraction r1 = new org.apache.commons.lang3.math.Fraction
            int r2 = r3.denominator
            r1.<init>(r2, r0)
            return r1
        L21:
            java.lang.ArithmeticException r0 = new java.lang.ArithmeticException
            java.lang.String r1 = "overflow: can't negate numerator"
            r0.<init>(r1)
            throw r0
        L29:
            java.lang.ArithmeticException r0 = new java.lang.ArithmeticException
            java.lang.String r1 = "Unable to invert zero."
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.invert():org.apache.commons.lang3.math.Fraction");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.math.Fraction negate() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.numerator
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 == r1) goto L14
            org.apache.commons.lang3.math.Fraction r1 = new org.apache.commons.lang3.math.Fraction
            int r0 = -r0
            int r2 = r3.denominator
            r1.<init>(r0, r2)
            return r1
        L14:
            java.lang.ArithmeticException r0 = new java.lang.ArithmeticException
            java.lang.String r1 = "overflow: too large to negate"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.negate():org.apache.commons.lang3.math.Fraction");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.math.Fraction abs() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.numerator
            if (r0 < 0) goto La
            return r1
        La:
            org.apache.commons.lang3.math.Fraction r0 = r1.negate()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.abs():org.apache.commons.lang3.math.Fraction");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.math.Fraction pow(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r4 != r0) goto L9
            return r3
        L9:
            if (r4 != 0) goto Le
            org.apache.commons.lang3.math.Fraction r4 = org.apache.commons.lang3.math.Fraction.ONE
            return r4
        Le:
            r0 = 2
            if (r4 >= 0) goto L2e
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r4 != r1) goto L24
            org.apache.commons.lang3.math.Fraction r1 = r3.invert()
            org.apache.commons.lang3.math.Fraction r1 = r1.pow(r0)
            int r4 = r4 / r0
            int r4 = -r4
            org.apache.commons.lang3.math.Fraction r4 = r1.pow(r4)
            return r4
        L24:
            org.apache.commons.lang3.math.Fraction r0 = r3.invert()
            int r4 = -r4
            org.apache.commons.lang3.math.Fraction r4 = r0.pow(r4)
            return r4
        L2e:
            org.apache.commons.lang3.math.Fraction r1 = r3.multiplyBy(r3)
            int r2 = r4 % 2
            if (r2 != 0) goto L3c
            int r4 = r4 / r0
            org.apache.commons.lang3.math.Fraction r4 = r1.pow(r4)
            return r4
        L3c:
            int r4 = r4 / r0
            org.apache.commons.lang3.math.Fraction r4 = r1.pow(r4)
            org.apache.commons.lang3.math.Fraction r4 = r4.multiplyBy(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.pow(int):org.apache.commons.lang3.math.Fraction");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int greatestCommonDivisor(int r6, int r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "overflow: gcd is 2^31"
            if (r6 == 0) goto L5b
            if (r7 != 0) goto Lc
            goto L5b
        Lc:
            int r1 = java.lang.Math.abs(r6)
            r2 = 1
            if (r1 == r2) goto L5a
            int r1 = java.lang.Math.abs(r7)
            if (r1 != r2) goto L1a
            goto L5a
        L1a:
            if (r6 <= 0) goto L1d
            int r6 = -r6
        L1d:
            if (r7 <= 0) goto L20
            int r7 = -r7
        L20:
            r1 = 0
        L21:
            r3 = r6 & 1
            r4 = 31
            if (r3 != 0) goto L34
            r5 = r7 & 1
            if (r5 != 0) goto L34
            if (r1 >= r4) goto L34
            int r6 = r6 / 2
            int r7 = r7 / 2
            int r1 = r1 + 1
            goto L21
        L34:
            if (r1 == r4) goto L54
            if (r3 != r2) goto L3a
            r0 = r7
            goto L3d
        L3a:
            int r0 = r6 / 2
            int r0 = -r0
        L3d:
            r3 = r0 & 1
            if (r3 != 0) goto L44
            int r0 = r0 / 2
            goto L3d
        L44:
            if (r0 <= 0) goto L48
            int r6 = -r0
            goto L49
        L48:
            r7 = r0
        L49:
            int r0 = r7 - r6
            int r0 = r0 / 2
            if (r0 != 0) goto L3d
            int r6 = -r6
            int r7 = r2 << r1
            int r6 = r6 * r7
            return r6
        L54:
            java.lang.ArithmeticException r6 = new java.lang.ArithmeticException
            r6.<init>(r0)
            throw r6
        L5a:
            return r2
        L5b:
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r6 == r1) goto L6b
            if (r7 == r1) goto L6b
            int r6 = java.lang.Math.abs(r6)
            int r7 = java.lang.Math.abs(r7)
            int r6 = r6 + r7
            return r6
        L6b:
            java.lang.ArithmeticException r6 = new java.lang.ArithmeticException
            r6.<init>(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.greatestCommonDivisor(int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int mulAndCheck(int r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = (long) r2
            long r2 = (long) r3
            long r0 = r0 * r2
            r2 = -2147483648(0xffffffff80000000, double:NaN)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 < 0) goto L18
            r2 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 > 0) goto L18
            int r2 = (int) r0
            return r2
        L18:
            java.lang.ArithmeticException r2 = new java.lang.ArithmeticException
            java.lang.String r3 = "overflow: mul"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.mulAndCheck(int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int mulPosAndCheck(int r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = (long) r2
            long r2 = (long) r3
            long r0 = r0 * r2
            r2 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 > 0) goto L11
            int r2 = (int) r0
            return r2
        L11:
            java.lang.ArithmeticException r2 = new java.lang.ArithmeticException
            java.lang.String r3 = "overflow: mulPos"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.mulPosAndCheck(int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int addAndCheck(int r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = (long) r2
            long r2 = (long) r3
            long r0 = r0 + r2
            r2 = -2147483648(0xffffffff80000000, double:NaN)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 < 0) goto L18
            r2 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 > 0) goto L18
            int r2 = (int) r0
            return r2
        L18:
            java.lang.ArithmeticException r2 = new java.lang.ArithmeticException
            java.lang.String r3 = "overflow: add"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.addAndCheck(int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int subAndCheck(int r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = (long) r2
            long r2 = (long) r3
            long r0 = r0 - r2
            r2 = -2147483648(0xffffffff80000000, double:NaN)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 < 0) goto L18
            r2 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 > 0) goto L18
            int r2 = (int) r0
            return r2
        L18:
            java.lang.ArithmeticException r2 = new java.lang.ArithmeticException
            java.lang.String r3 = "overflow: add"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.subAndCheck(int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.math.Fraction add(org.apache.commons.lang3.math.Fraction r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            org.apache.commons.lang3.math.Fraction r2 = r1.addSub(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.add(org.apache.commons.lang3.math.Fraction):org.apache.commons.lang3.math.Fraction");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.math.Fraction subtract(org.apache.commons.lang3.math.Fraction r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            org.apache.commons.lang3.math.Fraction r2 = r1.addSub(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.subtract(org.apache.commons.lang3.math.Fraction):org.apache.commons.lang3.math.Fraction");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private org.apache.commons.lang3.math.Fraction addSub(org.apache.commons.lang3.math.Fraction r6, boolean r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r1 = "The fraction must not be null"
            org.apache.commons.lang3.Validate.notNull(r6, r1, r0)
            int r0 = r5.numerator
            if (r0 != 0) goto L19
            if (r7 == 0) goto L14
            goto L18
        L14:
            org.apache.commons.lang3.math.Fraction r6 = r6.negate()
        L18:
            return r6
        L19:
            int r0 = r6.numerator
            if (r0 != 0) goto L1e
            return r5
        L1e:
            int r0 = r5.denominator
            int r1 = r6.denominator
            int r0 = greatestCommonDivisor(r0, r1)
            r1 = 1
            if (r0 != r1) goto L52
            int r0 = r5.numerator
            int r1 = r6.denominator
            int r0 = mulAndCheck(r0, r1)
            int r1 = r6.numerator
            int r2 = r5.denominator
            int r1 = mulAndCheck(r1, r2)
            org.apache.commons.lang3.math.Fraction r2 = new org.apache.commons.lang3.math.Fraction
            if (r7 == 0) goto L42
            int r7 = addAndCheck(r0, r1)
            goto L46
        L42:
            int r7 = subAndCheck(r0, r1)
        L46:
            int r0 = r5.denominator
            int r6 = r6.denominator
            int r6 = mulPosAndCheck(r0, r6)
            r2.<init>(r7, r6)
            return r2
        L52:
            int r1 = r5.numerator
            long r1 = (long) r1
            java.math.BigInteger r1 = java.math.BigInteger.valueOf(r1)
            int r2 = r6.denominator
            int r2 = r2 / r0
            long r2 = (long) r2
            java.math.BigInteger r2 = java.math.BigInteger.valueOf(r2)
            java.math.BigInteger r1 = r1.multiply(r2)
            int r2 = r6.numerator
            long r2 = (long) r2
            java.math.BigInteger r2 = java.math.BigInteger.valueOf(r2)
            int r3 = r5.denominator
            int r3 = r3 / r0
            long r3 = (long) r3
            java.math.BigInteger r3 = java.math.BigInteger.valueOf(r3)
            java.math.BigInteger r2 = r2.multiply(r3)
            if (r7 == 0) goto L7f
            java.math.BigInteger r7 = r1.add(r2)
            goto L83
        L7f:
            java.math.BigInteger r7 = r1.subtract(r2)
        L83:
            long r1 = (long) r0
            java.math.BigInteger r1 = java.math.BigInteger.valueOf(r1)
            java.math.BigInteger r1 = r7.mod(r1)
            int r1 = r1.intValue()
            if (r1 != 0) goto L94
            r1 = r0
            goto L98
        L94:
            int r1 = greatestCommonDivisor(r1, r0)
        L98:
            long r2 = (long) r1
            java.math.BigInteger r2 = java.math.BigInteger.valueOf(r2)
            java.math.BigInteger r7 = r7.divide(r2)
            int r2 = r7.bitLength()
            r3 = 31
            if (r2 > r3) goto Lbd
            org.apache.commons.lang3.math.Fraction r2 = new org.apache.commons.lang3.math.Fraction
            int r7 = r7.intValue()
            int r3 = r5.denominator
            int r3 = r3 / r0
            int r6 = r6.denominator
            int r6 = r6 / r1
            int r6 = mulPosAndCheck(r3, r6)
            r2.<init>(r7, r6)
            return r2
        Lbd:
            java.lang.ArithmeticException r6 = new java.lang.ArithmeticException
            java.lang.String r7 = "overflow: numerator too large after multiply"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.addSub(org.apache.commons.lang3.math.Fraction, boolean):org.apache.commons.lang3.math.Fraction");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.math.Fraction multiplyBy(org.apache.commons.lang3.math.Fraction r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r1 = "The fraction must not be null"
            org.apache.commons.lang3.Validate.notNull(r5, r1, r0)
            int r0 = r4.numerator
            if (r0 == 0) goto L3d
            int r1 = r5.numerator
            if (r1 != 0) goto L16
            goto L3d
        L16:
            int r1 = r5.denominator
            int r0 = greatestCommonDivisor(r0, r1)
            int r1 = r5.numerator
            int r2 = r4.denominator
            int r1 = greatestCommonDivisor(r1, r2)
            int r2 = r4.numerator
            int r2 = r2 / r0
            int r3 = r5.numerator
            int r3 = r3 / r1
            int r2 = mulAndCheck(r2, r3)
            int r3 = r4.denominator
            int r3 = r3 / r1
            int r5 = r5.denominator
            int r5 = r5 / r0
            int r5 = mulPosAndCheck(r3, r5)
            org.apache.commons.lang3.math.Fraction r5 = getReducedFraction(r2, r5)
            return r5
        L3d:
            org.apache.commons.lang3.math.Fraction r5 = org.apache.commons.lang3.math.Fraction.ZERO
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.multiplyBy(org.apache.commons.lang3.math.Fraction):org.apache.commons.lang3.math.Fraction");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.math.Fraction divideBy(org.apache.commons.lang3.math.Fraction r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r1 = "The fraction must not be null"
            org.apache.commons.lang3.Validate.notNull(r3, r1, r0)
            int r0 = r3.numerator
            if (r0 == 0) goto L1a
            org.apache.commons.lang3.math.Fraction r3 = r3.invert()
            org.apache.commons.lang3.math.Fraction r3 = r2.multiplyBy(r3)
            return r3
        L1a:
            java.lang.ArithmeticException r3 = new java.lang.ArithmeticException
            java.lang.String r0 = "The fraction to divide by must not be zero"
            r3.<init>(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.divideBy(org.apache.commons.lang3.math.Fraction):org.apache.commons.lang3.math.Fraction");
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
            if (r5 != r4) goto L9
            return r0
        L9:
            boolean r1 = r5 instanceof org.apache.commons.lang3.math.Fraction
            r2 = 0
            if (r1 != 0) goto Lf
            return r2
        Lf:
            org.apache.commons.lang3.math.Fraction r5 = (org.apache.commons.lang3.math.Fraction) r5
            int r1 = r4.getNumerator()
            int r3 = r5.getNumerator()
            if (r1 != r3) goto L26
            int r1 = r4.getDenominator()
            int r5 = r5.getDenominator()
            if (r1 != r5) goto L26
            goto L27
        L26:
            r0 = r2
        L27:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.equals(java.lang.Object):boolean");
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
            int r0 = r2.hashCode
            if (r0 != 0) goto L18
            int r0 = r2.getNumerator()
            int r0 = r0 + 629
            int r0 = r0 * 37
            int r1 = r2.getDenominator()
            int r0 = r0 + r1
            r2.hashCode = r0
        L18:
            int r0 = r2.hashCode
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.hashCode():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(org.apache.commons.lang3.math.Fraction r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r6 != r7) goto L9
            return r0
        L9:
            int r1 = r6.numerator
            int r2 = r7.numerator
            if (r1 != r2) goto L16
            int r3 = r6.denominator
            int r4 = r7.denominator
            if (r3 != r4) goto L16
            return r0
        L16:
            long r0 = (long) r1
            int r7 = r7.denominator
            long r3 = (long) r7
            long r0 = r0 * r3
            long r2 = (long) r2
            int r7 = r6.denominator
            long r4 = (long) r7
            long r2 = r2 * r4
            int r7 = java.lang.Long.compare(r0, r2)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.compareTo2(org.apache.commons.lang3.math.Fraction):int");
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
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r2.toString
            if (r0 != 0) goto L2a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r1 = r2.getNumerator()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "/"
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.getDenominator()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r2.toString = r0
        L2a:
            java.lang.String r0 = r2.toString
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.toString():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String toProperString() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r4.toProperString
            if (r0 != 0) goto L87
            int r0 = r4.numerator
            if (r0 != 0) goto L13
            java.lang.String r0 = "0"
            r4.toProperString = r0
            goto L87
        L13:
            int r1 = r4.denominator
            if (r0 != r1) goto L1c
            java.lang.String r0 = "1"
            r4.toProperString = r0
            goto L87
        L1c:
            int r2 = r1 * (-1)
            if (r0 != r2) goto L25
            java.lang.String r0 = "-1"
            r4.toProperString = r0
            goto L87
        L25:
            if (r0 <= 0) goto L28
            int r0 = -r0
        L28:
            int r1 = -r1
            java.lang.String r2 = "/"
            if (r0 >= r1) goto L68
            int r0 = r4.getProperNumerator()
            if (r0 != 0) goto L3e
            int r0 = r4.getProperWhole()
            java.lang.String r0 = java.lang.Integer.toString(r0)
            r4.toProperString = r0
            goto L87
        L3e:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            int r3 = r4.getProperWhole()
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r3 = " "
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.StringBuilder r0 = r0.append(r2)
            int r1 = r4.getDenominator()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r4.toProperString = r0
            goto L87
        L68:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r1 = r4.getNumerator()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r2)
            int r1 = r4.getDenominator()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r4.toProperString = r0
        L87:
            java.lang.String r0 = r4.toProperString
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.Fraction.toProperString():java.lang.String");
    }
}
