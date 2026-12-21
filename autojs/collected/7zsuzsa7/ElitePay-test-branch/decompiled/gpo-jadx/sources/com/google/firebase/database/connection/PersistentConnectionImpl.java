package com.google.firebase.database.connection;

import com.google.firebase.database.connection.Connection;
import com.google.firebase.database.connection.PersistentConnection;
import com.google.firebase.database.connection.util.RetryHelper;
import com.google.firebase.database.logging.LogWrapper;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes.dex */
public class PersistentConnectionImpl implements Connection.Delegate, PersistentConnection {
    private static final String IDLE_INTERRUPT_REASON = "connection_idle";
    private static final long IDLE_TIMEOUT = 60000;
    private static final String INVALID_APP_CHECK_TOKEN = "Invalid appcheck token";
    private static final long INVALID_TOKEN_THRESHOLD = 3;
    private static final String REQUEST_ACTION = "a";
    private static final String REQUEST_ACTION_APPCHECK = "appcheck";
    private static final String REQUEST_ACTION_AUTH = "auth";
    private static final String REQUEST_ACTION_GAUTH = "gauth";
    private static final String REQUEST_ACTION_GET = "g";
    private static final String REQUEST_ACTION_MERGE = "m";
    private static final String REQUEST_ACTION_ONDISCONNECT_CANCEL = "oc";
    private static final String REQUEST_ACTION_ONDISCONNECT_MERGE = "om";
    private static final String REQUEST_ACTION_ONDISCONNECT_PUT = "o";
    private static final String REQUEST_ACTION_PUT = "p";
    private static final String REQUEST_ACTION_QUERY = "q";
    private static final String REQUEST_ACTION_QUERY_UNLISTEN = "n";
    private static final String REQUEST_ACTION_STATS = "s";
    private static final String REQUEST_ACTION_UNAPPCHECK = "unappcheck";
    private static final String REQUEST_ACTION_UNAUTH = "unauth";
    private static final String REQUEST_APPCHECK_TOKEN = "token";
    private static final String REQUEST_AUTHVAR = "authvar";
    private static final String REQUEST_COMPOUND_HASH = "ch";
    private static final String REQUEST_COMPOUND_HASH_HASHES = "hs";
    private static final String REQUEST_COMPOUND_HASH_PATHS = "ps";
    private static final String REQUEST_COUNTERS = "c";
    private static final String REQUEST_CREDENTIAL = "cred";
    private static final String REQUEST_DATA_HASH = "h";
    private static final String REQUEST_DATA_PAYLOAD = "d";
    private static final String REQUEST_ERROR = "error";
    private static final String REQUEST_NUMBER = "r";
    private static final String REQUEST_PATH = "p";
    private static final String REQUEST_PAYLOAD = "b";
    private static final String REQUEST_QUERIES = "q";
    private static final String REQUEST_STATUS = "s";
    private static final String REQUEST_TAG = "t";
    private static final String RESPONSE_FOR_REQUEST = "b";
    private static final String SERVER_ASYNC_ACTION = "a";
    private static final String SERVER_ASYNC_APP_CHECK_REVOKED = "apc";
    private static final String SERVER_ASYNC_AUTH_REVOKED = "ac";
    private static final String SERVER_ASYNC_DATA_MERGE = "m";
    private static final String SERVER_ASYNC_DATA_RANGE_MERGE = "rm";
    private static final String SERVER_ASYNC_DATA_UPDATE = "d";
    private static final String SERVER_ASYNC_LISTEN_CANCELLED = "c";
    private static final String SERVER_ASYNC_PAYLOAD = "b";
    private static final String SERVER_ASYNC_SECURITY_DEBUG = "sd";
    private static final String SERVER_DATA_END_PATH = "e";
    private static final String SERVER_DATA_RANGE_MERGE = "m";
    private static final String SERVER_DATA_START_PATH = "s";
    private static final String SERVER_DATA_TAG = "t";
    private static final String SERVER_DATA_UPDATE_BODY = "d";
    private static final String SERVER_DATA_UPDATE_PATH = "p";
    private static final String SERVER_DATA_WARNINGS = "w";
    private static final String SERVER_KILL_INTERRUPT_REASON = "server_kill";
    private static final String SERVER_RESPONSE_DATA = "d";
    private static final long SUCCESSFUL_CONNECTION_ESTABLISHED_DELAY = 30000;
    private static final String TOKEN_REFRESH_INTERRUPT_REASON = "token_refresh";
    private static long connectionIds;
    private String appCheckToken;
    private final ConnectionTokenProvider appCheckTokenProvider;
    private String authToken;
    private final ConnectionTokenProvider authTokenProvider;
    private String cachedHost;
    private ConnectionState connectionState;
    private final ConnectionContext context;
    private long currentGetTokenAttempt;
    private final PersistentConnection.Delegate delegate;
    private final ScheduledExecutorService executorService;
    private boolean firstConnection;
    private boolean forceAppCheckTokenRefresh;
    private boolean forceAuthTokenRefresh;
    private boolean hasOnDisconnects;
    private final HostInfo hostInfo;
    private ScheduledFuture<?> inactivityTimer;
    private HashSet<String> interruptReasons;
    private int invalidAppCheckTokenCount;
    private int invalidAuthTokenCount;
    private long lastConnectionEstablishedTime;
    private String lastSessionId;
    private long lastWriteTimestamp;
    private Map<QuerySpec, OutstandingListen> listens;
    private final LogWrapper logger;
    private List<OutstandingDisconnect> onDisconnectRequestQueue;
    private Map<Long, OutstandingGet> outstandingGets;
    private Map<Long, OutstandingPut> outstandingPuts;
    private long readCounter;
    private Connection realtime;
    private Map<Long, ConnectionRequestCallback> requestCBHash;
    private long requestCounter;
    private final RetryHelper retryHelper;
    private long writeCounter;

    /* JADX INFO: Access modifiers changed from: private */
    interface ConnectionRequestCallback {
        void onResponse(Map<String, Object> map);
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
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ int access$1000(com.google.firebase.database.connection.PersistentConnectionImpl r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = r1.invalidAuthTokenCount
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.access$1000(com.google.firebase.database.connection.PersistentConnectionImpl):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ int access$1002(com.google.firebase.database.connection.PersistentConnectionImpl r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.invalidAuthTokenCount = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.access$1002(com.google.firebase.database.connection.PersistentConnectionImpl, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ int access$1008(com.google.firebase.database.connection.PersistentConnectionImpl r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.invalidAuthTokenCount
            int r1 = r0 + 1
            r2.invalidAuthTokenCount = r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.access$1008(com.google.firebase.database.connection.PersistentConnectionImpl):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$1100(com.google.firebase.database.connection.PersistentConnectionImpl r1, boolean r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.sendAppCheckTokenHelper(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.access$1100(com.google.firebase.database.connection.PersistentConnectionImpl, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.lang.String access$1202(com.google.firebase.database.connection.PersistentConnectionImpl r1, java.lang.String r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.authToken = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.access$1202(com.google.firebase.database.connection.PersistentConnectionImpl, java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ boolean access$1302(com.google.firebase.database.connection.PersistentConnectionImpl r1, boolean r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.forceAuthTokenRefresh = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.access$1302(com.google.firebase.database.connection.PersistentConnectionImpl, boolean):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.connection.PersistentConnection.Delegate access$1400(com.google.firebase.database.connection.PersistentConnectionImpl r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.connection.PersistentConnection$Delegate r1 = r1.delegate
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.access$1400(com.google.firebase.database.connection.PersistentConnectionImpl):com.google.firebase.database.connection.PersistentConnection$Delegate");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.logging.LogWrapper access$1500(com.google.firebase.database.connection.PersistentConnectionImpl r1) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.access$1500(com.google.firebase.database.connection.PersistentConnectionImpl):com.google.firebase.database.logging.LogWrapper");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.connection.Connection access$1600(com.google.firebase.database.connection.PersistentConnectionImpl r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.connection.Connection r1 = r1.realtime
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.access$1600(com.google.firebase.database.connection.PersistentConnectionImpl):com.google.firebase.database.connection.Connection");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.connection.util.RetryHelper access$1700(com.google.firebase.database.connection.PersistentConnectionImpl r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.connection.util.RetryHelper r1 = r1.retryHelper
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.access$1700(com.google.firebase.database.connection.PersistentConnectionImpl):com.google.firebase.database.connection.util.RetryHelper");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.util.Map access$1900(com.google.firebase.database.connection.PersistentConnectionImpl r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<java.lang.Long, com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingPut> r1 = r1.outstandingPuts
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.access$1900(com.google.firebase.database.connection.PersistentConnectionImpl):java.util.Map");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$2000(com.google.firebase.database.connection.PersistentConnectionImpl r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.doIdleCheck()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.access$2000(com.google.firebase.database.connection.PersistentConnectionImpl):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.util.Map access$2300(com.google.firebase.database.connection.PersistentConnectionImpl r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<java.lang.Long, com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingGet> r1 = r1.outstandingGets
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.access$2300(com.google.firebase.database.connection.PersistentConnectionImpl):java.util.Map");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$2500(com.google.firebase.database.connection.PersistentConnectionImpl r1, java.util.List r2, com.google.firebase.database.connection.PersistentConnectionImpl.QuerySpec r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.warnOnListenerWarnings(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.access$2500(com.google.firebase.database.connection.PersistentConnectionImpl, java.util.List, com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.util.Map access$2600(com.google.firebase.database.connection.PersistentConnectionImpl r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec, com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingListen> r1 = r1.listens
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.access$2600(com.google.firebase.database.connection.PersistentConnectionImpl):java.util.Map");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingListen access$2700(com.google.firebase.database.connection.PersistentConnectionImpl r1, com.google.firebase.database.connection.PersistentConnectionImpl.QuerySpec r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingListen r1 = r1.removeListen(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.access$2700(com.google.firebase.database.connection.PersistentConnectionImpl, com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec):com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingListen");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.util.concurrent.ScheduledFuture access$2802(com.google.firebase.database.connection.PersistentConnectionImpl r1, java.util.concurrent.ScheduledFuture r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.inactivityTimer = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.access$2802(com.google.firebase.database.connection.PersistentConnectionImpl, java.util.concurrent.ScheduledFuture):java.util.concurrent.ScheduledFuture");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ boolean access$2900(com.google.firebase.database.connection.PersistentConnectionImpl r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r1 = r1.idleHasTimedOut()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.access$2900(com.google.firebase.database.connection.PersistentConnectionImpl):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState access$902(com.google.firebase.database.connection.PersistentConnectionImpl r1, com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.connectionState = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.access$902(com.google.firebase.database.connection.PersistentConnectionImpl, com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState):com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState");
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class QuerySpec {
        private final List<String> path;
        private final Map<String, Object> queryParams;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.util.List access$100(com.google.firebase.database.connection.PersistentConnectionImpl.QuerySpec r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<java.lang.String> r1 = r1.path
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.QuerySpec.access$100(com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec):java.util.List");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.util.Map access$200(com.google.firebase.database.connection.PersistentConnectionImpl.QuerySpec r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.Map<java.lang.String, java.lang.Object> r1 = r1.queryParams
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.QuerySpec.access$200(com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec):java.util.Map");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public QuerySpec(java.util.List<java.lang.String> r2, java.util.Map<java.lang.String, java.lang.Object> r3) {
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
                r1.queryParams = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.QuerySpec.<init>(java.util.List, java.util.Map):void");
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
                if (r3 != r4) goto L9
                r4 = 1
                return r4
            L9:
                boolean r0 = r4 instanceof com.google.firebase.database.connection.PersistentConnectionImpl.QuerySpec
                r1 = 0
                if (r0 != 0) goto Lf
                return r1
            Lf:
                com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec r4 = (com.google.firebase.database.connection.PersistentConnectionImpl.QuerySpec) r4
                java.util.List<java.lang.String> r0 = r3.path
                java.util.List<java.lang.String> r2 = r4.path
                boolean r0 = r0.equals(r2)
                if (r0 != 0) goto L1c
                return r1
            L1c:
                java.util.Map<java.lang.String, java.lang.Object> r0 = r3.queryParams
                java.util.Map<java.lang.String, java.lang.Object> r4 = r4.queryParams
                boolean r4 = r0.equals(r4)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.QuerySpec.equals(java.lang.Object):boolean");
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
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<java.lang.String> r0 = r2.path
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                java.util.Map<java.lang.String, java.lang.Object> r1 = r2.queryParams
                int r1 = r1.hashCode()
                int r0 = r0 + r1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.QuerySpec.hashCode():int");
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
                r0.<init>()
                java.util.List<java.lang.String> r1 = r2.path
                java.lang.String r1 = com.google.firebase.database.connection.ConnectionUtils.pathToString(r1)
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = " (params: "
                java.lang.StringBuilder r0 = r0.append(r1)
                java.util.Map<java.lang.String, java.lang.Object> r1 = r2.queryParams
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ")"
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.QuerySpec.toString():java.lang.String");
        }
    }

    private static class OutstandingListen {
        private final ListenHashProvider hashFunction;
        private final QuerySpec query;
        private final RequestResultCallback resultCallback;
        private final Long tag;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ OutstandingListen(com.google.firebase.database.connection.RequestResultCallback r2, com.google.firebase.database.connection.PersistentConnectionImpl.QuerySpec r3, java.lang.Long r4, com.google.firebase.database.connection.ListenHashProvider r5, com.google.firebase.database.connection.PersistentConnectionImpl.AnonymousClass1 r6) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3, r4, r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingListen.<init>(com.google.firebase.database.connection.RequestResultCallback, com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec, java.lang.Long, com.google.firebase.database.connection.ListenHashProvider, com.google.firebase.database.connection.PersistentConnectionImpl$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ com.google.firebase.database.connection.PersistentConnectionImpl.QuerySpec access$700(com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingListen r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec r1 = r1.query
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingListen.access$700(com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingListen):com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ com.google.firebase.database.connection.RequestResultCallback access$800(com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingListen r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.connection.RequestResultCallback r1 = r1.resultCallback
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingListen.access$800(com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingListen):com.google.firebase.database.connection.RequestResultCallback");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private OutstandingListen(com.google.firebase.database.connection.RequestResultCallback r2, com.google.firebase.database.connection.PersistentConnectionImpl.QuerySpec r3, java.lang.Long r4, com.google.firebase.database.connection.ListenHashProvider r5) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.resultCallback = r2
                r1.query = r3
                r1.hashFunction = r5
                r1.tag = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingListen.<init>(com.google.firebase.database.connection.RequestResultCallback, com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec, java.lang.Long, com.google.firebase.database.connection.ListenHashProvider):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.google.firebase.database.connection.PersistentConnectionImpl.QuerySpec getQuery() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec r0 = r1.query
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingListen.getQuery():com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public java.lang.Long getTag() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Long r0 = r1.tag
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingListen.getTag():java.lang.Long");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.google.firebase.database.connection.ListenHashProvider getHashFunction() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.connection.ListenHashProvider r0 = r1.hashFunction
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingListen.getHashFunction():com.google.firebase.database.connection.ListenHashProvider");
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
                r0.<init>()
                com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec r1 = r2.query
                java.lang.String r1 = r1.toString()
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = " (Tag: "
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.Long r1 = r2.tag
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ")"
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingListen.toString():java.lang.String");
        }
    }

    private static class OutstandingGet {
        private final ConnectionRequestCallback onComplete;
        private final Map<String, Object> request;
        private boolean sent;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ OutstandingGet(java.lang.String r2, java.util.Map r3, com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionRequestCallback r4, com.google.firebase.database.connection.PersistentConnectionImpl.AnonymousClass1 r5) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingGet.<init>(java.lang.String, java.util.Map, com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionRequestCallback, com.google.firebase.database.connection.PersistentConnectionImpl$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ boolean access$2100(com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingGet r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r1 = r1.markSent()
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingGet.access$2100(com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingGet):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.util.Map access$2200(com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingGet r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.Map r1 = r1.getRequest()
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingGet.access$2200(com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingGet):java.util.Map");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionRequestCallback access$2400(com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingGet r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionRequestCallback r1 = r1.getOnComplete()
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingGet.access$2400(com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingGet):com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionRequestCallback");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private OutstandingGet(java.lang.String r2, java.util.Map<java.lang.String, java.lang.Object> r3, com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionRequestCallback r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.request = r3
                r1.onComplete = r4
                r2 = 0
                r1.sent = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingGet.<init>(java.lang.String, java.util.Map, com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionRequestCallback):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionRequestCallback getOnComplete() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionRequestCallback r0 = r1.onComplete
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingGet.getOnComplete():com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionRequestCallback");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private java.util.Map<java.lang.String, java.lang.Object> getRequest() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.Map<java.lang.String, java.lang.Object> r0 = r1.request
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingGet.getRequest():java.util.Map");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private boolean markSent() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r1.sent
                if (r0 == 0) goto Lb
                r0 = 0
                return r0
            Lb:
                r0 = 1
                r1.sent = r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingGet.markSent():boolean");
        }
    }

    private static class OutstandingPut {
        private String action;
        private RequestResultCallback onComplete;
        private Map<String, Object> request;
        private boolean sent;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ OutstandingPut(java.lang.String r2, java.util.Map r3, com.google.firebase.database.connection.RequestResultCallback r4, com.google.firebase.database.connection.PersistentConnectionImpl.AnonymousClass1 r5) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingPut.<init>(java.lang.String, java.util.Map, com.google.firebase.database.connection.RequestResultCallback, com.google.firebase.database.connection.PersistentConnectionImpl$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ com.google.firebase.database.connection.RequestResultCallback access$400(com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingPut r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.connection.RequestResultCallback r1 = r1.onComplete
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingPut.access$400(com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingPut):com.google.firebase.database.connection.RequestResultCallback");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private OutstandingPut(java.lang.String r2, java.util.Map<java.lang.String, java.lang.Object> r3, com.google.firebase.database.connection.RequestResultCallback r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.action = r2
                r1.request = r3
                r1.onComplete = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingPut.<init>(java.lang.String, java.util.Map, com.google.firebase.database.connection.RequestResultCallback):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public java.lang.String getAction() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = r1.action
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingPut.getAction():java.lang.String");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public java.util.Map<java.lang.String, java.lang.Object> getRequest() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.Map<java.lang.String, java.lang.Object> r0 = r1.request
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingPut.getRequest():java.util.Map");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.google.firebase.database.connection.RequestResultCallback getOnComplete() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.connection.RequestResultCallback r0 = r1.onComplete
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingPut.getOnComplete():com.google.firebase.database.connection.RequestResultCallback");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void markSent() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 1
                r1.sent = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingPut.markSent():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean wasSent() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r1.sent
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingPut.wasSent():boolean");
        }
    }

    private static class OutstandingDisconnect {
        private final String action;
        private final Object data;
        private final RequestResultCallback onComplete;
        private final List<String> path;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ OutstandingDisconnect(java.lang.String r2, java.util.List r3, java.lang.Object r4, com.google.firebase.database.connection.RequestResultCallback r5, com.google.firebase.database.connection.PersistentConnectionImpl.AnonymousClass1 r6) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3, r4, r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingDisconnect.<init>(java.lang.String, java.util.List, java.lang.Object, com.google.firebase.database.connection.RequestResultCallback, com.google.firebase.database.connection.PersistentConnectionImpl$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ com.google.firebase.database.connection.RequestResultCallback access$500(com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingDisconnect r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.connection.RequestResultCallback r1 = r1.onComplete
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingDisconnect.access$500(com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingDisconnect):com.google.firebase.database.connection.RequestResultCallback");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private OutstandingDisconnect(java.lang.String r2, java.util.List<java.lang.String> r3, java.lang.Object r4, com.google.firebase.database.connection.RequestResultCallback r5) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.action = r2
                r1.path = r3
                r1.data = r4
                r1.onComplete = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingDisconnect.<init>(java.lang.String, java.util.List, java.lang.Object, com.google.firebase.database.connection.RequestResultCallback):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public java.lang.String getAction() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = r1.action
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingDisconnect.getAction():java.lang.String");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public java.util.List<java.lang.String> getPath() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<java.lang.String> r0 = r1.path
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingDisconnect.getPath():java.util.List");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public java.lang.Object getData() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Object r0 = r1.data
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingDisconnect.getData():java.lang.Object");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.google.firebase.database.connection.RequestResultCallback getOnComplete() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.connection.RequestResultCallback r0 = r1.onComplete
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingDisconnect.getOnComplete():com.google.firebase.database.connection.RequestResultCallback");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    private static final class ConnectionState {
        private static final /* synthetic */ ConnectionState[] $VALUES;
        public static final ConnectionState Authenticating;
        public static final ConnectionState Connected;
        public static final ConnectionState Connecting;
        public static final ConnectionState Disconnected;
        public static final ConnectionState GettingToken;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private ConnectionState(java.lang.String r2, int r3) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState> r0 = com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r1 = (com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState.valueOf(java.lang.String):com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState[] r0 = com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState.$VALUES
                java.lang.Object r0 = r0.clone()
                com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState[] r0 = (com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState.values():com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState[]");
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
                com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r0 = new com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState
                java.lang.String r1 = "Disconnected"
                r2 = 0
                r0.<init>(r1, r2)
                com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState.Disconnected = r0
                com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r1 = new com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState
                java.lang.String r2 = "GettingToken"
                r3 = 1
                r1.<init>(r2, r3)
                com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState.GettingToken = r1
                com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r2 = new com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState
                java.lang.String r3 = "Connecting"
                r4 = 2
                r2.<init>(r3, r4)
                com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState.Connecting = r2
                com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r3 = new com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState
                java.lang.String r4 = "Authenticating"
                r5 = 3
                r3.<init>(r4, r5)
                com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState.Authenticating = r3
                com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r4 = new com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState
                java.lang.String r5 = "Connected"
                r6 = 4
                r4.<init>(r5, r6)
                com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState.Connected = r4
                com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState[] r0 = new com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState[]{r0, r1, r2, r3, r4}
                com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState.<clinit>():void");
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
    public PersistentConnectionImpl(com.google.firebase.database.connection.ConnectionContext r5, com.google.firebase.database.connection.HostInfo r6, com.google.firebase.database.connection.PersistentConnection.Delegate r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.<init>()
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r4.interruptReasons = r0
            r0 = 1
            r4.firstConnection = r0
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r0 = com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState.Disconnected
            r4.connectionState = r0
            r0 = 0
            r4.writeCounter = r0
            r4.readCounter = r0
            r4.requestCounter = r0
            r4.currentGetTokenAttempt = r0
            r0 = 0
            r4.invalidAuthTokenCount = r0
            r4.invalidAppCheckTokenCount = r0
            r0 = 0
            r4.inactivityTimer = r0
            r4.delegate = r7
            r4.context = r5
            java.util.concurrent.ScheduledExecutorService r7 = r5.getExecutorService()
            r4.executorService = r7
            com.google.firebase.database.connection.ConnectionTokenProvider r1 = r5.getAuthTokenProvider()
            r4.authTokenProvider = r1
            com.google.firebase.database.connection.ConnectionTokenProvider r1 = r5.getAppCheckTokenProvider()
            r4.appCheckTokenProvider = r1
            r4.hostInfo = r6
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            r4.listens = r6
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            r4.requestCBHash = r6
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            r4.outstandingPuts = r6
            java.util.concurrent.ConcurrentHashMap r6 = new java.util.concurrent.ConcurrentHashMap
            r6.<init>()
            r4.outstandingGets = r6
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r4.onDisconnectRequestQueue = r6
            com.google.firebase.database.connection.util.RetryHelper$Builder r6 = new com.google.firebase.database.connection.util.RetryHelper$Builder
            com.google.firebase.database.logging.Logger r1 = r5.getLogger()
            java.lang.String r2 = "ConnectionRetryHelper"
            r6.<init>(r7, r1, r2)
            r1 = 1000(0x3e8, double:4.94E-321)
            com.google.firebase.database.connection.util.RetryHelper$Builder r6 = r6.withMinDelayAfterFailure(r1)
            r1 = 4608533498688228557(0x3ff4cccccccccccd, double:1.3)
            com.google.firebase.database.connection.util.RetryHelper$Builder r6 = r6.withRetryExponent(r1)
            r1 = 30000(0x7530, double:1.4822E-319)
            com.google.firebase.database.connection.util.RetryHelper$Builder r6 = r6.withMaxDelay(r1)
            r1 = 4604480259023595110(0x3fe6666666666666, double:0.7)
            com.google.firebase.database.connection.util.RetryHelper$Builder r6 = r6.withJitterFactor(r1)
            com.google.firebase.database.connection.util.RetryHelper r6 = r6.build()
            r4.retryHelper = r6
            long r6 = com.google.firebase.database.connection.PersistentConnectionImpl.connectionIds
            r1 = 1
            long r1 = r1 + r6
            com.google.firebase.database.connection.PersistentConnectionImpl.connectionIds = r1
            com.google.firebase.database.logging.LogWrapper r1 = new com.google.firebase.database.logging.LogWrapper
            com.google.firebase.database.logging.Logger r5 = r5.getLogger()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "pc_"
            r2.<init>(r3)
            java.lang.StringBuilder r6 = r2.append(r6)
            java.lang.String r6 = r6.toString()
            java.lang.String r7 = "PersistentConnection"
            r1.<init>(r5, r7, r6)
            r4.logger = r1
            r4.lastSessionId = r0
            r4.doIdleCheck()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.<init>(com.google.firebase.database.connection.ConnectionContext, com.google.firebase.database.connection.HostInfo, com.google.firebase.database.connection.PersistentConnection$Delegate):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.connection.Connection.Delegate
    public void onReady(long r5, java.lang.String r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.logging.LogWrapper r0 = r4.logger
            boolean r0 = r0.logsDebug()
            r1 = 0
            if (r0 == 0) goto L17
            com.google.firebase.database.logging.LogWrapper r0 = r4.logger
            java.lang.String r2 = "onReady"
            java.lang.Object[] r3 = new java.lang.Object[r1]
            r0.debug(r2, r3)
        L17:
            long r2 = java.lang.System.currentTimeMillis()
            r4.lastConnectionEstablishedTime = r2
            r4.handleTimestamp(r5)
            boolean r5 = r4.firstConnection
            if (r5 == 0) goto L27
            r4.sendConnectStats()
        L27:
            r4.restoreTokens()
            r4.firstConnection = r1
            r4.lastSessionId = r7
            com.google.firebase.database.connection.PersistentConnection$Delegate r5 = r4.delegate
            r5.onConnect()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.onReady(long, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.connection.Connection.Delegate
    public void onCacheHost(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.cachedHost = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.onCacheHost(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.connection.PersistentConnection
    public void listen(java.util.List<java.lang.String> r8, java.util.Map<java.lang.String, java.lang.Object> r9, com.google.firebase.database.connection.ListenHashProvider r10, java.lang.Long r11, com.google.firebase.database.connection.RequestResultCallback r12) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec r6 = new com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec
            r6.<init>(r8, r9)
            com.google.firebase.database.logging.LogWrapper r8 = r7.logger
            boolean r8 = r8.logsDebug()
            r9 = 0
            if (r8 == 0) goto L29
            com.google.firebase.database.logging.LogWrapper r8 = r7.logger
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Listening on "
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r6)
            java.lang.String r0 = r0.toString()
            java.lang.Object[] r1 = new java.lang.Object[r9]
            r8.debug(r0, r1)
        L29:
            java.util.Map<com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec, com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingListen> r8 = r7.listens
            boolean r8 = r8.containsKey(r6)
            r8 = r8 ^ 1
            java.lang.String r0 = "listen() called twice for same QuerySpec."
            java.lang.Object[] r1 = new java.lang.Object[r9]
            com.google.firebase.database.connection.ConnectionUtils.hardAssert(r8, r0, r1)
            com.google.firebase.database.logging.LogWrapper r8 = r7.logger
            boolean r8 = r8.logsDebug()
            if (r8 == 0) goto L56
            com.google.firebase.database.logging.LogWrapper r8 = r7.logger
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Adding listen query: "
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r6)
            java.lang.String r0 = r0.toString()
            java.lang.Object[] r9 = new java.lang.Object[r9]
            r8.debug(r0, r9)
        L56:
            com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingListen r8 = new com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingListen
            r5 = 0
            r0 = r8
            r1 = r12
            r2 = r6
            r3 = r11
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            java.util.Map<com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec, com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingListen> r9 = r7.listens
            r9.put(r6, r8)
            boolean r9 = r7.connected()
            if (r9 == 0) goto L6f
            r7.sendListen(r8)
        L6f:
            r7.doIdleCheck()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.listen(java.util.List, java.util.Map, com.google.firebase.database.connection.ListenHashProvider, java.lang.Long, com.google.firebase.database.connection.RequestResultCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.connection.PersistentConnection
    public com.google.android.gms.tasks.Task<java.lang.Object> get(java.util.List<java.lang.String> r7, java.util.Map<java.lang.String, java.lang.Object> r8) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec r0 = new com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec
            r0.<init>(r7, r8)
            com.google.android.gms.tasks.TaskCompletionSource r7 = new com.google.android.gms.tasks.TaskCompletionSource
            r7.<init>()
            long r1 = r6.readCounter
            r3 = 1
            long r3 = r3 + r1
            r6.readCounter = r3
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            java.util.List r3 = com.google.firebase.database.connection.PersistentConnectionImpl.QuerySpec.access$100(r0)
            java.lang.String r3 = com.google.firebase.database.connection.ConnectionUtils.pathToString(r3)
            java.lang.String r4 = "p"
            r8.put(r4, r3)
            java.lang.String r3 = "q"
            java.util.Map r4 = com.google.firebase.database.connection.PersistentConnectionImpl.QuerySpec.access$200(r0)
            r8.put(r3, r4)
            com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingGet r3 = new com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingGet
            com.google.firebase.database.connection.PersistentConnectionImpl$$ExternalSyntheticLambda1 r4 = new com.google.firebase.database.connection.PersistentConnectionImpl$$ExternalSyntheticLambda1
            r4.<init>(r6, r0, r7)
            r0 = 0
            java.lang.String r5 = "g"
            r3.<init>(r5, r8, r4, r0)
            java.util.Map<java.lang.Long, com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingGet> r8 = r6.outstandingGets
            java.lang.Long r0 = java.lang.Long.valueOf(r1)
            r8.put(r0, r3)
            boolean r8 = r6.canSendReads()
            if (r8 == 0) goto L54
            java.lang.Long r8 = java.lang.Long.valueOf(r1)
            r6.sendGet(r8)
        L54:
            r6.doIdleCheck()
            com.google.android.gms.tasks.Task r7 = r7.getTask()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.get(java.util.List, java.util.Map):com.google.android.gms.tasks.Task");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$get$0$com-google-firebase-database-connection-PersistentConnectionImpl, reason: not valid java name */
    /* synthetic */ void m89xb452292f(com.google.firebase.database.connection.PersistentConnectionImpl.QuerySpec r4, com.google.android.gms.tasks.TaskCompletionSource r5, java.util.Map r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "s"
            java.lang.Object r0 = r6.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = "ok"
            boolean r0 = r0.equals(r1)
            java.lang.String r1 = "d"
            if (r0 == 0) goto L2a
            java.lang.Object r6 = r6.get(r1)
            com.google.firebase.database.connection.PersistentConnection$Delegate r0 = r3.delegate
            java.util.List r4 = com.google.firebase.database.connection.PersistentConnectionImpl.QuerySpec.access$100(r4)
            r1 = 0
            r2 = 0
            r0.onDataUpdate(r4, r6, r1, r2)
            r5.setResult(r6)
            goto L38
        L2a:
            java.lang.Exception r4 = new java.lang.Exception
            java.lang.Object r6 = r6.get(r1)
            java.lang.String r6 = (java.lang.String) r6
            r4.<init>(r6)
            r5.setException(r4)
        L38:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.m89xb452292f(com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec, com.google.android.gms.tasks.TaskCompletionSource, java.util.Map):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.connection.PersistentConnection
    public void initialize() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.tryScheduleReconnect()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.initialize():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.connection.PersistentConnection
    public void shutdown() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "shutdown"
            r1.interrupt(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.shutdown():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.connection.PersistentConnection
    public void put(java.util.List<java.lang.String> r7, java.lang.Object r8, com.google.firebase.database.connection.RequestResultCallback r9) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r1 = "p"
            r4 = 0
            r0 = r6
            r2 = r7
            r3 = r8
            r5 = r9
            r0.putInternal(r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.put(java.util.List, java.lang.Object, com.google.firebase.database.connection.RequestResultCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.connection.PersistentConnection
    public void compareAndPut(java.util.List<java.lang.String> r7, java.lang.Object r8, java.lang.String r9, com.google.firebase.database.connection.RequestResultCallback r10) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r1 = "p"
            r0 = r6
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            r0.putInternal(r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.compareAndPut(java.util.List, java.lang.Object, java.lang.String, com.google.firebase.database.connection.RequestResultCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.connection.PersistentConnection
    public void merge(java.util.List<java.lang.String> r7, java.util.Map<java.lang.String, java.lang.Object> r8, com.google.firebase.database.connection.RequestResultCallback r9) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r1 = "m"
            r4 = 0
            r0 = r6
            r2 = r7
            r3 = r8
            r5 = r9
            r0.putInternal(r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.merge(java.util.List, java.util.Map, com.google.firebase.database.connection.RequestResultCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.connection.PersistentConnection
    public void purgeOutstandingWrites() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<java.lang.Long, com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingPut> r0 = r5.outstandingPuts
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r1 = r0.hasNext()
            r2 = 0
            java.lang.String r3 = "write_canceled"
            if (r1 == 0) goto L2c
            java.lang.Object r1 = r0.next()
            com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingPut r1 = (com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingPut) r1
            com.google.firebase.database.connection.RequestResultCallback r4 = com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingPut.access$400(r1)
            if (r4 == 0) goto Lf
            com.google.firebase.database.connection.RequestResultCallback r1 = com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingPut.access$400(r1)
            r1.onRequestResult(r3, r2)
            goto Lf
        L2c:
            java.util.List<com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingDisconnect> r0 = r5.onDisconnectRequestQueue
            java.util.Iterator r0 = r0.iterator()
        L32:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L4c
            java.lang.Object r1 = r0.next()
            com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingDisconnect r1 = (com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingDisconnect) r1
            com.google.firebase.database.connection.RequestResultCallback r4 = com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingDisconnect.access$500(r1)
            if (r4 == 0) goto L32
            com.google.firebase.database.connection.RequestResultCallback r1 = com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingDisconnect.access$500(r1)
            r1.onRequestResult(r3, r2)
            goto L32
        L4c:
            java.util.Map<java.lang.Long, com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingPut> r0 = r5.outstandingPuts
            r0.clear()
            java.util.List<com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingDisconnect> r0 = r5.onDisconnectRequestQueue
            r0.clear()
            boolean r0 = r5.connected()
            if (r0 != 0) goto L5f
            r0 = 0
            r5.hasOnDisconnects = r0
        L5f:
            r5.doIdleCheck()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.purgeOutstandingWrites():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.connection.Connection.Delegate
    public void onDataMessage(java.util.Map<java.lang.String, java.lang.Object> r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "r"
            boolean r1 = r5.containsKey(r0)
            java.lang.String r2 = "b"
            if (r1 == 0) goto L32
            java.lang.Object r0 = r5.get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            long r0 = (long) r0
            java.util.Map<java.lang.Long, com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionRequestCallback> r3 = r4.requestCBHash
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.Object r0 = r3.remove(r0)
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionRequestCallback r0 = (com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionRequestCallback) r0
            if (r0 == 0) goto L72
            java.lang.Object r5 = r5.get(r2)
            java.util.Map r5 = (java.util.Map) r5
            r0.onResponse(r5)
            goto L72
        L32:
            java.lang.String r0 = "error"
            boolean r0 = r5.containsKey(r0)
            if (r0 == 0) goto L3b
            goto L72
        L3b:
            java.lang.String r0 = "a"
            boolean r1 = r5.containsKey(r0)
            if (r1 == 0) goto L53
            java.lang.Object r0 = r5.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r5 = r5.get(r2)
            java.util.Map r5 = (java.util.Map) r5
            r4.onDataPush(r0, r5)
            goto L72
        L53:
            com.google.firebase.database.logging.LogWrapper r0 = r4.logger
            boolean r0 = r0.logsDebug()
            if (r0 == 0) goto L72
            com.google.firebase.database.logging.LogWrapper r0 = r4.logger
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Ignoring unknown message: "
            r1.<init>(r2)
            java.lang.StringBuilder r5 = r1.append(r5)
            java.lang.String r5 = r5.toString()
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r0.debug(r5, r1)
        L72:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.onDataMessage(java.util.Map):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.connection.Connection.Delegate
    public void onDisconnect(com.google.firebase.database.connection.Connection.DisconnectReason r9) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.logging.LogWrapper r0 = r8.logger
            boolean r0 = r0.logsDebug()
            r1 = 0
            if (r0 == 0) goto L28
            com.google.firebase.database.logging.LogWrapper r0 = r8.logger
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Got on disconnect due to "
            r2.<init>(r3)
            java.lang.String r3 = r9.name()
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.Object[] r3 = new java.lang.Object[r1]
            r0.debug(r2, r3)
        L28:
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r0 = com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState.Disconnected
            r8.connectionState = r0
            r0 = 0
            r8.realtime = r0
            r8.hasOnDisconnects = r1
            java.util.Map<java.lang.Long, com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionRequestCallback> r0 = r8.requestCBHash
            r0.clear()
            r8.cancelSentTransactions()
            boolean r0 = r8.shouldReconnect()
            r2 = 0
            if (r0 == 0) goto L62
            long r4 = java.lang.System.currentTimeMillis()
            long r6 = r8.lastConnectionEstablishedTime
            long r4 = r4 - r6
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 <= 0) goto L54
            r6 = 30000(0x7530, double:1.4822E-319)
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 <= 0) goto L54
            r0 = 1
            r1 = r0
        L54:
            com.google.firebase.database.connection.Connection$DisconnectReason r0 = com.google.firebase.database.connection.Connection.DisconnectReason.SERVER_RESET
            if (r9 == r0) goto L5a
            if (r1 == 0) goto L5f
        L5a:
            com.google.firebase.database.connection.util.RetryHelper r9 = r8.retryHelper
            r9.signalSuccess()
        L5f:
            r8.tryScheduleReconnect()
        L62:
            r8.lastConnectionEstablishedTime = r2
            com.google.firebase.database.connection.PersistentConnection$Delegate r9 = r8.delegate
            r9.onDisconnect()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.onDisconnect(com.google.firebase.database.connection.Connection$DisconnectReason):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.connection.Connection.Delegate
    public void onKill(java.lang.String r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Invalid appcheck token"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L39
            int r0 = r5.invalidAppCheckTokenCount
            long r1 = (long) r0
            r3 = 3
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L39
            int r0 = r0 + 1
            r5.invalidAppCheckTokenCount = r0
            com.google.firebase.database.logging.LogWrapper r6 = r5.logger
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Detected invalid AppCheck token. Reconnecting ("
            r0.<init>(r1)
            int r1 = r5.invalidAppCheckTokenCount
            long r1 = (long) r1
            long r3 = r3 - r1
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r1 = " attempts remaining)"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r6.warn(r0)
            goto L52
        L39:
            com.google.firebase.database.logging.LogWrapper r0 = r5.logger
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Firebase Database connection was forcefully killed by the server. Will not attempt reconnect. Reason: "
            r1.<init>(r2)
            java.lang.StringBuilder r6 = r1.append(r6)
            java.lang.String r6 = r6.toString()
            r0.warn(r6)
            java.lang.String r6 = "server_kill"
            r5.interrupt(r6)
        L52:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.onKill(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.connection.PersistentConnection
    public void unlisten(java.util.List<java.lang.String> r3, java.util.Map<java.lang.String, java.lang.Object> r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec r0 = new com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec
            r0.<init>(r3, r4)
            com.google.firebase.database.logging.LogWrapper r3 = r2.logger
            boolean r3 = r3.logsDebug()
            if (r3 == 0) goto L29
            com.google.firebase.database.logging.LogWrapper r3 = r2.logger
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r1 = "unlistening on "
            r4.<init>(r1)
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r4 = r4.toString()
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r3.debug(r4, r1)
        L29:
            com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingListen r3 = r2.removeListen(r0)
            if (r3 == 0) goto L38
            boolean r4 = r2.connected()
            if (r4 == 0) goto L38
            r2.sendUnlisten(r3)
        L38:
            r2.doIdleCheck()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.unlisten(java.util.List, java.util.Map):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean connected() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r0 = r2.connectionState
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r1 = com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState.Authenticating
            if (r0 == r1) goto L14
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r0 = r2.connectionState
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r1 = com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState.Connected
            if (r0 != r1) goto L12
            goto L14
        L12:
            r0 = 0
            goto L15
        L14:
            r0 = 1
        L15:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.connected():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.connection.PersistentConnection
    public void onDisconnectPut(java.util.List<java.lang.String> r9, java.lang.Object r10, com.google.firebase.database.connection.RequestResultCallback r11) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r8.hasOnDisconnects = r0
            boolean r0 = r8.canSendWrites()
            if (r0 == 0) goto L14
            java.lang.String r0 = "o"
            r8.sendOnDisconnect(r0, r9, r10, r11)
            goto L25
        L14:
            java.util.List<com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingDisconnect> r0 = r8.onDisconnectRequestQueue
            com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingDisconnect r7 = new com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingDisconnect
            java.lang.String r2 = "o"
            r6 = 0
            r1 = r7
            r3 = r9
            r4 = r10
            r5 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            r0.add(r7)
        L25:
            r8.doIdleCheck()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.onDisconnectPut(java.util.List, java.lang.Object, com.google.firebase.database.connection.RequestResultCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean canSendWrites() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r0 = r2.connectionState
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r1 = com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState.Connected
            if (r0 != r1) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.canSendWrites():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean canSendReads() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r0 = r2.connectionState
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r1 = com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState.Connected
            if (r0 != r1) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.canSendReads():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.connection.PersistentConnection
    public void onDisconnectMerge(java.util.List<java.lang.String> r9, java.util.Map<java.lang.String, java.lang.Object> r10, com.google.firebase.database.connection.RequestResultCallback r11) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r8.hasOnDisconnects = r0
            boolean r0 = r8.canSendWrites()
            if (r0 == 0) goto L14
            java.lang.String r0 = "om"
            r8.sendOnDisconnect(r0, r9, r10, r11)
            goto L25
        L14:
            java.util.List<com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingDisconnect> r0 = r8.onDisconnectRequestQueue
            com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingDisconnect r7 = new com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingDisconnect
            java.lang.String r2 = "om"
            r6 = 0
            r1 = r7
            r3 = r9
            r4 = r10
            r5 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            r0.add(r7)
        L25:
            r8.doIdleCheck()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.onDisconnectMerge(java.util.List, java.util.Map, com.google.firebase.database.connection.RequestResultCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.connection.PersistentConnection
    public void onDisconnectCancel(java.util.List<java.lang.String> r9, com.google.firebase.database.connection.RequestResultCallback r10) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r8.canSendWrites()
            if (r0 == 0) goto L12
            java.lang.String r0 = "oc"
            r1 = 0
            r8.sendOnDisconnect(r0, r9, r1, r10)
            goto L23
        L12:
            java.util.List<com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingDisconnect> r0 = r8.onDisconnectRequestQueue
            com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingDisconnect r7 = new com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingDisconnect
            r4 = 0
            r6 = 0
            java.lang.String r2 = "oc"
            r1 = r7
            r3 = r9
            r5 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            r0.add(r7)
        L23:
            r8.doIdleCheck()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.onDisconnectCancel(java.util.List, com.google.firebase.database.connection.RequestResultCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.connection.PersistentConnection
    public void interrupt(java.lang.String r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.logging.LogWrapper r0 = r3.logger
            boolean r0 = r0.logsDebug()
            if (r0 == 0) goto L24
            com.google.firebase.database.logging.LogWrapper r0 = r3.logger
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Connection interrupted for: "
            r1.<init>(r2)
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r1 = r1.toString()
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r0.debug(r1, r2)
        L24:
            java.util.HashSet<java.lang.String> r0 = r3.interruptReasons
            r0.add(r4)
            com.google.firebase.database.connection.Connection r4 = r3.realtime
            if (r4 == 0) goto L34
            r4.close()
            r4 = 0
            r3.realtime = r4
            goto L3d
        L34:
            com.google.firebase.database.connection.util.RetryHelper r4 = r3.retryHelper
            r4.cancel()
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r4 = com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState.Disconnected
            r3.connectionState = r4
        L3d:
            com.google.firebase.database.connection.util.RetryHelper r4 = r3.retryHelper
            r4.signalSuccess()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.interrupt(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.connection.PersistentConnection
    public void resume(java.lang.String r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.logging.LogWrapper r0 = r3.logger
            boolean r0 = r0.logsDebug()
            if (r0 == 0) goto L24
            com.google.firebase.database.logging.LogWrapper r0 = r3.logger
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Connection no longer interrupted for: "
            r1.<init>(r2)
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r1 = r1.toString()
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r0.debug(r1, r2)
        L24:
            java.util.HashSet<java.lang.String> r0 = r3.interruptReasons
            r0.remove(r4)
            boolean r4 = r3.shouldReconnect()
            if (r4 == 0) goto L38
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r4 = r3.connectionState
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r0 = com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState.Disconnected
            if (r4 != r0) goto L38
            r3.tryScheduleReconnect()
        L38:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.resume(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.connection.PersistentConnection
    public boolean isInterrupted(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashSet<java.lang.String> r0 = r1.interruptReasons
            boolean r2 = r0.contains(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.isInterrupted(java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean shouldReconnect() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashSet<java.lang.String> r0 = r1.interruptReasons
            int r0 = r0.size()
            if (r0 != 0) goto Lf
            r0 = 1
            goto L10
        Lf:
            r0 = 0
        L10:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.shouldReconnect():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.connection.PersistentConnection
    public void refreshAuthToken() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.logging.LogWrapper r0 = r3.logger
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r2 = "Auth token refresh requested"
            r0.debug(r2, r1)
            java.lang.String r0 = "token_refresh"
            r3.interrupt(r0)
            r3.resume(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.refreshAuthToken():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.connection.PersistentConnection
    public void refreshAuthToken(java.lang.String r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.logging.LogWrapper r0 = r3.logger
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r2 = "Auth token refreshed."
            r0.debug(r2, r1)
            r3.authToken = r4
            boolean r0 = r3.connected()
            if (r0 == 0) goto L20
            if (r4 == 0) goto L1d
            r3.upgradeAuth()
            goto L20
        L1d:
            r3.sendUnauth()
        L20:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.refreshAuthToken(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.connection.PersistentConnection
    public void refreshAppCheckToken() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.logging.LogWrapper r0 = r3.logger
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r2 = "App check token refresh requested"
            r0.debug(r2, r1)
            java.lang.String r0 = "token_refresh"
            r3.interrupt(r0)
            r3.resume(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.refreshAppCheckToken():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.connection.PersistentConnection
    public void refreshAppCheckToken(java.lang.String r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.logging.LogWrapper r0 = r3.logger
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r2 = "App check token refreshed."
            r0.debug(r2, r1)
            r3.appCheckToken = r4
            boolean r0 = r3.connected()
            if (r0 == 0) goto L20
            if (r4 == 0) goto L1d
            r3.upgradeAppCheck()
            goto L20
        L1d:
            r3.sendUnAppCheck()
        L20:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.refreshAppCheckToken(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void tryScheduleReconnect() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r6.shouldReconnect()
            if (r0 == 0) goto L3b
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r0 = r6.connectionState
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r1 = com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState.Disconnected
            r2 = 0
            if (r0 != r1) goto L14
            r0 = 1
            goto L15
        L14:
            r0 = r2
        L15:
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r1 = r6.connectionState
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r3 = "Not in disconnected state: %s"
            com.google.firebase.database.connection.ConnectionUtils.hardAssert(r0, r3, r1)
            boolean r0 = r6.forceAuthTokenRefresh
            boolean r1 = r6.forceAppCheckTokenRefresh
            com.google.firebase.database.logging.LogWrapper r3 = r6.logger
            java.lang.String r4 = "Scheduling connection attempt"
            java.lang.Object[] r5 = new java.lang.Object[r2]
            r3.debug(r4, r5)
            r6.forceAuthTokenRefresh = r2
            r6.forceAppCheckTokenRefresh = r2
            com.google.firebase.database.connection.util.RetryHelper r2 = r6.retryHelper
            com.google.firebase.database.connection.PersistentConnectionImpl$$ExternalSyntheticLambda4 r3 = new com.google.firebase.database.connection.PersistentConnectionImpl$$ExternalSyntheticLambda4
            r3.<init>(r6, r0, r1)
            r2.retry(r3)
        L3b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.tryScheduleReconnect():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$tryScheduleReconnect$3$com-google-firebase-database-connection-PersistentConnectionImpl, reason: not valid java name */
    /* synthetic */ void m93x61b0bb23(boolean r13, boolean r14) {
        /*
            r12 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r0 = r12.connectionState
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r1 = com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState.Disconnected
            r2 = 1
            r3 = 0
            if (r0 != r1) goto Lf
            r0 = r2
            goto L10
        Lf:
            r0 = r3
        L10:
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r1 = r12.connectionState
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r4 = "Not in disconnected state: %s"
            com.google.firebase.database.connection.ConnectionUtils.hardAssert(r0, r4, r1)
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r0 = com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState.GettingToken
            r12.connectionState = r0
            long r0 = r12.currentGetTokenAttempt
            r4 = 1
            long r0 = r0 + r4
            r12.currentGetTokenAttempt = r0
            com.google.android.gms.tasks.Task r10 = r12.fetchAuthToken(r13)
            com.google.android.gms.tasks.Task r11 = r12.fetchAppCheckToken(r14)
            r13 = 2
            com.google.android.gms.tasks.Task[] r13 = new com.google.android.gms.tasks.Task[r13]
            r13[r3] = r10
            r13[r2] = r11
            com.google.android.gms.tasks.Task r13 = com.google.android.gms.tasks.Tasks.whenAll(r13)
            java.util.concurrent.ScheduledExecutorService r14 = r12.executorService
            com.google.firebase.database.connection.PersistentConnectionImpl$$ExternalSyntheticLambda2 r2 = new com.google.firebase.database.connection.PersistentConnectionImpl$$ExternalSyntheticLambda2
            r6 = r2
            r7 = r12
            r8 = r0
            r6.<init>(r7, r8, r10, r11)
            com.google.android.gms.tasks.Task r13 = r13.addOnSuccessListener(r14, r2)
            java.util.concurrent.ScheduledExecutorService r14 = r12.executorService
            com.google.firebase.database.connection.PersistentConnectionImpl$$ExternalSyntheticLambda3 r2 = new com.google.firebase.database.connection.PersistentConnectionImpl$$ExternalSyntheticLambda3
            r2.<init>(r12, r0)
            r13.addOnFailureListener(r14, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.m93x61b0bb23(boolean, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$tryScheduleReconnect$1$com-google-firebase-database-connection-PersistentConnectionImpl, reason: not valid java name */
    /* synthetic */ void m91x8d51aae5(long r3, com.google.android.gms.tasks.Task r5, com.google.android.gms.tasks.Task r6, java.lang.Void r7) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = r2.currentGetTokenAttempt
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            r4 = 0
            if (r3 != 0) goto L3b
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r3 = r2.connectionState
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r7 = com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState.GettingToken
            if (r3 != r7) goto L2b
            com.google.firebase.database.logging.LogWrapper r3 = r2.logger
            java.lang.String r7 = "Successfully fetched token, opening connection"
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r3.debug(r7, r4)
            java.lang.Object r3 = r5.getResult()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r6.getResult()
            java.lang.String r4 = (java.lang.String) r4
            r2.openNetworkConnection(r3, r4)
            goto L44
        L2b:
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r3 = r2.connectionState
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r5 = com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState.Disconnected
            if (r3 != r5) goto L44
            com.google.firebase.database.logging.LogWrapper r3 = r2.logger
            java.lang.String r5 = "Not opening connection after token refresh, because connection was set to disconnected"
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r3.debug(r5, r4)
            goto L44
        L3b:
            com.google.firebase.database.logging.LogWrapper r3 = r2.logger
            java.lang.String r5 = "Ignoring getToken result, because this was not the latest attempt."
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r3.debug(r5, r4)
        L44:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.m91x8d51aae5(long, com.google.android.gms.tasks.Task, com.google.android.gms.tasks.Task, java.lang.Void):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$tryScheduleReconnect$2$com-google-firebase-database-connection-PersistentConnectionImpl, reason: not valid java name */
    /* synthetic */ void m92xf7813304(long r3, java.lang.Exception r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = r2.currentGetTokenAttempt
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            r4 = 0
            if (r3 != 0) goto L2a
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r3 = com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState.Disconnected
            r2.connectionState = r3
            com.google.firebase.database.logging.LogWrapper r3 = r2.logger
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Error fetching token: "
            r0.<init>(r1)
            java.lang.StringBuilder r5 = r0.append(r5)
            java.lang.String r5 = r5.toString()
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r3.debug(r5, r4)
            r2.tryScheduleReconnect()
            goto L33
        L2a:
            com.google.firebase.database.logging.LogWrapper r3 = r2.logger
            java.lang.String r5 = "Ignoring getToken error, because this was not the latest attempt."
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r3.debug(r5, r4)
        L33:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.m92xf7813304(long, java.lang.Exception):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.android.gms.tasks.Task<java.lang.String> fetchAuthToken(boolean r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.tasks.TaskCompletionSource r0 = new com.google.android.gms.tasks.TaskCompletionSource
            r0.<init>()
            com.google.firebase.database.logging.LogWrapper r1 = r4.logger
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r3 = "Trying to fetch auth token"
            r1.debug(r3, r2)
            com.google.firebase.database.connection.ConnectionTokenProvider r1 = r4.authTokenProvider
            com.google.firebase.database.connection.PersistentConnectionImpl$1 r2 = new com.google.firebase.database.connection.PersistentConnectionImpl$1
            r2.<init>(r4, r0)
            r1.getToken(r5, r2)
            com.google.android.gms.tasks.Task r5 = r0.getTask()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.fetchAuthToken(boolean):com.google.android.gms.tasks.Task");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.android.gms.tasks.Task<java.lang.String> fetchAppCheckToken(boolean r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.tasks.TaskCompletionSource r0 = new com.google.android.gms.tasks.TaskCompletionSource
            r0.<init>()
            com.google.firebase.database.logging.LogWrapper r1 = r4.logger
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r3 = "Trying to fetch app check token"
            r1.debug(r3, r2)
            com.google.firebase.database.connection.ConnectionTokenProvider r1 = r4.appCheckTokenProvider
            com.google.firebase.database.connection.PersistentConnectionImpl$2 r2 = new com.google.firebase.database.connection.PersistentConnectionImpl$2
            r2.<init>(r4, r0)
            r1.getToken(r5, r2)
            com.google.android.gms.tasks.Task r5 = r0.getTask()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.fetchAppCheckToken(boolean):com.google.android.gms.tasks.Task");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void openNetworkConnection(java.lang.String r8, java.lang.String r9) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r0 = r7.connectionState
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r1 = com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState.GettingToken
            r2 = 0
            if (r0 != r1) goto Le
            r0 = 1
            goto Lf
        Le:
            r0 = r2
        Lf:
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r1 = r7.connectionState
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r3 = "Trying to open network connection while in the wrong state: %s"
            com.google.firebase.database.connection.ConnectionUtils.hardAssert(r0, r3, r1)
            if (r8 != 0) goto L21
            com.google.firebase.database.connection.PersistentConnection$Delegate r0 = r7.delegate
            r0.onConnectionStatus(r2)
        L21:
            r7.authToken = r8
            r7.appCheckToken = r9
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r8 = com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState.Connecting
            r7.connectionState = r8
            com.google.firebase.database.connection.Connection r8 = new com.google.firebase.database.connection.Connection
            com.google.firebase.database.connection.ConnectionContext r1 = r7.context
            com.google.firebase.database.connection.HostInfo r2 = r7.hostInfo
            java.lang.String r3 = r7.cachedHost
            java.lang.String r5 = r7.lastSessionId
            r0 = r8
            r4 = r7
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.realtime = r8
            r8.open()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.openNetworkConnection(java.lang.String, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void sendOnDisconnect(java.lang.String r3, java.util.List<java.lang.String> r4, java.lang.Object r5, com.google.firebase.database.connection.RequestResultCallback r6) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.String r1 = "p"
            java.lang.String r4 = com.google.firebase.database.connection.ConnectionUtils.pathToString(r4)
            r0.put(r1, r4)
            java.lang.String r4 = "d"
            r0.put(r4, r5)
            com.google.firebase.database.connection.PersistentConnectionImpl$3 r4 = new com.google.firebase.database.connection.PersistentConnectionImpl$3
            r4.<init>(r2, r6)
            r2.sendAction(r3, r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.sendOnDisconnect(java.lang.String, java.util.List, java.lang.Object, com.google.firebase.database.connection.RequestResultCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void cancelSentTransactions() {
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
            java.util.Map<java.lang.Long, com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingPut> r1 = r5.outstandingPuts
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L14:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L3f
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r2 = r2.getValue()
            com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingPut r2 = (com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingPut) r2
            java.util.Map r3 = r2.getRequest()
            java.lang.String r4 = "h"
            boolean r3 = r3.containsKey(r4)
            if (r3 == 0) goto L14
            boolean r3 = r2.wasSent()
            if (r3 == 0) goto L14
            r0.add(r2)
            r1.remove()
            goto L14
        L3f:
            java.util.Iterator r0 = r0.iterator()
        L43:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L5a
            java.lang.Object r1 = r0.next()
            com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingPut r1 = (com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingPut) r1
            com.google.firebase.database.connection.RequestResultCallback r1 = r1.getOnComplete()
            java.lang.String r2 = "disconnected"
            r3 = 0
            r1.onRequestResult(r2, r3)
            goto L43
        L5a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.cancelSentTransactions():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void sendUnlisten(com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingListen r4) {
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
            com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec r1 = com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingListen.access$700(r4)
            java.util.List r1 = com.google.firebase.database.connection.PersistentConnectionImpl.QuerySpec.access$100(r1)
            java.lang.String r1 = com.google.firebase.database.connection.ConnectionUtils.pathToString(r1)
            java.lang.String r2 = "p"
            r0.put(r2, r1)
            java.lang.Long r1 = r4.getTag()
            if (r1 == 0) goto L33
            com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec r4 = r4.getQuery()
            java.util.Map r4 = com.google.firebase.database.connection.PersistentConnectionImpl.QuerySpec.access$200(r4)
            java.lang.String r2 = "q"
            r0.put(r2, r4)
            java.lang.String r4 = "t"
            r0.put(r4, r1)
        L33:
            java.lang.String r4 = "n"
            r1 = 0
            r3.sendAction(r4, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.sendUnlisten(com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingListen):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingListen removeListen(com.google.firebase.database.connection.PersistentConnectionImpl.QuerySpec r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.logging.LogWrapper r0 = r4.logger
            boolean r0 = r0.logsDebug()
            r1 = 0
            if (r0 == 0) goto L24
            com.google.firebase.database.logging.LogWrapper r0 = r4.logger
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "removing query "
            r2.<init>(r3)
            java.lang.StringBuilder r2 = r2.append(r5)
            java.lang.String r2 = r2.toString()
            java.lang.Object[] r3 = new java.lang.Object[r1]
            r0.debug(r2, r3)
        L24:
            java.util.Map<com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec, com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingListen> r0 = r4.listens
            boolean r0 = r0.containsKey(r5)
            if (r0 != 0) goto L52
            com.google.firebase.database.logging.LogWrapper r0 = r4.logger
            boolean r0 = r0.logsDebug()
            if (r0 == 0) goto L50
            com.google.firebase.database.logging.LogWrapper r0 = r4.logger
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Trying to remove listener for QuerySpec "
            r2.<init>(r3)
            java.lang.StringBuilder r5 = r2.append(r5)
            java.lang.String r2 = " but no listener exists."
            java.lang.StringBuilder r5 = r5.append(r2)
            java.lang.String r5 = r5.toString()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r0.debug(r5, r1)
        L50:
            r5 = 0
            return r5
        L52:
            java.util.Map<com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec, com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingListen> r0 = r4.listens
            java.lang.Object r0 = r0.get(r5)
            com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingListen r0 = (com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingListen) r0
            java.util.Map<com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec, com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingListen> r1 = r4.listens
            r1.remove(r5)
            r4.doIdleCheck()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.removeListen(com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec):com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingListen");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.Collection<com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingListen> removeListens(java.util.List<java.lang.String> r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.logging.LogWrapper r0 = r4.logger
            boolean r0 = r0.logsDebug()
            if (r0 == 0) goto L24
            com.google.firebase.database.logging.LogWrapper r0 = r4.logger
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "removing all listens at path "
            r1.<init>(r2)
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.String r1 = r1.toString()
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r0.debug(r1, r2)
        L24:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Map<com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec, com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingListen> r1 = r4.listens
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L33:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L59
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec r3 = (com.google.firebase.database.connection.PersistentConnectionImpl.QuerySpec) r3
            java.lang.Object r2 = r2.getValue()
            com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingListen r2 = (com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingListen) r2
            java.util.List r3 = com.google.firebase.database.connection.PersistentConnectionImpl.QuerySpec.access$100(r3)
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L33
            r0.add(r2)
            goto L33
        L59:
            java.util.Iterator r5 = r0.iterator()
        L5d:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L73
            java.lang.Object r1 = r5.next()
            com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingListen r1 = (com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingListen) r1
            java.util.Map<com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec, com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingListen> r2 = r4.listens
            com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec r1 = r1.getQuery()
            r2.remove(r1)
            goto L5d
        L73:
            r4.doIdleCheck()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.removeListens(java.util.List):java.util.Collection");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void onDataPush(java.lang.String r11, java.util.Map<java.lang.String, java.lang.Object> r12) {
        /*
            Method dump skipped, instruction units count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.onDataPush(java.lang.String, java.util.Map):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void onListenRevoked(java.util.List<java.lang.String> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Collection r4 = r3.removeListens(r4)
            if (r4 == 0) goto L26
            java.util.Iterator r4 = r4.iterator()
        Lf:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L26
            java.lang.Object r0 = r4.next()
            com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingListen r0 = (com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingListen) r0
            com.google.firebase.database.connection.RequestResultCallback r0 = com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingListen.access$800(r0)
            java.lang.String r1 = "permission_denied"
            r2 = 0
            r0.onRequestResult(r1, r2)
            goto Lf
        L26:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.onListenRevoked(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void onAuthRevoked(java.lang.String r4, java.lang.String r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.logging.LogWrapper r0 = r3.logger
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Auth token revoked: "
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r1 = " ("
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r5 = ")"
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            r5 = 0
            java.lang.Object[] r1 = new java.lang.Object[r5]
            r0.debug(r4, r1)
            r4 = 0
            r3.authToken = r4
            r4 = 1
            r3.forceAuthTokenRefresh = r4
            com.google.firebase.database.connection.PersistentConnection$Delegate r4 = r3.delegate
            r4.onConnectionStatus(r5)
            com.google.firebase.database.connection.Connection r4 = r3.realtime
            r4.close()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.onAuthRevoked(java.lang.String, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void onAppCheckRevoked(java.lang.String r4, java.lang.String r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.logging.LogWrapper r0 = r3.logger
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "App check token revoked: "
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r1 = " ("
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r5 = ")"
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            r5 = 0
            java.lang.Object[] r5 = new java.lang.Object[r5]
            r0.debug(r4, r5)
            r4 = 0
            r3.appCheckToken = r4
            r4 = 1
            r3.forceAppCheckTokenRefresh = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.onAppCheckRevoked(java.lang.String, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void onSecurityDebugPacket(java.util.Map<java.lang.String, java.lang.Object> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.logging.LogWrapper r0 = r2.logger
            java.lang.String r1 = "msg"
            java.lang.Object r3 = r3.get(r1)
            java.lang.String r3 = (java.lang.String) r3
            r0.info(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.onSecurityDebugPacket(java.util.Map):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void upgradeAuth() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.sendAuthHelper(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.upgradeAuth():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void upgradeAppCheck() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.sendAppCheckTokenHelper(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.upgradeAppCheck():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void sendAuthAndRestoreState() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r1.sendAuthHelper(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.sendAuthAndRestoreState():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void sendAuthHelper(boolean r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r5.connected()
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r1 = r5.connectionState
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "Must be connected to send auth, but was: %s"
            com.google.firebase.database.connection.ConnectionUtils.hardAssert(r0, r2, r1)
            com.google.firebase.database.logging.LogWrapper r0 = r5.logger
            boolean r0 = r0.logsDebug()
            if (r0 == 0) goto L26
            com.google.firebase.database.logging.LogWrapper r0 = r5.logger
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r2 = "Sending auth."
            r0.debug(r2, r1)
        L26:
            com.google.firebase.database.connection.PersistentConnectionImpl$4 r0 = new com.google.firebase.database.connection.PersistentConnectionImpl$4
            r0.<init>(r5, r6)
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            java.lang.String r1 = r5.authToken
            com.google.firebase.database.util.GAuthToken r1 = com.google.firebase.database.util.GAuthToken.tryParseFromString(r1)
            r2 = 1
            java.lang.String r3 = "cred"
            if (r1 == 0) goto L57
            java.lang.String r4 = r1.getToken()
            r6.put(r3, r4)
            java.util.Map r3 = r1.getAuth()
            if (r3 == 0) goto L51
            java.lang.String r3 = "authvar"
            java.util.Map r1 = r1.getAuth()
            r6.put(r3, r1)
        L51:
            java.lang.String r1 = "gauth"
            r5.sendSensitive(r1, r2, r6, r0)
            goto L61
        L57:
            java.lang.String r1 = r5.authToken
            r6.put(r3, r1)
            java.lang.String r1 = "auth"
            r5.sendSensitive(r1, r2, r6, r0)
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.sendAuthHelper(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void sendAppCheckTokenHelper(boolean r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r5.appCheckToken
            if (r0 != 0) goto Ld
            r5.restoreState()
            return
        Ld:
            boolean r0 = r5.connected()
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r1 = r5.connectionState
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "Must be connected to send auth, but was: %s"
            com.google.firebase.database.connection.ConnectionUtils.hardAssert(r0, r2, r1)
            com.google.firebase.database.logging.LogWrapper r0 = r5.logger
            boolean r0 = r0.logsDebug()
            r1 = 0
            if (r0 == 0) goto L2e
            com.google.firebase.database.logging.LogWrapper r0 = r5.logger
            java.lang.String r2 = "Sending app check."
            java.lang.Object[] r3 = new java.lang.Object[r1]
            r0.debug(r2, r3)
        L2e:
            com.google.firebase.database.connection.PersistentConnectionImpl$$ExternalSyntheticLambda0 r0 = new com.google.firebase.database.connection.PersistentConnectionImpl$$ExternalSyntheticLambda0
            r0.<init>(r5, r6)
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            java.lang.String r2 = r5.appCheckToken
            r3 = 1
            if (r2 == 0) goto L3f
            r2 = r3
            goto L40
        L3f:
            r2 = r1
        L40:
            java.lang.String r4 = "App check token must be set!"
            java.lang.Object[] r1 = new java.lang.Object[r1]
            com.google.firebase.database.connection.ConnectionUtils.hardAssert(r2, r4, r1)
            java.lang.String r1 = "token"
            java.lang.String r2 = r5.appCheckToken
            r6.put(r1, r2)
            java.lang.String r1 = "appcheck"
            r5.sendSensitive(r1, r3, r6, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.sendAppCheckTokenHelper(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$sendAppCheckTokenHelper$4$com-google-firebase-database-connection-PersistentConnectionImpl, reason: not valid java name */
    /* synthetic */ void m90x312f60c9(boolean r6, java.util.Map r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "s"
            java.lang.Object r0 = r7.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = "ok"
            boolean r1 = r0.equals(r1)
            r2 = 0
            if (r1 == 0) goto L19
            r5.invalidAppCheckTokenCount = r2
            goto L4d
        L19:
            r1 = 0
            r5.appCheckToken = r1
            r1 = 1
            r5.forceAppCheckTokenRefresh = r1
            java.lang.String r1 = "d"
            java.lang.Object r7 = r7.get(r1)
            java.lang.String r7 = (java.lang.String) r7
            com.google.firebase.database.logging.LogWrapper r1 = r5.logger
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "App check failed: "
            r3.<init>(r4)
            java.lang.StringBuilder r0 = r3.append(r0)
            java.lang.String r3 = " ("
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.StringBuilder r7 = r0.append(r7)
            java.lang.String r0 = ")"
            java.lang.StringBuilder r7 = r7.append(r0)
            java.lang.String r7 = r7.toString()
            java.lang.Object[] r0 = new java.lang.Object[r2]
            r1.debug(r7, r0)
        L4d:
            if (r6 == 0) goto L52
            r5.restoreState()
        L52:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.m90x312f60c9(boolean, java.util.Map):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void sendUnauth() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.connected()
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.String r3 = "Must be connected to send unauth."
            com.google.firebase.database.connection.ConnectionUtils.hardAssert(r0, r3, r2)
            java.lang.String r0 = r4.authToken
            if (r0 != 0) goto L17
            r0 = 1
            goto L18
        L17:
            r0 = r1
        L18:
            java.lang.String r2 = "Auth token must not be set."
            java.lang.Object[] r1 = new java.lang.Object[r1]
            com.google.firebase.database.connection.ConnectionUtils.hardAssert(r0, r2, r1)
            java.util.Map r0 = java.util.Collections.emptyMap()
            r1 = 0
            java.lang.String r2 = "unauth"
            r4.sendAction(r2, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.sendUnauth():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void sendUnAppCheck() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.connected()
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.String r3 = "Must be connected to send unauth."
            com.google.firebase.database.connection.ConnectionUtils.hardAssert(r0, r3, r2)
            java.lang.String r0 = r4.appCheckToken
            if (r0 != 0) goto L17
            r0 = 1
            goto L18
        L17:
            r0 = r1
        L18:
            java.lang.String r2 = "App check token must not be set."
            java.lang.Object[] r1 = new java.lang.Object[r1]
            com.google.firebase.database.connection.ConnectionUtils.hardAssert(r0, r2, r1)
            java.util.Map r0 = java.util.Collections.emptyMap()
            r1 = 0
            java.lang.String r2 = "unappcheck"
            r4.sendAction(r2, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.sendUnAppCheck():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void restoreTokens() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.logging.LogWrapper r0 = r5.logger
            boolean r0 = r0.logsDebug()
            r1 = 0
            if (r0 == 0) goto L17
            com.google.firebase.database.logging.LogWrapper r0 = r5.logger
            java.lang.String r2 = "calling restore tokens"
            java.lang.Object[] r3 = new java.lang.Object[r1]
            r0.debug(r2, r3)
        L17:
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r0 = r5.connectionState
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r2 = com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState.Connecting
            r3 = 1
            if (r0 != r2) goto L20
            r0 = r3
            goto L21
        L20:
            r0 = r1
        L21:
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r2 = r5.connectionState
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r4 = "Wanted to restore tokens, but was in wrong state: %s"
            com.google.firebase.database.connection.ConnectionUtils.hardAssert(r0, r4, r2)
            java.lang.String r0 = r5.authToken
            if (r0 == 0) goto L49
            com.google.firebase.database.logging.LogWrapper r0 = r5.logger
            boolean r0 = r0.logsDebug()
            if (r0 == 0) goto L41
            com.google.firebase.database.logging.LogWrapper r0 = r5.logger
            java.lang.String r2 = "Restoring auth."
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r0.debug(r2, r1)
        L41:
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r0 = com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState.Authenticating
            r5.connectionState = r0
            r5.sendAuthAndRestoreState()
            goto L61
        L49:
            com.google.firebase.database.logging.LogWrapper r0 = r5.logger
            boolean r0 = r0.logsDebug()
            if (r0 == 0) goto L5a
            com.google.firebase.database.logging.LogWrapper r0 = r5.logger
            java.lang.String r2 = "Not restoring auth because auth token is null."
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r0.debug(r2, r1)
        L5a:
            com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionState r0 = com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionState.Connected
            r5.connectionState = r0
            r5.sendAppCheckTokenHelper(r3)
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.restoreTokens():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void restoreState() {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.restoreState():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void handleTimestamp(long r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.logging.LogWrapper r0 = r3.logger
            boolean r0 = r0.logsDebug()
            if (r0 == 0) goto L17
            com.google.firebase.database.logging.LogWrapper r0 = r3.logger
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r2 = "handling timestamp"
            r0.debug(r2, r1)
        L17:
            long r0 = java.lang.System.currentTimeMillis()
            long r4 = r4 - r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.String r1 = "serverTimeOffset"
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            r0.put(r1, r4)
            com.google.firebase.database.connection.PersistentConnection$Delegate r4 = r3.delegate
            r4.onServerInfoUpdate(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.handleTimestamp(long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.Map<java.lang.String, java.lang.Object> getPutObject(java.util.List<java.lang.String> r3, java.lang.Object r4, java.lang.String r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.String r1 = "p"
            java.lang.String r3 = com.google.firebase.database.connection.ConnectionUtils.pathToString(r3)
            r0.put(r1, r3)
            java.lang.String r3 = "d"
            r0.put(r3, r4)
            if (r5 == 0) goto L1f
            java.lang.String r3 = "h"
            r0.put(r3, r5)
        L1f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.getPutObject(java.util.List, java.lang.Object, java.lang.String):java.util.Map");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void putInternal(java.lang.String r5, java.util.List<java.lang.String> r6, java.lang.Object r7, java.lang.String r8, com.google.firebase.database.connection.RequestResultCallback r9) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map r6 = r4.getPutObject(r6, r7, r8)
            long r7 = r4.writeCounter
            r0 = 1
            long r0 = r0 + r7
            r4.writeCounter = r0
            java.util.Map<java.lang.Long, com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingPut> r0 = r4.outstandingPuts
            java.lang.Long r1 = java.lang.Long.valueOf(r7)
            com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingPut r2 = new com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingPut
            r3 = 0
            r2.<init>(r5, r6, r9, r3)
            r0.put(r1, r2)
            boolean r5 = r4.canSendWrites()
            if (r5 == 0) goto L28
            r4.sendPut(r7)
        L28:
            long r5 = java.lang.System.currentTimeMillis()
            r4.lastWriteTimestamp = r5
            r4.doIdleCheck()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.putInternal(java.lang.String, java.util.List, java.lang.Object, java.lang.String, com.google.firebase.database.connection.RequestResultCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void sendPut(long r11) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r10.canSendWrites()
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r2 = "sendPut called when we can't send writes (we're disconnected or writes are paused)."
            com.google.firebase.database.connection.ConnectionUtils.hardAssert(r0, r2, r1)
            java.util.Map<java.lang.Long, com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingPut> r0 = r10.outstandingPuts
            java.lang.Long r1 = java.lang.Long.valueOf(r11)
            java.lang.Object r0 = r0.get(r1)
            r6 = r0
            com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingPut r6 = (com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingPut) r6
            com.google.firebase.database.connection.RequestResultCallback r7 = r6.getOnComplete()
            java.lang.String r0 = r6.getAction()
            r6.markSent()
            java.util.Map r8 = r6.getRequest()
            com.google.firebase.database.connection.PersistentConnectionImpl$5 r9 = new com.google.firebase.database.connection.PersistentConnectionImpl$5
            r1 = r9
            r2 = r10
            r3 = r0
            r4 = r11
            r1.<init>(r2, r3, r4, r6, r7)
            r10.sendAction(r0, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.sendPut(long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void sendGet(java.lang.Long r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.canSendReads()
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.String r3 = "sendGet called when we can't send gets"
            com.google.firebase.database.connection.ConnectionUtils.hardAssert(r0, r3, r2)
            java.util.Map<java.lang.Long, com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingGet> r0 = r4.outstandingGets
            java.lang.Object r0 = r0.get(r5)
            com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingGet r0 = (com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingGet) r0
            boolean r2 = com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingGet.access$2100(r0)
            if (r2 != 0) goto L44
            com.google.firebase.database.logging.LogWrapper r2 = r4.logger
            boolean r2 = r2.logsDebug()
            if (r2 == 0) goto L44
            com.google.firebase.database.logging.LogWrapper r0 = r4.logger
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "get"
            r2.<init>(r3)
            java.lang.StringBuilder r5 = r2.append(r5)
            java.lang.String r2 = " cancelled, ignoring."
            java.lang.StringBuilder r5 = r5.append(r2)
            java.lang.String r5 = r5.toString()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r0.debug(r5, r1)
            return
        L44:
            java.util.Map r1 = com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingGet.access$2200(r0)
            com.google.firebase.database.connection.PersistentConnectionImpl$6 r2 = new com.google.firebase.database.connection.PersistentConnectionImpl$6
            r2.<init>(r4, r5, r0)
            java.lang.String r5 = "g"
            r4.sendAction(r5, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.sendGet(java.lang.Long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void sendListen(com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingListen r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec r1 = r7.getQuery()
            java.util.List r1 = com.google.firebase.database.connection.PersistentConnectionImpl.QuerySpec.access$100(r1)
            java.lang.String r1 = com.google.firebase.database.connection.ConnectionUtils.pathToString(r1)
            java.lang.String r2 = "p"
            r0.put(r2, r1)
            java.lang.Long r1 = r7.getTag()
            java.lang.String r2 = "q"
            if (r1 == 0) goto L33
            com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec r3 = com.google.firebase.database.connection.PersistentConnectionImpl.OutstandingListen.access$700(r7)
            java.util.Map r3 = com.google.firebase.database.connection.PersistentConnectionImpl.QuerySpec.access$200(r3)
            r0.put(r2, r3)
            java.lang.String r3 = "t"
            r0.put(r3, r1)
        L33:
            com.google.firebase.database.connection.ListenHashProvider r1 = r7.getHashFunction()
            java.lang.String r3 = "h"
            java.lang.String r4 = r1.getSimpleHash()
            r0.put(r3, r4)
            boolean r3 = r1.shouldIncludeCompoundHash()
            if (r3 == 0) goto L83
            com.google.firebase.database.connection.CompoundHash r1 = r1.getCompoundHash()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.List r4 = r1.getPosts()
            java.util.Iterator r4 = r4.iterator()
        L57:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L6b
            java.lang.Object r5 = r4.next()
            java.util.List r5 = (java.util.List) r5
            java.lang.String r5 = com.google.firebase.database.connection.ConnectionUtils.pathToString(r5)
            r3.add(r5)
            goto L57
        L6b:
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.lang.String r5 = "hs"
            java.util.List r1 = r1.getHashes()
            r4.put(r5, r1)
            java.lang.String r1 = "ps"
            r4.put(r1, r3)
            java.lang.String r1 = "ch"
            r0.put(r1, r4)
        L83:
            com.google.firebase.database.connection.PersistentConnectionImpl$7 r1 = new com.google.firebase.database.connection.PersistentConnectionImpl$7
            r1.<init>(r6, r7)
            r6.sendAction(r2, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.sendListen(com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingListen):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void sendStats(java.util.Map<java.lang.String, java.lang.Integer> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L20
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.String r1 = "c"
            r0.put(r1, r3)
            com.google.firebase.database.connection.PersistentConnectionImpl$8 r3 = new com.google.firebase.database.connection.PersistentConnectionImpl$8
            r3.<init>(r2)
            java.lang.String r1 = "s"
            r2.sendAction(r1, r0, r3)
            goto L32
        L20:
            com.google.firebase.database.logging.LogWrapper r3 = r2.logger
            boolean r3 = r3.logsDebug()
            if (r3 == 0) goto L32
            com.google.firebase.database.logging.LogWrapper r3 = r2.logger
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r1 = "Not sending stats because stats are empty"
            r3.debug(r1, r0)
        L32:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.sendStats(java.util.Map):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void warnOnListenerWarnings(java.util.List<java.lang.String> r4, com.google.firebase.database.connection.PersistentConnectionImpl.QuerySpec r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "no_index"
            boolean r4 = r4.contains(r0)
            if (r4 == 0) goto L58
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "\".indexOn\": \""
            r4.<init>(r0)
            java.util.Map r0 = com.google.firebase.database.connection.PersistentConnectionImpl.QuerySpec.access$200(r5)
            java.lang.String r1 = "i"
            java.lang.Object r0 = r0.get(r1)
            java.lang.StringBuilder r4 = r4.append(r0)
            r0 = 34
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r4 = r4.toString()
            com.google.firebase.database.logging.LogWrapper r0 = r3.logger
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Using an unspecified index. Your data will be downloaded and filtered on the client. Consider adding '"
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r1 = "' at "
            java.lang.StringBuilder r4 = r4.append(r1)
            java.util.List r5 = com.google.firebase.database.connection.PersistentConnectionImpl.QuerySpec.access$100(r5)
            java.lang.String r5 = com.google.firebase.database.connection.ConnectionUtils.pathToString(r5)
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r5 = " to your security and Firebase Database rules for better performance"
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            r0.warn(r4)
        L58:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.warnOnListenerWarnings(java.util.List, com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void sendConnectStats() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.google.firebase.database.connection.ConnectionContext r1 = r6.context
            boolean r1 = r1.isPersistenceEnabled()
            r2 = 1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            if (r1 == 0) goto L1c
            java.lang.String r1 = "persistence.android.enabled"
            r0.put(r1, r2)
        L1c:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "sdk.android."
            r1.<init>(r3)
            com.google.firebase.database.connection.ConnectionContext r3 = r6.context
            java.lang.String r3 = r3.getClientSdkVersion()
            r4 = 46
            r5 = 45
            java.lang.String r3 = r3.replace(r4, r5)
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.put(r1, r2)
            com.google.firebase.database.logging.LogWrapper r1 = r6.logger
            boolean r1 = r1.logsDebug()
            if (r1 == 0) goto L4e
            com.google.firebase.database.logging.LogWrapper r1 = r6.logger
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r3 = "Sending first connection stats"
            r1.debug(r3, r2)
        L4e:
            r6.sendStats(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.sendConnectStats():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void sendAction(java.lang.String r2, java.util.Map<java.lang.String, java.lang.Object> r3, com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionRequestCallback r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.sendSensitive(r2, r0, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.sendAction(java.lang.String, java.util.Map, com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionRequestCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void sendSensitive(java.lang.String r6, boolean r7, java.util.Map<java.lang.String, java.lang.Object> r8, com.google.firebase.database.connection.PersistentConnectionImpl.ConnectionRequestCallback r9) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = r5.nextRequestNumber()
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.String r3 = "r"
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
            r2.put(r3, r4)
            java.lang.String r3 = "a"
            r2.put(r3, r6)
            java.lang.String r6 = "b"
            r2.put(r6, r8)
            com.google.firebase.database.connection.Connection r6 = r5.realtime
            r6.sendRequest(r2, r7)
            java.util.Map<java.lang.Long, com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionRequestCallback> r6 = r5.requestCBHash
            java.lang.Long r7 = java.lang.Long.valueOf(r0)
            r6.put(r7, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.sendSensitive(java.lang.String, boolean, java.util.Map, com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionRequestCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private long nextRequestNumber() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = r4.requestCounter
            r2 = 1
            long r2 = r2 + r0
            r4.requestCounter = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.nextRequestNumber():long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void doIdleCheck() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r5.isIdle()
            if (r0 == 0) goto L26
            java.util.concurrent.ScheduledFuture<?> r0 = r5.inactivityTimer
            if (r0 == 0) goto L13
            r1 = 0
            r0.cancel(r1)
        L13:
            java.util.concurrent.ScheduledExecutorService r0 = r5.executorService
            com.google.firebase.database.connection.PersistentConnectionImpl$9 r1 = new com.google.firebase.database.connection.PersistentConnectionImpl$9
            r1.<init>(r5)
            r2 = 60000(0xea60, double:2.9644E-319)
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.util.concurrent.ScheduledFuture r0 = r0.schedule(r1, r2, r4)
            r5.inactivityTimer = r0
            goto L3a
        L26:
            java.lang.String r0 = "connection_idle"
            boolean r1 = r5.isInterrupted(r0)
            if (r1 == 0) goto L3a
            boolean r1 = r5.isIdle()
            r1 = r1 ^ 1
            com.google.firebase.database.connection.ConnectionUtils.hardAssert(r1)
            r5.resume(r0)
        L3a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.doIdleCheck():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean isIdle() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<com.google.firebase.database.connection.PersistentConnectionImpl$QuerySpec, com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingListen> r0 = r1.listens
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L2b
            java.util.Map<java.lang.Long, com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingGet> r0 = r1.outstandingGets
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L2b
            java.util.Map<java.lang.Long, com.google.firebase.database.connection.PersistentConnectionImpl$ConnectionRequestCallback> r0 = r1.requestCBHash
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L2b
            boolean r0 = r1.hasOnDisconnects
            if (r0 != 0) goto L2b
            java.util.Map<java.lang.Long, com.google.firebase.database.connection.PersistentConnectionImpl$OutstandingPut> r0 = r1.outstandingPuts
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L2b
            r0 = 1
            goto L2c
        L2b:
            r0 = 0
        L2c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.isIdle():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean idleHasTimedOut() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = java.lang.System.currentTimeMillis()
            boolean r2 = r6.isIdle()
            if (r2 == 0) goto L1b
            long r2 = r6.lastWriteTimestamp
            r4 = 60000(0xea60, double:2.9644E-319)
            long r2 = r2 + r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L1b
            r0 = 1
            goto L1c
        L1b:
            r0 = 0
        L1c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.idleHasTimedOut():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void injectConnectionFailure() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.connection.Connection r0 = r1.realtime
            if (r0 == 0) goto Lc
            r0.injectConnectionFailure()
        Lc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.PersistentConnectionImpl.injectConnectionFailure():void");
    }
}
