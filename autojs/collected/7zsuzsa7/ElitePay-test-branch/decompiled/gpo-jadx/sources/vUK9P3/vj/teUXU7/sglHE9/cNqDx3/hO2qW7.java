package vUK9P3.vj.teUXU7.sglHE9.cNqDx3;

import vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0;
import vUK9P3.vj.teUXU7.uGmoy8.s46nA3;

/* JADX INFO: loaded from: classes2.dex */
public class hO2qW7 {
    private b2soG0 getRewardsTransactionStatusListener;
    private i0BuE0 mContext;

    public interface b2soG0 {
        void getRewardsTransactionStatusSuccessful(s46nA3 s46na3);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public hO2qW7(vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.mContext = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.sglHE9.cNqDx3.hO2qW7.<init>(vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.vj.teUXU7.sglHE9.cNqDx3.hO2qW7.b2soG0 access$000(vUK9P3.vj.teUXU7.sglHE9.cNqDx3.hO2qW7 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.hO2qW7$b2soG0 r1 = r1.getRewardsTransactionStatusListener
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.sglHE9.cNqDx3.hO2qW7.access$000(vUK9P3.vj.teUXU7.sglHE9.cNqDx3.hO2qW7):vUK9P3.vj.teUXU7.sglHE9.cNqDx3.hO2qW7$b2soG0");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void getRewardsTransactionStatus(java.lang.String r3, java.lang.String r4, java.lang.String r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.String r1 = "DnNG"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.put(r1, r3)
            java.lang.String r3 = "DnNZ"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r0.put(r3, r4)
            java.lang.String r3 = "DnNz"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r0.put(r3, r5)
            vUK9P3.vj.teUXU7.sglHE9.w8di73.qvhzJ1 r3 = vUK9P3.vj.teUXU7.qHTYW2.bkxf84.krqCB4()
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r4 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r4 = r4.getToken()
            io.reactivex.Observable r3 = r3.gobeRewardsTransactionStatus(r0, r4)
            vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0 r4 = r2.mContext
            com.trello.rxlifecycle2.LifecycleTransformer r4 = r4.bindToLifecycle()
            io.reactivex.Observable r3 = r3.compose(r4)
            vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0 r4 = r2.mContext
            io.reactivex.ObservableTransformer r4 = vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ngj6R7.ljInl4(r4)
            io.reactivex.Observable r3 = r3.compose(r4)
            io.reactivex.Scheduler r4 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r3 = r3.subscribeOn(r4)
            io.reactivex.Scheduler r4 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r3 = r3.observeOn(r4)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.hO2qW7$1 r4 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.hO2qW7$1
            r4.<init>(r2)
            r3.subscribe(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.sglHE9.cNqDx3.hO2qW7.getRewardsTransactionStatus(java.lang.String, java.lang.String, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setGetRewardsTransactionStatusListener(vUK9P3.vj.teUXU7.sglHE9.cNqDx3.hO2qW7.b2soG0 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.getRewardsTransactionStatusListener = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.sglHE9.cNqDx3.hO2qW7.setGetRewardsTransactionStatusListener(vUK9P3.vj.teUXU7.sglHE9.cNqDx3.hO2qW7$b2soG0):void");
    }
}
