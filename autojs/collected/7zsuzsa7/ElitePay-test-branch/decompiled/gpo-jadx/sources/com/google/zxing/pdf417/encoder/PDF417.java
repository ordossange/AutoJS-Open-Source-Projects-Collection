package com.google.zxing.pdf417.encoder;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public final class PDF417 {
    private static final int[][] CODEWORD_TABLE;
    private static final float DEFAULT_MODULE_WIDTH = 0.357f;
    private static final float HEIGHT = 2.0f;
    private static final float PREFERRED_RATIO = 3.0f;
    private static final int START_PATTERN = 130728;
    private static final int STOP_PATTERN = 260649;
    private BarcodeMatrix barcodeMatrix;
    private boolean compact;
    private Compaction compaction;
    private Charset encoding;
    private int maxCols;
    private int maxRows;
    private int minCols;
    private int minRows;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int getNumberOfPadCodewords(int r1, int r2, int r3, int r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r3 = r3 * r4
            int r3 = r3 - r2
            int r2 = r1 + 1
            if (r3 <= r2) goto Lf
            int r3 = r3 - r1
            int r3 = r3 + (-1)
            goto L10
        Lf:
            r3 = 0
        L10:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417.getNumberOfPadCodewords(int, int, int, int):int");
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
            Method dump skipped, instruction units count: 5616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public PDF417() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.<init>(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public PDF417(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.compact = r2
            com.google.zxing.pdf417.encoder.Compaction r2 = com.google.zxing.pdf417.encoder.Compaction.AUTO
            r1.compaction = r2
            r2 = 0
            r1.encoding = r2
            r2 = 2
            r1.minCols = r2
            r0 = 30
            r1.maxCols = r0
            r1.maxRows = r0
            r1.minRows = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417.<init>(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.zxing.pdf417.encoder.BarcodeMatrix getBarcodeMatrix() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.pdf417.encoder.BarcodeMatrix r0 = r1.barcodeMatrix
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417.getBarcodeMatrix():com.google.zxing.pdf417.encoder.BarcodeMatrix");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int calculateNumberOfRows(int r2, int r3, int r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2 + 1
            int r2 = r2 + r3
            int r3 = r2 / r4
            int r0 = r3 + 1
            int r1 = r4 * r0
            int r2 = r2 + r4
            if (r1 < r2) goto L12
            goto L13
        L12:
            r3 = r0
        L13:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417.calculateNumberOfRows(int, int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void encodeChar(int r7, int r8, com.google.zxing.pdf417.encoder.BarcodeRow r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r8 + (-1)
            r1 = 1
            int r0 = r1 << r0
            r2 = r7 & r0
            r3 = 0
            if (r2 == 0) goto L11
            r2 = r1
            goto L12
        L11:
            r2 = r3
        L12:
            r4 = r3
            r5 = r4
        L14:
            if (r4 >= r8) goto L2c
            r6 = r7 & r0
            if (r6 == 0) goto L1c
            r6 = r1
            goto L1d
        L1c:
            r6 = r3
        L1d:
            if (r2 != r6) goto L22
            int r5 = r5 + 1
            goto L27
        L22:
            r9.addBar(r2, r5)
            r5 = r1
            r2 = r6
        L27:
            int r0 = r0 >> 1
            int r4 = r4 + 1
            goto L14
        L2c:
            r9.addBar(r2, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417.encodeChar(int, int, com.google.zxing.pdf417.encoder.BarcodeRow):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void encodeLowLevel(java.lang.CharSequence r11, int r12, int r13, int r14, com.google.zxing.pdf417.encoder.BarcodeMatrix r15) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r0
            r2 = r1
        L8:
            if (r1 >= r13) goto L9a
            int r3 = r1 % 3
            r15.startRow()
            r4 = 130728(0x1fea8, float:1.83189E-40)
            com.google.zxing.pdf417.encoder.BarcodeRow r5 = r15.getCurrentRow()
            r6 = 17
            encodeChar(r4, r6, r5)
            r4 = 1
            if (r3 != 0) goto L2b
            int r5 = r1 / 3
            int r5 = r5 * 30
            int r7 = r13 + (-1)
            int r7 = r7 / 3
            int r7 = r7 + r5
            int r8 = r12 + (-1)
        L29:
            int r5 = r5 + r8
            goto L4b
        L2b:
            if (r3 != r4) goto L3c
            int r5 = r1 / 3
            int r5 = r5 * 30
            int r7 = r14 * 3
            int r7 = r7 + r5
            int r8 = r13 + (-1)
            int r9 = r8 % 3
            int r7 = r7 + r9
            int r8 = r8 / 3
            goto L29
        L3c:
            int r5 = r1 / 3
            int r5 = r5 * 30
            int r7 = r12 + (-1)
            int r7 = r7 + r5
            int r8 = r14 * 3
            int r5 = r5 + r8
            int r8 = r13 + (-1)
            int r8 = r8 % 3
            goto L29
        L4b:
            int[][] r8 = com.google.zxing.pdf417.encoder.PDF417.CODEWORD_TABLE
            r8 = r8[r3]
            r7 = r8[r7]
            com.google.zxing.pdf417.encoder.BarcodeRow r8 = r15.getCurrentRow()
            encodeChar(r7, r6, r8)
            r7 = r0
        L59:
            if (r7 >= r12) goto L71
            int[][] r8 = com.google.zxing.pdf417.encoder.PDF417.CODEWORD_TABLE
            r8 = r8[r3]
            char r9 = r11.charAt(r2)
            r8 = r8[r9]
            com.google.zxing.pdf417.encoder.BarcodeRow r9 = r15.getCurrentRow()
            encodeChar(r8, r6, r9)
            int r2 = r2 + 1
            int r7 = r7 + 1
            goto L59
        L71:
            boolean r7 = r10.compact
            r8 = 260649(0x3fa29, float:3.65247E-40)
            if (r7 == 0) goto L80
            com.google.zxing.pdf417.encoder.BarcodeRow r3 = r15.getCurrentRow()
            encodeChar(r8, r4, r3)
            goto L96
        L80:
            int[][] r4 = com.google.zxing.pdf417.encoder.PDF417.CODEWORD_TABLE
            r3 = r4[r3]
            r3 = r3[r5]
            com.google.zxing.pdf417.encoder.BarcodeRow r4 = r15.getCurrentRow()
            encodeChar(r3, r6, r4)
            r3 = 18
            com.google.zxing.pdf417.encoder.BarcodeRow r4 = r15.getCurrentRow()
            encodeChar(r8, r3, r4)
        L96:
            int r1 = r1 + 1
            goto L8
        L9a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417.encodeLowLevel(java.lang.CharSequence, int, int, int, com.google.zxing.pdf417.encoder.BarcodeMatrix):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void generateBarcodeLogic(java.lang.String r12, int r13) throws com.google.zxing.WriterException {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = com.google.zxing.pdf417.encoder.PDF417ErrorCorrection.getErrorCorrectionCodewordCount(r13)
            com.google.zxing.pdf417.encoder.Compaction r1 = r11.compaction
            java.nio.charset.Charset r2 = r11.encoding
            java.lang.String r1 = com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.encodeHighLevel(r12, r1, r2)
            int r2 = r1.length()
            int[] r3 = r11.determineDimensions(r2, r0)
            r4 = 0
            r7 = r3[r4]
            r5 = 1
            r8 = r3[r5]
            int r3 = getNumberOfPadCodewords(r2, r0, r7, r8)
            int r0 = r0 + r2
            int r0 = r0 + r5
            r6 = 929(0x3a1, float:1.302E-42)
            if (r0 > r6) goto L67
            int r2 = r2 + r3
            int r2 = r2 + r5
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>(r2)
            char r0 = (char) r2
            r12.append(r0)
            r12.append(r1)
        L37:
            if (r4 >= r3) goto L41
            r0 = 900(0x384, float:1.261E-42)
            r12.append(r0)
            int r4 = r4 + 1
            goto L37
        L41:
            java.lang.String r12 = r12.toString()
            java.lang.String r0 = com.google.zxing.pdf417.encoder.PDF417ErrorCorrection.generateErrorCorrection(r12, r13)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r12 = r1.append(r12)
            java.lang.StringBuilder r12 = r12.append(r0)
            java.lang.String r6 = r12.toString()
            com.google.zxing.pdf417.encoder.BarcodeMatrix r10 = new com.google.zxing.pdf417.encoder.BarcodeMatrix
            r10.<init>(r8, r7)
            r11.barcodeMatrix = r10
            r5 = r11
            r9 = r13
            r5.encodeLowLevel(r6, r7, r8, r9, r10)
            return
        L67:
            com.google.zxing.WriterException r13 = new com.google.zxing.WriterException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Encoded message contains to many code words, message to big ("
            r0.<init>(r1)
            int r12 = r12.length()
            java.lang.StringBuilder r12 = r0.append(r12)
            java.lang.String r0 = " bytes)"
            java.lang.StringBuilder r12 = r12.append(r0)
            java.lang.String r12 = r12.toString()
            r13.<init>(r12)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417.generateBarcodeLogic(java.lang.String, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int[] determineDimensions(int r11, int r12) throws com.google.zxing.WriterException {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r10.minCols
            r1 = 0
            r2 = 0
        L9:
            int r3 = r10.maxCols
            r4 = 0
            r5 = 2
            r6 = 1
            if (r0 > r3) goto L4c
            int r3 = calculateNumberOfRows(r11, r12, r0)
            int r7 = r10.minRows
            if (r3 >= r7) goto L19
            goto L4c
        L19:
            int r7 = r10.maxRows
            if (r3 <= r7) goto L1e
            goto L49
        L1e:
            int r7 = r0 * 17
            int r7 = r7 + 69
            float r7 = (float) r7
            r8 = 1052166324(0x3eb6c8b4, float:0.357)
            float r7 = r7 * r8
            float r8 = (float) r3
            r9 = 1073741824(0x40000000, float:2.0)
            float r8 = r8 * r9
            float r7 = r7 / r8
            if (r2 == 0) goto L41
            r8 = 1077936128(0x40400000, float:3.0)
            float r9 = r7 - r8
            float r9 = java.lang.Math.abs(r9)
            float r8 = r1 - r8
            float r8 = java.lang.Math.abs(r8)
            int r8 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
            if (r8 <= 0) goto L41
            goto L49
        L41:
            int[] r1 = new int[r5]
            r1[r4] = r0
            r1[r6] = r3
            r2 = r1
            r1 = r7
        L49:
            int r0 = r0 + 1
            goto L9
        L4c:
            if (r2 != 0) goto L60
            int r0 = r10.minCols
            int r11 = calculateNumberOfRows(r11, r12, r0)
            int r12 = r10.minRows
            if (r11 >= r12) goto L60
            int[] r2 = new int[r5]
            int r11 = r10.minCols
            r2[r4] = r11
            r2[r6] = r12
        L60:
            if (r2 == 0) goto L63
            return r2
        L63:
            com.google.zxing.WriterException r11 = new com.google.zxing.WriterException
            java.lang.String r12 = "Unable to fit message in columns"
            r11.<init>(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417.determineDimensions(int, int):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setDimensions(int r2, int r3, int r4, int r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.maxCols = r2
            r1.minCols = r3
            r1.maxRows = r4
            r1.minRows = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417.setDimensions(int, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setCompaction(com.google.zxing.pdf417.encoder.Compaction r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.compaction = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417.setCompaction(com.google.zxing.pdf417.encoder.Compaction):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setCompact(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.compact = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417.setCompact(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setEncoding(java.nio.charset.Charset r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.encoding = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417.setEncoding(java.nio.charset.Charset):void");
    }
}
