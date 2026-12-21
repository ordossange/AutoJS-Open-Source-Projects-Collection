package okio;

/* JADX INFO: loaded from: classes2.dex */
public final class Pipe {
    final Buffer buffer;
    final long maxBufferSize;
    private final Sink sink;
    boolean sinkClosed;
    private final Source source;
    boolean sourceClosed;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Pipe(long r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>()
            okio.Buffer r0 = new okio.Buffer
            r0.<init>()
            r3.buffer = r0
            okio.Pipe$PipeSink r0 = new okio.Pipe$PipeSink
            r0.<init>(r3)
            r3.sink = r0
            okio.Pipe$PipeSource r0 = new okio.Pipe$PipeSource
            r0.<init>(r3)
            r3.source = r0
            r0 = 1
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L26
            r3.maxBufferSize = r4
            return
        L26:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "maxBufferSize < 1: "
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Pipe.<init>(long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public okio.Source source() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okio.Source r0 = r1.source
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Pipe.source():okio.Source");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public okio.Sink sink() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okio.Sink r0 = r1.sink
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Pipe.sink():okio.Sink");
    }

    final class PipeSink implements Sink {
        final /* synthetic */ Pipe this$0;
        final Timeout timeout;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        PipeSink(okio.Pipe r2) {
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
                okio.Timeout r2 = new okio.Timeout
                r2.<init>()
                r1.timeout = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okio.Pipe.PipeSink.<init>(okio.Pipe):void");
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
        public void write(okio.Buffer r8, long r9) throws java.io.IOException {
            /*
                r7 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okio.Pipe r0 = r7.this$0
                okio.Buffer r0 = r0.buffer
                monitor-enter(r0)
                okio.Pipe r1 = r7.this$0     // Catch: java.lang.Throwable -> L5d
                boolean r1 = r1.sinkClosed     // Catch: java.lang.Throwable -> L5d
                if (r1 != 0) goto L55
            L10:
                r1 = 0
                int r3 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
                if (r3 <= 0) goto L53
                okio.Pipe r3 = r7.this$0     // Catch: java.lang.Throwable -> L5d
                boolean r3 = r3.sourceClosed     // Catch: java.lang.Throwable -> L5d
                if (r3 != 0) goto L4b
                okio.Pipe r3 = r7.this$0     // Catch: java.lang.Throwable -> L5d
                long r3 = r3.maxBufferSize     // Catch: java.lang.Throwable -> L5d
                okio.Pipe r5 = r7.this$0     // Catch: java.lang.Throwable -> L5d
                okio.Buffer r5 = r5.buffer     // Catch: java.lang.Throwable -> L5d
                long r5 = r5.size()     // Catch: java.lang.Throwable -> L5d
                long r3 = r3 - r5
                int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                if (r1 != 0) goto L37
                okio.Timeout r1 = r7.timeout     // Catch: java.lang.Throwable -> L5d
                okio.Pipe r2 = r7.this$0     // Catch: java.lang.Throwable -> L5d
                okio.Buffer r2 = r2.buffer     // Catch: java.lang.Throwable -> L5d
                r1.waitUntilNotified(r2)     // Catch: java.lang.Throwable -> L5d
                goto L10
            L37:
                long r1 = java.lang.Math.min(r3, r9)     // Catch: java.lang.Throwable -> L5d
                okio.Pipe r3 = r7.this$0     // Catch: java.lang.Throwable -> L5d
                okio.Buffer r3 = r3.buffer     // Catch: java.lang.Throwable -> L5d
                r3.write(r8, r1)     // Catch: java.lang.Throwable -> L5d
                long r9 = r9 - r1
                okio.Pipe r1 = r7.this$0     // Catch: java.lang.Throwable -> L5d
                okio.Buffer r1 = r1.buffer     // Catch: java.lang.Throwable -> L5d
                r1.notifyAll()     // Catch: java.lang.Throwable -> L5d
                goto L10
            L4b:
                java.io.IOException r8 = new java.io.IOException     // Catch: java.lang.Throwable -> L5d
                java.lang.String r9 = "source is closed"
                r8.<init>(r9)     // Catch: java.lang.Throwable -> L5d
                throw r8     // Catch: java.lang.Throwable -> L5d
            L53:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L5d
                return
            L55:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L5d
                java.lang.String r9 = "closed"
                r8.<init>(r9)     // Catch: java.lang.Throwable -> L5d
                throw r8     // Catch: java.lang.Throwable -> L5d
            L5d:
                r8 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L5d
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: okio.Pipe.PipeSink.write(okio.Buffer, long):void");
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
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okio.Pipe r0 = r5.this$0
                okio.Buffer r0 = r0.buffer
                monitor-enter(r0)
                okio.Pipe r1 = r5.this$0     // Catch: java.lang.Throwable -> L40
                boolean r1 = r1.sinkClosed     // Catch: java.lang.Throwable -> L40
                if (r1 != 0) goto L38
            L10:
                okio.Pipe r1 = r5.this$0     // Catch: java.lang.Throwable -> L40
                okio.Buffer r1 = r1.buffer     // Catch: java.lang.Throwable -> L40
                long r1 = r1.size()     // Catch: java.lang.Throwable -> L40
                r3 = 0
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 <= 0) goto L36
                okio.Pipe r1 = r5.this$0     // Catch: java.lang.Throwable -> L40
                boolean r1 = r1.sourceClosed     // Catch: java.lang.Throwable -> L40
                if (r1 != 0) goto L2e
                okio.Timeout r1 = r5.timeout     // Catch: java.lang.Throwable -> L40
                okio.Pipe r2 = r5.this$0     // Catch: java.lang.Throwable -> L40
                okio.Buffer r2 = r2.buffer     // Catch: java.lang.Throwable -> L40
                r1.waitUntilNotified(r2)     // Catch: java.lang.Throwable -> L40
                goto L10
            L2e:
                java.io.IOException r1 = new java.io.IOException     // Catch: java.lang.Throwable -> L40
                java.lang.String r2 = "source is closed"
                r1.<init>(r2)     // Catch: java.lang.Throwable -> L40
                throw r1     // Catch: java.lang.Throwable -> L40
            L36:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L40
                return
            L38:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L40
                java.lang.String r2 = "closed"
                r1.<init>(r2)     // Catch: java.lang.Throwable -> L40
                throw r1     // Catch: java.lang.Throwable -> L40
            L40:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L40
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: okio.Pipe.PipeSink.flush():void");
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
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okio.Pipe r0 = r4.this$0
                okio.Buffer r0 = r0.buffer
                monitor-enter(r0)
                okio.Pipe r1 = r4.this$0     // Catch: java.lang.Throwable -> L30
                boolean r1 = r1.sinkClosed     // Catch: java.lang.Throwable -> L30
                if (r1 == 0) goto L12
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
                return
            L12:
                r1 = 1
                r4.flush()     // Catch: java.lang.Throwable -> L23
                okio.Pipe r2 = r4.this$0     // Catch: java.lang.Throwable -> L30
                r2.sinkClosed = r1     // Catch: java.lang.Throwable -> L30
                okio.Pipe r1 = r4.this$0     // Catch: java.lang.Throwable -> L30
                okio.Buffer r1 = r1.buffer     // Catch: java.lang.Throwable -> L30
                r1.notifyAll()     // Catch: java.lang.Throwable -> L30
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
                return
            L23:
                r2 = move-exception
                okio.Pipe r3 = r4.this$0     // Catch: java.lang.Throwable -> L30
                r3.sinkClosed = r1     // Catch: java.lang.Throwable -> L30
                okio.Pipe r1 = r4.this$0     // Catch: java.lang.Throwable -> L30
                okio.Buffer r1 = r1.buffer     // Catch: java.lang.Throwable -> L30
                r1.notifyAll()     // Catch: java.lang.Throwable -> L30
                throw r2     // Catch: java.lang.Throwable -> L30
            L30:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: okio.Pipe.PipeSink.close():void");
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
                okio.Timeout r0 = r1.timeout
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okio.Pipe.PipeSink.timeout():okio.Timeout");
        }
    }

    final class PipeSource implements Source {
        final /* synthetic */ Pipe this$0;
        final Timeout timeout;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        PipeSource(okio.Pipe r2) {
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
                okio.Timeout r2 = new okio.Timeout
                r2.<init>()
                r1.timeout = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okio.Pipe.PipeSource.<init>(okio.Pipe):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // okio.Source
        public long read(okio.Buffer r6, long r7) throws java.io.IOException {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okio.Pipe r0 = r5.this$0
                okio.Buffer r0 = r0.buffer
                monitor-enter(r0)
                okio.Pipe r1 = r5.this$0     // Catch: java.lang.Throwable -> L4b
                boolean r1 = r1.sourceClosed     // Catch: java.lang.Throwable -> L4b
                if (r1 != 0) goto L43
            L10:
                okio.Pipe r1 = r5.this$0     // Catch: java.lang.Throwable -> L4b
                okio.Buffer r1 = r1.buffer     // Catch: java.lang.Throwable -> L4b
                long r1 = r1.size()     // Catch: java.lang.Throwable -> L4b
                r3 = 0
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 != 0) goto L32
                okio.Pipe r1 = r5.this$0     // Catch: java.lang.Throwable -> L4b
                boolean r1 = r1.sinkClosed     // Catch: java.lang.Throwable -> L4b
                if (r1 == 0) goto L28
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L4b
                r6 = -1
                return r6
            L28:
                okio.Timeout r1 = r5.timeout     // Catch: java.lang.Throwable -> L4b
                okio.Pipe r2 = r5.this$0     // Catch: java.lang.Throwable -> L4b
                okio.Buffer r2 = r2.buffer     // Catch: java.lang.Throwable -> L4b
                r1.waitUntilNotified(r2)     // Catch: java.lang.Throwable -> L4b
                goto L10
            L32:
                okio.Pipe r1 = r5.this$0     // Catch: java.lang.Throwable -> L4b
                okio.Buffer r1 = r1.buffer     // Catch: java.lang.Throwable -> L4b
                long r6 = r1.read(r6, r7)     // Catch: java.lang.Throwable -> L4b
                okio.Pipe r8 = r5.this$0     // Catch: java.lang.Throwable -> L4b
                okio.Buffer r8 = r8.buffer     // Catch: java.lang.Throwable -> L4b
                r8.notifyAll()     // Catch: java.lang.Throwable -> L4b
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L4b
                return r6
            L43:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L4b
                java.lang.String r7 = "closed"
                r6.<init>(r7)     // Catch: java.lang.Throwable -> L4b
                throw r6     // Catch: java.lang.Throwable -> L4b
            L4b:
                r6 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L4b
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: okio.Pipe.PipeSource.read(okio.Buffer, long):long");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws java.io.IOException {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okio.Pipe r0 = r3.this$0
                okio.Buffer r0 = r0.buffer
                monitor-enter(r0)
                okio.Pipe r1 = r3.this$0     // Catch: java.lang.Throwable -> L18
                r2 = 1
                r1.sourceClosed = r2     // Catch: java.lang.Throwable -> L18
                okio.Pipe r1 = r3.this$0     // Catch: java.lang.Throwable -> L18
                okio.Buffer r1 = r1.buffer     // Catch: java.lang.Throwable -> L18
                r1.notifyAll()     // Catch: java.lang.Throwable -> L18
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
                return
            L18:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: okio.Pipe.PipeSource.close():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // okio.Source
        public okio.Timeout timeout() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okio.Timeout r0 = r1.timeout
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okio.Pipe.PipeSource.timeout():okio.Timeout");
        }
    }
}
