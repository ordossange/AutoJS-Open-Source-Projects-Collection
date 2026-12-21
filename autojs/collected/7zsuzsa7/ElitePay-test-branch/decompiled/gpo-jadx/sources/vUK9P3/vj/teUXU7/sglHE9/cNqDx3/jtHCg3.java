package vUK9P3.vj.teUXU7.sglHE9.cNqDx3;

import vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0;
import vUK9P3.vj.teUXU7.uGmoy8.aRgRk3;

/* JADX INFO: loaded from: classes2.dex */
public class jtHCg3 {
    private i0BuE0 mContext;
    private oIIQy2 markCreditPaidListener;

    public interface oIIQy2 {
        void markCreditPaidSuccessful(aRgRk3 argrk3);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public jtHCg3(vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0 r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.sglHE9.cNqDx3.jtHCg3.<init>(vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.vj.teUXU7.sglHE9.cNqDx3.jtHCg3.oIIQy2 access$000(vUK9P3.vj.teUXU7.sglHE9.cNqDx3.jtHCg3 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.jtHCg3$oIIQy2 r1 = r1.markCreditPaidListener
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.sglHE9.cNqDx3.jtHCg3.access$000(vUK9P3.vj.teUXU7.sglHE9.cNqDx3.jtHCg3):vUK9P3.vj.teUXU7.sglHE9.cNqDx3.jtHCg3$oIIQy2");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void markCreditPaid(java.lang.String r3, java.lang.String r4, vUK9P3.vj.teUXU7.uGmoy8.aRgRk3 r5) {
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
            java.lang.String r1 = "DnNn"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.put(r1, r3)
            java.lang.String r3 = "DnND"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r0.put(r3, r4)
            com.google.gson.Gson r3 = new com.google.gson.Gson
            r3.<init>()
            java.lang.String r3 = r3.toJson(r5)
            java.lang.String r4 = "DnN7"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            r0.put(r4, r3)
            vUK9P3.vj.teUXU7.sglHE9.w8di73.qvhzJ1 r3 = vUK9P3.vj.teUXU7.qHTYW2.bkxf84.krqCB4()
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r4 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r4 = r4.getToken()
            io.reactivex.Observable r3 = r3.confirmReceiveMoney(r0, r4)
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
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.jtHCg3$1 r4 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.jtHCg3$1
            r4.<init>(r2)
            r3.subscribe(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.sglHE9.cNqDx3.jtHCg3.markCreditPaid(java.lang.String, java.lang.String, vUK9P3.vj.teUXU7.uGmoy8.aRgRk3):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setMarkCreditPaidListener(vUK9P3.vj.teUXU7.sglHE9.cNqDx3.jtHCg3.oIIQy2 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.markCreditPaidListener = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.sglHE9.cNqDx3.jtHCg3.setMarkCreditPaidListener(vUK9P3.vj.teUXU7.sglHE9.cNqDx3.jtHCg3$oIIQy2):void");
    }
}
