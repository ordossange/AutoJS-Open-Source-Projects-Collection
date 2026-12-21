package com.google.firebase.database.core.view.filter;

import com.google.firebase.database.snapshot.Index;
import com.google.firebase.database.snapshot.NamedNode;

/* JADX INFO: loaded from: classes.dex */
public class RangedFilter implements NodeFilter {
    private final NamedNode endPost;
    private final Index index;
    private final IndexedFilter indexedFilter;
    private final NamedNode startPost;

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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.filter.RangedFilter.filtersNodes():boolean");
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.filter.RangedFilter.updatePriority(com.google.firebase.database.snapshot.IndexedNode, com.google.firebase.database.snapshot.Node):com.google.firebase.database.snapshot.IndexedNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public RangedFilter(com.google.firebase.database.core.view.QueryParams r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            com.google.firebase.database.core.view.filter.IndexedFilter r0 = new com.google.firebase.database.core.view.filter.IndexedFilter
            com.google.firebase.database.snapshot.Index r1 = r3.getIndex()
            r0.<init>(r1)
            r2.indexedFilter = r0
            com.google.firebase.database.snapshot.Index r0 = r3.getIndex()
            r2.index = r0
            com.google.firebase.database.snapshot.NamedNode r0 = getStartPost(r3)
            r2.startPost = r0
            com.google.firebase.database.snapshot.NamedNode r3 = getEndPost(r3)
            r2.endPost = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.filter.RangedFilter.<init>(com.google.firebase.database.core.view.QueryParams):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.NamedNode getStartPost() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.NamedNode r0 = r1.startPost
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.filter.RangedFilter.getStartPost():com.google.firebase.database.snapshot.NamedNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.NamedNode getEndPost() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.NamedNode r0 = r1.endPost
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.filter.RangedFilter.getEndPost():com.google.firebase.database.snapshot.NamedNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.firebase.database.snapshot.NamedNode getStartPost(com.google.firebase.database.core.view.QueryParams r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.hasStart()
            if (r0 == 0) goto L1c
            com.google.firebase.database.snapshot.ChildKey r0 = r2.getIndexStartName()
            com.google.firebase.database.snapshot.Index r1 = r2.getIndex()
            com.google.firebase.database.snapshot.Node r2 = r2.getIndexStartValue()
            com.google.firebase.database.snapshot.NamedNode r2 = r1.makePost(r0, r2)
            return r2
        L1c:
            com.google.firebase.database.snapshot.Index r2 = r2.getIndex()
            com.google.firebase.database.snapshot.NamedNode r2 = r2.minPost()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.filter.RangedFilter.getStartPost(com.google.firebase.database.core.view.QueryParams):com.google.firebase.database.snapshot.NamedNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.firebase.database.snapshot.NamedNode getEndPost(com.google.firebase.database.core.view.QueryParams r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.hasEnd()
            if (r0 == 0) goto L1c
            com.google.firebase.database.snapshot.ChildKey r0 = r2.getIndexEndName()
            com.google.firebase.database.snapshot.Index r1 = r2.getIndex()
            com.google.firebase.database.snapshot.Node r2 = r2.getIndexEndValue()
            com.google.firebase.database.snapshot.NamedNode r2 = r1.makePost(r0, r2)
            return r2
        L1c:
            com.google.firebase.database.snapshot.Index r2 = r2.getIndex()
            com.google.firebase.database.snapshot.NamedNode r2 = r2.maxPost()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.filter.RangedFilter.getEndPost(com.google.firebase.database.core.view.QueryParams):com.google.firebase.database.snapshot.NamedNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean matches(com.google.firebase.database.snapshot.NamedNode r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.Index r0 = r2.index
            com.google.firebase.database.snapshot.NamedNode r1 = r2.getStartPost()
            int r0 = r0.compare(r1, r3)
            if (r0 > 0) goto L1f
            com.google.firebase.database.snapshot.Index r0 = r2.index
            com.google.firebase.database.snapshot.NamedNode r1 = r2.getEndPost()
            int r3 = r0.compare(r3, r1)
            if (r3 > 0) goto L1f
            r3 = 1
            return r3
        L1f:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.filter.RangedFilter.matches(com.google.firebase.database.snapshot.NamedNode):boolean");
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
            com.google.firebase.database.snapshot.NamedNode r0 = new com.google.firebase.database.snapshot.NamedNode
            r0.<init>(r9, r10)
            boolean r0 = r7.matches(r0)
            if (r0 != 0) goto L14
            com.google.firebase.database.snapshot.EmptyNode r10 = com.google.firebase.database.snapshot.EmptyNode.Empty()
        L14:
            r3 = r10
            com.google.firebase.database.core.view.filter.IndexedFilter r0 = r7.indexedFilter
            r1 = r8
            r2 = r9
            r4 = r11
            r5 = r12
            r6 = r13
            com.google.firebase.database.snapshot.IndexedNode r8 = r0.updateChild(r1, r2, r3, r4, r5, r6)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.filter.RangedFilter.updateChild(com.google.firebase.database.snapshot.IndexedNode, com.google.firebase.database.snapshot.ChildKey, com.google.firebase.database.snapshot.Node, com.google.firebase.database.core.Path, com.google.firebase.database.core.view.filter.NodeFilter$CompleteChildSource, com.google.firebase.database.core.view.filter.ChildChangeAccumulator):com.google.firebase.database.snapshot.IndexedNode");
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
    public com.google.firebase.database.snapshot.IndexedNode updateFullNode(com.google.firebase.database.snapshot.IndexedNode r4, com.google.firebase.database.snapshot.IndexedNode r5, com.google.firebase.database.core.view.filter.ChildChangeAccumulator r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.Node r0 = r5.getNode()
            boolean r0 = r0.isLeafNode()
            if (r0 == 0) goto L1a
            com.google.firebase.database.snapshot.EmptyNode r5 = com.google.firebase.database.snapshot.EmptyNode.Empty()
            com.google.firebase.database.snapshot.Index r0 = r3.index
            com.google.firebase.database.snapshot.IndexedNode r5 = com.google.firebase.database.snapshot.IndexedNode.from(r5, r0)
            goto L46
        L1a:
            com.google.firebase.database.snapshot.Node r0 = com.google.firebase.database.snapshot.PriorityUtilities.NullPriority()
            com.google.firebase.database.snapshot.IndexedNode r0 = r5.updatePriority(r0)
            java.util.Iterator r5 = r5.iterator()
        L26:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L45
            java.lang.Object r1 = r5.next()
            com.google.firebase.database.snapshot.NamedNode r1 = (com.google.firebase.database.snapshot.NamedNode) r1
            boolean r2 = r3.matches(r1)
            if (r2 != 0) goto L26
            com.google.firebase.database.snapshot.ChildKey r1 = r1.getName()
            com.google.firebase.database.snapshot.EmptyNode r2 = com.google.firebase.database.snapshot.EmptyNode.Empty()
            com.google.firebase.database.snapshot.IndexedNode r0 = r0.updateChild(r1, r2)
            goto L26
        L45:
            r5 = r0
        L46:
            com.google.firebase.database.core.view.filter.IndexedFilter r0 = r3.indexedFilter
            com.google.firebase.database.snapshot.IndexedNode r4 = r0.updateFullNode(r4, r5, r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.filter.RangedFilter.updateFullNode(com.google.firebase.database.snapshot.IndexedNode, com.google.firebase.database.snapshot.IndexedNode, com.google.firebase.database.core.view.filter.ChildChangeAccumulator):com.google.firebase.database.snapshot.IndexedNode");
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
            com.google.firebase.database.core.view.filter.IndexedFilter r0 = r1.indexedFilter
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.filter.RangedFilter.getIndexedFilter():com.google.firebase.database.core.view.filter.NodeFilter");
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.filter.RangedFilter.getIndex():com.google.firebase.database.snapshot.Index");
    }
}
