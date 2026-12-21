package com.google.firebase.database.tubesock;

import com.google.firebase.database.tubesock.MessageBuilderFactory;
import java.io.DataInputStream;

/* JADX INFO: loaded from: classes.dex */
class WebSocketReceiver {
    private WebSocketEventHandler eventHandler;
    private DataInputStream input;
    private byte[] inputHeader;
    private MessageBuilderFactory.Builder pendingBuilder;
    private volatile boolean stop;
    private WebSocket websocket;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    WebSocketReceiver(com.google.firebase.database.tubesock.WebSocket r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = 0
            r1.input = r0
            r1.websocket = r0
            r1.eventHandler = r0
            r0 = 112(0x70, float:1.57E-43)
            byte[] r0 = new byte[r0]
            r1.inputHeader = r0
            r0 = 0
            r1.stop = r0
            r1.websocket = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocketReceiver.<init>(com.google.firebase.database.tubesock.WebSocket):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void setInput(java.io.DataInputStream r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.input = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocketReceiver.setInput(java.io.DataInputStream):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void run() {
        /*
            r12 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.tubesock.WebSocket r0 = r12.websocket
            com.google.firebase.database.tubesock.WebSocketEventHandler r0 = r0.getEventHandler()
            r12.eventHandler = r0
        Ld:
            boolean r0 = r12.stop
            if (r0 != 0) goto Lbc
            byte[] r0 = r12.inputHeader     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
            r1 = 0
            r2 = 1
            int r0 = r12.read(r0, r1, r2)     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
            byte[] r3 = r12.inputHeader     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
            r4 = r3[r1]     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
            r5 = r4 & 128(0x80, float:1.8E-43)
            if (r5 == 0) goto L23
            r5 = r2
            goto L24
        L23:
            r5 = r1
        L24:
            r6 = r4 & 112(0x70, float:1.57E-43)
            if (r6 != 0) goto La1
            r4 = r4 & 15
            byte r4 = (byte) r4     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
            int r3 = r12.read(r3, r0, r2)     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
            int r0 = r0 + r3
            byte[] r3 = r12.inputHeader     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
            r6 = r3[r2]     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
            r7 = 126(0x7e, float:1.77E-43)
            r8 = 2
            r9 = 8
            if (r6 >= r7) goto L3d
            long r6 = (long) r6     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
            goto L65
        L3d:
            if (r6 != r7) goto L52
            r12.read(r3, r0, r8)     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
            byte[] r0 = r12.inputHeader     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
            r3 = r0[r8]     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
            r3 = r3 & 255(0xff, float:3.57E-43)
            long r6 = (long) r3     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
            long r6 = r6 << r9
            r3 = 3
            r0 = r0[r3]     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
            r0 = r0 & 255(0xff, float:3.57E-43)
            long r10 = (long) r0     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
            long r6 = r6 | r10
            goto L65
        L52:
            r7 = 127(0x7f, float:1.78E-43)
            if (r6 != r7) goto L63
            int r3 = r12.read(r3, r0, r9)     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
            int r0 = r0 + r3
            byte[] r3 = r12.inputHeader     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
            int r0 = r0 - r9
            long r6 = r12.parseLong(r3, r0)     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
            goto L65
        L63:
            r6 = 0
        L65:
            int r0 = (int) r6     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
            byte[] r3 = new byte[r0]     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
            r12.read(r3, r1, r0)     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
            if (r4 != r9) goto L73
            com.google.firebase.database.tubesock.WebSocket r0 = r12.websocket     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
            r0.onCloseOpReceived()     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
            goto Ld
        L73:
            r0 = 10
            if (r4 != r0) goto L78
            goto Ld
        L78:
            if (r4 == r2) goto L9c
            if (r4 == r8) goto L9c
            r0 = 9
            if (r4 == r0) goto L9c
            if (r4 != 0) goto L83
            goto L9c
        L83:
            com.google.firebase.database.tubesock.WebSocketException r0 = new com.google.firebase.database.tubesock.WebSocketException     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
            r1.<init>()     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
            java.lang.String r2 = "Unsupported opcode: "
            java.lang.StringBuilder r1 = r1.append(r2)     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
            java.lang.StringBuilder r1 = r1.append(r4)     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
            java.lang.String r1 = r1.toString()     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
            r0.<init>(r1)     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
            throw r0     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
        L9c:
            r12.appendBytes(r5, r4, r3)     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
            goto Ld
        La1:
            com.google.firebase.database.tubesock.WebSocketException r0 = new com.google.firebase.database.tubesock.WebSocketException     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
            java.lang.String r1 = "Invalid frame received"
            r0.<init>(r1)     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
            throw r0     // Catch: java.net.SocketTimeoutException -> Ld com.google.firebase.database.tubesock.WebSocketException -> La9 java.io.IOException -> Laf
        La9:
            r0 = move-exception
            r12.handleError(r0)
            goto Ld
        Laf:
            r0 = move-exception
            com.google.firebase.database.tubesock.WebSocketException r1 = new com.google.firebase.database.tubesock.WebSocketException
            java.lang.String r2 = "IO Error"
            r1.<init>(r2, r0)
            r12.handleError(r1)
            goto Ld
        Lbc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocketReceiver.run():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void appendBytes(boolean r2, byte r3, byte[] r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 9
            if (r3 != r0) goto L17
            if (r2 == 0) goto Lf
            r1.handlePing(r4)
            goto L5e
        Lf:
            com.google.firebase.database.tubesock.WebSocketException r2 = new com.google.firebase.database.tubesock.WebSocketException
            java.lang.String r3 = "PING must not fragment across frames"
            r2.<init>(r3)
            throw r2
        L17:
            com.google.firebase.database.tubesock.MessageBuilderFactory$Builder r0 = r1.pendingBuilder
            if (r0 == 0) goto L26
            if (r3 != 0) goto L1e
            goto L26
        L1e:
            com.google.firebase.database.tubesock.WebSocketException r2 = new com.google.firebase.database.tubesock.WebSocketException
            java.lang.String r3 = "Failed to continue outstanding frame"
            r2.<init>(r3)
            throw r2
        L26:
            if (r0 != 0) goto L33
            if (r3 == 0) goto L2b
            goto L33
        L2b:
            com.google.firebase.database.tubesock.WebSocketException r2 = new com.google.firebase.database.tubesock.WebSocketException
            java.lang.String r3 = "Received continuing frame, but there's nothing to continue"
            r2.<init>(r3)
            throw r2
        L33:
            if (r0 != 0) goto L3b
            com.google.firebase.database.tubesock.MessageBuilderFactory$Builder r3 = com.google.firebase.database.tubesock.MessageBuilderFactory.builder(r3)
            r1.pendingBuilder = r3
        L3b:
            com.google.firebase.database.tubesock.MessageBuilderFactory$Builder r3 = r1.pendingBuilder
            boolean r3 = r3.appendBytes(r4)
            if (r3 == 0) goto L5f
            if (r2 == 0) goto L5e
            com.google.firebase.database.tubesock.MessageBuilderFactory$Builder r2 = r1.pendingBuilder
            com.google.firebase.database.tubesock.WebSocketMessage r2 = r2.toMessage()
            r3 = 0
            r1.pendingBuilder = r3
            if (r2 == 0) goto L56
            com.google.firebase.database.tubesock.WebSocketEventHandler r3 = r1.eventHandler
            r3.onMessage(r2)
            goto L5e
        L56:
            com.google.firebase.database.tubesock.WebSocketException r2 = new com.google.firebase.database.tubesock.WebSocketException
            java.lang.String r3 = "Failed to decode whole message"
            r2.<init>(r3)
            throw r2
        L5e:
            return
        L5f:
            com.google.firebase.database.tubesock.WebSocketException r2 = new com.google.firebase.database.tubesock.WebSocketException
            java.lang.String r3 = "Failed to decode frame"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocketReceiver.appendBytes(boolean, byte, byte[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void handlePing(byte[] r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.length
            r1 = 125(0x7d, float:1.75E-43)
            if (r0 > r1) goto L10
            com.google.firebase.database.tubesock.WebSocket r0 = r2.websocket
            r0.pong(r3)
            return
        L10:
            com.google.firebase.database.tubesock.WebSocketException r3 = new com.google.firebase.database.tubesock.WebSocketException
            java.lang.String r0 = "PING frame too long"
            r3.<init>(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocketReceiver.handlePing(byte[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private long parseLong(byte[] r6, int r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r6[r7]
            long r0 = (long) r0
            r2 = 56
            long r0 = r0 << r2
            int r2 = r7 + 1
            r2 = r6[r2]
            r2 = r2 & 255(0xff, float:3.57E-43)
            long r2 = (long) r2
            r4 = 48
            long r2 = r2 << r4
            long r0 = r0 + r2
            int r2 = r7 + 2
            r2 = r6[r2]
            r2 = r2 & 255(0xff, float:3.57E-43)
            long r2 = (long) r2
            r4 = 40
            long r2 = r2 << r4
            long r0 = r0 + r2
            int r2 = r7 + 3
            r2 = r6[r2]
            r2 = r2 & 255(0xff, float:3.57E-43)
            long r2 = (long) r2
            r4 = 32
            long r2 = r2 << r4
            long r0 = r0 + r2
            int r2 = r7 + 4
            r2 = r6[r2]
            r2 = r2 & 255(0xff, float:3.57E-43)
            long r2 = (long) r2
            r4 = 24
            long r2 = r2 << r4
            long r0 = r0 + r2
            int r2 = r7 + 5
            r2 = r6[r2]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << 16
            long r2 = (long) r2
            long r0 = r0 + r2
            int r2 = r7 + 6
            r2 = r6[r2]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << 8
            long r2 = (long) r2
            long r0 = r0 + r2
            int r7 = r7 + 7
            r6 = r6[r7]
            r6 = r6 & 255(0xff, float:3.57E-43)
            long r6 = (long) r6
            long r0 = r0 + r6
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocketReceiver.parseLong(byte[], int):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int read(byte[] r2, int r3, int r4) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.DataInputStream r0 = r1.input
            r0.readFully(r2, r3, r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocketReceiver.read(byte[], int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void stopit() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r1.stop = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocketReceiver.stopit():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean isRunning() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.stop
            r0 = r0 ^ 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocketReceiver.isRunning():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void handleError(com.google.firebase.database.tubesock.WebSocketException r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.stopit()
            com.google.firebase.database.tubesock.WebSocket r0 = r1.websocket
            r0.handleReceiverError(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocketReceiver.handleError(com.google.firebase.database.tubesock.WebSocketException):void");
    }
}
