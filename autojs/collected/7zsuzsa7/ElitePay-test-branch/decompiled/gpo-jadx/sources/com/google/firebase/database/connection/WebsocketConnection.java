package com.google.firebase.database.connection;

import com.google.firebase.database.connection.util.StringListReader;
import com.google.firebase.database.logging.LogWrapper;
import com.google.firebase.database.tubesock.WebSocket;
import com.google.firebase.database.tubesock.WebSocketEventHandler;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes.dex */
class WebsocketConnection {
    private static final long CONNECT_TIMEOUT_MS = 30000;
    private static final long KEEP_ALIVE_TIMEOUT_MS = 45000;
    private static final int MAX_FRAME_SIZE = 16384;
    private static long connectionId;
    private WSClient conn;
    private ScheduledFuture<?> connectTimeout;
    private final ConnectionContext connectionContext;
    private Delegate delegate;
    private boolean everConnected;
    private final ScheduledExecutorService executorService;
    private StringListReader frameReader;
    private boolean isClosed;
    private ScheduledFuture<?> keepAlive;
    private final LogWrapper logger;
    private long totalFrames;

    public interface Delegate {
        void onDisconnect(boolean z);

        void onMessage(Map<String, Object> map);
    }

    private interface WSClient {
        void close();

        void connect();

        void send(String str);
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void start() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.start():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.util.concurrent.ScheduledFuture access$000(com.google.firebase.database.connection.WebsocketConnection r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.ScheduledFuture<?> r1 = r1.connectTimeout
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.access$000(com.google.firebase.database.connection.WebsocketConnection):java.util.concurrent.ScheduledFuture");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ boolean access$102(com.google.firebase.database.connection.WebsocketConnection r1, boolean r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.everConnected = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.access$102(com.google.firebase.database.connection.WebsocketConnection, boolean):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.logging.LogWrapper access$200(com.google.firebase.database.connection.WebsocketConnection r1) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.access$200(com.google.firebase.database.connection.WebsocketConnection):com.google.firebase.database.logging.LogWrapper");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$300(com.google.firebase.database.connection.WebsocketConnection r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.resetKeepAlive()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.access$300(com.google.firebase.database.connection.WebsocketConnection):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.util.concurrent.ScheduledExecutorService access$400(com.google.firebase.database.connection.WebsocketConnection r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.ScheduledExecutorService r1 = r1.executorService
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.access$400(com.google.firebase.database.connection.WebsocketConnection):java.util.concurrent.ScheduledExecutorService");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$500(com.google.firebase.database.connection.WebsocketConnection r1, java.lang.String r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.handleIncomingFrame(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.access$500(com.google.firebase.database.connection.WebsocketConnection, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$600(com.google.firebase.database.connection.WebsocketConnection r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.onClosed()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.access$600(com.google.firebase.database.connection.WebsocketConnection):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$800(com.google.firebase.database.connection.WebsocketConnection r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.closeIfNeverConnected()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.access$800(com.google.firebase.database.connection.WebsocketConnection):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.connection.WebsocketConnection.WSClient access$900(com.google.firebase.database.connection.WebsocketConnection r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.connection.WebsocketConnection$WSClient r1 = r1.conn
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.access$900(com.google.firebase.database.connection.WebsocketConnection):com.google.firebase.database.connection.WebsocketConnection$WSClient");
    }

    private class WSClientTubesock implements WSClient, WebSocketEventHandler {
        final /* synthetic */ WebsocketConnection this$0;
        private WebSocket ws;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ WSClientTubesock(com.google.firebase.database.connection.WebsocketConnection r2, com.google.firebase.database.tubesock.WebSocket r3, com.google.firebase.database.connection.WebsocketConnection.AnonymousClass1 r4) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.WSClientTubesock.<init>(com.google.firebase.database.connection.WebsocketConnection, com.google.firebase.database.tubesock.WebSocket, com.google.firebase.database.connection.WebsocketConnection$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private WSClientTubesock(com.google.firebase.database.connection.WebsocketConnection r2, com.google.firebase.database.tubesock.WebSocket r3) {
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
                r1.ws = r3
                r3.setEventHandler(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.WSClientTubesock.<init>(com.google.firebase.database.connection.WebsocketConnection, com.google.firebase.database.tubesock.WebSocket):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.google.firebase.database.tubesock.WebSocketEventHandler
        public void onOpen() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.connection.WebsocketConnection r0 = r2.this$0
                java.util.concurrent.ScheduledExecutorService r0 = com.google.firebase.database.connection.WebsocketConnection.access$400(r0)
                com.google.firebase.database.connection.WebsocketConnection$WSClientTubesock$1 r1 = new com.google.firebase.database.connection.WebsocketConnection$WSClientTubesock$1
                r1.<init>(r2)
                r0.execute(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.WSClientTubesock.onOpen():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.google.firebase.database.tubesock.WebSocketEventHandler
        public void onMessage(com.google.firebase.database.tubesock.WebSocketMessage r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r4 = r4.getText()
                com.google.firebase.database.connection.WebsocketConnection r0 = r3.this$0
                com.google.firebase.database.logging.LogWrapper r0 = com.google.firebase.database.connection.WebsocketConnection.access$200(r0)
                boolean r0 = r0.logsDebug()
                if (r0 == 0) goto L30
                com.google.firebase.database.connection.WebsocketConnection r0 = r3.this$0
                com.google.firebase.database.logging.LogWrapper r0 = com.google.firebase.database.connection.WebsocketConnection.access$200(r0)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "ws message: "
                r1.<init>(r2)
                java.lang.StringBuilder r1 = r1.append(r4)
                java.lang.String r1 = r1.toString()
                r2 = 0
                java.lang.Object[] r2 = new java.lang.Object[r2]
                r0.debug(r1, r2)
            L30:
                com.google.firebase.database.connection.WebsocketConnection r0 = r3.this$0
                java.util.concurrent.ScheduledExecutorService r0 = com.google.firebase.database.connection.WebsocketConnection.access$400(r0)
                com.google.firebase.database.connection.WebsocketConnection$WSClientTubesock$2 r1 = new com.google.firebase.database.connection.WebsocketConnection$WSClientTubesock$2
                r1.<init>(r3, r4)
                r0.execute(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.WSClientTubesock.onMessage(com.google.firebase.database.tubesock.WebSocketMessage):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.google.firebase.database.tubesock.WebSocketEventHandler
        public void onClose() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.connection.WebsocketConnection r0 = r2.this$0
                java.util.concurrent.ScheduledExecutorService r0 = com.google.firebase.database.connection.WebsocketConnection.access$400(r0)
                com.google.firebase.database.connection.WebsocketConnection$WSClientTubesock$3 r1 = new com.google.firebase.database.connection.WebsocketConnection$WSClientTubesock$3
                r1.<init>(r2)
                r0.execute(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.WSClientTubesock.onClose():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.google.firebase.database.tubesock.WebSocketEventHandler
        public void onError(com.google.firebase.database.tubesock.WebSocketException r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.connection.WebsocketConnection r0 = r2.this$0
                java.util.concurrent.ScheduledExecutorService r0 = com.google.firebase.database.connection.WebsocketConnection.access$400(r0)
                com.google.firebase.database.connection.WebsocketConnection$WSClientTubesock$4 r1 = new com.google.firebase.database.connection.WebsocketConnection$WSClientTubesock$4
                r1.<init>(r2, r3)
                r0.execute(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.WSClientTubesock.onError(com.google.firebase.database.tubesock.WebSocketException):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.google.firebase.database.tubesock.WebSocketEventHandler
        public void onLogMessage(java.lang.String r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.connection.WebsocketConnection r0 = r3.this$0
                com.google.firebase.database.logging.LogWrapper r0 = com.google.firebase.database.connection.WebsocketConnection.access$200(r0)
                boolean r0 = r0.logsDebug()
                if (r0 == 0) goto L2c
                com.google.firebase.database.connection.WebsocketConnection r0 = r3.this$0
                com.google.firebase.database.logging.LogWrapper r0 = com.google.firebase.database.connection.WebsocketConnection.access$200(r0)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Tubesock: "
                r1.<init>(r2)
                java.lang.StringBuilder r4 = r1.append(r4)
                java.lang.String r4 = r4.toString()
                r1 = 0
                java.lang.Object[] r1 = new java.lang.Object[r1]
                r0.debug(r4, r1)
            L2c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.WSClientTubesock.onLogMessage(java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.google.firebase.database.connection.WebsocketConnection.WSClient
        public void send(java.lang.String r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.tubesock.WebSocket r0 = r1.ws
                r0.send(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.WSClientTubesock.send(java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.google.firebase.database.connection.WebsocketConnection.WSClient
        public void close() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.tubesock.WebSocket r0 = r1.ws
                r0.close()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.WSClientTubesock.close():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void shutdown() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.tubesock.WebSocket r0 = r3.ws
                r0.close()
                com.google.firebase.database.tubesock.WebSocket r0 = r3.ws     // Catch: java.lang.InterruptedException -> L10
                r0.blockClose()     // Catch: java.lang.InterruptedException -> L10
                goto L1c
            L10:
                r0 = move-exception
                com.google.firebase.database.connection.WebsocketConnection r1 = r3.this$0
                com.google.firebase.database.logging.LogWrapper r1 = com.google.firebase.database.connection.WebsocketConnection.access$200(r1)
                java.lang.String r2 = "Interrupted while shutting down websocket threads"
                r1.error(r2, r0)
            L1c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.WSClientTubesock.shutdown():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.google.firebase.database.connection.WebsocketConnection.WSClient
        public void connect() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.tubesock.WebSocket r0 = r4.ws     // Catch: com.google.firebase.database.tubesock.WebSocketException -> Lb
                r0.connect()     // Catch: com.google.firebase.database.tubesock.WebSocketException -> Lb
                goto L29
            Lb:
                r0 = move-exception
                com.google.firebase.database.connection.WebsocketConnection r1 = r4.this$0
                com.google.firebase.database.logging.LogWrapper r1 = com.google.firebase.database.connection.WebsocketConnection.access$200(r1)
                boolean r1 = r1.logsDebug()
                if (r1 == 0) goto L26
                com.google.firebase.database.connection.WebsocketConnection r1 = r4.this$0
                com.google.firebase.database.logging.LogWrapper r1 = com.google.firebase.database.connection.WebsocketConnection.access$200(r1)
                r2 = 0
                java.lang.Object[] r2 = new java.lang.Object[r2]
                java.lang.String r3 = "Error connecting"
                r1.debug(r3, r0, r2)
            L26:
                r4.shutdown()
            L29:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.WSClientTubesock.connect():void");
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
    public WebsocketConnection(com.google.firebase.database.connection.ConnectionContext r5, com.google.firebase.database.connection.HostInfo r6, java.lang.String r7, java.lang.String r8, com.google.firebase.database.connection.WebsocketConnection.Delegate r9, java.lang.String r10) {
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
            r4.everConnected = r0
            r4.isClosed = r0
            r0 = 0
            r4.totalFrames = r0
            r4.connectionContext = r5
            java.util.concurrent.ScheduledExecutorService r0 = r5.getExecutorService()
            r4.executorService = r0
            r4.delegate = r9
            long r0 = com.google.firebase.database.connection.WebsocketConnection.connectionId
            r2 = 1
            long r2 = r2 + r0
            com.google.firebase.database.connection.WebsocketConnection.connectionId = r2
            com.google.firebase.database.logging.LogWrapper r9 = new com.google.firebase.database.logging.LogWrapper
            com.google.firebase.database.logging.Logger r5 = r5.getLogger()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "ws_"
            r2.<init>(r3)
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "WebSocket"
            r9.<init>(r5, r1, r0)
            r4.logger = r9
            com.google.firebase.database.connection.WebsocketConnection$WSClient r5 = r4.createConnection(r6, r7, r8, r10)
            r4.conn = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.<init>(com.google.firebase.database.connection.ConnectionContext, com.google.firebase.database.connection.HostInfo, java.lang.String, java.lang.String, com.google.firebase.database.connection.WebsocketConnection$Delegate, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.connection.WebsocketConnection.WSClient createConnection(com.google.firebase.database.connection.HostInfo r2, java.lang.String r3, java.lang.String r4, java.lang.String r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L8
            goto Lc
        L8:
            java.lang.String r3 = r2.getHost()
        Lc:
            boolean r0 = r2.isSecure()
            java.lang.String r2 = r2.getNamespace()
            java.net.URI r2 = com.google.firebase.database.connection.HostInfo.getConnectionUrl(r3, r0, r2, r5)
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            com.google.firebase.database.connection.ConnectionContext r5 = r1.connectionContext
            java.lang.String r5 = r5.getUserAgent()
            java.lang.String r0 = "User-Agent"
            r3.put(r0, r5)
            com.google.firebase.database.connection.ConnectionContext r5 = r1.connectionContext
            java.lang.String r5 = r5.getApplicationId()
            java.lang.String r0 = "X-Firebase-GMPID"
            r3.put(r0, r5)
            java.lang.String r5 = "X-Firebase-AppCheck"
            r3.put(r5, r4)
            com.google.firebase.database.tubesock.WebSocket r4 = new com.google.firebase.database.tubesock.WebSocket
            com.google.firebase.database.connection.ConnectionContext r5 = r1.connectionContext
            r0 = 0
            r4.<init>(r5, r2, r0, r3)
            com.google.firebase.database.connection.WebsocketConnection$WSClientTubesock r2 = new com.google.firebase.database.connection.WebsocketConnection$WSClientTubesock
            r2.<init>(r1, r4, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.createConnection(com.google.firebase.database.connection.HostInfo, java.lang.String, java.lang.String, java.lang.String):com.google.firebase.database.connection.WebsocketConnection$WSClient");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void open() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.connection.WebsocketConnection$WSClient r0 = r5.conn
            r0.connect()
            java.util.concurrent.ScheduledExecutorService r0 = r5.executorService
            com.google.firebase.database.connection.WebsocketConnection$1 r1 = new com.google.firebase.database.connection.WebsocketConnection$1
            r1.<init>(r5)
            r2 = 30000(0x7530, double:1.4822E-319)
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.util.concurrent.ScheduledFuture r0 = r0.schedule(r1, r2, r4)
            r5.connectTimeout = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.open():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void close() {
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
            java.lang.String r2 = "websocket is being closed"
            r0.debug(r2, r1)
        L17:
            r0 = 1
            r3.isClosed = r0
            com.google.firebase.database.connection.WebsocketConnection$WSClient r1 = r3.conn
            r1.close()
            java.util.concurrent.ScheduledFuture<?> r1 = r3.connectTimeout
            if (r1 == 0) goto L26
            r1.cancel(r0)
        L26:
            java.util.concurrent.ScheduledFuture<?> r1 = r3.keepAlive
            if (r1 == 0) goto L2d
            r1.cancel(r0)
        L2d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.close():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void send(java.util.Map<java.lang.String, java.lang.Object> r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = ""
            r4.resetKeepAlive()
            java.lang.String r1 = com.google.firebase.database.util.JsonMapper.serializeJson(r5)     // Catch: java.io.IOException -> L39
            r2 = 16384(0x4000, float:2.2959E-41)
            java.lang.String[] r1 = splitIntoFrames(r1, r2)     // Catch: java.io.IOException -> L39
            int r2 = r1.length     // Catch: java.io.IOException -> L39
            r3 = 1
            if (r2 <= r3) goto L2b
            com.google.firebase.database.connection.WebsocketConnection$WSClient r2 = r4.conn     // Catch: java.io.IOException -> L39
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L39
            r3.<init>(r0)     // Catch: java.io.IOException -> L39
            int r0 = r1.length     // Catch: java.io.IOException -> L39
            java.lang.StringBuilder r0 = r3.append(r0)     // Catch: java.io.IOException -> L39
            java.lang.String r0 = r0.toString()     // Catch: java.io.IOException -> L39
            r2.send(r0)     // Catch: java.io.IOException -> L39
        L2b:
            r0 = 0
        L2c:
            int r2 = r1.length     // Catch: java.io.IOException -> L39
            if (r0 >= r2) goto L55
            com.google.firebase.database.connection.WebsocketConnection$WSClient r2 = r4.conn     // Catch: java.io.IOException -> L39
            r3 = r1[r0]     // Catch: java.io.IOException -> L39
            r2.send(r3)     // Catch: java.io.IOException -> L39
            int r0 = r0 + 1
            goto L2c
        L39:
            r0 = move-exception
            com.google.firebase.database.logging.LogWrapper r1 = r4.logger
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Failed to serialize message: "
            r2.<init>(r3)
            java.lang.String r5 = r5.toString()
            java.lang.StringBuilder r5 = r2.append(r5)
            java.lang.String r5 = r5.toString()
            r1.error(r5, r0)
            r4.shutdown()
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.send(java.util.Map):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void appendFrame(java.lang.String r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "handleIncomingFrame complete frame: "
            com.google.firebase.database.connection.util.StringListReader r1 = r5.frameReader
            r1.addString(r6)
            long r1 = r5.totalFrames
            r3 = 1
            long r1 = r1 - r3
            r5.totalFrames = r1
            r3 = 0
            int r6 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r6 != 0) goto L91
            com.google.firebase.database.connection.util.StringListReader r6 = r5.frameReader     // Catch: java.lang.ClassCastException -> L4e java.io.IOException -> L70
            r6.freeze()     // Catch: java.lang.ClassCastException -> L4e java.io.IOException -> L70
            com.google.firebase.database.connection.util.StringListReader r6 = r5.frameReader     // Catch: java.lang.ClassCastException -> L4e java.io.IOException -> L70
            java.lang.String r6 = r6.toString()     // Catch: java.lang.ClassCastException -> L4e java.io.IOException -> L70
            java.util.Map r6 = com.google.firebase.database.util.JsonMapper.parseJson(r6)     // Catch: java.lang.ClassCastException -> L4e java.io.IOException -> L70
            r1 = 0
            r5.frameReader = r1     // Catch: java.lang.ClassCastException -> L4e java.io.IOException -> L70
            com.google.firebase.database.logging.LogWrapper r1 = r5.logger     // Catch: java.lang.ClassCastException -> L4e java.io.IOException -> L70
            boolean r1 = r1.logsDebug()     // Catch: java.lang.ClassCastException -> L4e java.io.IOException -> L70
            if (r1 == 0) goto L48
            com.google.firebase.database.logging.LogWrapper r1 = r5.logger     // Catch: java.lang.ClassCastException -> L4e java.io.IOException -> L70
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.ClassCastException -> L4e java.io.IOException -> L70
            r2.<init>(r0)     // Catch: java.lang.ClassCastException -> L4e java.io.IOException -> L70
            java.lang.StringBuilder r0 = r2.append(r6)     // Catch: java.lang.ClassCastException -> L4e java.io.IOException -> L70
            java.lang.String r0 = r0.toString()     // Catch: java.lang.ClassCastException -> L4e java.io.IOException -> L70
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.ClassCastException -> L4e java.io.IOException -> L70
            r1.debug(r0, r2)     // Catch: java.lang.ClassCastException -> L4e java.io.IOException -> L70
        L48:
            com.google.firebase.database.connection.WebsocketConnection$Delegate r0 = r5.delegate     // Catch: java.lang.ClassCastException -> L4e java.io.IOException -> L70
            r0.onMessage(r6)     // Catch: java.lang.ClassCastException -> L4e java.io.IOException -> L70
            goto L91
        L4e:
            r6 = move-exception
            com.google.firebase.database.logging.LogWrapper r0 = r5.logger
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Error parsing frame (cast error): "
            r1.<init>(r2)
            com.google.firebase.database.connection.util.StringListReader r2 = r5.frameReader
            java.lang.String r2 = r2.toString()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.error(r1, r6)
            r5.close()
            r5.shutdown()
            goto L91
        L70:
            r6 = move-exception
            com.google.firebase.database.logging.LogWrapper r0 = r5.logger
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Error parsing frame: "
            r1.<init>(r2)
            com.google.firebase.database.connection.util.StringListReader r2 = r5.frameReader
            java.lang.String r2 = r2.toString()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.error(r1, r6)
            r5.close()
            r5.shutdown()
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.appendFrame(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void handleNewFrameCount(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = (long) r4
            r3.totalFrames = r0
            com.google.firebase.database.connection.util.StringListReader r4 = new com.google.firebase.database.connection.util.StringListReader
            r4.<init>()
            r3.frameReader = r4
            com.google.firebase.database.logging.LogWrapper r4 = r3.logger
            boolean r4 = r4.logsDebug()
            if (r4 == 0) goto L30
            com.google.firebase.database.logging.LogWrapper r4 = r3.logger
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "HandleNewFrameCount: "
            r0.<init>(r1)
            long r1 = r3.totalFrames
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r4.debug(r0, r1)
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.handleNewFrameCount(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.String extractFrameCount(java.lang.String r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.length()
            r1 = 6
            if (r0 > r1) goto L17
            int r0 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.NumberFormatException -> L17
            if (r0 <= 0) goto L15
            r2.handleNewFrameCount(r0)     // Catch: java.lang.NumberFormatException -> L17
        L15:
            r3 = 0
            return r3
        L17:
            r0 = 1
            r2.handleNewFrameCount(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.extractFrameCount(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void handleIncomingFrame(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isClosed
            if (r0 != 0) goto L1f
            r1.resetKeepAlive()
            boolean r0 = r1.isBuffering()
            if (r0 == 0) goto L16
            r1.appendFrame(r2)
            goto L1f
        L16:
            java.lang.String r2 = r1.extractFrameCount(r2)
            if (r2 == 0) goto L1f
            r1.appendFrame(r2)
        L1f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.handleIncomingFrame(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void resetKeepAlive() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r5.isClosed
            if (r0 != 0) goto L5a
            java.util.concurrent.ScheduledFuture<?> r0 = r5.keepAlive
            r1 = 0
            if (r0 == 0) goto L38
            r0.cancel(r1)
            com.google.firebase.database.logging.LogWrapper r0 = r5.logger
            boolean r0 = r0.logsDebug()
            if (r0 == 0) goto L49
            com.google.firebase.database.logging.LogWrapper r0 = r5.logger
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Reset keepAlive. Remaining: "
            r2.<init>(r3)
            java.util.concurrent.ScheduledFuture<?> r3 = r5.keepAlive
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r3 = r3.getDelay(r4)
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r0.debug(r2, r1)
            goto L49
        L38:
            com.google.firebase.database.logging.LogWrapper r0 = r5.logger
            boolean r0 = r0.logsDebug()
            if (r0 == 0) goto L49
            com.google.firebase.database.logging.LogWrapper r0 = r5.logger
            java.lang.String r2 = "Reset keepAlive"
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r0.debug(r2, r1)
        L49:
            java.util.concurrent.ScheduledExecutorService r0 = r5.executorService
            java.lang.Runnable r1 = r5.nop()
            r2 = 45000(0xafc8, double:2.2233E-319)
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.util.concurrent.ScheduledFuture r0 = r0.schedule(r1, r2, r4)
            r5.keepAlive = r0
        L5a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.resetKeepAlive():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.Runnable nop() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.connection.WebsocketConnection$2 r0 = new com.google.firebase.database.connection.WebsocketConnection$2
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.nop():java.lang.Runnable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean isBuffering() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.connection.util.StringListReader r0 = r1.frameReader
            if (r0 == 0) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.isBuffering():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void onClosed() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.isClosed
            r1 = 0
            if (r0 != 0) goto L1e
            com.google.firebase.database.logging.LogWrapper r0 = r4.logger
            boolean r0 = r0.logsDebug()
            if (r0 == 0) goto L1b
            com.google.firebase.database.logging.LogWrapper r0 = r4.logger
            java.lang.String r2 = "closing itself"
            java.lang.Object[] r3 = new java.lang.Object[r1]
            r0.debug(r2, r3)
        L1b:
            r4.shutdown()
        L1e:
            r0 = 0
            r4.conn = r0
            java.util.concurrent.ScheduledFuture<?> r0 = r4.keepAlive
            if (r0 == 0) goto L28
            r0.cancel(r1)
        L28:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.onClosed():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void shutdown() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r2.isClosed = r0
            com.google.firebase.database.connection.WebsocketConnection$Delegate r0 = r2.delegate
            boolean r1 = r2.everConnected
            r0.onDisconnect(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.shutdown():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void closeIfNeverConnected() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.everConnected
            if (r0 != 0) goto L24
            boolean r0 = r3.isClosed
            if (r0 != 0) goto L24
            com.google.firebase.database.logging.LogWrapper r0 = r3.logger
            boolean r0 = r0.logsDebug()
            if (r0 == 0) goto L1f
            com.google.firebase.database.logging.LogWrapper r0 = r3.logger
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r2 = "timed out on connect"
            r0.debug(r2, r1)
        L1f:
            com.google.firebase.database.connection.WebsocketConnection$WSClient r0 = r3.conn
            r0.close()
        L24:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.closeIfNeverConnected():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String[] splitIntoFrames(java.lang.String r4, int r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.length()
            r1 = 0
            if (r0 > r5) goto L12
            r5 = 1
            java.lang.String[] r5 = new java.lang.String[r5]
            r5[r1] = r4
            return r5
        L12:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L17:
            int r2 = r4.length()
            if (r1 >= r2) goto L30
            int r2 = r1 + r5
            int r3 = r4.length()
            int r3 = java.lang.Math.min(r2, r3)
            java.lang.String r1 = r4.substring(r1, r3)
            r0.add(r1)
            r1 = r2
            goto L17
        L30:
            int r4 = r0.size()
            java.lang.String[] r4 = new java.lang.String[r4]
            java.lang.Object[] r4 = r0.toArray(r4)
            java.lang.String[] r4 = (java.lang.String[]) r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.WebsocketConnection.splitIntoFrames(java.lang.String, int):java.lang.String[]");
    }
}
