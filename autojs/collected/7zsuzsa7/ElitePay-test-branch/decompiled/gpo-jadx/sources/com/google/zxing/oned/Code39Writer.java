package com.google.zxing.oned;

/* JADX INFO: loaded from: classes2.dex */
public final class Code39Writer extends OneDimensionalCodeWriter {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Code39Writer() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.Code39Writer.<init>():void");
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
            com.google.zxing.BarcodeFormat r0 = com.google.zxing.BarcodeFormat.CODE_39
            if (r3 != r0) goto Le
            com.google.zxing.common.BitMatrix r2 = super.encode(r2, r3, r4, r5, r6)
            return r2
        Le:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Can only encode CODE_39, but got "
            r4.<init>(r5)
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.Code39Writer.encode(java.lang.String, com.google.zxing.BarcodeFormat, int, int, java.util.Map):com.google.zxing.common.BitMatrix");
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
            r1 = 80
            if (r0 > r1) goto L8e
            r1 = 9
            int[] r2 = new int[r1]
            int r3 = r0 + 25
            r4 = 0
            r5 = r4
        L15:
            java.lang.String r6 = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. *$/+%"
            if (r5 >= r0) goto L4b
            char r7 = r13.charAt(r5)
            int r6 = r6.indexOf(r7)
            if (r6 < 0) goto L36
            int[] r7 = com.google.zxing.oned.Code39Reader.CHARACTER_ENCODINGS
            r6 = r7[r6]
            toIntArray(r6, r2)
            r6 = r4
        L2b:
            if (r6 >= r1) goto L33
            r7 = r2[r6]
            int r3 = r3 + r7
            int r6 = r6 + 1
            goto L2b
        L33:
            int r5 = r5 + 1
            goto L15
        L36:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Bad contents: "
            r1.<init>(r2)
            java.lang.StringBuilder r13 = r1.append(r13)
            java.lang.String r13 = r13.toString()
            r0.<init>(r13)
            throw r0
        L4b:
            boolean[] r1 = new boolean[r3]
            int[] r3 = com.google.zxing.oned.Code39Reader.CHARACTER_ENCODINGS
            r5 = 39
            r3 = r3[r5]
            toIntArray(r3, r2)
            r3 = 1
            int r7 = appendPattern(r1, r4, r2, r3)
            int[] r8 = new int[]{r3}
            int r9 = appendPattern(r1, r7, r8, r4)
            int r7 = r7 + r9
            r9 = r4
        L65:
            if (r9 >= r0) goto L83
            char r10 = r13.charAt(r9)
            int r10 = r6.indexOf(r10)
            int[] r11 = com.google.zxing.oned.Code39Reader.CHARACTER_ENCODINGS
            r10 = r11[r10]
            toIntArray(r10, r2)
            int r10 = appendPattern(r1, r7, r2, r3)
            int r7 = r7 + r10
            int r10 = appendPattern(r1, r7, r8, r4)
            int r7 = r7 + r10
            int r9 = r9 + 1
            goto L65
        L83:
            int[] r13 = com.google.zxing.oned.Code39Reader.CHARACTER_ENCODINGS
            r13 = r13[r5]
            toIntArray(r13, r2)
            appendPattern(r1, r7, r2, r3)
            return r1
        L8e:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Requested contents should be less than 80 digits long, but got "
            r1.<init>(r2)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r0 = r0.toString()
            r13.<init>(r0)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.Code39Writer.encode(java.lang.String):boolean[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void toIntArray(int r3, int[] r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            r1 = 9
            if (r0 >= r1) goto L19
            int r1 = 8 - r0
            r2 = 1
            int r1 = r2 << r1
            r1 = r1 & r3
            if (r1 != 0) goto L13
            goto L14
        L13:
            r2 = 2
        L14:
            r4[r0] = r2
            int r0 = r0 + 1
            goto L6
        L19:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.Code39Writer.toIntArray(int, int[]):void");
    }
}
