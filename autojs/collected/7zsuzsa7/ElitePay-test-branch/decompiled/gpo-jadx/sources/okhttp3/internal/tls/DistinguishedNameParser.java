package okhttp3.internal.tls;

/* JADX INFO: loaded from: classes2.dex */
final class DistinguishedNameParser {
    private int beg;
    private char[] chars;
    private int cur;
    private final String dn;
    private int end;
    private final int length;
    private int pos;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public DistinguishedNameParser(javax.security.auth.x500.X500Principal r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.lang.String r0 = "RFC2253"
            java.lang.String r2 = r2.getName(r0)
            r1.dn = r2
            int r2 = r2.length()
            r1.length = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.tls.DistinguishedNameParser.<init>(javax.security.auth.x500.X500Principal):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.String nextAT() {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.tls.DistinguishedNameParser.nextAT():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.String quotedAV() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.pos
            int r0 = r0 + 1
            r4.pos = r0
            r4.beg = r0
            r4.end = r0
        Lf:
            int r0 = r4.pos
            int r1 = r4.length
            if (r0 == r1) goto L5f
            char[] r1 = r4.chars
            char r2 = r1[r0]
            r3 = 34
            if (r2 != r3) goto L41
            int r0 = r0 + 1
            r4.pos = r0
        L21:
            int r0 = r4.pos
            int r1 = r4.length
            if (r0 >= r1) goto L34
            char[] r1 = r4.chars
            char r1 = r1[r0]
            r2 = 32
            if (r1 != r2) goto L34
            int r0 = r0 + 1
            r4.pos = r0
            goto L21
        L34:
            java.lang.String r0 = new java.lang.String
            char[] r1 = r4.chars
            int r2 = r4.beg
            int r3 = r4.end
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        L41:
            r0 = 92
            if (r2 != r0) goto L4e
            int r0 = r4.end
            char r2 = r4.getEscaped()
            r1[r0] = r2
            goto L52
        L4e:
            int r0 = r4.end
            r1[r0] = r2
        L52:
            int r0 = r4.pos
            int r0 = r0 + 1
            r4.pos = r0
            int r0 = r4.end
            int r0 = r0 + 1
            r4.end = r0
            goto Lf
        L5f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unexpected end of DN: "
            r1.<init>(r2)
            java.lang.String r2 = r4.dn
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.tls.DistinguishedNameParser.quotedAV():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.String hexAV() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.pos
            int r1 = r0 + 4
            int r2 = r6.length
            java.lang.String r3 = "Unexpected end of DN: "
            if (r1 >= r2) goto L9b
            r6.beg = r0
            int r0 = r0 + 1
            r6.pos = r0
        L15:
            int r0 = r6.pos
            int r1 = r6.length
            if (r0 == r1) goto L59
            char[] r1 = r6.chars
            char r2 = r1[r0]
            r4 = 43
            if (r2 == r4) goto L59
            r4 = 44
            if (r2 == r4) goto L59
            r4 = 59
            if (r2 != r4) goto L2c
            goto L59
        L2c:
            r4 = 32
            if (r2 != r4) goto L47
            r6.end = r0
            int r0 = r0 + 1
            r6.pos = r0
        L36:
            int r0 = r6.pos
            int r1 = r6.length
            if (r0 >= r1) goto L5b
            char[] r1 = r6.chars
            char r1 = r1[r0]
            if (r1 != r4) goto L5b
            int r0 = r0 + 1
            r6.pos = r0
            goto L36
        L47:
            r4 = 65
            if (r2 < r4) goto L54
            r4 = 70
            if (r2 > r4) goto L54
            int r2 = r2 + 32
            char r2 = (char) r2
            r1[r0] = r2
        L54:
            int r0 = r0 + 1
            r6.pos = r0
            goto L15
        L59:
            r6.end = r0
        L5b:
            int r0 = r6.end
            int r1 = r6.beg
            int r0 = r0 - r1
            r2 = 5
            if (r0 < r2) goto L86
            r2 = r0 & 1
            if (r2 == 0) goto L86
            int r2 = r0 / 2
            byte[] r3 = new byte[r2]
            int r1 = r1 + 1
            r4 = 0
        L6e:
            if (r4 >= r2) goto L7c
            int r5 = r6.getByte(r1)
            byte r5 = (byte) r5
            r3[r4] = r5
            int r1 = r1 + 2
            int r4 = r4 + 1
            goto L6e
        L7c:
            java.lang.String r1 = new java.lang.String
            char[] r2 = r6.chars
            int r3 = r6.beg
            r1.<init>(r2, r3, r0)
            return r1
        L86:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            java.lang.String r2 = r6.dn
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L9b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            java.lang.String r2 = r6.dn
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.tls.DistinguishedNameParser.hexAV():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.String escapedAV() {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r8.pos
            r8.beg = r0
            r8.end = r0
        Lb:
            int r0 = r8.pos
            int r1 = r8.length
            if (r0 < r1) goto L1e
            java.lang.String r0 = new java.lang.String
            char[] r1 = r8.chars
            int r2 = r8.beg
            int r3 = r8.end
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        L1e:
            char[] r1 = r8.chars
            char r2 = r1[r0]
            r3 = 44
            r4 = 43
            r5 = 59
            r6 = 32
            if (r2 == r6) goto L63
            if (r2 == r5) goto L56
            r5 = 92
            if (r2 == r5) goto L43
            if (r2 == r4) goto L56
            if (r2 == r3) goto L56
            int r3 = r8.end
            int r4 = r3 + 1
            r8.end = r4
            r1[r3] = r2
            int r0 = r0 + 1
            r8.pos = r0
            goto Lb
        L43:
            int r0 = r8.end
            int r2 = r0 + 1
            r8.end = r2
            char r2 = r8.getEscaped()
            r1[r0] = r2
            int r0 = r8.pos
            int r0 = r0 + 1
            r8.pos = r0
            goto Lb
        L56:
            java.lang.String r0 = new java.lang.String
            char[] r1 = r8.chars
            int r2 = r8.beg
            int r3 = r8.end
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        L63:
            int r2 = r8.end
            r8.cur = r2
            int r0 = r0 + 1
            r8.pos = r0
            int r0 = r2 + 1
            r8.end = r0
            r1[r2] = r6
        L71:
            int r0 = r8.pos
            int r1 = r8.length
            if (r0 >= r1) goto L8a
            char[] r2 = r8.chars
            char r7 = r2[r0]
            if (r7 != r6) goto L8a
            int r1 = r8.end
            int r7 = r1 + 1
            r8.end = r7
            r2[r1] = r6
            int r0 = r0 + 1
            r8.pos = r0
            goto L71
        L8a:
            if (r0 == r1) goto L96
            char[] r1 = r8.chars
            char r0 = r1[r0]
            if (r0 == r3) goto L96
            if (r0 == r4) goto L96
            if (r0 != r5) goto Lb
        L96:
            java.lang.String r0 = new java.lang.String
            char[] r1 = r8.chars
            int r2 = r8.beg
            int r3 = r8.cur
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.tls.DistinguishedNameParser.escapedAV():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private char getEscaped() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.pos
            int r0 = r0 + 1
            r3.pos = r0
            int r1 = r3.length
            if (r0 == r1) goto L36
            char[] r1 = r3.chars
            char r0 = r1[r0]
            r1 = 32
            if (r0 == r1) goto L35
            r1 = 37
            if (r0 == r1) goto L35
            r1 = 92
            if (r0 == r1) goto L35
            r1 = 95
            if (r0 == r1) goto L35
            r1 = 34
            if (r0 == r1) goto L35
            r1 = 35
            if (r0 == r1) goto L35
            switch(r0) {
                case 42: goto L35;
                case 43: goto L35;
                case 44: goto L35;
                default: goto L2e;
            }
        L2e:
            switch(r0) {
                case 59: goto L35;
                case 60: goto L35;
                case 61: goto L35;
                case 62: goto L35;
                default: goto L31;
            }
        L31:
            char r0 = r3.getUTF8()
        L35:
            return r0
        L36:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unexpected end of DN: "
            r1.<init>(r2)
            java.lang.String r2 = r3.dn
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.tls.DistinguishedNameParser.getEscaped():char");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private char getUTF8() {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r9.pos
            int r0 = r9.getByte(r0)
            int r1 = r9.pos
            r2 = 1
            int r1 = r1 + r2
            r9.pos = r1
            r1 = 128(0x80, float:1.8E-43)
            if (r0 >= r1) goto L17
            char r0 = (char) r0
            return r0
        L17:
            r3 = 192(0xc0, float:2.69E-43)
            r4 = 63
            if (r0 < r3) goto L67
            r3 = 247(0xf7, float:3.46E-43)
            if (r0 > r3) goto L67
            r3 = 223(0xdf, float:3.12E-43)
            if (r0 > r3) goto L29
            r0 = r0 & 31
            r3 = r2
            goto L34
        L29:
            r3 = 239(0xef, float:3.35E-43)
            if (r0 > r3) goto L31
            r0 = r0 & 15
            r3 = 2
            goto L34
        L31:
            r0 = r0 & 7
            r3 = 3
        L34:
            r5 = 0
        L35:
            if (r5 >= r3) goto L65
            int r6 = r9.pos
            int r7 = r6 + 1
            r9.pos = r7
            int r8 = r9.length
            if (r7 == r8) goto L64
            char[] r8 = r9.chars
            char r7 = r8[r7]
            r8 = 92
            if (r7 == r8) goto L4a
            goto L64
        L4a:
            int r6 = r6 + 2
            r9.pos = r6
            int r6 = r9.getByte(r6)
            int r7 = r9.pos
            int r7 = r7 + r2
            r9.pos = r7
            r7 = r6 & 192(0xc0, float:2.69E-43)
            if (r7 == r1) goto L5c
            return r4
        L5c:
            int r0 = r0 << 6
            r6 = r6 & 63
            int r0 = r0 + r6
            int r5 = r5 + 1
            goto L35
        L64:
            return r4
        L65:
            char r0 = (char) r0
            return r0
        L67:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.tls.DistinguishedNameParser.getUTF8():char");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int getByte(int r10) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r10 + 1
            int r1 = r9.length
            java.lang.String r2 = "Malformed DN: "
            if (r0 >= r1) goto L73
            char[] r1 = r9.chars
            char r10 = r1[r10]
            r3 = 70
            r4 = 102(0x66, float:1.43E-43)
            r5 = 65
            r6 = 57
            r7 = 97
            r8 = 48
            if (r10 < r8) goto L23
            if (r10 > r6) goto L23
            int r10 = r10 - r8
            goto L30
        L23:
            if (r10 < r7) goto L2a
            if (r10 > r4) goto L2a
            int r10 = r10 + (-87)
            goto L30
        L2a:
            if (r10 < r5) goto L5e
            if (r10 > r3) goto L5e
            int r10 = r10 + (-55)
        L30:
            char r0 = r1[r0]
            if (r0 < r8) goto L38
            if (r0 > r6) goto L38
            int r0 = r0 - r8
            goto L45
        L38:
            if (r0 < r7) goto L3f
            if (r0 > r4) goto L3f
            int r0 = r0 + (-87)
            goto L45
        L3f:
            if (r0 < r5) goto L49
            if (r0 > r3) goto L49
            int r0 = r0 + (-55)
        L45:
            int r10 = r10 << 4
            int r10 = r10 + r0
            return r10
        L49:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            java.lang.String r1 = r9.dn
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
        L5e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            java.lang.String r1 = r9.dn
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
        L73:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            java.lang.String r1 = r9.dn
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.tls.DistinguishedNameParser.getByte(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String findMostSpecific(java.lang.String r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r7.pos = r0
            r7.beg = r0
            r7.end = r0
            r7.cur = r0
            java.lang.String r0 = r7.dn
            char[] r0 = r0.toCharArray()
            r7.chars = r0
            java.lang.String r0 = r7.nextAT()
            r1 = 0
            if (r0 != 0) goto L1e
            return r1
        L1e:
            int r2 = r7.pos
            int r3 = r7.length
            if (r2 != r3) goto L25
            return r1
        L25:
            char[] r3 = r7.chars
            char r2 = r3[r2]
            r3 = 34
            r4 = 59
            r5 = 44
            r6 = 43
            if (r2 == r3) goto L4a
            r3 = 35
            if (r2 == r3) goto L45
            if (r2 == r6) goto L42
            if (r2 == r5) goto L42
            if (r2 == r4) goto L42
            java.lang.String r2 = r7.escapedAV()
            goto L4e
        L42:
            java.lang.String r2 = ""
            goto L4e
        L45:
            java.lang.String r2 = r7.hexAV()
            goto L4e
        L4a:
            java.lang.String r2 = r7.quotedAV()
        L4e:
            boolean r0 = r8.equalsIgnoreCase(r0)
            if (r0 == 0) goto L55
            return r2
        L55:
            int r0 = r7.pos
            int r2 = r7.length
            if (r0 < r2) goto L5c
            return r1
        L5c:
            char[] r2 = r7.chars
            char r2 = r2[r0]
            java.lang.String r3 = "Malformed DN: "
            if (r2 == r5) goto L7f
            if (r2 != r4) goto L67
            goto L7f
        L67:
            if (r2 != r6) goto L6a
            goto L7f
        L6a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r3)
            java.lang.String r1 = r7.dn
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
        L7f:
            int r0 = r0 + 1
            r7.pos = r0
            java.lang.String r0 = r7.nextAT()
            if (r0 == 0) goto L8a
            goto L1e
        L8a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r3)
            java.lang.String r1 = r7.dn
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.tls.DistinguishedNameParser.findMostSpecific(java.lang.String):java.lang.String");
    }
}
