package com.google.firebase.database.core;

import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.connection.ListenHashProvider;
import com.google.firebase.database.core.persistence.PersistenceManager;
import com.google.firebase.database.core.utilities.ImmutableTree;
import com.google.firebase.database.core.view.Event;
import com.google.firebase.database.core.view.QuerySpec;
import com.google.firebase.database.core.view.View;
import com.google.firebase.database.logging.LogWrapper;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class SyncTree {
    private static final long SIZE_THRESHOLD_FOR_COMPOUND_HASH = 1024;
    private final Set<QuerySpec> keepSyncedQueries;
    private final ListenProvider listenProvider;
    private final LogWrapper logger;
    private long nextQueryTag;
    private final WriteTree pendingWriteTree;
    private final PersistenceManager persistenceManager;
    private final Map<QuerySpec, Tag> queryToTagMap;
    private ImmutableTree<SyncPoint> syncPointTree;
    private final Map<Tag, QuerySpec> tagToQueryMap;

    public interface CompletionListener {
        List<? extends Event> onListenComplete(DatabaseError databaseError);
    }

    public interface ListenProvider {
        void startListening(QuerySpec querySpec, Tag tag, ListenHashProvider listenHashProvider, CompletionListener completionListener);

        void stopListening(QuerySpec querySpec, Tag tag);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.core.Tag access$000(com.google.firebase.database.core.SyncTree r1, com.google.firebase.database.core.view.QuerySpec r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Tag r1 = r1.tagForQuery(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.access$000(com.google.firebase.database.core.SyncTree, com.google.firebase.database.core.view.QuerySpec):com.google.firebase.database.core.Tag");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.logging.LogWrapper access$100(com.google.firebase.database.core.SyncTree r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.logging.LogWrapper r1 = r1.logger
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.access$100(com.google.firebase.database.core.SyncTree):com.google.firebase.database.logging.LogWrapper");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.util.Map access$1000(com.google.firebase.database.core.SyncTree r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<com.google.firebase.database.core.Tag, com.google.firebase.database.core.view.QuerySpec> r1 = r1.tagToQueryMap
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.access$1000(com.google.firebase.database.core.SyncTree):java.util.Map");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$1100(com.google.firebase.database.core.SyncTree r1, com.google.firebase.database.core.view.QuerySpec r2, com.google.firebase.database.core.view.View r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.setupListener(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.access$1100(com.google.firebase.database.core.SyncTree, com.google.firebase.database.core.view.QuerySpec, com.google.firebase.database.core.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.util.List access$1200(com.google.firebase.database.core.SyncTree r1, com.google.firebase.database.core.utilities.ImmutableTree r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r1 = r1.collectDistinctViewsForSubTree(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.access$1200(com.google.firebase.database.core.SyncTree, com.google.firebase.database.core.utilities.ImmutableTree):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.core.view.QuerySpec access$1300(com.google.firebase.database.core.SyncTree r1, com.google.firebase.database.core.view.QuerySpec r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.QuerySpec r1 = r1.queryForListening(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.access$1300(com.google.firebase.database.core.SyncTree, com.google.firebase.database.core.view.QuerySpec):com.google.firebase.database.core.view.QuerySpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.core.SyncTree.ListenProvider access$1500(com.google.firebase.database.core.SyncTree r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.SyncTree$ListenProvider r1 = r1.listenProvider
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.access$1500(com.google.firebase.database.core.SyncTree):com.google.firebase.database.core.SyncTree$ListenProvider");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$1600(com.google.firebase.database.core.SyncTree r1, java.util.List r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.removeTags(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.access$1600(com.google.firebase.database.core.SyncTree, java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.util.List access$1700(com.google.firebase.database.core.SyncTree r1, com.google.firebase.database.core.operation.Operation r2, com.google.firebase.database.core.utilities.ImmutableTree r3, com.google.firebase.database.snapshot.Node r4, com.google.firebase.database.core.WriteTreeRef r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r1 = r1.applyOperationDescendantsHelper(r2, r3, r4, r5)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.access$1700(com.google.firebase.database.core.SyncTree, com.google.firebase.database.core.operation.Operation, com.google.firebase.database.core.utilities.ImmutableTree, com.google.firebase.database.snapshot.Node, com.google.firebase.database.core.WriteTreeRef):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.core.persistence.PersistenceManager access$200(com.google.firebase.database.core.SyncTree r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.persistence.PersistenceManager r1 = r1.persistenceManager
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.access$200(com.google.firebase.database.core.SyncTree):com.google.firebase.database.core.persistence.PersistenceManager");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.core.WriteTree access$300(com.google.firebase.database.core.SyncTree r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.WriteTree r1 = r1.pendingWriteTree
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.access$300(com.google.firebase.database.core.SyncTree):com.google.firebase.database.core.WriteTree");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.util.List access$400(com.google.firebase.database.core.SyncTree r1, com.google.firebase.database.core.operation.Operation r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r1 = r1.applyOperationToSyncPoints(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.access$400(com.google.firebase.database.core.SyncTree, com.google.firebase.database.core.operation.Operation):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.core.view.QuerySpec access$500(com.google.firebase.database.core.SyncTree r1, com.google.firebase.database.core.Tag r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.QuerySpec r1 = r1.queryForTag(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.access$500(com.google.firebase.database.core.SyncTree, com.google.firebase.database.core.Tag):com.google.firebase.database.core.view.QuerySpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.util.List access$600(com.google.firebase.database.core.SyncTree r1, com.google.firebase.database.core.view.QuerySpec r2, com.google.firebase.database.core.operation.Operation r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r1 = r1.applyTaggedOperation(r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.access$600(com.google.firebase.database.core.SyncTree, com.google.firebase.database.core.view.QuerySpec, com.google.firebase.database.core.operation.Operation):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.core.utilities.ImmutableTree access$700(com.google.firebase.database.core.SyncTree r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.core.SyncPoint> r1 = r1.syncPointTree
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.access$700(com.google.firebase.database.core.SyncTree):com.google.firebase.database.core.utilities.ImmutableTree");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.core.utilities.ImmutableTree access$702(com.google.firebase.database.core.SyncTree r1, com.google.firebase.database.core.utilities.ImmutableTree r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.syncPointTree = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.access$702(com.google.firebase.database.core.SyncTree, com.google.firebase.database.core.utilities.ImmutableTree):com.google.firebase.database.core.utilities.ImmutableTree");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.util.Map access$800(com.google.firebase.database.core.SyncTree r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<com.google.firebase.database.core.view.QuerySpec, com.google.firebase.database.core.Tag> r1 = r1.queryToTagMap
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.access$800(com.google.firebase.database.core.SyncTree):java.util.Map");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.core.Tag access$900(com.google.firebase.database.core.SyncTree r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Tag r1 = r1.getNextQueryTag()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.access$900(com.google.firebase.database.core.SyncTree):com.google.firebase.database.core.Tag");
    }

    private class ListenContainer implements ListenHashProvider, CompletionListener {
        private final Tag tag;
        final /* synthetic */ SyncTree this$0;
        private final View view;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ com.google.firebase.database.core.Tag access$1400(com.google.firebase.database.core.SyncTree.ListenContainer r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.core.Tag r1 = r1.tag
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.ListenContainer.access$1400(com.google.firebase.database.core.SyncTree$ListenContainer):com.google.firebase.database.core.Tag");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public ListenContainer(com.google.firebase.database.core.SyncTree r2, com.google.firebase.database.core.view.View r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.this$0 = r2
                r1.<init>()
                r1.view = r3
                com.google.firebase.database.core.view.QuerySpec r3 = r3.getQuery()
                com.google.firebase.database.core.Tag r2 = com.google.firebase.database.core.SyncTree.access$000(r2, r3)
                r1.tag = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.ListenContainer.<init>(com.google.firebase.database.core.SyncTree, com.google.firebase.database.core.view.View):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.google.firebase.database.connection.ListenHashProvider
        public com.google.firebase.database.connection.CompoundHash getCompoundHash() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.core.view.View r0 = r4.view
                com.google.firebase.database.snapshot.Node r0 = r0.getServerCache()
                com.google.firebase.database.snapshot.CompoundHash r0 = com.google.firebase.database.snapshot.CompoundHash.fromNode(r0)
                java.util.List r1 = r0.getPosts()
                java.util.ArrayList r2 = new java.util.ArrayList
                int r3 = r1.size()
                r2.<init>(r3)
                java.util.Iterator r1 = r1.iterator()
            L20:
                boolean r3 = r1.hasNext()
                if (r3 == 0) goto L34
                java.lang.Object r3 = r1.next()
                com.google.firebase.database.core.Path r3 = (com.google.firebase.database.core.Path) r3
                java.util.List r3 = r3.asList()
                r2.add(r3)
                goto L20
            L34:
                com.google.firebase.database.connection.CompoundHash r1 = new com.google.firebase.database.connection.CompoundHash
                java.util.List r0 = r0.getHashes()
                r1.<init>(r2, r0)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.ListenContainer.getCompoundHash():com.google.firebase.database.connection.CompoundHash");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.google.firebase.database.connection.ListenHashProvider
        public java.lang.String getSimpleHash() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.core.view.View r0 = r1.view
                com.google.firebase.database.snapshot.Node r0 = r0.getServerCache()
                java.lang.String r0 = r0.getHash()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.ListenContainer.getSimpleHash():java.lang.String");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.google.firebase.database.connection.ListenHashProvider
        public boolean shouldIncludeCompoundHash() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.core.view.View r0 = r4.view
                com.google.firebase.database.snapshot.Node r0 = r0.getServerCache()
                long r0 = com.google.firebase.database.core.utilities.NodeSizeEstimator.estimateSerializedNodeSize(r0)
                r2 = 1024(0x400, double:5.06E-321)
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 <= 0) goto L17
                r0 = 1
                goto L18
            L17:
                r0 = 0
            L18:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.ListenContainer.shouldIncludeCompoundHash():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.google.firebase.database.core.SyncTree.CompletionListener
        public java.util.List<? extends com.google.firebase.database.core.view.Event> onListenComplete(com.google.firebase.database.DatabaseError r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r4 != 0) goto L23
                com.google.firebase.database.core.view.View r4 = r3.view
                com.google.firebase.database.core.view.QuerySpec r4 = r4.getQuery()
                com.google.firebase.database.core.Tag r0 = r3.tag
                if (r0 == 0) goto L18
                com.google.firebase.database.core.SyncTree r4 = r3.this$0
                java.util.List r4 = r4.applyTaggedListenComplete(r0)
                return r4
            L18:
                com.google.firebase.database.core.SyncTree r0 = r3.this$0
                com.google.firebase.database.core.Path r4 = r4.getPath()
                java.util.List r4 = r0.applyListenComplete(r4)
                return r4
            L23:
                com.google.firebase.database.core.SyncTree r0 = r3.this$0
                com.google.firebase.database.logging.LogWrapper r0 = com.google.firebase.database.core.SyncTree.access$100(r0)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Listen at "
                r1.<init>(r2)
                com.google.firebase.database.core.view.View r2 = r3.view
                com.google.firebase.database.core.view.QuerySpec r2 = r2.getQuery()
                com.google.firebase.database.core.Path r2 = r2.getPath()
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.String r2 = " failed: "
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.String r2 = r4.toString()
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.String r1 = r1.toString()
                r0.warn(r1)
                com.google.firebase.database.core.SyncTree r0 = r3.this$0
                com.google.firebase.database.core.view.View r1 = r3.view
                com.google.firebase.database.core.view.QuerySpec r1 = r1.getQuery()
                java.util.List r4 = r0.removeAllEventRegistrations(r1, r4)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.ListenContainer.onListenComplete(com.google.firebase.database.DatabaseError):java.util.List");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public SyncTree(com.google.firebase.database.core.Context r3, com.google.firebase.database.core.persistence.PersistenceManager r4, com.google.firebase.database.core.SyncTree.ListenProvider r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            r0 = 1
            r2.nextQueryTag = r0
            com.google.firebase.database.core.utilities.ImmutableTree r0 = com.google.firebase.database.core.utilities.ImmutableTree.emptyInstance()
            r2.syncPointTree = r0
            com.google.firebase.database.core.WriteTree r0 = new com.google.firebase.database.core.WriteTree
            r0.<init>()
            r2.pendingWriteTree = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r2.tagToQueryMap = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r2.queryToTagMap = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r2.keepSyncedQueries = r0
            r2.listenProvider = r5
            r2.persistenceManager = r4
            java.lang.String r4 = "SyncTree"
            com.google.firebase.database.logging.LogWrapper r3 = r3.getLogger(r4)
            r2.logger = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.<init>(com.google.firebase.database.core.Context, com.google.firebase.database.core.persistence.PersistenceManager, com.google.firebase.database.core.SyncTree$ListenProvider):void");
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
            com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.core.SyncPoint> r0 = r1.syncPointTree
            boolean r0 = r0.isEmpty()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.isEmpty():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<? extends com.google.firebase.database.core.view.Event> applyUserOverwrite(com.google.firebase.database.core.Path r13, com.google.firebase.database.snapshot.Node r14, com.google.firebase.database.snapshot.Node r15, long r16, boolean r18, boolean r19) {
        /*
            r12 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r18 != 0) goto Lc
            if (r19 != 0) goto La
            goto Lc
        La:
            r0 = 0
            goto Ld
        Lc:
            r0 = 1
        Ld:
            java.lang.String r1 = "We shouldn't be persisting non-visible writes."
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r0, r1)
            r9 = r12
            com.google.firebase.database.core.persistence.PersistenceManager r10 = r9.persistenceManager
            com.google.firebase.database.core.SyncTree$1 r11 = new com.google.firebase.database.core.SyncTree$1
            r0 = r11
            r1 = r12
            r2 = r19
            r3 = r13
            r4 = r14
            r5 = r16
            r7 = r15
            r8 = r18
            r0.<init>(r1, r2, r3, r4, r5, r7, r8)
            java.lang.Object r0 = r10.runInTransaction(r11)
            java.util.List r0 = (java.util.List) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.applyUserOverwrite(com.google.firebase.database.core.Path, com.google.firebase.database.snapshot.Node, com.google.firebase.database.snapshot.Node, long, boolean, boolean):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<? extends com.google.firebase.database.core.view.Event> applyUserMerge(com.google.firebase.database.core.Path r12, com.google.firebase.database.core.CompoundWrite r13, com.google.firebase.database.core.CompoundWrite r14, long r15, boolean r17) {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r8 = r11
            com.google.firebase.database.core.persistence.PersistenceManager r9 = r8.persistenceManager
            com.google.firebase.database.core.SyncTree$2 r10 = new com.google.firebase.database.core.SyncTree$2
            r0 = r10
            r1 = r11
            r2 = r17
            r3 = r12
            r4 = r13
            r5 = r15
            r7 = r14
            r0.<init>(r1, r2, r3, r4, r5, r7)
            java.lang.Object r0 = r9.runInTransaction(r10)
            java.util.List r0 = (java.util.List) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.applyUserMerge(com.google.firebase.database.core.Path, com.google.firebase.database.core.CompoundWrite, com.google.firebase.database.core.CompoundWrite, long, boolean):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<? extends com.google.firebase.database.core.view.Event> ackUserWrite(long r10, boolean r12, boolean r13, com.google.firebase.database.core.utilities.Clock r14) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.persistence.PersistenceManager r0 = r9.persistenceManager
            com.google.firebase.database.core.SyncTree$3 r8 = new com.google.firebase.database.core.SyncTree$3
            r1 = r8
            r2 = r9
            r3 = r13
            r4 = r10
            r6 = r12
            r7 = r14
            r1.<init>(r2, r3, r4, r6, r7)
            java.lang.Object r10 = r0.runInTransaction(r8)
            java.util.List r10 = (java.util.List) r10
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.ackUserWrite(long, boolean, boolean, com.google.firebase.database.core.utilities.Clock):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<? extends com.google.firebase.database.core.view.Event> removeAllWrites() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.persistence.PersistenceManager r0 = r2.persistenceManager
            com.google.firebase.database.core.SyncTree$4 r1 = new com.google.firebase.database.core.SyncTree$4
            r1.<init>(r2)
            java.lang.Object r0 = r0.runInTransaction(r1)
            java.util.List r0 = (java.util.List) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.removeAllWrites():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<? extends com.google.firebase.database.core.view.Event> applyServerOverwrite(com.google.firebase.database.core.Path r3, com.google.firebase.database.snapshot.Node r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.persistence.PersistenceManager r0 = r2.persistenceManager
            com.google.firebase.database.core.SyncTree$5 r1 = new com.google.firebase.database.core.SyncTree$5
            r1.<init>(r2, r3, r4)
            java.lang.Object r3 = r0.runInTransaction(r1)
            java.util.List r3 = (java.util.List) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.applyServerOverwrite(com.google.firebase.database.core.Path, com.google.firebase.database.snapshot.Node):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<? extends com.google.firebase.database.core.view.Event> applyServerMerge(com.google.firebase.database.core.Path r3, java.util.Map<com.google.firebase.database.core.Path, com.google.firebase.database.snapshot.Node> r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.persistence.PersistenceManager r0 = r2.persistenceManager
            com.google.firebase.database.core.SyncTree$6 r1 = new com.google.firebase.database.core.SyncTree$6
            r1.<init>(r2, r4, r3)
            java.lang.Object r3 = r0.runInTransaction(r1)
            java.util.List r3 = (java.util.List) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.applyServerMerge(com.google.firebase.database.core.Path, java.util.Map):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<? extends com.google.firebase.database.core.view.Event> applyServerRangeMerges(com.google.firebase.database.core.Path r3, java.util.List<com.google.firebase.database.snapshot.RangeMerge> r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.core.SyncPoint> r0 = r2.syncPointTree
            java.lang.Object r0 = r0.get(r3)
            com.google.firebase.database.core.SyncPoint r0 = (com.google.firebase.database.core.SyncPoint) r0
            if (r0 != 0) goto L14
            java.util.List r3 = java.util.Collections.emptyList()
            return r3
        L14:
            com.google.firebase.database.core.view.View r0 = r0.getCompleteView()
            if (r0 == 0) goto L38
            com.google.firebase.database.snapshot.Node r0 = r0.getServerCache()
            java.util.Iterator r4 = r4.iterator()
        L22:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L33
            java.lang.Object r1 = r4.next()
            com.google.firebase.database.snapshot.RangeMerge r1 = (com.google.firebase.database.snapshot.RangeMerge) r1
            com.google.firebase.database.snapshot.Node r0 = r1.applyTo(r0)
            goto L22
        L33:
            java.util.List r3 = r2.applyServerOverwrite(r3, r0)
            return r3
        L38:
            java.util.List r3 = java.util.Collections.emptyList()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.applyServerRangeMerges(com.google.firebase.database.core.Path, java.util.List):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<? extends com.google.firebase.database.core.view.Event> applyTaggedRangeMerges(com.google.firebase.database.core.Path r7, java.util.List<com.google.firebase.database.snapshot.RangeMerge> r8, com.google.firebase.database.core.Tag r9) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.QuerySpec r0 = r6.queryForTag(r9)
            if (r0 == 0) goto L59
            com.google.firebase.database.core.Path r1 = r0.getPath()
            boolean r1 = r7.equals(r1)
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r1)
            com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.core.SyncPoint> r1 = r6.syncPointTree
            com.google.firebase.database.core.Path r2 = r0.getPath()
            java.lang.Object r1 = r1.get(r2)
            com.google.firebase.database.core.SyncPoint r1 = (com.google.firebase.database.core.SyncPoint) r1
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L28
            r4 = r2
            goto L29
        L28:
            r4 = r3
        L29:
            java.lang.String r5 = "Missing sync point for query tag that we're tracking"
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r4, r5)
            com.google.firebase.database.core.view.View r0 = r1.viewForQuery(r0)
            if (r0 == 0) goto L35
            goto L36
        L35:
            r2 = r3
        L36:
            java.lang.String r1 = "Missing view for query tag that we're tracking"
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r2, r1)
            com.google.firebase.database.snapshot.Node r0 = r0.getServerCache()
            java.util.Iterator r8 = r8.iterator()
        L43:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L54
            java.lang.Object r1 = r8.next()
            com.google.firebase.database.snapshot.RangeMerge r1 = (com.google.firebase.database.snapshot.RangeMerge) r1
            com.google.firebase.database.snapshot.Node r0 = r1.applyTo(r0)
            goto L43
        L54:
            java.util.List r7 = r6.applyTaggedQueryOverwrite(r7, r0, r9)
            return r7
        L59:
            java.util.List r7 = java.util.Collections.emptyList()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.applyTaggedRangeMerges(com.google.firebase.database.core.Path, java.util.List, com.google.firebase.database.core.Tag):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<? extends com.google.firebase.database.core.view.Event> applyListenComplete(com.google.firebase.database.core.Path r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.persistence.PersistenceManager r0 = r2.persistenceManager
            com.google.firebase.database.core.SyncTree$7 r1 = new com.google.firebase.database.core.SyncTree$7
            r1.<init>(r2, r3)
            java.lang.Object r3 = r0.runInTransaction(r1)
            java.util.List r3 = (java.util.List) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.applyListenComplete(com.google.firebase.database.core.Path):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<? extends com.google.firebase.database.core.view.Event> applyTaggedListenComplete(com.google.firebase.database.core.Tag r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.persistence.PersistenceManager r0 = r2.persistenceManager
            com.google.firebase.database.core.SyncTree$8 r1 = new com.google.firebase.database.core.SyncTree$8
            r1.<init>(r2, r3)
            java.lang.Object r3 = r0.runInTransaction(r1)
            java.util.List r3 = (java.util.List) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.applyTaggedListenComplete(com.google.firebase.database.core.Tag):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.List<? extends com.google.firebase.database.core.view.Event> applyTaggedOperation(com.google.firebase.database.core.view.QuerySpec r4, com.google.firebase.database.core.operation.Operation r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Path r4 = r4.getPath()
            com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.core.SyncPoint> r0 = r3.syncPointTree
            java.lang.Object r0 = r0.get(r4)
            com.google.firebase.database.core.SyncPoint r0 = (com.google.firebase.database.core.SyncPoint) r0
            if (r0 == 0) goto L15
            r1 = 1
            goto L16
        L15:
            r1 = 0
        L16:
            java.lang.String r2 = "Missing sync point for query tag that we're tracking"
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r1, r2)
            com.google.firebase.database.core.WriteTree r1 = r3.pendingWriteTree
            com.google.firebase.database.core.WriteTreeRef r4 = r1.childWrites(r4)
            r1 = 0
            java.util.List r4 = r0.applyOperation(r5, r4, r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.applyTaggedOperation(com.google.firebase.database.core.view.QuerySpec, com.google.firebase.database.core.operation.Operation):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<? extends com.google.firebase.database.core.view.Event> applyTaggedQueryOverwrite(com.google.firebase.database.core.Path r3, com.google.firebase.database.snapshot.Node r4, com.google.firebase.database.core.Tag r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.persistence.PersistenceManager r0 = r2.persistenceManager
            com.google.firebase.database.core.SyncTree$9 r1 = new com.google.firebase.database.core.SyncTree$9
            r1.<init>(r2, r5, r3, r4)
            java.lang.Object r3 = r0.runInTransaction(r1)
            java.util.List r3 = (java.util.List) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.applyTaggedQueryOverwrite(com.google.firebase.database.core.Path, com.google.firebase.database.snapshot.Node, com.google.firebase.database.core.Tag):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<? extends com.google.firebase.database.core.view.Event> applyTaggedQueryMerge(com.google.firebase.database.core.Path r3, java.util.Map<com.google.firebase.database.core.Path, com.google.firebase.database.snapshot.Node> r4, com.google.firebase.database.core.Tag r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.persistence.PersistenceManager r0 = r2.persistenceManager
            com.google.firebase.database.core.SyncTree$10 r1 = new com.google.firebase.database.core.SyncTree$10
            r1.<init>(r2, r5, r3, r4)
            java.lang.Object r3 = r0.runInTransaction(r1)
            java.util.List r3 = (java.util.List) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.applyTaggedQueryMerge(com.google.firebase.database.core.Path, java.util.Map, com.google.firebase.database.core.Tag):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setQueryActive(com.google.firebase.database.core.view.QuerySpec r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.persistence.PersistenceManager r0 = r2.persistenceManager
            com.google.firebase.database.core.SyncTree$11 r1 = new com.google.firebase.database.core.SyncTree$11
            r1.<init>(r2, r3)
            r0.runInTransaction(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.setQueryActive(com.google.firebase.database.core.view.QuerySpec):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setQueryInactive(com.google.firebase.database.core.view.QuerySpec r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.persistence.PersistenceManager r0 = r2.persistenceManager
            com.google.firebase.database.core.SyncTree$12 r1 = new com.google.firebase.database.core.SyncTree$12
            r1.<init>(r2, r3)
            r0.runInTransaction(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.setQueryInactive(com.google.firebase.database.core.view.QuerySpec):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.DataSnapshot persistenceServerCache(com.google.firebase.database.Query r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.DatabaseReference r0 = r3.getRef()
            com.google.firebase.database.core.persistence.PersistenceManager r1 = r2.persistenceManager
            com.google.firebase.database.core.view.QuerySpec r3 = r3.getSpec()
            com.google.firebase.database.core.view.CacheNode r3 = r1.serverCache(r3)
            com.google.firebase.database.snapshot.IndexedNode r3 = r3.getIndexedNode()
            com.google.firebase.database.DataSnapshot r3 = com.google.firebase.database.InternalHelpers.createDataSnapshot(r0, r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.persistenceServerCache(com.google.firebase.database.Query):com.google.firebase.database.DataSnapshot");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.Node getServerValue(com.google.firebase.database.core.view.QuerySpec r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.persistence.PersistenceManager r0 = r2.persistenceManager
            com.google.firebase.database.core.SyncTree$$ExternalSyntheticLambda0 r1 = new com.google.firebase.database.core.SyncTree$$ExternalSyntheticLambda0
            r1.<init>(r2, r3)
            java.lang.Object r3 = r0.runInTransaction(r1)
            com.google.firebase.database.snapshot.Node r3 = (com.google.firebase.database.snapshot.Node) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.getServerValue(com.google.firebase.database.core.view.QuerySpec):com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$getServerValue$0$com-google-firebase-database-core-SyncTree, reason: not valid java name */
    /* synthetic */ com.google.firebase.database.snapshot.Node m95x4ba5d756(com.google.firebase.database.core.view.QuerySpec r9) throws java.lang.Exception {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Path r0 = r9.getPath()
            com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.core.SyncPoint> r1 = r8.syncPointTree
            r2 = 0
            r3 = 0
            r4 = r0
            r5 = r3
        Lf:
            boolean r6 = r1.isEmpty()
            r7 = 1
            if (r6 != 0) goto L4b
            java.lang.Object r6 = r1.getValue()
            com.google.firebase.database.core.SyncPoint r6 = (com.google.firebase.database.core.SyncPoint) r6
            if (r6 == 0) goto L31
            if (r2 == 0) goto L21
            goto L25
        L21:
            com.google.firebase.database.snapshot.Node r2 = r6.getCompleteServerCache(r4)
        L25:
            if (r5 != 0) goto L30
            boolean r5 = r6.hasCompleteView()
            if (r5 == 0) goto L2e
            goto L30
        L2e:
            r5 = r3
            goto L31
        L30:
            r5 = r7
        L31:
            boolean r6 = r4.isEmpty()
            if (r6 == 0) goto L3e
            java.lang.String r6 = ""
            com.google.firebase.database.snapshot.ChildKey r6 = com.google.firebase.database.snapshot.ChildKey.fromString(r6)
            goto L42
        L3e:
            com.google.firebase.database.snapshot.ChildKey r6 = r4.getFront()
        L42:
            com.google.firebase.database.core.utilities.ImmutableTree r1 = r1.getChild(r6)
            com.google.firebase.database.core.Path r4 = r4.popFront()
            goto Lf
        L4b:
            com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.core.SyncPoint> r1 = r8.syncPointTree
            java.lang.Object r1 = r1.get(r0)
            com.google.firebase.database.core.SyncPoint r1 = (com.google.firebase.database.core.SyncPoint) r1
            if (r1 != 0) goto L65
            com.google.firebase.database.core.SyncPoint r1 = new com.google.firebase.database.core.SyncPoint
            com.google.firebase.database.core.persistence.PersistenceManager r4 = r8.persistenceManager
            r1.<init>(r4)
            com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.core.SyncPoint> r4 = r8.syncPointTree
            com.google.firebase.database.core.utilities.ImmutableTree r4 = r4.set(r0, r1)
            r8.syncPointTree = r4
            goto L70
        L65:
            if (r2 == 0) goto L68
            goto L70
        L68:
            com.google.firebase.database.core.Path r2 = com.google.firebase.database.core.Path.getEmptyPath()
            com.google.firebase.database.snapshot.Node r2 = r1.getCompleteServerCache(r2)
        L70:
            com.google.firebase.database.core.view.CacheNode r4 = new com.google.firebase.database.core.view.CacheNode
            if (r2 == 0) goto L76
            r5 = r2
            goto L7a
        L76:
            com.google.firebase.database.snapshot.EmptyNode r5 = com.google.firebase.database.snapshot.EmptyNode.Empty()
        L7a:
            com.google.firebase.database.snapshot.Index r6 = r9.getIndex()
            com.google.firebase.database.snapshot.IndexedNode r5 = com.google.firebase.database.snapshot.IndexedNode.from(r5, r6)
            if (r2 == 0) goto L85
            goto L86
        L85:
            r7 = r3
        L86:
            r4.<init>(r5, r7, r3)
            com.google.firebase.database.core.WriteTree r2 = r8.pendingWriteTree
            com.google.firebase.database.core.WriteTreeRef r0 = r2.childWrites(r0)
            com.google.firebase.database.core.view.View r9 = r1.getView(r9, r0, r4)
            com.google.firebase.database.snapshot.Node r9 = r9.getCompleteNode()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.m95x4ba5d756(com.google.firebase.database.core.view.QuerySpec):com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<? extends com.google.firebase.database.core.view.Event> addEventRegistration(com.google.firebase.database.core.EventRegistration r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.persistence.PersistenceManager r0 = r2.persistenceManager
            com.google.firebase.database.core.SyncTree$13 r1 = new com.google.firebase.database.core.SyncTree$13
            r1.<init>(r2, r3)
            java.lang.Object r3 = r0.runInTransaction(r1)
            java.util.List r3 = (java.util.List) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.addEventRegistration(com.google.firebase.database.core.EventRegistration):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<com.google.firebase.database.core.view.Event> removeEventRegistration(com.google.firebase.database.core.EventRegistration r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.QuerySpec r0 = r3.getQuerySpec()
            r1 = 0
            java.util.List r3 = r2.removeEventRegistration(r0, r3, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.removeEventRegistration(com.google.firebase.database.core.EventRegistration):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<com.google.firebase.database.core.view.Event> removeAllEventRegistrations(com.google.firebase.database.core.view.QuerySpec r2, com.google.firebase.database.DatabaseError r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.util.List r2 = r1.removeEventRegistration(r2, r0, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.removeAllEventRegistrations(com.google.firebase.database.core.view.QuerySpec, com.google.firebase.database.DatabaseError):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.List<com.google.firebase.database.core.view.Event> removeEventRegistration(com.google.firebase.database.core.view.QuerySpec r3, com.google.firebase.database.core.EventRegistration r4, com.google.firebase.database.DatabaseError r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.persistence.PersistenceManager r0 = r2.persistenceManager
            com.google.firebase.database.core.SyncTree$14 r1 = new com.google.firebase.database.core.SyncTree$14
            r1.<init>(r2, r3, r4, r5)
            java.lang.Object r3 = r0.runInTransaction(r1)
            java.util.List r3 = (java.util.List) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.removeEventRegistration(com.google.firebase.database.core.view.QuerySpec, com.google.firebase.database.core.EventRegistration, com.google.firebase.database.DatabaseError):java.util.List");
    }

    private static class KeepSyncedEventRegistration extends EventRegistration {
        private QuerySpec spec;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.google.firebase.database.core.EventRegistration
        public com.google.firebase.database.core.view.DataEvent createEvent(com.google.firebase.database.core.view.Change r2, com.google.firebase.database.core.view.QuerySpec r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2 = 0
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.KeepSyncedEventRegistration.createEvent(com.google.firebase.database.core.view.Change, com.google.firebase.database.core.view.QuerySpec):com.google.firebase.database.core.view.DataEvent");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.google.firebase.database.core.EventRegistration
        public void fireCancelEvent(com.google.firebase.database.DatabaseError r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.KeepSyncedEventRegistration.fireCancelEvent(com.google.firebase.database.DatabaseError):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.google.firebase.database.core.EventRegistration
        public void fireEvent(com.google.firebase.database.core.view.DataEvent r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.KeepSyncedEventRegistration.fireEvent(com.google.firebase.database.core.view.DataEvent):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.google.firebase.database.core.EventRegistration
        public boolean respondsTo(com.google.firebase.database.core.view.Event.EventType r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2 = 0
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.KeepSyncedEventRegistration.respondsTo(com.google.firebase.database.core.view.Event$EventType):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public KeepSyncedEventRegistration(com.google.firebase.database.core.view.QuerySpec r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.spec = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.KeepSyncedEventRegistration.<init>(com.google.firebase.database.core.view.QuerySpec):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.google.firebase.database.core.EventRegistration
        public com.google.firebase.database.core.EventRegistration clone(com.google.firebase.database.core.view.QuerySpec r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.core.SyncTree$KeepSyncedEventRegistration r0 = new com.google.firebase.database.core.SyncTree$KeepSyncedEventRegistration
                r0.<init>(r2)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.KeepSyncedEventRegistration.clone(com.google.firebase.database.core.view.QuerySpec):com.google.firebase.database.core.EventRegistration");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.google.firebase.database.core.EventRegistration
        public boolean isSameListener(com.google.firebase.database.core.EventRegistration r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r2 = r2 instanceof com.google.firebase.database.core.SyncTree.KeepSyncedEventRegistration
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.KeepSyncedEventRegistration.isSameListener(com.google.firebase.database.core.EventRegistration):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.google.firebase.database.core.EventRegistration
        public com.google.firebase.database.core.view.QuerySpec getQuerySpec() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.core.view.QuerySpec r0 = r1.spec
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.KeepSyncedEventRegistration.getQuerySpec():com.google.firebase.database.core.view.QuerySpec");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean equals(java.lang.Object r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r2 instanceof com.google.firebase.database.core.SyncTree.KeepSyncedEventRegistration
                if (r0 == 0) goto L17
                com.google.firebase.database.core.SyncTree$KeepSyncedEventRegistration r2 = (com.google.firebase.database.core.SyncTree.KeepSyncedEventRegistration) r2
                com.google.firebase.database.core.view.QuerySpec r2 = r2.spec
                com.google.firebase.database.core.view.QuerySpec r0 = r1.spec
                boolean r2 = r2.equals(r0)
                if (r2 == 0) goto L17
                r2 = 1
                goto L18
            L17:
                r2 = 0
            L18:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.KeepSyncedEventRegistration.equals(java.lang.Object):boolean");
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
                com.google.firebase.database.core.view.QuerySpec r0 = r1.spec
                int r0 = r0.hashCode()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.KeepSyncedEventRegistration.hashCode():int");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void keepSynced(com.google.firebase.database.core.view.QuerySpec r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L1d
            java.util.Set<com.google.firebase.database.core.view.QuerySpec> r0 = r1.keepSyncedQueries
            boolean r0 = r0.contains(r2)
            if (r0 != 0) goto L1d
            com.google.firebase.database.core.SyncTree$KeepSyncedEventRegistration r3 = new com.google.firebase.database.core.SyncTree$KeepSyncedEventRegistration
            r3.<init>(r2)
            r1.addEventRegistration(r3)
            java.util.Set<com.google.firebase.database.core.view.QuerySpec> r3 = r1.keepSyncedQueries
            r3.add(r2)
            goto L34
        L1d:
            if (r3 != 0) goto L34
            java.util.Set<com.google.firebase.database.core.view.QuerySpec> r3 = r1.keepSyncedQueries
            boolean r3 = r3.contains(r2)
            if (r3 == 0) goto L34
            com.google.firebase.database.core.SyncTree$KeepSyncedEventRegistration r3 = new com.google.firebase.database.core.SyncTree$KeepSyncedEventRegistration
            r3.<init>(r2)
            r1.removeEventRegistration(r3)
            java.util.Set<com.google.firebase.database.core.view.QuerySpec> r3 = r1.keepSyncedQueries
            r3.remove(r2)
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.keepSynced(com.google.firebase.database.core.view.QuerySpec, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.List<com.google.firebase.database.core.view.View> collectDistinctViewsForSubTree(com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.core.SyncPoint> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.collectDistinctViewsForSubTree(r2, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.collectDistinctViewsForSubTree(com.google.firebase.database.core.utilities.ImmutableTree):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void collectDistinctViewsForSubTree(com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.core.SyncPoint> r3, java.util.List<com.google.firebase.database.core.view.View> r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r3.getValue()
            com.google.firebase.database.core.SyncPoint r0 = (com.google.firebase.database.core.SyncPoint) r0
            if (r0 == 0) goto L1b
            boolean r1 = r0.hasCompleteView()
            if (r1 == 0) goto L1b
            com.google.firebase.database.core.view.View r3 = r0.getCompleteView()
            r4.add(r3)
            goto L42
        L1b:
            if (r0 == 0) goto L24
            java.util.List r0 = r0.getQueryViews()
            r4.addAll(r0)
        L24:
            com.google.firebase.database.collection.ImmutableSortedMap r3 = r3.getChildren()
            java.util.Iterator r3 = r3.iterator()
        L2c:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L42
            java.lang.Object r0 = r3.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getValue()
            com.google.firebase.database.core.utilities.ImmutableTree r0 = (com.google.firebase.database.core.utilities.ImmutableTree) r0
            r2.collectDistinctViewsForSubTree(r0, r4)
            goto L2c
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.collectDistinctViewsForSubTree(com.google.firebase.database.core.utilities.ImmutableTree, java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void removeTags(java.util.List<com.google.firebase.database.core.view.QuerySpec> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Iterator r4 = r4.iterator()
        L9:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L32
            java.lang.Object r0 = r4.next()
            com.google.firebase.database.core.view.QuerySpec r0 = (com.google.firebase.database.core.view.QuerySpec) r0
            boolean r1 = r0.loadsAllData()
            if (r1 != 0) goto L9
            com.google.firebase.database.core.Tag r1 = r3.tagForQuery(r0)
            if (r1 == 0) goto L23
            r2 = 1
            goto L24
        L23:
            r2 = 0
        L24:
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r2)
            java.util.Map<com.google.firebase.database.core.view.QuerySpec, com.google.firebase.database.core.Tag> r2 = r3.queryToTagMap
            r2.remove(r0)
            java.util.Map<com.google.firebase.database.core.Tag, com.google.firebase.database.core.view.QuerySpec> r0 = r3.tagToQueryMap
            r0.remove(r1)
            goto L9
        L32:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.removeTags(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.core.view.QuerySpec queryForListening(com.google.firebase.database.core.view.QuerySpec r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.loadsAllData()
            if (r0 == 0) goto L19
            boolean r0 = r2.isDefault()
            if (r0 != 0) goto L19
            com.google.firebase.database.core.Path r2 = r2.getPath()
            com.google.firebase.database.core.view.QuerySpec r2 = com.google.firebase.database.core.view.QuerySpec.defaultQueryAtPath(r2)
        L19:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.queryForListening(com.google.firebase.database.core.view.QuerySpec):com.google.firebase.database.core.view.QuerySpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setupListener(com.google.firebase.database.core.view.QuerySpec r4, com.google.firebase.database.core.view.View r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Path r0 = r4.getPath()
            com.google.firebase.database.core.Tag r1 = r3.tagForQuery(r4)
            com.google.firebase.database.core.SyncTree$ListenContainer r2 = new com.google.firebase.database.core.SyncTree$ListenContainer
            r2.<init>(r3, r5)
            com.google.firebase.database.core.SyncTree$ListenProvider r5 = r3.listenProvider
            com.google.firebase.database.core.view.QuerySpec r4 = r3.queryForListening(r4)
            r5.startListening(r4, r1, r2, r2)
            com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.core.SyncPoint> r4 = r3.syncPointTree
            com.google.firebase.database.core.utilities.ImmutableTree r4 = r4.subtree(r0)
            if (r1 == 0) goto L35
            java.lang.Object r4 = r4.getValue()
            com.google.firebase.database.core.SyncPoint r4 = (com.google.firebase.database.core.SyncPoint) r4
            boolean r4 = r4.hasCompleteView()
            r4 = r4 ^ 1
            java.lang.String r5 = "If we're adding a query, it shouldn't be shadowed"
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r4, r5)
            goto L3d
        L35:
            com.google.firebase.database.core.SyncTree$15 r5 = new com.google.firebase.database.core.SyncTree$15
            r5.<init>(r3)
            r4.foreach(r5)
        L3d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.setupListener(com.google.firebase.database.core.view.QuerySpec, com.google.firebase.database.core.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.core.view.QuerySpec queryForTag(com.google.firebase.database.core.Tag r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<com.google.firebase.database.core.Tag, com.google.firebase.database.core.view.QuerySpec> r0 = r1.tagToQueryMap
            java.lang.Object r2 = r0.get(r2)
            com.google.firebase.database.core.view.QuerySpec r2 = (com.google.firebase.database.core.view.QuerySpec) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.queryForTag(com.google.firebase.database.core.Tag):com.google.firebase.database.core.view.QuerySpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.core.Tag tagForQuery(com.google.firebase.database.core.view.QuerySpec r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<com.google.firebase.database.core.view.QuerySpec, com.google.firebase.database.core.Tag> r0 = r1.queryToTagMap
            java.lang.Object r2 = r0.get(r2)
            com.google.firebase.database.core.Tag r2 = (com.google.firebase.database.core.Tag) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.tagForQuery(com.google.firebase.database.core.view.QuerySpec):com.google.firebase.database.core.Tag");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.Node calcCompleteEventCacheFromRoot(com.google.firebase.database.core.Path r4, java.util.List<java.lang.Long> r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.core.SyncPoint> r0 = r3.syncPointTree
            java.lang.Object r0 = r0.getValue()
            com.google.firebase.database.core.SyncPoint r0 = (com.google.firebase.database.core.SyncPoint) r0
            if (r0 == 0) goto L18
            com.google.firebase.database.core.Path r1 = com.google.firebase.database.core.Path.getEmptyPath()
            com.google.firebase.database.snapshot.Node r0 = r0.getCompleteServerCache(r1)
            goto L19
        L18:
            r0 = 0
        L19:
            if (r0 == 0) goto L23
            com.google.firebase.database.core.WriteTree r1 = r3.pendingWriteTree
            r2 = 1
            com.google.firebase.database.snapshot.Node r4 = r1.calcCompleteEventCache(r4, r0, r5, r2)
            return r4
        L23:
            com.google.firebase.database.snapshot.Node r4 = r3.calcCompleteEventCache(r4, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.calcCompleteEventCacheFromRoot(com.google.firebase.database.core.Path, java.util.List):com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.Node calcCompleteEventCache(com.google.firebase.database.core.Path r7, java.util.List<java.lang.Long> r8) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.core.SyncPoint> r0 = r6.syncPointTree
            java.lang.Object r1 = r0.getValue()
            com.google.firebase.database.core.SyncPoint r1 = (com.google.firebase.database.core.SyncPoint) r1
            com.google.firebase.database.core.Path r1 = com.google.firebase.database.core.Path.getEmptyPath()
            r2 = 0
            r3 = r7
        L13:
            com.google.firebase.database.snapshot.ChildKey r4 = r3.getFront()
            com.google.firebase.database.core.Path r3 = r3.popFront()
            com.google.firebase.database.core.Path r1 = r1.child(r4)
            com.google.firebase.database.core.Path r5 = com.google.firebase.database.core.Path.getRelative(r1, r7)
            if (r4 == 0) goto L2a
            com.google.firebase.database.core.utilities.ImmutableTree r0 = r0.getChild(r4)
            goto L2e
        L2a:
            com.google.firebase.database.core.utilities.ImmutableTree r0 = com.google.firebase.database.core.utilities.ImmutableTree.emptyInstance()
        L2e:
            java.lang.Object r4 = r0.getValue()
            com.google.firebase.database.core.SyncPoint r4 = (com.google.firebase.database.core.SyncPoint) r4
            if (r4 == 0) goto L3a
            com.google.firebase.database.snapshot.Node r2 = r4.getCompleteServerCache(r5)
        L3a:
            boolean r4 = r3.isEmpty()
            if (r4 != 0) goto L42
            if (r2 == 0) goto L13
        L42:
            com.google.firebase.database.core.WriteTree r0 = r6.pendingWriteTree
            r1 = 1
            com.google.firebase.database.snapshot.Node r7 = r0.calcCompleteEventCache(r7, r2, r8, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.calcCompleteEventCache(com.google.firebase.database.core.Path, java.util.List):com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.core.Tag getNextQueryTag() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Tag r0 = new com.google.firebase.database.core.Tag
            long r1 = r5.nextQueryTag
            r3 = 1
            long r3 = r3 + r1
            r5.nextQueryTag = r3
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.getNextQueryTag():com.google.firebase.database.core.Tag");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.List<com.google.firebase.database.core.view.Event> applyOperationToSyncPoints(com.google.firebase.database.core.operation.Operation r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.core.SyncPoint> r0 = r3.syncPointTree
            com.google.firebase.database.core.WriteTree r1 = r3.pendingWriteTree
            com.google.firebase.database.core.Path r2 = com.google.firebase.database.core.Path.getEmptyPath()
            com.google.firebase.database.core.WriteTreeRef r1 = r1.childWrites(r2)
            r2 = 0
            java.util.List r4 = r3.applyOperationHelper(r4, r0, r2, r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.applyOperationToSyncPoints(com.google.firebase.database.core.operation.Operation):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.List<com.google.firebase.database.core.view.Event> applyOperationHelper(com.google.firebase.database.core.operation.Operation r6, com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.core.SyncPoint> r7, com.google.firebase.database.snapshot.Node r8, com.google.firebase.database.core.WriteTreeRef r9) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Path r0 = r6.getPath()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L14
            java.util.List r6 = r5.applyOperationDescendantsHelper(r6, r7, r8, r9)
            return r6
        L14:
            java.lang.Object r0 = r7.getValue()
            com.google.firebase.database.core.SyncPoint r0 = (com.google.firebase.database.core.SyncPoint) r0
            if (r8 != 0) goto L26
            if (r0 == 0) goto L26
            com.google.firebase.database.core.Path r8 = com.google.firebase.database.core.Path.getEmptyPath()
            com.google.firebase.database.snapshot.Node r8 = r0.getCompleteServerCache(r8)
        L26:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.google.firebase.database.core.Path r2 = r6.getPath()
            com.google.firebase.database.snapshot.ChildKey r2 = r2.getFront()
            com.google.firebase.database.core.operation.Operation r3 = r6.operationForChild(r2)
            com.google.firebase.database.collection.ImmutableSortedMap r7 = r7.getChildren()
            java.lang.Object r7 = r7.get(r2)
            com.google.firebase.database.core.utilities.ImmutableTree r7 = (com.google.firebase.database.core.utilities.ImmutableTree) r7
            if (r7 == 0) goto L58
            if (r3 == 0) goto L58
            if (r8 == 0) goto L4c
            com.google.firebase.database.snapshot.Node r4 = r8.getImmediateChild(r2)
            goto L4d
        L4c:
            r4 = 0
        L4d:
            com.google.firebase.database.core.WriteTreeRef r2 = r9.child(r2)
            java.util.List r7 = r5.applyOperationHelper(r3, r7, r4, r2)
            r1.addAll(r7)
        L58:
            if (r0 == 0) goto L61
            java.util.List r6 = r0.applyOperation(r6, r9, r8)
            r1.addAll(r6)
        L61:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.applyOperationHelper(com.google.firebase.database.core.operation.Operation, com.google.firebase.database.core.utilities.ImmutableTree, com.google.firebase.database.snapshot.Node, com.google.firebase.database.core.WriteTreeRef):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.List<com.google.firebase.database.core.view.Event> applyOperationDescendantsHelper(com.google.firebase.database.core.operation.Operation r10, com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.core.SyncPoint> r11, com.google.firebase.database.snapshot.Node r12, com.google.firebase.database.core.WriteTreeRef r13) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r11.getValue()
            com.google.firebase.database.core.SyncPoint r0 = (com.google.firebase.database.core.SyncPoint) r0
            if (r12 != 0) goto L17
            if (r0 == 0) goto L17
            com.google.firebase.database.core.Path r12 = com.google.firebase.database.core.Path.getEmptyPath()
            com.google.firebase.database.snapshot.Node r12 = r0.getCompleteServerCache(r12)
        L17:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            com.google.firebase.database.collection.ImmutableSortedMap r11 = r11.getChildren()
            com.google.firebase.database.core.SyncTree$16 r8 = new com.google.firebase.database.core.SyncTree$16
            r1 = r8
            r2 = r9
            r3 = r12
            r4 = r13
            r5 = r10
            r6 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            r11.inOrderTraversal(r8)
            if (r0 == 0) goto L37
            java.util.List r10 = r0.applyOperation(r10, r13, r12)
            r7.addAll(r10)
        L37:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.applyOperationDescendantsHelper(com.google.firebase.database.core.operation.Operation, com.google.firebase.database.core.utilities.ImmutableTree, com.google.firebase.database.snapshot.Node, com.google.firebase.database.core.WriteTreeRef):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.core.SyncPoint> getSyncPointTree() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.ImmutableTree<com.google.firebase.database.core.SyncPoint> r0 = r1.syncPointTree
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncTree.getSyncPointTree():com.google.firebase.database.core.utilities.ImmutableTree");
    }
}
