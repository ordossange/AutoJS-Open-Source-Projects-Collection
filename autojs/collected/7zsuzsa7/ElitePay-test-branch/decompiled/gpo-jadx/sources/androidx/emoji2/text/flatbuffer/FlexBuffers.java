package androidx.emoji2.text.flatbuffer;

/* JADX INFO: loaded from: classes.dex */
public class FlexBuffers {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final ReadBuf EMPTY_BB;
    public static final int FBT_BLOB = 25;
    public static final int FBT_BOOL = 26;
    public static final int FBT_FLOAT = 3;
    public static final int FBT_INDIRECT_FLOAT = 8;
    public static final int FBT_INDIRECT_INT = 6;
    public static final int FBT_INDIRECT_UINT = 7;
    public static final int FBT_INT = 1;
    public static final int FBT_KEY = 4;
    public static final int FBT_MAP = 9;
    public static final int FBT_NULL = 0;
    public static final int FBT_STRING = 5;
    public static final int FBT_UINT = 2;
    public static final int FBT_VECTOR = 10;
    public static final int FBT_VECTOR_BOOL = 36;
    public static final int FBT_VECTOR_FLOAT = 13;
    public static final int FBT_VECTOR_FLOAT2 = 18;
    public static final int FBT_VECTOR_FLOAT3 = 21;
    public static final int FBT_VECTOR_FLOAT4 = 24;
    public static final int FBT_VECTOR_INT = 11;
    public static final int FBT_VECTOR_INT2 = 16;
    public static final int FBT_VECTOR_INT3 = 19;
    public static final int FBT_VECTOR_INT4 = 22;
    public static final int FBT_VECTOR_KEY = 14;
    public static final int FBT_VECTOR_STRING_DEPRECATED = 15;
    public static final int FBT_VECTOR_UINT = 12;
    public static final int FBT_VECTOR_UINT2 = 17;
    public static final int FBT_VECTOR_UINT3 = 20;
    public static final int FBT_VECTOR_UINT4 = 23;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static boolean isTypeInline(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 3
            if (r1 <= r0) goto Lf
            r0 = 26
            if (r1 != r0) goto Ld
            goto Lf
        Ld:
            r1 = 0
            goto L10
        Lf:
            r1 = 1
        L10:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.isTypeInline(int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static boolean isTypedVector(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 11
            if (r1 < r0) goto Ld
            r0 = 15
            if (r1 <= r0) goto L11
        Ld:
            r0 = 36
            if (r1 != r0) goto L13
        L11:
            r1 = 1
            goto L14
        L13:
            r1 = 0
        L14:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.isTypedVector(int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static boolean isTypedVectorElementType(int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r2 < r0) goto Lb
            r1 = 4
            if (r2 <= r1) goto L11
        Lb:
            r1 = 26
            if (r2 != r1) goto L10
            goto L11
        L10:
            r0 = 0
        L11:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.isTypedVectorElementType(int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int toTypedVector(int r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto L1b
            r0 = 2
            if (r2 == r0) goto L18
            r0 = 3
            if (r2 == r0) goto L15
            r0 = 4
            if (r2 == r0) goto L12
            r1 = 0
            return r1
        L12:
            int r1 = r1 + 21
            return r1
        L15:
            int r1 = r1 + 18
            return r1
        L18:
            int r1 = r1 + 15
            return r1
        L1b:
            int r1 = r1 + 10
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.toTypedVector(int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int toTypedVectorElementType(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = r1 + (-10)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.toTypedVectorElementType(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public FlexBuffers() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ androidx.emoji2.text.flatbuffer.ReadBuf access$000() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.emoji2.text.flatbuffer.ReadBuf r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.EMPTY_BB
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.access$000():androidx.emoji2.text.flatbuffer.ReadBuf");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ int access$100(androidx.emoji2.text.flatbuffer.ReadBuf r1, int r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = readInt(r1, r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.access$100(androidx.emoji2.text.flatbuffer.ReadBuf, int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ int access$200(androidx.emoji2.text.flatbuffer.ReadBuf r1, int r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = indirect(r1, r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(androidx.emoji2.text.flatbuffer.ReadBuf, int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ long access$300(androidx.emoji2.text.flatbuffer.ReadBuf r1, int r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r1 = readUInt(r1, r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.access$300(androidx.emoji2.text.flatbuffer.ReadBuf, int, int):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ double access$400(androidx.emoji2.text.flatbuffer.ReadBuf r1, int r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            double r1 = readDouble(r1, r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.access$400(androidx.emoji2.text.flatbuffer.ReadBuf, int, int):double");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ long access$500(androidx.emoji2.text.flatbuffer.ReadBuf r1, int r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r1 = readLong(r1, r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.access$500(androidx.emoji2.text.flatbuffer.ReadBuf, int, int):long");
    }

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
            androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf r0 = new androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf
            r1 = 1
            byte[] r2 = new byte[r1]
            r3 = 0
            r2[r3] = r3
            r0.<init>(r2, r1)
            androidx.emoji2.text.flatbuffer.FlexBuffers.EMPTY_BB = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int indirect(androidx.emoji2.text.flatbuffer.ReadBuf r2, int r3, int r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = (long) r3
            long r2 = readUInt(r2, r3, r4)
            long r0 = r0 - r2
            int r2 = (int) r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.indirect(androidx.emoji2.text.flatbuffer.ReadBuf, int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static long readUInt(androidx.emoji2.text.flatbuffer.ReadBuf r1, int r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r3 == r0) goto L2d
            r0 = 2
            if (r3 == r0) goto L23
            r0 = 4
            if (r3 == r0) goto L1a
            r0 = 8
            if (r3 == r0) goto L15
            r1 = -1
            return r1
        L15:
            long r1 = r1.getLong(r2)
            return r1
        L1a:
            int r1 = r1.getInt(r2)
            long r1 = androidx.emoji2.text.flatbuffer.FlexBuffers.Unsigned.intToUnsignedLong(r1)
            return r1
        L23:
            short r1 = r1.getShort(r2)
            int r1 = androidx.emoji2.text.flatbuffer.FlexBuffers.Unsigned.shortToUnsignedInt(r1)
            long r1 = (long) r1
            return r1
        L2d:
            byte r1 = r1.get(r2)
            int r1 = androidx.emoji2.text.flatbuffer.FlexBuffers.Unsigned.byteToUnsignedInt(r1)
            long r1 = (long) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.readUInt(androidx.emoji2.text.flatbuffer.ReadBuf, int, int):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int readInt(androidx.emoji2.text.flatbuffer.ReadBuf r1, int r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r1 = readLong(r1, r2, r3)
            int r1 = (int) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.readInt(androidx.emoji2.text.flatbuffer.ReadBuf, int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static long readLong(androidx.emoji2.text.flatbuffer.ReadBuf r1, int r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r3 == r0) goto L25
            r0 = 2
            if (r3 == r0) goto L20
            r0 = 4
            if (r3 == r0) goto L1a
            r0 = 8
            if (r3 == r0) goto L15
            r1 = -1
            return r1
        L15:
            long r1 = r1.getLong(r2)
            return r1
        L1a:
            int r1 = r1.getInt(r2)
        L1e:
            long r1 = (long) r1
            return r1
        L20:
            short r1 = r1.getShort(r2)
            goto L1e
        L25:
            byte r1 = r1.get(r2)
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.readLong(androidx.emoji2.text.flatbuffer.ReadBuf, int, int):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static double readDouble(androidx.emoji2.text.flatbuffer.ReadBuf r1, int r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 4
            if (r3 == r0) goto L14
            r0 = 8
            if (r3 == r0) goto Lf
            r1 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            return r1
        Lf:
            double r1 = r1.getDouble(r2)
            return r1
        L14:
            float r1 = r1.getFloat(r2)
            double r1 = (double) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.readDouble(androidx.emoji2.text.flatbuffer.ReadBuf, int, int):double");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @java.lang.Deprecated
    public static androidx.emoji2.text.flatbuffer.FlexBuffers.Reference getRoot(java.nio.ByteBuffer r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.hasArray()
            if (r0 == 0) goto L19
            androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf r0 = new androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf
            byte[] r1 = r2.array()
            int r2 = r2.limit()
            r0.<init>(r1, r2)
            goto L1e
        L19:
            androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf r0 = new androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf
            r0.<init>(r2)
        L1e:
            androidx.emoji2.text.flatbuffer.FlexBuffers$Reference r2 = getRoot(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.getRoot(java.nio.ByteBuffer):androidx.emoji2.text.flatbuffer.FlexBuffers$Reference");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.emoji2.text.flatbuffer.FlexBuffers.Reference getRoot(androidx.emoji2.text.flatbuffer.ReadBuf r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.limit()
            int r1 = r0 + (-1)
            byte r1 = r4.get(r1)
            int r0 = r0 + (-2)
            byte r2 = r4.get(r0)
            int r2 = androidx.emoji2.text.flatbuffer.FlexBuffers.Unsigned.byteToUnsignedInt(r2)
            int r0 = r0 - r1
            androidx.emoji2.text.flatbuffer.FlexBuffers$Reference r3 = new androidx.emoji2.text.flatbuffer.FlexBuffers$Reference
            r3.<init>(r4, r0, r1, r2)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.getRoot(androidx.emoji2.text.flatbuffer.ReadBuf):androidx.emoji2.text.flatbuffer.FlexBuffers$Reference");
    }

    public static class Reference {
        private static final Reference NULL_REFERENCE;
        private ReadBuf bb;
        private int byteWidth;
        private int end;
        private int parentWidth;
        private int type;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ androidx.emoji2.text.flatbuffer.FlexBuffers.Reference access$600() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.emoji2.text.flatbuffer.FlexBuffers$Reference r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.NULL_REFERENCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.access$600():androidx.emoji2.text.flatbuffer.FlexBuffers$Reference");
        }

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
                androidx.emoji2.text.flatbuffer.FlexBuffers$Reference r0 = new androidx.emoji2.text.flatbuffer.FlexBuffers$Reference
                androidx.emoji2.text.flatbuffer.ReadBuf r1 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$000()
                r2 = 0
                r3 = 1
                r0.<init>(r1, r2, r3, r2)
                androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.NULL_REFERENCE = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Reference(androidx.emoji2.text.flatbuffer.ReadBuf r9, int r10, int r11, int r12) {
            /*
                r8 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = r12 & 3
                r1 = 1
                int r6 = r1 << r0
                int r7 = r12 >> 2
                r2 = r8
                r3 = r9
                r4 = r10
                r5 = r11
                r2.<init>(r3, r4, r5, r6, r7)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.<init>(androidx.emoji2.text.flatbuffer.ReadBuf, int, int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Reference(androidx.emoji2.text.flatbuffer.ReadBuf r2, int r3, int r4, int r5, int r6) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.bb = r2
                r1.end = r3
                r1.parentWidth = r4
                r1.byteWidth = r5
                r1.type = r6
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.<init>(androidx.emoji2.text.flatbuffer.ReadBuf, int, int, int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int getType() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.type
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.getType():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean isNull() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.type
                if (r0 != 0) goto Lb
                r0 = 1
                goto Lc
            Lb:
                r0 = 0
            Lc:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.isNull():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean isBoolean() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r2.type
                r1 = 26
                if (r0 != r1) goto Ld
                r0 = 1
                goto Le
            Ld:
                r0 = 0
            Le:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.isBoolean():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean isNumeric() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r1.isIntOrUInt()
                if (r0 != 0) goto L14
                boolean r0 = r1.isFloat()
                if (r0 == 0) goto L12
                goto L14
            L12:
                r0 = 0
                goto L15
            L14:
                r0 = 1
            L15:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.isNumeric():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean isIntOrUInt() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r1.isInt()
                if (r0 != 0) goto L14
                boolean r0 = r1.isUInt()
                if (r0 == 0) goto L12
                goto L14
            L12:
                r0 = 0
                goto L15
            L14:
                r0 = 1
            L15:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.isIntOrUInt():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean isFloat() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r2.type
                r1 = 3
                if (r0 == r1) goto L11
                r1 = 8
                if (r0 != r1) goto Lf
                goto L11
            Lf:
                r0 = 0
                goto L12
            L11:
                r0 = 1
            L12:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.isFloat():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean isInt() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r3.type
                r1 = 1
                if (r0 == r1) goto Lf
                r2 = 6
                if (r0 != r2) goto Le
                goto Lf
            Le:
                r1 = 0
            Lf:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.isInt():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean isUInt() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r2.type
                r1 = 2
                if (r0 == r1) goto L10
                r1 = 7
                if (r0 != r1) goto Le
                goto L10
            Le:
                r0 = 0
                goto L11
            L10:
                r0 = 1
            L11:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.isUInt():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean isString() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r2.type
                r1 = 5
                if (r0 != r1) goto Lc
                r0 = 1
                goto Ld
            Lc:
                r0 = 0
            Ld:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.isString():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean isKey() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r2.type
                r1 = 4
                if (r0 != r1) goto Lc
                r0 = 1
                goto Ld
            Lc:
                r0 = 0
            Ld:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.isKey():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean isVector() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r2.type
                r1 = 10
                if (r0 == r1) goto L12
                r1 = 9
                if (r0 != r1) goto L10
                goto L12
            L10:
                r0 = 0
                goto L13
            L12:
                r0 = 1
            L13:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.isVector():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean isTypedVector() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.type
                boolean r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.isTypedVector(r0)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.isTypedVector():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean isMap() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r2.type
                r1 = 9
                if (r0 != r1) goto Ld
                r0 = 1
                goto Le
            Ld:
                r0 = 0
            Le:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.isMap():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean isBlob() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r2.type
                r1 = 25
                if (r0 != r1) goto Ld
                r0 = 1
                goto Le
            Ld:
                r0 = 0
            Le:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.isBlob():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int asInt() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r3.type
                r1 = 1
                if (r0 != r1) goto L15
                androidx.emoji2.text.flatbuffer.ReadBuf r0 = r3.bb
                int r1 = r3.end
                int r2 = r3.parentWidth
                int r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$100(r0, r1, r2)
                return r0
            L15:
                r1 = 2
                if (r0 == r1) goto L90
                r1 = 3
                if (r0 == r1) goto L84
                r1 = 5
                if (r0 == r1) goto L7b
                r1 = 6
                if (r0 == r1) goto L6a
                r1 = 7
                if (r0 == r1) goto L58
                r1 = 8
                if (r0 == r1) goto L46
                r1 = 10
                if (r0 == r1) goto L3d
                r1 = 26
                if (r0 == r1) goto L32
                r0 = 0
                return r0
            L32:
                androidx.emoji2.text.flatbuffer.ReadBuf r0 = r3.bb
                int r1 = r3.end
                int r2 = r3.parentWidth
                int r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$100(r0, r1, r2)
                return r0
            L3d:
                androidx.emoji2.text.flatbuffer.FlexBuffers$Vector r0 = r3.asVector()
                int r0 = r0.size()
                return r0
            L46:
                androidx.emoji2.text.flatbuffer.ReadBuf r0 = r3.bb
                int r1 = r3.end
                int r2 = r3.parentWidth
                int r1 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(r0, r1, r2)
                int r2 = r3.byteWidth
                double r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$400(r0, r1, r2)
                int r0 = (int) r0
                return r0
            L58:
                androidx.emoji2.text.flatbuffer.ReadBuf r0 = r3.bb
                int r1 = r3.end
                int r2 = r3.parentWidth
                int r1 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(r0, r1, r2)
                int r2 = r3.parentWidth
                long r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$300(r0, r1, r2)
                int r0 = (int) r0
                return r0
            L6a:
                androidx.emoji2.text.flatbuffer.ReadBuf r0 = r3.bb
                int r1 = r3.end
                int r2 = r3.parentWidth
                int r1 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(r0, r1, r2)
                int r2 = r3.byteWidth
                int r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$100(r0, r1, r2)
                return r0
            L7b:
                java.lang.String r0 = r3.asString()
                int r0 = java.lang.Integer.parseInt(r0)
                return r0
            L84:
                androidx.emoji2.text.flatbuffer.ReadBuf r0 = r3.bb
                int r1 = r3.end
                int r2 = r3.parentWidth
                double r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$400(r0, r1, r2)
                int r0 = (int) r0
                return r0
            L90:
                androidx.emoji2.text.flatbuffer.ReadBuf r0 = r3.bb
                int r1 = r3.end
                int r2 = r3.parentWidth
                long r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$300(r0, r1, r2)
                int r0 = (int) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.asInt():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public long asUInt() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r3.type
                r1 = 2
                if (r0 != r1) goto L15
                androidx.emoji2.text.flatbuffer.ReadBuf r0 = r3.bb
                int r1 = r3.end
                int r2 = r3.parentWidth
                long r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$300(r0, r1, r2)
                return r0
            L15:
                r1 = 1
                if (r0 == r1) goto L92
                r1 = 3
                if (r0 == r1) goto L86
                r1 = 10
                if (r0 == r1) goto L7c
                r1 = 26
                if (r0 == r1) goto L70
                r1 = 5
                if (r0 == r1) goto L67
                r1 = 6
                if (r0 == r1) goto L56
                r1 = 7
                if (r0 == r1) goto L45
                r1 = 8
                if (r0 == r1) goto L33
                r0 = 0
                return r0
            L33:
                androidx.emoji2.text.flatbuffer.ReadBuf r0 = r3.bb
                int r1 = r3.end
                int r2 = r3.parentWidth
                int r1 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(r0, r1, r2)
                int r2 = r3.parentWidth
                double r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$400(r0, r1, r2)
                long r0 = (long) r0
                return r0
            L45:
                androidx.emoji2.text.flatbuffer.ReadBuf r0 = r3.bb
                int r1 = r3.end
                int r2 = r3.parentWidth
                int r1 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(r0, r1, r2)
                int r2 = r3.byteWidth
                long r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$300(r0, r1, r2)
                return r0
            L56:
                androidx.emoji2.text.flatbuffer.ReadBuf r0 = r3.bb
                int r1 = r3.end
                int r2 = r3.parentWidth
                int r1 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(r0, r1, r2)
                int r2 = r3.byteWidth
                long r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$500(r0, r1, r2)
                return r0
            L67:
                java.lang.String r0 = r3.asString()
                long r0 = java.lang.Long.parseLong(r0)
                return r0
            L70:
                androidx.emoji2.text.flatbuffer.ReadBuf r0 = r3.bb
                int r1 = r3.end
                int r2 = r3.parentWidth
                int r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$100(r0, r1, r2)
                long r0 = (long) r0
                return r0
            L7c:
                androidx.emoji2.text.flatbuffer.FlexBuffers$Vector r0 = r3.asVector()
                int r0 = r0.size()
                long r0 = (long) r0
                return r0
            L86:
                androidx.emoji2.text.flatbuffer.ReadBuf r0 = r3.bb
                int r1 = r3.end
                int r2 = r3.parentWidth
                double r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$400(r0, r1, r2)
                long r0 = (long) r0
                return r0
            L92:
                androidx.emoji2.text.flatbuffer.ReadBuf r0 = r3.bb
                int r1 = r3.end
                int r2 = r3.parentWidth
                long r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$500(r0, r1, r2)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.asUInt():long");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public long asLong() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r4.type
                r1 = 1
                if (r0 != r1) goto L15
                androidx.emoji2.text.flatbuffer.ReadBuf r0 = r4.bb
                int r1 = r4.end
                int r2 = r4.parentWidth
                long r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$500(r0, r1, r2)
                return r0
            L15:
                r1 = 2
                if (r0 == r1) goto L93
                r1 = 3
                if (r0 == r1) goto L87
                r1 = 5
                r2 = 0
                if (r0 == r1) goto L7d
                r1 = 6
                if (r0 == r1) goto L6c
                r1 = 7
                if (r0 == r1) goto L5b
                r1 = 8
                if (r0 == r1) goto L49
                r1 = 10
                if (r0 == r1) goto L3f
                r1 = 26
                if (r0 == r1) goto L33
                return r2
            L33:
                androidx.emoji2.text.flatbuffer.ReadBuf r0 = r4.bb
                int r1 = r4.end
                int r2 = r4.parentWidth
                int r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$100(r0, r1, r2)
                long r0 = (long) r0
                return r0
            L3f:
                androidx.emoji2.text.flatbuffer.FlexBuffers$Vector r0 = r4.asVector()
                int r0 = r0.size()
                long r0 = (long) r0
                return r0
            L49:
                androidx.emoji2.text.flatbuffer.ReadBuf r0 = r4.bb
                int r1 = r4.end
                int r2 = r4.parentWidth
                int r1 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(r0, r1, r2)
                int r2 = r4.byteWidth
                double r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$400(r0, r1, r2)
                long r0 = (long) r0
                return r0
            L5b:
                androidx.emoji2.text.flatbuffer.ReadBuf r0 = r4.bb
                int r1 = r4.end
                int r2 = r4.parentWidth
                int r1 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(r0, r1, r2)
                int r2 = r4.parentWidth
                long r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$300(r0, r1, r2)
                return r0
            L6c:
                androidx.emoji2.text.flatbuffer.ReadBuf r0 = r4.bb
                int r1 = r4.end
                int r2 = r4.parentWidth
                int r1 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(r0, r1, r2)
                int r2 = r4.byteWidth
                long r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$500(r0, r1, r2)
                return r0
            L7d:
                java.lang.String r0 = r4.asString()     // Catch: java.lang.NumberFormatException -> L86
                long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.NumberFormatException -> L86
                return r0
            L86:
                return r2
            L87:
                androidx.emoji2.text.flatbuffer.ReadBuf r0 = r4.bb
                int r1 = r4.end
                int r2 = r4.parentWidth
                double r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$400(r0, r1, r2)
                long r0 = (long) r0
                return r0
            L93:
                androidx.emoji2.text.flatbuffer.ReadBuf r0 = r4.bb
                int r1 = r4.end
                int r2 = r4.parentWidth
                long r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$300(r0, r1, r2)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.asLong():long");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public double asFloat() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r3.type
                r1 = 3
                if (r0 != r1) goto L15
                androidx.emoji2.text.flatbuffer.ReadBuf r0 = r3.bb
                int r1 = r3.end
                int r2 = r3.parentWidth
                double r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$400(r0, r1, r2)
                return r0
            L15:
                r1 = 1
                if (r0 == r1) goto L87
                r1 = 2
                if (r0 == r1) goto L7b
                r1 = 5
                if (r0 == r1) goto L72
                r1 = 6
                if (r0 == r1) goto L60
                r1 = 7
                if (r0 == r1) goto L4e
                r1 = 8
                if (r0 == r1) goto L3d
                r1 = 10
                if (r0 == r1) goto L33
                r1 = 26
                if (r0 == r1) goto L7b
                r0 = 0
                return r0
            L33:
                androidx.emoji2.text.flatbuffer.FlexBuffers$Vector r0 = r3.asVector()
                int r0 = r0.size()
                double r0 = (double) r0
                return r0
            L3d:
                androidx.emoji2.text.flatbuffer.ReadBuf r0 = r3.bb
                int r1 = r3.end
                int r2 = r3.parentWidth
                int r1 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(r0, r1, r2)
                int r2 = r3.byteWidth
                double r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$400(r0, r1, r2)
                return r0
            L4e:
                androidx.emoji2.text.flatbuffer.ReadBuf r0 = r3.bb
                int r1 = r3.end
                int r2 = r3.parentWidth
                int r1 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(r0, r1, r2)
                int r2 = r3.byteWidth
                long r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$300(r0, r1, r2)
                double r0 = (double) r0
                return r0
            L60:
                androidx.emoji2.text.flatbuffer.ReadBuf r0 = r3.bb
                int r1 = r3.end
                int r2 = r3.parentWidth
                int r1 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(r0, r1, r2)
                int r2 = r3.byteWidth
                int r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$100(r0, r1, r2)
                double r0 = (double) r0
                return r0
            L72:
                java.lang.String r0 = r3.asString()
                double r0 = java.lang.Double.parseDouble(r0)
                return r0
            L7b:
                androidx.emoji2.text.flatbuffer.ReadBuf r0 = r3.bb
                int r1 = r3.end
                int r2 = r3.parentWidth
                long r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$300(r0, r1, r2)
                double r0 = (double) r0
                return r0
            L87:
                androidx.emoji2.text.flatbuffer.ReadBuf r0 = r3.bb
                int r1 = r3.end
                int r2 = r3.parentWidth
                int r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$100(r0, r1, r2)
                double r0 = (double) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.asFloat():double");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public androidx.emoji2.text.flatbuffer.FlexBuffers.Key asKey() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r4.isKey()
                if (r0 == 0) goto L1d
                androidx.emoji2.text.flatbuffer.FlexBuffers$Key r0 = new androidx.emoji2.text.flatbuffer.FlexBuffers$Key
                androidx.emoji2.text.flatbuffer.ReadBuf r1 = r4.bb
                int r2 = r4.end
                int r3 = r4.parentWidth
                int r2 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(r1, r2, r3)
                int r3 = r4.byteWidth
                r0.<init>(r1, r2, r3)
                return r0
            L1d:
                androidx.emoji2.text.flatbuffer.FlexBuffers$Key r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.Key.empty()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.asKey():androidx.emoji2.text.flatbuffer.FlexBuffers$Key");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public java.lang.String asString() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r4.isString()
                if (r0 == 0) goto L27
                androidx.emoji2.text.flatbuffer.ReadBuf r0 = r4.bb
                int r1 = r4.end
                int r2 = r4.parentWidth
                int r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(r0, r1, r2)
                androidx.emoji2.text.flatbuffer.ReadBuf r1 = r4.bb
                int r2 = r4.byteWidth
                int r3 = r0 - r2
                long r1 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$300(r1, r3, r2)
                int r1 = (int) r1
                androidx.emoji2.text.flatbuffer.ReadBuf r2 = r4.bb
                java.lang.String r0 = r2.getString(r0, r1)
                return r0
            L27:
                boolean r0 = r4.isKey()
                if (r0 == 0) goto L4b
                androidx.emoji2.text.flatbuffer.ReadBuf r0 = r4.bb
                int r1 = r4.end
                int r2 = r4.byteWidth
                int r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(r0, r1, r2)
                r1 = r0
            L38:
                androidx.emoji2.text.flatbuffer.ReadBuf r2 = r4.bb
                byte r2 = r2.get(r1)
                if (r2 != 0) goto L48
                androidx.emoji2.text.flatbuffer.ReadBuf r2 = r4.bb
                int r1 = r1 - r0
                java.lang.String r0 = r2.getString(r0, r1)
                return r0
            L48:
                int r1 = r1 + 1
                goto L38
            L4b:
                java.lang.String r0 = ""
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.asString():java.lang.String");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public androidx.emoji2.text.flatbuffer.FlexBuffers.Map asMap() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r4.isMap()
                if (r0 == 0) goto L1d
                androidx.emoji2.text.flatbuffer.FlexBuffers$Map r0 = new androidx.emoji2.text.flatbuffer.FlexBuffers$Map
                androidx.emoji2.text.flatbuffer.ReadBuf r1 = r4.bb
                int r2 = r4.end
                int r3 = r4.parentWidth
                int r2 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(r1, r2, r3)
                int r3 = r4.byteWidth
                r0.<init>(r1, r2, r3)
                return r0
            L1d:
                androidx.emoji2.text.flatbuffer.FlexBuffers$Map r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.Map.empty()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.asMap():androidx.emoji2.text.flatbuffer.FlexBuffers$Map");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public androidx.emoji2.text.flatbuffer.FlexBuffers.Vector asVector() {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r5.isVector()
                if (r0 == 0) goto L1d
                androidx.emoji2.text.flatbuffer.FlexBuffers$Vector r0 = new androidx.emoji2.text.flatbuffer.FlexBuffers$Vector
                androidx.emoji2.text.flatbuffer.ReadBuf r1 = r5.bb
                int r2 = r5.end
                int r3 = r5.parentWidth
                int r2 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(r1, r2, r3)
                int r3 = r5.byteWidth
                r0.<init>(r1, r2, r3)
                return r0
            L1d:
                int r0 = r5.type
                r1 = 15
                if (r0 != r1) goto L36
                androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector r0 = new androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector
                androidx.emoji2.text.flatbuffer.ReadBuf r1 = r5.bb
                int r2 = r5.end
                int r3 = r5.parentWidth
                int r2 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(r1, r2, r3)
                int r3 = r5.byteWidth
                r4 = 4
                r0.<init>(r1, r2, r3, r4)
                return r0
            L36:
                boolean r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.isTypedVector(r0)
                if (r0 == 0) goto L54
                androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector r0 = new androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector
                androidx.emoji2.text.flatbuffer.ReadBuf r1 = r5.bb
                int r2 = r5.end
                int r3 = r5.parentWidth
                int r2 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(r1, r2, r3)
                int r3 = r5.byteWidth
                int r4 = r5.type
                int r4 = androidx.emoji2.text.flatbuffer.FlexBuffers.toTypedVectorElementType(r4)
                r0.<init>(r1, r2, r3, r4)
                return r0
            L54:
                androidx.emoji2.text.flatbuffer.FlexBuffers$Vector r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.Vector.empty()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.asVector():androidx.emoji2.text.flatbuffer.FlexBuffers$Vector");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public androidx.emoji2.text.flatbuffer.FlexBuffers.Blob asBlob() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r4.isBlob()
                if (r0 != 0) goto L17
                boolean r0 = r4.isString()
                if (r0 == 0) goto L12
                goto L17
            L12:
                androidx.emoji2.text.flatbuffer.FlexBuffers$Blob r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.Blob.empty()
                return r0
            L17:
                androidx.emoji2.text.flatbuffer.FlexBuffers$Blob r0 = new androidx.emoji2.text.flatbuffer.FlexBuffers$Blob
                androidx.emoji2.text.flatbuffer.ReadBuf r1 = r4.bb
                int r2 = r4.end
                int r3 = r4.parentWidth
                int r2 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(r1, r2, r3)
                int r3 = r4.byteWidth
                r0.<init>(r1, r2, r3)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.asBlob():androidx.emoji2.text.flatbuffer.FlexBuffers$Blob");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean asBoolean() {
            /*
                r7 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r7.isBoolean()
                r1 = 1
                r2 = 0
                if (r0 == 0) goto L1a
                androidx.emoji2.text.flatbuffer.ReadBuf r0 = r7.bb
                int r3 = r7.end
                byte r0 = r0.get(r3)
                if (r0 == 0) goto L18
                goto L19
            L18:
                r1 = r2
            L19:
                return r1
            L1a:
                long r3 = r7.asUInt()
                r5 = 0
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 == 0) goto L25
                goto L26
            L25:
                r1 = r2
            L26:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.asBoolean():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public java.lang.String toString() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r1 = 128(0x80, float:1.8E-43)
                r0.<init>(r1)
                java.lang.StringBuilder r0 = r2.toString(r0)
                java.lang.String r0 = r0.toString()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.toString():java.lang.String");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        java.lang.StringBuilder toString(java.lang.StringBuilder r3) {
            /*
                Method dump skipped, instruction units count: 212
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.toString(java.lang.StringBuilder):java.lang.StringBuilder");
        }
    }

    private static abstract class Object {
        ReadBuf bb;
        int byteWidth;
        int end;

        public abstract StringBuilder toString(StringBuilder sb);

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Object(androidx.emoji2.text.flatbuffer.ReadBuf r2, int r3, int r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.bb = r2
                r1.end = r3
                r1.byteWidth = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Object.<init>(androidx.emoji2.text.flatbuffer.ReadBuf, int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public java.lang.String toString() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r1 = 128(0x80, float:1.8E-43)
                r0.<init>(r1)
                java.lang.StringBuilder r0 = r2.toString(r0)
                java.lang.String r0 = r0.toString()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Object.toString():java.lang.String");
        }
    }

    private static abstract class Sized extends Object {
        protected final int size;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Sized(androidx.emoji2.text.flatbuffer.ReadBuf r2, int r3, int r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3, r4)
                androidx.emoji2.text.flatbuffer.ReadBuf r2 = r1.bb
                int r3 = r3 - r4
                int r2 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$100(r2, r3, r4)
                r1.size = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Sized.<init>(androidx.emoji2.text.flatbuffer.ReadBuf, int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int size() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.size
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Sized.size():int");
        }
    }

    public static class Blob extends Sized {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        static final Blob EMPTY;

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
                java.lang.Class<androidx.emoji2.text.flatbuffer.FlexBuffers> r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.class
                androidx.emoji2.text.flatbuffer.FlexBuffers$Blob r0 = new androidx.emoji2.text.flatbuffer.FlexBuffers$Blob
                androidx.emoji2.text.flatbuffer.ReadBuf r1 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$000()
                r2 = 1
                r0.<init>(r1, r2, r2)
                androidx.emoji2.text.flatbuffer.FlexBuffers.Blob.EMPTY = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Blob.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Sized
        public /* bridge */ /* synthetic */ int size() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = super.size()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Blob.size():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Blob(androidx.emoji2.text.flatbuffer.ReadBuf r2, int r3, int r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Blob.<init>(androidx.emoji2.text.flatbuffer.ReadBuf, int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static androidx.emoji2.text.flatbuffer.FlexBuffers.Blob empty() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.emoji2.text.flatbuffer.FlexBuffers$Blob r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.Blob.EMPTY
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Blob.empty():androidx.emoji2.text.flatbuffer.FlexBuffers$Blob");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public java.nio.ByteBuffer data() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.emoji2.text.flatbuffer.ReadBuf r0 = r3.bb
                byte[] r0 = r0.data()
                java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r0)
                int r1 = r3.end
                r0.position(r1)
                int r1 = r3.end
                int r2 = r3.size()
                int r1 = r1 + r2
                r0.limit(r1)
                java.nio.ByteBuffer r0 = r0.asReadOnlyBuffer()
                java.nio.ByteBuffer r0 = r0.slice()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Blob.data():java.nio.ByteBuffer");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public byte[] getBytes() {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r5.size()
                byte[] r1 = new byte[r0]
                r2 = 0
            Lc:
                if (r2 >= r0) goto L1c
                androidx.emoji2.text.flatbuffer.ReadBuf r3 = r5.bb
                int r4 = r5.end
                int r4 = r4 + r2
                byte r3 = r3.get(r4)
                r1[r2] = r3
                int r2 = r2 + 1
                goto Lc
            L1c:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Blob.getBytes():byte[]");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public byte get(int r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.emoji2.text.flatbuffer.ReadBuf r0 = r2.bb
                int r1 = r2.end
                int r1 = r1 + r3
                byte r3 = r0.get(r1)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Blob.get(int):byte");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public java.lang.String toString() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.emoji2.text.flatbuffer.ReadBuf r0 = r3.bb
                int r1 = r3.end
                int r2 = r3.size()
                java.lang.String r0 = r0.getString(r1, r2)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Blob.toString():java.lang.String");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public java.lang.StringBuilder toString(java.lang.StringBuilder r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 34
                r5.append(r0)
                androidx.emoji2.text.flatbuffer.ReadBuf r1 = r4.bb
                int r2 = r4.end
                int r3 = r4.size()
                java.lang.String r1 = r1.getString(r2, r3)
                r5.append(r1)
                java.lang.StringBuilder r5 = r5.append(r0)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Blob.toString(java.lang.StringBuilder):java.lang.StringBuilder");
        }
    }

    public static class Key extends Object {
        private static final Key EMPTY;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ androidx.emoji2.text.flatbuffer.FlexBuffers.Key access$700() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.emoji2.text.flatbuffer.FlexBuffers$Key r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.Key.EMPTY
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Key.access$700():androidx.emoji2.text.flatbuffer.FlexBuffers$Key");
        }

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
                androidx.emoji2.text.flatbuffer.FlexBuffers$Key r0 = new androidx.emoji2.text.flatbuffer.FlexBuffers$Key
                androidx.emoji2.text.flatbuffer.ReadBuf r1 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$000()
                r2 = 0
                r0.<init>(r1, r2, r2)
                androidx.emoji2.text.flatbuffer.FlexBuffers.Key.EMPTY = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Key.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Key(androidx.emoji2.text.flatbuffer.ReadBuf r2, int r3, int r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Key.<init>(androidx.emoji2.text.flatbuffer.ReadBuf, int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static androidx.emoji2.text.flatbuffer.FlexBuffers.Key empty() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.emoji2.text.flatbuffer.FlexBuffers$Key r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.Key.EMPTY
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Key.empty():androidx.emoji2.text.flatbuffer.FlexBuffers$Key");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public java.lang.StringBuilder toString(java.lang.StringBuilder r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = r1.toString()
                java.lang.StringBuilder r2 = r2.append(r0)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Key.toString(java.lang.StringBuilder):java.lang.StringBuilder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public java.lang.String toString() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r3.end
            L7:
                androidx.emoji2.text.flatbuffer.ReadBuf r1 = r3.bb
                byte r1 = r1.get(r0)
                if (r1 != 0) goto L1b
                int r1 = r3.end
                int r0 = r0 - r1
                androidx.emoji2.text.flatbuffer.ReadBuf r1 = r3.bb
                int r2 = r3.end
                java.lang.String r0 = r1.getString(r2, r0)
                return r0
            L1b:
                int r0 = r0 + 1
                goto L7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Key.toString():java.lang.String");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        int compareTo(byte[] r6) {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r5.end
                r1 = 0
            L8:
                androidx.emoji2.text.flatbuffer.ReadBuf r2 = r5.bb
                byte r2 = r2.get(r0)
                r3 = r6[r1]
                if (r2 != 0) goto L14
                int r2 = r2 - r3
                return r2
            L14:
                int r0 = r0 + 1
                int r1 = r1 + 1
                int r4 = r6.length
                if (r1 != r4) goto L1d
                int r2 = r2 - r3
                return r2
            L1d:
                if (r2 == r3) goto L8
                int r2 = r2 - r3
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Key.compareTo(byte[]):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean equals(java.lang.Object r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r4 instanceof androidx.emoji2.text.flatbuffer.FlexBuffers.Key
                r1 = 0
                if (r0 != 0) goto Lb
                return r1
            Lb:
                androidx.emoji2.text.flatbuffer.FlexBuffers$Key r4 = (androidx.emoji2.text.flatbuffer.FlexBuffers.Key) r4
                int r0 = r4.end
                int r2 = r3.end
                if (r0 != r2) goto L1a
                int r4 = r4.byteWidth
                int r0 = r3.byteWidth
                if (r4 != r0) goto L1a
                r1 = 1
            L1a:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Key.equals(java.lang.Object):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int hashCode() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r2.end
                int r1 = r2.byteWidth
                r0 = r0 ^ r1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Key.hashCode():int");
        }
    }

    public static class Map extends Vector {
        private static final Map EMPTY_MAP;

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
                androidx.emoji2.text.flatbuffer.FlexBuffers$Map r0 = new androidx.emoji2.text.flatbuffer.FlexBuffers$Map
                androidx.emoji2.text.flatbuffer.ReadBuf r1 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$000()
                r2 = 1
                r0.<init>(r1, r2, r2)
                androidx.emoji2.text.flatbuffer.FlexBuffers.Map.EMPTY_MAP = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Map.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Map(androidx.emoji2.text.flatbuffer.ReadBuf r2, int r3, int r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Map.<init>(androidx.emoji2.text.flatbuffer.ReadBuf, int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static androidx.emoji2.text.flatbuffer.FlexBuffers.Map empty() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.emoji2.text.flatbuffer.FlexBuffers$Map r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.Map.EMPTY_MAP
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Map.empty():androidx.emoji2.text.flatbuffer.FlexBuffers$Map");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public androidx.emoji2.text.flatbuffer.FlexBuffers.Reference get(java.lang.String r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_8
                byte[] r2 = r2.getBytes(r0)
                androidx.emoji2.text.flatbuffer.FlexBuffers$Reference r2 = r1.get(r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Map.get(java.lang.String):androidx.emoji2.text.flatbuffer.FlexBuffers$Reference");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public androidx.emoji2.text.flatbuffer.FlexBuffers.Reference get(byte[] r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.emoji2.text.flatbuffer.FlexBuffers$KeyVector r0 = r2.keys()
                int r1 = r0.size()
                int r3 = r2.binarySearch(r0, r3)
                if (r3 < 0) goto L1a
                if (r3 >= r1) goto L1a
                androidx.emoji2.text.flatbuffer.FlexBuffers$Reference r3 = r2.get(r3)
                return r3
            L1a:
                androidx.emoji2.text.flatbuffer.FlexBuffers$Reference r3 = androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.access$600()
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Map.get(byte[]):androidx.emoji2.text.flatbuffer.FlexBuffers$Reference");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public androidx.emoji2.text.flatbuffer.FlexBuffers.KeyVector keys() {
            /*
                r7 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r7.end
                int r1 = r7.byteWidth
                int r1 = r1 * 3
                int r0 = r0 - r1
                androidx.emoji2.text.flatbuffer.FlexBuffers$KeyVector r1 = new androidx.emoji2.text.flatbuffer.FlexBuffers$KeyVector
                androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector r2 = new androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector
                androidx.emoji2.text.flatbuffer.ReadBuf r3 = r7.bb
                androidx.emoji2.text.flatbuffer.ReadBuf r4 = r7.bb
                int r5 = r7.byteWidth
                int r4 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(r4, r0, r5)
                androidx.emoji2.text.flatbuffer.ReadBuf r5 = r7.bb
                int r6 = r7.byteWidth
                int r0 = r0 + r6
                int r6 = r7.byteWidth
                int r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$100(r5, r0, r6)
                r5 = 4
                r2.<init>(r3, r4, r0, r5)
                r1.<init>(r2)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Map.keys():androidx.emoji2.text.flatbuffer.FlexBuffers$KeyVector");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public androidx.emoji2.text.flatbuffer.FlexBuffers.Vector values() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.emoji2.text.flatbuffer.FlexBuffers$Vector r0 = new androidx.emoji2.text.flatbuffer.FlexBuffers$Vector
                androidx.emoji2.text.flatbuffer.ReadBuf r1 = r4.bb
                int r2 = r4.end
                int r3 = r4.byteWidth
                r0.<init>(r1, r2, r3)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Map.values():androidx.emoji2.text.flatbuffer.FlexBuffers$Vector");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Vector, androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public java.lang.StringBuilder toString(java.lang.StringBuilder r7) {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = "{ "
                r7.append(r0)
                androidx.emoji2.text.flatbuffer.FlexBuffers$KeyVector r0 = r6.keys()
                int r1 = r6.size()
                androidx.emoji2.text.flatbuffer.FlexBuffers$Vector r2 = r6.values()
                r3 = 0
            L17:
                if (r3 >= r1) goto L47
                r4 = 34
                java.lang.StringBuilder r4 = r7.append(r4)
                androidx.emoji2.text.flatbuffer.FlexBuffers$Key r5 = r0.get(r3)
                java.lang.String r5 = r5.toString()
                java.lang.StringBuilder r4 = r4.append(r5)
                java.lang.String r5 = "\" : "
                r4.append(r5)
                androidx.emoji2.text.flatbuffer.FlexBuffers$Reference r4 = r2.get(r3)
                java.lang.String r4 = r4.toString()
                r7.append(r4)
                int r4 = r1 + (-1)
                if (r3 == r4) goto L44
                java.lang.String r4 = ", "
                r7.append(r4)
            L44:
                int r3 = r3 + 1
                goto L17
            L47:
                java.lang.String r0 = " }"
                r7.append(r0)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Map.toString(java.lang.StringBuilder):java.lang.StringBuilder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private int binarySearch(androidx.emoji2.text.flatbuffer.FlexBuffers.KeyVector r5, byte[] r6) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r5.size()
                int r0 = r0 + (-1)
                r1 = 0
            Lc:
                if (r1 > r0) goto L27
                int r2 = r1 + r0
                int r2 = r2 >>> 1
                androidx.emoji2.text.flatbuffer.FlexBuffers$Key r3 = r5.get(r2)
                int r3 = r3.compareTo(r6)
                if (r3 >= 0) goto L20
                int r2 = r2 + 1
                r1 = r2
                goto Lc
            L20:
                if (r3 <= 0) goto L26
                int r2 = r2 + (-1)
                r0 = r2
                goto Lc
            L26:
                return r2
            L27:
                int r1 = r1 + 1
                int r5 = -r1
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Map.binarySearch(androidx.emoji2.text.flatbuffer.FlexBuffers$KeyVector, byte[]):int");
        }
    }

    public static class Vector extends Sized {
        private static final Vector EMPTY_VECTOR;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Sized
        public /* bridge */ /* synthetic */ int size() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = super.size()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Vector.size():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public /* bridge */ /* synthetic */ java.lang.String toString() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = super.toString()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Vector.toString():java.lang.String");
        }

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
                androidx.emoji2.text.flatbuffer.FlexBuffers$Vector r0 = new androidx.emoji2.text.flatbuffer.FlexBuffers$Vector
                androidx.emoji2.text.flatbuffer.ReadBuf r1 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$000()
                r2 = 1
                r0.<init>(r1, r2, r2)
                androidx.emoji2.text.flatbuffer.FlexBuffers.Vector.EMPTY_VECTOR = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Vector.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Vector(androidx.emoji2.text.flatbuffer.ReadBuf r2, int r3, int r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Vector.<init>(androidx.emoji2.text.flatbuffer.ReadBuf, int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static androidx.emoji2.text.flatbuffer.FlexBuffers.Vector empty() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.emoji2.text.flatbuffer.FlexBuffers$Vector r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.Vector.EMPTY_VECTOR
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Vector.empty():androidx.emoji2.text.flatbuffer.FlexBuffers$Vector");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean isEmpty() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.emoji2.text.flatbuffer.FlexBuffers$Vector r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.Vector.EMPTY_VECTOR
                if (r1 != r0) goto Lb
                r0 = 1
                goto Lc
            Lb:
                r0 = 0
            Lc:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Vector.isEmpty():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public java.lang.StringBuilder toString(java.lang.StringBuilder r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = "[ "
                r4.append(r0)
                int r0 = r3.size()
                r1 = 0
            Lf:
                if (r1 >= r0) goto L24
                androidx.emoji2.text.flatbuffer.FlexBuffers$Reference r2 = r3.get(r1)
                r2.toString(r4)
                int r2 = r0 + (-1)
                if (r1 == r2) goto L21
                java.lang.String r2 = ", "
                r4.append(r2)
            L21:
                int r1 = r1 + 1
                goto Lf
            L24:
                java.lang.String r0 = " ]"
                r4.append(r0)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Vector.toString(java.lang.StringBuilder):java.lang.StringBuilder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public androidx.emoji2.text.flatbuffer.FlexBuffers.Reference get(int r10) {
            /*
                r9 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r9.size()
                long r0 = (long) r0
                long r2 = (long) r10
                int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r4 < 0) goto L14
                androidx.emoji2.text.flatbuffer.FlexBuffers$Reference r10 = androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.access$600()
                return r10
            L14:
                androidx.emoji2.text.flatbuffer.ReadBuf r4 = r9.bb
                int r5 = r9.end
                long r5 = (long) r5
                int r7 = r9.byteWidth
                long r7 = (long) r7
                long r0 = r0 * r7
                long r5 = r5 + r0
                long r5 = r5 + r2
                int r0 = (int) r5
                byte r0 = r4.get(r0)
                int r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.Unsigned.byteToUnsignedInt(r0)
                int r1 = r9.end
                int r2 = r9.byteWidth
                int r10 = r10 * r2
                int r1 = r1 + r10
                androidx.emoji2.text.flatbuffer.FlexBuffers$Reference r10 = new androidx.emoji2.text.flatbuffer.FlexBuffers$Reference
                androidx.emoji2.text.flatbuffer.ReadBuf r2 = r9.bb
                int r3 = r9.byteWidth
                r10.<init>(r2, r1, r3, r0)
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Vector.get(int):androidx.emoji2.text.flatbuffer.FlexBuffers$Reference");
        }
    }

    public static class TypedVector extends Vector {
        private static final TypedVector EMPTY_VECTOR;
        private final int elemType;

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
                androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector r0 = new androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector
                androidx.emoji2.text.flatbuffer.ReadBuf r1 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$000()
                r2 = 1
                r0.<init>(r1, r2, r2, r2)
                androidx.emoji2.text.flatbuffer.FlexBuffers.TypedVector.EMPTY_VECTOR = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.TypedVector.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        TypedVector(androidx.emoji2.text.flatbuffer.ReadBuf r2, int r3, int r4, int r5) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3, r4)
                r1.elemType = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.TypedVector.<init>(androidx.emoji2.text.flatbuffer.ReadBuf, int, int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static androidx.emoji2.text.flatbuffer.FlexBuffers.TypedVector empty() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.TypedVector.EMPTY_VECTOR
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.TypedVector.empty():androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean isEmptyVector() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.TypedVector.EMPTY_VECTOR
                if (r1 != r0) goto Lb
                r0 = 1
                goto Lc
            Lb:
                r0 = 0
            Lc:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.TypedVector.isEmptyVector():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int getElemType() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.elemType
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.TypedVector.getElemType():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Vector
        public androidx.emoji2.text.flatbuffer.FlexBuffers.Reference get(int r8) {
            /*
                r7 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r7.size()
                if (r8 < r0) goto L10
                androidx.emoji2.text.flatbuffer.FlexBuffers$Reference r8 = androidx.emoji2.text.flatbuffer.FlexBuffers.Reference.access$600()
                return r8
            L10:
                int r0 = r7.end
                int r1 = r7.byteWidth
                int r8 = r8 * r1
                int r3 = r0 + r8
                androidx.emoji2.text.flatbuffer.FlexBuffers$Reference r8 = new androidx.emoji2.text.flatbuffer.FlexBuffers$Reference
                androidx.emoji2.text.flatbuffer.ReadBuf r2 = r7.bb
                int r4 = r7.byteWidth
                r5 = 1
                int r6 = r7.elemType
                r1 = r8
                r1.<init>(r2, r3, r4, r5, r6)
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.TypedVector.get(int):androidx.emoji2.text.flatbuffer.FlexBuffers$Reference");
        }
    }

    public static class KeyVector {
        private final TypedVector vec;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        KeyVector(androidx.emoji2.text.flatbuffer.FlexBuffers.TypedVector r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.vec = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.KeyVector.<init>(androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public androidx.emoji2.text.flatbuffer.FlexBuffers.Key get(int r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r4.size()
                if (r5 < r0) goto L10
                androidx.emoji2.text.flatbuffer.FlexBuffers$Key r5 = androidx.emoji2.text.flatbuffer.FlexBuffers.Key.access$700()
                return r5
            L10:
                androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector r0 = r4.vec
                int r0 = r0.end
                androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector r1 = r4.vec
                int r1 = r1.byteWidth
                int r5 = r5 * r1
                int r0 = r0 + r5
                androidx.emoji2.text.flatbuffer.FlexBuffers$Key r5 = new androidx.emoji2.text.flatbuffer.FlexBuffers$Key
                androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector r1 = r4.vec
                androidx.emoji2.text.flatbuffer.ReadBuf r1 = r1.bb
                androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector r2 = r4.vec
                androidx.emoji2.text.flatbuffer.ReadBuf r2 = r2.bb
                androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector r3 = r4.vec
                int r3 = r3.byteWidth
                int r0 = androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(r2, r0, r3)
                r2 = 1
                r5.<init>(r1, r0, r2)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.KeyVector.get(int):androidx.emoji2.text.flatbuffer.FlexBuffers$Key");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int size() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector r0 = r1.vec
                int r0 = r0.size()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.KeyVector.size():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public java.lang.String toString() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                r1 = 91
                r0.append(r1)
                r1 = 0
            L10:
                androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector r2 = r3.vec
                int r2 = r2.size()
                if (r1 >= r2) goto L33
                androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector r2 = r3.vec
                androidx.emoji2.text.flatbuffer.FlexBuffers$Reference r2 = r2.get(r1)
                r2.toString(r0)
                androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector r2 = r3.vec
                int r2 = r2.size()
                int r2 = r2 + (-1)
                if (r1 == r2) goto L30
                java.lang.String r2 = ", "
                r0.append(r2)
            L30:
                int r1 = r1 + 1
                goto L10
            L33:
                java.lang.String r1 = "]"
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.KeyVector.toString():java.lang.String");
        }
    }

    public static class FlexBufferException extends RuntimeException {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        FlexBufferException(java.lang.String r2) {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.FlexBufferException.<init>(java.lang.String):void");
        }
    }

    static class Unsigned {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static int byteToUnsignedInt(byte r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1 = r1 & 255(0xff, float:3.57E-43)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Unsigned.byteToUnsignedInt(byte):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static long intToUnsignedLong(int r4) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                long r0 = (long) r4
                r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r0 = r0 & r2
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Unsigned.intToUnsignedLong(int):long");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static int shortToUnsignedInt(short r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 65535(0xffff, float:9.1834E-41)
                r1 = r1 & r0
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Unsigned.shortToUnsignedInt(short):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Unsigned() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.FlexBuffers.Unsigned.<init>():void");
        }
    }
}
