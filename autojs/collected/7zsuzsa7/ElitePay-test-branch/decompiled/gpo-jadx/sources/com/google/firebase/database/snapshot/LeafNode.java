package com.google.firebase.database.snapshot;

import com.google.firebase.database.snapshot.LeafNode;

/* JADX INFO: loaded from: classes.dex */
public abstract class LeafNode<T extends LeafNode> implements Node {
    private String lazyHash;
    protected final Node priority;

    protected abstract int compareLeafValues(T t);

    public abstract boolean equals(Object obj);

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.snapshot.Node
    public int getChildCount() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.LeafNode.getChildCount():int");
    }

    protected abstract LeafType getLeafType();

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.snapshot.Node
    public com.google.firebase.database.snapshot.ChildKey getPredecessorChildKey(com.google.firebase.database.snapshot.ChildKey r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.LeafNode.getPredecessorChildKey(com.google.firebase.database.snapshot.ChildKey):com.google.firebase.database.snapshot.ChildKey");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.snapshot.Node
    public com.google.firebase.database.snapshot.ChildKey getSuccessorChildKey(com.google.firebase.database.snapshot.ChildKey r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.LeafNode.getSuccessorChildKey(com.google.firebase.database.snapshot.ChildKey):com.google.firebase.database.snapshot.ChildKey");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.snapshot.Node
    public boolean hasChild(com.google.firebase.database.snapshot.ChildKey r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.LeafNode.hasChild(com.google.firebase.database.snapshot.ChildKey):boolean");
    }

    public abstract int hashCode();

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.snapshot.Node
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.LeafNode.isEmpty():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.snapshot.Node
    public boolean isLeafNode() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.LeafNode.isLeafNode():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(com.google.firebase.database.snapshot.Node r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.Node r2 = (com.google.firebase.database.snapshot.Node) r2
            int r2 = r1.compareTo2(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.LeafNode.compareTo(java.lang.Object):int");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    protected static final class LeafType {
        private static final /* synthetic */ LeafType[] $VALUES;
        public static final LeafType Boolean;
        public static final LeafType DeferredValue;
        public static final LeafType Number;
        public static final LeafType String;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private LeafType(java.lang.String r2, int r3) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.LeafNode.LeafType.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.google.firebase.database.snapshot.LeafNode.LeafType valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<com.google.firebase.database.snapshot.LeafNode$LeafType> r0 = com.google.firebase.database.snapshot.LeafNode.LeafType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.google.firebase.database.snapshot.LeafNode$LeafType r1 = (com.google.firebase.database.snapshot.LeafNode.LeafType) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.LeafNode.LeafType.valueOf(java.lang.String):com.google.firebase.database.snapshot.LeafNode$LeafType");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.google.firebase.database.snapshot.LeafNode.LeafType[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.snapshot.LeafNode$LeafType[] r0 = com.google.firebase.database.snapshot.LeafNode.LeafType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.google.firebase.database.snapshot.LeafNode$LeafType[] r0 = (com.google.firebase.database.snapshot.LeafNode.LeafType[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.LeafNode.LeafType.values():com.google.firebase.database.snapshot.LeafNode$LeafType[]");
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
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.snapshot.LeafNode$LeafType r0 = new com.google.firebase.database.snapshot.LeafNode$LeafType
                java.lang.String r1 = "DeferredValue"
                r2 = 0
                r0.<init>(r1, r2)
                com.google.firebase.database.snapshot.LeafNode.LeafType.DeferredValue = r0
                com.google.firebase.database.snapshot.LeafNode$LeafType r1 = new com.google.firebase.database.snapshot.LeafNode$LeafType
                java.lang.String r2 = "Boolean"
                r3 = 1
                r1.<init>(r2, r3)
                com.google.firebase.database.snapshot.LeafNode.LeafType.Boolean = r1
                com.google.firebase.database.snapshot.LeafNode$LeafType r2 = new com.google.firebase.database.snapshot.LeafNode$LeafType
                java.lang.String r3 = "Number"
                r4 = 2
                r2.<init>(r3, r4)
                com.google.firebase.database.snapshot.LeafNode.LeafType.Number = r2
                com.google.firebase.database.snapshot.LeafNode$LeafType r3 = new com.google.firebase.database.snapshot.LeafNode$LeafType
                java.lang.String r4 = "String"
                r5 = 3
                r3.<init>(r4, r5)
                com.google.firebase.database.snapshot.LeafNode.LeafType.String = r3
                com.google.firebase.database.snapshot.LeafNode$LeafType[] r0 = new com.google.firebase.database.snapshot.LeafNode.LeafType[]{r0, r1, r2, r3}
                com.google.firebase.database.snapshot.LeafNode.LeafType.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.LeafNode.LeafType.<clinit>():void");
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
    LeafNode(com.google.firebase.database.snapshot.Node r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.priority = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.LeafNode.<init>(com.google.firebase.database.snapshot.Node):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.snapshot.Node
    public com.google.firebase.database.snapshot.Node getPriority() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.Node r0 = r1.priority
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.LeafNode.getPriority():com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.snapshot.Node
    public com.google.firebase.database.snapshot.Node getChild(com.google.firebase.database.core.Path r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto Lc
            return r1
        Lc:
            com.google.firebase.database.snapshot.ChildKey r2 = r2.getFront()
            boolean r2 = r2.isPriorityChildName()
            if (r2 == 0) goto L19
            com.google.firebase.database.snapshot.Node r2 = r1.priority
            return r2
        L19:
            com.google.firebase.database.snapshot.EmptyNode r2 = com.google.firebase.database.snapshot.EmptyNode.Empty()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.LeafNode.getChild(com.google.firebase.database.core.Path):com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.snapshot.Node
    public com.google.firebase.database.snapshot.Node updateChild(com.google.firebase.database.core.Path r4, com.google.firebase.database.snapshot.Node r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.ChildKey r0 = r4.getFront()
            if (r0 != 0) goto Lc
            return r5
        Lc:
            boolean r1 = r5.isEmpty()
            if (r1 == 0) goto L19
            boolean r1 = r0.isPriorityChildName()
            if (r1 != 0) goto L19
            return r3
        L19:
            com.google.firebase.database.snapshot.ChildKey r1 = r4.getFront()
            boolean r1 = r1.isPriorityChildName()
            r2 = 1
            if (r1 == 0) goto L2c
            int r1 = r4.size()
            if (r1 != r2) goto L2b
            goto L2c
        L2b:
            r2 = 0
        L2c:
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r2)
            com.google.firebase.database.snapshot.EmptyNode r1 = com.google.firebase.database.snapshot.EmptyNode.Empty()
            com.google.firebase.database.core.Path r4 = r4.popFront()
            com.google.firebase.database.snapshot.Node r4 = r1.updateChild(r4, r5)
            com.google.firebase.database.snapshot.Node r4 = r3.updateImmediateChild(r0, r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.LeafNode.updateChild(com.google.firebase.database.core.Path, com.google.firebase.database.snapshot.Node):com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.snapshot.Node
    public com.google.firebase.database.snapshot.Node getImmediateChild(com.google.firebase.database.snapshot.ChildKey r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r2 = r2.isPriorityChildName()
            if (r2 == 0) goto Le
            com.google.firebase.database.snapshot.Node r2 = r1.priority
            return r2
        Le:
            com.google.firebase.database.snapshot.EmptyNode r2 = com.google.firebase.database.snapshot.EmptyNode.Empty()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.LeafNode.getImmediateChild(com.google.firebase.database.snapshot.ChildKey):com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.snapshot.Node
    public java.lang.Object getValue(boolean r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L2a
            com.google.firebase.database.snapshot.Node r3 = r2.priority
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L10
            goto L2a
        L10:
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.lang.String r0 = ".value"
            java.lang.Object r1 = r2.getValue()
            r3.put(r0, r1)
            com.google.firebase.database.snapshot.Node r0 = r2.priority
            java.lang.Object r0 = r0.getValue()
            java.lang.String r1 = ".priority"
            r3.put(r1, r0)
            return r3
        L2a:
            java.lang.Object r3 = r2.getValue()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.LeafNode.getValue(boolean):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.snapshot.Node
    public com.google.firebase.database.snapshot.Node updateImmediateChild(com.google.firebase.database.snapshot.ChildKey r2, com.google.firebase.database.snapshot.Node r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.isPriorityChildName()
            if (r0 == 0) goto L10
            com.google.firebase.database.snapshot.Node r2 = r1.updatePriority(r3)
            return r2
        L10:
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L17
            return r1
        L17:
            com.google.firebase.database.snapshot.EmptyNode r0 = com.google.firebase.database.snapshot.EmptyNode.Empty()
            com.google.firebase.database.snapshot.Node r2 = r0.updateImmediateChild(r2, r3)
            com.google.firebase.database.snapshot.Node r3 = r1.priority
            com.google.firebase.database.snapshot.Node r2 = r2.updatePriority(r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.LeafNode.updateImmediateChild(com.google.firebase.database.snapshot.ChildKey, com.google.firebase.database.snapshot.Node):com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.snapshot.Node
    public java.lang.String getHash() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r1.lazyHash
            if (r0 != 0) goto L15
            com.google.firebase.database.snapshot.Node$HashVersion r0 = com.google.firebase.database.snapshot.Node.HashVersion.V1
            java.lang.String r0 = r1.getHashRepresentation(r0)
            java.lang.String r0 = com.google.firebase.database.core.utilities.Utilities.sha1HexDigest(r0)
            r1.lazyHash = r0
        L15:
            java.lang.String r0 = r1.lazyHash
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.LeafNode.getHash():java.lang.String");
    }

    /* JADX INFO: renamed from: com.google.firebase.database.snapshot.LeafNode$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$firebase$database$snapshot$Node$HashVersion;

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
                com.google.firebase.database.snapshot.Node$HashVersion[] r0 = com.google.firebase.database.snapshot.Node.HashVersion.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.google.firebase.database.snapshot.LeafNode.AnonymousClass1.$SwitchMap$com$google$firebase$database$snapshot$Node$HashVersion = r0
                com.google.firebase.database.snapshot.Node$HashVersion r1 = com.google.firebase.database.snapshot.Node.HashVersion.V1     // Catch: java.lang.NoSuchFieldError -> L17
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L17
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L17
            L17:
                int[] r0 = com.google.firebase.database.snapshot.LeafNode.AnonymousClass1.$SwitchMap$com$google$firebase$database$snapshot$Node$HashVersion     // Catch: java.lang.NoSuchFieldError -> L22
                com.google.firebase.database.snapshot.Node$HashVersion r1 = com.google.firebase.database.snapshot.Node.HashVersion.V2     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.LeafNode.AnonymousClass1.<clinit>():void");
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
    protected java.lang.String getPriorityHash(com.google.firebase.database.snapshot.Node.HashVersion r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = com.google.firebase.database.snapshot.LeafNode.AnonymousClass1.$SwitchMap$com$google$firebase$database$snapshot$Node$HashVersion
            int r1 = r4.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L29
            r1 = 2
            if (r0 != r1) goto L14
            goto L29
        L14:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unknown hash version: "
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        L29:
            com.google.firebase.database.snapshot.Node r0 = r3.priority
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L34
            java.lang.String r4 = ""
            return r4
        L34:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "priority:"
            r0.<init>(r1)
            com.google.firebase.database.snapshot.Node r1 = r3.priority
            java.lang.String r4 = r1.getHashRepresentation(r4)
            java.lang.StringBuilder r4 = r0.append(r4)
            java.lang.String r0 = ":"
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r4 = r4.toString()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.LeafNode.getPriorityHash(com.google.firebase.database.snapshot.Node$HashVersion):java.lang.String");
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
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r0 = java.util.Collections.emptyList()
            java.util.Iterator r0 = r0.iterator()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.LeafNode.iterator():java.util.Iterator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.snapshot.Node
    public java.util.Iterator<com.google.firebase.database.snapshot.NamedNode> reverseIterator() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r0 = java.util.Collections.emptyList()
            java.util.Iterator r0 = r0.iterator()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.LeafNode.reverseIterator():java.util.Iterator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int compareLongDoubleNodes(com.google.firebase.database.snapshot.LongNode r2, com.google.firebase.database.snapshot.DoubleNode r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r2 = r2.getValue()
            java.lang.Long r2 = (java.lang.Long) r2
            long r0 = r2.longValue()
            double r0 = (double) r0
            java.lang.Double r2 = java.lang.Double.valueOf(r0)
            java.lang.Object r3 = r3.getValue()
            java.lang.Double r3 = (java.lang.Double) r3
            int r2 = r2.compareTo(r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.LeafNode.compareLongDoubleNodes(com.google.firebase.database.snapshot.LongNode, com.google.firebase.database.snapshot.DoubleNode):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(com.google.firebase.database.snapshot.Node r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto Ld
            r4 = 1
            return r4
        Ld:
            boolean r0 = r4 instanceof com.google.firebase.database.snapshot.ChildrenNode
            r1 = -1
            if (r0 == 0) goto L13
            return r1
        L13:
            boolean r0 = r4.isLeafNode()
            java.lang.String r2 = "Node is not leaf node!"
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r0, r2)
            boolean r0 = r3 instanceof com.google.firebase.database.snapshot.LongNode
            if (r0 == 0) goto L2e
            boolean r0 = r4 instanceof com.google.firebase.database.snapshot.DoubleNode
            if (r0 == 0) goto L2e
            r0 = r3
            com.google.firebase.database.snapshot.LongNode r0 = (com.google.firebase.database.snapshot.LongNode) r0
            com.google.firebase.database.snapshot.DoubleNode r4 = (com.google.firebase.database.snapshot.DoubleNode) r4
            int r4 = compareLongDoubleNodes(r0, r4)
            return r4
        L2e:
            boolean r0 = r3 instanceof com.google.firebase.database.snapshot.DoubleNode
            if (r0 == 0) goto L41
            boolean r0 = r4 instanceof com.google.firebase.database.snapshot.LongNode
            if (r0 == 0) goto L41
            com.google.firebase.database.snapshot.LongNode r4 = (com.google.firebase.database.snapshot.LongNode) r4
            r0 = r3
            com.google.firebase.database.snapshot.DoubleNode r0 = (com.google.firebase.database.snapshot.DoubleNode) r0
            int r4 = compareLongDoubleNodes(r4, r0)
            int r4 = r4 * r1
            return r4
        L41:
            com.google.firebase.database.snapshot.LeafNode r4 = (com.google.firebase.database.snapshot.LeafNode) r4
            int r4 = r3.leafCompare(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.LeafNode.compareTo2(com.google.firebase.database.snapshot.Node):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected int leafCompare(com.google.firebase.database.snapshot.LeafNode<?> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.LeafNode$LeafType r0 = r3.getLeafType()
            com.google.firebase.database.snapshot.LeafNode$LeafType r1 = r4.getLeafType()
            boolean r2 = r0.equals(r1)
            if (r2 == 0) goto L18
            int r4 = r3.compareLeafValues(r4)
            return r4
        L18:
            int r4 = r0.compareTo(r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.LeafNode.leafCompare(com.google.firebase.database.snapshot.LeafNode):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String toString() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            java.lang.Object r0 = r4.getValue(r0)
            java.lang.String r0 = r0.toString()
            int r1 = r0.length()
            r2 = 100
            if (r1 > r2) goto L17
            goto L2f
        L17:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r3 = 0
            java.lang.String r0 = r0.substring(r3, r2)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r1 = "..."
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
        L2f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.LeafNode.toString():java.lang.String");
    }
}
