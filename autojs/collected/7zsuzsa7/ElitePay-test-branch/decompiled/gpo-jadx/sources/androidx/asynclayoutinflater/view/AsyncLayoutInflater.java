package androidx.asynclayoutinflater.view;

import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.util.Pools;
import java.util.concurrent.ArrayBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public final class AsyncLayoutInflater {
    private static final String TAG = "AsyncLayoutInflater";
    Handler mHandler;
    private Handler.Callback mHandlerCallback;
    InflateThread mInflateThread;
    LayoutInflater mInflater;

    public interface OnInflateFinishedListener {
        void onInflateFinished(View view, int i, ViewGroup viewGroup);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public AsyncLayoutInflater(android.content.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            androidx.asynclayoutinflater.view.AsyncLayoutInflater$1 r0 = new androidx.asynclayoutinflater.view.AsyncLayoutInflater$1
            r0.<init>(r1)
            r1.mHandlerCallback = r0
            androidx.asynclayoutinflater.view.AsyncLayoutInflater$BasicInflater r0 = new androidx.asynclayoutinflater.view.AsyncLayoutInflater$BasicInflater
            r0.<init>(r2)
            r1.mInflater = r0
            android.os.Handler r2 = new android.os.Handler
            android.os.Handler$Callback r0 = r1.mHandlerCallback
            r2.<init>(r0)
            r1.mHandler = r2
            androidx.asynclayoutinflater.view.AsyncLayoutInflater$InflateThread r2 = androidx.asynclayoutinflater.view.AsyncLayoutInflater.InflateThread.getInstance()
            r1.mInflateThread = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.asynclayoutinflater.view.AsyncLayoutInflater.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void inflate(int r2, android.view.ViewGroup r3, androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 == 0) goto L1b
            androidx.asynclayoutinflater.view.AsyncLayoutInflater$InflateThread r0 = r1.mInflateThread
            androidx.asynclayoutinflater.view.AsyncLayoutInflater$InflateRequest r0 = r0.obtainRequest()
            r0.inflater = r1
            r0.resid = r2
            r0.parent = r3
            r0.callback = r4
            androidx.asynclayoutinflater.view.AsyncLayoutInflater$InflateThread r2 = r1.mInflateThread
            r2.enqueue(r0)
            return
        L1b:
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.String r3 = "callback argument may not be null!"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.asynclayoutinflater.view.AsyncLayoutInflater.inflate(int, android.view.ViewGroup, androidx.asynclayoutinflater.view.AsyncLayoutInflater$OnInflateFinishedListener):void");
    }

    private static class InflateRequest {
        OnInflateFinishedListener callback;
        AsyncLayoutInflater inflater;
        ViewGroup parent;
        int resid;
        View view;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        InflateRequest() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.asynclayoutinflater.view.AsyncLayoutInflater.InflateRequest.<init>():void");
        }
    }

    private static class BasicInflater extends LayoutInflater {
        private static final String[] sClassPrefixList;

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
                r0 = 3
                java.lang.String[] r0 = new java.lang.String[r0]
                r1 = 0
                java.lang.String r2 = "android.widget."
                r0[r1] = r2
                r1 = 1
                java.lang.String r2 = "android.webkit."
                r0[r1] = r2
                r1 = 2
                java.lang.String r2 = "android.app."
                r0[r1] = r2
                androidx.asynclayoutinflater.view.AsyncLayoutInflater.BasicInflater.sClassPrefixList = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.asynclayoutinflater.view.AsyncLayoutInflater.BasicInflater.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        BasicInflater(android.content.Context r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.asynclayoutinflater.view.AsyncLayoutInflater.BasicInflater.<init>(android.content.Context):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.view.LayoutInflater
        public android.view.LayoutInflater cloneInContext(android.content.Context r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.asynclayoutinflater.view.AsyncLayoutInflater$BasicInflater r0 = new androidx.asynclayoutinflater.view.AsyncLayoutInflater$BasicInflater
                r0.<init>(r2)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.asynclayoutinflater.view.AsyncLayoutInflater.BasicInflater.cloneInContext(android.content.Context):android.view.LayoutInflater");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.view.LayoutInflater
        protected android.view.View onCreateView(java.lang.String r5, android.util.AttributeSet r6) throws java.lang.ClassNotFoundException {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String[] r0 = androidx.asynclayoutinflater.view.AsyncLayoutInflater.BasicInflater.sClassPrefixList
                int r1 = r0.length
                r2 = 0
            L9:
                if (r2 >= r1) goto L17
                r3 = r0[r2]
                android.view.View r3 = r4.createView(r5, r3, r6)     // Catch: java.lang.ClassNotFoundException -> L14
                if (r3 == 0) goto L14
                return r3
            L14:
                int r2 = r2 + 1
                goto L9
            L17:
                android.view.View r5 = super.onCreateView(r5, r6)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.asynclayoutinflater.view.AsyncLayoutInflater.BasicInflater.onCreateView(java.lang.String, android.util.AttributeSet):android.view.View");
        }
    }

    private static class InflateThread extends Thread {
        private static final InflateThread sInstance;
        private ArrayBlockingQueue<InflateRequest> mQueue;
        private Pools.SynchronizedPool<InflateRequest> mRequestPool;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private InflateThread() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2.<init>()
                java.util.concurrent.ArrayBlockingQueue r0 = new java.util.concurrent.ArrayBlockingQueue
                r1 = 10
                r0.<init>(r1)
                r2.mQueue = r0
                androidx.core.util.Pools$SynchronizedPool r0 = new androidx.core.util.Pools$SynchronizedPool
                r0.<init>(r1)
                r2.mRequestPool = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.asynclayoutinflater.view.AsyncLayoutInflater.InflateThread.<init>():void");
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
                androidx.asynclayoutinflater.view.AsyncLayoutInflater$InflateThread r0 = new androidx.asynclayoutinflater.view.AsyncLayoutInflater$InflateThread
                r0.<init>()
                androidx.asynclayoutinflater.view.AsyncLayoutInflater.InflateThread.sInstance = r0
                r0.start()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.asynclayoutinflater.view.AsyncLayoutInflater.InflateThread.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static androidx.asynclayoutinflater.view.AsyncLayoutInflater.InflateThread getInstance() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.asynclayoutinflater.view.AsyncLayoutInflater$InflateThread r0 = androidx.asynclayoutinflater.view.AsyncLayoutInflater.InflateThread.sInstance
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.asynclayoutinflater.view.AsyncLayoutInflater.InflateThread.getInstance():androidx.asynclayoutinflater.view.AsyncLayoutInflater$InflateThread");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void runInner() {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = "AsyncLayoutInflater"
                java.util.concurrent.ArrayBlockingQueue<androidx.asynclayoutinflater.view.AsyncLayoutInflater$InflateRequest> r1 = r6.mQueue     // Catch: java.lang.InterruptedException -> L31
                java.lang.Object r1 = r1.take()     // Catch: java.lang.InterruptedException -> L31
                androidx.asynclayoutinflater.view.AsyncLayoutInflater$InflateRequest r1 = (androidx.asynclayoutinflater.view.AsyncLayoutInflater.InflateRequest) r1     // Catch: java.lang.InterruptedException -> L31
                r2 = 0
                androidx.asynclayoutinflater.view.AsyncLayoutInflater r3 = r1.inflater     // Catch: java.lang.RuntimeException -> L1f
                android.view.LayoutInflater r3 = r3.mInflater     // Catch: java.lang.RuntimeException -> L1f
                int r4 = r1.resid     // Catch: java.lang.RuntimeException -> L1f
                android.view.ViewGroup r5 = r1.parent     // Catch: java.lang.RuntimeException -> L1f
                android.view.View r3 = r3.inflate(r4, r5, r2)     // Catch: java.lang.RuntimeException -> L1f
                r1.view = r3     // Catch: java.lang.RuntimeException -> L1f
                goto L25
            L1f:
                r3 = move-exception
                java.lang.String r4 = "Failed to inflate resource in the background! Retrying on the UI thread"
                android.util.Log.w(r0, r4, r3)
            L25:
                androidx.asynclayoutinflater.view.AsyncLayoutInflater r0 = r1.inflater
                android.os.Handler r0 = r0.mHandler
                android.os.Message r0 = android.os.Message.obtain(r0, r2, r1)
                r0.sendToTarget()
                return
            L31:
                r1 = move-exception
                android.util.Log.w(r0, r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.asynclayoutinflater.view.AsyncLayoutInflater.InflateThread.runInner():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.runInner()
                goto L5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.asynclayoutinflater.view.AsyncLayoutInflater.InflateThread.run():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public androidx.asynclayoutinflater.view.AsyncLayoutInflater.InflateRequest obtainRequest() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.util.Pools$SynchronizedPool<androidx.asynclayoutinflater.view.AsyncLayoutInflater$InflateRequest> r0 = r1.mRequestPool
                java.lang.Object r0 = r0.acquire()
                androidx.asynclayoutinflater.view.AsyncLayoutInflater$InflateRequest r0 = (androidx.asynclayoutinflater.view.AsyncLayoutInflater.InflateRequest) r0
                if (r0 != 0) goto L14
                androidx.asynclayoutinflater.view.AsyncLayoutInflater$InflateRequest r0 = new androidx.asynclayoutinflater.view.AsyncLayoutInflater$InflateRequest
                r0.<init>()
            L14:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.asynclayoutinflater.view.AsyncLayoutInflater.InflateThread.obtainRequest():androidx.asynclayoutinflater.view.AsyncLayoutInflater$InflateRequest");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void releaseRequest(androidx.asynclayoutinflater.view.AsyncLayoutInflater.InflateRequest r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                r3.callback = r0
                r3.inflater = r0
                r3.parent = r0
                r1 = 0
                r3.resid = r1
                r3.view = r0
                androidx.core.util.Pools$SynchronizedPool<androidx.asynclayoutinflater.view.AsyncLayoutInflater$InflateRequest> r0 = r2.mRequestPool
                r0.release(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.asynclayoutinflater.view.AsyncLayoutInflater.InflateThread.releaseRequest(androidx.asynclayoutinflater.view.AsyncLayoutInflater$InflateRequest):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void enqueue(androidx.asynclayoutinflater.view.AsyncLayoutInflater.InflateRequest r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.concurrent.ArrayBlockingQueue<androidx.asynclayoutinflater.view.AsyncLayoutInflater$InflateRequest> r0 = r2.mQueue     // Catch: java.lang.InterruptedException -> Lb
                r0.put(r3)     // Catch: java.lang.InterruptedException -> Lb
                return
            Lb:
                r3 = move-exception
                java.lang.RuntimeException r0 = new java.lang.RuntimeException
                java.lang.String r1 = "Failed to enqueue async inflate request"
                r0.<init>(r1, r3)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.asynclayoutinflater.view.AsyncLayoutInflater.InflateThread.enqueue(androidx.asynclayoutinflater.view.AsyncLayoutInflater$InflateRequest):void");
        }
    }
}
