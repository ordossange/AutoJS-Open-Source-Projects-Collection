package com.google.firebase.database.collection;

/* JADX INFO: loaded from: classes.dex */
public class LLRBBlackValueNode<K, V> extends LLRBValueNode<K, V> {
    private int size;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.LLRBNode
    public boolean isRed() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.LLRBBlackValueNode.isRed():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    LLRBBlackValueNode(K r2, V r3, com.google.firebase.database.collection.LLRBNode<K, V> r4, com.google.firebase.database.collection.LLRBNode<K, V> r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3, r4, r5)
            r2 = -1
            r1.size = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.LLRBBlackValueNode.<init>(java.lang.Object, java.lang.Object, com.google.firebase.database.collection.LLRBNode, com.google.firebase.database.collection.LLRBNode):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.LLRBValueNode
    protected com.google.firebase.database.collection.LLRBNode.Color getColor() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.collection.LLRBNode$Color r0 = com.google.firebase.database.collection.LLRBNode.Color.BLACK
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.LLRBBlackValueNode.getColor():com.google.firebase.database.collection.LLRBNode$Color");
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
    public int size() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.size
            r1 = -1
            if (r0 != r1) goto L1f
            com.google.firebase.database.collection.LLRBNode r0 = r2.getLeft()
            int r0 = r0.size()
            int r0 = r0 + 1
            com.google.firebase.database.collection.LLRBNode r1 = r2.getRight()
            int r1 = r1.size()
            int r0 = r0 + r1
            r2.size = r0
        L1f:
            int r0 = r2.size
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.LLRBBlackValueNode.size():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.LLRBValueNode
    void setLeft(com.google.firebase.database.collection.LLRBNode<K, V> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.size
            r1 = -1
            if (r0 != r1) goto Le
            super.setLeft(r3)
            return
        Le:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "Can't set left after using size"
            r3.<init>(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.LLRBBlackValueNode.setLeft(com.google.firebase.database.collection.LLRBNode):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.collection.LLRBValueNode
    protected com.google.firebase.database.collection.LLRBValueNode<K, V> copy(K r2, V r3, com.google.firebase.database.collection.LLRBNode<K, V> r4, com.google.firebase.database.collection.LLRBNode<K, V> r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 != 0) goto Lb
            java.lang.Object r2 = r1.getKey()
        Lb:
            if (r3 != 0) goto L11
            java.lang.Object r3 = r1.getValue()
        L11:
            if (r4 != 0) goto L17
            com.google.firebase.database.collection.LLRBNode r4 = r1.getLeft()
        L17:
            if (r5 != 0) goto L1d
            com.google.firebase.database.collection.LLRBNode r5 = r1.getRight()
        L1d:
            com.google.firebase.database.collection.LLRBBlackValueNode r0 = new com.google.firebase.database.collection.LLRBBlackValueNode
            r0.<init>(r2, r3, r4, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.LLRBBlackValueNode.copy(java.lang.Object, java.lang.Object, com.google.firebase.database.collection.LLRBNode, com.google.firebase.database.collection.LLRBNode):com.google.firebase.database.collection.LLRBValueNode");
    }
}
