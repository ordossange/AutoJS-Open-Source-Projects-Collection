package com.bumptech.glide.disklrucache;

import java.io.Closeable;
import java.io.InputStream;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
class StrictLineReader implements Closeable {
    private static final byte CR = 13;
    private static final byte LF = 10;
    private byte[] buf;
    private final Charset charset;
    private int end;
    private final InputStream in;
    private int pos;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.nio.charset.Charset access$000(com.bumptech.glide.disklrucache.StrictLineReader r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.nio.charset.Charset r1 = r1.charset
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.disklrucache.StrictLineReader.access$000(com.bumptech.glide.disklrucache.StrictLineReader):java.nio.charset.Charset");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public StrictLineReader(java.io.InputStream r2, java.nio.charset.Charset r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 8192(0x2000, float:1.148E-41)
            r1.<init>(r2, r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.disklrucache.StrictLineReader.<init>(java.io.InputStream, java.nio.charset.Charset):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public StrictLineReader(java.io.InputStream r2, int r3, java.nio.charset.Charset r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            if (r2 == 0) goto L2f
            if (r4 == 0) goto L2f
            if (r3 < 0) goto L27
            java.nio.charset.Charset r0 = com.bumptech.glide.disklrucache.Util.US_ASCII
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L1f
            r1.in = r2
            r1.charset = r4
            byte[] r2 = new byte[r3]
            r1.buf = r2
            return
        L1f:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Unsupported encoding"
            r2.<init>(r3)
            throw r2
        L27:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "capacity <= 0"
            r2.<init>(r3)
            throw r2
        L2f:
            r2 = 0
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.disklrucache.StrictLineReader.<init>(java.io.InputStream, int, java.nio.charset.Charset):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.InputStream r0 = r2.in
            monitor-enter(r0)
            byte[] r1 = r2.buf     // Catch: java.lang.Throwable -> L16
            if (r1 == 0) goto L14
            r1 = 0
            r2.buf = r1     // Catch: java.lang.Throwable -> L16
            java.io.InputStream r1 = r2.in     // Catch: java.lang.Throwable -> L16
            r1.close()     // Catch: java.lang.Throwable -> L16
        L14:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            return
        L16:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.disklrucache.StrictLineReader.close():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String readLine() throws java.io.IOException {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.InputStream r0 = r7.in
            monitor-enter(r0)
            byte[] r1 = r7.buf     // Catch: java.lang.Throwable -> L90
            if (r1 == 0) goto L88
            int r1 = r7.pos     // Catch: java.lang.Throwable -> L90
            int r2 = r7.end     // Catch: java.lang.Throwable -> L90
            if (r1 < r2) goto L15
            r7.fillBuf()     // Catch: java.lang.Throwable -> L90
        L15:
            int r1 = r7.pos     // Catch: java.lang.Throwable -> L90
        L17:
            int r2 = r7.end     // Catch: java.lang.Throwable -> L90
            r3 = 10
            if (r1 == r2) goto L4a
            byte[] r2 = r7.buf     // Catch: java.lang.Throwable -> L90
            r4 = r2[r1]     // Catch: java.lang.Throwable -> L90
            if (r4 != r3) goto L47
            int r3 = r7.pos     // Catch: java.lang.Throwable -> L90
            if (r1 == r3) goto L30
            int r3 = r1 + (-1)
            r2 = r2[r3]     // Catch: java.lang.Throwable -> L90
            r4 = 13
            if (r2 != r4) goto L30
            goto L31
        L30:
            r3 = r1
        L31:
            java.lang.String r2 = new java.lang.String     // Catch: java.lang.Throwable -> L90
            byte[] r4 = r7.buf     // Catch: java.lang.Throwable -> L90
            int r5 = r7.pos     // Catch: java.lang.Throwable -> L90
            int r3 = r3 - r5
            java.nio.charset.Charset r6 = r7.charset     // Catch: java.lang.Throwable -> L90
            java.lang.String r6 = r6.name()     // Catch: java.lang.Throwable -> L90
            r2.<init>(r4, r5, r3, r6)     // Catch: java.lang.Throwable -> L90
            int r1 = r1 + 1
            r7.pos = r1     // Catch: java.lang.Throwable -> L90
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L90
            return r2
        L47:
            int r1 = r1 + 1
            goto L17
        L4a:
            com.bumptech.glide.disklrucache.StrictLineReader$1 r1 = new com.bumptech.glide.disklrucache.StrictLineReader$1     // Catch: java.lang.Throwable -> L90
            int r2 = r7.end     // Catch: java.lang.Throwable -> L90
            int r4 = r7.pos     // Catch: java.lang.Throwable -> L90
            int r2 = r2 - r4
            int r2 = r2 + 80
            r1.<init>(r7, r2)     // Catch: java.lang.Throwable -> L90
        L56:
            byte[] r2 = r7.buf     // Catch: java.lang.Throwable -> L90
            int r4 = r7.pos     // Catch: java.lang.Throwable -> L90
            int r5 = r7.end     // Catch: java.lang.Throwable -> L90
            int r5 = r5 - r4
            r1.write(r2, r4, r5)     // Catch: java.lang.Throwable -> L90
            r2 = -1
            r7.end = r2     // Catch: java.lang.Throwable -> L90
            r7.fillBuf()     // Catch: java.lang.Throwable -> L90
            int r2 = r7.pos     // Catch: java.lang.Throwable -> L90
        L68:
            int r4 = r7.end     // Catch: java.lang.Throwable -> L90
            if (r2 == r4) goto L56
            byte[] r4 = r7.buf     // Catch: java.lang.Throwable -> L90
            r5 = r4[r2]     // Catch: java.lang.Throwable -> L90
            if (r5 != r3) goto L85
            int r3 = r7.pos     // Catch: java.lang.Throwable -> L90
            if (r2 == r3) goto L7b
            int r5 = r2 - r3
            r1.write(r4, r3, r5)     // Catch: java.lang.Throwable -> L90
        L7b:
            int r2 = r2 + 1
            r7.pos = r2     // Catch: java.lang.Throwable -> L90
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L90
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L90
            return r1
        L85:
            int r2 = r2 + 1
            goto L68
        L88:
            java.io.IOException r1 = new java.io.IOException     // Catch: java.lang.Throwable -> L90
            java.lang.String r2 = "LineReader is closed"
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L90
            throw r1     // Catch: java.lang.Throwable -> L90
        L90:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L90
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.disklrucache.StrictLineReader.readLine():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean hasUnterminatedLine() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.end
            r1 = -1
            if (r0 != r1) goto Lc
            r0 = 1
            goto Ld
        Lc:
            r0 = 0
        Ld:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.disklrucache.StrictLineReader.hasUnterminatedLine():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void fillBuf() throws java.io.IOException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.InputStream r0 = r4.in
            byte[] r1 = r4.buf
            int r2 = r1.length
            r3 = 0
            int r0 = r0.read(r1, r3, r2)
            r1 = -1
            if (r0 == r1) goto L17
            r4.pos = r3
            r4.end = r0
            return
        L17:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.disklrucache.StrictLineReader.fillBuf():void");
    }
}
