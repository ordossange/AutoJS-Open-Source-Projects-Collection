package com.google.firebase.database.core.utilities;

/* JADX INFO: loaded from: classes.dex */
public class NodeSizeEstimator {
    private static final int LEAF_PRIORITY_OVERHEAD = 24;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public NodeSizeEstimator() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.NodeSizeEstimator.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static long estimateLeafNodeSize(com.google.firebase.database.snapshot.LeafNode<?> r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r5 instanceof com.google.firebase.database.snapshot.DoubleNode
            r1 = 8
            if (r0 == 0) goto Lc
            goto L2b
        Lc:
            boolean r0 = r5 instanceof com.google.firebase.database.snapshot.LongNode
            if (r0 == 0) goto L11
            goto L2b
        L11:
            boolean r0 = r5 instanceof com.google.firebase.database.snapshot.BooleanNode
            if (r0 == 0) goto L18
            r1 = 4
            goto L2b
        L18:
            boolean r0 = r5 instanceof com.google.firebase.database.snapshot.StringNode
            if (r0 == 0) goto L45
            java.lang.Object r0 = r5.getValue()
            java.lang.String r0 = (java.lang.String) r0
            int r0 = r0.length()
            long r0 = (long) r0
            r2 = 2
            long r1 = r0 + r2
        L2b:
            com.google.firebase.database.snapshot.Node r0 = r5.getPriority()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L36
            return r1
        L36:
            r3 = 24
            long r1 = r1 + r3
            com.google.firebase.database.snapshot.Node r5 = r5.getPriority()
            com.google.firebase.database.snapshot.LeafNode r5 = (com.google.firebase.database.snapshot.LeafNode) r5
            long r3 = estimateLeafNodeSize(r5)
            long r1 = r1 + r3
            return r1
        L45:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unknown leaf node type: "
            r1.<init>(r2)
            java.lang.Class r5 = r5.getClass()
            java.lang.StringBuilder r5 = r1.append(r5)
            java.lang.String r5 = r5.toString()
            r0.<init>(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.NodeSizeEstimator.estimateLeafNodeSize(com.google.firebase.database.snapshot.LeafNode):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static long estimateSerializedNodeSize(com.google.firebase.database.snapshot.Node r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r8.isEmpty()
            r1 = 4
            if (r0 == 0) goto Le
            return r1
        Le:
            boolean r0 = r8.isLeafNode()
            if (r0 == 0) goto L1b
            com.google.firebase.database.snapshot.LeafNode r8 = (com.google.firebase.database.snapshot.LeafNode) r8
            long r0 = estimateLeafNodeSize(r8)
            return r0
        L1b:
            boolean r0 = r8 instanceof com.google.firebase.database.snapshot.ChildrenNode
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Unexpected node type: "
            r3.<init>(r4)
            java.lang.Class r4 = r8.getClass()
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r0, r3)
            java.util.Iterator r0 = r8.iterator()
            r3 = 1
        L39:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L5e
            java.lang.Object r5 = r0.next()
            com.google.firebase.database.snapshot.NamedNode r5 = (com.google.firebase.database.snapshot.NamedNode) r5
            com.google.firebase.database.snapshot.ChildKey r6 = r5.getName()
            java.lang.String r6 = r6.asString()
            int r6 = r6.length()
            long r6 = (long) r6
            long r3 = r3 + r6
            long r3 = r3 + r1
            com.google.firebase.database.snapshot.Node r5 = r5.getNode()
            long r5 = estimateSerializedNodeSize(r5)
            long r3 = r3 + r5
            goto L39
        L5e:
            com.google.firebase.database.snapshot.Node r0 = r8.getPriority()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L76
            r0 = 12
            long r3 = r3 + r0
            com.google.firebase.database.snapshot.Node r8 = r8.getPriority()
            com.google.firebase.database.snapshot.LeafNode r8 = (com.google.firebase.database.snapshot.LeafNode) r8
            long r0 = estimateLeafNodeSize(r8)
            long r3 = r3 + r0
        L76:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.NodeSizeEstimator.estimateSerializedNodeSize(com.google.firebase.database.snapshot.Node):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int nodeCount(com.google.firebase.database.snapshot.Node r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.isEmpty()
            r1 = 0
            if (r0 == 0) goto Ld
            return r1
        Ld:
            boolean r0 = r4.isLeafNode()
            if (r0 == 0) goto L15
            r4 = 1
            return r4
        L15:
            boolean r0 = r4 instanceof com.google.firebase.database.snapshot.ChildrenNode
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unexpected node type: "
            r2.<init>(r3)
            java.lang.Class r3 = r4.getClass()
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r0, r2)
            java.util.Iterator r4 = r4.iterator()
        L31:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L47
            java.lang.Object r0 = r4.next()
            com.google.firebase.database.snapshot.NamedNode r0 = (com.google.firebase.database.snapshot.NamedNode) r0
            com.google.firebase.database.snapshot.Node r0 = r0.getNode()
            int r0 = nodeCount(r0)
            int r1 = r1 + r0
            goto L31
        L47:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.NodeSizeEstimator.nodeCount(com.google.firebase.database.snapshot.Node):int");
    }
}
