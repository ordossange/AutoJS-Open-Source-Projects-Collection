package vUK9P3.vj.teUXU7.ui.xL32i4;

import android.os.Handler;
import android.text.TextWatcher;
import android.view.MotionEvent;
import java.util.List;
import ucu082.bbvhp7.ptVfJ6.yUUEw2;
import ucu082.yVE3a9.jcUT21;
import vUK9P3.cpB543.pWL1t3.goLTf9.sz3kN1;
import vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1;
import vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.xocdz8;
import vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.zmHPS5;
import vUK9P3.vj.teUXU7.nrbxh9.qHrQT4;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.oqMjk4;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.qan9k7;
import vUK9P3.vj.teUXU7.uGmoy8.vimbV9;
import vUK9P3.vj.teUXU7.uGmoy8.xL0qw7;
import vUK9P3.vj.teUXU7.yU6WQ2.hveQc9;

/* JADX INFO: loaded from: classes2.dex */
public class efnfY2 extends sz3kN1<hveQc9> implements zvvOD1.h6Xwi8, oqMjk4.vTBrI3, zmHPS5, xocdz8, zvvOD1.uIWmX7, qan9k7.ukGzc8 {
    private static final int PER_CAMERA_CODE = 124;
    private static final int REQUST_CAMERA_CODE = 1111;
    private qHrQT4 adapter;
    private String alternateMobile;
    private String billName;
    private String categoryName;
    private vimbV9 custom;
    private qan9k7 getBillsListModel;
    private boolean isSearch;
    private List<xL0qw7> list;
    private Handler mHandler;
    private Runnable mRunnable;
    private int page;
    TextWatcher watcher;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public efnfY2() {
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
            java.lang.String r0 = "DDeZA"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r1.billName = r0
            r0 = 1
            r1.page = r0
            vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2$1 r0 = new vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2$1
            r0.<init>(r1)
            r1.mHandler = r0
            vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2$2 r0 = new vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2$2
            r0.<init>(r1)
            r1.watcher = r0
            vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2$$w5EQ72 r0 = new vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2$$w5EQ72
            r0.<init>(r1)
            r1.mRunnable = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ int access$002(vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2 r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.page = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2.access$002(vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$100(vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.loadData()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2.access$100(vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.lang.Runnable access$200(vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2 r1) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2.access$200(vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2):java.lang.Runnable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ android.os.Handler access$300(vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2 r1) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2.access$300(vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2):android.os.Handler");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void initIntent() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Intent r0 = r2.getIntent()
            java.lang.String r1 = "DDeZ5"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.io.Serializable r0 = r0.getSerializableExtra(r1)
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r0 = (vUK9P3.vj.teUXU7.uGmoy8.vimbV9) r0
            r2.custom = r0
            android.content.Intent r0 = r2.getIntent()
            java.lang.String r1 = "DDeZ9"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r0 = r0.getStringExtra(r1)
            r2.categoryName = r0
            android.content.Intent r0 = r2.getIntent()
            java.lang.String r1 = "DDeZr"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r0 = r0.getStringExtra(r1)
            r2.alternateMobile = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2.initIntent():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void lFI733() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.hveQc9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.hveQc9) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4 r0 = r0.classfooter
            vUK9P3.vj.teUXU7.zQOAa7.zKN8L1.hJccd9(r0)
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.hveQc9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.hveQc9) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r0.refreshLayout
            r1 = 1
            r0.setEnableLoadMore(r1)
            vUK9P3.vj.teUXU7.nrbxh9.qHrQT4 r0 = new vUK9P3.vj.teUXU7.nrbxh9.qHrQT4
            r1 = 2131493142(0x7f0c0116, float:1.8609756E38)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.xL0qw7> r2 = r4.list
            r0.<init>(r1, r2)
            r4.adapter = r0
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.hveQc9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.hveQc9) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.recyclerview
            androidx.recyclerview.widget.LinearLayoutManager r1 = new androidx.recyclerview.widget.LinearLayoutManager
            r1.<init>(r4)
            r0.setLayoutManager(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.hveQc9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.hveQc9) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.recyclerview
            vUK9P3.vj.teUXU7.nrbxh9.qHrQT4 r1 = r4.adapter
            r0.setAdapter(r1)
            vUK9P3.vj.teUXU7.nrbxh9.qHrQT4 r0 = r4.adapter
            android.content.Context r1 = r4.mContext
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r1)
            r2 = 2131493170(0x7f0c0132, float:1.8609813E38)
            r3 = 0
            android.view.View r1 = r1.inflate(r2, r3)
            r0.setEmptyView(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2.lFI733():void");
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
            vUK9P3.vj.teUXU7.yU6WQ2.hveQc9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.hveQc9) r0
            android.widget.EditText r0 = r0.etSearch
            android.text.TextWatcher r1 = r2.watcher
            r0.addTextChangedListener(r1)
            vUK9P3.vj.teUXU7.nrbxh9.qHrQT4 r0 = r2.adapter
            r0.setOnItemClickListener(r2)
            vUK9P3.vj.teUXU7.nrbxh9.qHrQT4 r0 = r2.adapter
            r0.setOnItemChildClickListener(r2)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.hveQc9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.hveQc9) r0
            android.widget.ImageView r0 = r0.back
            vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2$$iBdHN6 r1 = new vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2$$iBdHN6
            r1.<init>(r2)
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.hveQc9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.hveQc9) r0
            android.widget.TextView r0 = r0.scanQr
            vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2$$nWgOj8 r1 = new vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2$$nWgOj8
            r1.<init>(r2)
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.hveQc9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.hveQc9) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r0.refreshLayout
            r0.setOnRefreshListener(r2)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.hveQc9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.hveQc9) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r0.refreshLayout
            r0.setOnLoadMoreListener(r2)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.qan9k7 r0 = r2.getBillsListModel
            r0.setGetBillsListListener(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2.lNRRb5():void");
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
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.hveQc9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.hveQc9) r0
            android.widget.EditText r0 = r0.etSearch
            android.text.Editable r0 = r0.getText()
            java.lang.String r0 = r0.toString()
            r4.billName = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.qan9k7 r1 = r4.getBillsListModel
            int r2 = r4.page
            java.lang.String r3 = r4.categoryName
            r1.getBills(r0, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2.loadData():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void rYFyZ0() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Intent r0 = new android.content.Intent
            android.content.Context r1 = r3.mContext
            java.lang.Class<vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0> r2 = vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0.class
            r0.<init>(r1, r2)
            vUK9P3.cjAQs4.vzVwT6.uGmoy8.iLSOY3 r1 = new vUK9P3.cjAQs4.vzVwT6.uGmoy8.iLSOY3
            r1.<init>()
            r2 = 1
            r1.setShake(r2)
            java.lang.String r2 = "DDeZ6"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0.putExtra(r2, r1)
            r1 = 1111(0x457, float:1.557E-42)
            r3.startActivityForResult(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2.rYFyZ0():void");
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
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.qan9k7.ukGzc8
    public void getBillsListFail() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.hveQc9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.hveQc9) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r0.refreshLayout
            r1 = 1
            vUK9P3.vj.teUXU7.zQOAa7.zKN8L1.yogr05(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2.getBillsListFail():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.qan9k7.ukGzc8
    public void getBillsListSuccessful(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.xL0qw7> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.hveQc9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.hveQc9) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r0.refreshLayout
            r0.finishRefresh()
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.hveQc9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.hveQc9) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r0.refreshLayout
            r0.finishLoadMore()
            int r0 = r2.page
            r1 = 1
            if (r0 != r1) goto L21
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.xL0qw7> r0 = r2.list
            r0.clear()
        L21:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.xL0qw7> r0 = r2.list
            r0.addAll(r3)
            vUK9P3.vj.teUXU7.nrbxh9.qHrQT4 r3 = r2.adapter
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.xL0qw7> r0 = r2.list
            r3.setNewData(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2.getBillsListSuccessful(java.util.List):void");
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
            r0 = 2131493001(0x7f0c0089, float:1.860947E38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2.getLayoutId():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initListener$0$com-vj-gcashperaoutlet-ui-activity-PayBillsActivity, reason: not valid java name */
    /* synthetic */ void m1776x331b0bd0(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2.m1776x331b0bd0(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initListener$1$com-vj-gcashperaoutlet-ui-activity-PayBillsActivity, reason: not valid java name */
    /* synthetic */ void m1777xc055bd51(android.view.View r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r6 = 1
            java.lang.String[] r0 = new java.lang.String[r6]
            r1 = 0
            java.lang.String r2 = "DDeZX"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0[r1] = r2
            boolean r0 = vUK9P3.cpB543.pWL1t3.latz87.h5N1O4.mLDGr0(r5, r0)
            if (r0 == 0) goto L1b
            r5.rYFyZ0()
            goto L4c
        L1b:
            android.content.res.Resources r0 = r5.getResources()
            r3 = 2131820604(0x7f11003c, float:1.9273928E38)
            java.lang.String r0 = r0.getString(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "DDeZH"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            r3.<init>(r4)
            java.lang.StringBuilder r0 = r3.append(r0)
            java.lang.String r3 = "DDeZK"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.lang.String[] r6 = new java.lang.String[r6]
            r6[r1] = r2
            r1 = 124(0x7c, float:1.74E-43)
            r5.requestPermission(r1, r6, r0, r5)
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2.m1777xc055bd51(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$new$2$com-vj-gcashperaoutlet-ui-activity-PayBillsActivity, reason: not valid java name */
    /* synthetic */ void m1778lambda$new$2$comvjgcashperaoutletuiactivityPayBillsActivity() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Handler r0 = r2.mHandler
            r1 = 1
            r0.sendEmptyMessage(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2.m1778lambda$new$2$comvjgcashperaoutletuiactivityPayBillsActivity():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0, androidx.fragment.app.FragmentActivity, android.view.ComponentActivity, android.app.Activity
    public void onActivityResult(int r2, int r3, android.content.Intent r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onActivityResult(r2, r3, r4)
            if (r4 == 0) goto L36
            java.lang.String r2 = "DDeZJ"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            java.lang.String r2 = r4.getStringExtra(r2)
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L1b
            return
        L1b:
            android.content.Intent r2 = new android.content.Intent
            android.content.Context r3 = r1.mContext
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.cZ3vA8> r4 = vUK9P3.vj.teUXU7.ui.xL32i4.cZ3vA8.class
            r2.<init>(r3, r4)
            java.lang.String r3 = "DDeZ4"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            java.lang.String r4 = "DDeZw"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            r2.putExtra(r3, r4)
            r1.startActivity(r2)
        L36:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2.onActivityResult(int, int, android.content.Intent):void");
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
            r1.initIntent()
            super.onCreate(r2)
            r2 = 1
            vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.mBLAL5(r2, r1)
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.hveQc9 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.hveQc9) r2
            android.widget.TextView r2 = r2.tvCompanyName
            java.lang.String r0 = r1.categoryName
            r2.setText(r0)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.qan9k7 r2 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.qan9k7
            r2.<init>(r1)
            r1.getBillsListModel = r2
            r1.loadData()
            r1.lFI733()
            r1.lNRRb5()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2.onCreate(android.os.Bundle):void");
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
    @Override // vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0, vUK9P3.cpB543.pWL1t3.latz87.h5N1O4.cwnSl9
    public void onEasyPermissionDenied(int r2, java.lang.String... r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.res.Resources r2 = r1.getResources()
            r0 = 2131820936(0x7f110188, float:1.92746E38)
            java.lang.String r2 = r2.getString(r0)
            boolean r2 = vUK9P3.cpB543.pWL1t3.latz87.h5N1O4.gBtci2(r1, r2, r3)
            if (r2 == 0) goto L17
            goto L1a
        L17:
            r1.finish()
        L1a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2.onEasyPermissionDenied(int, java.lang.String[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0, vUK9P3.cpB543.pWL1t3.latz87.h5N1O4.cwnSl9
    public void onEasyPermissionGranted(int r2, java.lang.String... r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.rYFyZ0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2.onEasyPermissionGranted(int, java.lang.String[]):void");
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
    public void onItemChildClick(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1 r2, android.view.View r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.notifyItemChanged(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2.onItemChildClick(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1, android.view.View, int):void");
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
    public void onItemClick(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1 r7, android.view.View r8, int r9) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.xL0qw7> r7 = r6.list
            java.lang.Object r7 = r7.get(r9)
            vUK9P3.vj.teUXU7.uGmoy8.xL0qw7 r7 = (vUK9P3.vj.teUXU7.uGmoy8.xL0qw7) r7
            java.lang.String r7 = r7.getName()
            java.lang.String r8 = "DDeZ1"
            java.lang.String r8 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r8)
            boolean r7 = r7.equalsIgnoreCase(r8)
            java.lang.String r8 = "DDeZR"
            java.lang.String r8 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r8)
            java.lang.String r0 = "DDeZW"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = "DDeZU"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r2 = "DDeZf"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            java.lang.String r3 = "DDeZG"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            if (r7 == 0) goto L60
            android.content.Intent r7 = new android.content.Intent
            android.content.Context r4 = r6.mContext
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8> r5 = vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8.class
            r7.<init>(r4, r5)
            r7.putExtra(r3, r2)
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r2 = r6.custom
            r7.putExtra(r1, r2)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.xL0qw7> r1 = r6.list
            java.lang.Object r9 = r1.get(r9)
            java.io.Serializable r9 = (java.io.Serializable) r9
            r7.putExtra(r0, r9)
            java.lang.String r9 = r6.alternateMobile
            r7.putExtra(r8, r9)
            r6.startActivity(r7)
            goto L84
        L60:
            android.content.Intent r7 = new android.content.Intent
            android.content.Context r4 = r6.mContext
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.cZ3vA8> r5 = vUK9P3.vj.teUXU7.ui.xL32i4.cZ3vA8.class
            r7.<init>(r4, r5)
            r7.putExtra(r3, r2)
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r2 = r6.custom
            r7.putExtra(r1, r2)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.xL0qw7> r1 = r6.list
            java.lang.Object r9 = r1.get(r9)
            java.io.Serializable r9 = (java.io.Serializable) r9
            r7.putExtra(r0, r9)
            java.lang.String r9 = r6.alternateMobile
            r7.putExtra(r8, r9)
            r6.startActivity(r7)
        L84:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2.onItemClick(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1, android.view.View, int):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2.onLoadMore(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22):void");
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
            r1.loadData()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2.onRefresh(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22):void");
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
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.oqMjk4.vTBrI3
    public void proDuctsFail() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.hveQc9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.hveQc9) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r0.refreshLayout
            r1 = 1
            vUK9P3.vj.teUXU7.zQOAa7.zKN8L1.yogr05(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2.proDuctsFail():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.oqMjk4.vTBrI3
    public void proDuctsSuccrss(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.xL0qw7> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.hveQc9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.hveQc9) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r0.refreshLayout
            r0.finishRefresh()
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.hveQc9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.hveQc9) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r0.refreshLayout
            r0.finishLoadMore()
            int r0 = r2.page
            r1 = 1
            if (r0 != r1) goto L21
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.xL0qw7> r0 = r2.list
            r0.clear()
        L21:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.xL0qw7> r0 = r2.list
            r0.addAll(r3)
            vUK9P3.vj.teUXU7.nrbxh9.qHrQT4 r3 = r2.adapter
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.xL0qw7> r0 = r2.list
            r3.setNewData(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2.proDuctsSuccrss(java.util.List):void");
    }
}
