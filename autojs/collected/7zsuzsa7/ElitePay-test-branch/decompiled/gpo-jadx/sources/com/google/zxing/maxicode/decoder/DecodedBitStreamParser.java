package com.google.zxing.maxicode.decoder;

import java.text.NumberFormat;

/* JADX INFO: loaded from: classes2.dex */
final class DecodedBitStreamParser {
    private static final char ECI = 65530;
    private static final char FS = 28;
    private static final char GS = 29;
    private static final char LATCHA = 65527;
    private static final char LATCHB = 65528;
    private static final char LOCK = 65529;
    private static final NumberFormat NINE_DIGITS;
    private static final char NS = 65531;
    private static final char PAD = 65532;
    private static final char RS = 30;
    private static final String[] SETS;
    private static final char SHIFTA = 65520;
    private static final char SHIFTB = 65521;
    private static final char SHIFTC = 65522;
    private static final char SHIFTD = 65523;
    private static final char SHIFTE = 65524;
    private static final char THREESHIFTA = 65526;
    private static final NumberFormat THREE_DIGITS;
    private static final char TWOSHIFTA = 65525;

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
            java.text.DecimalFormat r0 = new java.text.DecimalFormat
            java.lang.String r1 = "000000000"
            r0.<init>(r1)
            com.google.zxing.maxicode.decoder.DecodedBitStreamParser.NINE_DIGITS = r0
            java.text.DecimalFormat r0 = new java.text.DecimalFormat
            java.lang.String r1 = "000"
            r0.<init>(r1)
            com.google.zxing.maxicode.decoder.DecodedBitStreamParser.THREE_DIGITS = r0
            r0 = 6
            java.lang.String[] r0 = new java.lang.String[r0]
            r1 = 0
            java.lang.String r2 = "\nABCDEFGHIJKLMNOPQRSTUVWXYZ\ufffa\u001c\u001d\u001e\ufffb ￼\"#$%&'()*+,-./0123456789:\ufff1\ufff2\ufff3\ufff4\ufff8"
            r0[r1] = r2
            r1 = 1
            java.lang.String r2 = "`abcdefghijklmnopqrstuvwxyz\ufffa\u001c\u001d\u001e\ufffb{￼}~\u007f;<=>?[\\]^_ ,./:@!|￼\ufff5\ufff6￼\ufff0\ufff2\ufff3\ufff4\ufff7"
            r0[r1] = r2
            r1 = 2
            java.lang.String r2 = "ÀÁÂÃÄÅÆÇÈÉÊËÌÍÎÏÐÑÒÓÔÕÖ×ØÙÚ\ufffa\u001c\u001d\u001eÛÜÝÞßª¬±²³µ¹º¼½¾\u0080\u0081\u0082\u0083\u0084\u0085\u0086\u0087\u0088\u0089\ufff7 \ufff9\ufff3\ufff4\ufff8"
            r0[r1] = r2
            r1 = 3
            java.lang.String r2 = "àáâãäåæçèéêëìíîïðñòóôõö÷øùú\ufffa\u001c\u001d\u001e\ufffbûüýþÿ¡¨«¯°´·¸»¿\u008a\u008b\u008c\u008d\u008e\u008f\u0090\u0091\u0092\u0093\u0094\ufff7 \ufff2\ufff9\ufff4\ufff8"
            r0[r1] = r2
            r1 = 4
            java.lang.String r2 = "\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\ufffa￼￼\u001b\ufffb\u001c\u001d\u001e\u001f\u009f ¢£¤¥¦§©\u00ad®¶\u0095\u0096\u0097\u0098\u0099\u009a\u009b\u009c\u009d\u009e\ufff7 \ufff2\ufff3\ufff9\ufff8"
            r0[r1] = r2
            r1 = 5
            java.lang.String r2 = "\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./0123456789:;<=>?"
            r0[r1] = r2
            com.google.zxing.maxicode.decoder.DecodedBitStreamParser.SETS = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.maxicode.decoder.DecodedBitStreamParser.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private DecodedBitStreamParser() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.maxicode.decoder.DecodedBitStreamParser.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static com.google.zxing.common.DecoderResult decode(byte[] r7, int r8) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.maxicode.decoder.DecodedBitStreamParser.decode(byte[], int):com.google.zxing.common.DecoderResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int getBit(int r1, byte[] r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = r1 + (-1)
            int r0 = r1 / 6
            r2 = r2[r0]
            int r1 = r1 % 6
            int r1 = 5 - r1
            r0 = 1
            int r1 = r0 << r1
            r1 = r1 & r2
            if (r1 != 0) goto L16
            r0 = 0
        L16:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.maxicode.decoder.DecodedBitStreamParser.getBit(int, byte[]):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int getInt(byte[] r4, byte[] r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.length
            if (r0 == 0) goto L1d
            r0 = 0
            r1 = r0
        La:
            int r2 = r5.length
            if (r0 >= r2) goto L1c
            r2 = r5[r0]
            int r2 = getBit(r2, r4)
            int r3 = r5.length
            int r3 = r3 - r0
            int r3 = r3 + (-1)
            int r2 = r2 << r3
            int r1 = r1 + r2
            int r0 = r0 + 1
            goto La
        L1c:
            return r1
        L1d:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.maxicode.decoder.DecodedBitStreamParser.getInt(byte[], byte[]):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int getCountry(byte[] r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 10
            byte[] r0 = new byte[r0]
            r0 = {x0012: FILL_ARRAY_DATA , data: [53, 54, 43, 44, 45, 46, 47, 48, 37, 38} // fill-array
            int r1 = getInt(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.maxicode.decoder.DecodedBitStreamParser.getCountry(byte[]):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int getServiceClass(byte[] r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 10
            byte[] r0 = new byte[r0]
            r0 = {x0012: FILL_ARRAY_DATA , data: [55, 56, 57, 58, 59, 60, 49, 50, 51, 52} // fill-array
            int r1 = getInt(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.maxicode.decoder.DecodedBitStreamParser.getServiceClass(byte[]):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int getPostCode2Length(byte[] r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x0010: FILL_ARRAY_DATA , data: [39, 40, 41, 42, 31, 32} // fill-array
            int r1 = getInt(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.maxicode.decoder.DecodedBitStreamParser.getPostCode2Length(byte[]):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int getPostCode2(byte[] r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 30
            byte[] r0 = new byte[r0]
            r0 = {x0012: FILL_ARRAY_DATA , data: [33, 34, 35, 36, 25, 26, 27, 28, 29, 30, 19, 20, 21, 22, 23, 24, 13, 14, 15, 16, 17, 18, 7, 8, 9, 10, 11, 12, 1, 2} // fill-array
            int r1 = getInt(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.maxicode.decoder.DecodedBitStreamParser.getPostCode2(byte[]):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String getPostCode3(byte[] r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String[] r0 = com.google.zxing.maxicode.decoder.DecodedBitStreamParser.SETS
            r1 = 0
            r2 = r0[r1]
            r3 = 6
            byte[] r4 = new byte[r3]
            r4 = {x007c: FILL_ARRAY_DATA , data: [39, 40, 41, 42, 31, 32} // fill-array
            int r4 = getInt(r9, r4)
            char r2 = r2.charAt(r4)
            r4 = r0[r1]
            byte[] r5 = new byte[r3]
            r5 = {x0084: FILL_ARRAY_DATA , data: [33, 34, 35, 36, 25, 26} // fill-array
            int r5 = getInt(r9, r5)
            char r4 = r4.charAt(r5)
            r5 = r0[r1]
            byte[] r6 = new byte[r3]
            r6 = {x008c: FILL_ARRAY_DATA , data: [27, 28, 29, 30, 19, 20} // fill-array
            int r6 = getInt(r9, r6)
            char r5 = r5.charAt(r6)
            r6 = r0[r1]
            byte[] r7 = new byte[r3]
            r7 = {x0094: FILL_ARRAY_DATA , data: [21, 22, 23, 24, 13, 14} // fill-array
            int r7 = getInt(r9, r7)
            char r6 = r6.charAt(r7)
            r7 = r0[r1]
            byte[] r8 = new byte[r3]
            r8 = {x009c: FILL_ARRAY_DATA , data: [15, 16, 17, 18, 7, 8} // fill-array
            int r8 = getInt(r9, r8)
            char r7 = r7.charAt(r8)
            r0 = r0[r1]
            byte[] r8 = new byte[r3]
            r8 = {x00a4: FILL_ARRAY_DATA , data: [9, 10, 11, 12, 1, 2} // fill-array
            int r9 = getInt(r9, r8)
            char r9 = r0.charAt(r9)
            char[] r0 = new char[r3]
            r0[r1] = r2
            r1 = 1
            r0[r1] = r4
            r1 = 2
            r0[r1] = r5
            r1 = 3
            r0[r1] = r6
            r1 = 4
            r0[r1] = r7
            r1 = 5
            r0[r1] = r9
            java.lang.String r9 = java.lang.String.valueOf(r0)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.maxicode.decoder.DecodedBitStreamParser.getPostCode3(byte[]):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String getMessage(byte[] r12, int r13, int r14) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = -1
            r2 = 0
            r3 = r13
            r5 = r1
            r4 = r2
            r6 = r4
        L10:
            int r7 = r13 + r14
            r8 = 1
            if (r3 >= r7) goto L6d
            java.lang.String[] r7 = com.google.zxing.maxicode.decoder.DecodedBitStreamParser.SETS
            r7 = r7[r4]
            r9 = r12[r3]
            char r7 = r7.charAt(r9)
            switch(r7) {
                case 65520: goto L5e;
                case 65521: goto L5e;
                case 65522: goto L5e;
                case 65523: goto L5e;
                case 65524: goto L5e;
                case 65525: goto L5a;
                case 65526: goto L58;
                case 65527: goto L56;
                case 65528: goto L53;
                case 65529: goto L51;
                case 65530: goto L22;
                case 65531: goto L26;
                default: goto L22;
            }
        L22:
            r0.append(r7)
            goto L65
        L26:
            int r7 = r3 + 1
            r7 = r12[r7]
            int r7 = r7 << 24
            int r9 = r3 + 2
            r9 = r12[r9]
            int r9 = r9 << 18
            int r7 = r7 + r9
            int r9 = r3 + 3
            r9 = r12[r9]
            int r9 = r9 << 12
            int r7 = r7 + r9
            int r9 = r3 + 4
            r9 = r12[r9]
            int r9 = r9 << 6
            int r7 = r7 + r9
            int r3 = r3 + 5
            r9 = r12[r3]
            int r7 = r7 + r9
            java.text.NumberFormat r9 = com.google.zxing.maxicode.decoder.DecodedBitStreamParser.NINE_DIGITS
            long r10 = (long) r7
            java.lang.String r7 = r9.format(r10)
            r0.append(r7)
            goto L65
        L51:
            r5 = r1
            goto L65
        L53:
            r5 = r1
            r4 = r8
            goto L65
        L56:
            r5 = r1
            goto L5c
        L58:
            r5 = 3
            goto L5b
        L5a:
            r5 = 2
        L5b:
            r6 = r4
        L5c:
            r4 = r2
            goto L65
        L5e:
            r5 = 65520(0xfff0, float:9.1813E-41)
            int r7 = r7 - r5
            r6 = r4
            r4 = r7
            r5 = r8
        L65:
            int r7 = r5 + (-1)
            if (r5 != 0) goto L6a
            r4 = r6
        L6a:
            int r3 = r3 + r8
            r5 = r7
            goto L10
        L6d:
            int r12 = r0.length()
            if (r12 <= 0) goto L8a
            int r12 = r0.length()
            int r12 = r12 - r8
            char r12 = r0.charAt(r12)
            r13 = 65532(0xfffc, float:9.183E-41)
            if (r12 != r13) goto L8a
            int r12 = r0.length()
            int r12 = r12 - r8
            r0.setLength(r12)
            goto L6d
        L8a:
            java.lang.String r12 = r0.toString()
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.maxicode.decoder.DecodedBitStreamParser.getMessage(byte[], int, int):java.lang.String");
    }
}
