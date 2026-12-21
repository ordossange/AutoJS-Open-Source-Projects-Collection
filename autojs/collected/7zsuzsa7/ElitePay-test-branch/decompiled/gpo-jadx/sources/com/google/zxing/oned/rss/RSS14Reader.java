package com.google.zxing.oned.rss;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class RSS14Reader extends AbstractRSSReader {
    private static final int[][] FINDER_PATTERNS;
    private static final int[] INSIDE_GSUM;
    private static final int[] INSIDE_ODD_TOTAL_SUBSET;
    private static final int[] INSIDE_ODD_WIDEST;
    private static final int[] OUTSIDE_EVEN_TOTAL_SUBSET;
    private static final int[] OUTSIDE_GSUM;
    private static final int[] OUTSIDE_ODD_WIDEST;
    private final List<Pair> possibleLeftPairs;
    private final List<Pair> possibleRightPairs;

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
            r0 = 70
            r1 = 126(0x7e, float:1.77E-43)
            r2 = 1
            r3 = 10
            r4 = 34
            int[] r0 = new int[]{r2, r3, r4, r0, r1}
            com.google.zxing.oned.rss.RSS14Reader.OUTSIDE_EVEN_TOTAL_SUBSET = r0
            r0 = 48
            r1 = 81
            r3 = 4
            r4 = 20
            int[] r0 = new int[]{r3, r4, r0, r1}
            com.google.zxing.oned.rss.RSS14Reader.INSIDE_ODD_TOTAL_SUBSET = r0
            r0 = 2015(0x7df, float:2.824E-42)
            r1 = 2715(0xa9b, float:3.805E-42)
            r4 = 0
            r5 = 161(0xa1, float:2.26E-43)
            r6 = 961(0x3c1, float:1.347E-42)
            int[] r0 = new int[]{r4, r5, r6, r0, r1}
            com.google.zxing.oned.rss.RSS14Reader.OUTSIDE_GSUM = r0
            r0 = 1036(0x40c, float:1.452E-42)
            r1 = 1516(0x5ec, float:2.124E-42)
            r5 = 336(0x150, float:4.71E-43)
            int[] r0 = new int[]{r4, r5, r0, r1}
            com.google.zxing.oned.rss.RSS14Reader.INSIDE_GSUM = r0
            r0 = 8
            r1 = 6
            r4 = 3
            int[] r5 = new int[]{r0, r1, r3, r4, r2}
            com.google.zxing.oned.rss.RSS14Reader.OUTSIDE_ODD_WIDEST = r5
            r5 = 2
            int[] r6 = new int[]{r5, r3, r1, r0}
            com.google.zxing.oned.rss.RSS14Reader.INSIDE_ODD_WIDEST = r6
            int[] r7 = new int[]{r4, r0, r5, r2}
            r6 = 5
            int[] r8 = new int[]{r4, r6, r6, r2}
            r9 = 7
            int[] r10 = new int[]{r4, r4, r9, r2}
            r11 = 9
            int[] r12 = new int[]{r4, r2, r11, r2}
            int[] r3 = new int[]{r5, r9, r3, r2}
            int[] r1 = new int[]{r5, r6, r1, r2}
            int[] r13 = new int[]{r5, r4, r0, r2}
            int[] r14 = new int[]{r2, r6, r9, r2}
            int[] r15 = new int[]{r2, r4, r11, r2}
            r9 = r10
            r10 = r12
            r11 = r3
            r12 = r1
            int[][] r0 = new int[][]{r7, r8, r9, r10, r11, r12, r13, r14, r15}
            com.google.zxing.oned.rss.RSS14Reader.FINDER_PATTERNS = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.RSS14Reader.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public RSS14Reader() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.possibleLeftPairs = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.possibleRightPairs = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.RSS14Reader.<init>():void");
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
    public com.google.zxing.Result decodeRow(int r7, com.google.zxing.common.BitArray r8, java.util.Map<com.google.zxing.DecodeHintType, ?> r9) throws com.google.zxing.NotFoundException {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            com.google.zxing.oned.rss.Pair r1 = r6.decodePair(r8, r0, r7, r9)
            java.util.List<com.google.zxing.oned.rss.Pair> r2 = r6.possibleLeftPairs
            addOrTally(r2, r1)
            r8.reverse()
            r1 = 1
            com.google.zxing.oned.rss.Pair r7 = r6.decodePair(r8, r1, r7, r9)
            java.util.List<com.google.zxing.oned.rss.Pair> r9 = r6.possibleRightPairs
            addOrTally(r9, r7)
            r8.reverse()
            java.util.List<com.google.zxing.oned.rss.Pair> r7 = r6.possibleLeftPairs
            int r7 = r7.size()
            r8 = r0
        L26:
            if (r8 >= r7) goto L5e
            java.util.List<com.google.zxing.oned.rss.Pair> r9 = r6.possibleLeftPairs
            java.lang.Object r9 = r9.get(r8)
            com.google.zxing.oned.rss.Pair r9 = (com.google.zxing.oned.rss.Pair) r9
            int r2 = r9.getCount()
            if (r2 <= r1) goto L5b
            java.util.List<com.google.zxing.oned.rss.Pair> r2 = r6.possibleRightPairs
            int r2 = r2.size()
            r3 = r0
        L3d:
            if (r3 >= r2) goto L5b
            java.util.List<com.google.zxing.oned.rss.Pair> r4 = r6.possibleRightPairs
            java.lang.Object r4 = r4.get(r3)
            com.google.zxing.oned.rss.Pair r4 = (com.google.zxing.oned.rss.Pair) r4
            int r5 = r4.getCount()
            if (r5 <= r1) goto L58
            boolean r5 = checkChecksum(r9, r4)
            if (r5 == 0) goto L58
            com.google.zxing.Result r7 = constructResult(r9, r4)
            return r7
        L58:
            int r3 = r3 + 1
            goto L3d
        L5b:
            int r8 = r8 + 1
            goto L26
        L5e:
            com.google.zxing.NotFoundException r7 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.RSS14Reader.decodeRow(int, com.google.zxing.common.BitArray, java.util.Map):com.google.zxing.Result");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void addOrTally(java.util.Collection<com.google.zxing.oned.rss.Pair> r4, com.google.zxing.oned.rss.Pair r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r5 != 0) goto L8
            return
        L8:
            java.util.Iterator r0 = r4.iterator()
        Lc:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L26
            java.lang.Object r1 = r0.next()
            com.google.zxing.oned.rss.Pair r1 = (com.google.zxing.oned.rss.Pair) r1
            int r2 = r1.getValue()
            int r3 = r5.getValue()
            if (r2 != r3) goto Lc
            r1.incrementCount()
            goto L29
        L26:
            r4.add(r5)
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.RSS14Reader.addOrTally(java.util.Collection, com.google.zxing.oned.rss.Pair):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.oned.OneDReader, com.google.zxing.Reader
    public void reset() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<com.google.zxing.oned.rss.Pair> r0 = r1.possibleLeftPairs
            r0.clear()
            java.util.List<com.google.zxing.oned.rss.Pair> r0 = r1.possibleRightPairs
            r0.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.RSS14Reader.reset():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.Result constructResult(com.google.zxing.oned.rss.Pair r8, com.google.zxing.oned.rss.Pair r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r8.getValue()
            long r0 = (long) r0
            r2 = 4537077(0x453af5, double:2.241614E-317)
            long r0 = r0 * r2
            int r2 = r9.getValue()
            long r2 = (long) r2
            long r0 = r0 + r2
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r2 = 14
            r1.<init>(r2)
            int r2 = r0.length()
            r3 = 13
            int r2 = 13 - r2
        L27:
            r4 = 48
            if (r2 <= 0) goto L31
            r1.append(r4)
            int r2 = r2 + (-1)
            goto L27
        L31:
            r1.append(r0)
            r0 = 0
            r2 = r0
            r5 = r2
        L37:
            if (r2 >= r3) goto L48
            char r6 = r1.charAt(r2)
            int r6 = r6 - r4
            r7 = r2 & 1
            if (r7 != 0) goto L44
            int r6 = r6 * 3
        L44:
            int r5 = r5 + r6
            int r2 = r2 + 1
            goto L37
        L48:
            r2 = 10
            int r5 = r5 % r2
            int r3 = 10 - r5
            if (r3 != r2) goto L50
            r3 = r0
        L50:
            r1.append(r3)
            com.google.zxing.oned.rss.FinderPattern r8 = r8.getFinderPattern()
            com.google.zxing.ResultPoint[] r8 = r8.getResultPoints()
            com.google.zxing.oned.rss.FinderPattern r9 = r9.getFinderPattern()
            com.google.zxing.ResultPoint[] r9 = r9.getResultPoints()
            com.google.zxing.Result r2 = new com.google.zxing.Result
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r3 = 4
            com.google.zxing.ResultPoint[] r3 = new com.google.zxing.ResultPoint[r3]
            r4 = r8[r0]
            r3[r0] = r4
            r4 = 1
            r8 = r8[r4]
            r3[r4] = r8
            r8 = 2
            r0 = r9[r0]
            r3[r8] = r0
            r8 = r9[r4]
            r9 = 3
            r3[r9] = r8
            com.google.zxing.BarcodeFormat r8 = com.google.zxing.BarcodeFormat.RSS_14
            r9 = 0
            r2.<init>(r1, r9, r3, r8)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.RSS14Reader.constructResult(com.google.zxing.oned.rss.Pair, com.google.zxing.oned.rss.Pair):com.google.zxing.Result");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean checkChecksum(com.google.zxing.oned.rss.Pair r2, com.google.zxing.oned.rss.Pair r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.getChecksumPortion()
            int r1 = r3.getChecksumPortion()
            int r1 = r1 * 16
            int r0 = r0 + r1
            int r0 = r0 % 79
            com.google.zxing.oned.rss.FinderPattern r2 = r2.getFinderPattern()
            int r2 = r2.getValue()
            int r2 = r2 * 9
            com.google.zxing.oned.rss.FinderPattern r3 = r3.getFinderPattern()
            int r3 = r3.getValue()
            int r2 = r2 + r3
            r3 = 72
            if (r2 <= r3) goto L2b
            int r2 = r2 + (-1)
        L2b:
            r3 = 8
            if (r2 <= r3) goto L31
            int r2 = r2 + (-1)
        L31:
            if (r0 != r2) goto L35
            r2 = 1
            goto L36
        L35:
            r2 = 0
        L36:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.RSS14Reader.checkChecksum(com.google.zxing.oned.rss.Pair, com.google.zxing.oned.rss.Pair):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.zxing.oned.rss.Pair decodePair(com.google.zxing.common.BitArray r7, boolean r8, int r9, java.util.Map<com.google.zxing.DecodeHintType, ?> r10) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = 0
            int[] r2 = r6.findFinderPattern(r7, r1, r8)     // Catch: com.google.zxing.NotFoundException -> L5e
            com.google.zxing.oned.rss.FinderPattern r3 = r6.parseFoundFinderPattern(r7, r9, r8, r2)     // Catch: com.google.zxing.NotFoundException -> L5e
            if (r10 != 0) goto L13
            r10 = r0
            goto L1b
        L13:
            com.google.zxing.DecodeHintType r4 = com.google.zxing.DecodeHintType.NEED_RESULT_POINT_CALLBACK     // Catch: com.google.zxing.NotFoundException -> L5e
            java.lang.Object r10 = r10.get(r4)     // Catch: com.google.zxing.NotFoundException -> L5e
            com.google.zxing.ResultPointCallback r10 = (com.google.zxing.ResultPointCallback) r10     // Catch: com.google.zxing.NotFoundException -> L5e
        L1b:
            r4 = 1
            if (r10 == 0) goto L3a
            r5 = r2[r1]     // Catch: com.google.zxing.NotFoundException -> L5e
            r2 = r2[r4]     // Catch: com.google.zxing.NotFoundException -> L5e
            int r5 = r5 + r2
            float r2 = (float) r5     // Catch: com.google.zxing.NotFoundException -> L5e
            r5 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r5
            if (r8 == 0) goto L31
            int r8 = r7.getSize()     // Catch: com.google.zxing.NotFoundException -> L5e
            int r8 = r8 - r4
            float r8 = (float) r8     // Catch: com.google.zxing.NotFoundException -> L5e
            float r2 = r8 - r2
        L31:
            com.google.zxing.ResultPoint r8 = new com.google.zxing.ResultPoint     // Catch: com.google.zxing.NotFoundException -> L5e
            float r9 = (float) r9     // Catch: com.google.zxing.NotFoundException -> L5e
            r8.<init>(r2, r9)     // Catch: com.google.zxing.NotFoundException -> L5e
            r10.foundPossibleResultPoint(r8)     // Catch: com.google.zxing.NotFoundException -> L5e
        L3a:
            com.google.zxing.oned.rss.DataCharacter r8 = r6.decodeDataCharacter(r7, r3, r4)     // Catch: com.google.zxing.NotFoundException -> L5e
            com.google.zxing.oned.rss.DataCharacter r7 = r6.decodeDataCharacter(r7, r3, r1)     // Catch: com.google.zxing.NotFoundException -> L5e
            com.google.zxing.oned.rss.Pair r9 = new com.google.zxing.oned.rss.Pair     // Catch: com.google.zxing.NotFoundException -> L5e
            int r10 = r8.getValue()     // Catch: com.google.zxing.NotFoundException -> L5e
            int r10 = r10 * 1597
            int r1 = r7.getValue()     // Catch: com.google.zxing.NotFoundException -> L5e
            int r10 = r10 + r1
            int r8 = r8.getChecksumPortion()     // Catch: com.google.zxing.NotFoundException -> L5e
            int r7 = r7.getChecksumPortion()     // Catch: com.google.zxing.NotFoundException -> L5e
            int r7 = r7 * 4
            int r8 = r8 + r7
            r9.<init>(r10, r8, r3)     // Catch: com.google.zxing.NotFoundException -> L5e
            return r9
        L5e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.RSS14Reader.decodePair(com.google.zxing.common.BitArray, boolean, int, java.util.Map):com.google.zxing.oned.rss.Pair");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.zxing.oned.rss.DataCharacter decodeDataCharacter(com.google.zxing.common.BitArray r18, com.google.zxing.oned.rss.FinderPattern r19, boolean r20) throws com.google.zxing.NotFoundException {
        /*
            Method dump skipped, instruction units count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.RSS14Reader.decodeDataCharacter(com.google.zxing.common.BitArray, com.google.zxing.oned.rss.FinderPattern, boolean):com.google.zxing.oned.rss.DataCharacter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int[] findFinderPattern(com.google.zxing.common.BitArray r11, int r12, boolean r13) throws com.google.zxing.NotFoundException {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r10.getDecodeFinderCounters()
            r1 = 0
            r0[r1] = r1
            r2 = 1
            r0[r2] = r1
            r3 = 2
            r0[r3] = r1
            r4 = 3
            r0[r4] = r1
            int r5 = r11.getSize()
            r6 = r1
        L1a:
            if (r12 >= r5) goto L27
            boolean r6 = r11.get(r12)
            r6 = r6 ^ r2
            if (r13 != r6) goto L24
            goto L27
        L24:
            int r12 = r12 + 1
            goto L1a
        L27:
            r13 = r12
            r7 = r1
        L29:
            if (r12 >= r5) goto L63
            boolean r8 = r11.get(r12)
            r8 = r8 ^ r6
            if (r8 == 0) goto L38
            r8 = r0[r7]
            int r8 = r8 + r2
            r0[r7] = r8
            goto L60
        L38:
            if (r7 != r4) goto L5a
            boolean r8 = isFinderPattern(r0)
            if (r8 == 0) goto L45
            int[] r11 = new int[]{r13, r12}
            return r11
        L45:
            r8 = r0[r1]
            r9 = r0[r2]
            int r8 = r8 + r9
            int r13 = r13 + r8
            r8 = r0[r3]
            r0[r1] = r8
            r8 = r0[r4]
            r0[r2] = r8
            r0[r3] = r1
            r0[r4] = r1
            int r7 = r7 + (-1)
            goto L5c
        L5a:
            int r7 = r7 + 1
        L5c:
            r0[r7] = r2
            r6 = r6 ^ 1
        L60:
            int r12 = r12 + 1
            goto L29
        L63:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.RSS14Reader.findFinderPattern(com.google.zxing.common.BitArray, int, boolean):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.zxing.oned.rss.FinderPattern parseFoundFinderPattern(com.google.zxing.common.BitArray r12, int r13, boolean r14, int[] r15) throws com.google.zxing.NotFoundException {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r15[r0]
            boolean r1 = r12.get(r1)
            r2 = r15[r0]
            r3 = 1
            int r2 = r2 - r3
        L10:
            if (r2 < 0) goto L1c
            boolean r4 = r12.get(r2)
            r4 = r4 ^ r1
            if (r4 == 0) goto L1c
            int r2 = r2 + (-1)
            goto L10
        L1c:
            int r2 = r2 + r3
            r1 = r15[r0]
            int r1 = r1 - r2
            int[] r4 = r11.getDecodeFinderCounters()
            int r5 = r4.length
            int r5 = r5 - r3
            java.lang.System.arraycopy(r4, r0, r4, r3, r5)
            r4[r0] = r1
            int[][] r0 = com.google.zxing.oned.rss.RSS14Reader.FINDER_PATTERNS
            int r6 = parseFinderValue(r4, r0)
            r0 = r15[r3]
            if (r14 == 0) goto L44
            int r14 = r12.getSize()
            int r14 = r14 - r3
            int r14 = r14 - r2
            int r12 = r12.getSize()
            int r12 = r12 - r3
            int r12 = r12 - r0
            r9 = r12
            r8 = r14
            goto L46
        L44:
            r9 = r0
            r8 = r2
        L46:
            com.google.zxing.oned.rss.FinderPattern r12 = new com.google.zxing.oned.rss.FinderPattern
            r14 = r15[r3]
            int[] r7 = new int[]{r2, r14}
            r5 = r12
            r10 = r13
            r5.<init>(r6, r7, r8, r9, r10)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.RSS14Reader.parseFoundFinderPattern(com.google.zxing.common.BitArray, int, boolean, int[]):com.google.zxing.oned.rss.FinderPattern");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void adjustOddEvenCounts(boolean r10, int r11) throws com.google.zxing.NotFoundException {
        /*
            Method dump skipped, instruction units count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.RSS14Reader.adjustOddEvenCounts(boolean, int):void");
    }
}
