package org.bouncycastle.util.encoders;

/* JADX INFO: loaded from: classes2.dex */
public class HexEncoder implements Encoder {
    protected final byte[] decodingTable;
    protected final byte[] encodingTable;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean ignore(char r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 10
            if (r1 == r0) goto L17
            r0 = 13
            if (r1 == r0) goto L17
            r0 = 9
            if (r1 == r0) goto L17
            r0 = 32
            if (r1 == r0) goto L17
            r1 = 0
            return r1
        L17:
            r1 = 1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.util.encoders.HexEncoder.ignore(char):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void initialiseDecodingTable() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r0
        L7:
            byte[] r2 = r4.decodingTable
            int r3 = r2.length
            if (r1 < r3) goto L4e
        Lc:
            byte[] r1 = r4.encodingTable
            int r2 = r1.length
            if (r0 < r2) goto L44
            byte[] r0 = r4.decodingTable
            r1 = 97
            r1 = r0[r1]
            r2 = 65
            r0[r2] = r1
            r1 = 98
            r1 = r0[r1]
            r2 = 66
            r0[r2] = r1
            r1 = 99
            r1 = r0[r1]
            r2 = 67
            r0[r2] = r1
            r1 = 100
            r1 = r0[r1]
            r2 = 68
            r0[r2] = r1
            r1 = 101(0x65, float:1.42E-43)
            r1 = r0[r1]
            r2 = 69
            r0[r2] = r1
            r1 = 102(0x66, float:1.43E-43)
            r1 = r0[r1]
            r2 = 70
            r0[r2] = r1
            return
        L44:
            byte[] r2 = r4.decodingTable
            r1 = r1[r0]
            byte r3 = (byte) r0
            r2[r1] = r3
            int r0 = r0 + 1
            goto Lc
        L4e:
            r3 = -1
            r2[r1] = r3
            int r1 = r1 + 1
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.util.encoders.HexEncoder.initialiseDecodingTable():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public HexEncoder() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = 16
            byte[] r0 = new byte[r0]
            r0 = {x001c: FILL_ARRAY_DATA , data: [48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102} // fill-array
            r1.encodingTable = r0
            r0 = 128(0x80, float:1.8E-43)
            byte[] r0 = new byte[r0]
            r1.decodingTable = r0
            r1.initialiseDecodingTable()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.util.encoders.HexEncoder.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.bouncycastle.util.encoders.Encoder
    public int encode(byte[] r5, int r6, int r7, java.io.OutputStream r8) throws java.io.IOException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r6
        L6:
            int r1 = r6 + r7
            if (r0 < r1) goto Ld
            int r7 = r7 * 2
            return r7
        Ld:
            r1 = r5[r0]
            r2 = r1 & 255(0xff, float:3.57E-43)
            byte[] r3 = r4.encodingTable
            int r2 = r2 >>> 4
            r2 = r3[r2]
            r8.write(r2)
            byte[] r2 = r4.encodingTable
            r1 = r1 & 15
            r1 = r2[r1]
            r8.write(r1)
            int r0 = r0 + 1
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.util.encoders.HexEncoder.encode(byte[], int, int, java.io.OutputStream):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.bouncycastle.util.encoders.Encoder
    public int decode(byte[] r5, int r6, int r7, java.io.OutputStream r8) throws java.io.IOException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r7 = r7 + r6
        L6:
            if (r7 > r6) goto L9
            goto L14
        L9:
            int r0 = r7 + (-1)
            r0 = r5[r0]
            char r0 = (char) r0
            boolean r0 = ignore(r0)
            if (r0 != 0) goto L5c
        L14:
            r0 = 0
        L15:
            if (r6 < r7) goto L18
            return r0
        L18:
            if (r6 >= r7) goto L27
            r1 = r5[r6]
            char r1 = (char) r1
            boolean r1 = ignore(r1)
            if (r1 != 0) goto L24
            goto L27
        L24:
            int r6 = r6 + 1
            goto L18
        L27:
            byte[] r1 = r4.decodingTable
            int r2 = r6 + 1
            r6 = r5[r6]
            r6 = r1[r6]
        L2f:
            if (r2 >= r7) goto L3e
            r1 = r5[r2]
            char r1 = (char) r1
            boolean r1 = ignore(r1)
            if (r1 != 0) goto L3b
            goto L3e
        L3b:
            int r2 = r2 + 1
            goto L2f
        L3e:
            byte[] r1 = r4.decodingTable
            int r3 = r2 + 1
            r2 = r5[r2]
            r1 = r1[r2]
            r2 = r6 | r1
            if (r2 < 0) goto L54
            int r6 = r6 << 4
            r6 = r6 | r1
            r8.write(r6)
            int r0 = r0 + 1
            r6 = r3
            goto L15
        L54:
            java.io.IOException r5 = new java.io.IOException
            java.lang.String r6 = "invalid characters encountered in Hex data"
            r5.<init>(r6)
            throw r5
        L5c:
            int r7 = r7 + (-1)
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.util.encoders.HexEncoder.decode(byte[], int, int, java.io.OutputStream):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.bouncycastle.util.encoders.Encoder
    public int decode(java.lang.String r7, java.io.OutputStream r8) throws java.io.IOException {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r7.length()
        L9:
            if (r0 > 0) goto Lc
            goto L18
        Lc:
            int r1 = r0 + (-1)
            char r1 = r7.charAt(r1)
            boolean r1 = ignore(r1)
            if (r1 != 0) goto L67
        L18:
            r1 = 0
            r2 = r1
        L1a:
            if (r1 < r0) goto L1d
            return r2
        L1d:
            if (r1 >= r0) goto L2d
            char r3 = r7.charAt(r1)
            boolean r3 = ignore(r3)
            if (r3 != 0) goto L2a
            goto L2d
        L2a:
            int r1 = r1 + 1
            goto L1d
        L2d:
            byte[] r3 = r6.decodingTable
            int r4 = r1 + 1
            char r1 = r7.charAt(r1)
            r1 = r3[r1]
        L37:
            if (r4 >= r0) goto L47
            char r3 = r7.charAt(r4)
            boolean r3 = ignore(r3)
            if (r3 != 0) goto L44
            goto L47
        L44:
            int r4 = r4 + 1
            goto L37
        L47:
            byte[] r3 = r6.decodingTable
            int r5 = r4 + 1
            char r4 = r7.charAt(r4)
            r3 = r3[r4]
            r4 = r1 | r3
            if (r4 < 0) goto L5f
            int r1 = r1 << 4
            r1 = r1 | r3
            r8.write(r1)
            int r2 = r2 + 1
            r1 = r5
            goto L1a
        L5f:
            java.io.IOException r7 = new java.io.IOException
            java.lang.String r8 = "invalid characters encountered in Hex string"
            r7.<init>(r8)
            throw r7
        L67:
            int r0 = r0 + (-1)
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.util.encoders.HexEncoder.decode(java.lang.String, java.io.OutputStream):int");
    }
}
