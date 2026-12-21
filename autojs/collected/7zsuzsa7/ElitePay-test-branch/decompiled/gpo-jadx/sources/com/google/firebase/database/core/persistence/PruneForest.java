package com.google.firebase.database.core.persistence;

import com.google.firebase.database.core.utilities.ImmutableTree;
import com.google.firebase.database.core.utilities.Predicate;

/* JADX INFO: loaded from: classes.dex */
public class PruneForest {
    private static final Predicate<Boolean> KEEP_PREDICATE;
    private static final ImmutableTree<Boolean> KEEP_TREE;
    private static final Predicate<Boolean> PRUNE_PREDICATE;
    private static final ImmutableTree<Boolean> PRUNE_TREE;
    private final ImmutableTree<Boolean> pruneForest;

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
            com.google.firebase.database.core.persistence.PruneForest$1 r0 = new com.google.firebase.database.core.persistence.PruneForest$1
            r0.<init>()
            com.google.firebase.database.core.persistence.PruneForest.KEEP_PREDICATE = r0
            com.google.firebase.database.core.persistence.PruneForest$2 r0 = new com.google.firebase.database.core.persistence.PruneForest$2
            r0.<init>()
            com.google.firebase.database.core.persistence.PruneForest.PRUNE_PREDICATE = r0
            com.google.firebase.database.core.utilities.ImmutableTree r0 = new com.google.firebase.database.core.utilities.ImmutableTree
            r1 = 1
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.<init>(r1)
            com.google.firebase.database.core.persistence.PruneForest.PRUNE_TREE = r0
            com.google.firebase.database.core.utilities.ImmutableTree r0 = new com.google.firebase.database.core.utilities.ImmutableTree
            r1 = 0
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.<init>(r1)
            com.google.firebase.database.core.persistence.PruneForest.KEEP_TREE = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.PruneForest.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public PruneForest() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            com.google.firebase.database.core.utilities.ImmutableTree r0 = com.google.firebase.database.core.utilities.ImmutableTree.emptyInstance()
            r1.pruneForest = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.PruneForest.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private PruneForest(com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.pruneForest = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.PruneForest.<init>(com.google.firebase.database.core.utilities.ImmutableTree):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean prunesAnything() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r0 = r2.pruneForest
            com.google.firebase.database.core.utilities.Predicate<java.lang.Boolean> r1 = com.google.firebase.database.core.persistence.PruneForest.PRUNE_PREDICATE
            boolean r0 = r0.containsMatchingValue(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.PruneForest.prunesAnything():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean shouldPruneUnkeptDescendants(com.google.firebase.database.core.Path r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r0 = r1.pruneForest
            java.lang.Object r2 = r0.leafMostValue(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            if (r2 == 0) goto L17
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L17
            r2 = 1
            goto L18
        L17:
            r2 = 0
        L18:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.PruneForest.shouldPruneUnkeptDescendants(com.google.firebase.database.core.Path):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean shouldKeep(com.google.firebase.database.core.Path r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r0 = r1.pruneForest
            java.lang.Object r2 = r0.leafMostValue(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            if (r2 == 0) goto L17
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L17
            r2 = 1
            goto L18
        L17:
            r2 = 0
        L18:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.PruneForest.shouldKeep(com.google.firebase.database.core.Path):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean affectsPath(com.google.firebase.database.core.Path r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r0 = r1.pruneForest
            java.lang.Object r0 = r0.rootMostValue(r2)
            if (r0 != 0) goto L1c
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r0 = r1.pruneForest
            com.google.firebase.database.core.utilities.ImmutableTree r2 = r0.subtree(r2)
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L1a
            goto L1c
        L1a:
            r2 = 0
            goto L1d
        L1c:
            r2 = 1
        L1d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.PruneForest.affectsPath(com.google.firebase.database.core.Path):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.persistence.PruneForest child(com.google.firebase.database.snapshot.ChildKey r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r0 = r2.pruneForest
            com.google.firebase.database.core.utilities.ImmutableTree r3 = r0.getChild(r3)
            if (r3 != 0) goto L1b
            com.google.firebase.database.core.utilities.ImmutableTree r3 = new com.google.firebase.database.core.utilities.ImmutableTree
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r0 = r2.pruneForest
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            r3.<init>(r0)
            goto L39
        L1b:
            java.lang.Object r0 = r3.getValue()
            if (r0 != 0) goto L39
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r0 = r2.pruneForest
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto L39
            com.google.firebase.database.core.Path r0 = com.google.firebase.database.core.Path.getEmptyPath()
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r1 = r2.pruneForest
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            com.google.firebase.database.core.utilities.ImmutableTree r3 = r3.set(r0, r1)
        L39:
            com.google.firebase.database.core.persistence.PruneForest r0 = new com.google.firebase.database.core.persistence.PruneForest
            r0.<init>(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.PruneForest.child(com.google.firebase.database.snapshot.ChildKey):com.google.firebase.database.core.persistence.PruneForest");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.persistence.PruneForest child(com.google.firebase.database.core.Path r2) {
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
            com.google.firebase.database.snapshot.ChildKey r0 = r2.getFront()
            com.google.firebase.database.core.persistence.PruneForest r0 = r1.child(r0)
            com.google.firebase.database.core.Path r2 = r2.popFront()
            com.google.firebase.database.core.persistence.PruneForest r2 = r0.child(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.PruneForest.child(com.google.firebase.database.core.Path):com.google.firebase.database.core.persistence.PruneForest");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public <T> T foldKeptNodes(T r3, com.google.firebase.database.core.utilities.ImmutableTree.TreeVisitor<java.lang.Void, T> r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r0 = r2.pruneForest
            com.google.firebase.database.core.persistence.PruneForest$3 r1 = new com.google.firebase.database.core.persistence.PruneForest$3
            r1.<init>(r2, r4)
            java.lang.Object r3 = r0.fold(r3, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.PruneForest.foldKeptNodes(java.lang.Object, com.google.firebase.database.core.utilities.ImmutableTree$TreeVisitor):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.persistence.PruneForest prune(com.google.firebase.database.core.Path r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r0 = r2.pruneForest
            com.google.firebase.database.core.utilities.Predicate<java.lang.Boolean> r1 = com.google.firebase.database.core.persistence.PruneForest.KEEP_PREDICATE
            java.lang.Object r0 = r0.rootMostValueMatching(r3, r1)
            if (r0 != 0) goto L28
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r0 = r2.pruneForest
            com.google.firebase.database.core.utilities.Predicate<java.lang.Boolean> r1 = com.google.firebase.database.core.persistence.PruneForest.PRUNE_PREDICATE
            java.lang.Object r0 = r0.rootMostValueMatching(r3, r1)
            if (r0 == 0) goto L1a
            return r2
        L1a:
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r0 = r2.pruneForest
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r1 = com.google.firebase.database.core.persistence.PruneForest.PRUNE_TREE
            com.google.firebase.database.core.utilities.ImmutableTree r3 = r0.setTree(r3, r1)
            com.google.firebase.database.core.persistence.PruneForest r0 = new com.google.firebase.database.core.persistence.PruneForest
            r0.<init>(r3)
            return r0
        L28:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Can't prune path that was kept previously!"
            r3.<init>(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.PruneForest.prune(com.google.firebase.database.core.Path):com.google.firebase.database.core.persistence.PruneForest");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.persistence.PruneForest keep(com.google.firebase.database.core.Path r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r0 = r2.pruneForest
            com.google.firebase.database.core.utilities.Predicate<java.lang.Boolean> r1 = com.google.firebase.database.core.persistence.PruneForest.KEEP_PREDICATE
            java.lang.Object r0 = r0.rootMostValueMatching(r3, r1)
            if (r0 == 0) goto L10
            return r2
        L10:
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r0 = r2.pruneForest
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r1 = com.google.firebase.database.core.persistence.PruneForest.KEEP_TREE
            com.google.firebase.database.core.utilities.ImmutableTree r3 = r0.setTree(r3, r1)
            com.google.firebase.database.core.persistence.PruneForest r0 = new com.google.firebase.database.core.persistence.PruneForest
            r0.<init>(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.PruneForest.keep(com.google.firebase.database.core.Path):com.google.firebase.database.core.persistence.PruneForest");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.persistence.PruneForest keepAll(com.google.firebase.database.core.Path r3, java.util.Set<com.google.firebase.database.snapshot.ChildKey> r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r0 = r2.pruneForest
            com.google.firebase.database.core.utilities.Predicate<java.lang.Boolean> r1 = com.google.firebase.database.core.persistence.PruneForest.KEEP_PREDICATE
            java.lang.Object r0 = r0.rootMostValueMatching(r3, r1)
            if (r0 == 0) goto L10
            return r2
        L10:
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r0 = com.google.firebase.database.core.persistence.PruneForest.KEEP_TREE
            com.google.firebase.database.core.persistence.PruneForest r3 = r2.doAll(r3, r4, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.PruneForest.keepAll(com.google.firebase.database.core.Path, java.util.Set):com.google.firebase.database.core.persistence.PruneForest");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.persistence.PruneForest pruneAll(com.google.firebase.database.core.Path r3, java.util.Set<com.google.firebase.database.snapshot.ChildKey> r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r0 = r2.pruneForest
            com.google.firebase.database.core.utilities.Predicate<java.lang.Boolean> r1 = com.google.firebase.database.core.persistence.PruneForest.KEEP_PREDICATE
            java.lang.Object r0 = r0.rootMostValueMatching(r3, r1)
            if (r0 != 0) goto L21
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r0 = r2.pruneForest
            com.google.firebase.database.core.utilities.Predicate<java.lang.Boolean> r1 = com.google.firebase.database.core.persistence.PruneForest.PRUNE_PREDICATE
            java.lang.Object r0 = r0.rootMostValueMatching(r3, r1)
            if (r0 == 0) goto L1a
            return r2
        L1a:
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r0 = com.google.firebase.database.core.persistence.PruneForest.PRUNE_TREE
            com.google.firebase.database.core.persistence.PruneForest r3 = r2.doAll(r3, r4, r0)
            return r3
        L21:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Can't prune path that was kept previously!"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.PruneForest.pruneAll(com.google.firebase.database.core.Path, java.util.Set):com.google.firebase.database.core.persistence.PruneForest");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.core.persistence.PruneForest doAll(com.google.firebase.database.core.Path r4, java.util.Set<com.google.firebase.database.snapshot.ChildKey> r5, com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r0 = r3.pruneForest
            com.google.firebase.database.core.utilities.ImmutableTree r0 = r0.subtree(r4)
            com.google.firebase.database.collection.ImmutableSortedMap r1 = r0.getChildren()
            java.util.Iterator r5 = r5.iterator()
        L13:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L24
            java.lang.Object r2 = r5.next()
            com.google.firebase.database.snapshot.ChildKey r2 = (com.google.firebase.database.snapshot.ChildKey) r2
            com.google.firebase.database.collection.ImmutableSortedMap r1 = r1.insert(r2, r6)
            goto L13
        L24:
            com.google.firebase.database.core.persistence.PruneForest r5 = new com.google.firebase.database.core.persistence.PruneForest
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r6 = r3.pruneForest
            com.google.firebase.database.core.utilities.ImmutableTree r2 = new com.google.firebase.database.core.utilities.ImmutableTree
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            r2.<init>(r0, r1)
            com.google.firebase.database.core.utilities.ImmutableTree r4 = r6.setTree(r4, r2)
            r5.<init>(r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.PruneForest.doAll(com.google.firebase.database.core.Path, java.util.Set, com.google.firebase.database.core.utilities.ImmutableTree):com.google.firebase.database.core.persistence.PruneForest");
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
            if (r3 != r4) goto L9
            return r0
        L9:
            boolean r1 = r4 instanceof com.google.firebase.database.core.persistence.PruneForest
            r2 = 0
            if (r1 != 0) goto Lf
            return r2
        Lf:
            com.google.firebase.database.core.persistence.PruneForest r4 = (com.google.firebase.database.core.persistence.PruneForest) r4
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r1 = r3.pruneForest
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r4 = r4.pruneForest
            boolean r4 = r1.equals(r4)
            if (r4 != 0) goto L1c
            return r2
        L1c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.PruneForest.equals(java.lang.Object):boolean");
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
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r0 = r1.pruneForest
            int r0 = r0.hashCode()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.PruneForest.hashCode():int");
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
            java.lang.String r1 = "{PruneForest:"
            r0.<init>(r1)
            com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r1 = r2.pruneForest
            java.lang.String r1 = r1.toString()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "}"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.PruneForest.toString():java.lang.String");
    }
}
