package com.bumptech.glide.load.engine.cache;

import com.bumptech.glide.disklrucache.DiskLruCache;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class DiskLruCacheWrapper implements DiskCache {
    private static final int APP_VERSION = 1;
    private static final String TAG = "DiskLruCacheWrapper";
    private static final int VALUE_COUNT = 1;
    private static DiskLruCacheWrapper wrapper;
    private final File directory;
    private DiskLruCache diskLruCache;
    private final long maxSize;
    private final SafeKeyGenerator safeKeyGenerator;
    private final DiskCacheWriteLocker writeLocker;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @java.lang.Deprecated
    public static synchronized com.bumptech.glide.load.engine.cache.DiskCache get(java.io.File r2, long r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.bumptech.glide.load.engine.cache.DiskLruCacheWrapper> r0 = com.bumptech.glide.load.engine.cache.DiskLruCacheWrapper.class
            monitor-enter(r0)
            com.bumptech.glide.load.engine.cache.DiskLruCacheWrapper r1 = com.bumptech.glide.load.engine.cache.DiskLruCacheWrapper.wrapper     // Catch: java.lang.Throwable -> L17
            if (r1 != 0) goto L13
            com.bumptech.glide.load.engine.cache.DiskLruCacheWrapper r1 = new com.bumptech.glide.load.engine.cache.DiskLruCacheWrapper     // Catch: java.lang.Throwable -> L17
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> L17
            com.bumptech.glide.load.engine.cache.DiskLruCacheWrapper.wrapper = r1     // Catch: java.lang.Throwable -> L17
        L13:
            com.bumptech.glide.load.engine.cache.DiskLruCacheWrapper r2 = com.bumptech.glide.load.engine.cache.DiskLruCacheWrapper.wrapper     // Catch: java.lang.Throwable -> L17
            monitor-exit(r0)
            return r2
        L17:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.cache.DiskLruCacheWrapper.get(java.io.File, long):com.bumptech.glide.load.engine.cache.DiskCache");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.bumptech.glide.load.engine.cache.DiskCache create(java.io.File r1, long r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.load.engine.cache.DiskLruCacheWrapper r0 = new com.bumptech.glide.load.engine.cache.DiskLruCacheWrapper
            r0.<init>(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.cache.DiskLruCacheWrapper.create(java.io.File, long):com.bumptech.glide.load.engine.cache.DiskCache");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @java.lang.Deprecated
    protected DiskLruCacheWrapper(java.io.File r2, long r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker r0 = new com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker
            r0.<init>()
            r1.writeLocker = r0
            r1.directory = r2
            r1.maxSize = r3
            com.bumptech.glide.load.engine.cache.SafeKeyGenerator r2 = new com.bumptech.glide.load.engine.cache.SafeKeyGenerator
            r2.<init>()
            r1.safeKeyGenerator = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.cache.DiskLruCacheWrapper.<init>(java.io.File, long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private synchronized com.bumptech.glide.disklrucache.DiskLruCache getDiskCache() throws java.io.IOException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r4)
            com.bumptech.glide.disklrucache.DiskLruCache r0 = r4.diskLruCache     // Catch: java.lang.Throwable -> L19
            if (r0 != 0) goto L15
            java.io.File r0 = r4.directory     // Catch: java.lang.Throwable -> L19
            long r1 = r4.maxSize     // Catch: java.lang.Throwable -> L19
            r3 = 1
            com.bumptech.glide.disklrucache.DiskLruCache r0 = com.bumptech.glide.disklrucache.DiskLruCache.open(r0, r3, r3, r1)     // Catch: java.lang.Throwable -> L19
            r4.diskLruCache = r0     // Catch: java.lang.Throwable -> L19
        L15:
            com.bumptech.glide.disklrucache.DiskLruCache r0 = r4.diskLruCache     // Catch: java.lang.Throwable -> L19
            monitor-exit(r4)
            return r0
        L19:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.cache.DiskLruCacheWrapper.getDiskCache():com.bumptech.glide.disklrucache.DiskLruCache");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.load.engine.cache.DiskCache
    public java.io.File get(com.bumptech.glide.load.Key r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.load.engine.cache.SafeKeyGenerator r0 = r4.safeKeyGenerator
            java.lang.String r0 = r0.getSafeKey(r5)
            r1 = 2
            java.lang.String r2 = "DiskLruCacheWrapper"
            boolean r1 = android.util.Log.isLoggable(r2, r1)
            if (r1 == 0) goto L30
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Get: Obtained: "
            r1.<init>(r3)
            java.lang.StringBuilder r1 = r1.append(r0)
            java.lang.String r3 = " for for Key: "
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.StringBuilder r5 = r1.append(r5)
            java.lang.String r5 = r5.toString()
            android.util.Log.v(r2, r5)
        L30:
            r5 = 0
            com.bumptech.glide.disklrucache.DiskLruCache r1 = r4.getDiskCache()     // Catch: java.io.IOException -> L41
            com.bumptech.glide.disklrucache.DiskLruCache$Value r0 = r1.get(r0)     // Catch: java.io.IOException -> L41
            if (r0 == 0) goto L4e
            r1 = 0
            java.io.File r5 = r0.getFile(r1)     // Catch: java.io.IOException -> L41
            goto L4e
        L41:
            r0 = move-exception
            r1 = 5
            boolean r1 = android.util.Log.isLoggable(r2, r1)
            if (r1 == 0) goto L4e
            java.lang.String r1 = "Unable to get from disk cache"
            android.util.Log.w(r2, r1, r0)
        L4e:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.cache.DiskLruCacheWrapper.get(com.bumptech.glide.load.Key):java.io.File");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.load.engine.cache.DiskCache
    public void put(com.bumptech.glide.load.Key r6, com.bumptech.glide.load.engine.cache.DiskCache.Writer r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DiskLruCacheWrapper"
            java.lang.String r1 = "Had two simultaneous puts for: "
            java.lang.String r2 = "Put: Obtained: "
            com.bumptech.glide.load.engine.cache.SafeKeyGenerator r3 = r5.safeKeyGenerator
            java.lang.String r3 = r3.getSafeKey(r6)
            com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker r4 = r5.writeLocker
            r4.acquire(r3)
            r4 = 2
            boolean r4 = android.util.Log.isLoggable(r0, r4)     // Catch: java.lang.Throwable -> L8a
            if (r4 == 0) goto L37
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8a
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L8a
            java.lang.StringBuilder r2 = r4.append(r3)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r4 = " for for Key: "
            java.lang.StringBuilder r2 = r2.append(r4)     // Catch: java.lang.Throwable -> L8a
            java.lang.StringBuilder r6 = r2.append(r6)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L8a
            android.util.Log.v(r0, r6)     // Catch: java.lang.Throwable -> L8a
        L37:
            com.bumptech.glide.disklrucache.DiskLruCache r6 = r5.getDiskCache()     // Catch: java.io.IOException -> L77 java.lang.Throwable -> L8a
            com.bumptech.glide.disklrucache.DiskLruCache$Value r2 = r6.get(r3)     // Catch: java.io.IOException -> L77 java.lang.Throwable -> L8a
            if (r2 == 0) goto L47
            com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker r6 = r5.writeLocker
            r6.release(r3)
            return
        L47:
            com.bumptech.glide.disklrucache.DiskLruCache$Editor r6 = r6.edit(r3)     // Catch: java.io.IOException -> L77 java.lang.Throwable -> L8a
            if (r6 == 0) goto L64
            r1 = 0
            java.io.File r1 = r6.getFile(r1)     // Catch: java.lang.Throwable -> L5f
            boolean r7 = r7.write(r1)     // Catch: java.lang.Throwable -> L5f
            if (r7 == 0) goto L5b
            r6.commit()     // Catch: java.lang.Throwable -> L5f
        L5b:
            r6.abortUnlessCommitted()     // Catch: java.io.IOException -> L77 java.lang.Throwable -> L8a
            goto L84
        L5f:
            r7 = move-exception
            r6.abortUnlessCommitted()     // Catch: java.io.IOException -> L77 java.lang.Throwable -> L8a
            throw r7     // Catch: java.io.IOException -> L77 java.lang.Throwable -> L8a
        L64:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.io.IOException -> L77 java.lang.Throwable -> L8a
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L77 java.lang.Throwable -> L8a
            r7.<init>(r1)     // Catch: java.io.IOException -> L77 java.lang.Throwable -> L8a
            java.lang.StringBuilder r7 = r7.append(r3)     // Catch: java.io.IOException -> L77 java.lang.Throwable -> L8a
            java.lang.String r7 = r7.toString()     // Catch: java.io.IOException -> L77 java.lang.Throwable -> L8a
            r6.<init>(r7)     // Catch: java.io.IOException -> L77 java.lang.Throwable -> L8a
            throw r6     // Catch: java.io.IOException -> L77 java.lang.Throwable -> L8a
        L77:
            r6 = move-exception
            r7 = 5
            boolean r7 = android.util.Log.isLoggable(r0, r7)     // Catch: java.lang.Throwable -> L8a
            if (r7 == 0) goto L84
            java.lang.String r7 = "Unable to put to disk cache"
            android.util.Log.w(r0, r7, r6)     // Catch: java.lang.Throwable -> L8a
        L84:
            com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker r6 = r5.writeLocker
            r6.release(r3)
            return
        L8a:
            r6 = move-exception
            com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker r7 = r5.writeLocker
            r7.release(r3)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.cache.DiskLruCacheWrapper.put(com.bumptech.glide.load.Key, com.bumptech.glide.load.engine.cache.DiskCache$Writer):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.load.engine.cache.DiskCache
    public void delete(com.bumptech.glide.load.Key r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.load.engine.cache.SafeKeyGenerator r0 = r2.safeKeyGenerator
            java.lang.String r3 = r0.getSafeKey(r3)
            com.bumptech.glide.disklrucache.DiskLruCache r0 = r2.getDiskCache()     // Catch: java.io.IOException -> L13
            r0.remove(r3)     // Catch: java.io.IOException -> L13
            goto L22
        L13:
            r3 = move-exception
            r0 = 5
            java.lang.String r1 = "DiskLruCacheWrapper"
            boolean r0 = android.util.Log.isLoggable(r1, r0)
            if (r0 == 0) goto L22
            java.lang.String r0 = "Unable to delete from disk cache"
            android.util.Log.w(r1, r0, r3)
        L22:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.cache.DiskLruCacheWrapper.delete(com.bumptech.glide.load.Key):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.load.engine.cache.DiskCache
    public synchronized void clear() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r3)
            com.bumptech.glide.disklrucache.DiskLruCache r0 = r3.getDiskCache()     // Catch: java.lang.Throwable -> L11 java.io.IOException -> L13
            r0.delete()     // Catch: java.lang.Throwable -> L11 java.io.IOException -> L13
        Ld:
            r3.resetDiskCache()     // Catch: java.lang.Throwable -> L2b
            goto L25
        L11:
            r0 = move-exception
            goto L27
        L13:
            r0 = move-exception
            java.lang.String r1 = "DiskLruCacheWrapper"
            r2 = 5
            boolean r1 = android.util.Log.isLoggable(r1, r2)     // Catch: java.lang.Throwable -> L11
            if (r1 == 0) goto Ld
            java.lang.String r1 = "DiskLruCacheWrapper"
            java.lang.String r2 = "Unable to clear disk cache or disk cache cleared externally"
            android.util.Log.w(r1, r2, r0)     // Catch: java.lang.Throwable -> L11
            goto Ld
        L25:
            monitor-exit(r3)
            return
        L27:
            r3.resetDiskCache()     // Catch: java.lang.Throwable -> L2b
            throw r0     // Catch: java.lang.Throwable -> L2b
        L2b:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2b
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.cache.DiskLruCacheWrapper.clear():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private synchronized void resetDiskCache() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            r0 = 0
            r1.diskLruCache = r0     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)
            return
        Lb:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.cache.DiskLruCacheWrapper.resetDiskCache():void");
    }
}
