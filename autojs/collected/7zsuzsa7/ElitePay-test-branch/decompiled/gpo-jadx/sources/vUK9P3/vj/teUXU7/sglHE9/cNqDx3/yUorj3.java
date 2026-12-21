package vUK9P3.vj.teUXU7.sglHE9.cNqDx3;

import vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0;
import vUK9P3.vj.teUXU7.uGmoy8.guE4m2;

/* JADX INFO: loaded from: classes2.dex */
public class yUorj3 {
    private i0BuE0 mContext;
    private dHfZI2 renewResubmitApplicationListener;

    public interface dHfZI2 {
        void getRenewApplicationResponse(guE4m2 gue4m2);

        void getResubmitApplicationResponse(guE4m2 gue4m2);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public yUorj3(vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0 r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.sglHE9.cNqDx3.yUorj3.<init>(vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.vj.teUXU7.sglHE9.cNqDx3.yUorj3.dHfZI2 access$000(vUK9P3.vj.teUXU7.sglHE9.cNqDx3.yUorj3 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.yUorj3$dHfZI2 r1 = r1.renewResubmitApplicationListener
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.sglHE9.cNqDx3.yUorj3.access$000(vUK9P3.vj.teUXU7.sglHE9.cNqDx3.yUorj3):vUK9P3.vj.teUXU7.sglHE9.cNqDx3.yUorj3$dHfZI2");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void renewApplication(java.util.Map<java.lang.String, java.lang.Object> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.w8di73.qvhzJ1 r0 = vUK9P3.vj.teUXU7.qHTYW2.bkxf84.krqCB4()
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r1 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r1 = r1.getToken()
            io.reactivex.Observable r3 = r0.renewApplication(r3, r1)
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
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.yUorj3$1 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.yUorj3$1
            r0.<init>(r2)
            r3.subscribe(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.sglHE9.cNqDx3.yUorj3.renewApplication(java.util.Map):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void resubmitApplication(java.util.Map<java.lang.String, java.lang.Object> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.w8di73.qvhzJ1 r0 = vUK9P3.vj.teUXU7.qHTYW2.bkxf84.krqCB4()
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r1 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r1 = r1.getToken()
            io.reactivex.Observable r3 = r0.resubmitApplication(r3, r1)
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
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.yUorj3$2 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.yUorj3$2
            r0.<init>(r2)
            r3.subscribe(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.sglHE9.cNqDx3.yUorj3.resubmitApplication(java.util.Map):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setRenewResubmitApplicationListener(vUK9P3.vj.teUXU7.sglHE9.cNqDx3.yUorj3.dHfZI2 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.renewResubmitApplicationListener = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.sglHE9.cNqDx3.yUorj3.setRenewResubmitApplicationListener(vUK9P3.vj.teUXU7.sglHE9.cNqDx3.yUorj3$dHfZI2):void");
    }
}
