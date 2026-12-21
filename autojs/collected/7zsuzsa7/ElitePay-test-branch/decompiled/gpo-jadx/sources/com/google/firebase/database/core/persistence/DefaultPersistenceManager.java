package com.google.firebase.database.core.persistence;

import com.google.firebase.database.logging.LogWrapper;

/* JADX INFO: loaded from: classes.dex */
public class DefaultPersistenceManager implements PersistenceManager {
    private final CachePolicy cachePolicy;
    private final LogWrapper logger;
    private long serverCacheUpdatesSinceLastPruneCheck;
    private final PersistenceStorageEngine storageLayer;
    private final TrackedQueryManager trackedQueryManager;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public DefaultPersistenceManager(com.google.firebase.database.core.Context r2, com.google.firebase.database.core.persistence.PersistenceStorageEngine r3, com.google.firebase.database.core.persistence.CachePolicy r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.DefaultClock r0 = new com.google.firebase.database.core.utilities.DefaultClock
            r0.<init>()
            r1.<init>(r2, r3, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.DefaultPersistenceManager.<init>(com.google.firebase.database.core.Context, com.google.firebase.database.core.persistence.PersistenceStorageEngine, com.google.firebase.database.core.persistence.CachePolicy):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public DefaultPersistenceManager(com.google.firebase.database.core.Context r3, com.google.firebase.database.core.persistence.PersistenceStorageEngine r4, com.google.firebase.database.core.persistence.CachePolicy r5, com.google.firebase.database.core.utilities.Clock r6) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            r0 = 0
            r2.serverCacheUpdatesSinceLastPruneCheck = r0
            r2.storageLayer = r4
            java.lang.String r0 = "Persistence"
            com.google.firebase.database.logging.LogWrapper r3 = r3.getLogger(r0)
            r2.logger = r3
            com.google.firebase.database.core.persistence.TrackedQueryManager r0 = new com.google.firebase.database.core.persistence.TrackedQueryManager
            r0.<init>(r4, r3, r6)
            r2.trackedQueryManager = r0
            r2.cachePolicy = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.DefaultPersistenceManager.<init>(com.google.firebase.database.core.Context, com.google.firebase.database.core.persistence.PersistenceStorageEngine, com.google.firebase.database.core.persistence.CachePolicy, com.google.firebase.database.core.utilities.Clock):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    public void saveUserOverwrite(com.google.firebase.database.core.Path r2, com.google.firebase.database.snapshot.Node r3, long r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.persistence.PersistenceStorageEngine r0 = r1.storageLayer
            r0.saveUserOverwrite(r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.DefaultPersistenceManager.saveUserOverwrite(com.google.firebase.database.core.Path, com.google.firebase.database.snapshot.Node, long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    public void saveUserMerge(com.google.firebase.database.core.Path r2, com.google.firebase.database.core.CompoundWrite r3, long r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.persistence.PersistenceStorageEngine r0 = r1.storageLayer
            r0.saveUserMerge(r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.DefaultPersistenceManager.saveUserMerge(com.google.firebase.database.core.Path, com.google.firebase.database.core.CompoundWrite, long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    public void removeUserWrite(long r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.persistence.PersistenceStorageEngine r0 = r1.storageLayer
            r0.removeUserWrite(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.DefaultPersistenceManager.removeUserWrite(long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    public void removeAllUserWrites() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.persistence.PersistenceStorageEngine r0 = r1.storageLayer
            r0.removeAllUserWrites()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.DefaultPersistenceManager.removeAllUserWrites():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    public void applyUserWriteToServerCache(com.google.firebase.database.core.Path r2, com.google.firebase.database.snapshot.Node r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.persistence.TrackedQueryManager r0 = r1.trackedQueryManager
            boolean r0 = r0.hasActiveDefaultQuery(r2)
            if (r0 != 0) goto L17
            com.google.firebase.database.core.persistence.PersistenceStorageEngine r0 = r1.storageLayer
            r0.overwriteServerCache(r2, r3)
            com.google.firebase.database.core.persistence.TrackedQueryManager r3 = r1.trackedQueryManager
            r3.ensureCompleteTrackedQuery(r2)
        L17:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.DefaultPersistenceManager.applyUserWriteToServerCache(com.google.firebase.database.core.Path, com.google.firebase.database.snapshot.Node):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    public void applyUserWriteToServerCache(com.google.firebase.database.core.Path r3, com.google.firebase.database.core.CompoundWrite r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Iterator r4 = r4.iterator()
        L9:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L29
            java.lang.Object r0 = r4.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            com.google.firebase.database.core.Path r1 = (com.google.firebase.database.core.Path) r1
            com.google.firebase.database.core.Path r1 = r3.child(r1)
            java.lang.Object r0 = r0.getValue()
            com.google.firebase.database.snapshot.Node r0 = (com.google.firebase.database.snapshot.Node) r0
            r2.applyUserWriteToServerCache(r1, r0)
            goto L9
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.DefaultPersistenceManager.applyUserWriteToServerCache(com.google.firebase.database.core.Path, com.google.firebase.database.core.CompoundWrite):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    public java.util.List<com.google.firebase.database.core.UserWriteRecord> loadUserWrites() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.persistence.PersistenceStorageEngine r0 = r1.storageLayer
            java.util.List r0 = r0.loadUserWrites()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.DefaultPersistenceManager.loadUserWrites():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    public com.google.firebase.database.core.view.CacheNode serverCache(com.google.firebase.database.core.view.QuerySpec r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.persistence.TrackedQueryManager r0 = r7.trackedQueryManager
            boolean r0 = r0.isQueryComplete(r8)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L2d
            com.google.firebase.database.core.persistence.TrackedQueryManager r0 = r7.trackedQueryManager
            com.google.firebase.database.core.persistence.TrackedQuery r0 = r0.findTrackedQuery(r8)
            boolean r3 = r8.loadsAllData()
            if (r3 != 0) goto L2a
            if (r0 == 0) goto L2a
            boolean r3 = r0.complete
            if (r3 == 0) goto L2a
            com.google.firebase.database.core.persistence.PersistenceStorageEngine r3 = r7.storageLayer
            long r4 = r0.id
            java.util.Set r0 = r3.loadTrackedQueryKeys(r4)
            goto L2b
        L2a:
            r0 = 0
        L2b:
            r3 = r1
            goto L38
        L2d:
            com.google.firebase.database.core.persistence.TrackedQueryManager r0 = r7.trackedQueryManager
            com.google.firebase.database.core.Path r3 = r8.getPath()
            java.util.Set r0 = r0.getKnownCompleteChildren(r3)
            r3 = r2
        L38:
            com.google.firebase.database.core.persistence.PersistenceStorageEngine r4 = r7.storageLayer
            com.google.firebase.database.core.Path r5 = r8.getPath()
            com.google.firebase.database.snapshot.Node r4 = r4.serverCache(r5)
            if (r0 == 0) goto L6f
            com.google.firebase.database.snapshot.EmptyNode r2 = com.google.firebase.database.snapshot.EmptyNode.Empty()
            java.util.Iterator r0 = r0.iterator()
        L4c:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L61
            java.lang.Object r5 = r0.next()
            com.google.firebase.database.snapshot.ChildKey r5 = (com.google.firebase.database.snapshot.ChildKey) r5
            com.google.firebase.database.snapshot.Node r6 = r4.getImmediateChild(r5)
            com.google.firebase.database.snapshot.Node r2 = r2.updateImmediateChild(r5, r6)
            goto L4c
        L61:
            com.google.firebase.database.core.view.CacheNode r0 = new com.google.firebase.database.core.view.CacheNode
            com.google.firebase.database.snapshot.Index r8 = r8.getIndex()
            com.google.firebase.database.snapshot.IndexedNode r8 = com.google.firebase.database.snapshot.IndexedNode.from(r2, r8)
            r0.<init>(r8, r3, r1)
            return r0
        L6f:
            com.google.firebase.database.core.view.CacheNode r0 = new com.google.firebase.database.core.view.CacheNode
            com.google.firebase.database.snapshot.Index r8 = r8.getIndex()
            com.google.firebase.database.snapshot.IndexedNode r8 = com.google.firebase.database.snapshot.IndexedNode.from(r4, r8)
            r0.<init>(r8, r3, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.DefaultPersistenceManager.serverCache(com.google.firebase.database.core.view.QuerySpec):com.google.firebase.database.core.view.CacheNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    public void updateServerCache(com.google.firebase.database.core.view.QuerySpec r3, com.google.firebase.database.snapshot.Node r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.loadsAllData()
            if (r0 == 0) goto L15
            com.google.firebase.database.core.persistence.PersistenceStorageEngine r0 = r2.storageLayer
            com.google.firebase.database.core.Path r1 = r3.getPath()
            r0.overwriteServerCache(r1, r4)
            goto L1e
        L15:
            com.google.firebase.database.core.persistence.PersistenceStorageEngine r0 = r2.storageLayer
            com.google.firebase.database.core.Path r1 = r3.getPath()
            r0.mergeIntoServerCache(r1, r4)
        L1e:
            r2.setQueryComplete(r3)
            r2.doPruneCheckAfterServerUpdate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.DefaultPersistenceManager.updateServerCache(com.google.firebase.database.core.view.QuerySpec, com.google.firebase.database.snapshot.Node):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    public void updateServerCache(com.google.firebase.database.core.Path r2, com.google.firebase.database.core.CompoundWrite r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.persistence.PersistenceStorageEngine r0 = r1.storageLayer
            r0.mergeIntoServerCache(r2, r3)
            r1.doPruneCheckAfterServerUpdate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.DefaultPersistenceManager.updateServerCache(com.google.firebase.database.core.Path, com.google.firebase.database.core.CompoundWrite):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    public void setQueryActive(com.google.firebase.database.core.view.QuerySpec r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.persistence.TrackedQueryManager r0 = r1.trackedQueryManager
            r0.setQueryActive(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.DefaultPersistenceManager.setQueryActive(com.google.firebase.database.core.view.QuerySpec):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    public void setQueryInactive(com.google.firebase.database.core.view.QuerySpec r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.persistence.TrackedQueryManager r0 = r1.trackedQueryManager
            r0.setQueryInactive(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.DefaultPersistenceManager.setQueryInactive(com.google.firebase.database.core.view.QuerySpec):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    public void setQueryComplete(com.google.firebase.database.core.view.QuerySpec r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.loadsAllData()
            if (r0 == 0) goto L15
            com.google.firebase.database.core.persistence.TrackedQueryManager r0 = r1.trackedQueryManager
            com.google.firebase.database.core.Path r2 = r2.getPath()
            r0.setQueriesComplete(r2)
            goto L1a
        L15:
            com.google.firebase.database.core.persistence.TrackedQueryManager r0 = r1.trackedQueryManager
            r0.setQueryCompleteIfExists(r2)
        L1a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.DefaultPersistenceManager.setQueryComplete(com.google.firebase.database.core.view.QuerySpec):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    public void setTrackedQueryKeys(com.google.firebase.database.core.view.QuerySpec r4, java.util.Set<com.google.firebase.database.snapshot.ChildKey> r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.loadsAllData()
            r1 = 1
            r0 = r0 ^ r1
            java.lang.String r2 = "We should only track keys for filtered queries."
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r0, r2)
            com.google.firebase.database.core.persistence.TrackedQueryManager r0 = r3.trackedQueryManager
            com.google.firebase.database.core.persistence.TrackedQuery r4 = r0.findTrackedQuery(r4)
            if (r4 == 0) goto L1d
            boolean r0 = r4.active
            if (r0 == 0) goto L1d
            goto L1e
        L1d:
            r1 = 0
        L1e:
            java.lang.String r0 = "We only expect tracked keys for currently-active queries."
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r1, r0)
            com.google.firebase.database.core.persistence.PersistenceStorageEngine r0 = r3.storageLayer
            long r1 = r4.id
            r0.saveTrackedQueryKeys(r1, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.DefaultPersistenceManager.setTrackedQueryKeys(com.google.firebase.database.core.view.QuerySpec, java.util.Set):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    public void updateTrackedQueryKeys(com.google.firebase.database.core.view.QuerySpec r4, java.util.Set<com.google.firebase.database.snapshot.ChildKey> r5, java.util.Set<com.google.firebase.database.snapshot.ChildKey> r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.loadsAllData()
            r1 = 1
            r0 = r0 ^ r1
            java.lang.String r2 = "We should only track keys for filtered queries."
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r0, r2)
            com.google.firebase.database.core.persistence.TrackedQueryManager r0 = r3.trackedQueryManager
            com.google.firebase.database.core.persistence.TrackedQuery r4 = r0.findTrackedQuery(r4)
            if (r4 == 0) goto L1d
            boolean r0 = r4.active
            if (r0 == 0) goto L1d
            goto L1e
        L1d:
            r1 = 0
        L1e:
            java.lang.String r0 = "We only expect tracked keys for currently-active queries."
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r1, r0)
            com.google.firebase.database.core.persistence.PersistenceStorageEngine r0 = r3.storageLayer
            long r1 = r4.id
            r0.updateTrackedQueryKeys(r1, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.DefaultPersistenceManager.updateTrackedQueryKeys(com.google.firebase.database.core.view.QuerySpec, java.util.Set, java.util.Set):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    public <T> T runInTransaction(java.util.concurrent.Callable<T> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.persistence.PersistenceStorageEngine r0 = r2.storageLayer
            r0.beginTransaction()
            java.lang.Object r3 = r3.call()     // Catch: java.lang.Throwable -> L19
            com.google.firebase.database.core.persistence.PersistenceStorageEngine r0 = r2.storageLayer     // Catch: java.lang.Throwable -> L19
            r0.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L19
            com.google.firebase.database.core.persistence.PersistenceStorageEngine r0 = r2.storageLayer
            r0.endTransaction()
            return r3
        L19:
            r3 = move-exception
            com.google.firebase.database.logging.LogWrapper r0 = r2.logger     // Catch: java.lang.Throwable -> L27
            java.lang.String r1 = "Caught Throwable."
            r0.error(r1, r3)     // Catch: java.lang.Throwable -> L27
            java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L27
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L27
            throw r0     // Catch: java.lang.Throwable -> L27
        L27:
            r3 = move-exception
            com.google.firebase.database.core.persistence.PersistenceStorageEngine r0 = r2.storageLayer
            r0.endTransaction()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.DefaultPersistenceManager.runInTransaction(java.util.concurrent.Callable):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void doPruneCheckAfterServerUpdate() {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = r7.serverCacheUpdatesSinceLastPruneCheck
            r2 = 1
            long r0 = r0 + r2
            r7.serverCacheUpdatesSinceLastPruneCheck = r0
            com.google.firebase.database.core.persistence.CachePolicy r2 = r7.cachePolicy
            boolean r0 = r2.shouldCheckCacheSize(r0)
            if (r0 == 0) goto L9d
            com.google.firebase.database.logging.LogWrapper r0 = r7.logger
            boolean r0 = r0.logsDebug()
            r1 = 0
            if (r0 == 0) goto L26
            com.google.firebase.database.logging.LogWrapper r0 = r7.logger
            java.lang.String r2 = "Reached prune check threshold."
            java.lang.Object[] r3 = new java.lang.Object[r1]
            r0.debug(r2, r3)
        L26:
            r2 = 0
            r7.serverCacheUpdatesSinceLastPruneCheck = r2
            com.google.firebase.database.core.persistence.PersistenceStorageEngine r0 = r7.storageLayer
            long r2 = r0.serverCacheEstimatedSizeInBytes()
            com.google.firebase.database.logging.LogWrapper r0 = r7.logger
            boolean r0 = r0.logsDebug()
            if (r0 == 0) goto L4e
            com.google.firebase.database.logging.LogWrapper r0 = r7.logger
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Cache size: "
            r4.<init>(r5)
            java.lang.StringBuilder r4 = r4.append(r2)
            java.lang.String r4 = r4.toString()
            java.lang.Object[] r5 = new java.lang.Object[r1]
            r0.debug(r4, r5)
        L4e:
            r0 = 1
        L4f:
            if (r0 == 0) goto L9d
            com.google.firebase.database.core.persistence.CachePolicy r4 = r7.cachePolicy
            com.google.firebase.database.core.persistence.TrackedQueryManager r5 = r7.trackedQueryManager
            long r5 = r5.countOfPrunableQueries()
            boolean r2 = r4.shouldPrune(r2, r5)
            if (r2 == 0) goto L9d
            com.google.firebase.database.core.persistence.TrackedQueryManager r2 = r7.trackedQueryManager
            com.google.firebase.database.core.persistence.CachePolicy r3 = r7.cachePolicy
            com.google.firebase.database.core.persistence.PruneForest r2 = r2.pruneOldQueries(r3)
            boolean r3 = r2.prunesAnything()
            if (r3 == 0) goto L77
            com.google.firebase.database.core.persistence.PersistenceStorageEngine r3 = r7.storageLayer
            com.google.firebase.database.core.Path r4 = com.google.firebase.database.core.Path.getEmptyPath()
            r3.pruneCache(r4, r2)
            goto L78
        L77:
            r0 = r1
        L78:
            com.google.firebase.database.core.persistence.PersistenceStorageEngine r2 = r7.storageLayer
            long r2 = r2.serverCacheEstimatedSizeInBytes()
            com.google.firebase.database.logging.LogWrapper r4 = r7.logger
            boolean r4 = r4.logsDebug()
            if (r4 == 0) goto L4f
            com.google.firebase.database.logging.LogWrapper r4 = r7.logger
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Cache size after prune: "
            r5.<init>(r6)
            java.lang.StringBuilder r5 = r5.append(r2)
            java.lang.String r5 = r5.toString()
            java.lang.Object[] r6 = new java.lang.Object[r1]
            r4.debug(r5, r6)
            goto L4f
        L9d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.DefaultPersistenceManager.doPruneCheckAfterServerUpdate():void");
    }
}
