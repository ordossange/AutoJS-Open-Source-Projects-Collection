package com.google.firebase.database.core.operation;

import com.google.firebase.database.core.utilities.ImmutableTree;

/* JADX INFO: loaded from: classes.dex */
public class AckUserWrite extends Operation {
    private final ImmutableTree<Boolean> affectedTree;
    private final boolean revert;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public AckUserWrite(com.google.firebase.database.core.Path r3, com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r4, boolean r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.operation.Operation$OperationType r0 = com.google.firebase.database.core.operation.Operation.OperationType.AckUserWrite
            com.google.firebase.database.core.operation.OperationSource r1 = com.google.firebase.database.core.operation.OperationSource.USER
            r2.<init>(r0, r1, r3)
            r2.affectedTree = r4
            r2.revert = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.operation.AckUserWrite.<init>(com.google.firebase.database.core.Path, com.google.firebase.database.core.utilities.ImmutableTree, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> getAffectedTree() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r0 = r1.affectedTree
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.operation.AckUserWrite.getAffectedTree():com.google.firebase.database.core.utilities.ImmutableTree");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isRevert() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.revert
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.operation.AckUserWrite.isRevert():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.operation.Operation
    public com.google.firebase.database.core.operation.Operation operationForChild(com.google.firebase.database.snapshot.ChildKey r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Path r0 = r4.path
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L2c
            com.google.firebase.database.core.Path r0 = r4.path
            com.google.firebase.database.snapshot.ChildKey r0 = r0.getFront()
            boolean r5 = r0.equals(r5)
            java.lang.String r0 = "operationForChild called for unrelated child."
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r5, r0)
            com.google.firebase.database.core.operation.AckUserWrite r5 = new com.google.firebase.database.core.operation.AckUserWrite
            com.google.firebase.database.core.Path r0 = r4.path
            com.google.firebase.database.core.Path r0 = r0.popFront()
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r1 = r4.affectedTree
            boolean r2 = r4.revert
            r5.<init>(r0, r1, r2)
            return r5
        L2c:
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r0 = r4.affectedTree
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto L44
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r5 = r4.affectedTree
            com.google.firebase.database.collection.ImmutableSortedMap r5 = r5.getChildren()
            boolean r5 = r5.isEmpty()
            java.lang.String r0 = "affectedTree should not have overlapping affected paths."
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r5, r0)
            return r4
        L44:
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r0 = r4.affectedTree
            com.google.firebase.database.core.Path r1 = new com.google.firebase.database.core.Path
            r2 = 1
            com.google.firebase.database.snapshot.ChildKey[] r2 = new com.google.firebase.database.snapshot.ChildKey[r2]
            r3 = 0
            r2[r3] = r5
            r1.<init>(r2)
            com.google.firebase.database.core.utilities.ImmutableTree r5 = r0.subtree(r1)
            com.google.firebase.database.core.operation.AckUserWrite r0 = new com.google.firebase.database.core.operation.AckUserWrite
            com.google.firebase.database.core.Path r1 = com.google.firebase.database.core.Path.getEmptyPath()
            boolean r2 = r4.revert
            r0.<init>(r1, r5, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.operation.AckUserWrite.operationForChild(com.google.firebase.database.snapshot.ChildKey):com.google.firebase.database.core.operation.Operation");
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
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Path r0 = r3.getPath()
            boolean r1 = r3.revert
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r2 = r3.affectedTree
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1, r2}
            java.lang.String r1 = "AckUserWrite { path=%s, revert=%s, affectedTree=%s }"
            java.lang.String r0 = java.lang.String.format(r1, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.operation.AckUserWrite.toString():java.lang.String");
    }
}
