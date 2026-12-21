package okhttp3.internal.http2;

/* JADX INFO: loaded from: classes2.dex */
class Huffman {
    private static final int[] CODES;
    private static final byte[] CODE_LENGTHS;
    private static final Huffman INSTANCE;
    private final Node root;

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
            Method dump skipped, instruction units count: 678
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Huffman.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static okhttp3.internal.http2.Huffman get() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.internal.http2.Huffman r0 = okhttp3.internal.http2.Huffman.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Huffman.get():okhttp3.internal.http2.Huffman");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private Huffman() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            okhttp3.internal.http2.Huffman$Node r0 = new okhttp3.internal.http2.Huffman$Node
            r0.<init>()
            r1.root = r0
            r1.buildTree()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Huffman.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void encode(okio.ByteString r8, okio.BufferedSink r9) throws java.io.IOException {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r2 = 0
            r3 = r2
        L9:
            int r4 = r8.size()
            r5 = 255(0xff, float:3.57E-43)
            if (r2 >= r4) goto L32
            byte r4 = r8.getByte(r2)
            r4 = r4 & r5
            int[] r5 = okhttp3.internal.http2.Huffman.CODES
            r5 = r5[r4]
            byte[] r6 = okhttp3.internal.http2.Huffman.CODE_LENGTHS
            r4 = r6[r4]
            long r0 = r0 << r4
            long r5 = (long) r5
            long r0 = r0 | r5
            int r3 = r3 + r4
        L22:
            r4 = 8
            if (r3 < r4) goto L2f
            int r3 = r3 + (-8)
            long r4 = r0 >> r3
            int r4 = (int) r4
            r9.writeByte(r4)
            goto L22
        L2f:
            int r2 = r2 + 1
            goto L9
        L32:
            if (r3 <= 0) goto L3f
            int r8 = 8 - r3
            long r0 = r0 << r8
            int r8 = r5 >>> r3
            long r2 = (long) r8
            long r0 = r0 | r2
            int r8 = (int) r0
            r9.writeByte(r8)
        L3f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Huffman.encode(okio.ByteString, okio.BufferedSink):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int encodedLength(okio.ByteString r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r2 = 0
        L8:
            int r3 = r6.size()
            if (r2 >= r3) goto L1d
            byte r3 = r6.getByte(r2)
            r3 = r3 & 255(0xff, float:3.57E-43)
            byte[] r4 = okhttp3.internal.http2.Huffman.CODE_LENGTHS
            r3 = r4[r3]
            long r3 = (long) r3
            long r0 = r0 + r3
            int r2 = r2 + 1
            goto L8
        L1d:
            r2 = 7
            long r0 = r0 + r2
            r6 = 3
            long r0 = r0 >> r6
            int r6 = (int) r0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Huffman.encodedLength(okio.ByteString):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    byte[] decode(byte[] r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>()
            okhttp3.internal.http2.Huffman$Node r1 = r6.root
            r2 = 0
            r3 = r2
            r4 = r3
        Lf:
            int r5 = r7.length
            if (r2 >= r5) goto L3e
            r5 = r7[r2]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r3 = r3 << 8
            r3 = r3 | r5
            int r4 = r4 + 8
        L1b:
            r5 = 8
            if (r4 < r5) goto L3b
            int r5 = r4 + (-8)
            int r5 = r3 >>> r5
            r5 = r5 & 255(0xff, float:3.57E-43)
            okhttp3.internal.http2.Huffman$Node[] r1 = r1.children
            r1 = r1[r5]
            okhttp3.internal.http2.Huffman$Node[] r5 = r1.children
            if (r5 != 0) goto L38
            int r5 = r1.symbol
            r0.write(r5)
            int r1 = r1.terminalBits
            int r4 = r4 - r1
            okhttp3.internal.http2.Huffman$Node r1 = r6.root
            goto L1b
        L38:
            int r4 = r4 + (-8)
            goto L1b
        L3b:
            int r2 = r2 + 1
            goto Lf
        L3e:
            if (r4 <= 0) goto L5e
            int r7 = 8 - r4
            int r7 = r3 << r7
            r7 = r7 & 255(0xff, float:3.57E-43)
            okhttp3.internal.http2.Huffman$Node[] r1 = r1.children
            r7 = r1[r7]
            okhttp3.internal.http2.Huffman$Node[] r1 = r7.children
            if (r1 != 0) goto L5e
            int r1 = r7.terminalBits
            if (r1 <= r4) goto L53
            goto L5e
        L53:
            int r1 = r7.symbol
            r0.write(r1)
            int r7 = r7.terminalBits
            int r4 = r4 - r7
            okhttp3.internal.http2.Huffman$Node r1 = r6.root
            goto L3e
        L5e:
            byte[] r7 = r0.toByteArray()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Huffman.decode(byte[]):byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void buildTree() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            byte[] r1 = okhttp3.internal.http2.Huffman.CODE_LENGTHS
            int r2 = r1.length
            if (r0 >= r2) goto L17
            int[] r2 = okhttp3.internal.http2.Huffman.CODES
            r2 = r2[r0]
            r1 = r1[r0]
            r3.addCode(r0, r2, r1)
            int r0 = r0 + 1
            goto L6
        L17:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Huffman.buildTree():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void addCode(int r5, int r6, byte r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.internal.http2.Huffman$Node r0 = new okhttp3.internal.http2.Huffman$Node
            r0.<init>(r5, r7)
            okhttp3.internal.http2.Huffman$Node r5 = r4.root
        Lc:
            r1 = 8
            if (r7 <= r1) goto L37
            int r7 = r7 + (-8)
            byte r7 = (byte) r7
            int r1 = r6 >>> r7
            r1 = r1 & 255(0xff, float:3.57E-43)
            okhttp3.internal.http2.Huffman$Node[] r2 = r5.children
            if (r2 == 0) goto L2f
            okhttp3.internal.http2.Huffman$Node[] r2 = r5.children
            r2 = r2[r1]
            if (r2 != 0) goto L2a
            okhttp3.internal.http2.Huffman$Node[] r2 = r5.children
            okhttp3.internal.http2.Huffman$Node r3 = new okhttp3.internal.http2.Huffman$Node
            r3.<init>()
            r2[r1] = r3
        L2a:
            okhttp3.internal.http2.Huffman$Node[] r5 = r5.children
            r5 = r5[r1]
            goto Lc
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "invalid dictionary: prefix not unique"
            r5.<init>(r6)
            throw r5
        L37:
            int r1 = r1 - r7
            int r6 = r6 << r1
            r6 = r6 & 255(0xff, float:3.57E-43)
            r7 = 1
            int r7 = r7 << r1
            r1 = r6
        L3e:
            int r2 = r6 + r7
            if (r1 >= r2) goto L49
            okhttp3.internal.http2.Huffman$Node[] r2 = r5.children
            r2[r1] = r0
            int r1 = r1 + 1
            goto L3e
        L49:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Huffman.addCode(int, int, byte):void");
    }

    private static final class Node {
        final Node[] children;
        final int symbol;
        final int terminalBits;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Node() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r0 = 256(0x100, float:3.59E-43)
                okhttp3.internal.http2.Huffman$Node[] r0 = new okhttp3.internal.http2.Huffman.Node[r0]
                r1.children = r0
                r0 = 0
                r1.symbol = r0
                r1.terminalBits = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Huffman.Node.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Node(int r2, int r3) {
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
                r1.children = r0
                r1.symbol = r2
                r2 = r3 & 7
                if (r2 != 0) goto L13
                r2 = 8
            L13:
                r1.terminalBits = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Huffman.Node.<init>(int, int):void");
        }
    }
}
