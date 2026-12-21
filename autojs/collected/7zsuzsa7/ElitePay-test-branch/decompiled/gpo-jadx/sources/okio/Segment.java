package okio;

/* JADX INFO: loaded from: classes2.dex */
final class Segment {
    static final int SHARE_MINIMUM = 1024;
    static final int SIZE = 8192;
    final byte[] data;
    int limit;
    Segment next;
    boolean owner;
    int pos;
    Segment prev;
    boolean shared;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    Segment() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = 8192(0x2000, float:1.148E-41)
            byte[] r0 = new byte[r0]
            r1.data = r0
            r0 = 1
            r1.owner = r0
            r0 = 0
            r1.shared = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Segment.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    Segment(okio.Segment r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[] r0 = r4.data
            int r1 = r4.pos
            int r2 = r4.limit
            r3.<init>(r0, r1, r2)
            r0 = 1
            r4.shared = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Segment.<init>(okio.Segment):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    Segment(byte[] r2, int r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.data = r2
            r1.pos = r3
            r1.limit = r4
            r2 = 0
            r1.owner = r2
            r2 = 1
            r1.shared = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Segment.<init>(byte[], int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public okio.Segment pop() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okio.Segment r0 = r4.next
            r1 = 0
            if (r0 == r4) goto Lc
            r2 = r0
            goto Ld
        Lc:
            r2 = r1
        Ld:
            okio.Segment r3 = r4.prev
            r3.next = r0
            okio.Segment r0 = r4.next
            r0.prev = r3
            r4.next = r1
            r4.prev = r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Segment.pop():okio.Segment");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public okio.Segment push(okio.Segment r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.prev = r1
            okio.Segment r0 = r1.next
            r2.next = r0
            okio.Segment r0 = r1.next
            r0.prev = r2
            r1.next = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Segment.push(okio.Segment):okio.Segment");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public okio.Segment split(int r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r6 <= 0) goto L36
            int r0 = r5.limit
            int r1 = r5.pos
            int r0 = r0 - r1
            if (r6 > r0) goto L36
            r0 = 1024(0x400, float:1.435E-42)
            if (r6 < r0) goto L18
            okio.Segment r0 = new okio.Segment
            r0.<init>(r5)
            goto L26
        L18:
            okio.Segment r0 = okio.SegmentPool.take()
            byte[] r1 = r5.data
            int r2 = r5.pos
            byte[] r3 = r0.data
            r4 = 0
            java.lang.System.arraycopy(r1, r2, r3, r4, r6)
        L26:
            int r1 = r0.pos
            int r1 = r1 + r6
            r0.limit = r1
            int r1 = r5.pos
            int r1 = r1 + r6
            r5.pos = r1
            okio.Segment r6 = r5.prev
            r6.push(r0)
            return r0
        L36:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Segment.split(int):okio.Segment");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void compact() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okio.Segment r0 = r4.prev
            if (r0 == r4) goto L2d
            boolean r1 = r0.owner
            if (r1 != 0) goto Le
            return
        Le:
            int r1 = r4.limit
            int r2 = r4.pos
            int r1 = r1 - r2
            int r2 = r0.limit
            int r2 = 8192 - r2
            boolean r3 = r0.shared
            if (r3 == 0) goto L1d
            r3 = 0
            goto L1f
        L1d:
            int r3 = r0.pos
        L1f:
            int r2 = r2 + r3
            if (r1 <= r2) goto L23
            return
        L23:
            r4.writeTo(r0, r1)
            r4.pop()
            okio.SegmentPool.recycle(r4)
            return
        L2d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Segment.compact():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void writeTo(okio.Segment r5, int r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r5.owner
            if (r0 == 0) goto L4f
            int r0 = r5.limit
            int r1 = r0 + r6
            r2 = 8192(0x2000, float:1.148E-41)
            if (r1 <= r2) goto L39
            boolean r1 = r5.shared
            if (r1 != 0) goto L33
            int r1 = r0 + r6
            int r3 = r5.pos
            int r1 = r1 - r3
            if (r1 > r2) goto L2d
            byte[] r1 = r5.data
            int r0 = r0 - r3
            r2 = 0
            java.lang.System.arraycopy(r1, r3, r1, r2, r0)
            int r0 = r5.limit
            int r1 = r5.pos
            int r0 = r0 - r1
            r5.limit = r0
            r5.pos = r2
            goto L39
        L2d:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            r5.<init>()
            throw r5
        L33:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            r5.<init>()
            throw r5
        L39:
            byte[] r0 = r4.data
            int r1 = r4.pos
            byte[] r2 = r5.data
            int r3 = r5.limit
            java.lang.System.arraycopy(r0, r1, r2, r3, r6)
            int r0 = r5.limit
            int r0 = r0 + r6
            r5.limit = r0
            int r5 = r4.pos
            int r5 = r5 + r6
            r4.pos = r5
            return
        L4f:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Segment.writeTo(okio.Segment, int):void");
    }
}
