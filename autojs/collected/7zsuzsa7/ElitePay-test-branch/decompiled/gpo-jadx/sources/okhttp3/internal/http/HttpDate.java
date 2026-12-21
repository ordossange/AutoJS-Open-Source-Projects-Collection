package okhttp3.internal.http;

import java.text.DateFormat;

/* JADX INFO: loaded from: classes2.dex */
public final class HttpDate {
    private static final DateFormat[] BROWSER_COMPATIBLE_DATE_FORMATS;
    private static final String[] BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS;
    public static final long MAX_DATE = 253402300799999L;
    private static final ThreadLocal<DateFormat> STANDARD_DATE_FORMAT;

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
            okhttp3.internal.http.HttpDate$1 r0 = new okhttp3.internal.http.HttpDate$1
            r0.<init>()
            okhttp3.internal.http.HttpDate.STANDARD_DATE_FORMAT = r0
            r0 = 15
            java.lang.String[] r0 = new java.lang.String[r0]
            r1 = 0
            java.lang.String r2 = "EEE, dd MMM yyyy HH:mm:ss zzz"
            r0[r1] = r2
            r1 = 1
            java.lang.String r2 = "EEEE, dd-MMM-yy HH:mm:ss zzz"
            r0[r1] = r2
            r1 = 2
            java.lang.String r2 = "EEE MMM d HH:mm:ss yyyy"
            r0[r1] = r2
            r1 = 3
            java.lang.String r2 = "EEE, dd-MMM-yyyy HH:mm:ss z"
            r0[r1] = r2
            r1 = 4
            java.lang.String r2 = "EEE, dd-MMM-yyyy HH-mm-ss z"
            r0[r1] = r2
            r1 = 5
            java.lang.String r2 = "EEE, dd MMM yy HH:mm:ss z"
            r0[r1] = r2
            r1 = 6
            java.lang.String r2 = "EEE dd-MMM-yyyy HH:mm:ss z"
            r0[r1] = r2
            r1 = 7
            java.lang.String r2 = "EEE dd MMM yyyy HH:mm:ss z"
            r0[r1] = r2
            r1 = 8
            java.lang.String r2 = "EEE dd-MMM-yyyy HH-mm-ss z"
            r0[r1] = r2
            r1 = 9
            java.lang.String r2 = "EEE dd-MMM-yy HH:mm:ss z"
            r0[r1] = r2
            r1 = 10
            java.lang.String r2 = "EEE dd MMM yy HH:mm:ss z"
            r0[r1] = r2
            r1 = 11
            java.lang.String r2 = "EEE,dd-MMM-yy HH:mm:ss z"
            r0[r1] = r2
            r1 = 12
            java.lang.String r2 = "EEE,dd-MMM-yyyy HH:mm:ss z"
            r0[r1] = r2
            r1 = 13
            java.lang.String r2 = "EEE, dd-MM-yyyy HH:mm:ss z"
            r0[r1] = r2
            r1 = 14
            java.lang.String r2 = "EEE MMM d yyyy HH:mm:ss z"
            r0[r1] = r2
            okhttp3.internal.http.HttpDate.BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS = r0
            int r0 = r0.length
            java.text.DateFormat[] r0 = new java.text.DateFormat[r0]
            okhttp3.internal.http.HttpDate.BROWSER_COMPATIBLE_DATE_FORMATS = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http.HttpDate.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.util.Date parse(java.lang.String r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r10.length()
            r1 = 0
            if (r0 != 0) goto Ld
            return r1
        Ld:
            java.text.ParsePosition r0 = new java.text.ParsePosition
            r2 = 0
            r0.<init>(r2)
            java.lang.ThreadLocal<java.text.DateFormat> r3 = okhttp3.internal.http.HttpDate.STANDARD_DATE_FORMAT
            java.lang.Object r3 = r3.get()
            java.text.DateFormat r3 = (java.text.DateFormat) r3
            java.util.Date r3 = r3.parse(r10, r0)
            int r4 = r0.getIndex()
            int r5 = r10.length()
            if (r4 != r5) goto L2a
            return r3
        L2a:
            java.lang.String[] r3 = okhttp3.internal.http.HttpDate.BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS
            monitor-enter(r3)
            int r4 = r3.length     // Catch: java.lang.Throwable -> L5d
            r5 = r2
        L2f:
            if (r5 >= r4) goto L5b
            java.text.DateFormat[] r6 = okhttp3.internal.http.HttpDate.BROWSER_COMPATIBLE_DATE_FORMATS     // Catch: java.lang.Throwable -> L5d
            r7 = r6[r5]     // Catch: java.lang.Throwable -> L5d
            if (r7 != 0) goto L49
            java.text.SimpleDateFormat r7 = new java.text.SimpleDateFormat     // Catch: java.lang.Throwable -> L5d
            java.lang.String[] r8 = okhttp3.internal.http.HttpDate.BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS     // Catch: java.lang.Throwable -> L5d
            r8 = r8[r5]     // Catch: java.lang.Throwable -> L5d
            java.util.Locale r9 = java.util.Locale.US     // Catch: java.lang.Throwable -> L5d
            r7.<init>(r8, r9)     // Catch: java.lang.Throwable -> L5d
            java.util.TimeZone r8 = okhttp3.internal.Util.UTC     // Catch: java.lang.Throwable -> L5d
            r7.setTimeZone(r8)     // Catch: java.lang.Throwable -> L5d
            r6[r5] = r7     // Catch: java.lang.Throwable -> L5d
        L49:
            r0.setIndex(r2)     // Catch: java.lang.Throwable -> L5d
            java.util.Date r6 = r7.parse(r10, r0)     // Catch: java.lang.Throwable -> L5d
            int r7 = r0.getIndex()     // Catch: java.lang.Throwable -> L5d
            if (r7 == 0) goto L58
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L5d
            return r6
        L58:
            int r5 = r5 + 1
            goto L2f
        L5b:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L5d
            return r1
        L5d:
            r10 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L5d
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http.HttpDate.parse(java.lang.String):java.util.Date");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String format(java.util.Date r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.ThreadLocal<java.text.DateFormat> r0 = okhttp3.internal.http.HttpDate.STANDARD_DATE_FORMAT
            java.lang.Object r0 = r0.get()
            java.text.DateFormat r0 = (java.text.DateFormat) r0
            java.lang.String r1 = r0.format(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http.HttpDate.format(java.util.Date):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private HttpDate() {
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
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http.HttpDate.<init>():void");
    }
}
