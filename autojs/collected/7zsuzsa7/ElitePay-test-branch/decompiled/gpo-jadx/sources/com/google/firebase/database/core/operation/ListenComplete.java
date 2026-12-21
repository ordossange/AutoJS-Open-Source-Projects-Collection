package com.google.firebase.database.core.operation;

/* JADX INFO: loaded from: classes.dex */
public class ListenComplete extends Operation {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ListenComplete(com.google.firebase.database.core.operation.OperationSource r2, com.google.firebase.database.core.Path r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.operation.Operation$OperationType r0 = com.google.firebase.database.core.operation.Operation.OperationType.ListenComplete
            r1.<init>(r0, r2, r3)
            boolean r2 = r2.isFromUser()
            r2 = r2 ^ 1
            java.lang.String r3 = "Can't have a listen complete from a user source"
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.operation.ListenComplete.<init>(com.google.firebase.database.core.operation.OperationSource, com.google.firebase.database.core.Path):void");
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
    public com.google.firebase.database.core.operation.Operation operationForChild(com.google.firebase.database.snapshot.ChildKey r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Path r3 = r2.path
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L19
            com.google.firebase.database.core.operation.ListenComplete r3 = new com.google.firebase.database.core.operation.ListenComplete
            com.google.firebase.database.core.operation.OperationSource r0 = r2.source
            com.google.firebase.database.core.Path r1 = com.google.firebase.database.core.Path.getEmptyPath()
            r3.<init>(r0, r1)
            return r3
        L19:
            com.google.firebase.database.core.operation.ListenComplete r3 = new com.google.firebase.database.core.operation.ListenComplete
            com.google.firebase.database.core.operation.OperationSource r0 = r2.source
            com.google.firebase.database.core.Path r1 = r2.path
            com.google.firebase.database.core.Path r1 = r1.popFront()
            r3.<init>(r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.operation.ListenComplete.operationForChild(com.google.firebase.database.snapshot.ChildKey):com.google.firebase.database.core.operation.Operation");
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
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Path r0 = r2.getPath()
            com.google.firebase.database.core.operation.OperationSource r1 = r2.getSource()
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1}
            java.lang.String r1 = "ListenComplete { path=%s, source=%s }"
            java.lang.String r0 = java.lang.String.format(r1, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.operation.ListenComplete.toString():java.lang.String");
    }
}
