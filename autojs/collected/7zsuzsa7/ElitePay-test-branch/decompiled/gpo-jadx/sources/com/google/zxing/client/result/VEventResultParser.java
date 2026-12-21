package com.google.zxing.client.result;

/* JADX INFO: loaded from: classes.dex */
public final class VEventResultParser extends ResultParser {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public VEventResultParser() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.VEventResultParser.<init>():void");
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
            com.google.zxing.client.result.CalendarParsedResult r2 = r1.parse(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.VEventResultParser.parse(com.google.zxing.Result):com.google.zxing.client.result.ParsedResult");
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
    public com.google.zxing.client.result.CalendarParsedResult parse(com.google.zxing.Result r18) {
        /*
            r17 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = getMassagedText(r18)
            java.lang.String r1 = "BEGIN:VEVENT"
            int r1 = r0.indexOf(r1)
            r2 = 0
            if (r1 >= 0) goto L13
            return r2
        L13:
            java.lang.String r1 = "SUMMARY"
            r3 = 1
            java.lang.String r5 = matchSingleVCardPrefixedField(r1, r0, r3)
            java.lang.String r1 = "DTSTART"
            java.lang.String r6 = matchSingleVCardPrefixedField(r1, r0, r3)
            if (r6 != 0) goto L23
            return r2
        L23:
            java.lang.String r1 = "DTEND"
            java.lang.String r7 = matchSingleVCardPrefixedField(r1, r0, r3)
            java.lang.String r1 = "DURATION"
            java.lang.String r8 = matchSingleVCardPrefixedField(r1, r0, r3)
            java.lang.String r1 = "LOCATION"
            java.lang.String r9 = matchSingleVCardPrefixedField(r1, r0, r3)
            java.lang.String r1 = "ORGANIZER"
            java.lang.String r1 = matchSingleVCardPrefixedField(r1, r0, r3)
            java.lang.String r10 = stripMailto(r1)
            java.lang.String r1 = "ATTENDEE"
            java.lang.String[] r11 = matchVCardPrefixedField(r1, r0, r3)
            r1 = 0
            if (r11 == 0) goto L57
            r4 = r1
        L49:
            int r12 = r11.length
            if (r4 >= r12) goto L57
            r12 = r11[r4]
            java.lang.String r12 = stripMailto(r12)
            r11[r4] = r12
            int r4 = r4 + 1
            goto L49
        L57:
            java.lang.String r4 = "DESCRIPTION"
            java.lang.String r12 = matchSingleVCardPrefixedField(r4, r0, r3)
            java.lang.String r4 = "GEO"
            java.lang.String r0 = matchSingleVCardPrefixedField(r4, r0, r3)
            if (r0 != 0) goto L6a
            r0 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            r13 = r0
            r15 = r13
            goto L85
        L6a:
            r4 = 59
            int r4 = r0.indexOf(r4)
            if (r4 >= 0) goto L73
            return r2
        L73:
            java.lang.String r1 = r0.substring(r1, r4)     // Catch: java.lang.Throwable -> L8c
            double r13 = java.lang.Double.parseDouble(r1)     // Catch: java.lang.Throwable -> L8c
            int r4 = r4 + r3
            java.lang.String r0 = r0.substring(r4)     // Catch: java.lang.Throwable -> L8c
            double r0 = java.lang.Double.parseDouble(r0)     // Catch: java.lang.Throwable -> L8c
            r15 = r0
        L85:
            com.google.zxing.client.result.CalendarParsedResult r0 = new com.google.zxing.client.result.CalendarParsedResult
            r4 = r0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r15)
            return r0
        L8c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.VEventResultParser.parse(com.google.zxing.Result):com.google.zxing.client.result.CalendarParsedResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String matchSingleVCardPrefixedField(java.lang.CharSequence r1, java.lang.String r2, boolean r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.util.List r1 = com.google.zxing.client.result.VCardResultParser.matchSingleVCardPrefixedField(r1, r2, r3, r0)
            if (r1 == 0) goto L1a
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L13
            goto L1a
        L13:
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            goto L1b
        L1a:
            r1 = 0
        L1b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.VEventResultParser.matchSingleVCardPrefixedField(java.lang.CharSequence, java.lang.String, boolean):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String[] matchVCardPrefixedField(java.lang.CharSequence r3, java.lang.String r4, boolean r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.util.List r3 = com.google.zxing.client.result.VCardResultParser.matchVCardPrefixedField(r3, r4, r5, r0)
            if (r3 == 0) goto L2e
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L13
            goto L2e
        L13:
            int r4 = r3.size()
            java.lang.String[] r5 = new java.lang.String[r4]
            r1 = r0
        L1a:
            if (r1 >= r4) goto L2d
            java.lang.Object r2 = r3.get(r1)
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r2 = r2.get(r0)
            java.lang.String r2 = (java.lang.String) r2
            r5[r1] = r2
            int r1 = r1 + 1
            goto L1a
        L2d:
            return r5
        L2e:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.VEventResultParser.matchVCardPrefixedField(java.lang.CharSequence, java.lang.String, boolean):java.lang.String[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String stripMailto(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r1 == 0) goto L1c
            java.lang.String r0 = "mailto:"
            boolean r0 = r1.startsWith(r0)
            if (r0 != 0) goto L17
            java.lang.String r0 = "MAILTO:"
            boolean r0 = r1.startsWith(r0)
            if (r0 == 0) goto L1c
        L17:
            r0 = 7
            java.lang.String r1 = r1.substring(r0)
        L1c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.VEventResultParser.stripMailto(java.lang.String):java.lang.String");
    }
}
