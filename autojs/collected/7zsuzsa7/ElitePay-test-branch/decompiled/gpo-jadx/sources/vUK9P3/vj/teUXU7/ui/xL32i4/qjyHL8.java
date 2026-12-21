package vUK9P3.vj.teUXU7.ui.xL32i4;

import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.TextView;
import ucu082.bbvhp7.ptVfJ6.yUUEw2;
import ucu082.yVE3a9.jcUT21;
import vUK9P3.vj.teUXU7.daLbx7.evWeA8;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.boxBt5;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.bs7GU3;
import vUK9P3.vj.teUXU7.uGmoy8.bessU8;
import vUK9P3.vj.teUXU7.uGmoy8.vimbV9;
import vUK9P3.vj.teUXU7.uGmoy8.xL0qw7;
import vUK9P3.vj.teUXU7.uGmoy8.y9pFP0;

/* JADX INFO: loaded from: classes2.dex */
public class qjyHL8 extends zoLK42 implements boxBt5.lAbww5 {
    private String alternateMobile;
    private evWeA8 collection;
    private vimbV9 custom;
    private bs7GU3 getFeeModel;
    private boolean isGeneratedPrn;
    private ImageView iv_custom_photo;
    private String paymentMode;
    private bessU8 payorType;
    private y9pFP0 prn;
    private xL0qw7 product;
    private boxBt5 sssBillerModel;
    private TextView tvAccountNumber;
    private TextView tvApplicablePeriod;
    private TextView tvBillAmount;
    private TextView tvConvenienceFee;
    private TextView tvMemberName;
    private TextView tvMonthlyContribution;
    private TextView tvPaymentMode;
    private TextView tvPayorType;
    private TextView tvPrn;
    private TextView tvTotalAmount;
    private TextView tv_phone;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public qjyHL8() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = 0
            r1.isGeneratedPrn = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.qjyHL8.<init>():void");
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
            Method dump skipped, instruction units count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.qjyHL8.dzBDh8():void");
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
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Intent r0 = r3.getIntent()
            java.lang.String r1 = "DDeAf"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.io.Serializable r1 = r0.getSerializableExtra(r1)
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r1 = (vUK9P3.vj.teUXU7.uGmoy8.vimbV9) r1
            r3.custom = r1
            java.lang.String r1 = "DDeAG"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.io.Serializable r1 = r0.getSerializableExtra(r1)
            vUK9P3.vj.teUXU7.uGmoy8.xL0qw7 r1 = (vUK9P3.vj.teUXU7.uGmoy8.xL0qw7) r1
            r3.product = r1
            java.lang.String r1 = "DDeAZ"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r1 = r0.getStringExtra(r1)
            r3.paymentMode = r1
            java.lang.String r1 = "DDeAz"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r1 = r0.getStringExtra(r1)
            java.lang.Class<vUK9P3.vj.teUXU7.uGmoy8.bessU8> r2 = vUK9P3.vj.teUXU7.uGmoy8.bessU8.class
            java.lang.Object r1 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.zv0fd4(r1, r2)
            vUK9P3.vj.teUXU7.uGmoy8.bessU8 r1 = (vUK9P3.vj.teUXU7.uGmoy8.bessU8) r1
            r3.payorType = r1
            java.lang.String r1 = "DDeAh"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r1 = r0.getStringExtra(r1)
            java.lang.Class<vUK9P3.vj.teUXU7.uGmoy8.y9pFP0> r2 = vUK9P3.vj.teUXU7.uGmoy8.y9pFP0.class
            java.lang.Object r1 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.zv0fd4(r1, r2)
            vUK9P3.vj.teUXU7.uGmoy8.y9pFP0 r1 = (vUK9P3.vj.teUXU7.uGmoy8.y9pFP0) r1
            r3.prn = r1
            java.lang.String r1 = "DDeAp"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r2 = 0
            boolean r1 = r0.getBooleanExtra(r1, r2)
            r3.isGeneratedPrn = r1
            java.lang.String r1 = "DDeAy"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r0 = r0.getStringExtra(r1)
            r3.alternateMobile = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.qjyHL8.initIntent():void");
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
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.boxBt5 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.boxBt5
            r0.<init>(r1)
            r1.sssBillerModel = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.qjyHL8.initModel():void");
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
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.boxBt5 r0 = r1.sssBillerModel
            r0.setProvinceListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kCLkb9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kCLkb9) r0
            android.widget.TextView r0 = r0.btnNext
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kCLkb9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kCLkb9) r0
            android.widget.ImageView r0 = r0.back
            r0.setOnClickListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.qjyHL8.lNRRb5():void");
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
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.boxBt5.lAbww5
    public void generatePrnResponse(vUK9P3.vj.teUXU7.uGmoy8.vJdR07 r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.qjyHL8.generatePrnResponse(vUK9P3.vj.teUXU7.uGmoy8.vJdR07):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.boxBt5.lAbww5
    public void getAmountResponse(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.sp9Ss9> r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.qjyHL8.getAmountResponse(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.boxBt5.lAbww5
    public void getMembershipTypeResponse(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.jMvM04> r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.qjyHL8.getMembershipTypeResponse(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.boxBt5.lAbww5
    public void getPayorTypeResponse(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.bessU8> r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.qjyHL8.getPayorTypeResponse(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.ui.xL32i4.zoLK42, android.view.View.OnClickListener
    public void onClick(android.view.View r10) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r10 = r10.getId()
            r0 = 2131296382(0x7f09007e, float:1.821068E38)
            if (r10 == r0) goto L14
            r0 = 2131296413(0x7f09009d, float:1.8210742E38)
            if (r10 == r0) goto L17
            goto L36
        L14:
            r9.finish()
        L17:
            boolean r10 = r9.isGeneratedPrn
            if (r10 == 0) goto L27
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.boxBt5 r10 = r9.sssBillerModel
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r0 = r9.custom
            vUK9P3.vj.teUXU7.uGmoy8.xL0qw7 r1 = r9.product
            vUK9P3.vj.teUXU7.uGmoy8.y9pFP0 r2 = r9.prn
            r10.transactGeneratedPrn(r0, r1, r2)
            goto L36
        L27:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.boxBt5 r3 = r9.sssBillerModel
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r4 = r9.custom
            vUK9P3.vj.teUXU7.uGmoy8.xL0qw7 r5 = r9.product
            java.lang.String r6 = r9.paymentMode
            vUK9P3.vj.teUXU7.uGmoy8.bessU8 r7 = r9.payorType
            vUK9P3.vj.teUXU7.uGmoy8.y9pFP0 r8 = r9.prn
            r3.transactSSS(r4, r5, r6, r7, r8)
        L36:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.qjyHL8.onClick(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.ui.xL32i4.zoLK42, vUK9P3.cpB543.pWL1t3.goLTf9.sz3kN1, vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.qjyHL8.onCreate(android.os.Bundle):void");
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
    @Override // vUK9P3.vj.teUXU7.ui.xL32i4.zoLK42
    protected int setContentId() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2131493037(0x7f0c00ad, float:1.8609543E38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.qjyHL8.setContentId():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.boxBt5.lAbww5
    public void transactResponse(vUK9P3.vj.teUXU7.uGmoy8.l7ly25 r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r5 == 0) goto L9a
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.yxZTc5> r1 = vUK9P3.vj.teUXU7.ui.xL32i4.yxZTc5.class
            r0.<init>(r4, r1)
            java.lang.String r1 = "DDeAk"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r2 = r4.custom
            r0.putExtra(r1, r2)
            java.lang.String r1 = "DDeAg"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            vUK9P3.vj.teUXU7.uGmoy8.xL0qw7 r2 = r4.product
            r0.putExtra(r1, r2)
            java.lang.String r1 = "DDeAd"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r2 = r4.paymentMode
            r0.putExtra(r1, r2)
            com.google.gson.Gson r1 = new com.google.gson.Gson
            r1.<init>()
            vUK9P3.vj.teUXU7.uGmoy8.y9pFP0 r2 = r4.prn
            java.lang.String r1 = r1.toJson(r2)
            java.lang.String r2 = "DDeAa"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0.putExtra(r2, r1)
            java.lang.String r1 = "DDeAS"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r2 = r4.alternateMobile
            r0.putExtra(r1, r2)
            boolean r1 = r4.isGeneratedPrn
            java.lang.String r2 = "DDeAu"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            if (r1 == 0) goto L77
            vUK9P3.vj.teUXU7.uGmoy8.bessU8 r1 = new vUK9P3.vj.teUXU7.uGmoy8.bessU8
            r1.<init>()
            r4.payorType = r1
            java.lang.String r3 = "DDeAc"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r1.setDescription(r3)
            com.google.gson.Gson r1 = new com.google.gson.Gson
            r1.<init>()
            vUK9P3.vj.teUXU7.uGmoy8.bessU8 r3 = r4.payorType
            java.lang.String r1 = r1.toJson(r3)
            r0.putExtra(r2, r1)
            goto L85
        L77:
            com.google.gson.Gson r1 = new com.google.gson.Gson
            r1.<init>()
            vUK9P3.vj.teUXU7.uGmoy8.bessU8 r3 = r4.payorType
            java.lang.String r1 = r1.toJson(r3)
            r0.putExtra(r2, r1)
        L85:
            com.google.gson.Gson r1 = new com.google.gson.Gson
            r1.<init>()
            java.lang.String r5 = r1.toJson(r5)
            java.lang.String r1 = "DDeAO"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.putExtra(r1, r5)
            r4.startActivity(r0)
        L9a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.qjyHL8.transactResponse(vUK9P3.vj.teUXU7.uGmoy8.l7ly25):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.boxBt5.lAbww5
    public void validatePRNResponse(vUK9P3.vj.teUXU7.uGmoy8.y9pFP0 r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.qjyHL8.validatePRNResponse(vUK9P3.vj.teUXU7.uGmoy8.y9pFP0):void");
    }
}
