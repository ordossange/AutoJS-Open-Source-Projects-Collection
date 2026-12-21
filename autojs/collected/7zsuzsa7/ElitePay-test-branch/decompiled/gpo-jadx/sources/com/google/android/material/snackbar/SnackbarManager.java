package com.google.android.material.snackbar;

import android.os.Handler;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
class SnackbarManager {
    private static final int LONG_DURATION_MS = 2750;
    static final int MSG_TIMEOUT = 0;
    private static final int SHORT_DURATION_MS = 1500;
    private static SnackbarManager snackbarManager;
    private SnackbarRecord currentSnackbar;
    private final Handler handler;
    private final Object lock;
    private SnackbarRecord nextSnackbar;

    interface Callback {
        void dismiss(int i);

        void show();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static com.google.android.material.snackbar.SnackbarManager getInstance() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.snackbar.SnackbarManager r0 = com.google.android.material.snackbar.SnackbarManager.snackbarManager
            if (r0 != 0) goto L10
            com.google.android.material.snackbar.SnackbarManager r0 = new com.google.android.material.snackbar.SnackbarManager
            r0.<init>()
            com.google.android.material.snackbar.SnackbarManager.snackbarManager = r0
        L10:
            com.google.android.material.snackbar.SnackbarManager r0 = com.google.android.material.snackbar.SnackbarManager.snackbarManager
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.snackbar.SnackbarManager.getInstance():com.google.android.material.snackbar.SnackbarManager");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private SnackbarManager() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r3.lock = r0
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            com.google.android.material.snackbar.SnackbarManager$1 r2 = new com.google.android.material.snackbar.SnackbarManager$1
            r2.<init>(r3)
            r0.<init>(r1, r2)
            r3.handler = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.snackbar.SnackbarManager.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void show(int r3, com.google.android.material.snackbar.SnackbarManager.Callback r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r2.lock
            monitor-enter(r0)
            boolean r1 = r2.isCurrentSnackbarLocked(r4)     // Catch: java.lang.Throwable -> L47
            if (r1 == 0) goto L20
            com.google.android.material.snackbar.SnackbarManager$SnackbarRecord r4 = r2.currentSnackbar     // Catch: java.lang.Throwable -> L47
            r4.duration = r3     // Catch: java.lang.Throwable -> L47
            android.os.Handler r3 = r2.handler     // Catch: java.lang.Throwable -> L47
            com.google.android.material.snackbar.SnackbarManager$SnackbarRecord r4 = r2.currentSnackbar     // Catch: java.lang.Throwable -> L47
            r3.removeCallbacksAndMessages(r4)     // Catch: java.lang.Throwable -> L47
            com.google.android.material.snackbar.SnackbarManager$SnackbarRecord r3 = r2.currentSnackbar     // Catch: java.lang.Throwable -> L47
            r2.scheduleTimeoutLocked(r3)     // Catch: java.lang.Throwable -> L47
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L47
            return
        L20:
            boolean r1 = r2.isNextSnackbarLocked(r4)     // Catch: java.lang.Throwable -> L47
            if (r1 == 0) goto L2b
            com.google.android.material.snackbar.SnackbarManager$SnackbarRecord r4 = r2.nextSnackbar     // Catch: java.lang.Throwable -> L47
            r4.duration = r3     // Catch: java.lang.Throwable -> L47
            goto L32
        L2b:
            com.google.android.material.snackbar.SnackbarManager$SnackbarRecord r1 = new com.google.android.material.snackbar.SnackbarManager$SnackbarRecord     // Catch: java.lang.Throwable -> L47
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> L47
            r2.nextSnackbar = r1     // Catch: java.lang.Throwable -> L47
        L32:
            com.google.android.material.snackbar.SnackbarManager$SnackbarRecord r3 = r2.currentSnackbar     // Catch: java.lang.Throwable -> L47
            if (r3 == 0) goto L3f
            r4 = 4
            boolean r3 = r2.cancelSnackbarLocked(r3, r4)     // Catch: java.lang.Throwable -> L47
            if (r3 == 0) goto L3f
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L47
            return
        L3f:
            r3 = 0
            r2.currentSnackbar = r3     // Catch: java.lang.Throwable -> L47
            r2.showNextSnackbarLocked()     // Catch: java.lang.Throwable -> L47
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L47
            return
        L47:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L47
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.snackbar.SnackbarManager.show(int, com.google.android.material.snackbar.SnackbarManager$Callback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void dismiss(com.google.android.material.snackbar.SnackbarManager.Callback r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r2.lock
            monitor-enter(r0)
            boolean r1 = r2.isCurrentSnackbarLocked(r3)     // Catch: java.lang.Throwable -> L21
            if (r1 == 0) goto L14
            com.google.android.material.snackbar.SnackbarManager$SnackbarRecord r3 = r2.currentSnackbar     // Catch: java.lang.Throwable -> L21
            r2.cancelSnackbarLocked(r3, r4)     // Catch: java.lang.Throwable -> L21
            goto L1f
        L14:
            boolean r3 = r2.isNextSnackbarLocked(r3)     // Catch: java.lang.Throwable -> L21
            if (r3 == 0) goto L1f
            com.google.android.material.snackbar.SnackbarManager$SnackbarRecord r3 = r2.nextSnackbar     // Catch: java.lang.Throwable -> L21
            r2.cancelSnackbarLocked(r3, r4)     // Catch: java.lang.Throwable -> L21
        L1f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L21
            return
        L21:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L21
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.snackbar.SnackbarManager.dismiss(com.google.android.material.snackbar.SnackbarManager$Callback, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onDismissed(com.google.android.material.snackbar.SnackbarManager.Callback r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r1.lock
            monitor-enter(r0)
            boolean r2 = r1.isCurrentSnackbarLocked(r2)     // Catch: java.lang.Throwable -> L1a
            if (r2 == 0) goto L18
            r2 = 0
            r1.currentSnackbar = r2     // Catch: java.lang.Throwable -> L1a
            com.google.android.material.snackbar.SnackbarManager$SnackbarRecord r2 = r1.nextSnackbar     // Catch: java.lang.Throwable -> L1a
            if (r2 == 0) goto L18
            r1.showNextSnackbarLocked()     // Catch: java.lang.Throwable -> L1a
        L18:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a
            return
        L1a:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.snackbar.SnackbarManager.onDismissed(com.google.android.material.snackbar.SnackbarManager$Callback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onShown(com.google.android.material.snackbar.SnackbarManager.Callback r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r1.lock
            monitor-enter(r0)
            boolean r2 = r1.isCurrentSnackbarLocked(r2)     // Catch: java.lang.Throwable -> L15
            if (r2 == 0) goto L13
            com.google.android.material.snackbar.SnackbarManager$SnackbarRecord r2 = r1.currentSnackbar     // Catch: java.lang.Throwable -> L15
            r1.scheduleTimeoutLocked(r2)     // Catch: java.lang.Throwable -> L15
        L13:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L15
            return
        L15:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L15
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.snackbar.SnackbarManager.onShown(com.google.android.material.snackbar.SnackbarManager$Callback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void pauseTimeout(com.google.android.material.snackbar.SnackbarManager.Callback r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r2.lock
            monitor-enter(r0)
            boolean r3 = r2.isCurrentSnackbarLocked(r3)     // Catch: java.lang.Throwable -> L22
            if (r3 == 0) goto L20
            com.google.android.material.snackbar.SnackbarManager$SnackbarRecord r3 = r2.currentSnackbar     // Catch: java.lang.Throwable -> L22
            boolean r3 = r3.paused     // Catch: java.lang.Throwable -> L22
            if (r3 != 0) goto L20
            com.google.android.material.snackbar.SnackbarManager$SnackbarRecord r3 = r2.currentSnackbar     // Catch: java.lang.Throwable -> L22
            r1 = 1
            r3.paused = r1     // Catch: java.lang.Throwable -> L22
            android.os.Handler r3 = r2.handler     // Catch: java.lang.Throwable -> L22
            com.google.android.material.snackbar.SnackbarManager$SnackbarRecord r1 = r2.currentSnackbar     // Catch: java.lang.Throwable -> L22
            r3.removeCallbacksAndMessages(r1)     // Catch: java.lang.Throwable -> L22
        L20:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L22
            return
        L22:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L22
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.snackbar.SnackbarManager.pauseTimeout(com.google.android.material.snackbar.SnackbarManager$Callback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void restoreTimeoutIfPaused(com.google.android.material.snackbar.SnackbarManager.Callback r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r2.lock
            monitor-enter(r0)
            boolean r3 = r2.isCurrentSnackbarLocked(r3)     // Catch: java.lang.Throwable -> L20
            if (r3 == 0) goto L1e
            com.google.android.material.snackbar.SnackbarManager$SnackbarRecord r3 = r2.currentSnackbar     // Catch: java.lang.Throwable -> L20
            boolean r3 = r3.paused     // Catch: java.lang.Throwable -> L20
            if (r3 == 0) goto L1e
            com.google.android.material.snackbar.SnackbarManager$SnackbarRecord r3 = r2.currentSnackbar     // Catch: java.lang.Throwable -> L20
            r1 = 0
            r3.paused = r1     // Catch: java.lang.Throwable -> L20
            com.google.android.material.snackbar.SnackbarManager$SnackbarRecord r3 = r2.currentSnackbar     // Catch: java.lang.Throwable -> L20
            r2.scheduleTimeoutLocked(r3)     // Catch: java.lang.Throwable -> L20
        L1e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L20
            return
        L20:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L20
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.snackbar.SnackbarManager.restoreTimeoutIfPaused(com.google.android.material.snackbar.SnackbarManager$Callback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isCurrent(com.google.android.material.snackbar.SnackbarManager.Callback r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r1.lock
            monitor-enter(r0)
            boolean r2 = r1.isCurrentSnackbarLocked(r2)     // Catch: java.lang.Throwable -> Le
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            return r2
        Le:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.snackbar.SnackbarManager.isCurrent(com.google.android.material.snackbar.SnackbarManager$Callback):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isCurrentOrNext(com.google.android.material.snackbar.SnackbarManager.Callback r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r2.lock
            monitor-enter(r0)
            boolean r1 = r2.isCurrentSnackbarLocked(r3)     // Catch: java.lang.Throwable -> L1a
            if (r1 != 0) goto L17
            boolean r3 = r2.isNextSnackbarLocked(r3)     // Catch: java.lang.Throwable -> L1a
            if (r3 == 0) goto L15
            goto L17
        L15:
            r3 = 0
            goto L18
        L17:
            r3 = 1
        L18:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a
            return r3
        L1a:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.snackbar.SnackbarManager.isCurrentOrNext(com.google.android.material.snackbar.SnackbarManager$Callback):boolean");
    }

    private static class SnackbarRecord {
        final WeakReference<Callback> callback;
        int duration;
        boolean paused;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        SnackbarRecord(int r2, com.google.android.material.snackbar.SnackbarManager.Callback r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                r0.<init>(r3)
                r1.callback = r0
                r1.duration = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.snackbar.SnackbarManager.SnackbarRecord.<init>(int, com.google.android.material.snackbar.SnackbarManager$Callback):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        boolean isSnackbar(com.google.android.material.snackbar.SnackbarManager.Callback r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r2 == 0) goto L11
                java.lang.ref.WeakReference<com.google.android.material.snackbar.SnackbarManager$Callback> r0 = r1.callback
                java.lang.Object r0 = r0.get()
                if (r0 != r2) goto L11
                r2 = 1
                goto L12
            L11:
                r2 = 0
            L12:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.snackbar.SnackbarManager.SnackbarRecord.isSnackbar(com.google.android.material.snackbar.SnackbarManager$Callback):boolean");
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
    private void showNextSnackbarLocked() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.snackbar.SnackbarManager$SnackbarRecord r0 = r2.nextSnackbar
            if (r0 == 0) goto L1e
            r2.currentSnackbar = r0
            r1 = 0
            r2.nextSnackbar = r1
            java.lang.ref.WeakReference<com.google.android.material.snackbar.SnackbarManager$Callback> r0 = r0.callback
            java.lang.Object r0 = r0.get()
            com.google.android.material.snackbar.SnackbarManager$Callback r0 = (com.google.android.material.snackbar.SnackbarManager.Callback) r0
            if (r0 == 0) goto L1c
            r0.show()
            goto L1e
        L1c:
            r2.currentSnackbar = r1
        L1e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.snackbar.SnackbarManager.showNextSnackbarLocked():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean cancelSnackbarLocked(com.google.android.material.snackbar.SnackbarManager.SnackbarRecord r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.ref.WeakReference<com.google.android.material.snackbar.SnackbarManager$Callback> r0 = r3.callback
            java.lang.Object r0 = r0.get()
            com.google.android.material.snackbar.SnackbarManager$Callback r0 = (com.google.android.material.snackbar.SnackbarManager.Callback) r0
            if (r0 == 0) goto L19
            android.os.Handler r1 = r2.handler
            r1.removeCallbacksAndMessages(r3)
            r0.dismiss(r4)
            r3 = 1
            return r3
        L19:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.snackbar.SnackbarManager.cancelSnackbarLocked(com.google.android.material.snackbar.SnackbarManager$SnackbarRecord, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean isCurrentSnackbarLocked(com.google.android.material.snackbar.SnackbarManager.Callback r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.snackbar.SnackbarManager$SnackbarRecord r0 = r1.currentSnackbar
            if (r0 == 0) goto L11
            boolean r2 = r0.isSnackbar(r2)
            if (r2 == 0) goto L11
            r2 = 1
            goto L12
        L11:
            r2 = 0
        L12:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.snackbar.SnackbarManager.isCurrentSnackbarLocked(com.google.android.material.snackbar.SnackbarManager$Callback):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean isNextSnackbarLocked(com.google.android.material.snackbar.SnackbarManager.Callback r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.snackbar.SnackbarManager$SnackbarRecord r0 = r1.nextSnackbar
            if (r0 == 0) goto L11
            boolean r2 = r0.isSnackbar(r2)
            if (r2 == 0) goto L11
            r2 = 1
            goto L12
        L11:
            r2 = 0
        L12:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.snackbar.SnackbarManager.isNextSnackbarLocked(com.google.android.material.snackbar.SnackbarManager$Callback):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void scheduleTimeoutLocked(com.google.android.material.snackbar.SnackbarManager.SnackbarRecord r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.duration
            r1 = -2
            if (r0 != r1) goto Lb
            return
        Lb:
            int r0 = r5.duration
            if (r0 <= 0) goto L12
            int r0 = r5.duration
            goto L1c
        L12:
            int r0 = r5.duration
            r1 = -1
            if (r0 != r1) goto L1a
            r0 = 1500(0x5dc, float:2.102E-42)
            goto L1c
        L1a:
            r0 = 2750(0xabe, float:3.854E-42)
        L1c:
            android.os.Handler r1 = r4.handler
            r1.removeCallbacksAndMessages(r5)
            android.os.Handler r1 = r4.handler
            r2 = 0
            android.os.Message r5 = android.os.Message.obtain(r1, r2, r5)
            long r2 = (long) r0
            r1.sendMessageDelayed(r5, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.snackbar.SnackbarManager.scheduleTimeoutLocked(com.google.android.material.snackbar.SnackbarManager$SnackbarRecord):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void handleTimeout(com.google.android.material.snackbar.SnackbarManager.SnackbarRecord r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r2.lock
            monitor-enter(r0)
            com.google.android.material.snackbar.SnackbarManager$SnackbarRecord r1 = r2.currentSnackbar     // Catch: java.lang.Throwable -> L16
            if (r1 == r3) goto L10
            com.google.android.material.snackbar.SnackbarManager$SnackbarRecord r1 = r2.nextSnackbar     // Catch: java.lang.Throwable -> L16
            if (r1 != r3) goto L14
        L10:
            r1 = 2
            r2.cancelSnackbarLocked(r3, r1)     // Catch: java.lang.Throwable -> L16
        L14:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            return
        L16:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.snackbar.SnackbarManager.handleTimeout(com.google.android.material.snackbar.SnackbarManager$SnackbarRecord):void");
    }
}
