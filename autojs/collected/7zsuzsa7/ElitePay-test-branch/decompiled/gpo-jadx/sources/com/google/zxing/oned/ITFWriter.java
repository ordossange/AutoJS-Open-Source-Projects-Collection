package com.google.zxing.oned;

/* JADX INFO: loaded from: classes2.dex */
public final class ITFWriter extends OneDimensionalCodeWriter {
    private static final int[] END_PATTERN;
    private static final int[] START_PATTERN;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ITFWriter() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.ITFWriter.<init>():void");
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
            r0 = 1
            int[] r1 = new int[]{r0, r0, r0, r0}
            com.google.zxing.oned.ITFWriter.START_PATTERN = r1
            r1 = 3
            int[] r0 = new int[]{r1, r0, r0}
            com.google.zxing.oned.ITFWriter.END_PATTERN = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.ITFWriter.<clinit>():void");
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
            com.google.zxing.BarcodeFormat r0 = com.google.zxing.BarcodeFormat.ITF
            if (r3 != r0) goto Le
            com.google.zxing.common.BitMatrix r2 = super.encode(r2, r3, r4, r5, r6)
            return r2
        Le:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Can only encode ITF, but got "
            r4.<init>(r5)
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.ITFWriter.encode(java.lang.String, com.google.zxing.BarcodeFormat, int, int, java.util.Map):com.google.zxing.common.BitMatrix");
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
    public boolean[] encode(java.lang.String r13) {
        /*
            r12 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r13.length()
            int r1 = r0 % 2
            if (r1 != 0) goto L77
            r1 = 80
            if (r0 > r1) goto L62
            int r1 = r0 * 9
            int r1 = r1 + 9
            boolean[] r1 = new boolean[r1]
            int[] r2 = com.google.zxing.oned.ITFWriter.START_PATTERN
            r3 = 0
            r4 = 1
            int r2 = appendPattern(r1, r3, r2, r4)
            r5 = r3
        L20:
            if (r5 >= r0) goto L5c
            char r6 = r13.charAt(r5)
            r7 = 10
            int r6 = java.lang.Character.digit(r6, r7)
            int r8 = r5 + 1
            char r8 = r13.charAt(r8)
            int r7 = java.lang.Character.digit(r8, r7)
            r8 = 18
            int[] r8 = new int[r8]
            r9 = r3
        L3b:
            r10 = 5
            if (r9 >= r10) goto L54
            int r10 = r9 * 2
            int[][] r11 = com.google.zxing.oned.ITFReader.PATTERNS
            r11 = r11[r6]
            r11 = r11[r9]
            r8[r10] = r11
            int r10 = r10 + r4
            int[][] r11 = com.google.zxing.oned.ITFReader.PATTERNS
            r11 = r11[r7]
            r11 = r11[r9]
            r8[r10] = r11
            int r9 = r9 + 1
            goto L3b
        L54:
            int r6 = appendPattern(r1, r2, r8, r4)
            int r2 = r2 + r6
            int r5 = r5 + 2
            goto L20
        L5c:
            int[] r13 = com.google.zxing.oned.ITFWriter.END_PATTERN
            appendPattern(r1, r2, r13, r4)
            return r1
        L62:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Requested contents should be less than 80 digits long, but got "
            r1.<init>(r2)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r0 = r0.toString()
            r13.<init>(r0)
            throw r13
        L77:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "The lenght of the input should be even"
            r13.<init>(r0)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.ITFWriter.encode(java.lang.String):boolean[]");
    }
}
