package com.google.firebase.database.core.view.filter;

import com.google.firebase.database.snapshot.Index;

/* JADX INFO: loaded from: classes.dex */
public class LimitedFilter implements NodeFilter {
    private final Index index;
    private final int limit;
    private final RangedFilter rangedFilter;
    private final boolean reverse;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.view.filter.NodeFilter
    public boolean filtersNodes() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.filter.LimitedFilter.filtersNodes():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.view.filter.NodeFilter
    public com.google.firebase.database.snapshot.IndexedNode updatePriority(com.google.firebase.database.snapshot.IndexedNode r2, com.google.firebase.database.snapshot.Node r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.filter.LimitedFilter.updatePriority(com.google.firebase.database.snapshot.IndexedNode, com.google.firebase.database.snapshot.Node):com.google.firebase.database.snapshot.IndexedNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public LimitedFilter(com.google.firebase.database.core.view.QueryParams r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            com.google.firebase.database.core.view.filter.RangedFilter r0 = new com.google.firebase.database.core.view.filter.RangedFilter
            r0.<init>(r2)
            r1.rangedFilter = r0
            com.google.firebase.database.snapshot.Index r0 = r2.getIndex()
            r1.index = r0
            int r0 = r2.getLimit()
            r1.limit = r0
            boolean r2 = r2.isViewFromLeft()
            r2 = r2 ^ 1
            r1.reverse = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.filter.LimitedFilter.<init>(com.google.firebase.database.core.view.QueryParams):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.view.filter.NodeFilter
    public com.google.firebase.database.snapshot.IndexedNode updateChild(com.google.firebase.database.snapshot.IndexedNode r8, com.google.firebase.database.snapshot.ChildKey r9, com.google.firebase.database.snapshot.Node r10, com.google.firebase.database.core.Path r11, com.google.firebase.database.core.view.filter.NodeFilter.CompleteChildSource r12, com.google.firebase.database.core.view.filter.ChildChangeAccumulator r13) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.filter.RangedFilter r0 = r7.rangedFilter
            com.google.firebase.database.snapshot.NamedNode r1 = new com.google.firebase.database.snapshot.NamedNode
            r1.<init>(r9, r10)
            boolean r0 = r0.matches(r1)
            if (r0 != 0) goto L16
            com.google.firebase.database.snapshot.EmptyNode r10 = com.google.firebase.database.snapshot.EmptyNode.Empty()
        L16:
            r3 = r10
            com.google.firebase.database.snapshot.Node r10 = r8.getNode()
            com.google.firebase.database.snapshot.Node r10 = r10.getImmediateChild(r9)
            boolean r10 = r10.equals(r3)
            if (r10 == 0) goto L26
            return r8
        L26:
            com.google.firebase.database.snapshot.Node r10 = r8.getNode()
            int r10 = r10.getChildCount()
            int r0 = r7.limit
            if (r10 >= r0) goto L42
            com.google.firebase.database.core.view.filter.RangedFilter r10 = r7.rangedFilter
            com.google.firebase.database.core.view.filter.NodeFilter r0 = r10.getIndexedFilter()
            r1 = r8
            r2 = r9
            r4 = r11
            r5 = r12
            r6 = r13
            com.google.firebase.database.snapshot.IndexedNode r8 = r0.updateChild(r1, r2, r3, r4, r5, r6)
            return r8
        L42:
            r0 = r7
            r1 = r8
            r2 = r9
            r4 = r12
            r5 = r13
            com.google.firebase.database.snapshot.IndexedNode r8 = r0.fullLimitUpdateChild(r1, r2, r3, r4, r5)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.filter.LimitedFilter.updateChild(com.google.firebase.database.snapshot.IndexedNode, com.google.firebase.database.snapshot.ChildKey, com.google.firebase.database.snapshot.Node, com.google.firebase.database.core.Path, com.google.firebase.database.core.view.filter.NodeFilter$CompleteChildSource, com.google.firebase.database.core.view.filter.ChildChangeAccumulator):com.google.firebase.database.snapshot.IndexedNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.snapshot.IndexedNode fullLimitUpdateChild(com.google.firebase.database.snapshot.IndexedNode r8, com.google.firebase.database.snapshot.ChildKey r9, com.google.firebase.database.snapshot.Node r10, com.google.firebase.database.core.view.filter.NodeFilter.CompleteChildSource r11, com.google.firebase.database.core.view.filter.ChildChangeAccumulator r12) {
        /*
            Method dump skipped, instruction units count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.filter.LimitedFilter.fullLimitUpdateChild(com.google.firebase.database.snapshot.IndexedNode, com.google.firebase.database.snapshot.ChildKey, com.google.firebase.database.snapshot.Node, com.google.firebase.database.core.view.filter.NodeFilter$CompleteChildSource, com.google.firebase.database.core.view.filter.ChildChangeAccumulator):com.google.firebase.database.snapshot.IndexedNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.view.filter.NodeFilter
    public com.google.firebase.database.snapshot.IndexedNode updateFullNode(com.google.firebase.database.snapshot.IndexedNode r10, com.google.firebase.database.snapshot.IndexedNode r11, com.google.firebase.database.core.view.filter.ChildChangeAccumulator r12) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.Node r0 = r11.getNode()
            boolean r0 = r0.isLeafNode()
            if (r0 != 0) goto L83
            com.google.firebase.database.snapshot.Node r0 = r11.getNode()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1a
            goto L83
        L1a:
            com.google.firebase.database.snapshot.Node r0 = com.google.firebase.database.snapshot.PriorityUtilities.NullPriority()
            com.google.firebase.database.snapshot.IndexedNode r0 = r11.updatePriority(r0)
            boolean r1 = r9.reverse
            r2 = 1
            if (r1 == 0) goto L39
            java.util.Iterator r11 = r11.reverseIterator()
            com.google.firebase.database.core.view.filter.RangedFilter r1 = r9.rangedFilter
            com.google.firebase.database.snapshot.NamedNode r1 = r1.getEndPost()
            com.google.firebase.database.core.view.filter.RangedFilter r3 = r9.rangedFilter
            com.google.firebase.database.snapshot.NamedNode r3 = r3.getStartPost()
            r4 = -1
            goto L4a
        L39:
            java.util.Iterator r11 = r11.iterator()
            com.google.firebase.database.core.view.filter.RangedFilter r1 = r9.rangedFilter
            com.google.firebase.database.snapshot.NamedNode r1 = r1.getStartPost()
            com.google.firebase.database.core.view.filter.RangedFilter r3 = r9.rangedFilter
            com.google.firebase.database.snapshot.NamedNode r3 = r3.getEndPost()
            r4 = r2
        L4a:
            r5 = 0
            r6 = r5
        L4c:
            boolean r7 = r11.hasNext()
            if (r7 == 0) goto L8d
            java.lang.Object r7 = r11.next()
            com.google.firebase.database.snapshot.NamedNode r7 = (com.google.firebase.database.snapshot.NamedNode) r7
            if (r5 != 0) goto L64
            com.google.firebase.database.snapshot.Index r8 = r9.index
            int r8 = r8.compare(r1, r7)
            int r8 = r8 * r4
            if (r8 > 0) goto L64
            r5 = r2
        L64:
            if (r5 == 0) goto L76
            int r8 = r9.limit
            if (r6 >= r8) goto L76
            com.google.firebase.database.snapshot.Index r8 = r9.index
            int r8 = r8.compare(r7, r3)
            int r8 = r8 * r4
            if (r8 > 0) goto L76
            int r6 = r6 + 1
            goto L4c
        L76:
            com.google.firebase.database.snapshot.ChildKey r7 = r7.getName()
            com.google.firebase.database.snapshot.EmptyNode r8 = com.google.firebase.database.snapshot.EmptyNode.Empty()
            com.google.firebase.database.snapshot.IndexedNode r0 = r0.updateChild(r7, r8)
            goto L4c
        L83:
            com.google.firebase.database.snapshot.EmptyNode r11 = com.google.firebase.database.snapshot.EmptyNode.Empty()
            com.google.firebase.database.snapshot.Index r0 = r9.index
            com.google.firebase.database.snapshot.IndexedNode r0 = com.google.firebase.database.snapshot.IndexedNode.from(r11, r0)
        L8d:
            com.google.firebase.database.core.view.filter.RangedFilter r11 = r9.rangedFilter
            com.google.firebase.database.core.view.filter.NodeFilter r11 = r11.getIndexedFilter()
            com.google.firebase.database.snapshot.IndexedNode r10 = r11.updateFullNode(r10, r0, r12)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.filter.LimitedFilter.updateFullNode(com.google.firebase.database.snapshot.IndexedNode, com.google.firebase.database.snapshot.IndexedNode, com.google.firebase.database.core.view.filter.ChildChangeAccumulator):com.google.firebase.database.snapshot.IndexedNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.view.filter.NodeFilter
    public com.google.firebase.database.core.view.filter.NodeFilter getIndexedFilter() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.filter.RangedFilter r0 = r1.rangedFilter
            com.google.firebase.database.core.view.filter.NodeFilter r0 = r0.getIndexedFilter()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.filter.LimitedFilter.getIndexedFilter():com.google.firebase.database.core.view.filter.NodeFilter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.view.filter.NodeFilter
    public com.google.firebase.database.snapshot.Index getIndex() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.Index r0 = r1.index
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.filter.LimitedFilter.getIndex():com.google.firebase.database.snapshot.Index");
    }
}
