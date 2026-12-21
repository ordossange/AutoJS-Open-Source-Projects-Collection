package vUK9P3.vj.teUXU7.nrbxh9;

import vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88;
import vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1;
import vUK9P3.vj.teUXU7.uGmoy8.mA1qS0;

/* JADX INFO: loaded from: classes2.dex */
public class aWTHv1 extends zvvOD1<mA1qS0, mXlE88> {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public aWTHv1(int r2, java.util.List<vUK9P3.vj.teUXU7.uGmoy8.mA1qS0> r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.nrbxh9.aWTHv1.<init>(int, java.util.List):void");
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
    protected /* bridge */ /* synthetic */ void convert(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88 r2, vUK9P3.vj.teUXU7.uGmoy8.mA1qS0 r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.uGmoy8.mA1qS0 r3 = (vUK9P3.vj.teUXU7.uGmoy8.mA1qS0) r3
            r1.convert2(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.nrbxh9.aWTHv1.convert(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88, java.lang.Object):void");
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
    protected void convert2(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88 r6, vUK9P3.vj.teUXU7.uGmoy8.mA1qS0 r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r7.getPhoto()
            java.lang.String r1 = r7.getName()
            android.content.Context r2 = r5.mContext
            r3 = 2131296771(0x7f090203, float:1.8211468E38)
            android.view.View r3 = r6.getView(r3)
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            r4 = 2131165702(0x7f070206, float:1.7945629E38)
            vUK9P3.vj.teUXU7.zQOAa7.u90216.rh9UI1(r2, r0, r3, r4)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L2a
            r0 = 2131297134(0x7f09036e, float:1.8212204E38)
            r6.setText(r0, r1)
        L2a:
            boolean r0 = r7.isConfirmStatus()
            r1 = 0
            r2 = 8
            r3 = 2131296866(0x7f090262, float:1.821166E38)
            if (r0 == 0) goto L3e
            android.view.View r0 = r6.getView(r3)
            r0.setVisibility(r1)
            goto L45
        L3e:
            android.view.View r0 = r6.getView(r3)
            r0.setVisibility(r2)
        L45:
            boolean r7 = r7.isNewRetailer()
            r0 = 2131297785(0x7f0905f9, float:1.8213525E38)
            if (r7 == 0) goto L56
            android.view.View r6 = r6.getView(r0)
            r6.setVisibility(r1)
            goto L5d
        L56:
            android.view.View r6 = r6.getView(r0)
            r6.setVisibility(r2)
        L5d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.nrbxh9.aWTHv1.convert2(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88, vUK9P3.vj.teUXU7.uGmoy8.mA1qS0):void");
    }
}
