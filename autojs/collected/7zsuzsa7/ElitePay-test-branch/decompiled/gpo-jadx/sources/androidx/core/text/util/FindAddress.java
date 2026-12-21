package androidx.core.text.util;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
class FindAddress {
    private static final String HOUSE_COMPONENT = "(?:one|[0-9]+([a-z](?=[^a-z]|$)|st|nd|rd|th)?)";
    private static final String HOUSE_END = "(?=[,\"'\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029]|$)";
    private static final String HOUSE_POST_DELIM = ",\"'\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029";
    private static final String HOUSE_PRE_DELIM = ":,\"'\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029";
    private static final int MAX_ADDRESS_LINES = 5;
    private static final int MAX_ADDRESS_WORDS = 14;
    private static final int MAX_LOCATION_NAME_DISTANCE = 5;
    private static final int MIN_ADDRESS_WORDS = 4;
    private static final String NL = "\n\u000b\f\r\u0085\u2028\u2029";
    private static final String SP = "\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000";
    private static final String WORD_DELIM = ",*•\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029";
    private static final String WORD_END = "(?=[,*•\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029]|$)";
    private static final String WS = "\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029";
    private static final int kMaxAddressNameWordLength = 25;
    private static final Pattern sHouseNumberRe;
    private static final Pattern sLocationNameRe;
    private static final Pattern sStateRe;
    private static final ZipRange[] sStateZipCodeRanges;
    private static final Pattern sSuffixedNumberRe;
    private static final Pattern sWordRe;
    private static final Pattern sZipCodeRe;

    private static class ZipRange {
        int mException1;
        int mException2;
        int mHigh;
        int mLow;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        ZipRange(int r2, int r3, int r4, int r5) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.mLow = r2
                r1.mHigh = r3
                r1.mException1 = r4
                r1.mException2 = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.FindAddress.ZipRange.<init>(int, int, int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        boolean matches(java.lang.String r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 2
                r1 = 0
                java.lang.String r3 = r3.substring(r1, r0)
                int r3 = java.lang.Integer.parseInt(r3)
                int r0 = r2.mLow
                if (r0 > r3) goto L17
                int r0 = r2.mHigh
                if (r3 <= r0) goto L1f
            L17:
                int r0 = r2.mException1
                if (r3 == r0) goto L1f
                int r0 = r2.mException2
                if (r3 != r0) goto L20
            L1f:
                r1 = 1
            L20:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.FindAddress.ZipRange.matches(java.lang.String):boolean");
        }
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
            Method dump skipped, instruction units count: 730
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.FindAddress.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean checkHouseNumber(java.lang.String r5) {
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
            if (r1 >= r3) goto L1d
            char r3 = r5.charAt(r1)
            boolean r3 = java.lang.Character.isDigit(r3)
            if (r3 == 0) goto L1a
            int r2 = r2 + 1
        L1a:
            int r1 = r1 + 1
            goto L8
        L1d:
            r1 = 5
            if (r2 <= r1) goto L21
            return r0
        L21:
            java.util.regex.Pattern r1 = androidx.core.text.util.FindAddress.sSuffixedNumberRe
            java.util.regex.Matcher r5 = r1.matcher(r5)
            boolean r1 = r5.find()
            r2 = 1
            if (r1 == 0) goto L80
            java.lang.String r1 = r5.group(r2)
            int r1 = java.lang.Integer.parseInt(r1)
            if (r1 != 0) goto L39
            return r0
        L39:
            r0 = 2
            java.lang.String r5 = r5.group(r0)
            java.util.Locale r3 = java.util.Locale.getDefault()
            java.lang.String r5 = r5.toLowerCase(r3)
            int r3 = r1 % 10
            java.lang.String r4 = "th"
            if (r3 == r2) goto L72
            if (r3 == r0) goto L64
            r0 = 3
            if (r3 == r0) goto L56
            boolean r5 = r5.equals(r4)
            return r5
        L56:
            int r1 = r1 % 100
            r0 = 13
            if (r1 != r0) goto L5d
            goto L5f
        L5d:
            java.lang.String r4 = "rd"
        L5f:
            boolean r5 = r5.equals(r4)
            return r5
        L64:
            int r1 = r1 % 100
            r0 = 12
            if (r1 != r0) goto L6b
            goto L6d
        L6b:
            java.lang.String r4 = "nd"
        L6d:
            boolean r5 = r5.equals(r4)
            return r5
        L72:
            int r1 = r1 % 100
            r0 = 11
            if (r1 != r0) goto L79
            goto L7b
        L79:
            java.lang.String r4 = "st"
        L7b:
            boolean r5 = r5.equals(r4)
            return r5
        L80:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.FindAddress.checkHouseNumber(java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.util.regex.MatchResult matchHouseNumber(java.lang.String r3, int r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r4 <= 0) goto L18
            int r1 = r4 + (-1)
            char r1 = r3.charAt(r1)
            java.lang.String r2 = ":,\"'\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029"
            int r1 = r2.indexOf(r1)
            r2 = -1
            if (r1 != r2) goto L18
            return r0
        L18:
            java.util.regex.Pattern r1 = androidx.core.text.util.FindAddress.sHouseNumberRe
            java.util.regex.Matcher r1 = r1.matcher(r3)
            int r3 = r3.length()
            java.util.regex.Matcher r3 = r1.region(r4, r3)
            boolean r4 = r3.lookingAt()
            if (r4 == 0) goto L3c
            java.util.regex.MatchResult r3 = r3.toMatchResult()
            r4 = 0
            java.lang.String r4 = r3.group(r4)
            boolean r4 = checkHouseNumber(r4)
            if (r4 == 0) goto L3c
            return r3
        L3c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.FindAddress.matchHouseNumber(java.lang.String, int):java.util.regex.MatchResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.util.regex.MatchResult matchState(java.lang.String r3, int r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r4 <= 0) goto L18
            int r1 = r4 + (-1)
            char r1 = r3.charAt(r1)
            java.lang.String r2 = ",*•\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029"
            int r1 = r2.indexOf(r1)
            r2 = -1
            if (r1 != r2) goto L18
            return r0
        L18:
            java.util.regex.Pattern r1 = androidx.core.text.util.FindAddress.sStateRe
            java.util.regex.Matcher r1 = r1.matcher(r3)
            int r3 = r3.length()
            java.util.regex.Matcher r3 = r1.region(r4, r3)
            boolean r4 = r3.lookingAt()
            if (r4 == 0) goto L30
            java.util.regex.MatchResult r0 = r3.toMatchResult()
        L30:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.FindAddress.matchState(java.lang.String, int):java.util.regex.MatchResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isValidZipCode(java.lang.String r3, java.util.regex.MatchResult r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r4 != 0) goto L9
            return r0
        L9:
            int r1 = r4.groupCount()
        Ld:
            if (r1 <= 0) goto L1b
            int r2 = r1 + (-1)
            java.lang.String r1 = r4.group(r1)
            if (r1 == 0) goto L19
            r1 = r2
            goto L1b
        L19:
            r1 = r2
            goto Ld
        L1b:
            java.util.regex.Pattern r4 = androidx.core.text.util.FindAddress.sZipCodeRe
            java.util.regex.Matcher r4 = r4.matcher(r3)
            boolean r4 = r4.matches()
            if (r4 == 0) goto L32
            androidx.core.text.util.FindAddress$ZipRange[] r4 = androidx.core.text.util.FindAddress.sStateZipCodeRanges
            r4 = r4[r1]
            boolean r3 = r4.matches(r3)
            if (r3 == 0) goto L32
            r0 = 1
        L32:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.FindAddress.isValidZipCode(java.lang.String, java.util.regex.MatchResult):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean isValidZipCode(java.lang.String r1, java.lang.String r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.util.regex.MatchResult r2 = matchState(r2, r0)
            boolean r1 = isValidZipCode(r1, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.FindAddress.isValidZipCode(java.lang.String, java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean isValidZipCode(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.regex.Pattern r0 = androidx.core.text.util.FindAddress.sZipCodeRe
            java.util.regex.Matcher r1 = r0.matcher(r1)
            boolean r1 = r1.matches()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.FindAddress.isValidZipCode(java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean isValidLocationName(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.regex.Pattern r0 = androidx.core.text.util.FindAddress.sLocationNameRe
            java.util.regex.Matcher r1 = r0.matcher(r1)
            boolean r1 = r1.matches()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.FindAddress.isValidLocationName(java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int attemptMatch(java.lang.String r13, java.util.regex.MatchResult r14) {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.FindAddress.attemptMatch(java.lang.String, java.util.regex.MatchResult):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.lang.String findAddress(java.lang.String r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.regex.Pattern r0 = androidx.core.text.util.FindAddress.sHouseNumberRe
            java.util.regex.Matcher r0 = r0.matcher(r4)
            r1 = 0
            r2 = r1
        Ld:
            boolean r2 = r0.find(r2)
            if (r2 == 0) goto L33
            java.lang.String r2 = r0.group(r1)
            boolean r2 = checkHouseNumber(r2)
            if (r2 == 0) goto L2e
            int r2 = r0.start()
            int r3 = attemptMatch(r4, r0)
            if (r3 <= 0) goto L2c
            java.lang.String r4 = r4.substring(r2, r3)
            return r4
        L2c:
            int r2 = -r3
            goto Ld
        L2e:
            int r2 = r0.end()
            goto Ld
        L33:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.FindAddress.findAddress(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private FindAddress() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.FindAddress.<init>():void");
    }
}
