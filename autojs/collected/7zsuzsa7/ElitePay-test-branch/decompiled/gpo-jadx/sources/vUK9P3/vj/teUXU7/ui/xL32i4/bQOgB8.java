package vUK9P3.vj.teUXU7.ui.xL32i4;

import android.os.Handler;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.List;
import ucu082.bbvhp7.ptVfJ6.yUUEw2;
import ucu082.yVE3a9.jcUT21;
import vUK9P3.cpB543.pWL1t3.goLTf9.sz3kN1;
import vUK9P3.vj.teUXU7.daLbx7.evWeA8;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.boxBt5;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sjeWq8;
import vUK9P3.vj.teUXU7.uGmoy8.bessU8;
import vUK9P3.vj.teUXU7.uGmoy8.vimbV9;
import vUK9P3.vj.teUXU7.uGmoy8.xL0qw7;
import vUK9P3.vj.teUXU7.uGmoy8.y9pFP0;
import vUK9P3.vj.teUXU7.ui.xMHqp8.fhFKB8;
import vUK9P3.vj.teUXU7.yU6WQ2.hy4ng8;

/* JADX INFO: loaded from: classes2.dex */
public class bQOgB8 extends sz3kN1<hy4ng8> implements View.OnClickListener, sjeWq8.xRT3r2, boxBt5.lAbww5 {
    private String alternateMobile;
    private evWeA8 collection;
    private vimbV9 custom;
    private ImageView iv_custom_photo;
    private String keyFrom;
    private Handler mHandler;
    private Runnable mRunnable;
    private List<bessU8> payorTypeList;
    private xL0qw7 product;
    private sjeWq8 searchCreditsModel;
    private fhFKB8 selectTypeDialogFragemnt;
    private bessU8 selectedPayorType;
    private boxBt5 sssBillerModel;
    private TextView tv_phone;
    private y9pFP0 validPRN;
    TextWatcher watcher;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public bQOgB8() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8$1 r0 = new vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8$1
            r0.<init>(r1)
            r1.watcher = r0
            vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8$2 r0 = new vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8$2
            r0.<init>(r1)
            r1.mHandler = r0
            vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8$$w5EQ72 r0 = new vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8$$w5EQ72
            r0.<init>(r1)
            r1.mRunnable = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.lang.Runnable access$000(vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8 r1) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8.access$000(vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8):java.lang.Runnable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ android.os.Handler access$100(vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8 r1) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8.access$100(vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8):android.os.Handler");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$200(vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.f7j2n5()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8.access$200(vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void c0gns3() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.bessU8> r2 = r4.payorTypeList
            if (r2 == 0) goto L2b
            java.util.Iterator r2 = r2.iterator()
        L17:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L2b
            java.lang.Object r3 = r2.next()
            vUK9P3.vj.teUXU7.uGmoy8.bessU8 r3 = (vUK9P3.vj.teUXU7.uGmoy8.bessU8) r3
            java.lang.String r3 = r3.getDescription()
            r1.add(r3)
            goto L17
        L2b:
            java.lang.String r2 = "DDeYr"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0.putSerializable(r2, r1)
            vUK9P3.vj.teUXU7.ui.xMHqp8.fhFKB8 r1 = new vUK9P3.vj.teUXU7.ui.xMHqp8.fhFKB8
            r1.<init>()
            r4.selectTypeDialogFragemnt = r1
            r1.setArguments(r0)
            vUK9P3.vj.teUXU7.ui.xMHqp8.fhFKB8 r0 = r4.selectTypeDialogFragemnt
            android.app.FragmentManager r1 = r4.getFragmentManager()
            java.lang.String r2 = "DDeYX"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0.show(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8.c0gns3():void");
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
            r0 = 2131296459(0x7f0900cb, float:1.8210835E38)
            android.view.View r0 = r4.findViewById(r0)
            vUK9P3.vj.teUXU7.daLbx7.evWeA8 r0 = (vUK9P3.vj.teUXU7.daLbx7.evWeA8) r0
            r4.collection = r0
            r0 = 2131297806(0x7f09060e, float:1.8213567E38)
            android.view.View r0 = r4.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r4.tv_phone = r0
            r0 = 2131296749(0x7f0901ed, float:1.8211423E38)
            android.view.View r0 = r4.findViewById(r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r4.iv_custom_photo = r0
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r0 = r4.custom
            if (r0 == 0) goto L51
            android.content.Context r0 = r4.mContext
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r1 = r4.custom
            java.lang.String r1 = r1.getCustomerImg()
            android.widget.ImageView r2 = r4.iv_custom_photo
            r3 = 2131165702(0x7f070206, float:1.7945629E38)
            vUK9P3.vj.teUXU7.zQOAa7.u90216.rh9UI1(r0, r1, r2, r3)
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r0 = r4.custom
            java.lang.String r0 = r0.getMobile()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L51
            android.widget.TextView r0 = r4.tv_phone
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r1 = r4.custom
            java.lang.String r1 = r1.getMobile()
            r0.setText(r1)
        L51:
            vUK9P3.vj.teUXU7.uGmoy8.xL0qw7 r0 = r4.product
            if (r0 == 0) goto L96
            vUK9P3.vj.teUXU7.daLbx7.evWeA8 r1 = r4.collection
            boolean r0 = r0.isFavorite()
            r1.setFlag(r0)
            vUK9P3.vj.teUXU7.daLbx7.evWeA8 r0 = r4.collection
            vUK9P3.vj.teUXU7.uGmoy8.xL0qw7 r1 = r4.product
            java.lang.String r1 = r1.getName()
            r0.setMarchantName(r1)
            vUK9P3.vj.teUXU7.daLbx7.evWeA8 r0 = r4.collection
            vUK9P3.vj.teUXU7.uGmoy8.xL0qw7 r1 = r4.product
            java.lang.String r1 = r1.getImg()
            r0.setMarchantImg(r1)
            vUK9P3.vj.teUXU7.daLbx7.evWeA8 r0 = r4.collection
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            vUK9P3.vj.teUXU7.uGmoy8.xL0qw7 r2 = r4.product
            int r2 = r2.getProductId()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = "DDeY9"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.setServiceId(r1)
        L96:
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.hy4ng8 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.hy4ng8) r0
            android.widget.EditText r0 = r0.etPrn
            android.text.TextWatcher r1 = r4.watcher
            r0.addTextChangedListener(r1)
            vUK9P3.vj.teUXU7.uGmoy8.y9pFP0 r0 = new vUK9P3.vj.teUXU7.uGmoy8.y9pFP0
            r0.<init>()
            r4.validPRN = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8.dzBDh8():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void f7j2n5() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.boxBt5 r0 = r3.sssBillerModel
            vUK9P3.vj.teUXU7.uGmoy8.xL0qw7 r1 = r3.product
            java.lang.String r1 = r1.getName()
            T extends androidx.databinding.ViewDataBinding r2 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.hy4ng8 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.hy4ng8) r2
            android.widget.EditText r2 = r2.etPrn
            android.text.Editable r2 = r2.getText()
            java.lang.String r2 = r2.toString()
            r0.validatePrn(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8.f7j2n5():void");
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
            java.lang.String r1 = "DDeYE"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.io.Serializable r0 = r0.getSerializableExtra(r1)
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r0 = (vUK9P3.vj.teUXU7.uGmoy8.vimbV9) r0
            r2.custom = r0
            android.content.Intent r0 = r2.getIntent()
            java.lang.String r1 = "DDeYA"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r0 = r0.getStringExtra(r1)
            r2.keyFrom = r0
            android.content.Intent r0 = r2.getIntent()
            java.lang.String r1 = "DDeY6"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.io.Serializable r0 = r0.getSerializableExtra(r1)
            vUK9P3.vj.teUXU7.uGmoy8.xL0qw7 r0 = (vUK9P3.vj.teUXU7.uGmoy8.xL0qw7) r0
            r2.product = r0
            android.content.Intent r0 = r2.getIntent()
            java.lang.String r1 = "DDeY5"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r0 = r0.getStringExtra(r1)
            r2.alternateMobile = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8.initIntent():void");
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
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sjeWq8 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sjeWq8
            r0.<init>(r1)
            r1.searchCreditsModel = r0
            r0.iKNuM4()
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.boxBt5 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.boxBt5
            r0.<init>(r1)
            r1.sssBillerModel = r0
            r0.getPayorType()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8.initModel():void");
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
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sjeWq8 r0 = r1.searchCreditsModel
            r0.setSearchCreditListener(r1)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.boxBt5 r0 = r1.sssBillerModel
            r0.setProvinceListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.hy4ng8 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.hy4ng8) r0
            android.widget.ImageView r0 = r0.back
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.hy4ng8 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.hy4ng8) r0
            android.widget.EditText r0 = r0.payorType
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.hy4ng8 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.hy4ng8) r0
            android.widget.ImageView r0 = r0.ivIdType
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.hy4ng8 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.hy4ng8) r0
            android.widget.TextView r0 = r0.btnNext
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.hy4ng8 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.hy4ng8) r0
            android.widget.TextView r0 = r0.btnGen
            r0.setOnClickListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8.lNRRb5():void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8.generatePrnResponse(vUK9P3.vj.teUXU7.uGmoy8.vJdR07):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8.getAmountResponse(java.util.List):void");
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
            r0 = 2131493039(0x7f0c00af, float:1.8609547E38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8.getLayoutId():int");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8.getMembershipTypeResponse(java.util.List):void");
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
    public void getPayorTypeResponse(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.bessU8> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.payorTypeList = r4
            java.util.Iterator r4 = r4.iterator()
        Lb:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L47
            java.lang.Object r0 = r4.next()
            vUK9P3.vj.teUXU7.uGmoy8.bessU8 r0 = (vUK9P3.vj.teUXU7.uGmoy8.bessU8) r0
            java.lang.String r1 = r0.getDescription()
            java.lang.String r2 = "DDeYH"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            boolean r1 = r1.equalsIgnoreCase(r2)
            if (r1 != 0) goto L37
            java.lang.String r1 = r0.getDescription()
            java.lang.String r2 = "DDeYK"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            boolean r1 = r1.equalsIgnoreCase(r2)
            if (r1 == 0) goto Lb
        L37:
            r3.selectedPayorType = r0
            T extends androidx.databinding.ViewDataBinding r1 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.hy4ng8 r1 = (vUK9P3.vj.teUXU7.yU6WQ2.hy4ng8) r1
            android.widget.EditText r1 = r1.payorType
            java.lang.String r0 = r0.getDescription()
            r1.setText(r0)
            goto Lb
        L47:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8.getPayorTypeResponse(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$new$0$com-vj-gcashperaoutlet-ui-activity-SSSPayorTypeActivity, reason: not valid java name */
    /* synthetic */ void m1748xef98a880() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8.m1748xef98a880():void");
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
    public void onClick(android.view.View r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r5 = r5.getId()
            java.lang.String r0 = "DDeYJ"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = "DDeY4"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r2 = "DDeYw"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            switch(r5) {
                case 2131296382: goto La8;
                case 2131296412: goto L8e;
                case 2131296413: goto L20;
                default: goto L1e;
            }
        L1e:
            goto Lab
        L20:
            android.content.Intent r5 = new android.content.Intent
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.atSEX9> r3 = vUK9P3.vj.teUXU7.ui.xL32i4.atSEX9.class
            r5.<init>(r4, r3)
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r3 = r4.custom
            r5.putExtra(r2, r3)
            vUK9P3.vj.teUXU7.uGmoy8.xL0qw7 r2 = r4.product
            r5.putExtra(r1, r2)
            com.google.gson.Gson r1 = new com.google.gson.Gson
            r1.<init>()
            vUK9P3.vj.teUXU7.uGmoy8.y9pFP0 r2 = r4.validPRN
            java.lang.String r1 = r1.toJson(r2)
            java.lang.String r2 = "DDeY1"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r5.putExtra(r2, r1)
            com.google.gson.Gson r1 = new com.google.gson.Gson
            r1.<init>()
            vUK9P3.vj.teUXU7.uGmoy8.bessU8 r2 = r4.selectedPayorType
            java.lang.String r1 = r1.toJson(r2)
            java.lang.String r2 = "DDeYR"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r5.putExtra(r2, r1)
            java.lang.String r1 = r4.alternateMobile
            r5.putExtra(r0, r1)
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.hy4ng8 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.hy4ng8) r0
            android.widget.EditText r0 = r0.payorType
            android.text.Editable r0 = r0.getText()
            int r0 = r0.length()
            if (r0 != 0) goto L78
            java.lang.String r5 = "DDeYW"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            r4.sF5qg6(r5)
            goto Lab
        L78:
            vUK9P3.vj.teUXU7.uGmoy8.y9pFP0 r0 = r4.validPRN
            java.lang.String r0 = r0.getEenum()
            if (r0 != 0) goto L8a
            java.lang.String r5 = "DDeYU"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            r4.sF5qg6(r5)
            goto Lab
        L8a:
            r4.startActivity(r5)
            goto Lab
        L8e:
            android.content.Intent r5 = new android.content.Intent
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.e9SO99> r3 = vUK9P3.vj.teUXU7.ui.xL32i4.e9SO99.class
            r5.<init>(r4, r3)
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r3 = r4.custom
            r5.putExtra(r2, r3)
            vUK9P3.vj.teUXU7.uGmoy8.xL0qw7 r2 = r4.product
            r5.putExtra(r1, r2)
            java.lang.String r1 = r4.alternateMobile
            r5.putExtra(r0, r1)
            r4.startActivity(r5)
            goto Lab
        La8:
            r4.finish()
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8.onClick(android.view.View):void");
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
            r1.initIntent()
            r1.dzBDh8()
            r1.initModel()
            r1.lNRRb5()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8.onCreate(android.os.Bundle):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8.onDestroy():void");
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
    public void onEvent(vUK9P3.vj.teUXU7.jb6uj2.qZPyP4 r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.getEventType()
            r1 = 10033(0x2731, float:1.4059E-41)
            if (r0 == r1) goto Le
            goto L40
        Le:
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.hy4ng8 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.hy4ng8) r0
            android.widget.EditText r0 = r0.payorType
            vUK9P3.vj.teUXU7.jb6uj2.lH4VU1 r5 = (vUK9P3.vj.teUXU7.jb6uj2.lH4VU1) r5
            java.lang.String r1 = r5.getType()
            r0.setText(r1)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.bessU8> r0 = r4.payorTypeList
            java.util.Iterator r0 = r0.iterator()
        L23:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L40
            java.lang.Object r1 = r0.next()
            vUK9P3.vj.teUXU7.uGmoy8.bessU8 r1 = (vUK9P3.vj.teUXU7.uGmoy8.bessU8) r1
            java.lang.String r2 = r5.getType()
            java.lang.String r3 = r1.getDescription()
            boolean r2 = r2.equalsIgnoreCase(r3)
            if (r2 == 0) goto L23
            r4.selectedPayorType = r1
            goto L23
        L40:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8.onEvent(vUK9P3.vj.teUXU7.jb6uj2.qZPyP4):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8.onStart():void");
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
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.hy4ng8 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.hy4ng8) r0
            android.widget.TextView r0 = r0.tvMaxAmount
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "DDeYf"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.<init>(r2)
            double r2 = r5.getCreditsBalance()
            java.lang.String r5 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.bdyqi4(r2)
            java.lang.StringBuilder r5 = r1.append(r5)
            java.lang.String r5 = r5.toString()
            r0.setText(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8.searchCreditSuccessful(vUK9P3.vj.teUXU7.uGmoy8.zH6Il1):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8.searchCreditfail():void");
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
    public void transactResponse(vUK9P3.vj.teUXU7.uGmoy8.l7ly25 r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8.transactResponse(vUK9P3.vj.teUXU7.uGmoy8.l7ly25):void");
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
    public void validatePRNResponse(vUK9P3.vj.teUXU7.uGmoy8.y9pFP0 r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 == 0) goto L5a
            r3.validPRN = r4
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.hy4ng8 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.hy4ng8) r0
            android.widget.EditText r0 = r0.etMembersName
            java.lang.String r1 = r4.getEename()
            r0.setText(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.hy4ng8 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.hy4ng8) r0
            android.widget.EditText r0 = r0.etAccountNumber
            java.lang.String r1 = r4.getEenum()
            r0.setText(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.hy4ng8 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.hy4ng8) r0
            android.widget.EditText r0 = r0.tvCalendar5
            java.lang.String r1 = r4.getAppmofrom()
            java.lang.String r1 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.a01Xs8(r1)
            r0.setText(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.hy4ng8 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.hy4ng8) r0
            android.widget.EditText r0 = r0.tvCalendar4
            java.lang.String r1 = r4.getAppmoto()
            java.lang.String r1 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.a01Xs8(r1)
            r0.setText(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.hy4ng8 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.hy4ng8) r0
            android.widget.EditText r0 = r0.etTotalAmount
            java.lang.String r4 = r4.getAmount()
            double r1 = java.lang.Double.parseDouble(r4)
            java.lang.String r4 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.bdyqi4(r1)
            r0.setText(r4)
        L5a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bQOgB8.validatePRNResponse(vUK9P3.vj.teUXU7.uGmoy8.y9pFP0):void");
    }
}
