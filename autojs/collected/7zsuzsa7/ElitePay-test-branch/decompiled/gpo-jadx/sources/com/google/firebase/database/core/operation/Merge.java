package com.google.firebase.database.core.operation;

import com.google.firebase.database.core.CompoundWrite;

/* JADX INFO: loaded from: classes.dex */
public class Merge extends Operation {
    private final CompoundWrite children;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Merge(com.google.firebase.database.core.operation.OperationSource r2, com.google.firebase.database.core.Path r3, com.google.firebase.database.core.CompoundWrite r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.operation.Operation$OperationType r0 = com.google.firebase.database.core.operation.Operation.OperationType.Merge
            r1.<init>(r0, r2, r3)
            r1.children = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.operation.Merge.<init>(com.google.firebase.database.core.operation.OperationSource, com.google.firebase.database.core.Path, com.google.firebase.database.core.CompoundWrite):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.CompoundWrite getChildren() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.CompoundWrite r0 = r1.children
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.operation.Merge.getChildren():com.google.firebase.database.core.CompoundWrite");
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
    public com.google.firebase.database.core.operation.Operation operationForChild(com.google.firebase.database.snapshot.ChildKey r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Path r0 = r5.path
            boolean r0 = r0.isEmpty()
            r1 = 0
            if (r0 == 0) goto L48
            com.google.firebase.database.core.CompoundWrite r0 = r5.children
            com.google.firebase.database.core.Path r2 = new com.google.firebase.database.core.Path
            r3 = 1
            com.google.firebase.database.snapshot.ChildKey[] r3 = new com.google.firebase.database.snapshot.ChildKey[r3]
            r4 = 0
            r3[r4] = r6
            r2.<init>(r3)
            com.google.firebase.database.core.CompoundWrite r6 = r0.childCompoundWrite(r2)
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L26
            return r1
        L26:
            com.google.firebase.database.snapshot.Node r0 = r6.rootWrite()
            if (r0 == 0) goto L3c
            com.google.firebase.database.core.operation.Overwrite r0 = new com.google.firebase.database.core.operation.Overwrite
            com.google.firebase.database.core.operation.OperationSource r1 = r5.source
            com.google.firebase.database.core.Path r2 = com.google.firebase.database.core.Path.getEmptyPath()
            com.google.firebase.database.snapshot.Node r6 = r6.rootWrite()
            r0.<init>(r1, r2, r6)
            return r0
        L3c:
            com.google.firebase.database.core.operation.Merge r0 = new com.google.firebase.database.core.operation.Merge
            com.google.firebase.database.core.operation.OperationSource r1 = r5.source
            com.google.firebase.database.core.Path r2 = com.google.firebase.database.core.Path.getEmptyPath()
            r0.<init>(r1, r2, r6)
            return r0
        L48:
            com.google.firebase.database.core.Path r0 = r5.path
            com.google.firebase.database.snapshot.ChildKey r0 = r0.getFront()
            boolean r6 = r0.equals(r6)
            if (r6 == 0) goto L64
            com.google.firebase.database.core.operation.Merge r6 = new com.google.firebase.database.core.operation.Merge
            com.google.firebase.database.core.operation.OperationSource r0 = r5.source
            com.google.firebase.database.core.Path r1 = r5.path
            com.google.firebase.database.core.Path r1 = r1.popFront()
            com.google.firebase.database.core.CompoundWrite r2 = r5.children
            r6.<init>(r0, r1, r2)
            return r6
        L64:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.operation.Merge.operationForChild(com.google.firebase.database.snapshot.ChildKey):com.google.firebase.database.core.operation.Operation");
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
            com.google.firebase.database.core.operation.OperationSource r1 = r3.getSource()
            com.google.firebase.database.core.CompoundWrite r2 = r3.children
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1, r2}
            java.lang.String r1 = "Merge { path=%s, source=%s, children=%s }"
            java.lang.String r0 = java.lang.String.format(r1, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.operation.Merge.toString():java.lang.String");
    }
}
