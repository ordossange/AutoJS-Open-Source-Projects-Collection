package org.bouncycastle.util;

/* JADX INFO: loaded from: classes2.dex */
public final class Strings {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Strings() {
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
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.util.Strings.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String fromUTF8ByteArray(byte[] r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r0
            r2 = r1
        L8:
            int r3 = r9.length
            r4 = 192(0xc0, float:2.69E-43)
            r5 = 224(0xe0, float:3.14E-43)
            r6 = 240(0xf0, float:3.36E-43)
            if (r1 < r3) goto La3
            char[] r3 = new char[r2]
            r1 = r0
        L14:
            int r2 = r9.length
            if (r0 < r2) goto L1d
            java.lang.String r9 = new java.lang.String
            r9.<init>(r3)
            return r9
        L1d:
            r2 = r9[r0]
            r7 = r2 & 240(0xf0, float:3.36E-43)
            if (r7 != r6) goto L59
            r2 = r2 & 3
            int r2 = r2 << 18
            int r7 = r0 + 1
            r7 = r9[r7]
            r7 = r7 & 63
            int r7 = r7 << 12
            r2 = r2 | r7
            int r7 = r0 + 2
            r7 = r9[r7]
            r7 = r7 & 63
            int r7 = r7 << 6
            r2 = r2 | r7
            int r7 = r0 + 3
            r7 = r9[r7]
            r7 = r7 & 63
            r2 = r2 | r7
            r7 = 65536(0x10000, float:9.1835E-41)
            int r2 = r2 - r7
            int r7 = r2 >> 10
            r8 = 55296(0xd800, float:7.7486E-41)
            r7 = r7 | r8
            char r7 = (char) r7
            r2 = r2 & 1023(0x3ff, float:1.434E-42)
            r8 = 56320(0xdc00, float:7.8921E-41)
            r2 = r2 | r8
            char r2 = (char) r2
            int r8 = r1 + 1
            r3[r1] = r7
            int r0 = r0 + 4
            r1 = r8
            goto L9c
        L59:
            r7 = r2 & 224(0xe0, float:3.14E-43)
            if (r7 != r5) goto L75
            r2 = r2 & 15
            int r2 = r2 << 12
            int r7 = r0 + 1
            r7 = r9[r7]
            r7 = r7 & 63
            int r7 = r7 << 6
            r2 = r2 | r7
            int r7 = r0 + 2
            r7 = r9[r7]
            r7 = r7 & 63
            r2 = r2 | r7
            char r2 = (char) r2
            int r0 = r0 + 3
            goto L9c
        L75:
            r7 = r2 & 208(0xd0, float:2.91E-43)
            r8 = 208(0xd0, float:2.91E-43)
            if (r7 != r8) goto L8a
            r2 = r2 & 31
            int r2 = r2 << 6
            int r7 = r0 + 1
            r7 = r9[r7]
        L83:
            r7 = r7 & 63
            r2 = r2 | r7
            char r2 = (char) r2
            int r0 = r0 + 2
            goto L9c
        L8a:
            r7 = r2 & 192(0xc0, float:2.69E-43)
            if (r7 != r4) goto L97
            r2 = r2 & 31
            int r2 = r2 << 6
            int r7 = r0 + 1
            r7 = r9[r7]
            goto L83
        L97:
            r2 = r2 & 255(0xff, float:3.57E-43)
            char r2 = (char) r2
            int r0 = r0 + 1
        L9c:
            int r7 = r1 + 1
            r3[r1] = r2
            r1 = r7
            goto L14
        La3:
            int r3 = r2 + 1
            r7 = r9[r1]
            r8 = r7 & 240(0xf0, float:3.36E-43)
            if (r8 != r6) goto Lb1
            int r2 = r2 + 2
            int r1 = r1 + 4
            goto L8
        Lb1:
            r2 = r7 & 224(0xe0, float:3.14E-43)
            if (r2 != r5) goto Lba
            int r1 = r1 + 3
        Lb7:
            r2 = r3
            goto L8
        Lba:
            r2 = r7 & 192(0xc0, float:2.69E-43)
            if (r2 != r4) goto Lc1
            int r1 = r1 + 2
            goto Lb7
        Lc1:
            int r1 = r1 + 1
            goto Lb7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.util.Strings.fromUTF8ByteArray(byte[]):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static byte[] toUTF8ByteArray(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            char[] r1 = r1.toCharArray()
            byte[] r1 = toUTF8ByteArray(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.util.Strings.toUTF8ByteArray(java.lang.String):byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static byte[] toUTF8ByteArray(char[] r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>()
            toUTF8ByteArray(r1, r0)     // Catch: java.io.IOException -> L12
            byte[] r1 = r0.toByteArray()
            return r1
        L12:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "cannot encode string to byte array!"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.util.Strings.toUTF8ByteArray(char[]):byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void toUTF8ByteArray(char[] r6, java.io.OutputStream r7) throws java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            int r1 = r6.length
            if (r0 < r1) goto La
            return
        La:
            char r1 = r6[r0]
            r2 = 128(0x80, float:1.8E-43)
            if (r1 >= r2) goto L14
            r7.write(r1)
            goto L87
        L14:
            r3 = 2048(0x800, float:2.87E-42)
            if (r1 >= r3) goto L26
            int r3 = r1 >> 6
            r3 = r3 | 192(0xc0, float:2.69E-43)
            r7.write(r3)
            r1 = r1 & 63
            r1 = r1 | r2
            r7.write(r1)
            goto L87
        L26:
            r3 = 55296(0xd800, float:7.7486E-41)
            if (r1 < r3) goto L72
            r3 = 57343(0xdfff, float:8.0355E-41)
            if (r1 > r3) goto L72
            int r0 = r0 + 1
            int r3 = r6.length
            java.lang.String r4 = "invalid UTF-16 codepoint"
            if (r0 >= r3) goto L6c
            char r3 = r6[r0]
            r5 = 56319(0xdbff, float:7.892E-41)
            if (r1 > r5) goto L66
            r1 = r1 & 1023(0x3ff, float:1.434E-42)
            int r1 = r1 << 10
            r3 = r3 & 1023(0x3ff, float:1.434E-42)
            r1 = r1 | r3
            r3 = 65536(0x10000, float:9.1835E-41)
            int r1 = r1 + r3
            int r3 = r1 >> 18
            r3 = r3 | 240(0xf0, float:3.36E-43)
            r7.write(r3)
            int r3 = r1 >> 12
            r3 = r3 & 63
            r3 = r3 | r2
            r7.write(r3)
            int r3 = r1 >> 6
            r3 = r3 & 63
            r3 = r3 | r2
            r7.write(r3)
            r1 = r1 & 63
            r1 = r1 | r2
            r7.write(r1)
            goto L87
        L66:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r4)
            throw r6
        L6c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r4)
            throw r6
        L72:
            int r3 = r1 >> 12
            r3 = r3 | 224(0xe0, float:3.14E-43)
            r7.write(r3)
            int r3 = r1 >> 6
            r3 = r3 & 63
            r3 = r3 | r2
            r7.write(r3)
            r1 = r1 & 63
            r1 = r1 | r2
            r7.write(r1)
        L87:
            int r0 = r0 + 1
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.util.Strings.toUTF8ByteArray(char[], java.io.OutputStream):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String toUpperCase(java.lang.String r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            char[] r0 = r5.toCharArray()
            r1 = 0
            r2 = r1
        Lb:
            int r3 = r0.length
            if (r1 != r3) goto L16
            if (r2 == 0) goto L15
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0)
        L15:
            return r5
        L16:
            char r3 = r0[r1]
            r4 = 97
            if (r4 > r3) goto L26
            r4 = 122(0x7a, float:1.71E-43)
            if (r4 < r3) goto L26
            int r3 = r3 + (-32)
            char r2 = (char) r3
            r0[r1] = r2
            r2 = 1
        L26:
            int r1 = r1 + 1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.util.Strings.toUpperCase(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String toLowerCase(java.lang.String r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            char[] r0 = r5.toCharArray()
            r1 = 0
            r2 = r1
        Lb:
            int r3 = r0.length
            if (r1 != r3) goto L16
            if (r2 == 0) goto L15
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0)
        L15:
            return r5
        L16:
            char r3 = r0[r1]
            r4 = 65
            if (r4 > r3) goto L26
            r4 = 90
            if (r4 < r3) goto L26
            int r3 = r3 + 32
            char r2 = (char) r3
            r0[r1] = r2
            r2 = 1
        L26:
            int r1 = r1 + 1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.util.Strings.toLowerCase(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static byte[] toByteArray(char[] r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.length
            byte[] r1 = new byte[r0]
            r2 = 0
        L9:
            if (r2 != r0) goto Lc
            return r1
        Lc:
            char r3 = r4[r2]
            byte r3 = (byte) r3
            r1[r2] = r3
            int r2 = r2 + 1
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.util.Strings.toByteArray(char[]):byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static byte[] toByteArray(java.lang.String r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.length()
            byte[] r1 = new byte[r0]
            r2 = 0
        Lc:
            if (r2 != r0) goto Lf
            return r1
        Lf:
            char r3 = r4.charAt(r2)
            byte r3 = (byte) r3
            r1[r2] = r3
            int r2 = r2 + 1
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.util.Strings.toByteArray(java.lang.String):byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String fromByteArray(byte[] r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = new java.lang.String
            char[] r1 = asCharArray(r1)
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.util.Strings.fromByteArray(byte[]):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static char[] asCharArray(byte[] r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.length
            char[] r1 = new char[r0]
            r2 = 0
        L9:
            if (r2 != r0) goto Lc
            return r1
        Lc:
            r3 = r4[r2]
            r3 = r3 & 255(0xff, float:3.57E-43)
            char r3 = (char) r3
            r1[r2] = r3
            int r2 = r2 + 1
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.util.Strings.asCharArray(byte[]):char[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String[] split(java.lang.String r5, char r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Vector r0 = new java.util.Vector
            r0.<init>()
            r1 = 1
        Lb:
            r2 = 0
            if (r1 != 0) goto L22
            int r3 = r0.size()
            java.lang.String[] r4 = new java.lang.String[r3]
        L14:
            if (r2 != r3) goto L17
            return r4
        L17:
            java.lang.Object r5 = r0.elementAt(r2)
            java.lang.String r5 = (java.lang.String) r5
            r4[r2] = r5
            int r2 = r2 + 1
            goto L14
        L22:
            int r3 = r5.indexOf(r6)
            if (r3 <= 0) goto L36
            java.lang.String r2 = r5.substring(r2, r3)
            r0.addElement(r2)
            int r3 = r3 + 1
            java.lang.String r5 = r5.substring(r3)
            goto Lb
        L36:
            r0.addElement(r5)
            r1 = r2
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.util.Strings.split(java.lang.String, char):java.lang.String[]");
    }
}
