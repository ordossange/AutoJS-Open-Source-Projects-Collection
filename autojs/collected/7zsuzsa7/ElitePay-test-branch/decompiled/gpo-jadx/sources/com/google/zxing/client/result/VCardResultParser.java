package com.google.zxing.client.result;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class VCardResultParser extends ResultParser {
    private static final Pattern BEGIN_VCARD;
    private static final Pattern COMMA;
    private static final Pattern CR_LF_SPACE_TAB;
    private static final Pattern EQUALS;
    private static final Pattern NEWLINE_ESCAPE;
    private static final Pattern SEMICOLON;
    private static final Pattern SEMICOLON_OR_COMMA;
    private static final Pattern UNESCAPED_SEMICOLONS;
    private static final Pattern VCARD_ESCAPES;
    private static final Pattern VCARD_LIKE_DATE;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public VCardResultParser() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.VCardResultParser.<init>():void");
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
            com.google.zxing.client.result.AddressBookParsedResult r2 = r1.parse(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.VCardResultParser.parse(com.google.zxing.Result):com.google.zxing.client.result.ParsedResult");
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
            java.lang.String r0 = "BEGIN:VCARD"
            r1 = 2
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0, r1)
            com.google.zxing.client.result.VCardResultParser.BEGIN_VCARD = r0
            java.lang.String r0 = "\\d{4}-?\\d{2}-?\\d{2}"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.zxing.client.result.VCardResultParser.VCARD_LIKE_DATE = r0
            java.lang.String r0 = "\r\n[ \t]"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.zxing.client.result.VCardResultParser.CR_LF_SPACE_TAB = r0
            java.lang.String r0 = "\\\\[nN]"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.zxing.client.result.VCardResultParser.NEWLINE_ESCAPE = r0
            java.lang.String r0 = "\\\\([,;\\\\])"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.zxing.client.result.VCardResultParser.VCARD_ESCAPES = r0
            java.lang.String r0 = "="
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.zxing.client.result.VCardResultParser.EQUALS = r0
            java.lang.String r0 = ";"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.zxing.client.result.VCardResultParser.SEMICOLON = r0
            java.lang.String r0 = "(?<!\\\\);+"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.zxing.client.result.VCardResultParser.UNESCAPED_SEMICOLONS = r0
            java.lang.String r0 = ","
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.zxing.client.result.VCardResultParser.COMMA = r0
            java.lang.String r0 = "[;,]"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.zxing.client.result.VCardResultParser.SEMICOLON_OR_COMMA = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.VCardResultParser.<clinit>():void");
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
    public com.google.zxing.client.result.AddressBookParsedResult parse(com.google.zxing.Result r24) {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.VCardResultParser.parse(com.google.zxing.Result):com.google.zxing.client.result.AddressBookParsedResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.util.List<java.util.List<java.lang.String>> matchVCardPrefixedField(java.lang.CharSequence r16, java.lang.String r17, boolean r18, boolean r19) {
        /*
            Method dump skipped, instruction units count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.VCardResultParser.matchVCardPrefixedField(java.lang.CharSequence, java.lang.String, boolean, boolean):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String decodeQuotedPrintable(java.lang.CharSequence r8, java.lang.String r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r8.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream
            r2.<init>()
            r3 = 0
        L14:
            if (r3 >= r0) goto L56
            char r4 = r8.charAt(r3)
            r5 = 10
            if (r4 == r5) goto L53
            r6 = 13
            if (r4 == r6) goto L53
            r7 = 61
            if (r4 == r7) goto L2d
            maybeAppendFragment(r2, r9, r1)
            r1.append(r4)
            goto L53
        L2d:
            int r4 = r0 + (-2)
            if (r3 >= r4) goto L53
            int r4 = r3 + 1
            char r4 = r8.charAt(r4)
            if (r4 == r6) goto L53
            if (r4 == r5) goto L53
            int r3 = r3 + 2
            char r5 = r8.charAt(r3)
            int r4 = parseHexDigit(r4)
            int r5 = parseHexDigit(r5)
            if (r4 < 0) goto L53
            if (r5 < 0) goto L53
            int r4 = r4 << 4
            int r4 = r4 + r5
            r2.write(r4)
        L53:
            int r3 = r3 + 1
            goto L14
        L56:
            maybeAppendFragment(r2, r9, r1)
            java.lang.String r8 = r1.toString()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.VCardResultParser.decodeQuotedPrintable(java.lang.CharSequence, java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void maybeAppendFragment(java.io.ByteArrayOutputStream r3, java.lang.String r4, java.lang.StringBuilder r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.size()
            if (r0 <= 0) goto L33
            byte[] r0 = r3.toByteArray()
            java.lang.String r1 = "UTF-8"
            if (r4 != 0) goto L1d
            java.lang.String r4 = new java.lang.String
            java.nio.charset.Charset r1 = java.nio.charset.Charset.forName(r1)
            r4.<init>(r0, r1)
            goto L2d
        L1d:
            java.lang.String r2 = new java.lang.String     // Catch: java.io.UnsupportedEncodingException -> L24
            r2.<init>(r0, r4)     // Catch: java.io.UnsupportedEncodingException -> L24
            r4 = r2
            goto L2d
        L24:
            java.lang.String r4 = new java.lang.String
            java.nio.charset.Charset r1 = java.nio.charset.Charset.forName(r1)
            r4.<init>(r0, r1)
        L2d:
            r3.reset()
            r5.append(r4)
        L33:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.VCardResultParser.maybeAppendFragment(java.io.ByteArrayOutputStream, java.lang.String, java.lang.StringBuilder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.util.List<java.lang.String> matchSingleVCardPrefixedField(java.lang.CharSequence r1, java.lang.String r2, boolean r3, boolean r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r1 = matchVCardPrefixedField(r1, r2, r3, r4)
            if (r1 == 0) goto L1a
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L12
            goto L1a
        L12:
            r2 = 0
            java.lang.Object r1 = r1.get(r2)
            java.util.List r1 = (java.util.List) r1
            goto L1b
        L1a:
            r1 = 0
        L1b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.VCardResultParser.matchSingleVCardPrefixedField(java.lang.CharSequence, java.lang.String, boolean, boolean):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String toPrimaryValue(java.util.List<java.lang.String> r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r1 == 0) goto L16
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto Le
            goto L16
        Le:
            r0 = 0
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            goto L17
        L16:
            r1 = 0
        L17:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.VCardResultParser.toPrimaryValue(java.util.List):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String[] toPrimaryValues(java.util.Collection<java.util.List<java.lang.String>> r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 == 0) goto L47
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto Le
            goto L47
        Le:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r4.size()
            r0.<init>(r1)
            java.util.Iterator r1 = r4.iterator()
        L1b:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L3a
            java.lang.Object r2 = r1.next()
            java.util.List r2 = (java.util.List) r2
            r3 = 0
            java.lang.Object r2 = r2.get(r3)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L1b
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L1b
            r0.add(r2)
            goto L1b
        L3a:
            int r4 = r4.size()
            java.lang.String[] r4 = new java.lang.String[r4]
            java.lang.Object[] r4 = r0.toArray(r4)
            java.lang.String[] r4 = (java.lang.String[]) r4
            return r4
        L47:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.VCardResultParser.toPrimaryValues(java.util.Collection):java.lang.String[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String[] toTypes(java.util.Collection<java.util.List<java.lang.String>> r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r9 == 0) goto L67
            boolean r1 = r9.isEmpty()
            if (r1 == 0) goto Lf
            goto L67
        Lf:
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r9.size()
            r1.<init>(r2)
            java.util.Iterator r2 = r9.iterator()
        L1c:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L5a
            java.lang.Object r3 = r2.next()
            java.util.List r3 = (java.util.List) r3
            r4 = 1
        L29:
            int r5 = r3.size()
            if (r4 >= r5) goto L55
            java.lang.Object r5 = r3.get(r4)
            java.lang.String r5 = (java.lang.String) r5
            r6 = 61
            int r6 = r5.indexOf(r6)
            if (r6 >= 0) goto L3e
            goto L56
        L3e:
            r7 = 0
            java.lang.String r7 = r5.substring(r7, r6)
            java.lang.String r8 = "TYPE"
            boolean r7 = r8.equalsIgnoreCase(r7)
            if (r7 == 0) goto L52
            int r6 = r6 + 1
            java.lang.String r5 = r5.substring(r6)
            goto L56
        L52:
            int r4 = r4 + 1
            goto L29
        L55:
            r5 = r0
        L56:
            r1.add(r5)
            goto L1c
        L5a:
            int r9 = r9.size()
            java.lang.String[] r9 = new java.lang.String[r9]
            java.lang.Object[] r9 = r1.toArray(r9)
            java.lang.String[] r9 = (java.lang.String[]) r9
            return r9
        L67:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.VCardResultParser.toTypes(java.util.Collection):java.lang.String[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isLikeVCardDate(java.lang.CharSequence r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r1 == 0) goto L16
            java.util.regex.Pattern r0 = com.google.zxing.client.result.VCardResultParser.VCARD_LIKE_DATE
            java.util.regex.Matcher r1 = r0.matcher(r1)
            boolean r1 = r1.matches()
            if (r1 == 0) goto L14
            goto L16
        L14:
            r1 = 0
            goto L17
        L16:
            r1 = 1
        L17:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.VCardResultParser.isLikeVCardDate(java.lang.CharSequence):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void formatNames(java.lang.Iterable<java.util.List<java.lang.String>> r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r8 == 0) goto L64
            java.util.Iterator r8 = r8.iterator()
        Lb:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L64
            java.lang.Object r0 = r8.next()
            java.util.List r0 = (java.util.List) r0
            r1 = 0
            java.lang.Object r2 = r0.get(r1)
            java.lang.String r2 = (java.lang.String) r2
            r3 = 5
            java.lang.String[] r3 = new java.lang.String[r3]
            r4 = r1
            r5 = r4
        L23:
            r6 = 4
            if (r4 >= r6) goto L39
            r7 = 59
            int r7 = r2.indexOf(r7, r5)
            if (r7 < 0) goto L39
            java.lang.String r5 = r2.substring(r5, r7)
            r3[r4] = r5
            int r4 = r4 + 1
            int r5 = r7 + 1
            goto L23
        L39:
            java.lang.String r2 = r2.substring(r5)
            r3[r4] = r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r4 = 100
            r2.<init>(r4)
            r4 = 3
            maybeAppendComponent(r3, r4, r2)
            r4 = 1
            maybeAppendComponent(r3, r4, r2)
            r4 = 2
            maybeAppendComponent(r3, r4, r2)
            maybeAppendComponent(r3, r1, r2)
            maybeAppendComponent(r3, r6, r2)
            java.lang.String r2 = r2.toString()
            java.lang.String r2 = r2.trim()
            r0.set(r1, r2)
            goto Lb
        L64:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.VCardResultParser.formatNames(java.lang.Iterable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void maybeAppendComponent(java.lang.String[] r1, int r2, java.lang.StringBuilder r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r1[r2]
            if (r0 == 0) goto L1f
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L1f
            int r0 = r3.length()
            if (r0 <= 0) goto L1a
            r0 = 32
            r3.append(r0)
        L1a:
            r1 = r1[r2]
            r3.append(r1)
        L1f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.VCardResultParser.maybeAppendComponent(java.lang.String[], int, java.lang.StringBuilder):void");
    }
}
