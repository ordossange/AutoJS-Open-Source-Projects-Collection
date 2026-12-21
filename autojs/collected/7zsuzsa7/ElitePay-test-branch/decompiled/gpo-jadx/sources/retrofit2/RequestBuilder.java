package retrofit2;

import okhttp3.FormBody;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;

/* JADX INFO: loaded from: classes2.dex */
final class RequestBuilder {
    private static final char[] HEX_DIGITS;
    private static final String PATH_SEGMENT_ALWAYS_ENCODE_SET = " \"<>^`{}|\\?#";
    private final HttpUrl baseUrl;
    private RequestBody body;
    private MediaType contentType;
    private FormBody.Builder formBuilder;
    private final boolean hasBody;
    private final String method;
    private MultipartBody.Builder multipartBuilder;
    private String relativeUrl;
    private final Request.Builder requestBuilder;
    private HttpUrl.Builder urlBuilder;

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
            retrofit2.RequestBuilder.HEX_DIGITS = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.RequestBuilder.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    RequestBuilder(java.lang.String r2, okhttp3.HttpUrl r3, java.lang.String r4, okhttp3.Headers r5, okhttp3.MediaType r6, boolean r7, boolean r8, boolean r9) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.method = r2
            r1.baseUrl = r3
            r1.relativeUrl = r4
            okhttp3.Request$Builder r2 = new okhttp3.Request$Builder
            r2.<init>()
            r1.requestBuilder = r2
            r1.contentType = r6
            r1.hasBody = r7
            if (r5 == 0) goto L1e
            r2.headers(r5)
        L1e:
            if (r8 == 0) goto L28
            okhttp3.FormBody$Builder r2 = new okhttp3.FormBody$Builder
            r2.<init>()
            r1.formBuilder = r2
            goto L36
        L28:
            if (r9 == 0) goto L36
            okhttp3.MultipartBody$Builder r2 = new okhttp3.MultipartBody$Builder
            r2.<init>()
            r1.multipartBuilder = r2
            okhttp3.MediaType r3 = okhttp3.MultipartBody.FORM
            r2.setType(r3)
        L36:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.RequestBuilder.<init>(java.lang.String, okhttp3.HttpUrl, java.lang.String, okhttp3.Headers, okhttp3.MediaType, boolean, boolean, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void setRelativeUrl(java.lang.Object r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto Le
            java.lang.String r2 = r2.toString()
            r1.relativeUrl = r2
            return
        Le:
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.String r0 = "@Url parameter is null."
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.RequestBuilder.setRelativeUrl(java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void addHeader(java.lang.String r3, java.lang.String r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Content-Type"
            boolean r0 = r0.equalsIgnoreCase(r3)
            if (r0 == 0) goto L2b
            okhttp3.MediaType r3 = okhttp3.MediaType.parse(r4)
            if (r3 == 0) goto L16
            r2.contentType = r3
            goto L30
        L16:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Malformed content type: "
            r0.<init>(r1)
            java.lang.StringBuilder r4 = r0.append(r4)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L2b:
            okhttp3.Request$Builder r0 = r2.requestBuilder
            r0.addHeader(r3, r4)
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.RequestBuilder.addHeader(java.lang.String, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void addPathParam(java.lang.String r4, java.lang.String r5, boolean r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r3.relativeUrl
            if (r0 == 0) goto L29
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "{"
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r1 = "}"
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = canonicalizeForPath(r5, r6)
            java.lang.String r4 = r0.replace(r4, r5)
            r3.relativeUrl = r4
            return
        L29:
            java.lang.AssertionError r4 = new java.lang.AssertionError
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.RequestBuilder.addPathParam(java.lang.String, java.lang.String, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String canonicalizeForPath(java.lang.String r6, boolean r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.length()
            r1 = 0
            r2 = r1
        Lb:
            if (r2 >= r0) goto L42
            int r3 = r6.codePointAt(r2)
            r4 = 32
            if (r3 < r4) goto L33
            r4 = 127(0x7f, float:1.78E-43)
            if (r3 >= r4) goto L33
            java.lang.String r4 = " \"<>^`{}|\\?#"
            int r4 = r4.indexOf(r3)
            r5 = -1
            if (r4 != r5) goto L33
            if (r7 != 0) goto L2d
            r4 = 47
            if (r3 == r4) goto L33
            r4 = 37
            if (r3 != r4) goto L2d
            goto L33
        L2d:
            int r3 = java.lang.Character.charCount(r3)
            int r2 = r2 + r3
            goto Lb
        L33:
            okio.Buffer r3 = new okio.Buffer
            r3.<init>()
            r3.writeUtf8(r6, r1, r2)
            canonicalizeForPath(r3, r6, r2, r0, r7)
            java.lang.String r6 = r3.readUtf8()
        L42:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.RequestBuilder.canonicalizeForPath(java.lang.String, boolean):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void canonicalizeForPath(okio.Buffer r6, java.lang.String r7, int r8, int r9, boolean r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            if (r8 >= r9) goto L71
            int r1 = r7.codePointAt(r8)
            if (r10 == 0) goto L1f
            r2 = 9
            if (r1 == r2) goto L6b
            r2 = 10
            if (r1 == r2) goto L6b
            r2 = 12
            if (r1 == r2) goto L6b
            r2 = 13
            if (r1 != r2) goto L1f
            goto L6b
        L1f:
            r2 = 32
            r3 = 37
            if (r1 < r2) goto L3f
            r2 = 127(0x7f, float:1.78E-43)
            if (r1 >= r2) goto L3f
            java.lang.String r2 = " \"<>^`{}|\\?#"
            int r2 = r2.indexOf(r1)
            r4 = -1
            if (r2 != r4) goto L3f
            if (r10 != 0) goto L3b
            r2 = 47
            if (r1 == r2) goto L3f
            if (r1 != r3) goto L3b
            goto L3f
        L3b:
            r6.writeUtf8CodePoint(r1)
            goto L6b
        L3f:
            if (r0 != 0) goto L46
            okio.Buffer r0 = new okio.Buffer
            r0.<init>()
        L46:
            r0.writeUtf8CodePoint(r1)
        L49:
            boolean r2 = r0.exhausted()
            if (r2 != 0) goto L6b
            byte r2 = r0.readByte()
            r4 = r2 & 255(0xff, float:3.57E-43)
            r6.writeByte(r3)
            char[] r5 = retrofit2.RequestBuilder.HEX_DIGITS
            int r4 = r4 >> 4
            r4 = r4 & 15
            char r4 = r5[r4]
            r6.writeByte(r4)
            r2 = r2 & 15
            char r2 = r5[r2]
            r6.writeByte(r2)
            goto L49
        L6b:
            int r1 = java.lang.Character.charCount(r1)
            int r8 = r8 + r1
            goto L6
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.RequestBuilder.canonicalizeForPath(okio.Buffer, java.lang.String, int, int, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void addQueryParam(java.lang.String r3, java.lang.String r4, boolean r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r2.relativeUrl
            if (r0 == 0) goto L3a
            okhttp3.HttpUrl r1 = r2.baseUrl
            okhttp3.HttpUrl$Builder r0 = r1.newBuilder(r0)
            r2.urlBuilder = r0
            if (r0 == 0) goto L17
            r0 = 0
            r2.relativeUrl = r0
            goto L3a
        L17:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Malformed URL. Base: "
            r4.<init>(r5)
            okhttp3.HttpUrl r5 = r2.baseUrl
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r5 = ", Relative: "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r5 = r2.relativeUrl
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L3a:
            if (r5 == 0) goto L42
            okhttp3.HttpUrl$Builder r5 = r2.urlBuilder
            r5.addEncodedQueryParameter(r3, r4)
            goto L47
        L42:
            okhttp3.HttpUrl$Builder r5 = r2.urlBuilder
            r5.addQueryParameter(r3, r4)
        L47:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.RequestBuilder.addQueryParam(java.lang.String, java.lang.String, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void addFormField(java.lang.String r2, java.lang.String r3, boolean r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 == 0) goto Ld
            okhttp3.FormBody$Builder r4 = r1.formBuilder
            r4.addEncoded(r2, r3)
            goto L12
        Ld:
            okhttp3.FormBody$Builder r4 = r1.formBuilder
            r4.add(r2, r3)
        L12:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.RequestBuilder.addFormField(java.lang.String, java.lang.String, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void addPart(okhttp3.Headers r2, okhttp3.RequestBody r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.MultipartBody$Builder r0 = r1.multipartBuilder
            r0.addPart(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.RequestBuilder.addPart(okhttp3.Headers, okhttp3.RequestBody):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void addPart(okhttp3.MultipartBody.Part r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.MultipartBody$Builder r0 = r1.multipartBuilder
            r0.addPart(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.RequestBuilder.addPart(okhttp3.MultipartBody$Part):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void setBody(okhttp3.RequestBody r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.body = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.RequestBuilder.setBody(okhttp3.RequestBody):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    okhttp3.Request build() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.HttpUrl$Builder r0 = r5.urlBuilder
            if (r0 == 0) goto Le
            okhttp3.HttpUrl r0 = r0.build()
            goto L18
        Le:
            okhttp3.HttpUrl r0 = r5.baseUrl
            java.lang.String r1 = r5.relativeUrl
            okhttp3.HttpUrl r0 = r0.resolve(r1)
            if (r0 == 0) goto L63
        L18:
            okhttp3.RequestBody r1 = r5.body
            if (r1 != 0) goto L3a
            okhttp3.FormBody$Builder r2 = r5.formBuilder
            if (r2 == 0) goto L25
            okhttp3.FormBody r1 = r2.build()
            goto L3a
        L25:
            okhttp3.MultipartBody$Builder r2 = r5.multipartBuilder
            if (r2 == 0) goto L2e
            okhttp3.MultipartBody r1 = r2.build()
            goto L3a
        L2e:
            boolean r2 = r5.hasBody
            if (r2 == 0) goto L3a
            r1 = 0
            byte[] r1 = new byte[r1]
            r2 = 0
            okhttp3.RequestBody r1 = okhttp3.RequestBody.create(r2, r1)
        L3a:
            okhttp3.MediaType r2 = r5.contentType
            if (r2 == 0) goto L52
            if (r1 == 0) goto L47
            retrofit2.RequestBuilder$ContentTypeOverridingRequestBody r3 = new retrofit2.RequestBuilder$ContentTypeOverridingRequestBody
            r3.<init>(r1, r2)
            r1 = r3
            goto L52
        L47:
            okhttp3.Request$Builder r3 = r5.requestBuilder
            java.lang.String r4 = "Content-Type"
            java.lang.String r2 = r2.toString()
            r3.addHeader(r4, r2)
        L52:
            okhttp3.Request$Builder r2 = r5.requestBuilder
            okhttp3.Request$Builder r0 = r2.url(r0)
            java.lang.String r2 = r5.method
            okhttp3.Request$Builder r0 = r0.method(r2, r1)
            okhttp3.Request r0 = r0.build()
            return r0
        L63:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Malformed URL. Base: "
            r1.<init>(r2)
            okhttp3.HttpUrl r2 = r5.baseUrl
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", Relative: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = r5.relativeUrl
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.RequestBuilder.build():okhttp3.Request");
    }

    private static class ContentTypeOverridingRequestBody extends RequestBody {
        private final MediaType contentType;
        private final RequestBody delegate;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        ContentTypeOverridingRequestBody(okhttp3.RequestBody r2, okhttp3.MediaType r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.delegate = r2
                r1.contentType = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.RequestBuilder.ContentTypeOverridingRequestBody.<init>(okhttp3.RequestBody, okhttp3.MediaType):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // okhttp3.RequestBody
        public okhttp3.MediaType contentType() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okhttp3.MediaType r0 = r1.contentType
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.RequestBuilder.ContentTypeOverridingRequestBody.contentType():okhttp3.MediaType");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // okhttp3.RequestBody
        public long contentLength() throws java.io.IOException {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okhttp3.RequestBody r0 = r2.delegate
                long r0 = r0.contentLength()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.RequestBuilder.ContentTypeOverridingRequestBody.contentLength():long");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // okhttp3.RequestBody
        public void writeTo(okio.BufferedSink r2) throws java.io.IOException {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okhttp3.RequestBody r0 = r1.delegate
                r0.writeTo(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.RequestBuilder.ContentTypeOverridingRequestBody.writeTo(okio.BufferedSink):void");
        }
    }
}
