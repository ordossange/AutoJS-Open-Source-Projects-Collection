package okhttp3.internal.cache2;

import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes2.dex */
final class FileOperator {
    private static final int BUFFER_SIZE = 8192;
    private final byte[] byteArray;
    private final ByteBuffer byteBuffer;
    private final FileChannel fileChannel;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public FileOperator(java.nio.channels.FileChannel r2) {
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
            r1.byteArray = r0
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r0)
            r1.byteBuffer = r0
            r1.fileChannel = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache2.FileOperator.<init>(java.nio.channels.FileChannel):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void write(long r6, okio.Buffer r8, long r9) throws java.io.IOException {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            int r2 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r2 < 0) goto L4b
            long r2 = r8.size()
            int r2 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r2 > 0) goto L4b
        L13:
            int r2 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r2 <= 0) goto L4a
            r2 = 8192(0x2000, double:4.0474E-320)
            long r2 = java.lang.Math.min(r2, r9)     // Catch: java.lang.Throwable -> L43
            int r2 = (int) r2     // Catch: java.lang.Throwable -> L43
            byte[] r3 = r5.byteArray     // Catch: java.lang.Throwable -> L43
            r4 = 0
            r8.read(r3, r4, r2)     // Catch: java.lang.Throwable -> L43
            java.nio.ByteBuffer r3 = r5.byteBuffer     // Catch: java.lang.Throwable -> L43
            r3.limit(r2)     // Catch: java.lang.Throwable -> L43
        L29:
            java.nio.channels.FileChannel r3 = r5.fileChannel     // Catch: java.lang.Throwable -> L43
            java.nio.ByteBuffer r4 = r5.byteBuffer     // Catch: java.lang.Throwable -> L43
            int r3 = r3.write(r4, r6)     // Catch: java.lang.Throwable -> L43
            long r3 = (long) r3     // Catch: java.lang.Throwable -> L43
            long r6 = r6 + r3
            java.nio.ByteBuffer r3 = r5.byteBuffer     // Catch: java.lang.Throwable -> L43
            boolean r3 = r3.hasRemaining()     // Catch: java.lang.Throwable -> L43
            if (r3 != 0) goto L29
            long r2 = (long) r2
            long r9 = r9 - r2
            java.nio.ByteBuffer r2 = r5.byteBuffer
            r2.clear()
            goto L13
        L43:
            r6 = move-exception
            java.nio.ByteBuffer r7 = r5.byteBuffer
            r7.clear()
            throw r6
        L4a:
            return
        L4b:
            java.lang.IndexOutOfBoundsException r6 = new java.lang.IndexOutOfBoundsException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache2.FileOperator.write(long, okio.Buffer, long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void read(long r6, okio.Buffer r8, long r9) throws java.io.IOException {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            int r2 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r2 < 0) goto L49
        Lb:
            int r2 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r2 <= 0) goto L48
            java.nio.ByteBuffer r2 = r5.byteBuffer     // Catch: java.lang.Throwable -> L41
            r3 = 8192(0x2000, double:4.0474E-320)
            long r3 = java.lang.Math.min(r3, r9)     // Catch: java.lang.Throwable -> L41
            int r3 = (int) r3     // Catch: java.lang.Throwable -> L41
            r2.limit(r3)     // Catch: java.lang.Throwable -> L41
            java.nio.channels.FileChannel r2 = r5.fileChannel     // Catch: java.lang.Throwable -> L41
            java.nio.ByteBuffer r3 = r5.byteBuffer     // Catch: java.lang.Throwable -> L41
            int r2 = r2.read(r3, r6)     // Catch: java.lang.Throwable -> L41
            r3 = -1
            if (r2 == r3) goto L3b
            java.nio.ByteBuffer r2 = r5.byteBuffer     // Catch: java.lang.Throwable -> L41
            int r2 = r2.position()     // Catch: java.lang.Throwable -> L41
            byte[] r3 = r5.byteArray     // Catch: java.lang.Throwable -> L41
            r4 = 0
            r8.write(r3, r4, r2)     // Catch: java.lang.Throwable -> L41
            long r2 = (long) r2
            long r6 = r6 + r2
            long r9 = r9 - r2
            java.nio.ByteBuffer r2 = r5.byteBuffer
            r2.clear()
            goto Lb
        L3b:
            java.io.EOFException r6 = new java.io.EOFException     // Catch: java.lang.Throwable -> L41
            r6.<init>()     // Catch: java.lang.Throwable -> L41
            throw r6     // Catch: java.lang.Throwable -> L41
        L41:
            r6 = move-exception
            java.nio.ByteBuffer r7 = r5.byteBuffer
            r7.clear()
            throw r6
        L48:
            return
        L49:
            java.lang.IndexOutOfBoundsException r6 = new java.lang.IndexOutOfBoundsException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache2.FileOperator.read(long, okio.Buffer, long):void");
    }
}
