package vUK9P3.x7n5I1.bWqvP0.xeE7L2.ibmsb0;

import vUK9P3.x7n5I1.bWqvP0.xeE7L2.ibmsb0.eyN7q7;

/* JADX INFO: loaded from: classes2.dex */
public abstract class dVOQ88 extends eyN7q7 {
    private static final int DOWNLOAD_PROGRESS = 1;
    protected eyN7q7.jLHtu5 mHandler;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public dVOQ88() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            vUK9P3.x7n5I1.bWqvP0.xeE7L2.ibmsb0.eyN7q7$jLHtu5 r0 = new vUK9P3.x7n5I1.bWqvP0.xeE7L2.ibmsb0.eyN7q7$jLHtu5
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r2, r1)
            r2.mHandler = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.xeE7L2.ibmsb0.dVOQ88.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.x7n5I1.bWqvP0.xeE7L2.ibmsb0.eyN7q7
    protected void handleMessage(android.os.Message r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r7.what
            r1 = 1
            if (r0 == r1) goto Lb
            goto L1f
        Lb:
            java.lang.Object r7 = r7.obj
            vUK9P3.x7n5I1.bWqvP0.xeE7L2.ibmsb0.wNsdv7 r7 = (vUK9P3.x7n5I1.bWqvP0.xeE7L2.ibmsb0.wNsdv7) r7
            long r1 = r7.getBytesRead()
            long r3 = r7.getContentLength()
            boolean r5 = r7.isDone()
            r0 = r6
            r0.onProgress(r1, r3, r5)
        L1f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.xeE7L2.ibmsb0.dVOQ88.handleMessage(android.os.Message):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.x7n5I1.bWqvP0.xeE7L2.ibmsb0.eyN7q7
    protected void sendMessage(vUK9P3.x7n5I1.bWqvP0.xeE7L2.ibmsb0.wNsdv7 r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.x7n5I1.bWqvP0.xeE7L2.ibmsb0.eyN7q7$jLHtu5 r0 = r2.mHandler
            r1 = 1
            android.os.Message r3 = r0.obtainMessage(r1, r3)
            r3.sendToTarget()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.xeE7L2.ibmsb0.dVOQ88.sendMessage(vUK9P3.x7n5I1.bWqvP0.xeE7L2.ibmsb0.wNsdv7):void");
    }
}
