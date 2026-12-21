package com.bumptech.glide;

import android.widget.AbsListView;
import com.bumptech.glide.request.target.BaseTarget;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public class ListPreloader<T> implements AbsListView.OnScrollListener {
    private boolean isIncreasing;
    private int lastEnd;
    private int lastFirstVisible;
    private int lastStart;
    private final int maxPreload;
    private final PreloadSizeProvider<T> preloadDimensionProvider;
    private final PreloadModelProvider<T> preloadModelProvider;
    private final PreloadTargetQueue preloadTargetQueue;
    private final RequestManager requestManager;
    private int totalItemCount;

    public interface PreloadModelProvider<U> {
        List<U> getPreloadItems(int i);

        RequestBuilder<?> getPreloadRequestBuilder(U u);
    }

    public interface PreloadSizeProvider<T> {
        int[] getPreloadSize(T t, int i, int i2);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(android.widget.AbsListView r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.ListPreloader.onScrollStateChanged(android.widget.AbsListView, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ListPreloader(com.bumptech.glide.RequestManager r2, com.bumptech.glide.ListPreloader.PreloadModelProvider<T> r3, com.bumptech.glide.ListPreloader.PreloadSizeProvider<T> r4, int r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = -1
            r1.lastFirstVisible = r0
            r0 = 1
            r1.isIncreasing = r0
            r1.requestManager = r2
            r1.preloadModelProvider = r3
            r1.preloadDimensionProvider = r4
            r1.maxPreload = r5
            com.bumptech.glide.ListPreloader$PreloadTargetQueue r2 = new com.bumptech.glide.ListPreloader$PreloadTargetQueue
            int r5 = r5 + r0
            r2.<init>(r5)
            r1.preloadTargetQueue = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.ListPreloader.<init>(com.bumptech.glide.RequestManager, com.bumptech.glide.ListPreloader$PreloadModelProvider, com.bumptech.glide.ListPreloader$PreloadSizeProvider, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(android.widget.AbsListView r2, int r3, int r4, int r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.totalItemCount = r5
            int r2 = r1.lastFirstVisible
            if (r3 <= r2) goto L11
            int r4 = r4 + r3
            r2 = 1
            r1.preload(r4, r2)
            goto L17
        L11:
            if (r3 >= r2) goto L17
            r2 = 0
            r1.preload(r3, r2)
        L17:
            r1.lastFirstVisible = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.ListPreloader.onScroll(android.widget.AbsListView, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void preload(int r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isIncreasing
            if (r0 == r3) goto Le
            r1.isIncreasing = r3
            r1.cancelAll()
        Le:
            if (r3 == 0) goto L13
            int r3 = r1.maxPreload
            goto L16
        L13:
            int r3 = r1.maxPreload
            int r3 = -r3
        L16:
            int r3 = r3 + r2
            r1.preload(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.ListPreloader.preload(int, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void preload(int r5, int r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r5 >= r6) goto L10
            int r0 = r4.lastEnd
            int r0 = java.lang.Math.max(r0, r5)
            r1 = r0
            r0 = r6
            goto L17
        L10:
            int r0 = r4.lastStart
            int r0 = java.lang.Math.min(r0, r5)
            r1 = r6
        L17:
            int r2 = r4.totalItemCount
            int r0 = java.lang.Math.min(r2, r0)
            int r2 = r4.totalItemCount
            r3 = 0
            int r1 = java.lang.Math.max(r3, r1)
            int r1 = java.lang.Math.min(r2, r1)
            if (r5 >= r6) goto L3a
            r5 = r1
        L2b:
            if (r5 >= r0) goto L4a
            com.bumptech.glide.ListPreloader$PreloadModelProvider<T> r6 = r4.preloadModelProvider
            java.util.List r6 = r6.getPreloadItems(r5)
            r2 = 1
            r4.preloadAdapterPosition(r6, r5, r2)
            int r5 = r5 + 1
            goto L2b
        L3a:
            int r5 = r0 + (-1)
        L3c:
            if (r5 < r1) goto L4a
            com.bumptech.glide.ListPreloader$PreloadModelProvider<T> r6 = r4.preloadModelProvider
            java.util.List r6 = r6.getPreloadItems(r5)
            r4.preloadAdapterPosition(r6, r5, r3)
            int r5 = r5 + (-1)
            goto L3c
        L4a:
            r4.lastStart = r1
            r4.lastEnd = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.ListPreloader.preload(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void preloadAdapterPosition(java.util.List<T> r3, int r4, boolean r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.size()
            if (r5 == 0) goto L18
            r5 = 0
        Lc:
            if (r5 >= r0) goto L26
            java.lang.Object r1 = r3.get(r5)
            r2.preloadItem(r1, r4, r5)
            int r5 = r5 + 1
            goto Lc
        L18:
            int r0 = r0 + (-1)
        L1a:
            if (r0 < 0) goto L26
            java.lang.Object r5 = r3.get(r0)
            r2.preloadItem(r5, r4, r0)
            int r0 = r0 + (-1)
            goto L1a
        L26:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.ListPreloader.preloadAdapterPosition(java.util.List, int, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void preloadItem(T r3, int r4, int r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 != 0) goto L8
            return
        L8:
            com.bumptech.glide.ListPreloader$PreloadSizeProvider<T> r0 = r2.preloadDimensionProvider
            int[] r4 = r0.getPreloadSize(r3, r4, r5)
            if (r4 != 0) goto L11
            return
        L11:
            com.bumptech.glide.ListPreloader$PreloadModelProvider<T> r5 = r2.preloadModelProvider
            com.bumptech.glide.RequestBuilder r3 = r5.getPreloadRequestBuilder(r3)
            if (r3 != 0) goto L1a
            return
        L1a:
            com.bumptech.glide.ListPreloader$PreloadTargetQueue r5 = r2.preloadTargetQueue
            r0 = 0
            r0 = r4[r0]
            r1 = 1
            r4 = r4[r1]
            com.bumptech.glide.ListPreloader$PreloadTarget r4 = r5.next(r0, r4)
            r3.into(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.ListPreloader.preloadItem(java.lang.Object, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void cancelAll() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r0
        L7:
            int r2 = r4.maxPreload
            if (r1 >= r2) goto L19
            com.bumptech.glide.RequestManager r2 = r4.requestManager
            com.bumptech.glide.ListPreloader$PreloadTargetQueue r3 = r4.preloadTargetQueue
            com.bumptech.glide.ListPreloader$PreloadTarget r3 = r3.next(r0, r0)
            r2.clear(r3)
            int r1 = r1 + 1
            goto L7
        L19:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.ListPreloader.cancelAll():void");
    }

    private static final class PreloadTargetQueue {
        private final Queue<PreloadTarget> queue;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        PreloadTargetQueue(int r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r3.<init>()
                java.util.Queue r0 = com.bumptech.glide.util.Util.createQueue(r4)
                r3.queue = r0
                r0 = 0
            Lf:
                if (r0 >= r4) goto L1e
                java.util.Queue<com.bumptech.glide.ListPreloader$PreloadTarget> r1 = r3.queue
                com.bumptech.glide.ListPreloader$PreloadTarget r2 = new com.bumptech.glide.ListPreloader$PreloadTarget
                r2.<init>()
                r1.offer(r2)
                int r0 = r0 + 1
                goto Lf
            L1e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.ListPreloader.PreloadTargetQueue.<init>(int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.bumptech.glide.ListPreloader.PreloadTarget next(int r3, int r4) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.Queue<com.bumptech.glide.ListPreloader$PreloadTarget> r0 = r2.queue
                java.lang.Object r0 = r0.poll()
                com.bumptech.glide.ListPreloader$PreloadTarget r0 = (com.bumptech.glide.ListPreloader.PreloadTarget) r0
                java.util.Queue<com.bumptech.glide.ListPreloader$PreloadTarget> r1 = r2.queue
                r1.offer(r0)
                r0.photoWidth = r3
                r0.photoHeight = r4
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.ListPreloader.PreloadTargetQueue.next(int, int):com.bumptech.glide.ListPreloader$PreloadTarget");
        }
    }

    private static final class PreloadTarget extends BaseTarget<Object> {
        int photoHeight;
        int photoWidth;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.bumptech.glide.request.target.Target
        public void onResourceReady(java.lang.Object r2, com.bumptech.glide.request.transition.Transition<? super java.lang.Object> r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.ListPreloader.PreloadTarget.onResourceReady(java.lang.Object, com.bumptech.glide.request.transition.Transition):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.bumptech.glide.request.target.Target
        public void removeCallback(com.bumptech.glide.request.target.SizeReadyCallback r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.ListPreloader.PreloadTarget.removeCallback(com.bumptech.glide.request.target.SizeReadyCallback):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        PreloadTarget() {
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
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.ListPreloader.PreloadTarget.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.bumptech.glide.request.target.Target
        public void getSize(com.bumptech.glide.request.target.SizeReadyCallback r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r2.photoWidth
                int r1 = r2.photoHeight
                r3.onSizeReady(r0, r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.ListPreloader.PreloadTarget.getSize(com.bumptech.glide.request.target.SizeReadyCallback):void");
        }
    }
}
