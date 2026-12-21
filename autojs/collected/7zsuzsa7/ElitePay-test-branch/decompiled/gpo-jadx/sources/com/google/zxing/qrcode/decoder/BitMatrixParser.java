package com.google.zxing.qrcode.decoder;

import com.google.zxing.common.BitMatrix;

/* JADX INFO: loaded from: classes2.dex */
final class BitMatrixParser {
    private final BitMatrix bitMatrix;
    private boolean mirror;
    private FormatInformation parsedFormatInfo;
    private Version parsedVersion;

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
            r1 = 21
            if (r0 < r1) goto L18
            r0 = r0 & 3
            r1 = 1
            if (r0 != r1) goto L18
            r2.bitMatrix = r3
            return
        L18:
            com.google.zxing.FormatException r3 = com.google.zxing.FormatException.getFormatInstance()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.BitMatrixParser.<init>(com.google.zxing.common.BitMatrix):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.zxing.qrcode.decoder.FormatInformation readFormatInformation() throws com.google.zxing.FormatException {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.qrcode.decoder.FormatInformation r0 = r6.parsedFormatInfo
            if (r0 == 0) goto La
            return r0
        La:
            r0 = 0
            r1 = r0
            r2 = r1
        Ld:
            r3 = 6
            r4 = 8
            if (r1 >= r3) goto L19
            int r2 = r6.copyBit(r1, r4, r2)
            int r1 = r1 + 1
            goto Ld
        L19:
            r1 = 7
            int r2 = r6.copyBit(r1, r4, r2)
            int r2 = r6.copyBit(r4, r4, r2)
            int r1 = r6.copyBit(r4, r1, r2)
            r2 = 5
        L27:
            if (r2 < 0) goto L30
            int r1 = r6.copyBit(r4, r2, r1)
            int r2 = r2 + (-1)
            goto L27
        L30:
            com.google.zxing.common.BitMatrix r2 = r6.bitMatrix
            int r2 = r2.getHeight()
            int r3 = r2 + (-7)
            int r5 = r2 + (-1)
        L3a:
            if (r5 < r3) goto L43
            int r0 = r6.copyBit(r4, r5, r0)
            int r5 = r5 + (-1)
            goto L3a
        L43:
            int r3 = r2 + (-8)
        L45:
            if (r3 >= r2) goto L4e
            int r0 = r6.copyBit(r3, r4, r0)
            int r3 = r3 + 1
            goto L45
        L4e:
            com.google.zxing.qrcode.decoder.FormatInformation r0 = com.google.zxing.qrcode.decoder.FormatInformation.decodeFormatInformation(r1, r0)
            r6.parsedFormatInfo = r0
            if (r0 == 0) goto L57
            return r0
        L57:
            com.google.zxing.FormatException r0 = com.google.zxing.FormatException.getFormatInstance()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.BitMatrixParser.readFormatInformation():com.google.zxing.qrcode.decoder.FormatInformation");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.zxing.qrcode.decoder.Version readVersion() throws com.google.zxing.FormatException {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.qrcode.decoder.Version r0 = r7.parsedVersion
            if (r0 == 0) goto La
            return r0
        La:
            com.google.zxing.common.BitMatrix r0 = r7.bitMatrix
            int r0 = r0.getHeight()
            int r1 = r0 + (-17)
            int r1 = r1 / 4
            r2 = 6
            if (r1 > r2) goto L1c
            com.google.zxing.qrcode.decoder.Version r0 = com.google.zxing.qrcode.decoder.Version.getVersionForNumber(r1)
            return r0
        L1c:
            int r1 = r0 + (-11)
            r2 = 5
            r3 = 0
            r4 = r2
            r5 = r3
        L22:
            if (r4 < 0) goto L32
            int r6 = r0 + (-9)
        L26:
            if (r6 < r1) goto L2f
            int r5 = r7.copyBit(r6, r4, r5)
            int r6 = r6 + (-1)
            goto L26
        L2f:
            int r4 = r4 + (-1)
            goto L22
        L32:
            com.google.zxing.qrcode.decoder.Version r4 = com.google.zxing.qrcode.decoder.Version.decodeVersionInformation(r5)
            if (r4 == 0) goto L41
            int r5 = r4.getDimensionForVersion()
            if (r5 != r0) goto L41
            r7.parsedVersion = r4
            return r4
        L41:
            if (r2 < 0) goto L51
            int r4 = r0 + (-9)
        L45:
            if (r4 < r1) goto L4e
            int r3 = r7.copyBit(r2, r4, r3)
            int r4 = r4 + (-1)
            goto L45
        L4e:
            int r2 = r2 + (-1)
            goto L41
        L51:
            com.google.zxing.qrcode.decoder.Version r1 = com.google.zxing.qrcode.decoder.Version.decodeVersionInformation(r3)
            if (r1 == 0) goto L60
            int r2 = r1.getDimensionForVersion()
            if (r2 != r0) goto L60
            r7.parsedVersion = r1
            return r1
        L60:
            com.google.zxing.FormatException r0 = com.google.zxing.FormatException.getFormatInstance()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.BitMatrixParser.readVersion():com.google.zxing.qrcode.decoder.Version");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int copyBit(int r2, int r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mirror
            if (r0 == 0) goto L10
            com.google.zxing.common.BitMatrix r0 = r1.bitMatrix
            boolean r2 = r0.get(r3, r2)
            goto L16
        L10:
            com.google.zxing.common.BitMatrix r0 = r1.bitMatrix
            boolean r2 = r0.get(r2, r3)
        L16:
            if (r2 == 0) goto L1d
            int r2 = r4 << 1
            r2 = r2 | 1
            goto L1f
        L1d:
            int r2 = r4 << 1
        L1f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.BitMatrixParser.copyBit(int, int, int):int");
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
            r17 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r17
            com.google.zxing.qrcode.decoder.FormatInformation r1 = r17.readFormatInformation()
            com.google.zxing.qrcode.decoder.Version r2 = r17.readVersion()
            byte r1 = r1.getDataMask()
            com.google.zxing.qrcode.decoder.DataMask r1 = com.google.zxing.qrcode.decoder.DataMask.forReference(r1)
            com.google.zxing.common.BitMatrix r3 = r0.bitMatrix
            int r3 = r3.getHeight()
            com.google.zxing.common.BitMatrix r4 = r0.bitMatrix
            r1.unmaskBitMatrix(r4, r3)
            com.google.zxing.common.BitMatrix r1 = r2.buildFunctionPattern()
            int r4 = r2.getTotalCodewords()
            byte[] r4 = new byte[r4]
            int r5 = r3 + (-1)
            r6 = 1
            r8 = r5
            r9 = 0
            r10 = 0
            r11 = 0
        L33:
            if (r8 <= 0) goto L75
            r12 = 6
            if (r8 != r12) goto L3a
            int r8 = r8 + (-1)
        L3a:
            r12 = 0
        L3b:
            if (r12 >= r3) goto L70
            if (r6 == 0) goto L42
            int r13 = r5 - r12
            goto L43
        L42:
            r13 = r12
        L43:
            r14 = 0
        L44:
            r15 = 2
            if (r14 >= r15) goto L6d
            int r15 = r8 - r14
            boolean r16 = r1.get(r15, r13)
            if (r16 != 0) goto L6a
            int r10 = r10 + 1
            int r11 = r11 << 1
            com.google.zxing.common.BitMatrix r7 = r0.bitMatrix
            boolean r7 = r7.get(r15, r13)
            if (r7 == 0) goto L5e
            r7 = r11 | 1
            r11 = r7
        L5e:
            r7 = 8
            if (r10 != r7) goto L6a
            int r7 = r9 + 1
            byte r10 = (byte) r11
            r4[r9] = r10
            r9 = r7
            r10 = 0
            r11 = 0
        L6a:
            int r14 = r14 + 1
            goto L44
        L6d:
            int r12 = r12 + 1
            goto L3b
        L70:
            r6 = r6 ^ 1
            int r8 = r8 + (-2)
            goto L33
        L75:
            int r1 = r2.getTotalCodewords()
            if (r9 != r1) goto L7c
            return r4
        L7c:
            com.google.zxing.FormatException r1 = com.google.zxing.FormatException.getFormatInstance()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.BitMatrixParser.readCodewords():byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void remask() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.qrcode.decoder.FormatInformation r0 = r3.parsedFormatInfo
            if (r0 != 0) goto La
            return
        La:
            byte r0 = r0.getDataMask()
            com.google.zxing.qrcode.decoder.DataMask r0 = com.google.zxing.qrcode.decoder.DataMask.forReference(r0)
            com.google.zxing.common.BitMatrix r1 = r3.bitMatrix
            int r1 = r1.getHeight()
            com.google.zxing.common.BitMatrix r2 = r3.bitMatrix
            r0.unmaskBitMatrix(r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.BitMatrixParser.remask():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void setMirror(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.parsedVersion = r0
            r1.parsedFormatInfo = r0
            r1.mirror = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.BitMatrixParser.setMirror(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void mirror() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            com.google.zxing.common.BitMatrix r1 = r5.bitMatrix
            int r1 = r1.getWidth()
            if (r0 >= r1) goto L36
            int r1 = r0 + 1
            r2 = r1
        L11:
            com.google.zxing.common.BitMatrix r3 = r5.bitMatrix
            int r3 = r3.getHeight()
            if (r2 >= r3) goto L34
            com.google.zxing.common.BitMatrix r3 = r5.bitMatrix
            boolean r3 = r3.get(r0, r2)
            com.google.zxing.common.BitMatrix r4 = r5.bitMatrix
            boolean r4 = r4.get(r2, r0)
            if (r3 == r4) goto L31
            com.google.zxing.common.BitMatrix r3 = r5.bitMatrix
            r3.flip(r2, r0)
            com.google.zxing.common.BitMatrix r3 = r5.bitMatrix
            r3.flip(r0, r2)
        L31:
            int r2 = r2 + 1
            goto L11
        L34:
            r0 = r1
            goto L6
        L36:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.BitMatrixParser.mirror():void");
    }
}
