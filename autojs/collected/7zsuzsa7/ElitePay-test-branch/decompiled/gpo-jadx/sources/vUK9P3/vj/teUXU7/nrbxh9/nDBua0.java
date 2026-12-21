package vUK9P3.vj.teUXU7.nrbxh9;

import android.content.Context;
import vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88;
import vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1;
import vUK9P3.vj.teUXU7.uGmoy8.zL7w08;

/* JADX INFO: loaded from: classes2.dex */
public class nDBua0 extends zvvOD1<zL7w08.dQup10, mXlE88> {
    rKZhC2 adapter;
    private final Context mContext;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public nDBua0(android.content.Context r2, int r3, java.util.List<vUK9P3.vj.teUXU7.uGmoy8.zL7w08.dQup10> r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r3, r4)
            r1.mContext = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.nrbxh9.nDBua0.<init>(android.content.Context, int, java.util.List):void");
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
    protected /* bridge */ /* synthetic */ void convert(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88 r2, vUK9P3.vj.teUXU7.uGmoy8.zL7w08.dQup10 r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.uGmoy8.zL7w08$dQup10 r3 = (vUK9P3.vj.teUXU7.uGmoy8.zL7w08.dQup10) r3
            r1.convert2(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.nrbxh9.nDBua0.convert(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88, java.lang.Object):void");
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
    protected void convert2(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88 r4, vUK9P3.vj.teUXU7.uGmoy8.zL7w08.dQup10 r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2131297823(0x7f09061f, float:1.8213602E38)
            java.lang.String r1 = r5.getQuestion()
            r4.setText(r0, r1)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            long r1 = r5.getQuestionNumber()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "Dnio"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 2131297787(0x7f0905fb, float:1.8213529E38)
            r4.setText(r1, r0)
            r0 = 2131297652(0x7f090574, float:1.8213255E38)
            java.lang.String r1 = r5.getAnswer()
            r4.setText(r0, r1)
            boolean r5 = r5.isCorrect()
            r0 = 2131296958(0x7f0902be, float:1.8211847E38)
            r1 = 2131296837(0x7f090245, float:1.8211602E38)
            r2 = 2131297752(0x7f0905d8, float:1.8213458E38)
            if (r5 == 0) goto L6d
            android.view.View r5 = r4.getView(r2)
            r2 = 8
            r5.setVisibility(r2)
            android.content.Context r5 = r3.mContext
            android.content.res.Resources r5 = r5.getResources()
            r2 = 2131165493(0x7f070135, float:1.7945205E38)
            android.graphics.drawable.Drawable r5 = r5.getDrawable(r2)
            r4.setImageDrawable(r1, r5)
            r5 = 2131165345(0x7f0700a1, float:1.7944904E38)
            r4.setBackgroundRes(r0, r5)
            goto L8b
        L6d:
            android.view.View r5 = r4.getView(r2)
            r2 = 0
            r5.setVisibility(r2)
            android.content.Context r5 = r3.mContext
            android.content.res.Resources r5 = r5.getResources()
            r2 = 2131165494(0x7f070136, float:1.7945207E38)
            android.graphics.drawable.Drawable r5 = r5.getDrawable(r2)
            r4.setImageDrawable(r1, r5)
            r5 = 2131165348(0x7f0700a4, float:1.794491E38)
            r4.setBackgroundRes(r0, r5)
        L8b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.nrbxh9.nDBua0.convert2(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88, vUK9P3.vj.teUXU7.uGmoy8.zL7w08$dQup10):void");
    }
}
