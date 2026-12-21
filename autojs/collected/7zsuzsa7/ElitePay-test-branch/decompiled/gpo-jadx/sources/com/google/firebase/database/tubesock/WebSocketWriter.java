package com.google.firebase.database.tubesock;

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.Random;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes.dex */
class WebSocketWriter {
    private WritableByteChannel channel;
    private boolean closeSent;
    private final Thread innerThread;
    private BlockingQueue<ByteBuffer> pendingBuffers;
    private final Random random;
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
    static /* synthetic */ void access$000(com.google.firebase.database.tubesock.WebSocketWriter r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.runWriter()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocketWriter.access$000(com.google.firebase.database.tubesock.WebSocketWriter):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    WebSocketWriter(com.google.firebase.database.tubesock.WebSocket r4, java.lang.String r5, int r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>()
            java.util.Random r0 = new java.util.Random
            r0.<init>()
            r3.random = r0
            r0 = 0
            r3.stop = r0
            r3.closeSent = r0
            java.util.concurrent.ThreadFactory r0 = com.google.firebase.database.tubesock.WebSocket.getThreadFactory()
            com.google.firebase.database.tubesock.WebSocketWriter$1 r1 = new com.google.firebase.database.tubesock.WebSocketWriter$1
            r1.<init>(r3)
            java.lang.Thread r0 = r0.newThread(r1)
            r3.innerThread = r0
            com.google.firebase.database.tubesock.ThreadInitializer r0 = com.google.firebase.database.tubesock.WebSocket.getIntializer()
            java.lang.Thread r1 = r3.getInnerThread()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.StringBuilder r5 = r2.append(r5)
            java.lang.String r2 = "Writer-"
            java.lang.StringBuilder r5 = r5.append(r2)
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r5 = r5.toString()
            r0.setName(r1, r5)
            r3.websocket = r4
            java.util.concurrent.LinkedBlockingQueue r4 = new java.util.concurrent.LinkedBlockingQueue
            r4.<init>()
            r3.pendingBuffers = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocketWriter.<init>(com.google.firebase.database.tubesock.WebSocket, java.lang.String, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void setOutput(java.io.OutputStream r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.nio.channels.WritableByteChannel r2 = java.nio.channels.Channels.newChannel(r2)
            r1.channel = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocketWriter.setOutput(java.io.OutputStream):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.nio.ByteBuffer frameInBuffer(byte r6, boolean r7, byte[] r8) throws java.io.IOException {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r7 == 0) goto L9
            r0 = 6
            goto La
        L9:
            r0 = 2
        La:
            int r1 = r8.length
            r2 = 65535(0xffff, float:9.1834E-41)
            r3 = 126(0x7e, float:1.77E-43)
            if (r1 >= r3) goto L13
            goto L1a
        L13:
            if (r1 > r2) goto L18
            int r0 = r0 + 2
            goto L1a
        L18:
            int r0 = r0 + 8
        L1a:
            int r4 = r8.length
            int r4 = r4 + r0
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r4)
            r6 = r6 | (-128(0xffffffffffffff80, float:NaN))
            byte r6 = (byte) r6
            r0.put(r6)
            r6 = 0
            if (r1 >= r3) goto L32
            if (r7 == 0) goto L2d
            r1 = r1 | 128(0x80, float:1.8E-43)
        L2d:
            byte r1 = (byte) r1
            r0.put(r1)
            goto L52
        L32:
            if (r1 > r2) goto L41
            if (r7 == 0) goto L38
            r3 = 254(0xfe, float:3.56E-43)
        L38:
            byte r2 = (byte) r3
            r0.put(r2)
            short r1 = (short) r1
            r0.putShort(r1)
            goto L52
        L41:
            if (r7 == 0) goto L46
            r2 = 255(0xff, float:3.57E-43)
            goto L48
        L46:
            r2 = 127(0x7f, float:1.78E-43)
        L48:
            byte r2 = (byte) r2
            r0.put(r2)
            r0.putInt(r6)
            r0.putInt(r1)
        L52:
            if (r7 == 0) goto L6c
            byte[] r7 = r5.generateMask()
            r0.put(r7)
        L5b:
            int r1 = r8.length
            if (r6 >= r1) goto L6c
            r1 = r8[r6]
            int r2 = r6 % 4
            r2 = r7[r2]
            r1 = r1 ^ r2
            byte r1 = (byte) r1
            r0.put(r1)
            int r6 = r6 + 1
            goto L5b
        L6c:
            r0.flip()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocketWriter.frameInBuffer(byte, boolean, byte[]):java.nio.ByteBuffer");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private byte[] generateMask() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 4
            byte[] r0 = new byte[r0]
            java.util.Random r1 = r2.random
            r1.nextBytes(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocketWriter.generateMask():byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized void send(byte r2, boolean r3, byte[] r4) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            java.nio.ByteBuffer r3 = r1.frameInBuffer(r2, r3, r4)     // Catch: java.lang.Throwable -> L2b
            boolean r4 = r1.stop     // Catch: java.lang.Throwable -> L2b
            r0 = 8
            if (r4 == 0) goto L1f
            boolean r4 = r1.closeSent     // Catch: java.lang.Throwable -> L2b
            if (r4 != 0) goto L17
            if (r2 != r0) goto L17
            goto L1f
        L17:
            com.google.firebase.database.tubesock.WebSocketException r2 = new com.google.firebase.database.tubesock.WebSocketException     // Catch: java.lang.Throwable -> L2b
            java.lang.String r3 = "Shouldn't be sending"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L2b
            throw r2     // Catch: java.lang.Throwable -> L2b
        L1f:
            if (r2 != r0) goto L24
            r2 = 1
            r1.closeSent = r2     // Catch: java.lang.Throwable -> L2b
        L24:
            java.util.concurrent.BlockingQueue<java.nio.ByteBuffer> r2 = r1.pendingBuffers     // Catch: java.lang.Throwable -> L2b
            r2.add(r3)     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r1)
            return
        L2b:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2b
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocketWriter.send(byte, boolean, byte[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void writeMessage() throws java.lang.InterruptedException, java.io.IOException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.BlockingQueue<java.nio.ByteBuffer> r0 = r2.pendingBuffers
            java.lang.Object r0 = r0.take()
            java.nio.ByteBuffer r0 = (java.nio.ByteBuffer) r0
            java.nio.channels.WritableByteChannel r1 = r2.channel
            r1.write(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocketWriter.writeMessage():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void stopIt() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocketWriter.stopIt():void");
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
            com.google.firebase.database.tubesock.WebSocket r0 = r1.websocket
            r0.handleReceiverError(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocketWriter.handleError(com.google.firebase.database.tubesock.WebSocketException):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void runWriter() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.stop     // Catch: java.io.IOException -> L22 java.lang.InterruptedException -> L2d
            if (r0 != 0) goto L13
            boolean r0 = java.lang.Thread.interrupted()     // Catch: java.io.IOException -> L22 java.lang.InterruptedException -> L2d
            if (r0 != 0) goto L13
            r3.writeMessage()     // Catch: java.io.IOException -> L22 java.lang.InterruptedException -> L2d
            goto L5
        L13:
            r0 = 0
        L14:
            java.util.concurrent.BlockingQueue<java.nio.ByteBuffer> r1 = r3.pendingBuffers     // Catch: java.io.IOException -> L22 java.lang.InterruptedException -> L2d
            int r1 = r1.size()     // Catch: java.io.IOException -> L22 java.lang.InterruptedException -> L2d
            if (r0 >= r1) goto L2d
            r3.writeMessage()     // Catch: java.io.IOException -> L22 java.lang.InterruptedException -> L2d
            int r0 = r0 + 1
            goto L14
        L22:
            r0 = move-exception
            com.google.firebase.database.tubesock.WebSocketException r1 = new com.google.firebase.database.tubesock.WebSocketException
            java.lang.String r2 = "IO Exception"
            r1.<init>(r2, r0)
            r3.handleError(r1)
        L2d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocketWriter.runWriter():void");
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.WebSocketWriter.getInnerThread():java.lang.Thread");
    }
}
