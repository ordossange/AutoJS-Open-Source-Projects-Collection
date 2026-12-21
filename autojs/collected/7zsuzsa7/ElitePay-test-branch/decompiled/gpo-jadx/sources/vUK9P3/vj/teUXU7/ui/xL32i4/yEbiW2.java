package vUK9P3.vj.teUXU7.ui.xL32i4;

import android.view.MotionEvent;
import android.widget.EditText;
import android.widget.TextView;
import ucu082.bbvhp7.ptVfJ6.yUUEw2;
import ucu082.yVE3a9.jcUT21;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.bs7GU3;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sjeWq8;
import vUK9P3.vj.teUXU7.uGmoy8.pfQix3;
import vUK9P3.vj.teUXU7.uGmoy8.vimbV9;
import vUK9P3.vj.teUXU7.uGmoy8.xL0qw7;

/* JADX INFO: loaded from: classes2.dex */
public class yEbiW2 extends zoLK42 implements bs7GU3.b3Esa9, sjeWq8.xRT3r2 {
    private vimbV9 cmMobilesBean;
    EditText etAccount;
    EditText etAmount;
    private bs7GU3 getFeeModel;
    private xL0qw7 product;
    private sjeWq8 searchCreditsModel;
    private pfQix3 transactionDetails;
    TextView tvAvailableCredit;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public yEbiW2() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yEbiW2.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean blYAh5() {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yEbiW2.blYAh5():boolean");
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
            java.lang.String r1 = "DDevG"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.io.Serializable r0 = r0.getSerializableExtra(r1)
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r0 = (vUK9P3.vj.teUXU7.uGmoy8.vimbV9) r0
            r2.cmMobilesBean = r0
            android.content.Intent r0 = r2.getIntent()
            java.lang.String r1 = "DDevZ"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.io.Serializable r0 = r0.getSerializableExtra(r1)
            vUK9P3.vj.teUXU7.uGmoy8.xL0qw7 r0 = (vUK9P3.vj.teUXU7.uGmoy8.xL0qw7) r0
            r2.product = r0
            vUK9P3.vj.teUXU7.uGmoy8.pfQix3 r0 = new vUK9P3.vj.teUXU7.uGmoy8.pfQix3
            r0.<init>()
            r2.transactionDetails = r0
            vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3 r0 = vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.getInstance()
            r0.init(r2)
            java.lang.String r0 = "DDevz"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r0 = vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.getStringValue(r0)
            if (r0 == 0) goto L4d
            java.lang.Class<vUK9P3.vj.teUXU7.uGmoy8.pfQix3> r1 = vUK9P3.vj.teUXU7.uGmoy8.pfQix3.class
            java.lang.Object r0 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.zv0fd4(r0, r1)
            vUK9P3.vj.teUXU7.uGmoy8.pfQix3 r0 = (vUK9P3.vj.teUXU7.uGmoy8.pfQix3) r0
            r2.transactionDetails = r0
        L4d:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.bs7GU3 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.bs7GU3
            r0.<init>(r2)
            r2.getFeeModel = r0
            r0.setGetFeeListener(r2)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sjeWq8 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sjeWq8
            r0.<init>(r2)
            r2.searchCreditsModel = r0
            r0.setSearchCreditListener(r2)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sjeWq8 r0 = r2.searchCreditsModel
            r0.iKNuM4()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yEbiW2.initIntent():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void vU1t54() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DDevh"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r1.setTitle(r0)
            java.lang.String r0 = "DDevp"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r1.setBtnNextTitle(r0)
            r0 = 2131296561(0x7f090131, float:1.8211042E38)
            android.view.View r0 = r1.findViewById(r0)
            android.widget.EditText r0 = (android.widget.EditText) r0
            r1.etAccount = r0
            r0 = 2131296566(0x7f090136, float:1.8211052E38)
            android.view.View r0 = r1.findViewById(r0)
            android.widget.EditText r0 = (android.widget.EditText) r0
            r1.etAmount = r0
            r0 = 2131297660(0x7f09057c, float:1.8213271E38)
            android.view.View r0 = r1.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r1.tvAvailableCredit = r0
            r1.z9VFi4()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yEbiW2.vU1t54():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void z9VFi4() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.uGmoy8.pfQix3 r0 = r2.transactionDetails
            if (r0 == 0) goto L1d
            android.widget.EditText r1 = r2.etAccount
            java.lang.String r0 = r0.getAccountNumber()
            r1.setText(r0)
            android.widget.EditText r0 = r2.etAmount
            vUK9P3.vj.teUXU7.uGmoy8.pfQix3 r1 = r2.transactionDetails
            java.lang.String r1 = r1.getAmount()
            r0.setText(r1)
        L1d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yEbiW2.z9VFi4():void");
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
    public void btnBottomOnclick() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.btnBottomOnclick()
            boolean r0 = r4.blYAh5()
            if (r0 == 0) goto L31
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.bs7GU3 r0 = r4.getFeeModel
            android.widget.EditText r1 = r4.etAmount
            android.text.Editable r1 = r1.getText()
            java.lang.String r1 = r1.toString()
            double r1 = java.lang.Double.parseDouble(r1)
            java.lang.String r1 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.bdyqi4(r1)
            vUK9P3.vj.teUXU7.uGmoy8.xL0qw7 r2 = r4.product
            java.lang.String r2 = r2.getName()
            java.lang.String r3 = "DDevd"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r0.o3JCm9(r1, r2, r3)
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yEbiW2.btnBottomOnclick():void");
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
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.bs7GU3.b3Esa9
    public void getFeeSuccessful(vUK9P3.vj.teUXU7.uGmoy8.nlhdR9 r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.uGmoy8.pfQix3 r0 = r3.transactionDetails
            if (r0 == 0) goto L63
            android.widget.EditText r1 = r3.etAccount
            android.text.Editable r1 = r1.getText()
            java.lang.String r1 = r1.toString()
            r0.setAccountNumber(r1)
            vUK9P3.vj.teUXU7.uGmoy8.pfQix3 r0 = r3.transactionDetails
            android.widget.EditText r1 = r3.etAmount
            android.text.Editable r1 = r1.getText()
            java.lang.String r1 = r1.toString()
            r0.vWi0g9(r1)
            vUK9P3.vj.teUXU7.uGmoy8.pfQix3 r0 = r3.transactionDetails
            java.lang.String r1 = r4.getConvenienceFee()
            double r1 = java.lang.Double.parseDouble(r1)
            java.lang.String r1 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.bdyqi4(r1)
            r0.setConvenienceFee(r1)
            vUK9P3.vj.teUXU7.uGmoy8.pfQix3 r0 = r3.transactionDetails
            java.lang.String r4 = r4.getTotalAmount()
            double r1 = java.lang.Double.parseDouble(r4)
            java.lang.String r4 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.bdyqi4(r1)
            r0.setTotalAmount(r4)
            vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3 r4 = vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.getInstance()
            vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3 r4 = r4.init(r3)
            com.google.gson.Gson r0 = new com.google.gson.Gson
            r0.<init>()
            vUK9P3.vj.teUXU7.uGmoy8.pfQix3 r1 = r3.transactionDetails
            java.lang.String r0 = r0.toJson(r1)
            java.lang.String r1 = "DDeva"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r4.putStringValue(r1, r0)
        L63:
            android.content.Intent r4 = new android.content.Intent
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.dg9n83> r0 = vUK9P3.vj.teUXU7.ui.xL32i4.dg9n83.class
            r4.<init>(r3, r0)
            java.lang.String r0 = "DDevS"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.vj.teUXU7.uGmoy8.xL0qw7 r1 = r3.product
            r4.putExtra(r0, r1)
            java.lang.String r0 = "DDevu"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r1 = r3.cmMobilesBean
            r4.putExtra(r0, r1)
            r3.startActivity(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yEbiW2.getFeeSuccessful(vUK9P3.vj.teUXU7.uGmoy8.nlhdR9):void");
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
            r1.initIntent()
            super.onCreate(r2)
            r1.vU1t54()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yEbiW2.onCreate(android.os.Bundle):void");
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
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sjeWq8.xRT3r2
    public void searchCreditSuccessful(vUK9P3.vj.teUXU7.uGmoy8.zH6Il1 r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.TextView r0 = r4.tvAvailableCredit
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "DDevc"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.<init>(r2)
            double r2 = r5.getCreditsBalance()
            java.lang.String r2 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.bdyqi4(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.setText(r1)
            r0 = 1
            android.text.InputFilter[] r0 = new android.text.InputFilter[r0]
            vUK9P3.vj.teUXU7.zQOAa7.vtrUj9 r1 = new vUK9P3.vj.teUXU7.zQOAa7.vtrUj9
            r1.<init>()
            double r2 = r5.getCreditsBalance()
            float r5 = (float) r2
            vUK9P3.vj.teUXU7.zQOAa7.vtrUj9 r5 = r1.setMAX_VALUE(r5)
            r1 = 0
            r0[r1] = r5
            android.widget.EditText r5 = r4.etAmount
            r5.setFilters(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yEbiW2.searchCreditSuccessful(vUK9P3.vj.teUXU7.uGmoy8.zH6Il1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sjeWq8.xRT3r2
    public void searchCreditfail() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yEbiW2.searchCreditfail():void");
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
            r0 = 2131493033(0x7f0c00a9, float:1.8609535E38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yEbiW2.setContentId():int");
    }
}
