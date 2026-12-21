package vUK9P3.vj.teUXU7.ui.xL32i4;

import android.view.MotionEvent;
import android.view.View;
import ucu082.bbvhp7.ptVfJ6.yUUEw2;
import ucu082.yVE3a9.jcUT21;
import vUK9P3.cpB543.pWL1t3.goLTf9.sz3kN1;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.drtTR3;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.fm0pR4;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.h4tha0;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vrLyy6;
import vUK9P3.vj.teUXU7.uGmoy8.aRgRk3;
import vUK9P3.vj.teUXU7.uGmoy8.mA1qS0;
import vUK9P3.vj.teUXU7.yU6WQ2.zrQon1;

/* JADX INFO: loaded from: classes2.dex */
public class udahO9 extends sz3kN1<zrQon1> implements View.OnClickListener, fm0pR4.gKAeU3, drtTR3.hvLCi3, vrLyy6.o4DxM2, h4tha0.xRT3r2 {
    private aRgRk3 activeLoan;
    private boolean refreshFlag;
    private vrLyy6 remindLoanModel;
    private h4tha0 searchCreditsModel;
    private drtTR3 searchOneLoanModel;
    private boolean updataFlag;
    private fm0pR4 updataVisitStatusModel;
    private mA1qS0 visitRetailer;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public udahO9() {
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
            r1.updataFlag = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.udahO9.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void aeLLD8() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zrQon1 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zrQon1) r0
            android.view.View r0 = r0.line
            r1 = 0
            r0.setVisibility(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zrQon1 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zrQon1) r0
            android.widget.RadioGroup r0 = r0.rg
            r0.setVisibility(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zrQon1 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zrQon1) r0
            android.widget.TextView r0 = r0.editYourAnswer
            r1 = 8
            r0.setVisibility(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zrQon1 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zrQon1) r0
            android.widget.ImageView r0 = r0.visitState
            r0.setVisibility(r1)
            vUK9P3.vj.teUXU7.uGmoy8.mA1qS0 r0 = r3.visitRetailer
            if (r0 == 0) goto L5c
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zrQon1 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zrQon1) r0
            android.widget.TextView r0 = r0.title
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "DDewa"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.<init>(r2)
            vUK9P3.vj.teUXU7.uGmoy8.mA1qS0 r2 = r3.visitRetailer
            java.lang.String r2 = r2.getName()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = "DDewS"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.setText(r1)
        L5c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.udahO9.aeLLD8():void");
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
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.fm0pR4 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.fm0pR4
            r0.<init>(r4)
            r4.updataVisitStatusModel = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.h4tha0 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.h4tha0
            r0.<init>(r4)
            r4.searchCreditsModel = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.drtTR3 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.drtTR3
            r0.<init>(r4)
            r4.searchOneLoanModel = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vrLyy6 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vrLyy6
            r0.<init>(r4)
            r4.remindLoanModel = r0
            vUK9P3.vj.teUXU7.uGmoy8.mA1qS0 r0 = r4.visitRetailer
            if (r0 == 0) goto L63
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.h4tha0 r0 = r4.searchCreditsModel
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            vUK9P3.vj.teUXU7.uGmoy8.mA1qS0 r2 = r4.visitRetailer
            int r2 = r2.getId()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = "DDewu"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.iKNuM4(r1)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.drtTR3 r0 = r4.searchOneLoanModel
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            vUK9P3.vj.teUXU7.uGmoy8.mA1qS0 r3 = r4.visitRetailer
            int r3 = r3.getId()
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.searchOneLoan(r1)
        L63:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.udahO9.initModel():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void iwGqA0() {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.udahO9.iwGqA0():void");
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
            vUK9P3.vj.teUXU7.yU6WQ2.zrQon1 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zrQon1) r0
            android.widget.ImageView r0 = r0.close
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zrQon1 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zrQon1) r0
            android.widget.RadioButton r0 = r0.visit
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zrQon1 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zrQon1) r0
            android.widget.RadioButton r0 = r0.unVisit
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zrQon1 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zrQon1) r0
            android.widget.TextView r0 = r0.allLoans
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zrQon1 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zrQon1) r0
            android.widget.RelativeLayout r0 = r0.markAsPaid
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zrQon1 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zrQon1) r0
            android.widget.RelativeLayout r0 = r0.remind
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zrQon1 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zrQon1) r0
            android.widget.TextView r0 = r0.editYourAnswer
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zrQon1 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zrQon1) r0
            android.widget.TextView r0 = r0.tvReloadWallet
            r0.setOnClickListener(r1)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.fm0pR4 r0 = r1.updataVisitStatusModel
            r0.setUpdataVisitListener(r1)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.drtTR3 r0 = r1.searchOneLoanModel
            r0.setSearchOneLoanListener(r1)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vrLyy6 r0 = r1.remindLoanModel
            r0.setRemindLoanListener(r1)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.h4tha0 r0 = r1.searchCreditsModel
            r0.setSearchCreditListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.udahO9.lNRRb5():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void pBhdS9(vUK9P3.vj.teUXU7.uGmoy8.aRgRk3 r6) {
        /*
            Method dump skipped, instruction units count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.udahO9.pBhdS9(vUK9P3.vj.teUXU7.uGmoy8.aRgRk3):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void refresh() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.updataFlag
            if (r0 == 0) goto L15
            org.greenrobot.eventbus.EventBus r0 = org.greenrobot.eventbus.EventBus.getDefault()
            vUK9P3.vj.teUXU7.jb6uj2.qYjyg7 r1 = new vUK9P3.vj.teUXU7.jb6uj2.qYjyg7
            r1.<init>()
            r0.post(r1)
        L15:
            boolean r0 = r2.refreshFlag
            if (r0 == 0) goto L25
            org.greenrobot.eventbus.EventBus r0 = org.greenrobot.eventbus.EventBus.getDefault()
            vUK9P3.vj.teUXU7.jb6uj2.pKsVv8 r1 = new vUK9P3.vj.teUXU7.jb6uj2.pKsVv8
            r1.<init>()
            r0.post(r1)
        L25:
            r2.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.udahO9.refresh():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void vnWgw4(int r3, java.lang.String r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zrQon1 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zrQon1) r0
            android.widget.ImageView r0 = r0.visitState
            r1 = 0
            r0.setVisibility(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zrQon1 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zrQon1) r0
            android.widget.ImageView r0 = r0.visitState
            r0.setImageResource(r3)
            T extends androidx.databinding.ViewDataBinding r3 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zrQon1 r3 = (vUK9P3.vj.teUXU7.yU6WQ2.zrQon1) r3
            android.widget.TextView r3 = r3.title
            r3.setText(r4)
            T extends androidx.databinding.ViewDataBinding r3 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zrQon1 r3 = (vUK9P3.vj.teUXU7.yU6WQ2.zrQon1) r3
            android.view.View r3 = r3.line
            r4 = 8
            r3.setVisibility(r4)
            T extends androidx.databinding.ViewDataBinding r3 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zrQon1 r3 = (vUK9P3.vj.teUXU7.yU6WQ2.zrQon1) r3
            android.widget.RadioGroup r3 = r3.rg
            r3.setVisibility(r4)
            T extends androidx.databinding.ViewDataBinding r3 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zrQon1 r3 = (vUK9P3.vj.teUXU7.yU6WQ2.zrQon1) r3
            android.widget.TextView r3 = r3.editYourAnswer
            r3.setVisibility(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.udahO9.vnWgw4(int, java.lang.String):void");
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
            r0 = 2131493019(0x7f0c009b, float:1.8609506E38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.udahO9.getLayoutId():int");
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
            r1.refresh()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.udahO9.onBackPressed():void");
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
            Method dump skipped, instruction units count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.udahO9.onClick(android.view.View):void");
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
            android.content.Intent r0 = r2.getIntent()
            java.lang.String r1 = "DDe1D"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.io.Serializable r0 = r0.getSerializableExtra(r1)
            vUK9P3.vj.teUXU7.uGmoy8.mA1qS0 r0 = (vUK9P3.vj.teUXU7.uGmoy8.mA1qS0) r0
            r2.visitRetailer = r0
            super.onCreate(r3)
            r3 = 1
            vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.mBLAL5(r3, r2)
            r2.initModel()
            r2.iwGqA0()
            r2.lNRRb5()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.udahO9.onCreate(android.os.Bundle):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.udahO9.onDestroy():void");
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
            r1 = 10024(0x2728, float:1.4047E-41)
            if (r0 != r1) goto L19
            r0 = 1
            r2.refreshFlag = r0
            vUK9P3.vj.teUXU7.jb6uj2.hsGEs9 r3 = (vUK9P3.vj.teUXU7.jb6uj2.hsGEs9) r3
            vUK9P3.vj.teUXU7.uGmoy8.aRgRk3 r3 = r3.getActiveLoan()
            r2.pBhdS9(r3)
        L19:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.udahO9.onEvent(vUK9P3.vj.teUXU7.jb6uj2.qZPyP4):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.udahO9.onStart():void");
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
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vrLyy6.o4DxM2
    public void remindLoanSuccrss() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2131821309(0x7f1102fd, float:1.9275358E38)
            java.lang.String r0 = r1.getString(r0)
            r1.sF5qg6(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.udahO9.remindLoanSuccrss():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.h4tha0.xRT3r2
    public void searchCreditSuccessful(vUK9P3.vj.teUXU7.uGmoy8.nxKTW8 r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zrQon1 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zrQon1) r0
            android.widget.TextView r0 = r0.tvAmountToday
            double r1 = r4.getRemainingBalance()
            java.lang.String r4 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.bdyqi4(r1)
            r0.setText(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.udahO9.searchCreditSuccessful(vUK9P3.vj.teUXU7.uGmoy8.nxKTW8):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.h4tha0.xRT3r2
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.udahO9.searchCreditfail():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.drtTR3.hvLCi3
    public void searchOneLoanFail() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.udahO9.searchOneLoanFail():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.drtTR3.hvLCi3
    public void searchOneLoanSuccrss(vUK9P3.vj.teUXU7.uGmoy8.aRgRk3 r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 8
            r1 = 0
            if (r4 == 0) goto L49
            java.lang.String r2 = r4.getLoanStatus()
            if (r2 != 0) goto L2f
            java.lang.String r2 = r4.getOrderCreateDate()
            if (r2 != 0) goto L2f
            java.lang.String r2 = r4.getOrderNo()
            if (r2 != 0) goto L2f
            T extends androidx.databinding.ViewDataBinding r4 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zrQon1 r4 = (vUK9P3.vj.teUXU7.yU6WQ2.zrQon1) r4
            android.view.View r4 = r4.emptyLayout
            r4.setVisibility(r1)
            T extends androidx.databinding.ViewDataBinding r4 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zrQon1 r4 = (vUK9P3.vj.teUXU7.yU6WQ2.zrQon1) r4
            android.widget.LinearLayout r4 = r4.llActiveCredit
            r4.setVisibility(r0)
            return
        L2f:
            r3.activeLoan = r4
            T extends androidx.databinding.ViewDataBinding r4 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zrQon1 r4 = (vUK9P3.vj.teUXU7.yU6WQ2.zrQon1) r4
            android.view.View r4 = r4.emptyLayout
            r4.setVisibility(r0)
            T extends androidx.databinding.ViewDataBinding r4 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zrQon1 r4 = (vUK9P3.vj.teUXU7.yU6WQ2.zrQon1) r4
            android.widget.LinearLayout r4 = r4.llActiveCredit
            r4.setVisibility(r1)
            vUK9P3.vj.teUXU7.uGmoy8.aRgRk3 r4 = r3.activeLoan
            r3.pBhdS9(r4)
            goto L5b
        L49:
            T extends androidx.databinding.ViewDataBinding r4 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zrQon1 r4 = (vUK9P3.vj.teUXU7.yU6WQ2.zrQon1) r4
            android.view.View r4 = r4.emptyLayout
            r4.setVisibility(r1)
            T extends androidx.databinding.ViewDataBinding r4 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zrQon1 r4 = (vUK9P3.vj.teUXU7.yU6WQ2.zrQon1) r4
            android.widget.LinearLayout r4 = r4.llActiveCredit
            r4.setVisibility(r0)
        L5b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.udahO9.searchOneLoanSuccrss(vUK9P3.vj.teUXU7.uGmoy8.aRgRk3):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.fm0pR4.gKAeU3
    public void updataVisitSuccrss(vUK9P3.vj.teUXU7.uGmoy8.ysXh68 r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r2.updataFlag = r0
            java.lang.String r0 = "DDe17"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r3.getStatus()
            boolean r0 = r0.equals(r1)
            java.lang.String r1 = "DDe18"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            if (r0 == 0) goto L42
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "DDe1e"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r3.<init>(r0)
            vUK9P3.vj.teUXU7.uGmoy8.mA1qS0 r0 = r2.visitRetailer
            java.lang.String r0 = r0.getName()
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.StringBuilder r3 = r3.append(r1)
            java.lang.String r3 = r3.toString()
            r0 = 2131165519(0x7f07014f, float:1.7945257E38)
            r2.vnWgw4(r0, r3)
            goto L75
        L42:
            java.lang.String r0 = "DDe1m"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r3 = r3.getStatus()
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L75
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "DDe1I"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r3.<init>(r0)
            vUK9P3.vj.teUXU7.uGmoy8.mA1qS0 r0 = r2.visitRetailer
            java.lang.String r0 = r0.getName()
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.StringBuilder r3 = r3.append(r1)
            java.lang.String r3 = r3.toString()
            r0 = 2131165714(0x7f070212, float:1.7945653E38)
            r2.vnWgw4(r0, r3)
        L75:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.udahO9.updataVisitSuccrss(vUK9P3.vj.teUXU7.uGmoy8.ysXh68):void");
    }
}
