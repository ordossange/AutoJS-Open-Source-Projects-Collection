package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.engine.DataFetcherGenerator;
import com.bumptech.glide.load.model.ModelLoader;

/* JADX INFO: loaded from: classes.dex */
class SourceGenerator implements DataFetcherGenerator, DataFetcher.DataCallback<Object>, DataFetcherGenerator.FetcherReadyCallback {
    private static final String TAG = "SourceGenerator";
    private final DataFetcherGenerator.FetcherReadyCallback cb;
    private Object dataToCache;
    private final DecodeHelper<?> helper;
    private volatile ModelLoader.LoadData<?> loadData;
    private int loadDataListIndex;
    private DataCacheKey originalKey;
    private DataCacheGenerator sourceCacheGenerator;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    SourceGenerator(com.bumptech.glide.load.engine.DecodeHelper<?> r2, com.bumptech.glide.load.engine.DataFetcherGenerator.FetcherReadyCallback r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.helper = r2
            r1.cb = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.SourceGenerator.<init>(com.bumptech.glide.load.engine.DecodeHelper, com.bumptech.glide.load.engine.DataFetcherGenerator$FetcherReadyCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    public boolean startNext() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r5.dataToCache
            r1 = 0
            if (r0 == 0) goto Lf
            r5.dataToCache = r1
            r5.cacheData(r0)
        Lf:
            com.bumptech.glide.load.engine.DataCacheGenerator r0 = r5.sourceCacheGenerator
            r2 = 1
            if (r0 == 0) goto L1b
            boolean r0 = r0.startNext()
            if (r0 == 0) goto L1b
            return r2
        L1b:
            r5.sourceCacheGenerator = r1
            r5.loadData = r1
            r0 = 0
        L20:
            if (r0 != 0) goto L73
            boolean r1 = r5.hasNextModelLoader()
            if (r1 == 0) goto L73
            com.bumptech.glide.load.engine.DecodeHelper<?> r1 = r5.helper
            java.util.List r1 = r1.getLoadData()
            int r3 = r5.loadDataListIndex
            int r4 = r3 + 1
            r5.loadDataListIndex = r4
            java.lang.Object r1 = r1.get(r3)
            com.bumptech.glide.load.model.ModelLoader$LoadData r1 = (com.bumptech.glide.load.model.ModelLoader.LoadData) r1
            r5.loadData = r1
            com.bumptech.glide.load.model.ModelLoader$LoadData<?> r1 = r5.loadData
            if (r1 == 0) goto L20
            com.bumptech.glide.load.engine.DecodeHelper<?> r1 = r5.helper
            com.bumptech.glide.load.engine.DiskCacheStrategy r1 = r1.getDiskCacheStrategy()
            com.bumptech.glide.load.model.ModelLoader$LoadData<?> r3 = r5.loadData
            com.bumptech.glide.load.data.DataFetcher<Data> r3 = r3.fetcher
            com.bumptech.glide.load.DataSource r3 = r3.getDataSource()
            boolean r1 = r1.isDataCacheable(r3)
            if (r1 != 0) goto L64
            com.bumptech.glide.load.engine.DecodeHelper<?> r1 = r5.helper
            com.bumptech.glide.load.model.ModelLoader$LoadData<?> r3 = r5.loadData
            com.bumptech.glide.load.data.DataFetcher<Data> r3 = r3.fetcher
            java.lang.Class r3 = r3.getDataClass()
            boolean r1 = r1.hasLoadPath(r3)
            if (r1 == 0) goto L20
        L64:
            com.bumptech.glide.load.model.ModelLoader$LoadData<?> r0 = r5.loadData
            com.bumptech.glide.load.data.DataFetcher<Data> r0 = r0.fetcher
            com.bumptech.glide.load.engine.DecodeHelper<?> r1 = r5.helper
            com.bumptech.glide.Priority r1 = r1.getPriority()
            r0.loadData(r1, r5)
            r0 = r2
            goto L20
        L73:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.SourceGenerator.startNext():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean hasNextModelLoader() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.loadDataListIndex
            com.bumptech.glide.load.engine.DecodeHelper<?> r1 = r2.helper
            java.util.List r1 = r1.getLoadData()
            int r1 = r1.size()
            if (r0 >= r1) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.SourceGenerator.hasNextModelLoader():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void cacheData(java.lang.Object r10) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "SourceGenerator"
            java.lang.String r1 = "Finished encoding source to cache, key: "
            long r2 = com.bumptech.glide.util.LogTime.getLogTime()
            com.bumptech.glide.load.engine.DecodeHelper<?> r4 = r9.helper     // Catch: java.lang.Throwable -> L8e
            com.bumptech.glide.load.Encoder r4 = r4.getSourceEncoder(r10)     // Catch: java.lang.Throwable -> L8e
            com.bumptech.glide.load.engine.DataCacheWriter r5 = new com.bumptech.glide.load.engine.DataCacheWriter     // Catch: java.lang.Throwable -> L8e
            com.bumptech.glide.load.engine.DecodeHelper<?> r6 = r9.helper     // Catch: java.lang.Throwable -> L8e
            com.bumptech.glide.load.Options r6 = r6.getOptions()     // Catch: java.lang.Throwable -> L8e
            r5.<init>(r4, r10, r6)     // Catch: java.lang.Throwable -> L8e
            com.bumptech.glide.load.engine.DataCacheKey r6 = new com.bumptech.glide.load.engine.DataCacheKey     // Catch: java.lang.Throwable -> L8e
            com.bumptech.glide.load.model.ModelLoader$LoadData<?> r7 = r9.loadData     // Catch: java.lang.Throwable -> L8e
            com.bumptech.glide.load.Key r7 = r7.sourceKey     // Catch: java.lang.Throwable -> L8e
            com.bumptech.glide.load.engine.DecodeHelper<?> r8 = r9.helper     // Catch: java.lang.Throwable -> L8e
            com.bumptech.glide.load.Key r8 = r8.getSignature()     // Catch: java.lang.Throwable -> L8e
            r6.<init>(r7, r8)     // Catch: java.lang.Throwable -> L8e
            r9.originalKey = r6     // Catch: java.lang.Throwable -> L8e
            com.bumptech.glide.load.engine.DecodeHelper<?> r6 = r9.helper     // Catch: java.lang.Throwable -> L8e
            com.bumptech.glide.load.engine.cache.DiskCache r6 = r6.getDiskCache()     // Catch: java.lang.Throwable -> L8e
            com.bumptech.glide.load.engine.DataCacheKey r7 = r9.originalKey     // Catch: java.lang.Throwable -> L8e
            r6.put(r7, r5)     // Catch: java.lang.Throwable -> L8e
            r5 = 2
            boolean r5 = android.util.Log.isLoggable(r0, r5)     // Catch: java.lang.Throwable -> L8e
            if (r5 == 0) goto L75
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8e
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L8e
            com.bumptech.glide.load.engine.DataCacheKey r1 = r9.originalKey     // Catch: java.lang.Throwable -> L8e
            java.lang.StringBuilder r1 = r5.append(r1)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r5 = ", data: "
            java.lang.StringBuilder r1 = r1.append(r5)     // Catch: java.lang.Throwable -> L8e
            java.lang.StringBuilder r10 = r1.append(r10)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r1 = ", encoder: "
            java.lang.StringBuilder r10 = r10.append(r1)     // Catch: java.lang.Throwable -> L8e
            java.lang.StringBuilder r10 = r10.append(r4)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r1 = ", duration: "
            java.lang.StringBuilder r10 = r10.append(r1)     // Catch: java.lang.Throwable -> L8e
            double r1 = com.bumptech.glide.util.LogTime.getElapsedMillis(r2)     // Catch: java.lang.Throwable -> L8e
            java.lang.StringBuilder r10 = r10.append(r1)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> L8e
            android.util.Log.v(r0, r10)     // Catch: java.lang.Throwable -> L8e
        L75:
            com.bumptech.glide.load.model.ModelLoader$LoadData<?> r10 = r9.loadData
            com.bumptech.glide.load.data.DataFetcher<Data> r10 = r10.fetcher
            r10.cleanup()
            com.bumptech.glide.load.engine.DataCacheGenerator r10 = new com.bumptech.glide.load.engine.DataCacheGenerator
            com.bumptech.glide.load.model.ModelLoader$LoadData<?> r0 = r9.loadData
            com.bumptech.glide.load.Key r0 = r0.sourceKey
            java.util.List r0 = java.util.Collections.singletonList(r0)
            com.bumptech.glide.load.engine.DecodeHelper<?> r1 = r9.helper
            r10.<init>(r0, r1, r9)
            r9.sourceCacheGenerator = r10
            return
        L8e:
            r10 = move-exception
            com.bumptech.glide.load.model.ModelLoader$LoadData<?> r0 = r9.loadData
            com.bumptech.glide.load.data.DataFetcher<Data> r0 = r0.fetcher
            r0.cleanup()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.SourceGenerator.cacheData(java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    public void cancel() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.load.model.ModelLoader$LoadData<?> r0 = r1.loadData
            if (r0 == 0) goto Le
            com.bumptech.glide.load.data.DataFetcher<Data> r0 = r0.fetcher
            r0.cancel()
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.SourceGenerator.cancel():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
    public void onDataReady(java.lang.Object r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.load.engine.DecodeHelper<?> r0 = r6.helper
            com.bumptech.glide.load.engine.DiskCacheStrategy r0 = r0.getDiskCacheStrategy()
            if (r7 == 0) goto L23
            com.bumptech.glide.load.model.ModelLoader$LoadData<?> r1 = r6.loadData
            com.bumptech.glide.load.data.DataFetcher<Data> r1 = r1.fetcher
            com.bumptech.glide.load.DataSource r1 = r1.getDataSource()
            boolean r0 = r0.isDataCacheable(r1)
            if (r0 == 0) goto L23
            r6.dataToCache = r7
            com.bumptech.glide.load.engine.DataFetcherGenerator$FetcherReadyCallback r7 = r6.cb
            r7.reschedule()
            goto L3b
        L23:
            com.bumptech.glide.load.engine.DataFetcherGenerator$FetcherReadyCallback r0 = r6.cb
            com.bumptech.glide.load.model.ModelLoader$LoadData<?> r1 = r6.loadData
            com.bumptech.glide.load.Key r1 = r1.sourceKey
            com.bumptech.glide.load.model.ModelLoader$LoadData<?> r2 = r6.loadData
            com.bumptech.glide.load.data.DataFetcher<Data> r3 = r2.fetcher
            com.bumptech.glide.load.model.ModelLoader$LoadData<?> r2 = r6.loadData
            com.bumptech.glide.load.data.DataFetcher<Data> r2 = r2.fetcher
            com.bumptech.glide.load.DataSource r4 = r2.getDataSource()
            com.bumptech.glide.load.engine.DataCacheKey r5 = r6.originalKey
            r2 = r7
            r0.onDataFetcherReady(r1, r2, r3, r4, r5)
        L3b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.SourceGenerator.onDataReady(java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
    public void onLoadFailed(java.lang.Exception r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.load.engine.DataFetcherGenerator$FetcherReadyCallback r0 = r4.cb
            com.bumptech.glide.load.engine.DataCacheKey r1 = r4.originalKey
            com.bumptech.glide.load.model.ModelLoader$LoadData<?> r2 = r4.loadData
            com.bumptech.glide.load.data.DataFetcher<Data> r2 = r2.fetcher
            com.bumptech.glide.load.model.ModelLoader$LoadData<?> r3 = r4.loadData
            com.bumptech.glide.load.data.DataFetcher<Data> r3 = r3.fetcher
            com.bumptech.glide.load.DataSource r3 = r3.getDataSource()
            r0.onDataFetcherFailed(r1, r5, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.SourceGenerator.onLoadFailed(java.lang.Exception):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.FetcherReadyCallback
    public void reschedule() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.SourceGenerator.reschedule():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.FetcherReadyCallback
    public void onDataFetcherReady(com.bumptech.glide.load.Key r7, java.lang.Object r8, com.bumptech.glide.load.data.DataFetcher<?> r9, com.bumptech.glide.load.DataSource r10, com.bumptech.glide.load.Key r11) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.load.engine.DataFetcherGenerator$FetcherReadyCallback r0 = r6.cb
            com.bumptech.glide.load.model.ModelLoader$LoadData<?> r10 = r6.loadData
            com.bumptech.glide.load.data.DataFetcher<Data> r10 = r10.fetcher
            com.bumptech.glide.load.DataSource r4 = r10.getDataSource()
            r1 = r7
            r2 = r8
            r3 = r9
            r5 = r7
            r0.onDataFetcherReady(r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.SourceGenerator.onDataFetcherReady(com.bumptech.glide.load.Key, java.lang.Object, com.bumptech.glide.load.data.DataFetcher, com.bumptech.glide.load.DataSource, com.bumptech.glide.load.Key):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.FetcherReadyCallback
    public void onDataFetcherFailed(com.bumptech.glide.load.Key r2, java.lang.Exception r3, com.bumptech.glide.load.data.DataFetcher<?> r4, com.bumptech.glide.load.DataSource r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.load.engine.DataFetcherGenerator$FetcherReadyCallback r5 = r1.cb
            com.bumptech.glide.load.model.ModelLoader$LoadData<?> r0 = r1.loadData
            com.bumptech.glide.load.data.DataFetcher<Data> r0 = r0.fetcher
            com.bumptech.glide.load.DataSource r0 = r0.getDataSource()
            r5.onDataFetcherFailed(r2, r3, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.SourceGenerator.onDataFetcherFailed(com.bumptech.glide.load.Key, java.lang.Exception, com.bumptech.glide.load.data.DataFetcher, com.bumptech.glide.load.DataSource):void");
    }
}
