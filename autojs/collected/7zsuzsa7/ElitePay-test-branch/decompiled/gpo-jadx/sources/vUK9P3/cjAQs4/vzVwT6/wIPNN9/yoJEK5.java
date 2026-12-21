package vUK9P3.cjAQs4.vzVwT6.wIPNN9;

import android.os.Handler;
import vUK9P3.cjAQs4.vzVwT6.h8Q1z0.nOUNL2;
import vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2;

/* JADX INFO: compiled from: CaptureActivityHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class yoJEK5 extends Handler {
    private static final String TAG;
    private final cYIow0 activity;
    private final vQ7bd2 cameraManager;
    private final nOUNL2 decodeThread;
    private jpMvr1 state;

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
            java.lang.String r0 = "DDxn"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5.TAG = r0
            goto Le
        La:
            r0 = 1
            if (r0 == 0) goto La
            goto Le
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5.<clinit>():void");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: CaptureActivityHandler.java */
    private static final class jpMvr1 {
        private static final /* synthetic */ jpMvr1[] $VALUES;
        public static final jpMvr1 DONE;
        public static final jpMvr1 PREVIEW;
        public static final jpMvr1 SUCCESS;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static /* synthetic */ vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5.jpMvr1[] $values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5$jpMvr1 r0 = vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5.jpMvr1.PREVIEW
                vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5$jpMvr1 r1 = vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5.jpMvr1.SUCCESS
                vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5$jpMvr1 r2 = vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5.jpMvr1.DONE
                vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5$jpMvr1[] r0 = new vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5.jpMvr1[]{r0, r1, r2}
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5.jpMvr1.$values():vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5$jpMvr1[]");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private jpMvr1(java.lang.String r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5.jpMvr1.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5.jpMvr1 valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5$jpMvr1> r0 = vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5.jpMvr1.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5$jpMvr1 r1 = (vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5.jpMvr1) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5.jpMvr1.valueOf(java.lang.String):vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5$jpMvr1");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5.jpMvr1[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5$jpMvr1[] r0 = vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5.jpMvr1.$VALUES
                java.lang.Object r0 = r0.clone()
                vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5$jpMvr1[] r0 = (vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5.jpMvr1[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5.jpMvr1.values():vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5$jpMvr1[]");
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
                vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5$jpMvr1 r0 = new vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5$jpMvr1
                java.lang.String r1 = "DDxw"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 0
                r0.<init>(r1, r2)
                vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5.jpMvr1.PREVIEW = r0
                vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5$jpMvr1 r0 = new vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5$jpMvr1
                java.lang.String r1 = "DDx1"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 1
                r0.<init>(r1, r2)
                vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5.jpMvr1.SUCCESS = r0
                vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5$jpMvr1 r0 = new vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5$jpMvr1
                java.lang.String r1 = "DDxR"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 2
                r0.<init>(r1, r2)
                vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5.jpMvr1.DONE = r0
                vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5$jpMvr1[] r0 = $values()
                vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5.jpMvr1.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5.jpMvr1.<clinit>():void");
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
    public yoJEK5(vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0 r4, vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2 r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>()
            r3.activity = r4
            vUK9P3.cjAQs4.vzVwT6.h8Q1z0.nOUNL2 r0 = new vUK9P3.cjAQs4.vzVwT6.h8Q1z0.nOUNL2
            vUK9P3.cjAQs4.vzVwT6.mUdVZ1.dkhtZ8 r1 = new vUK9P3.cjAQs4.vzVwT6.mUdVZ1.dkhtZ8
            vUK9P3.cjAQs4.vzVwT6.mUdVZ1.o1jzw1 r2 = r4.getViewfinderView()
            r1.<init>(r2)
            r0.<init>(r4, r1)
            r3.decodeThread = r0
            r0.start()
            vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5$jpMvr1 r4 = vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5.jpMvr1.SUCCESS
            r3.state = r4
            r3.cameraManager = r5
            r5.startPreview()
            r3.restartPreviewAndDecode()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5.<init>(vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0, vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.os.Handler
    public void handleMessage(android.os.Message r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.what
            r1 = 2
            if (r0 == r1) goto L36
            r1 = 3
            if (r0 == r1) goto L28
            r1 = 6
            if (r0 == r1) goto L24
            r1 = 7
            if (r0 == r1) goto L14
            goto L46
        L14:
            vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0 r0 = r2.activity
            java.lang.Object r3 = r3.obj
            android.content.Intent r3 = (android.content.Intent) r3
            r1 = -1
            r0.setResult(r1, r3)
            vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0 r3 = r2.activity
            r3.finish()
            goto L46
        L24:
            r2.restartPreviewAndDecode()
            goto L46
        L28:
            vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5$jpMvr1 r0 = vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5.jpMvr1.SUCCESS
            r2.state = r0
            vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0 r0 = r2.activity
            java.lang.Object r3 = r3.obj
            com.google.zxing.Result r3 = (com.google.zxing.Result) r3
            r0.handleDecode(r3)
            goto L46
        L36:
            vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5$jpMvr1 r3 = vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5.jpMvr1.PREVIEW
            r2.state = r3
            vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2 r3 = r2.cameraManager
            vUK9P3.cjAQs4.vzVwT6.h8Q1z0.nOUNL2 r0 = r2.decodeThread
            android.os.Handler r0 = r0.getHandler()
            r1 = 1
            r3.requestPreviewFrame(r0, r1)
        L46:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5.handleMessage(android.os.Message):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void quitSynchronously() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5$jpMvr1 r0 = vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5.jpMvr1.DONE
            r3.state = r0
            vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2 r0 = r3.cameraManager
            r0.stopPreview()
            vUK9P3.cjAQs4.vzVwT6.h8Q1z0.nOUNL2 r0 = r3.decodeThread
            android.os.Handler r0 = r0.getHandler()
            r1 = 5
            android.os.Message r0 = android.os.Message.obtain(r0, r1)
            r0.sendToTarget()
            vUK9P3.cjAQs4.vzVwT6.h8Q1z0.nOUNL2 r0 = r3.decodeThread     // Catch: java.lang.InterruptedException -> L23
            r1 = 500(0x1f4, double:2.47E-321)
            r0.join(r1)     // Catch: java.lang.InterruptedException -> L23
        L23:
            r0 = 3
            r3.removeMessages(r0)
            r0 = 2
            r3.removeMessages(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5.quitSynchronously():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void restartPreviewAndDecode() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5$jpMvr1 r0 = r3.state
            vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5$jpMvr1 r1 = vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5.jpMvr1.SUCCESS
            if (r0 != r1) goto L20
            vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5$jpMvr1 r0 = vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5.jpMvr1.PREVIEW
            r3.state = r0
            vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2 r0 = r3.cameraManager
            vUK9P3.cjAQs4.vzVwT6.h8Q1z0.nOUNL2 r1 = r3.decodeThread
            android.os.Handler r1 = r1.getHandler()
            r2 = 1
            r0.requestPreviewFrame(r1, r2)
            vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0 r0 = r3.activity
            r0.drawViewfinder()
        L20:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.wIPNN9.yoJEK5.restartPreviewAndDecode():void");
    }
}
