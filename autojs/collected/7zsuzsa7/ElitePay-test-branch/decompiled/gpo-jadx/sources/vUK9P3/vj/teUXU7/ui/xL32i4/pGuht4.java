package vUK9P3.vj.teUXU7.ui.xL32i4;

import android.view.MotionEvent;
import android.view.View;
import ucu082.bbvhp7.ptVfJ6.yUUEw2;
import ucu082.yVE3a9.jcUT21;
import vUK9P3.cpB543.pWL1t3.goLTf9.sz3kN1;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.rp8Jo3;
import vUK9P3.vj.teUXU7.uGmoy8.jUriV5;
import vUK9P3.vj.teUXU7.uGmoy8.qJEkd6;
import vUK9P3.vj.teUXU7.yU6WQ2.zB1zj8;
import vUK9P3.x7n5I1.bWqvP0.ieuHR3.gyogf7;

/* JADX INFO: loaded from: classes2.dex */
public class pGuht4 extends sz3kN1<zB1zj8> implements View.OnClickListener, rp8Jo3.mtmVG6 {
    String amount;
    rp8Jo3 dragonpayBankPortalReceiptModel;
    qJEkd6 dragonpayReference;
    String email;
    gyogf7 load;
    String mobileNumber;
    int pendingCount;
    String postbackUrl;
    jUriV5 selectedBank;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public pGuht4() {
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
            r1.pendingCount = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.pGuht4.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$000(vUK9P3.vj.teUXU7.ui.xL32i4.pGuht4 r1) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.pGuht4.access$000(vUK9P3.vj.teUXU7.ui.xL32i4.pGuht4):void");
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
            java.lang.String r0 = "DDezk"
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
            java.lang.String r2 = "DDezg"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1[r0] = r2
            java.lang.String r0 = "DDezd"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r2 = 2
            r1[r2] = r0
            r0 = 3
            java.lang.String r3 = "DDeza"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r1[r0] = r3
            androidx.core.app.ActivityCompat.requestPermissions(r4, r1, r2)
            return
        L3d:
            android.content.Context r0 = r4.mContext
            T extends androidx.databinding.ViewDataBinding r1 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zB1zj8 r1 = (vUK9P3.vj.teUXU7.yU6WQ2.zB1zj8) r1
            android.widget.LinearLayout r1 = r1.llRoot
            vUK9P3.vj.teUXU7.kGX9x2.z0TE32.pbh6o0(r0, r1)
        L48:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.pGuht4.checkPermission():void");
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
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r0 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r0 = r0.getMobile()
            r2.mobileNumber = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r0 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r0 = r0.getEmail()
            r2.email = r0
            android.content.Intent r0 = r2.getIntent()
            java.lang.String r1 = "DDezS"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r0 = r0.getStringExtra(r1)
            java.lang.Class<vUK9P3.vj.teUXU7.uGmoy8.jUriV5> r1 = vUK9P3.vj.teUXU7.uGmoy8.jUriV5.class
            java.lang.Object r0 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.zv0fd4(r0, r1)
            vUK9P3.vj.teUXU7.uGmoy8.jUriV5 r0 = (vUK9P3.vj.teUXU7.uGmoy8.jUriV5) r0
            r2.selectedBank = r0
            android.content.Intent r0 = r2.getIntent()
            java.lang.String r1 = "DDezu"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r0 = r0.getStringExtra(r1)
            r2.amount = r0
            android.content.Intent r0 = r2.getIntent()
            java.lang.String r1 = "DDezc"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r0 = r0.getStringExtra(r1)
            java.lang.Class<vUK9P3.vj.teUXU7.uGmoy8.qJEkd6> r1 = vUK9P3.vj.teUXU7.uGmoy8.qJEkd6.class
            java.lang.Object r0 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.zv0fd4(r0, r1)
            vUK9P3.vj.teUXU7.uGmoy8.qJEkd6 r0 = (vUK9P3.vj.teUXU7.uGmoy8.qJEkd6) r0
            r2.dragonpayReference = r0
            android.content.Intent r0 = r2.getIntent()
            java.lang.String r1 = "DDezO"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r0 = r0.getStringExtra(r1)
            r2.postbackUrl = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.rp8Jo3 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.rp8Jo3
            r0.<init>(r2)
            r2.dragonpayBankPortalReceiptModel = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.pGuht4.initIntent():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void kKwWr2(vUK9P3.vj.teUXU7.uGmoy8.xqo1a7 r10) {
        /*
            Method dump skipped, instruction units count: 690
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.pGuht4.kKwWr2(vUK9P3.vj.teUXU7.uGmoy8.xqo1a7):void");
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
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.rp8Jo3 r0 = r1.dragonpayBankPortalReceiptModel
            r0.setDragonpayBankPortalReceipt(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zB1zj8 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zB1zj8) r0
            android.widget.TextView r0 = r0.close
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zB1zj8 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zB1zj8) r0
            android.widget.TextView r0 = r0.print
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zB1zj8 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zB1zj8) r0
            android.widget.TextView r0 = r0.sava
            r0.setOnClickListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.pGuht4.lNRRb5():void");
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
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r3.postbackUrl
            java.lang.String r1 = "DDezo"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String[] r0 = r0.split(r1)
            r1 = 2
            r0 = r0[r1]
            java.lang.String r1 = "DDezi"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String[] r0 = r0.split(r1)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.rp8Jo3 r1 = r3.dragonpayBankPortalReceiptModel
            r2 = 0
            r0 = r0[r2]
            r1.generateDragonpayBankPortalReceipt(r0)
            vUK9P3.x7n5I1.bWqvP0.ieuHR3.gyogf7 r0 = new vUK9P3.x7n5I1.bWqvP0.ieuHR3.gyogf7
            r0.<init>()
            r3.load = r0
            android.content.Context r1 = r3.mContext
            java.lang.String r2 = "DDezC"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0.lM64q9(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.pGuht4.loadData():void");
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
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.rp8Jo3.mtmVG6
    public void generateDragonpayBankPortalReceipt(vUK9P3.vj.teUXU7.uGmoy8.xqo1a7 r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r4.getTransStatus()
            java.lang.String r1 = "DDeh8"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 == 0) goto L3b
            int r0 = r3.pendingCount
            int r0 = r0 + 1
            r3.pendingCount = r0
            r1 = 3
            if (r0 >= r1) goto L2e
            android.os.Handler r4 = new android.os.Handler
            r4.<init>()
            vUK9P3.vj.teUXU7.ui.xL32i4.pGuht4$1 r0 = new vUK9P3.vj.teUXU7.ui.xL32i4.pGuht4$1
            r0.<init>(r3)
            r1 = 5000(0x1388, double:2.4703E-320)
            r4.postDelayed(r0, r1)
            goto L3e
        L2e:
            java.lang.String r0 = "DDehe"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r4.setTransStatus(r0)
            r3.kKwWr2(r4)
            goto L3e
        L3b:
            r3.kKwWr2(r4)
        L3e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.pGuht4.generateDragonpayBankPortalReceipt(vUK9P3.vj.teUXU7.uGmoy8.xqo1a7):void");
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
            r0 = 2131492961(0x7f0c0061, float:1.8609389E38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.pGuht4.getLayoutId():int");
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
            r0 = 2131296456(0x7f0900c8, float:1.821083E38)
            if (r3 == r0) goto L42
            r0 = 2131297239(0x7f0903d7, float:1.8212417E38)
            if (r3 == r0) goto L2c
            r0 = 2131297418(0x7f09048a, float:1.821278E38)
            if (r3 == r0) goto L19
            goto L56
        L19:
            T extends androidx.databinding.ViewDataBinding r3 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zB1zj8 r3 = (vUK9P3.vj.teUXU7.yU6WQ2.zB1zj8) r3
            android.widget.RelativeLayout r3 = r3.rlRoot
            vUK9P3.vj.teUXU7.zQOAa7.hTSOg1.cBZrl1(r2, r3)
            java.lang.String r3 = "DDehm"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r2.sF5qg6(r3)
            goto L56
        L2c:
            int r3 = android.os.Build.VERSION.SDK_INT
            r0 = 31
            if (r3 < r0) goto L36
            r2.checkPermission()
            goto L56
        L36:
            android.content.Context r3 = r2.mContext
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zB1zj8 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zB1zj8) r0
            android.widget.LinearLayout r0 = r0.llRoot
            vUK9P3.vj.teUXU7.kGX9x2.z0TE32.pbh6o0(r3, r0)
            goto L56
        L42:
            android.content.Intent r3 = new android.content.Intent
            android.content.Context r0 = r2.getApplicationContext()
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.cTtd05> r1 = vUK9P3.vj.teUXU7.ui.xL32i4.cTtd05.class
            r3.<init>(r0, r1)
            r0 = 67108864(0x4000000, float:1.5046328E-36)
            android.content.Intent r3 = r3.setFlags(r0)
            r2.startActivity(r3)
        L56:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.pGuht4.onClick(android.view.View):void");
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
            r1.lNRRb5()
            r1.loadData()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.pGuht4.onCreate(android.os.Bundle):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.pGuht4.onEasyPermissionDenied(int, java.lang.String[]):void");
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
            vUK9P3.vj.teUXU7.yU6WQ2.zB1zj8 r3 = (vUK9P3.vj.teUXU7.yU6WQ2.zB1zj8) r3
            android.widget.LinearLayout r3 = r3.llRoot
            vUK9P3.vj.teUXU7.kGX9x2.z0TE32.pbh6o0(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.pGuht4.onEasyPermissionGranted(int, java.lang.String[]):void");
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
