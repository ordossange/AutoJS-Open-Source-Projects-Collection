package org.apache.commons.lang3.time;

/* JADX INFO: loaded from: classes2.dex */
public class DurationFormatUtils {
    static final Object H;
    public static final String ISO_EXTENDED_FORMAT_PATTERN = "'P'yyyy'Y'M'M'd'DT'H'H'm'M's.SSS'S'";
    static final Object M;
    static final Object S;
    static final Object d;
    static final Object m;
    static final Object s;
    static final Object y;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public DurationFormatUtils() {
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
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.DurationFormatUtils.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String formatDurationHMS(long r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "HH:mm:ss.SSS"
            java.lang.String r1 = formatDuration(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.DurationFormatUtils.formatDurationHMS(long):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String formatDurationISO(long r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "'P'yyyy'Y'M'M'd'DT'H'H'm'M's.SSS'S'"
            r1 = 0
            java.lang.String r2 = formatDuration(r2, r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.DurationFormatUtils.formatDurationISO(long):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String formatDuration(long r1, java.lang.String r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            java.lang.String r1 = formatDuration(r1, r3, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.DurationFormatUtils.formatDuration(long, java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String formatDuration(long r23, java.lang.String r25, boolean r26) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.lang.String r6 = "durationMillis must not be negative"
            r0 = 0
            r4 = r23
            org.apache.commons.lang3.Validate.inclusiveBetween(r0, r2, r4, r6)
            org.apache.commons.lang3.time.DurationFormatUtils$Token[] r7 = lexx(r25)
            java.lang.Object r0 = org.apache.commons.lang3.time.DurationFormatUtils.d
            boolean r0 = org.apache.commons.lang3.time.DurationFormatUtils.Token.containsTokenWithValue(r7, r0)
            r1 = 0
            if (r0 == 0) goto L2b
            r3 = 86400000(0x5265c00, double:4.2687272E-316)
            long r5 = r23 / r3
            long r3 = r3 * r5
            long r3 = r23 - r3
            r12 = r5
            goto L2e
        L2b:
            r3 = r23
            r12 = r1
        L2e:
            java.lang.Object r0 = org.apache.commons.lang3.time.DurationFormatUtils.H
            boolean r0 = org.apache.commons.lang3.time.DurationFormatUtils.Token.containsTokenWithValue(r7, r0)
            if (r0 == 0) goto L3f
            r5 = 3600000(0x36ee80, double:1.7786363E-317)
            long r8 = r3 / r5
            long r5 = r5 * r8
            long r3 = r3 - r5
            r14 = r8
            goto L40
        L3f:
            r14 = r1
        L40:
            java.lang.Object r0 = org.apache.commons.lang3.time.DurationFormatUtils.m
            boolean r0 = org.apache.commons.lang3.time.DurationFormatUtils.Token.containsTokenWithValue(r7, r0)
            if (r0 == 0) goto L52
            r5 = 60000(0xea60, double:2.9644E-319)
            long r8 = r3 / r5
            long r5 = r5 * r8
            long r3 = r3 - r5
            r16 = r8
            goto L54
        L52:
            r16 = r1
        L54:
            java.lang.Object r0 = org.apache.commons.lang3.time.DurationFormatUtils.s
            boolean r0 = org.apache.commons.lang3.time.DurationFormatUtils.Token.containsTokenWithValue(r7, r0)
            if (r0 == 0) goto L67
            r0 = 1000(0x3e8, double:4.94E-321)
            long r5 = r3 / r0
            long r0 = r0 * r5
            long r3 = r3 - r0
            r20 = r3
            r18 = r5
            goto L6b
        L67:
            r18 = r1
            r20 = r3
        L6b:
            r8 = 0
            r10 = 0
            r22 = r26
            java.lang.String r0 = format(r7, r8, r10, r12, r14, r16, r18, r20, r22)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.DurationFormatUtils.formatDuration(long, java.lang.String, boolean):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String formatDurationWords(long r7, boolean r9, boolean r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "d' days 'H' hours 'm' minutes 's' seconds'"
            java.lang.String r7 = formatDuration(r7, r0)
            java.lang.String r8 = " 0 minutes"
            java.lang.String r0 = " 0 hours"
            java.lang.String r1 = " 0 seconds"
            java.lang.String r2 = " 0 days"
            java.lang.String r3 = " "
            java.lang.String r4 = ""
            if (r9 == 0) goto L61
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r3)
            java.lang.StringBuilder r7 = r9.append(r7)
            java.lang.String r7 = r7.toString()
            java.lang.String r9 = org.apache.commons.lang3.StringUtils.replaceOnce(r7, r2, r4)
            int r5 = r9.length()
            int r6 = r7.length()
            if (r5 == r6) goto L56
            java.lang.String r7 = org.apache.commons.lang3.StringUtils.replaceOnce(r9, r0, r4)
            int r5 = r7.length()
            int r6 = r9.length()
            if (r5 == r6) goto L55
            java.lang.String r7 = org.apache.commons.lang3.StringUtils.replaceOnce(r7, r8, r4)
            int r9 = r7.length()
            int r5 = r7.length()
            if (r9 == r5) goto L56
            java.lang.String r7 = org.apache.commons.lang3.StringUtils.replaceOnce(r7, r1, r4)
            goto L56
        L55:
            r7 = r9
        L56:
            boolean r9 = r7.isEmpty()
            if (r9 != 0) goto L61
            r9 = 1
            java.lang.String r7 = r7.substring(r9)
        L61:
            if (r10 == 0) goto L93
            java.lang.String r9 = org.apache.commons.lang3.StringUtils.replaceOnce(r7, r1, r4)
            int r10 = r9.length()
            int r1 = r7.length()
            if (r10 == r1) goto L93
            java.lang.String r7 = org.apache.commons.lang3.StringUtils.replaceOnce(r9, r8, r4)
            int r8 = r7.length()
            int r10 = r9.length()
            if (r8 == r10) goto L92
            java.lang.String r8 = org.apache.commons.lang3.StringUtils.replaceOnce(r7, r0, r4)
            int r9 = r8.length()
            int r10 = r7.length()
            if (r9 == r10) goto L93
            java.lang.String r7 = org.apache.commons.lang3.StringUtils.replaceOnce(r8, r2, r4)
            goto L93
        L92:
            r7 = r9
        L93:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>(r3)
            java.lang.StringBuilder r7 = r8.append(r7)
            java.lang.String r7 = r7.toString()
            java.lang.String r8 = " 1 seconds"
            java.lang.String r9 = " 1 second"
            java.lang.String r7 = org.apache.commons.lang3.StringUtils.replaceOnce(r7, r8, r9)
            java.lang.String r8 = " 1 minutes"
            java.lang.String r9 = " 1 minute"
            java.lang.String r7 = org.apache.commons.lang3.StringUtils.replaceOnce(r7, r8, r9)
            java.lang.String r8 = " 1 hours"
            java.lang.String r9 = " 1 hour"
            java.lang.String r7 = org.apache.commons.lang3.StringUtils.replaceOnce(r7, r8, r9)
            java.lang.String r8 = " 1 days"
            java.lang.String r9 = " 1 day"
            java.lang.String r7 = org.apache.commons.lang3.StringUtils.replaceOnce(r7, r8, r9)
            java.lang.String r7 = r7.trim()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.DurationFormatUtils.formatDurationWords(long, boolean, boolean):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String formatPeriodISO(long r7, long r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5 = 0
            java.util.TimeZone r6 = java.util.TimeZone.getDefault()
            java.lang.String r4 = "'P'yyyy'Y'M'M'd'DT'H'H'm'M's.SSS'S'"
            r0 = r7
            r2 = r9
            java.lang.String r7 = formatPeriod(r0, r2, r4, r5, r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.DurationFormatUtils.formatPeriodISO(long, long):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String formatPeriod(long r7, long r9, java.lang.String r11) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5 = 1
            java.util.TimeZone r6 = java.util.TimeZone.getDefault()
            r0 = r7
            r2 = r9
            r4 = r11
            java.lang.String r7 = formatPeriod(r0, r2, r4, r5, r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.DurationFormatUtils.formatPeriod(long, long, java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String formatPeriod(long r25, long r27, java.lang.String r29, boolean r30, java.util.TimeZone r31) {
        /*
            Method dump skipped, instruction units count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.DurationFormatUtils.formatPeriod(long, long, java.lang.String, boolean, java.util.TimeZone):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.lang.String format(org.apache.commons.lang3.time.DurationFormatUtils.Token[] r17, long r18, long r20, long r22, long r24, long r26, long r28, long r30, boolean r32) {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.DurationFormatUtils.format(org.apache.commons.lang3.time.DurationFormatUtils$Token[], long, long, long, long, long, long, long, boolean):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String paddedValue(long r1, boolean r3, int r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r1 = java.lang.Long.toString(r1)
            if (r3 == 0) goto L11
            r2 = 48
            java.lang.String r1 = org.apache.commons.lang3.StringUtils.leftPad(r1, r4, r2)
        L11:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.DurationFormatUtils.paddedValue(long, boolean, int):java.lang.String");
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
            java.lang.String r0 = "y"
            org.apache.commons.lang3.time.DurationFormatUtils.y = r0
            java.lang.String r0 = "M"
            org.apache.commons.lang3.time.DurationFormatUtils.M = r0
            java.lang.String r0 = "d"
            org.apache.commons.lang3.time.DurationFormatUtils.d = r0
            java.lang.String r0 = "H"
            org.apache.commons.lang3.time.DurationFormatUtils.H = r0
            java.lang.String r0 = "m"
            org.apache.commons.lang3.time.DurationFormatUtils.m = r0
            java.lang.String r0 = "s"
            org.apache.commons.lang3.time.DurationFormatUtils.s = r0
            java.lang.String r0 = "S"
            org.apache.commons.lang3.time.DurationFormatUtils.S = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.DurationFormatUtils.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static org.apache.commons.lang3.time.DurationFormatUtils.Token[] lexx(java.lang.String r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r9.length()
            r0.<init>(r1)
            r1 = 0
            r2 = 0
            r3 = r1
            r4 = r3
            r5 = r2
            r6 = r5
        L14:
            int r7 = r9.length()
            if (r3 >= r7) goto La4
            char r7 = r9.charAt(r3)
            r8 = 39
            if (r4 == 0) goto L29
            if (r7 == r8) goto L29
            r5.append(r7)
            goto La0
        L29:
            if (r7 == r8) goto L6f
            r8 = 72
            if (r7 == r8) goto L6c
            r8 = 77
            if (r7 == r8) goto L69
            r8 = 83
            if (r7 == r8) goto L66
            r8 = 100
            if (r7 == r8) goto L63
            r8 = 109(0x6d, float:1.53E-43)
            if (r7 == r8) goto L60
            r8 = 115(0x73, float:1.61E-43)
            if (r7 == r8) goto L5d
            r8 = 121(0x79, float:1.7E-43)
            if (r7 == r8) goto L5a
            if (r5 != 0) goto L56
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            org.apache.commons.lang3.time.DurationFormatUtils$Token r8 = new org.apache.commons.lang3.time.DurationFormatUtils$Token
            r8.<init>(r5)
            r0.add(r8)
        L56:
            r5.append(r7)
            goto L83
        L5a:
            java.lang.Object r7 = org.apache.commons.lang3.time.DurationFormatUtils.y
            goto L84
        L5d:
            java.lang.Object r7 = org.apache.commons.lang3.time.DurationFormatUtils.s
            goto L84
        L60:
            java.lang.Object r7 = org.apache.commons.lang3.time.DurationFormatUtils.m
            goto L84
        L63:
            java.lang.Object r7 = org.apache.commons.lang3.time.DurationFormatUtils.d
            goto L84
        L66:
            java.lang.Object r7 = org.apache.commons.lang3.time.DurationFormatUtils.S
            goto L84
        L69:
            java.lang.Object r7 = org.apache.commons.lang3.time.DurationFormatUtils.M
            goto L84
        L6c:
            java.lang.Object r7 = org.apache.commons.lang3.time.DurationFormatUtils.H
            goto L84
        L6f:
            if (r4 == 0) goto L75
            r4 = r1
            r5 = r2
            r7 = r5
            goto L84
        L75:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            org.apache.commons.lang3.time.DurationFormatUtils$Token r4 = new org.apache.commons.lang3.time.DurationFormatUtils$Token
            r4.<init>(r5)
            r0.add(r4)
            r4 = 1
        L83:
            r7 = r2
        L84:
            if (r7 == 0) goto La0
            if (r6 == 0) goto L96
            java.lang.Object r5 = r6.getValue()
            boolean r5 = r5.equals(r7)
            if (r5 == 0) goto L96
            r6.increment()
            goto L9f
        L96:
            org.apache.commons.lang3.time.DurationFormatUtils$Token r5 = new org.apache.commons.lang3.time.DurationFormatUtils$Token
            r5.<init>(r7)
            r0.add(r5)
            r6 = r5
        L9f:
            r5 = r2
        La0:
            int r3 = r3 + 1
            goto L14
        La4:
            if (r4 != 0) goto Laf
            org.apache.commons.lang3.time.DurationFormatUtils$Token[] r9 = new org.apache.commons.lang3.time.DurationFormatUtils.Token[r1]
            java.lang.Object[] r9 = r0.toArray(r9)
            org.apache.commons.lang3.time.DurationFormatUtils$Token[] r9 = (org.apache.commons.lang3.time.DurationFormatUtils.Token[]) r9
            return r9
        Laf:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unmatched quote in format: "
            r1.<init>(r2)
            java.lang.StringBuilder r9 = r1.append(r9)
            java.lang.String r9 = r9.toString()
            r0.<init>(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.DurationFormatUtils.lexx(java.lang.String):org.apache.commons.lang3.time.DurationFormatUtils$Token[]");
    }

    static class Token {
        private int count;
        private final Object value;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static boolean containsTokenWithValue(org.apache.commons.lang3.time.DurationFormatUtils.Token[] r4, java.lang.Object r5) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r4.length
                r1 = 0
                r2 = r1
            L8:
                if (r2 >= r0) goto L17
                r3 = r4[r2]
                java.lang.Object r3 = r3.getValue()
                if (r3 != r5) goto L14
                r4 = 1
                return r4
            L14:
                int r2 = r2 + 1
                goto L8
            L17:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.DurationFormatUtils.Token.containsTokenWithValue(org.apache.commons.lang3.time.DurationFormatUtils$Token[], java.lang.Object):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Token(java.lang.Object r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.value = r2
                r2 = 1
                r1.count = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.DurationFormatUtils.Token.<init>(java.lang.Object):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Token(java.lang.Object r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.value = r2
                r1.count = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.DurationFormatUtils.Token.<init>(java.lang.Object, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void increment() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.count
                int r0 = r0 + 1
                r1.count = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.DurationFormatUtils.Token.increment():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        int getCount() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.count
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.DurationFormatUtils.Token.getCount():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        java.lang.Object getValue() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Object r0 = r1.value
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.DurationFormatUtils.Token.getValue():java.lang.Object");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean equals(java.lang.Object r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r4 instanceof org.apache.commons.lang3.time.DurationFormatUtils.Token
                r1 = 0
                if (r0 == 0) goto L47
                org.apache.commons.lang3.time.DurationFormatUtils$Token r4 = (org.apache.commons.lang3.time.DurationFormatUtils.Token) r4
                java.lang.Object r0 = r3.value
                java.lang.Class r0 = r0.getClass()
                java.lang.Object r2 = r4.value
                java.lang.Class r2 = r2.getClass()
                if (r0 == r2) goto L1b
                return r1
            L1b:
                int r0 = r3.count
                int r2 = r4.count
                if (r0 == r2) goto L22
                return r1
            L22:
                java.lang.Object r0 = r3.value
                boolean r2 = r0 instanceof java.lang.StringBuilder
                if (r2 == 0) goto L37
                java.lang.String r0 = r0.toString()
                java.lang.Object r4 = r4.value
                java.lang.String r4 = r4.toString()
                boolean r4 = r0.equals(r4)
                return r4
            L37:
                boolean r2 = r0 instanceof java.lang.Number
                if (r2 == 0) goto L42
                java.lang.Object r4 = r4.value
                boolean r4 = r0.equals(r4)
                return r4
            L42:
                java.lang.Object r4 = r4.value
                if (r0 != r4) goto L47
                r1 = 1
            L47:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.DurationFormatUtils.Token.equals(java.lang.Object):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int hashCode() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Object r0 = r1.value
                int r0 = r0.hashCode()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.DurationFormatUtils.Token.hashCode():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public java.lang.String toString() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Object r0 = r2.value
                java.lang.String r0 = r0.toString()
                int r1 = r2.count
                java.lang.String r0 = org.apache.commons.lang3.StringUtils.repeat(r0, r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.DurationFormatUtils.Token.toString():java.lang.String");
        }
    }
}
