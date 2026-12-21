package com.google.firebase.database.core.utilities;

import com.google.firebase.database.snapshot.ChildKey;

/* JADX INFO: loaded from: classes.dex */
public class Tree<T> {
    private ChildKey name;
    private TreeNode<T> node;
    private Tree<T> parent;

    public interface TreeFilter<T> {
        boolean filterTreeNode(Tree<T> tree);
    }

    public interface TreeVisitor<T> {
        void visitTree(Tree<T> tree);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Tree(com.google.firebase.database.snapshot.ChildKey r2, com.google.firebase.database.core.utilities.Tree<T> r3, com.google.firebase.database.core.utilities.TreeNode<T> r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.name = r2
            r1.parent = r3
            r1.node = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Tree.<init>(com.google.firebase.database.snapshot.ChildKey, com.google.firebase.database.core.utilities.Tree, com.google.firebase.database.core.utilities.TreeNode):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Tree() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.TreeNode r0 = new com.google.firebase.database.core.utilities.TreeNode
            r0.<init>()
            r1 = 0
            r2.<init>(r1, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Tree.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.utilities.TreeNode<T> lastNodeOnPath(com.google.firebase.database.core.Path r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.TreeNode<T> r0 = r4.node
            com.google.firebase.database.snapshot.ChildKey r1 = r5.getFront()
        Lb:
            if (r1 == 0) goto L2e
            java.util.Map<com.google.firebase.database.snapshot.ChildKey, com.google.firebase.database.core.utilities.TreeNode<T>> r2 = r0.children
            boolean r2 = r2.containsKey(r1)
            if (r2 == 0) goto L1e
            java.util.Map<com.google.firebase.database.snapshot.ChildKey, com.google.firebase.database.core.utilities.TreeNode<T>> r2 = r0.children
            java.lang.Object r1 = r2.get(r1)
            com.google.firebase.database.core.utilities.TreeNode r1 = (com.google.firebase.database.core.utilities.TreeNode) r1
            goto L1f
        L1e:
            r1 = 0
        L1f:
            if (r1 != 0) goto L22
            return r0
        L22:
            com.google.firebase.database.core.Path r5 = r5.popFront()
            com.google.firebase.database.snapshot.ChildKey r0 = r5.getFront()
            r3 = r1
            r1 = r0
            r0 = r3
            goto Lb
        L2e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Tree.lastNodeOnPath(com.google.firebase.database.core.Path):com.google.firebase.database.core.utilities.TreeNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.utilities.Tree<T> subTree(com.google.firebase.database.core.Path r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.ChildKey r0 = r5.getFront()
            r1 = r4
        La:
            if (r0 == 0) goto L35
            com.google.firebase.database.core.utilities.TreeNode<T> r2 = r1.node
            java.util.Map<com.google.firebase.database.snapshot.ChildKey, com.google.firebase.database.core.utilities.TreeNode<T>> r2 = r2.children
            boolean r2 = r2.containsKey(r0)
            if (r2 == 0) goto L21
            com.google.firebase.database.core.utilities.TreeNode<T> r2 = r1.node
            java.util.Map<com.google.firebase.database.snapshot.ChildKey, com.google.firebase.database.core.utilities.TreeNode<T>> r2 = r2.children
            java.lang.Object r2 = r2.get(r0)
            com.google.firebase.database.core.utilities.TreeNode r2 = (com.google.firebase.database.core.utilities.TreeNode) r2
            goto L26
        L21:
            com.google.firebase.database.core.utilities.TreeNode r2 = new com.google.firebase.database.core.utilities.TreeNode
            r2.<init>()
        L26:
            com.google.firebase.database.core.utilities.Tree r3 = new com.google.firebase.database.core.utilities.Tree
            r3.<init>(r0, r1, r2)
            com.google.firebase.database.core.Path r5 = r5.popFront()
            com.google.firebase.database.snapshot.ChildKey r0 = r5.getFront()
            r1 = r3
            goto La
        L35:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Tree.subTree(com.google.firebase.database.core.Path):com.google.firebase.database.core.utilities.Tree");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public T getValue() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.TreeNode<T> r0 = r1.node
            T r0 = r0.value
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Tree.getValue():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setValue(T r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.TreeNode<T> r0 = r1.node
            r0.value = r2
            r1.updateParents()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Tree.setValue(java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.utilities.Tree<T> getParent() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.Tree<T> r0 = r1.parent
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Tree.getParent():com.google.firebase.database.core.utilities.Tree");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.ChildKey getName() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.ChildKey r0 = r1.name
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Tree.getName():com.google.firebase.database.snapshot.ChildKey");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.Path getPath() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.Tree<T> r0 = r4.parent
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L20
            com.google.firebase.database.snapshot.ChildKey r0 = r4.name
            if (r0 == 0) goto L10
            r1 = r2
        L10:
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r1)
            com.google.firebase.database.core.utilities.Tree<T> r0 = r4.parent
            com.google.firebase.database.core.Path r0 = r0.getPath()
            com.google.firebase.database.snapshot.ChildKey r1 = r4.name
            com.google.firebase.database.core.Path r0 = r0.child(r1)
            return r0
        L20:
            com.google.firebase.database.snapshot.ChildKey r0 = r4.name
            if (r0 == 0) goto L30
            com.google.firebase.database.core.Path r0 = new com.google.firebase.database.core.Path
            com.google.firebase.database.snapshot.ChildKey[] r2 = new com.google.firebase.database.snapshot.ChildKey[r2]
            com.google.firebase.database.snapshot.ChildKey r3 = r4.name
            r2[r1] = r3
            r0.<init>(r2)
            goto L34
        L30:
            com.google.firebase.database.core.Path r0 = com.google.firebase.database.core.Path.getEmptyPath()
        L34:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Tree.getPath():com.google.firebase.database.core.Path");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean hasChildren() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.TreeNode<T> r0 = r1.node
            java.util.Map<com.google.firebase.database.snapshot.ChildKey, com.google.firebase.database.core.utilities.TreeNode<T>> r0 = r0.children
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Tree.hasChildren():boolean");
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
            com.google.firebase.database.core.utilities.TreeNode<T> r0 = r1.node
            T r0 = r0.value
            if (r0 != 0) goto L17
            com.google.firebase.database.core.utilities.TreeNode<T> r0 = r1.node
            java.util.Map<com.google.firebase.database.snapshot.ChildKey, com.google.firebase.database.core.utilities.TreeNode<T>> r0 = r0.children
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L17
            r0 = 1
            goto L18
        L17:
            r0 = 0
        L18:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Tree.isEmpty():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void forEachDescendant(com.google.firebase.database.core.utilities.Tree.TreeVisitor<T> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.forEachDescendant(r2, r0, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Tree.forEachDescendant(com.google.firebase.database.core.utilities.Tree$TreeVisitor):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void forEachDescendant(com.google.firebase.database.core.utilities.Tree.TreeVisitor<T> r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.forEachDescendant(r2, r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Tree.forEachDescendant(com.google.firebase.database.core.utilities.Tree$TreeVisitor, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void forEachDescendant(com.google.firebase.database.core.utilities.Tree.TreeVisitor<T> r2, boolean r3, boolean r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto Lc
            if (r4 != 0) goto Lc
            r2.visitTree(r1)
        Lc:
            com.google.firebase.database.core.utilities.Tree$1 r0 = new com.google.firebase.database.core.utilities.Tree$1
            r0.<init>(r1, r2, r4)
            r1.forEachChild(r0)
            if (r3 == 0) goto L1b
            if (r4 == 0) goto L1b
            r2.visitTree(r1)
        L1b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Tree.forEachDescendant(com.google.firebase.database.core.utilities.Tree$TreeVisitor, boolean, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean forEachAncestor(com.google.firebase.database.core.utilities.Tree.TreeFilter<T> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            boolean r2 = r1.forEachAncestor(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Tree.forEachAncestor(com.google.firebase.database.core.utilities.Tree$TreeFilter):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean forEachAncestor(com.google.firebase.database.core.utilities.Tree.TreeFilter<T> r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L9
            r3 = r1
            goto Lb
        L9:
            com.google.firebase.database.core.utilities.Tree<T> r3 = r1.parent
        Lb:
            if (r3 == 0) goto L18
            boolean r0 = r2.filterTreeNode(r3)
            if (r0 == 0) goto L15
            r2 = 1
            return r2
        L15:
            com.google.firebase.database.core.utilities.Tree<T> r3 = r3.parent
            goto Lb
        L18:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Tree.forEachAncestor(com.google.firebase.database.core.utilities.Tree$TreeFilter, boolean):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void forEachChild(com.google.firebase.database.core.utilities.Tree.TreeVisitor<T> r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.TreeNode<T> r0 = r5.node
            java.util.Map<com.google.firebase.database.snapshot.ChildKey, com.google.firebase.database.core.utilities.TreeNode<T>> r0 = r0.children
            java.util.Set r0 = r0.entrySet()
            java.lang.Object[] r0 = r0.toArray()
            r1 = 0
        L12:
            int r2 = r0.length
            if (r1 >= r2) goto L30
            r2 = r0[r1]
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            com.google.firebase.database.core.utilities.Tree r3 = new com.google.firebase.database.core.utilities.Tree
            java.lang.Object r4 = r2.getKey()
            com.google.firebase.database.snapshot.ChildKey r4 = (com.google.firebase.database.snapshot.ChildKey) r4
            java.lang.Object r2 = r2.getValue()
            com.google.firebase.database.core.utilities.TreeNode r2 = (com.google.firebase.database.core.utilities.TreeNode) r2
            r3.<init>(r4, r5, r2)
            r6.visitTree(r3)
            int r1 = r1 + 1
            goto L12
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Tree.forEachChild(com.google.firebase.database.core.utilities.Tree$TreeVisitor):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void updateParents() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.Tree<T> r0 = r2.parent
            if (r0 == 0) goto Le
            com.google.firebase.database.snapshot.ChildKey r1 = r2.name
            r0.updateChild(r1, r2)
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Tree.updateParents():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void updateChild(com.google.firebase.database.snapshot.ChildKey r3, com.google.firebase.database.core.utilities.Tree<T> r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.isEmpty()
            com.google.firebase.database.core.utilities.TreeNode<T> r1 = r2.node
            java.util.Map<com.google.firebase.database.snapshot.ChildKey, com.google.firebase.database.core.utilities.TreeNode<T>> r1 = r1.children
            boolean r1 = r1.containsKey(r3)
            if (r0 == 0) goto L20
            if (r1 == 0) goto L20
            com.google.firebase.database.core.utilities.TreeNode<T> r4 = r2.node
            java.util.Map<com.google.firebase.database.snapshot.ChildKey, com.google.firebase.database.core.utilities.TreeNode<T>> r4 = r4.children
            r4.remove(r3)
            r2.updateParents()
            goto L30
        L20:
            if (r0 != 0) goto L30
            if (r1 != 0) goto L30
            com.google.firebase.database.core.utilities.TreeNode<T> r0 = r2.node
            java.util.Map<com.google.firebase.database.snapshot.ChildKey, com.google.firebase.database.core.utilities.TreeNode<T>> r0 = r0.children
            com.google.firebase.database.core.utilities.TreeNode<T> r4 = r4.node
            r0.put(r3, r4)
            r2.updateParents()
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Tree.updateChild(com.google.firebase.database.snapshot.ChildKey, com.google.firebase.database.core.utilities.Tree):void");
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
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = ""
            java.lang.String r0 = r1.toString(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Tree.toString():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    java.lang.String toString(java.lang.String r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.ChildKey r0 = r3.name
            if (r0 != 0) goto Lc
            java.lang.String r0 = "<anon>"
            goto L10
        Lc:
            java.lang.String r0 = r0.asString()
        L10:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r1 = "\n"
            java.lang.StringBuilder r0 = r0.append(r1)
            com.google.firebase.database.core.utilities.TreeNode<T> r1 = r3.node
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.StringBuilder r4 = r2.append(r4)
            java.lang.String r2 = "\t"
            java.lang.StringBuilder r4 = r4.append(r2)
            java.lang.String r4 = r4.toString()
            java.lang.String r4 = r1.toString(r4)
            java.lang.StringBuilder r4 = r0.append(r4)
            java.lang.String r4 = r4.toString()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Tree.toString(java.lang.String):java.lang.String");
    }
}
