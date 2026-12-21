package vUK9P3.vj.teUXU7.ui.xL32i4;

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import java.util.List;
import ucu082.bbvhp7.ptVfJ6.yUUEw2;
import ucu082.yVE3a9.jcUT21;
import vUK9P3.cpB543.pWL1t3.goLTf9.sz3kN1;
import vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1;
import vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.xocdz8;
import vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.zmHPS5;
import vUK9P3.vj.teUXU7.nrbxh9.rKPhL0;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vLlsO0;
import vUK9P3.vj.teUXU7.uGmoy8.l4ecI2;
import vUK9P3.vj.teUXU7.yU6WQ2.nRDye4;

/* JADX INFO: loaded from: classes2.dex */
public class co4T04 extends sz3kN1<nRDye4> implements View.OnClickListener, zmHPS5, xocdz8, zvvOD1.h6Xwi8, vLlsO0.vKoii8 {
    rKPhL0 adapter;
    boolean clickedBack;
    long difference;
    boolean doubleBackToExitPressedOnce;
    GridLayoutManager lm;
    private vLlsO0 micrositeModel;
    boolean onGoingSync;
    private int page;
    List<l4ecI2> partnerList;
    long startTime;
    int totalSuccess;
    int totalSync;
    List<l4ecI2> visibleItems;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public co4T04() {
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
            r1.partnerList = r0
            r0 = 1
            r1.page = r0
            r0 = 0
            r1.doubleBackToExitPressedOnce = r0
            r1.onGoingSync = r0
            r1.clickedBack = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.co4T04.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void dzBDh8() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.nRDye4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.nRDye4) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4 r0 = r0.classfooter
            vUK9P3.vj.teUXU7.zQOAa7.zKN8L1.hJccd9(r0)
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.nRDye4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.nRDye4) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r0.refreshLayout
            r1 = 1
            r0.setEnableLoadMore(r1)
            vUK9P3.vj.teUXU7.nrbxh9.rKPhL0 r0 = new vUK9P3.vj.teUXU7.nrbxh9.rKPhL0
            android.content.Context r1 = r4.mContext
            r2 = 2131493147(0x7f0c011b, float:1.8609766E38)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.l4ecI2> r3 = r4.partnerList
            r0.<init>(r1, r2, r3)
            r4.adapter = r0
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.nRDye4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.nRDye4) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.recyclerview
            androidx.recyclerview.widget.GridLayoutManager r1 = new androidx.recyclerview.widget.GridLayoutManager
            r2 = 2
            r1.<init>(r4, r2)
            r0.setLayoutManager(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.nRDye4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.nRDye4) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.recyclerview
            vUK9P3.vj.teUXU7.nrbxh9.rKPhL0 r1 = r4.adapter
            r0.setAdapter(r1)
            vUK9P3.vj.teUXU7.nrbxh9.rKPhL0 r0 = r4.adapter
            android.content.Context r1 = r4.mContext
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r1)
            r2 = 2131493172(0x7f0c0134, float:1.8609817E38)
            r3 = 0
            android.view.View r1 = r1.inflate(r2, r3)
            r0.setEmptyView(r1)
            vUK9P3.vj.teUXU7.nrbxh9.rKPhL0 r0 = r4.adapter
            r0.setOnItemClickListener(r4)
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.nRDye4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.nRDye4) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.recyclerview
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r0.getLayoutManager()
            androidx.recyclerview.widget.GridLayoutManager r0 = (androidx.recyclerview.widget.GridLayoutManager) r0
            r4.lm = r0
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.nRDye4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.nRDye4) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.recyclerview
            vUK9P3.vj.teUXU7.ui.xL32i4.co4T04$1 r1 = new vUK9P3.vj.teUXU7.ui.xL32i4.co4T04$1
            r1.<init>(r4)
            r0.addOnScrollListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.co4T04.dzBDh8():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void initModel() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vLlsO0 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vLlsO0
            android.content.Context r1 = r2.mContext
            vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0 r1 = (vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0) r1
            r0.<init>(r1)
            r2.micrositeModel = r0
            int r1 = r2.page
            r0.getPartnerList(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.co4T04.initModel():void");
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
            vUK9P3.vj.teUXU7.yU6WQ2.nRDye4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.nRDye4) r0
            android.widget.ImageView r0 = r0.back
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.nRDye4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.nRDye4) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r0.refreshLayout
            r0.setOnRefreshListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.nRDye4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.nRDye4) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r0.refreshLayout
            r0.setOnLoadMoreListener(r1)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vLlsO0 r0 = r1.micrositeModel
            r0.setGetMicrositeListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.co4T04.lNRRb5():void");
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
            r0 = 2131492998(0x7f0c0086, float:1.8609464E38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.co4T04.getLayoutId():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vLlsO0.vKoii8
    public void getPartnerListResponse(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.l4ecI2> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L56
            int r0 = r2.page
            r1 = 1
            if (r0 != r1) goto L29
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.nRDye4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.nRDye4) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r0.refreshLayout
            r0.finishRefresh()
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.nRDye4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.nRDye4) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r0.refreshLayout
            r0.finishLoadMore()
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.l4ecI2> r0 = r2.partnerList
            r0.clear()
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.l4ecI2> r0 = r2.partnerList
            r0.addAll(r3)
            goto L4f
        L29:
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.nRDye4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.nRDye4) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r0.refreshLayout
            r0.finishLoadMore()
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.nRDye4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.nRDye4) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r0.refreshLayout
            r0.finishRefresh()
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.l4ecI2> r0 = r2.partnerList
            r0.addAll(r3)
            int r3 = r3.size()
            if (r3 != 0) goto L4f
            java.lang.String r3 = "DDe9q"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r2.sF5qg6(r3)
        L4f:
            vUK9P3.vj.teUXU7.nrbxh9.rKPhL0 r3 = r2.adapter
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.l4ecI2> r0 = r2.partnerList
            r3.setNewData(r0)
        L56:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.co4T04.getPartnerListResponse(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void logEvent(vUK9P3.vj.teUXU7.uGmoy8.l4ecI2 r7, java.lang.String r8, long r9) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vLlsO0 r0 = r6.micrositeModel
            java.lang.String r2 = "DDe9V"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1 = r7
            r3 = r8
            r4 = r9
            r0.logEvent(r1, r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.co4T04.logEvent(vUK9P3.vj.teUXU7.uGmoy8.l4ecI2, java.lang.String, long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vLlsO0.vKoii8
    public void msAnalyticResponse(java.lang.String r3, java.lang.String r4, vUK9P3.vj.teUXU7.uGmoy8.l4ecI2 r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r3 = "DDe9v"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            boolean r3 = r4.equalsIgnoreCase(r3)
            if (r3 == 0) goto L2f
            android.content.Intent r3 = new android.content.Intent
            android.content.Context r0 = r2.mContext
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.f3hB76> r1 = vUK9P3.vj.teUXU7.ui.xL32i4.f3hB76.class
            r3.<init>(r0, r1)
            com.google.gson.Gson r0 = new com.google.gson.Gson
            r0.<init>()
            java.lang.String r5 = r0.toJson(r5)
            java.lang.String r0 = "DDe9M"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r3.putExtra(r0, r5)
            r2.startActivity(r3)
        L2f:
            java.lang.String r3 = "DDe9k"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            boolean r3 = r4.equalsIgnoreCase(r3)
            if (r3 == 0) goto L59
            int r3 = r2.totalSuccess
            r4 = 1
            int r3 = r3 + r4
            r2.totalSuccess = r3
            int r5 = r2.totalSync
            if (r5 != r3) goto L59
            long r0 = java.lang.System.currentTimeMillis()
            r2.startTime = r0
            r3 = 0
            r2.totalSuccess = r3
            boolean r5 = r2.clickedBack
            if (r5 == 0) goto L59
            r2.clickedBack = r3
            r2.doubleBackToExitPressedOnce = r4
            r2.onBackPressed()
        L59:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.co4T04.msAnalyticResponse(java.lang.String, java.lang.String, vUK9P3.vj.teUXU7.uGmoy8.l4ecI2):void");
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
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r2.clickedBack = r0
            boolean r1 = r2.doubleBackToExitPressedOnce
            if (r1 == 0) goto L10
            super.onBackPressed()
            return
        L10:
            boolean r1 = r2.onGoingSync
            if (r1 != 0) goto L27
            r2.onGoingSync = r0
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.l4ecI2> r0 = r2.partnerList
            if (r0 == 0) goto L24
            int r0 = r0.size()
            if (r0 <= 0) goto L24
            r2.syncViewPromotion()
            goto L27
        L24:
            super.onBackPressed()
        L27:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.co4T04.onBackPressed():void");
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
            r1.onBackPressed()
        L12:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.co4T04.onClick(android.view.View):void");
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
            super.onCreate(r3)
            r3 = 1
            vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.mBLAL5(r3, r2)
            r2.initModel()
            r2.lNRRb5()
            r2.dzBDh8()
            long r0 = java.lang.System.currentTimeMillis()
            r2.startTime = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.co4T04.onCreate(android.os.Bundle):void");
    }

    @Override // vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        yUUEw2.bOR6l3(this);
        super.onDestroy();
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
    public void onItemClick(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1 r3, android.view.View r4, int r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.syncViewPromotion()
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.l4ecI2> r3 = r2.partnerList
            java.lang.Object r3 = r3.get(r5)
            vUK9P3.vj.teUXU7.uGmoy8.l4ecI2 r3 = (vUK9P3.vj.teUXU7.uGmoy8.l4ecI2) r3
            java.lang.String r4 = "DDe9g"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            long r0 = r2.difference
            r2.logEvent(r3, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.co4T04.onItemClick(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1, android.view.View, int):void");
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
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vLlsO0 r0 = r1.micrositeModel
            r0.getPartnerList(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.co4T04.onLoadMore(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22):void");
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
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vLlsO0 r0 = r1.micrositeModel
            r0.getPartnerList(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.co4T04.onRefresh(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22):void");
    }

    @Override // vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        yUUEw2.cCriL3(this);
        super.onResume();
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
    public void syncViewPromotion() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.l4ecI2> r0 = r5.visibleItems
            r1 = 1
            if (r0 == 0) goto L15
            int r0 = r0.size()
            if (r0 < r1) goto L15
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.l4ecI2> r0 = r5.visibleItems
            r0.clear()
        L15:
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.l4ecI2> r2 = r5.partnerList
            androidx.recyclerview.widget.GridLayoutManager r3 = r5.lm
            int r3 = r3.findFirstCompletelyVisibleItemPosition()
            androidx.recyclerview.widget.GridLayoutManager r4 = r5.lm
            int r4 = r4.findLastCompletelyVisibleItemPosition()
            int r4 = r4 + r1
            java.util.List r1 = r2.subList(r3, r4)
            r0.<init>(r1)
            r5.visibleItems = r0
            int r0 = r0.size()
            r5.totalSync = r0
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = r5.startTime
            long r0 = r0 - r2
            r5.difference = r0
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.l4ecI2> r0 = r5.visibleItems
            java.util.Iterator r0 = r0.iterator()
        L44:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L5c
            java.lang.Object r1 = r0.next()
            vUK9P3.vj.teUXU7.uGmoy8.l4ecI2 r1 = (vUK9P3.vj.teUXU7.uGmoy8.l4ecI2) r1
            java.lang.String r2 = "DDe9d"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            long r3 = r5.difference
            r5.logEvent(r1, r2, r3)
            goto L44
        L5c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.co4T04.syncViewPromotion():void");
    }
}
