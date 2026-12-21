package okhttp3;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class HttpUrl {
    static final String FORM_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#&!$(),~";
    static final String FRAGMENT_ENCODE_SET = "";
    static final String FRAGMENT_ENCODE_SET_URI = " \"#<>\\^`{|}";
    private static final char[] HEX_DIGITS;
    static final String PASSWORD_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#";
    static final String PATH_SEGMENT_ENCODE_SET = " \"<>^`{}|/\\?#";
    static final String PATH_SEGMENT_ENCODE_SET_URI = "[]";
    static final String QUERY_COMPONENT_ENCODE_SET = " \"'<>#&=";
    static final String QUERY_COMPONENT_ENCODE_SET_URI = "\\^`{|}";
    static final String QUERY_ENCODE_SET = " \"'<>#";
    static final String USERNAME_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#";
    private final String fragment;
    final String host;
    private final String password;
    private final List<String> pathSegments;
    final int port;
    private final List<String> queryNamesAndValues;
    final String scheme;
    private final String url;
    private final String username;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int decodeHexDigit(char r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 48
            if (r2 < r0) goto Lf
            r1 = 57
            if (r2 > r1) goto Lf
            int r2 = r2 - r0
            return r2
        Lf:
            r0 = 97
            if (r2 < r0) goto L1a
            r0 = 102(0x66, float:1.43E-43)
            if (r2 > r0) goto L1a
            int r2 = r2 + (-87)
            return r2
        L1a:
            r0 = 65
            if (r2 < r0) goto L25
            r0 = 70
            if (r2 > r0) goto L25
            int r2 = r2 + (-55)
            return r2
        L25:
            r2 = -1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.decodeHexDigit(char):int");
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
            r0 = 16
            char[] r0 = new char[r0]
            r0 = {x0010: FILL_ARRAY_DATA , data: [48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70} // fill-array
            okhttp3.HttpUrl.HEX_DIGITS = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    HttpUrl(okhttp3.HttpUrl.Builder r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.<init>()
            java.lang.String r0 = r5.scheme
            r4.scheme = r0
            java.lang.String r0 = r5.encodedUsername
            r1 = 0
            java.lang.String r0 = percentDecode(r0, r1)
            r4.username = r0
            java.lang.String r0 = r5.encodedPassword
            java.lang.String r0 = percentDecode(r0, r1)
            r4.password = r0
            java.lang.String r0 = r5.host
            r4.host = r0
            int r0 = r5.effectivePort()
            r4.port = r0
            java.util.List<java.lang.String> r0 = r5.encodedPathSegments
            java.util.List r0 = r4.percentDecode(r0, r1)
            r4.pathSegments = r0
            java.util.List<java.lang.String> r0 = r5.encodedQueryNamesAndValues
            r2 = 0
            if (r0 == 0) goto L3c
            java.util.List<java.lang.String> r0 = r5.encodedQueryNamesAndValues
            r3 = 1
            java.util.List r0 = r4.percentDecode(r0, r3)
            goto L3d
        L3c:
            r0 = r2
        L3d:
            r4.queryNamesAndValues = r0
            java.lang.String r0 = r5.encodedFragment
            if (r0 == 0) goto L49
            java.lang.String r0 = r5.encodedFragment
            java.lang.String r2 = percentDecode(r0, r1)
        L49:
            r4.fragment = r2
            java.lang.String r5 = r5.toString()
            r4.url = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.<init>(okhttp3.HttpUrl$Builder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.net.URL url() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.net.URL r0 = new java.net.URL     // Catch: java.net.MalformedURLException -> Ld
            java.lang.String r1 = r2.url     // Catch: java.net.MalformedURLException -> Ld
            r0.<init>(r1)     // Catch: java.net.MalformedURLException -> Ld
            return r0
        Ld:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.url():java.net.URL");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.net.URI uri() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.HttpUrl$Builder r0 = r4.newBuilder()
            okhttp3.HttpUrl$Builder r0 = r0.reencodeForUri()
            java.lang.String r0 = r0.toString()
            java.net.URI r1 = new java.net.URI     // Catch: java.net.URISyntaxException -> L17
            r1.<init>(r0)     // Catch: java.net.URISyntaxException -> L17
            return r1
        L17:
            r1 = move-exception
            java.lang.String r2 = "[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]"
            java.lang.String r3 = ""
            java.lang.String r0 = r0.replaceAll(r2, r3)     // Catch: java.lang.Exception -> L25
            java.net.URI r0 = java.net.URI.create(r0)     // Catch: java.lang.Exception -> L25
            return r0
        L25:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.uri():java.net.URI");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String scheme() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r1.scheme
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.scheme():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isHttps() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r2.scheme
            java.lang.String r1 = "https"
            boolean r0 = r0.equals(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.isHttps():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String encodedUsername() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r4.username
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L10
            java.lang.String r0 = ""
            return r0
        L10:
            java.lang.String r0 = r4.scheme
            int r0 = r0.length()
            int r0 = r0 + 3
            java.lang.String r1 = r4.url
            int r2 = r1.length()
            java.lang.String r3 = ":@"
            int r1 = okhttp3.internal.Util.delimiterOffset(r1, r0, r2, r3)
            java.lang.String r2 = r4.url
            java.lang.String r0 = r2.substring(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.encodedUsername():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String username() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r1.username
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.username():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String encodedPassword() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r3.password
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L10
            java.lang.String r0 = ""
            return r0
        L10:
            java.lang.String r0 = r3.url
            java.lang.String r1 = r3.scheme
            int r1 = r1.length()
            int r1 = r1 + 3
            r2 = 58
            int r0 = r0.indexOf(r2, r1)
            int r0 = r0 + 1
            java.lang.String r1 = r3.url
            r2 = 64
            int r1 = r1.indexOf(r2)
            java.lang.String r2 = r3.url
            java.lang.String r0 = r2.substring(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.encodedPassword():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String password() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r1.password
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.password():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String host() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r1.host
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.host():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int port() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.port
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.port():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int defaultPort(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "http"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L10
            r1 = 80
            return r1
        L10:
            java.lang.String r0 = "https"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L1b
            r1 = 443(0x1bb, float:6.21E-43)
            return r1
        L1b:
            r1 = -1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.defaultPort(java.lang.String):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int pathSize() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<java.lang.String> r0 = r1.pathSegments
            int r0 = r0.size()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.pathSize():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String encodedPath() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r4.url
            java.lang.String r1 = r4.scheme
            int r1 = r1.length()
            int r1 = r1 + 3
            r2 = 47
            int r0 = r0.indexOf(r2, r1)
            java.lang.String r1 = r4.url
            int r2 = r1.length()
            java.lang.String r3 = "?#"
            int r1 = okhttp3.internal.Util.delimiterOffset(r1, r0, r2, r3)
            java.lang.String r2 = r4.url
            java.lang.String r0 = r2.substring(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.encodedPath():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void pathSegmentsToString(java.lang.StringBuilder r3, java.util.List<java.lang.String> r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.size()
            r1 = 0
        La:
            if (r1 >= r0) goto L1d
            r2 = 47
            r3.append(r2)
            java.lang.Object r2 = r4.get(r1)
            java.lang.String r2 = (java.lang.String) r2
            r3.append(r2)
            int r1 = r1 + 1
            goto La
        L1d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.pathSegmentsToString(java.lang.StringBuilder, java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<java.lang.String> encodedPathSegments() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r6.url
            java.lang.String r1 = r6.scheme
            int r1 = r1.length()
            int r1 = r1 + 3
            r2 = 47
            int r0 = r0.indexOf(r2, r1)
            java.lang.String r1 = r6.url
            int r3 = r1.length()
            java.lang.String r4 = "?#"
            int r1 = okhttp3.internal.Util.delimiterOffset(r1, r0, r3, r4)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L26:
            if (r0 >= r1) goto L3b
            int r0 = r0 + 1
            java.lang.String r4 = r6.url
            int r4 = okhttp3.internal.Util.delimiterOffset(r4, r0, r1, r2)
            java.lang.String r5 = r6.url
            java.lang.String r0 = r5.substring(r0, r4)
            r3.add(r0)
            r0 = r4
            goto L26
        L3b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.encodedPathSegments():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<java.lang.String> pathSegments() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<java.lang.String> r0 = r1.pathSegments
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.pathSegments():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String encodedQuery() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<java.lang.String> r0 = r5.queryNamesAndValues
            if (r0 != 0) goto Lb
            r0 = 0
            return r0
        Lb:
            java.lang.String r0 = r5.url
            r1 = 63
            int r0 = r0.indexOf(r1)
            int r1 = r0 + 1
            java.lang.String r2 = r5.url
            int r0 = r0 + 2
            int r3 = r2.length()
            r4 = 35
            int r0 = okhttp3.internal.Util.delimiterOffset(r2, r0, r3, r4)
            java.lang.String r2 = r5.url
            java.lang.String r0 = r2.substring(r1, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.encodedQuery():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void namesAndValuesToQueryString(java.lang.StringBuilder r5, java.util.List<java.lang.String> r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.size()
            r1 = 0
        La:
            if (r1 >= r0) goto L31
            java.lang.Object r2 = r6.get(r1)
            java.lang.String r2 = (java.lang.String) r2
            int r3 = r1 + 1
            java.lang.Object r3 = r6.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            if (r1 <= 0) goto L21
            r4 = 38
            r5.append(r4)
        L21:
            r5.append(r2)
            if (r3 == 0) goto L2e
            r2 = 61
            r5.append(r2)
            r5.append(r3)
        L2e:
            int r1 = r1 + 2
            goto La
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.namesAndValuesToQueryString(java.lang.StringBuilder, java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.util.List<java.lang.String> queryStringToNamesAndValues(java.lang.String r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
        Lb:
            int r2 = r5.length()
            if (r1 > r2) goto L48
            r2 = 38
            int r2 = r5.indexOf(r2, r1)
            r3 = -1
            if (r2 != r3) goto L1e
            int r2 = r5.length()
        L1e:
            r4 = 61
            int r4 = r5.indexOf(r4, r1)
            if (r4 == r3) goto L3a
            if (r4 <= r2) goto L29
            goto L3a
        L29:
            java.lang.String r1 = r5.substring(r1, r4)
            r0.add(r1)
            int r4 = r4 + 1
            java.lang.String r1 = r5.substring(r4, r2)
            r0.add(r1)
            goto L45
        L3a:
            java.lang.String r1 = r5.substring(r1, r2)
            r0.add(r1)
            r1 = 0
            r0.add(r1)
        L45:
            int r1 = r2 + 1
            goto Lb
        L48:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.queryStringToNamesAndValues(java.lang.String):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String query() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<java.lang.String> r0 = r2.queryNamesAndValues
            if (r0 != 0) goto Lb
            r0 = 0
            return r0
        Lb:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.util.List<java.lang.String> r1 = r2.queryNamesAndValues
            namesAndValuesToQueryString(r0, r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.query():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int querySize() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<java.lang.String> r0 = r1.queryNamesAndValues
            if (r0 == 0) goto L10
            int r0 = r0.size()
            int r0 = r0 / 2
            goto L11
        L10:
            r0 = 0
        L11:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.querySize():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String queryParameter(java.lang.String r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<java.lang.String> r0 = r4.queryNamesAndValues
            r1 = 0
            if (r0 != 0) goto Lb
            return r1
        Lb:
            int r0 = r0.size()
            r2 = 0
        L10:
            if (r2 >= r0) goto L2c
            java.util.List<java.lang.String> r3 = r4.queryNamesAndValues
            java.lang.Object r3 = r3.get(r2)
            boolean r3 = r5.equals(r3)
            if (r3 == 0) goto L29
            java.util.List<java.lang.String> r5 = r4.queryNamesAndValues
            int r2 = r2 + 1
            java.lang.Object r5 = r5.get(r2)
            java.lang.String r5 = (java.lang.String) r5
            return r5
        L29:
            int r2 = r2 + 2
            goto L10
        L2c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.queryParameter(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.Set<java.lang.String> queryParameterNames() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<java.lang.String> r0 = r4.queryNamesAndValues
            if (r0 != 0) goto Le
            java.util.Set r0 = java.util.Collections.emptySet()
            return r0
        Le:
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            java.util.List<java.lang.String> r1 = r4.queryNamesAndValues
            int r1 = r1.size()
            r2 = 0
        L1a:
            if (r2 >= r1) goto L28
            java.util.List<java.lang.String> r3 = r4.queryNamesAndValues
            java.lang.Object r3 = r3.get(r2)
            r0.add(r3)
            int r2 = r2 + 2
            goto L1a
        L28:
            java.util.Set r0 = java.util.Collections.unmodifiableSet(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.queryParameterNames():java.util.Set");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<java.lang.String> queryParameterValues(java.lang.String r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<java.lang.String> r0 = r5.queryNamesAndValues
            if (r0 != 0) goto Le
            java.util.List r6 = java.util.Collections.emptyList()
            return r6
        Le:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List<java.lang.String> r1 = r5.queryNamesAndValues
            int r1 = r1.size()
            r2 = 0
        L1a:
            if (r2 >= r1) goto L36
            java.util.List<java.lang.String> r3 = r5.queryNamesAndValues
            java.lang.Object r3 = r3.get(r2)
            boolean r3 = r6.equals(r3)
            if (r3 == 0) goto L33
            java.util.List<java.lang.String> r3 = r5.queryNamesAndValues
            int r4 = r2 + 1
            java.lang.Object r3 = r3.get(r4)
            r0.add(r3)
        L33:
            int r2 = r2 + 2
            goto L1a
        L36:
            java.util.List r6 = java.util.Collections.unmodifiableList(r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.queryParameterValues(java.lang.String):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String queryParameterName(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<java.lang.String> r0 = r1.queryNamesAndValues
            if (r0 == 0) goto L12
            int r2 = r2 * 2
            java.lang.Object r2 = r0.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            return r2
        L12:
            java.lang.IndexOutOfBoundsException r2 = new java.lang.IndexOutOfBoundsException
            r2.<init>()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.queryParameterName(int):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String queryParameterValue(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<java.lang.String> r0 = r1.queryNamesAndValues
            if (r0 == 0) goto L14
            int r2 = r2 * 2
            int r2 = r2 + 1
            java.lang.Object r2 = r0.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            return r2
        L14:
            java.lang.IndexOutOfBoundsException r2 = new java.lang.IndexOutOfBoundsException
            r2.<init>()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.queryParameterValue(int):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String encodedFragment() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r2.fragment
            if (r0 != 0) goto Lb
            r0 = 0
            return r0
        Lb:
            java.lang.String r0 = r2.url
            r1 = 35
            int r0 = r0.indexOf(r1)
            int r0 = r0 + 1
            java.lang.String r1 = r2.url
            java.lang.String r0 = r1.substring(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.encodedFragment():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String fragment() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r1.fragment
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.fragment():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String redact() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "/..."
            okhttp3.HttpUrl$Builder r0 = r2.newBuilder(r0)
            java.lang.String r1 = ""
            okhttp3.HttpUrl$Builder r0 = r0.username(r1)
            okhttp3.HttpUrl$Builder r0 = r0.password(r1)
            okhttp3.HttpUrl r0 = r0.build()
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.redact():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public okhttp3.HttpUrl resolve(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.HttpUrl$Builder r2 = r1.newBuilder(r2)
            if (r2 == 0) goto L10
            okhttp3.HttpUrl r2 = r2.build()
            goto L11
        L10:
            r2 = 0
        L11:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.resolve(java.lang.String):okhttp3.HttpUrl");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public okhttp3.HttpUrl.Builder newBuilder() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.HttpUrl$Builder r0 = new okhttp3.HttpUrl$Builder
            r0.<init>()
            java.lang.String r1 = r3.scheme
            r0.scheme = r1
            java.lang.String r1 = r3.encodedUsername()
            r0.encodedUsername = r1
            java.lang.String r1 = r3.encodedPassword()
            r0.encodedPassword = r1
            java.lang.String r1 = r3.host
            r0.host = r1
            int r1 = r3.port
            java.lang.String r2 = r3.scheme
            int r2 = defaultPort(r2)
            if (r1 == r2) goto L2b
            int r1 = r3.port
            goto L2c
        L2b:
            r1 = -1
        L2c:
            r0.port = r1
            java.util.List<java.lang.String> r1 = r0.encodedPathSegments
            r1.clear()
            java.util.List<java.lang.String> r1 = r0.encodedPathSegments
            java.util.List r2 = r3.encodedPathSegments()
            r1.addAll(r2)
            java.lang.String r1 = r3.encodedQuery()
            r0.encodedQuery(r1)
            java.lang.String r1 = r3.encodedFragment()
            r0.encodedFragment = r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.newBuilder():okhttp3.HttpUrl$Builder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public okhttp3.HttpUrl.Builder newBuilder(java.lang.String r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.HttpUrl$Builder r0 = new okhttp3.HttpUrl$Builder
            r0.<init>()
            okhttp3.HttpUrl$Builder$ParseResult r3 = r0.parse(r2, r3)
            okhttp3.HttpUrl$Builder$ParseResult r1 = okhttp3.HttpUrl.Builder.ParseResult.SUCCESS
            if (r3 != r1) goto L13
            goto L14
        L13:
            r0 = 0
        L14:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.newBuilder(java.lang.String):okhttp3.HttpUrl$Builder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static okhttp3.HttpUrl parse(java.lang.String r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.HttpUrl$Builder r0 = new okhttp3.HttpUrl$Builder
            r0.<init>()
            r1 = 0
            okhttp3.HttpUrl$Builder$ParseResult r3 = r0.parse(r1, r3)
            okhttp3.HttpUrl$Builder$ParseResult r2 = okhttp3.HttpUrl.Builder.ParseResult.SUCCESS
            if (r3 != r2) goto L17
            okhttp3.HttpUrl r1 = r0.build()
        L17:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.parse(java.lang.String):okhttp3.HttpUrl");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static okhttp3.HttpUrl get(java.net.URL r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r1 = r1.toString()
            okhttp3.HttpUrl r1 = parse(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.get(java.net.URL):okhttp3.HttpUrl");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static okhttp3.HttpUrl getChecked(java.lang.String r4) throws java.net.MalformedURLException, java.net.UnknownHostException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.HttpUrl$Builder r0 = new okhttp3.HttpUrl$Builder
            r0.<init>()
            r1 = 0
            okhttp3.HttpUrl$Builder$ParseResult r1 = r0.parse(r1, r4)
            int[] r2 = okhttp3.HttpUrl.AnonymousClass1.$SwitchMap$okhttp3$HttpUrl$Builder$ParseResult
            int r3 = r1.ordinal()
            r2 = r2[r3]
            r3 = 1
            if (r2 == r3) goto L51
            r0 = 2
            if (r2 == r0) goto L3c
            java.net.MalformedURLException r0 = new java.net.MalformedURLException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Invalid URL: "
            r2.<init>(r3)
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.String r2 = " for "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        L3c:
            java.net.UnknownHostException r0 = new java.net.UnknownHostException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Invalid host: "
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        L51:
            okhttp3.HttpUrl r4 = r0.build()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.getChecked(java.lang.String):okhttp3.HttpUrl");
    }

    /* JADX INFO: renamed from: okhttp3.HttpUrl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$okhttp3$HttpUrl$Builder$ParseResult;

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
                okhttp3.HttpUrl$Builder$ParseResult[] r0 = okhttp3.HttpUrl.Builder.ParseResult.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                okhttp3.HttpUrl.AnonymousClass1.$SwitchMap$okhttp3$HttpUrl$Builder$ParseResult = r0
                okhttp3.HttpUrl$Builder$ParseResult r1 = okhttp3.HttpUrl.Builder.ParseResult.SUCCESS     // Catch: java.lang.NoSuchFieldError -> L17
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L17
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L17
            L17:
                int[] r0 = okhttp3.HttpUrl.AnonymousClass1.$SwitchMap$okhttp3$HttpUrl$Builder$ParseResult     // Catch: java.lang.NoSuchFieldError -> L22
                okhttp3.HttpUrl$Builder$ParseResult r1 = okhttp3.HttpUrl.Builder.ParseResult.INVALID_HOST     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                int[] r0 = okhttp3.HttpUrl.AnonymousClass1.$SwitchMap$okhttp3$HttpUrl$Builder$ParseResult     // Catch: java.lang.NoSuchFieldError -> L2d
                okhttp3.HttpUrl$Builder$ParseResult r1 = okhttp3.HttpUrl.Builder.ParseResult.UNSUPPORTED_SCHEME     // Catch: java.lang.NoSuchFieldError -> L2d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2d
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2d
            L2d:
                int[] r0 = okhttp3.HttpUrl.AnonymousClass1.$SwitchMap$okhttp3$HttpUrl$Builder$ParseResult     // Catch: java.lang.NoSuchFieldError -> L38
                okhttp3.HttpUrl$Builder$ParseResult r1 = okhttp3.HttpUrl.Builder.ParseResult.MISSING_SCHEME     // Catch: java.lang.NoSuchFieldError -> L38
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L38
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L38
            L38:
                int[] r0 = okhttp3.HttpUrl.AnonymousClass1.$SwitchMap$okhttp3$HttpUrl$Builder$ParseResult     // Catch: java.lang.NoSuchFieldError -> L43
                okhttp3.HttpUrl$Builder$ParseResult r1 = okhttp3.HttpUrl.Builder.ParseResult.INVALID_PORT     // Catch: java.lang.NoSuchFieldError -> L43
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L43
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L43
            L43:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.AnonymousClass1.<clinit>():void");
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
    public static okhttp3.HttpUrl get(java.net.URI r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r1 = r1.toString()
            okhttp3.HttpUrl r1 = parse(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.get(java.net.URI):okhttp3.HttpUrl");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean equals(java.lang.Object r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2 instanceof okhttp3.HttpUrl
            if (r0 == 0) goto L17
            okhttp3.HttpUrl r2 = (okhttp3.HttpUrl) r2
            java.lang.String r2 = r2.url
            java.lang.String r0 = r1.url
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L17
            r2 = 1
            goto L18
        L17:
            r2 = 0
        L18:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.equals(java.lang.Object):boolean");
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
            java.lang.String r0 = r1.url
            int r0 = r0.hashCode()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.hashCode():int");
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
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r1.url
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.toString():java.lang.String");
    }

    public static final class Builder {
        String encodedFragment;
        String encodedPassword;
        final List<String> encodedPathSegments;
        List<String> encodedQueryNamesAndValues;
        String encodedUsername;
        String host;
        int port;
        String scheme;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public Builder() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2.<init>()
                java.lang.String r0 = ""
                r2.encodedUsername = r0
                r2.encodedPassword = r0
                r1 = -1
                r2.port = r1
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                r2.encodedPathSegments = r1
                r1.add(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.HttpUrl.Builder scheme(java.lang.String r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r4 == 0) goto L32
                java.lang.String r0 = "http"
                boolean r1 = r4.equalsIgnoreCase(r0)
                if (r1 == 0) goto L12
                r3.scheme = r0
                goto L1c
            L12:
                java.lang.String r0 = "https"
                boolean r1 = r4.equalsIgnoreCase(r0)
                if (r1 == 0) goto L1d
                r3.scheme = r0
            L1c:
                return r3
            L1d:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "unexpected scheme: "
                r1.<init>(r2)
                java.lang.StringBuilder r4 = r1.append(r4)
                java.lang.String r4 = r4.toString()
                r0.<init>(r4)
                throw r0
            L32:
                java.lang.NullPointerException r4 = new java.lang.NullPointerException
                java.lang.String r0 = "scheme == null"
                r4.<init>(r0)
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.scheme(java.lang.String):okhttp3.HttpUrl$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.HttpUrl.Builder username(java.lang.String r7) {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r7 == 0) goto L15
                r4 = 0
                r5 = 1
                java.lang.String r1 = " \"':;<=>@[]^`{}|/\\?#"
                r2 = 0
                r3 = 0
                r0 = r7
                java.lang.String r7 = okhttp3.HttpUrl.canonicalize(r0, r1, r2, r3, r4, r5)
                r6.encodedUsername = r7
                return r6
            L15:
                java.lang.NullPointerException r7 = new java.lang.NullPointerException
                java.lang.String r0 = "username == null"
                r7.<init>(r0)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.username(java.lang.String):okhttp3.HttpUrl$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.HttpUrl.Builder encodedUsername(java.lang.String r7) {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r7 == 0) goto L15
                r4 = 0
                r5 = 1
                java.lang.String r1 = " \"':;<=>@[]^`{}|/\\?#"
                r2 = 1
                r3 = 0
                r0 = r7
                java.lang.String r7 = okhttp3.HttpUrl.canonicalize(r0, r1, r2, r3, r4, r5)
                r6.encodedUsername = r7
                return r6
            L15:
                java.lang.NullPointerException r7 = new java.lang.NullPointerException
                java.lang.String r0 = "encodedUsername == null"
                r7.<init>(r0)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.encodedUsername(java.lang.String):okhttp3.HttpUrl$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.HttpUrl.Builder password(java.lang.String r7) {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r7 == 0) goto L15
                r4 = 0
                r5 = 1
                java.lang.String r1 = " \"':;<=>@[]^`{}|/\\?#"
                r2 = 0
                r3 = 0
                r0 = r7
                java.lang.String r7 = okhttp3.HttpUrl.canonicalize(r0, r1, r2, r3, r4, r5)
                r6.encodedPassword = r7
                return r6
            L15:
                java.lang.NullPointerException r7 = new java.lang.NullPointerException
                java.lang.String r0 = "password == null"
                r7.<init>(r0)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.password(java.lang.String):okhttp3.HttpUrl$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.HttpUrl.Builder encodedPassword(java.lang.String r7) {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r7 == 0) goto L15
                r4 = 0
                r5 = 1
                java.lang.String r1 = " \"':;<=>@[]^`{}|/\\?#"
                r2 = 1
                r3 = 0
                r0 = r7
                java.lang.String r7 = okhttp3.HttpUrl.canonicalize(r0, r1, r2, r3, r4, r5)
                r6.encodedPassword = r7
                return r6
            L15:
                java.lang.NullPointerException r7 = new java.lang.NullPointerException
                java.lang.String r0 = "encodedPassword == null"
                r7.<init>(r0)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.encodedPassword(java.lang.String):okhttp3.HttpUrl$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.HttpUrl.Builder host(java.lang.String r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r4 == 0) goto L2a
                r0 = 0
                int r1 = r4.length()
                java.lang.String r0 = canonicalizeHost(r4, r0, r1)
                if (r0 == 0) goto L15
                r3.host = r0
                return r3
            L15:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "unexpected host: "
                r1.<init>(r2)
                java.lang.StringBuilder r4 = r1.append(r4)
                java.lang.String r4 = r4.toString()
                r0.<init>(r4)
                throw r0
            L2a:
                java.lang.NullPointerException r4 = new java.lang.NullPointerException
                java.lang.String r0 = "host == null"
                r4.<init>(r0)
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.host(java.lang.String):okhttp3.HttpUrl$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.HttpUrl.Builder port(int r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r4 <= 0) goto Lf
                r0 = 65535(0xffff, float:9.1834E-41)
                if (r4 > r0) goto Lf
                r3.port = r4
                return r3
            Lf:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "unexpected port: "
                r1.<init>(r2)
                java.lang.StringBuilder r4 = r1.append(r4)
                java.lang.String r4 = r4.toString()
                r0.<init>(r4)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.port(int):okhttp3.HttpUrl$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        int effectivePort() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r2.port
                r1 = -1
                if (r0 == r1) goto Lb
                goto L11
            Lb:
                java.lang.String r0 = r2.scheme
                int r0 = okhttp3.HttpUrl.defaultPort(r0)
            L11:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.effectivePort():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.HttpUrl.Builder addPathSegment(java.lang.String r7) {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r7 == 0) goto L14
                int r3 = r7.length()
                r4 = 0
                r5 = 0
                r2 = 0
                r0 = r6
                r1 = r7
                r0.push(r1, r2, r3, r4, r5)
                return r6
            L14:
                java.lang.NullPointerException r7 = new java.lang.NullPointerException
                java.lang.String r0 = "pathSegment == null"
                r7.<init>(r0)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.addPathSegment(java.lang.String):okhttp3.HttpUrl$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.HttpUrl.Builder addPathSegments(java.lang.String r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r2 == 0) goto Ld
                r0 = 0
                okhttp3.HttpUrl$Builder r2 = r1.addPathSegments(r2, r0)
                return r2
            Ld:
                java.lang.NullPointerException r2 = new java.lang.NullPointerException
                java.lang.String r0 = "pathSegments == null"
                r2.<init>(r0)
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.addPathSegments(java.lang.String):okhttp3.HttpUrl$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.HttpUrl.Builder addEncodedPathSegment(java.lang.String r7) {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r7 == 0) goto L14
                int r3 = r7.length()
                r4 = 0
                r5 = 1
                r2 = 0
                r0 = r6
                r1 = r7
                r0.push(r1, r2, r3, r4, r5)
                return r6
            L14:
                java.lang.NullPointerException r7 = new java.lang.NullPointerException
                java.lang.String r0 = "encodedPathSegment == null"
                r7.<init>(r0)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.addEncodedPathSegment(java.lang.String):okhttp3.HttpUrl$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.HttpUrl.Builder addEncodedPathSegments(java.lang.String r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r2 == 0) goto Ld
                r0 = 1
                okhttp3.HttpUrl$Builder r2 = r1.addPathSegments(r2, r0)
                return r2
            Ld:
                java.lang.NullPointerException r2 = new java.lang.NullPointerException
                java.lang.String r0 = "encodedPathSegments == null"
                r2.<init>(r0)
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.addEncodedPathSegments(java.lang.String):okhttp3.HttpUrl$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private okhttp3.HttpUrl.Builder addPathSegments(java.lang.String r9, boolean r10) {
            /*
                r8 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                r3 = r0
            L7:
                int r1 = r9.length()
                java.lang.String r2 = "/\\"
                int r7 = okhttp3.internal.Util.delimiterOffset(r9, r3, r1, r2)
                int r1 = r9.length()
                if (r7 >= r1) goto L1a
                r1 = 1
                r5 = r1
                goto L1b
            L1a:
                r5 = r0
            L1b:
                r1 = r8
                r2 = r9
                r4 = r7
                r6 = r10
                r1.push(r2, r3, r4, r5, r6)
                int r3 = r7 + 1
                int r1 = r9.length()
                if (r3 <= r1) goto L7
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.addPathSegments(java.lang.String, boolean):okhttp3.HttpUrl$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.HttpUrl.Builder setPathSegment(int r9, java.lang.String r10) {
            /*
                r8 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r10 == 0) goto L3e
                int r2 = r10.length()
                r6 = 0
                r7 = 1
                r1 = 0
                java.lang.String r3 = " \"<>^`{}|/\\?#"
                r4 = 0
                r5 = 0
                r0 = r10
                java.lang.String r0 = okhttp3.HttpUrl.canonicalize(r0, r1, r2, r3, r4, r5, r6, r7)
                boolean r1 = r8.isDot(r0)
                if (r1 != 0) goto L29
                boolean r1 = r8.isDotDot(r0)
                if (r1 != 0) goto L29
                java.util.List<java.lang.String> r10 = r8.encodedPathSegments
                r10.set(r9, r0)
                return r8
            L29:
                java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "unexpected path segment: "
                r0.<init>(r1)
                java.lang.StringBuilder r10 = r0.append(r10)
                java.lang.String r10 = r10.toString()
                r9.<init>(r10)
                throw r9
            L3e:
                java.lang.NullPointerException r9 = new java.lang.NullPointerException
                java.lang.String r10 = "pathSegment == null"
                r9.<init>(r10)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.setPathSegment(int, java.lang.String):okhttp3.HttpUrl$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.HttpUrl.Builder setEncodedPathSegment(int r9, java.lang.String r10) {
            /*
                r8 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r10 == 0) goto L3e
                int r2 = r10.length()
                r6 = 0
                r7 = 1
                r1 = 0
                java.lang.String r3 = " \"<>^`{}|/\\?#"
                r4 = 1
                r5 = 0
                r0 = r10
                java.lang.String r0 = okhttp3.HttpUrl.canonicalize(r0, r1, r2, r3, r4, r5, r6, r7)
                java.util.List<java.lang.String> r1 = r8.encodedPathSegments
                r1.set(r9, r0)
                boolean r9 = r8.isDot(r0)
                if (r9 != 0) goto L29
                boolean r9 = r8.isDotDot(r0)
                if (r9 != 0) goto L29
                return r8
            L29:
                java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "unexpected path segment: "
                r0.<init>(r1)
                java.lang.StringBuilder r10 = r0.append(r10)
                java.lang.String r10 = r10.toString()
                r9.<init>(r10)
                throw r9
            L3e:
                java.lang.NullPointerException r9 = new java.lang.NullPointerException
                java.lang.String r10 = "encodedPathSegment == null"
                r9.<init>(r10)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.setEncodedPathSegment(int, java.lang.String):okhttp3.HttpUrl$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.HttpUrl.Builder removePathSegment(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<java.lang.String> r0 = r1.encodedPathSegments
                r0.remove(r2)
                java.util.List<java.lang.String> r2 = r1.encodedPathSegments
                boolean r2 = r2.isEmpty()
                if (r2 == 0) goto L19
                java.util.List<java.lang.String> r2 = r1.encodedPathSegments
                java.lang.String r0 = ""
                r2.add(r0)
            L19:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.removePathSegment(int):okhttp3.HttpUrl$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.HttpUrl.Builder encodedPath(java.lang.String r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r4 == 0) goto L2d
                java.lang.String r0 = "/"
                boolean r0 = r4.startsWith(r0)
                if (r0 == 0) goto L18
                r0 = 0
                int r1 = r4.length()
                r3.resolvePath(r4, r0, r1)
                return r3
            L18:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "unexpected encodedPath: "
                r1.<init>(r2)
                java.lang.StringBuilder r4 = r1.append(r4)
                java.lang.String r4 = r4.toString()
                r0.<init>(r4)
                throw r0
            L2d:
                java.lang.NullPointerException r4 = new java.lang.NullPointerException
                java.lang.String r0 = "encodedPath == null"
                r4.<init>(r0)
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.encodedPath(java.lang.String):okhttp3.HttpUrl$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.HttpUrl.Builder query(java.lang.String r7) {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r7 == 0) goto L17
                r4 = 1
                r5 = 1
                java.lang.String r1 = " \"'<>#"
                r2 = 0
                r3 = 0
                r0 = r7
                java.lang.String r7 = okhttp3.HttpUrl.canonicalize(r0, r1, r2, r3, r4, r5)
                java.util.List r7 = okhttp3.HttpUrl.queryStringToNamesAndValues(r7)
                goto L18
            L17:
                r7 = 0
            L18:
                r6.encodedQueryNamesAndValues = r7
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.query(java.lang.String):okhttp3.HttpUrl$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.HttpUrl.Builder encodedQuery(java.lang.String r7) {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r7 == 0) goto L17
                r4 = 1
                r5 = 1
                java.lang.String r1 = " \"'<>#"
                r2 = 1
                r3 = 0
                r0 = r7
                java.lang.String r7 = okhttp3.HttpUrl.canonicalize(r0, r1, r2, r3, r4, r5)
                java.util.List r7 = okhttp3.HttpUrl.queryStringToNamesAndValues(r7)
                goto L18
            L17:
                r7 = 0
            L18:
                r6.encodedQueryNamesAndValues = r7
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.encodedQuery(java.lang.String):okhttp3.HttpUrl$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.HttpUrl.Builder addQueryParameter(java.lang.String r8, java.lang.String r9) {
            /*
                r7 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r8 == 0) goto L37
                java.util.List<java.lang.String> r0 = r7.encodedQueryNamesAndValues
                if (r0 != 0) goto L12
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r7.encodedQueryNamesAndValues = r0
            L12:
                java.util.List<java.lang.String> r0 = r7.encodedQueryNamesAndValues
                r5 = 1
                r6 = 1
                java.lang.String r2 = " \"'<>#&="
                r3 = 0
                r4 = 0
                r1 = r8
                java.lang.String r8 = okhttp3.HttpUrl.canonicalize(r1, r2, r3, r4, r5, r6)
                r0.add(r8)
                java.util.List<java.lang.String> r8 = r7.encodedQueryNamesAndValues
                if (r9 == 0) goto L32
                r4 = 1
                r5 = 1
                java.lang.String r1 = " \"'<>#&="
                r2 = 0
                r3 = 0
                r0 = r9
                java.lang.String r9 = okhttp3.HttpUrl.canonicalize(r0, r1, r2, r3, r4, r5)
                goto L33
            L32:
                r9 = 0
            L33:
                r8.add(r9)
                return r7
            L37:
                java.lang.NullPointerException r8 = new java.lang.NullPointerException
                java.lang.String r9 = "name == null"
                r8.<init>(r9)
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.addQueryParameter(java.lang.String, java.lang.String):okhttp3.HttpUrl$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.HttpUrl.Builder addEncodedQueryParameter(java.lang.String r8, java.lang.String r9) {
            /*
                r7 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r8 == 0) goto L37
                java.util.List<java.lang.String> r0 = r7.encodedQueryNamesAndValues
                if (r0 != 0) goto L12
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r7.encodedQueryNamesAndValues = r0
            L12:
                java.util.List<java.lang.String> r0 = r7.encodedQueryNamesAndValues
                r5 = 1
                r6 = 1
                java.lang.String r2 = " \"'<>#&="
                r3 = 1
                r4 = 0
                r1 = r8
                java.lang.String r8 = okhttp3.HttpUrl.canonicalize(r1, r2, r3, r4, r5, r6)
                r0.add(r8)
                java.util.List<java.lang.String> r8 = r7.encodedQueryNamesAndValues
                if (r9 == 0) goto L32
                r4 = 1
                r5 = 1
                java.lang.String r1 = " \"'<>#&="
                r2 = 1
                r3 = 0
                r0 = r9
                java.lang.String r9 = okhttp3.HttpUrl.canonicalize(r0, r1, r2, r3, r4, r5)
                goto L33
            L32:
                r9 = 0
            L33:
                r8.add(r9)
                return r7
            L37:
                java.lang.NullPointerException r8 = new java.lang.NullPointerException
                java.lang.String r9 = "encodedName == null"
                r8.<init>(r9)
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.addEncodedQueryParameter(java.lang.String, java.lang.String):okhttp3.HttpUrl$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.HttpUrl.Builder setQueryParameter(java.lang.String r2, java.lang.String r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.removeAllQueryParameters(r2)
                r1.addQueryParameter(r2, r3)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.setQueryParameter(java.lang.String, java.lang.String):okhttp3.HttpUrl$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.HttpUrl.Builder setEncodedQueryParameter(java.lang.String r2, java.lang.String r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.removeAllEncodedQueryParameters(r2)
                r1.addEncodedQueryParameter(r2, r3)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.setEncodedQueryParameter(java.lang.String, java.lang.String):okhttp3.HttpUrl$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.HttpUrl.Builder removeAllQueryParameters(java.lang.String r8) {
            /*
                r7 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r8 == 0) goto L1b
                java.util.List<java.lang.String> r0 = r7.encodedQueryNamesAndValues
                if (r0 != 0) goto Lc
                return r7
            Lc:
                r5 = 1
                r6 = 1
                java.lang.String r2 = " \"'<>#&="
                r3 = 0
                r4 = 0
                r1 = r8
                java.lang.String r8 = okhttp3.HttpUrl.canonicalize(r1, r2, r3, r4, r5, r6)
                r7.removeAllCanonicalQueryParameters(r8)
                return r7
            L1b:
                java.lang.NullPointerException r8 = new java.lang.NullPointerException
                java.lang.String r0 = "name == null"
                r8.<init>(r0)
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.removeAllQueryParameters(java.lang.String):okhttp3.HttpUrl$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.HttpUrl.Builder removeAllEncodedQueryParameters(java.lang.String r8) {
            /*
                r7 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r8 == 0) goto L1b
                java.util.List<java.lang.String> r0 = r7.encodedQueryNamesAndValues
                if (r0 != 0) goto Lc
                return r7
            Lc:
                r5 = 1
                r6 = 1
                java.lang.String r2 = " \"'<>#&="
                r3 = 1
                r4 = 0
                r1 = r8
                java.lang.String r8 = okhttp3.HttpUrl.canonicalize(r1, r2, r3, r4, r5, r6)
                r7.removeAllCanonicalQueryParameters(r8)
                return r7
            L1b:
                java.lang.NullPointerException r8 = new java.lang.NullPointerException
                java.lang.String r0 = "encodedName == null"
                r8.<init>(r0)
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.removeAllEncodedQueryParameters(java.lang.String):okhttp3.HttpUrl$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void removeAllCanonicalQueryParameters(java.lang.String r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<java.lang.String> r0 = r3.encodedQueryNamesAndValues
                int r0 = r0.size()
                int r0 = r0 + (-2)
            Ld:
                if (r0 < 0) goto L36
                java.util.List<java.lang.String> r1 = r3.encodedQueryNamesAndValues
                java.lang.Object r1 = r1.get(r0)
                boolean r1 = r4.equals(r1)
                if (r1 == 0) goto L33
                java.util.List<java.lang.String> r1 = r3.encodedQueryNamesAndValues
                int r2 = r0 + 1
                r1.remove(r2)
                java.util.List<java.lang.String> r1 = r3.encodedQueryNamesAndValues
                r1.remove(r0)
                java.util.List<java.lang.String> r1 = r3.encodedQueryNamesAndValues
                boolean r1 = r1.isEmpty()
                if (r1 == 0) goto L33
                r4 = 0
                r3.encodedQueryNamesAndValues = r4
                return
            L33:
                int r0 = r0 + (-2)
                goto Ld
            L36:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.removeAllCanonicalQueryParameters(java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.HttpUrl.Builder fragment(java.lang.String r7) {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r7 == 0) goto L13
                r4 = 0
                r5 = 0
                java.lang.String r1 = ""
                r2 = 0
                r3 = 0
                r0 = r7
                java.lang.String r7 = okhttp3.HttpUrl.canonicalize(r0, r1, r2, r3, r4, r5)
                goto L14
            L13:
                r7 = 0
            L14:
                r6.encodedFragment = r7
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.fragment(java.lang.String):okhttp3.HttpUrl$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.HttpUrl.Builder encodedFragment(java.lang.String r7) {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r7 == 0) goto L13
                r4 = 0
                r5 = 0
                java.lang.String r1 = ""
                r2 = 1
                r3 = 0
                r0 = r7
                java.lang.String r7 = okhttp3.HttpUrl.canonicalize(r0, r1, r2, r3, r4, r5)
                goto L14
            L13:
                r7 = 0
            L14:
                r6.encodedFragment = r7
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.encodedFragment(java.lang.String):okhttp3.HttpUrl$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        okhttp3.HttpUrl.Builder reencodeForUri() {
            /*
                r10 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<java.lang.String> r0 = r10.encodedPathSegments
                int r0 = r0.size()
                r1 = 0
                r2 = r1
            Ld:
                if (r2 >= r0) goto L2a
                java.util.List<java.lang.String> r3 = r10.encodedPathSegments
                java.lang.Object r3 = r3.get(r2)
                r4 = r3
                java.lang.String r4 = (java.lang.String) r4
                java.util.List<java.lang.String> r3 = r10.encodedPathSegments
                r8 = 0
                r9 = 1
                java.lang.String r5 = "[]"
                r6 = 1
                r7 = 1
                java.lang.String r4 = okhttp3.HttpUrl.canonicalize(r4, r5, r6, r7, r8, r9)
                r3.set(r2, r4)
                int r2 = r2 + 1
                goto Ld
            L2a:
                java.util.List<java.lang.String> r0 = r10.encodedQueryNamesAndValues
                if (r0 == 0) goto L51
                int r0 = r0.size()
            L32:
                if (r1 >= r0) goto L51
                java.util.List<java.lang.String> r2 = r10.encodedQueryNamesAndValues
                java.lang.Object r2 = r2.get(r1)
                r3 = r2
                java.lang.String r3 = (java.lang.String) r3
                if (r3 == 0) goto L4e
                java.util.List<java.lang.String> r2 = r10.encodedQueryNamesAndValues
                r7 = 1
                r8 = 1
                java.lang.String r4 = "\\^`{|}"
                r5 = 1
                r6 = 1
                java.lang.String r3 = okhttp3.HttpUrl.canonicalize(r3, r4, r5, r6, r7, r8)
                r2.set(r1, r3)
            L4e:
                int r1 = r1 + 1
                goto L32
            L51:
                java.lang.String r2 = r10.encodedFragment
                if (r2 == 0) goto L61
                r6 = 0
                r7 = 0
                java.lang.String r3 = " \"#<>\\^`{|}"
                r4 = 1
                r5 = 1
                java.lang.String r0 = okhttp3.HttpUrl.canonicalize(r2, r3, r4, r5, r6, r7)
                r10.encodedFragment = r0
            L61:
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.reencodeForUri():okhttp3.HttpUrl$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.HttpUrl build() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = r2.scheme
                if (r0 == 0) goto L1b
                java.lang.String r0 = r2.host
                if (r0 == 0) goto L13
                okhttp3.HttpUrl r0 = new okhttp3.HttpUrl
                r0.<init>(r2)
                return r0
            L13:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "host == null"
                r0.<init>(r1)
                throw r0
            L1b:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "scheme == null"
                r0.<init>(r1)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.build():okhttp3.HttpUrl");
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
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = r4.scheme
                r0.append(r1)
                java.lang.String r1 = "://"
                r0.append(r1)
                java.lang.String r1 = r4.encodedUsername
                boolean r1 = r1.isEmpty()
                r2 = 58
                if (r1 == 0) goto L26
                java.lang.String r1 = r4.encodedPassword
                boolean r1 = r1.isEmpty()
                if (r1 != 0) goto L40
            L26:
                java.lang.String r1 = r4.encodedUsername
                r0.append(r1)
                java.lang.String r1 = r4.encodedPassword
                boolean r1 = r1.isEmpty()
                if (r1 != 0) goto L3b
                r0.append(r2)
                java.lang.String r1 = r4.encodedPassword
                r0.append(r1)
            L3b:
                r1 = 64
                r0.append(r1)
            L40:
                java.lang.String r1 = r4.host
                int r1 = r1.indexOf(r2)
                r3 = -1
                if (r1 == r3) goto L59
                r1 = 91
                r0.append(r1)
                java.lang.String r1 = r4.host
                r0.append(r1)
                r1 = 93
                r0.append(r1)
                goto L5e
            L59:
                java.lang.String r1 = r4.host
                r0.append(r1)
            L5e:
                int r1 = r4.effectivePort()
                java.lang.String r3 = r4.scheme
                int r3 = okhttp3.HttpUrl.defaultPort(r3)
                if (r1 == r3) goto L70
                r0.append(r2)
                r0.append(r1)
            L70:
                java.util.List<java.lang.String> r1 = r4.encodedPathSegments
                okhttp3.HttpUrl.pathSegmentsToString(r0, r1)
                java.util.List<java.lang.String> r1 = r4.encodedQueryNamesAndValues
                if (r1 == 0) goto L83
                r1 = 63
                r0.append(r1)
                java.util.List<java.lang.String> r1 = r4.encodedQueryNamesAndValues
                okhttp3.HttpUrl.namesAndValuesToQueryString(r0, r1)
            L83:
                java.lang.String r1 = r4.encodedFragment
                if (r1 == 0) goto L91
                r1 = 35
                r0.append(r1)
                java.lang.String r1 = r4.encodedFragment
                r0.append(r1)
            L91:
                java.lang.String r0 = r0.toString()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.toString():java.lang.String");
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        static final class ParseResult {
            private static final /* synthetic */ ParseResult[] $VALUES;
            public static final ParseResult INVALID_HOST;
            public static final ParseResult INVALID_PORT;
            public static final ParseResult MISSING_SCHEME;
            public static final ParseResult SUCCESS;
            public static final ParseResult UNSUPPORTED_SCHEME;

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            private ParseResult(java.lang.String r2, int r3) {
                /*
                    r1 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    r1.<init>(r2, r3)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.ParseResult.<init>(java.lang.String, int):void");
            }

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            public static okhttp3.HttpUrl.Builder.ParseResult valueOf(java.lang.String r1) {
                /*
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    java.lang.Class<okhttp3.HttpUrl$Builder$ParseResult> r0 = okhttp3.HttpUrl.Builder.ParseResult.class
                    java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                    okhttp3.HttpUrl$Builder$ParseResult r1 = (okhttp3.HttpUrl.Builder.ParseResult) r1
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.ParseResult.valueOf(java.lang.String):okhttp3.HttpUrl$Builder$ParseResult");
            }

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            public static okhttp3.HttpUrl.Builder.ParseResult[] values() {
                /*
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    okhttp3.HttpUrl$Builder$ParseResult[] r0 = okhttp3.HttpUrl.Builder.ParseResult.$VALUES
                    java.lang.Object r0 = r0.clone()
                    okhttp3.HttpUrl$Builder$ParseResult[] r0 = (okhttp3.HttpUrl.Builder.ParseResult[]) r0
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.ParseResult.values():okhttp3.HttpUrl$Builder$ParseResult[]");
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
                    okhttp3.HttpUrl$Builder$ParseResult r0 = new okhttp3.HttpUrl$Builder$ParseResult
                    java.lang.String r1 = "SUCCESS"
                    r2 = 0
                    r0.<init>(r1, r2)
                    okhttp3.HttpUrl.Builder.ParseResult.SUCCESS = r0
                    okhttp3.HttpUrl$Builder$ParseResult r1 = new okhttp3.HttpUrl$Builder$ParseResult
                    java.lang.String r2 = "MISSING_SCHEME"
                    r3 = 1
                    r1.<init>(r2, r3)
                    okhttp3.HttpUrl.Builder.ParseResult.MISSING_SCHEME = r1
                    okhttp3.HttpUrl$Builder$ParseResult r2 = new okhttp3.HttpUrl$Builder$ParseResult
                    java.lang.String r3 = "UNSUPPORTED_SCHEME"
                    r4 = 2
                    r2.<init>(r3, r4)
                    okhttp3.HttpUrl.Builder.ParseResult.UNSUPPORTED_SCHEME = r2
                    okhttp3.HttpUrl$Builder$ParseResult r3 = new okhttp3.HttpUrl$Builder$ParseResult
                    java.lang.String r4 = "INVALID_PORT"
                    r5 = 3
                    r3.<init>(r4, r5)
                    okhttp3.HttpUrl.Builder.ParseResult.INVALID_PORT = r3
                    okhttp3.HttpUrl$Builder$ParseResult r4 = new okhttp3.HttpUrl$Builder$ParseResult
                    java.lang.String r5 = "INVALID_HOST"
                    r6 = 4
                    r4.<init>(r5, r6)
                    okhttp3.HttpUrl.Builder.ParseResult.INVALID_HOST = r4
                    okhttp3.HttpUrl$Builder$ParseResult[] r0 = new okhttp3.HttpUrl.Builder.ParseResult[]{r0, r1, r2, r3, r4}
                    okhttp3.HttpUrl.Builder.ParseResult.$VALUES = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.ParseResult.<clinit>():void");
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
        okhttp3.HttpUrl.Builder.ParseResult parse(okhttp3.HttpUrl r21, java.lang.String r22) {
            /*
                Method dump skipped, instruction units count: 471
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.parse(okhttp3.HttpUrl, java.lang.String):okhttp3.HttpUrl$Builder$ParseResult");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void resolvePath(java.lang.String r11, int r12, int r13) {
            /*
                r10 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r12 != r13) goto L8
                return
            L8:
                char r0 = r11.charAt(r12)
                r1 = 47
                java.lang.String r2 = ""
                r3 = 1
                if (r0 == r1) goto L23
                r1 = 92
                if (r0 != r1) goto L18
                goto L23
            L18:
                java.util.List<java.lang.String> r0 = r10.encodedPathSegments
                int r1 = r0.size()
                int r1 = r1 - r3
                r0.set(r1, r2)
                goto L2e
            L23:
                java.util.List<java.lang.String> r0 = r10.encodedPathSegments
                r0.clear()
                java.util.List<java.lang.String> r0 = r10.encodedPathSegments
                r0.add(r2)
                goto L46
            L2e:
                r6 = r12
                if (r6 >= r13) goto L49
                java.lang.String r12 = "/\\"
                int r12 = okhttp3.internal.Util.delimiterOffset(r11, r6, r13, r12)
                if (r12 >= r13) goto L3b
                r0 = r3
                goto L3c
            L3b:
                r0 = 0
            L3c:
                r9 = 1
                r4 = r10
                r5 = r11
                r7 = r12
                r8 = r0
                r4.push(r5, r6, r7, r8, r9)
                if (r0 == 0) goto L2e
            L46:
                int r12 = r12 + 1
                goto L2e
            L49:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.resolvePath(java.lang.String, int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void push(java.lang.String r9, int r10, int r11, boolean r12, boolean r13) {
            /*
                r8 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r6 = 0
                r7 = 1
                java.lang.String r3 = " \"<>^`{}|/\\?#"
                r5 = 0
                r0 = r9
                r1 = r10
                r2 = r11
                r4 = r13
                java.lang.String r9 = okhttp3.HttpUrl.canonicalize(r0, r1, r2, r3, r4, r5, r6, r7)
                boolean r10 = r8.isDot(r9)
                if (r10 == 0) goto L19
                return
            L19:
                boolean r10 = r8.isDotDot(r9)
                if (r10 == 0) goto L23
                r8.pop()
                return
            L23:
                java.util.List<java.lang.String> r10 = r8.encodedPathSegments
                int r11 = r10.size()
                int r11 = r11 + (-1)
                java.lang.Object r10 = r10.get(r11)
                java.lang.String r10 = (java.lang.String) r10
                boolean r10 = r10.isEmpty()
                if (r10 == 0) goto L43
                java.util.List<java.lang.String> r10 = r8.encodedPathSegments
                int r11 = r10.size()
                int r11 = r11 + (-1)
                r10.set(r11, r9)
                goto L48
            L43:
                java.util.List<java.lang.String> r10 = r8.encodedPathSegments
                r10.add(r9)
            L48:
                if (r12 == 0) goto L51
                java.util.List<java.lang.String> r9 = r8.encodedPathSegments
                java.lang.String r10 = ""
                r9.add(r10)
            L51:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.push(java.lang.String, int, int, boolean, boolean):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private boolean isDot(java.lang.String r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = "."
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L18
                java.lang.String r0 = "%2e"
                boolean r2 = r2.equalsIgnoreCase(r0)
                if (r2 == 0) goto L16
                goto L18
            L16:
                r2 = 0
                goto L19
            L18:
                r2 = 1
            L19:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.isDot(java.lang.String):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private boolean isDotDot(java.lang.String r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = ".."
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L28
                java.lang.String r0 = "%2e."
                boolean r0 = r2.equalsIgnoreCase(r0)
                if (r0 != 0) goto L28
                java.lang.String r0 = ".%2e"
                boolean r0 = r2.equalsIgnoreCase(r0)
                if (r0 != 0) goto L28
                java.lang.String r0 = "%2e%2e"
                boolean r2 = r2.equalsIgnoreCase(r0)
                if (r2 == 0) goto L26
                goto L28
            L26:
                r2 = 0
                goto L29
            L28:
                r2 = 1
            L29:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.isDotDot(java.lang.String):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void pop() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<java.lang.String> r0 = r3.encodedPathSegments
                int r1 = r0.size()
                int r1 = r1 + (-1)
                java.lang.Object r0 = r0.remove(r1)
                java.lang.String r0 = (java.lang.String) r0
                boolean r0 = r0.isEmpty()
                java.lang.String r1 = ""
                if (r0 == 0) goto L2f
                java.util.List<java.lang.String> r0 = r3.encodedPathSegments
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L2f
                java.util.List<java.lang.String> r0 = r3.encodedPathSegments
                int r2 = r0.size()
                int r2 = r2 + (-1)
                r0.set(r2, r1)
                goto L34
            L2f:
                java.util.List<java.lang.String> r0 = r3.encodedPathSegments
                r0.add(r1)
            L34:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.pop():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static int schemeDelimiterOffset(java.lang.String r7, int r8, int r9) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r9 - r8
                r1 = 2
                r2 = -1
                if (r0 >= r1) goto Lc
                return r2
            Lc:
                char r0 = r7.charAt(r8)
                r1 = 90
                r3 = 122(0x7a, float:1.71E-43)
                r4 = 65
                r5 = 97
                if (r0 < r5) goto L1c
                if (r0 <= r3) goto L21
            L1c:
                if (r0 < r4) goto L4b
                if (r0 <= r1) goto L21
                goto L4b
            L21:
                int r8 = r8 + 1
                if (r8 >= r9) goto L4b
                char r0 = r7.charAt(r8)
                if (r0 < r5) goto L2d
                if (r0 <= r3) goto L21
            L2d:
                if (r0 < r4) goto L31
                if (r0 <= r1) goto L21
            L31:
                r6 = 48
                if (r0 < r6) goto L39
                r6 = 57
                if (r0 <= r6) goto L21
            L39:
                r6 = 43
                if (r0 == r6) goto L21
                r6 = 45
                if (r0 == r6) goto L21
                r6 = 46
                if (r0 != r6) goto L46
                goto L21
            L46:
                r7 = 58
                if (r0 != r7) goto L4b
                return r8
            L4b:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.schemeDelimiterOffset(java.lang.String, int, int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static int slashCount(java.lang.String r3, int r4, int r5) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
            L6:
                if (r4 >= r5) goto L19
                char r1 = r3.charAt(r4)
                r2 = 92
                if (r1 == r2) goto L14
                r2 = 47
                if (r1 != r2) goto L19
            L14:
                int r0 = r0 + 1
                int r4 = r4 + 1
                goto L6
            L19:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.slashCount(java.lang.String, int, int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static int portColonOffset(java.lang.String r2, int r3, int r4) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r3 >= r4) goto L24
                char r0 = r2.charAt(r3)
                r1 = 58
                if (r0 == r1) goto L23
                r1 = 91
                if (r0 == r1) goto L14
                goto L20
            L14:
                int r3 = r3 + 1
                if (r3 >= r4) goto L20
                char r0 = r2.charAt(r3)
                r1 = 93
                if (r0 != r1) goto L14
            L20:
                int r3 = r3 + 1
                goto L5
            L23:
                return r3
            L24:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.portColonOffset(java.lang.String, int, int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static java.lang.String canonicalizeHost(java.lang.String r1, int r2, int r3) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                java.lang.String r1 = okhttp3.HttpUrl.percentDecode(r1, r2, r3, r0)
                java.lang.String r2 = ":"
                boolean r2 = r1.contains(r2)
                if (r2 == 0) goto L4d
                java.lang.String r2 = "["
                boolean r2 = r1.startsWith(r2)
                if (r2 == 0) goto L2d
                java.lang.String r2 = "]"
                boolean r2 = r1.endsWith(r2)
                if (r2 == 0) goto L2d
                int r2 = r1.length()
                r3 = 1
                int r2 = r2 - r3
                java.net.InetAddress r1 = decodeIpv6(r1, r3, r2)
                goto L35
            L2d:
                int r2 = r1.length()
                java.net.InetAddress r1 = decodeIpv6(r1, r0, r2)
            L35:
                if (r1 != 0) goto L39
                r1 = 0
                return r1
            L39:
                byte[] r1 = r1.getAddress()
                int r2 = r1.length
                r3 = 16
                if (r2 != r3) goto L47
                java.lang.String r1 = inet6AddressToAscii(r1)
                return r1
            L47:
                java.lang.AssertionError r1 = new java.lang.AssertionError
                r1.<init>()
                throw r1
            L4d:
                java.lang.String r1 = okhttp3.internal.Util.domainToAscii(r1)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.canonicalizeHost(java.lang.String, int, int):java.lang.String");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static java.net.InetAddress decodeIpv6(java.lang.String r12, int r13, int r14) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 16
                byte[] r1 = new byte[r0]
                r2 = 0
                r3 = -1
                r4 = r2
                r5 = r3
                r6 = r5
            Le:
                r7 = 0
                if (r13 >= r14) goto L7e
                if (r4 != r0) goto L14
                return r7
            L14:
                int r8 = r13 + 2
                r9 = 2
                if (r8 > r14) goto L2c
                java.lang.String r10 = "::"
                boolean r10 = r12.regionMatches(r13, r10, r2, r9)
                if (r10 == 0) goto L2c
                if (r5 == r3) goto L24
                return r7
            L24:
                int r4 = r4 + 2
                r5 = r4
                if (r8 != r14) goto L2a
                goto L7e
            L2a:
                r6 = r8
                goto L50
            L2c:
                if (r4 == 0) goto L4f
                java.lang.String r8 = ":"
                r10 = 1
                boolean r8 = r12.regionMatches(r13, r8, r2, r10)
                if (r8 == 0) goto L3a
                int r13 = r13 + 1
                goto L4f
            L3a:
                java.lang.String r8 = "."
                boolean r13 = r12.regionMatches(r13, r8, r2, r10)
                if (r13 == 0) goto L4e
                int r13 = r4 + (-2)
                boolean r12 = decodeIpv4Suffix(r12, r6, r14, r1, r13)
                if (r12 != 0) goto L4b
                return r7
            L4b:
                int r4 = r4 + 2
                goto L7e
            L4e:
                return r7
            L4f:
                r6 = r13
            L50:
                r8 = r2
                r13 = r6
            L52:
                if (r13 >= r14) goto L65
                char r10 = r12.charAt(r13)
                int r10 = okhttp3.HttpUrl.decodeHexDigit(r10)
                if (r10 != r3) goto L5f
                goto L65
            L5f:
                int r8 = r8 << 4
                int r8 = r8 + r10
                int r13 = r13 + 1
                goto L52
            L65:
                int r10 = r13 - r6
                if (r10 == 0) goto L7d
                r11 = 4
                if (r10 <= r11) goto L6d
                goto L7d
            L6d:
                int r7 = r4 + 1
                int r10 = r8 >>> 8
                r10 = r10 & 255(0xff, float:3.57E-43)
                byte r10 = (byte) r10
                r1[r4] = r10
                int r4 = r4 + r9
                r8 = r8 & 255(0xff, float:3.57E-43)
                byte r8 = (byte) r8
                r1[r7] = r8
                goto Le
            L7d:
                return r7
            L7e:
                if (r4 == r0) goto L8f
                if (r5 != r3) goto L83
                return r7
            L83:
                int r12 = r4 - r5
                int r13 = 16 - r12
                java.lang.System.arraycopy(r1, r5, r1, r13, r12)
                int r0 = r0 - r4
                int r0 = r0 + r5
                java.util.Arrays.fill(r1, r5, r0, r2)
            L8f:
                java.net.InetAddress r12 = java.net.InetAddress.getByAddress(r1)     // Catch: java.net.UnknownHostException -> L94
                return r12
            L94:
                java.lang.AssertionError r12 = new java.lang.AssertionError
                r12.<init>()
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.decodeIpv6(java.lang.String, int, int):java.net.InetAddress");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static boolean decodeIpv4Suffix(java.lang.String r7, int r8, int r9, byte[] r10, int r11) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = r11
            L6:
                r1 = 0
                if (r8 >= r9) goto L49
                int r2 = r10.length
                if (r0 != r2) goto Ld
                return r1
            Ld:
                if (r0 == r11) goto L1a
                char r2 = r7.charAt(r8)
                r3 = 46
                if (r2 == r3) goto L18
                return r1
            L18:
                int r8 = r8 + 1
            L1a:
                r2 = r8
                r3 = r1
            L1c:
                if (r2 >= r9) goto L3c
                char r4 = r7.charAt(r2)
                r5 = 48
                if (r4 < r5) goto L3c
                r6 = 57
                if (r4 <= r6) goto L2b
                goto L3c
            L2b:
                if (r3 != 0) goto L30
                if (r8 == r2) goto L30
                return r1
            L30:
                int r3 = r3 * 10
                int r3 = r3 + r4
                int r3 = r3 - r5
                r4 = 255(0xff, float:3.57E-43)
                if (r3 <= r4) goto L39
                return r1
            L39:
                int r2 = r2 + 1
                goto L1c
            L3c:
                int r8 = r2 - r8
                if (r8 != 0) goto L41
                return r1
            L41:
                int r8 = r0 + 1
                byte r1 = (byte) r3
                r10[r0] = r1
                r0 = r8
                r8 = r2
                goto L6
            L49:
                int r11 = r11 + 4
                if (r0 == r11) goto L4e
                return r1
            L4e:
                r7 = 1
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.decodeIpv4Suffix(java.lang.String, int, int, byte[], int):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static java.lang.String inet6AddressToAscii(byte[] r8) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = -1
                r1 = 0
                r2 = r1
                r3 = r2
            L9:
                int r4 = r8.length
                r5 = 16
                if (r2 >= r4) goto L27
                r4 = r2
            Lf:
                if (r4 >= r5) goto L1e
                r6 = r8[r4]
                if (r6 != 0) goto L1e
                int r6 = r4 + 1
                r6 = r8[r6]
                if (r6 != 0) goto L1e
                int r4 = r4 + 2
                goto Lf
            L1e:
                int r5 = r4 - r2
                if (r5 <= r3) goto L24
                r0 = r2
                r3 = r5
            L24:
                int r2 = r4 + 2
                goto L9
            L27:
                okio.Buffer r2 = new okio.Buffer
                r2.<init>()
            L2c:
                int r4 = r8.length
                if (r1 >= r4) goto L56
                r4 = 58
                if (r1 != r0) goto L3d
                r2.writeByte(r4)
                int r1 = r1 + r3
                if (r1 != r5) goto L2c
                r2.writeByte(r4)
                goto L2c
            L3d:
                if (r1 <= 0) goto L42
                r2.writeByte(r4)
            L42:
                r4 = r8[r1]
                r4 = r4 & 255(0xff, float:3.57E-43)
                int r4 = r4 << 8
                int r6 = r1 + 1
                r6 = r8[r6]
                r6 = r6 & 255(0xff, float:3.57E-43)
                r4 = r4 | r6
                long r6 = (long) r4
                r2.writeHexadecimalUnsignedLong(r6)
                int r1 = r1 + 2
                goto L2c
            L56:
                java.lang.String r8 = r2.readUtf8()
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.inet6AddressToAscii(byte[]):java.lang.String");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static int parsePort(java.lang.String r9, int r10, int r11) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = -1
                java.lang.String r4 = ""
                r7 = 0
                r8 = 1
                r5 = 0
                r6 = 0
                r1 = r9
                r2 = r10
                r3 = r11
                java.lang.String r9 = okhttp3.HttpUrl.canonicalize(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.NumberFormatException -> L1f
                int r9 = java.lang.Integer.parseInt(r9)     // Catch: java.lang.NumberFormatException -> L1f
                if (r9 <= 0) goto L1f
                r10 = 65535(0xffff, float:9.1834E-41)
                if (r9 > r10) goto L1f
                return r9
            L1f:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.parsePort(java.lang.String, int, int):int");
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
    static java.lang.String percentDecode(java.lang.String r2, boolean r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            int r1 = r2.length()
            java.lang.String r2 = percentDecode(r2, r0, r1, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.percentDecode(java.lang.String, boolean):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.List<java.lang.String> percentDecode(java.util.List<java.lang.String> r5, boolean r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.size()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            r2 = 0
        Lf:
            if (r2 >= r0) goto L25
            java.lang.Object r3 = r5.get(r2)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto L1e
            java.lang.String r3 = percentDecode(r3, r6)
            goto L1f
        L1e:
            r3 = 0
        L1f:
            r1.add(r3)
            int r2 = r2 + 1
            goto Lf
        L25:
            java.util.List r5 = java.util.Collections.unmodifiableList(r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.percentDecode(java.util.List, boolean):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.lang.String percentDecode(java.lang.String r3, int r4, int r5, boolean r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r4
        L6:
            if (r0 >= r5) goto L2a
            char r1 = r3.charAt(r0)
            r2 = 37
            if (r1 == r2) goto L1a
            r2 = 43
            if (r1 != r2) goto L17
            if (r6 == 0) goto L17
            goto L1a
        L17:
            int r0 = r0 + 1
            goto L6
        L1a:
            okio.Buffer r1 = new okio.Buffer
            r1.<init>()
            r1.writeUtf8(r3, r4, r0)
            percentDecode(r1, r3, r0, r5, r6)
            java.lang.String r3 = r1.readUtf8()
            return r3
        L2a:
            java.lang.String r3 = r3.substring(r4, r5)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.percentDecode(java.lang.String, int, int, boolean):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void percentDecode(okio.Buffer r5, java.lang.String r6, int r7, int r8, boolean r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r7 >= r8) goto L47
            int r0 = r6.codePointAt(r7)
            r1 = 37
            if (r0 != r1) goto L32
            int r1 = r7 + 2
            if (r1 >= r8) goto L32
            int r2 = r7 + 1
            char r2 = r6.charAt(r2)
            int r2 = decodeHexDigit(r2)
            char r3 = r6.charAt(r1)
            int r3 = decodeHexDigit(r3)
            r4 = -1
            if (r2 == r4) goto L3e
            if (r3 == r4) goto L3e
            int r7 = r2 << 4
            int r7 = r7 + r3
            r5.writeByte(r7)
            r7 = r1
            goto L41
        L32:
            r1 = 43
            if (r0 != r1) goto L3e
            if (r9 == 0) goto L3e
            r1 = 32
            r5.writeByte(r1)
            goto L41
        L3e:
            r5.writeUtf8CodePoint(r0)
        L41:
            int r0 = java.lang.Character.charCount(r0)
            int r7 = r7 + r0
            goto L5
        L47:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.percentDecode(okio.Buffer, java.lang.String, int, int, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static boolean percentEncoded(java.lang.String r2, int r3, int r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3 + 2
            if (r0 >= r4) goto L29
            char r4 = r2.charAt(r3)
            r1 = 37
            if (r4 != r1) goto L29
            r4 = 1
            int r3 = r3 + r4
            char r3 = r2.charAt(r3)
            int r3 = decodeHexDigit(r3)
            r1 = -1
            if (r3 == r1) goto L29
            char r2 = r2.charAt(r0)
            int r2 = decodeHexDigit(r2)
            if (r2 == r1) goto L29
            goto L2a
        L29:
            r4 = 0
        L2a:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.percentEncoded(java.lang.String, int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.lang.String canonicalize(java.lang.String r10, int r11, int r12, java.lang.String r13, boolean r14, boolean r15, boolean r16, boolean r17) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1 = r10
            r3 = r12
            r2 = r11
        L8:
            if (r2 >= r3) goto L5b
            int r0 = r10.codePointAt(r2)
            r4 = 32
            if (r0 < r4) goto L3f
            r4 = 127(0x7f, float:1.78E-43)
            if (r0 == r4) goto L3f
            r4 = 128(0x80, float:1.8E-43)
            if (r0 < r4) goto L1c
            if (r17 != 0) goto L3f
        L1c:
            r4 = r13
            int r5 = r13.indexOf(r0)
            r6 = -1
            if (r5 != r6) goto L40
            r5 = 37
            if (r0 != r5) goto L32
            if (r14 == 0) goto L40
            if (r15 == 0) goto L32
            boolean r5 = percentEncoded(r10, r2, r12)
            if (r5 == 0) goto L40
        L32:
            r5 = 43
            if (r0 != r5) goto L39
            if (r16 == 0) goto L39
            goto L40
        L39:
            int r0 = java.lang.Character.charCount(r0)
            int r2 = r2 + r0
            goto L8
        L3f:
            r4 = r13
        L40:
            okio.Buffer r9 = new okio.Buffer
            r9.<init>()
            r0 = r11
            r9.writeUtf8(r10, r11, r2)
            r0 = r9
            r1 = r10
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r8 = r17
            canonicalize(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            java.lang.String r0 = r9.readUtf8()
            return r0
        L5b:
            r0 = r11
            java.lang.String r0 = r10.substring(r11, r12)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.canonicalize(java.lang.String, int, int, java.lang.String, boolean, boolean, boolean, boolean):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void canonicalize(okio.Buffer r6, java.lang.String r7, int r8, int r9, java.lang.String r10, boolean r11, boolean r12, boolean r13, boolean r14) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            if (r8 >= r9) goto L8c
            int r1 = r7.codePointAt(r8)
            if (r11 == 0) goto L20
            r2 = 9
            if (r1 == r2) goto L85
            r2 = 10
            if (r1 == r2) goto L85
            r2 = 12
            if (r1 == r2) goto L85
            r2 = 13
            if (r1 != r2) goto L20
            goto L85
        L20:
            r2 = 43
            if (r1 != r2) goto L31
            if (r13 == 0) goto L31
            if (r11 == 0) goto L2b
            java.lang.String r2 = "+"
            goto L2d
        L2b:
            java.lang.String r2 = "%2B"
        L2d:
            r6.writeUtf8(r2)
            goto L85
        L31:
            r2 = 32
            r3 = 37
            if (r1 < r2) goto L59
            r2 = 127(0x7f, float:1.78E-43)
            if (r1 == r2) goto L59
            r2 = 128(0x80, float:1.8E-43)
            if (r1 < r2) goto L41
            if (r14 != 0) goto L59
        L41:
            int r2 = r10.indexOf(r1)
            r4 = -1
            if (r2 != r4) goto L59
            if (r1 != r3) goto L55
            if (r11 == 0) goto L59
            if (r12 == 0) goto L55
            boolean r2 = percentEncoded(r7, r8, r9)
            if (r2 != 0) goto L55
            goto L59
        L55:
            r6.writeUtf8CodePoint(r1)
            goto L85
        L59:
            if (r0 != 0) goto L60
            okio.Buffer r0 = new okio.Buffer
            r0.<init>()
        L60:
            r0.writeUtf8CodePoint(r1)
        L63:
            boolean r2 = r0.exhausted()
            if (r2 != 0) goto L85
            byte r2 = r0.readByte()
            r4 = r2 & 255(0xff, float:3.57E-43)
            r6.writeByte(r3)
            char[] r5 = okhttp3.HttpUrl.HEX_DIGITS
            int r4 = r4 >> 4
            r4 = r4 & 15
            char r4 = r5[r4]
            r6.writeByte(r4)
            r2 = r2 & 15
            char r2 = r5[r2]
            r6.writeByte(r2)
            goto L63
        L85:
            int r1 = java.lang.Character.charCount(r1)
            int r8 = r8 + r1
            goto L6
        L8c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.canonicalize(okio.Buffer, java.lang.String, int, int, java.lang.String, boolean, boolean, boolean, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.lang.String canonicalize(java.lang.String r8, java.lang.String r9, boolean r10, boolean r11, boolean r12, boolean r13) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1 = 0
            int r2 = r8.length()
            r0 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r7 = r13
            java.lang.String r8 = canonicalize(r0, r1, r2, r3, r4, r5, r6, r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.canonicalize(java.lang.String, java.lang.String, boolean, boolean, boolean, boolean):java.lang.String");
    }
}
