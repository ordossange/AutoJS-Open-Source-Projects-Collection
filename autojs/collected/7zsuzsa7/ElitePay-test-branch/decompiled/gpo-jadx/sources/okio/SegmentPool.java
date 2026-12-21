package okio;

/* JADX INFO: loaded from: classes2.dex */
final class SegmentPool {
    static final long MAX_SIZE = 65536;
    static long byteCount;
    static Segment next;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private SegmentPool() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.SegmentPool.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static okio.Segment take() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<okio.SegmentPool> r0 = okio.SegmentPool.class
            monitor-enter(r0)
            okio.Segment r1 = okio.SegmentPool.next     // Catch: java.lang.Throwable -> L23
            if (r1 == 0) goto L1c
            okio.Segment r2 = r1.next     // Catch: java.lang.Throwable -> L23
            okio.SegmentPool.next = r2     // Catch: java.lang.Throwable -> L23
            r2 = 0
            r1.next = r2     // Catch: java.lang.Throwable -> L23
            long r2 = okio.SegmentPool.byteCount     // Catch: java.lang.Throwable -> L23
            r4 = 8192(0x2000, double:4.0474E-320)
            long r2 = r2 - r4
            okio.SegmentPool.byteCount = r2     // Catch: java.lang.Throwable -> L23
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L23
            return r1
        L1c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L23
            okio.Segment r0 = new okio.Segment
            r0.<init>()
            return r0
        L23:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L23
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.SegmentPool.take():okio.Segment");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void recycle(okio.Segment r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okio.Segment r0 = r9.next
            if (r0 != 0) goto L37
            okio.Segment r0 = r9.prev
            if (r0 != 0) goto L37
            boolean r0 = r9.shared
            if (r0 == 0) goto L12
            return
        L12:
            java.lang.Class<okio.SegmentPool> r0 = okio.SegmentPool.class
            monitor-enter(r0)
            long r1 = okio.SegmentPool.byteCount     // Catch: java.lang.Throwable -> L34
            r3 = 8192(0x2000, double:4.0474E-320)
            long r5 = r1 + r3
            r7 = 65536(0x10000, double:3.2379E-319)
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 <= 0) goto L24
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L34
            return
        L24:
            long r1 = r1 + r3
            okio.SegmentPool.byteCount = r1     // Catch: java.lang.Throwable -> L34
            okio.Segment r1 = okio.SegmentPool.next     // Catch: java.lang.Throwable -> L34
            r9.next = r1     // Catch: java.lang.Throwable -> L34
            r1 = 0
            r9.limit = r1     // Catch: java.lang.Throwable -> L34
            r9.pos = r1     // Catch: java.lang.Throwable -> L34
            okio.SegmentPool.next = r9     // Catch: java.lang.Throwable -> L34
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L34
            return
        L34:
            r9 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L34
            throw r9
        L37:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.SegmentPool.recycle(okio.Segment):void");
    }
}
