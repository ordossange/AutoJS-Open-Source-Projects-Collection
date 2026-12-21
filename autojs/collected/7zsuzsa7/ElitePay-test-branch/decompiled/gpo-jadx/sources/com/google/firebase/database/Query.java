package com.google.firebase.database;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.Repo;
import com.google.firebase.database.core.view.QueryParams;

/* JADX INFO: loaded from: classes.dex */
public class Query {
    private final boolean orderByCalled;
    protected final QueryParams params;
    protected final Path path;
    protected final Repo repo;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    Query(com.google.firebase.database.core.Repo r2, com.google.firebase.database.core.Path r3, com.google.firebase.database.core.view.QueryParams r4, boolean r5) throws com.google.firebase.database.DatabaseException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.repo = r2
            r1.path = r3
            r1.params = r4
            r1.orderByCalled = r5
            boolean r2 = r4.isValid()
            java.lang.String r3 = "Validation of queries failed."
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.<init>(com.google.firebase.database.core.Repo, com.google.firebase.database.core.Path, com.google.firebase.database.core.view.QueryParams, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    Query(com.google.firebase.database.core.Repo r2, com.google.firebase.database.core.Path r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.repo = r2
            r1.path = r3
            com.google.firebase.database.core.view.QueryParams r2 = com.google.firebase.database.core.view.QueryParams.DEFAULT_PARAMS
            r1.params = r2
            r2 = 0
            r1.orderByCalled = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.<init>(com.google.firebase.database.core.Repo, com.google.firebase.database.core.Path):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void validateQueryEndpoints(com.google.firebase.database.core.view.QueryParams r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.Index r0 = r5.getIndex()
            com.google.firebase.database.snapshot.KeyIndex r1 = com.google.firebase.database.snapshot.KeyIndex.getInstance()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L5b
            boolean r0 = r5.hasStart()
            java.lang.String r1 = "You must use startAt(String value), startAfter(String value), endAt(String value), endBefore(String value) or equalTo(String value) in combination with orderByKey(). Other type of values or using the version with 2 parameters is not supported"
            if (r0 == 0) goto L38
            com.google.firebase.database.snapshot.Node r0 = r5.getIndexStartValue()
            com.google.firebase.database.snapshot.ChildKey r2 = r5.getIndexStartName()
            com.google.firebase.database.snapshot.ChildKey r3 = com.google.firebase.database.snapshot.ChildKey.getMinName()
            boolean r2 = com.google.android.gms.common.internal.Objects.equal(r2, r3)
            if (r2 == 0) goto L32
            boolean r0 = r0 instanceof com.google.firebase.database.snapshot.StringNode
            if (r0 == 0) goto L32
            goto L38
        L32:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            r5.<init>(r1)
            throw r5
        L38:
            boolean r0 = r5.hasEnd()
            if (r0 == 0) goto L92
            com.google.firebase.database.snapshot.Node r0 = r5.getIndexEndValue()
            com.google.firebase.database.snapshot.ChildKey r5 = r5.getIndexEndName()
            com.google.firebase.database.snapshot.ChildKey r2 = com.google.firebase.database.snapshot.ChildKey.getMaxName()
            boolean r5 = r5.equals(r2)
            if (r5 == 0) goto L55
            boolean r5 = r0 instanceof com.google.firebase.database.snapshot.StringNode
            if (r5 == 0) goto L55
            goto L92
        L55:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            r5.<init>(r1)
            throw r5
        L5b:
            com.google.firebase.database.snapshot.Index r0 = r5.getIndex()
            com.google.firebase.database.snapshot.PriorityIndex r1 = com.google.firebase.database.snapshot.PriorityIndex.getInstance()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L92
            boolean r0 = r5.hasStart()
            if (r0 == 0) goto L79
            com.google.firebase.database.snapshot.Node r0 = r5.getIndexStartValue()
            boolean r0 = com.google.firebase.database.snapshot.PriorityUtilities.isValidPriority(r0)
            if (r0 == 0) goto L8a
        L79:
            boolean r0 = r5.hasEnd()
            if (r0 == 0) goto L92
            com.google.firebase.database.snapshot.Node r5 = r5.getIndexEndValue()
            boolean r5 = com.google.firebase.database.snapshot.PriorityUtilities.isValidPriority(r5)
            if (r5 == 0) goto L8a
            goto L92
        L8a:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "When using orderByPriority(), values provided to startAt(), startAfter(), endAt(), endBefore(), or equalTo() must be valid priorities."
            r5.<init>(r0)
            throw r5
        L92:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.validateQueryEndpoints(com.google.firebase.database.core.view.QueryParams):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void validateLimit(com.google.firebase.database.core.view.QueryParams r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.hasStart()
            if (r0 == 0) goto L26
            boolean r0 = r2.hasEnd()
            if (r0 == 0) goto L26
            boolean r0 = r2.hasLimit()
            if (r0 == 0) goto L26
            boolean r2 = r2.hasAnchoredLimit()
            if (r2 == 0) goto L1e
            goto L26
        L1e:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Can't combine startAt(), startAfter(), endAt(), endBefore(), and limit(). Use limitToFirst() or limitToLast() instead"
            r2.<init>(r0)
            throw r2
        L26:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.validateLimit(com.google.firebase.database.core.view.QueryParams):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void validateEqualToCall() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.QueryParams r0 = r2.params
            boolean r0 = r0.hasStart()
            if (r0 != 0) goto L1e
            com.google.firebase.database.core.view.QueryParams r0 = r2.params
            boolean r0 = r0.hasEnd()
            if (r0 != 0) goto L16
            return
        L16:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Cannot combine equalTo() with endAt() or endBefore()"
            r0.<init>(r1)
            throw r0
        L1e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Cannot combine equalTo() with startAt() or startAfter()"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.validateEqualToCall():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void validateNoOrderByCall() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.orderByCalled
            if (r0 != 0) goto La
            return
        La:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "You can't combine multiple orderBy calls!"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.validateNoOrderByCall():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.ValueEventListener addValueEventListener(com.google.firebase.database.ValueEventListener r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.ValueEventRegistration r0 = new com.google.firebase.database.core.ValueEventRegistration
            com.google.firebase.database.core.Repo r1 = r3.repo
            com.google.firebase.database.core.view.QuerySpec r2 = r3.getSpec()
            r0.<init>(r1, r4, r2)
            r3.addEventRegistration(r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.addValueEventListener(com.google.firebase.database.ValueEventListener):com.google.firebase.database.ValueEventListener");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.ChildEventListener addChildEventListener(com.google.firebase.database.ChildEventListener r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.ChildEventRegistration r0 = new com.google.firebase.database.core.ChildEventRegistration
            com.google.firebase.database.core.Repo r1 = r3.repo
            com.google.firebase.database.core.view.QuerySpec r2 = r3.getSpec()
            r0.<init>(r1, r4, r2)
            r3.addEventRegistration(r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.addChildEventListener(com.google.firebase.database.ChildEventListener):com.google.firebase.database.ChildEventListener");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.android.gms.tasks.Task<com.google.firebase.database.DataSnapshot> get() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Repo r0 = r1.repo
            com.google.android.gms.tasks.Task r0 = r0.getValue(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.get():com.google.android.gms.tasks.Task");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addListenerForSingleValueEvent(com.google.firebase.database.ValueEventListener r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.ValueEventRegistration r0 = new com.google.firebase.database.core.ValueEventRegistration
            com.google.firebase.database.core.Repo r1 = r3.repo
            com.google.firebase.database.Query$1 r2 = new com.google.firebase.database.Query$1
            r2.<init>(r3, r4)
            com.google.firebase.database.core.view.QuerySpec r4 = r3.getSpec()
            r0.<init>(r1, r2, r4)
            r3.addEventRegistration(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.addListenerForSingleValueEvent(com.google.firebase.database.ValueEventListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void removeEventListener(com.google.firebase.database.ValueEventListener r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 == 0) goto L16
            com.google.firebase.database.core.ValueEventRegistration r0 = new com.google.firebase.database.core.ValueEventRegistration
            com.google.firebase.database.core.Repo r1 = r3.repo
            com.google.firebase.database.core.view.QuerySpec r2 = r3.getSpec()
            r0.<init>(r1, r4, r2)
            r3.removeEventRegistration(r0)
            return
        L16:
            java.lang.NullPointerException r4 = new java.lang.NullPointerException
            java.lang.String r0 = "listener must not be null"
            r4.<init>(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.removeEventListener(com.google.firebase.database.ValueEventListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void removeEventListener(com.google.firebase.database.ChildEventListener r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 == 0) goto L16
            com.google.firebase.database.core.ChildEventRegistration r0 = new com.google.firebase.database.core.ChildEventRegistration
            com.google.firebase.database.core.Repo r1 = r3.repo
            com.google.firebase.database.core.view.QuerySpec r2 = r3.getSpec()
            r0.<init>(r1, r4, r2)
            r3.removeEventRegistration(r0)
            return
        L16:
            java.lang.NullPointerException r4 = new java.lang.NullPointerException
            java.lang.String r0 = "listener must not be null"
            r4.<init>(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.removeEventListener(com.google.firebase.database.ChildEventListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void removeEventRegistration(com.google.firebase.database.core.EventRegistration r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.ZombieEventManager r0 = com.google.firebase.database.core.ZombieEventManager.getInstance()
            r0.zombifyForRemove(r3)
            com.google.firebase.database.core.Repo r0 = r2.repo
            com.google.firebase.database.Query$2 r1 = new com.google.firebase.database.Query$2
            r1.<init>(r2, r3)
            r0.scheduleNow(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.removeEventRegistration(com.google.firebase.database.core.EventRegistration):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void addEventRegistration(com.google.firebase.database.core.EventRegistration r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.ZombieEventManager r0 = com.google.firebase.database.core.ZombieEventManager.getInstance()
            r0.recordEventRegistration(r3)
            com.google.firebase.database.core.Repo r0 = r2.repo
            com.google.firebase.database.Query$3 r1 = new com.google.firebase.database.Query$3
            r1.<init>(r2, r3)
            r0.scheduleNow(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.addEventRegistration(com.google.firebase.database.core.EventRegistration):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void keepSynced(boolean r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Path r0 = r2.path
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L26
            com.google.firebase.database.core.Path r0 = r2.path
            com.google.firebase.database.snapshot.ChildKey r0 = r0.getFront()
            com.google.firebase.database.snapshot.ChildKey r1 = com.google.firebase.database.snapshot.ChildKey.getInfoKey()
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L1e
            goto L26
        L1e:
            com.google.firebase.database.DatabaseException r3 = new com.google.firebase.database.DatabaseException
            java.lang.String r0 = "Can't call keepSynced() on .info paths."
            r3.<init>(r0)
            throw r3
        L26:
            com.google.firebase.database.core.Repo r0 = r2.repo
            com.google.firebase.database.Query$4 r1 = new com.google.firebase.database.Query$4
            r1.<init>(r2, r3)
            r0.scheduleNow(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.keepSynced(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query startAfter(java.lang.String r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L20
            com.google.firebase.database.core.view.QueryParams r0 = r2.params
            com.google.firebase.database.snapshot.Index r0 = r0.getIndex()
            com.google.firebase.database.snapshot.KeyIndex r1 = com.google.firebase.database.snapshot.KeyIndex.getInstance()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L20
            java.lang.String r3 = com.google.firebase.database.core.utilities.PushIdGenerator.successor(r3)
            com.google.firebase.database.Query r3 = r2.startAt(r3)
            return r3
        L20:
            com.google.firebase.database.snapshot.ChildKey r0 = com.google.firebase.database.snapshot.ChildKey.getMaxName()
            java.lang.String r0 = r0.asString()
            com.google.firebase.database.Query r3 = r2.startAt(r3, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.startAfter(java.lang.String):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query startAfter(double r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.ChildKey r0 = com.google.firebase.database.snapshot.ChildKey.getMaxName()
            java.lang.String r0 = r0.asString()
            com.google.firebase.database.Query r2 = r1.startAt(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.startAfter(double):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query startAfter(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.ChildKey r0 = com.google.firebase.database.snapshot.ChildKey.getMaxName()
            java.lang.String r0 = r0.asString()
            com.google.firebase.database.Query r2 = r1.startAt(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.startAfter(boolean):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query startAfter(java.lang.String r3, java.lang.String r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L1b
            com.google.firebase.database.core.view.QueryParams r0 = r2.params
            com.google.firebase.database.snapshot.Index r0 = r0.getIndex()
            com.google.firebase.database.snapshot.KeyIndex r1 = com.google.firebase.database.snapshot.KeyIndex.getInstance()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L1b
            java.lang.String r3 = com.google.firebase.database.core.utilities.PushIdGenerator.successor(r3)
        L1b:
            if (r3 == 0) goto L27
            com.google.firebase.database.snapshot.StringNode r0 = new com.google.firebase.database.snapshot.StringNode
            com.google.firebase.database.snapshot.Node r1 = com.google.firebase.database.snapshot.PriorityUtilities.NullPriority()
            r0.<init>(r3, r1)
            goto L2b
        L27:
            com.google.firebase.database.snapshot.EmptyNode r0 = com.google.firebase.database.snapshot.EmptyNode.Empty()
        L2b:
            com.google.firebase.database.Query r3 = r2.startAfter(r0, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.startAfter(java.lang.String, java.lang.String):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query startAfter(double r2, java.lang.String r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.DoubleNode r0 = new com.google.firebase.database.snapshot.DoubleNode
            java.lang.Double r2 = java.lang.Double.valueOf(r2)
            com.google.firebase.database.snapshot.Node r3 = com.google.firebase.database.snapshot.PriorityUtilities.NullPriority()
            r0.<init>(r2, r3)
            com.google.firebase.database.Query r2 = r1.startAfter(r0, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.startAfter(double, java.lang.String):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query startAfter(boolean r3, java.lang.String r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.BooleanNode r0 = new com.google.firebase.database.snapshot.BooleanNode
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            com.google.firebase.database.snapshot.Node r1 = com.google.firebase.database.snapshot.PriorityUtilities.NullPriority()
            r0.<init>(r3, r1)
            com.google.firebase.database.Query r3 = r2.startAfter(r0, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.startAfter(boolean, java.lang.String):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.Query startAfter(com.google.firebase.database.snapshot.Node r2, java.lang.String r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r3 = com.google.firebase.database.core.utilities.PushIdGenerator.successor(r3)
            com.google.firebase.database.Query r2 = r1.startAt(r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.startAfter(com.google.firebase.database.snapshot.Node, java.lang.String):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query startAt(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            com.google.firebase.database.Query r2 = r1.startAt(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.startAt(java.lang.String):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query startAt(double r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            com.google.firebase.database.Query r2 = r1.startAt(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.startAt(double):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query startAt(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            com.google.firebase.database.Query r2 = r1.startAt(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.startAt(boolean):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query startAt(java.lang.String r3, java.lang.String r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L11
            com.google.firebase.database.snapshot.StringNode r0 = new com.google.firebase.database.snapshot.StringNode
            com.google.firebase.database.snapshot.Node r1 = com.google.firebase.database.snapshot.PriorityUtilities.NullPriority()
            r0.<init>(r3, r1)
            goto L15
        L11:
            com.google.firebase.database.snapshot.EmptyNode r0 = com.google.firebase.database.snapshot.EmptyNode.Empty()
        L15:
            com.google.firebase.database.Query r3 = r2.startAt(r0, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.startAt(java.lang.String, java.lang.String):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query startAt(double r2, java.lang.String r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.DoubleNode r0 = new com.google.firebase.database.snapshot.DoubleNode
            java.lang.Double r2 = java.lang.Double.valueOf(r2)
            com.google.firebase.database.snapshot.Node r3 = com.google.firebase.database.snapshot.PriorityUtilities.NullPriority()
            r0.<init>(r2, r3)
            com.google.firebase.database.Query r2 = r1.startAt(r0, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.startAt(double, java.lang.String):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query startAt(boolean r3, java.lang.String r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.BooleanNode r0 = new com.google.firebase.database.snapshot.BooleanNode
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            com.google.firebase.database.snapshot.Node r1 = com.google.firebase.database.snapshot.PriorityUtilities.NullPriority()
            r0.<init>(r3, r1)
            com.google.firebase.database.Query r3 = r2.startAt(r0, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.startAt(boolean, java.lang.String):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.Query startAt(com.google.firebase.database.snapshot.Node r4, java.lang.String r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.Validation.validateNullableKey(r5)
            boolean r0 = r4.isLeafNode()
            if (r0 != 0) goto L1d
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L15
            goto L1d
        L15:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Can only use simple values for startAt() and startAfter()"
            r4.<init>(r5)
            throw r4
        L1d:
            com.google.firebase.database.core.view.QueryParams r0 = r3.params
            boolean r0 = r0.hasStart()
            if (r0 != 0) goto L66
            if (r5 == 0) goto L46
            java.lang.String r0 = "[MIN_NAME]"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L34
            com.google.firebase.database.snapshot.ChildKey r5 = com.google.firebase.database.snapshot.ChildKey.getMinName()
            goto L47
        L34:
            java.lang.String r0 = "[MAX_KEY]"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L41
            com.google.firebase.database.snapshot.ChildKey r5 = com.google.firebase.database.snapshot.ChildKey.getMaxName()
            goto L47
        L41:
            com.google.firebase.database.snapshot.ChildKey r5 = com.google.firebase.database.snapshot.ChildKey.fromString(r5)
            goto L47
        L46:
            r5 = 0
        L47:
            com.google.firebase.database.core.view.QueryParams r0 = r3.params
            com.google.firebase.database.core.view.QueryParams r4 = r0.startAt(r4, r5)
            r3.validateLimit(r4)
            r3.validateQueryEndpoints(r4)
            boolean r5 = r4.isValid()
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r5)
            com.google.firebase.database.Query r5 = new com.google.firebase.database.Query
            com.google.firebase.database.core.Repo r0 = r3.repo
            com.google.firebase.database.core.Path r1 = r3.path
            boolean r2 = r3.orderByCalled
            r5.<init>(r0, r1, r4, r2)
            return r5
        L66:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Can't call startAt(), startAfte(), or equalTo() multiple times"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.startAt(com.google.firebase.database.snapshot.Node, java.lang.String):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query endBefore(java.lang.String r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L20
            com.google.firebase.database.core.view.QueryParams r0 = r2.params
            com.google.firebase.database.snapshot.Index r0 = r0.getIndex()
            com.google.firebase.database.snapshot.KeyIndex r1 = com.google.firebase.database.snapshot.KeyIndex.getInstance()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L20
            java.lang.String r3 = com.google.firebase.database.core.utilities.PushIdGenerator.predecessor(r3)
            com.google.firebase.database.Query r3 = r2.endAt(r3)
            return r3
        L20:
            com.google.firebase.database.snapshot.ChildKey r0 = com.google.firebase.database.snapshot.ChildKey.getMinName()
            java.lang.String r0 = r0.asString()
            com.google.firebase.database.Query r3 = r2.endAt(r3, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.endBefore(java.lang.String):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query endBefore(double r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.ChildKey r0 = com.google.firebase.database.snapshot.ChildKey.getMinName()
            java.lang.String r0 = r0.asString()
            com.google.firebase.database.Query r2 = r1.endAt(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.endBefore(double):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query endBefore(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.ChildKey r0 = com.google.firebase.database.snapshot.ChildKey.getMinName()
            java.lang.String r0 = r0.asString()
            com.google.firebase.database.Query r2 = r1.endAt(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.endBefore(boolean):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query endBefore(java.lang.String r3, java.lang.String r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L1b
            com.google.firebase.database.core.view.QueryParams r0 = r2.params
            com.google.firebase.database.snapshot.Index r0 = r0.getIndex()
            com.google.firebase.database.snapshot.KeyIndex r1 = com.google.firebase.database.snapshot.KeyIndex.getInstance()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L1b
            java.lang.String r3 = com.google.firebase.database.core.utilities.PushIdGenerator.predecessor(r3)
        L1b:
            if (r3 == 0) goto L27
            com.google.firebase.database.snapshot.StringNode r0 = new com.google.firebase.database.snapshot.StringNode
            com.google.firebase.database.snapshot.Node r1 = com.google.firebase.database.snapshot.PriorityUtilities.NullPriority()
            r0.<init>(r3, r1)
            goto L2b
        L27:
            com.google.firebase.database.snapshot.EmptyNode r0 = com.google.firebase.database.snapshot.EmptyNode.Empty()
        L2b:
            com.google.firebase.database.Query r3 = r2.endBefore(r0, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.endBefore(java.lang.String, java.lang.String):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query endBefore(double r2, java.lang.String r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.DoubleNode r0 = new com.google.firebase.database.snapshot.DoubleNode
            java.lang.Double r2 = java.lang.Double.valueOf(r2)
            com.google.firebase.database.snapshot.Node r3 = com.google.firebase.database.snapshot.PriorityUtilities.NullPriority()
            r0.<init>(r2, r3)
            com.google.firebase.database.Query r2 = r1.endBefore(r0, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.endBefore(double, java.lang.String):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query endBefore(boolean r3, java.lang.String r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.BooleanNode r0 = new com.google.firebase.database.snapshot.BooleanNode
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            com.google.firebase.database.snapshot.Node r1 = com.google.firebase.database.snapshot.PriorityUtilities.NullPriority()
            r0.<init>(r3, r1)
            com.google.firebase.database.Query r3 = r2.endBefore(r0, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.endBefore(boolean, java.lang.String):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.Query endBefore(com.google.firebase.database.snapshot.Node r2, java.lang.String r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r3 = com.google.firebase.database.core.utilities.PushIdGenerator.predecessor(r3)
            com.google.firebase.database.Query r2 = r1.endAt(r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.endBefore(com.google.firebase.database.snapshot.Node, java.lang.String):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query endAt(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            com.google.firebase.database.Query r2 = r1.endAt(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.endAt(java.lang.String):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query endAt(double r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            com.google.firebase.database.Query r2 = r1.endAt(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.endAt(double):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query endAt(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            com.google.firebase.database.Query r2 = r1.endAt(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.endAt(boolean):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query endAt(java.lang.String r3, java.lang.String r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L11
            com.google.firebase.database.snapshot.StringNode r0 = new com.google.firebase.database.snapshot.StringNode
            com.google.firebase.database.snapshot.Node r1 = com.google.firebase.database.snapshot.PriorityUtilities.NullPriority()
            r0.<init>(r3, r1)
            goto L15
        L11:
            com.google.firebase.database.snapshot.EmptyNode r0 = com.google.firebase.database.snapshot.EmptyNode.Empty()
        L15:
            com.google.firebase.database.Query r3 = r2.endAt(r0, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.endAt(java.lang.String, java.lang.String):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query endAt(double r2, java.lang.String r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.DoubleNode r0 = new com.google.firebase.database.snapshot.DoubleNode
            java.lang.Double r2 = java.lang.Double.valueOf(r2)
            com.google.firebase.database.snapshot.Node r3 = com.google.firebase.database.snapshot.PriorityUtilities.NullPriority()
            r0.<init>(r2, r3)
            com.google.firebase.database.Query r2 = r1.endAt(r0, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.endAt(double, java.lang.String):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query endAt(boolean r3, java.lang.String r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.BooleanNode r0 = new com.google.firebase.database.snapshot.BooleanNode
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            com.google.firebase.database.snapshot.Node r1 = com.google.firebase.database.snapshot.PriorityUtilities.NullPriority()
            r0.<init>(r3, r1)
            com.google.firebase.database.Query r3 = r2.endAt(r0, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.endAt(boolean, java.lang.String):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.Query endAt(com.google.firebase.database.snapshot.Node r4, java.lang.String r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.Validation.validateNullableKey(r5)
            boolean r0 = r4.isLeafNode()
            if (r0 != 0) goto L1d
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L15
            goto L1d
        L15:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Can only use simple values for endAt()"
            r4.<init>(r5)
            throw r4
        L1d:
            if (r5 == 0) goto L24
            com.google.firebase.database.snapshot.ChildKey r5 = com.google.firebase.database.snapshot.ChildKey.fromString(r5)
            goto L25
        L24:
            r5 = 0
        L25:
            com.google.firebase.database.core.view.QueryParams r0 = r3.params
            boolean r0 = r0.hasEnd()
            if (r0 != 0) goto L4c
            com.google.firebase.database.core.view.QueryParams r0 = r3.params
            com.google.firebase.database.core.view.QueryParams r4 = r0.endAt(r4, r5)
            r3.validateLimit(r4)
            r3.validateQueryEndpoints(r4)
            boolean r5 = r4.isValid()
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r5)
            com.google.firebase.database.Query r5 = new com.google.firebase.database.Query
            com.google.firebase.database.core.Repo r0 = r3.repo
            com.google.firebase.database.core.Path r1 = r3.path
            boolean r2 = r3.orderByCalled
            r5.<init>(r0, r1, r4, r2)
            return r5
        L4c:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Can't call endAt() or equalTo() multiple times"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.endAt(com.google.firebase.database.snapshot.Node, java.lang.String):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query equalTo(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.validateEqualToCall()
            com.google.firebase.database.Query r0 = r1.startAt(r2)
            com.google.firebase.database.Query r2 = r0.endAt(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.equalTo(java.lang.String):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query equalTo(double r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.validateEqualToCall()
            com.google.firebase.database.Query r0 = r1.startAt(r2)
            com.google.firebase.database.Query r2 = r0.endAt(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.equalTo(double):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query equalTo(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.validateEqualToCall()
            com.google.firebase.database.Query r0 = r1.startAt(r2)
            com.google.firebase.database.Query r2 = r0.endAt(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.equalTo(boolean):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query equalTo(java.lang.String r2, java.lang.String r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.validateEqualToCall()
            com.google.firebase.database.Query r0 = r1.startAt(r2, r3)
            com.google.firebase.database.Query r2 = r0.endAt(r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.equalTo(java.lang.String, java.lang.String):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query equalTo(double r2, java.lang.String r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.validateEqualToCall()
            com.google.firebase.database.Query r0 = r1.startAt(r2, r4)
            com.google.firebase.database.Query r2 = r0.endAt(r2, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.equalTo(double, java.lang.String):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query equalTo(boolean r2, java.lang.String r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.validateEqualToCall()
            com.google.firebase.database.Query r0 = r1.startAt(r2, r3)
            com.google.firebase.database.Query r2 = r0.endAt(r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.equalTo(boolean, java.lang.String):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query limitToFirst(int r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r5 <= 0) goto L29
            com.google.firebase.database.core.view.QueryParams r0 = r4.params
            boolean r0 = r0.hasLimit()
            if (r0 != 0) goto L21
            com.google.firebase.database.Query r0 = new com.google.firebase.database.Query
            com.google.firebase.database.core.Repo r1 = r4.repo
            com.google.firebase.database.core.Path r2 = r4.path
            com.google.firebase.database.core.view.QueryParams r3 = r4.params
            com.google.firebase.database.core.view.QueryParams r5 = r3.limitToFirst(r5)
            boolean r3 = r4.orderByCalled
            r0.<init>(r1, r2, r5, r3)
            return r0
        L21:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Can't call limitToLast on query with previously set limit!"
            r5.<init>(r0)
            throw r5
        L29:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Limit must be a positive integer!"
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.limitToFirst(int):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query limitToLast(int r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r5 <= 0) goto L29
            com.google.firebase.database.core.view.QueryParams r0 = r4.params
            boolean r0 = r0.hasLimit()
            if (r0 != 0) goto L21
            com.google.firebase.database.Query r0 = new com.google.firebase.database.Query
            com.google.firebase.database.core.Repo r1 = r4.repo
            com.google.firebase.database.core.Path r2 = r4.path
            com.google.firebase.database.core.view.QueryParams r3 = r4.params
            com.google.firebase.database.core.view.QueryParams r5 = r3.limitToLast(r5)
            boolean r3 = r4.orderByCalled
            r0.<init>(r1, r2, r5, r3)
            return r0
        L21:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Can't call limitToLast on query with previously set limit!"
            r5.<init>(r0)
            throw r5
        L29:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Limit must be a positive integer!"
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.limitToLast(int):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query orderByChild(java.lang.String r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r5 == 0) goto Lb3
            java.lang.String r0 = "$key"
            boolean r0 = r5.equals(r0)
            java.lang.String r1 = "Can't use '"
            if (r0 != 0) goto L9a
            java.lang.String r0 = ".key"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L9a
            java.lang.String r0 = "$priority"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L81
            java.lang.String r0 = ".priority"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L81
            java.lang.String r0 = "$value"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L68
            java.lang.String r0 = ".value"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L68
            com.google.firebase.database.core.utilities.Validation.validatePathString(r5)
            r4.validateNoOrderByCall()
            com.google.firebase.database.core.Path r0 = new com.google.firebase.database.core.Path
            r0.<init>(r5)
            int r5 = r0.size()
            if (r5 == 0) goto L60
            com.google.firebase.database.snapshot.PathIndex r5 = new com.google.firebase.database.snapshot.PathIndex
            r5.<init>(r0)
            com.google.firebase.database.Query r0 = new com.google.firebase.database.Query
            com.google.firebase.database.core.Repo r1 = r4.repo
            com.google.firebase.database.core.Path r2 = r4.path
            com.google.firebase.database.core.view.QueryParams r3 = r4.params
            com.google.firebase.database.core.view.QueryParams r5 = r3.orderBy(r5)
            r3 = 1
            r0.<init>(r1, r2, r5, r3)
            return r0
        L60:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Can't use empty path, use orderByValue() instead!"
            r5.<init>(r0)
            throw r5
        L68:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            java.lang.StringBuilder r5 = r2.append(r5)
            java.lang.String r1 = "' as path, please use orderByValue() instead!"
            java.lang.StringBuilder r5 = r5.append(r1)
            java.lang.String r5 = r5.toString()
            r0.<init>(r5)
            throw r0
        L81:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            java.lang.StringBuilder r5 = r2.append(r5)
            java.lang.String r1 = "' as path, please use orderByPriority() instead!"
            java.lang.StringBuilder r5 = r5.append(r1)
            java.lang.String r5 = r5.toString()
            r0.<init>(r5)
            throw r0
        L9a:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            java.lang.StringBuilder r5 = r2.append(r5)
            java.lang.String r1 = "' as path, please use orderByKey() instead!"
            java.lang.StringBuilder r5 = r5.append(r1)
            java.lang.String r5 = r5.toString()
            r0.<init>(r5)
            throw r0
        Lb3:
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.String r0 = "Key can't be null"
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.orderByChild(java.lang.String):com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query orderByPriority() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5.validateNoOrderByCall()
            com.google.firebase.database.core.view.QueryParams r0 = r5.params
            com.google.firebase.database.snapshot.PriorityIndex r1 = com.google.firebase.database.snapshot.PriorityIndex.getInstance()
            com.google.firebase.database.core.view.QueryParams r0 = r0.orderBy(r1)
            r5.validateQueryEndpoints(r0)
            com.google.firebase.database.Query r1 = new com.google.firebase.database.Query
            com.google.firebase.database.core.Repo r2 = r5.repo
            com.google.firebase.database.core.Path r3 = r5.path
            r4 = 1
            r1.<init>(r2, r3, r0, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.orderByPriority():com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query orderByKey() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5.validateNoOrderByCall()
            com.google.firebase.database.core.view.QueryParams r0 = r5.params
            com.google.firebase.database.snapshot.KeyIndex r1 = com.google.firebase.database.snapshot.KeyIndex.getInstance()
            com.google.firebase.database.core.view.QueryParams r0 = r0.orderBy(r1)
            r5.validateQueryEndpoints(r0)
            com.google.firebase.database.Query r1 = new com.google.firebase.database.Query
            com.google.firebase.database.core.Repo r2 = r5.repo
            com.google.firebase.database.core.Path r3 = r5.path
            r4 = 1
            r1.<init>(r2, r3, r0, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.orderByKey():com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.Query orderByValue() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5.validateNoOrderByCall()
            com.google.firebase.database.Query r0 = new com.google.firebase.database.Query
            com.google.firebase.database.core.Repo r1 = r5.repo
            com.google.firebase.database.core.Path r2 = r5.path
            com.google.firebase.database.core.view.QueryParams r3 = r5.params
            com.google.firebase.database.snapshot.ValueIndex r4 = com.google.firebase.database.snapshot.ValueIndex.getInstance()
            com.google.firebase.database.core.view.QueryParams r3 = r3.orderBy(r4)
            r4 = 1
            r0.<init>(r1, r2, r3, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.orderByValue():com.google.firebase.database.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.DatabaseReference getRef() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.DatabaseReference r0 = new com.google.firebase.database.DatabaseReference
            com.google.firebase.database.core.Repo r1 = r3.repo
            com.google.firebase.database.core.Path r2 = r3.getPath()
            r0.<init>(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.getRef():com.google.firebase.database.DatabaseReference");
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
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Path r0 = r1.path
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.getPath():com.google.firebase.database.core.Path");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.Repo getRepo() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Repo r0 = r1.repo
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.getRepo():com.google.firebase.database.core.Repo");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.view.QuerySpec getSpec() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.QuerySpec r0 = new com.google.firebase.database.core.view.QuerySpec
            com.google.firebase.database.core.Path r1 = r3.path
            com.google.firebase.database.core.view.QueryParams r2 = r3.params
            r0.<init>(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.Query.getSpec():com.google.firebase.database.core.view.QuerySpec");
    }
}
