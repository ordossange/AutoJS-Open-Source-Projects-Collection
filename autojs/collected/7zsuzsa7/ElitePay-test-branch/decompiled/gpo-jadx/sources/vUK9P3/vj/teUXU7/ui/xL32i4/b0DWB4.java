package vUK9P3.vj.teUXU7.ui.xL32i4;

import android.view.MotionEvent;
import android.view.View;
import ucu082.bbvhp7.ptVfJ6.yUUEw2;
import ucu082.yVE3a9.jcUT21;
import vUK9P3.cpB543.pWL1t3.goLTf9.sz3kN1;
import vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.iBLEt7;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.nVMTx3;
import vUK9P3.vj.teUXU7.yU6WQ2.zMUlr7;

/* JADX INFO: loaded from: classes2.dex */
public class b0DWB4 extends sz3kN1<zMUlr7> implements View.OnClickListener, iBLEt7.fqf1k6, nVMTx3.cipjL8 {
    long amlaValidityPeriodDays;
    boolean isFrontliner;
    private nVMTx3 logoutModel;
    protected vvj7Y3 preferencesHelper;
    String userType;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public b0DWB4() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.b0DWB4.<init>():void");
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
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3 r0 = vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.getInstance()
            android.content.Context r1 = r5.mContext
            vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3 r0 = r0.init(r1)
            java.lang.String r1 = "DDeUw"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            long r0 = r0.getLongValue(r1)
            r5.amlaValidityPeriodDays = r0
            vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3 r0 = vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.getInstance()
            android.content.Context r1 = r5.mContext
            r0.init(r1)
            java.lang.String r0 = "DDeU1"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r0 = vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.getStringValue(r0)
            r5.userType = r0
            java.lang.String r1 = "DDeUR"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            boolean r0 = r1.equals(r0)
            r5.isFrontliner = r0
            r1 = 0
            if (r0 == 0) goto L87
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zMUlr7 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zMUlr7) r0
            android.widget.TextView r0 = r0.btnNext
            java.lang.String r3 = "DDeUW"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r0.setText(r3)
            long r3 = r5.amlaValidityPeriodDays
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L6e
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zMUlr7 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zMUlr7) r0
            android.widget.TextView r0 = r0.tvAmlaStatusTitle
            r1 = 2131820975(0x7f1101af, float:1.927468E38)
            r0.setText(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zMUlr7 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zMUlr7) r0
            android.widget.TextView r0 = r0.tvAmlaStatusDescription
            r1 = 2131820974(0x7f1101ae, float:1.9274678E38)
            r0.setText(r1)
            goto Lbe
        L6e:
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zMUlr7 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zMUlr7) r0
            android.widget.TextView r0 = r0.tvAmlaStatusTitle
            r1 = 2131820977(0x7f1101b1, float:1.9274684E38)
            r0.setText(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zMUlr7 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zMUlr7) r0
            android.widget.TextView r0 = r0.tvAmlaStatusDescription
            r1 = 2131820976(0x7f1101b0, float:1.9274682E38)
            r0.setText(r1)
            goto Lbe
        L87:
            long r3 = r5.amlaValidityPeriodDays
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto La6
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zMUlr7 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zMUlr7) r0
            android.widget.TextView r0 = r0.tvAmlaStatusTitle
            r1 = 2131820980(0x7f1101b4, float:1.927469E38)
            r0.setText(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zMUlr7 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zMUlr7) r0
            android.widget.TextView r0 = r0.tvAmlaStatusDescription
            r1 = 2131820979(0x7f1101b3, float:1.9274688E38)
            r0.setText(r1)
            goto Lbe
        La6:
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zMUlr7 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zMUlr7) r0
            android.widget.TextView r0 = r0.tvAmlaStatusTitle
            r1 = 2131820982(0x7f1101b6, float:1.9274694E38)
            r0.setText(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zMUlr7 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zMUlr7) r0
            android.widget.TextView r0 = r0.tvAmlaStatusDescription
            r1 = 2131820981(0x7f1101b5, float:1.9274692E38)
            r0.setText(r1)
        Lbe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.b0DWB4.dzBDh8():void");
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
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.b0DWB4.initIntent():void");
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
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.nVMTx3 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.nVMTx3
            r0.<init>(r3)
            r3.logoutModel = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.iBLEt7 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.iBLEt7
            r0.<init>(r3)
            vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3 r1 = vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.getInstance()
            r3.preferencesHelper = r1
            r1.init(r3)
            vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3 r1 = r3.preferencesHelper
            java.lang.String r2 = "DDeUJ"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            boolean r1 = r1.getBooleanValue(r2)
            if (r1 != 0) goto L39
            java.lang.String r1 = "DDeU4"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r1 = vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.getStringValue(r1)
            java.time.Instant r1 = java.time.Instant.parse(r1)
            vUK9P3.vj.teUXU7.zQOAa7.pGIMr4.x8EDL8(r1, r0)
        L39:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.b0DWB4.initModel():void");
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
            vUK9P3.vj.teUXU7.yU6WQ2.zMUlr7 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zMUlr7) r0
            android.widget.ImageView r0 = r0.back
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zMUlr7 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zMUlr7) r0
            android.widget.TextView r0 = r0.btnNext
            r0.setOnClickListener(r1)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.nVMTx3 r0 = r1.logoutModel
            r0.setLogoutListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.b0DWB4.lNRRb5():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void zHaB06() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.x7n5I1.bWqvP0.bZ9BS2 r0 = vUK9P3.vj.teUXU7.goLTf9.ounnG8.getInstance()
            r0.removeAllActivity()
            android.content.Intent r0 = new android.content.Intent
            android.content.Context r1 = r3.mContext
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity> r2 = vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.class
            r0.<init>(r1, r2)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r1 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r1 = r1.getMobile()
            java.lang.String r2 = "DDeUU"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0.putExtra(r2, r1)
            java.lang.String r1 = "DDeUf"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r2 = 1
            r0.putExtra(r1, r2)
            r3.startActivity(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.b0DWB4.zHaB06():void");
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
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.iBLEt7.fqf1k6
    public void getAmlaExamResultResponse(vUK9P3.vj.teUXU7.uGmoy8.zL7w08 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.b0DWB4.getAmlaExamResultResponse(vUK9P3.vj.teUXU7.uGmoy8.zL7w08):void");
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
            r0 = 2131492906(0x7f0c002a, float:1.8609277E38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.b0DWB4.getLayoutId():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.iBLEt7.fqf1k6
    public void getQuestionnaireSuccess(vUK9P3.vj.teUXU7.uGmoy8.aErFO6 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.b0DWB4.getQuestionnaireSuccess(vUK9P3.vj.teUXU7.uGmoy8.aErFO6):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.nVMTx3.cipjL8
    public void logout() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zHaB06()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.b0DWB4.logout():void");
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
            if (r3 == r0) goto L33
            r0 = 2131296413(0x7f09009d, float:1.8210742E38)
            if (r3 == r0) goto L14
            goto L36
        L14:
            boolean r3 = r2.isFrontliner
            if (r3 == 0) goto L26
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.nVMTx3 r3 = r2.logoutModel
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r0 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r0 = r0.getId()
            r3.logout(r0)
            goto L36
        L26:
            android.content.Intent r3 = new android.content.Intent
            android.content.Context r0 = r2.mContext
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.oifcQ2> r1 = vUK9P3.vj.teUXU7.ui.xL32i4.oifcQ2.class
            r3.<init>(r0, r1)
            r2.startActivity(r3)
            goto L36
        L33:
            r2.finish()
        L36:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.b0DWB4.onClick(android.view.View):void");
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
            r1.initIntent()
            r1.dzBDh8()
            r1.initModel()
            r1.lNRRb5()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.b0DWB4.onCreate(android.os.Bundle):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.b0DWB4.onDestroy():void");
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
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.b0DWB4.onEvent(vUK9P3.vj.teUXU7.jb6uj2.qZPyP4):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.b0DWB4.onStart():void");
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
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.iBLEt7.fqf1k6
    public void submitAmlaExamResponse(vUK9P3.vj.teUXU7.uGmoy8.sdGGU2 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.b0DWB4.submitAmlaExamResponse(vUK9P3.vj.teUXU7.uGmoy8.sdGGU2):void");
    }
}
