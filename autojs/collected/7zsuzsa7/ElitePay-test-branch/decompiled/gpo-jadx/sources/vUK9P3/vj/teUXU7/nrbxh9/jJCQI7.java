package vUK9P3.vj.teUXU7.nrbxh9;

import java.util.List;
import vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88;
import vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1;
import vUK9P3.vj.teUXU7.uGmoy8.fAHcM0;

/* JADX INFO: loaded from: classes2.dex */
public class jJCQI7 extends zvvOD1<fAHcM0.iClAe9.tLHcX1, mXlE88> {
    private List<fAHcM0.iClAe9.tLHcX1> data;
    private boolean listView;
    private boolean showCuttom;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public jJCQI7(int r2, java.util.List<vUK9P3.vj.teUXU7.uGmoy8.fAHcM0.iClAe9.tLHcX1> r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3)
            r1.data = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.nrbxh9.jJCQI7.<init>(int, java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1
    protected /* bridge */ /* synthetic */ void convert(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88 r2, vUK9P3.vj.teUXU7.uGmoy8.fAHcM0.iClAe9.tLHcX1 r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.uGmoy8.fAHcM0$iClAe9$tLHcX1 r3 = (vUK9P3.vj.teUXU7.uGmoy8.fAHcM0.iClAe9.tLHcX1) r3
            r1.convert2(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.nrbxh9.jJCQI7.convert(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: convert, reason: avoid collision after fix types in other method */
    protected void convert2(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88 r6, vUK9P3.vj.teUXU7.uGmoy8.fAHcM0.iClAe9.tLHcX1 r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r1 = r7.getAmount()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "Dnik"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r2 = 2131297649(0x7f090571, float:1.8213249E38)
            r6.setText(r2, r0)
            r0 = 2131297782(0x7f0905f6, float:1.8213519E38)
            java.lang.String r3 = r7.getLabel()
            r6.setText(r0, r3)
            boolean r0 = r5.showCuttom
            if (r0 == 0) goto L63
            int r0 = r6.getAdapterPosition()
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.fAHcM0$iClAe9$tLHcX1> r3 = r5.data
            int r3 = r3.size()
            int r3 = r3 + (-1)
            r4 = 2131297709(0x7f0905ad, float:1.821337E38)
            if (r0 != r3) goto L5a
            android.view.View r0 = r6.getView(r4)
            r3 = 0
            r0.setVisibility(r3)
            java.lang.String r0 = "Dnig"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r6.setText(r4, r0)
            r6.setText(r2, r1)
            goto L63
        L5a:
            android.view.View r0 = r6.getView(r4)
            r1 = 8
            r0.setVisibility(r1)
        L63:
            boolean r0 = r5.listView
            r1 = 2131165377(0x7f0700c1, float:1.794497E38)
            r2 = 2131165849(0x7f070299, float:1.7945927E38)
            r3 = 2131297327(0x7f09042f, float:1.8212596E38)
            if (r0 == 0) goto L90
            r0 = 2131297715(0x7f0905b3, float:1.8213383E38)
            java.lang.String r4 = r7.getSkuDescription()
            r6.setText(r0, r4)
            boolean r7 = r7.isCheck()
            if (r7 == 0) goto L88
            android.view.View r6 = r6.getView(r3)
            r6.setBackgroundResource(r1)
            goto La5
        L88:
            android.view.View r6 = r6.getView(r3)
            r6.setBackgroundResource(r2)
            goto La5
        L90:
            boolean r7 = r7.isCheck()
            if (r7 == 0) goto L9e
            android.view.View r6 = r6.getView(r3)
            r6.setBackgroundResource(r1)
            goto La5
        L9e:
            android.view.View r6 = r6.getView(r3)
            r6.setBackgroundResource(r2)
        La5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.nrbxh9.jJCQI7.convert2(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88, vUK9P3.vj.teUXU7.uGmoy8.fAHcM0$iClAe9$tLHcX1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void isList(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.listView = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.nrbxh9.jJCQI7.isList(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void isShowCutom(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.showCuttom = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.nrbxh9.jJCQI7.isShowCutom(boolean):void");
    }
}
