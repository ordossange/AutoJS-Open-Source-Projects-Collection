package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

/* JADX INFO: loaded from: classes2.dex */
public abstract class UPCEANReader extends OneDReader {
    static final int[][] L_AND_G_PATTERNS;
    static final int[][] L_PATTERNS;
    private static final float MAX_AVG_VARIANCE = 0.48f;
    private static final float MAX_INDIVIDUAL_VARIANCE = 0.7f;
    static final int[] MIDDLE_PATTERN;
    static final int[] START_END_PATTERN;
    private final StringBuilder decodeRowStringBuffer;
    private final EANManufacturerOrgSupport eanManSupport;
    private final UPCEANExtensionSupport extensionReader;

    protected abstract int decodeMiddle(BitArray bitArray, int[] iArr, StringBuilder sb) throws NotFoundException;

    abstract BarcodeFormat getBarcodeFormat();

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
            int[] r1 = new int[]{r0, r0, r0}
            com.google.zxing.oned.UPCEANReader.START_END_PATTERN = r1
            int[] r1 = new int[]{r0, r0, r0, r0, r0}
            com.google.zxing.oned.UPCEANReader.MIDDLE_PATTERN = r1
            r1 = 3
            r2 = 2
            int[] r3 = new int[]{r1, r2, r0, r0}
            int[] r4 = new int[]{r2, r2, r2, r0}
            int[] r5 = new int[]{r2, r0, r2, r2}
            r6 = 4
            int[] r7 = new int[]{r0, r6, r0, r0}
            int[] r8 = new int[]{r0, r0, r1, r2}
            int[] r9 = new int[]{r0, r2, r1, r0}
            int[] r10 = new int[]{r0, r0, r0, r6}
            int[] r11 = new int[]{r0, r1, r0, r2}
            int[] r12 = new int[]{r0, r2, r0, r1}
            int[] r1 = new int[]{r1, r0, r0, r2}
            r6 = r7
            r7 = r8
            r8 = r9
            r9 = r10
            r10 = r11
            r11 = r12
            r12 = r1
            int[][] r1 = new int[][]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12}
            com.google.zxing.oned.UPCEANReader.L_PATTERNS = r1
            r2 = 20
            int[][] r3 = new int[r2][]
            com.google.zxing.oned.UPCEANReader.L_AND_G_PATTERNS = r3
            r4 = 0
            r5 = 10
            java.lang.System.arraycopy(r1, r4, r3, r4, r5)
        L56:
            if (r5 >= r2) goto L76
            int[][] r1 = com.google.zxing.oned.UPCEANReader.L_PATTERNS
            int r3 = r5 + (-10)
            r1 = r1[r3]
            int r3 = r1.length
            int[] r3 = new int[r3]
            r6 = r4
        L62:
            int r7 = r1.length
            if (r6 >= r7) goto L6f
            int r7 = r1.length
            int r7 = r7 - r6
            int r7 = r7 - r0
            r7 = r1[r7]
            r3[r6] = r7
            int r6 = r6 + 1
            goto L62
        L6f:
            int[][] r1 = com.google.zxing.oned.UPCEANReader.L_AND_G_PATTERNS
            r1[r5] = r3
            int r5 = r5 + 1
            goto L56
        L76:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEANReader.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected UPCEANReader() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 20
            r0.<init>(r1)
            r2.decodeRowStringBuffer = r0
            com.google.zxing.oned.UPCEANExtensionSupport r0 = new com.google.zxing.oned.UPCEANExtensionSupport
            r0.<init>()
            r2.extensionReader = r0
            com.google.zxing.oned.EANManufacturerOrgSupport r0 = new com.google.zxing.oned.EANManufacturerOrgSupport
            r0.<init>()
            r2.eanManSupport = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEANReader.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int[] findStartGuardPattern(com.google.zxing.common.BitArray r7) throws com.google.zxing.NotFoundException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = com.google.zxing.oned.UPCEANReader.START_END_PATTERN
            int r0 = r0.length
            int[] r0 = new int[r0]
            r1 = 0
            r2 = 0
            r3 = r1
            r4 = r3
        Le:
            if (r3 != 0) goto L2b
            int[] r2 = com.google.zxing.oned.UPCEANReader.START_END_PATTERN
            int r5 = r2.length
            java.util.Arrays.fill(r0, r1, r5, r1)
            int[] r2 = findGuardPattern(r7, r4, r1, r2, r0)
            r4 = r2[r1]
            r5 = 1
            r5 = r2[r5]
            int r6 = r5 - r4
            int r6 = r4 - r6
            if (r6 < 0) goto L29
            boolean r3 = r7.isRange(r6, r4, r1)
        L29:
            r4 = r5
            goto Le
        L2b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEANReader.findStartGuardPattern(com.google.zxing.common.BitArray):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.oned.OneDReader
    public com.google.zxing.Result decodeRow(int r2, com.google.zxing.common.BitArray r3, java.util.Map<com.google.zxing.DecodeHintType, ?> r4) throws com.google.zxing.NotFoundException, com.google.zxing.ChecksumException, com.google.zxing.FormatException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = findStartGuardPattern(r3)
            com.google.zxing.Result r2 = r1.decodeRow(r2, r3, r0, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEANReader.decodeRow(int, com.google.zxing.common.BitArray, java.util.Map):com.google.zxing.Result");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.zxing.Result decodeRow(int r12, com.google.zxing.common.BitArray r13, int[] r14, java.util.Map<com.google.zxing.DecodeHintType, ?> r15) throws com.google.zxing.NotFoundException, com.google.zxing.ChecksumException, com.google.zxing.FormatException {
        /*
            Method dump skipped, instruction units count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEANReader.decodeRow(int, com.google.zxing.common.BitArray, int[], java.util.Map):com.google.zxing.Result");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean checkChecksum(java.lang.String r2) throws com.google.zxing.FormatException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r2 = checkStandardUPCEANChecksum(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEANReader.checkChecksum(java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static boolean checkStandardUPCEANChecksum(java.lang.CharSequence r6) throws com.google.zxing.FormatException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.length()
            r1 = 0
            if (r0 != 0) goto Ld
            return r1
        Ld:
            int r2 = r0 + (-2)
            r3 = r1
        L10:
            r4 = 9
            if (r2 < 0) goto L27
            char r5 = r6.charAt(r2)
            int r5 = r5 + (-48)
            if (r5 < 0) goto L22
            if (r5 > r4) goto L22
            int r3 = r3 + r5
            int r2 = r2 + (-2)
            goto L10
        L22:
            com.google.zxing.FormatException r6 = com.google.zxing.FormatException.getFormatInstance()
            throw r6
        L27:
            int r3 = r3 * 3
            r2 = 1
            int r0 = r0 - r2
        L2b:
            if (r0 < 0) goto L40
            char r5 = r6.charAt(r0)
            int r5 = r5 + (-48)
            if (r5 < 0) goto L3b
            if (r5 > r4) goto L3b
            int r3 = r3 + r5
            int r0 = r0 + (-2)
            goto L2b
        L3b:
            com.google.zxing.FormatException r6 = com.google.zxing.FormatException.getFormatInstance()
            throw r6
        L40:
            int r3 = r3 % 10
            if (r3 != 0) goto L45
            r1 = r2
        L45:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEANReader.checkStandardUPCEANChecksum(java.lang.CharSequence):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int[] decodeEnd(com.google.zxing.common.BitArray r3, int r4) throws com.google.zxing.NotFoundException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            int[] r1 = com.google.zxing.oned.UPCEANReader.START_END_PATTERN
            int[] r3 = findGuardPattern(r3, r4, r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEANReader.decodeEnd(com.google.zxing.common.BitArray, int):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int[] findGuardPattern(com.google.zxing.common.BitArray r1, int r2, boolean r3, int[] r4) throws com.google.zxing.NotFoundException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.length
            int[] r0 = new int[r0]
            int[] r1 = findGuardPattern(r1, r2, r3, r4, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEANReader.findGuardPattern(com.google.zxing.common.BitArray, int, boolean, int[]):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int[] findGuardPattern(com.google.zxing.common.BitArray r9, int r10, boolean r11, int[] r12, int[] r13) throws com.google.zxing.NotFoundException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r12.length
            int r1 = r9.getSize()
            if (r11 == 0) goto L11
            int r10 = r9.getNextUnset(r10)
            goto L15
        L11:
            int r10 = r9.getNextSet(r10)
        L15:
            r2 = 0
            r3 = r11
            r4 = r2
            r11 = r10
        L19:
            if (r10 >= r1) goto L5c
            boolean r5 = r9.get(r10)
            r5 = r5 ^ r3
            r6 = 1
            if (r5 == 0) goto L29
            r5 = r13[r4]
            int r5 = r5 + r6
            r13[r4] = r5
            goto L59
        L29:
            int r5 = r0 + (-1)
            if (r4 != r5) goto L53
            r7 = 1060320051(0x3f333333, float:0.7)
            float r7 = patternMatchVariance(r13, r12, r7)
            r8 = 1056293519(0x3ef5c28f, float:0.48)
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 >= 0) goto L40
            int[] r9 = new int[]{r11, r10}
            return r9
        L40:
            r7 = r13[r2]
            r8 = r13[r6]
            int r7 = r7 + r8
            int r11 = r11 + r7
            int r7 = r0 + (-2)
            r8 = 2
            java.lang.System.arraycopy(r13, r8, r13, r2, r7)
            r13[r7] = r2
            r13[r5] = r2
            int r4 = r4 + (-1)
            goto L55
        L53:
            int r4 = r4 + 1
        L55:
            r13[r4] = r6
            r3 = r3 ^ 1
        L59:
            int r10 = r10 + 1
            goto L19
        L5c:
            com.google.zxing.NotFoundException r9 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEANReader.findGuardPattern(com.google.zxing.common.BitArray, int, boolean, int[], int[]):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int decodeDigit(com.google.zxing.common.BitArray r4, int[] r5, int r6, int[][] r7) throws com.google.zxing.NotFoundException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            recordPattern(r4, r6, r5)
            int r4 = r7.length
            r6 = 1056293519(0x3ef5c28f, float:0.48)
            r0 = -1
            r1 = 0
        Le:
            if (r1 >= r4) goto L22
            r2 = r7[r1]
            r3 = 1060320051(0x3f333333, float:0.7)
            float r2 = patternMatchVariance(r5, r2, r3)
            int r3 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r3 >= 0) goto L1f
            r0 = r1
            r6 = r2
        L1f:
            int r1 = r1 + 1
            goto Le
        L22:
            if (r0 < 0) goto L25
            return r0
        L25:
            com.google.zxing.NotFoundException r4 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEANReader.decodeDigit(com.google.zxing.common.BitArray, int[], int, int[][]):int");
    }
}
