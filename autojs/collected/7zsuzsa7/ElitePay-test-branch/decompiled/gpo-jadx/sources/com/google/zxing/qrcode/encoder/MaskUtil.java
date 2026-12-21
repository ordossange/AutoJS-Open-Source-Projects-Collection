package com.google.zxing.qrcode.encoder;

/* JADX INFO: loaded from: classes2.dex */
final class MaskUtil {
    private static final int N1 = 3;
    private static final int N2 = 3;
    private static final int N3 = 40;
    private static final int N4 = 10;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private MaskUtil() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.MaskUtil.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int applyMaskPenaltyRule1(com.google.zxing.qrcode.encoder.ByteMatrix r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            int r0 = applyMaskPenaltyRule1Internal(r2, r0)
            r1 = 0
            int r2 = applyMaskPenaltyRule1Internal(r2, r1)
            int r0 = r0 + r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.MaskUtil.applyMaskPenaltyRule1(com.google.zxing.qrcode.encoder.ByteMatrix):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int applyMaskPenaltyRule2(com.google.zxing.qrcode.encoder.ByteMatrix r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[][] r0 = r9.getArray()
            int r1 = r9.getWidth()
            int r9 = r9.getHeight()
            r2 = 0
            r3 = r2
            r4 = r3
        L14:
            int r5 = r9 + (-1)
            if (r3 >= r5) goto L3a
            r5 = r2
        L19:
            int r6 = r1 + (-1)
            if (r5 >= r6) goto L37
            r6 = r0[r3]
            r7 = r6[r5]
            int r8 = r5 + 1
            r6 = r6[r8]
            if (r7 != r6) goto L35
            int r6 = r3 + 1
            r6 = r0[r6]
            r5 = r6[r5]
            if (r7 != r5) goto L35
            r5 = r6[r8]
            if (r7 != r5) goto L35
            int r4 = r4 + 1
        L35:
            r5 = r8
            goto L19
        L37:
            int r3 = r3 + 1
            goto L14
        L3a:
            int r4 = r4 * 3
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.MaskUtil.applyMaskPenaltyRule2(com.google.zxing.qrcode.encoder.ByteMatrix):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int applyMaskPenaltyRule3(com.google.zxing.qrcode.encoder.ByteMatrix r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[][] r0 = r10.getArray()
            int r1 = r10.getWidth()
            int r10 = r10.getHeight()
            r2 = 0
            r3 = r2
            r4 = r3
        L14:
            if (r3 >= r10) goto Lae
            r5 = r2
        L17:
            if (r5 >= r1) goto Laa
            r6 = r0[r3]
            int r7 = r5 + 6
            r8 = 1
            if (r7 >= r1) goto L5a
            r9 = r6[r5]
            if (r9 != r8) goto L5a
            int r9 = r5 + 1
            r9 = r6[r9]
            if (r9 != 0) goto L5a
            int r9 = r5 + 2
            r9 = r6[r9]
            if (r9 != r8) goto L5a
            int r9 = r5 + 3
            r9 = r6[r9]
            if (r9 != r8) goto L5a
            int r9 = r5 + 4
            r9 = r6[r9]
            if (r9 != r8) goto L5a
            int r9 = r5 + 5
            r9 = r6[r9]
            if (r9 != 0) goto L5a
            r7 = r6[r7]
            if (r7 != r8) goto L5a
            int r7 = r5 + (-4)
            boolean r7 = isWhiteHorizontal(r6, r7, r5)
            if (r7 != 0) goto L58
            int r7 = r5 + 7
            int r9 = r5 + 11
            boolean r6 = isWhiteHorizontal(r6, r7, r9)
            if (r6 == 0) goto L5a
        L58:
            int r4 = r4 + 1
        L5a:
            int r6 = r3 + 6
            if (r6 >= r10) goto La6
            r7 = r0[r3]
            r7 = r7[r5]
            if (r7 != r8) goto La6
            int r7 = r3 + 1
            r7 = r0[r7]
            r7 = r7[r5]
            if (r7 != 0) goto La6
            int r7 = r3 + 2
            r7 = r0[r7]
            r7 = r7[r5]
            if (r7 != r8) goto La6
            int r7 = r3 + 3
            r7 = r0[r7]
            r7 = r7[r5]
            if (r7 != r8) goto La6
            int r7 = r3 + 4
            r7 = r0[r7]
            r7 = r7[r5]
            if (r7 != r8) goto La6
            int r7 = r3 + 5
            r7 = r0[r7]
            r7 = r7[r5]
            if (r7 != 0) goto La6
            r6 = r0[r6]
            r6 = r6[r5]
            if (r6 != r8) goto La6
            int r6 = r3 + (-4)
            boolean r6 = isWhiteVertical(r0, r5, r6, r3)
            if (r6 != 0) goto La4
            int r6 = r3 + 7
            int r7 = r3 + 11
            boolean r6 = isWhiteVertical(r0, r5, r6, r7)
            if (r6 == 0) goto La6
        La4:
            int r4 = r4 + 1
        La6:
            int r5 = r5 + 1
            goto L17
        Laa:
            int r3 = r3 + 1
            goto L14
        Lae:
            int r4 = r4 * 40
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.MaskUtil.applyMaskPenaltyRule3(com.google.zxing.qrcode.encoder.ByteMatrix):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isWhiteHorizontal(byte[] r2, int r3, int r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r3 >= r4) goto L16
            if (r3 < 0) goto L13
            int r1 = r2.length
            if (r3 >= r1) goto L13
            r1 = r2[r3]
            if (r1 != r0) goto L13
            r2 = 0
            return r2
        L13:
            int r3 = r3 + 1
            goto L5
        L16:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.MaskUtil.isWhiteHorizontal(byte[], int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isWhiteVertical(byte[][] r2, int r3, int r4, int r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r4 >= r5) goto L18
            if (r4 < 0) goto L15
            int r1 = r2.length
            if (r4 >= r1) goto L15
            r1 = r2[r4]
            r1 = r1[r3]
            if (r1 != r0) goto L15
            r2 = 0
            return r2
        L15:
            int r4 = r4 + 1
            goto L5
        L18:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.MaskUtil.isWhiteVertical(byte[][], int, int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int applyMaskPenaltyRule4(com.google.zxing.qrcode.encoder.ByteMatrix r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[][] r0 = r10.getArray()
            int r1 = r10.getWidth()
            int r2 = r10.getHeight()
            r3 = 0
            r4 = r3
            r5 = r4
        L14:
            if (r4 >= r2) goto L28
            r6 = r0[r4]
            r7 = r3
        L19:
            if (r7 >= r1) goto L25
            r8 = r6[r7]
            r9 = 1
            if (r8 != r9) goto L22
            int r5 = r5 + 1
        L22:
            int r7 = r7 + 1
            goto L19
        L25:
            int r4 = r4 + 1
            goto L14
        L28:
            int r0 = r10.getHeight()
            int r10 = r10.getWidth()
            int r0 = r0 * r10
            int r5 = r5 * 2
            int r5 = r5 - r0
            int r10 = java.lang.Math.abs(r5)
            int r10 = r10 * 10
            int r10 = r10 / r0
            int r10 = r10 * 10
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.MaskUtil.applyMaskPenaltyRule4(com.google.zxing.qrcode.encoder.ByteMatrix):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static boolean getDataMaskBit(int r1, int r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            switch(r1) {
                case 0: goto L42;
                case 1: goto L43;
                case 2: goto L3f;
                case 3: goto L3b;
                case 4: goto L36;
                case 5: goto L2f;
                case 6: goto L27;
                case 7: goto L1e;
                default: goto L9;
            }
        L9:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "Invalid mask pattern: "
            r3.<init>(r0)
            java.lang.StringBuilder r1 = r3.append(r1)
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L1e:
            int r1 = r3 * r2
            int r1 = r1 % 3
            int r3 = r3 + r2
            r2 = r3 & 1
            int r1 = r1 + r2
            goto L2d
        L27:
            int r3 = r3 * r2
            r1 = r3 & 1
            int r3 = r3 % 3
            int r1 = r1 + r3
        L2d:
            r1 = r1 & r0
            goto L45
        L2f:
            int r3 = r3 * r2
            r1 = r3 & 1
            int r3 = r3 % 3
            int r1 = r1 + r3
            goto L45
        L36:
            int r3 = r3 / 2
            int r2 = r2 / 3
            goto L42
        L3b:
            int r3 = r3 + r2
            int r1 = r3 % 3
            goto L45
        L3f:
            int r1 = r2 % 3
            goto L45
        L42:
            int r3 = r3 + r2
        L43:
            r1 = r3 & 1
        L45:
            if (r1 != 0) goto L48
            goto L49
        L48:
            r0 = 0
        L49:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.MaskUtil.getDataMaskBit(int, int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int applyMaskPenaltyRule1Internal(com.google.zxing.qrcode.encoder.ByteMatrix r10, boolean r11) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r11 == 0) goto Lc
            int r0 = r10.getHeight()
            goto L10
        Lc:
            int r0 = r10.getWidth()
        L10:
            if (r11 == 0) goto L17
            int r1 = r10.getWidth()
            goto L1b
        L17:
            int r1 = r10.getHeight()
        L1b:
            byte[][] r10 = r10.getArray()
            r2 = 0
            r3 = r2
            r4 = r3
        L22:
            if (r3 >= r0) goto L4d
            r5 = -1
            r6 = r2
            r7 = r6
        L27:
            r8 = 5
            if (r6 >= r1) goto L45
            if (r11 == 0) goto L31
            r9 = r10[r3]
            r9 = r9[r6]
            goto L35
        L31:
            r9 = r10[r6]
            r9 = r9[r3]
        L35:
            if (r9 != r5) goto L3a
            int r7 = r7 + 1
            goto L42
        L3a:
            if (r7 < r8) goto L3f
            int r7 = r7 + (-2)
            int r4 = r4 + r7
        L3f:
            r5 = 1
            r7 = r5
            r5 = r9
        L42:
            int r6 = r6 + 1
            goto L27
        L45:
            if (r7 < r8) goto L4a
            int r7 = r7 + (-2)
            int r4 = r4 + r7
        L4a:
            int r3 = r3 + 1
            goto L22
        L4d:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.MaskUtil.applyMaskPenaltyRule1Internal(com.google.zxing.qrcode.encoder.ByteMatrix, boolean):int");
    }
}
