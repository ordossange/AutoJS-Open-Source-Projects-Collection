package com.google.firebase.database.core.operation;

import com.google.firebase.database.snapshot.Node;

/* JADX INFO: loaded from: classes.dex */
public class Overwrite extends Operation {
    private final Node snapshot;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Overwrite(com.google.firebase.database.core.operation.OperationSource r2, com.google.firebase.database.core.Path r3, com.google.firebase.database.snapshot.Node r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.operation.Operation$OperationType r0 = com.google.firebase.database.core.operation.Operation.OperationType.Overwrite
            r1.<init>(r0, r2, r3)
            r1.snapshot = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.operation.Overwrite.<init>(com.google.firebase.database.core.operation.OperationSource, com.google.firebase.database.core.Path, com.google.firebase.database.snapshot.Node):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.Node getSnapshot() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.Node r0 = r1.snapshot
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.operation.Overwrite.getSnapshot():com.google.firebase.database.snapshot.Node");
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
            if (r0 == 0) goto L1f
            com.google.firebase.database.core.operation.Overwrite r0 = new com.google.firebase.database.core.operation.Overwrite
            com.google.firebase.database.core.operation.OperationSource r1 = r4.source
            com.google.firebase.database.core.Path r2 = com.google.firebase.database.core.Path.getEmptyPath()
            com.google.firebase.database.snapshot.Node r3 = r4.snapshot
            com.google.firebase.database.snapshot.Node r5 = r3.getImmediateChild(r5)
            r0.<init>(r1, r2, r5)
            return r0
        L1f:
            com.google.firebase.database.core.operation.Overwrite r5 = new com.google.firebase.database.core.operation.Overwrite
            com.google.firebase.database.core.operation.OperationSource r0 = r4.source
            com.google.firebase.database.core.Path r1 = r4.path
            com.google.firebase.database.core.Path r1 = r1.popFront()
            com.google.firebase.database.snapshot.Node r2 = r4.snapshot
            r5.<init>(r0, r1, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.operation.Overwrite.operationForChild(com.google.firebase.database.snapshot.ChildKey):com.google.firebase.database.core.operation.Operation");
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
            com.google.firebase.database.snapshot.Node r2 = r3.snapshot
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1, r2}
            java.lang.String r1 = "Overwrite { path=%s, source=%s, snapshot=%s }"
            java.lang.String r0 = java.lang.String.format(r1, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.operation.Overwrite.toString():java.lang.String");
    }
}
