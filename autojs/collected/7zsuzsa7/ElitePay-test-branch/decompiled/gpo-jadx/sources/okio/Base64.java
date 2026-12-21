package okio;

/* JADX INFO: loaded from: classes2.dex */
final class Base64 {
    private static final byte[] MAP;
    private static final byte[] URL_MAP;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private Base64() {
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
        throw new UnsupportedOperationException("Method not decompiled: okio.Base64.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static byte[] decode(java.lang.String r15) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Base64.decode(java.lang.String):byte[]");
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
            r0 = 64
            byte[] r0 = new byte[r0]
            r0 = {x0018: FILL_ARRAY_DATA , data: [65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47} // fill-array
            okio.Base64.MAP = r0
            r0 = 64
            byte[] r0 = new byte[r0]
            r0 = {x003c: FILL_ARRAY_DATA , data: [65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95} // fill-array
            okio.Base64.URL_MAP = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Base64.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String encode(byte[] r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[] r0 = okio.Base64.MAP
            java.lang.String r1 = encode(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Base64.encode(byte[]):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String encodeUrl(byte[] r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[] r0 = okio.Base64.URL_MAP
            java.lang.String r1 = encode(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Base64.encodeUrl(byte[]):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String encode(byte[] r10, byte[] r11) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r10.length
            r1 = 2
            int r0 = r0 + r1
            int r0 = r0 / 3
            int r0 = r0 * 4
            byte[] r0 = new byte[r0]
            int r2 = r10.length
            int r3 = r10.length
            int r3 = r3 % 3
            int r2 = r2 - r3
            r3 = 0
            r4 = r3
        L15:
            if (r3 >= r2) goto L58
            int r5 = r4 + 1
            r6 = r10[r3]
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r6 = r6 >> r1
            r6 = r11[r6]
            r0[r4] = r6
            int r6 = r4 + 2
            r7 = r10[r3]
            r7 = r7 & 3
            int r7 = r7 << 4
            int r8 = r3 + 1
            r9 = r10[r8]
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r9 = r9 >> 4
            r7 = r7 | r9
            r7 = r11[r7]
            r0[r5] = r7
            int r5 = r4 + 3
            r7 = r10[r8]
            r7 = r7 & 15
            int r7 = r7 << r1
            int r8 = r3 + 2
            r9 = r10[r8]
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r9 = r9 >> 6
            r7 = r7 | r9
            r7 = r11[r7]
            r0[r6] = r7
            int r4 = r4 + 4
            r6 = r10[r8]
            r6 = r6 & 63
            r6 = r11[r6]
            r0[r5] = r6
            int r3 = r3 + 3
            goto L15
        L58:
            int r3 = r10.length
            int r3 = r3 % 3
            r5 = 61
            r6 = 1
            if (r3 == r6) goto L90
            if (r3 == r1) goto L63
            goto Lae
        L63:
            int r3 = r4 + 1
            r7 = r10[r2]
            r7 = r7 & 255(0xff, float:3.57E-43)
            int r7 = r7 >> r1
            r7 = r11[r7]
            r0[r4] = r7
            int r7 = r4 + 2
            r8 = r10[r2]
            r8 = r8 & 3
            int r8 = r8 << 4
            int r2 = r2 + r6
            r6 = r10[r2]
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r6 = r6 >> 4
            r6 = r6 | r8
            r6 = r11[r6]
            r0[r3] = r6
            int r4 = r4 + 3
            r10 = r10[r2]
            r10 = r10 & 15
            int r10 = r10 << r1
            r10 = r11[r10]
            r0[r7] = r10
            r0[r4] = r5
            goto Lae
        L90:
            int r3 = r4 + 1
            r6 = r10[r2]
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r1 = r6 >> 2
            r1 = r11[r1]
            r0[r4] = r1
            int r1 = r4 + 2
            r10 = r10[r2]
            r10 = r10 & 3
            int r10 = r10 << 4
            r10 = r11[r10]
            r0[r3] = r10
            int r4 = r4 + 3
            r0[r1] = r5
            r0[r4] = r5
        Lae:
            java.lang.String r10 = new java.lang.String     // Catch: java.io.UnsupportedEncodingException -> Lb6
            java.lang.String r11 = "US-ASCII"
            r10.<init>(r0, r11)     // Catch: java.io.UnsupportedEncodingException -> Lb6
            return r10
        Lb6:
            r10 = move-exception
            java.lang.AssertionError r11 = new java.lang.AssertionError
            r11.<init>(r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Base64.encode(byte[], byte[]):java.lang.String");
    }
}
