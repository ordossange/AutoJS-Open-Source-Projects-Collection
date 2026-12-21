package com.google.zxing.maxicode.decoder;

import com.google.zxing.common.BitMatrix;

/* JADX INFO: loaded from: classes2.dex */
final class BitMatrixParser {
    private static final int[][] BITNR;
    private final BitMatrix bitMatrix;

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
            Method dump skipped, instruction units count: 2348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.maxicode.decoder.BitMatrixParser.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    BitMatrixParser(com.google.zxing.common.BitMatrix r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.bitMatrix = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.maxicode.decoder.BitMatrixParser.<init>(com.google.zxing.common.BitMatrix):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    byte[] readCodewords() {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 144(0x90, float:2.02E-43)
            byte[] r0 = new byte[r0]
            com.google.zxing.common.BitMatrix r1 = r11.bitMatrix
            int r1 = r1.getHeight()
            com.google.zxing.common.BitMatrix r2 = r11.bitMatrix
            int r2 = r2.getWidth()
            r3 = 0
            r4 = r3
        L17:
            if (r4 >= r1) goto L42
            int[][] r5 = com.google.zxing.maxicode.decoder.BitMatrixParser.BITNR
            r5 = r5[r4]
            r6 = r3
        L1e:
            if (r6 >= r2) goto L3f
            r7 = r5[r6]
            if (r7 < 0) goto L3c
            com.google.zxing.common.BitMatrix r8 = r11.bitMatrix
            boolean r8 = r8.get(r6, r4)
            if (r8 == 0) goto L3c
            int r8 = r7 / 6
            r9 = r0[r8]
            int r7 = r7 % 6
            int r7 = 5 - r7
            r10 = 1
            int r7 = r10 << r7
            byte r7 = (byte) r7
            r7 = r7 | r9
            byte r7 = (byte) r7
            r0[r8] = r7
        L3c:
            int r6 = r6 + 1
            goto L1e
        L3f:
            int r4 = r4 + 1
            goto L17
        L42:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.maxicode.decoder.BitMatrixParser.readCodewords():byte[]");
    }
}
