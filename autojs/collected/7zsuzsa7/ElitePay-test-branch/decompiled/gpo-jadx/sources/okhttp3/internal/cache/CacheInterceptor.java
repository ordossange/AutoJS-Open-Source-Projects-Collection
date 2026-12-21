package okhttp3.internal.cache;

import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes2.dex */
public final class CacheInterceptor implements Interceptor {
    final InternalCache cache;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public CacheInterceptor(okhttp3.internal.cache.InternalCache r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.cache = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.CacheInterceptor.<init>(okhttp3.internal.cache.InternalCache):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // okhttp3.Interceptor
    public okhttp3.Response intercept(okhttp3.Interceptor.Chain r6) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.CacheInterceptor.intercept(okhttp3.Interceptor$Chain):okhttp3.Response");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static okhttp3.Response stripBody(okhttp3.Response r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r1 == 0) goto L1a
            okhttp3.ResponseBody r0 = r1.body()
            if (r0 == 0) goto L1a
            okhttp3.Response$Builder r1 = r1.newBuilder()
            r0 = 0
            okhttp3.Response$Builder r1 = r1.body(r0)
            okhttp3.Response r1 = r1.build()
        L1a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.CacheInterceptor.stripBody(okhttp3.Response):okhttp3.Response");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private okhttp3.internal.cache.CacheRequest maybeCache(okhttp3.Response r3, okhttp3.Request r4, okhttp3.internal.cache.InternalCache r5) throws java.io.IOException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r5 != 0) goto L9
            return r0
        L9:
            boolean r1 = okhttp3.internal.cache.CacheStrategy.isCacheable(r3, r4)
            if (r1 != 0) goto L1d
            java.lang.String r3 = r4.method()
            boolean r3 = okhttp3.internal.http.HttpMethod.invalidatesCache(r3)
            if (r3 == 0) goto L1c
            r5.remove(r4)     // Catch: java.io.IOException -> L1c
        L1c:
            return r0
        L1d:
            okhttp3.internal.cache.CacheRequest r3 = r5.put(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.CacheInterceptor.maybeCache(okhttp3.Response, okhttp3.Request, okhttp3.internal.cache.InternalCache):okhttp3.internal.cache.CacheRequest");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private okhttp3.Response cacheWritingResponse(okhttp3.internal.cache.CacheRequest r4, okhttp3.Response r5) throws java.io.IOException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 != 0) goto L8
            return r5
        L8:
            okio.Sink r0 = r4.body()
            if (r0 != 0) goto Lf
            return r5
        Lf:
            okhttp3.ResponseBody r1 = r5.body()
            okio.BufferedSource r1 = r1.source()
            okio.BufferedSink r0 = okio.Okio.buffer(r0)
            okhttp3.internal.cache.CacheInterceptor$1 r2 = new okhttp3.internal.cache.CacheInterceptor$1
            r2.<init>(r3, r1, r4, r0)
            okhttp3.Response$Builder r4 = r5.newBuilder()
            okhttp3.internal.http.RealResponseBody r0 = new okhttp3.internal.http.RealResponseBody
            okhttp3.Headers r5 = r5.headers()
            okio.BufferedSource r1 = okio.Okio.buffer(r2)
            r0.<init>(r5, r1)
            okhttp3.Response$Builder r4 = r4.body(r0)
            okhttp3.Response r4 = r4.build()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.CacheInterceptor.cacheWritingResponse(okhttp3.internal.cache.CacheRequest, okhttp3.Response):okhttp3.Response");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static okhttp3.Headers combine(okhttp3.Headers r7, okhttp3.Headers r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.Headers$Builder r0 = new okhttp3.Headers$Builder
            r0.<init>()
            int r1 = r7.size()
            r2 = 0
            r3 = r2
        L10:
            if (r3 >= r1) goto L3f
            java.lang.String r4 = r7.name(r3)
            java.lang.String r5 = r7.value(r3)
            java.lang.String r6 = "Warning"
            boolean r6 = r6.equalsIgnoreCase(r4)
            if (r6 == 0) goto L2b
            java.lang.String r6 = "1"
            boolean r6 = r5.startsWith(r6)
            if (r6 == 0) goto L2b
            goto L3c
        L2b:
            boolean r6 = isEndToEnd(r4)
            if (r6 == 0) goto L37
            java.lang.String r6 = r8.get(r4)
            if (r6 != 0) goto L3c
        L37:
            okhttp3.internal.Internal r6 = okhttp3.internal.Internal.instance
            r6.addLenient(r0, r4, r5)
        L3c:
            int r3 = r3 + 1
            goto L10
        L3f:
            int r7 = r8.size()
        L43:
            if (r2 >= r7) goto L64
            java.lang.String r1 = r8.name(r2)
            java.lang.String r3 = "Content-Length"
            boolean r3 = r3.equalsIgnoreCase(r1)
            if (r3 == 0) goto L52
            goto L61
        L52:
            boolean r3 = isEndToEnd(r1)
            if (r3 == 0) goto L61
            okhttp3.internal.Internal r3 = okhttp3.internal.Internal.instance
            java.lang.String r4 = r8.value(r2)
            r3.addLenient(r0, r1, r4)
        L61:
            int r2 = r2 + 1
            goto L43
        L64:
            okhttp3.Headers r7 = r0.build()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.CacheInterceptor.combine(okhttp3.Headers, okhttp3.Headers):okhttp3.Headers");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static boolean isEndToEnd(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Connection"
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 != 0) goto L47
            java.lang.String r0 = "Keep-Alive"
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 != 0) goto L47
            java.lang.String r0 = "Proxy-Authenticate"
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 != 0) goto L47
            java.lang.String r0 = "Proxy-Authorization"
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 != 0) goto L47
            java.lang.String r0 = "TE"
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 != 0) goto L47
            java.lang.String r0 = "Trailers"
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 != 0) goto L47
            java.lang.String r0 = "Transfer-Encoding"
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 != 0) goto L47
            java.lang.String r0 = "Upgrade"
            boolean r1 = r0.equalsIgnoreCase(r1)
            if (r1 != 0) goto L47
            r1 = 1
            goto L48
        L47:
            r1 = 0
        L48:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.CacheInterceptor.isEndToEnd(java.lang.String):boolean");
    }
}
