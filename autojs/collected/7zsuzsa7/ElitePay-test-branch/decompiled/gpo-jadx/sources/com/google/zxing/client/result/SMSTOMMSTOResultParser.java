package com.google.zxing.client.result;

/* JADX INFO: loaded from: classes.dex */
public final class SMSTOMMSTOResultParser extends ResultParser {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public SMSTOMMSTOResultParser() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.SMSTOMMSTOResultParser.<init>():void");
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.SMSTOMMSTOResultParser.parse(com.google.zxing.Result):com.google.zxing.client.result.ParsedResult");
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
    public com.google.zxing.client.result.SMSParsedResult parse(com.google.zxing.Result r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r5 = getMassagedText(r5)
            java.lang.String r0 = "smsto:"
            boolean r0 = r5.startsWith(r0)
            r1 = 0
            if (r0 != 0) goto L2b
            java.lang.String r0 = "SMSTO:"
            boolean r0 = r5.startsWith(r0)
            if (r0 != 0) goto L2b
            java.lang.String r0 = "mmsto:"
            boolean r0 = r5.startsWith(r0)
            if (r0 != 0) goto L2b
            java.lang.String r0 = "MMSTO:"
            boolean r0 = r5.startsWith(r0)
            if (r0 != 0) goto L2b
            return r1
        L2b:
            r0 = 6
            java.lang.String r5 = r5.substring(r0)
            r0 = 58
            int r0 = r5.indexOf(r0)
            if (r0 < 0) goto L44
            int r2 = r0 + 1
            java.lang.String r2 = r5.substring(r2)
            r3 = 0
            java.lang.String r5 = r5.substring(r3, r0)
            goto L45
        L44:
            r2 = r1
        L45:
            com.google.zxing.client.result.SMSParsedResult r0 = new com.google.zxing.client.result.SMSParsedResult
            r0.<init>(r5, r1, r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.SMSTOMMSTOResultParser.parse(com.google.zxing.Result):com.google.zxing.client.result.SMSParsedResult");
    }
}
