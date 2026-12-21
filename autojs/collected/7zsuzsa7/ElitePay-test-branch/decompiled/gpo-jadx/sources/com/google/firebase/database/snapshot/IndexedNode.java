package com.google.firebase.database.snapshot;

import com.google.firebase.database.collection.ImmutableSortedSet;

/* JADX INFO: loaded from: classes.dex */
public class IndexedNode implements Iterable<NamedNode> {
    private static final ImmutableSortedSet<NamedNode> FALLBACK_INDEX;
    private final Index index;
    private ImmutableSortedSet<NamedNode> indexed;
    private final Node node;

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
            com.google.firebase.database.collection.ImmutableSortedSet r0 = new com.google.firebase.database.collection.ImmutableSortedSet
            java.util.List r1 = java.util.Collections.emptyList()
            r2 = 0
            r0.<init>(r1, r2)
            com.google.firebase.database.snapshot.IndexedNode.FALLBACK_INDEX = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.IndexedNode.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private IndexedNode(com.google.firebase.database.snapshot.Node r2, com.google.firebase.database.snapshot.Index r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.index = r3
            r1.node = r2
            r2 = 0
            r1.indexed = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.IndexedNode.<init>(com.google.firebase.database.snapshot.Node, com.google.firebase.database.snapshot.Index):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private IndexedNode(com.google.firebase.database.snapshot.Node r2, com.google.firebase.database.snapshot.Index r3, com.google.firebase.database.collection.ImmutableSortedSet<com.google.firebase.database.snapshot.NamedNode> r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.index = r3
            r1.node = r2
            r1.indexed = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.IndexedNode.<init>(com.google.firebase.database.snapshot.Node, com.google.firebase.database.snapshot.Index, com.google.firebase.database.collection.ImmutableSortedSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void ensureIndexed() {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.ImmutableSortedSet<com.google.firebase.database.snapshot.NamedNode> r0 = r7.indexed
            if (r0 != 0) goto L66
            com.google.firebase.database.snapshot.Index r0 = r7.index
            com.google.firebase.database.snapshot.KeyIndex r1 = com.google.firebase.database.snapshot.KeyIndex.getInstance()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L1a
            com.google.firebase.database.collection.ImmutableSortedSet<com.google.firebase.database.snapshot.NamedNode> r0 = com.google.firebase.database.snapshot.IndexedNode.FALLBACK_INDEX
            r7.indexed = r0
            goto L66
        L1a:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.google.firebase.database.snapshot.Node r1 = r7.node
            java.util.Iterator r1 = r1.iterator()
            r2 = 0
            r3 = r2
        L27:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L56
            java.lang.Object r4 = r1.next()
            com.google.firebase.database.snapshot.NamedNode r4 = (com.google.firebase.database.snapshot.NamedNode) r4
            if (r3 != 0) goto L44
            com.google.firebase.database.snapshot.Index r3 = r7.index
            com.google.firebase.database.snapshot.Node r5 = r4.getNode()
            boolean r3 = r3.isDefinedOn(r5)
            if (r3 == 0) goto L42
            goto L44
        L42:
            r3 = r2
            goto L45
        L44:
            r3 = 1
        L45:
            com.google.firebase.database.snapshot.NamedNode r5 = new com.google.firebase.database.snapshot.NamedNode
            com.google.firebase.database.snapshot.ChildKey r6 = r4.getName()
            com.google.firebase.database.snapshot.Node r4 = r4.getNode()
            r5.<init>(r6, r4)
            r0.add(r5)
            goto L27
        L56:
            if (r3 == 0) goto L62
            com.google.firebase.database.collection.ImmutableSortedSet r1 = new com.google.firebase.database.collection.ImmutableSortedSet
            com.google.firebase.database.snapshot.Index r2 = r7.index
            r1.<init>(r0, r2)
            r7.indexed = r1
            goto L66
        L62:
            com.google.firebase.database.collection.ImmutableSortedSet<com.google.firebase.database.snapshot.NamedNode> r0 = com.google.firebase.database.snapshot.IndexedNode.FALLBACK_INDEX
            r7.indexed = r0
        L66:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.IndexedNode.ensureIndexed():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.firebase.database.snapshot.IndexedNode from(com.google.firebase.database.snapshot.Node r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.IndexedNode r0 = new com.google.firebase.database.snapshot.IndexedNode
            com.google.firebase.database.snapshot.PriorityIndex r1 = com.google.firebase.database.snapshot.PriorityIndex.getInstance()
            r0.<init>(r2, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.IndexedNode.from(com.google.firebase.database.snapshot.Node):com.google.firebase.database.snapshot.IndexedNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.firebase.database.snapshot.IndexedNode from(com.google.firebase.database.snapshot.Node r1, com.google.firebase.database.snapshot.Index r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.IndexedNode r0 = new com.google.firebase.database.snapshot.IndexedNode
            r0.<init>(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.IndexedNode.from(com.google.firebase.database.snapshot.Node, com.google.firebase.database.snapshot.Index):com.google.firebase.database.snapshot.IndexedNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean hasIndex(com.google.firebase.database.snapshot.Index r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.Index r0 = r1.index
            if (r0 != r2) goto Lb
            r2 = 1
            goto Lc
        Lb:
            r2 = 0
        Lc:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.IndexedNode.hasIndex(com.google.firebase.database.snapshot.Index):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.Node getNode() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.Node r0 = r1.node
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.IndexedNode.getNode():com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.lang.Iterable
    public java.util.Iterator<com.google.firebase.database.snapshot.NamedNode> iterator() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.ensureIndexed()
            com.google.firebase.database.collection.ImmutableSortedSet<com.google.firebase.database.snapshot.NamedNode> r0 = r2.indexed
            com.google.firebase.database.collection.ImmutableSortedSet<com.google.firebase.database.snapshot.NamedNode> r1 = com.google.firebase.database.snapshot.IndexedNode.FALLBACK_INDEX
            boolean r0 = com.google.android.gms.common.internal.Objects.equal(r0, r1)
            if (r0 == 0) goto L19
            com.google.firebase.database.snapshot.Node r0 = r2.node
            java.util.Iterator r0 = r0.iterator()
            return r0
        L19:
            com.google.firebase.database.collection.ImmutableSortedSet<com.google.firebase.database.snapshot.NamedNode> r0 = r2.indexed
            java.util.Iterator r0 = r0.iterator()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.IndexedNode.iterator():java.util.Iterator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.Iterator<com.google.firebase.database.snapshot.NamedNode> reverseIterator() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.ensureIndexed()
            com.google.firebase.database.collection.ImmutableSortedSet<com.google.firebase.database.snapshot.NamedNode> r0 = r2.indexed
            com.google.firebase.database.collection.ImmutableSortedSet<com.google.firebase.database.snapshot.NamedNode> r1 = com.google.firebase.database.snapshot.IndexedNode.FALLBACK_INDEX
            boolean r0 = com.google.android.gms.common.internal.Objects.equal(r0, r1)
            if (r0 == 0) goto L19
            com.google.firebase.database.snapshot.Node r0 = r2.node
            java.util.Iterator r0 = r0.reverseIterator()
            return r0
        L19:
            com.google.firebase.database.collection.ImmutableSortedSet<com.google.firebase.database.snapshot.NamedNode> r0 = r2.indexed
            java.util.Iterator r0 = r0.reverseIterator()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.IndexedNode.reverseIterator():java.util.Iterator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.IndexedNode updateChild(com.google.firebase.database.snapshot.ChildKey r5, com.google.firebase.database.snapshot.Node r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.Node r0 = r4.node
            com.google.firebase.database.snapshot.Node r0 = r0.updateImmediateChild(r5, r6)
            com.google.firebase.database.collection.ImmutableSortedSet<com.google.firebase.database.snapshot.NamedNode> r1 = r4.indexed
            com.google.firebase.database.collection.ImmutableSortedSet<com.google.firebase.database.snapshot.NamedNode> r2 = com.google.firebase.database.snapshot.IndexedNode.FALLBACK_INDEX
            boolean r1 = com.google.android.gms.common.internal.Objects.equal(r1, r2)
            if (r1 == 0) goto L25
            com.google.firebase.database.snapshot.Index r1 = r4.index
            boolean r1 = r1.isDefinedOn(r6)
            if (r1 != 0) goto L25
            com.google.firebase.database.snapshot.IndexedNode r5 = new com.google.firebase.database.snapshot.IndexedNode
            com.google.firebase.database.snapshot.Index r6 = r4.index
            r5.<init>(r0, r6, r2)
            return r5
        L25:
            com.google.firebase.database.collection.ImmutableSortedSet<com.google.firebase.database.snapshot.NamedNode> r1 = r4.indexed
            if (r1 == 0) goto L58
            boolean r1 = com.google.android.gms.common.internal.Objects.equal(r1, r2)
            if (r1 == 0) goto L30
            goto L58
        L30:
            com.google.firebase.database.snapshot.Node r1 = r4.node
            com.google.firebase.database.snapshot.Node r1 = r1.getImmediateChild(r5)
            com.google.firebase.database.collection.ImmutableSortedSet<com.google.firebase.database.snapshot.NamedNode> r2 = r4.indexed
            com.google.firebase.database.snapshot.NamedNode r3 = new com.google.firebase.database.snapshot.NamedNode
            r3.<init>(r5, r1)
            com.google.firebase.database.collection.ImmutableSortedSet r1 = r2.remove(r3)
            boolean r2 = r6.isEmpty()
            if (r2 != 0) goto L50
            com.google.firebase.database.snapshot.NamedNode r2 = new com.google.firebase.database.snapshot.NamedNode
            r2.<init>(r5, r6)
            com.google.firebase.database.collection.ImmutableSortedSet r1 = r1.insert(r2)
        L50:
            com.google.firebase.database.snapshot.IndexedNode r5 = new com.google.firebase.database.snapshot.IndexedNode
            com.google.firebase.database.snapshot.Index r6 = r4.index
            r5.<init>(r0, r6, r1)
            return r5
        L58:
            com.google.firebase.database.snapshot.IndexedNode r5 = new com.google.firebase.database.snapshot.IndexedNode
            com.google.firebase.database.snapshot.Index r6 = r4.index
            r1 = 0
            r5.<init>(r0, r6, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.IndexedNode.updateChild(com.google.firebase.database.snapshot.ChildKey, com.google.firebase.database.snapshot.Node):com.google.firebase.database.snapshot.IndexedNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.IndexedNode updatePriority(com.google.firebase.database.snapshot.Node r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.IndexedNode r0 = new com.google.firebase.database.snapshot.IndexedNode
            com.google.firebase.database.snapshot.Node r1 = r3.node
            com.google.firebase.database.snapshot.Node r4 = r1.updatePriority(r4)
            com.google.firebase.database.snapshot.Index r1 = r3.index
            com.google.firebase.database.collection.ImmutableSortedSet<com.google.firebase.database.snapshot.NamedNode> r2 = r3.indexed
            r0.<init>(r4, r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.IndexedNode.updatePriority(com.google.firebase.database.snapshot.Node):com.google.firebase.database.snapshot.IndexedNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.NamedNode getFirstChild() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.Node r0 = r3.node
            boolean r0 = r0 instanceof com.google.firebase.database.snapshot.ChildrenNode
            if (r0 != 0) goto Ld
            r0 = 0
            return r0
        Ld:
            r3.ensureIndexed()
            com.google.firebase.database.collection.ImmutableSortedSet<com.google.firebase.database.snapshot.NamedNode> r0 = r3.indexed
            com.google.firebase.database.collection.ImmutableSortedSet<com.google.firebase.database.snapshot.NamedNode> r1 = com.google.firebase.database.snapshot.IndexedNode.FALLBACK_INDEX
            boolean r0 = com.google.android.gms.common.internal.Objects.equal(r0, r1)
            if (r0 == 0) goto L2e
            com.google.firebase.database.snapshot.Node r0 = r3.node
            com.google.firebase.database.snapshot.ChildrenNode r0 = (com.google.firebase.database.snapshot.ChildrenNode) r0
            com.google.firebase.database.snapshot.ChildKey r0 = r0.getFirstChildKey()
            com.google.firebase.database.snapshot.NamedNode r1 = new com.google.firebase.database.snapshot.NamedNode
            com.google.firebase.database.snapshot.Node r2 = r3.node
            com.google.firebase.database.snapshot.Node r2 = r2.getImmediateChild(r0)
            r1.<init>(r0, r2)
            return r1
        L2e:
            com.google.firebase.database.collection.ImmutableSortedSet<com.google.firebase.database.snapshot.NamedNode> r0 = r3.indexed
            java.lang.Object r0 = r0.getMinEntry()
            com.google.firebase.database.snapshot.NamedNode r0 = (com.google.firebase.database.snapshot.NamedNode) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.IndexedNode.getFirstChild():com.google.firebase.database.snapshot.NamedNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.NamedNode getLastChild() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.Node r0 = r3.node
            boolean r0 = r0 instanceof com.google.firebase.database.snapshot.ChildrenNode
            if (r0 != 0) goto Ld
            r0 = 0
            return r0
        Ld:
            r3.ensureIndexed()
            com.google.firebase.database.collection.ImmutableSortedSet<com.google.firebase.database.snapshot.NamedNode> r0 = r3.indexed
            com.google.firebase.database.collection.ImmutableSortedSet<com.google.firebase.database.snapshot.NamedNode> r1 = com.google.firebase.database.snapshot.IndexedNode.FALLBACK_INDEX
            boolean r0 = com.google.android.gms.common.internal.Objects.equal(r0, r1)
            if (r0 == 0) goto L2e
            com.google.firebase.database.snapshot.Node r0 = r3.node
            com.google.firebase.database.snapshot.ChildrenNode r0 = (com.google.firebase.database.snapshot.ChildrenNode) r0
            com.google.firebase.database.snapshot.ChildKey r0 = r0.getLastChildKey()
            com.google.firebase.database.snapshot.NamedNode r1 = new com.google.firebase.database.snapshot.NamedNode
            com.google.firebase.database.snapshot.Node r2 = r3.node
            com.google.firebase.database.snapshot.Node r2 = r2.getImmediateChild(r0)
            r1.<init>(r0, r2)
            return r1
        L2e:
            com.google.firebase.database.collection.ImmutableSortedSet<com.google.firebase.database.snapshot.NamedNode> r0 = r3.indexed
            java.lang.Object r0 = r0.getMaxEntry()
            com.google.firebase.database.snapshot.NamedNode r0 = (com.google.firebase.database.snapshot.NamedNode) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.IndexedNode.getLastChild():com.google.firebase.database.snapshot.NamedNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.ChildKey getPredecessorChildName(com.google.firebase.database.snapshot.ChildKey r3, com.google.firebase.database.snapshot.Node r4, com.google.firebase.database.snapshot.Index r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.Index r0 = r2.index
            com.google.firebase.database.snapshot.KeyIndex r1 = com.google.firebase.database.snapshot.KeyIndex.getInstance()
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L22
            com.google.firebase.database.snapshot.Index r0 = r2.index
            boolean r5 = r0.equals(r5)
            if (r5 == 0) goto L1a
            goto L22
        L1a:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Index not available in IndexedNode!"
            r3.<init>(r4)
            throw r3
        L22:
            r2.ensureIndexed()
            com.google.firebase.database.collection.ImmutableSortedSet<com.google.firebase.database.snapshot.NamedNode> r5 = r2.indexed
            com.google.firebase.database.collection.ImmutableSortedSet<com.google.firebase.database.snapshot.NamedNode> r0 = com.google.firebase.database.snapshot.IndexedNode.FALLBACK_INDEX
            boolean r5 = com.google.android.gms.common.internal.Objects.equal(r5, r0)
            if (r5 == 0) goto L36
            com.google.firebase.database.snapshot.Node r4 = r2.node
            com.google.firebase.database.snapshot.ChildKey r3 = r4.getPredecessorChildKey(r3)
            return r3
        L36:
            com.google.firebase.database.collection.ImmutableSortedSet<com.google.firebase.database.snapshot.NamedNode> r5 = r2.indexed
            com.google.firebase.database.snapshot.NamedNode r0 = new com.google.firebase.database.snapshot.NamedNode
            r0.<init>(r3, r4)
            java.lang.Object r3 = r5.getPredecessorEntry(r0)
            com.google.firebase.database.snapshot.NamedNode r3 = (com.google.firebase.database.snapshot.NamedNode) r3
            if (r3 == 0) goto L4a
            com.google.firebase.database.snapshot.ChildKey r3 = r3.getName()
            goto L4b
        L4a:
            r3 = 0
        L4b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.IndexedNode.getPredecessorChildName(com.google.firebase.database.snapshot.ChildKey, com.google.firebase.database.snapshot.Node, com.google.firebase.database.snapshot.Index):com.google.firebase.database.snapshot.ChildKey");
    }
}
