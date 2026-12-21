package vUK9P3.vj.teUXU7.sglHE9.cNqDx3;

import java.util.List;
import vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0;
import vUK9P3.vj.teUXU7.uGmoy8.xL0qw7;

/* JADX INFO: loaded from: classes2.dex */
public class oqMjk4 {
    private i0BuE0 mContext;
    private vTBrI3 proDuctsListener;

    public interface vTBrI3 {
        void proDuctsFail();

        void proDuctsSuccrss(List<xL0qw7> list);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public oqMjk4(vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0 r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.sglHE9.cNqDx3.oqMjk4.<init>(vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.vj.teUXU7.sglHE9.cNqDx3.oqMjk4.vTBrI3 access$000(vUK9P3.vj.teUXU7.sglHE9.cNqDx3.oqMjk4 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.oqMjk4$vTBrI3 r1 = r1.proDuctsListener
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.sglHE9.cNqDx3.oqMjk4.access$000(vUK9P3.vj.teUXU7.sglHE9.cNqDx3.oqMjk4):vUK9P3.vj.teUXU7.sglHE9.cNqDx3.oqMjk4$vTBrI3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void proDucts(int r3, java.lang.String r4) {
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
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r3 = r1.append(r3)
            java.lang.String r1 = "DnNmd"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.StringBuilder r3 = r3.append(r1)
            java.lang.String r3 = r3.toString()
            java.lang.String r1 = "DnNma"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.put(r1, r3)
            java.lang.String r3 = "DnNmS"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r0.put(r3, r4)
            vUK9P3.vj.teUXU7.sglHE9.w8di73.qvhzJ1 r3 = vUK9P3.vj.teUXU7.qHTYW2.bkxf84.krqCB4()
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r4 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r4 = r4.getToken()
            io.reactivex.Observable r3 = r3.products(r0, r4)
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
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.oqMjk4$2 r4 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.oqMjk4$2
            r4.<init>(r2)
            r3.subscribe(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.sglHE9.cNqDx3.oqMjk4.proDucts(int, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void proDucts(int r4, java.lang.String r5, int r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r1 = "DnNmu"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.String r4 = r4.toString()
            java.lang.String r2 = "DnNmc"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0.put(r2, r4)
            java.lang.String r4 = "DnNmO"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            r0.put(r4, r5)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.StringBuilder r4 = r4.append(r6)
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "DnNmo"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            r0.put(r5, r4)
            java.lang.String r4 = "DnNmi"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            java.lang.String r5 = "DnNmC"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            r0.put(r4, r5)
            vUK9P3.vj.teUXU7.sglHE9.w8di73.qvhzJ1 r4 = vUK9P3.vj.teUXU7.qHTYW2.bkxf84.krqCB4()
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r5 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r5 = r5.getToken()
            io.reactivex.Observable r4 = r4.products(r0, r5)
            vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0 r5 = r3.mContext
            com.trello.rxlifecycle2.LifecycleTransformer r5 = r5.bindToLifecycle()
            io.reactivex.Observable r4 = r4.compose(r5)
            vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0 r5 = r3.mContext
            io.reactivex.ObservableTransformer r5 = vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ngj6R7.ljInl4(r5)
            io.reactivex.Observable r4 = r4.compose(r5)
            io.reactivex.Scheduler r5 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r4 = r4.subscribeOn(r5)
            io.reactivex.Scheduler r5 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r4 = r4.observeOn(r5)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.oqMjk4$1 r5 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.oqMjk4$1
            r5.<init>(r3)
            r4.subscribe(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.sglHE9.cNqDx3.oqMjk4.proDucts(int, java.lang.String, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setProDuctsListener(vUK9P3.vj.teUXU7.sglHE9.cNqDx3.oqMjk4.vTBrI3 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.proDuctsListener = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.sglHE9.cNqDx3.oqMjk4.setProDuctsListener(vUK9P3.vj.teUXU7.sglHE9.cNqDx3.oqMjk4$vTBrI3):void");
    }
}
