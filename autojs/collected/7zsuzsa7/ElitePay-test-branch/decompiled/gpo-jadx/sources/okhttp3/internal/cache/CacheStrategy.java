package okhttp3.internal.cache;

import java.util.Date;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes2.dex */
public final class CacheStrategy {
    public final Response cacheResponse;
    public final Request networkRequest;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    CacheStrategy(okhttp3.Request r2, okhttp3.Response r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.networkRequest = r2
            r1.cacheResponse = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.CacheStrategy.<init>(okhttp3.Request, okhttp3.Response):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean isCacheable(okhttp3.Response r3, okhttp3.Request r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.code()
            r1 = 200(0xc8, float:2.8E-43)
            r2 = 0
            if (r0 == r1) goto L5f
            r1 = 410(0x19a, float:5.75E-43)
            if (r0 == r1) goto L5f
            r1 = 414(0x19e, float:5.8E-43)
            if (r0 == r1) goto L5f
            r1 = 501(0x1f5, float:7.02E-43)
            if (r0 == r1) goto L5f
            r1 = 203(0xcb, float:2.84E-43)
            if (r0 == r1) goto L5f
            r1 = 204(0xcc, float:2.86E-43)
            if (r0 == r1) goto L5f
            r1 = 307(0x133, float:4.3E-43)
            if (r0 == r1) goto L36
            r1 = 308(0x134, float:4.32E-43)
            if (r0 == r1) goto L5f
            r1 = 404(0x194, float:5.66E-43)
            if (r0 == r1) goto L5f
            r1 = 405(0x195, float:5.68E-43)
            if (r0 == r1) goto L5f
            switch(r0) {
                case 300: goto L5f;
                case 301: goto L5f;
                case 302: goto L36;
                default: goto L35;
            }
        L35:
            goto L5e
        L36:
            java.lang.String r0 = "Expires"
            java.lang.String r0 = r3.header(r0)
            if (r0 != 0) goto L5f
            okhttp3.CacheControl r0 = r3.cacheControl()
            int r0 = r0.maxAgeSeconds()
            r1 = -1
            if (r0 != r1) goto L5f
            okhttp3.CacheControl r0 = r3.cacheControl()
            boolean r0 = r0.isPublic()
            if (r0 != 0) goto L5f
            okhttp3.CacheControl r0 = r3.cacheControl()
            boolean r0 = r0.isPrivate()
            if (r0 == 0) goto L5e
            goto L5f
        L5e:
            return r2
        L5f:
            okhttp3.CacheControl r3 = r3.cacheControl()
            boolean r3 = r3.noStore()
            if (r3 != 0) goto L74
            okhttp3.CacheControl r3 = r4.cacheControl()
            boolean r3 = r3.noStore()
            if (r3 != 0) goto L74
            r2 = 1
        L74:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.CacheStrategy.isCacheable(okhttp3.Response, okhttp3.Request):boolean");
    }

    public static class Factory {
        private int ageSeconds;
        final Response cacheResponse;
        private String etag;
        private Date expires;
        private Date lastModified;
        private String lastModifiedString;
        final long nowMillis;
        private long receivedResponseMillis;
        final Request request;
        private long sentRequestMillis;
        private Date servedDate;
        private String servedDateString;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public Factory(long r4, okhttp3.Request r6, okhttp3.Response r7) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r3.<init>()
                r0 = -1
                r3.ageSeconds = r0
                r3.nowMillis = r4
                r3.request = r6
                r3.cacheResponse = r7
                if (r7 == 0) goto L7f
                long r4 = r7.sentRequestAtMillis()
                r3.sentRequestMillis = r4
                long r4 = r7.receivedResponseAtMillis()
                r3.receivedResponseMillis = r4
                okhttp3.Headers r4 = r7.headers()
                int r5 = r4.size()
                r6 = 0
            L28:
                if (r6 >= r5) goto L7f
                java.lang.String r7 = r4.name(r6)
                java.lang.String r1 = r4.value(r6)
                java.lang.String r2 = "Date"
                boolean r2 = r2.equalsIgnoreCase(r7)
                if (r2 == 0) goto L43
                java.util.Date r7 = okhttp3.internal.http.HttpDate.parse(r1)
                r3.servedDate = r7
                r3.servedDateString = r1
                goto L7c
            L43:
                java.lang.String r2 = "Expires"
                boolean r2 = r2.equalsIgnoreCase(r7)
                if (r2 == 0) goto L52
                java.util.Date r7 = okhttp3.internal.http.HttpDate.parse(r1)
                r3.expires = r7
                goto L7c
            L52:
                java.lang.String r2 = "Last-Modified"
                boolean r2 = r2.equalsIgnoreCase(r7)
                if (r2 == 0) goto L63
                java.util.Date r7 = okhttp3.internal.http.HttpDate.parse(r1)
                r3.lastModified = r7
                r3.lastModifiedString = r1
                goto L7c
            L63:
                java.lang.String r2 = "ETag"
                boolean r2 = r2.equalsIgnoreCase(r7)
                if (r2 == 0) goto L6e
                r3.etag = r1
                goto L7c
            L6e:
                java.lang.String r2 = "Age"
                boolean r7 = r2.equalsIgnoreCase(r7)
                if (r7 == 0) goto L7c
                int r7 = okhttp3.internal.http.HttpHeaders.parseSeconds(r1, r0)
                r3.ageSeconds = r7
            L7c:
                int r6 = r6 + 1
                goto L28
            L7f:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.CacheStrategy.Factory.<init>(long, okhttp3.Request, okhttp3.Response):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.internal.cache.CacheStrategy get() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okhttp3.internal.cache.CacheStrategy r0 = r2.getCandidate()
                okhttp3.Request r1 = r0.networkRequest
                if (r1 == 0) goto L1f
                okhttp3.Request r1 = r2.request
                okhttp3.CacheControl r1 = r1.cacheControl()
                boolean r1 = r1.onlyIfCached()
                if (r1 == 0) goto L1f
                okhttp3.internal.cache.CacheStrategy r0 = new okhttp3.internal.cache.CacheStrategy
                r1 = 0
                r0.<init>(r1, r1)
            L1f:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.CacheStrategy.Factory.get():okhttp3.internal.cache.CacheStrategy");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private okhttp3.internal.cache.CacheStrategy getCandidate() {
            /*
                Method dump skipped, instruction units count: 300
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.CacheStrategy.Factory.getCandidate():okhttp3.internal.cache.CacheStrategy");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private long computeFreshnessLifetime() {
            /*
                r7 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okhttp3.Response r0 = r7.cacheResponse
                okhttp3.CacheControl r0 = r0.cacheControl()
                int r1 = r0.maxAgeSeconds()
                r2 = -1
                if (r1 == r2) goto L1e
                java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.SECONDS
                int r0 = r0.maxAgeSeconds()
                long r2 = (long) r0
                long r0 = r1.toMillis(r2)
                return r0
            L1e:
                java.util.Date r0 = r7.expires
                r1 = 0
                if (r0 == 0) goto L3c
                java.util.Date r0 = r7.servedDate
                if (r0 == 0) goto L2d
                long r3 = r0.getTime()
                goto L2f
            L2d:
                long r3 = r7.receivedResponseMillis
            L2f:
                java.util.Date r0 = r7.expires
                long r5 = r0.getTime()
                long r5 = r5 - r3
                int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
                if (r0 <= 0) goto L3b
                r1 = r5
            L3b:
                return r1
            L3c:
                java.util.Date r0 = r7.lastModified
                if (r0 == 0) goto L6a
                okhttp3.Response r0 = r7.cacheResponse
                okhttp3.Request r0 = r0.request()
                okhttp3.HttpUrl r0 = r0.url()
                java.lang.String r0 = r0.query()
                if (r0 != 0) goto L6a
                java.util.Date r0 = r7.servedDate
                if (r0 == 0) goto L59
                long r3 = r0.getTime()
                goto L5b
            L59:
                long r3 = r7.sentRequestMillis
            L5b:
                java.util.Date r0 = r7.lastModified
                long r5 = r0.getTime()
                long r3 = r3 - r5
                int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                if (r0 <= 0) goto L6a
                r0 = 10
                long r1 = r3 / r0
            L6a:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.CacheStrategy.Factory.computeFreshnessLifetime():long");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private long cacheResponseAge() {
            /*
                r9 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.Date r0 = r9.servedDate
                r1 = 0
                if (r0 == 0) goto L16
                long r3 = r9.receivedResponseMillis
                long r5 = r0.getTime()
                long r3 = r3 - r5
                long r1 = java.lang.Math.max(r1, r3)
            L16:
                int r0 = r9.ageSeconds
                r3 = -1
                if (r0 == r3) goto L28
                java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
                int r3 = r9.ageSeconds
                long r3 = (long) r3
                long r3 = r0.toMillis(r3)
                long r1 = java.lang.Math.max(r1, r3)
            L28:
                long r3 = r9.receivedResponseMillis
                long r5 = r9.sentRequestMillis
                long r5 = r3 - r5
                long r7 = r9.nowMillis
                long r7 = r7 - r3
                long r1 = r1 + r5
                long r1 = r1 + r7
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.CacheStrategy.Factory.cacheResponseAge():long");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private boolean isFreshnessLifetimeHeuristic() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okhttp3.Response r0 = r2.cacheResponse
                okhttp3.CacheControl r0 = r0.cacheControl()
                int r0 = r0.maxAgeSeconds()
                r1 = -1
                if (r0 != r1) goto L18
                java.util.Date r0 = r2.expires
                if (r0 != 0) goto L18
                r0 = 1
                goto L19
            L18:
                r0 = 0
            L19:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.CacheStrategy.Factory.isFreshnessLifetimeHeuristic():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static boolean hasConditions(okhttp3.Request r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = "If-Modified-Since"
                java.lang.String r0 = r1.header(r0)
                if (r0 != 0) goto L18
                java.lang.String r0 = "If-None-Match"
                java.lang.String r1 = r1.header(r0)
                if (r1 == 0) goto L16
                goto L18
            L16:
                r1 = 0
                goto L19
            L18:
                r1 = 1
            L19:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.CacheStrategy.Factory.hasConditions(okhttp3.Request):boolean");
        }
    }
}
