package com.google.zxing.client.result;

/* JADX INFO: loaded from: classes.dex */
public final class SMTPResultParser extends ResultParser {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public SMTPResultParser() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.SMTPResultParser.<init>():void");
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
            com.google.zxing.client.result.EmailAddressParsedResult r2 = r1.parse(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.SMTPResultParser.parse(com.google.zxing.Result):com.google.zxing.client.result.ParsedResult");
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
    public com.google.zxing.client.result.EmailAddressParsedResult parse(com.google.zxing.Result r11) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r11 = getMassagedText(r11)
            java.lang.String r0 = "smtp:"
            boolean r0 = r11.startsWith(r0)
            r1 = 0
            if (r0 != 0) goto L1b
            java.lang.String r0 = "SMTP:"
            boolean r0 = r11.startsWith(r0)
            if (r0 != 0) goto L1b
            return r1
        L1b:
            r0 = 5
            java.lang.String r11 = r11.substring(r0)
            r0 = 58
            int r2 = r11.indexOf(r0)
            r3 = 0
            if (r2 < 0) goto L49
            int r4 = r2 + 1
            java.lang.String r4 = r11.substring(r4)
            java.lang.String r11 = r11.substring(r3, r2)
            int r0 = r4.indexOf(r0)
            if (r0 < 0) goto L46
            int r1 = r0 + 1
            java.lang.String r1 = r4.substring(r1)
            java.lang.String r0 = r4.substring(r3, r0)
            r8 = r0
            r9 = r1
            goto L4b
        L46:
            r9 = r1
            r8 = r4
            goto L4b
        L49:
            r8 = r1
            r9 = r8
        L4b:
            com.google.zxing.client.result.EmailAddressParsedResult r0 = new com.google.zxing.client.result.EmailAddressParsedResult
            r1 = 1
            java.lang.String[] r5 = new java.lang.String[r1]
            r5[r3] = r11
            r6 = 0
            r7 = 0
            r4 = r0
            r4.<init>(r5, r6, r7, r8, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.SMTPResultParser.parse(com.google.zxing.Result):com.google.zxing.client.result.EmailAddressParsedResult");
    }
}
