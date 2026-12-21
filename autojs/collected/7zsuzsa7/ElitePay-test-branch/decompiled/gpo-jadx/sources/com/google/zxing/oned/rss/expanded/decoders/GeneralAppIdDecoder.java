package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.common.BitArray;

/* JADX INFO: loaded from: classes2.dex */
final class GeneralAppIdDecoder {
    private final StringBuilder buffer;
    private final CurrentParsingState current;
    private final BitArray information;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    GeneralAppIdDecoder(com.google.zxing.common.BitArray r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r0 = new com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState
            r0.<init>()
            r1.current = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1.buffer = r0
            r1.information = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.decoders.GeneralAppIdDecoder.<init>(com.google.zxing.common.BitArray):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    java.lang.String decodeAllCodes(java.lang.StringBuilder r5, int r6) throws com.google.zxing.NotFoundException, com.google.zxing.FormatException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r0
        L7:
            com.google.zxing.oned.rss.expanded.decoders.DecodedInformation r1 = r4.decodeGeneralPurposeField(r6, r1)
            java.lang.String r2 = r1.getNewString()
            java.lang.String r2 = com.google.zxing.oned.rss.expanded.decoders.FieldParser.parseFieldsInGeneralPurpose(r2)
            if (r2 == 0) goto L18
            r5.append(r2)
        L18:
            boolean r2 = r1.isRemaining()
            if (r2 == 0) goto L27
            int r2 = r1.getRemainingValue()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            goto L28
        L27:
            r2 = r0
        L28:
            int r3 = r1.getNewPosition()
            if (r6 != r3) goto L33
            java.lang.String r5 = r5.toString()
            return r5
        L33:
            int r6 = r1.getNewPosition()
            r1 = r2
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.decoders.GeneralAppIdDecoder.decodeAllCodes(java.lang.StringBuilder, int):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean isStillNumeric(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4 + 7
            com.google.zxing.common.BitArray r1 = r3.information
            int r1 = r1.getSize()
            r2 = 1
            if (r0 <= r1) goto L1d
            int r4 = r4 + 4
            com.google.zxing.common.BitArray r0 = r3.information
            int r0 = r0.getSize()
            if (r4 > r0) goto L1b
            goto L1c
        L1b:
            r2 = 0
        L1c:
            return r2
        L1d:
            r0 = r4
        L1e:
            int r1 = r4 + 3
            if (r0 >= r1) goto L2e
            com.google.zxing.common.BitArray r1 = r3.information
            boolean r1 = r1.get(r0)
            if (r1 == 0) goto L2b
            return r2
        L2b:
            int r0 = r0 + 1
            goto L1e
        L2e:
            com.google.zxing.common.BitArray r4 = r3.information
            boolean r4 = r4.get(r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.decoders.GeneralAppIdDecoder.isStillNumeric(int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.zxing.oned.rss.expanded.decoders.DecodedNumeric decodeNumeric(int r4) throws com.google.zxing.FormatException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4 + 7
            com.google.zxing.common.BitArray r1 = r3.information
            int r1 = r1.getSize()
            if (r0 <= r1) goto L32
            r0 = 4
            int r4 = r3.extractNumericValueFromBitArray(r4, r0)
            r0 = 10
            if (r4 != 0) goto L24
            com.google.zxing.oned.rss.expanded.decoders.DecodedNumeric r4 = new com.google.zxing.oned.rss.expanded.decoders.DecodedNumeric
            com.google.zxing.common.BitArray r1 = r3.information
            int r1 = r1.getSize()
            r4.<init>(r1, r0, r0)
            return r4
        L24:
            com.google.zxing.oned.rss.expanded.decoders.DecodedNumeric r1 = new com.google.zxing.oned.rss.expanded.decoders.DecodedNumeric
            com.google.zxing.common.BitArray r2 = r3.information
            int r2 = r2.getSize()
            int r4 = r4 + (-1)
            r1.<init>(r2, r4, r0)
            return r1
        L32:
            r1 = 7
            int r4 = r3.extractNumericValueFromBitArray(r4, r1)
            int r4 = r4 + (-8)
            int r1 = r4 / 11
            int r4 = r4 % 11
            com.google.zxing.oned.rss.expanded.decoders.DecodedNumeric r2 = new com.google.zxing.oned.rss.expanded.decoders.DecodedNumeric
            r2.<init>(r0, r1, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.decoders.GeneralAppIdDecoder.decodeNumeric(int):com.google.zxing.oned.rss.expanded.decoders.DecodedNumeric");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int extractNumericValueFromBitArray(int r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.common.BitArray r0 = r1.information
            int r2 = extractNumericValueFromBitArray(r0, r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.decoders.GeneralAppIdDecoder.extractNumericValueFromBitArray(int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int extractNumericValueFromBitArray(com.google.zxing.common.BitArray r4, int r5, int r6) {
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
            if (r0 >= r6) goto L1b
            int r2 = r5 + r0
            boolean r2 = r4.get(r2)
            if (r2 == 0) goto L18
            int r2 = r6 - r0
            r3 = 1
            int r2 = r2 - r3
            int r2 = r3 << r2
            r1 = r1 | r2
        L18:
            int r0 = r0 + 1
            goto L7
        L1b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.decoders.GeneralAppIdDecoder.extractNumericValueFromBitArray(com.google.zxing.common.BitArray, int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.zxing.oned.rss.expanded.decoders.DecodedInformation decodeGeneralPurposeField(int r3, java.lang.String r4) throws com.google.zxing.FormatException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = r2.buffer
            r1 = 0
            r0.setLength(r1)
            if (r4 == 0) goto L12
            java.lang.StringBuilder r0 = r2.buffer
            r0.append(r4)
        L12:
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r4 = r2.current
            r4.setPosition(r3)
            com.google.zxing.oned.rss.expanded.decoders.DecodedInformation r3 = r2.parseBlocks()
            if (r3 == 0) goto L39
            boolean r4 = r3.isRemaining()
            if (r4 == 0) goto L39
            com.google.zxing.oned.rss.expanded.decoders.DecodedInformation r4 = new com.google.zxing.oned.rss.expanded.decoders.DecodedInformation
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r0 = r2.current
            int r0 = r0.getPosition()
            java.lang.StringBuilder r1 = r2.buffer
            java.lang.String r1 = r1.toString()
            int r3 = r3.getRemainingValue()
            r4.<init>(r0, r1, r3)
            return r4
        L39:
            com.google.zxing.oned.rss.expanded.decoders.DecodedInformation r3 = new com.google.zxing.oned.rss.expanded.decoders.DecodedInformation
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r4 = r2.current
            int r4 = r4.getPosition()
            java.lang.StringBuilder r0 = r2.buffer
            java.lang.String r0 = r0.toString()
            r3.<init>(r4, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.decoders.GeneralAppIdDecoder.decodeGeneralPurposeField(int, java.lang.String):com.google.zxing.oned.rss.expanded.decoders.DecodedInformation");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.zxing.oned.rss.expanded.decoders.DecodedInformation parseBlocks() throws com.google.zxing.FormatException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r0 = r4.current
            int r0 = r0.getPosition()
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r1 = r4.current
            boolean r1 = r1.isAlpha()
            if (r1 == 0) goto L1c
            com.google.zxing.oned.rss.expanded.decoders.BlockParsedResult r1 = r4.parseAlphaBlock()
            boolean r2 = r1.isFinished()
            goto L35
        L1c:
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r1 = r4.current
            boolean r1 = r1.isIsoIec646()
            if (r1 == 0) goto L2d
            com.google.zxing.oned.rss.expanded.decoders.BlockParsedResult r1 = r4.parseIsoIec646Block()
            boolean r2 = r1.isFinished()
            goto L35
        L2d:
            com.google.zxing.oned.rss.expanded.decoders.BlockParsedResult r1 = r4.parseNumericBlock()
            boolean r2 = r1.isFinished()
        L35:
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r3 = r4.current
            int r3 = r3.getPosition()
            if (r0 == r3) goto L3e
            goto L41
        L3e:
            if (r2 != 0) goto L41
            goto L43
        L41:
            if (r2 == 0) goto L5
        L43:
            com.google.zxing.oned.rss.expanded.decoders.DecodedInformation r0 = r1.getDecodedInformation()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.decoders.GeneralAppIdDecoder.parseBlocks():com.google.zxing.oned.rss.expanded.decoders.DecodedInformation");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.zxing.oned.rss.expanded.decoders.BlockParsedResult parseNumericBlock() throws com.google.zxing.FormatException {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r0 = r5.current
            int r0 = r0.getPosition()
            boolean r0 = r5.isStillNumeric(r0)
            if (r0 == 0) goto L90
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r0 = r5.current
            int r0 = r0.getPosition()
            com.google.zxing.oned.rss.expanded.decoders.DecodedNumeric r0 = r5.decodeNumeric(r0)
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r1 = r5.current
            int r2 = r0.getNewPosition()
            r1.setPosition(r2)
            boolean r1 = r0.isFirstDigitFNC1()
            r2 = 1
            if (r1 == 0) goto L5f
            boolean r1 = r0.isSecondDigitFNC1()
            if (r1 == 0) goto L43
            com.google.zxing.oned.rss.expanded.decoders.DecodedInformation r0 = new com.google.zxing.oned.rss.expanded.decoders.DecodedInformation
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r1 = r5.current
            int r1 = r1.getPosition()
            java.lang.StringBuilder r3 = r5.buffer
            java.lang.String r3 = r3.toString()
            r0.<init>(r1, r3)
            goto L59
        L43:
            com.google.zxing.oned.rss.expanded.decoders.DecodedInformation r1 = new com.google.zxing.oned.rss.expanded.decoders.DecodedInformation
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r3 = r5.current
            int r3 = r3.getPosition()
            java.lang.StringBuilder r4 = r5.buffer
            java.lang.String r4 = r4.toString()
            int r0 = r0.getSecondDigit()
            r1.<init>(r3, r4, r0)
            r0 = r1
        L59:
            com.google.zxing.oned.rss.expanded.decoders.BlockParsedResult r1 = new com.google.zxing.oned.rss.expanded.decoders.BlockParsedResult
            r1.<init>(r0, r2)
            return r1
        L5f:
            java.lang.StringBuilder r1 = r5.buffer
            int r3 = r0.getFirstDigit()
            r1.append(r3)
            boolean r1 = r0.isSecondDigitFNC1()
            if (r1 == 0) goto L85
            com.google.zxing.oned.rss.expanded.decoders.DecodedInformation r0 = new com.google.zxing.oned.rss.expanded.decoders.DecodedInformation
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r1 = r5.current
            int r1 = r1.getPosition()
            java.lang.StringBuilder r3 = r5.buffer
            java.lang.String r3 = r3.toString()
            r0.<init>(r1, r3)
            com.google.zxing.oned.rss.expanded.decoders.BlockParsedResult r1 = new com.google.zxing.oned.rss.expanded.decoders.BlockParsedResult
            r1.<init>(r0, r2)
            return r1
        L85:
            java.lang.StringBuilder r1 = r5.buffer
            int r0 = r0.getSecondDigit()
            r1.append(r0)
            goto L5
        L90:
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r0 = r5.current
            int r0 = r0.getPosition()
            boolean r0 = r5.isNumericToAlphaNumericLatch(r0)
            if (r0 == 0) goto La7
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r0 = r5.current
            r0.setAlpha()
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r0 = r5.current
            r1 = 4
            r0.incrementPosition(r1)
        La7:
            com.google.zxing.oned.rss.expanded.decoders.BlockParsedResult r0 = new com.google.zxing.oned.rss.expanded.decoders.BlockParsedResult
            r1 = 0
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.decoders.GeneralAppIdDecoder.parseNumericBlock():com.google.zxing.oned.rss.expanded.decoders.BlockParsedResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.zxing.oned.rss.expanded.decoders.BlockParsedResult parseIsoIec646Block() throws com.google.zxing.FormatException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r0 = r3.current
            int r0 = r0.getPosition()
            boolean r0 = r3.isStillIsoIec646(r0)
            if (r0 == 0) goto L4c
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r0 = r3.current
            int r0 = r0.getPosition()
            com.google.zxing.oned.rss.expanded.decoders.DecodedChar r0 = r3.decodeIsoIec646(r0)
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r1 = r3.current
            int r2 = r0.getNewPosition()
            r1.setPosition(r2)
            boolean r1 = r0.isFNC1()
            if (r1 == 0) goto L42
            com.google.zxing.oned.rss.expanded.decoders.DecodedInformation r0 = new com.google.zxing.oned.rss.expanded.decoders.DecodedInformation
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r1 = r3.current
            int r1 = r1.getPosition()
            java.lang.StringBuilder r2 = r3.buffer
            java.lang.String r2 = r2.toString()
            r0.<init>(r1, r2)
            com.google.zxing.oned.rss.expanded.decoders.BlockParsedResult r1 = new com.google.zxing.oned.rss.expanded.decoders.BlockParsedResult
            r2 = 1
            r1.<init>(r0, r2)
            return r1
        L42:
            java.lang.StringBuilder r1 = r3.buffer
            char r0 = r0.getValue()
            r1.append(r0)
            goto L5
        L4c:
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r0 = r3.current
            int r0 = r0.getPosition()
            boolean r0 = r3.isAlphaOr646ToNumericLatch(r0)
            if (r0 == 0) goto L64
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r0 = r3.current
            r1 = 3
            r0.incrementPosition(r1)
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r0 = r3.current
            r0.setNumeric()
            goto L96
        L64:
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r0 = r3.current
            int r0 = r0.getPosition()
            boolean r0 = r3.isAlphaTo646ToAlphaLatch(r0)
            if (r0 == 0) goto L96
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r0 = r3.current
            int r0 = r0.getPosition()
            r1 = 5
            int r0 = r0 + r1
            com.google.zxing.common.BitArray r2 = r3.information
            int r2 = r2.getSize()
            if (r0 >= r2) goto L86
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r0 = r3.current
            r0.incrementPosition(r1)
            goto L91
        L86:
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r0 = r3.current
            com.google.zxing.common.BitArray r1 = r3.information
            int r1 = r1.getSize()
            r0.setPosition(r1)
        L91:
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r0 = r3.current
            r0.setAlpha()
        L96:
            com.google.zxing.oned.rss.expanded.decoders.BlockParsedResult r0 = new com.google.zxing.oned.rss.expanded.decoders.BlockParsedResult
            r1 = 0
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.decoders.GeneralAppIdDecoder.parseIsoIec646Block():com.google.zxing.oned.rss.expanded.decoders.BlockParsedResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.zxing.oned.rss.expanded.decoders.BlockParsedResult parseAlphaBlock() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r0 = r3.current
            int r0 = r0.getPosition()
            boolean r0 = r3.isStillAlpha(r0)
            if (r0 == 0) goto L4c
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r0 = r3.current
            int r0 = r0.getPosition()
            com.google.zxing.oned.rss.expanded.decoders.DecodedChar r0 = r3.decodeAlphanumeric(r0)
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r1 = r3.current
            int r2 = r0.getNewPosition()
            r1.setPosition(r2)
            boolean r1 = r0.isFNC1()
            if (r1 == 0) goto L42
            com.google.zxing.oned.rss.expanded.decoders.DecodedInformation r0 = new com.google.zxing.oned.rss.expanded.decoders.DecodedInformation
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r1 = r3.current
            int r1 = r1.getPosition()
            java.lang.StringBuilder r2 = r3.buffer
            java.lang.String r2 = r2.toString()
            r0.<init>(r1, r2)
            com.google.zxing.oned.rss.expanded.decoders.BlockParsedResult r1 = new com.google.zxing.oned.rss.expanded.decoders.BlockParsedResult
            r2 = 1
            r1.<init>(r0, r2)
            return r1
        L42:
            java.lang.StringBuilder r1 = r3.buffer
            char r0 = r0.getValue()
            r1.append(r0)
            goto L5
        L4c:
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r0 = r3.current
            int r0 = r0.getPosition()
            boolean r0 = r3.isAlphaOr646ToNumericLatch(r0)
            if (r0 == 0) goto L64
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r0 = r3.current
            r1 = 3
            r0.incrementPosition(r1)
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r0 = r3.current
            r0.setNumeric()
            goto L96
        L64:
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r0 = r3.current
            int r0 = r0.getPosition()
            boolean r0 = r3.isAlphaTo646ToAlphaLatch(r0)
            if (r0 == 0) goto L96
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r0 = r3.current
            int r0 = r0.getPosition()
            r1 = 5
            int r0 = r0 + r1
            com.google.zxing.common.BitArray r2 = r3.information
            int r2 = r2.getSize()
            if (r0 >= r2) goto L86
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r0 = r3.current
            r0.incrementPosition(r1)
            goto L91
        L86:
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r0 = r3.current
            com.google.zxing.common.BitArray r1 = r3.information
            int r1 = r1.getSize()
            r0.setPosition(r1)
        L91:
            com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState r0 = r3.current
            r0.setIsoIec646()
        L96:
            com.google.zxing.oned.rss.expanded.decoders.BlockParsedResult r0 = new com.google.zxing.oned.rss.expanded.decoders.BlockParsedResult
            r1 = 0
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.decoders.GeneralAppIdDecoder.parseAlphaBlock():com.google.zxing.oned.rss.expanded.decoders.BlockParsedResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean isStillIsoIec646(int r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5 + 5
            com.google.zxing.common.BitArray r1 = r4.information
            int r1 = r1.getSize()
            r2 = 0
            if (r0 <= r1) goto L11
            return r2
        L11:
            r0 = 5
            int r1 = r4.extractNumericValueFromBitArray(r5, r0)
            r3 = 1
            if (r1 < r0) goto L1e
            r0 = 16
            if (r1 >= r0) goto L1e
            return r3
        L1e:
            int r0 = r5 + 7
            com.google.zxing.common.BitArray r1 = r4.information
            int r1 = r1.getSize()
            if (r0 <= r1) goto L29
            return r2
        L29:
            r0 = 7
            int r0 = r4.extractNumericValueFromBitArray(r5, r0)
            r1 = 64
            if (r0 < r1) goto L37
            r1 = 116(0x74, float:1.63E-43)
            if (r0 >= r1) goto L37
            return r3
        L37:
            int r0 = r5 + 8
            com.google.zxing.common.BitArray r1 = r4.information
            int r1 = r1.getSize()
            if (r0 <= r1) goto L42
            return r2
        L42:
            r0 = 8
            int r5 = r4.extractNumericValueFromBitArray(r5, r0)
            r0 = 232(0xe8, float:3.25E-43)
            if (r5 < r0) goto L51
            r0 = 253(0xfd, float:3.55E-43)
            if (r5 >= r0) goto L51
            r2 = r3
        L51:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.decoders.GeneralAppIdDecoder.isStillIsoIec646(int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.zxing.oned.rss.expanded.decoders.DecodedChar decodeIsoIec646(int r6) throws com.google.zxing.FormatException {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.decoders.GeneralAppIdDecoder.decodeIsoIec646(int):com.google.zxing.oned.rss.expanded.decoders.DecodedChar");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean isStillAlpha(int r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6 + 5
            com.google.zxing.common.BitArray r1 = r5.information
            int r1 = r1.getSize()
            r2 = 0
            if (r0 <= r1) goto L11
            return r2
        L11:
            r0 = 5
            int r1 = r5.extractNumericValueFromBitArray(r6, r0)
            r3 = 1
            r4 = 16
            if (r1 < r0) goto L1e
            if (r1 >= r4) goto L1e
            return r3
        L1e:
            int r0 = r6 + 6
            com.google.zxing.common.BitArray r1 = r5.information
            int r1 = r1.getSize()
            if (r0 <= r1) goto L29
            return r2
        L29:
            r0 = 6
            int r6 = r5.extractNumericValueFromBitArray(r6, r0)
            if (r6 < r4) goto L35
            r0 = 63
            if (r6 >= r0) goto L35
            r2 = r3
        L35:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.decoders.GeneralAppIdDecoder.isStillAlpha(int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.zxing.oned.rss.expanded.decoders.DecodedChar decodeAlphanumeric(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 5
            int r1 = r3.extractNumericValueFromBitArray(r4, r0)
            r2 = 15
            if (r1 != r2) goto L17
            com.google.zxing.oned.rss.expanded.decoders.DecodedChar r1 = new com.google.zxing.oned.rss.expanded.decoders.DecodedChar
            int r4 = r4 + r0
            r0 = 36
            r1.<init>(r4, r0)
            return r1
        L17:
            if (r1 < r0) goto L25
            if (r1 >= r2) goto L25
            com.google.zxing.oned.rss.expanded.decoders.DecodedChar r2 = new com.google.zxing.oned.rss.expanded.decoders.DecodedChar
            int r4 = r4 + r0
            int r1 = r1 + 43
            char r0 = (char) r1
            r2.<init>(r4, r0)
            return r2
        L25:
            r0 = 6
            int r1 = r3.extractNumericValueFromBitArray(r4, r0)
            r2 = 32
            if (r1 < r2) goto L3c
            r2 = 58
            if (r1 >= r2) goto L3c
            com.google.zxing.oned.rss.expanded.decoders.DecodedChar r2 = new com.google.zxing.oned.rss.expanded.decoders.DecodedChar
            int r4 = r4 + r0
            int r1 = r1 + 33
            char r0 = (char) r1
            r2.<init>(r4, r0)
            return r2
        L3c:
            switch(r1) {
                case 58: goto L60;
                case 59: goto L5d;
                case 60: goto L5a;
                case 61: goto L57;
                case 62: goto L54;
                default: goto L3f;
            }
        L3f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Decoding invalid alphanumeric value: "
            r0.<init>(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r4.<init>(r0)
            throw r4
        L54:
            r1 = 47
            goto L62
        L57:
            r1 = 46
            goto L62
        L5a:
            r1 = 45
            goto L62
        L5d:
            r1 = 44
            goto L62
        L60:
            r1 = 42
        L62:
            com.google.zxing.oned.rss.expanded.decoders.DecodedChar r2 = new com.google.zxing.oned.rss.expanded.decoders.DecodedChar
            int r4 = r4 + r0
            r2.<init>(r4, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.decoders.GeneralAppIdDecoder.decodeAlphanumeric(int):com.google.zxing.oned.rss.expanded.decoders.DecodedChar");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean isAlphaTo646ToAlphaLatch(int r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5 + 1
            com.google.zxing.common.BitArray r1 = r4.information
            int r1 = r1.getSize()
            r2 = 0
            if (r0 <= r1) goto L11
            return r2
        L11:
            r0 = r2
        L12:
            r1 = 5
            if (r0 >= r1) goto L39
            int r1 = r0 + r5
            com.google.zxing.common.BitArray r3 = r4.information
            int r3 = r3.getSize()
            if (r1 >= r3) goto L39
            r3 = 2
            if (r0 != r3) goto L2d
            com.google.zxing.common.BitArray r1 = r4.information
            int r3 = r5 + 2
            boolean r1 = r1.get(r3)
            if (r1 != 0) goto L36
            return r2
        L2d:
            com.google.zxing.common.BitArray r3 = r4.information
            boolean r1 = r3.get(r1)
            if (r1 == 0) goto L36
            return r2
        L36:
            int r0 = r0 + 1
            goto L12
        L39:
            r5 = 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.decoders.GeneralAppIdDecoder.isAlphaTo646ToAlphaLatch(int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean isAlphaOr646ToNumericLatch(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4 + 3
            com.google.zxing.common.BitArray r1 = r3.information
            int r1 = r1.getSize()
            r2 = 0
            if (r0 <= r1) goto L11
            return r2
        L11:
            if (r4 >= r0) goto L1f
            com.google.zxing.common.BitArray r1 = r3.information
            boolean r1 = r1.get(r4)
            if (r1 == 0) goto L1c
            return r2
        L1c:
            int r4 = r4 + 1
            goto L11
        L1f:
            r4 = 1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.decoders.GeneralAppIdDecoder.isAlphaOr646ToNumericLatch(int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean isNumericToAlphaNumericLatch(int r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5 + 1
            com.google.zxing.common.BitArray r1 = r4.information
            int r1 = r1.getSize()
            r2 = 0
            if (r0 <= r1) goto L11
            return r2
        L11:
            r0 = r2
        L12:
            r1 = 4
            if (r0 >= r1) goto L2b
            int r1 = r0 + r5
            com.google.zxing.common.BitArray r3 = r4.information
            int r3 = r3.getSize()
            if (r1 >= r3) goto L2b
            com.google.zxing.common.BitArray r3 = r4.information
            boolean r1 = r3.get(r1)
            if (r1 == 0) goto L28
            return r2
        L28:
            int r0 = r0 + 1
            goto L12
        L2b:
            r5 = 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.decoders.GeneralAppIdDecoder.isNumericToAlphaNumericLatch(int):boolean");
    }
}
