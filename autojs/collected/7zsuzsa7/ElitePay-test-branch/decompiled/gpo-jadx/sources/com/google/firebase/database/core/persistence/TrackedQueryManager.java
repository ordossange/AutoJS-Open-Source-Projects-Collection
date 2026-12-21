package com.google.firebase.database.core.persistence;

import com.google.firebase.database.core.utilities.Clock;
import com.google.firebase.database.core.utilities.ImmutableTree;
import com.google.firebase.database.core.utilities.Predicate;
import com.google.firebase.database.core.view.QueryParams;
import com.google.firebase.database.logging.LogWrapper;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class TrackedQueryManager {
    private static final Predicate<Map<QueryParams, TrackedQuery>> HAS_ACTIVE_DEFAULT_PREDICATE;
    private static final Predicate<Map<QueryParams, TrackedQuery>> HAS_DEFAULT_COMPLETE_PREDICATE;
    private static final Predicate<TrackedQuery> IS_QUERY_PRUNABLE_PREDICATE;
    private static final Predicate<TrackedQuery> IS_QUERY_UNPRUNABLE_PREDICATE;
    private final Clock clock;
    private long currentQueryId;
    private final LogWrapper logger;
    private final PersistenceStorageEngine storageLayer;
    private ImmutableTree<Map<QueryParams, TrackedQuery>> trackedQueryTree;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.core.utilities.Predicate access$000() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.Predicate<com.google.firebase.database.core.persistence.TrackedQuery> r0 = com.google.firebase.database.core.persistence.TrackedQueryManager.IS_QUERY_PRUNABLE_PREDICATE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQueryManager.access$000():com.google.firebase.database.core.utilities.Predicate");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$100(com.google.firebase.database.core.persistence.TrackedQueryManager r1, com.google.firebase.database.core.persistence.TrackedQuery r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.saveTrackedQuery(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQueryManager.access$100(com.google.firebase.database.core.persistence.TrackedQueryManager, com.google.firebase.database.core.persistence.TrackedQuery):void");
    }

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
            com.google.firebase.database.core.persistence.TrackedQueryManager$1 r0 = new com.google.firebase.database.core.persistence.TrackedQueryManager$1
            r0.<init>()
            com.google.firebase.database.core.persistence.TrackedQueryManager.HAS_DEFAULT_COMPLETE_PREDICATE = r0
            com.google.firebase.database.core.persistence.TrackedQueryManager$2 r0 = new com.google.firebase.database.core.persistence.TrackedQueryManager$2
            r0.<init>()
            com.google.firebase.database.core.persistence.TrackedQueryManager.HAS_ACTIVE_DEFAULT_PREDICATE = r0
            com.google.firebase.database.core.persistence.TrackedQueryManager$3 r0 = new com.google.firebase.database.core.persistence.TrackedQueryManager$3
            r0.<init>()
            com.google.firebase.database.core.persistence.TrackedQueryManager.IS_QUERY_PRUNABLE_PREDICATE = r0
            com.google.firebase.database.core.persistence.TrackedQueryManager$4 r0 = new com.google.firebase.database.core.persistence.TrackedQueryManager$4
            r0.<init>()
            com.google.firebase.database.core.persistence.TrackedQueryManager.IS_QUERY_UNPRUNABLE_PREDICATE = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQueryManager.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void assertValidTrackedQuery(com.google.firebase.database.core.view.QuerySpec r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.loadsAllData()
            if (r0 == 0) goto L14
            boolean r1 = r1.isDefault()
            if (r1 == 0) goto L12
            goto L14
        L12:
            r1 = 0
            goto L15
        L14:
            r1 = 1
        L15:
            java.lang.String r0 = "Can't have tracked non-default query that loads all data"
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQueryManager.assertValidTrackedQuery(com.google.firebase.database.core.view.QuerySpec):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.firebase.database.core.view.QuerySpec normalizeQuery(com.google.firebase.database.core.view.QuerySpec r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.loadsAllData()
            if (r0 == 0) goto L13
            com.google.firebase.database.core.Path r1 = r1.getPath()
            com.google.firebase.database.core.view.QuerySpec r1 = com.google.firebase.database.core.view.QuerySpec.defaultQueryAtPath(r1)
        L13:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQueryManager.normalizeQuery(com.google.firebase.database.core.view.QuerySpec):com.google.firebase.database.core.view.QuerySpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public TrackedQueryManager(com.google.firebase.database.core.persistence.PersistenceStorageEngine r5, com.google.firebase.database.logging.LogWrapper r6, com.google.firebase.database.core.utilities.Clock r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.<init>()
            r0 = 0
            r4.currentQueryId = r0
            r4.storageLayer = r5
            r4.logger = r6
            r4.clock = r7
            com.google.firebase.database.core.utilities.ImmutableTree r6 = new com.google.firebase.database.core.utilities.ImmutableTree
            r7 = 0
            r6.<init>(r7)
            r4.trackedQueryTree = r6
            r4.resetPreviouslyActiveTrackedQueries()
            java.util.List r5 = r5.loadTrackedQueries()
            java.util.Iterator r5 = r5.iterator()
        L25:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L42
            java.lang.Object r6 = r5.next()
            com.google.firebase.database.core.persistence.TrackedQuery r6 = (com.google.firebase.database.core.persistence.TrackedQuery) r6
            long r0 = r6.id
            r2 = 1
            long r0 = r0 + r2
            long r2 = r4.currentQueryId
            long r0 = java.lang.Math.max(r0, r2)
            r4.currentQueryId = r0
            r4.cacheTrackedQuery(r6)
            goto L25
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQueryManager.<init>(com.google.firebase.database.core.persistence.PersistenceStorageEngine, com.google.firebase.database.logging.LogWrapper, com.google.firebase.database.core.utilities.Clock):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void resetPreviouslyActiveTrackedQueries() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.persistence.PersistenceStorageEngine r0 = r3.storageLayer     // Catch: java.lang.Throwable -> L20
            r0.beginTransaction()     // Catch: java.lang.Throwable -> L20
            com.google.firebase.database.core.persistence.PersistenceStorageEngine r0 = r3.storageLayer     // Catch: java.lang.Throwable -> L20
            com.google.firebase.database.core.utilities.Clock r1 = r3.clock     // Catch: java.lang.Throwable -> L20
            long r1 = r1.millis()     // Catch: java.lang.Throwable -> L20
            r0.resetPreviouslyActiveTrackedQueries(r1)     // Catch: java.lang.Throwable -> L20
            com.google.firebase.database.core.persistence.PersistenceStorageEngine r0 = r3.storageLayer     // Catch: java.lang.Throwable -> L20
            r0.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L20
            com.google.firebase.database.core.persistence.PersistenceStorageEngine r0 = r3.storageLayer
            r0.endTransaction()
            return
        L20:
            r0 = move-exception
            com.google.firebase.database.core.persistence.PersistenceStorageEngine r1 = r3.storageLayer
            r1.endTransaction()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQueryManager.resetPreviouslyActiveTrackedQueries():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.persistence.TrackedQuery findTrackedQuery(com.google.firebase.database.core.view.QuerySpec r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.QuerySpec r3 = normalizeQuery(r3)
            com.google.firebase.database.core.utilities.ImmutableTree<java.util.Map<com.google.firebase.database.core.view.QueryParams, com.google.firebase.database.core.persistence.TrackedQuery>> r0 = r2.trackedQueryTree
            com.google.firebase.database.core.Path r1 = r3.getPath()
            java.lang.Object r0 = r0.get(r1)
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto L22
            com.google.firebase.database.core.view.QueryParams r3 = r3.getParams()
            java.lang.Object r3 = r0.get(r3)
            com.google.firebase.database.core.persistence.TrackedQuery r3 = (com.google.firebase.database.core.persistence.TrackedQuery) r3
            goto L23
        L22:
            r3 = 0
        L23:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQueryManager.findTrackedQuery(com.google.firebase.database.core.view.QuerySpec):com.google.firebase.database.core.persistence.TrackedQuery");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void removeTrackedQuery(com.google.firebase.database.core.view.QuerySpec r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.QuerySpec r5 = normalizeQuery(r5)
            com.google.firebase.database.core.persistence.TrackedQuery r0 = r4.findTrackedQuery(r5)
            if (r0 == 0) goto L11
            r1 = 1
            goto L12
        L11:
            r1 = 0
        L12:
            java.lang.String r2 = "Query must exist to be removed."
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r1, r2)
            com.google.firebase.database.core.persistence.PersistenceStorageEngine r1 = r4.storageLayer
            long r2 = r0.id
            r1.deleteTrackedQuery(r2)
            com.google.firebase.database.core.utilities.ImmutableTree<java.util.Map<com.google.firebase.database.core.view.QueryParams, com.google.firebase.database.core.persistence.TrackedQuery>> r0 = r4.trackedQueryTree
            com.google.firebase.database.core.Path r1 = r5.getPath()
            java.lang.Object r0 = r0.get(r1)
            java.util.Map r0 = (java.util.Map) r0
            com.google.firebase.database.core.view.QueryParams r1 = r5.getParams()
            r0.remove(r1)
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L43
            com.google.firebase.database.core.utilities.ImmutableTree<java.util.Map<com.google.firebase.database.core.view.QueryParams, com.google.firebase.database.core.persistence.TrackedQuery>> r0 = r4.trackedQueryTree
            com.google.firebase.database.core.Path r5 = r5.getPath()
            com.google.firebase.database.core.utilities.ImmutableTree r5 = r0.remove(r5)
            r4.trackedQueryTree = r5
        L43:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQueryManager.removeTrackedQuery(com.google.firebase.database.core.view.QuerySpec):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setQueryActive(com.google.firebase.database.core.view.QuerySpec r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r1.setQueryActiveFlag(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQueryManager.setQueryActive(com.google.firebase.database.core.view.QuerySpec):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setQueryInactive(com.google.firebase.database.core.view.QuerySpec r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.setQueryActiveFlag(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQueryManager.setQueryInactive(com.google.firebase.database.core.view.QuerySpec):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setQueryActiveFlag(com.google.firebase.database.core.view.QuerySpec r9, boolean r10) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.QuerySpec r3 = normalizeQuery(r9)
            com.google.firebase.database.core.persistence.TrackedQuery r9 = r8.findTrackedQuery(r3)
            com.google.firebase.database.core.utilities.Clock r0 = r8.clock
            long r4 = r0.millis()
            if (r9 == 0) goto L1e
            com.google.firebase.database.core.persistence.TrackedQuery r9 = r9.updateLastUse(r4)
            com.google.firebase.database.core.persistence.TrackedQuery r9 = r9.setActiveState(r10)
            goto L32
        L1e:
            java.lang.String r9 = "If we're setting the query to inactive, we should already be tracking it!"
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r10, r9)
            com.google.firebase.database.core.persistence.TrackedQuery r9 = new com.google.firebase.database.core.persistence.TrackedQuery
            long r1 = r8.currentQueryId
            r6 = 1
            long r6 = r6 + r1
            r8.currentQueryId = r6
            r6 = 0
            r0 = r9
            r7 = r10
            r0.<init>(r1, r3, r4, r6, r7)
        L32:
            r8.saveTrackedQuery(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQueryManager.setQueryActiveFlag(com.google.firebase.database.core.view.QuerySpec, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setQueryCompleteIfExists(com.google.firebase.database.core.view.QuerySpec r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.QuerySpec r2 = normalizeQuery(r2)
            com.google.firebase.database.core.persistence.TrackedQuery r2 = r1.findTrackedQuery(r2)
            if (r2 == 0) goto L1a
            boolean r0 = r2.complete
            if (r0 != 0) goto L1a
            com.google.firebase.database.core.persistence.TrackedQuery r2 = r2.setComplete()
            r1.saveTrackedQuery(r2)
        L1a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQueryManager.setQueryCompleteIfExists(com.google.firebase.database.core.view.QuerySpec):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setQueriesComplete(com.google.firebase.database.core.Path r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.ImmutableTree<java.util.Map<com.google.firebase.database.core.view.QueryParams, com.google.firebase.database.core.persistence.TrackedQuery>> r0 = r1.trackedQueryTree
            com.google.firebase.database.core.utilities.ImmutableTree r2 = r0.subtree(r2)
            com.google.firebase.database.core.persistence.TrackedQueryManager$5 r0 = new com.google.firebase.database.core.persistence.TrackedQueryManager$5
            r0.<init>(r1)
            r2.foreach(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQueryManager.setQueriesComplete(com.google.firebase.database.core.Path):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isQueryComplete(com.google.firebase.database.core.view.QuerySpec r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Path r0 = r5.getPath()
            boolean r0 = r4.includedInDefaultCompleteQuery(r0)
            r1 = 1
            if (r0 == 0) goto L11
            return r1
        L11:
            boolean r0 = r5.loadsAllData()
            r2 = 0
            if (r0 == 0) goto L19
            return r2
        L19:
            com.google.firebase.database.core.utilities.ImmutableTree<java.util.Map<com.google.firebase.database.core.view.QueryParams, com.google.firebase.database.core.persistence.TrackedQuery>> r0 = r4.trackedQueryTree
            com.google.firebase.database.core.Path r3 = r5.getPath()
            java.lang.Object r0 = r0.get(r3)
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto L40
            com.google.firebase.database.core.view.QueryParams r3 = r5.getParams()
            boolean r3 = r0.containsKey(r3)
            if (r3 == 0) goto L40
            com.google.firebase.database.core.view.QueryParams r5 = r5.getParams()
            java.lang.Object r5 = r0.get(r5)
            com.google.firebase.database.core.persistence.TrackedQuery r5 = (com.google.firebase.database.core.persistence.TrackedQuery) r5
            boolean r5 = r5.complete
            if (r5 == 0) goto L40
            goto L41
        L40:
            r1 = r2
        L41:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQueryManager.isQueryComplete(com.google.firebase.database.core.view.QuerySpec):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.persistence.PruneForest pruneOldQueries(com.google.firebase.database.core.persistence.CachePolicy r8) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQueryManager.pruneOldQueries(com.google.firebase.database.core.persistence.CachePolicy):com.google.firebase.database.core.persistence.PruneForest");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static long calculateCountToPrune(com.google.firebase.database.core.persistence.CachePolicy r4, long r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1065353216(0x3f800000, float:1.0)
            float r1 = r4.getPercentOfQueriesToPruneAtOnce()
            float r0 = r0 - r1
            float r1 = (float) r5
            float r1 = r1 * r0
            double r0 = (double) r1
            double r0 = java.lang.Math.floor(r0)
            long r0 = (long) r0
            long r2 = r4.getMaxNumberOfQueriesToKeep()
            long r0 = java.lang.Math.min(r0, r2)
            long r5 = r5 - r0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQueryManager.calculateCountToPrune(com.google.firebase.database.core.persistence.CachePolicy, long):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.Set<com.google.firebase.database.snapshot.ChildKey> getKnownCompleteChildren(com.google.firebase.database.core.Path r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.QuerySpec r0 = com.google.firebase.database.core.view.QuerySpec.defaultQueryAtPath(r5)
            boolean r0 = r4.isQueryComplete(r0)
            r0 = r0 ^ 1
            java.lang.String r1 = "Path is fully complete."
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r0, r1)
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.util.Set r1 = r4.filteredQueryIdsAtPath(r5)
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L2c
            com.google.firebase.database.core.persistence.PersistenceStorageEngine r2 = r4.storageLayer
            java.util.Set r1 = r2.loadTrackedQueryKeys(r1)
            r0.addAll(r1)
        L2c:
            com.google.firebase.database.core.utilities.ImmutableTree<java.util.Map<com.google.firebase.database.core.view.QueryParams, com.google.firebase.database.core.persistence.TrackedQuery>> r1 = r4.trackedQueryTree
            com.google.firebase.database.core.utilities.ImmutableTree r5 = r1.subtree(r5)
            com.google.firebase.database.collection.ImmutableSortedMap r5 = r5.getChildren()
            java.util.Iterator r5 = r5.iterator()
        L3a:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L6a
            java.lang.Object r1 = r5.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            com.google.firebase.database.snapshot.ChildKey r2 = (com.google.firebase.database.snapshot.ChildKey) r2
            java.lang.Object r1 = r1.getValue()
            com.google.firebase.database.core.utilities.ImmutableTree r1 = (com.google.firebase.database.core.utilities.ImmutableTree) r1
            java.lang.Object r3 = r1.getValue()
            if (r3 == 0) goto L3a
            com.google.firebase.database.core.utilities.Predicate<java.util.Map<com.google.firebase.database.core.view.QueryParams, com.google.firebase.database.core.persistence.TrackedQuery>> r3 = com.google.firebase.database.core.persistence.TrackedQueryManager.HAS_DEFAULT_COMPLETE_PREDICATE
            java.lang.Object r1 = r1.getValue()
            java.util.Map r1 = (java.util.Map) r1
            boolean r1 = r3.evaluate(r1)
            if (r1 == 0) goto L3a
            r0.add(r2)
            goto L3a
        L6a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQueryManager.getKnownCompleteChildren(com.google.firebase.database.core.Path):java.util.Set");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void ensureCompleteTrackedQuery(com.google.firebase.database.core.Path r10) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r9.includedInDefaultCompleteQuery(r10)
            if (r0 != 0) goto L3b
            com.google.firebase.database.core.view.QuerySpec r4 = com.google.firebase.database.core.view.QuerySpec.defaultQueryAtPath(r10)
            com.google.firebase.database.core.persistence.TrackedQuery r10 = r9.findTrackedQuery(r4)
            if (r10 != 0) goto L2b
            com.google.firebase.database.core.persistence.TrackedQuery r10 = new com.google.firebase.database.core.persistence.TrackedQuery
            long r2 = r9.currentQueryId
            r0 = 1
            long r0 = r0 + r2
            r9.currentQueryId = r0
            com.google.firebase.database.core.utilities.Clock r0 = r9.clock
            long r5 = r0.millis()
            r7 = 1
            r8 = 0
            r1 = r10
            r1.<init>(r2, r4, r5, r7, r8)
            goto L38
        L2b:
            boolean r0 = r10.complete
            r0 = r0 ^ 1
            java.lang.String r1 = "This should have been handled above!"
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r0, r1)
            com.google.firebase.database.core.persistence.TrackedQuery r10 = r10.setComplete()
        L38:
            r9.saveTrackedQuery(r10)
        L3b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQueryManager.ensureCompleteTrackedQuery(com.google.firebase.database.core.Path):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean hasActiveDefaultQuery(com.google.firebase.database.core.Path r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.ImmutableTree<java.util.Map<com.google.firebase.database.core.view.QueryParams, com.google.firebase.database.core.persistence.TrackedQuery>> r0 = r2.trackedQueryTree
            com.google.firebase.database.core.utilities.Predicate<java.util.Map<com.google.firebase.database.core.view.QueryParams, com.google.firebase.database.core.persistence.TrackedQuery>> r1 = com.google.firebase.database.core.persistence.TrackedQueryManager.HAS_ACTIVE_DEFAULT_PREDICATE
            java.lang.Object r3 = r0.rootMostValueMatching(r3, r1)
            if (r3 == 0) goto L11
            r3 = 1
            goto L12
        L11:
            r3 = 0
        L12:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQueryManager.hasActiveDefaultQuery(com.google.firebase.database.core.Path):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public long countOfPrunableQueries() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.Predicate<com.google.firebase.database.core.persistence.TrackedQuery> r0 = com.google.firebase.database.core.persistence.TrackedQueryManager.IS_QUERY_PRUNABLE_PREDICATE
            java.util.List r0 = r2.getQueriesMatching(r0)
            int r0 = r0.size()
            long r0 = (long) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQueryManager.countOfPrunableQueries():long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void verifyCache() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.persistence.PersistenceStorageEngine r0 = r5.storageLayer
            java.util.List r0 = r0.loadTrackedQueries()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.google.firebase.database.core.utilities.ImmutableTree<java.util.Map<com.google.firebase.database.core.view.QueryParams, com.google.firebase.database.core.persistence.TrackedQuery>> r2 = r5.trackedQueryTree
            com.google.firebase.database.core.persistence.TrackedQueryManager$7 r3 = new com.google.firebase.database.core.persistence.TrackedQueryManager$7
            r3.<init>(r5, r1)
            r2.foreach(r3)
            com.google.firebase.database.core.persistence.TrackedQueryManager$8 r2 = new com.google.firebase.database.core.persistence.TrackedQueryManager$8
            r2.<init>(r5)
            java.util.Collections.sort(r1, r2)
            boolean r2 = r0.equals(r1)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Tracked queries out of sync.  Tracked queries: "
            r3.<init>(r4)
            java.lang.StringBuilder r1 = r3.append(r1)
            java.lang.String r3 = " Stored queries: "
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r0 = r0.toString()
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQueryManager.verifyCache():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean includedInDefaultCompleteQuery(com.google.firebase.database.core.Path r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.ImmutableTree<java.util.Map<com.google.firebase.database.core.view.QueryParams, com.google.firebase.database.core.persistence.TrackedQuery>> r0 = r2.trackedQueryTree
            com.google.firebase.database.core.utilities.Predicate<java.util.Map<com.google.firebase.database.core.view.QueryParams, com.google.firebase.database.core.persistence.TrackedQuery>> r1 = com.google.firebase.database.core.persistence.TrackedQueryManager.HAS_DEFAULT_COMPLETE_PREDICATE
            com.google.firebase.database.core.Path r3 = r0.findRootMostMatchingPath(r3, r1)
            if (r3 == 0) goto L11
            r3 = 1
            goto L12
        L11:
            r3 = 0
        L12:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQueryManager.includedInDefaultCompleteQuery(com.google.firebase.database.core.Path):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.Set<java.lang.Long> filteredQueryIdsAtPath(com.google.firebase.database.core.Path r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            com.google.firebase.database.core.utilities.ImmutableTree<java.util.Map<com.google.firebase.database.core.view.QueryParams, com.google.firebase.database.core.persistence.TrackedQuery>> r1 = r3.trackedQueryTree
            java.lang.Object r4 = r1.get(r4)
            java.util.Map r4 = (java.util.Map) r4
            if (r4 == 0) goto L3a
            java.util.Collection r4 = r4.values()
            java.util.Iterator r4 = r4.iterator()
        L1c:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L3a
            java.lang.Object r1 = r4.next()
            com.google.firebase.database.core.persistence.TrackedQuery r1 = (com.google.firebase.database.core.persistence.TrackedQuery) r1
            com.google.firebase.database.core.view.QuerySpec r2 = r1.querySpec
            boolean r2 = r2.loadsAllData()
            if (r2 != 0) goto L1c
            long r1 = r1.id
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r0.add(r1)
            goto L1c
        L3a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQueryManager.filteredQueryIdsAtPath(com.google.firebase.database.core.Path):java.util.Set");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void cacheTrackedQuery(com.google.firebase.database.core.persistence.TrackedQuery r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.QuerySpec r0 = r6.querySpec
            assertValidTrackedQuery(r0)
            com.google.firebase.database.core.utilities.ImmutableTree<java.util.Map<com.google.firebase.database.core.view.QueryParams, com.google.firebase.database.core.persistence.TrackedQuery>> r0 = r5.trackedQueryTree
            com.google.firebase.database.core.view.QuerySpec r1 = r6.querySpec
            com.google.firebase.database.core.Path r1 = r1.getPath()
            java.lang.Object r0 = r0.get(r1)
            java.util.Map r0 = (java.util.Map) r0
            if (r0 != 0) goto L2d
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.google.firebase.database.core.utilities.ImmutableTree<java.util.Map<com.google.firebase.database.core.view.QueryParams, com.google.firebase.database.core.persistence.TrackedQuery>> r1 = r5.trackedQueryTree
            com.google.firebase.database.core.view.QuerySpec r2 = r6.querySpec
            com.google.firebase.database.core.Path r2 = r2.getPath()
            com.google.firebase.database.core.utilities.ImmutableTree r1 = r1.set(r2, r0)
            r5.trackedQueryTree = r1
        L2d:
            com.google.firebase.database.core.view.QuerySpec r1 = r6.querySpec
            com.google.firebase.database.core.view.QueryParams r1 = r1.getParams()
            java.lang.Object r1 = r0.get(r1)
            com.google.firebase.database.core.persistence.TrackedQuery r1 = (com.google.firebase.database.core.persistence.TrackedQuery) r1
            if (r1 == 0) goto L46
            long r1 = r1.id
            long r3 = r6.id
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L44
            goto L46
        L44:
            r1 = 0
            goto L47
        L46:
            r1 = 1
        L47:
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r1)
            com.google.firebase.database.core.view.QuerySpec r1 = r6.querySpec
            com.google.firebase.database.core.view.QueryParams r1 = r1.getParams()
            r0.put(r1, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQueryManager.cacheTrackedQuery(com.google.firebase.database.core.persistence.TrackedQuery):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void saveTrackedQuery(com.google.firebase.database.core.persistence.TrackedQuery r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.cacheTrackedQuery(r2)
            com.google.firebase.database.core.persistence.PersistenceStorageEngine r0 = r1.storageLayer
            r0.saveTrackedQuery(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQueryManager.saveTrackedQuery(com.google.firebase.database.core.persistence.TrackedQuery):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.List<com.google.firebase.database.core.persistence.TrackedQuery> getQueriesMatching(com.google.firebase.database.core.utilities.Predicate<com.google.firebase.database.core.persistence.TrackedQuery> r6) {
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
            com.google.firebase.database.core.utilities.ImmutableTree<java.util.Map<com.google.firebase.database.core.view.QueryParams, com.google.firebase.database.core.persistence.TrackedQuery>> r1 = r5.trackedQueryTree
            java.util.Iterator r1 = r1.iterator()
        L10:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L40
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r2 = r2.getValue()
            java.util.Map r2 = (java.util.Map) r2
            java.util.Collection r2 = r2.values()
            java.util.Iterator r2 = r2.iterator()
        L2a:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L10
            java.lang.Object r3 = r2.next()
            com.google.firebase.database.core.persistence.TrackedQuery r3 = (com.google.firebase.database.core.persistence.TrackedQuery) r3
            boolean r4 = r6.evaluate(r3)
            if (r4 == 0) goto L2a
            r0.add(r3)
            goto L2a
        L40:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQueryManager.getQueriesMatching(com.google.firebase.database.core.utilities.Predicate):java.util.List");
    }
}
