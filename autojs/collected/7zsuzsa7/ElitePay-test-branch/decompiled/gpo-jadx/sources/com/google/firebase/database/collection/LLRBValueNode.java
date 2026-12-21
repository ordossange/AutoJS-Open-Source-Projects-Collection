package com.google.firebase.database.collection;

import com.google.firebase.database.collection.LLRBNode;

/* JADX INFO: loaded from: classes.dex */
public abstract class LLRBValueNode<K, V> implements LLRBNode<K, V> {
    private final K key;
    private LLRBNode<K, V> left;
    private final LLRBNode<K, V> right;
    private final V value;

    protected abstract LLRBValueNode<K, V> copy(K k, V v, LLRBNode<K, V> lLRBNode, LLRBNode<K, V> lLRBNode2);

    protected abstract LLRBNode.Color getColor();

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.LLRBNode
    public boolean isEmpty() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.LLRBValueNode.isEmpty():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.LLRBNode
    public /* bridge */ /* synthetic */ com.google.firebase.database.collection.LLRBNode copy(java.lang.Object r2, java.lang.Object r3, com.google.firebase.database.collection.LLRBNode.Color r4, com.google.firebase.database.collection.LLRBNode r5, com.google.firebase.database.collection.LLRBNode r6) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.LLRBValueNode r2 = r1.copy(r2, r3, r4, r5, r6)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.LLRBValueNode.copy(java.lang.Object, java.lang.Object, com.google.firebase.database.collection.LLRBNode$Color, com.google.firebase.database.collection.LLRBNode, com.google.firebase.database.collection.LLRBNode):com.google.firebase.database.collection.LLRBNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.firebase.database.collection.LLRBNode.Color oppositeColor(com.google.firebase.database.collection.LLRBNode r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r1 = r1.isRed()
            if (r1 == 0) goto Le
            com.google.firebase.database.collection.LLRBNode$Color r1 = com.google.firebase.database.collection.LLRBNode.Color.BLACK
            goto L10
        Le:
            com.google.firebase.database.collection.LLRBNode$Color r1 = com.google.firebase.database.collection.LLRBNode.Color.RED
        L10:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.LLRBValueNode.oppositeColor(com.google.firebase.database.collection.LLRBNode):com.google.firebase.database.collection.LLRBNode$Color");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    LLRBValueNode(K r2, V r3, com.google.firebase.database.collection.LLRBNode<K, V> r4, com.google.firebase.database.collection.LLRBNode<K, V> r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.key = r2
            r1.value = r3
            if (r4 != 0) goto L12
            com.google.firebase.database.collection.LLRBEmptyNode r4 = com.google.firebase.database.collection.LLRBEmptyNode.getInstance()
        L12:
            r1.left = r4
            if (r5 != 0) goto L1a
            com.google.firebase.database.collection.LLRBEmptyNode r5 = com.google.firebase.database.collection.LLRBEmptyNode.getInstance()
        L1a:
            r1.right = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.LLRBValueNode.<init>(java.lang.Object, java.lang.Object, com.google.firebase.database.collection.LLRBNode, com.google.firebase.database.collection.LLRBNode):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.LLRBNode
    public com.google.firebase.database.collection.LLRBNode<K, V> getLeft() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r1.left
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.LLRBValueNode.getLeft():com.google.firebase.database.collection.LLRBNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.LLRBNode
    public com.google.firebase.database.collection.LLRBNode<K, V> getRight() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r1.right
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.LLRBValueNode.getRight():com.google.firebase.database.collection.LLRBNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.LLRBNode
    public K getKey() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            K r0 = r1.key
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.LLRBValueNode.getKey():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.LLRBNode
    public V getValue() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            V r0 = r1.value
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.LLRBValueNode.getValue():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.LLRBNode
    public com.google.firebase.database.collection.LLRBValueNode<K, V> copy(K r2, V r3, com.google.firebase.database.collection.LLRBNode.Color r4, com.google.firebase.database.collection.LLRBNode<K, V> r5, com.google.firebase.database.collection.LLRBNode<K, V> r6) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 != 0) goto L9
            K r2 = r1.key
        L9:
            if (r3 != 0) goto Ld
            V r3 = r1.value
        Ld:
            if (r5 != 0) goto L11
            com.google.firebase.database.collection.LLRBNode<K, V> r5 = r1.left
        L11:
            if (r6 != 0) goto L15
            com.google.firebase.database.collection.LLRBNode<K, V> r6 = r1.right
        L15:
            com.google.firebase.database.collection.LLRBNode$Color r0 = com.google.firebase.database.collection.LLRBNode.Color.RED
            if (r4 != r0) goto L1f
            com.google.firebase.database.collection.LLRBRedValueNode r4 = new com.google.firebase.database.collection.LLRBRedValueNode
            r4.<init>(r2, r3, r5, r6)
            return r4
        L1f:
            com.google.firebase.database.collection.LLRBBlackValueNode r4 = new com.google.firebase.database.collection.LLRBBlackValueNode
            r4.<init>(r2, r3, r5, r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.LLRBValueNode.copy(java.lang.Object, java.lang.Object, com.google.firebase.database.collection.LLRBNode$Color, com.google.firebase.database.collection.LLRBNode, com.google.firebase.database.collection.LLRBNode):com.google.firebase.database.collection.LLRBValueNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.LLRBNode
    public com.google.firebase.database.collection.LLRBNode<K, V> insert(K r3, V r4, java.util.Comparator<K> r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            K r0 = r2.key
            int r0 = r5.compare(r3, r0)
            r1 = 0
            if (r0 >= 0) goto L19
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r2.left
            com.google.firebase.database.collection.LLRBNode r3 = r0.insert(r3, r4, r5)
            com.google.firebase.database.collection.LLRBValueNode r3 = r2.copy(r1, r1, r3, r1)
            goto L2a
        L19:
            if (r0 != 0) goto L20
            com.google.firebase.database.collection.LLRBValueNode r3 = r2.copy(r3, r4, r1, r1)
            goto L2a
        L20:
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r2.right
            com.google.firebase.database.collection.LLRBNode r3 = r0.insert(r3, r4, r5)
            com.google.firebase.database.collection.LLRBValueNode r3 = r2.copy(r1, r1, r1, r3)
        L2a:
            com.google.firebase.database.collection.LLRBValueNode r3 = r3.fixUp()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.LLRBValueNode.insert(java.lang.Object, java.lang.Object, java.util.Comparator):com.google.firebase.database.collection.LLRBNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.LLRBNode
    public com.google.firebase.database.collection.LLRBNode<K, V> remove(K r6, java.util.Comparator<K> r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            K r0 = r5.key
            int r0 = r7.compare(r6, r0)
            r1 = 0
            if (r0 >= 0) goto L3b
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r5.left
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L2f
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r5.left
            boolean r0 = r0.isRed()
            if (r0 != 0) goto L2f
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r5.left
            com.google.firebase.database.collection.LLRBValueNode r0 = (com.google.firebase.database.collection.LLRBValueNode) r0
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r0.left
            boolean r0 = r0.isRed()
            if (r0 != 0) goto L2f
            com.google.firebase.database.collection.LLRBValueNode r0 = r5.moveRedLeft()
            goto L30
        L2f:
            r0 = r5
        L30:
            com.google.firebase.database.collection.LLRBNode<K, V> r2 = r0.left
            com.google.firebase.database.collection.LLRBNode r6 = r2.remove(r6, r7)
            com.google.firebase.database.collection.LLRBValueNode r6 = r0.copy(r1, r1, r6, r1)
            goto La2
        L3b:
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r5.left
            boolean r0 = r0.isRed()
            if (r0 == 0) goto L48
            com.google.firebase.database.collection.LLRBValueNode r0 = r5.rotateRight()
            goto L49
        L48:
            r0 = r5
        L49:
            com.google.firebase.database.collection.LLRBNode<K, V> r2 = r0.right
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L69
            com.google.firebase.database.collection.LLRBNode<K, V> r2 = r0.right
            boolean r2 = r2.isRed()
            if (r2 != 0) goto L69
            com.google.firebase.database.collection.LLRBNode<K, V> r2 = r0.right
            com.google.firebase.database.collection.LLRBValueNode r2 = (com.google.firebase.database.collection.LLRBValueNode) r2
            com.google.firebase.database.collection.LLRBNode<K, V> r2 = r2.left
            boolean r2 = r2.isRed()
            if (r2 != 0) goto L69
            com.google.firebase.database.collection.LLRBValueNode r0 = r0.moveRedRight()
        L69:
            K r2 = r0.key
            int r2 = r7.compare(r6, r2)
            if (r2 != 0) goto L98
            com.google.firebase.database.collection.LLRBNode<K, V> r2 = r0.right
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L7e
            com.google.firebase.database.collection.LLRBEmptyNode r6 = com.google.firebase.database.collection.LLRBEmptyNode.getInstance()
            return r6
        L7e:
            com.google.firebase.database.collection.LLRBNode<K, V> r2 = r0.right
            com.google.firebase.database.collection.LLRBNode r2 = r2.getMin()
            java.lang.Object r3 = r2.getKey()
            java.lang.Object r2 = r2.getValue()
            com.google.firebase.database.collection.LLRBNode<K, V> r4 = r0.right
            com.google.firebase.database.collection.LLRBValueNode r4 = (com.google.firebase.database.collection.LLRBValueNode) r4
            com.google.firebase.database.collection.LLRBNode r4 = r4.removeMin()
            com.google.firebase.database.collection.LLRBValueNode r0 = r0.copy(r3, r2, r1, r4)
        L98:
            com.google.firebase.database.collection.LLRBNode<K, V> r2 = r0.right
            com.google.firebase.database.collection.LLRBNode r6 = r2.remove(r6, r7)
            com.google.firebase.database.collection.LLRBValueNode r6 = r0.copy(r1, r1, r1, r6)
        La2:
            com.google.firebase.database.collection.LLRBValueNode r6 = r6.fixUp()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.LLRBValueNode.remove(java.lang.Object, java.util.Comparator):com.google.firebase.database.collection.LLRBNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.LLRBNode
    public com.google.firebase.database.collection.LLRBNode<K, V> getMin() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r1.left
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Le
            return r1
        Le:
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r1.left
            com.google.firebase.database.collection.LLRBNode r0 = r0.getMin()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.LLRBValueNode.getMin():com.google.firebase.database.collection.LLRBNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.LLRBNode
    public com.google.firebase.database.collection.LLRBNode<K, V> getMax() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r1.right
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Le
            return r1
        Le:
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r1.right
            com.google.firebase.database.collection.LLRBNode r0 = r0.getMax()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.LLRBValueNode.getMax():com.google.firebase.database.collection.LLRBNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.LLRBNode
    public void inOrderTraversal(com.google.firebase.database.collection.LLRBNode.NodeVisitor<K, V> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r2.left
            r0.inOrderTraversal(r3)
            K r0 = r2.key
            V r1 = r2.value
            r3.visitEntry(r0, r1)
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r2.right
            r0.inOrderTraversal(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.LLRBValueNode.inOrderTraversal(com.google.firebase.database.collection.LLRBNode$NodeVisitor):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.LLRBNode
    public boolean shortCircuitingInOrderTraversal(com.google.firebase.database.collection.LLRBNode.ShortCircuitingNodeVisitor<K, V> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r2.left
            boolean r0 = r0.shortCircuitingInOrderTraversal(r3)
            if (r0 == 0) goto L1e
            K r0 = r2.key
            V r1 = r2.value
            boolean r0 = r3.shouldContinue(r0, r1)
            if (r0 == 0) goto L1e
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r2.right
            boolean r3 = r0.shortCircuitingInOrderTraversal(r3)
            return r3
        L1e:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.LLRBValueNode.shortCircuitingInOrderTraversal(com.google.firebase.database.collection.LLRBNode$ShortCircuitingNodeVisitor):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.LLRBNode
    public boolean shortCircuitingReverseOrderTraversal(com.google.firebase.database.collection.LLRBNode.ShortCircuitingNodeVisitor<K, V> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r2.right
            boolean r0 = r0.shortCircuitingReverseOrderTraversal(r3)
            if (r0 == 0) goto L1e
            K r0 = r2.key
            V r1 = r2.value
            boolean r0 = r3.shouldContinue(r0, r1)
            if (r0 == 0) goto L1e
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r2.left
            boolean r3 = r0.shortCircuitingReverseOrderTraversal(r3)
            return r3
        L1e:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.LLRBValueNode.shortCircuitingReverseOrderTraversal(com.google.firebase.database.collection.LLRBNode$ShortCircuitingNodeVisitor):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void setLeft(com.google.firebase.database.collection.LLRBNode<K, V> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.left = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.LLRBValueNode.setLeft(com.google.firebase.database.collection.LLRBNode):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.collection.LLRBNode<K, V> removeMin() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r3.left
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L12
            com.google.firebase.database.collection.LLRBEmptyNode r0 = com.google.firebase.database.collection.LLRBEmptyNode.getInstance()
            return r0
        L12:
            com.google.firebase.database.collection.LLRBNode r0 = r3.getLeft()
            boolean r0 = r0.isRed()
            if (r0 != 0) goto L2f
            com.google.firebase.database.collection.LLRBNode r0 = r3.getLeft()
            com.google.firebase.database.collection.LLRBNode r0 = r0.getLeft()
            boolean r0 = r0.isRed()
            if (r0 != 0) goto L2f
            com.google.firebase.database.collection.LLRBValueNode r0 = r3.moveRedLeft()
            goto L30
        L2f:
            r0 = r3
        L30:
            com.google.firebase.database.collection.LLRBNode<K, V> r1 = r0.left
            com.google.firebase.database.collection.LLRBValueNode r1 = (com.google.firebase.database.collection.LLRBValueNode) r1
            com.google.firebase.database.collection.LLRBNode r1 = r1.removeMin()
            r2 = 0
            com.google.firebase.database.collection.LLRBValueNode r0 = r0.copy(r2, r2, r1, r2)
            com.google.firebase.database.collection.LLRBValueNode r0 = r0.fixUp()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.LLRBValueNode.removeMin():com.google.firebase.database.collection.LLRBNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.collection.LLRBValueNode<K, V> moveRedLeft() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.LLRBValueNode r0 = r3.colorFlip()
            com.google.firebase.database.collection.LLRBNode r1 = r0.getRight()
            com.google.firebase.database.collection.LLRBNode r1 = r1.getLeft()
            boolean r1 = r1.isRed()
            if (r1 == 0) goto L2e
            com.google.firebase.database.collection.LLRBNode r1 = r0.getRight()
            com.google.firebase.database.collection.LLRBValueNode r1 = (com.google.firebase.database.collection.LLRBValueNode) r1
            com.google.firebase.database.collection.LLRBValueNode r1 = r1.rotateRight()
            r2 = 0
            com.google.firebase.database.collection.LLRBValueNode r0 = r0.copy(r2, r2, r2, r1)
            com.google.firebase.database.collection.LLRBValueNode r0 = r0.rotateLeft()
            com.google.firebase.database.collection.LLRBValueNode r0 = r0.colorFlip()
        L2e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.LLRBValueNode.moveRedLeft():com.google.firebase.database.collection.LLRBValueNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.collection.LLRBValueNode<K, V> moveRedRight() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.LLRBValueNode r0 = r2.colorFlip()
            com.google.firebase.database.collection.LLRBNode r1 = r0.getLeft()
            com.google.firebase.database.collection.LLRBNode r1 = r1.getLeft()
            boolean r1 = r1.isRed()
            if (r1 == 0) goto L1f
            com.google.firebase.database.collection.LLRBValueNode r0 = r0.rotateRight()
            com.google.firebase.database.collection.LLRBValueNode r0 = r0.colorFlip()
        L1f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.LLRBValueNode.moveRedRight():com.google.firebase.database.collection.LLRBValueNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.collection.LLRBValueNode<K, V> fixUp() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r2.right
            boolean r0 = r0.isRed()
            if (r0 == 0) goto L1a
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r2.left
            boolean r0 = r0.isRed()
            if (r0 != 0) goto L1a
            com.google.firebase.database.collection.LLRBValueNode r0 = r2.rotateLeft()
            goto L1b
        L1a:
            r0 = r2
        L1b:
            com.google.firebase.database.collection.LLRBNode<K, V> r1 = r0.left
            boolean r1 = r1.isRed()
            if (r1 == 0) goto L33
            com.google.firebase.database.collection.LLRBNode<K, V> r1 = r0.left
            com.google.firebase.database.collection.LLRBValueNode r1 = (com.google.firebase.database.collection.LLRBValueNode) r1
            com.google.firebase.database.collection.LLRBNode<K, V> r1 = r1.left
            boolean r1 = r1.isRed()
            if (r1 == 0) goto L33
            com.google.firebase.database.collection.LLRBValueNode r0 = r0.rotateRight()
        L33:
            com.google.firebase.database.collection.LLRBNode<K, V> r1 = r0.left
            boolean r1 = r1.isRed()
            if (r1 == 0) goto L47
            com.google.firebase.database.collection.LLRBNode<K, V> r1 = r0.right
            boolean r1 = r1.isRed()
            if (r1 == 0) goto L47
            com.google.firebase.database.collection.LLRBValueNode r0 = r0.colorFlip()
        L47:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.LLRBValueNode.fixUp():com.google.firebase.database.collection.LLRBValueNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.collection.LLRBValueNode<K, V> rotateLeft() {
        /*
            r12 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.LLRBNode$Color r3 = com.google.firebase.database.collection.LLRBNode.Color.RED
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r12.right
            com.google.firebase.database.collection.LLRBValueNode r0 = (com.google.firebase.database.collection.LLRBValueNode) r0
            com.google.firebase.database.collection.LLRBNode<K, V> r5 = r0.left
            r1 = 0
            r2 = 0
            r4 = 0
            r0 = r12
            com.google.firebase.database.collection.LLRBValueNode r10 = r0.copy(r1, r2, r3, r4, r5)
            com.google.firebase.database.collection.LLRBNode<K, V> r6 = r12.right
            com.google.firebase.database.collection.LLRBNode$Color r9 = r12.getColor()
            r11 = 0
            r7 = 0
            r8 = 0
            com.google.firebase.database.collection.LLRBNode r0 = r6.copy(r7, r8, r9, r10, r11)
            com.google.firebase.database.collection.LLRBValueNode r0 = (com.google.firebase.database.collection.LLRBValueNode) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.LLRBValueNode.rotateLeft():com.google.firebase.database.collection.LLRBValueNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.collection.LLRBValueNode<K, V> rotateRight() {
        /*
            r12 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.LLRBNode$Color r3 = com.google.firebase.database.collection.LLRBNode.Color.RED
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r12.left
            com.google.firebase.database.collection.LLRBValueNode r0 = (com.google.firebase.database.collection.LLRBValueNode) r0
            com.google.firebase.database.collection.LLRBNode<K, V> r4 = r0.right
            r5 = 0
            r1 = 0
            r2 = 0
            r0 = r12
            com.google.firebase.database.collection.LLRBValueNode r11 = r0.copy(r1, r2, r3, r4, r5)
            com.google.firebase.database.collection.LLRBNode<K, V> r6 = r12.left
            com.google.firebase.database.collection.LLRBNode$Color r9 = r12.getColor()
            r10 = 0
            r7 = 0
            r8 = 0
            com.google.firebase.database.collection.LLRBNode r0 = r6.copy(r7, r8, r9, r10, r11)
            com.google.firebase.database.collection.LLRBValueNode r0 = (com.google.firebase.database.collection.LLRBValueNode) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.LLRBValueNode.rotateRight():com.google.firebase.database.collection.LLRBValueNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.collection.LLRBValueNode<K, V> colorFlip() {
        /*
            r12 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r12.left
            com.google.firebase.database.collection.LLRBNode$Color r3 = oppositeColor(r0)
            r4 = 0
            r5 = 0
            r1 = 0
            r2 = 0
            com.google.firebase.database.collection.LLRBNode r10 = r0.copy(r1, r2, r3, r4, r5)
            com.google.firebase.database.collection.LLRBNode<K, V> r0 = r12.right
            com.google.firebase.database.collection.LLRBNode$Color r3 = oppositeColor(r0)
            com.google.firebase.database.collection.LLRBNode r11 = r0.copy(r1, r2, r3, r4, r5)
            r8 = 0
            com.google.firebase.database.collection.LLRBNode$Color r9 = oppositeColor(r12)
            r7 = 0
            r6 = r12
            com.google.firebase.database.collection.LLRBValueNode r0 = r6.copy(r7, r8, r9, r10, r11)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.LLRBValueNode.colorFlip():com.google.firebase.database.collection.LLRBValueNode");
    }
}
