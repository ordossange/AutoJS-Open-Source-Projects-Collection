package vUK9P3.vj.teUXU7.ui.xL32i4;

import android.view.MotionEvent;
import android.view.View;
import ucu082.bbvhp7.ptVfJ6.yUUEw2;
import ucu082.yVE3a9.jcUT21;
import vUK9P3.cpB543.pWL1t3.goLTf9.sz3kN1;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vusEs8;
import vUK9P3.vj.teUXU7.uGmoy8.bessU8;
import vUK9P3.vj.teUXU7.uGmoy8.l7ly25;
import vUK9P3.vj.teUXU7.uGmoy8.vimbV9;
import vUK9P3.vj.teUXU7.uGmoy8.xL0qw7;
import vUK9P3.vj.teUXU7.uGmoy8.y9pFP0;
import vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3;

/* JADX INFO: loaded from: classes2.dex */
public class yxZTc5 extends sz3kN1<gr6OH3> implements View.OnClickListener, vusEs8.vU33J5 {
    private vusEs8 checkCustomStatusModel;
    private vimbV9 custom;
    private String paymentMode;
    private bessU8 payorType;
    private y9pFP0 prn;
    private xL0qw7 product;
    private l7ly25 transactResponse;
    private String type;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public yxZTc5() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yxZTc5.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void checkPermission() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DDex4"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            int r1 = androidx.core.content.ContextCompat.checkSelfPermission(r4, r0)
            r2 = -1
            if (r1 != r2) goto L3d
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r1 < r2) goto L48
            r1 = 4
            java.lang.String[] r1 = new java.lang.String[r1]
            r2 = 0
            r1[r2] = r0
            r0 = 1
            java.lang.String r2 = "DDexw"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1[r0] = r2
            java.lang.String r0 = "DDex1"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r2 = 2
            r1[r2] = r0
            r0 = 3
            java.lang.String r3 = "DDexR"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r1[r0] = r3
            androidx.core.app.ActivityCompat.requestPermissions(r4, r1, r2)
            return
        L3d:
            android.content.Context r0 = r4.mContext
            T extends androidx.databinding.ViewDataBinding r1 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r1 = (vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3) r1
            android.widget.LinearLayout r1 = r1.llRoot
            vUK9P3.vj.teUXU7.kGX9x2.z0TE32.pbh6o0(r0, r1)
        L48:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yxZTc5.checkPermission():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void close() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.cTtd05> r1 = vUK9P3.vj.teUXU7.ui.xL32i4.cTtd05.class
            r0.<init>(r2, r1)
            r2.startActivity(r0)
            org.greenrobot.eventbus.EventBus r0 = org.greenrobot.eventbus.EventBus.getDefault()
            vUK9P3.vj.teUXU7.jb6uj2.e9KMf8 r1 = new vUK9P3.vj.teUXU7.jb6uj2.e9KMf8
            r1.<init>()
            r0.post(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yxZTc5.close():void");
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
            Method dump skipped, instruction units count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yxZTc5.dzBDh8():void");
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
            java.lang.String r1 = "DDexz"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.io.Serializable r1 = r0.getSerializableExtra(r1)
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r1 = (vUK9P3.vj.teUXU7.uGmoy8.vimbV9) r1
            r3.custom = r1
            java.lang.String r1 = "DDexh"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.io.Serializable r1 = r0.getSerializableExtra(r1)
            vUK9P3.vj.teUXU7.uGmoy8.xL0qw7 r1 = (vUK9P3.vj.teUXU7.uGmoy8.xL0qw7) r1
            r3.product = r1
            java.lang.String r1 = "DDexp"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r1 = r0.getStringExtra(r1)
            r3.paymentMode = r1
            java.lang.String r1 = "DDexy"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r1 = r0.getStringExtra(r1)
            java.lang.Class<vUK9P3.vj.teUXU7.uGmoy8.bessU8> r2 = vUK9P3.vj.teUXU7.uGmoy8.bessU8.class
            java.lang.Object r1 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.zv0fd4(r1, r2)
            vUK9P3.vj.teUXU7.uGmoy8.bessU8 r1 = (vUK9P3.vj.teUXU7.uGmoy8.bessU8) r1
            r3.payorType = r1
            java.lang.String r1 = "DDexl"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r1 = r0.getStringExtra(r1)
            java.lang.Class<vUK9P3.vj.teUXU7.uGmoy8.y9pFP0> r2 = vUK9P3.vj.teUXU7.uGmoy8.y9pFP0.class
            java.lang.Object r1 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.zv0fd4(r1, r2)
            vUK9P3.vj.teUXU7.uGmoy8.y9pFP0 r1 = (vUK9P3.vj.teUXU7.uGmoy8.y9pFP0) r1
            r3.prn = r1
            java.lang.String r1 = "DDexq"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r0 = r0.getStringExtra(r1)
            java.lang.Class<vUK9P3.vj.teUXU7.uGmoy8.l7ly25> r1 = vUK9P3.vj.teUXU7.uGmoy8.l7ly25.class
            java.lang.Object r0 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.zv0fd4(r0, r1)
            vUK9P3.vj.teUXU7.uGmoy8.l7ly25 r0 = (vUK9P3.vj.teUXU7.uGmoy8.l7ly25) r0
            r3.transactResponse = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yxZTc5.initIntent():void");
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
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vusEs8 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vusEs8
            r0.<init>(r1)
            r1.checkCustomStatusModel = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yxZTc5.initModel():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void kCCZF7() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r0 = r3.custom
            java.lang.String r0 = r0.getCustomerName()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r1 = 0
            if (r0 != 0) goto L3a
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3) r0
            android.widget.TextView r0 = r0.tvPhone
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r2 = r3.custom
            java.lang.String r2 = r2.getCustomerName()
            r0.setText(r2)
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3) r0
            android.widget.TextView r0 = r0.tvName
            r0.setVisibility(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3) r0
            android.widget.TextView r0 = r0.tvName
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r1 = r3.custom
            java.lang.String r1 = r1.getMobile()
            r0.setText(r1)
            goto L6e
        L3a:
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3) r0
            android.widget.TextView r0 = r0.tvSaveProfile
            r0.setVisibility(r1)
            vUK9P3.vj.teUXU7.uGmoy8.l7ly25 r0 = r3.transactResponse
            java.lang.Boolean r0 = r0.getDpa()
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L5f
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3) r0
            android.widget.TextView r0 = r0.tvPhone
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r1 = r3.custom
            java.lang.String r1 = r1.getMobile()
            r0.setText(r1)
            goto L6e
        L5f:
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3) r0
            android.widget.TextView r0 = r0.tvPhone
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r1 = r3.custom
            java.lang.String r1 = r1.getMobile()
            r0.setText(r1)
        L6e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yxZTc5.kCCZF7():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void kxllm1(int r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3) r0
            android.widget.TextView r0 = r0.tvTransactionNum
            android.content.res.Resources r1 = r2.getResources()
            int r3 = r1.getColor(r3)
            r0.setTextColor(r3)
            T extends androidx.databinding.ViewDataBinding r3 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r3 = (vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3) r3
            android.widget.TextView r3 = r3.date
            android.content.res.Resources r0 = r2.getResources()
            int r0 = r0.getColor(r4)
            r3.setTextColor(r0)
            T extends androidx.databinding.ViewDataBinding r3 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r3 = (vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3) r3
            android.widget.TextView r3 = r3.time
            android.content.res.Resources r0 = r2.getResources()
            int r0 = r0.getColor(r4)
            r3.setTextColor(r0)
            T extends androidx.databinding.ViewDataBinding r3 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r3 = (vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3) r3
            android.widget.TextView r3 = r3.customDetail
            android.content.res.Resources r0 = r2.getResources()
            int r0 = r0.getColor(r4)
            r3.setTextColor(r0)
            T extends androidx.databinding.ViewDataBinding r3 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r3 = (vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3) r3
            android.widget.TextView r3 = r3.tvPayorType
            android.content.res.Resources r0 = r2.getResources()
            int r0 = r0.getColor(r4)
            r3.setTextColor(r0)
            T extends androidx.databinding.ViewDataBinding r3 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r3 = (vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3) r3
            android.widget.TextView r3 = r3.tvBiller
            android.content.res.Resources r0 = r2.getResources()
            int r0 = r0.getColor(r4)
            r3.setTextColor(r0)
            T extends androidx.databinding.ViewDataBinding r3 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r3 = (vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3) r3
            android.widget.TextView r3 = r3.tvAmount
            android.content.res.Resources r0 = r2.getResources()
            int r4 = r0.getColor(r4)
            r3.setTextColor(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yxZTc5.kxllm1(int, int):void");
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
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vusEs8 r0 = r1.checkCustomStatusModel
            r0.setCustomStatusListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3) r0
            android.widget.TextView r0 = r0.tvSaveProfile
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3) r0
            android.widget.TextView r0 = r0.save
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3) r0
            android.widget.TextView r0 = r0.print
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3) r0
            android.widget.TextView r0 = r0.close
            r0.setOnClickListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yxZTc5.lNRRb5():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void oaP6E7(java.lang.String r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L3c
            java.lang.String r0 = "DDexk"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L24
            r0 = 2131034234(0x7f05007a, float:1.767898E38)
            r1 = 2131165713(0x7f070211, float:1.794565E38)
            r2 = 2131165354(0x7f0700aa, float:1.7944923E38)
            r3.setStatus(r4, r2, r0, r1)
            goto L3c
        L24:
            java.lang.String r0 = "DDexg"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L3c
            r0 = 2131034231(0x7f050077, float:1.7678974E38)
            r1 = 2131165709(0x7f07020d, float:1.7945643E38)
            r2 = 2131165368(0x7f0700b8, float:1.7944951E38)
            r3.setStatus(r4, r2, r0, r1)
        L3c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yxZTc5.oaP6E7(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void qixov3(java.lang.String r4) {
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
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2> r2 = vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.class
            r0.<init>(r1, r2)
            java.lang.String r1 = "DDexr"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r2 = "DDexX"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0.putExtra(r1, r2)
            java.lang.String r1 = "DDexH"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.putExtra(r1, r2)
            java.lang.String r1 = "DDexK"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.putExtra(r1, r4)
            java.lang.String r4 = "DDexJ"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            r1 = 1
            r0.putExtra(r4, r1)
            r3.startActivity(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yxZTc5.qixov3(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void sWWt32(java.lang.String r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.uGmoy8.l7ly25 r0 = r3.transactResponse
            java.lang.String r0 = r0.getTransactionType()
            r3.type = r0
            android.content.Intent r0 = new android.content.Intent
            android.content.Context r1 = r3.mContext
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.pidTD4> r2 = vUK9P3.vj.teUXU7.ui.xL32i4.pidTD4.class
            r0.<init>(r1, r2)
            java.lang.String r1 = "DDexW"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.putExtra(r1, r4)
            java.lang.String r4 = "DDexU"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r1 = r3.custom
            r0.putExtra(r4, r1)
            java.lang.String r4 = "DDexf"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            java.lang.String r1 = "DDexG"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.putExtra(r4, r1)
            java.lang.String r4 = "DDexZ"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            java.lang.String r1 = r3.type
            r0.putExtra(r4, r1)
            r3.startActivity(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yxZTc5.sWWt32(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setStatus(java.lang.String r2, int r3, int r4, int r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3) r0
            android.widget.TextView r0 = r0.status
            r0.setText(r2)
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3) r2
            android.widget.TextView r2 = r2.status
            r2.setBackgroundResource(r3)
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3) r2
            android.widget.TextView r2 = r2.status
            android.content.res.Resources r3 = r1.getResources()
            int r3 = r3.getColor(r4)
            r2.setTextColor(r3)
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3) r2
            android.widget.ImageView r2 = r2.ivStatus
            r2.setImageResource(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yxZTc5.setStatus(java.lang.String, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vusEs8.vU33J5
    public void checkCustomStatusSuccessful(vUK9P3.vj.teUXU7.uGmoy8.vVAZC0 r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DDexd"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r3.getCustomerStatus()
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L6b
            java.lang.String r0 = "DDexa"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r3.getCustomerStatus()
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L6b
            java.lang.String r0 = "DDexS"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r3 = r3.getCustomerStatus()
            boolean r3 = r0.equalsIgnoreCase(r3)
            if (r3 == 0) goto L36
            goto L6b
        L36:
            android.content.Intent r3 = new android.content.Intent
            android.content.Context r0 = r2.mContext
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2> r1 = vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.class
            r3.<init>(r0, r1)
            java.lang.String r0 = "DDexu"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = "DDexc"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r3.putExtra(r0, r1)
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r0 = r2.custom
            java.lang.String r0 = r0.getMobile()
            java.lang.String r1 = "DDexO"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r3.putExtra(r1, r0)
            java.lang.String r0 = "DDexo"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r1 = 1
            r3.putExtra(r0, r1)
            r2.startActivity(r3)
            goto L74
        L6b:
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r3 = r2.custom
            java.lang.String r3 = r3.getMobile()
            r2.sWWt32(r3)
        L74:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yxZTc5.checkCustomStatusSuccessful(vUK9P3.vj.teUXU7.uGmoy8.vVAZC0):void");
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
            r0 = 2131493041(0x7f0c00b1, float:1.860955E38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yxZTc5.getLayoutId():int");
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
            r1.close()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yxZTc5.onBackPressed():void");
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
            switch(r3) {
                case 2131296456: goto L4e;
                case 2131297239: goto L32;
                case 2131297419: goto L1f;
                case 2131297834: goto Ld;
                default: goto Lc;
            }
        Lc:
            goto L51
        Ld:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vusEs8 r3 = r2.checkCustomStatusModel
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r0 = r2.custom
            java.lang.String r0 = r0.getMobile()
            java.lang.String r1 = "DDexi"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r3.checkCustomStatus(r0, r1)
            goto L51
        L1f:
            T extends androidx.databinding.ViewDataBinding r3 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r3 = (vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3) r3
            android.widget.RelativeLayout r3 = r3.rlRoot
            vUK9P3.vj.teUXU7.zQOAa7.hTSOg1.cBZrl1(r2, r3)
            java.lang.String r3 = "DDexC"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r2.sF5qg6(r3)
            goto L51
        L32:
            r3 = 2131034161(0x7f050031, float:1.7678832E38)
            r2.kxllm1(r3, r3)
            int r3 = android.os.Build.VERSION.SDK_INT
            r0 = 31
            if (r3 < r0) goto L42
            r2.checkPermission()
            goto L51
        L42:
            android.content.Context r3 = r2.mContext
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3) r0
            android.widget.LinearLayout r0 = r0.llRoot
            vUK9P3.vj.teUXU7.kGX9x2.z0TE32.pbh6o0(r3, r0)
            goto L51
        L4e:
            r2.close()
        L51:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yxZTc5.onClick(android.view.View):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yxZTc5.onCreate(android.os.Bundle):void");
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
            r2 = 2131820630(0x7f110056, float:1.927398E38)
            java.lang.String r2 = r1.getString(r2)
            r1.sF5qg6(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yxZTc5.onEasyPermissionDenied(int, java.lang.String[]):void");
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
            android.content.Context r2 = r1.mContext
            T extends androidx.databinding.ViewDataBinding r3 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r3 = (vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3) r3
            android.widget.LinearLayout r3 = r3.llRoot
            vUK9P3.vj.teUXU7.kGX9x2.z0TE32.pbh6o0(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yxZTc5.onEasyPermissionGranted(int, java.lang.String[]):void");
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
    public void onEvent(vUK9P3.vj.teUXU7.jb6uj2.qZPyP4 r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.getEventType()
            r1 = 10006(0x2716, float:1.4021E-41)
            if (r0 == r1) goto Le
            goto L47
        Le:
            vUK9P3.vj.teUXU7.jb6uj2.he3W08 r3 = (vUK9P3.vj.teUXU7.jb6uj2.he3W08) r3
            java.lang.String r3 = r3.getName()
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L47
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3) r0
            android.widget.TextView r0 = r0.tvSaveProfile
            r1 = 8
            r0.setVisibility(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3) r0
            android.widget.TextView r0 = r0.tvPhone
            r0.setText(r3)
            T extends androidx.databinding.ViewDataBinding r3 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r3 = (vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3) r3
            android.widget.TextView r3 = r3.tvName
            r0 = 0
            r3.setVisibility(r0)
            T extends androidx.databinding.ViewDataBinding r3 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r3 = (vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3) r3
            android.widget.TextView r3 = r3.tvName
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r0 = r2.custom
            java.lang.String r0 = r0.getMobile()
            r3.setText(r0)
        L47:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yxZTc5.onEvent(vUK9P3.vj.teUXU7.jb6uj2.qZPyP4):void");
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
}
