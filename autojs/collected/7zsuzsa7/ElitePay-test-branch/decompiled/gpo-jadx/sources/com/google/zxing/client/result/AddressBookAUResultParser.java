package com.google.zxing.client.result;

/* JADX INFO: loaded from: classes.dex */
public final class AddressBookAUResultParser extends ResultParser {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public AddressBookAUResultParser() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.AddressBookAUResultParser.<init>():void");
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.AddressBookAUResultParser.parse(com.google.zxing.Result):com.google.zxing.client.result.ParsedResult");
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
            java.lang.String r1 = "MEMORY"
            boolean r1 = r0.contains(r1)
            r2 = 0
            if (r1 == 0) goto L68
            java.lang.String r1 = "\r\n"
            boolean r1 = r0.contains(r1)
            if (r1 != 0) goto L1b
            goto L68
        L1b:
            java.lang.String r1 = "NAME1:"
            r3 = 13
            r4 = 1
            java.lang.String r1 = matchSinglePrefixedField(r1, r0, r3, r4)
            java.lang.String r5 = "NAME2:"
            java.lang.String r9 = matchSinglePrefixedField(r5, r0, r3, r4)
            java.lang.String r5 = "TEL"
            r6 = 3
            java.lang.String[] r10 = matchMultipleValuePrefix(r5, r6, r0, r4)
            java.lang.String r5 = "MAIL"
            java.lang.String[] r12 = matchMultipleValuePrefix(r5, r6, r0, r4)
            java.lang.String r5 = "MEMORY:"
            r6 = 0
            java.lang.String r15 = matchSinglePrefixedField(r5, r0, r3, r6)
            java.lang.String r5 = "ADD:"
            java.lang.String r0 = matchSinglePrefixedField(r5, r0, r3, r4)
            if (r0 != 0) goto L47
            goto L4b
        L47:
            java.lang.String[] r2 = new java.lang.String[r4]
            r2[r6] = r0
        L4b:
            r16 = r2
            com.google.zxing.client.result.AddressBookParsedResult r0 = new com.google.zxing.client.result.AddressBookParsedResult
            r6 = r0
            java.lang.String[] r7 = maybeWrap(r1)
            r21 = 0
            r22 = 0
            r8 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            return r0
        L68:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.AddressBookAUResultParser.parse(com.google.zxing.Result):com.google.zxing.client.result.AddressBookParsedResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String[] matchMultipleValuePrefix(java.lang.String r5, int r6, java.lang.String r7, boolean r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = 1
            r2 = r0
        L8:
            if (r1 > r6) goto L37
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.StringBuilder r3 = r3.append(r5)
            java.lang.StringBuilder r3 = r3.append(r1)
            r4 = 58
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r4 = 13
            java.lang.String r3 = matchSinglePrefixedField(r3, r7, r4, r8)
            if (r3 != 0) goto L2a
            goto L37
        L2a:
            if (r2 != 0) goto L31
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>(r6)
        L31:
            r2.add(r3)
            int r1 = r1 + 1
            goto L8
        L37:
            if (r2 != 0) goto L3a
            return r0
        L3a:
            int r5 = r2.size()
            java.lang.String[] r5 = new java.lang.String[r5]
            java.lang.Object[] r5 = r2.toArray(r5)
            java.lang.String[] r5 = (java.lang.String[]) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.AddressBookAUResultParser.matchMultipleValuePrefix(java.lang.String, int, java.lang.String, boolean):java.lang.String[]");
    }
}
