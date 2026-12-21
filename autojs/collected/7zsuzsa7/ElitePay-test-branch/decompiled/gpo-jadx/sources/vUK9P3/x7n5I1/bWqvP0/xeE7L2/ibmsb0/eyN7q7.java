package vUK9P3.x7n5I1.bWqvP0.xeE7L2.ibmsb0;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes2.dex */
public abstract class eyN7q7 {

    protected static class jLHtu5 extends Handler {
        private eyN7q7 mProgressHandler;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public jLHtu5(vUK9P3.x7n5I1.bWqvP0.xeE7L2.ibmsb0.eyN7q7 r2, android.os.Looper r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r3)
                r1.mProgressHandler = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.xeE7L2.ibmsb0.eyN7q7.jLHtu5.<init>(vUK9P3.x7n5I1.bWqvP0.xeE7L2.ibmsb0.eyN7q7, android.os.Looper):void");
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
        public void handleMessage(android.os.Message r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.ibmsb0.eyN7q7 r0 = r1.mProgressHandler
                r0.handleMessage(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.xeE7L2.ibmsb0.eyN7q7.jLHtu5.handleMessage(android.os.Message):void");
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
    public eyN7q7() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.xeE7L2.ibmsb0.eyN7q7.<init>():void");
    }

    protected abstract void handleMessage(Message message);

    protected abstract void onProgress(long j, long j2, boolean z);

    protected abstract void sendMessage(wNsdv7 wnsdv7);
}
