package com.google.firebase.database.core;

import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.Node;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class SparseSnapshotTree {
    private Map<ChildKey, SparseSnapshotTree> children;
    private Node value;

    public interface SparseSnapshotChildVisitor {
        void visitChild(ChildKey childKey, SparseSnapshotTree sparseSnapshotTree);
    }

    public interface SparseSnapshotTreeVisitor {
        void visitTree(Path path, Node node);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public SparseSnapshotTree() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = 0
            r1.value = r0
            r1.children = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SparseSnapshotTree.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void remember(com.google.firebase.database.core.Path r4, com.google.firebase.database.snapshot.Node r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L11
            r3.value = r5
            r4 = 0
            r3.children = r4
            goto L4c
        L11:
            com.google.firebase.database.snapshot.Node r0 = r3.value
            if (r0 == 0) goto L1c
            com.google.firebase.database.snapshot.Node r4 = r0.updateChild(r4, r5)
            r3.value = r4
            goto L4c
        L1c:
            java.util.Map<com.google.firebase.database.snapshot.ChildKey, com.google.firebase.database.core.SparseSnapshotTree> r0 = r3.children
            if (r0 != 0) goto L27
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r3.children = r0
        L27:
            com.google.firebase.database.snapshot.ChildKey r0 = r4.getFront()
            java.util.Map<com.google.firebase.database.snapshot.ChildKey, com.google.firebase.database.core.SparseSnapshotTree> r1 = r3.children
            boolean r1 = r1.containsKey(r0)
            if (r1 != 0) goto L3d
            java.util.Map<com.google.firebase.database.snapshot.ChildKey, com.google.firebase.database.core.SparseSnapshotTree> r1 = r3.children
            com.google.firebase.database.core.SparseSnapshotTree r2 = new com.google.firebase.database.core.SparseSnapshotTree
            r2.<init>()
            r1.put(r0, r2)
        L3d:
            java.util.Map<com.google.firebase.database.snapshot.ChildKey, com.google.firebase.database.core.SparseSnapshotTree> r1 = r3.children
            java.lang.Object r0 = r1.get(r0)
            com.google.firebase.database.core.SparseSnapshotTree r0 = (com.google.firebase.database.core.SparseSnapshotTree) r0
            com.google.firebase.database.core.Path r4 = r4.popFront()
            r0.remember(r4, r5)
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SparseSnapshotTree.remember(com.google.firebase.database.core.Path, com.google.firebase.database.snapshot.Node):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean forget(com.google.firebase.database.core.Path r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r6.isEmpty()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L12
            r5.value = r2
            r5.children = r2
            return r1
        L12:
            com.google.firebase.database.snapshot.Node r0 = r5.value
            r3 = 0
            if (r0 == 0) goto L31
            boolean r0 = r0.isLeafNode()
            if (r0 == 0) goto L1e
            return r3
        L1e:
            com.google.firebase.database.snapshot.Node r0 = r5.value
            com.google.firebase.database.snapshot.ChildrenNode r0 = (com.google.firebase.database.snapshot.ChildrenNode) r0
            r5.value = r2
            com.google.firebase.database.core.SparseSnapshotTree$1 r1 = new com.google.firebase.database.core.SparseSnapshotTree$1
            r1.<init>(r5, r6)
            r0.forEachChild(r1)
            boolean r6 = r5.forget(r6)
            return r6
        L31:
            java.util.Map<com.google.firebase.database.snapshot.ChildKey, com.google.firebase.database.core.SparseSnapshotTree> r0 = r5.children
            if (r0 == 0) goto L64
            com.google.firebase.database.snapshot.ChildKey r0 = r6.getFront()
            com.google.firebase.database.core.Path r6 = r6.popFront()
            java.util.Map<com.google.firebase.database.snapshot.ChildKey, com.google.firebase.database.core.SparseSnapshotTree> r4 = r5.children
            boolean r4 = r4.containsKey(r0)
            if (r4 == 0) goto L58
            java.util.Map<com.google.firebase.database.snapshot.ChildKey, com.google.firebase.database.core.SparseSnapshotTree> r4 = r5.children
            java.lang.Object r4 = r4.get(r0)
            com.google.firebase.database.core.SparseSnapshotTree r4 = (com.google.firebase.database.core.SparseSnapshotTree) r4
            boolean r6 = r4.forget(r6)
            if (r6 == 0) goto L58
            java.util.Map<com.google.firebase.database.snapshot.ChildKey, com.google.firebase.database.core.SparseSnapshotTree> r6 = r5.children
            r6.remove(r0)
        L58:
            java.util.Map<com.google.firebase.database.snapshot.ChildKey, com.google.firebase.database.core.SparseSnapshotTree> r6 = r5.children
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L63
            r5.children = r2
            return r1
        L63:
            return r3
        L64:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SparseSnapshotTree.forget(com.google.firebase.database.core.Path):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void forEachTree(com.google.firebase.database.core.Path r2, com.google.firebase.database.core.SparseSnapshotTree.SparseSnapshotTreeVisitor r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.Node r0 = r1.value
            if (r0 == 0) goto Ld
            r3.visitTree(r2, r0)
            goto L15
        Ld:
            com.google.firebase.database.core.SparseSnapshotTree$2 r0 = new com.google.firebase.database.core.SparseSnapshotTree$2
            r0.<init>(r1, r2, r3)
            r1.forEachChild(r0)
        L15:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SparseSnapshotTree.forEachTree(com.google.firebase.database.core.Path, com.google.firebase.database.core.SparseSnapshotTree$SparseSnapshotTreeVisitor):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void forEachChild(com.google.firebase.database.core.SparseSnapshotTree.SparseSnapshotChildVisitor r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<com.google.firebase.database.snapshot.ChildKey, com.google.firebase.database.core.SparseSnapshotTree> r0 = r3.children
            if (r0 == 0) goto L2d
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L11:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2d
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            com.google.firebase.database.snapshot.ChildKey r2 = (com.google.firebase.database.snapshot.ChildKey) r2
            java.lang.Object r1 = r1.getValue()
            com.google.firebase.database.core.SparseSnapshotTree r1 = (com.google.firebase.database.core.SparseSnapshotTree) r1
            r4.visitChild(r2, r1)
            goto L11
        L2d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SparseSnapshotTree.forEachChild(com.google.firebase.database.core.SparseSnapshotTree$SparseSnapshotChildVisitor):void");
    }
}
