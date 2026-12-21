package vUK9P3.wkSqP9.q1Dr30;

/* JADX INFO: loaded from: classes2.dex */
public class qUW755 {
    public static final char[] BaseTable;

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
            r0 = 64
            char[] r0 = new char[r0]
            r0 = {x0010: FILL_ARRAY_DATA , data: [65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47} // fill-array
            vUK9P3.wkSqP9.q1Dr30.qUW755.BaseTable = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.wkSqP9.q1Dr30.qUW755.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public qUW755() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.wkSqP9.q1Dr30.qUW755.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String encode(byte[] r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.length
            java.lang.String r1 = "ngn"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            if (r0 != 0) goto Lf
            return r1
        Lf:
            r2 = 0
        L10:
            int r3 = r0 + (-3)
            if (r2 < r3) goto L80
            int r0 = r0 - r2
            r3 = 1
            if (r0 == r3) goto L63
            r4 = 2
            if (r0 == r4) goto L43
            r3 = 3
            if (r0 == r3) goto L1f
            goto L7f
        L1f:
            r0 = r6[r2]
            int r3 = r2 + 1
            r3 = r6[r3]
            int r2 = r2 + r4
            r6 = r6[r2]
            byte[] r6 = encode(r0, r3, r6)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r0.<init>(r1)
            java.lang.String r1 = new java.lang.String
            r1.<init>(r6)
            java.lang.StringBuilder r6 = r0.append(r1)
            java.lang.String r1 = r6.toString()
            goto L7f
        L43:
            r0 = r6[r2]
            int r2 = r2 + r3
            r6 = r6[r2]
            byte[] r6 = encode(r0, r6)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r0.<init>(r1)
            java.lang.String r1 = new java.lang.String
            r1.<init>(r6)
            java.lang.StringBuilder r6 = r0.append(r1)
            java.lang.String r1 = r6.toString()
            goto L7f
        L63:
            r6 = r6[r2]
            byte[] r6 = encode(r6)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r0.<init>(r1)
            java.lang.String r1 = new java.lang.String
            r1.<init>(r6)
            java.lang.StringBuilder r6 = r0.append(r1)
            java.lang.String r1 = r6.toString()
        L7f:
            return r1
        L80:
            r3 = r6[r2]
            int r4 = r2 + 1
            r4 = r6[r4]
            int r5 = r2 + 2
            r5 = r6[r5]
            byte[] r3 = encode(r3, r4, r5)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r4.<init>(r1)
            java.lang.String r1 = new java.lang.String
            r1.<init>(r3)
            java.lang.StringBuilder r1 = r4.append(r1)
            java.lang.String r1 = r1.toString()
            int r2 = r2 + 3
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.wkSqP9.q1Dr30.qUW755.encode(byte[]):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static byte[] encode(byte r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r5 & 252(0xfc, float:3.53E-43)
            r1 = 2
            int r0 = r0 >> r1
            byte r0 = getByte(r0)
            r2 = 3
            r5 = r5 & r2
            r3 = 4
            int r5 = r5 << r3
            byte r5 = getByte(r5)
            byte[] r3 = new byte[r3]
            r4 = 0
            r3[r4] = r0
            r0 = 1
            r3[r0] = r5
            r5 = 61
            r3[r1] = r5
            r3[r2] = r5
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.wkSqP9.q1Dr30.qUW755.encode(byte):byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static byte[] encode(byte r5, byte r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r5 & 252(0xfc, float:3.53E-43)
            r1 = 2
            int r0 = r0 >> r1
            byte r0 = getByte(r0)
            r2 = 3
            r5 = r5 & r2
            r3 = 4
            int r5 = r5 << r3
            r4 = r6 & 240(0xf0, float:3.36E-43)
            int r4 = r4 >> r3
            r5 = r5 | r4
            byte r5 = getByte(r5)
            r6 = r6 & 15
            int r6 = r6 << r1
            byte r6 = getByte(r6)
            byte[] r3 = new byte[r3]
            r4 = 0
            r3[r4] = r0
            r0 = 1
            r3[r0] = r5
            r3[r1] = r6
            r5 = 61
            r3[r2] = r5
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.wkSqP9.q1Dr30.qUW755.encode(byte, byte):byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static byte[] encode(byte r5, byte r6, byte r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r5 & 252(0xfc, float:3.53E-43)
            r1 = 2
            int r0 = r0 >> r1
            byte r0 = getByte(r0)
            r2 = 3
            r5 = r5 & r2
            r3 = 4
            int r5 = r5 << r3
            r4 = r6 & 240(0xf0, float:3.36E-43)
            int r4 = r4 >> r3
            r5 = r5 | r4
            byte r5 = getByte(r5)
            r6 = r6 & 15
            int r6 = r6 << r1
            r4 = r7 & 192(0xc0, float:2.69E-43)
            int r4 = r4 >> 6
            r6 = r6 | r4
            byte r6 = getByte(r6)
            r7 = r7 & 63
            byte r7 = getByte(r7)
            byte[] r3 = new byte[r3]
            r4 = 0
            r3[r4] = r0
            r0 = 1
            r3[r0] = r5
            r3[r1] = r6
            r3[r2] = r7
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.wkSqP9.q1Dr30.qUW755.encode(byte, byte, byte):byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static byte getByte(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            char[] r0 = vUK9P3.wkSqP9.q1Dr30.qUW755.BaseTable
            char r1 = r0[r1]
            byte r1 = (byte) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.wkSqP9.q1Dr30.qUW755.getByte(int):byte");
    }
}
