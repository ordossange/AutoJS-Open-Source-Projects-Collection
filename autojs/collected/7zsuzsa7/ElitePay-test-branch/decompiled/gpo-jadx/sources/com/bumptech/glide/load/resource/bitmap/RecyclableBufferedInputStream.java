package com.bumptech.glide.load.resource.bitmap;

import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.FilterInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class RecyclableBufferedInputStream extends FilterInputStream {
    private volatile byte[] buf;
    private final ArrayPool byteArrayPool;
    private int count;
    private int marklimit;
    private int markpos;
    private int pos;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream.markSupported():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public RecyclableBufferedInputStream(java.io.InputStream r2, com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 65536(0x10000, float:9.1835E-41)
            r1.<init>(r2, r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream.<init>(java.io.InputStream, com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    RecyclableBufferedInputStream(java.io.InputStream r2, com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            r2 = -1
            r1.markpos = r2
            r1.byteArrayPool = r3
            java.lang.Class<byte[]> r2 = byte[].class
            java.lang.Object r2 = r3.get(r4, r2)
            byte[] r2 = (byte[]) r2
            r1.buf = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream.<init>(java.io.InputStream, com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws java.io.IOException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r3)
            java.io.InputStream r0 = r3.in     // Catch: java.lang.Throwable -> L1f
            byte[] r1 = r3.buf     // Catch: java.lang.Throwable -> L1f
            if (r1 == 0) goto L1a
            if (r0 == 0) goto L1a
            int r1 = r3.count     // Catch: java.lang.Throwable -> L1f
            int r2 = r3.pos     // Catch: java.lang.Throwable -> L1f
            int r1 = r1 - r2
            int r0 = r0.available()     // Catch: java.lang.Throwable -> L1f
            int r1 = r1 + r0
            monitor-exit(r3)
            return r1
        L1a:
            java.io.IOException r0 = streamClosed()     // Catch: java.lang.Throwable -> L1f
            throw r0     // Catch: java.lang.Throwable -> L1f
        L1f:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1f
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream.available():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.io.IOException streamClosed() throws java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "BufferedInputStream is closed"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream.streamClosed():java.io.IOException");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void fixMarkLimit() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            byte[] r0 = r1.buf     // Catch: java.lang.Throwable -> Ld
            int r0 = r0.length     // Catch: java.lang.Throwable -> Ld
            r1.marklimit = r0     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r1)
            return
        Ld:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream.fixMarkLimit():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void release() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            byte[] r0 = r2.buf     // Catch: java.lang.Throwable -> L16
            if (r0 == 0) goto L14
            com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool r0 = r2.byteArrayPool     // Catch: java.lang.Throwable -> L16
            byte[] r1 = r2.buf     // Catch: java.lang.Throwable -> L16
            r0.put(r1)     // Catch: java.lang.Throwable -> L16
            r0 = 0
            r2.buf = r0     // Catch: java.lang.Throwable -> L16
        L14:
            monitor-exit(r2)
            return
        L16:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L16
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream.release():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[] r0 = r3.buf
            r1 = 0
            if (r0 == 0) goto L13
            com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool r0 = r3.byteArrayPool
            byte[] r2 = r3.buf
            r0.put(r2)
            r3.buf = r1
        L13:
            java.io.InputStream r0 = r3.in
            r3.in = r1
            if (r0 == 0) goto L1c
            r0.close()
        L1c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream.close():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int fillbuf(java.io.InputStream r6, byte[] r7) throws java.io.IOException {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.markpos
            r1 = 0
            r2 = -1
            if (r0 == r2) goto L5c
            int r3 = r5.pos
            int r3 = r3 - r0
            int r4 = r5.marklimit
            if (r3 < r4) goto L13
            goto L5c
        L13:
            if (r0 != 0) goto L3b
            int r2 = r7.length
            if (r4 <= r2) goto L3b
            int r2 = r5.count
            int r3 = r7.length
            if (r2 != r3) goto L3b
            int r0 = r7.length
            int r0 = r0 * 2
            if (r0 <= r4) goto L23
            goto L24
        L23:
            r4 = r0
        L24:
            com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool r0 = r5.byteArrayPool
            java.lang.Class<byte[]> r2 = byte[].class
            java.lang.Object r0 = r0.get(r4, r2)
            byte[] r0 = (byte[]) r0
            int r2 = r7.length
            java.lang.System.arraycopy(r7, r1, r0, r1, r2)
            r5.buf = r0
            com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool r2 = r5.byteArrayPool
            r2.put(r7)
            r7 = r0
            goto L42
        L3b:
            if (r0 <= 0) goto L42
            int r2 = r7.length
            int r2 = r2 - r0
            java.lang.System.arraycopy(r7, r0, r7, r1, r2)
        L42:
            int r0 = r5.pos
            int r2 = r5.markpos
            int r0 = r0 - r2
            r5.pos = r0
            r5.markpos = r1
            r5.count = r1
            int r1 = r7.length
            int r1 = r1 - r0
            int r6 = r6.read(r7, r0, r1)
            int r7 = r5.pos
            if (r6 > 0) goto L58
            goto L59
        L58:
            int r7 = r7 + r6
        L59:
            r5.count = r7
            return r6
        L5c:
            int r6 = r6.read(r7)
            if (r6 <= 0) goto L68
            r5.markpos = r2
            r5.pos = r1
            r5.count = r6
        L68:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream.fillbuf(java.io.InputStream, byte[]):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            int r0 = r1.marklimit     // Catch: java.lang.Throwable -> L14
            int r2 = java.lang.Math.max(r0, r2)     // Catch: java.lang.Throwable -> L14
            r1.marklimit = r2     // Catch: java.lang.Throwable -> L14
            int r2 = r1.pos     // Catch: java.lang.Throwable -> L14
            r1.markpos = r2     // Catch: java.lang.Throwable -> L14
            monitor-exit(r1)
            return
        L14:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L14
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream.mark(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws java.io.IOException {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r5)
            byte[] r0 = r5.buf     // Catch: java.lang.Throwable -> L43
            java.io.InputStream r1 = r5.in     // Catch: java.lang.Throwable -> L43
            if (r0 == 0) goto L3e
            if (r1 == 0) goto L3e
            int r2 = r5.pos     // Catch: java.lang.Throwable -> L43
            int r3 = r5.count     // Catch: java.lang.Throwable -> L43
            r4 = -1
            if (r2 < r3) goto L1d
            int r1 = r5.fillbuf(r1, r0)     // Catch: java.lang.Throwable -> L43
            if (r1 != r4) goto L1d
            monitor-exit(r5)
            return r4
        L1d:
            byte[] r1 = r5.buf     // Catch: java.lang.Throwable -> L43
            if (r0 == r1) goto L2b
            byte[] r0 = r5.buf     // Catch: java.lang.Throwable -> L43
            if (r0 == 0) goto L26
            goto L2b
        L26:
            java.io.IOException r0 = streamClosed()     // Catch: java.lang.Throwable -> L43
            throw r0     // Catch: java.lang.Throwable -> L43
        L2b:
            int r1 = r5.count     // Catch: java.lang.Throwable -> L43
            int r2 = r5.pos     // Catch: java.lang.Throwable -> L43
            int r1 = r1 - r2
            if (r1 <= 0) goto L3c
            int r1 = r2 + 1
            r5.pos = r1     // Catch: java.lang.Throwable -> L43
            r0 = r0[r2]     // Catch: java.lang.Throwable -> L43
            r0 = r0 & 255(0xff, float:3.57E-43)
            monitor-exit(r5)
            return r0
        L3c:
            monitor-exit(r5)
            return r4
        L3e:
            java.io.IOException r0 = streamClosed()     // Catch: java.lang.Throwable -> L43
            throw r0     // Catch: java.lang.Throwable -> L43
        L43:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L43
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream.read():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] r7, int r8, int r9) throws java.io.IOException {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r6)
            byte[] r0 = r6.buf     // Catch: java.lang.Throwable -> L95
            if (r0 == 0) goto L90
            if (r9 != 0) goto Lf
            monitor-exit(r6)
            r7 = 0
            return r7
        Lf:
            java.io.InputStream r1 = r6.in     // Catch: java.lang.Throwable -> L95
            if (r1 == 0) goto L8b
            int r2 = r6.pos     // Catch: java.lang.Throwable -> L95
            int r3 = r6.count     // Catch: java.lang.Throwable -> L95
            if (r2 >= r3) goto L37
            int r4 = r3 - r2
            if (r4 < r9) goto L1f
            r3 = r9
            goto L20
        L1f:
            int r3 = r3 - r2
        L20:
            java.lang.System.arraycopy(r0, r2, r7, r8, r3)     // Catch: java.lang.Throwable -> L95
            int r2 = r6.pos     // Catch: java.lang.Throwable -> L95
            int r2 = r2 + r3
            r6.pos = r2     // Catch: java.lang.Throwable -> L95
            if (r3 == r9) goto L35
            int r2 = r1.available()     // Catch: java.lang.Throwable -> L95
            if (r2 != 0) goto L31
            goto L35
        L31:
            int r8 = r8 + r3
            int r2 = r9 - r3
            goto L38
        L35:
            monitor-exit(r6)
            return r3
        L37:
            r2 = r9
        L38:
            int r3 = r6.markpos     // Catch: java.lang.Throwable -> L95
            r4 = -1
            if (r3 != r4) goto L4d
            int r3 = r0.length     // Catch: java.lang.Throwable -> L95
            if (r2 < r3) goto L4d
            int r3 = r1.read(r7, r8, r2)     // Catch: java.lang.Throwable -> L95
            if (r3 != r4) goto L7b
            if (r2 != r9) goto L49
            goto L4b
        L49:
            int r4 = r9 - r2
        L4b:
            monitor-exit(r6)
            return r4
        L4d:
            int r3 = r6.fillbuf(r1, r0)     // Catch: java.lang.Throwable -> L95
            if (r3 != r4) goto L5a
            if (r2 != r9) goto L56
            goto L58
        L56:
            int r4 = r9 - r2
        L58:
            monitor-exit(r6)
            return r4
        L5a:
            byte[] r3 = r6.buf     // Catch: java.lang.Throwable -> L95
            if (r0 == r3) goto L68
            byte[] r0 = r6.buf     // Catch: java.lang.Throwable -> L95
            if (r0 == 0) goto L63
            goto L68
        L63:
            java.io.IOException r7 = streamClosed()     // Catch: java.lang.Throwable -> L95
            throw r7     // Catch: java.lang.Throwable -> L95
        L68:
            int r3 = r6.count     // Catch: java.lang.Throwable -> L95
            int r4 = r6.pos     // Catch: java.lang.Throwable -> L95
            int r5 = r3 - r4
            if (r5 < r2) goto L72
            r3 = r2
            goto L73
        L72:
            int r3 = r3 - r4
        L73:
            java.lang.System.arraycopy(r0, r4, r7, r8, r3)     // Catch: java.lang.Throwable -> L95
            int r4 = r6.pos     // Catch: java.lang.Throwable -> L95
            int r4 = r4 + r3
            r6.pos = r4     // Catch: java.lang.Throwable -> L95
        L7b:
            int r2 = r2 - r3
            if (r2 != 0) goto L80
            monitor-exit(r6)
            return r9
        L80:
            int r4 = r1.available()     // Catch: java.lang.Throwable -> L95
            if (r4 != 0) goto L89
            int r9 = r9 - r2
            monitor-exit(r6)
            return r9
        L89:
            int r8 = r8 + r3
            goto L38
        L8b:
            java.io.IOException r7 = streamClosed()     // Catch: java.lang.Throwable -> L95
            throw r7     // Catch: java.lang.Throwable -> L95
        L90:
            java.io.IOException r7 = streamClosed()     // Catch: java.lang.Throwable -> L95
            throw r7     // Catch: java.lang.Throwable -> L95
        L95:
            r7 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L95
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream.read(byte[], int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws java.io.IOException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Mark has been invalidated, pos: "
            monitor-enter(r3)
            byte[] r1 = r3.buf     // Catch: java.lang.Throwable -> L3e
            if (r1 == 0) goto L36
            int r1 = r3.markpos     // Catch: java.lang.Throwable -> L3e
            r2 = -1
            if (r2 == r1) goto L15
            r3.pos = r1     // Catch: java.lang.Throwable -> L3e
            monitor-exit(r3)
            return
        L15:
            com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream$InvalidMarkException r1 = new com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream$InvalidMarkException     // Catch: java.lang.Throwable -> L3e
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3e
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L3e
            int r0 = r3.pos     // Catch: java.lang.Throwable -> L3e
            java.lang.StringBuilder r0 = r2.append(r0)     // Catch: java.lang.Throwable -> L3e
            java.lang.String r2 = " markLimit: "
            java.lang.StringBuilder r0 = r0.append(r2)     // Catch: java.lang.Throwable -> L3e
            int r2 = r3.marklimit     // Catch: java.lang.Throwable -> L3e
            java.lang.StringBuilder r0 = r0.append(r2)     // Catch: java.lang.Throwable -> L3e
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L3e
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L3e
            throw r1     // Catch: java.lang.Throwable -> L3e
        L36:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L3e
            java.lang.String r1 = "Stream is closed"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L3e
            throw r0     // Catch: java.lang.Throwable -> L3e
        L3e:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3e
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream.reset():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long r9) throws java.io.IOException {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r8)
            r0 = 1
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 >= 0) goto L10
            monitor-exit(r8)
            r9 = 0
            return r9
        L10:
            byte[] r0 = r8.buf     // Catch: java.lang.Throwable -> L72
            if (r0 == 0) goto L6d
            java.io.InputStream r1 = r8.in     // Catch: java.lang.Throwable -> L72
            if (r1 == 0) goto L68
            int r2 = r8.count     // Catch: java.lang.Throwable -> L72
            int r3 = r8.pos     // Catch: java.lang.Throwable -> L72
            int r4 = r2 - r3
            long r4 = (long) r4     // Catch: java.lang.Throwable -> L72
            int r4 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r4 < 0) goto L2a
            long r0 = (long) r3     // Catch: java.lang.Throwable -> L72
            long r0 = r0 + r9
            int r0 = (int) r0     // Catch: java.lang.Throwable -> L72
            r8.pos = r0     // Catch: java.lang.Throwable -> L72
            monitor-exit(r8)
            return r9
        L2a:
            long r4 = (long) r2
            long r6 = (long) r3
            long r4 = r4 - r6
            r8.pos = r2     // Catch: java.lang.Throwable -> L72
            int r2 = r8.markpos     // Catch: java.lang.Throwable -> L72
            r3 = -1
            if (r2 == r3) goto L60
            int r2 = r8.marklimit     // Catch: java.lang.Throwable -> L72
            long r6 = (long) r2     // Catch: java.lang.Throwable -> L72
            int r2 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r2 > 0) goto L60
            int r0 = r8.fillbuf(r1, r0)     // Catch: java.lang.Throwable -> L72
            if (r0 != r3) goto L43
            monitor-exit(r8)
            return r4
        L43:
            int r0 = r8.count     // Catch: java.lang.Throwable -> L72
            int r1 = r8.pos     // Catch: java.lang.Throwable -> L72
            int r2 = r0 - r1
            long r2 = (long) r2     // Catch: java.lang.Throwable -> L72
            long r6 = r9 - r4
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 < 0) goto L58
            long r0 = (long) r1     // Catch: java.lang.Throwable -> L72
            long r0 = r0 + r9
            long r0 = r0 - r4
            int r0 = (int) r0     // Catch: java.lang.Throwable -> L72
            r8.pos = r0     // Catch: java.lang.Throwable -> L72
            monitor-exit(r8)
            return r9
        L58:
            long r9 = (long) r0
            long r4 = r4 + r9
            long r9 = (long) r1
            long r4 = r4 - r9
            r8.pos = r0     // Catch: java.lang.Throwable -> L72
            monitor-exit(r8)
            return r4
        L60:
            long r9 = r9 - r4
            long r9 = r1.skip(r9)     // Catch: java.lang.Throwable -> L72
            long r4 = r4 + r9
            monitor-exit(r8)
            return r4
        L68:
            java.io.IOException r9 = streamClosed()     // Catch: java.lang.Throwable -> L72
            throw r9     // Catch: java.lang.Throwable -> L72
        L6d:
            java.io.IOException r9 = streamClosed()     // Catch: java.lang.Throwable -> L72
            throw r9     // Catch: java.lang.Throwable -> L72
        L72:
            r9 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L72
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream.skip(long):long");
    }

    static class InvalidMarkException extends IOException {
        private static final long serialVersionUID = -4338378848813561757L;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        InvalidMarkException(java.lang.String r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream.InvalidMarkException.<init>(java.lang.String):void");
        }
    }
}
