package androidx.loader.content;

import android.os.Handler;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class AsyncTaskLoader<D> extends Loader<D> {
    static final boolean DEBUG = false;
    static final String TAG = "AsyncTaskLoader";
    volatile AsyncTaskLoader<D>.LoadTask mCancellingTask;
    private final Executor mExecutor;
    Handler mHandler;
    long mLastLoadCompleteTime;
    volatile AsyncTaskLoader<D>.LoadTask mTask;
    long mUpdateThrottle;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void cancelLoadInBackground() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.loader.content.AsyncTaskLoader.cancelLoadInBackground():void");
    }

    public abstract D loadInBackground();

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onCanceled(D r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.loader.content.AsyncTaskLoader.onCanceled(java.lang.Object):void");
    }

    final class LoadTask extends ModernAsyncTask<Void, Void, D> implements Runnable {
        private final CountDownLatch mDone;
        final /* synthetic */ AsyncTaskLoader this$0;
        boolean waiting;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        LoadTask(androidx.loader.content.AsyncTaskLoader r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.this$0 = r2
                r1.<init>()
                java.util.concurrent.CountDownLatch r2 = new java.util.concurrent.CountDownLatch
                r0 = 1
                r2.<init>(r0)
                r1.mDone = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.loader.content.AsyncTaskLoader.LoadTask.<init>(androidx.loader.content.AsyncTaskLoader):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.loader.content.ModernAsyncTask
        protected /* bridge */ /* synthetic */ java.lang.Object doInBackground(java.lang.Void[] r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Void[] r2 = (java.lang.Void[]) r2
                java.lang.Object r2 = r1.doInBackground2(r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.loader.content.AsyncTaskLoader.LoadTask.doInBackground(java.lang.Object[]):java.lang.Object");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: doInBackground, reason: avoid collision after fix types in other method */
        protected D doInBackground2(java.lang.Void... r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.loader.content.AsyncTaskLoader r2 = r1.this$0     // Catch: androidx.core.os.OperationCanceledException -> Lc
                java.lang.Object r2 = r2.onLoadInBackground()     // Catch: androidx.core.os.OperationCanceledException -> Lc
                return r2
            Lc:
                r2 = move-exception
                boolean r0 = r1.isCancelled()
                if (r0 == 0) goto L15
                r2 = 0
                return r2
            L15:
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.loader.content.AsyncTaskLoader.LoadTask.doInBackground2(java.lang.Void[]):java.lang.Object");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.loader.content.ModernAsyncTask
        protected void onPostExecute(D r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.loader.content.AsyncTaskLoader r0 = r1.this$0     // Catch: java.lang.Throwable -> L10
                r0.dispatchOnLoadComplete(r1, r2)     // Catch: java.lang.Throwable -> L10
                java.util.concurrent.CountDownLatch r2 = r1.mDone
                r2.countDown()
                return
            L10:
                r2 = move-exception
                java.util.concurrent.CountDownLatch r0 = r1.mDone
                r0.countDown()
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.loader.content.AsyncTaskLoader.LoadTask.onPostExecute(java.lang.Object):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.loader.content.ModernAsyncTask
        protected void onCancelled(D r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.loader.content.AsyncTaskLoader r0 = r1.this$0     // Catch: java.lang.Throwable -> L10
                r0.dispatchOnCancelled(r1, r2)     // Catch: java.lang.Throwable -> L10
                java.util.concurrent.CountDownLatch r2 = r1.mDone
                r2.countDown()
                return
            L10:
                r2 = move-exception
                java.util.concurrent.CountDownLatch r0 = r1.mDone
                r0.countDown()
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.loader.content.AsyncTaskLoader.LoadTask.onCancelled(java.lang.Object):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.lang.Runnable
        public void run() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                r1.waiting = r0
                androidx.loader.content.AsyncTaskLoader r0 = r1.this$0
                r0.executePendingTask()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.loader.content.AsyncTaskLoader.LoadTask.run():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void waitForLoader() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.concurrent.CountDownLatch r0 = r1.mDone     // Catch: java.lang.InterruptedException -> La
                r0.await()     // Catch: java.lang.InterruptedException -> La
            La:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.loader.content.AsyncTaskLoader.LoadTask.waitForLoader():void");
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
    public AsyncTaskLoader(android.content.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.Executor r0 = androidx.loader.content.ModernAsyncTask.THREAD_POOL_EXECUTOR
            r1.<init>(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.loader.content.AsyncTaskLoader.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private AsyncTaskLoader(android.content.Context r3, java.util.concurrent.Executor r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>(r3)
            r0 = -10000(0xffffffffffffd8f0, double:NaN)
            r2.mLastLoadCompleteTime = r0
            r2.mExecutor = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.loader.content.AsyncTaskLoader.<init>(android.content.Context, java.util.concurrent.Executor):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setUpdateThrottle(long r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.mUpdateThrottle = r3
            r0 = 0
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 == 0) goto L14
            android.os.Handler r3 = new android.os.Handler
            r3.<init>()
            r2.mHandler = r3
        L14:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.loader.content.AsyncTaskLoader.setUpdateThrottle(long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.loader.content.Loader
    protected void onForceLoad() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onForceLoad()
            r1.cancelLoad()
            androidx.loader.content.AsyncTaskLoader$LoadTask r0 = new androidx.loader.content.AsyncTaskLoader$LoadTask
            r0.<init>(r1)
            r1.mTask = r0
            r1.executePendingTask()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.loader.content.AsyncTaskLoader.onForceLoad():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.loader.content.Loader
    protected boolean onCancelLoad() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.loader.content.AsyncTaskLoader<D>$LoadTask r0 = r4.mTask
            r1 = 0
            if (r0 == 0) goto L50
            boolean r0 = r4.mStarted
            if (r0 != 0) goto L11
            r0 = 1
            r4.mContentChanged = r0
        L11:
            androidx.loader.content.AsyncTaskLoader<D>$LoadTask r0 = r4.mCancellingTask
            r2 = 0
            if (r0 == 0) goto L2a
            androidx.loader.content.AsyncTaskLoader<D>$LoadTask r0 = r4.mTask
            boolean r0 = r0.waiting
            if (r0 == 0) goto L27
            androidx.loader.content.AsyncTaskLoader<D>$LoadTask r0 = r4.mTask
            r0.waiting = r1
            android.os.Handler r0 = r4.mHandler
            androidx.loader.content.AsyncTaskLoader<D>$LoadTask r3 = r4.mTask
            r0.removeCallbacks(r3)
        L27:
            r4.mTask = r2
            return r1
        L2a:
            androidx.loader.content.AsyncTaskLoader<D>$LoadTask r0 = r4.mTask
            boolean r0 = r0.waiting
            if (r0 == 0) goto L3e
            androidx.loader.content.AsyncTaskLoader<D>$LoadTask r0 = r4.mTask
            r0.waiting = r1
            android.os.Handler r0 = r4.mHandler
            androidx.loader.content.AsyncTaskLoader<D>$LoadTask r3 = r4.mTask
            r0.removeCallbacks(r3)
            r4.mTask = r2
            return r1
        L3e:
            androidx.loader.content.AsyncTaskLoader<D>$LoadTask r0 = r4.mTask
            boolean r0 = r0.cancel(r1)
            if (r0 == 0) goto L4d
            androidx.loader.content.AsyncTaskLoader<D>$LoadTask r1 = r4.mTask
            r4.mCancellingTask = r1
            r4.cancelLoadInBackground()
        L4d:
            r4.mTask = r2
            return r0
        L50:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.loader.content.AsyncTaskLoader.onCancelLoad():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void executePendingTask() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.loader.content.AsyncTaskLoader<D>$LoadTask r0 = r6.mCancellingTask
            if (r0 != 0) goto L51
            androidx.loader.content.AsyncTaskLoader<D>$LoadTask r0 = r6.mTask
            if (r0 == 0) goto L51
            androidx.loader.content.AsyncTaskLoader<D>$LoadTask r0 = r6.mTask
            boolean r0 = r0.waiting
            if (r0 == 0) goto L1f
            androidx.loader.content.AsyncTaskLoader<D>$LoadTask r0 = r6.mTask
            r1 = 0
            r0.waiting = r1
            android.os.Handler r0 = r6.mHandler
            androidx.loader.content.AsyncTaskLoader<D>$LoadTask r1 = r6.mTask
            r0.removeCallbacks(r1)
        L1f:
            long r0 = r6.mUpdateThrottle
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L46
            long r0 = android.os.SystemClock.uptimeMillis()
            long r2 = r6.mLastLoadCompleteTime
            long r4 = r6.mUpdateThrottle
            long r2 = r2 + r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L46
            androidx.loader.content.AsyncTaskLoader<D>$LoadTask r0 = r6.mTask
            r1 = 1
            r0.waiting = r1
            android.os.Handler r0 = r6.mHandler
            androidx.loader.content.AsyncTaskLoader<D>$LoadTask r1 = r6.mTask
            long r2 = r6.mLastLoadCompleteTime
            long r4 = r6.mUpdateThrottle
            long r2 = r2 + r4
            r0.postAtTime(r1, r2)
            return
        L46:
            androidx.loader.content.AsyncTaskLoader<D>$LoadTask r0 = r6.mTask
            java.util.concurrent.Executor r1 = r6.mExecutor
            r2 = 0
            r3 = r2
            java.lang.Void[] r3 = (java.lang.Void[]) r3
            r0.executeOnExecutor(r1, r2)
        L51:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.loader.content.AsyncTaskLoader.executePendingTask():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void dispatchOnCancelled(androidx.loader.content.AsyncTaskLoader<D>.LoadTask r2, D r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.onCanceled(r3)
            androidx.loader.content.AsyncTaskLoader<D>$LoadTask r3 = r1.mCancellingTask
            if (r3 != r2) goto L1e
            r1.rollbackContentChanged()
            long r2 = android.os.SystemClock.uptimeMillis()
            r1.mLastLoadCompleteTime = r2
            r2 = 0
            r1.mCancellingTask = r2
            r1.deliverCancellation()
            r1.executePendingTask()
        L1e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.loader.content.AsyncTaskLoader.dispatchOnCancelled(androidx.loader.content.AsyncTaskLoader$LoadTask, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void dispatchOnLoadComplete(androidx.loader.content.AsyncTaskLoader<D>.LoadTask r3, D r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.loader.content.AsyncTaskLoader<D>$LoadTask r0 = r2.mTask
            if (r0 == r3) goto Ld
            r2.dispatchOnCancelled(r3, r4)
            goto L26
        Ld:
            boolean r3 = r2.isAbandoned()
            if (r3 == 0) goto L17
            r2.onCanceled(r4)
            goto L26
        L17:
            r2.commitContentChanged()
            long r0 = android.os.SystemClock.uptimeMillis()
            r2.mLastLoadCompleteTime = r0
            r3 = 0
            r2.mTask = r3
            r2.deliverResult(r4)
        L26:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.loader.content.AsyncTaskLoader.dispatchOnLoadComplete(androidx.loader.content.AsyncTaskLoader$LoadTask, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected D onLoadInBackground() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r1.loadInBackground()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.loader.content.AsyncTaskLoader.onLoadInBackground():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isLoadInBackgroundCanceled() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.loader.content.AsyncTaskLoader<D>$LoadTask r0 = r1.mCancellingTask
            if (r0 == 0) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.loader.content.AsyncTaskLoader.isLoadInBackgroundCanceled():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void waitForLoader() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.loader.content.AsyncTaskLoader<D>$LoadTask r0 = r1.mTask
            if (r0 == 0) goto Lc
            r0.waitForLoader()
        Lc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.loader.content.AsyncTaskLoader.waitForLoader():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.loader.content.Loader
    @java.lang.Deprecated
    public void dump(java.lang.String r5, java.io.FileDescriptor r6, java.io.PrintWriter r7, java.lang.String[] r8) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.dump(r5, r6, r7, r8)
            androidx.loader.content.AsyncTaskLoader<D>$LoadTask r6 = r4.mTask
            java.lang.String r8 = " waiting="
            if (r6 == 0) goto L25
            r7.print(r5)
            java.lang.String r6 = "mTask="
            r7.print(r6)
            androidx.loader.content.AsyncTaskLoader<D>$LoadTask r6 = r4.mTask
            r7.print(r6)
            r7.print(r8)
            androidx.loader.content.AsyncTaskLoader<D>$LoadTask r6 = r4.mTask
            boolean r6 = r6.waiting
            r7.println(r6)
        L25:
            androidx.loader.content.AsyncTaskLoader<D>$LoadTask r6 = r4.mCancellingTask
            if (r6 == 0) goto L40
            r7.print(r5)
            java.lang.String r6 = "mCancellingTask="
            r7.print(r6)
            androidx.loader.content.AsyncTaskLoader<D>$LoadTask r6 = r4.mCancellingTask
            r7.print(r6)
            r7.print(r8)
            androidx.loader.content.AsyncTaskLoader<D>$LoadTask r6 = r4.mCancellingTask
            boolean r6 = r6.waiting
            r7.println(r6)
        L40:
            long r0 = r4.mUpdateThrottle
            r2 = 0
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 == 0) goto L66
            r7.print(r5)
            java.lang.String r5 = "mUpdateThrottle="
            r7.print(r5)
            long r5 = r4.mUpdateThrottle
            androidx.core.util.TimeUtils.formatDuration(r5, r7)
            java.lang.String r5 = " mLastLoadCompleteTime="
            r7.print(r5)
            long r5 = r4.mLastLoadCompleteTime
            long r0 = android.os.SystemClock.uptimeMillis()
            androidx.core.util.TimeUtils.formatDuration(r5, r0, r7)
            r7.println()
        L66:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.loader.content.AsyncTaskLoader.dump(java.lang.String, java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }
}
