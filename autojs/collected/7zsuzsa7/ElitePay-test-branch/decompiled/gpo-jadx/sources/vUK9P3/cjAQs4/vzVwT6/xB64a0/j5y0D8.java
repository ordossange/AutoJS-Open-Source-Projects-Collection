package vUK9P3.cjAQs4.vzVwT6.xB64a0;

import android.hardware.Camera;
import android.os.AsyncTask;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
final class j5y0D8 implements Camera.AutoFocusCallback {
    private static final long AUTO_FOCUS_INTERVAL_MS = 1000;
    private static final Collection<String> FOCUS_MODES_CALLING_AF;
    private static final String TAG;
    private final Camera camera;
    private boolean focusing;
    private AsyncTask<?, ?, ?> outstandingTask;
    private boolean stopped;
    private final boolean useAutoFocus;

    private final class fPlSS1 extends AsyncTask<Object, Object, Object> {
        final /* synthetic */ j5y0D8 this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private fPlSS1(vUK9P3.cjAQs4.vzVwT6.xB64a0.j5y0D8 r2) {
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
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.j5y0D8.fPlSS1.<init>(vUK9P3.cjAQs4.vzVwT6.xB64a0.j5y0D8):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ fPlSS1(vUK9P3.cjAQs4.vzVwT6.xB64a0.j5y0D8 r2, vUK9P3.cjAQs4.vzVwT6.xB64a0.j5y0D8.AnonymousClass1 r3) {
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.j5y0D8.fPlSS1.<init>(vUK9P3.cjAQs4.vzVwT6.xB64a0.j5y0D8, vUK9P3.cjAQs4.vzVwT6.xB64a0.j5y0D8$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.os.AsyncTask
        protected java.lang.Object doInBackground(java.lang.Object... r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 1000(0x3e8, double:4.94E-321)
                java.lang.Thread.sleep(r0)     // Catch: java.lang.InterruptedException -> La
            La:
                vUK9P3.cjAQs4.vzVwT6.xB64a0.j5y0D8 r3 = r2.this$0
                r3.start()
                r3 = 0
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.j5y0D8.fPlSS1.doInBackground(java.lang.Object[]):java.lang.Object");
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
    static {
        /*
            r1 = 0
            java.lang.String r0 = "DDTJ"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.cjAQs4.vzVwT6.xB64a0.j5y0D8.TAG = r0
            goto Le
        La:
            r0 = 1
            if (r0 == 0) goto La
            goto Le
        Le:
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 2
            r0.<init>(r1)
            vUK9P3.cjAQs4.vzVwT6.xB64a0.j5y0D8.FOCUS_MODES_CALLING_AF = r0
            java.lang.String r1 = "DDT4"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.add(r1)
            java.lang.String r1 = "DDTw"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.add(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.j5y0D8.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    j5y0D8(android.hardware.Camera r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.camera = r2
            r2 = 1
            r1.useAutoFocus = r2
            r1.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.j5y0D8.<init>(android.hardware.Camera):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private synchronized void autoFocusAgainLater() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r3)
            boolean r0 = r3.stopped     // Catch: java.lang.Throwable -> L27
            if (r0 != 0) goto L25
            android.os.AsyncTask<?, ?, ?> r0 = r3.outstandingTask     // Catch: java.lang.Throwable -> L27
            if (r0 != 0) goto L25
            vUK9P3.cjAQs4.vzVwT6.xB64a0.j5y0D8$fPlSS1 r0 = new vUK9P3.cjAQs4.vzVwT6.xB64a0.j5y0D8$fPlSS1     // Catch: java.lang.Throwable -> L27
            r1 = 0
            r0.<init>(r3, r1)     // Catch: java.lang.Throwable -> L27
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.util.concurrent.RejectedExecutionException -> L1d java.lang.Throwable -> L27
            r0.execute(r1)     // Catch: java.util.concurrent.RejectedExecutionException -> L1d java.lang.Throwable -> L27
            r3.outstandingTask = r0     // Catch: java.util.concurrent.RejectedExecutionException -> L1d java.lang.Throwable -> L27
            goto L25
        L1d:
            r0 = move-exception
            java.lang.String r1 = vUK9P3.cjAQs4.vzVwT6.xB64a0.j5y0D8.TAG     // Catch: java.lang.Throwable -> L27
            java.lang.String r2 = "Could not request auto focus"
            android.util.Log.w(r1, r2, r0)     // Catch: java.lang.Throwable -> L27
        L25:
            monitor-exit(r3)
            return
        L27:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L27
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.j5y0D8.autoFocusAgainLater():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private synchronized void cancelOutstandingTask() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            android.os.AsyncTask<?, ?, ?> r0 = r2.outstandingTask     // Catch: java.lang.Throwable -> L1d
            if (r0 == 0) goto L1b
            android.os.AsyncTask$Status r0 = r0.getStatus()     // Catch: java.lang.Throwable -> L1d
            android.os.AsyncTask$Status r1 = android.os.AsyncTask.Status.FINISHED     // Catch: java.lang.Throwable -> L1d
            if (r0 == r1) goto L18
            android.os.AsyncTask<?, ?, ?> r0 = r2.outstandingTask     // Catch: java.lang.Throwable -> L1d
            r1 = 1
            r0.cancel(r1)     // Catch: java.lang.Throwable -> L1d
        L18:
            r0 = 0
            r2.outstandingTask = r0     // Catch: java.lang.Throwable -> L1d
        L1b:
            monitor-exit(r2)
            return
        L1d:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1d
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.j5y0D8.cancelOutstandingTask():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.hardware.Camera.AutoFocusCallback
    public synchronized void onAutoFocus(boolean r2, android.hardware.Camera r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            r2 = 0
            r1.focusing = r2     // Catch: java.lang.Throwable -> Le
            r1.autoFocusAgainLater()     // Catch: java.lang.Throwable -> Le
            monitor-exit(r1)
            return
        Le:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Le
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.j5y0D8.onAutoFocus(boolean, android.hardware.Camera):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized void start() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r3)
            boolean r0 = r3.useAutoFocus     // Catch: java.lang.Throwable -> L2b
            if (r0 == 0) goto L29
            r0 = 0
            r3.outstandingTask = r0     // Catch: java.lang.Throwable -> L2b
            boolean r0 = r3.stopped     // Catch: java.lang.Throwable -> L2b
            if (r0 != 0) goto L29
            boolean r0 = r3.focusing     // Catch: java.lang.Throwable -> L2b
            if (r0 != 0) goto L29
            android.hardware.Camera r0 = r3.camera     // Catch: java.lang.RuntimeException -> L1e java.lang.Throwable -> L2b
            r0.autoFocus(r3)     // Catch: java.lang.RuntimeException -> L1e java.lang.Throwable -> L2b
            r0 = 1
            r3.focusing = r0     // Catch: java.lang.RuntimeException -> L1e java.lang.Throwable -> L2b
            goto L29
        L1e:
            r0 = move-exception
            java.lang.String r1 = vUK9P3.cjAQs4.vzVwT6.xB64a0.j5y0D8.TAG     // Catch: java.lang.Throwable -> L2b
            java.lang.String r2 = "Unexpected exception while focusing"
            android.util.Log.w(r1, r2, r0)     // Catch: java.lang.Throwable -> L2b
            r3.autoFocusAgainLater()     // Catch: java.lang.Throwable -> L2b
        L29:
            monitor-exit(r3)
            return
        L2b:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2b
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.j5y0D8.start():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized void stop() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r3)
            r0 = 1
            r3.stopped = r0     // Catch: java.lang.Throwable -> L20
            boolean r0 = r3.useAutoFocus     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L1e
            r3.cancelOutstandingTask()     // Catch: java.lang.Throwable -> L20
            android.hardware.Camera r0 = r3.camera     // Catch: java.lang.RuntimeException -> L16 java.lang.Throwable -> L20
            r0.cancelAutoFocus()     // Catch: java.lang.RuntimeException -> L16 java.lang.Throwable -> L20
            goto L1e
        L16:
            r0 = move-exception
            java.lang.String r1 = vUK9P3.cjAQs4.vzVwT6.xB64a0.j5y0D8.TAG     // Catch: java.lang.Throwable -> L20
            java.lang.String r2 = "Unexpected exception while cancelling focusing"
            android.util.Log.w(r1, r2, r0)     // Catch: java.lang.Throwable -> L20
        L1e:
            monitor-exit(r3)
            return
        L20:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L20
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.j5y0D8.stop():void");
    }
}
