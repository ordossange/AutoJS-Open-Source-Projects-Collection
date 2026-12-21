package com.google.firebase.database.core.view.filter;

import com.google.firebase.database.snapshot.Index;

/* JADX INFO: loaded from: classes.dex */
public class IndexedFilter implements NodeFilter {
    private final Index index;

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
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.filter.IndexedFilter.filtersNodes():boolean");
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
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.filter.IndexedFilter.getIndexedFilter():com.google.firebase.database.core.view.filter.NodeFilter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public IndexedFilter(com.google.firebase.database.snapshot.Index r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.index = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.filter.IndexedFilter.<init>(com.google.firebase.database.snapshot.Index):void");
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
    public com.google.firebase.database.snapshot.IndexedNode updateChild(com.google.firebase.database.snapshot.IndexedNode r3, com.google.firebase.database.snapshot.ChildKey r4, com.google.firebase.database.snapshot.Node r5, com.google.firebase.database.core.Path r6, com.google.firebase.database.core.view.filter.NodeFilter.CompleteChildSource r7, com.google.firebase.database.core.view.filter.ChildChangeAccumulator r8) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.Index r7 = r2.index
            boolean r7 = r3.hasIndex(r7)
            java.lang.String r0 = "The index must match the filter"
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r7, r0)
            com.google.firebase.database.snapshot.Node r7 = r3.getNode()
            com.google.firebase.database.snapshot.Node r0 = r7.getImmediateChild(r4)
            com.google.firebase.database.snapshot.Node r1 = r0.getChild(r6)
            com.google.firebase.database.snapshot.Node r6 = r5.getChild(r6)
            boolean r6 = r1.equals(r6)
            if (r6 == 0) goto L31
            boolean r6 = r0.isEmpty()
            boolean r1 = r5.isEmpty()
            if (r6 != r1) goto L31
            return r3
        L31:
            if (r8 == 0) goto L66
            boolean r6 = r5.isEmpty()
            if (r6 == 0) goto L51
            boolean r6 = r7.hasChild(r4)
            if (r6 == 0) goto L47
            com.google.firebase.database.core.view.Change r6 = com.google.firebase.database.core.view.Change.childRemovedChange(r4, r0)
            r8.trackChildChange(r6)
            goto L66
        L47:
            boolean r6 = r7.isLeafNode()
            java.lang.String r8 = "A child remove without an old child only makes sense on a leaf node"
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r6, r8)
            goto L66
        L51:
            boolean r6 = r0.isEmpty()
            if (r6 == 0) goto L5f
            com.google.firebase.database.core.view.Change r6 = com.google.firebase.database.core.view.Change.childAddedChange(r4, r5)
            r8.trackChildChange(r6)
            goto L66
        L5f:
            com.google.firebase.database.core.view.Change r6 = com.google.firebase.database.core.view.Change.childChangedChange(r4, r5, r0)
            r8.trackChildChange(r6)
        L66:
            boolean r6 = r7.isLeafNode()
            if (r6 == 0) goto L73
            boolean r6 = r5.isEmpty()
            if (r6 == 0) goto L73
            return r3
        L73:
            com.google.firebase.database.snapshot.IndexedNode r3 = r3.updateChild(r4, r5)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.filter.IndexedFilter.updateChild(com.google.firebase.database.snapshot.IndexedNode, com.google.firebase.database.snapshot.ChildKey, com.google.firebase.database.snapshot.Node, com.google.firebase.database.core.Path, com.google.firebase.database.core.view.filter.NodeFilter$CompleteChildSource, com.google.firebase.database.core.view.filter.ChildChangeAccumulator):com.google.firebase.database.snapshot.IndexedNode");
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
    public com.google.firebase.database.snapshot.IndexedNode updateFullNode(com.google.firebase.database.snapshot.IndexedNode r5, com.google.firebase.database.snapshot.IndexedNode r6, com.google.firebase.database.core.view.filter.ChildChangeAccumulator r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.Index r0 = r4.index
            boolean r0 = r6.hasIndex(r0)
            java.lang.String r1 = "Can't use IndexedNode that doesn't have filter's index"
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r0, r1)
            if (r7 == 0) goto La6
            com.google.firebase.database.snapshot.Node r0 = r5.getNode()
            java.util.Iterator r0 = r0.iterator()
        L1a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L44
            java.lang.Object r1 = r0.next()
            com.google.firebase.database.snapshot.NamedNode r1 = (com.google.firebase.database.snapshot.NamedNode) r1
            com.google.firebase.database.snapshot.Node r2 = r6.getNode()
            com.google.firebase.database.snapshot.ChildKey r3 = r1.getName()
            boolean r2 = r2.hasChild(r3)
            if (r2 != 0) goto L1a
            com.google.firebase.database.snapshot.ChildKey r2 = r1.getName()
            com.google.firebase.database.snapshot.Node r1 = r1.getNode()
            com.google.firebase.database.core.view.Change r1 = com.google.firebase.database.core.view.Change.childRemovedChange(r2, r1)
            r7.trackChildChange(r1)
            goto L1a
        L44:
            com.google.firebase.database.snapshot.Node r0 = r6.getNode()
            boolean r0 = r0.isLeafNode()
            if (r0 != 0) goto La6
            com.google.firebase.database.snapshot.Node r0 = r6.getNode()
            java.util.Iterator r0 = r0.iterator()
        L56:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto La6
            java.lang.Object r1 = r0.next()
            com.google.firebase.database.snapshot.NamedNode r1 = (com.google.firebase.database.snapshot.NamedNode) r1
            com.google.firebase.database.snapshot.Node r2 = r5.getNode()
            com.google.firebase.database.snapshot.ChildKey r3 = r1.getName()
            boolean r2 = r2.hasChild(r3)
            if (r2 == 0) goto L96
            com.google.firebase.database.snapshot.Node r2 = r5.getNode()
            com.google.firebase.database.snapshot.ChildKey r3 = r1.getName()
            com.google.firebase.database.snapshot.Node r2 = r2.getImmediateChild(r3)
            com.google.firebase.database.snapshot.Node r3 = r1.getNode()
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L56
            com.google.firebase.database.snapshot.ChildKey r3 = r1.getName()
            com.google.firebase.database.snapshot.Node r1 = r1.getNode()
            com.google.firebase.database.core.view.Change r1 = com.google.firebase.database.core.view.Change.childChangedChange(r3, r1, r2)
            r7.trackChildChange(r1)
            goto L56
        L96:
            com.google.firebase.database.snapshot.ChildKey r2 = r1.getName()
            com.google.firebase.database.snapshot.Node r1 = r1.getNode()
            com.google.firebase.database.core.view.Change r1 = com.google.firebase.database.core.view.Change.childAddedChange(r2, r1)
            r7.trackChildChange(r1)
            goto L56
        La6:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.filter.IndexedFilter.updateFullNode(com.google.firebase.database.snapshot.IndexedNode, com.google.firebase.database.snapshot.IndexedNode, com.google.firebase.database.core.view.filter.ChildChangeAccumulator):com.google.firebase.database.snapshot.IndexedNode");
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
            com.google.firebase.database.snapshot.Node r0 = r2.getNode()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L10
            return r2
        L10:
            com.google.firebase.database.snapshot.IndexedNode r2 = r2.updatePriority(r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.filter.IndexedFilter.updatePriority(com.google.firebase.database.snapshot.IndexedNode, com.google.firebase.database.snapshot.Node):com.google.firebase.database.snapshot.IndexedNode");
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.filter.IndexedFilter.getIndex():com.google.firebase.database.snapshot.Index");
    }
}
