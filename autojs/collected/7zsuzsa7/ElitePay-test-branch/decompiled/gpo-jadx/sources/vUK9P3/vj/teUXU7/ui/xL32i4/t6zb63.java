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
import vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.rLxhx7;
import vUK9P3.vj.teUXU7.jVIPX5.wAisk6;
import vUK9P3.vj.teUXU7.jVIPX5.wX8wq8;
import vUK9P3.vj.teUXU7.nrbxh9.mZwMl9;
import vUK9P3.vj.teUXU7.nrbxh9.q8yb79;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.ftRce0;
import vUK9P3.vj.teUXU7.uGmoy8.kiZGW9;
import vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5;

/* JADX INFO: loaded from: classes2.dex */
public class t6zb63 extends sz3kN1<ilPqr5> implements View.OnClickListener, zvvOD1.uIWmX7, ftRce0.aAU4U0, zmHPS5, xocdz8, zvvOD1.h6Xwi8 {
    private q8yb79 adapter;
    private wAisk6 kitaBeanDao;
    private List<kiZGW9.bBf6I4> kitaList;
    private Handler mHandler;
    private Runnable mRunnable;
    private ftRce0 myKitaListModel;
    private int page;
    private wX8wq8 searchHistoryDao;
    private List<String> searchHistoryList;
    private List<rLxhx7> searchHistoryListTemp;
    private String searchStr;
    private mZwMl9 sukiTransactionsListAdapter;
    private String type;
    TextWatcher watcher;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public t6zb63() {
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
            r1.searchHistoryList = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.searchHistoryListTemp = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.kitaList = r0
            r0 = 1
            r1.page = r0
            java.lang.String r0 = "DDeyr"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r1.type = r0
            vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63$1 r0 = new vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63$1
            r0.<init>(r1)
            r1.mHandler = r0
            vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63$2 r0 = new vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63$2
            r0.<init>(r1)
            r1.watcher = r0
            vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63$$w5EQ72 r0 = new vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63$$w5EQ72
            r0.<init>(r1)
            r1.mRunnable = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ int access$002(vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63 r1, int r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63.access$002(vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$100(vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63 r1) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63.access$100(vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.lang.Runnable access$200(vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63 r1) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63.access$200(vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63):java.lang.Runnable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ android.os.Handler access$300(vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63 r1) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63.access$300(vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63):android.os.Handler");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void eOnAn9() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.jVIPX5.hs49F6 r0 = vUK9P3.vj.teUXU7.qHTYW2.qc4NO9.jAh1L4()
            vUK9P3.vj.teUXU7.jVIPX5.wX8wq8 r0 = r0.getSearchHistoryDao()
            r3.searchHistoryDao = r0
            org.greenrobot.greendao.query.QueryBuilder r0 = r0.queryBuilder()
            java.util.List r0 = r0.list()
            r3.searchHistoryListTemp = r0
            r0 = 0
        L1a:
            java.util.List<vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.rLxhx7> r1 = r3.searchHistoryListTemp
            int r1 = r1.size()
            if (r0 >= r1) goto L4a
            java.util.List<java.lang.String> r1 = r3.searchHistoryList
            java.util.List<vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.rLxhx7> r2 = r3.searchHistoryListTemp
            java.lang.Object r2 = r2.get(r0)
            vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.rLxhx7 r2 = (vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.rLxhx7) r2
            java.lang.String r2 = r2.getKeyword()
            boolean r1 = r1.contains(r2)
            if (r1 != 0) goto L47
            java.util.List<java.lang.String> r1 = r3.searchHistoryList
            java.util.List<vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.rLxhx7> r2 = r3.searchHistoryListTemp
            java.lang.Object r2 = r2.get(r0)
            vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.rLxhx7 r2 = (vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.rLxhx7) r2
            java.lang.String r2 = r2.getKeyword()
            r1.add(r2)
        L47:
            int r0 = r0 + 1
            goto L1a
        L4a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63.eOnAn9():void");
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
            vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5) r0
            android.widget.LinearLayout r0 = r0.llDeleteSearch
            r0.setOnClickListener(r2)
            vUK9P3.vj.teUXU7.nrbxh9.q8yb79 r0 = r2.adapter
            r0.setOnItemChildClickListener(r2)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5) r0
            android.widget.ImageView r0 = r0.back
            r0.setOnClickListener(r2)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5) r0
            android.widget.EditText r0 = r0.etSearch
            android.text.TextWatcher r1 = r2.watcher
            r0.addTextChangedListener(r1)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.ftRce0 r0 = r2.myKitaListModel
            r0.setMyKitaListListener(r2)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r0.refreshLayout
            r0.setOnRefreshListener(r2)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r0.refreshLayout
            r0.setOnLoadMoreListener(r2)
            vUK9P3.vj.teUXU7.nrbxh9.mZwMl9 r0 = r2.sukiTransactionsListAdapter
            r0.setOnItemClickListener(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63.lNRRb5():void");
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
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r9.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5) r0
            android.widget.EditText r0 = r0.etSearch
            android.text.Editable r0 = r0.getText()
            java.lang.String r3 = r0.toString()
            r9.searchStr = r3
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.ftRce0 r1 = r9.myKitaListModel
            int r4 = r9.page
            r7 = 15
            java.lang.String r8 = r9.type
            java.lang.String r2 = "DDeyX"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            java.lang.String r5 = "DDeyH"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            java.lang.String r6 = "DDeyK"
            java.lang.String r6 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r6)
            r1.getkitaList(r2, r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63.loadData():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void oROqf3() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.rOHqY1.meAOB4 r0 = r0.classfooter
            vUK9P3.vj.teUXU7.zQOAa7.zKN8L1.hJccd9(r0)
            vUK9P3.vj.teUXU7.nrbxh9.q8yb79 r0 = new vUK9P3.vj.teUXU7.nrbxh9.q8yb79
            r1 = 2131493153(0x7f0c0121, float:1.8609778E38)
            java.util.List<java.lang.String> r2 = r4.searchHistoryList
            r0.<init>(r1, r2)
            r4.adapter = r0
            vUK9P3.vj.teUXU7.nrbxh9.mZwMl9 r0 = new vUK9P3.vj.teUXU7.nrbxh9.mZwMl9
            android.content.Context r1 = r4.mContext
            r2 = 2131493161(0x7f0c0129, float:1.8609794E38)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.kiZGW9$bBf6I4> r3 = r4.kitaList
            r0.<init>(r1, r2, r3)
            r4.sukiTransactionsListAdapter = r0
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.recyclerview
            androidx.recyclerview.widget.LinearLayoutManager r1 = new androidx.recyclerview.widget.LinearLayoutManager
            r1.<init>(r4)
            r0.setLayoutManager(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.recyclerview
            vUK9P3.vj.teUXU7.nrbxh9.q8yb79 r1 = r4.adapter
            r0.setAdapter(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.kitaList
            androidx.recyclerview.widget.LinearLayoutManager r1 = new androidx.recyclerview.widget.LinearLayoutManager
            r1.<init>(r4)
            r0.setLayoutManager(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.kitaList
            vUK9P3.vj.teUXU7.nrbxh9.mZwMl9 r1 = r4.sukiTransactionsListAdapter
            r0.setAdapter(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63.oROqf3():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void sMjBh9(java.lang.String r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L15
            vUK9P3.vj.teUXU7.jVIPX5.wX8wq8 r0 = r2.searchHistoryDao
            vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.rLxhx7 r1 = new vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.rLxhx7
            r1.<init>(r3)
            r0.insert(r1)
        L15:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63.sMjBh9(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void vU1t54(vUK9P3.vj.teUXU7.uGmoy8.kiZGW9 r3) {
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
            if (r0 != r1) goto L22
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r0.refreshLayout
            r0.finishRefresh()
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.kiZGW9$bBf6I4> r0 = r2.kitaList
            r0.clear()
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.kiZGW9$bBf6I4> r0 = r2.kitaList
            java.util.List r3 = r3.getOrders()
            r0.addAll(r3)
            goto L47
        L22:
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r0.refreshLayout
            r0.finishLoadMore()
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.kiZGW9$bBf6I4> r0 = r2.kitaList
            java.util.List r1 = r3.getOrders()
            r0.addAll(r1)
            java.util.List r3 = r3.getOrders()
            int r3 = r3.size()
            if (r3 != 0) goto L47
            java.lang.String r3 = "DDeyJ"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r2.sF5qg6(r3)
        L47:
            vUK9P3.vj.teUXU7.nrbxh9.mZwMl9 r3 = r2.sukiTransactionsListAdapter
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.kiZGW9$bBf6I4> r0 = r2.kitaList
            r3.setNewData(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63.vU1t54(vUK9P3.vj.teUXU7.uGmoy8.kiZGW9):void");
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
            r0 = 2131493020(0x7f0c009c, float:1.8609508E38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63.getLayoutId():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$new$0$com-vj-gcashperaoutlet-ui-activity-SearchActivity, reason: not valid java name */
    /* synthetic */ void m1881lambda$new$0$comvjgcashperaoutletuiactivitySearchActivity() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63.m1881lambda$new$0$comvjgcashperaoutletuiactivitySearchActivity():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.ftRce0.aAU4U0
    public void myKitaListFail() {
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
            vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5 r1 = (vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5) r1
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r1 = r1.refreshLayout
            vUK9P3.vj.teUXU7.zQOAa7.zKN8L1.yogr05(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63.myKitaListFail():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.ftRce0.aAU4U0
    public void myKitaListSuccessful(vUK9P3.vj.teUXU7.uGmoy8.kiZGW9 r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5) r0
            android.widget.LinearLayout r0 = r0.history
            r1 = 8
            r0.setVisibility(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5) r0
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3 r0 = r0.refreshLayout
            r1 = 0
            r0.setVisibility(r1)
            r4.vU1t54(r5)
            vUK9P3.vj.teUXU7.nrbxh9.mZwMl9 r0 = r4.sukiTransactionsListAdapter
            android.content.Context r1 = r4.mContext
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r1)
            r2 = 2131493170(0x7f0c0132, float:1.8609813E38)
            r3 = 0
            android.view.View r1 = r1.inflate(r2, r3)
            r0.setEmptyView(r1)
            java.util.List r5 = r5.getOrders()
            int r5 = r5.size()
            if (r5 <= 0) goto L4b
            T extends androidx.databinding.ViewDataBinding r5 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5 r5 = (vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5) r5
            android.widget.EditText r5 = r5.etSearch
            android.text.Editable r5 = r5.getText()
            java.lang.String r5 = r5.toString()
            r4.sMjBh9(r5)
        L4b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63.myKitaListSuccessful(vUK9P3.vj.teUXU7.uGmoy8.kiZGW9):void");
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
            if (r2 == r0) goto L24
            r0 = 2131296976(0x7f0902d0, float:1.8211884E38)
            if (r2 == r0) goto L14
            goto L27
        L14:
            java.util.List<java.lang.String> r2 = r1.searchHistoryList
            r2.clear()
            vUK9P3.vj.teUXU7.jVIPX5.wX8wq8 r2 = r1.searchHistoryDao
            r2.deleteAll()
            vUK9P3.vj.teUXU7.nrbxh9.q8yb79 r2 = r1.adapter
            r2.notifyDataSetChanged()
            goto L27
        L24:
            r1.finish()
        L27:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63.onClick(android.view.View):void");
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
            r1.eOnAn9()
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.ftRce0 r2 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.ftRce0
            android.content.Context r0 = r1.mContext
            vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0 r0 = (vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0) r0
            r2.<init>(r0)
            r1.myKitaListModel = r2
            r1.oROqf3()
            r1.lNRRb5()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63.onCreate(android.os.Bundle):void");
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
    @Override // vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.uIWmX7
    public void onItemChildClick(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1 r9, android.view.View r10, int r11) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r10 = r10.getId()
            r0 = 2131296496(0x7f0900f0, float:1.821091E38)
            if (r10 == r0) goto L49
            r9 = 2131297019(0x7f0902fb, float:1.8211971E38)
            if (r10 == r9) goto L14
            goto L77
        L14:
            java.util.List<java.lang.String> r9 = r8.searchHistoryList
            java.lang.Object r9 = r9.get(r11)
            java.lang.String r9 = (java.lang.String) r9
            r8.searchStr = r9
            T extends androidx.databinding.ViewDataBinding r9 = r8.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5 r9 = (vUK9P3.vj.teUXU7.yU6WQ2.ilPqr5) r9
            android.widget.EditText r9 = r9.etSearch
            java.lang.String r10 = r8.searchStr
            r9.setText(r10)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.ftRce0 r0 = r8.myKitaListModel
            java.lang.String r2 = r8.searchStr
            int r3 = r8.page
            r6 = 15
            java.lang.String r7 = r8.type
            java.lang.String r1 = "DDey4"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r4 = "DDeyw"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            java.lang.String r5 = "DDey1"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            r0.getkitaList(r1, r2, r3, r4, r5, r6, r7)
            goto L77
        L49:
            java.util.List<java.lang.String> r10 = r8.searchHistoryList
            r10.remove(r11)
            r9.notifyItemRemoved(r11)
            vUK9P3.vj.teUXU7.jVIPX5.wX8wq8 r9 = r8.searchHistoryDao
            org.greenrobot.greendao.query.QueryBuilder r9 = r9.queryBuilder()
            org.greenrobot.greendao.Property r10 = vUK9P3.vj.teUXU7.jVIPX5.wX8wq8.fHqvG2.Keyword
            java.util.List<vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.rLxhx7> r0 = r8.searchHistoryListTemp
            java.lang.Object r11 = r0.get(r11)
            vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.rLxhx7 r11 = (vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.rLxhx7) r11
            java.lang.String r11 = r11.getKeyword()
            org.greenrobot.greendao.query.WhereCondition r10 = r10.eq(r11)
            r11 = 0
            org.greenrobot.greendao.query.WhereCondition[] r11 = new org.greenrobot.greendao.query.WhereCondition[r11]
            org.greenrobot.greendao.query.QueryBuilder r9 = r9.where(r10, r11)
            org.greenrobot.greendao.query.DeleteQuery r9 = r9.buildDelete()
            r9.executeDeleteWithoutDetachingEntities()
        L77:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63.onItemChildClick(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1, android.view.View, int):void");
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
            android.content.Intent r2 = new android.content.Intent
            android.content.Context r3 = r1.mContext
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0> r0 = vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0.class
            r2.<init>(r3, r0)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.kiZGW9$bBf6I4> r3 = r1.kitaList
            java.lang.Object r3 = r3.get(r4)
            java.io.Serializable r3 = (java.io.Serializable) r3
            java.lang.String r4 = "DDeyR"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            r2.putExtra(r4, r3)
            r1.startActivity(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63.onItemClick(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1, android.view.View, int):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63.onLoadMore(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.t6zb63.onRefresh(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.anIF22):void");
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
}
