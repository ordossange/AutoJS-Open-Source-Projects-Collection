package com.google.firebase.database.core;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.Transaction;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.database.connection.PersistentConnection;
import com.google.firebase.database.core.utilities.OffsetClock;
import com.google.firebase.database.core.utilities.Tree;
import com.google.firebase.database.core.view.EventRaiser;
import com.google.firebase.database.logging.LogWrapper;
import com.google.firebase.database.snapshot.Node;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Repo implements PersistentConnection.Delegate {
    private static final int GET_TIMEOUT_MS = 3000;
    private static final String INTERRUPT_REASON = "repo_interrupt";
    private static final int TRANSACTION_MAX_RETRIES = 25;
    private static final String TRANSACTION_OVERRIDE_BY_SET = "overriddenBySet";
    private static final String TRANSACTION_TOO_MANY_RETRIES = "maxretries";
    private PersistentConnection connection;
    private final Context ctx;
    private final LogWrapper dataLogger;
    public long dataUpdateCount;
    private FirebaseDatabase database;
    private final EventRaiser eventRaiser;
    private boolean hijackHash;
    private SnapshotHolder infoData;
    private SyncTree infoSyncTree;
    private boolean loggedTransactionPersistenceWarning;
    private long nextWriteId;
    private SparseSnapshotTree onDisconnect;
    private final LogWrapper operationLogger;
    private final RepoInfo repoInfo;
    private final OffsetClock serverClock;
    private SyncTree serverSyncTree;
    private final LogWrapper transactionLogger;
    private long transactionOrder;
    private Tree<List<TransactionData>> transactionQueueTree;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$000(com.google.firebase.database.core.Repo r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.deferredInitialization()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.access$000(com.google.firebase.database.core.Repo):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.logging.LogWrapper access$100(com.google.firebase.database.core.Repo r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.logging.LogWrapper r1 = r1.operationLogger
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.access$100(com.google.firebase.database.core.Repo):com.google.firebase.database.logging.LogWrapper");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.core.Context access$1000(com.google.firebase.database.core.Repo r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Context r1 = r1.ctx
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.access$1000(com.google.firebase.database.core.Repo):com.google.firebase.database.core.Context");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.core.SparseSnapshotTree access$1100(com.google.firebase.database.core.Repo r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.SparseSnapshotTree r1 = r1.onDisconnect
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.access$1100(com.google.firebase.database.core.Repo):com.google.firebase.database.core.SparseSnapshotTree");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.core.Path access$1200(com.google.firebase.database.core.Repo r1, com.google.firebase.database.core.Path r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Path r1 = r1.abortTransactions(r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.access$1200(com.google.firebase.database.core.Repo, com.google.firebase.database.core.Path, int):com.google.firebase.database.core.Path");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.core.Path access$1300(com.google.firebase.database.core.Repo r1, com.google.firebase.database.core.Path r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Path r1 = r1.rerunTransactions(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.access$1300(com.google.firebase.database.core.Repo, com.google.firebase.database.core.Path):com.google.firebase.database.core.Path");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.connection.PersistentConnection access$200(com.google.firebase.database.core.Repo r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.connection.PersistentConnection r1 = r1.connection
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.access$200(com.google.firebase.database.core.Repo):com.google.firebase.database.connection.PersistentConnection");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$2000(com.google.firebase.database.core.Repo r1, com.google.firebase.database.core.utilities.Tree r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.sendReadyTransactions(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.access$2000(com.google.firebase.database.core.Repo, com.google.firebase.database.core.utilities.Tree):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.core.utilities.OffsetClock access$2300(com.google.firebase.database.core.Repo r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.OffsetClock r1 = r1.serverClock
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.access$2300(com.google.firebase.database.core.Repo):com.google.firebase.database.core.utilities.OffsetClock");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.core.utilities.Tree access$2600(com.google.firebase.database.core.Repo r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.Tree<java.util.List<com.google.firebase.database.core.Repo$TransactionData>> r1 = r1.transactionQueueTree
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.access$2600(com.google.firebase.database.core.Repo):com.google.firebase.database.core.utilities.Tree");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$2700(com.google.firebase.database.core.Repo r1, com.google.firebase.database.core.utilities.Tree r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.pruneCompletedTransactions(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.access$2700(com.google.firebase.database.core.Repo, com.google.firebase.database.core.utilities.Tree):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$2800(com.google.firebase.database.core.Repo r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.sendAllReadyTransactions()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.access$2800(com.google.firebase.database.core.Repo):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.core.SnapshotHolder access$300(com.google.firebase.database.core.Repo r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.SnapshotHolder r1 = r1.infoData
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.access$300(com.google.firebase.database.core.Repo):com.google.firebase.database.core.SnapshotHolder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$3100(com.google.firebase.database.core.Repo r1, java.util.List r2, com.google.firebase.database.core.utilities.Tree r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.aggregateTransactionQueues(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.access$3100(com.google.firebase.database.core.Repo, java.util.List, com.google.firebase.database.core.utilities.Tree):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$3200(com.google.firebase.database.core.Repo r1, com.google.firebase.database.core.utilities.Tree r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.abortTransactionsAtNode(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.access$3200(com.google.firebase.database.core.Repo, com.google.firebase.database.core.utilities.Tree, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.core.SyncTree access$400(com.google.firebase.database.core.Repo r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.SyncTree r1 = r1.infoSyncTree
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.access$400(com.google.firebase.database.core.Repo):com.google.firebase.database.core.SyncTree");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$500(com.google.firebase.database.core.Repo r1, java.util.List r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.postEvents(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.access$500(com.google.firebase.database.core.Repo, java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.DatabaseError access$600(java.lang.String r1, java.lang.String r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.DatabaseError r1 = fromErrorCode(r1, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.access$600(java.lang.String, java.lang.String):com.google.firebase.database.DatabaseError");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$700(com.google.firebase.database.core.Repo r1, java.lang.String r2, com.google.firebase.database.core.Path r3, com.google.firebase.database.DatabaseError r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.warnIfWriteFailed(r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.access$700(com.google.firebase.database.core.Repo, java.lang.String, com.google.firebase.database.core.Path, com.google.firebase.database.DatabaseError):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$800(com.google.firebase.database.core.Repo r1, long r2, com.google.firebase.database.core.Path r4, com.google.firebase.database.DatabaseError r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.ackWriteAndRerunTransactions(r2, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.access$800(com.google.firebase.database.core.Repo, long, com.google.firebase.database.core.Path, com.google.firebase.database.DatabaseError):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.core.SyncTree access$900(com.google.firebase.database.core.Repo r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.SyncTree r1 = r1.serverSyncTree
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.access$900(com.google.firebase.database.core.Repo):com.google.firebase.database.core.SyncTree");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    Repo(com.google.firebase.database.core.RepoInfo r7, com.google.firebase.database.core.Context r8, com.google.firebase.database.FirebaseDatabase r9) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r6.<init>()
            com.google.firebase.database.core.utilities.OffsetClock r0 = new com.google.firebase.database.core.utilities.OffsetClock
            com.google.firebase.database.core.utilities.DefaultClock r1 = new com.google.firebase.database.core.utilities.DefaultClock
            r1.<init>()
            r2 = 0
            r0.<init>(r1, r2)
            r6.serverClock = r0
            r0 = 0
            r6.hijackHash = r0
            r6.dataUpdateCount = r2
            r4 = 1
            r6.nextWriteId = r4
            r6.loggedTransactionPersistenceWarning = r0
            r6.transactionOrder = r2
            r6.repoInfo = r7
            r6.ctx = r8
            r6.database = r9
            java.lang.String r7 = "RepoOperation"
            com.google.firebase.database.logging.LogWrapper r7 = r8.getLogger(r7)
            r6.operationLogger = r7
            java.lang.String r7 = "Transaction"
            com.google.firebase.database.logging.LogWrapper r7 = r8.getLogger(r7)
            r6.transactionLogger = r7
            java.lang.String r7 = "DataOperation"
            com.google.firebase.database.logging.LogWrapper r7 = r8.getLogger(r7)
            r6.dataLogger = r7
            com.google.firebase.database.core.view.EventRaiser r7 = new com.google.firebase.database.core.view.EventRaiser
            r7.<init>(r8)
            r6.eventRaiser = r7
            com.google.firebase.database.core.Repo$1 r7 = new com.google.firebase.database.core.Repo$1
            r7.<init>(r6)
            r6.scheduleNow(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.<init>(com.google.firebase.database.core.RepoInfo, com.google.firebase.database.core.Context, com.google.firebase.database.FirebaseDatabase):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void deferredInitialization() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.connection.HostInfo r0 = new com.google.firebase.database.connection.HostInfo
            com.google.firebase.database.core.RepoInfo r1 = r5.repoInfo
            java.lang.String r1 = r1.host
            com.google.firebase.database.core.RepoInfo r2 = r5.repoInfo
            java.lang.String r2 = r2.namespace
            com.google.firebase.database.core.RepoInfo r3 = r5.repoInfo
            boolean r3 = r3.secure
            r0.<init>(r1, r2, r3)
            com.google.firebase.database.core.Context r1 = r5.ctx
            com.google.firebase.database.connection.PersistentConnection r0 = r1.newPersistentConnection(r0, r5)
            r5.connection = r0
            com.google.firebase.database.core.Context r0 = r5.ctx
            com.google.firebase.database.core.TokenProvider r0 = r0.getAuthTokenProvider()
            com.google.firebase.database.core.Context r1 = r5.ctx
            com.google.firebase.database.core.RunLoop r1 = r1.getRunLoop()
            com.google.firebase.database.core.utilities.DefaultRunLoop r1 = (com.google.firebase.database.core.utilities.DefaultRunLoop) r1
            java.util.concurrent.ScheduledExecutorService r1 = r1.getExecutorService()
            com.google.firebase.database.core.Repo$2 r2 = new com.google.firebase.database.core.Repo$2
            r2.<init>(r5)
            r0.addTokenChangeListener(r1, r2)
            com.google.firebase.database.core.Context r0 = r5.ctx
            com.google.firebase.database.core.TokenProvider r0 = r0.getAppCheckTokenProvider()
            com.google.firebase.database.core.Context r1 = r5.ctx
            com.google.firebase.database.core.RunLoop r1 = r1.getRunLoop()
            com.google.firebase.database.core.utilities.DefaultRunLoop r1 = (com.google.firebase.database.core.utilities.DefaultRunLoop) r1
            java.util.concurrent.ScheduledExecutorService r1 = r1.getExecutorService()
            com.google.firebase.database.core.Repo$3 r2 = new com.google.firebase.database.core.Repo$3
            r2.<init>(r5)
            r0.addTokenChangeListener(r1, r2)
            com.google.firebase.database.connection.PersistentConnection r0 = r5.connection
            r0.initialize()
            com.google.firebase.database.core.Context r0 = r5.ctx
            com.google.firebase.database.core.RepoInfo r1 = r5.repoInfo
            java.lang.String r1 = r1.host
            com.google.firebase.database.core.persistence.PersistenceManager r0 = r0.getPersistenceManager(r1)
            com.google.firebase.database.core.SnapshotHolder r1 = new com.google.firebase.database.core.SnapshotHolder
            r1.<init>()
            r5.infoData = r1
            com.google.firebase.database.core.SparseSnapshotTree r1 = new com.google.firebase.database.core.SparseSnapshotTree
            r1.<init>()
            r5.onDisconnect = r1
            com.google.firebase.database.core.utilities.Tree r1 = new com.google.firebase.database.core.utilities.Tree
            r1.<init>()
            r5.transactionQueueTree = r1
            com.google.firebase.database.core.SyncTree r1 = new com.google.firebase.database.core.SyncTree
            com.google.firebase.database.core.Context r2 = r5.ctx
            com.google.firebase.database.core.persistence.NoopPersistenceManager r3 = new com.google.firebase.database.core.persistence.NoopPersistenceManager
            r3.<init>()
            com.google.firebase.database.core.Repo$4 r4 = new com.google.firebase.database.core.Repo$4
            r4.<init>(r5)
            r1.<init>(r2, r3, r4)
            r5.infoSyncTree = r1
            com.google.firebase.database.core.SyncTree r1 = new com.google.firebase.database.core.SyncTree
            com.google.firebase.database.core.Context r2 = r5.ctx
            com.google.firebase.database.core.Repo$5 r3 = new com.google.firebase.database.core.Repo$5
            r3.<init>(r5)
            r1.<init>(r2, r0, r3)
            r5.serverSyncTree = r1
            r5.restoreWrites(r0)
            com.google.firebase.database.snapshot.ChildKey r0 = com.google.firebase.database.core.Constants.DOT_INFO_AUTHENTICATED
            r1 = 0
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r5.updateInfo(r0, r1)
            com.google.firebase.database.snapshot.ChildKey r0 = com.google.firebase.database.core.Constants.DOT_INFO_CONNECTED
            r5.updateInfo(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.deferredInitialization():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void restoreWrites(com.google.firebase.database.core.persistence.PersistenceManager r18) {
        /*
            Method dump skipped, instruction units count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.restoreWrites(com.google.firebase.database.core.persistence.PersistenceManager):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.FirebaseDatabase getDatabase() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.FirebaseDatabase r0 = r1.database
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.getDatabase():com.google.firebase.database.FirebaseDatabase");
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
            com.google.firebase.database.core.RepoInfo r0 = r1.repoInfo
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.toString():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.RepoInfo getRepoInfo() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.RepoInfo r0 = r1.repoInfo
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.getRepoInfo():com.google.firebase.database.core.RepoInfo");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void scheduleNow(java.lang.Runnable r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Context r0 = r1.ctx
            r0.requireStarted()
            com.google.firebase.database.core.Context r0 = r1.ctx
            com.google.firebase.database.core.RunLoop r0 = r0.getRunLoop()
            r0.scheduleNow(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.scheduleNow(java.lang.Runnable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void scheduleDelayed(java.lang.Runnable r2, long r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Context r0 = r1.ctx
            r0.requireStarted()
            com.google.firebase.database.core.Context r0 = r1.ctx
            com.google.firebase.database.core.RunLoop r0 = r0.getRunLoop()
            r0.schedule(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.scheduleDelayed(java.lang.Runnable, long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void postEvent(java.lang.Runnable r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Context r0 = r1.ctx
            r0.requireStarted()
            com.google.firebase.database.core.Context r0 = r1.ctx
            com.google.firebase.database.core.EventTarget r0 = r0.getEventTarget()
            r0.postEvent(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.postEvent(java.lang.Runnable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void postEvents(java.util.List<? extends com.google.firebase.database.core.view.Event> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L10
            com.google.firebase.database.core.view.EventRaiser r0 = r1.eventRaiser
            r0.raiseEvents(r2)
        L10:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.postEvents(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public long getServerTime() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.OffsetClock r0 = r2.serverClock
            long r0 = r0.millis()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.getServerTime():long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean hasListeners() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.SyncTree r0 = r1.infoSyncTree
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L18
            com.google.firebase.database.core.SyncTree r0 = r1.serverSyncTree
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L16
            goto L18
        L16:
            r0 = 0
            goto L19
        L18:
            r0 = 1
        L19:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.hasListeners():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.connection.PersistentConnection.Delegate
    public void onDataUpdate(java.util.List<java.lang.String> r6, java.lang.Object r7, boolean r8, java.lang.Long r9) {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.onDataUpdate(java.util.List, java.lang.Object, boolean, java.lang.Long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.connection.PersistentConnection.Delegate
    public void onRangeMergeUpdate(java.util.List<java.lang.String> r6, java.util.List<com.google.firebase.database.connection.RangeMerge> r7, java.lang.Long r8) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Path r0 = new com.google.firebase.database.core.Path
            r0.<init>(r6)
            com.google.firebase.database.logging.LogWrapper r6 = r5.operationLogger
            boolean r6 = r6.logsDebug()
            r1 = 0
            java.lang.String r2 = "onRangeMergeUpdate: "
            if (r6 == 0) goto L29
            com.google.firebase.database.logging.LogWrapper r6 = r5.operationLogger
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r2)
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r3 = r3.toString()
            java.lang.Object[] r4 = new java.lang.Object[r1]
            r6.debug(r3, r4)
        L29:
            com.google.firebase.database.logging.LogWrapper r6 = r5.dataLogger
            boolean r6 = r6.logsDebug()
            if (r6 == 0) goto L4f
            com.google.firebase.database.logging.LogWrapper r6 = r5.operationLogger
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r2)
            java.lang.StringBuilder r2 = r3.append(r0)
            java.lang.String r3 = " "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r7)
            java.lang.String r2 = r2.toString()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r6.debug(r2, r1)
        L4f:
            long r1 = r5.dataUpdateCount
            r3 = 1
            long r1 = r1 + r3
            r5.dataUpdateCount = r1
            java.util.ArrayList r6 = new java.util.ArrayList
            int r1 = r7.size()
            r6.<init>(r1)
            java.util.Iterator r7 = r7.iterator()
        L63:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L78
            java.lang.Object r1 = r7.next()
            com.google.firebase.database.connection.RangeMerge r1 = (com.google.firebase.database.connection.RangeMerge) r1
            com.google.firebase.database.snapshot.RangeMerge r2 = new com.google.firebase.database.snapshot.RangeMerge
            r2.<init>(r1)
            r6.add(r2)
            goto L63
        L78:
            if (r8 == 0) goto L8a
            com.google.firebase.database.core.SyncTree r7 = r5.serverSyncTree
            com.google.firebase.database.core.Tag r1 = new com.google.firebase.database.core.Tag
            long r2 = r8.longValue()
            r1.<init>(r2)
            java.util.List r6 = r7.applyTaggedRangeMerges(r0, r6, r1)
            goto L90
        L8a:
            com.google.firebase.database.core.SyncTree r7 = r5.serverSyncTree
            java.util.List r6 = r7.applyServerRangeMerges(r0, r6)
        L90:
            int r7 = r6.size()
            if (r7 <= 0) goto L99
            r5.rerunTransactions(r0)
        L99:
            r5.postEvents(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.onRangeMergeUpdate(java.util.List, java.util.List, java.lang.Long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void callOnComplete(com.google.firebase.database.DatabaseReference.CompletionListener r2, com.google.firebase.database.DatabaseError r3, com.google.firebase.database.core.Path r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto L28
            com.google.firebase.database.snapshot.ChildKey r0 = r4.getBack()
            if (r0 == 0) goto L1c
            boolean r0 = r0.isPriorityChildName()
            if (r0 == 0) goto L1c
            com.google.firebase.database.core.Path r4 = r4.getParent()
            com.google.firebase.database.DatabaseReference r4 = com.google.firebase.database.InternalHelpers.createReference(r1, r4)
            goto L20
        L1c:
            com.google.firebase.database.DatabaseReference r4 = com.google.firebase.database.InternalHelpers.createReference(r1, r4)
        L20:
            com.google.firebase.database.core.Repo$7 r0 = new com.google.firebase.database.core.Repo$7
            r0.<init>(r1, r2, r3, r4)
            r1.postEvent(r0)
        L28:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.callOnComplete(com.google.firebase.database.DatabaseReference$CompletionListener, com.google.firebase.database.DatabaseError, com.google.firebase.database.core.Path):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void ackWriteAndRerunTransactions(long r8, com.google.firebase.database.core.Path r10, com.google.firebase.database.DatabaseError r11) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r11 == 0) goto L10
            int r0 = r11.getCode()
            r1 = -25
            if (r0 != r1) goto L10
            goto L2e
        L10:
            r0 = 1
            if (r11 != 0) goto L15
            r11 = r0
            goto L16
        L15:
            r11 = 0
        L16:
            com.google.firebase.database.core.SyncTree r1 = r7.serverSyncTree
            r4 = r11 ^ 1
            r5 = 1
            com.google.firebase.database.core.utilities.OffsetClock r6 = r7.serverClock
            r2 = r8
            java.util.List r8 = r1.ackUserWrite(r2, r4, r5, r6)
            int r9 = r8.size()
            if (r9 <= 0) goto L2b
            r7.rerunTransactions(r10)
        L2b:
            r7.postEvents(r8)
        L2e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.ackWriteAndRerunTransactions(long, com.google.firebase.database.core.Path, com.google.firebase.database.DatabaseError):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setValue(com.google.firebase.database.core.Path r13, com.google.firebase.database.snapshot.Node r14, com.google.firebase.database.DatabaseReference.CompletionListener r15) {
        /*
            r12 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.logging.LogWrapper r0 = r12.operationLogger
            boolean r0 = r0.logsDebug()
            r1 = 0
            java.lang.String r2 = "set: "
            if (r0 == 0) goto L24
            com.google.firebase.database.logging.LogWrapper r0 = r12.operationLogger
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r2)
            java.lang.StringBuilder r3 = r3.append(r13)
            java.lang.String r3 = r3.toString()
            java.lang.Object[] r4 = new java.lang.Object[r1]
            r0.debug(r3, r4)
        L24:
            com.google.firebase.database.logging.LogWrapper r0 = r12.dataLogger
            boolean r0 = r0.logsDebug()
            if (r0 == 0) goto L4a
            com.google.firebase.database.logging.LogWrapper r0 = r12.dataLogger
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r2)
            java.lang.StringBuilder r2 = r3.append(r13)
            java.lang.String r3 = " "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r14)
            java.lang.String r2 = r2.toString()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r0.debug(r2, r1)
        L4a:
            com.google.firebase.database.core.utilities.OffsetClock r0 = r12.serverClock
            java.util.Map r0 = com.google.firebase.database.core.ServerValues.generateServerValues(r0)
            com.google.firebase.database.core.SyncTree r1 = r12.serverSyncTree
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            com.google.firebase.database.snapshot.Node r1 = r1.calcCompleteEventCache(r13, r2)
            com.google.firebase.database.snapshot.Node r5 = com.google.firebase.database.core.ServerValues.resolveDeferredValueSnapshot(r14, r1, r0)
            long r0 = r12.getNextWriteId()
            com.google.firebase.database.core.SyncTree r2 = r12.serverSyncTree
            r8 = 1
            r9 = 1
            r3 = r13
            r4 = r14
            r6 = r0
            java.util.List r2 = r2.applyUserOverwrite(r3, r4, r5, r6, r8, r9)
            r12.postEvents(r2)
            com.google.firebase.database.connection.PersistentConnection r2 = r12.connection
            java.util.List r3 = r13.asList()
            r4 = 1
            java.lang.Object r14 = r14.getValue(r4)
            com.google.firebase.database.core.Repo$8 r4 = new com.google.firebase.database.core.Repo$8
            r6 = r4
            r7 = r12
            r8 = r13
            r9 = r0
            r11 = r15
            r6.<init>(r7, r8, r9, r11)
            r2.put(r3, r14, r4)
            r14 = -9
            com.google.firebase.database.core.Path r13 = r12.abortTransactions(r13, r14)
            r12.rerunTransactions(r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.setValue(com.google.firebase.database.core.Path, com.google.firebase.database.snapshot.Node, com.google.firebase.database.DatabaseReference$CompletionListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.android.gms.tasks.Task<com.google.firebase.database.DataSnapshot> getValue(com.google.firebase.database.Query r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.tasks.TaskCompletionSource r0 = new com.google.android.gms.tasks.TaskCompletionSource
            r0.<init>()
            com.google.firebase.database.core.Repo$9 r1 = new com.google.firebase.database.core.Repo$9
            r1.<init>(r2, r3, r0)
            r2.scheduleNow(r1)
            com.google.android.gms.tasks.Task r3 = r0.getTask()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.getValue(com.google.firebase.database.Query):com.google.android.gms.tasks.Task");
    }

    /* JADX INFO: renamed from: com.google.firebase.database.core.Repo$9, reason: invalid class name */
    class AnonymousClass9 implements Runnable {
        final /* synthetic */ Repo this$0;
        final /* synthetic */ Query val$query;
        final /* synthetic */ TaskCompletionSource val$source;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        AnonymousClass9(com.google.firebase.database.core.Repo r2, com.google.firebase.database.Query r3, com.google.android.gms.tasks.TaskCompletionSource r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.this$0 = r2
                r1.val$query = r3
                r1.val$source = r4
                r1.<init>()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.AnonymousClass9.<init>(com.google.firebase.database.core.Repo, com.google.firebase.database.Query, com.google.android.gms.tasks.TaskCompletionSource):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.lang.Runnable
        public void run() {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.core.Repo r0 = r6.this$0
                com.google.firebase.database.core.SyncTree r0 = com.google.firebase.database.core.Repo.access$900(r0)
                com.google.firebase.database.Query r1 = r6.val$query
                com.google.firebase.database.core.view.QuerySpec r1 = r1.getSpec()
                com.google.firebase.database.snapshot.Node r0 = r0.getServerValue(r1)
                if (r0 == 0) goto L2b
                com.google.android.gms.tasks.TaskCompletionSource r1 = r6.val$source
                com.google.firebase.database.Query r2 = r6.val$query
                com.google.firebase.database.DatabaseReference r2 = r2.getRef()
                com.google.firebase.database.snapshot.IndexedNode r0 = com.google.firebase.database.snapshot.IndexedNode.from(r0)
                com.google.firebase.database.DataSnapshot r0 = com.google.firebase.database.InternalHelpers.createDataSnapshot(r2, r0)
                r1.setResult(r0)
                return
            L2b:
                com.google.firebase.database.core.Repo r0 = r6.this$0
                com.google.firebase.database.core.SyncTree r0 = com.google.firebase.database.core.Repo.access$900(r0)
                com.google.firebase.database.Query r1 = r6.val$query
                com.google.firebase.database.core.view.QuerySpec r1 = r1.getSpec()
                r0.setQueryActive(r1)
                com.google.firebase.database.core.Repo r0 = r6.this$0
                com.google.firebase.database.core.SyncTree r0 = com.google.firebase.database.core.Repo.access$900(r0)
                com.google.firebase.database.Query r1 = r6.val$query
                com.google.firebase.database.DataSnapshot r0 = r0.persistenceServerCache(r1)
                boolean r1 = r0.exists()
                if (r1 == 0) goto L5a
                com.google.firebase.database.core.Repo r1 = r6.this$0
                com.google.android.gms.tasks.TaskCompletionSource r2 = r6.val$source
                com.google.firebase.database.core.Repo$9$$ExternalSyntheticLambda0 r3 = new com.google.firebase.database.core.Repo$9$$ExternalSyntheticLambda0
                r3.<init>(r2, r0)
                r4 = 3000(0xbb8, double:1.482E-320)
                r1.scheduleDelayed(r3, r4)
            L5a:
                com.google.firebase.database.core.Repo r1 = r6.this$0
                com.google.firebase.database.connection.PersistentConnection r1 = com.google.firebase.database.core.Repo.access$200(r1)
                com.google.firebase.database.Query r2 = r6.val$query
                com.google.firebase.database.core.Path r2 = r2.getPath()
                java.util.List r2 = r2.asList()
                com.google.firebase.database.Query r3 = r6.val$query
                com.google.firebase.database.core.view.QuerySpec r3 = r3.getSpec()
                com.google.firebase.database.core.view.QueryParams r3 = r3.getParams()
                java.util.Map r3 = r3.getWireProtocolParams()
                com.google.android.gms.tasks.Task r1 = r1.get(r2, r3)
                com.google.firebase.database.core.Repo r2 = r6.this$0
                com.google.firebase.database.core.Context r2 = com.google.firebase.database.core.Repo.access$1000(r2)
                com.google.firebase.database.core.RunLoop r2 = r2.getRunLoop()
                com.google.firebase.database.core.utilities.DefaultRunLoop r2 = (com.google.firebase.database.core.utilities.DefaultRunLoop) r2
                java.util.concurrent.ScheduledExecutorService r2 = r2.getExecutorService()
                com.google.android.gms.tasks.TaskCompletionSource r3 = r6.val$source
                com.google.firebase.database.Query r4 = r6.val$query
                com.google.firebase.database.core.Repo$9$$ExternalSyntheticLambda1 r5 = new com.google.firebase.database.core.Repo$9$$ExternalSyntheticLambda1
                r5.<init>(r6, r3, r0, r4)
                r1.addOnCompleteListener(r2, r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.AnonymousClass9.run():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ void lambda$run$0(com.google.android.gms.tasks.TaskCompletionSource r1, com.google.firebase.database.DataSnapshot r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.trySetResult(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.AnonymousClass9.lambda$run$0(com.google.android.gms.tasks.TaskCompletionSource, com.google.firebase.database.DataSnapshot):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: lambda$run$1$com-google-firebase-database-core-Repo$9, reason: not valid java name */
        /* synthetic */ void m94lambda$run$1$comgooglefirebasedatabasecoreRepo$9(com.google.android.gms.tasks.TaskCompletionSource r3, com.google.firebase.database.DataSnapshot r4, com.google.firebase.database.Query r5, com.google.android.gms.tasks.Task r6) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.android.gms.tasks.Task r0 = r3.getTask()
                boolean r0 = r0.isComplete()
                if (r0 == 0) goto L10
                return
            L10:
                boolean r0 = r6.isSuccessful()
                if (r0 != 0) goto L2e
                boolean r0 = r4.exists()
                if (r0 == 0) goto L20
                r3.setResult(r4)
                goto L5e
            L20:
                java.lang.Exception r4 = r6.getException()
                java.lang.Object r4 = java.util.Objects.requireNonNull(r4)
                java.lang.Exception r4 = (java.lang.Exception) r4
                r3.setException(r4)
                goto L5e
            L2e:
                java.lang.Object r4 = r6.getResult()
                com.google.firebase.database.snapshot.Node r4 = com.google.firebase.database.snapshot.NodeUtilities.NodeFromJSON(r4)
                com.google.firebase.database.core.Repo r6 = r2.this$0
                com.google.firebase.database.core.SyncTree r0 = com.google.firebase.database.core.Repo.access$900(r6)
                com.google.firebase.database.core.Path r1 = r5.getPath()
                java.util.List r0 = r0.applyServerOverwrite(r1, r4)
                com.google.firebase.database.core.Repo.access$500(r6, r0)
                com.google.firebase.database.DatabaseReference r6 = r5.getRef()
                com.google.firebase.database.core.view.QuerySpec r0 = r5.getSpec()
                com.google.firebase.database.snapshot.Index r0 = r0.getIndex()
                com.google.firebase.database.snapshot.IndexedNode r4 = com.google.firebase.database.snapshot.IndexedNode.from(r4, r0)
                com.google.firebase.database.DataSnapshot r4 = com.google.firebase.database.InternalHelpers.createDataSnapshot(r6, r4)
                r3.setResult(r4)
            L5e:
                com.google.firebase.database.core.Repo r3 = r2.this$0
                com.google.firebase.database.core.SyncTree r3 = com.google.firebase.database.core.Repo.access$900(r3)
                com.google.firebase.database.core.view.QuerySpec r4 = r5.getSpec()
                r3.setQueryInactive(r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.AnonymousClass9.m94lambda$run$1$comgooglefirebasedatabasecoreRepo$9(com.google.android.gms.tasks.TaskCompletionSource, com.google.firebase.database.DataSnapshot, com.google.firebase.database.Query, com.google.android.gms.tasks.Task):void");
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
    public void updateChildren(com.google.firebase.database.core.Path r19, com.google.firebase.database.core.CompoundWrite r20, com.google.firebase.database.DatabaseReference.CompletionListener r21, java.util.Map<java.lang.String, java.lang.Object> r22) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.updateChildren(com.google.firebase.database.core.Path, com.google.firebase.database.core.CompoundWrite, com.google.firebase.database.DatabaseReference$CompletionListener, java.util.Map):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void purgeOutstandingWrites() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.logging.LogWrapper r0 = r3.operationLogger
            boolean r0 = r0.logsDebug()
            if (r0 == 0) goto L17
            com.google.firebase.database.logging.LogWrapper r0 = r3.operationLogger
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r2 = "Purging writes"
            r0.debug(r2, r1)
        L17:
            com.google.firebase.database.core.SyncTree r0 = r3.serverSyncTree
            java.util.List r0 = r0.removeAllWrites()
            r3.postEvents(r0)
            com.google.firebase.database.core.Path r0 = com.google.firebase.database.core.Path.getEmptyPath()
            r1 = -25
            r3.abortTransactions(r0, r1)
            com.google.firebase.database.connection.PersistentConnection r0 = r3.connection
            r0.purgeOutstandingWrites()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.purgeOutstandingWrites():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void removeEventCallback(com.google.firebase.database.core.EventRegistration r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.ChildKey r0 = com.google.firebase.database.core.Constants.DOT_INFO
            com.google.firebase.database.core.view.QuerySpec r1 = r3.getQuerySpec()
            com.google.firebase.database.core.Path r1 = r1.getPath()
            com.google.firebase.database.snapshot.ChildKey r1 = r1.getFront()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L20
            com.google.firebase.database.core.SyncTree r0 = r2.infoSyncTree
            java.util.List r3 = r0.removeEventRegistration(r3)
            goto L26
        L20:
            com.google.firebase.database.core.SyncTree r0 = r2.serverSyncTree
            java.util.List r3 = r0.removeEventRegistration(r3)
        L26:
            r2.postEvents(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.removeEventCallback(com.google.firebase.database.core.EventRegistration):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onDisconnectSetValue(com.google.firebase.database.core.Path r5, com.google.firebase.database.snapshot.Node r6, com.google.firebase.database.DatabaseReference.CompletionListener r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.connection.PersistentConnection r0 = r4.connection
            java.util.List r1 = r5.asList()
            r2 = 1
            java.lang.Object r2 = r6.getValue(r2)
            com.google.firebase.database.core.Repo$11 r3 = new com.google.firebase.database.core.Repo$11
            r3.<init>(r4, r5, r6, r7)
            r0.onDisconnectPut(r1, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.onDisconnectSetValue(com.google.firebase.database.core.Path, com.google.firebase.database.snapshot.Node, com.google.firebase.database.DatabaseReference$CompletionListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onDisconnectUpdate(com.google.firebase.database.core.Path r4, java.util.Map<com.google.firebase.database.core.Path, com.google.firebase.database.snapshot.Node> r5, com.google.firebase.database.DatabaseReference.CompletionListener r6, java.util.Map<java.lang.String, java.lang.Object> r7) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.connection.PersistentConnection r0 = r3.connection
            java.util.List r1 = r4.asList()
            com.google.firebase.database.core.Repo$12 r2 = new com.google.firebase.database.core.Repo$12
            r2.<init>(r3, r4, r5, r6)
            r0.onDisconnectMerge(r1, r7, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.onDisconnectUpdate(com.google.firebase.database.core.Path, java.util.Map, com.google.firebase.database.DatabaseReference$CompletionListener, java.util.Map):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onDisconnectCancel(com.google.firebase.database.core.Path r4, com.google.firebase.database.DatabaseReference.CompletionListener r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.connection.PersistentConnection r0 = r3.connection
            java.util.List r1 = r4.asList()
            com.google.firebase.database.core.Repo$13 r2 = new com.google.firebase.database.core.Repo$13
            r2.<init>(r3, r4, r5)
            r0.onDisconnectCancel(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.onDisconnectCancel(com.google.firebase.database.core.Path, com.google.firebase.database.DatabaseReference$CompletionListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.connection.PersistentConnection.Delegate
    public void onConnect() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.ChildKey r0 = com.google.firebase.database.core.Constants.DOT_INFO_CONNECTED
            r1 = 1
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r2.onServerInfoUpdate(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.onConnect():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.connection.PersistentConnection.Delegate
    public void onDisconnect() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.ChildKey r0 = com.google.firebase.database.core.Constants.DOT_INFO_CONNECTED
            r1 = 0
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r2.onServerInfoUpdate(r0, r1)
            r2.runOnDisconnectEvents()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.onDisconnect():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.connection.PersistentConnection.Delegate
    public void onConnectionStatus(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.ChildKey r0 = com.google.firebase.database.core.Constants.DOT_INFO_AUTHENTICATED
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r1.onServerInfoUpdate(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.onConnectionStatus(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onServerInfoUpdate(com.google.firebase.database.snapshot.ChildKey r2, java.lang.Object r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.updateInfo(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.onServerInfoUpdate(com.google.firebase.database.snapshot.ChildKey, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.connection.PersistentConnection.Delegate
    public void onServerInfoUpdate(java.util.Map<java.lang.String, java.lang.Object> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        Ld:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L2b
            java.lang.Object r0 = r3.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            com.google.firebase.database.snapshot.ChildKey r1 = com.google.firebase.database.snapshot.ChildKey.fromString(r1)
            java.lang.Object r0 = r0.getValue()
            r2.updateInfo(r1, r0)
            goto Ld
        L2b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.onServerInfoUpdate(java.util.Map):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void interrupt() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.connection.PersistentConnection r0 = r2.connection
            java.lang.String r1 = "repo_interrupt"
            r0.interrupt(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.interrupt():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void resume() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.connection.PersistentConnection r0 = r2.connection
            java.lang.String r1 = "repo_interrupt"
            r0.resume(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.resume():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addEventCallback(com.google.firebase.database.core.EventRegistration r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.QuerySpec r0 = r3.getQuerySpec()
            com.google.firebase.database.core.Path r0 = r0.getPath()
            com.google.firebase.database.snapshot.ChildKey r0 = r0.getFront()
            if (r0 == 0) goto L22
            com.google.firebase.database.snapshot.ChildKey r1 = com.google.firebase.database.core.Constants.DOT_INFO
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L22
            com.google.firebase.database.core.SyncTree r0 = r2.infoSyncTree
            java.util.List r3 = r0.addEventRegistration(r3)
            goto L28
        L22:
            com.google.firebase.database.core.SyncTree r0 = r2.serverSyncTree
            java.util.List r3 = r0.addEventRegistration(r3)
        L28:
            r2.postEvents(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.addEventCallback(com.google.firebase.database.core.EventRegistration):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void keepSynced(com.google.firebase.database.core.view.QuerySpec r3, boolean r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Path r0 = r3.getPath()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L22
            com.google.firebase.database.core.Path r0 = r3.getPath()
            com.google.firebase.database.snapshot.ChildKey r0 = r0.getFront()
            com.google.firebase.database.snapshot.ChildKey r1 = com.google.firebase.database.core.Constants.DOT_INFO
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L20
            goto L22
        L20:
            r0 = 0
            goto L23
        L22:
            r0 = 1
        L23:
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r0)
            com.google.firebase.database.core.SyncTree r0 = r2.serverSyncTree
            r0.keepSynced(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.keepSynced(com.google.firebase.database.core.view.QuerySpec, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.firebase.database.connection.PersistentConnection getConnection() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.connection.PersistentConnection r0 = r1.connection
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.getConnection():com.google.firebase.database.connection.PersistentConnection");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void updateInfo(com.google.firebase.database.snapshot.ChildKey r5, java.lang.Object r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.ChildKey r0 = com.google.firebase.database.core.Constants.DOT_INFO_SERVERTIME_OFFSET
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L19
            com.google.firebase.database.core.utilities.OffsetClock r0 = r4.serverClock
            r1 = r6
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            r0.setOffset(r1)
        L19:
            com.google.firebase.database.core.Path r0 = new com.google.firebase.database.core.Path
            r1 = 2
            com.google.firebase.database.snapshot.ChildKey[] r1 = new com.google.firebase.database.snapshot.ChildKey[r1]
            r2 = 0
            com.google.firebase.database.snapshot.ChildKey r3 = com.google.firebase.database.core.Constants.DOT_INFO
            r1[r2] = r3
            r2 = 1
            r1[r2] = r5
            r0.<init>(r1)
            com.google.firebase.database.snapshot.Node r5 = com.google.firebase.database.snapshot.NodeUtilities.NodeFromJSON(r6)     // Catch: com.google.firebase.database.DatabaseException -> L3c
            com.google.firebase.database.core.SnapshotHolder r6 = r4.infoData     // Catch: com.google.firebase.database.DatabaseException -> L3c
            r6.update(r0, r5)     // Catch: com.google.firebase.database.DatabaseException -> L3c
            com.google.firebase.database.core.SyncTree r6 = r4.infoSyncTree     // Catch: com.google.firebase.database.DatabaseException -> L3c
            java.util.List r5 = r6.applyServerOverwrite(r0, r5)     // Catch: com.google.firebase.database.DatabaseException -> L3c
            r4.postEvents(r5)     // Catch: com.google.firebase.database.DatabaseException -> L3c
            goto L44
        L3c:
            r5 = move-exception
            com.google.firebase.database.logging.LogWrapper r6 = r4.operationLogger
            java.lang.String r0 = "Failed to parse info update"
            r6.error(r0, r5)
        L44:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.updateInfo(com.google.firebase.database.snapshot.ChildKey, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private long getNextWriteId() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = r4.nextWriteId
            r2 = 1
            long r2 = r2 + r0
            r4.nextWriteId = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.getNextWriteId():long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void runOnDisconnectEvents() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.OffsetClock r0 = r5.serverClock
            java.util.Map r0 = com.google.firebase.database.core.ServerValues.generateServerValues(r0)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.google.firebase.database.core.SparseSnapshotTree r2 = r5.onDisconnect
            com.google.firebase.database.core.Path r3 = com.google.firebase.database.core.Path.getEmptyPath()
            com.google.firebase.database.core.Repo$14 r4 = new com.google.firebase.database.core.Repo$14
            r4.<init>(r5, r0, r1)
            r2.forEachTree(r3, r4)
            com.google.firebase.database.core.SparseSnapshotTree r0 = new com.google.firebase.database.core.SparseSnapshotTree
            r0.<init>()
            r5.onDisconnect = r0
            r5.postEvents(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.runOnDisconnectEvents():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void warnIfWriteFailed(java.lang.String r3, com.google.firebase.database.core.Path r4, com.google.firebase.database.DatabaseError r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r5 == 0) goto L44
            int r0 = r5.getCode()
            r1 = -1
            if (r0 == r1) goto L44
            int r0 = r5.getCode()
            r1 = -25
            if (r0 == r1) goto L44
            com.google.firebase.database.logging.LogWrapper r0 = r2.operationLogger
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r3 = r1.append(r3)
            java.lang.String r1 = " at "
            java.lang.StringBuilder r3 = r3.append(r1)
            java.lang.String r4 = r4.toString()
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r4 = " failed: "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r0.warn(r3)
        L44:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.warnIfWriteFailed(java.lang.String, com.google.firebase.database.core.Path, com.google.firebase.database.DatabaseError):void");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    private static final class TransactionStatus {
        private static final /* synthetic */ TransactionStatus[] $VALUES;
        public static final TransactionStatus COMPLETED;
        public static final TransactionStatus INITIALIZING;
        public static final TransactionStatus NEEDS_ABORT;
        public static final TransactionStatus RUN;
        public static final TransactionStatus SENT;
        public static final TransactionStatus SENT_NEEDS_ABORT;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private TransactionStatus(java.lang.String r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.TransactionStatus.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.google.firebase.database.core.Repo.TransactionStatus valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<com.google.firebase.database.core.Repo$TransactionStatus> r0 = com.google.firebase.database.core.Repo.TransactionStatus.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.google.firebase.database.core.Repo$TransactionStatus r1 = (com.google.firebase.database.core.Repo.TransactionStatus) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.TransactionStatus.valueOf(java.lang.String):com.google.firebase.database.core.Repo$TransactionStatus");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.google.firebase.database.core.Repo.TransactionStatus[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.core.Repo$TransactionStatus[] r0 = com.google.firebase.database.core.Repo.TransactionStatus.$VALUES
                java.lang.Object r0 = r0.clone()
                com.google.firebase.database.core.Repo$TransactionStatus[] r0 = (com.google.firebase.database.core.Repo.TransactionStatus[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.TransactionStatus.values():com.google.firebase.database.core.Repo$TransactionStatus[]");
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
                com.google.firebase.database.core.Repo$TransactionStatus r0 = new com.google.firebase.database.core.Repo$TransactionStatus
                java.lang.String r1 = "INITIALIZING"
                r2 = 0
                r0.<init>(r1, r2)
                com.google.firebase.database.core.Repo.TransactionStatus.INITIALIZING = r0
                com.google.firebase.database.core.Repo$TransactionStatus r1 = new com.google.firebase.database.core.Repo$TransactionStatus
                java.lang.String r2 = "RUN"
                r3 = 1
                r1.<init>(r2, r3)
                com.google.firebase.database.core.Repo.TransactionStatus.RUN = r1
                com.google.firebase.database.core.Repo$TransactionStatus r2 = new com.google.firebase.database.core.Repo$TransactionStatus
                java.lang.String r3 = "SENT"
                r4 = 2
                r2.<init>(r3, r4)
                com.google.firebase.database.core.Repo.TransactionStatus.SENT = r2
                com.google.firebase.database.core.Repo$TransactionStatus r3 = new com.google.firebase.database.core.Repo$TransactionStatus
                java.lang.String r4 = "COMPLETED"
                r5 = 3
                r3.<init>(r4, r5)
                com.google.firebase.database.core.Repo.TransactionStatus.COMPLETED = r3
                com.google.firebase.database.core.Repo$TransactionStatus r4 = new com.google.firebase.database.core.Repo$TransactionStatus
                java.lang.String r5 = "SENT_NEEDS_ABORT"
                r6 = 4
                r4.<init>(r5, r6)
                com.google.firebase.database.core.Repo.TransactionStatus.SENT_NEEDS_ABORT = r4
                com.google.firebase.database.core.Repo$TransactionStatus r5 = new com.google.firebase.database.core.Repo$TransactionStatus
                java.lang.String r6 = "NEEDS_ABORT"
                r7 = 5
                r5.<init>(r6, r7)
                com.google.firebase.database.core.Repo.TransactionStatus.NEEDS_ABORT = r5
                com.google.firebase.database.core.Repo$TransactionStatus[] r0 = new com.google.firebase.database.core.Repo.TransactionStatus[]{r0, r1, r2, r3, r4, r5}
                com.google.firebase.database.core.Repo.TransactionStatus.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.TransactionStatus.<clinit>():void");
        }
    }

    private static class TransactionData implements Comparable<TransactionData> {
        private DatabaseError abortReason;
        private boolean applyLocally;
        private Node currentInputSnapshot;
        private Node currentOutputSnapshotRaw;
        private Node currentOutputSnapshotResolved;
        private long currentWriteId;
        private Transaction.Handler handler;
        private long order;
        private ValueEventListener outstandingListener;
        private Path path;
        private int retryCount;
        private TransactionStatus status;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ TransactionData(com.google.firebase.database.core.Path r2, com.google.firebase.database.Transaction.Handler r3, com.google.firebase.database.ValueEventListener r4, com.google.firebase.database.core.Repo.TransactionStatus r5, boolean r6, long r7, com.google.firebase.database.core.Repo.AnonymousClass1 r9) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3, r4, r5, r6, r7)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.TransactionData.<init>(com.google.firebase.database.core.Path, com.google.firebase.database.Transaction$Handler, com.google.firebase.database.ValueEventListener, com.google.firebase.database.core.Repo$TransactionStatus, boolean, long, com.google.firebase.database.core.Repo$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ com.google.firebase.database.snapshot.Node access$1500(com.google.firebase.database.core.Repo.TransactionData r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.snapshot.Node r1 = r1.currentInputSnapshot
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.TransactionData.access$1500(com.google.firebase.database.core.Repo$TransactionData):com.google.firebase.database.snapshot.Node");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ com.google.firebase.database.snapshot.Node access$1502(com.google.firebase.database.core.Repo.TransactionData r1, com.google.firebase.database.snapshot.Node r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.currentInputSnapshot = r2
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.TransactionData.access$1502(com.google.firebase.database.core.Repo$TransactionData, com.google.firebase.database.snapshot.Node):com.google.firebase.database.snapshot.Node");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ com.google.firebase.database.snapshot.Node access$1600(com.google.firebase.database.core.Repo.TransactionData r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.snapshot.Node r1 = r1.currentOutputSnapshotRaw
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.TransactionData.access$1600(com.google.firebase.database.core.Repo$TransactionData):com.google.firebase.database.snapshot.Node");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ com.google.firebase.database.snapshot.Node access$1602(com.google.firebase.database.core.Repo.TransactionData r1, com.google.firebase.database.snapshot.Node r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.currentOutputSnapshotRaw = r2
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.TransactionData.access$1602(com.google.firebase.database.core.Repo$TransactionData, com.google.firebase.database.snapshot.Node):com.google.firebase.database.snapshot.Node");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ com.google.firebase.database.snapshot.Node access$1700(com.google.firebase.database.core.Repo.TransactionData r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.snapshot.Node r1 = r1.currentOutputSnapshotResolved
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.TransactionData.access$1700(com.google.firebase.database.core.Repo$TransactionData):com.google.firebase.database.snapshot.Node");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ com.google.firebase.database.snapshot.Node access$1702(com.google.firebase.database.core.Repo.TransactionData r1, com.google.firebase.database.snapshot.Node r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.currentOutputSnapshotResolved = r2
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.TransactionData.access$1702(com.google.firebase.database.core.Repo$TransactionData, com.google.firebase.database.snapshot.Node):com.google.firebase.database.snapshot.Node");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ com.google.firebase.database.core.Repo.TransactionStatus access$1800(com.google.firebase.database.core.Repo.TransactionData r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.core.Repo$TransactionStatus r1 = r1.status
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.TransactionData.access$1800(com.google.firebase.database.core.Repo$TransactionData):com.google.firebase.database.core.Repo$TransactionStatus");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ com.google.firebase.database.core.Repo.TransactionStatus access$1802(com.google.firebase.database.core.Repo.TransactionData r1, com.google.firebase.database.core.Repo.TransactionStatus r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.status = r2
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.TransactionData.access$1802(com.google.firebase.database.core.Repo$TransactionData, com.google.firebase.database.core.Repo$TransactionStatus):com.google.firebase.database.core.Repo$TransactionStatus");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ long access$1900(com.google.firebase.database.core.Repo.TransactionData r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                long r0 = r2.currentWriteId
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.TransactionData.access$1900(com.google.firebase.database.core.Repo$TransactionData):long");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ long access$1902(com.google.firebase.database.core.Repo.TransactionData r1, long r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.currentWriteId = r2
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.TransactionData.access$1902(com.google.firebase.database.core.Repo$TransactionData, long):long");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ int access$2100(com.google.firebase.database.core.Repo.TransactionData r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r1 = r1.retryCount
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.TransactionData.access$2100(com.google.firebase.database.core.Repo$TransactionData):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ int access$2108(com.google.firebase.database.core.Repo.TransactionData r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r2.retryCount
                int r1 = r0 + 1
                r2.retryCount = r1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.TransactionData.access$2108(com.google.firebase.database.core.Repo$TransactionData):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ com.google.firebase.database.core.Path access$2200(com.google.firebase.database.core.Repo.TransactionData r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.core.Path r1 = r1.path
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.TransactionData.access$2200(com.google.firebase.database.core.Repo$TransactionData):com.google.firebase.database.core.Path");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ com.google.firebase.database.Transaction.Handler access$2400(com.google.firebase.database.core.Repo.TransactionData r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.Transaction$Handler r1 = r1.handler
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.TransactionData.access$2400(com.google.firebase.database.core.Repo$TransactionData):com.google.firebase.database.Transaction$Handler");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ com.google.firebase.database.ValueEventListener access$2500(com.google.firebase.database.core.Repo.TransactionData r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.ValueEventListener r1 = r1.outstandingListener
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.TransactionData.access$2500(com.google.firebase.database.core.Repo$TransactionData):com.google.firebase.database.ValueEventListener");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ com.google.firebase.database.DatabaseError access$2900(com.google.firebase.database.core.Repo.TransactionData r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.DatabaseError r1 = r1.abortReason
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.TransactionData.access$2900(com.google.firebase.database.core.Repo$TransactionData):com.google.firebase.database.DatabaseError");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ com.google.firebase.database.DatabaseError access$2902(com.google.firebase.database.core.Repo.TransactionData r1, com.google.firebase.database.DatabaseError r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.abortReason = r2
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.TransactionData.access$2902(com.google.firebase.database.core.Repo$TransactionData, com.google.firebase.database.DatabaseError):com.google.firebase.database.DatabaseError");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ boolean access$3000(com.google.firebase.database.core.Repo.TransactionData r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r1 = r1.applyLocally
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.TransactionData.access$3000(com.google.firebase.database.core.Repo$TransactionData):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(com.google.firebase.database.core.Repo.TransactionData r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.core.Repo$TransactionData r2 = (com.google.firebase.database.core.Repo.TransactionData) r2
                int r2 = r1.compareTo2(r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.TransactionData.compareTo(java.lang.Object):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private TransactionData(com.google.firebase.database.core.Path r2, com.google.firebase.database.Transaction.Handler r3, com.google.firebase.database.ValueEventListener r4, com.google.firebase.database.core.Repo.TransactionStatus r5, boolean r6, long r7) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.path = r2
                r1.handler = r3
                r1.outstandingListener = r4
                r1.status = r5
                r2 = 0
                r1.retryCount = r2
                r1.applyLocally = r6
                r1.order = r7
                r2 = 0
                r1.abortReason = r2
                r1.currentInputSnapshot = r2
                r1.currentOutputSnapshotRaw = r2
                r1.currentOutputSnapshotResolved = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.TransactionData.<init>(com.google.firebase.database.core.Path, com.google.firebase.database.Transaction$Handler, com.google.firebase.database.ValueEventListener, com.google.firebase.database.core.Repo$TransactionStatus, boolean, long):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
        public int compareTo2(com.google.firebase.database.core.Repo.TransactionData r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                long r0 = r4.order
                long r2 = r5.order
                int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r5 >= 0) goto Lf
                r5 = -1
                return r5
            Lf:
                int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r5 != 0) goto L15
                r5 = 0
                return r5
            L15:
                r5 = 1
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.TransactionData.compareTo2(com.google.firebase.database.core.Repo$TransactionData):int");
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
    public void startTransaction(com.google.firebase.database.core.Path r13, com.google.firebase.database.Transaction.Handler r14, boolean r15) {
        /*
            Method dump skipped, instruction units count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.startTransaction(com.google.firebase.database.core.Path, com.google.firebase.database.Transaction$Handler, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.snapshot.Node getLatestState(com.google.firebase.database.core.Path r2) {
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
            com.google.firebase.database.snapshot.Node r2 = r1.getLatestState(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.getLatestState(com.google.firebase.database.core.Path):com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.snapshot.Node getLatestState(com.google.firebase.database.core.Path r2, java.util.List<java.lang.Long> r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.SyncTree r0 = r1.serverSyncTree
            com.google.firebase.database.snapshot.Node r2 = r0.calcCompleteEventCache(r2, r3)
            if (r2 != 0) goto L11
            com.google.firebase.database.snapshot.EmptyNode r2 = com.google.firebase.database.snapshot.EmptyNode.Empty()
        L11:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.getLatestState(com.google.firebase.database.core.Path, java.util.List):com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setHijackHash(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.hijackHash = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.setHijackHash(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void sendAllReadyTransactions() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.Tree<java.util.List<com.google.firebase.database.core.Repo$TransactionData>> r0 = r1.transactionQueueTree
            r1.pruneCompletedTransactions(r0)
            r1.sendReadyTransactions(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.sendAllReadyTransactions():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void sendReadyTransactions(com.google.firebase.database.core.utilities.Tree<java.util.List<com.google.firebase.database.core.Repo.TransactionData>> r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r7.getValue()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L4d
            java.util.List r0 = r6.buildTransactionQueue(r7)
            int r1 = r0.size()
            r2 = 1
            r3 = 0
            if (r1 <= 0) goto L1b
            r1 = r2
            goto L1c
        L1b:
            r1 = r3
        L1c:
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r1)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)
            java.util.Iterator r2 = r0.iterator()
        L27:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L3f
            java.lang.Object r4 = r2.next()
            com.google.firebase.database.core.Repo$TransactionData r4 = (com.google.firebase.database.core.Repo.TransactionData) r4
            com.google.firebase.database.core.Repo$TransactionStatus r4 = com.google.firebase.database.core.Repo.TransactionData.access$1800(r4)
            com.google.firebase.database.core.Repo$TransactionStatus r5 = com.google.firebase.database.core.Repo.TransactionStatus.RUN
            if (r4 == r5) goto L27
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r3)
        L3f:
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L5b
            com.google.firebase.database.core.Path r7 = r7.getPath()
            r6.sendTransactionQueue(r0, r7)
            goto L5b
        L4d:
            boolean r0 = r7.hasChildren()
            if (r0 == 0) goto L5b
            com.google.firebase.database.core.Repo$17 r0 = new com.google.firebase.database.core.Repo$17
            r0.<init>(r6)
            r7.forEachChild(r0)
        L5b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.sendReadyTransactions(com.google.firebase.database.core.utilities.Tree):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void sendTransactionQueue(java.util.List<com.google.firebase.database.core.Repo.TransactionData> r8, com.google.firebase.database.core.Path r9) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r1 = r8.iterator()
        Le:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L26
            java.lang.Object r2 = r1.next()
            com.google.firebase.database.core.Repo$TransactionData r2 = (com.google.firebase.database.core.Repo.TransactionData) r2
            long r2 = com.google.firebase.database.core.Repo.TransactionData.access$1900(r2)
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r0.add(r2)
            goto Le
        L26:
            com.google.firebase.database.snapshot.Node r0 = r7.getLatestState(r9, r0)
            boolean r1 = r7.hijackHash
            if (r1 != 0) goto L33
            java.lang.String r1 = r0.getHash()
            goto L35
        L33:
            java.lang.String r1 = "badhash"
        L35:
            java.util.Iterator r2 = r8.iterator()
        L39:
            boolean r3 = r2.hasNext()
            r4 = 1
            if (r3 == 0) goto L6c
            java.lang.Object r3 = r2.next()
            com.google.firebase.database.core.Repo$TransactionData r3 = (com.google.firebase.database.core.Repo.TransactionData) r3
            com.google.firebase.database.core.Repo$TransactionStatus r5 = com.google.firebase.database.core.Repo.TransactionData.access$1800(r3)
            com.google.firebase.database.core.Repo$TransactionStatus r6 = com.google.firebase.database.core.Repo.TransactionStatus.RUN
            if (r5 != r6) goto L4f
            goto L50
        L4f:
            r4 = 0
        L50:
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r4)
            com.google.firebase.database.core.Repo$TransactionStatus r4 = com.google.firebase.database.core.Repo.TransactionStatus.SENT
            com.google.firebase.database.core.Repo.TransactionData.access$1802(r3, r4)
            com.google.firebase.database.core.Repo.TransactionData.access$2108(r3)
            com.google.firebase.database.core.Path r4 = com.google.firebase.database.core.Repo.TransactionData.access$2200(r3)
            com.google.firebase.database.core.Path r4 = com.google.firebase.database.core.Path.getRelative(r9, r4)
            com.google.firebase.database.snapshot.Node r3 = com.google.firebase.database.core.Repo.TransactionData.access$1600(r3)
            com.google.firebase.database.snapshot.Node r0 = r0.updateChild(r4, r3)
            goto L39
        L6c:
            java.lang.Object r0 = r0.getValue(r4)
            com.google.firebase.database.connection.PersistentConnection r2 = r7.connection
            java.util.List r3 = r9.asList()
            com.google.firebase.database.core.Repo$18 r4 = new com.google.firebase.database.core.Repo$18
            r4.<init>(r7, r9, r8, r7)
            r2.compareAndPut(r3, r0, r1, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.sendTransactionQueue(java.util.List, com.google.firebase.database.core.Path):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void pruneCompletedTransactions(com.google.firebase.database.core.utilities.Tree<java.util.List<com.google.firebase.database.core.Repo.TransactionData>> r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r5.getValue()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L37
            r1 = 0
        Le:
            int r2 = r0.size()
            if (r1 >= r2) goto L29
            java.lang.Object r2 = r0.get(r1)
            com.google.firebase.database.core.Repo$TransactionData r2 = (com.google.firebase.database.core.Repo.TransactionData) r2
            com.google.firebase.database.core.Repo$TransactionStatus r2 = com.google.firebase.database.core.Repo.TransactionData.access$1800(r2)
            com.google.firebase.database.core.Repo$TransactionStatus r3 = com.google.firebase.database.core.Repo.TransactionStatus.COMPLETED
            if (r2 != r3) goto L26
            r0.remove(r1)
            goto Le
        L26:
            int r1 = r1 + 1
            goto Le
        L29:
            int r1 = r0.size()
            if (r1 <= 0) goto L33
            r5.setValue(r0)
            goto L37
        L33:
            r0 = 0
            r5.setValue(r0)
        L37:
            com.google.firebase.database.core.Repo$19 r0 = new com.google.firebase.database.core.Repo$19
            r0.<init>(r4)
            r5.forEachChild(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.pruneCompletedTransactions(com.google.firebase.database.core.utilities.Tree):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private long nextTransactionOrder() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = r4.transactionOrder
            r2 = 1
            long r2 = r2 + r0
            r4.transactionOrder = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.nextTransactionOrder():long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.core.Path rerunTransactions(com.google.firebase.database.core.Path r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.Tree r2 = r1.getAncestorTransactionNode(r2)
            com.google.firebase.database.core.Path r0 = r2.getPath()
            java.util.List r2 = r1.buildTransactionQueue(r2)
            r1.rerunTransactionQueue(r2, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.rerunTransactions(com.google.firebase.database.core.Path):com.google.firebase.database.core.Path");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void rerunTransactionQueue(java.util.List<com.google.firebase.database.core.Repo.TransactionData> r23, com.google.firebase.database.core.Path r24) {
        /*
            Method dump skipped, instruction units count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.rerunTransactionQueue(java.util.List, com.google.firebase.database.core.Path):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.core.utilities.Tree<java.util.List<com.google.firebase.database.core.Repo.TransactionData>> getAncestorTransactionNode(com.google.firebase.database.core.Path r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.Tree<java.util.List<com.google.firebase.database.core.Repo$TransactionData>> r0 = r5.transactionQueueTree
        L7:
            boolean r1 = r6.isEmpty()
            if (r1 != 0) goto L2b
            java.lang.Object r1 = r0.getValue()
            if (r1 != 0) goto L2b
            com.google.firebase.database.core.Path r1 = new com.google.firebase.database.core.Path
            r2 = 1
            com.google.firebase.database.snapshot.ChildKey[] r2 = new com.google.firebase.database.snapshot.ChildKey[r2]
            r3 = 0
            com.google.firebase.database.snapshot.ChildKey r4 = r6.getFront()
            r2[r3] = r4
            r1.<init>(r2)
            com.google.firebase.database.core.utilities.Tree r0 = r0.subTree(r1)
            com.google.firebase.database.core.Path r6 = r6.popFront()
            goto L7
        L2b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.getAncestorTransactionNode(com.google.firebase.database.core.Path):com.google.firebase.database.core.utilities.Tree");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.List<com.google.firebase.database.core.Repo.TransactionData> buildTransactionQueue(com.google.firebase.database.core.utilities.Tree<java.util.List<com.google.firebase.database.core.Repo.TransactionData>> r2) {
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
            r1.aggregateTransactionQueues(r0, r2)
            java.util.Collections.sort(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.buildTransactionQueue(com.google.firebase.database.core.utilities.Tree):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void aggregateTransactionQueues(java.util.List<com.google.firebase.database.core.Repo.TransactionData> r2, com.google.firebase.database.core.utilities.Tree<java.util.List<com.google.firebase.database.core.Repo.TransactionData>> r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r3.getValue()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L10
            r2.addAll(r0)
        L10:
            com.google.firebase.database.core.Repo$22 r0 = new com.google.firebase.database.core.Repo$22
            r0.<init>(r1, r2)
            r3.forEachChild(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.aggregateTransactionQueues(java.util.List, com.google.firebase.database.core.utilities.Tree):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.core.Path abortTransactions(com.google.firebase.database.core.Path r5, int r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.Tree r0 = r4.getAncestorTransactionNode(r5)
            com.google.firebase.database.core.Path r0 = r0.getPath()
            com.google.firebase.database.logging.LogWrapper r1 = r4.transactionLogger
            boolean r1 = r1.logsDebug()
            if (r1 == 0) goto L36
            com.google.firebase.database.logging.LogWrapper r1 = r4.operationLogger
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Aborting transactions for path: "
            r2.<init>(r3)
            java.lang.StringBuilder r2 = r2.append(r5)
            java.lang.String r3 = ". Affected: "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            r3 = 0
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r1.debug(r2, r3)
        L36:
            com.google.firebase.database.core.utilities.Tree<java.util.List<com.google.firebase.database.core.Repo$TransactionData>> r1 = r4.transactionQueueTree
            com.google.firebase.database.core.utilities.Tree r5 = r1.subTree(r5)
            com.google.firebase.database.core.Repo$23 r1 = new com.google.firebase.database.core.Repo$23
            r1.<init>(r4, r6)
            r5.forEachAncestor(r1)
            r4.abortTransactionsAtNode(r5, r6)
            com.google.firebase.database.core.Repo$24 r1 = new com.google.firebase.database.core.Repo$24
            r1.<init>(r4, r6)
            r5.forEachDescendant(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.abortTransactions(com.google.firebase.database.core.Path, int):com.google.firebase.database.core.Path");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void abortTransactionsAtNode(com.google.firebase.database.core.utilities.Tree<java.util.List<com.google.firebase.database.core.Repo.TransactionData>> r24, int r25) {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.abortTransactionsAtNode(com.google.firebase.database.core.utilities.Tree, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.firebase.database.core.SyncTree getServerSyncTree() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.SyncTree r0 = r1.serverSyncTree
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.getServerSyncTree():com.google.firebase.database.core.SyncTree");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.firebase.database.core.SyncTree getInfoSyncTree() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.SyncTree r0 = r1.infoSyncTree
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.getInfoSyncTree():com.google.firebase.database.core.SyncTree");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.firebase.database.DatabaseError fromErrorCode(java.lang.String r1, java.lang.String r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r1 == 0) goto Lc
            com.google.firebase.database.DatabaseError r1 = com.google.firebase.database.DatabaseError.fromStatus(r1, r2)
            return r1
        Lc:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Repo.fromErrorCode(java.lang.String, java.lang.String):com.google.firebase.database.DatabaseError");
    }
}
