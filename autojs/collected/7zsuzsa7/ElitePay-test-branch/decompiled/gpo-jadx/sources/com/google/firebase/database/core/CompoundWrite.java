package com.google.firebase.database.core;

import com.google.firebase.database.core.utilities.ImmutableTree;
import com.google.firebase.database.snapshot.Node;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class CompoundWrite implements Iterable<Map.Entry<Path, Node>> {
    private static final CompoundWrite EMPTY;
    private final ImmutableTree<Node> writeTree;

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
            com.google.firebase.database.core.CompoundWrite r0 = new com.google.firebase.database.core.CompoundWrite
            com.google.firebase.database.core.utilities.ImmutableTree r1 = new com.google.firebase.database.core.utilities.ImmutableTree
            r2 = 0
            r1.<init>(r2)
            r0.<init>(r1)
            com.google.firebase.database.core.CompoundWrite.EMPTY = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.CompoundWrite.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private CompoundWrite(com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.snapshot.Node> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.writeTree = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.CompoundWrite.<init>(com.google.firebase.database.core.utilities.ImmutableTree):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.firebase.database.core.CompoundWrite emptyWrite() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.CompoundWrite r0 = com.google.firebase.database.core.CompoundWrite.EMPTY
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.CompoundWrite.emptyWrite():com.google.firebase.database.core.CompoundWrite");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.firebase.database.core.CompoundWrite fromValue(java.util.Map<java.lang.String, java.lang.Object> r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.ImmutableTree r0 = com.google.firebase.database.core.utilities.ImmutableTree.emptyInstance()
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L11:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L3a
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            com.google.firebase.database.core.utilities.ImmutableTree r2 = new com.google.firebase.database.core.utilities.ImmutableTree
            java.lang.Object r3 = r1.getValue()
            com.google.firebase.database.snapshot.Node r3 = com.google.firebase.database.snapshot.NodeUtilities.NodeFromJSON(r3)
            r2.<init>(r3)
            com.google.firebase.database.core.Path r3 = new com.google.firebase.database.core.Path
            java.lang.Object r1 = r1.getKey()
            java.lang.String r1 = (java.lang.String) r1
            r3.<init>(r1)
            com.google.firebase.database.core.utilities.ImmutableTree r0 = r0.setTree(r3, r2)
            goto L11
        L3a:
            com.google.firebase.database.core.CompoundWrite r4 = new com.google.firebase.database.core.CompoundWrite
            r4.<init>(r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.CompoundWrite.fromValue(java.util.Map):com.google.firebase.database.core.CompoundWrite");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.firebase.database.core.CompoundWrite fromChildMerge(java.util.Map<com.google.firebase.database.snapshot.ChildKey, com.google.firebase.database.snapshot.Node> r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.ImmutableTree r0 = com.google.firebase.database.core.utilities.ImmutableTree.emptyInstance()
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L11:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L3e
            java.lang.Object r1 = r6.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            com.google.firebase.database.core.utilities.ImmutableTree r2 = new com.google.firebase.database.core.utilities.ImmutableTree
            java.lang.Object r3 = r1.getValue()
            com.google.firebase.database.snapshot.Node r3 = (com.google.firebase.database.snapshot.Node) r3
            r2.<init>(r3)
            com.google.firebase.database.core.Path r3 = new com.google.firebase.database.core.Path
            r4 = 1
            com.google.firebase.database.snapshot.ChildKey[] r4 = new com.google.firebase.database.snapshot.ChildKey[r4]
            java.lang.Object r1 = r1.getKey()
            com.google.firebase.database.snapshot.ChildKey r1 = (com.google.firebase.database.snapshot.ChildKey) r1
            r5 = 0
            r4[r5] = r1
            r3.<init>(r4)
            com.google.firebase.database.core.utilities.ImmutableTree r0 = r0.setTree(r3, r2)
            goto L11
        L3e:
            com.google.firebase.database.core.CompoundWrite r6 = new com.google.firebase.database.core.CompoundWrite
            r6.<init>(r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.CompoundWrite.fromChildMerge(java.util.Map):com.google.firebase.database.core.CompoundWrite");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.firebase.database.core.CompoundWrite fromPathMerge(java.util.Map<com.google.firebase.database.core.Path, com.google.firebase.database.snapshot.Node> r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.ImmutableTree r0 = com.google.firebase.database.core.utilities.ImmutableTree.emptyInstance()
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L11:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L33
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            com.google.firebase.database.core.utilities.ImmutableTree r2 = new com.google.firebase.database.core.utilities.ImmutableTree
            java.lang.Object r3 = r1.getValue()
            com.google.firebase.database.snapshot.Node r3 = (com.google.firebase.database.snapshot.Node) r3
            r2.<init>(r3)
            java.lang.Object r1 = r1.getKey()
            com.google.firebase.database.core.Path r1 = (com.google.firebase.database.core.Path) r1
            com.google.firebase.database.core.utilities.ImmutableTree r0 = r0.setTree(r1, r2)
            goto L11
        L33:
            com.google.firebase.database.core.CompoundWrite r4 = new com.google.firebase.database.core.CompoundWrite
            r4.<init>(r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.CompoundWrite.fromPathMerge(java.util.Map):com.google.firebase.database.core.CompoundWrite");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.CompoundWrite addWrite(com.google.firebase.database.core.Path r4, com.google.firebase.database.snapshot.Node r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L16
            com.google.firebase.database.core.CompoundWrite r4 = new com.google.firebase.database.core.CompoundWrite
            com.google.firebase.database.core.utilities.ImmutableTree r0 = new com.google.firebase.database.core.utilities.ImmutableTree
            r0.<init>(r5)
            r4.<init>(r0)
            return r4
        L16:
            com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.snapshot.Node> r0 = r3.writeTree
            com.google.firebase.database.core.Path r0 = r0.findRootMostPathWithValue(r4)
            if (r0 == 0) goto L55
            com.google.firebase.database.core.Path r4 = com.google.firebase.database.core.Path.getRelative(r0, r4)
            com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.snapshot.Node> r1 = r3.writeTree
            java.lang.Object r1 = r1.get(r0)
            com.google.firebase.database.snapshot.Node r1 = (com.google.firebase.database.snapshot.Node) r1
            com.google.firebase.database.snapshot.ChildKey r2 = r4.getBack()
            if (r2 == 0) goto L45
            boolean r2 = r2.isPriorityChildName()
            if (r2 == 0) goto L45
            com.google.firebase.database.core.Path r2 = r4.getParent()
            com.google.firebase.database.snapshot.Node r2 = r1.getChild(r2)
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L45
            return r3
        L45:
            com.google.firebase.database.snapshot.Node r4 = r1.updateChild(r4, r5)
            com.google.firebase.database.core.CompoundWrite r5 = new com.google.firebase.database.core.CompoundWrite
            com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.snapshot.Node> r1 = r3.writeTree
            com.google.firebase.database.core.utilities.ImmutableTree r4 = r1.set(r0, r4)
            r5.<init>(r4)
            return r5
        L55:
            com.google.firebase.database.core.utilities.ImmutableTree r0 = new com.google.firebase.database.core.utilities.ImmutableTree
            r0.<init>(r5)
            com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.snapshot.Node> r5 = r3.writeTree
            com.google.firebase.database.core.utilities.ImmutableTree r4 = r5.setTree(r4, r0)
            com.google.firebase.database.core.CompoundWrite r5 = new com.google.firebase.database.core.CompoundWrite
            r5.<init>(r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.CompoundWrite.addWrite(com.google.firebase.database.core.Path, com.google.firebase.database.snapshot.Node):com.google.firebase.database.core.CompoundWrite");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.CompoundWrite addWrite(com.google.firebase.database.snapshot.ChildKey r4, com.google.firebase.database.snapshot.Node r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Path r0 = new com.google.firebase.database.core.Path
            r1 = 1
            com.google.firebase.database.snapshot.ChildKey[] r1 = new com.google.firebase.database.snapshot.ChildKey[r1]
            r2 = 0
            r1[r2] = r4
            r0.<init>(r1)
            com.google.firebase.database.core.CompoundWrite r4 = r3.addWrite(r0, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.CompoundWrite.addWrite(com.google.firebase.database.snapshot.ChildKey, com.google.firebase.database.snapshot.Node):com.google.firebase.database.core.CompoundWrite");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.CompoundWrite addWrites(com.google.firebase.database.core.Path r2, com.google.firebase.database.core.CompoundWrite r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.snapshot.Node> r3 = r3.writeTree
            com.google.firebase.database.core.CompoundWrite$1 r0 = new com.google.firebase.database.core.CompoundWrite$1
            r0.<init>(r1, r2)
            java.lang.Object r2 = r3.fold(r1, r0)
            com.google.firebase.database.core.CompoundWrite r2 = (com.google.firebase.database.core.CompoundWrite) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.CompoundWrite.addWrites(com.google.firebase.database.core.Path, com.google.firebase.database.core.CompoundWrite):com.google.firebase.database.core.CompoundWrite");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.CompoundWrite removeWrite(com.google.firebase.database.core.Path r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto Le
            com.google.firebase.database.core.CompoundWrite r3 = com.google.firebase.database.core.CompoundWrite.EMPTY
            return r3
        Le:
            com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.snapshot.Node> r0 = r2.writeTree
            com.google.firebase.database.core.utilities.ImmutableTree r1 = com.google.firebase.database.core.utilities.ImmutableTree.emptyInstance()
            com.google.firebase.database.core.utilities.ImmutableTree r3 = r0.setTree(r3, r1)
            com.google.firebase.database.core.CompoundWrite r0 = new com.google.firebase.database.core.CompoundWrite
            r0.<init>(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.CompoundWrite.removeWrite(com.google.firebase.database.core.Path):com.google.firebase.database.core.CompoundWrite");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean hasCompleteWrite(com.google.firebase.database.core.Path r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.Node r2 = r1.getCompleteNode(r2)
            if (r2 == 0) goto Ld
            r2 = 1
            goto Le
        Ld:
            r2 = 0
        Le:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.CompoundWrite.hasCompleteWrite(com.google.firebase.database.core.Path):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.Node rootWrite() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.snapshot.Node> r0 = r1.writeTree
            java.lang.Object r0 = r0.getValue()
            com.google.firebase.database.snapshot.Node r0 = (com.google.firebase.database.snapshot.Node) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.CompoundWrite.rootWrite():com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.Node getCompleteNode(com.google.firebase.database.core.Path r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.snapshot.Node> r0 = r2.writeTree
            com.google.firebase.database.core.Path r0 = r0.findRootMostPathWithValue(r3)
            if (r0 == 0) goto L1e
            com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.snapshot.Node> r1 = r2.writeTree
            java.lang.Object r1 = r1.get(r0)
            com.google.firebase.database.snapshot.Node r1 = (com.google.firebase.database.snapshot.Node) r1
            com.google.firebase.database.core.Path r3 = com.google.firebase.database.core.Path.getRelative(r0, r3)
            com.google.firebase.database.snapshot.Node r3 = r1.getChild(r3)
            return r3
        L1e:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.CompoundWrite.getCompleteNode(com.google.firebase.database.core.Path):com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<com.google.firebase.database.snapshot.NamedNode> getCompleteChildren() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.snapshot.Node> r1 = r5.writeTree
            java.lang.Object r1 = r1.getValue()
            if (r1 == 0) goto L3b
            com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.snapshot.Node> r1 = r5.writeTree
            java.lang.Object r1 = r1.getValue()
            com.google.firebase.database.snapshot.Node r1 = (com.google.firebase.database.snapshot.Node) r1
            java.util.Iterator r1 = r1.iterator()
        L1e:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L72
            java.lang.Object r2 = r1.next()
            com.google.firebase.database.snapshot.NamedNode r2 = (com.google.firebase.database.snapshot.NamedNode) r2
            com.google.firebase.database.snapshot.NamedNode r3 = new com.google.firebase.database.snapshot.NamedNode
            com.google.firebase.database.snapshot.ChildKey r4 = r2.getName()
            com.google.firebase.database.snapshot.Node r2 = r2.getNode()
            r3.<init>(r4, r2)
            r0.add(r3)
            goto L1e
        L3b:
            com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.snapshot.Node> r1 = r5.writeTree
            com.google.firebase.database.collection.ImmutableSortedMap r1 = r1.getChildren()
            java.util.Iterator r1 = r1.iterator()
        L45:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L72
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getValue()
            com.google.firebase.database.core.utilities.ImmutableTree r3 = (com.google.firebase.database.core.utilities.ImmutableTree) r3
            java.lang.Object r4 = r3.getValue()
            if (r4 == 0) goto L45
            com.google.firebase.database.snapshot.NamedNode r4 = new com.google.firebase.database.snapshot.NamedNode
            java.lang.Object r2 = r2.getKey()
            com.google.firebase.database.snapshot.ChildKey r2 = (com.google.firebase.database.snapshot.ChildKey) r2
            java.lang.Object r3 = r3.getValue()
            com.google.firebase.database.snapshot.Node r3 = (com.google.firebase.database.snapshot.Node) r3
            r4.<init>(r2, r3)
            r0.add(r4)
            goto L45
        L72:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.CompoundWrite.getCompleteChildren():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.CompoundWrite childCompoundWrite(com.google.firebase.database.core.Path r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto Lc
            return r2
        Lc:
            com.google.firebase.database.snapshot.Node r0 = r2.getCompleteNode(r3)
            if (r0 == 0) goto L1d
            com.google.firebase.database.core.CompoundWrite r3 = new com.google.firebase.database.core.CompoundWrite
            com.google.firebase.database.core.utilities.ImmutableTree r1 = new com.google.firebase.database.core.utilities.ImmutableTree
            r1.<init>(r0)
            r3.<init>(r1)
            return r3
        L1d:
            com.google.firebase.database.core.CompoundWrite r0 = new com.google.firebase.database.core.CompoundWrite
            com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.snapshot.Node> r1 = r2.writeTree
            com.google.firebase.database.core.utilities.ImmutableTree r3 = r1.subtree(r3)
            r0.<init>(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.CompoundWrite.childCompoundWrite(com.google.firebase.database.core.Path):com.google.firebase.database.core.CompoundWrite");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.Map<com.google.firebase.database.snapshot.ChildKey, com.google.firebase.database.core.CompoundWrite> childCompoundWrites() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.snapshot.Node> r1 = r5.writeTree
            com.google.firebase.database.collection.ImmutableSortedMap r1 = r1.getChildren()
            java.util.Iterator r1 = r1.iterator()
        L14:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L35
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            com.google.firebase.database.snapshot.ChildKey r3 = (com.google.firebase.database.snapshot.ChildKey) r3
            com.google.firebase.database.core.CompoundWrite r4 = new com.google.firebase.database.core.CompoundWrite
            java.lang.Object r2 = r2.getValue()
            com.google.firebase.database.core.utilities.ImmutableTree r2 = (com.google.firebase.database.core.utilities.ImmutableTree) r2
            r4.<init>(r2)
            r0.put(r3, r4)
            goto L14
        L35:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.CompoundWrite.childCompoundWrites():java.util.Map");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isEmpty() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.snapshot.Node> r0 = r1.writeTree
            boolean r0 = r0.isEmpty()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.CompoundWrite.isEmpty():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.snapshot.Node applySubtreeWrite(com.google.firebase.database.core.Path r5, com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.snapshot.Node> r6, com.google.firebase.database.snapshot.Node r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r6.getValue()
            if (r0 == 0) goto L16
            java.lang.Object r6 = r6.getValue()
            com.google.firebase.database.snapshot.Node r6 = (com.google.firebase.database.snapshot.Node) r6
            com.google.firebase.database.snapshot.Node r5 = r7.updateChild(r5, r6)
            return r5
        L16:
            com.google.firebase.database.collection.ImmutableSortedMap r6 = r6.getChildren()
            java.util.Iterator r6 = r6.iterator()
            r0 = 0
        L1f:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L5b
            java.lang.Object r1 = r6.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getValue()
            com.google.firebase.database.core.utilities.ImmutableTree r2 = (com.google.firebase.database.core.utilities.ImmutableTree) r2
            java.lang.Object r1 = r1.getKey()
            com.google.firebase.database.snapshot.ChildKey r1 = (com.google.firebase.database.snapshot.ChildKey) r1
            boolean r3 = r1.isPriorityChildName()
            if (r3 == 0) goto L52
            java.lang.Object r0 = r2.getValue()
            if (r0 == 0) goto L45
            r0 = 1
            goto L46
        L45:
            r0 = 0
        L46:
            java.lang.String r1 = "Priority writes must always be leaf nodes"
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r0, r1)
            java.lang.Object r0 = r2.getValue()
            com.google.firebase.database.snapshot.Node r0 = (com.google.firebase.database.snapshot.Node) r0
            goto L1f
        L52:
            com.google.firebase.database.core.Path r1 = r5.child(r1)
            com.google.firebase.database.snapshot.Node r7 = r4.applySubtreeWrite(r1, r2, r7)
            goto L1f
        L5b:
            com.google.firebase.database.snapshot.Node r6 = r7.getChild(r5)
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L73
            if (r0 == 0) goto L73
            com.google.firebase.database.snapshot.ChildKey r6 = com.google.firebase.database.snapshot.ChildKey.getPriorityKey()
            com.google.firebase.database.core.Path r5 = r5.child(r6)
            com.google.firebase.database.snapshot.Node r7 = r7.updateChild(r5, r0)
        L73:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.CompoundWrite.applySubtreeWrite(com.google.firebase.database.core.Path, com.google.firebase.database.core.utilities.ImmutableTree, com.google.firebase.database.snapshot.Node):com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.Node apply(com.google.firebase.database.snapshot.Node r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Path r0 = com.google.firebase.database.core.Path.getEmptyPath()
            com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.snapshot.Node> r1 = r2.writeTree
            com.google.firebase.database.snapshot.Node r3 = r2.applySubtreeWrite(r0, r1, r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.CompoundWrite.apply(com.google.firebase.database.snapshot.Node):com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.Map<java.lang.String, java.lang.Object> getValue(boolean r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.snapshot.Node> r1 = r3.writeTree
            com.google.firebase.database.core.CompoundWrite$2 r2 = new com.google.firebase.database.core.CompoundWrite$2
            r2.<init>(r3, r0, r4)
            r1.foreach(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.CompoundWrite.getValue(boolean):java.util.Map");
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
    public java.util.Iterator<java.util.Map.Entry<com.google.firebase.database.core.Path, com.google.firebase.database.snapshot.Node>> iterator() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.snapshot.Node> r0 = r1.writeTree
            java.util.Iterator r0 = r0.iterator()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.CompoundWrite.iterator():java.util.Iterator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean equals(java.lang.Object r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r4 != r3) goto L9
            return r0
        L9:
            if (r4 == 0) goto L25
            java.lang.Class r1 = r4.getClass()
            java.lang.Class r2 = r3.getClass()
            if (r1 == r2) goto L16
            goto L25
        L16:
            com.google.firebase.database.core.CompoundWrite r4 = (com.google.firebase.database.core.CompoundWrite) r4
            java.util.Map r4 = r4.getValue(r0)
            java.util.Map r0 = r3.getValue(r0)
            boolean r4 = r4.equals(r0)
            return r4
        L25:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.CompoundWrite.equals(java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int hashCode() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            java.util.Map r0 = r1.getValue(r0)
            int r0 = r0.hashCode()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.CompoundWrite.hashCode():int");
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
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CompoundWrite{"
            r0.<init>(r1)
            r1 = 1
            java.util.Map r1 = r2.getValue(r1)
            java.lang.String r1 = r1.toString()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "}"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.CompoundWrite.toString():java.lang.String");
    }
}
