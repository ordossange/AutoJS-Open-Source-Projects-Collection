package com.google.firebase.database.connection;

import com.google.firebase.database.connection.WebsocketConnection;
import com.google.firebase.database.logging.LogWrapper;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class Connection implements WebsocketConnection.Delegate {
    private static final String REQUEST_PAYLOAD = "d";
    private static final String REQUEST_TYPE = "t";
    private static final String REQUEST_TYPE_DATA = "d";
    private static final String SERVER_CONTROL_MESSAGE = "c";
    private static final String SERVER_CONTROL_MESSAGE_DATA = "d";
    private static final String SERVER_CONTROL_MESSAGE_HELLO = "h";
    private static final String SERVER_CONTROL_MESSAGE_RESET = "r";
    private static final String SERVER_CONTROL_MESSAGE_SHUTDOWN = "s";
    private static final String SERVER_CONTROL_MESSAGE_TYPE = "t";
    private static final String SERVER_DATA_MESSAGE = "d";
    private static final String SERVER_ENVELOPE_DATA = "d";
    private static final String SERVER_ENVELOPE_TYPE = "t";
    private static final String SERVER_HELLO_HOST = "h";
    private static final String SERVER_HELLO_SESSION_ID = "s";
    private static final String SERVER_HELLO_TIMESTAMP = "ts";
    private static long connectionIds;
    private WebsocketConnection conn;
    private Delegate delegate;
    private HostInfo hostInfo;
    private final LogWrapper logger;
    private State state;

    public interface Delegate {
        void onCacheHost(String str);

        void onDataMessage(Map<String, Object> map);

        void onDisconnect(DisconnectReason disconnectReason);

        void onKill(String str);

        void onReady(long j, String str);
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.Connection.<clinit>():void");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class DisconnectReason {
        private static final /* synthetic */ DisconnectReason[] $VALUES;
        public static final DisconnectReason OTHER;
        public static final DisconnectReason SERVER_RESET;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private DisconnectReason(java.lang.String r2, int r3) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.Connection.DisconnectReason.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.google.firebase.database.connection.Connection.DisconnectReason valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<com.google.firebase.database.connection.Connection$DisconnectReason> r0 = com.google.firebase.database.connection.Connection.DisconnectReason.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.google.firebase.database.connection.Connection$DisconnectReason r1 = (com.google.firebase.database.connection.Connection.DisconnectReason) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.Connection.DisconnectReason.valueOf(java.lang.String):com.google.firebase.database.connection.Connection$DisconnectReason");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.google.firebase.database.connection.Connection.DisconnectReason[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.connection.Connection$DisconnectReason[] r0 = com.google.firebase.database.connection.Connection.DisconnectReason.$VALUES
                java.lang.Object r0 = r0.clone()
                com.google.firebase.database.connection.Connection$DisconnectReason[] r0 = (com.google.firebase.database.connection.Connection.DisconnectReason[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.Connection.DisconnectReason.values():com.google.firebase.database.connection.Connection$DisconnectReason[]");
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
                com.google.firebase.database.connection.Connection$DisconnectReason r0 = new com.google.firebase.database.connection.Connection$DisconnectReason
                java.lang.String r1 = "SERVER_RESET"
                r2 = 0
                r0.<init>(r1, r2)
                com.google.firebase.database.connection.Connection.DisconnectReason.SERVER_RESET = r0
                com.google.firebase.database.connection.Connection$DisconnectReason r1 = new com.google.firebase.database.connection.Connection$DisconnectReason
                java.lang.String r2 = "OTHER"
                r3 = 1
                r1.<init>(r2, r3)
                com.google.firebase.database.connection.Connection.DisconnectReason.OTHER = r1
                com.google.firebase.database.connection.Connection$DisconnectReason[] r0 = new com.google.firebase.database.connection.Connection.DisconnectReason[]{r0, r1}
                com.google.firebase.database.connection.Connection.DisconnectReason.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.Connection.DisconnectReason.<clinit>():void");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    private static final class State {
        private static final /* synthetic */ State[] $VALUES;
        public static final State REALTIME_CONNECTED;
        public static final State REALTIME_CONNECTING;
        public static final State REALTIME_DISCONNECTED;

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
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.Connection.State.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.google.firebase.database.connection.Connection.State valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<com.google.firebase.database.connection.Connection$State> r0 = com.google.firebase.database.connection.Connection.State.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.google.firebase.database.connection.Connection$State r1 = (com.google.firebase.database.connection.Connection.State) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.Connection.State.valueOf(java.lang.String):com.google.firebase.database.connection.Connection$State");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.google.firebase.database.connection.Connection.State[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.connection.Connection$State[] r0 = com.google.firebase.database.connection.Connection.State.$VALUES
                java.lang.Object r0 = r0.clone()
                com.google.firebase.database.connection.Connection$State[] r0 = (com.google.firebase.database.connection.Connection.State[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.Connection.State.values():com.google.firebase.database.connection.Connection$State[]");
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
                com.google.firebase.database.connection.Connection$State r0 = new com.google.firebase.database.connection.Connection$State
                java.lang.String r1 = "REALTIME_CONNECTING"
                r2 = 0
                r0.<init>(r1, r2)
                com.google.firebase.database.connection.Connection.State.REALTIME_CONNECTING = r0
                com.google.firebase.database.connection.Connection$State r1 = new com.google.firebase.database.connection.Connection$State
                java.lang.String r2 = "REALTIME_CONNECTED"
                r3 = 1
                r1.<init>(r2, r3)
                com.google.firebase.database.connection.Connection.State.REALTIME_CONNECTED = r1
                com.google.firebase.database.connection.Connection$State r2 = new com.google.firebase.database.connection.Connection$State
                java.lang.String r3 = "REALTIME_DISCONNECTED"
                r4 = 2
                r2.<init>(r3, r4)
                com.google.firebase.database.connection.Connection.State.REALTIME_DISCONNECTED = r2
                com.google.firebase.database.connection.Connection$State[] r0 = new com.google.firebase.database.connection.Connection.State[]{r0, r1, r2}
                com.google.firebase.database.connection.Connection.State.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.Connection.State.<clinit>():void");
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
    public Connection(com.google.firebase.database.connection.ConnectionContext r8, com.google.firebase.database.connection.HostInfo r9, java.lang.String r10, com.google.firebase.database.connection.Connection.Delegate r11, java.lang.String r12, java.lang.String r13) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r7.<init>()
            long r0 = com.google.firebase.database.connection.Connection.connectionIds
            r2 = 1
            long r2 = r2 + r0
            com.google.firebase.database.connection.Connection.connectionIds = r2
            r7.hostInfo = r9
            r7.delegate = r11
            com.google.firebase.database.logging.LogWrapper r11 = new com.google.firebase.database.logging.LogWrapper
            com.google.firebase.database.logging.Logger r2 = r8.getLogger()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "conn_"
            r3.<init>(r4)
            java.lang.StringBuilder r0 = r3.append(r0)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "Connection"
            r11.<init>(r2, r1, r0)
            r7.logger = r11
            com.google.firebase.database.connection.Connection$State r11 = com.google.firebase.database.connection.Connection.State.REALTIME_CONNECTING
            r7.state = r11
            com.google.firebase.database.connection.WebsocketConnection r11 = new com.google.firebase.database.connection.WebsocketConnection
            r0 = r11
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r13
            r5 = r7
            r6 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.conn = r11
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.Connection.<init>(com.google.firebase.database.connection.ConnectionContext, com.google.firebase.database.connection.HostInfo, java.lang.String, com.google.firebase.database.connection.Connection$Delegate, java.lang.String, java.lang.String):void");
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
            java.lang.String r2 = "Opening a connection"
            r0.debug(r2, r1)
        L17:
            com.google.firebase.database.connection.WebsocketConnection r0 = r3.conn
            r0.open()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.Connection.open():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void close(com.google.firebase.database.connection.Connection.DisconnectReason r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.connection.Connection$State r0 = r3.state
            com.google.firebase.database.connection.Connection$State r1 = com.google.firebase.database.connection.Connection.State.REALTIME_DISCONNECTED
            if (r0 == r1) goto L30
            com.google.firebase.database.logging.LogWrapper r0 = r3.logger
            boolean r0 = r0.logsDebug()
            if (r0 == 0) goto L1d
            com.google.firebase.database.logging.LogWrapper r0 = r3.logger
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r2 = "closing realtime connection"
            r0.debug(r2, r1)
        L1d:
            com.google.firebase.database.connection.Connection$State r0 = com.google.firebase.database.connection.Connection.State.REALTIME_DISCONNECTED
            r3.state = r0
            com.google.firebase.database.connection.WebsocketConnection r0 = r3.conn
            if (r0 == 0) goto L2b
            r0.close()
            r0 = 0
            r3.conn = r0
        L2b:
            com.google.firebase.database.connection.Connection$Delegate r0 = r3.delegate
            r0.onDisconnect(r4)
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.Connection.close(com.google.firebase.database.connection.Connection$DisconnectReason):void");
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
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.connection.Connection$DisconnectReason r0 = com.google.firebase.database.connection.Connection.DisconnectReason.OTHER
            r1.close(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.Connection.close():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void sendRequest(java.util.Map<java.lang.String, java.lang.Object> r4, boolean r5) {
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
            java.lang.String r1 = "t"
            java.lang.String r2 = "d"
            r0.put(r1, r2)
            r0.put(r2, r4)
            r3.sendData(r0, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.Connection.sendRequest(java.util.Map, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.connection.WebsocketConnection.Delegate
    public void onMessage(java.util.Map<java.lang.String, java.lang.Object> r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "d"
            java.lang.String r1 = "Ignoring unknown server message type: "
            java.lang.String r2 = "Failed to parse server message: missing message type:"
            r3 = 0
            java.lang.String r4 = "t"
            java.lang.Object r4 = r6.get(r4)     // Catch: java.lang.ClassCastException -> L7a
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.ClassCastException -> L7a
            if (r4 == 0) goto L56
            boolean r2 = r4.equals(r0)     // Catch: java.lang.ClassCastException -> L7a
            if (r2 == 0) goto L27
            java.lang.Object r6 = r6.get(r0)     // Catch: java.lang.ClassCastException -> L7a
            java.util.Map r6 = (java.util.Map) r6     // Catch: java.lang.ClassCastException -> L7a
            r5.onDataMessage(r6)     // Catch: java.lang.ClassCastException -> L7a
            goto La0
        L27:
            java.lang.String r2 = "c"
            boolean r2 = r4.equals(r2)     // Catch: java.lang.ClassCastException -> L7a
            if (r2 == 0) goto L39
            java.lang.Object r6 = r6.get(r0)     // Catch: java.lang.ClassCastException -> L7a
            java.util.Map r6 = (java.util.Map) r6     // Catch: java.lang.ClassCastException -> L7a
            r5.onControlMessage(r6)     // Catch: java.lang.ClassCastException -> L7a
            goto La0
        L39:
            com.google.firebase.database.logging.LogWrapper r6 = r5.logger     // Catch: java.lang.ClassCastException -> L7a
            boolean r6 = r6.logsDebug()     // Catch: java.lang.ClassCastException -> L7a
            if (r6 == 0) goto La0
            com.google.firebase.database.logging.LogWrapper r6 = r5.logger     // Catch: java.lang.ClassCastException -> L7a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.ClassCastException -> L7a
            r0.<init>(r1)     // Catch: java.lang.ClassCastException -> L7a
            java.lang.StringBuilder r0 = r0.append(r4)     // Catch: java.lang.ClassCastException -> L7a
            java.lang.String r0 = r0.toString()     // Catch: java.lang.ClassCastException -> L7a
            java.lang.Object[] r1 = new java.lang.Object[r3]     // Catch: java.lang.ClassCastException -> L7a
            r6.debug(r0, r1)     // Catch: java.lang.ClassCastException -> L7a
            goto La0
        L56:
            com.google.firebase.database.logging.LogWrapper r0 = r5.logger     // Catch: java.lang.ClassCastException -> L7a
            boolean r0 = r0.logsDebug()     // Catch: java.lang.ClassCastException -> L7a
            if (r0 == 0) goto L76
            com.google.firebase.database.logging.LogWrapper r0 = r5.logger     // Catch: java.lang.ClassCastException -> L7a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.ClassCastException -> L7a
            r1.<init>(r2)     // Catch: java.lang.ClassCastException -> L7a
            java.lang.String r6 = r6.toString()     // Catch: java.lang.ClassCastException -> L7a
            java.lang.StringBuilder r6 = r1.append(r6)     // Catch: java.lang.ClassCastException -> L7a
            java.lang.String r6 = r6.toString()     // Catch: java.lang.ClassCastException -> L7a
            java.lang.Object[] r1 = new java.lang.Object[r3]     // Catch: java.lang.ClassCastException -> L7a
            r0.debug(r6, r1)     // Catch: java.lang.ClassCastException -> L7a
        L76:
            r5.close()     // Catch: java.lang.ClassCastException -> L7a
            goto La0
        L7a:
            r6 = move-exception
            com.google.firebase.database.logging.LogWrapper r0 = r5.logger
            boolean r0 = r0.logsDebug()
            if (r0 == 0) goto L9d
            com.google.firebase.database.logging.LogWrapper r0 = r5.logger
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Failed to parse server message: "
            r1.<init>(r2)
            java.lang.String r6 = r6.toString()
            java.lang.StringBuilder r6 = r1.append(r6)
            java.lang.String r6 = r6.toString()
            java.lang.Object[] r1 = new java.lang.Object[r3]
            r0.debug(r6, r1)
        L9d:
            r5.close()
        La0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.Connection.onMessage(java.util.Map):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.connection.WebsocketConnection.Delegate
    public void onDisconnect(boolean r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r2.conn = r0
            r0 = 0
            if (r3 != 0) goto L23
            com.google.firebase.database.connection.Connection$State r3 = r2.state
            com.google.firebase.database.connection.Connection$State r1 = com.google.firebase.database.connection.Connection.State.REALTIME_CONNECTING
            if (r3 != r1) goto L23
            com.google.firebase.database.logging.LogWrapper r3 = r2.logger
            boolean r3 = r3.logsDebug()
            if (r3 == 0) goto L34
            com.google.firebase.database.logging.LogWrapper r3 = r2.logger
            java.lang.String r1 = "Realtime connection failed"
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r3.debug(r1, r0)
            goto L34
        L23:
            com.google.firebase.database.logging.LogWrapper r3 = r2.logger
            boolean r3 = r3.logsDebug()
            if (r3 == 0) goto L34
            com.google.firebase.database.logging.LogWrapper r3 = r2.logger
            java.lang.String r1 = "Realtime connection lost"
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r3.debug(r1, r0)
        L34:
            r2.close()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.Connection.onDisconnect(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void onDataMessage(java.util.Map<java.lang.String, java.lang.Object> r4) {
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
            if (r0 == 0) goto L28
            com.google.firebase.database.logging.LogWrapper r0 = r3.logger
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "received data message: "
            r1.<init>(r2)
            java.lang.String r2 = r4.toString()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r0.debug(r1, r2)
        L28:
            com.google.firebase.database.connection.Connection$Delegate r0 = r3.delegate
            r0.onDataMessage(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.Connection.onDataMessage(java.util.Map):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void onControlMessage(java.util.Map<java.lang.String, java.lang.Object> r7) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.Connection.onControlMessage(java.util.Map):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void onConnectionShutdown(java.lang.String r4) {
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
            java.lang.String r2 = "Connection shutdown command received. Shutting down..."
            r0.debug(r2, r1)
        L17:
            com.google.firebase.database.connection.Connection$Delegate r0 = r3.delegate
            r0.onKill(r4)
            r3.close()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.Connection.onConnectionShutdown(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void onHandshake(java.util.Map<java.lang.String, java.lang.Object> r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "ts"
            java.lang.Object r0 = r5.get(r0)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            java.lang.String r2 = "h"
            java.lang.Object r2 = r5.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            com.google.firebase.database.connection.Connection$Delegate r3 = r4.delegate
            r3.onCacheHost(r2)
            java.lang.String r2 = "s"
            java.lang.Object r5 = r5.get(r2)
            java.lang.String r5 = (java.lang.String) r5
            com.google.firebase.database.connection.Connection$State r2 = r4.state
            com.google.firebase.database.connection.Connection$State r3 = com.google.firebase.database.connection.Connection.State.REALTIME_CONNECTING
            if (r2 != r3) goto L34
            com.google.firebase.database.connection.WebsocketConnection r2 = r4.conn
            r2.start()
            r4.onConnectionReady(r0, r5)
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.Connection.onHandshake(java.util.Map):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void onConnectionReady(long r4, java.lang.String r6) {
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
            java.lang.String r2 = "realtime connection established"
            r0.debug(r2, r1)
        L17:
            com.google.firebase.database.connection.Connection$State r0 = com.google.firebase.database.connection.Connection.State.REALTIME_CONNECTED
            r3.state = r0
            com.google.firebase.database.connection.Connection$Delegate r0 = r3.delegate
            r0.onReady(r4, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.Connection.onConnectionReady(long, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void onReset(java.lang.String r4) {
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
            if (r0 == 0) goto L34
            com.google.firebase.database.logging.LogWrapper r0 = r3.logger
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Got a reset; killing connection to "
            r1.<init>(r2)
            com.google.firebase.database.connection.HostInfo r2 = r3.hostInfo
            java.lang.String r2 = r2.getHost()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = "; Updating internalHost to "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r1 = r1.toString()
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r0.debug(r1, r2)
        L34:
            com.google.firebase.database.connection.Connection$Delegate r0 = r3.delegate
            r0.onCacheHost(r4)
            com.google.firebase.database.connection.Connection$DisconnectReason r4 = com.google.firebase.database.connection.Connection.DisconnectReason.SERVER_RESET
            r3.close(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.Connection.onReset(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void sendData(java.util.Map<java.lang.String, java.lang.Object> r4, boolean r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.connection.Connection$State r0 = r3.state
            com.google.firebase.database.connection.Connection$State r1 = com.google.firebase.database.connection.Connection.State.REALTIME_CONNECTED
            r2 = 0
            if (r0 == r1) goto L16
            com.google.firebase.database.logging.LogWrapper r4 = r3.logger
            java.lang.String r5 = "Tried to send on an unconnected connection"
            java.lang.Object[] r0 = new java.lang.Object[r2]
            r4.debug(r5, r0)
            goto L32
        L16:
            if (r5 == 0) goto L22
            com.google.firebase.database.logging.LogWrapper r5 = r3.logger
            java.lang.String r0 = "Sending data (contents hidden)"
            java.lang.Object[] r1 = new java.lang.Object[r2]
            r5.debug(r0, r1)
            goto L2d
        L22:
            com.google.firebase.database.logging.LogWrapper r5 = r3.logger
            java.lang.String r0 = "Sending data: %s"
            java.lang.Object[] r1 = new java.lang.Object[]{r4}
            r5.debug(r0, r1)
        L2d:
            com.google.firebase.database.connection.WebsocketConnection r5 = r3.conn
            r5.send(r4)
        L32:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.Connection.sendData(java.util.Map, boolean):void");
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
            r1.close()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.Connection.injectConnectionFailure():void");
    }
}
