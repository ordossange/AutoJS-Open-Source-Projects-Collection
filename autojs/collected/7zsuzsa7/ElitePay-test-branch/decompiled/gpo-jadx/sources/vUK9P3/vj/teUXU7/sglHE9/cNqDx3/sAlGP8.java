package vUK9P3.vj.teUXU7.sglHE9.cNqDx3;

import vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0;
import vUK9P3.vj.teUXU7.uGmoy8.nlhdR9;

/* JADX INFO: loaded from: classes2.dex */
public class sAlGP8 {
    private d2AHl5 getRemitFeeAndTotalListener;
    private i0BuE0 mContext;

    public interface d2AHl5 {
        void getRemitFeeAndTotalSuccessful(nlhdR9 nlhdr9);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public sAlGP8(vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0 r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sAlGP8.<init>(vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sAlGP8.d2AHl5 access$000(vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sAlGP8 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sAlGP8$d2AHl5 r1 = r1.getRemitFeeAndTotalListener
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sAlGP8.access$000(vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sAlGP8):vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sAlGP8$d2AHl5");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void getRemitFeeAndTotal(java.lang.String r3) {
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
            java.lang.String r1 = "DnNn8"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.put(r1, r3)
            vUK9P3.vj.teUXU7.sglHE9.w8di73.qvhzJ1 r3 = vUK9P3.vj.teUXU7.qHTYW2.bkxf84.krqCB4()
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r1 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r1 = r1.getToken()
            io.reactivex.Observable r3 = r3.getRemitFee(r0, r1)
            vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0 r0 = r2.mContext
            com.trello.rxlifecycle2.LifecycleTransformer r0 = r0.bindToLifecycle()
            io.reactivex.Observable r3 = r3.compose(r0)
            vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0 r0 = r2.mContext
            io.reactivex.ObservableTransformer r0 = vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ngj6R7.ljInl4(r0)
            io.reactivex.Observable r3 = r3.compose(r0)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r3 = r3.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r3 = r3.observeOn(r0)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sAlGP8$1 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sAlGP8$1
            r0.<init>(r2)
            r3.subscribe(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sAlGP8.getRemitFeeAndTotal(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setGetRemitFeeAndTotalListener(vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sAlGP8.d2AHl5 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.getRemitFeeAndTotalListener = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sAlGP8.setGetRemitFeeAndTotalListener(vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sAlGP8$d2AHl5):void");
    }
}
