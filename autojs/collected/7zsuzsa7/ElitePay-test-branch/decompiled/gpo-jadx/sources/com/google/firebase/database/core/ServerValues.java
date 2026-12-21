package com.google.firebase.database.core;

/* JADX INFO: loaded from: classes.dex */
public class ServerValues {
    public static final String NAME_OP_INCREMENT = "increment";
    public static final String NAME_OP_TIMESTAMP = "timestamp";
    public static final String NAME_SUBKEY_SERVERVALUE = ".sv";

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ServerValues() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ServerValues.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.snapshot.Node access$000(com.google.firebase.database.snapshot.Node r1, com.google.firebase.database.core.ValueProvider r2, java.util.Map r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.Node r1 = resolveDeferredValueSnapshot(r1, r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ServerValues.access$000(com.google.firebase.database.snapshot.Node, com.google.firebase.database.core.ValueProvider, java.util.Map):com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.util.Map<java.lang.String, java.lang.Object> generateServerValues(com.google.firebase.database.core.utilities.Clock r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            long r1 = r3.millis()
            java.lang.Long r3 = java.lang.Long.valueOf(r1)
            java.lang.String r1 = "timestamp"
            r0.put(r1, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ServerValues.generateServerValues(com.google.firebase.database.core.utilities.Clock):java.util.Map");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.Object resolveDeferredLeafValue(java.lang.Object r3, com.google.firebase.database.core.ValueProvider r4, java.util.Map<java.lang.String, java.lang.Object> r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3 instanceof java.util.Map
            if (r0 != 0) goto La
            return r3
        La:
            r0 = r3
            java.util.Map r0 = (java.util.Map) r0
            java.lang.String r1 = ".sv"
            boolean r2 = r0.containsKey(r1)
            if (r2 != 0) goto L16
            return r3
        L16:
            java.lang.Object r0 = r0.get(r1)
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L25
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r4 = resolveScalarDeferredValue(r0, r5)
            goto L31
        L25:
            boolean r1 = r0 instanceof java.util.Map
            if (r1 == 0) goto L30
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r4 = resolveComplexDeferredValue(r0, r4, r5)
            goto L31
        L30:
            r4 = 0
        L31:
            if (r4 != 0) goto L34
            return r3
        L34:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ServerValues.resolveDeferredLeafValue(java.lang.Object, com.google.firebase.database.core.ValueProvider, java.util.Map):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.lang.Object resolveScalarDeferredValue(java.lang.String r1, java.util.Map<java.lang.String, java.lang.Object> r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "timestamp"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L18
            boolean r0 = r2.containsKey(r1)
            if (r0 == 0) goto L18
            java.lang.Object r1 = r2.get(r1)
            return r1
        L18:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ServerValues.resolveScalarDeferredValue(java.lang.String, java.util.Map):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.lang.Object resolveComplexDeferredValue(java.util.Map<java.lang.String, java.lang.Object> r6, com.google.firebase.database.core.ValueProvider r7, java.util.Map<java.lang.String, java.lang.Object> r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r8 = "increment"
            boolean r0 = r6.containsKey(r8)
            r1 = 0
            if (r0 != 0) goto Lf
            return r1
        Lf:
            java.lang.Object r6 = r6.get(r8)
            boolean r8 = r6 instanceof java.lang.Number
            if (r8 != 0) goto L18
            return r1
        L18:
            java.lang.Number r6 = (java.lang.Number) r6
            com.google.firebase.database.snapshot.Node r7 = r7.node()
            boolean r8 = r7.isLeafNode()
            if (r8 == 0) goto L64
            java.lang.Object r8 = r7.getValue()
            boolean r8 = r8 instanceof java.lang.Number
            if (r8 != 0) goto L2d
            goto L64
        L2d:
            java.lang.Object r7 = r7.getValue()
            java.lang.Number r7 = (java.lang.Number) r7
            boolean r8 = canBeRepresentedAsLong(r6)
            if (r8 == 0) goto L57
            boolean r8 = canBeRepresentedAsLong(r7)
            if (r8 == 0) goto L57
            long r0 = r6.longValue()
            long r2 = r7.longValue()
            long r4 = r0 + r2
            long r0 = r0 ^ r4
            long r2 = r2 ^ r4
            long r0 = r0 & r2
            r2 = 0
            int r8 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r8 < 0) goto L57
            java.lang.Long r6 = java.lang.Long.valueOf(r4)
            return r6
        L57:
            double r0 = r6.doubleValue()
            double r6 = r7.doubleValue()
            double r0 = r0 + r6
            java.lang.Double r6 = java.lang.Double.valueOf(r0)
        L64:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ServerValues.resolveComplexDeferredValue(java.util.Map, com.google.firebase.database.core.ValueProvider, java.util.Map):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.firebase.database.snapshot.Node resolveDeferredValueSnapshot(com.google.firebase.database.snapshot.Node r1, com.google.firebase.database.snapshot.Node r2, java.util.Map<java.lang.String, java.lang.Object> r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.ValueProvider$ExistingValueProvider r0 = new com.google.firebase.database.core.ValueProvider$ExistingValueProvider
            r0.<init>(r2)
            com.google.firebase.database.snapshot.Node r1 = resolveDeferredValueSnapshot(r1, r0, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ServerValues.resolveDeferredValueSnapshot(com.google.firebase.database.snapshot.Node, com.google.firebase.database.snapshot.Node, java.util.Map):com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.firebase.database.snapshot.Node resolveDeferredValueSnapshot(com.google.firebase.database.snapshot.Node r1, com.google.firebase.database.core.SyncTree r2, com.google.firebase.database.core.Path r3, java.util.Map<java.lang.String, java.lang.Object> r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.ValueProvider$DeferredValueProvider r0 = new com.google.firebase.database.core.ValueProvider$DeferredValueProvider
            r0.<init>(r2, r3)
            com.google.firebase.database.snapshot.Node r1 = resolveDeferredValueSnapshot(r1, r0, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ServerValues.resolveDeferredValueSnapshot(com.google.firebase.database.snapshot.Node, com.google.firebase.database.core.SyncTree, com.google.firebase.database.core.Path, java.util.Map):com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.firebase.database.snapshot.Node resolveDeferredValueSnapshot(com.google.firebase.database.snapshot.Node r3, com.google.firebase.database.core.ValueProvider r4, java.util.Map<java.lang.String, java.lang.Object> r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.Node r0 = r3.getPriority()
            java.lang.Object r0 = r0.getValue()
            java.lang.String r1 = ".priority"
            com.google.firebase.database.snapshot.ChildKey r1 = com.google.firebase.database.snapshot.ChildKey.fromString(r1)
            com.google.firebase.database.core.ValueProvider r1 = r4.getImmediateChild(r1)
            java.lang.Object r1 = resolveDeferredLeafValue(r0, r1, r5)
            boolean r2 = r3.isLeafNode()
            if (r2 == 0) goto L44
            java.lang.Object r2 = r3.getValue()
            java.lang.Object r4 = resolveDeferredLeafValue(r2, r4, r5)
            java.lang.Object r5 = r3.getValue()
            boolean r5 = r4.equals(r5)
            if (r5 == 0) goto L3b
            boolean r5 = com.google.firebase.database.core.utilities.Utilities.equals(r1, r0)
            if (r5 != 0) goto L3a
            goto L3b
        L3a:
            return r3
        L3b:
            com.google.firebase.database.snapshot.Node r3 = com.google.firebase.database.snapshot.PriorityUtilities.parsePriority(r1)
            com.google.firebase.database.snapshot.Node r3 = com.google.firebase.database.snapshot.NodeUtilities.NodeFromJSON(r4, r3)
            return r3
        L44:
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L4b
            return r3
        L4b:
            com.google.firebase.database.snapshot.ChildrenNode r3 = (com.google.firebase.database.snapshot.ChildrenNode) r3
            com.google.firebase.database.core.SnapshotHolder r0 = new com.google.firebase.database.core.SnapshotHolder
            r0.<init>(r3)
            com.google.firebase.database.core.ServerValues$1 r2 = new com.google.firebase.database.core.ServerValues$1
            r2.<init>(r4, r5, r0)
            r3.forEachChild(r2)
            com.google.firebase.database.snapshot.Node r3 = r0.getRootNode()
            com.google.firebase.database.snapshot.Node r3 = r3.getPriority()
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L75
            com.google.firebase.database.snapshot.Node r3 = r0.getRootNode()
            com.google.firebase.database.snapshot.Node r4 = com.google.firebase.database.snapshot.PriorityUtilities.parsePriority(r1)
            com.google.firebase.database.snapshot.Node r3 = r3.updatePriority(r4)
            return r3
        L75:
            com.google.firebase.database.snapshot.Node r3 = r0.getRootNode()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ServerValues.resolveDeferredValueSnapshot(com.google.firebase.database.snapshot.Node, com.google.firebase.database.core.ValueProvider, java.util.Map):com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.firebase.database.core.CompoundWrite resolveDeferredValueMerge(com.google.firebase.database.core.CompoundWrite r4, com.google.firebase.database.core.SyncTree r5, com.google.firebase.database.core.Path r6, java.util.Map<java.lang.String, java.lang.Object> r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.CompoundWrite r0 = com.google.firebase.database.core.CompoundWrite.emptyWrite()
            java.util.Iterator r4 = r4.iterator()
        Ld:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L3d
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            com.google.firebase.database.core.ValueProvider$DeferredValueProvider r2 = new com.google.firebase.database.core.ValueProvider$DeferredValueProvider
            java.lang.Object r3 = r1.getKey()
            com.google.firebase.database.core.Path r3 = (com.google.firebase.database.core.Path) r3
            com.google.firebase.database.core.Path r3 = r6.child(r3)
            r2.<init>(r5, r3)
            java.lang.Object r3 = r1.getKey()
            com.google.firebase.database.core.Path r3 = (com.google.firebase.database.core.Path) r3
            java.lang.Object r1 = r1.getValue()
            com.google.firebase.database.snapshot.Node r1 = (com.google.firebase.database.snapshot.Node) r1
            com.google.firebase.database.snapshot.Node r1 = resolveDeferredValueSnapshot(r1, r2, r7)
            com.google.firebase.database.core.CompoundWrite r0 = r0.addWrite(r3, r1)
            goto Ld
        L3d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ServerValues.resolveDeferredValueMerge(com.google.firebase.database.core.CompoundWrite, com.google.firebase.database.core.SyncTree, com.google.firebase.database.core.Path, java.util.Map):com.google.firebase.database.core.CompoundWrite");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean canBeRepresentedAsLong(java.lang.Number r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1 instanceof java.lang.Double
            if (r0 != 0) goto Lf
            boolean r1 = r1 instanceof java.lang.Float
            if (r1 != 0) goto Lf
            r1 = 1
            goto L10
        Lf:
            r1 = 0
        L10:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ServerValues.canBeRepresentedAsLong(java.lang.Number):boolean");
    }
}
