package com.google.zxing.pdf417.encoder;

/* JADX INFO: loaded from: classes2.dex */
final class PDF417ErrorCorrection {
    private static final int[][] EC_COEFFICIENTS;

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
            Method dump skipped, instruction units count: 2142
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417ErrorCorrection.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private PDF417ErrorCorrection() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417ErrorCorrection.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int getErrorCorrectionCodewordCount(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r1 < 0) goto L10
            r0 = 8
            if (r1 > r0) goto L10
            r0 = 1
            int r1 = r1 + r0
            int r1 = r0 << r1
            return r1
        L10:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Error correction level must be between 0 and 8!"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417ErrorCorrection.getErrorCorrectionCodewordCount(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int getRecommendedMinimumErrorCorrectionLevel(int r1) throws com.google.zxing.WriterException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r1 <= 0) goto L27
            r0 = 40
            if (r1 > r0) goto Ld
            r1 = 2
            return r1
        Ld:
            r0 = 160(0xa0, float:2.24E-43)
            if (r1 > r0) goto L13
            r1 = 3
            return r1
        L13:
            r0 = 320(0x140, float:4.48E-43)
            if (r1 > r0) goto L19
            r1 = 4
            return r1
        L19:
            r0 = 863(0x35f, float:1.21E-42)
            if (r1 > r0) goto L1f
            r1 = 5
            return r1
        L1f:
            com.google.zxing.WriterException r1 = new com.google.zxing.WriterException
            java.lang.String r0 = "No recommendation possible"
            r1.<init>(r0)
            throw r1
        L27:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "n must be > 0"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417ErrorCorrection.getRecommendedMinimumErrorCorrectionLevel(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.lang.String generateErrorCorrection(java.lang.CharSequence r10, int r11) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = getErrorCorrectionCodewordCount(r11)
            char[] r1 = new char[r0]
            int r2 = r10.length()
            r3 = 0
            r4 = r3
        L11:
            r5 = 1
            if (r4 >= r2) goto L4c
            char r6 = r10.charAt(r4)
            int r7 = r0 + (-1)
            char r8 = r1[r7]
            int r6 = r6 + r8
            int r6 = r6 % 929
        L1f:
            if (r7 < r5) goto L39
            int[][] r8 = com.google.zxing.pdf417.encoder.PDF417ErrorCorrection.EC_COEFFICIENTS
            r8 = r8[r11]
            r8 = r8[r7]
            int r8 = r8 * r6
            int r8 = r8 % 929
            int r8 = 929 - r8
            int r9 = r7 + (-1)
            char r9 = r1[r9]
            int r9 = r9 + r8
            int r9 = r9 % 929
            char r8 = (char) r9
            r1[r7] = r8
            int r7 = r7 + (-1)
            goto L1f
        L39:
            int[][] r5 = com.google.zxing.pdf417.encoder.PDF417ErrorCorrection.EC_COEFFICIENTS
            r5 = r5[r11]
            r5 = r5[r3]
            int r6 = r6 * r5
            int r6 = r6 % 929
            int r5 = 929 - r6
            int r5 = r5 % 929
            char r5 = (char) r5
            r1[r3] = r5
            int r4 = r4 + 1
            goto L11
        L4c:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r0)
            int r0 = r0 - r5
        L52:
            if (r0 < 0) goto L65
            char r11 = r1[r0]
            if (r11 == 0) goto L5d
            int r11 = 929 - r11
            char r11 = (char) r11
            r1[r0] = r11
        L5d:
            char r11 = r1[r0]
            r10.append(r11)
            int r0 = r0 + (-1)
            goto L52
        L65:
            java.lang.String r10 = r10.toString()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417ErrorCorrection.generateErrorCorrection(java.lang.CharSequence, int):java.lang.String");
    }
}
