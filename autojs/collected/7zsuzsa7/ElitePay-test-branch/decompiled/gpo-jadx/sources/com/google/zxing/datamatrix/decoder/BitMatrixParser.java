package com.google.zxing.datamatrix.decoder;

import com.google.zxing.common.BitMatrix;

/* JADX INFO: loaded from: classes2.dex */
final class BitMatrixParser {
    private final BitMatrix mappingBitMatrix;
    private final BitMatrix readMappingMatrix;
    private final Version version;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    BitMatrixParser(com.google.zxing.common.BitMatrix r3) throws com.google.zxing.FormatException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            int r0 = r3.getHeight()
            r1 = 8
            if (r0 < r1) goto L34
            r1 = 144(0x90, float:2.02E-43)
            if (r0 > r1) goto L34
            r0 = r0 & 1
            if (r0 != 0) goto L34
            com.google.zxing.datamatrix.decoder.Version r0 = readVersion(r3)
            r2.version = r0
            com.google.zxing.common.BitMatrix r3 = r2.extractDataRegion(r3)
            r2.mappingBitMatrix = r3
            com.google.zxing.common.BitMatrix r0 = new com.google.zxing.common.BitMatrix
            int r1 = r3.getWidth()
            int r3 = r3.getHeight()
            r0.<init>(r1, r3)
            r2.readMappingMatrix = r0
            return
        L34:
            com.google.zxing.FormatException r3 = com.google.zxing.FormatException.getFormatInstance()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.BitMatrixParser.<init>(com.google.zxing.common.BitMatrix):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.zxing.datamatrix.decoder.Version getVersion() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.datamatrix.decoder.Version r0 = r1.version
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.BitMatrixParser.getVersion():com.google.zxing.datamatrix.decoder.Version");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.datamatrix.decoder.Version readVersion(com.google.zxing.common.BitMatrix r1) throws com.google.zxing.FormatException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.getHeight()
            int r1 = r1.getWidth()
            com.google.zxing.datamatrix.decoder.Version r1 = com.google.zxing.datamatrix.decoder.Version.getVersionForDimensions(r0, r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.BitMatrixParser.readVersion(com.google.zxing.common.BitMatrix):com.google.zxing.datamatrix.decoder.Version");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    byte[] readCodewords() throws com.google.zxing.FormatException {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.BitMatrixParser.readCodewords():byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean readModule(int r2, int r3, int r4, int r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 >= 0) goto Lf
            int r2 = r2 + r4
            int r4 = r4 + 4
            r4 = r4 & 7
            int r4 = 4 - r4
            int r3 = r3 + r4
        Lf:
            if (r3 >= 0) goto L19
            int r3 = r3 + r5
            int r5 = r5 + 4
            r4 = r5 & 7
            int r4 = 4 - r4
            int r2 = r2 + r4
        L19:
            com.google.zxing.common.BitMatrix r4 = r1.readMappingMatrix
            r4.set(r3, r2)
            com.google.zxing.common.BitMatrix r4 = r1.mappingBitMatrix
            boolean r2 = r4.get(r3, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.BitMatrixParser.readModule(int, int, int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int readUtah(int r6, int r7, int r8, int r9) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6 + (-2)
            int r1 = r7 + (-2)
            boolean r2 = r5.readModule(r0, r1, r8, r9)
            int r2 = r2 << 1
            int r3 = r7 + (-1)
            boolean r0 = r5.readModule(r0, r3, r8, r9)
            if (r0 == 0) goto L19
            r2 = r2 | 1
        L19:
            int r0 = r2 << 1
            int r2 = r6 + (-1)
            boolean r4 = r5.readModule(r2, r1, r8, r9)
            if (r4 == 0) goto L25
            r0 = r0 | 1
        L25:
            int r0 = r0 << 1
            boolean r4 = r5.readModule(r2, r3, r8, r9)
            if (r4 == 0) goto L2f
            r0 = r0 | 1
        L2f:
            int r0 = r0 << 1
            boolean r2 = r5.readModule(r2, r7, r8, r9)
            if (r2 == 0) goto L39
            r0 = r0 | 1
        L39:
            int r0 = r0 << 1
            boolean r1 = r5.readModule(r6, r1, r8, r9)
            if (r1 == 0) goto L43
            r0 = r0 | 1
        L43:
            int r0 = r0 << 1
            boolean r1 = r5.readModule(r6, r3, r8, r9)
            if (r1 == 0) goto L4d
            r0 = r0 | 1
        L4d:
            int r0 = r0 << 1
            boolean r6 = r5.readModule(r6, r7, r8, r9)
            if (r6 == 0) goto L57
            r0 = r0 | 1
        L57:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.BitMatrixParser.readUtah(int, int, int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int readCorner1(int r6, int r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6 + (-1)
            r1 = 0
            boolean r2 = r5.readModule(r0, r1, r6, r7)
            r3 = 1
            int r2 = r2 << r3
            boolean r4 = r5.readModule(r0, r3, r6, r7)
            if (r4 == 0) goto L16
            r2 = r2 | 1
        L16:
            int r2 = r2 << r3
            r4 = 2
            boolean r0 = r5.readModule(r0, r4, r6, r7)
            if (r0 == 0) goto L20
            r2 = r2 | 1
        L20:
            int r0 = r2 << 1
            int r2 = r7 + (-2)
            boolean r2 = r5.readModule(r1, r2, r6, r7)
            if (r2 == 0) goto L2c
            r0 = r0 | 1
        L2c:
            int r0 = r0 << r3
            int r2 = r7 + (-1)
            boolean r1 = r5.readModule(r1, r2, r6, r7)
            if (r1 == 0) goto L37
            r0 = r0 | 1
        L37:
            int r0 = r0 << r3
            boolean r1 = r5.readModule(r3, r2, r6, r7)
            if (r1 == 0) goto L40
            r0 = r0 | 1
        L40:
            int r0 = r0 << r3
            boolean r1 = r5.readModule(r4, r2, r6, r7)
            if (r1 == 0) goto L49
            r0 = r0 | 1
        L49:
            int r0 = r0 << r3
            r1 = 3
            boolean r6 = r5.readModule(r1, r2, r6, r7)
            if (r6 == 0) goto L53
            r0 = r0 | 1
        L53:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.BitMatrixParser.readCorner1(int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int readCorner2(int r5, int r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5 + (-3)
            r1 = 0
            boolean r0 = r4.readModule(r0, r1, r5, r6)
            r2 = 1
            int r0 = r0 << r2
            int r3 = r5 + (-2)
            boolean r3 = r4.readModule(r3, r1, r5, r6)
            if (r3 == 0) goto L18
            r0 = r0 | 1
        L18:
            int r0 = r0 << r2
            int r3 = r5 + (-1)
            boolean r3 = r4.readModule(r3, r1, r5, r6)
            if (r3 == 0) goto L23
            r0 = r0 | 1
        L23:
            int r0 = r0 << r2
            int r3 = r6 + (-4)
            boolean r3 = r4.readModule(r1, r3, r5, r6)
            if (r3 == 0) goto L2e
            r0 = r0 | 1
        L2e:
            int r0 = r0 << r2
            int r3 = r6 + (-3)
            boolean r3 = r4.readModule(r1, r3, r5, r6)
            if (r3 == 0) goto L39
            r0 = r0 | 1
        L39:
            int r0 = r0 << r2
            int r3 = r6 + (-2)
            boolean r3 = r4.readModule(r1, r3, r5, r6)
            if (r3 == 0) goto L44
            r0 = r0 | 1
        L44:
            int r0 = r0 << r2
            int r3 = r6 + (-1)
            boolean r1 = r4.readModule(r1, r3, r5, r6)
            if (r1 == 0) goto L4f
            r0 = r0 | 1
        L4f:
            int r0 = r0 << r2
            boolean r5 = r4.readModule(r2, r3, r5, r6)
            if (r5 == 0) goto L58
            r0 = r0 | 1
        L58:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.BitMatrixParser.readCorner2(int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int readCorner3(int r8, int r9) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r8 + (-1)
            r1 = 0
            boolean r2 = r7.readModule(r0, r1, r8, r9)
            r3 = 1
            int r2 = r2 << r3
            int r4 = r9 + (-1)
            boolean r0 = r7.readModule(r0, r4, r8, r9)
            if (r0 == 0) goto L18
            r2 = r2 | 1
        L18:
            int r0 = r2 << 1
            int r2 = r9 + (-3)
            boolean r5 = r7.readModule(r1, r2, r8, r9)
            if (r5 == 0) goto L24
            r0 = r0 | 1
        L24:
            int r0 = r0 << r3
            int r5 = r9 + (-2)
            boolean r6 = r7.readModule(r1, r5, r8, r9)
            if (r6 == 0) goto L2f
            r0 = r0 | 1
        L2f:
            int r0 = r0 << r3
            boolean r1 = r7.readModule(r1, r4, r8, r9)
            if (r1 == 0) goto L38
            r0 = r0 | 1
        L38:
            int r0 = r0 << r3
            boolean r1 = r7.readModule(r3, r2, r8, r9)
            if (r1 == 0) goto L41
            r0 = r0 | 1
        L41:
            int r0 = r0 << r3
            boolean r1 = r7.readModule(r3, r5, r8, r9)
            if (r1 == 0) goto L4a
            r0 = r0 | 1
        L4a:
            int r0 = r0 << r3
            boolean r8 = r7.readModule(r3, r4, r8, r9)
            if (r8 == 0) goto L53
            r0 = r0 | 1
        L53:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.BitMatrixParser.readCorner3(int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int readCorner4(int r5, int r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5 + (-3)
            r1 = 0
            boolean r0 = r4.readModule(r0, r1, r5, r6)
            r2 = 1
            int r0 = r0 << r2
            int r3 = r5 + (-2)
            boolean r3 = r4.readModule(r3, r1, r5, r6)
            if (r3 == 0) goto L18
            r0 = r0 | 1
        L18:
            int r0 = r0 << r2
            int r3 = r5 + (-1)
            boolean r3 = r4.readModule(r3, r1, r5, r6)
            if (r3 == 0) goto L23
            r0 = r0 | 1
        L23:
            int r0 = r0 << r2
            int r3 = r6 + (-2)
            boolean r3 = r4.readModule(r1, r3, r5, r6)
            if (r3 == 0) goto L2e
            r0 = r0 | 1
        L2e:
            int r0 = r0 << r2
            int r3 = r6 + (-1)
            boolean r1 = r4.readModule(r1, r3, r5, r6)
            if (r1 == 0) goto L39
            r0 = r0 | 1
        L39:
            int r0 = r0 << r2
            boolean r1 = r4.readModule(r2, r3, r5, r6)
            if (r1 == 0) goto L42
            r0 = r0 | 1
        L42:
            int r0 = r0 << r2
            r1 = 2
            boolean r1 = r4.readModule(r1, r3, r5, r6)
            if (r1 == 0) goto L4c
            r0 = r0 | 1
        L4c:
            int r0 = r0 << r2
            r1 = 3
            boolean r5 = r4.readModule(r1, r3, r5, r6)
            if (r5 == 0) goto L56
            r0 = r0 | 1
        L56:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.BitMatrixParser.readCorner4(int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.zxing.common.BitMatrix extractDataRegion(com.google.zxing.common.BitMatrix r17) {
        /*
            r16 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r16
            com.google.zxing.datamatrix.decoder.Version r1 = r0.version
            int r1 = r1.getSymbolSizeRows()
            com.google.zxing.datamatrix.decoder.Version r2 = r0.version
            int r2 = r2.getSymbolSizeColumns()
            int r3 = r17.getHeight()
            if (r3 != r1) goto L6e
            com.google.zxing.datamatrix.decoder.Version r3 = r0.version
            int r3 = r3.getDataRegionSizeRows()
            com.google.zxing.datamatrix.decoder.Version r4 = r0.version
            int r4 = r4.getDataRegionSizeColumns()
            int r1 = r1 / r3
            int r2 = r2 / r4
            int r5 = r1 * r3
            int r6 = r2 * r4
            com.google.zxing.common.BitMatrix r7 = new com.google.zxing.common.BitMatrix
            r7.<init>(r6, r5)
            r6 = 0
        L31:
            if (r6 >= r1) goto L6d
            int r8 = r6 * r3
            r9 = 0
        L36:
            if (r9 >= r2) goto L68
            int r10 = r9 * r4
            r11 = 0
        L3b:
            if (r11 >= r3) goto L63
            int r12 = r3 + 2
            int r12 = r12 * r6
            int r12 = r12 + 1
            int r12 = r12 + r11
            int r13 = r8 + r11
            r14 = 0
        L46:
            if (r14 >= r4) goto L5e
            int r15 = r4 + 2
            int r15 = r15 * r9
            int r15 = r15 + 1
            int r15 = r15 + r14
            r5 = r17
            boolean r15 = r5.get(r15, r12)
            if (r15 == 0) goto L5b
            int r15 = r10 + r14
            r7.set(r15, r13)
        L5b:
            int r14 = r14 + 1
            goto L46
        L5e:
            r5 = r17
            int r11 = r11 + 1
            goto L3b
        L63:
            r5 = r17
            int r9 = r9 + 1
            goto L36
        L68:
            r5 = r17
            int r6 = r6 + 1
            goto L31
        L6d:
            return r7
        L6e:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Dimension of bitMarix must match the version size"
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.decoder.BitMatrixParser.extractDataRegion(com.google.zxing.common.BitMatrix):com.google.zxing.common.BitMatrix");
    }
}
