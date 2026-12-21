package com.google.zxing.oned.rss.expanded;

import com.google.zxing.oned.rss.AbstractRSSReader;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class RSSExpandedReader extends AbstractRSSReader {
    private static final int[] EVEN_TOTAL_SUBSET;
    private static final int[][] FINDER_PATTERNS;
    private static final int[][] FINDER_PATTERN_SEQUENCES;
    private static final int FINDER_PAT_A = 0;
    private static final int FINDER_PAT_B = 1;
    private static final int FINDER_PAT_C = 2;
    private static final int FINDER_PAT_D = 3;
    private static final int FINDER_PAT_E = 4;
    private static final int FINDER_PAT_F = 5;
    private static final int[] GSUM;
    private static final int MAX_PAIRS = 11;
    private static final int[] SYMBOL_WIDEST;
    private static final int[][] WEIGHTS;
    private final List<ExpandedPair> pairs;
    private final List<ExpandedRow> rows;
    private final int[] startEnd;
    private boolean startFromEven;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public RSSExpandedReader() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 11
            r0.<init>(r1)
            r2.pairs = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.rows = r0
            r0 = 2
            int[] r0 = new int[r0]
            r2.startEnd = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.RSSExpandedReader.<init>():void");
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
            Method dump skipped, instruction units count: 902
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.RSSExpandedReader.<clinit>():void");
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
    public com.google.zxing.Result decodeRow(int r2, com.google.zxing.common.BitArray r3, java.util.Map<com.google.zxing.DecodeHintType, ?> r4) throws com.google.zxing.NotFoundException, com.google.zxing.FormatException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair> r4 = r1.pairs
            r4.clear()
            r4 = 0
            r1.startFromEven = r4
            java.util.List r4 = r1.decodeRow2pairs(r2, r3)     // Catch: com.google.zxing.NotFoundException -> L16
            com.google.zxing.Result r2 = constructResult(r4)     // Catch: com.google.zxing.NotFoundException -> L16
            return r2
        L16:
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair> r4 = r1.pairs
            r4.clear()
            r4 = 1
            r1.startFromEven = r4
            java.util.List r2 = r1.decodeRow2pairs(r2, r3)
            com.google.zxing.Result r2 = constructResult(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.RSSExpandedReader.decodeRow(int, com.google.zxing.common.BitArray, java.util.Map):com.google.zxing.Result");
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
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair> r0 = r1.pairs
            r0.clear()
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedRow> r0 = r1.rows
            r0.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.RSSExpandedReader.reset():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair> decodeRow2pairs(int r3, com.google.zxing.common.BitArray r4) throws com.google.zxing.NotFoundException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair> r0 = r2.pairs     // Catch: com.google.zxing.NotFoundException -> L11
            com.google.zxing.oned.rss.expanded.ExpandedPair r0 = r2.retrieveNextPair(r4, r0, r3)     // Catch: com.google.zxing.NotFoundException -> L11
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair> r1 = r2.pairs     // Catch: com.google.zxing.NotFoundException -> L11
            r1.add(r0)     // Catch: com.google.zxing.NotFoundException -> L11
            goto L5
        L11:
            r4 = move-exception
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair> r0 = r2.pairs
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L43
            boolean r4 = r2.checkChecksum()
            if (r4 == 0) goto L23
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair> r3 = r2.pairs
            return r3
        L23:
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedRow> r4 = r2.rows
            boolean r4 = r4.isEmpty()
            r0 = 0
            r2.storeRow(r3, r0)
            if (r4 != 0) goto L3e
            java.util.List r3 = r2.checkRows(r0)
            if (r3 == 0) goto L36
            return r3
        L36:
            r3 = 1
            java.util.List r3 = r2.checkRows(r3)
            if (r3 == 0) goto L3e
            return r3
        L3e:
            com.google.zxing.NotFoundException r3 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r3
        L43:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.RSSExpandedReader.decodeRow2pairs(int, com.google.zxing.common.BitArray):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair> checkRows(boolean r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedRow> r0 = r3.rows
            int r0 = r0.size()
            r1 = 25
            r2 = 0
            if (r0 <= r1) goto L16
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedRow> r4 = r3.rows
            r4.clear()
            return r2
        L16:
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair> r0 = r3.pairs
            r0.clear()
            if (r4 == 0) goto L22
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedRow> r0 = r3.rows
            java.util.Collections.reverse(r0)
        L22:
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: com.google.zxing.NotFoundException -> L2c
            r0.<init>()     // Catch: com.google.zxing.NotFoundException -> L2c
            r1 = 0
            java.util.List r2 = r3.checkRows(r0, r1)     // Catch: com.google.zxing.NotFoundException -> L2c
        L2c:
            if (r4 == 0) goto L33
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedRow> r4 = r3.rows
            java.util.Collections.reverse(r4)
        L33:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.RSSExpandedReader.checkRows(boolean):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair> checkRows(java.util.List<com.google.zxing.oned.rss.expanded.ExpandedRow> r6, int r7) throws com.google.zxing.NotFoundException {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedRow> r0 = r5.rows
            int r0 = r0.size()
            if (r7 >= r0) goto L63
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedRow> r0 = r5.rows
            java.lang.Object r0 = r0.get(r7)
            com.google.zxing.oned.rss.expanded.ExpandedRow r0 = (com.google.zxing.oned.rss.expanded.ExpandedRow) r0
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair> r1 = r5.pairs
            r1.clear()
            int r1 = r6.size()
            r2 = 0
        L1f:
            if (r2 >= r1) goto L33
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair> r3 = r5.pairs
            java.lang.Object r4 = r6.get(r2)
            com.google.zxing.oned.rss.expanded.ExpandedRow r4 = (com.google.zxing.oned.rss.expanded.ExpandedRow) r4
            java.util.List r4 = r4.getPairs()
            r3.addAll(r4)
            int r2 = r2 + 1
            goto L1f
        L33:
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair> r1 = r5.pairs
            java.util.List r2 = r0.getPairs()
            r1.addAll(r2)
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair> r1 = r5.pairs
            boolean r1 = isValidSequence(r1)
            if (r1 != 0) goto L45
            goto L60
        L45:
            boolean r1 = r5.checkChecksum()
            if (r1 == 0) goto L4e
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair> r6 = r5.pairs
            return r6
        L4e:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r1.addAll(r6)
            r1.add(r0)
            int r0 = r7 + 1
            java.util.List r6 = r5.checkRows(r1, r0)     // Catch: com.google.zxing.NotFoundException -> L60
            return r6
        L60:
            int r7 = r7 + 1
            goto L5
        L63:
            com.google.zxing.NotFoundException r6 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.RSSExpandedReader.checkRows(java.util.List, int):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isValidSequence(java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair> r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[][] r0 = com.google.zxing.oned.rss.expanded.RSSExpandedReader.FINDER_PATTERN_SEQUENCES
            int r1 = r0.length
            r2 = 0
            r3 = r2
        La:
            if (r3 >= r1) goto L37
            r4 = r0[r3]
            int r5 = r8.size()
            int r6 = r4.length
            if (r5 <= r6) goto L16
            goto L2f
        L16:
            r5 = r2
        L17:
            int r6 = r8.size()
            if (r5 >= r6) goto L35
            java.lang.Object r6 = r8.get(r5)
            com.google.zxing.oned.rss.expanded.ExpandedPair r6 = (com.google.zxing.oned.rss.expanded.ExpandedPair) r6
            com.google.zxing.oned.rss.FinderPattern r6 = r6.getFinderPattern()
            int r6 = r6.getValue()
            r7 = r4[r5]
            if (r6 == r7) goto L32
        L2f:
            int r3 = r3 + 1
            goto La
        L32:
            int r5 = r5 + 1
            goto L17
        L35:
            r8 = 1
            return r8
        L37:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.RSSExpandedReader.isValidSequence(java.util.List):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void storeRow(int r6, boolean r7) {
        /*
            r5 = this;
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
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedRow> r3 = r5.rows
            int r3 = r3.size()
            if (r1 >= r3) goto L2e
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedRow> r3 = r5.rows
            java.lang.Object r3 = r3.get(r1)
            com.google.zxing.oned.rss.expanded.ExpandedRow r3 = (com.google.zxing.oned.rss.expanded.ExpandedRow) r3
            int r4 = r3.getRowNumber()
            if (r4 <= r6) goto L25
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair> r0 = r5.pairs
            boolean r0 = r3.isEquivalent(r0)
            goto L2e
        L25:
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair> r2 = r5.pairs
            boolean r2 = r3.isEquivalent(r2)
            int r1 = r1 + 1
            goto L8
        L2e:
            if (r0 != 0) goto L51
            if (r2 == 0) goto L33
            goto L51
        L33:
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair> r0 = r5.pairs
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedRow> r2 = r5.rows
            boolean r0 = isPartialRow(r0, r2)
            if (r0 == 0) goto L3e
            return
        L3e:
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedRow> r0 = r5.rows
            com.google.zxing.oned.rss.expanded.ExpandedRow r2 = new com.google.zxing.oned.rss.expanded.ExpandedRow
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair> r3 = r5.pairs
            r2.<init>(r3, r6, r7)
            r0.add(r1, r2)
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair> r6 = r5.pairs
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedRow> r7 = r5.rows
            removePartialRows(r6, r7)
        L51:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.RSSExpandedReader.storeRow(int, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void removePartialRows(java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair> r4, java.util.List<com.google.zxing.oned.rss.expanded.ExpandedRow> r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Iterator r5 = r5.iterator()
        L9:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L53
            java.lang.Object r0 = r5.next()
            com.google.zxing.oned.rss.expanded.ExpandedRow r0 = (com.google.zxing.oned.rss.expanded.ExpandedRow) r0
            java.util.List r1 = r0.getPairs()
            int r1 = r1.size()
            int r2 = r4.size()
            if (r1 != r2) goto L24
            goto L9
        L24:
            java.util.List r0 = r0.getPairs()
            java.util.Iterator r0 = r0.iterator()
        L2c:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L4f
            java.lang.Object r1 = r0.next()
            com.google.zxing.oned.rss.expanded.ExpandedPair r1 = (com.google.zxing.oned.rss.expanded.ExpandedPair) r1
            java.util.Iterator r2 = r4.iterator()
        L3c:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L9
            java.lang.Object r3 = r2.next()
            com.google.zxing.oned.rss.expanded.ExpandedPair r3 = (com.google.zxing.oned.rss.expanded.ExpandedPair) r3
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L3c
            goto L2c
        L4f:
            r5.remove()
            goto L9
        L53:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.RSSExpandedReader.removePartialRows(java.util.List, java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isPartialRow(java.lang.Iterable<com.google.zxing.oned.rss.expanded.ExpandedPair> r5, java.lang.Iterable<com.google.zxing.oned.rss.expanded.ExpandedRow> r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Iterator r6 = r6.iterator()
        L9:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L42
            java.lang.Object r0 = r6.next()
            com.google.zxing.oned.rss.expanded.ExpandedRow r0 = (com.google.zxing.oned.rss.expanded.ExpandedRow) r0
            java.util.Iterator r1 = r5.iterator()
        L19:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L40
            java.lang.Object r2 = r1.next()
            com.google.zxing.oned.rss.expanded.ExpandedPair r2 = (com.google.zxing.oned.rss.expanded.ExpandedPair) r2
            java.util.List r3 = r0.getPairs()
            java.util.Iterator r3 = r3.iterator()
        L2d:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L9
            java.lang.Object r4 = r3.next()
            com.google.zxing.oned.rss.expanded.ExpandedPair r4 = (com.google.zxing.oned.rss.expanded.ExpandedPair) r4
            boolean r4 = r2.equals(r4)
            if (r4 == 0) goto L2d
            goto L19
        L40:
            r5 = 1
            return r5
        L42:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.RSSExpandedReader.isPartialRow(java.lang.Iterable, java.lang.Iterable):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    java.util.List<com.google.zxing.oned.rss.expanded.ExpandedRow> getRows() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedRow> r0 = r1.rows
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.RSSExpandedReader.getRows():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static com.google.zxing.Result constructResult(java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair> r7) throws com.google.zxing.NotFoundException, com.google.zxing.FormatException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.common.BitArray r0 = com.google.zxing.oned.rss.expanded.BitArrayBuilder.buildBitArray(r7)
            com.google.zxing.oned.rss.expanded.decoders.AbstractExpandedDecoder r0 = com.google.zxing.oned.rss.expanded.decoders.AbstractExpandedDecoder.createDecoder(r0)
            java.lang.String r0 = r0.parseInformation()
            r1 = 0
            java.lang.Object r2 = r7.get(r1)
            com.google.zxing.oned.rss.expanded.ExpandedPair r2 = (com.google.zxing.oned.rss.expanded.ExpandedPair) r2
            com.google.zxing.oned.rss.FinderPattern r2 = r2.getFinderPattern()
            com.google.zxing.ResultPoint[] r2 = r2.getResultPoints()
            int r3 = r7.size()
            r4 = 1
            int r3 = r3 - r4
            java.lang.Object r7 = r7.get(r3)
            com.google.zxing.oned.rss.expanded.ExpandedPair r7 = (com.google.zxing.oned.rss.expanded.ExpandedPair) r7
            com.google.zxing.oned.rss.FinderPattern r7 = r7.getFinderPattern()
            com.google.zxing.ResultPoint[] r7 = r7.getResultPoints()
            com.google.zxing.Result r3 = new com.google.zxing.Result
            r5 = 4
            com.google.zxing.ResultPoint[] r5 = new com.google.zxing.ResultPoint[r5]
            r6 = r2[r1]
            r5[r1] = r6
            r2 = r2[r4]
            r5[r4] = r2
            r2 = 2
            r1 = r7[r1]
            r5[r2] = r1
            r1 = 3
            r7 = r7[r4]
            r5[r1] = r7
            com.google.zxing.BarcodeFormat r7 = com.google.zxing.BarcodeFormat.RSS_EXPANDED
            r1 = 0
            r3.<init>(r0, r1, r5, r7)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.RSSExpandedReader.constructResult(java.util.List):com.google.zxing.Result");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean checkChecksum() {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair> r0 = r8.pairs
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.google.zxing.oned.rss.expanded.ExpandedPair r0 = (com.google.zxing.oned.rss.expanded.ExpandedPair) r0
            com.google.zxing.oned.rss.DataCharacter r2 = r0.getLeftChar()
            com.google.zxing.oned.rss.DataCharacter r0 = r0.getRightChar()
            if (r0 != 0) goto L19
            return r1
        L19:
            int r0 = r0.getChecksumPortion()
            r3 = 2
            r4 = 1
            r5 = r4
        L20:
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair> r6 = r8.pairs
            int r6 = r6.size()
            if (r5 >= r6) goto L4d
            java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair> r6 = r8.pairs
            java.lang.Object r6 = r6.get(r5)
            com.google.zxing.oned.rss.expanded.ExpandedPair r6 = (com.google.zxing.oned.rss.expanded.ExpandedPair) r6
            com.google.zxing.oned.rss.DataCharacter r7 = r6.getLeftChar()
            int r7 = r7.getChecksumPortion()
            int r0 = r0 + r7
            int r7 = r3 + 1
            com.google.zxing.oned.rss.DataCharacter r6 = r6.getRightChar()
            if (r6 == 0) goto L49
            int r6 = r6.getChecksumPortion()
            int r0 = r0 + r6
            int r3 = r3 + 2
            goto L4a
        L49:
            r3 = r7
        L4a:
            int r5 = r5 + 1
            goto L20
        L4d:
            int r0 = r0 % 211
            int r3 = r3 + (-4)
            int r3 = r3 * 211
            int r3 = r3 + r0
            int r0 = r2.getValue()
            if (r3 != r0) goto L5b
            r1 = r4
        L5b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.RSSExpandedReader.checkChecksum():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int getNextSecondBar(com.google.zxing.common.BitArray r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.get(r2)
            if (r0 == 0) goto L14
            int r2 = r1.getNextUnset(r2)
            int r1 = r1.getNextSet(r2)
            goto L1c
        L14:
            int r2 = r1.getNextSet(r2)
            int r1 = r1.getNextUnset(r2)
        L1c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.RSSExpandedReader.getNextSecondBar(com.google.zxing.common.BitArray, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.zxing.oned.rss.expanded.ExpandedPair retrieveNextPair(com.google.zxing.common.BitArray r7, java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair> r8, int r9) throws com.google.zxing.NotFoundException {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r8.size()
            int r0 = r0 % 2
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L11
            r0 = r2
            goto L12
        L11:
            r0 = r1
        L12:
            boolean r3 = r6.startFromEven
            if (r3 == 0) goto L18
            r0 = r0 ^ 1
        L18:
            r3 = -1
            r4 = r2
        L1a:
            r6.findNextPair(r7, r8, r3)
            com.google.zxing.oned.rss.FinderPattern r5 = r6.parseFoundFinderPattern(r7, r9, r0)
            if (r5 != 0) goto L2c
            int[] r3 = r6.startEnd
            r3 = r3[r1]
            int r3 = getNextSecondBar(r7, r3)
            goto L2d
        L2c:
            r4 = r1
        L2d:
            if (r4 != 0) goto L1a
            com.google.zxing.oned.rss.DataCharacter r9 = r6.decodeDataCharacter(r7, r5, r0, r2)
            boolean r3 = r8.isEmpty()
            if (r3 != 0) goto L50
            int r3 = r8.size()
            int r3 = r3 - r2
            java.lang.Object r8 = r8.get(r3)
            com.google.zxing.oned.rss.expanded.ExpandedPair r8 = (com.google.zxing.oned.rss.expanded.ExpandedPair) r8
            boolean r8 = r8.mustBeLast()
            if (r8 != 0) goto L4b
            goto L50
        L4b:
            com.google.zxing.NotFoundException r7 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r7
        L50:
            com.google.zxing.oned.rss.DataCharacter r7 = r6.decodeDataCharacter(r7, r5, r0, r1)     // Catch: com.google.zxing.NotFoundException -> L55
            goto L56
        L55:
            r7 = 0
        L56:
            com.google.zxing.oned.rss.expanded.ExpandedPair r8 = new com.google.zxing.oned.rss.expanded.ExpandedPair
            r8.<init>(r9, r7, r5, r2)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.RSSExpandedReader.retrieveNextPair(com.google.zxing.common.BitArray, java.util.List, int):com.google.zxing.oned.rss.expanded.ExpandedPair");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void findNextPair(com.google.zxing.common.BitArray r12, java.util.List<com.google.zxing.oned.rss.expanded.ExpandedPair> r13, int r14) throws com.google.zxing.NotFoundException {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r11.getDecodeFinderCounters()
            r1 = 0
            r0[r1] = r1
            r2 = 1
            r0[r2] = r1
            r3 = 2
            r0[r3] = r1
            r4 = 3
            r0[r4] = r1
            int r5 = r12.getSize()
            if (r14 < 0) goto L1c
            goto L39
        L1c:
            boolean r14 = r13.isEmpty()
            if (r14 == 0) goto L24
            r14 = r1
            goto L39
        L24:
            int r14 = r13.size()
            int r14 = r14 - r2
            java.lang.Object r14 = r13.get(r14)
            com.google.zxing.oned.rss.expanded.ExpandedPair r14 = (com.google.zxing.oned.rss.expanded.ExpandedPair) r14
            com.google.zxing.oned.rss.FinderPattern r14 = r14.getFinderPattern()
            int[] r14 = r14.getStartEnd()
            r14 = r14[r2]
        L39:
            int r13 = r13.size()
            int r13 = r13 % r3
            if (r13 == 0) goto L42
            r13 = r2
            goto L43
        L42:
            r13 = r1
        L43:
            boolean r6 = r11.startFromEven
            if (r6 == 0) goto L49
            r13 = r13 ^ 1
        L49:
            r6 = r1
        L4a:
            if (r14 >= r5) goto L5a
            boolean r6 = r12.get(r14)
            r7 = r6 ^ 1
            if (r6 == 0) goto L56
            r6 = r7
            goto L5a
        L56:
            int r14 = r14 + 1
            r6 = r7
            goto L4a
        L5a:
            r8 = r1
            r7 = r6
            r6 = r14
        L5d:
            if (r14 >= r5) goto La3
            boolean r9 = r12.get(r14)
            r9 = r9 ^ r7
            if (r9 == 0) goto L6c
            r9 = r0[r8]
            int r9 = r9 + r2
            r0[r8] = r9
            goto La0
        L6c:
            if (r8 != r4) goto L9a
            if (r13 == 0) goto L73
            reverseCounters(r0)
        L73:
            boolean r9 = isFinderPattern(r0)
            if (r9 == 0) goto L80
            int[] r12 = r11.startEnd
            r12[r1] = r6
            r12[r2] = r14
            return
        L80:
            if (r13 == 0) goto L85
            reverseCounters(r0)
        L85:
            r9 = r0[r1]
            r10 = r0[r2]
            int r9 = r9 + r10
            int r6 = r6 + r9
            r9 = r0[r3]
            r0[r1] = r9
            r9 = r0[r4]
            r0[r2] = r9
            r0[r3] = r1
            r0[r4] = r1
            int r8 = r8 + (-1)
            goto L9c
        L9a:
            int r8 = r8 + 1
        L9c:
            r0[r8] = r2
            r7 = r7 ^ 1
        La0:
            int r14 = r14 + 1
            goto L5d
        La3:
            com.google.zxing.NotFoundException r12 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.RSSExpandedReader.findNextPair(com.google.zxing.common.BitArray, java.util.List, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void reverseCounters(int[] r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.length
            r1 = 0
        L7:
            int r2 = r0 / 2
            if (r1 >= r2) goto L1a
            r2 = r5[r1]
            int r3 = r0 - r1
            int r3 = r3 + (-1)
            r4 = r5[r3]
            r5[r1] = r4
            r5[r3] = r2
            int r1 = r1 + 1
            goto L7
        L1a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.RSSExpandedReader.reverseCounters(int[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.zxing.oned.rss.FinderPattern parseFoundFinderPattern(com.google.zxing.common.BitArray r10, int r11, boolean r12) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = 1
            if (r12 == 0) goto L24
            int[] r12 = r9.startEnd
            r12 = r12[r0]
            int r12 = r12 - r1
        Le:
            if (r12 < 0) goto L19
            boolean r2 = r10.get(r12)
            if (r2 != 0) goto L19
            int r12 = r12 + (-1)
            goto Le
        L19:
            int r12 = r12 + r1
            int[] r10 = r9.startEnd
            r2 = r10[r0]
            int r2 = r2 - r12
            r10 = r10[r1]
            r7 = r10
            r6 = r12
            goto L38
        L24:
            int[] r12 = r9.startEnd
            r2 = r12[r0]
            r12 = r12[r1]
            int r12 = r12 + r1
            int r10 = r10.getNextUnset(r12)
            int[] r12 = r9.startEnd
            r12 = r12[r1]
            int r12 = r10 - r12
            r7 = r10
            r6 = r2
            r2 = r12
        L38:
            int[] r10 = r9.getDecodeFinderCounters()
            int r12 = r10.length
            int r12 = r12 - r1
            java.lang.System.arraycopy(r10, r0, r10, r1, r12)
            r10[r0] = r2
            int[][] r12 = com.google.zxing.oned.rss.expanded.RSSExpandedReader.FINDER_PATTERNS     // Catch: com.google.zxing.NotFoundException -> L55
            int r4 = parseFinderValue(r10, r12)     // Catch: com.google.zxing.NotFoundException -> L55
            com.google.zxing.oned.rss.FinderPattern r10 = new com.google.zxing.oned.rss.FinderPattern
            int[] r5 = new int[]{r6, r7}
            r3 = r10
            r8 = r11
            r3.<init>(r4, r5, r6, r7, r8)
            return r10
        L55:
            r10 = 0
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.RSSExpandedReader.parseFoundFinderPattern(com.google.zxing.common.BitArray, int, boolean):com.google.zxing.oned.rss.FinderPattern");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.zxing.oned.rss.DataCharacter decodeDataCharacter(com.google.zxing.common.BitArray r18, com.google.zxing.oned.rss.FinderPattern r19, boolean r20, boolean r21) throws com.google.zxing.NotFoundException {
        /*
            Method dump skipped, instruction units count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.RSSExpandedReader.decodeDataCharacter(com.google.zxing.common.BitArray, com.google.zxing.oned.rss.FinderPattern, boolean, boolean):com.google.zxing.oned.rss.DataCharacter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isNotA1left(com.google.zxing.oned.rss.FinderPattern r1, boolean r2, boolean r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = r1.getValue()
            if (r1 != 0) goto L12
            if (r2 == 0) goto L12
            if (r3 != 0) goto L10
            goto L12
        L10:
            r1 = 0
            goto L13
        L12:
            r1 = 1
        L13:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.RSSExpandedReader.isNotA1left(com.google.zxing.oned.rss.FinderPattern, boolean, boolean):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void adjustOddEvenCounts(int r11) throws com.google.zxing.NotFoundException {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.RSSExpandedReader.adjustOddEvenCounts(int):void");
    }
}
