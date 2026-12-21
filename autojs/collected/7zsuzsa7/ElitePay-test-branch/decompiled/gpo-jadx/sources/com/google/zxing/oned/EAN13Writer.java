package com.google.zxing.oned;

/* JADX INFO: loaded from: classes2.dex */
public final class EAN13Writer extends UPCEANWriter {
    private static final int CODE_WIDTH = 95;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public EAN13Writer() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.EAN13Writer.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.oned.OneDimensionalCodeWriter, com.google.zxing.Writer
    public com.google.zxing.common.BitMatrix encode(java.lang.String r2, com.google.zxing.BarcodeFormat r3, int r4, int r5, java.util.Map<com.google.zxing.EncodeHintType, ?> r6) throws com.google.zxing.WriterException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.BarcodeFormat r0 = com.google.zxing.BarcodeFormat.EAN_13
            if (r3 != r0) goto Le
            com.google.zxing.common.BitMatrix r2 = super.encode(r2, r3, r4, r5, r6)
            return r2
        Le:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Can only encode EAN_13, but got "
            r4.<init>(r5)
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.EAN13Writer.encode(java.lang.String, com.google.zxing.BarcodeFormat, int, int, java.util.Map):com.google.zxing.common.BitMatrix");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.oned.OneDimensionalCodeWriter
    public boolean[] encode(java.lang.String r9) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r9.length()
            r1 = 13
            if (r0 != r1) goto L84
            boolean r0 = com.google.zxing.oned.UPCEANReader.checkStandardUPCEANChecksum(r9)     // Catch: com.google.zxing.FormatException -> L7c
            if (r0 == 0) goto L74
            r0 = 0
            r1 = 1
            java.lang.String r2 = r9.substring(r0, r1)
            int r2 = java.lang.Integer.parseInt(r2)
            int[] r3 = com.google.zxing.oned.EAN13Reader.FIRST_DIGIT_ENCODINGS
            r2 = r3[r2]
            r3 = 95
            boolean[] r3 = new boolean[r3]
            int[] r4 = com.google.zxing.oned.UPCEANReader.START_END_PATTERN
            int r4 = appendPattern(r3, r0, r4, r1)
            r5 = r1
        L2c:
            r6 = 6
            if (r5 > r6) goto L4d
            int r6 = r5 + 1
            java.lang.String r7 = r9.substring(r5, r6)
            int r7 = java.lang.Integer.parseInt(r7)
            int r5 = 6 - r5
            int r5 = r2 >> r5
            r5 = r5 & r1
            if (r5 != r1) goto L42
            int r7 = r7 + 10
        L42:
            int[][] r5 = com.google.zxing.oned.UPCEANReader.L_AND_G_PATTERNS
            r5 = r5[r7]
            int r5 = appendPattern(r3, r4, r5, r0)
            int r4 = r4 + r5
            r5 = r6
            goto L2c
        L4d:
            int[] r2 = com.google.zxing.oned.UPCEANReader.MIDDLE_PATTERN
            int r0 = appendPattern(r3, r4, r2, r0)
            int r4 = r4 + r0
            r0 = 7
        L55:
            r2 = 12
            if (r0 > r2) goto L6e
            int r2 = r0 + 1
            java.lang.String r0 = r9.substring(r0, r2)
            int r0 = java.lang.Integer.parseInt(r0)
            int[][] r5 = com.google.zxing.oned.UPCEANReader.L_PATTERNS
            r0 = r5[r0]
            int r0 = appendPattern(r3, r4, r0, r1)
            int r4 = r4 + r0
            r0 = r2
            goto L55
        L6e:
            int[] r9 = com.google.zxing.oned.UPCEANReader.START_END_PATTERN
            appendPattern(r3, r4, r9, r1)
            return r3
        L74:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException     // Catch: com.google.zxing.FormatException -> L7c
            java.lang.String r0 = "Contents do not pass checksum"
            r9.<init>(r0)     // Catch: com.google.zxing.FormatException -> L7c
            throw r9     // Catch: com.google.zxing.FormatException -> L7c
        L7c:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Illegal contents"
            r9.<init>(r0)
            throw r9
        L84:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Requested contents should be 13 digits long, but got "
            r1.<init>(r2)
            int r9 = r9.length()
            java.lang.StringBuilder r9 = r1.append(r9)
            java.lang.String r9 = r9.toString()
            r0.<init>(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.EAN13Writer.encode(java.lang.String):boolean[]");
    }
}
