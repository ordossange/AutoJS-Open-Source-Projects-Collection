package com.google.zxing.client.result;

/* JADX INFO: loaded from: classes.dex */
public final class SMSMMSResultParser extends ResultParser {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public SMSMMSResultParser() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.SMSMMSResultParser.<init>():void");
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
            com.google.zxing.client.result.SMSParsedResult r2 = r1.parse(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.SMSMMSResultParser.parse(com.google.zxing.Result):com.google.zxing.client.result.ParsedResult");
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
    public com.google.zxing.client.result.SMSParsedResult parse(com.google.zxing.Result r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r8 = getMassagedText(r8)
            java.lang.String r0 = "sms:"
            boolean r0 = r8.startsWith(r0)
            r1 = 0
            if (r0 != 0) goto L2b
            java.lang.String r0 = "SMS:"
            boolean r0 = r8.startsWith(r0)
            if (r0 != 0) goto L2b
            java.lang.String r0 = "mms:"
            boolean r0 = r8.startsWith(r0)
            if (r0 != 0) goto L2b
            java.lang.String r0 = "MMS:"
            boolean r0 = r8.startsWith(r0)
            if (r0 != 0) goto L2b
            return r1
        L2b:
            java.util.Map r0 = parseNameValuePairs(r8)
            r2 = 1
            if (r0 == 0) goto L4b
            boolean r3 = r0.isEmpty()
            if (r3 != 0) goto L4b
            java.lang.String r1 = "subject"
            java.lang.Object r1 = r0.get(r1)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r3 = "body"
            java.lang.Object r0 = r0.get(r3)
            java.lang.String r0 = (java.lang.String) r0
            r3 = r0
            r0 = r2
            goto L4d
        L4b:
            r0 = 0
            r3 = r1
        L4d:
            r4 = 63
            r5 = 4
            int r4 = r8.indexOf(r4, r5)
            if (r4 < 0) goto L5e
            if (r0 != 0) goto L59
            goto L5e
        L59:
            java.lang.String r8 = r8.substring(r5, r4)
            goto L62
        L5e:
            java.lang.String r8 = r8.substring(r5)
        L62:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r2)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>(r2)
            r2 = -1
        L6d:
            int r5 = r2 + 1
            r6 = 44
            int r6 = r8.indexOf(r6, r5)
            if (r6 <= r2) goto L80
            java.lang.String r2 = r8.substring(r5, r6)
            addNumberVia(r0, r4, r2)
            r2 = r6
            goto L6d
        L80:
            java.lang.String r8 = r8.substring(r5)
            addNumberVia(r0, r4, r8)
            com.google.zxing.client.result.SMSParsedResult r8 = new com.google.zxing.client.result.SMSParsedResult
            int r2 = r0.size()
            java.lang.String[] r2 = new java.lang.String[r2]
            java.lang.Object[] r0 = r0.toArray(r2)
            java.lang.String[] r0 = (java.lang.String[]) r0
            int r2 = r4.size()
            java.lang.String[] r2 = new java.lang.String[r2]
            java.lang.Object[] r2 = r4.toArray(r2)
            java.lang.String[] r2 = (java.lang.String[]) r2
            r8.<init>(r0, r2, r1, r3)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.SMSMMSResultParser.parse(com.google.zxing.Result):com.google.zxing.client.result.SMSParsedResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void addNumberVia(java.util.Collection<java.lang.String> r3, java.util.Collection<java.lang.String> r4, java.lang.String r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 59
            int r0 = r5.indexOf(r0)
            r1 = 0
            if (r0 >= 0) goto L15
            r3.add(r5)
            r4.add(r1)
            goto L33
        L15:
            r2 = 0
            java.lang.String r2 = r5.substring(r2, r0)
            r3.add(r2)
            int r0 = r0 + 1
            java.lang.String r3 = r5.substring(r0)
            java.lang.String r5 = "via="
            boolean r5 = r3.startsWith(r5)
            if (r5 == 0) goto L30
            r5 = 4
            java.lang.String r1 = r3.substring(r5)
        L30:
            r4.add(r1)
        L33:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.SMSMMSResultParser.addNumberVia(java.util.Collection, java.util.Collection, java.lang.String):void");
    }
}
