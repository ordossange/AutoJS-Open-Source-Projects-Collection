package vUK9P3.cjAQs4.vzVwT6.wIPNN9;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.os.AsyncTask;

/* JADX INFO: compiled from: InactivityTimer.java */
/* JADX INFO: loaded from: classes2.dex */
public final class o1dg59 {
    private static final long INACTIVITY_DELAY_MS = 300000;
    private static final String TAG;
    private final Activity activity;
    private AsyncTask<Object, Object, Object> inactivityTask;
    private final BroadcastReceiver powerStatusReceiver;
    private boolean registered;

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
            java.lang.String r0 = "DDxo"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59.TAG = r0
            goto Le
        La:
            r0 = 1
            if (r0 == 0) goto La
            goto Le
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$200(vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.cancel()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59.access$200(vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.lang.String access$300() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59.TAG
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59.access$300():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ android.app.Activity access$400(vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.app.Activity r1 = r1.activity
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59.access$400(vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59):android.app.Activity");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public o1dg59(android.app.Activity r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.activity = r2
            vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59$s3pZu8 r2 = new vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59$s3pZu8
            r0 = 0
            r2.<init>(r1, r0)
            r1.powerStatusReceiver = r2
            r2 = 0
            r1.registered = r2
            r1.onActivity()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59.<init>(android.app.Activity):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void onActivity() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            r2.cancel()     // Catch: java.lang.Throwable -> L19
            vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59$yyXeM6 r0 = new vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59$yyXeM6     // Catch: java.lang.Throwable -> L19
            r1 = 0
            r0.<init>(r2, r1)     // Catch: java.lang.Throwable -> L19
            r2.inactivityTask = r0     // Catch: java.lang.Throwable -> L19
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L19
            r0.execute(r1)     // Catch: java.lang.Throwable -> L19
            monitor-exit(r2)
            return
        L19:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L19
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59.onActivity():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void onPause() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            r2.cancel()     // Catch: java.lang.Throwable -> L21
            boolean r0 = r2.registered     // Catch: java.lang.Throwable -> L21
            if (r0 == 0) goto L18
            android.app.Activity r0 = r2.activity     // Catch: java.lang.Throwable -> L21
            android.content.BroadcastReceiver r1 = r2.powerStatusReceiver     // Catch: java.lang.Throwable -> L21
            ucu082.mj6HR6.nrIo57.unregisterReceiver(r0, r1)     // Catch: java.lang.Throwable -> L21
            r0 = 0
            r2.registered = r0     // Catch: java.lang.Throwable -> L21
            goto L1f
        L18:
            java.lang.String r0 = vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59.TAG     // Catch: java.lang.Throwable -> L21
            java.lang.String r1 = "PowerStatusReceiver was never registered?"
            android.util.Log.w(r0, r1)     // Catch: java.lang.Throwable -> L21
        L1f:
            monitor-exit(r2)
            return
        L21:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L21
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59.onPause():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void onResume() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r4)
            boolean r0 = r4.registered     // Catch: java.lang.Throwable -> L28
            if (r0 == 0) goto L12
            java.lang.String r0 = vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59.TAG     // Catch: java.lang.Throwable -> L28
            java.lang.String r1 = "PowerStatusReceiver was already registered?"
            android.util.Log.w(r0, r1)     // Catch: java.lang.Throwable -> L28
            goto L23
        L12:
            android.app.Activity r0 = r4.activity     // Catch: java.lang.Throwable -> L28
            android.content.BroadcastReceiver r1 = r4.powerStatusReceiver     // Catch: java.lang.Throwable -> L28
            android.content.IntentFilter r2 = new android.content.IntentFilter     // Catch: java.lang.Throwable -> L28
            java.lang.String r3 = "android.intent.action.BATTERY_CHANGED"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L28
            ucu082.mj6HR6.nrIo57.registerReceiver(r0, r1, r2)     // Catch: java.lang.Throwable -> L28
            r0 = 1
            r4.registered = r0     // Catch: java.lang.Throwable -> L28
        L23:
            r4.onActivity()     // Catch: java.lang.Throwable -> L28
            monitor-exit(r4)
            return
        L28:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L28
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59.onResume():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private synchronized void cancel() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            android.os.AsyncTask<java.lang.Object, java.lang.Object, java.lang.Object> r0 = r2.inactivityTask     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto L11
            r1 = 1
            r0.cancel(r1)     // Catch: java.lang.Throwable -> L13
            r0 = 0
            r2.inactivityTask = r0     // Catch: java.lang.Throwable -> L13
        L11:
            monitor-exit(r2)
            return
        L13:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L13
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59.cancel():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void shutdown() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.cancel()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59.shutdown():void");
    }

    /* JADX INFO: compiled from: InactivityTimer.java */
    private final class s3pZu8 extends BroadcastReceiver {
        final /* synthetic */ o1dg59 this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private s3pZu8(vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59 r2) {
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59.s3pZu8.<init>(vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ s3pZu8(vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59 r2, vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59.AnonymousClass1 r3) {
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59.s3pZu8.<init>(vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59, vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.content.BroadcastReceiver
        public void onReceive(android.content.Context r2, android.content.Intent r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r2 = "DDxW"
                java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
                java.lang.String r0 = r3.getAction()
                boolean r2 = r2.equals(r0)
                if (r2 == 0) goto L2d
                java.lang.String r2 = "DDxU"
                java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
                r0 = -1
                int r2 = r3.getIntExtra(r2, r0)
                if (r2 > 0) goto L28
                vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59 r2 = r1.this$0
                r2.onActivity()
                goto L2d
            L28:
                vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59 r2 = r1.this$0
                vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59.access$200(r2)
            L2d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59.s3pZu8.onReceive(android.content.Context, android.content.Intent):void");
        }
    }

    /* JADX INFO: compiled from: InactivityTimer.java */
    private final class yyXeM6 extends AsyncTask<Object, Object, Object> {
        final /* synthetic */ o1dg59 this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private yyXeM6(vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59 r2) {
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59.yyXeM6.<init>(vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ yyXeM6(vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59 r2, vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59.AnonymousClass1 r3) {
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59.yyXeM6.<init>(vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59, vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59$1):void");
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
                r0 = 300000(0x493e0, double:1.482197E-318)
                java.lang.Thread.sleep(r0)     // Catch: java.lang.InterruptedException -> L1d
                java.lang.String r3 = vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59.access$300()     // Catch: java.lang.InterruptedException -> L1d
                java.lang.String r0 = "Finishing activity due to inactivity"
                android.util.Log.i(r3, r0)     // Catch: java.lang.InterruptedException -> L1d
                vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59 r3 = r2.this$0     // Catch: java.lang.InterruptedException -> L1d
                android.app.Activity r3 = vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59.access$400(r3)     // Catch: java.lang.InterruptedException -> L1d
                r3.finish()     // Catch: java.lang.InterruptedException -> L1d
            L1d:
                r3 = 0
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.o1dg59.yyXeM6.doInBackground(java.lang.Object[]):java.lang.Object");
        }
    }
}
