package com.google.zxing.oned;

/* JADX INFO: loaded from: classes2.dex */
public final class EAN8Writer extends UPCEANWriter {
    private static final int CODE_WIDTH = 67;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public EAN8Writer() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.EAN8Writer.<init>():void");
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
            com.google.zxing.BarcodeFormat r0 = com.google.zxing.BarcodeFormat.EAN_8
            if (r3 != r0) goto Le
            com.google.zxing.common.BitMatrix r2 = super.encode(r2, r3, r4, r5, r6)
            return r2
        Le:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Can only encode EAN_8, but got "
            r4.<init>(r5)
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.EAN8Writer.encode(java.lang.String, com.google.zxing.BarcodeFormat, int, int, java.util.Map):com.google.zxing.common.BitMatrix");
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
    public boolean[] encode(java.lang.String r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r8.length()
            r1 = 8
            if (r0 != r1) goto L58
            r0 = 67
            boolean[] r0 = new boolean[r0]
            int[] r1 = com.google.zxing.oned.UPCEANReader.START_END_PATTERN
            r2 = 0
            r3 = 1
            int r1 = appendPattern(r0, r2, r1, r3)
            r4 = r2
        L1a:
            r5 = 3
            if (r4 > r5) goto L32
            int r5 = r4 + 1
            java.lang.String r4 = r8.substring(r4, r5)
            int r4 = java.lang.Integer.parseInt(r4)
            int[][] r6 = com.google.zxing.oned.UPCEANReader.L_PATTERNS
            r4 = r6[r4]
            int r4 = appendPattern(r0, r1, r4, r2)
            int r1 = r1 + r4
            r4 = r5
            goto L1a
        L32:
            int[] r4 = com.google.zxing.oned.UPCEANReader.MIDDLE_PATTERN
            int r2 = appendPattern(r0, r1, r4, r2)
            int r1 = r1 + r2
            r2 = 4
        L3a:
            r4 = 7
            if (r2 > r4) goto L52
            int r4 = r2 + 1
            java.lang.String r2 = r8.substring(r2, r4)
            int r2 = java.lang.Integer.parseInt(r2)
            int[][] r5 = com.google.zxing.oned.UPCEANReader.L_PATTERNS
            r2 = r5[r2]
            int r2 = appendPattern(r0, r1, r2, r3)
            int r1 = r1 + r2
            r2 = r4
            goto L3a
        L52:
            int[] r8 = com.google.zxing.oned.UPCEANReader.START_END_PATTERN
            appendPattern(r0, r1, r8, r3)
            return r0
        L58:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Requested contents should be 8 digits long, but got "
            r1.<init>(r2)
            int r8 = r8.length()
            java.lang.StringBuilder r8 = r1.append(r8)
            java.lang.String r8 = r8.toString()
            r0.<init>(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.EAN8Writer.encode(java.lang.String):boolean[]");
    }
}
