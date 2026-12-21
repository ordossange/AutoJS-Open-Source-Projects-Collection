package com.google.firebase.database.tubesock;

import com.google.firebase.database.logging.LogWrapper;
import java.net.Socket;
import java.net.URI;
import java.nio.charset.Charset;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class WebSocket {
    static final byte OPCODE_BINARY = 2;
    static final byte OPCODE_CLOSE = 8;
    static final byte OPCODE_NONE = 0;
    static final byte OPCODE_PING = 9;
    static final byte OPCODE_PONG = 10;
    static final byte OPCODE_TEXT = 1;
    private static final int SSL_HANDSHAKE_TIMEOUT_MS = 60000;
    private static final String THREAD_BASE_NAME = "TubeSock";
    private static final Charset UTF8;
    private static final AtomicInteger clientCount;
    private static ThreadInitializer intializer;
    private static ThreadFactory threadFactory;
    private final int clientId;
    private WebSocketEventHandler eventHandler;
    private final WebSocketHandshake handshake;
    private final Thread innerThread;
    private final LogWrapper logger;
    private final WebSocketReceiver receiver;
    private volatile Socket socket;
    private final String sslCacheDirectory;
    private volatile State state;
    private final URI url;
    private final WebSocketWriter writer;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$000(com.google.firebase.database.tubesock.WebSocket r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.runReader()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocket.access$000(com.google.firebase.database.tubesock.WebSocket):void");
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
            java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger
            r1 = 0
            r0.<init>(r1)
            com.google.firebase.database.tubesock.WebSocket.clientCount = r0
            java.lang.String r0 = "UTF-8"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            com.google.firebase.database.tubesock.WebSocket.UTF8 = r0
            java.util.concurrent.ThreadFactory r0 = java.util.concurrent.Executors.defaultThreadFactory()
            com.google.firebase.database.tubesock.WebSocket.threadFactory = r0
            com.google.firebase.database.tubesock.WebSocket$1 r0 = new com.google.firebase.database.tubesock.WebSocket$1
            r0.<init>()
            com.google.firebase.database.tubesock.WebSocket.intializer = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocket.<clinit>():void");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    private static final class State {
        private static final /* synthetic */ State[] $VALUES;
        public static final State CONNECTED;
        public static final State CONNECTING;
        public static final State DISCONNECTED;
        public static final State DISCONNECTING;
        public static final State NONE;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private State(java.lang.String r2, int r3) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocket.State.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.google.firebase.database.tubesock.WebSocket.State valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<com.google.firebase.database.tubesock.WebSocket$State> r0 = com.google.firebase.database.tubesock.WebSocket.State.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.google.firebase.database.tubesock.WebSocket$State r1 = (com.google.firebase.database.tubesock.WebSocket.State) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocket.State.valueOf(java.lang.String):com.google.firebase.database.tubesock.WebSocket$State");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.google.firebase.database.tubesock.WebSocket.State[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.tubesock.WebSocket$State[] r0 = com.google.firebase.database.tubesock.WebSocket.State.$VALUES
                java.lang.Object r0 = r0.clone()
                com.google.firebase.database.tubesock.WebSocket$State[] r0 = (com.google.firebase.database.tubesock.WebSocket.State[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocket.State.values():com.google.firebase.database.tubesock.WebSocket$State[]");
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
                com.google.firebase.database.tubesock.WebSocket$State r0 = new com.google.firebase.database.tubesock.WebSocket$State
                java.lang.String r1 = "NONE"
                r2 = 0
                r0.<init>(r1, r2)
                com.google.firebase.database.tubesock.WebSocket.State.NONE = r0
                com.google.firebase.database.tubesock.WebSocket$State r1 = new com.google.firebase.database.tubesock.WebSocket$State
                java.lang.String r2 = "CONNECTING"
                r3 = 1
                r1.<init>(r2, r3)
                com.google.firebase.database.tubesock.WebSocket.State.CONNECTING = r1
                com.google.firebase.database.tubesock.WebSocket$State r2 = new com.google.firebase.database.tubesock.WebSocket$State
                java.lang.String r3 = "CONNECTED"
                r4 = 2
                r2.<init>(r3, r4)
                com.google.firebase.database.tubesock.WebSocket.State.CONNECTED = r2
                com.google.firebase.database.tubesock.WebSocket$State r3 = new com.google.firebase.database.tubesock.WebSocket$State
                java.lang.String r4 = "DISCONNECTING"
                r5 = 3
                r3.<init>(r4, r5)
                com.google.firebase.database.tubesock.WebSocket.State.DISCONNECTING = r3
                com.google.firebase.database.tubesock.WebSocket$State r4 = new com.google.firebase.database.tubesock.WebSocket$State
                java.lang.String r5 = "DISCONNECTED"
                r6 = 4
                r4.<init>(r5, r6)
                com.google.firebase.database.tubesock.WebSocket.State.DISCONNECTED = r4
                com.google.firebase.database.tubesock.WebSocket$State[] r0 = new com.google.firebase.database.tubesock.WebSocket.State[]{r0, r1, r2, r3, r4}
                com.google.firebase.database.tubesock.WebSocket.State.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocket.State.<clinit>():void");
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
    static java.util.concurrent.ThreadFactory getThreadFactory() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.ThreadFactory r0 = com.google.firebase.database.tubesock.WebSocket.threadFactory
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocket.getThreadFactory():java.util.concurrent.ThreadFactory");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static com.google.firebase.database.tubesock.ThreadInitializer getIntializer() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.tubesock.ThreadInitializer r0 = com.google.firebase.database.tubesock.WebSocket.intializer
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocket.getIntializer():com.google.firebase.database.tubesock.ThreadInitializer");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setThreadFactory(java.util.concurrent.ThreadFactory r1, com.google.firebase.database.tubesock.ThreadInitializer r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.tubesock.WebSocket.threadFactory = r1
            com.google.firebase.database.tubesock.WebSocket.intializer = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocket.setThreadFactory(java.util.concurrent.ThreadFactory, com.google.firebase.database.tubesock.ThreadInitializer):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public WebSocket(com.google.firebase.database.connection.ConnectionContext r2, java.net.URI r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocket.<init>(com.google.firebase.database.connection.ConnectionContext, java.net.URI):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public WebSocket(com.google.firebase.database.connection.ConnectionContext r2, java.net.URI r3, java.lang.String r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.<init>(r2, r3, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocket.<init>(com.google.firebase.database.connection.ConnectionContext, java.net.URI, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public WebSocket(com.google.firebase.database.connection.ConnectionContext r5, java.net.URI r6, java.lang.String r7, java.util.Map<java.lang.String, java.lang.String> r8) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.<init>()
            com.google.firebase.database.tubesock.WebSocket$State r0 = com.google.firebase.database.tubesock.WebSocket.State.NONE
            r4.state = r0
            r0 = 0
            r4.socket = r0
            r4.eventHandler = r0
            java.util.concurrent.atomic.AtomicInteger r0 = com.google.firebase.database.tubesock.WebSocket.clientCount
            int r0 = r0.incrementAndGet()
            r4.clientId = r0
            java.util.concurrent.ThreadFactory r1 = getThreadFactory()
            com.google.firebase.database.tubesock.WebSocket$2 r2 = new com.google.firebase.database.tubesock.WebSocket$2
            r2.<init>(r4)
            java.lang.Thread r1 = r1.newThread(r2)
            r4.innerThread = r1
            r4.url = r6
            java.lang.String r1 = r5.getSslCacheDirectory()
            r4.sslCacheDirectory = r1
            com.google.firebase.database.logging.LogWrapper r1 = new com.google.firebase.database.logging.LogWrapper
            com.google.firebase.database.logging.Logger r5 = r5.getLogger()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "sk_"
            r2.<init>(r3)
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "WebSocket"
            r1.<init>(r5, r3, r2)
            r4.logger = r1
            com.google.firebase.database.tubesock.WebSocketHandshake r5 = new com.google.firebase.database.tubesock.WebSocketHandshake
            r5.<init>(r6, r7, r8)
            r4.handshake = r5
            com.google.firebase.database.tubesock.WebSocketReceiver r5 = new com.google.firebase.database.tubesock.WebSocketReceiver
            r5.<init>(r4)
            r4.receiver = r5
            com.google.firebase.database.tubesock.WebSocketWriter r5 = new com.google.firebase.database.tubesock.WebSocketWriter
            java.lang.String r6 = "TubeSock"
            r5.<init>(r4, r6, r0)
            r4.writer = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocket.<init>(com.google.firebase.database.connection.ConnectionContext, java.net.URI, java.lang.String, java.util.Map):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setEventHandler(com.google.firebase.database.tubesock.WebSocketEventHandler r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.eventHandler = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocket.setEventHandler(com.google.firebase.database.tubesock.WebSocketEventHandler):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.google.firebase.database.tubesock.WebSocketEventHandler getEventHandler() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.tubesock.WebSocketEventHandler r0 = r1.eventHandler
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocket.getEventHandler():com.google.firebase.database.tubesock.WebSocketEventHandler");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void connect() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "TubeSockReader-"
            monitor-enter(r4)
            com.google.firebase.database.tubesock.WebSocket$State r1 = r4.state     // Catch: java.lang.Throwable -> L46
            com.google.firebase.database.tubesock.WebSocket$State r2 = com.google.firebase.database.tubesock.WebSocket.State.NONE     // Catch: java.lang.Throwable -> L46
            if (r1 == r2) goto L1f
            com.google.firebase.database.tubesock.WebSocketEventHandler r0 = r4.eventHandler     // Catch: java.lang.Throwable -> L46
            com.google.firebase.database.tubesock.WebSocketException r1 = new com.google.firebase.database.tubesock.WebSocketException     // Catch: java.lang.Throwable -> L46
            java.lang.String r2 = "connect() already called"
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L46
            r0.onError(r1)     // Catch: java.lang.Throwable -> L46
            r4.close()     // Catch: java.lang.Throwable -> L46
            monitor-exit(r4)
            return
        L1f:
            com.google.firebase.database.tubesock.ThreadInitializer r1 = getIntializer()     // Catch: java.lang.Throwable -> L46
            java.lang.Thread r2 = r4.getInnerThread()     // Catch: java.lang.Throwable -> L46
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L46
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L46
            int r0 = r4.clientId     // Catch: java.lang.Throwable -> L46
            java.lang.StringBuilder r0 = r3.append(r0)     // Catch: java.lang.Throwable -> L46
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L46
            r1.setName(r2, r0)     // Catch: java.lang.Throwable -> L46
            com.google.firebase.database.tubesock.WebSocket$State r0 = com.google.firebase.database.tubesock.WebSocket.State.CONNECTING     // Catch: java.lang.Throwable -> L46
            r4.state = r0     // Catch: java.lang.Throwable -> L46
            java.lang.Thread r0 = r4.getInnerThread()     // Catch: java.lang.Throwable -> L46
            r0.start()     // Catch: java.lang.Throwable -> L46
            monitor-exit(r4)
            return
        L46:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L46
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocket.connect():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void send(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            java.nio.charset.Charset r0 = com.google.firebase.database.tubesock.WebSocket.UTF8     // Catch: java.lang.Throwable -> L12
            byte[] r2 = r2.getBytes(r0)     // Catch: java.lang.Throwable -> L12
            r0 = 1
            r1.send(r0, r2)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r1)
            return
        L12:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocket.send(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void send(byte[] r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            r0 = 2
            r1.send(r0, r2)     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r1)
            return
        Lc:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocket.send(byte[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized void pong(byte[] r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            r0 = 10
            r1.send(r0, r2)     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r1)
            return
        Ld:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocket.pong(byte[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private synchronized void send(byte r3, byte[] r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            com.google.firebase.database.tubesock.WebSocket$State r0 = r2.state     // Catch: java.lang.Throwable -> L32
            com.google.firebase.database.tubesock.WebSocket$State r1 = com.google.firebase.database.tubesock.WebSocket.State.CONNECTED     // Catch: java.lang.Throwable -> L32
            if (r0 == r1) goto L19
            com.google.firebase.database.tubesock.WebSocketEventHandler r3 = r2.eventHandler     // Catch: java.lang.Throwable -> L32
            com.google.firebase.database.tubesock.WebSocketException r4 = new com.google.firebase.database.tubesock.WebSocketException     // Catch: java.lang.Throwable -> L32
            java.lang.String r0 = "error while sending data: not connected"
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L32
            r3.onError(r4)     // Catch: java.lang.Throwable -> L32
            goto L30
        L19:
            com.google.firebase.database.tubesock.WebSocketWriter r0 = r2.writer     // Catch: java.io.IOException -> L20 java.lang.Throwable -> L32
            r1 = 1
            r0.send(r3, r1, r4)     // Catch: java.io.IOException -> L20 java.lang.Throwable -> L32
            goto L30
        L20:
            r3 = move-exception
            com.google.firebase.database.tubesock.WebSocketEventHandler r4 = r2.eventHandler     // Catch: java.lang.Throwable -> L32
            com.google.firebase.database.tubesock.WebSocketException r0 = new com.google.firebase.database.tubesock.WebSocketException     // Catch: java.lang.Throwable -> L32
            java.lang.String r1 = "Failed to send frame"
            r0.<init>(r1, r3)     // Catch: java.lang.Throwable -> L32
            r4.onError(r0)     // Catch: java.lang.Throwable -> L32
            r2.close()     // Catch: java.lang.Throwable -> L32
        L30:
            monitor-exit(r2)
            return
        L32:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L32
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocket.send(byte, byte[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void handleReceiverError(com.google.firebase.database.tubesock.WebSocketException r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.tubesock.WebSocketEventHandler r0 = r1.eventHandler
            r0.onError(r2)
            com.google.firebase.database.tubesock.WebSocket$State r2 = r1.state
            com.google.firebase.database.tubesock.WebSocket$State r0 = com.google.firebase.database.tubesock.WebSocket.State.CONNECTED
            if (r2 != r0) goto L13
            r1.close()
        L13:
            r1.closeSocket()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocket.handleReceiverError(com.google.firebase.database.tubesock.WebSocketException):void");
    }

    /* JADX INFO: renamed from: com.google.firebase.database.tubesock.WebSocket$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$google$firebase$database$tubesock$WebSocket$State;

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
                com.google.firebase.database.tubesock.WebSocket$State[] r0 = com.google.firebase.database.tubesock.WebSocket.State.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.google.firebase.database.tubesock.WebSocket.AnonymousClass3.$SwitchMap$com$google$firebase$database$tubesock$WebSocket$State = r0
                com.google.firebase.database.tubesock.WebSocket$State r1 = com.google.firebase.database.tubesock.WebSocket.State.NONE     // Catch: java.lang.NoSuchFieldError -> L17
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L17
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L17
            L17:
                int[] r0 = com.google.firebase.database.tubesock.WebSocket.AnonymousClass3.$SwitchMap$com$google$firebase$database$tubesock$WebSocket$State     // Catch: java.lang.NoSuchFieldError -> L22
                com.google.firebase.database.tubesock.WebSocket$State r1 = com.google.firebase.database.tubesock.WebSocket.State.CONNECTING     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                int[] r0 = com.google.firebase.database.tubesock.WebSocket.AnonymousClass3.$SwitchMap$com$google$firebase$database$tubesock$WebSocket$State     // Catch: java.lang.NoSuchFieldError -> L2d
                com.google.firebase.database.tubesock.WebSocket$State r1 = com.google.firebase.database.tubesock.WebSocket.State.CONNECTED     // Catch: java.lang.NoSuchFieldError -> L2d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2d
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2d
            L2d:
                int[] r0 = com.google.firebase.database.tubesock.WebSocket.AnonymousClass3.$SwitchMap$com$google$firebase$database$tubesock$WebSocket$State     // Catch: java.lang.NoSuchFieldError -> L38
                com.google.firebase.database.tubesock.WebSocket$State r1 = com.google.firebase.database.tubesock.WebSocket.State.DISCONNECTING     // Catch: java.lang.NoSuchFieldError -> L38
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L38
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L38
            L38:
                int[] r0 = com.google.firebase.database.tubesock.WebSocket.AnonymousClass3.$SwitchMap$com$google$firebase$database$tubesock$WebSocket$State     // Catch: java.lang.NoSuchFieldError -> L43
                com.google.firebase.database.tubesock.WebSocket$State r1 = com.google.firebase.database.tubesock.WebSocket.State.DISCONNECTED     // Catch: java.lang.NoSuchFieldError -> L43
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L43
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L43
            L43:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocket.AnonymousClass3.<clinit>():void");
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
    public synchronized void close() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            int[] r0 = com.google.firebase.database.tubesock.WebSocket.AnonymousClass3.$SwitchMap$com$google$firebase$database$tubesock$WebSocket$State     // Catch: java.lang.Throwable -> L35
            com.google.firebase.database.tubesock.WebSocket$State r1 = r2.state     // Catch: java.lang.Throwable -> L35
            int r1 = r1.ordinal()     // Catch: java.lang.Throwable -> L35
            r0 = r0[r1]     // Catch: java.lang.Throwable -> L35
            r1 = 1
            if (r0 == r1) goto L2f
            r1 = 2
            if (r0 == r1) goto L2a
            r1 = 3
            if (r0 == r1) goto L25
            r1 = 4
            if (r0 == r1) goto L23
            r1 = 5
            if (r0 == r1) goto L21
            monitor-exit(r2)
            return
        L21:
            monitor-exit(r2)
            return
        L23:
            monitor-exit(r2)
            return
        L25:
            r2.sendCloseHandshake()     // Catch: java.lang.Throwable -> L35
            monitor-exit(r2)
            return
        L2a:
            r2.closeSocket()     // Catch: java.lang.Throwable -> L35
            monitor-exit(r2)
            return
        L2f:
            com.google.firebase.database.tubesock.WebSocket$State r0 = com.google.firebase.database.tubesock.WebSocket.State.DISCONNECTED     // Catch: java.lang.Throwable -> L35
            r2.state = r0     // Catch: java.lang.Throwable -> L35
            monitor-exit(r2)
            return
        L35:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L35
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocket.close():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void onCloseOpReceived() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.closeSocket()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocket.onCloseOpReceived():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private synchronized void closeSocket() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r4)
            com.google.firebase.database.tubesock.WebSocket$State r0 = r4.state     // Catch: java.lang.Throwable -> L3a
            com.google.firebase.database.tubesock.WebSocket$State r1 = com.google.firebase.database.tubesock.WebSocket.State.DISCONNECTED     // Catch: java.lang.Throwable -> L3a
            if (r0 != r1) goto Le
            monitor-exit(r4)
            return
        Le:
            com.google.firebase.database.tubesock.WebSocketReceiver r0 = r4.receiver     // Catch: java.lang.Throwable -> L3a
            r0.stopit()     // Catch: java.lang.Throwable -> L3a
            com.google.firebase.database.tubesock.WebSocketWriter r0 = r4.writer     // Catch: java.lang.Throwable -> L3a
            r0.stopIt()     // Catch: java.lang.Throwable -> L3a
            java.net.Socket r0 = r4.socket     // Catch: java.lang.Throwable -> L3a
            if (r0 == 0) goto L2f
            java.net.Socket r0 = r4.socket     // Catch: java.lang.Exception -> L22 java.lang.Throwable -> L3a
            r0.close()     // Catch: java.lang.Exception -> L22 java.lang.Throwable -> L3a
            goto L2f
        L22:
            r0 = move-exception
            com.google.firebase.database.tubesock.WebSocketEventHandler r1 = r4.eventHandler     // Catch: java.lang.Throwable -> L3a
            com.google.firebase.database.tubesock.WebSocketException r2 = new com.google.firebase.database.tubesock.WebSocketException     // Catch: java.lang.Throwable -> L3a
            java.lang.String r3 = "Failed to close"
            r2.<init>(r3, r0)     // Catch: java.lang.Throwable -> L3a
            r1.onError(r2)     // Catch: java.lang.Throwable -> L3a
        L2f:
            com.google.firebase.database.tubesock.WebSocket$State r0 = com.google.firebase.database.tubesock.WebSocket.State.DISCONNECTED     // Catch: java.lang.Throwable -> L3a
            r4.state = r0     // Catch: java.lang.Throwable -> L3a
            com.google.firebase.database.tubesock.WebSocketEventHandler r0 = r4.eventHandler     // Catch: java.lang.Throwable -> L3a
            r0.onClose()     // Catch: java.lang.Throwable -> L3a
            monitor-exit(r4)
            return
        L3a:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3a
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocket.closeSocket():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void sendCloseHandshake() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.tubesock.WebSocket$State r0 = com.google.firebase.database.tubesock.WebSocket.State.DISCONNECTING     // Catch: java.io.IOException -> L1a
            r4.state = r0     // Catch: java.io.IOException -> L1a
            com.google.firebase.database.tubesock.WebSocketWriter r0 = r4.writer     // Catch: java.io.IOException -> L1a
            r0.stopIt()     // Catch: java.io.IOException -> L1a
            com.google.firebase.database.tubesock.WebSocketWriter r0 = r4.writer     // Catch: java.io.IOException -> L1a
            r1 = 0
            byte[] r1 = new byte[r1]     // Catch: java.io.IOException -> L1a
            r2 = 8
            r3 = 1
            r0.send(r2, r3, r1)     // Catch: java.io.IOException -> L1a
            goto L27
        L1a:
            r0 = move-exception
            com.google.firebase.database.tubesock.WebSocketEventHandler r1 = r4.eventHandler
            com.google.firebase.database.tubesock.WebSocketException r2 = new com.google.firebase.database.tubesock.WebSocketException
            java.lang.String r3 = "Failed to send close frame"
            r2.<init>(r3, r0)
            r1.onError(r2)
        L27:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocket.sendCloseHandshake():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.net.Socket createSocket() {
        /*
            Method dump skipped, instruction units count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocket.createSocket():java.net.Socket");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void blockClose() throws java.lang.InterruptedException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.tubesock.WebSocketWriter r0 = r2.writer
            java.lang.Thread r0 = r0.getInnerThread()
            java.lang.Thread$State r0 = r0.getState()
            java.lang.Thread$State r1 = java.lang.Thread.State.NEW
            if (r0 == r1) goto L1c
            com.google.firebase.database.tubesock.WebSocketWriter r0 = r2.writer
            java.lang.Thread r0 = r0.getInnerThread()
            r0.join()
        L1c:
            java.lang.Thread r0 = r2.getInnerThread()
            r0.join()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocket.blockClose():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void runReader() {
        /*
            Method dump skipped, instruction units count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocket.runReader():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    java.lang.Thread getInnerThread() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Thread r0 = r1.innerThread
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocket.getInnerThread():java.lang.Thread");
    }
}
