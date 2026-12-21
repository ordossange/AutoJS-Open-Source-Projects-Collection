package vUK9P3.vj.teUXU7.ui.xL32i4;

import android.view.MotionEvent;
import android.view.View;
import java.util.HashMap;
import javax.crypto.spec.IvParameterSpec;
import ucu082.bbvhp7.ptVfJ6.yUUEw2;
import ucu082.yVE3a9.jcUT21;
import vUK9P3.cpB543.pWL1t3.goLTf9.sz3kN1;
import vUK9P3.vj.teUXU7.daLbx7.aVEjs6;
import vUK9P3.vj.teUXU7.jVIPX5.h8CzS0;
import vUK9P3.vj.teUXU7.jVIPX5.la5PU0;
import vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.tIQ3p8;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vA3qG5;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.wNvlP6;
import vUK9P3.vj.teUXU7.tmvF38.zspRb4;
import vUK9P3.vj.teUXU7.yU6WQ2.waMxA9;

/* JADX INFO: loaded from: classes2.dex */
public class LoginWithPwdOrFinerActivity extends sz3kN1<waMxA9> implements aVEjs6.umjjm0, View.OnClickListener, wNvlP6.osW8p4, vA3qG5.rpI1U0 {
    private boolean dismissFinger;
    private int failTime;
    private zspRb4 fingerprintCallback;
    private boolean isCheckingMaintenance;
    private boolean isFistShow;
    IvParameterSpec iv;
    String ivStr;
    private la5PU0 loginPhoneNumDao;
    private wNvlP6 loginPwdModel;
    private String mPhone;
    private HashMap<String, Boolean> map;
    private boolean phoneLoginFlag;
    private String pin;
    private h8CzS0 userBbDao;
    private tIQ3p8 userDB;
    private vA3qG5 verifyPhoneIsRegisterModel;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public LoginWithPwdOrFinerActivity() {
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
            r1.failTime = r0
            vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity$1 r0 = new vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity$1
            r0.<init>(r1)
            r1.fingerprintCallback = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.lang.String access$000(vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r1 = r1.pin
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.access$000(vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.lang.String access$002(vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity r1, java.lang.String r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.pin = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.access$002(vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity, java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.tIQ3p8 access$100(vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.tIQ3p8 r1 = r1.userDB
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.access$100(vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity):vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.tIQ3p8");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.lang.String access$200(vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r1 = r1.mPhone
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.access$200(vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.vj.teUXU7.sglHE9.cNqDx3.wNvlP6 access$300(vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.wNvlP6 r1 = r1.loginPwdModel
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.access$300(vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity):vUK9P3.vj.teUXU7.sglHE9.cNqDx3.wNvlP6");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 access$402(vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity r1, vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mDialog = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.access$402(vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity, vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1):vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ android.content.Context access$500(vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r1 = r1.mContext
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.access$500(vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity):android.content.Context");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 access$600(vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r1 = r1.mDialog
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.access$600(vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity):vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 access$700(vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r1 = r1.mDialog
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.access$700(vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity):vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 access$800(vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r1 = r1.mDialog
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.access$800(vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity):vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void accountIsNor(vUK9P3.vj.teUXU7.uGmoy8.xF5cn8 r4) throws java.lang.Exception {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r0 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            r1 = 0
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "DDeyU"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0.put(r2, r1)
            vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3 r0 = r3.preferencesHelper
            java.lang.String r1 = r4.getMobile()
            java.lang.String r2 = r3.pin
            java.lang.String r2 = vUK9P3.x7n5I1.bWqvP0.zQOAa7.d9Ml32.ebKRS7(r2)
            r0.putStringValue(r1, r2)
            vUK9P3.vj.teUXU7.zQOAa7.by9tw4.dxMlo6(r4)
            r3.savePhone(r4)
            java.lang.String r4 = r4.getType()
            r3.goToMain(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.accountIsNor(vUK9P3.vj.teUXU7.uGmoy8.xF5cn8):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void activeAgain() {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r8 = new vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1
            android.content.Context r1 = r9.mContext
            r0 = 2131820687(0x7f11008f, float:1.9274096E38)
            java.lang.String r5 = r9.getString(r0)
            r0 = 2131820797(0x7f1100fd, float:1.927432E38)
            java.lang.String r6 = r9.getString(r0)
            vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity$$ExternalSyntheticLambda0 r7 = new vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity$$ExternalSyntheticLambda0
            r7.<init>(r9)
            r2 = 11
            java.lang.String r3 = "DDeyf"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            java.lang.String r4 = "DDeyG"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r9.mDialog = r8
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r0 = r9.mDialog
            r0.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.activeAgain():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void clear() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.waMxA9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.waMxA9) r0
            vUK9P3.vj.teUXU7.daLbx7.iBwP63 r0 = r0.safePin
            r1 = 0
            r0.delete(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.waMxA9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.waMxA9) r0
            vUK9P3.vj.teUXU7.daLbx7.aVEjs6 r0 = r0.keyboard
            r0.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.clear():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void goToAmla(vUK9P3.vj.teUXU7.uGmoy8.xF5cn8 r3) throws java.lang.Exception {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.zQOAa7.by9tw4.dxMlo6(r3)
            r2.savePhone(r3)
            java.lang.String r3 = r3.getLastAMLAPermitValidityDate()
            if (r3 != 0) goto L1b
            android.content.Intent r3 = new android.content.Intent
            android.content.Context r0 = r2.mContext
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.oifcQ2> r1 = vUK9P3.vj.teUXU7.ui.xL32i4.oifcQ2.class
            r3.<init>(r0, r1)
            goto L24
        L1b:
            android.content.Intent r3 = new android.content.Intent
            android.content.Context r0 = r2.mContext
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.b0DWB4> r1 = vUK9P3.vj.teUXU7.ui.xL32i4.b0DWB4.class
            r3.<init>(r0, r1)
        L24:
            r2.startActivity(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.goToAmla(vUK9P3.vj.teUXU7.uGmoy8.xF5cn8):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void goToMain(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DDeyZ"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L35
            java.lang.String r0 = "DDeyz"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L1e
            goto L35
        L1e:
            java.lang.String r0 = "DDeyh"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L3f
            android.content.Intent r2 = new android.content.Intent
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.dAbvp2> r0 = vUK9P3.vj.teUXU7.ui.xL32i4.dAbvp2.class
            r2.<init>(r1, r0)
            r1.startActivity(r2)
            goto L3f
        L35:
            android.content.Intent r2 = new android.content.Intent
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.cTtd05> r0 = vUK9P3.vj.teUXU7.ui.xL32i4.cTtd05.class
            r2.<init>(r1, r0)
            r1.startActivity(r2)
        L3f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.goToMain(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void goToMaintenance() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.goToMaintenance():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void goToPhoneVerify() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r0 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r1 = "DDeyp"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.put(r1, r1)
            android.content.Intent r0 = new android.content.Intent
            android.content.Context r1 = r3.mContext
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.wOft82> r2 = vUK9P3.vj.teUXU7.ui.xL32i4.wOft82.class
            r0.<init>(r1, r2)
            java.lang.String r1 = "DDeyy"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r2 = r3.mPhone
            r0.putExtra(r1, r2)
            r3.startActivity(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.goToPhoneVerify():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void gotoStatus(java.lang.String r4, vUK9P3.vj.teUXU7.uGmoy8.xF5cn8 r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.zQOAa7.by9tw4.dxMlo6(r5)
            android.content.Intent r0 = new android.content.Intent
            android.content.Context r1 = r3.mContext
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.nT3nJ0> r2 = vUK9P3.vj.teUXU7.ui.xL32i4.nT3nJ0.class
            r0.<init>(r1, r2)
            java.lang.String r1 = "DDeyl"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.putExtra(r1, r4)
            java.lang.String r4 = "DDeyq"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            java.lang.String r1 = r5.getApplicationTDReason()
            r0.putExtra(r4, r1)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            int r5 = r5.getId()
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r5 = "DDeyV"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "DDeyv"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            r0.putExtra(r5, r4)
            r3.startActivity(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.gotoStatus(java.lang.String, vUK9P3.vj.teUXU7.uGmoy8.xF5cn8):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void initDao() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.jVIPX5.hs49F6 r0 = vUK9P3.vj.teUXU7.qHTYW2.qc4NO9.jAh1L4()
            vUK9P3.vj.teUXU7.jVIPX5.la5PU0 r0 = r0.getLoginPhoneNumDao()
            r1.loginPhoneNumDao = r0
            vUK9P3.vj.teUXU7.jVIPX5.hs49F6 r0 = vUK9P3.vj.teUXU7.qHTYW2.qc4NO9.jAh1L4()
            vUK9P3.vj.teUXU7.jVIPX5.h8CzS0 r0 = r0.getUserBbDao()
            r1.userBbDao = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.initDao():void");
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
            vUK9P3.vj.teUXU7.yU6WQ2.waMxA9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.waMxA9) r0
            vUK9P3.vj.teUXU7.daLbx7.aVEjs6 r0 = r0.keyboard
            r0.setKeyboardListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.waMxA9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.waMxA9) r0
            android.widget.TextView r0 = r0.forgetPin
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.waMxA9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.waMxA9) r0
            android.widget.ImageView r0 = r0.fingerprint
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.waMxA9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.waMxA9) r0
            android.widget.TextView r0 = r0.changNumber
            r0.setOnClickListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.initEvent():void");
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
            java.lang.String r1 = "DDeyM"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r1 = r0.getStringExtra(r1)
            r3.mPhone = r1
            java.lang.String r1 = "DDeyk"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r2 = 0
            boolean r0 = r0.getBooleanExtra(r1, r2)
            r3.dismissFinger = r0
            java.lang.String r0 = r3.mPhone
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L3e
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r0 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r0 = r0.getMobile()
            r3.mPhone = r0
            java.lang.String r0 = "DDeyg"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r1 = 1
            r3.sF5qg6(r0, r1, r1)
        L3e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.initIntent():void");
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
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.wNvlP6 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.wNvlP6
            r0.<init>(r2)
            r2.loginPwdModel = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vA3qG5 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vA3qG5
            r0.<init>(r2)
            r2.verifyPhoneIsRegisterModel = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.wNvlP6 r0 = r2.loginPwdModel
            r0.setCreatePinListener(r2)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vA3qG5 r0 = r2.verifyPhoneIsRegisterModel
            r0.setCheckPhoneStatusListener(r2)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vA3qG5 r0 = r2.verifyPhoneIsRegisterModel
            java.lang.String r1 = r2.mPhone
            r0.verifyPhoneIsRegister(r1)
            r0 = 1
            r2.isCheckingMaintenance = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.initModel():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void initPingerprint() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.tmvF38.waBnv4$cEE2p5 r0 = new vUK9P3.vj.teUXU7.tmvF38.waBnv4$cEE2p5
            r0.<init>(r2)
            r1 = 0
            r0.enableAndroidP(r1)
            vUK9P3.vj.teUXU7.tmvF38.zspRb4 r1 = r2.fingerprintCallback
            vUK9P3.vj.teUXU7.tmvF38.waBnv4$cEE2p5 r0 = r0.callback(r1)
            r0.build()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.initPingerprint():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void inserUser() throws java.lang.Exception {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.tIQ3p8 r0 = new vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.tIQ3p8
            r0.<init>()
            r1 = 0
            r0.setFinger(r1)
            java.lang.String r1 = r2.mPhone
            r0.setPhone(r1)
            java.lang.String r1 = r2.pin
            java.lang.String r1 = vUK9P3.x7n5I1.bWqvP0.zQOAa7.d9Ml32.ebKRS7(r1)
            r0.setPin(r1)
            vUK9P3.vj.teUXU7.jVIPX5.h8CzS0 r1 = r2.userBbDao
            r1.insert(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.inserUser():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void isFistLogin(vUK9P3.vj.teUXU7.uGmoy8.xF5cn8 r5, java.lang.String r6) throws java.lang.Exception {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.jVIPX5.h8CzS0 r0 = r4.userBbDao
            org.greenrobot.greendao.query.QueryBuilder r0 = r0.queryBuilder()
            java.util.List r0 = r0.list()
            java.util.Iterator r0 = r0.iterator()
        L13:
            boolean r1 = r0.hasNext()
            r2 = 1
            if (r1 == 0) goto L2f
            java.lang.Object r1 = r0.next()
            vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.tIQ3p8 r1 = (vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.tIQ3p8) r1
            java.lang.String r3 = r4.mPhone
            java.lang.String r1 = r1.getPhone()
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L13
            r4.phoneLoginFlag = r2
            goto L13
        L2f:
            boolean r0 = r4.phoneLoginFlag
            if (r0 == 0) goto L37
            r0 = 0
            r4.isFistShow = r0
            goto L39
        L37:
            r4.isFistShow = r2
        L39:
            boolean r0 = r4.isFistShow
            if (r0 == 0) goto L41
            r4.loginTipTrial(r5, r6)
            goto L44
        L41:
            r4.accountIsNor(r5)
        L44:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.isFistLogin(vUK9P3.vj.teUXU7.uGmoy8.xF5cn8, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void loginTipTrial(vUK9P3.vj.teUXU7.uGmoy8.xF5cn8 r3, java.lang.String r4) throws java.lang.Exception {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3 r4 = r2.preferencesHelper
            java.lang.String r0 = r3.getMobile()
            java.lang.String r1 = r2.pin
            java.lang.String r1 = vUK9P3.x7n5I1.bWqvP0.zQOAa7.d9Ml32.ebKRS7(r1)
            r4.putStringValue(r0, r1)
            vUK9P3.vj.teUXU7.zQOAa7.by9tw4.dxMlo6(r3)
            r2.savePhone(r3)
            vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3 r3 = r2.preferencesHelper
            r4 = 0
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            java.lang.String r0 = "DDeyd"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r3.putBooleanValue(r0, r4)
            android.content.Intent r3 = new android.content.Intent
            android.content.Context r4 = r2.mContext
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.pVQ229> r0 = vUK9P3.vj.teUXU7.ui.xL32i4.pVQ229.class
            r3.<init>(r4, r0)
            r2.startActivity(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.loginTipTrial(vUK9P3.vj.teUXU7.uGmoy8.xF5cn8, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void notActive(vUK9P3.vj.teUXU7.uGmoy8.xF5cn8 r4) {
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
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.ppCEX4> r2 = vUK9P3.vj.teUXU7.ui.xL32i4.ppCEX4.class
            r0.<init>(r1, r2)
            java.lang.String r1 = "DDeya"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r2 = r4.getFirstName()
            r0.putExtra(r1, r2)
            java.lang.String r1 = "DDeyS"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r2 = r4.getLastName()
            r0.putExtra(r1, r2)
            java.lang.String r1 = "DDeyu"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r2 = r4.getMiddleName()
            r0.putExtra(r1, r2)
            java.lang.String r1 = "DDeyc"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r4 = r4.getStoreName()
            r0.putExtra(r1, r4)
            r3.startActivity(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.notActive(vUK9P3.vj.teUXU7.uGmoy8.xF5cn8):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void retailer(vUK9P3.vj.teUXU7.uGmoy8.xF5cn8 r4) throws java.lang.Exception {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r4.getApplicationTDStatus()
            java.lang.String r1 = "DDeyO"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            boolean r2 = r1.equals(r0)
            if (r2 == 0) goto L33
            java.lang.String r0 = r4.getVerificationEcpayStatus()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L29
            java.lang.String r0 = "DDeyo"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r3.isFistLogin(r4, r0)
            goto L52
        L29:
            java.lang.String r0 = "DDeyi"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r3.isFistLogin(r4, r0)
            goto L52
        L33:
            java.lang.String r1 = "DDeyC"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L43
            r3.gotoStatus(r0, r4)
            goto L52
        L43:
            java.lang.String r1 = "DDey3"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L52
            r3.gotoStatus(r0, r4)
        L52:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.retailer(vUK9P3.vj.teUXU7.uGmoy8.xF5cn8):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void savePhone(vUK9P3.vj.teUXU7.uGmoy8.xF5cn8 r2) throws java.lang.Exception {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.jIvgB1 r2 = new vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.jIvgB1
            r2.<init>()
            java.lang.String r0 = r1.mPhone
            r2.setPhone(r0)
            vUK9P3.vj.teUXU7.jVIPX5.la5PU0 r0 = r1.loginPhoneNumDao
            r0.insertOrReplace(r2)
            vUK9P3.vj.teUXU7.jVIPX5.h8CzS0 r2 = r1.userBbDao
            java.util.List r2 = r2.loadAll()
            r1.savefinger(r2)
            vUK9P3.vj.teUXU7.jVIPX5.h8CzS0 r2 = r1.userBbDao
            r2.loadAll()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.savePhone(vUK9P3.vj.teUXU7.uGmoy8.xF5cn8):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void savefinger(java.util.List<vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.tIQ3p8> r2) throws java.lang.Exception {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.tIQ3p8 r2 = r1.userDB
            if (r2 == 0) goto L1a
            java.lang.String r0 = r1.pin
            java.lang.String r0 = vUK9P3.x7n5I1.bWqvP0.zQOAa7.d9Ml32.ebKRS7(r0)
            r2.setPin(r0)
            vUK9P3.vj.teUXU7.jVIPX5.h8CzS0 r2 = r1.userBbDao
            vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.tIQ3p8 r0 = r1.userDB
            r2.update(r0)
            goto L1d
        L1a:
            r1.inserUser()
        L1d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.savefinger(java.util.List):void");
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
    public void checkPhoneStatus(vUK9P3.vj.teUXU7.uGmoy8.jSiQf1 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r2 = r1.isCheckingMaintenance
            if (r2 != 0) goto Lc
            r1.goToPhoneVerify()
        Lc:
            r2 = 0
            r1.isCheckingMaintenance = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.checkPhoneStatus(vUK9P3.vj.teUXU7.uGmoy8.jSiQf1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.daLbx7.aVEjs6.umjjm0
    public void delete(java.lang.String r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.waMxA9 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.waMxA9) r2
            vUK9P3.vj.teUXU7.daLbx7.iBwP63 r2 = r2.safePin
            r2.delete(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.delete(java.lang.String, int):void");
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
            r0 = 2131492987(0x7f0c007b, float:1.8609441E38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.getLayoutId():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.daLbx7.aVEjs6.umjjm0
    public void input(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.waMxA9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.waMxA9) r0
            vUK9P3.vj.teUXU7.daLbx7.iBwP63 r0 = r0.safePin
            r0.input(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.input(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.daLbx7.aVEjs6.umjjm0
    public void inputComlite(java.lang.String r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r0 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r1 = "DDeyQ"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.Object r0 = r0.getValue(r1)
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L24
            android.content.Intent r4 = new android.content.Intent
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.mQXRs1> r0 = vUK9P3.vj.teUXU7.ui.xL32i4.mQXRs1.class
            r4.<init>(r3, r0)
            r3.startActivity(r4)
            return
        L24:
            r3.pin = r4
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.wNvlP6 r0 = r3.loginPwdModel
            java.lang.String r1 = r3.mPhone
            r2 = 1
            r0.loginByPwd(r1, r4, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.inputComlite(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$activeAgain$0$com-vj-gcashperaoutlet-ui-activity-LoginWithPwdOrFinerActivity, reason: not valid java name */
    /* synthetic */ void m1744xdc784a7d(android.view.View r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r3 = r3.getId()
            r0 = 2131296425(0x7f0900a9, float:1.8210766E38)
            if (r3 == r0) goto L31
            r0 = 2131296461(0x7f0900cd, float:1.821084E38)
            if (r3 == r0) goto L14
            goto L36
        L14:
            android.content.Intent r3 = new android.content.Intent
            android.content.Context r0 = r2.mContext
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.LoginActivity> r1 = vUK9P3.vj.teUXU7.ui.xL32i4.LoginActivity.class
            r3.<init>(r0, r1)
            java.lang.String r0 = "DDeyF"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r2.mPhone
            r3.putExtra(r0, r1)
            r2.startActivity(r3)
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r3 = r2.mDialog
            r3.dismiss()
            goto L36
        L31:
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r3 = r2.mDialog
            r3.dismiss()
        L36:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.m1744xdc784a7d(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$pwdMistake$1$com-vj-gcashperaoutlet-ui-activity-LoginWithPwdOrFinerActivity, reason: not valid java name */
    /* synthetic */ void m1745x79d49ebb(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2.getId()
            r0 = 2131296461(0x7f0900cd, float:1.821084E38)
            if (r2 == r0) goto Lf
            goto L17
        Lf:
            r1.goToPhoneVerify()
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r2 = r1.mDialog
            r2.dismiss()
        L17:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.m1745x79d49ebb(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.wNvlP6.osW8p4
    public void loginByPwd(vUK9P3.vj.teUXU7.uGmoy8.xF5cn8 r3) throws java.lang.Exception {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.getAmlaValidityPeriodDays()
            if (r0 >= 0) goto Lf
            r2.goToAmla(r3)
            return
        Lf:
            boolean r0 = r3.isActivated()
            if (r0 != 0) goto L19
            r2.notActive(r3)
            return
        L19:
            java.lang.String r0 = "DDeyP"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r3.getStatus()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L2d
            r2.activeAgain()
            return
        L2d:
            java.lang.String r0 = "DDeyB"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r3.getType()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L41
            r2.retailer(r3)
            goto L44
        L41:
            r2.accountIsNor(r3)
        L44:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.loginByPwd(vUK9P3.vj.teUXU7.uGmoy8.xF5cn8):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.maintenanceActivated():void");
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
    public void newDevice(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r2 = r1.isCheckingMaintenance
            if (r2 != 0) goto Lc
            r1.goToPhoneVerify()
        Lc:
            r2 = 0
            r1.isCheckingMaintenance = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.newDevice(boolean):void");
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
            r0 = 2131296443(0x7f0900bb, float:1.8210803E38)
            if (r3 == r0) goto L5a
            r0 = 2131296618(0x7f09016a, float:1.8211158E38)
            if (r3 == r0) goto L21
            r0 = 2131296632(0x7f090178, float:1.8211186E38)
            if (r3 == r0) goto L19
            goto L6f
        L19:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vA3qG5 r3 = r2.verifyPhoneIsRegisterModel
            java.lang.String r0 = r2.mPhone
            r3.verifyPhoneIsRegister(r0)
            goto L6f
        L21:
            android.content.Context r3 = r2.mContext
            androidx.core.hardware.fingerprint.FingerprintManagerCompat r3 = androidx.core.hardware.fingerprint.FingerprintManagerCompat.from(r3)
            boolean r3 = r3.isHardwareDetected()
            r0 = 1
            if (r3 == 0) goto L4f
            vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.tIQ3p8 r3 = r2.userDB
            r1 = 2131820750(0x7f1100ce, float:1.9274224E38)
            if (r3 == 0) goto L47
            boolean r3 = r3.getFinger()
            if (r3 == 0) goto L3f
            r2.initPingerprint()
            goto L6f
        L3f:
            java.lang.String r3 = r2.getString(r1)
            r2.sF5qg6(r3, r0)
            goto L6f
        L47:
            java.lang.String r3 = r2.getString(r1)
            r2.sF5qg6(r3, r0)
            goto L6f
        L4f:
            r3 = 2131820624(0x7f110050, float:1.9273968E38)
            java.lang.String r3 = r2.getString(r3)
            r2.sF5qg6(r3, r0)
            goto L6f
        L5a:
            android.content.Intent r3 = new android.content.Intent
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.LoginActivity> r0 = vUK9P3.vj.teUXU7.ui.xL32i4.LoginActivity.class
            r3.<init>(r2, r0)
            java.lang.String r0 = "DDeyj"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r2.mPhone
            r3.putExtra(r0, r1)
            r2.startActivity(r3)
        L6f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.onClick(android.view.View):void");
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
            super.onCreate(r4)
            r3.initIntent()
            T extends androidx.databinding.ViewDataBinding r4 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.waMxA9 r4 = (vUK9P3.vj.teUXU7.yU6WQ2.waMxA9) r4
            android.widget.TextView r4 = r4.tvPhone
            java.lang.String r0 = r3.mPhone
            r4.setText(r0)
            r3.initDao()
            r3.initEvent()
            r3.initModel()
            vUK9P3.vj.teUXU7.jVIPX5.h8CzS0 r4 = r3.userBbDao
            org.greenrobot.greendao.query.QueryBuilder r4 = r4.queryBuilder()
            org.greenrobot.greendao.Property r0 = vUK9P3.vj.teUXU7.jVIPX5.h8CzS0.fHqvG2.Phone
            java.lang.String r1 = r3.mPhone
            org.greenrobot.greendao.query.WhereCondition r0 = r0.eq(r1)
            r1 = 0
            org.greenrobot.greendao.query.WhereCondition[] r2 = new org.greenrobot.greendao.query.WhereCondition[r1]
            org.greenrobot.greendao.query.QueryBuilder r4 = r4.where(r0, r2)
            java.lang.Object r4 = r4.unique()
            vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.tIQ3p8 r4 = (vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.tIQ3p8) r4
            r3.userDB = r4
            if (r4 == 0) goto L4e
            boolean r4 = r4.getFinger()
            if (r4 == 0) goto L4e
            boolean r4 = r3.dismissFinger
            if (r4 != 0) goto L4e
            r3.initPingerprint()
        L4e:
            vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.getInstance()
            java.lang.String r4 = "DDeyb"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            java.lang.String r4 = vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.getStringValue(r4)
            r3.ivStr = r4
            javax.crypto.spec.IvParameterSpec r4 = new javax.crypto.spec.IvParameterSpec
            java.lang.String r0 = r3.ivStr
            byte[] r0 = android.util.Base64.decode(r0, r1)
            r4.<init>(r0)
            r3.iv = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.onCreate(android.os.Bundle):void");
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

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.app.Activity
    protected void onRestart() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onRestart()
            r1.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.onRestart():void");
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
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.wNvlP6.osW8p4
    public void pwdMistake(java.lang.String r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.clear()
            java.lang.String r0 = "DDeyN"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L18
            r3.goToMaintenance()
            return
        L18:
            java.lang.String r0 = "DDels"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L44
            android.content.Intent r4 = new android.content.Intent
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.wOft82> r0 = vUK9P3.vj.teUXU7.ui.xL32i4.wOft82.class
            r4.<init>(r3, r0)
            java.lang.String r0 = "DDeln"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r3.mPhone
            r4.putExtra(r0, r1)
            java.lang.String r0 = "DDelD"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r1 = 1
            r4.putExtra(r0, r1)
            r3.startActivity(r4)
            return
        L44:
            java.lang.String r0 = "DDel7"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            boolean r4 = r0.equals(r4)
            if (r4 == 0) goto L69
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r4 = new vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1
            vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity$$ExternalSyntheticLambda1 r0 = new vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity$$ExternalSyntheticLambda1
            r0.<init>(r3)
            r1 = 10
            java.lang.String r2 = "DDel8"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r4.<init>(r3, r1, r2, r0)
            r3.mDialog = r4
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r4 = r3.mDialog
            r4.show()
        L69:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.pwdMistake(java.lang.String):void");
    }
}
