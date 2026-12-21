package vUK9P3.vj.teUXU7.ui.xL32i4;

import android.view.MotionEvent;
import android.view.View;
import java.util.List;
import ucu082.bbvhp7.ptVfJ6.yUUEw2;
import ucu082.yVE3a9.jcUT21;
import vUK9P3.cpB543.pWL1t3.goLTf9.sz3kN1;
import vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1;
import vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.xocdz8;
import vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.zmHPS5;
import vUK9P3.vj.teUXU7.nrbxh9.wihVg1;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.cUIvI6;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vrLyy6;
import vUK9P3.vj.teUXU7.uGmoy8.aRgRk3;
import vUK9P3.vj.teUXU7.yU6WQ2.jXkxp0;

/* JADX INFO: loaded from: classes2.dex */
public class jPRoP0 extends sz3kN1<jXkxp0> implements View.OnClickListener, zvvOD1.uIWmX7, cUIvI6.bilrF9, zmHPS5, xocdz8, vrLyy6.o4DxM2 {
    private List<aRgRk3> activeLoanList;
    private wihVg1 adapter;
    private String from;
    private cUIvI6 getLoanListModel;
    private int page;
    private int pos;
    private boolean refreshFlag;
    private vrLyy6 remindLoanModel;
    private String retailerId;
    private String type;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public jPRoP0() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.activeLoanList = r0
            r0 = 1
            r1.page = r0
            java.lang.String r0 = "DDeYG"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r1.type = r0
            r1.retailerId = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.jPRoP0.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void iT5Or9() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.refreshFlag
            if (r0 == 0) goto L15
            org.greenrobot.eventbus.EventBus r0 = org.greenrobot.eventbus.EventBus.getDefault()
            vUK9P3.vj.teUXU7.jb6uj2.pKsVv8 r1 = new vUK9P3.vj.teUXU7.jb6uj2.pKsVv8
            r1.<init>()
            r0.post(r1)
        L15:
            r2.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.jPRoP0.iT5Or9():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void lNRRb5() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.jXkxp0 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.jXkxp0) r0
            android.widget.ImageView r0 = r0.back
            r0.setOnClickListener(r1)
            vUK9P3.vj.teUXU7.nrbxh9.wihVg1 r0 = r1.adapter
            r0.setOnItemChildClickListener(r1)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.cUIvI6 r0 = r1.getLoanListModel
            r0.setGetLoanListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.jXkxp0 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.jXkxp0) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r0.refreshLayout
            r0.setOnRefreshListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.jXkxp0 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.jXkxp0) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r0.refreshLayout
            r0.setOnLoadMoreListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.jXkxp0 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.jXkxp0) r0
            android.widget.LinearLayout r0 = r0.llFilter
            r0.setOnClickListener(r1)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vrLyy6 r0 = r1.remindLoanModel
            r0.setRemindLoanListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.jPRoP0.lNRRb5():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void loadData() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.cUIvI6 r0 = r4.getLoanListModel
            int r1 = r4.page
            java.lang.String r2 = r4.type
            java.lang.String r3 = r4.retailerId
            r0.getLoanList(r1, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.jPRoP0.loadData():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void mmhd20() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.jXkxp0 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.jXkxp0) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4 r0 = r0.classfooter
            vUK9P3.vj.teUXU7.zQOAa7.zKN8L1.hJccd9(r0)
            java.lang.String r0 = "DDeYZ"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r5.from
            boolean r0 = r0.equals(r1)
            r1 = 0
            r2 = 2131493127(0x7f0c0107, float:1.8609725E38)
            if (r0 == 0) goto L2b
            vUK9P3.vj.teUXU7.nrbxh9.wihVg1 r0 = new vUK9P3.vj.teUXU7.nrbxh9.wihVg1
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.aRgRk3> r3 = r5.activeLoanList
            r4 = 1
            r0.<init>(r2, r3, r4)
            r5.adapter = r0
            goto L34
        L2b:
            vUK9P3.vj.teUXU7.nrbxh9.wihVg1 r0 = new vUK9P3.vj.teUXU7.nrbxh9.wihVg1
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.aRgRk3> r3 = r5.activeLoanList
            r0.<init>(r2, r3, r1)
            r5.adapter = r0
        L34:
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.jXkxp0 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.jXkxp0) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.recyclerview
            androidx.recyclerview.widget.RecyclerView$ItemAnimator r0 = r0.getItemAnimator()
            androidx.recyclerview.widget.DefaultItemAnimator r0 = (androidx.recyclerview.widget.DefaultItemAnimator) r0
            r0.setSupportsChangeAnimations(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.jXkxp0 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.jXkxp0) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.recyclerview
            androidx.recyclerview.widget.LinearLayoutManager r1 = new androidx.recyclerview.widget.LinearLayoutManager
            r1.<init>(r5)
            r0.setLayoutManager(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.jXkxp0 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.jXkxp0) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.recyclerview
            vUK9P3.vj.teUXU7.nrbxh9.wihVg1 r1 = r5.adapter
            r0.setAdapter(r1)
            vUK9P3.vj.teUXU7.nrbxh9.wihVg1 r0 = r5.adapter
            android.content.Context r1 = r5.mContext
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r1)
            r2 = 2131493170(0x7f0c0132, float:1.8609813E38)
            r3 = 0
            android.view.View r1 = r1.inflate(r2, r3)
            r0.setEmptyView(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.jPRoP0.mmhd20():void");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zWJ8xt1 = jcUT21.wJ8xt1(motionEvent);
        return !zWJ8xt1 ? super.dispatchTouchEvent(motionEvent) : zWJ8xt1;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.cpB543.pWL1t3.goLTf9.sz3kN1
    protected int getLayoutId() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2131492900(0x7f0c0024, float:1.8609265E38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.jPRoP0.getLayoutId():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.cUIvI6.bilrF9
    public void getLoanFail() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.page
            T extends androidx.databinding.ViewDataBinding r1 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.jXkxp0 r1 = (vUK9P3.vj.teUXU7.yU6WQ2.jXkxp0) r1
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r1 = r1.refreshLayout
            vUK9P3.vj.teUXU7.zQOAa7.zKN8L1.yogr05(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.jPRoP0.getLoanFail():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.cUIvI6.bilrF9
    public void getLoanSuccrss(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.aRgRk3> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.page
            r1 = 1
            if (r0 != r1) goto L1e
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.jXkxp0 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.jXkxp0) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r0.refreshLayout
            r0.finishRefresh()
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.aRgRk3> r0 = r2.activeLoanList
            r0.clear()
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.aRgRk3> r0 = r2.activeLoanList
            r0.addAll(r3)
            goto L3c
        L1e:
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.jXkxp0 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.jXkxp0) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r0.refreshLayout
            r0.finishLoadMore()
            int r0 = r3.size()
            if (r0 != 0) goto L37
            java.lang.String r3 = "DDeYz"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r2.sF5qg6(r3)
            goto L3c
        L37:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.aRgRk3> r0 = r2.activeLoanList
            r0.addAll(r3)
        L3c:
            vUK9P3.vj.teUXU7.nrbxh9.wihVg1 r3 = r2.adapter
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.aRgRk3> r0 = r2.activeLoanList
            r3.setNewData(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.jPRoP0.getLoanSuccrss(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onBackPressed()
            r1.iT5Or9()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.jPRoP0.onBackPressed():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View.OnClickListener
    public void onClick(android.view.View r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r3 = r3.getId()
            r0 = 2131296382(0x7f09007e, float:1.821068E38)
            if (r3 == r0) goto L27
            r0 = 2131296988(0x7f0902dc, float:1.8211908E38)
            if (r3 == r0) goto L14
            goto L2a
        L14:
            vUK9P3.vj.teUXU7.ui.xMHqp8.r5O6K5 r3 = new vUK9P3.vj.teUXU7.ui.xMHqp8.r5O6K5
            r3.<init>()
            android.app.FragmentManager r0 = r2.getFragmentManager()
            java.lang.String r1 = "DDeYh"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r3.show(r0, r1)
            goto L2a
        L27:
            r2.iT5Or9()
        L2a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.jPRoP0.onClick(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.cpB543.pWL1t3.goLTf9.sz3kN1, vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(android.os.Bundle r3) {
        /*
            r2 = this;
            ucu082.bbvhp7.ptVfJ6.yUUEw2.opRe27(r2, r3)
            goto L8
        L4:
            r0 = 1
            if (r0 == 0) goto L4
            goto L8
        L8:
            android.content.Intent r0 = r2.getIntent()
            java.lang.String r1 = "DDeYp"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r0 = r0.getStringExtra(r1)
            r2.from = r0
            super.onCreate(r3)
            java.lang.String r3 = "DDeYy"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            java.lang.String r0 = r2.from
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L39
            T extends androidx.databinding.ViewDataBinding r3 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.jXkxp0 r3 = (vUK9P3.vj.teUXU7.yU6WQ2.jXkxp0) r3
            android.widget.TextView r3 = r3.title
            java.lang.String r0 = "DDeYl"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r3.setText(r0)
            goto L58
        L39:
            T extends androidx.databinding.ViewDataBinding r3 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.jXkxp0 r3 = (vUK9P3.vj.teUXU7.yU6WQ2.jXkxp0) r3
            android.widget.TextView r3 = r3.title
            java.lang.String r0 = "DDeYq"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r3.setText(r0)
            android.content.Intent r3 = r2.getIntent()
            java.lang.String r0 = "DDeYV"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r3 = r3.getStringExtra(r0)
            r2.retailerId = r3
        L58:
            r3 = 1
            vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.mBLAL5(r3, r2)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.cUIvI6 r3 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.cUIvI6
            r3.<init>(r2)
            r2.getLoanListModel = r3
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vrLyy6 r3 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vrLyy6
            r3.<init>(r2)
            r2.remindLoanModel = r3
            r2.loadData()
            r2.mmhd20()
            r2.lNRRb5()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.jPRoP0.onCreate(android.os.Bundle):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        /*
            r1 = this;
            ucu082.bbvhp7.ptVfJ6.yUUEw2.bOR6l3(r1)
            goto L8
        L4:
            r0 = 1
            if (r0 == 0) goto L4
            goto L8
        L8:
            super.onDestroy()
            org.greenrobot.eventbus.EventBus r0 = org.greenrobot.eventbus.EventBus.getDefault()
            boolean r0 = r0.isRegistered(r1)
            if (r0 == 0) goto L1c
            org.greenrobot.eventbus.EventBus r0 = org.greenrobot.eventbus.EventBus.getDefault()
            r0.unregister(r1)
        L1c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.jPRoP0.onDestroy():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @org.greenrobot.eventbus.Subscribe
    public void onEvent(vUK9P3.vj.teUXU7.jb6uj2.qZPyP4 r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.getEventType()
            r1 = 10015(0x271f, float:1.4034E-41)
            r2 = 1
            if (r0 != r1) goto L29
            r3.page = r2
            vUK9P3.vj.teUXU7.jb6uj2.ao26E2 r4 = (vUK9P3.vj.teUXU7.jb6uj2.ao26E2) r4
            java.lang.String r4 = r4.getType()
            r3.type = r4
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.aRgRk3> r4 = r3.activeLoanList
            r4.clear()
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.cUIvI6 r4 = r3.getLoanListModel
            int r0 = r3.page
            java.lang.String r1 = r3.type
            java.lang.String r2 = r3.retailerId
            r4.getLoanList(r0, r1, r2)
            goto L47
        L29:
            int r0 = r4.getEventType()
            r1 = 10024(0x2728, float:1.4047E-41)
            if (r0 != r1) goto L47
            r3.refreshFlag = r2
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.aRgRk3> r0 = r3.activeLoanList
            int r1 = r3.pos
            vUK9P3.vj.teUXU7.jb6uj2.hsGEs9 r4 = (vUK9P3.vj.teUXU7.jb6uj2.hsGEs9) r4
            vUK9P3.vj.teUXU7.uGmoy8.aRgRk3 r4 = r4.getActiveLoan()
            r0.set(r1, r4)
            vUK9P3.vj.teUXU7.nrbxh9.wihVg1 r4 = r3.adapter
            int r0 = r3.pos
            r4.notifyItemChanged(r0)
        L47:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.jPRoP0.onEvent(vUK9P3.vj.teUXU7.jb6uj2.qZPyP4):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.uIWmX7
    public void onItemChildClick(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1 r4, android.view.View r5, int r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.pos = r6
            int r4 = r5.getId()
            r0 = 2131297066(0x7f09032a, float:1.8212066E38)
            if (r4 != r0) goto L2e
            android.content.Intent r4 = new android.content.Intent
            android.content.Context r5 = r3.mContext
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.tmT3u2> r0 = vUK9P3.vj.teUXU7.ui.xL32i4.tmT3u2.class
            r4.<init>(r5, r0)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.aRgRk3> r5 = r3.activeLoanList
            java.lang.Object r5 = r5.get(r6)
            java.io.Serializable r5 = (java.io.Serializable) r5
            java.lang.String r6 = "DDeYv"
            java.lang.String r6 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r6)
            r4.putExtra(r6, r5)
            r3.startActivity(r4)
            goto L88
        L2e:
            int r4 = r5.getId()
            r5 = 2131297298(0x7f090412, float:1.8212537E38)
            if (r4 != r5) goto L88
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vrLyy6 r4 = r3.remindLoanModel
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.aRgRk3> r0 = r3.activeLoanList
            java.lang.Object r0 = r0.get(r6)
            vUK9P3.vj.teUXU7.uGmoy8.aRgRk3 r0 = (vUK9P3.vj.teUXU7.uGmoy8.aRgRk3) r0
            double r0 = r0.getMoney()
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r0 = "DDeYM"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r5 = r5.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.aRgRk3> r2 = r3.activeLoanList
            java.lang.Object r2 = r2.get(r6)
            vUK9P3.vj.teUXU7.uGmoy8.aRgRk3 r2 = (vUK9P3.vj.teUXU7.uGmoy8.aRgRk3) r2
            int r2 = r2.getRetailerId()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r0 = r0.toString()
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.aRgRk3> r1 = r3.activeLoanList
            java.lang.Object r6 = r1.get(r6)
            vUK9P3.vj.teUXU7.uGmoy8.aRgRk3 r6 = (vUK9P3.vj.teUXU7.uGmoy8.aRgRk3) r6
            java.lang.String r6 = r6.getPastdueDate()
            r4.remindLoan(r5, r0, r6)
        L88:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.jPRoP0.onItemChildClick(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1, android.view.View, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.xocdz8
    public void onLoadMore(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r1.page
            int r2 = r2 + 1
            r1.page = r2
            r1.loadData()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.jPRoP0.onLoadMore(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22):void");
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        yUUEw2.sOWpc8(this);
        super.onPause();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.zmHPS5
    public void onRefresh(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 1
            r1.page = r2
            r1.loadData()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.jPRoP0.onRefresh(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22):void");
    }

    @Override // vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        yUUEw2.cCriL3(this);
        super.onResume();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onStart()
            org.greenrobot.eventbus.EventBus r0 = org.greenrobot.eventbus.EventBus.getDefault()
            boolean r0 = r0.isRegistered(r1)
            if (r0 != 0) goto L19
            org.greenrobot.eventbus.EventBus r0 = org.greenrobot.eventbus.EventBus.getDefault()
            r0.register(r1)
        L19:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.jPRoP0.onStart():void");
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zDBRgU4 = jcUT21.dBRgU4(motionEvent);
        return !zDBRgU4 ? super.onTouchEvent(motionEvent) : zDBRgU4;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vrLyy6.o4DxM2
    public void remindLoanSuccrss() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DDeYk"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r1.sF5qg6(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.jPRoP0.remindLoanSuccrss():void");
    }
}
