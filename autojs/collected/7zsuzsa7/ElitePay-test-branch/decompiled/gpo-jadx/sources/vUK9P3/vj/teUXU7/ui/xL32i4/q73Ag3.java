package vUK9P3.vj.teUXU7.ui.xL32i4;

import android.os.Handler;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import java.util.List;
import ucu082.bbvhp7.ptVfJ6.yUUEw2;
import ucu082.yVE3a9.jcUT21;
import vUK9P3.cpB543.pWL1t3.goLTf9.sz3kN1;
import vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1;
import vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.xocdz8;
import vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.zmHPS5;
import vUK9P3.vj.teUXU7.nrbxh9.nWhSJ7;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.eS3133;
import vUK9P3.vj.teUXU7.uGmoy8.lZPHH0;
import vUK9P3.vj.teUXU7.yU6WQ2.qhxpq9;

/* JADX INFO: loaded from: classes2.dex */
public class q73Ag3 extends sz3kN1<qhxpq9> implements zvvOD1.h6Xwi8, View.OnClickListener, eS3133.yRXRc4, zmHPS5, xocdz8 {
    private nWhSJ7 adapter;
    private eS3133 getCustomsModel;
    private String keyFrom;
    private List<lZPHH0.gTaAp0> list;
    private Handler mHandler;
    private Runnable mRunnable;
    private int page;
    private boolean search;
    TextWatcher watcher;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public q73Ag3() {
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
            r1.list = r0
            r0 = 1
            r1.page = r0
            r0 = 0
            r1.search = r0
            vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3$1 r0 = new vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3$1
            r0.<init>(r1)
            r1.watcher = r0
            vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3$2 r0 = new vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3$2
            r0.<init>(r1)
            r1.mRunnable = r0
            vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3$3 r0 = new vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3$3
            r0.<init>(r1)
            r1.mHandler = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.lang.Runnable access$000(vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Runnable r1 = r1.mRunnable
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3.access$000(vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3):java.lang.Runnable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ android.os.Handler access$100(vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Handler r1 = r1.mHandler
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3.access$100(vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3):android.os.Handler");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ boolean access$202(vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3 r1, boolean r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.search = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3.access$202(vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3, boolean):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.vj.teUXU7.sglHE9.cNqDx3.eS3133 access$300(vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.eS3133 r1 = r1.getCustomsModel
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3.access$300(vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3):vUK9P3.vj.teUXU7.sglHE9.cNqDx3.eS3133");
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
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.qhxpq9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.qhxpq9) r0
            android.widget.ImageView r0 = r0.back
            r0.setOnClickListener(r2)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.eS3133 r0 = r2.getCustomsModel
            r0.setGetSukiListListener(r2)
            vUK9P3.vj.teUXU7.nrbxh9.nWhSJ7 r0 = r2.adapter
            r0.setOnItemClickListener(r2)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.qhxpq9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.qhxpq9) r0
            android.widget.EditText r0 = r0.etSearch
            android.text.TextWatcher r1 = r2.watcher
            r0.addTextChangedListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.qhxpq9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.qhxpq9) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r0.refreshLayout
            r0.setOnRefreshListener(r2)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.qhxpq9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.qhxpq9) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r0.refreshLayout
            r0.setOnLoadMoreListener(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3.lNRRb5():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void loadData(java.lang.String r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.eS3133 r0 = r3.getCustomsModel
            int r1 = r3.page
            r2 = 15
            r0.getCustoms(r4, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3.loadData(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void ql56Q8() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.qhxpq9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.qhxpq9) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4 r0 = r0.classfooter
            vUK9P3.vj.teUXU7.zQOAa7.zKN8L1.hJccd9(r0)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.eS3133 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.eS3133
            android.content.Context r1 = r4.mContext
            vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0 r1 = (vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0) r1
            r0.<init>(r1)
            r4.getCustomsModel = r0
            vUK9P3.vj.teUXU7.nrbxh9.nWhSJ7 r0 = new vUK9P3.vj.teUXU7.nrbxh9.nWhSJ7
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.lZPHH0$gTaAp0> r1 = r4.list
            android.content.Context r2 = r4.mContext
            r3 = 2131493144(0x7f0c0118, float:1.860976E38)
            r0.<init>(r3, r1, r2)
            r4.adapter = r0
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.qhxpq9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.qhxpq9) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.sukiList
            androidx.recyclerview.widget.LinearLayoutManager r1 = new androidx.recyclerview.widget.LinearLayoutManager
            android.content.Context r2 = r4.mContext
            r1.<init>(r2)
            r0.setLayoutManager(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.qhxpq9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.qhxpq9) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.sukiList
            vUK9P3.vj.teUXU7.nrbxh9.nWhSJ7 r1 = r4.adapter
            r0.setAdapter(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3.ql56Q8():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void rIcqw3(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.ui.xMHqp8.ek7Yb3 r0 = new vUK9P3.vj.teUXU7.ui.xMHqp8.ek7Yb3
            r0.<init>()
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.lZPHH0$gTaAp0> r2 = r3.list
            java.lang.Object r4 = r2.get(r4)
            vUK9P3.vj.teUXU7.uGmoy8.lZPHH0$gTaAp0 r4 = (vUK9P3.vj.teUXU7.uGmoy8.lZPHH0.gTaAp0) r4
            java.util.List r4 = r4.getCmMobiles()
            java.io.Serializable r4 = (java.io.Serializable) r4
            java.lang.String r2 = "DDeYt"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.putSerializable(r2, r4)
            r0.setArguments(r1)
            android.app.FragmentManager r4 = r3.getFragmentManager()
            java.lang.String r1 = "DDeYx"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.show(r4, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3.rIcqw3(int):void");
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
            r0 = 2131492901(0x7f0c0025, float:1.8609267E38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3.getLayoutId():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.eS3133.yRXRc4
    public void getSukiListFail() {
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
            vUK9P3.vj.teUXU7.yU6WQ2.qhxpq9 r1 = (vUK9P3.vj.teUXU7.yU6WQ2.qhxpq9) r1
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r1 = r1.refreshLayout
            vUK9P3.vj.teUXU7.zQOAa7.zKN8L1.yogr05(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3.getSukiListFail():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.eS3133.yRXRc4
    public void getSukiListSuccessful(vUK9P3.vj.teUXU7.uGmoy8.lZPHH0 r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.search
            if (r0 == 0) goto Le
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.lZPHH0$gTaAp0> r0 = r2.list
            r0.clear()
        Le:
            int r0 = r2.page
            r1 = 1
            if (r0 != r1) goto L2b
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.qhxpq9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.qhxpq9) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r0.refreshLayout
            r0.finishRefresh()
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.lZPHH0$gTaAp0> r0 = r2.list
            r0.clear()
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.lZPHH0$gTaAp0> r0 = r2.list
            java.util.List r3 = r3.getRecentCustomer()
            r0.addAll(r3)
            goto L50
        L2b:
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.qhxpq9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.qhxpq9) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r0.refreshLayout
            r0.finishLoadMore()
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.lZPHH0$gTaAp0> r0 = r2.list
            java.util.List r1 = r3.getRecentCustomer()
            r0.addAll(r1)
            java.util.List r3 = r3.getRecentCustomer()
            int r3 = r3.size()
            if (r3 != 0) goto L50
            java.lang.String r3 = "DDeY2"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r2.sF5qg6(r3)
        L50:
            vUK9P3.vj.teUXU7.nrbxh9.nWhSJ7 r3 = r2.adapter
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.lZPHH0$gTaAp0> r0 = r2.list
            r3.setNewData(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3.getSukiListSuccessful(vUK9P3.vj.teUXU7.uGmoy8.lZPHH0):void");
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
    public void onClick(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2.getId()
            r0 = 2131296382(0x7f09007e, float:1.821068E38)
            if (r2 == r0) goto Lf
            goto L12
        Lf:
            r1.finish()
        L12:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3.onClick(android.view.View):void");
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
    protected void onCreate(android.os.Bundle r2) {
        /*
            r1 = this;
            ucu082.bbvhp7.ptVfJ6.yUUEw2.opRe27(r1, r2)
            goto L8
        L4:
            r0 = 1
            if (r0 == 0) goto L4
            goto L8
        L8:
            super.onCreate(r2)
            r2 = 1
            vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.mBLAL5(r2, r1)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r2 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r0 = "DDeYT"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r2 = r2.getString(r0)
            r1.keyFrom = r2
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.eS3133 r2 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.eS3133
            r2.<init>(r1)
            r1.getCustomsModel = r2
            r1.ql56Q8()
            java.lang.String r2 = "DDeYY"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.loadData(r2)
            r1.lNRRb5()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3.onCreate(android.os.Bundle):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3.onDestroy():void");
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
    public void onEvent(vUK9P3.vj.teUXU7.jb6uj2.qZPyP4 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2.getEventType()
            r0 = 10013(0x271d, float:1.4031E-41)
            if (r2 != r0) goto L10
            r1.finish()
        L10:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3.onEvent(vUK9P3.vj.teUXU7.jb6uj2.qZPyP4):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.h6Xwi8
    public void onItemClick(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1 r2, android.view.View r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.rIcqw3(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3.onItemClick(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1, android.view.View, int):void");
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
            r2 = 0
            r1.search = r2
            int r2 = r1.page
            int r2 = r2 + 1
            r1.page = r2
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.qhxpq9 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.qhxpq9) r2
            android.widget.EditText r2 = r2.etSearch
            android.text.Editable r2 = r2.getText()
            java.lang.String r2 = r2.toString()
            r1.loadData(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3.onLoadMore(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22):void");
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
            r2 = 0
            r1.search = r2
            r2 = 1
            r1.page = r2
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.qhxpq9 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.qhxpq9) r2
            android.widget.EditText r2 = r2.etSearch
            android.text.Editable r2 = r2.getText()
            java.lang.String r2 = r2.toString()
            r1.loadData(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3.onRefresh(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3.onStart():void");
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zDBRgU4 = jcUT21.dBRgU4(motionEvent);
        return !zDBRgU4 ? super.onTouchEvent(motionEvent) : zDBRgU4;
    }
}
