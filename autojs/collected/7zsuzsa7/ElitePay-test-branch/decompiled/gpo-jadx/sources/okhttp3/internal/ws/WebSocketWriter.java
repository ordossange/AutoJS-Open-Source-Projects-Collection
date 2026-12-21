package okhttp3.internal.ws;

import java.util.Random;
import okio.Buffer;
import okio.BufferedSink;
import okio.Sink;

/* JADX INFO: loaded from: classes2.dex */
final class WebSocketWriter {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    boolean activeWriter;
    final Buffer buffer;
    final FrameSink frameSink;
    final boolean isClient;
    final byte[] maskBuffer;
    final byte[] maskKey;
    final Random random;
    final BufferedSink sink;
    boolean writerClosed;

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
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.WebSocketWriter.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    WebSocketWriter(boolean r2, okio.BufferedSink r3, java.util.Random r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            okio.Buffer r0 = new okio.Buffer
            r0.<init>()
            r1.buffer = r0
            okhttp3.internal.ws.WebSocketWriter$FrameSink r0 = new okhttp3.internal.ws.WebSocketWriter$FrameSink
            r0.<init>(r1)
            r1.frameSink = r0
            if (r3 == 0) goto L3b
            if (r4 == 0) goto L33
            r1.isClient = r2
            r1.sink = r3
            r1.random = r4
            r3 = 0
            if (r2 == 0) goto L27
            r4 = 4
            byte[] r4 = new byte[r4]
            goto L28
        L27:
            r4 = r3
        L28:
            r1.maskKey = r4
            if (r2 == 0) goto L30
            r2 = 8192(0x2000, float:1.148E-41)
            byte[] r3 = new byte[r2]
        L30:
            r1.maskBuffer = r3
            return
        L33:
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.String r3 = "random == null"
            r2.<init>(r3)
            throw r2
        L3b:
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.String r3 = "sink == null"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.WebSocketWriter.<init>(boolean, okio.BufferedSink, java.util.Random):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void writePing(okio.ByteString r2) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            r0 = 9
            r1.writeControlFrameSynchronized(r0, r2)     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            return
        Ld:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.WebSocketWriter.writePing(okio.ByteString):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void writePong(okio.ByteString r2) throws java.io.IOException {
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
            r1.writeControlFrameSynchronized(r0, r2)     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            return
        Ld:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.WebSocketWriter.writePong(okio.ByteString):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void writeClose(int r2, okio.ByteString r3) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okio.ByteString r0 = okio.ByteString.EMPTY
            if (r2 != 0) goto Lb
            if (r3 == 0) goto L21
        Lb:
            if (r2 == 0) goto L10
            okhttp3.internal.ws.WebSocketProtocol.validateCloseCode(r2)
        L10:
            okio.Buffer r0 = new okio.Buffer
            r0.<init>()
            r0.writeShort(r2)
            if (r3 == 0) goto L1d
            r0.write(r3)
        L1d:
            okio.ByteString r0 = r0.readByteString()
        L21:
            monitor-enter(r1)
            r2 = 8
            r3 = 1
            r1.writeControlFrameSynchronized(r2, r0)     // Catch: java.lang.Throwable -> L2e
            r1.writerClosed = r3     // Catch: java.lang.Throwable -> L2c
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2c
            return
        L2c:
            r2 = move-exception
            goto L32
        L2e:
            r2 = move-exception
            r1.writerClosed = r3     // Catch: java.lang.Throwable -> L2c
            throw r2     // Catch: java.lang.Throwable -> L2c
        L32:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2c
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.WebSocketWriter.writeClose(int, okio.ByteString):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void writeControlFrameSynchronized(int r8, okio.ByteString r9) throws java.io.IOException {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r7.writerClosed
            if (r0 != 0) goto L60
            int r0 = r9.size()
            long r1 = (long) r0
            r3 = 125(0x7d, double:6.2E-322)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 > 0) goto L58
            r8 = r8 | 128(0x80, float:1.8E-43)
            okio.BufferedSink r1 = r7.sink
            r1.writeByte(r8)
            boolean r8 = r7.isClient
            if (r8 == 0) goto L48
            r8 = r0 | 128(0x80, float:1.8E-43)
            okio.BufferedSink r0 = r7.sink
            r0.writeByte(r8)
            java.util.Random r8 = r7.random
            byte[] r0 = r7.maskKey
            r8.nextBytes(r0)
            okio.BufferedSink r8 = r7.sink
            byte[] r0 = r7.maskKey
            r8.write(r0)
            byte[] r8 = r9.toByteArray()
            int r9 = r8.length
            long r2 = (long) r9
            byte[] r4 = r7.maskKey
            r5 = 0
            r1 = r8
            okhttp3.internal.ws.WebSocketProtocol.toggleMask(r1, r2, r4, r5)
            okio.BufferedSink r9 = r7.sink
            r9.write(r8)
            goto L52
        L48:
            okio.BufferedSink r8 = r7.sink
            r8.writeByte(r0)
            okio.BufferedSink r8 = r7.sink
            r8.write(r9)
        L52:
            okio.BufferedSink r8 = r7.sink
            r8.flush()
            return
        L58:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "Payload size must be less than or equal to 125"
            r8.<init>(r9)
            throw r8
        L60:
            java.io.IOException r8 = new java.io.IOException
            java.lang.String r9 = "closed"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.WebSocketWriter.writeControlFrameSynchronized(int, okio.ByteString):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    okio.Sink newMessageSink(int r3, long r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.activeWriter
            if (r0 != 0) goto L20
            r0 = 1
            r2.activeWriter = r0
            okhttp3.internal.ws.WebSocketWriter$FrameSink r1 = r2.frameSink
            r1.formatOpcode = r3
            okhttp3.internal.ws.WebSocketWriter$FrameSink r3 = r2.frameSink
            r3.contentLength = r4
            okhttp3.internal.ws.WebSocketWriter$FrameSink r3 = r2.frameSink
            r3.isFirstFrame = r0
            okhttp3.internal.ws.WebSocketWriter$FrameSink r3 = r2.frameSink
            r4 = 0
            r3.closed = r4
            okhttp3.internal.ws.WebSocketWriter$FrameSink r3 = r2.frameSink
            return r3
        L20:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "Another message writer is active. Did you call close()?"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.WebSocketWriter.newMessageSink(int, long):okio.Sink");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void writeMessageFrameSynchronized(int r10, long r11, boolean r13, boolean r14) throws java.io.IOException {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r9.writerClosed
            if (r0 != 0) goto La0
            r0 = 0
            if (r13 == 0) goto Ld
            goto Le
        Ld:
            r10 = r0
        Le:
            if (r14 == 0) goto L12
            r10 = r10 | 128(0x80, float:1.8E-43)
        L12:
            okio.BufferedSink r13 = r9.sink
            r13.writeByte(r10)
            boolean r10 = r9.isClient
            if (r10 == 0) goto L1e
            r10 = 128(0x80, float:1.8E-43)
            goto L1f
        L1e:
            r10 = r0
        L1f:
            r13 = 125(0x7d, double:6.2E-322)
            int r13 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r13 > 0) goto L2d
            int r13 = (int) r11
            r10 = r10 | r13
            okio.BufferedSink r13 = r9.sink
            r13.writeByte(r10)
            goto L4e
        L2d:
            r13 = 65535(0xffff, double:3.23786E-319)
            int r13 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r13 > 0) goto L42
            r10 = r10 | 126(0x7e, float:1.77E-43)
            okio.BufferedSink r13 = r9.sink
            r13.writeByte(r10)
            okio.BufferedSink r10 = r9.sink
            int r13 = (int) r11
            r10.writeShort(r13)
            goto L4e
        L42:
            r10 = r10 | 127(0x7f, float:1.78E-43)
            okio.BufferedSink r13 = r9.sink
            r13.writeByte(r10)
            okio.BufferedSink r10 = r9.sink
            r10.writeLong(r11)
        L4e:
            boolean r10 = r9.isClient
            if (r10 == 0) goto L93
            java.util.Random r10 = r9.random
            byte[] r13 = r9.maskKey
            r10.nextBytes(r13)
            okio.BufferedSink r10 = r9.sink
            byte[] r13 = r9.maskKey
            r10.write(r13)
            r13 = 0
        L62:
            int r10 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r10 >= 0) goto L9a
            byte[] r10 = r9.maskBuffer
            int r10 = r10.length
            long r1 = (long) r10
            long r1 = java.lang.Math.min(r11, r1)
            int r10 = (int) r1
            okio.Buffer r1 = r9.buffer
            byte[] r2 = r9.maskBuffer
            int r10 = r1.read(r2, r0, r10)
            r1 = -1
            if (r10 == r1) goto L8d
            byte[] r1 = r9.maskBuffer
            long r7 = (long) r10
            byte[] r4 = r9.maskKey
            r2 = r7
            r5 = r13
            okhttp3.internal.ws.WebSocketProtocol.toggleMask(r1, r2, r4, r5)
            okio.BufferedSink r1 = r9.sink
            byte[] r2 = r9.maskBuffer
            r1.write(r2, r0, r10)
            long r13 = r13 + r7
            goto L62
        L8d:
            java.lang.AssertionError r10 = new java.lang.AssertionError
            r10.<init>()
            throw r10
        L93:
            okio.BufferedSink r10 = r9.sink
            okio.Buffer r13 = r9.buffer
            r10.write(r13, r11)
        L9a:
            okio.BufferedSink r10 = r9.sink
            r10.emit()
            return
        La0:
            java.io.IOException r10 = new java.io.IOException
            java.lang.String r11 = "closed"
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.WebSocketWriter.writeMessageFrameSynchronized(int, long, boolean, boolean):void");
    }

    final class FrameSink implements Sink {
        boolean closed;
        long contentLength;
        int formatOpcode;
        boolean isFirstFrame;
        final /* synthetic */ WebSocketWriter this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        FrameSink(okhttp3.internal.ws.WebSocketWriter r2) {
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
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.WebSocketWriter.FrameSink.<init>(okhttp3.internal.ws.WebSocketWriter):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // okio.Sink
        public void write(okio.Buffer r7, long r8) throws java.io.IOException {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r6.closed
                if (r0 != 0) goto L56
                okhttp3.internal.ws.WebSocketWriter r0 = r6.this$0
                okio.Buffer r0 = r0.buffer
                r0.write(r7, r8)
                boolean r7 = r6.isFirstFrame
                r8 = 0
                if (r7 == 0) goto L30
                long r0 = r6.contentLength
                r2 = -1
                int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r7 == 0) goto L30
                okhttp3.internal.ws.WebSocketWriter r7 = r6.this$0
                okio.Buffer r7 = r7.buffer
                long r0 = r7.size()
                long r2 = r6.contentLength
                r4 = 8192(0x2000, double:4.0474E-320)
                long r2 = r2 - r4
                int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r7 <= 0) goto L30
                r7 = 1
                goto L31
            L30:
                r7 = r8
            L31:
                okhttp3.internal.ws.WebSocketWriter r9 = r6.this$0
                okio.Buffer r9 = r9.buffer
                long r2 = r9.completeSegmentByteCount()
                r0 = 0
                int r9 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r9 <= 0) goto L55
                if (r7 != 0) goto L55
                okhttp3.internal.ws.WebSocketWriter r7 = r6.this$0
                monitor-enter(r7)
                okhttp3.internal.ws.WebSocketWriter r0 = r6.this$0     // Catch: java.lang.Throwable -> L52
                int r1 = r6.formatOpcode     // Catch: java.lang.Throwable -> L52
                boolean r4 = r6.isFirstFrame     // Catch: java.lang.Throwable -> L52
                r5 = 0
                r0.writeMessageFrameSynchronized(r1, r2, r4, r5)     // Catch: java.lang.Throwable -> L52
                monitor-exit(r7)     // Catch: java.lang.Throwable -> L52
                r6.isFirstFrame = r8
                goto L55
            L52:
                r8 = move-exception
                monitor-exit(r7)     // Catch: java.lang.Throwable -> L52
                throw r8
            L55:
                return
            L56:
                java.io.IOException r7 = new java.io.IOException
                java.lang.String r8 = "closed"
                r7.<init>(r8)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.WebSocketWriter.FrameSink.write(okio.Buffer, long):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // okio.Sink, java.io.Flushable
        public void flush() throws java.io.IOException {
            /*
                r7 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r7.closed
                if (r0 != 0) goto L24
                okhttp3.internal.ws.WebSocketWriter r0 = r7.this$0
                monitor-enter(r0)
                okhttp3.internal.ws.WebSocketWriter r1 = r7.this$0     // Catch: java.lang.Throwable -> L21
                int r2 = r7.formatOpcode     // Catch: java.lang.Throwable -> L21
                okio.Buffer r3 = r1.buffer     // Catch: java.lang.Throwable -> L21
                long r3 = r3.size()     // Catch: java.lang.Throwable -> L21
                boolean r5 = r7.isFirstFrame     // Catch: java.lang.Throwable -> L21
                r6 = 0
                r1.writeMessageFrameSynchronized(r2, r3, r5, r6)     // Catch: java.lang.Throwable -> L21
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L21
                r0 = 0
                r7.isFirstFrame = r0
                return
            L21:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L21
                throw r1
            L24:
                java.io.IOException r0 = new java.io.IOException
                java.lang.String r1 = "closed"
                r0.<init>(r1)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.WebSocketWriter.FrameSink.flush():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // okio.Sink
        public okio.Timeout timeout() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okhttp3.internal.ws.WebSocketWriter r0 = r1.this$0
                okio.BufferedSink r0 = r0.sink
                okio.Timeout r0 = r0.timeout()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.WebSocketWriter.FrameSink.timeout():okio.Timeout");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws java.io.IOException {
            /*
                r7 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r7.closed
                if (r0 != 0) goto L29
                okhttp3.internal.ws.WebSocketWriter r0 = r7.this$0
                monitor-enter(r0)
                okhttp3.internal.ws.WebSocketWriter r1 = r7.this$0     // Catch: java.lang.Throwable -> L26
                int r2 = r7.formatOpcode     // Catch: java.lang.Throwable -> L26
                okio.Buffer r3 = r1.buffer     // Catch: java.lang.Throwable -> L26
                long r3 = r3.size()     // Catch: java.lang.Throwable -> L26
                boolean r5 = r7.isFirstFrame     // Catch: java.lang.Throwable -> L26
                r6 = 1
                r1.writeMessageFrameSynchronized(r2, r3, r5, r6)     // Catch: java.lang.Throwable -> L26
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L26
                r0 = 1
                r7.closed = r0
                okhttp3.internal.ws.WebSocketWriter r0 = r7.this$0
                r1 = 0
                r0.activeWriter = r1
                return
            L26:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L26
                throw r1
            L29:
                java.io.IOException r0 = new java.io.IOException
                java.lang.String r1 = "closed"
                r0.<init>(r1)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.WebSocketWriter.FrameSink.close():void");
        }
    }
}
