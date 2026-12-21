package com.google.zxing.client.result;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class EmailAddressResultParser extends ResultParser {
    private static final Pattern COMMA;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public EmailAddressResultParser() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.EmailAddressResultParser.<init>():void");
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.EmailAddressResultParser.parse(com.google.zxing.Result):com.google.zxing.client.result.ParsedResult");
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
            java.lang.String r0 = ","
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.zxing.client.result.EmailAddressResultParser.COMMA = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.EmailAddressResultParser.<clinit>():void");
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
            java.lang.String r0 = "mailto:"
            boolean r0 = r11.startsWith(r0)
            r1 = 0
            if (r0 != 0) goto L28
            java.lang.String r0 = "MAILTO:"
            boolean r0 = r11.startsWith(r0)
            if (r0 == 0) goto L1b
            goto L28
        L1b:
            boolean r0 = com.google.zxing.client.result.EmailDoCoMoResultParser.isBasicallyValidEmailAddress(r11)
            if (r0 != 0) goto L22
            return r1
        L22:
            com.google.zxing.client.result.EmailAddressParsedResult r0 = new com.google.zxing.client.result.EmailAddressParsedResult
            r0.<init>(r11)
            return r0
        L28:
            r0 = 7
            java.lang.String r0 = r11.substring(r0)
            r2 = 63
            int r2 = r0.indexOf(r2)
            if (r2 < 0) goto L3a
            r3 = 0
            java.lang.String r0 = r0.substring(r3, r2)
        L3a:
            java.lang.String r0 = urlDecode(r0)
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L4b
            java.util.regex.Pattern r2 = com.google.zxing.client.result.EmailAddressResultParser.COMMA
            java.lang.String[] r0 = r2.split(r0)
            goto L4c
        L4b:
            r0 = r1
        L4c:
            java.util.Map r11 = parseNameValuePairs(r11)
            if (r11 == 0) goto L9c
            if (r0 != 0) goto L64
            java.lang.String r2 = "to"
            java.lang.Object r2 = r11.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L64
            java.util.regex.Pattern r0 = com.google.zxing.client.result.EmailAddressResultParser.COMMA
            java.lang.String[] r0 = r0.split(r2)
        L64:
            java.lang.String r2 = "cc"
            java.lang.Object r2 = r11.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L75
            java.util.regex.Pattern r3 = com.google.zxing.client.result.EmailAddressResultParser.COMMA
            java.lang.String[] r2 = r3.split(r2)
            goto L76
        L75:
            r2 = r1
        L76:
            java.lang.String r3 = "bcc"
            java.lang.Object r3 = r11.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto L86
            java.util.regex.Pattern r1 = com.google.zxing.client.result.EmailAddressResultParser.COMMA
            java.lang.String[] r1 = r1.split(r3)
        L86:
            java.lang.String r3 = "subject"
            java.lang.Object r3 = r11.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r4 = "body"
            java.lang.Object r11 = r11.get(r4)
            java.lang.String r11 = (java.lang.String) r11
            r9 = r11
            r5 = r0
            r7 = r1
            r6 = r2
            r8 = r3
            goto La1
        L9c:
            r5 = r0
            r6 = r1
            r7 = r6
            r8 = r7
            r9 = r8
        La1:
            com.google.zxing.client.result.EmailAddressParsedResult r11 = new com.google.zxing.client.result.EmailAddressParsedResult
            r4 = r11
            r4.<init>(r5, r6, r7, r8, r9)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.EmailAddressResultParser.parse(com.google.zxing.Result):com.google.zxing.client.result.EmailAddressParsedResult");
    }
}
