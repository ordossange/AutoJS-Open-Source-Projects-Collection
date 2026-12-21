package vUK9P3.vj.teUXU7.ui.xL32i4;

import android.view.MotionEvent;
import android.view.View;
import java.util.List;
import ucu082.bbvhp7.ptVfJ6.yUUEw2;
import ucu082.yVE3a9.jcUT21;
import vUK9P3.cpB543.pWL1t3.goLTf9.sz3kN1;
import vUK9P3.vj.teUXU7.jVIPX5.la5PU0;
import vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.jIvgB1;
import vUK9P3.vj.teUXU7.nrbxh9.t2RtA7;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vA3qG5;
import vUK9P3.vj.teUXU7.yU6WQ2.jwdlw2;

/* JADX INFO: loaded from: classes2.dex */
public class LoginActivity extends sz3kN1<jwdlw2> implements View.OnClickListener, t2RtA7.zdETH1, vA3qG5.rpI1U0 {
    private t2RtA7 adapter;
    private String clean;
    private la5PU0 loginPhoneNumDao;
    private vA3qG5 model;
    private List<String> phoneList;
    private List<jIvgB1> phoneList2;
    private String phoneNum;
    private boolean showList;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public LoginActivity() {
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
            r1.phoneList = r0
            r0 = 0
            r1.showList = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginActivity.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void checkPhoneStatus() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.jwdlw2 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.jwdlw2) r0
            android.widget.EditText r0 = r0.etPhone
            android.text.Editable r0 = r0.getText()
            java.lang.String r0 = r0.toString()
            r2.phoneNum = r0
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L2d
            java.lang.String r0 = r2.phoneNum
            int r0 = r0.length()
            r1 = 11
            if (r0 != r1) goto L2d
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vA3qG5 r0 = r2.model
            java.lang.String r1 = r2.phoneNum
            r0.verifyPhoneIsRegister(r1)
            goto L37
        L2d:
            r0 = 2131821303(0x7f1102f7, float:1.9275345E38)
            java.lang.String r0 = r2.getString(r0)
            r2.sF5qg6(r0)
        L37:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginActivity.checkPhoneStatus():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void cleanTdEcpayStatus() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3 r0 = vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3.getInstance()
            java.lang.String r1 = "DDeAD"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.remove(r1)
            vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3 r0 = vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3.getInstance()
            java.lang.String r2 = "DDeA7"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0.remove(r2)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r0 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r3 = "DDeA8"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r0.remove(r3)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r0 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            r0.remove(r1)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r0 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            r0.remove(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginActivity.cleanTdEcpayStatus():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void enterPinCode() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.zZmdZ2> r1 = vUK9P3.vj.teUXU7.ui.xL32i4.zZmdZ2.class
            r0.<init>(r3, r1)
            T extends androidx.databinding.ViewDataBinding r1 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.jwdlw2 r1 = (vUK9P3.vj.teUXU7.yU6WQ2.jwdlw2) r1
            android.widget.EditText r1 = r1.etPhone
            android.text.Editable r1 = r1.getText()
            java.lang.String r1 = r1.toString()
            r3.phoneNum = r1
            java.lang.String r2 = "DDeAe"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0.putExtra(r2, r1)
            r3.startActivity(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginActivity.enterPinCode():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void goToPwd() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity> r1 = vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.class
            r0.<init>(r3, r1)
            java.lang.String r1 = "DDeAm"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r2 = r3.phoneNum
            r0.putExtra(r1, r2)
            r3.startActivity(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginActivity.goToPwd():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void gotoNextNotRegister(vUK9P3.vj.teUXU7.uGmoy8.jSiQf1 r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3 r0 = vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3.getInstance()
            java.lang.String r1 = "DDeAI"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.remove(r1)
            r2.cleanTdEcpayStatus()
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r0 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r1 = r3.getAuthorization()
            r0.setActiveToken(r1)
            java.lang.String r0 = r3.getType()
            java.lang.String r1 = "DDeA0"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L38
            java.lang.String r3 = r3.getStatus()
            r2.selectLanguage(r1, r3)
            goto L67
        L38:
            java.lang.String r0 = r3.getType()
            java.lang.String r1 = "DDeAL"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L50
            java.lang.String r3 = r3.getStatus()
            r2.selectLanguage(r1, r3)
            goto L67
        L50:
            java.lang.String r0 = r3.getType()
            java.lang.String r1 = "DDeAt"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L67
            java.lang.String r3 = r3.getStatus()
            r2.selectLanguage(r1, r3)
        L67:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginActivity.gotoNextNotRegister(vUK9P3.vj.teUXU7.uGmoy8.jSiQf1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void hidePhoneLists() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.jwdlw2 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.jwdlw2) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.phoneList
            r1 = 8
            r0.setVisibility(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.jwdlw2 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.jwdlw2) r0
            android.widget.ImageView r0 = r0.phoneListArrow
            r1 = 2131165305(0x7f070079, float:1.7944823E38)
            r0.setImageResource(r1)
            r0 = 0
            r2.showList = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginActivity.hidePhoneLists():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void initEvent() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.jwdlw2 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.jwdlw2) r0
            android.widget.RelativeLayout r0 = r0.rlArrow
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.jwdlw2 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.jwdlw2) r0
            android.widget.TextView r0 = r0.confirm
            r0.setOnClickListener(r1)
            vUK9P3.vj.teUXU7.nrbxh9.t2RtA7 r0 = r1.adapter
            r0.setSelectPhoneListener(r1)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vA3qG5 r0 = r1.model
            r0.setCheckPhoneStatusListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.jwdlw2 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.jwdlw2) r0
            android.widget.ImageView r0 = r0.back
            r0.setOnClickListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginActivity.initEvent():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void loginPhoneCache() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.jVIPX5.hs49F6 r0 = vUK9P3.vj.teUXU7.qHTYW2.qc4NO9.jAh1L4()
            vUK9P3.vj.teUXU7.jVIPX5.la5PU0 r0 = r0.getLoginPhoneNumDao()
            r3.loginPhoneNumDao = r0
            org.greenrobot.greendao.query.QueryBuilder r0 = r0.queryBuilder()
            java.util.List r0 = r0.list()
            r3.phoneList2 = r0
            java.util.List<java.lang.String> r0 = r3.phoneList
            r0.clear()
            java.util.List<vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.jIvgB1> r0 = r3.phoneList2
            int r0 = r0.size()
            int r0 = r0 + (-1)
        L26:
            if (r0 < 0) goto L59
            java.util.List<java.lang.String> r1 = r3.phoneList
            java.util.List<vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.jIvgB1> r2 = r3.phoneList2
            java.lang.Object r2 = r2.get(r0)
            vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.jIvgB1 r2 = (vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.jIvgB1) r2
            java.lang.String r2 = r2.getPhone()
            boolean r1 = r1.contains(r2)
            if (r1 != 0) goto L56
            java.util.List<java.lang.String> r1 = r3.phoneList
            int r1 = r1.size()
            r2 = 5
            if (r1 >= r2) goto L56
            java.util.List<java.lang.String> r1 = r3.phoneList
            java.util.List<vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.jIvgB1> r2 = r3.phoneList2
            java.lang.Object r2 = r2.get(r0)
            vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.jIvgB1 r2 = (vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.jIvgB1) r2
            java.lang.String r2 = r2.getPhone()
            r1.add(r2)
        L56:
            int r0 = r0 + (-1)
            goto L26
        L59:
            vUK9P3.vj.teUXU7.nrbxh9.t2RtA7 r0 = new vUK9P3.vj.teUXU7.nrbxh9.t2RtA7
            java.util.List<java.lang.String> r1 = r3.phoneList
            r0.<init>(r1, r3)
            r3.adapter = r0
            androidx.recyclerview.widget.LinearLayoutManager r0 = new androidx.recyclerview.widget.LinearLayoutManager
            r0.<init>(r3)
            T extends androidx.databinding.ViewDataBinding r1 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.jwdlw2 r1 = (vUK9P3.vj.teUXU7.yU6WQ2.jwdlw2) r1
            androidx.recyclerview.widget.RecyclerView r1 = r1.phoneList
            r1.setLayoutManager(r0)
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.jwdlw2 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.jwdlw2) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.phoneList
            vUK9P3.vj.teUXU7.nrbxh9.t2RtA7 r1 = r3.adapter
            r0.setAdapter(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginActivity.loginPhoneCache():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void selectLanguage(java.lang.String r3, java.lang.String r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r0 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r1 = "DDeAx"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.put(r1, r3)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r3 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r0 = "DDeA2"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r3.put(r0, r4)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r3 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r4 = r2.phoneNum
            r3.setMobile(r4)
            android.content.Intent r3 = new android.content.Intent
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.xVTig1> r4 = vUK9P3.vj.teUXU7.ui.xL32i4.xVTig1.class
            r3.<init>(r2, r4)
            java.lang.String r4 = "DDeAT"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            java.lang.String r0 = r2.phoneNum
            r3.putExtra(r4, r0)
            r2.startActivity(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginActivity.selectLanguage(java.lang.String, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void showPhoneLists() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.jwdlw2 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.jwdlw2) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.phoneList
            r1 = 0
            r0.setVisibility(r1)
            r0 = 1
            r2.showList = r0
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.jwdlw2 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.jwdlw2) r0
            android.widget.ImageView r0 = r0.phoneListArrow
            r1 = 2131165306(0x7f07007a, float:1.7944825E38)
            r0.setImageResource(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginActivity.showPhoneLists():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vA3qG5.rpI1U0
    public void checkPhoneStatus(vUK9P3.vj.teUXU7.uGmoy8.jSiQf1 r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r0 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r1 = r3.getType()
            r0.setType(r1)
            java.lang.String r0 = "DDeAY"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r3.getStatus()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L24
            r2.gotoNextNotRegister(r3)
            goto L4b
        L24:
            java.lang.String r0 = "DDeAE"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r3.getStatus()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L38
            r2.goToPwd()
            goto L4b
        L38:
            java.lang.String r0 = "DDeAA"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r3.getStatus()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L4b
            r2.gotoNextNotRegister(r3)
        L4b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginActivity.checkPhoneStatus(vUK9P3.vj.teUXU7.uGmoy8.jSiQf1):void");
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
            r0 = 2131492986(0x7f0c007a, float:1.860944E38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginActivity.getLayoutId():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vA3qG5.rpI1U0
    public void maintenanceActivated() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.i8nGE1> r1 = vUK9P3.vj.teUXU7.ui.xL32i4.i8nGE1.class
            r0.<init>(r2, r1)
            r2.startActivity(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginActivity.maintenanceActivated():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vA3qG5.rpI1U0
    public void newDevice(boolean r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Intent r3 = new android.content.Intent
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.wOft82> r0 = vUK9P3.vj.teUXU7.ui.xL32i4.wOft82.class
            r3.<init>(r2, r0)
            java.lang.String r0 = "DDeA6"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r2.phoneNum
            r3.putExtra(r0, r1)
            java.lang.String r0 = "DDeA5"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r1 = 1
            r3.putExtra(r0, r1)
            r2.startActivity(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginActivity.newDevice(boolean):void");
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
            if (r2 == r0) goto L29
            r0 = 2131296462(0x7f0900ce, float:1.8210841E38)
            if (r2 == r0) goto L25
            r0 = 2131297323(0x7f09042b, float:1.8212588E38)
            if (r2 == r0) goto L19
            goto L2c
        L19:
            boolean r2 = r1.showList
            if (r2 == 0) goto L21
            r1.hidePhoneLists()
            goto L2c
        L21:
            r1.showPhoneLists()
            goto L2c
        L25:
            r1.checkPhoneStatus()
            goto L2c
        L29:
            r1.finish()
        L2c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginActivity.onClick(android.view.View):void");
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
    protected void onCreate(android.os.Bundle r4) {
        /*
            r3 = this;
            ucu082.bbvhp7.ptVfJ6.yUUEw2.opRe27(r3, r4)
            goto L8
        L4:
            r0 = 1
            if (r0 == 0) goto L4
            goto L8
        L8:
            android.content.Intent r0 = r3.getIntent()
            java.lang.String r1 = "DDeA9"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r0 = r0.getStringExtra(r1)
            r3.clean = r0
            android.content.Intent r0 = r3.getIntent()
            java.lang.String r2 = "DDeAr"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            java.lang.String r0 = r0.getStringExtra(r2)
            r3.phoneNum = r0
            super.onCreate(r4)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sYx8W6 r4 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sYx8W6.vx2Ri5()
            r4.clear()
            java.lang.String r4 = r3.clean
            boolean r4 = r1.equals(r4)
            if (r4 == 0) goto L47
            java.lang.String r4 = "DDeAX"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            r0 = 1
            vUK9P3.x7n5I1.bWqvP0.zQOAa7.ynZIL3.sF5qg6(r4, r0)
            vUK9P3.vj.teUXU7.zQOAa7.by9tw4.q0oDv8()
        L47:
            T extends androidx.databinding.ViewDataBinding r4 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.jwdlw2 r4 = (vUK9P3.vj.teUXU7.yU6WQ2.jwdlw2) r4
            android.widget.EditText r4 = r4.etPhone
            java.lang.String r0 = r3.phoneNum
            r4.setText(r0)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vA3qG5 r4 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vA3qG5
            r4.<init>(r3)
            r3.model = r4
            r3.loginPhoneCache()
            r3.initEvent()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginActivity.onCreate(android.os.Bundle):void");
    }

    @Override // vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        yUUEw2.bOR6l3(this);
        super.onDestroy();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        yUUEw2.sOWpc8(this);
        super.onPause();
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
    @Override // vUK9P3.vj.teUXU7.nrbxh9.t2RtA7.zdETH1
    public void selectPhone(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.jwdlw2 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.jwdlw2) r0
            android.widget.EditText r0 = r0.etPhone
            r0.setText(r2)
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.jwdlw2 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.jwdlw2) r2
            androidx.recyclerview.widget.RecyclerView r2 = r2.phoneList
            r0 = 8
            r2.setVisibility(r0)
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.jwdlw2 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.jwdlw2) r2
            android.widget.ImageView r2 = r2.phoneListArrow
            r0 = 2131165305(0x7f070079, float:1.7944823E38)
            r2.setImageResource(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginActivity.selectPhone(java.lang.String):void");
    }
}
