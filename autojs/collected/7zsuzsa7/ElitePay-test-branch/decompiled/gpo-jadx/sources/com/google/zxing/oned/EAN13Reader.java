package com.google.zxing.oned;

/* JADX INFO: loaded from: classes2.dex */
public final class EAN13Reader extends UPCEANReader {
    static final int[] FIRST_DIGIT_ENCODINGS;
    private final int[] decodeMiddleCounters;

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
            r0 = 10
            int[] r0 = new int[r0]
            r0 = {x0010: FILL_ARRAY_DATA , data: [0, 11, 13, 14, 19, 25, 28, 21, 22, 26} // fill-array
            com.google.zxing.oned.EAN13Reader.FIRST_DIGIT_ENCODINGS = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.EAN13Reader.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public EAN13Reader() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = 4
            int[] r0 = new int[r0]
            r1.decodeMiddleCounters = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.EAN13Reader.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.oned.UPCEANReader
    protected int decodeMiddle(com.google.zxing.common.BitArray r11, int[] r12, java.lang.StringBuilder r13) throws com.google.zxing.NotFoundException {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r10.decodeMiddleCounters
            r1 = 0
            r0[r1] = r1
            r2 = 1
            r0[r2] = r1
            r3 = 2
            r0[r3] = r1
            r3 = 3
            r0[r3] = r1
            int r3 = r11.getSize()
            r12 = r12[r2]
            r4 = r1
            r5 = r4
        L1b:
            r6 = 6
            if (r4 >= r6) goto L44
            if (r12 >= r3) goto L44
            int[][] r6 = com.google.zxing.oned.EAN13Reader.L_AND_G_PATTERNS
            int r6 = decodeDigit(r11, r0, r12, r6)
            int r7 = r6 % 10
            int r7 = r7 + 48
            char r7 = (char) r7
            r13.append(r7)
            int r7 = r0.length
            r8 = r1
        L30:
            if (r8 >= r7) goto L38
            r9 = r0[r8]
            int r12 = r12 + r9
            int r8 = r8 + 1
            goto L30
        L38:
            r7 = 10
            if (r6 < r7) goto L41
            int r6 = 5 - r4
            int r6 = r2 << r6
            r5 = r5 | r6
        L41:
            int r4 = r4 + 1
            goto L1b
        L44:
            determineFirstDigit(r13, r5)
            int[] r4 = com.google.zxing.oned.EAN13Reader.MIDDLE_PATTERN
            int[] r12 = findGuardPattern(r11, r12, r2, r4)
            r12 = r12[r2]
            r2 = r1
        L50:
            if (r2 >= r6) goto L6d
            if (r12 >= r3) goto L6d
            int[][] r4 = com.google.zxing.oned.EAN13Reader.L_PATTERNS
            int r4 = decodeDigit(r11, r0, r12, r4)
            int r4 = r4 + 48
            char r4 = (char) r4
            r13.append(r4)
            int r4 = r0.length
            r5 = r1
        L62:
            if (r5 >= r4) goto L6a
            r7 = r0[r5]
            int r12 = r12 + r7
            int r5 = r5 + 1
            goto L62
        L6a:
            int r2 = r2 + 1
            goto L50
        L6d:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.EAN13Reader.decodeMiddle(com.google.zxing.common.BitArray, int[], java.lang.StringBuilder):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.oned.UPCEANReader
    com.google.zxing.BarcodeFormat getBarcodeFormat() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.BarcodeFormat r0 = com.google.zxing.BarcodeFormat.EAN_13
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.EAN13Reader.getBarcodeFormat():com.google.zxing.BarcodeFormat");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void determineFirstDigit(java.lang.StringBuilder r3, int r4) throws com.google.zxing.NotFoundException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r0
        L7:
            r2 = 10
            if (r1 >= r2) goto L1b
            int[] r2 = com.google.zxing.oned.EAN13Reader.FIRST_DIGIT_ENCODINGS
            r2 = r2[r1]
            if (r4 != r2) goto L18
            int r1 = r1 + 48
            char r4 = (char) r1
            r3.insert(r0, r4)
            return
        L18:
            int r1 = r1 + 1
            goto L7
        L1b:
            com.google.zxing.NotFoundException r3 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.EAN13Reader.determineFirstDigit(java.lang.StringBuilder, int):void");
    }
}
