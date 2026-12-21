package com.google.firebase.database.collection;

import com.google.firebase.database.collection.ImmutableSortedMap;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class RBTreeSortedMap<K, V> extends ImmutableSortedMap<K, V> {
    private Comparator<K> comparator;
    private LLRBNode<K, V> root;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* synthetic */ RBTreeSortedMap(com.google.firebase.database.collection.LLRBNode r2, java.util.Comparator r3, com.google.firebase.database.collection.RBTreeSortedMap.AnonymousClass1 r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.<init>(com.google.firebase.database.collection.LLRBNode, java.util.Comparator, com.google.firebase.database.collection.RBTreeSortedMap$1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    RBTreeSortedMap(java.util.Comparator<K> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            com.google.firebase.database.collection.LLRBEmptyNode r0 = com.google.firebase.database.collection.LLRBEmptyNode.getInstance()
            r1.root = r0
            r1.comparator = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.<init>(java.util.Comparator):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private RBTreeSortedMap(com.google.firebase.database.collection.LLRBNode<K, V> r2, java.util.Comparator<K> r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.root = r2
            r1.comparator = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.<init>(com.google.firebase.database.collection.LLRBNode, java.util.Comparator):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.firebase.database.collection.LLRBNode<K, V> getRoot() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r1.root
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.getRoot():com.google.firebase.database.collection.LLRBNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.collection.LLRBNode<K, V> getNode(K r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r3.root
        L7:
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L26
            java.util.Comparator<K> r1 = r3.comparator
            java.lang.Object r2 = r0.getKey()
            int r1 = r1.compare(r4, r2)
            if (r1 >= 0) goto L1e
            com.google.firebase.database.collection.LLRBNode r0 = r0.getLeft()
            goto L7
        L1e:
            if (r1 != 0) goto L21
            return r0
        L21:
            com.google.firebase.database.collection.LLRBNode r0 = r0.getRight()
            goto L7
        L26:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.getNode(java.lang.Object):com.google.firebase.database.collection.LLRBNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public boolean containsKey(K r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.LLRBNode r2 = r1.getNode(r2)
            if (r2 == 0) goto Ld
            r2 = 1
            goto Le
        Ld:
            r2 = 0
        Le:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.containsKey(java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public V get(K r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.LLRBNode r2 = r1.getNode(r2)
            if (r2 == 0) goto L10
            java.lang.Object r2 = r2.getValue()
            goto L11
        L10:
            r2 = 0
        L11:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.get(java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public com.google.firebase.database.collection.ImmutableSortedMap<K, V> remove(K r9) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r8.containsKey(r9)
            if (r0 != 0) goto Lc
            return r8
        Lc:
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r8.root
            java.util.Comparator<K> r1 = r8.comparator
            com.google.firebase.database.collection.LLRBNode r2 = r0.remove(r9, r1)
            com.google.firebase.database.collection.LLRBNode$Color r5 = com.google.firebase.database.collection.LLRBNode.Color.BLACK
            r6 = 0
            r7 = 0
            r3 = 0
            r4 = 0
            com.google.firebase.database.collection.LLRBNode r9 = r2.copy(r3, r4, r5, r6, r7)
            com.google.firebase.database.collection.RBTreeSortedMap r0 = new com.google.firebase.database.collection.RBTreeSortedMap
            java.util.Comparator<K> r1 = r8.comparator
            r0.<init>(r9, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.remove(java.lang.Object):com.google.firebase.database.collection.ImmutableSortedMap");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public com.google.firebase.database.collection.ImmutableSortedMap<K, V> insert(K r9, V r10) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r8.root
            java.util.Comparator<K> r1 = r8.comparator
            com.google.firebase.database.collection.LLRBNode r2 = r0.insert(r9, r10, r1)
            com.google.firebase.database.collection.LLRBNode$Color r5 = com.google.firebase.database.collection.LLRBNode.Color.BLACK
            r6 = 0
            r7 = 0
            r3 = 0
            r4 = 0
            com.google.firebase.database.collection.LLRBNode r9 = r2.copy(r3, r4, r5, r6, r7)
            com.google.firebase.database.collection.RBTreeSortedMap r10 = new com.google.firebase.database.collection.RBTreeSortedMap
            java.util.Comparator<K> r0 = r8.comparator
            r10.<init>(r9, r0)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.insert(java.lang.Object, java.lang.Object):com.google.firebase.database.collection.ImmutableSortedMap");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public K getMinKey() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r1.root
            com.google.firebase.database.collection.LLRBNode r0 = r0.getMin()
            java.lang.Object r0 = r0.getKey()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.getMinKey():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public K getMaxKey() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r1.root
            com.google.firebase.database.collection.LLRBNode r0 = r0.getMax()
            java.lang.Object r0 = r0.getKey()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.getMaxKey():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public int size() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r1.root
            int r0 = r0.size()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.size():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public boolean isEmpty() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r1.root
            boolean r0 = r0.isEmpty()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.isEmpty():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public void inOrderTraversal(com.google.firebase.database.collection.LLRBNode.NodeVisitor<K, V> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r1.root
            r0.inOrderTraversal(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.inOrderTraversal(com.google.firebase.database.collection.LLRBNode$NodeVisitor):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.ImmutableSortedMap, java.lang.Iterable
    public java.util.Iterator<java.util.Map.Entry<K, V>> iterator() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.ImmutableSortedMapIterator r0 = new com.google.firebase.database.collection.ImmutableSortedMapIterator
            com.google.firebase.database.collection.LLRBNode<K, V> r1 = r5.root
            java.util.Comparator<K> r2 = r5.comparator
            r3 = 0
            r4 = 0
            r0.<init>(r1, r4, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.iterator():java.util.Iterator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public java.util.Iterator<java.util.Map.Entry<K, V>> iteratorFrom(K r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.ImmutableSortedMapIterator r0 = new com.google.firebase.database.collection.ImmutableSortedMapIterator
            com.google.firebase.database.collection.LLRBNode<K, V> r1 = r4.root
            java.util.Comparator<K> r2 = r4.comparator
            r3 = 0
            r0.<init>(r1, r5, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.iteratorFrom(java.lang.Object):java.util.Iterator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public java.util.Iterator<java.util.Map.Entry<K, V>> reverseIteratorFrom(K r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.ImmutableSortedMapIterator r0 = new com.google.firebase.database.collection.ImmutableSortedMapIterator
            com.google.firebase.database.collection.LLRBNode<K, V> r1 = r4.root
            java.util.Comparator<K> r2 = r4.comparator
            r3 = 1
            r0.<init>(r1, r5, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.reverseIteratorFrom(java.lang.Object):java.util.Iterator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public java.util.Iterator<java.util.Map.Entry<K, V>> reverseIterator() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.ImmutableSortedMapIterator r0 = new com.google.firebase.database.collection.ImmutableSortedMapIterator
            com.google.firebase.database.collection.LLRBNode<K, V> r1 = r5.root
            java.util.Comparator<K> r2 = r5.comparator
            r3 = 1
            r4 = 0
            r0.<init>(r1, r4, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.reverseIterator():java.util.Iterator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public K getPredecessorKey(K r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r6.root
            r1 = 0
            r2 = r1
        L9:
            boolean r3 = r0.isEmpty()
            if (r3 != 0) goto L54
            java.util.Comparator<K> r3 = r6.comparator
            java.lang.Object r4 = r0.getKey()
            int r3 = r3.compare(r7, r4)
            if (r3 != 0) goto L45
            com.google.firebase.database.collection.LLRBNode r7 = r0.getLeft()
            boolean r7 = r7.isEmpty()
            if (r7 != 0) goto L3d
            com.google.firebase.database.collection.LLRBNode r7 = r0.getLeft()
        L29:
            com.google.firebase.database.collection.LLRBNode r0 = r7.getRight()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L38
            com.google.firebase.database.collection.LLRBNode r7 = r7.getRight()
            goto L29
        L38:
            java.lang.Object r7 = r7.getKey()
            return r7
        L3d:
            if (r2 == 0) goto L44
            java.lang.Object r7 = r2.getKey()
            return r7
        L44:
            return r1
        L45:
            if (r3 >= 0) goto L4c
            com.google.firebase.database.collection.LLRBNode r0 = r0.getLeft()
            goto L9
        L4c:
            com.google.firebase.database.collection.LLRBNode r2 = r0.getRight()
            r5 = r2
            r2 = r0
            r0 = r5
            goto L9
        L54:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Couldn't find predecessor key of non-present key: "
            r1.<init>(r2)
            java.lang.StringBuilder r7 = r1.append(r7)
            java.lang.String r7 = r7.toString()
            r0.<init>(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.getPredecessorKey(java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public K getSuccessorKey(K r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r6.root
            r1 = 0
            r2 = r1
        L9:
            boolean r3 = r0.isEmpty()
            if (r3 != 0) goto L54
            java.util.Comparator<K> r3 = r6.comparator
            java.lang.Object r4 = r0.getKey()
            int r3 = r3.compare(r4, r7)
            if (r3 != 0) goto L45
            com.google.firebase.database.collection.LLRBNode r7 = r0.getRight()
            boolean r7 = r7.isEmpty()
            if (r7 != 0) goto L3d
            com.google.firebase.database.collection.LLRBNode r7 = r0.getRight()
        L29:
            com.google.firebase.database.collection.LLRBNode r0 = r7.getLeft()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L38
            com.google.firebase.database.collection.LLRBNode r7 = r7.getLeft()
            goto L29
        L38:
            java.lang.Object r7 = r7.getKey()
            return r7
        L3d:
            if (r2 == 0) goto L44
            java.lang.Object r7 = r2.getKey()
            return r7
        L44:
            return r1
        L45:
            if (r3 >= 0) goto L4c
            com.google.firebase.database.collection.LLRBNode r0 = r0.getRight()
            goto L9
        L4c:
            com.google.firebase.database.collection.LLRBNode r2 = r0.getLeft()
            r5 = r2
            r2 = r0
            r0 = r5
            goto L9
        L54:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Couldn't find successor key of non-present key: "
            r1.<init>(r2)
            java.lang.StringBuilder r7 = r1.append(r7)
            java.lang.String r7 = r7.toString()
            r0.<init>(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.getSuccessorKey(java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public int indexOf(K r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r4.root
            r1 = 0
        L8:
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L3b
            java.util.Comparator<K> r2 = r4.comparator
            java.lang.Object r3 = r0.getKey()
            int r2 = r2.compare(r5, r3)
            if (r2 != 0) goto L24
            com.google.firebase.database.collection.LLRBNode r5 = r0.getLeft()
            int r5 = r5.size()
            int r1 = r1 + r5
            return r1
        L24:
            if (r2 >= 0) goto L2b
            com.google.firebase.database.collection.LLRBNode r0 = r0.getLeft()
            goto L8
        L2b:
            com.google.firebase.database.collection.LLRBNode r2 = r0.getLeft()
            int r2 = r2.size()
            int r2 = r2 + 1
            int r1 = r1 + r2
            com.google.firebase.database.collection.LLRBNode r0 = r0.getRight()
            goto L8
        L3b:
            r5 = -1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.indexOf(java.lang.Object):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public java.util.Comparator<K> getComparator() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Comparator<K> r0 = r1.comparator
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.getComparator():java.util.Comparator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <A, B, C> com.google.firebase.database.collection.RBTreeSortedMap<A, C> buildFrom(java.util.List<A> r1, java.util.Map<B, C> r2, com.google.firebase.database.collection.ImmutableSortedMap.Builder.KeyTranslator<A, B> r3, java.util.Comparator<A> r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.RBTreeSortedMap r1 = com.google.firebase.database.collection.RBTreeSortedMap.Builder.buildFrom(r1, r2, r3, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.buildFrom(java.util.List, java.util.Map, com.google.firebase.database.collection.ImmutableSortedMap$Builder$KeyTranslator, java.util.Comparator):com.google.firebase.database.collection.RBTreeSortedMap");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <A, B> com.google.firebase.database.collection.RBTreeSortedMap<A, B> fromMap(java.util.Map<A, B> r2, java.util.Comparator<A> r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.Set r1 = r2.keySet()
            r0.<init>(r1)
            com.google.firebase.database.collection.ImmutableSortedMap$Builder$KeyTranslator r1 = com.google.firebase.database.collection.ImmutableSortedMap.Builder.identityTranslator()
            com.google.firebase.database.collection.RBTreeSortedMap r2 = com.google.firebase.database.collection.RBTreeSortedMap.Builder.buildFrom(r0, r2, r1, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.fromMap(java.util.Map, java.util.Comparator):com.google.firebase.database.collection.RBTreeSortedMap");
    }

    private static class Builder<A, B, C> {
        private final ImmutableSortedMap.Builder.KeyTranslator<A, B> keyTranslator;
        private final List<A> keys;
        private LLRBValueNode<A, C> leaf;
        private LLRBValueNode<A, C> root;
        private final Map<B, C> values;

        static class BooleanChunk {
            public int chunkSize;
            public boolean isOne;

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            BooleanChunk() {
                /*
                    r1 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    r1.<init>()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.Builder.BooleanChunk.<init>():void");
            }
        }

        static class Base1_2 implements Iterable<BooleanChunk> {
            private final int length;
            private long value;

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            static /* synthetic */ int access$000(com.google.firebase.database.collection.RBTreeSortedMap.Builder.Base1_2 r1) {
                /*
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    int r1 = r1.length
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.Builder.Base1_2.access$000(com.google.firebase.database.collection.RBTreeSortedMap$Builder$Base1_2):int");
            }

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            static /* synthetic */ long access$100(com.google.firebase.database.collection.RBTreeSortedMap.Builder.Base1_2 r2) {
                /*
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    long r0 = r2.value
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.Builder.Base1_2.access$100(com.google.firebase.database.collection.RBTreeSortedMap$Builder$Base1_2):long");
            }

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            public Base1_2(int r7) {
                /*
                    r6 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    r6.<init>()
                    int r7 = r7 + 1
                    double r0 = (double) r7
                    double r0 = java.lang.Math.log(r0)
                    r2 = 4611686018427387904(0x4000000000000000, double:2.0)
                    double r4 = java.lang.Math.log(r2)
                    double r0 = r0 / r4
                    double r0 = java.lang.Math.floor(r0)
                    int r0 = (int) r0
                    r6.length = r0
                    double r0 = (double) r0
                    double r0 = java.lang.Math.pow(r2, r0)
                    long r0 = (long) r0
                    r2 = 1
                    long r0 = r0 - r2
                    long r2 = (long) r7
                    long r0 = r0 & r2
                    r6.value = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.Builder.Base1_2.<init>(int):void");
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
            public java.util.Iterator<com.google.firebase.database.collection.RBTreeSortedMap.Builder.BooleanChunk> iterator() {
                /*
                    r1 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    com.google.firebase.database.collection.RBTreeSortedMap$Builder$Base1_2$1 r0 = new com.google.firebase.database.collection.RBTreeSortedMap$Builder$Base1_2$1
                    r0.<init>(r1)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.Builder.Base1_2.iterator():java.util.Iterator");
            }
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Builder(java.util.List<A> r2, java.util.Map<B, C> r3, com.google.firebase.database.collection.ImmutableSortedMap.Builder.KeyTranslator<A, B> r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.keys = r2
                r1.values = r3
                r1.keyTranslator = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.Builder.<init>(java.util.List, java.util.Map, com.google.firebase.database.collection.ImmutableSortedMap$Builder$KeyTranslator):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private C getValue(A r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.Map<B, C> r0 = r2.values
                com.google.firebase.database.collection.ImmutableSortedMap$Builder$KeyTranslator<A, B> r1 = r2.keyTranslator
                java.lang.Object r3 = r1.translate(r3)
                java.lang.Object r3 = r0.get(r3)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.Builder.getValue(java.lang.Object):java.lang.Object");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private com.google.firebase.database.collection.LLRBNode<A, C> buildBalancedTree(int r4, int r5) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r5 != 0) goto Lc
                com.google.firebase.database.collection.LLRBEmptyNode r4 = com.google.firebase.database.collection.LLRBEmptyNode.getInstance()
                return r4
            Lc:
                r0 = 1
                if (r5 != r0) goto L20
                java.util.List<A> r5 = r3.keys
                java.lang.Object r4 = r5.get(r4)
                com.google.firebase.database.collection.LLRBBlackValueNode r5 = new com.google.firebase.database.collection.LLRBBlackValueNode
                java.lang.Object r0 = r3.getValue(r4)
                r1 = 0
                r5.<init>(r4, r0, r1, r1)
                return r5
            L20:
                int r5 = r5 / 2
                int r0 = r4 + r5
                com.google.firebase.database.collection.LLRBNode r4 = r3.buildBalancedTree(r4, r5)
                int r1 = r0 + 1
                com.google.firebase.database.collection.LLRBNode r5 = r3.buildBalancedTree(r1, r5)
                java.util.List<A> r1 = r3.keys
                java.lang.Object r0 = r1.get(r0)
                com.google.firebase.database.collection.LLRBBlackValueNode r1 = new com.google.firebase.database.collection.LLRBBlackValueNode
                java.lang.Object r2 = r3.getValue(r0)
                r1.<init>(r0, r2, r4, r5)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.Builder.buildBalancedTree(int, int):com.google.firebase.database.collection.LLRBNode");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void buildPennant(com.google.firebase.database.collection.LLRBNode.Color r3, int r4, int r5) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r5 + 1
                int r4 = r4 + (-1)
                com.google.firebase.database.collection.LLRBNode r4 = r2.buildBalancedTree(r0, r4)
                java.util.List<A> r0 = r2.keys
                java.lang.Object r5 = r0.get(r5)
                com.google.firebase.database.collection.LLRBNode$Color r0 = com.google.firebase.database.collection.LLRBNode.Color.RED
                r1 = 0
                if (r3 != r0) goto L22
                com.google.firebase.database.collection.LLRBRedValueNode r3 = new com.google.firebase.database.collection.LLRBRedValueNode
                java.lang.Object r0 = r2.getValue(r5)
                r3.<init>(r5, r0, r1, r4)
                goto L2b
            L22:
                com.google.firebase.database.collection.LLRBBlackValueNode r3 = new com.google.firebase.database.collection.LLRBBlackValueNode
                java.lang.Object r0 = r2.getValue(r5)
                r3.<init>(r5, r0, r1, r4)
            L2b:
                com.google.firebase.database.collection.LLRBValueNode<A, C> r4 = r2.root
                if (r4 != 0) goto L34
                r2.root = r3
                r2.leaf = r3
                goto L3b
            L34:
                com.google.firebase.database.collection.LLRBValueNode<A, C> r4 = r2.leaf
                r4.setLeft(r3)
                r2.leaf = r3
            L3b:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.Builder.buildPennant(com.google.firebase.database.collection.LLRBNode$Color, int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static <A, B, C> com.google.firebase.database.collection.RBTreeSortedMap<A, C> buildFrom(java.util.List<A> r3, java.util.Map<B, C> r4, com.google.firebase.database.collection.ImmutableSortedMap.Builder.KeyTranslator<A, B> r5, java.util.Comparator<A> r6) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.collection.RBTreeSortedMap$Builder r0 = new com.google.firebase.database.collection.RBTreeSortedMap$Builder
                r0.<init>(r3, r4, r5)
                java.util.Collections.sort(r3, r6)
                com.google.firebase.database.collection.RBTreeSortedMap$Builder$Base1_2 r4 = new com.google.firebase.database.collection.RBTreeSortedMap$Builder$Base1_2
                int r5 = r3.size()
                r4.<init>(r5)
                java.util.Iterator r4 = r4.iterator()
                int r3 = r3.size()
            L1e:
                boolean r5 = r4.hasNext()
                if (r5 == 0) goto L4b
                java.lang.Object r5 = r4.next()
                com.google.firebase.database.collection.RBTreeSortedMap$Builder$BooleanChunk r5 = (com.google.firebase.database.collection.RBTreeSortedMap.Builder.BooleanChunk) r5
                int r1 = r5.chunkSize
                int r3 = r3 - r1
                boolean r1 = r5.isOne
                if (r1 == 0) goto L39
                com.google.firebase.database.collection.LLRBNode$Color r1 = com.google.firebase.database.collection.LLRBNode.Color.BLACK
                int r5 = r5.chunkSize
                r0.buildPennant(r1, r5, r3)
                goto L1e
            L39:
                com.google.firebase.database.collection.LLRBNode$Color r1 = com.google.firebase.database.collection.LLRBNode.Color.BLACK
                int r2 = r5.chunkSize
                r0.buildPennant(r1, r2, r3)
                int r1 = r5.chunkSize
                int r3 = r3 - r1
                com.google.firebase.database.collection.LLRBNode$Color r1 = com.google.firebase.database.collection.LLRBNode.Color.RED
                int r5 = r5.chunkSize
                r0.buildPennant(r1, r5, r3)
                goto L1e
            L4b:
                com.google.firebase.database.collection.RBTreeSortedMap r3 = new com.google.firebase.database.collection.RBTreeSortedMap
                com.google.firebase.database.collection.LLRBValueNode<A, C> r4 = r0.root
                if (r4 != 0) goto L55
                com.google.firebase.database.collection.LLRBEmptyNode r4 = com.google.firebase.database.collection.LLRBEmptyNode.getInstance()
            L55:
                r5 = 0
                r3.<init>(r4, r6, r5)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.RBTreeSortedMap.Builder.buildFrom(java.util.List, java.util.Map, com.google.firebase.database.collection.ImmutableSortedMap$Builder$KeyTranslator, java.util.Comparator):com.google.firebase.database.collection.RBTreeSortedMap");
        }
    }
}
