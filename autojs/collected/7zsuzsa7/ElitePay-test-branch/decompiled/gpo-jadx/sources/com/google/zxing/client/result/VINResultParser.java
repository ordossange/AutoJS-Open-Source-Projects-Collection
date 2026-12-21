package com.google.zxing.client.result;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class VINResultParser extends ResultParser {
    private static final Pattern AZ09;
    private static final Pattern IOQ;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public VINResultParser() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.VINResultParser.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.client.result.ResultParser
    public /* bridge */ /* synthetic */ com.google.zxing.client.result.ParsedResult parse(com.google.zxing.Result r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.client.result.VINParsedResult r2 = r1.parse(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.VINResultParser.parse(com.google.zxing.Result):com.google.zxing.client.result.ParsedResult");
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
            java.lang.String r0 = "[IOQ]"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.zxing.client.result.VINResultParser.IOQ = r0
            java.lang.String r0 = "[A-Z0-9]{17}"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.zxing.client.result.VINResultParser.AZ09 = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.VINResultParser.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.client.result.ResultParser
    public com.google.zxing.client.result.VINParsedResult parse(com.google.zxing.Result r14) {
        /*
            r13 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.BarcodeFormat r0 = r14.getBarcodeFormat()
            com.google.zxing.BarcodeFormat r1 = com.google.zxing.BarcodeFormat.CODE_39
            r2 = 0
            if (r0 == r1) goto Lf
            return r2
        Lf:
            java.lang.String r14 = r14.getText()
            java.util.regex.Pattern r0 = com.google.zxing.client.result.VINResultParser.IOQ
            java.util.regex.Matcher r14 = r0.matcher(r14)
            java.lang.String r0 = ""
            java.lang.String r14 = r14.replaceAll(r0)
            java.lang.String r4 = r14.trim()
            java.util.regex.Pattern r14 = com.google.zxing.client.result.VINResultParser.AZ09
            java.util.regex.Matcher r14 = r14.matcher(r4)
            boolean r14 = r14.matches()
            if (r14 != 0) goto L30
            return r2
        L30:
            boolean r14 = checkChecksum(r4)     // Catch: java.lang.IllegalArgumentException -> L6e
            if (r14 != 0) goto L37
            return r2
        L37:
            r14 = 0
            r0 = 3
            java.lang.String r5 = r4.substring(r14, r0)     // Catch: java.lang.IllegalArgumentException -> L6e
            com.google.zxing.client.result.VINParsedResult r14 = new com.google.zxing.client.result.VINParsedResult     // Catch: java.lang.IllegalArgumentException -> L6e
            r1 = 9
            java.lang.String r6 = r4.substring(r0, r1)     // Catch: java.lang.IllegalArgumentException -> L6e
            r3 = 17
            java.lang.String r7 = r4.substring(r1, r3)     // Catch: java.lang.IllegalArgumentException -> L6e
            java.lang.String r8 = countryCode(r5)     // Catch: java.lang.IllegalArgumentException -> L6e
            r3 = 8
            java.lang.String r9 = r4.substring(r0, r3)     // Catch: java.lang.IllegalArgumentException -> L6e
            char r0 = r4.charAt(r1)     // Catch: java.lang.IllegalArgumentException -> L6e
            int r10 = modelYear(r0)     // Catch: java.lang.IllegalArgumentException -> L6e
            r0 = 10
            char r11 = r4.charAt(r0)     // Catch: java.lang.IllegalArgumentException -> L6e
            r0 = 11
            java.lang.String r12 = r4.substring(r0)     // Catch: java.lang.IllegalArgumentException -> L6e
            r3 = r14
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.IllegalArgumentException -> L6e
            return r14
        L6e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.VINResultParser.parse(com.google.zxing.Result):com.google.zxing.client.result.VINParsedResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean checkChecksum(java.lang.CharSequence r5) {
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
            int r3 = r5.length()
            if (r1 >= r3) goto L20
            int r3 = r1 + 1
            int r4 = vinPositionWeight(r3)
            char r1 = r5.charAt(r1)
            int r1 = vinCharValue(r1)
            int r4 = r4 * r1
            int r2 = r2 + r4
            r1 = r3
            goto L8
        L20:
            r1 = 8
            char r5 = r5.charAt(r1)
            int r2 = r2 % 11
            char r1 = checkChar(r2)
            if (r5 != r1) goto L2f
            r0 = 1
        L2f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.VINResultParser.checkChecksum(java.lang.CharSequence):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int vinCharValue(char r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 65
            r1 = 73
            if (r2 < r0) goto L10
            if (r2 > r1) goto L10
            int r2 = r2 + (-64)
            return r2
        L10:
            r0 = 74
            if (r2 < r0) goto L1a
            r0 = 82
            if (r2 > r0) goto L1a
            int r2 = r2 - r1
            return r2
        L1a:
            r0 = 83
            if (r2 < r0) goto L25
            r0 = 90
            if (r2 > r0) goto L25
            int r2 = r2 + (-81)
            return r2
        L25:
            r0 = 48
            if (r2 < r0) goto L2f
            r1 = 57
            if (r2 > r1) goto L2f
            int r2 = r2 - r0
            return r2
        L2f:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.VINResultParser.vinCharValue(char):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int vinPositionWeight(int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r1 = 9
            if (r3 < r0) goto Lf
            r0 = 7
            if (r3 > r0) goto Lf
            int r1 = r1 - r3
            return r1
        Lf:
            r0 = 8
            r2 = 10
            if (r3 != r0) goto L16
            return r2
        L16:
            if (r3 != r1) goto L1a
            r3 = 0
            return r3
        L1a:
            if (r3 < r2) goto L23
            r0 = 17
            if (r3 > r0) goto L23
            int r3 = 19 - r3
            return r3
        L23:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            r3.<init>()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.VINResultParser.vinPositionWeight(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static char checkChar(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 10
            if (r1 >= r0) goto Ld
            int r1 = r1 + 48
            char r1 = (char) r1
            return r1
        Ld:
            if (r1 != r0) goto L12
            r1 = 88
            return r1
        L12:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.VINResultParser.checkChar(int):char");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int modelYear(char r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 69
            if (r1 < r0) goto L10
            r0 = 72
            if (r1 > r0) goto L10
            int r1 = r1 + 1915
            return r1
        L10:
            r0 = 74
            if (r1 < r0) goto L1b
            r0 = 78
            if (r1 > r0) goto L1b
            int r1 = r1 + 1914
            return r1
        L1b:
            r0 = 80
            if (r1 != r0) goto L22
            r1 = 1993(0x7c9, float:2.793E-42)
            return r1
        L22:
            r0 = 82
            if (r1 < r0) goto L2d
            r0 = 84
            if (r1 > r0) goto L2d
            int r1 = r1 + 1912
            return r1
        L2d:
            r0 = 86
            if (r1 < r0) goto L38
            r0 = 89
            if (r1 > r0) goto L38
            int r1 = r1 + 1911
            return r1
        L38:
            r0 = 49
            if (r1 < r0) goto L43
            r0 = 57
            if (r1 > r0) goto L43
            int r1 = r1 + 1952
            return r1
        L43:
            r0 = 65
            if (r1 < r0) goto L4e
            r0 = 68
            if (r1 > r0) goto L4e
            int r1 = r1 + 1945
            return r1
        L4e:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.VINResultParser.modelYear(char):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String countryCode(java.lang.CharSequence r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            char r0 = r10.charAt(r0)
            r1 = 1
            char r10 = r10.charAt(r1)
            r1 = 69
            r2 = 51
            r3 = 57
            r4 = 65
            if (r0 == r3) goto L8e
            r5 = 84
            java.lang.String r6 = "DE"
            r7 = 83
            if (r0 == r7) goto L7e
            r8 = 90
            r9 = 82
            if (r0 == r8) goto L77
            r8 = 87
            switch(r0) {
                case 49: goto L74;
                case 50: goto L71;
                case 51: goto L6a;
                case 52: goto L74;
                case 53: goto L74;
                default: goto L2c;
            }
        L2c:
            switch(r0) {
                case 74: goto L63;
                case 75: goto L5a;
                case 76: goto L57;
                case 77: goto L50;
                default: goto L2f;
            }
        L2f:
            switch(r0) {
                case 86: goto L40;
                case 87: goto L3f;
                case 88: goto L34;
                default: goto L32;
            }
        L32:
            goto L99
        L34:
            r0 = 48
            if (r10 == r0) goto L3c
            if (r10 < r2) goto L99
            if (r10 > r3) goto L99
        L3c:
            java.lang.String r10 = "RU"
            return r10
        L3f:
            return r6
        L40:
            r0 = 70
            if (r10 < r0) goto L49
            if (r10 > r9) goto L49
            java.lang.String r10 = "FR"
            return r10
        L49:
            if (r10 < r7) goto L99
            if (r10 > r8) goto L99
            java.lang.String r10 = "ES"
            return r10
        L50:
            if (r10 < r4) goto L99
            if (r10 > r1) goto L99
            java.lang.String r10 = "IN"
            return r10
        L57:
            java.lang.String r10 = "CN"
            return r10
        L5a:
            r0 = 76
            if (r10 < r0) goto L99
            if (r10 > r9) goto L99
            java.lang.String r10 = "KO"
            return r10
        L63:
            if (r10 < r4) goto L99
            if (r10 > r5) goto L99
            java.lang.String r10 = "JP"
            return r10
        L6a:
            if (r10 < r4) goto L99
            if (r10 > r8) goto L99
            java.lang.String r10 = "MX"
            return r10
        L71:
            java.lang.String r10 = "CA"
            return r10
        L74:
            java.lang.String r10 = "US"
            return r10
        L77:
            if (r10 < r4) goto L99
            if (r10 > r9) goto L99
            java.lang.String r10 = "IT"
            return r10
        L7e:
            if (r10 < r4) goto L87
            r0 = 77
            if (r10 > r0) goto L87
            java.lang.String r10 = "UK"
            return r10
        L87:
            r0 = 78
            if (r10 < r0) goto L99
            if (r10 > r5) goto L99
            return r6
        L8e:
            if (r10 < r4) goto L92
            if (r10 <= r1) goto L96
        L92:
            if (r10 < r2) goto L99
            if (r10 > r3) goto L99
        L96:
            java.lang.String r10 = "BR"
            return r10
        L99:
            r10 = 0
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.VINResultParser.countryCode(java.lang.CharSequence):java.lang.String");
    }
}
