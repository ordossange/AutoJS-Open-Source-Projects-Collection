package okhttp3.internal.http2;

import java.util.List;
import okhttp3.OkHttpClient;
import okhttp3.internal.connection.StreamAllocation;
import okhttp3.internal.http.HttpCodec;
import okio.ByteString;
import okio.ForwardingSource;

/* JADX INFO: loaded from: classes2.dex */
public final class Http2Codec implements HttpCodec {
    private static final ByteString CONNECTION;
    private static final ByteString ENCODING;
    private static final ByteString HOST;
    private static final List<ByteString> HTTP_2_SKIPPED_REQUEST_HEADERS;
    private static final List<ByteString> HTTP_2_SKIPPED_RESPONSE_HEADERS;
    private static final ByteString KEEP_ALIVE;
    private static final ByteString PROXY_CONNECTION;
    private static final ByteString TE;
    private static final ByteString TRANSFER_ENCODING;
    private static final ByteString UPGRADE;
    private final OkHttpClient client;
    private final Http2Connection connection;
    private Http2Stream stream;
    final StreamAllocation streamAllocation;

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
            java.lang.String r0 = "connection"
            okio.ByteString r0 = okio.ByteString.encodeUtf8(r0)
            okhttp3.internal.http2.Http2Codec.CONNECTION = r0
            java.lang.String r1 = "host"
            okio.ByteString r1 = okio.ByteString.encodeUtf8(r1)
            okhttp3.internal.http2.Http2Codec.HOST = r1
            java.lang.String r2 = "keep-alive"
            okio.ByteString r2 = okio.ByteString.encodeUtf8(r2)
            okhttp3.internal.http2.Http2Codec.KEEP_ALIVE = r2
            java.lang.String r3 = "proxy-connection"
            okio.ByteString r3 = okio.ByteString.encodeUtf8(r3)
            okhttp3.internal.http2.Http2Codec.PROXY_CONNECTION = r3
            java.lang.String r4 = "transfer-encoding"
            okio.ByteString r4 = okio.ByteString.encodeUtf8(r4)
            okhttp3.internal.http2.Http2Codec.TRANSFER_ENCODING = r4
            java.lang.String r5 = "te"
            okio.ByteString r5 = okio.ByteString.encodeUtf8(r5)
            okhttp3.internal.http2.Http2Codec.TE = r5
            java.lang.String r6 = "encoding"
            okio.ByteString r6 = okio.ByteString.encodeUtf8(r6)
            okhttp3.internal.http2.Http2Codec.ENCODING = r6
            java.lang.String r7 = "upgrade"
            okio.ByteString r7 = okio.ByteString.encodeUtf8(r7)
            okhttp3.internal.http2.Http2Codec.UPGRADE = r7
            r8 = 12
            okio.ByteString[] r8 = new okio.ByteString[r8]
            r9 = 0
            r8[r9] = r0
            r10 = 1
            r8[r10] = r1
            r11 = 2
            r8[r11] = r2
            r12 = 3
            r8[r12] = r3
            r13 = 4
            r8[r13] = r5
            r14 = 5
            r8[r14] = r4
            r15 = 6
            r8[r15] = r6
            r16 = 7
            r8[r16] = r7
            okio.ByteString r17 = okhttp3.internal.http2.Header.TARGET_METHOD
            r15 = 8
            r8[r15] = r17
            r17 = 9
            okio.ByteString r18 = okhttp3.internal.http2.Header.TARGET_PATH
            r8[r17] = r18
            r17 = 10
            okio.ByteString r18 = okhttp3.internal.http2.Header.TARGET_SCHEME
            r8[r17] = r18
            r17 = 11
            okio.ByteString r18 = okhttp3.internal.http2.Header.TARGET_AUTHORITY
            r8[r17] = r18
            java.util.List r8 = okhttp3.internal.Util.immutableList(r8)
            okhttp3.internal.http2.Http2Codec.HTTP_2_SKIPPED_REQUEST_HEADERS = r8
            okio.ByteString[] r8 = new okio.ByteString[r15]
            r8[r9] = r0
            r8[r10] = r1
            r8[r11] = r2
            r8[r12] = r3
            r8[r13] = r5
            r8[r14] = r4
            r0 = 6
            r8[r0] = r6
            r8[r16] = r7
            java.util.List r0 = okhttp3.internal.Util.immutableList(r8)
            okhttp3.internal.http2.Http2Codec.HTTP_2_SKIPPED_RESPONSE_HEADERS = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Codec.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Http2Codec(okhttp3.OkHttpClient r2, okhttp3.internal.connection.StreamAllocation r3, okhttp3.internal.http2.Http2Connection r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.client = r2
            r1.streamAllocation = r3
            r1.connection = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Codec.<init>(okhttp3.OkHttpClient, okhttp3.internal.connection.StreamAllocation, okhttp3.internal.http2.Http2Connection):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // okhttp3.internal.http.HttpCodec
    public okio.Sink createRequestBody(okhttp3.Request r2, long r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.internal.http2.Http2Stream r2 = r1.stream
            okio.Sink r2 = r2.getSink()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Codec.createRequestBody(okhttp3.Request, long):okio.Sink");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // okhttp3.internal.http.HttpCodec
    public void writeRequestHeaders(okhttp3.Request r4) throws java.io.IOException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.internal.http2.Http2Stream r0 = r3.stream
            if (r0 == 0) goto La
            return
        La:
            okhttp3.RequestBody r0 = r4.body()
            if (r0 == 0) goto L12
            r0 = 1
            goto L13
        L12:
            r0 = 0
        L13:
            java.util.List r4 = http2HeadersList(r4)
            okhttp3.internal.http2.Http2Connection r1 = r3.connection
            okhttp3.internal.http2.Http2Stream r4 = r1.newStream(r4, r0)
            r3.stream = r4
            okio.Timeout r4 = r4.readTimeout()
            okhttp3.OkHttpClient r0 = r3.client
            int r0 = r0.readTimeoutMillis()
            long r0 = (long) r0
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS
            r4.timeout(r0, r2)
            okhttp3.internal.http2.Http2Stream r4 = r3.stream
            okio.Timeout r4 = r4.writeTimeout()
            okhttp3.OkHttpClient r0 = r3.client
            int r0 = r0.writeTimeoutMillis()
            long r0 = (long) r0
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS
            r4.timeout(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Codec.writeRequestHeaders(okhttp3.Request):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // okhttp3.internal.http.HttpCodec
    public void flushRequest() throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.internal.http2.Http2Connection r0 = r1.connection
            r0.flush()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Codec.flushRequest():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // okhttp3.internal.http.HttpCodec
    public void finishRequest() throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.internal.http2.Http2Stream r0 = r1.stream
            okio.Sink r0 = r0.getSink()
            r0.close()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Codec.finishRequest():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // okhttp3.internal.http.HttpCodec
    public okhttp3.Response.Builder readResponseHeaders(boolean r3) throws java.io.IOException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.internal.http2.Http2Stream r0 = r2.stream
            java.util.List r0 = r0.takeResponseHeaders()
            okhttp3.Response$Builder r0 = readHttp2HeadersList(r0)
            if (r3 == 0) goto L1d
            okhttp3.internal.Internal r3 = okhttp3.internal.Internal.instance
            int r3 = r3.code(r0)
            r1 = 100
            if (r3 != r1) goto L1d
            r3 = 0
            return r3
        L1d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Codec.readResponseHeaders(boolean):okhttp3.Response$Builder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.util.List<okhttp3.internal.http2.Header> http2HeadersList(okhttp3.Request r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.Headers r0 = r6.headers()
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r0.size()
            int r2 = r2 + 4
            r1.<init>(r2)
            okhttp3.internal.http2.Header r2 = new okhttp3.internal.http2.Header
            okio.ByteString r3 = okhttp3.internal.http2.Header.TARGET_METHOD
            java.lang.String r4 = r6.method()
            r2.<init>(r3, r4)
            r1.add(r2)
            okhttp3.internal.http2.Header r2 = new okhttp3.internal.http2.Header
            okio.ByteString r3 = okhttp3.internal.http2.Header.TARGET_PATH
            okhttp3.HttpUrl r4 = r6.url()
            java.lang.String r4 = okhttp3.internal.http.RequestLine.requestPath(r4)
            r2.<init>(r3, r4)
            r1.add(r2)
            java.lang.String r2 = "Host"
            java.lang.String r2 = r6.header(r2)
            if (r2 == 0) goto L46
            okhttp3.internal.http2.Header r3 = new okhttp3.internal.http2.Header
            okio.ByteString r4 = okhttp3.internal.http2.Header.TARGET_AUTHORITY
            r3.<init>(r4, r2)
            r1.add(r3)
        L46:
            okhttp3.internal.http2.Header r2 = new okhttp3.internal.http2.Header
            okio.ByteString r3 = okhttp3.internal.http2.Header.TARGET_SCHEME
            okhttp3.HttpUrl r6 = r6.url()
            java.lang.String r6 = r6.scheme()
            r2.<init>(r3, r6)
            r1.add(r2)
            int r6 = r0.size()
            r2 = 0
        L5d:
            if (r2 >= r6) goto L84
            java.lang.String r3 = r0.name(r2)
            java.util.Locale r4 = java.util.Locale.US
            java.lang.String r3 = r3.toLowerCase(r4)
            okio.ByteString r3 = okio.ByteString.encodeUtf8(r3)
            java.util.List<okio.ByteString> r4 = okhttp3.internal.http2.Http2Codec.HTTP_2_SKIPPED_REQUEST_HEADERS
            boolean r4 = r4.contains(r3)
            if (r4 != 0) goto L81
            okhttp3.internal.http2.Header r4 = new okhttp3.internal.http2.Header
            java.lang.String r5 = r0.value(r2)
            r4.<init>(r3, r5)
            r1.add(r4)
        L81:
            int r2 = r2 + 1
            goto L5d
        L84:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Codec.http2HeadersList(okhttp3.Request):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static okhttp3.Response.Builder readHttp2HeadersList(java.util.List<okhttp3.internal.http2.Header> r8) throws java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.Headers$Builder r0 = new okhttp3.Headers$Builder
            r0.<init>()
            int r1 = r8.size()
            r2 = 0
            r3 = 0
            r4 = r2
        L11:
            if (r3 >= r1) goto L62
            java.lang.Object r5 = r8.get(r3)
            okhttp3.internal.http2.Header r5 = (okhttp3.internal.http2.Header) r5
            if (r5 != 0) goto L2a
            if (r4 == 0) goto L5f
            int r5 = r4.code
            r6 = 100
            if (r5 != r6) goto L5f
            okhttp3.Headers$Builder r0 = new okhttp3.Headers$Builder
            r0.<init>()
            r4 = r2
            goto L5f
        L2a:
            okio.ByteString r6 = r5.name
            okio.ByteString r5 = r5.value
            java.lang.String r5 = r5.utf8()
            okio.ByteString r7 = okhttp3.internal.http2.Header.RESPONSE_STATUS
            boolean r7 = r6.equals(r7)
            if (r7 == 0) goto L4e
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "HTTP/1.1 "
            r4.<init>(r6)
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            okhttp3.internal.http.StatusLine r4 = okhttp3.internal.http.StatusLine.parse(r4)
            goto L5f
        L4e:
            java.util.List<okio.ByteString> r7 = okhttp3.internal.http2.Http2Codec.HTTP_2_SKIPPED_RESPONSE_HEADERS
            boolean r7 = r7.contains(r6)
            if (r7 != 0) goto L5f
            okhttp3.internal.Internal r7 = okhttp3.internal.Internal.instance
            java.lang.String r6 = r6.utf8()
            r7.addLenient(r0, r6, r5)
        L5f:
            int r3 = r3 + 1
            goto L11
        L62:
            if (r4 == 0) goto L84
            okhttp3.Response$Builder r8 = new okhttp3.Response$Builder
            r8.<init>()
            okhttp3.Protocol r1 = okhttp3.Protocol.HTTP_2
            okhttp3.Response$Builder r8 = r8.protocol(r1)
            int r1 = r4.code
            okhttp3.Response$Builder r8 = r8.code(r1)
            java.lang.String r1 = r4.message
            okhttp3.Response$Builder r8 = r8.message(r1)
            okhttp3.Headers r0 = r0.build()
            okhttp3.Response$Builder r8 = r8.headers(r0)
            return r8
        L84:
            java.net.ProtocolException r8 = new java.net.ProtocolException
            java.lang.String r0 = "Expected ':status' header not present"
            r8.<init>(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Codec.readHttp2HeadersList(java.util.List):okhttp3.Response$Builder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // okhttp3.internal.http.HttpCodec
    public okhttp3.ResponseBody openResponseBody(okhttp3.Response r3) throws java.io.IOException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.internal.http2.Http2Codec$StreamFinishingSource r0 = new okhttp3.internal.http2.Http2Codec$StreamFinishingSource
            okhttp3.internal.http2.Http2Stream r1 = r2.stream
            okio.Source r1 = r1.getSource()
            r0.<init>(r2, r1)
            okhttp3.internal.http.RealResponseBody r1 = new okhttp3.internal.http.RealResponseBody
            okhttp3.Headers r3 = r3.headers()
            okio.BufferedSource r0 = okio.Okio.buffer(r0)
            r1.<init>(r3, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Codec.openResponseBody(okhttp3.Response):okhttp3.ResponseBody");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // okhttp3.internal.http.HttpCodec
    public void cancel() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.internal.http2.Http2Stream r0 = r2.stream
            if (r0 == 0) goto Le
            okhttp3.internal.http2.ErrorCode r1 = okhttp3.internal.http2.ErrorCode.CANCEL
            r0.closeLater(r1)
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Codec.cancel():void");
    }

    class StreamFinishingSource extends ForwardingSource {
        final /* synthetic */ Http2Codec this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public StreamFinishingSource(okhttp3.internal.http2.Http2Codec r2, okio.Source r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.this$0 = r2
                r1.<init>(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Codec.StreamFinishingSource.<init>(okhttp3.internal.http2.Http2Codec, okio.Source):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // okio.ForwardingSource, okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws java.io.IOException {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okhttp3.internal.http2.Http2Codec r0 = r3.this$0
                okhttp3.internal.connection.StreamAllocation r0 = r0.streamAllocation
                r1 = 0
                okhttp3.internal.http2.Http2Codec r2 = r3.this$0
                r0.streamFinished(r1, r2)
                super.close()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Codec.StreamFinishingSource.close():void");
        }
    }
}
