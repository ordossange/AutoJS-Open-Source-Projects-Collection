package vUK9P3.v6Lhm3.qp12q6.zQOAa7;

/* JADX INFO: loaded from: classes.dex */
public class bE3Vm1 {
    private static final int[] DAYS_BEFORE_MONTH;
    private static final int[] LUNAR_INFO;
    public static final int MAX_YEAR = 2099;
    public static final int MIN_YEAR = 1900;
    private static int[] lunar_month_days;
    private static int[] solar_1_1;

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
            Method dump skipped, instruction units count: 1384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.zQOAa7.bE3Vm1.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public bE3Vm1() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.zQOAa7.bE3Vm1.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final int[] hgo2g7(int r8, int r9, int r10, boolean r11) {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.zQOAa7.bE3Vm1.hgo2g7(int, int, int, boolean):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final int[] jq4zL2(int r11, int r12, int r13) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 4
            int[] r1 = new int[r0]
            int[] r2 = vUK9P3.v6Lhm3.qp12q6.zQOAa7.bE3Vm1.solar_1_1
            r3 = 0
            r4 = r2[r3]
            int r4 = r11 - r4
            int r5 = r11 << 9
            int r6 = r12 << 5
            r5 = r5 | r6
            r5 = r5 | r13
            r6 = r2[r4]
            if (r6 <= r5) goto L1b
            int r4 = r4 + (-1)
        L1b:
            r2 = r2[r4]
            r5 = 12
            r6 = 9
            int r5 = nTdWw2(r2, r5, r6)
            r6 = 5
            int r7 = nTdWw2(r2, r0, r6)
            int r2 = nTdWw2(r2, r6, r3)
            long r11 = onDro3(r11, r12, r13)
            long r5 = onDro3(r5, r7, r2)
            long r11 = r11 - r5
            int[] r13 = vUK9P3.v6Lhm3.qp12q6.zQOAa7.bE3Vm1.lunar_month_days
            r13 = r13[r4]
            r2 = 13
            int r0 = nTdWw2(r13, r0, r2)
            int[] r5 = vUK9P3.v6Lhm3.qp12q6.zQOAa7.bE3Vm1.solar_1_1
            r5 = r5[r3]
            int r4 = r4 + r5
            r5 = 1
            long r11 = r11 + r5
            r5 = 1
            r6 = r3
            r7 = r5
        L4c:
            if (r6 >= r2) goto L66
            int r8 = 12 - r6
            int r8 = nTdWw2(r13, r5, r8)
            if (r8 != r5) goto L59
            r8 = 30
            goto L5b
        L59:
            r8 = 29
        L5b:
            long r8 = (long) r8
            int r10 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
            if (r10 <= 0) goto L66
            int r7 = r7 + 1
            long r11 = r11 - r8
            int r6 = r6 + 1
            goto L4c
        L66:
            int r11 = (int) r11
            r1[r3] = r4
            r1[r5] = r7
            if (r0 == 0) goto L77
            if (r7 <= r0) goto L77
            int r12 = r7 + (-1)
            r1[r5] = r12
            int r0 = r0 + r5
            if (r7 != r0) goto L77
            r3 = r5
        L77:
            r12 = 2
            r1[r12] = r11
            r11 = 3
            r1[r11] = r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.zQOAa7.bE3Vm1.jq4zL2(int, int, int):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final int jsQIC3(int r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            int r1 = jsQIC3(r1, r2, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.zQOAa7.bE3Vm1.jsQIC3(int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final int jsQIC3(int r4, int r5, boolean r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = rCTdX7(r4)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L11
            if (r5 <= r0) goto L11
            r3 = r1
            goto L12
        L11:
            r3 = r2
        L12:
            if (r6 != 0) goto L1a
            int r5 = r5 + r3
            int r4 = xE9No7(r4, r5)
            return r4
        L1a:
            if (r0 == 0) goto L24
            if (r0 != r5) goto L24
            int r5 = r5 + r1
            int r4 = xE9No7(r4, r5)
            return r4
        L24:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.zQOAa7.bE3Vm1.jsQIC3(int, int, boolean):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int nTdWw2(int r1, int r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            int r2 = r0 << r2
            int r2 = r2 - r0
            int r2 = r2 << r3
            r1 = r1 & r2
            int r1 = r1 >> r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.zQOAa7.bE3Vm1.nTdWw2(int, int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static long onDro3(int r2, int r3, int r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r3 = r3 + 9
            int r3 = r3 % 12
            int r0 = r3 / 10
            int r2 = r2 - r0
            int r0 = r2 * 365
            int r1 = r2 / 4
            int r0 = r0 + r1
            int r1 = r2 / 100
            int r0 = r0 - r1
            int r2 = r2 / 400
            int r0 = r0 + r2
            int r3 = r3 * 306
            int r3 = r3 + 5
            int r3 = r3 / 10
            int r0 = r0 + r3
            int r4 = r4 + (-1)
            int r0 = r0 + r4
            long r2 = (long) r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.zQOAa7.bE3Vm1.onDro3(int, int, int):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int rCTdX7(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = vUK9P3.v6Lhm3.qp12q6.zQOAa7.bE3Vm1.LUNAR_INFO
            int r1 = r1 + (-1900)
            r1 = r0[r1]
            r0 = 15728640(0xf00000, float:2.2040519E-38)
            r1 = r1 & r0
            int r1 = r1 >> 20
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.zQOAa7.bE3Vm1.rCTdX7(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @java.lang.Deprecated
    public static final int[] wfgHM8(int r8, int r9, int r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.GregorianCalendar r0 = new java.util.GregorianCalendar
            r1 = 31
            r2 = 1900(0x76c, float:2.662E-42)
            r3 = 0
            r0.<init>(r2, r3, r1)
            java.util.Date r0 = r0.getTime()
            java.util.GregorianCalendar r1 = new java.util.GregorianCalendar
            int r4 = r9 + (-1)
            r1.<init>(r8, r4, r10)
            java.util.Date r1 = r1.getTime()
            long r4 = r1.getTime()
            long r0 = r0.getTime()
            long r4 = r4 - r0
            r0 = 86400000(0x5265c00, double:4.2687272E-316)
            long r4 = r4 / r0
            int r0 = (int) r4
            r1 = r3
        L2d:
            r4 = 2099(0x833, float:2.941E-42)
            if (r2 > r4) goto L3b
            if (r0 <= 0) goto L3b
            int r1 = yoR633(r2)
            int r0 = r0 - r1
            int r2 = r2 + 1
            goto L2d
        L3b:
            if (r0 >= 0) goto L40
            int r0 = r0 + r1
            int r2 = r2 + (-1)
        L40:
            int r1 = rCTdX7(r2)
            r4 = 1
            r6 = r3
            r5 = r4
        L47:
            r7 = 13
            if (r5 > r7) goto L55
            if (r0 <= 0) goto L55
            int r6 = xE9No7(r2, r5)
            int r0 = r0 - r6
            int r5 = r5 + 1
            goto L47
        L55:
            if (r1 == 0) goto La0
            if (r5 <= r1) goto La0
            int r5 = r5 + (-1)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.StringBuilder r8 = r7.append(r8)
            java.lang.String r7 = "nInY"
            java.lang.String r7 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r7)
            java.lang.StringBuilder r8 = r8.append(r7)
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.StringBuilder r8 = r8.append(r7)
            java.lang.StringBuilder r8 = r8.append(r10)
            java.lang.String r9 = "nInE"
            java.lang.String r9 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r9)
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.StringBuilder r8 = r8.append(r5)
            java.lang.StringBuilder r8 = r8.append(r7)
            java.lang.StringBuilder r8 = r8.append(r1)
            java.lang.String r8 = r8.toString()
            java.lang.String r9 = "nInA"
            java.lang.String r9 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r9)
            android.util.Log.i(r9, r8)
            if (r5 != r1) goto La0
            r3 = r4
        La0:
            if (r0 >= 0) goto La5
            int r0 = r0 + r6
            int r5 = r5 + (-1)
        La5:
            int r0 = r0 + r4
            int[] r8 = new int[]{r2, r5, r0, r3}
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.zQOAa7.bE3Vm1.wfgHM8(int, int, int):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int xE9No7(int r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = vUK9P3.v6Lhm3.qp12q6.zQOAa7.bE3Vm1.LUNAR_INFO
            int r1 = r1 + (-1900)
            r1 = r0[r1]
            r0 = 1048576(0x100000, float:1.469368E-39)
            int r2 = r0 >> r2
            r1 = r1 & r2
            if (r1 != 0) goto L15
            r1 = 29
            return r1
        L15:
            r1 = 30
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.zQOAa7.bE3Vm1.xE9No7(int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int yoR633(int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = rCTdX7(r3)
            if (r0 == 0) goto Le
            r0 = 377(0x179, float:5.28E-43)
            goto L10
        Le:
            r0 = 348(0x15c, float:4.88E-43)
        L10:
            int[] r1 = vUK9P3.v6Lhm3.qp12q6.zQOAa7.bE3Vm1.LUNAR_INFO
            int r3 = r3 + (-1900)
            r3 = r1[r3]
            r1 = 1048448(0xfff80, float:1.469189E-39)
            r3 = r3 & r1
            r1 = 524288(0x80000, float:7.34684E-40)
        L1c:
            r2 = 7
            if (r1 <= r2) goto L28
            r2 = r3 & r1
            if (r2 == 0) goto L25
            int r0 = r0 + 1
        L25:
            int r1 = r1 >> 1
            goto L1c
        L28:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.zQOAa7.bE3Vm1.yoR633(int):int");
    }
}
