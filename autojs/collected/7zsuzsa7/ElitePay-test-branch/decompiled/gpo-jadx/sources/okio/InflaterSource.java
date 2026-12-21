package okio;

import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes2.dex */
public final class InflaterSource implements Source {
    private int bufferBytesHeldByInflater;
    private boolean closed;
    private final Inflater inflater;
    private final BufferedSource source;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public InflaterSource(okio.Source r2, java.util.zip.Inflater r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okio.BufferedSource r2 = okio.Okio.buffer(r2)
            r1.<init>(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.InflaterSource.<init>(okio.Source, java.util.zip.Inflater):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    InflaterSource(okio.BufferedSource r2, java.util.zip.Inflater r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            if (r2 == 0) goto L19
            if (r3 == 0) goto L11
            r1.source = r2
            r1.inflater = r3
            return
        L11:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "inflater == null"
            r2.<init>(r3)
            throw r2
        L19:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "source == null"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.InflaterSource.<init>(okio.BufferedSource, java.util.zip.Inflater):void");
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
    public long read(okio.Buffer r5, long r6) throws java.io.IOException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            int r2 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r2 < 0) goto L77
            boolean r6 = r4.closed
            if (r6 != 0) goto L6f
            if (r2 != 0) goto L12
            return r0
        L12:
            boolean r6 = r4.refill()
            r7 = 1
            okio.Segment r7 = r5.writableSegment(r7)     // Catch: java.util.zip.DataFormatException -> L68
            java.util.zip.Inflater r0 = r4.inflater     // Catch: java.util.zip.DataFormatException -> L68
            byte[] r1 = r7.data     // Catch: java.util.zip.DataFormatException -> L68
            int r2 = r7.limit     // Catch: java.util.zip.DataFormatException -> L68
            int r3 = r7.limit     // Catch: java.util.zip.DataFormatException -> L68
            int r3 = 8192 - r3
            int r0 = r0.inflate(r1, r2, r3)     // Catch: java.util.zip.DataFormatException -> L68
            if (r0 <= 0) goto L37
            int r6 = r7.limit     // Catch: java.util.zip.DataFormatException -> L68
            int r6 = r6 + r0
            r7.limit = r6     // Catch: java.util.zip.DataFormatException -> L68
            long r6 = r5.size     // Catch: java.util.zip.DataFormatException -> L68
            long r0 = (long) r0     // Catch: java.util.zip.DataFormatException -> L68
            long r6 = r6 + r0
            r5.size = r6     // Catch: java.util.zip.DataFormatException -> L68
            return r0
        L37:
            java.util.zip.Inflater r0 = r4.inflater     // Catch: java.util.zip.DataFormatException -> L68
            boolean r0 = r0.finished()     // Catch: java.util.zip.DataFormatException -> L68
            if (r0 != 0) goto L53
            java.util.zip.Inflater r0 = r4.inflater     // Catch: java.util.zip.DataFormatException -> L68
            boolean r0 = r0.needsDictionary()     // Catch: java.util.zip.DataFormatException -> L68
            if (r0 == 0) goto L48
            goto L53
        L48:
            if (r6 != 0) goto L4b
            goto L12
        L4b:
            java.io.EOFException r5 = new java.io.EOFException     // Catch: java.util.zip.DataFormatException -> L68
            java.lang.String r6 = "source exhausted prematurely"
            r5.<init>(r6)     // Catch: java.util.zip.DataFormatException -> L68
            throw r5     // Catch: java.util.zip.DataFormatException -> L68
        L53:
            r4.releaseInflatedBytes()     // Catch: java.util.zip.DataFormatException -> L68
            int r6 = r7.pos     // Catch: java.util.zip.DataFormatException -> L68
            int r0 = r7.limit     // Catch: java.util.zip.DataFormatException -> L68
            if (r6 != r0) goto L65
            okio.Segment r6 = r7.pop()     // Catch: java.util.zip.DataFormatException -> L68
            r5.head = r6     // Catch: java.util.zip.DataFormatException -> L68
            okio.SegmentPool.recycle(r7)     // Catch: java.util.zip.DataFormatException -> L68
        L65:
            r5 = -1
            return r5
        L68:
            r5 = move-exception
            java.io.IOException r6 = new java.io.IOException
            r6.<init>(r5)
            throw r6
        L6f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "closed"
            r5.<init>(r6)
            throw r5
        L77:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "byteCount < 0: "
            r0.<init>(r1)
            java.lang.StringBuilder r6 = r0.append(r6)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.InflaterSource.read(okio.Buffer, long):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean refill() throws java.io.IOException {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.zip.Inflater r0 = r5.inflater
            boolean r0 = r0.needsInput()
            r1 = 0
            if (r0 != 0) goto Lf
            return r1
        Lf:
            r5.releaseInflatedBytes()
            java.util.zip.Inflater r0 = r5.inflater
            int r0 = r0.getRemaining()
            if (r0 != 0) goto L3f
            okio.BufferedSource r0 = r5.source
            boolean r0 = r0.exhausted()
            if (r0 == 0) goto L24
            r0 = 1
            return r0
        L24:
            okio.BufferedSource r0 = r5.source
            okio.Buffer r0 = r0.buffer()
            okio.Segment r0 = r0.head
            int r2 = r0.limit
            int r3 = r0.pos
            int r2 = r2 - r3
            r5.bufferBytesHeldByInflater = r2
            java.util.zip.Inflater r2 = r5.inflater
            byte[] r3 = r0.data
            int r0 = r0.pos
            int r4 = r5.bufferBytesHeldByInflater
            r2.setInput(r3, r0, r4)
            return r1
        L3f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "?"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.InflaterSource.refill():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void releaseInflatedBytes() throws java.io.IOException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.bufferBytesHeldByInflater
            if (r0 != 0) goto La
            return
        La:
            java.util.zip.Inflater r1 = r4.inflater
            int r1 = r1.getRemaining()
            int r0 = r0 - r1
            int r1 = r4.bufferBytesHeldByInflater
            int r1 = r1 - r0
            r4.bufferBytesHeldByInflater = r1
            okio.BufferedSource r1 = r4.source
            long r2 = (long) r0
            r1.skip(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.InflaterSource.releaseInflatedBytes():void");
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
            okio.BufferedSource r0 = r1.source
            okio.Timeout r0 = r0.timeout()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.InflaterSource.timeout():okio.Timeout");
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
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.closed
            if (r0 == 0) goto La
            return
        La:
            java.util.zip.Inflater r0 = r1.inflater
            r0.end()
            r0 = 1
            r1.closed = r0
            okio.BufferedSource r0 = r1.source
            r0.close()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.InflaterSource.close():void");
    }
}
