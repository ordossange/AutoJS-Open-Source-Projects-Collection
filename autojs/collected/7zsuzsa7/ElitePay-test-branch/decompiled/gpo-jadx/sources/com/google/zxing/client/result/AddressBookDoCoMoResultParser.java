package com.google.zxing.client.result;

/* JADX INFO: loaded from: classes.dex */
public final class AddressBookDoCoMoResultParser extends AbstractDoCoMoResultParser {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public AddressBookDoCoMoResultParser() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.AddressBookDoCoMoResultParser.<init>():void");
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.AddressBookDoCoMoResultParser.parse(com.google.zxing.Result):com.google.zxing.client.result.ParsedResult");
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
            r23 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = getMassagedText(r24)
            java.lang.String r1 = "MECARD:"
            boolean r1 = r0.startsWith(r1)
            r2 = 0
            if (r1 != 0) goto L13
            return r2
        L13:
            java.lang.String r1 = "N:"
            r3 = 1
            java.lang.String[] r1 = matchDoCoMoPrefixedField(r1, r0, r3)
            if (r1 != 0) goto L1d
            return r2
        L1d:
            r4 = 0
            r1 = r1[r4]
            java.lang.String r1 = parseName(r1)
            java.lang.String r5 = "SOUND:"
            java.lang.String r9 = matchSingleDoCoMoPrefixedField(r5, r0, r3)
            java.lang.String r5 = "TEL:"
            java.lang.String[] r10 = matchDoCoMoPrefixedField(r5, r0, r3)
            java.lang.String r5 = "EMAIL:"
            java.lang.String[] r12 = matchDoCoMoPrefixedField(r5, r0, r3)
            java.lang.String r5 = "NOTE:"
            java.lang.String r15 = matchSingleDoCoMoPrefixedField(r5, r0, r4)
            java.lang.String r4 = "ADR:"
            java.lang.String[] r16 = matchDoCoMoPrefixedField(r4, r0, r3)
            java.lang.String r4 = "BDAY:"
            java.lang.String r4 = matchSingleDoCoMoPrefixedField(r4, r0, r3)
            r5 = 8
            boolean r5 = isStringOfDigits(r4, r5)
            if (r5 != 0) goto L53
            r19 = r2
            goto L55
        L53:
            r19 = r4
        L55:
            java.lang.String r2 = "URL:"
            java.lang.String[] r21 = matchDoCoMoPrefixedField(r2, r0, r3)
            java.lang.String r2 = "ORG:"
            java.lang.String r18 = matchSingleDoCoMoPrefixedField(r2, r0, r3)
            com.google.zxing.client.result.AddressBookParsedResult r0 = new com.google.zxing.client.result.AddressBookParsedResult
            r6 = r0
            java.lang.String[] r7 = maybeWrap(r1)
            r20 = 0
            r22 = 0
            r8 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r17 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.AddressBookDoCoMoResultParser.parse(com.google.zxing.Result):com.google.zxing.client.result.AddressBookParsedResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String parseName(java.lang.String r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 44
            int r0 = r3.indexOf(r0)
            if (r0 < 0) goto L2f
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            int r2 = r0 + 1
            java.lang.String r2 = r3.substring(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            r2 = 32
            java.lang.StringBuilder r1 = r1.append(r2)
            r2 = 0
            java.lang.String r3 = r3.substring(r2, r0)
            java.lang.StringBuilder r3 = r1.append(r3)
            java.lang.String r3 = r3.toString()
        L2f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.AddressBookDoCoMoResultParser.parseName(java.lang.String):java.lang.String");
    }
}
