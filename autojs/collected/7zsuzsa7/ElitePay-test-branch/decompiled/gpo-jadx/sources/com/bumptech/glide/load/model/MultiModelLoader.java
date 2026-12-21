package com.bumptech.glide.load.model;

import androidx.core.util.Pools;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.data.DataFetcher;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class MultiModelLoader<Model, Data> implements ModelLoader<Model, Data> {
    private final Pools.Pool<List<Throwable>> exceptionListPool;
    private final List<ModelLoader<Model, Data>> modelLoaders;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    MultiModelLoader(java.util.List<com.bumptech.glide.load.model.ModelLoader<Model, Data>> r2, androidx.core.util.Pools.Pool<java.util.List<java.lang.Throwable>> r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.modelLoaders = r2
            r1.exceptionListPool = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoader.<init>(java.util.List, androidx.core.util.Pools$Pool):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.load.model.ModelLoader
    public com.bumptech.glide.load.model.ModelLoader.LoadData<Data> buildLoadData(Model r8, int r9, int r10, com.bumptech.glide.load.Options r11) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<com.bumptech.glide.load.model.ModelLoader<Model, Data>> r0 = r7.modelLoaders
            int r0 = r0.size()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            r2 = 0
            r3 = 0
            r4 = r2
        L13:
            if (r3 >= r0) goto L33
            java.util.List<com.bumptech.glide.load.model.ModelLoader<Model, Data>> r5 = r7.modelLoaders
            java.lang.Object r5 = r5.get(r3)
            com.bumptech.glide.load.model.ModelLoader r5 = (com.bumptech.glide.load.model.ModelLoader) r5
            boolean r6 = r5.handles(r8)
            if (r6 == 0) goto L30
            com.bumptech.glide.load.model.ModelLoader$LoadData r5 = r5.buildLoadData(r8, r9, r10, r11)
            if (r5 == 0) goto L30
            com.bumptech.glide.load.Key r4 = r5.sourceKey
            com.bumptech.glide.load.data.DataFetcher<Data> r5 = r5.fetcher
            r1.add(r5)
        L30:
            int r3 = r3 + 1
            goto L13
        L33:
            boolean r8 = r1.isEmpty()
            if (r8 != 0) goto L47
            if (r4 == 0) goto L47
            com.bumptech.glide.load.model.ModelLoader$LoadData r2 = new com.bumptech.glide.load.model.ModelLoader$LoadData
            com.bumptech.glide.load.model.MultiModelLoader$MultiFetcher r8 = new com.bumptech.glide.load.model.MultiModelLoader$MultiFetcher
            androidx.core.util.Pools$Pool<java.util.List<java.lang.Throwable>> r9 = r7.exceptionListPool
            r8.<init>(r1, r9)
            r2.<init>(r4, r8)
        L47:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoader.buildLoadData(java.lang.Object, int, int, com.bumptech.glide.load.Options):com.bumptech.glide.load.model.ModelLoader$LoadData");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.load.model.ModelLoader
    public boolean handles(Model r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<com.bumptech.glide.load.model.ModelLoader<Model, Data>> r0 = r2.modelLoaders
            java.util.Iterator r0 = r0.iterator()
        Lb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1f
            java.lang.Object r1 = r0.next()
            com.bumptech.glide.load.model.ModelLoader r1 = (com.bumptech.glide.load.model.ModelLoader) r1
            boolean r1 = r1.handles(r3)
            if (r1 == 0) goto Lb
            r3 = 1
            return r3
        L1f:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoader.handles(java.lang.Object):boolean");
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
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MultiModelLoader{modelLoaders="
            r0.<init>(r1)
            java.util.List<com.bumptech.glide.load.model.ModelLoader<Model, Data>> r1 = r2.modelLoaders
            java.lang.Object[] r1 = r1.toArray()
            java.lang.String r1 = java.util.Arrays.toString(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 125(0x7d, float:1.75E-43)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoader.toString():java.lang.String");
    }

    static class MultiFetcher<Data> implements DataFetcher<Data>, DataFetcher.DataCallback<Data> {
        private DataFetcher.DataCallback<? super Data> callback;
        private int currentIndex;
        private List<Throwable> exceptions;
        private final List<DataFetcher<Data>> fetchers;
        private boolean isCancelled;
        private Priority priority;
        private final Pools.Pool<List<Throwable>> throwableListPool;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        MultiFetcher(java.util.List<com.bumptech.glide.load.data.DataFetcher<Data>> r2, androidx.core.util.Pools.Pool<java.util.List<java.lang.Throwable>> r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.throwableListPool = r3
                com.bumptech.glide.util.Preconditions.checkNotEmpty(r2)
                r1.fetchers = r2
                r2 = 0
                r1.currentIndex = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoader.MultiFetcher.<init>(java.util.List, androidx.core.util.Pools$Pool):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.bumptech.glide.load.data.DataFetcher
        public void loadData(com.bumptech.glide.Priority r2, com.bumptech.glide.load.data.DataFetcher.DataCallback<? super Data> r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.priority = r2
                r1.callback = r3
                androidx.core.util.Pools$Pool<java.util.List<java.lang.Throwable>> r3 = r1.throwableListPool
                java.lang.Object r3 = r3.acquire()
                java.util.List r3 = (java.util.List) r3
                r1.exceptions = r3
                java.util.List<com.bumptech.glide.load.data.DataFetcher<Data>> r3 = r1.fetchers
                int r0 = r1.currentIndex
                java.lang.Object r3 = r3.get(r0)
                com.bumptech.glide.load.data.DataFetcher r3 = (com.bumptech.glide.load.data.DataFetcher) r3
                r3.loadData(r2, r1)
                boolean r2 = r1.isCancelled
                if (r2 == 0) goto L27
                r1.cancel()
            L27:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoader.MultiFetcher.loadData(com.bumptech.glide.Priority, com.bumptech.glide.load.data.DataFetcher$DataCallback):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.bumptech.glide.load.data.DataFetcher
        public void cleanup() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<java.lang.Throwable> r0 = r2.exceptions
                if (r0 == 0) goto Le
                androidx.core.util.Pools$Pool<java.util.List<java.lang.Throwable>> r1 = r2.throwableListPool
                r1.release(r0)
            Le:
                r0 = 0
                r2.exceptions = r0
                java.util.List<com.bumptech.glide.load.data.DataFetcher<Data>> r0 = r2.fetchers
                java.util.Iterator r0 = r0.iterator()
            L17:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L27
                java.lang.Object r1 = r0.next()
                com.bumptech.glide.load.data.DataFetcher r1 = (com.bumptech.glide.load.data.DataFetcher) r1
                r1.cleanup()
                goto L17
            L27:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoader.MultiFetcher.cleanup():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.bumptech.glide.load.data.DataFetcher
        public void cancel() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 1
                r2.isCancelled = r0
                java.util.List<com.bumptech.glide.load.data.DataFetcher<Data>> r0 = r2.fetchers
                java.util.Iterator r0 = r0.iterator()
            Le:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L1e
                java.lang.Object r1 = r0.next()
                com.bumptech.glide.load.data.DataFetcher r1 = (com.bumptech.glide.load.data.DataFetcher) r1
                r1.cancel()
                goto Le
            L1e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoader.MultiFetcher.cancel():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.bumptech.glide.load.data.DataFetcher
        public java.lang.Class<Data> getDataClass() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<com.bumptech.glide.load.data.DataFetcher<Data>> r0 = r2.fetchers
                r1 = 0
                java.lang.Object r0 = r0.get(r1)
                com.bumptech.glide.load.data.DataFetcher r0 = (com.bumptech.glide.load.data.DataFetcher) r0
                java.lang.Class r0 = r0.getDataClass()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoader.MultiFetcher.getDataClass():java.lang.Class");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.bumptech.glide.load.data.DataFetcher
        public com.bumptech.glide.load.DataSource getDataSource() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<com.bumptech.glide.load.data.DataFetcher<Data>> r0 = r2.fetchers
                r1 = 0
                java.lang.Object r0 = r0.get(r1)
                com.bumptech.glide.load.data.DataFetcher r0 = (com.bumptech.glide.load.data.DataFetcher) r0
                com.bumptech.glide.load.DataSource r0 = r0.getDataSource()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoader.MultiFetcher.getDataSource():com.bumptech.glide.load.DataSource");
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
        public void onDataReady(Data r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r2 == 0) goto Ld
                com.bumptech.glide.load.data.DataFetcher$DataCallback<? super Data> r0 = r1.callback
                r0.onDataReady(r2)
                goto L10
            Ld:
                r1.startNextOrFail()
            L10:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoader.MultiFetcher.onDataReady(java.lang.Object):void");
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
        public void onLoadFailed(java.lang.Exception r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<java.lang.Throwable> r0 = r1.exceptions
                java.lang.Object r0 = com.bumptech.glide.util.Preconditions.checkNotNull(r0)
                java.util.List r0 = (java.util.List) r0
                r0.add(r2)
                r1.startNextOrFail()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoader.MultiFetcher.onLoadFailed(java.lang.Exception):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void startNextOrFail() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r4.isCancelled
                if (r0 == 0) goto La
                return
            La:
                int r0 = r4.currentIndex
                java.util.List<com.bumptech.glide.load.data.DataFetcher<Data>> r1 = r4.fetchers
                int r1 = r1.size()
                int r1 = r1 + (-1)
                if (r0 >= r1) goto L24
                int r0 = r4.currentIndex
                int r0 = r0 + 1
                r4.currentIndex = r0
                com.bumptech.glide.Priority r0 = r4.priority
                com.bumptech.glide.load.data.DataFetcher$DataCallback<? super Data> r1 = r4.callback
                r4.loadData(r0, r1)
                goto L3c
            L24:
                java.util.List<java.lang.Throwable> r0 = r4.exceptions
                com.bumptech.glide.util.Preconditions.checkNotNull(r0)
                com.bumptech.glide.load.data.DataFetcher$DataCallback<? super Data> r0 = r4.callback
                com.bumptech.glide.load.engine.GlideException r1 = new com.bumptech.glide.load.engine.GlideException
                java.util.ArrayList r2 = new java.util.ArrayList
                java.util.List<java.lang.Throwable> r3 = r4.exceptions
                r2.<init>(r3)
                java.lang.String r3 = "Fetch failed"
                r1.<init>(r3, r2)
                r0.onLoadFailed(r1)
            L3c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoader.MultiFetcher.startNextOrFail():void");
        }
    }
}
