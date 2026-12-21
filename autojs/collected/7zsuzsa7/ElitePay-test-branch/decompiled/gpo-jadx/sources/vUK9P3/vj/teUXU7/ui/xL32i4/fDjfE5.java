package vUK9P3.vj.teUXU7.ui.xL32i4;

import android.view.MotionEvent;
import javax.crypto.spec.IvParameterSpec;
import ucu082.bbvhp7.ptVfJ6.yUUEw2;
import ucu082.yVE3a9.jcUT21;
import vUK9P3.vj.teUXU7.daLbx7.n9nG84;
import vUK9P3.vj.teUXU7.goLTf9.tJlY52;
import vUK9P3.vj.teUXU7.jVIPX5.h8CzS0;
import vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.tIQ3p8;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.nEiy57;

/* JADX INFO: loaded from: classes2.dex */
public class fDjfE5 extends tJlY52 implements n9nG84.tAnt95, nEiy57.cdDtC4 {
    private nEiy57 changePinModel;
    private String from;
    private boolean hasSet;
    IvParameterSpec iv;
    String ivStr;
    private String newPwd;
    private String oldPwd;
    private String pin;
    private String pinSave;
    private h8CzS0 userBbDao;
    private tIQ3p8 userDB;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public fDjfE5() {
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
            r1.hasSet = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.fDjfE5.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void clean() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DDeYC"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r2.oldPwd = r0
            r2.newPwd = r0
            r1 = 0
            r2.hasSet = r1
            T extends androidx.databinding.ViewDataBinding r1 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.x72Xl5 r1 = (vUK9P3.vj.teUXU7.yU6WQ2.x72Xl5) r1
            vUK9P3.vj.teUXU7.daLbx7.n9nG84 r1 = r1.pinSet
            r1.cleanPin()
            T extends androidx.databinding.ViewDataBinding r1 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.x72Xl5 r1 = (vUK9P3.vj.teUXU7.yU6WQ2.x72Xl5) r1
            android.widget.TextView r1 = r1.tipSetPwd
            r1.setText(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.fDjfE5.clean():void");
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
            java.lang.String r1 = "DDeY3"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r0 = r0.getStringExtra(r1)
            r2.from = r0
            android.content.Intent r0 = r2.getIntent()
            java.lang.String r1 = "DDeYQ"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r0 = r0.getStringExtra(r1)
            r2.pin = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.fDjfE5.initIntent():void");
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
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.nEiy57 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.nEiy57
            r0.<init>(r1)
            r1.changePinModel = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.fDjfE5.initModel():void");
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
            vUK9P3.vj.teUXU7.yU6WQ2.x72Xl5 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.x72Xl5) r0
            vUK9P3.vj.teUXU7.daLbx7.n9nG84 r0 = r0.pinSet
            r0.setOnInputListener(r1)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.nEiy57 r0 = r1.changePinModel
            r0.setChangePinListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.fDjfE5.lNRRb5():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void phlXg1() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.jVIPX5.hs49F6 r0 = vUK9P3.vj.teUXU7.qHTYW2.qc4NO9.jAh1L4()
            vUK9P3.vj.teUXU7.jVIPX5.h8CzS0 r0 = r0.getUserBbDao()
            r3.userBbDao = r0
            org.greenrobot.greendao.query.QueryBuilder r0 = r0.queryBuilder()
            org.greenrobot.greendao.Property r1 = vUK9P3.vj.teUXU7.jVIPX5.h8CzS0.fHqvG2.Phone
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r2 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r2 = r2.getMobile()
            org.greenrobot.greendao.query.WhereCondition r1 = r1.eq(r2)
            r2 = 0
            org.greenrobot.greendao.query.WhereCondition[] r2 = new org.greenrobot.greendao.query.WhereCondition[r2]
            org.greenrobot.greendao.query.QueryBuilder r0 = r0.where(r1, r2)
            java.lang.Object r0 = r0.unique()
            vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.tIQ3p8 r0 = (vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.tIQ3p8) r0
            r3.userDB = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.fDjfE5.phlXg1():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setTitle() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DDeYF"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r2.from
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L27
            r0 = 2131821167(0x7f11026f, float:1.927507E38)
            java.lang.String r0 = r2.getString(r0)
            r2.setPinTitle(r0)
            r0 = 2131821089(0x7f110221, float:1.9274911E38)
            java.lang.String r0 = r2.getString(r0)
            r2.setPinTip(r0)
        L27:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.fDjfE5.setTitle():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.nEiy57.cdDtC4
    public void changePinFail() {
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
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.wxBZo9> r2 = vUK9P3.vj.teUXU7.ui.xL32i4.wxBZo9.class
            r0.<init>(r1, r2)
            r3.startActivity(r0)
            r3.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.fDjfE5.changePinFail():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.nEiy57.cdDtC4
    public void changePinSuccrss(java.lang.Object r4) throws java.lang.Exception {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DDeYP"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L68
            java.lang.String r4 = r4.toString()     // Catch: org.json.JSONException -> L68
            r1.<init>(r4)     // Catch: org.json.JSONException -> L68
            java.lang.Object r4 = r1.get(r0)     // Catch: org.json.JSONException -> L68
            java.lang.String r2 = "Success"
            boolean r4 = r4.equals(r2)     // Catch: org.json.JSONException -> L68
            if (r4 == 0) goto L3c
            vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.tIQ3p8 r4 = r3.userDB     // Catch: org.json.JSONException -> L68
            java.lang.String r2 = r3.pinSave     // Catch: org.json.JSONException -> L68
            java.lang.String r2 = vUK9P3.x7n5I1.bWqvP0.zQOAa7.d9Ml32.ebKRS7(r2)     // Catch: org.json.JSONException -> L68
            r4.setPin(r2)     // Catch: org.json.JSONException -> L68
            vUK9P3.vj.teUXU7.jVIPX5.h8CzS0 r4 = r3.userBbDao     // Catch: org.json.JSONException -> L68
            vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.tIQ3p8 r2 = r3.userDB     // Catch: org.json.JSONException -> L68
            r4.update(r2)     // Catch: org.json.JSONException -> L68
            android.content.Intent r4 = new android.content.Intent     // Catch: org.json.JSONException -> L68
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.lTmNm4> r2 = vUK9P3.vj.teUXU7.ui.xL32i4.lTmNm4.class
            r4.<init>(r3, r2)     // Catch: org.json.JSONException -> L68
            r3.startActivity(r4)     // Catch: org.json.JSONException -> L68
        L3c:
            java.lang.String r4 = "processed"
            java.lang.Object r4 = r1.get(r4)     // Catch: org.json.JSONException -> L68
            r2 = 0
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: org.json.JSONException -> L68
            boolean r4 = r4.equals(r2)     // Catch: org.json.JSONException -> L68
            if (r4 == 0) goto L88
            r3.clean()     // Catch: org.json.JSONException -> L68
            T extends androidx.databinding.ViewDataBinding r4 = r3.mBinding     // Catch: org.json.JSONException -> L68
            vUK9P3.vj.teUXU7.yU6WQ2.x72Xl5 r4 = (vUK9P3.vj.teUXU7.yU6WQ2.x72Xl5) r4     // Catch: org.json.JSONException -> L68
            android.widget.TextView r4 = r4.tipSetPwd     // Catch: org.json.JSONException -> L68
            r2 = 2131821129(0x7f110249, float:1.9274992E38)
            r4.setText(r2)     // Catch: org.json.JSONException -> L68
            java.lang.Object r4 = r1.get(r0)     // Catch: org.json.JSONException -> L68
            java.lang.String r4 = r4.toString()     // Catch: org.json.JSONException -> L68
            r3.sF5qg6(r4)     // Catch: org.json.JSONException -> L68
            goto L88
        L68:
            r4 = move-exception
            r4.printStackTrace()
            vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.tIQ3p8 r4 = r3.userDB
            java.lang.String r0 = r3.pinSave
            java.lang.String r0 = vUK9P3.x7n5I1.bWqvP0.zQOAa7.d9Ml32.ebKRS7(r0)
            r4.setPin(r0)
            vUK9P3.vj.teUXU7.jVIPX5.h8CzS0 r4 = r3.userBbDao
            vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.tIQ3p8 r0 = r3.userDB
            r4.update(r0)
            android.content.Intent r4 = new android.content.Intent
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.lTmNm4> r0 = vUK9P3.vj.teUXU7.ui.xL32i4.lTmNm4.class
            r4.<init>(r3, r0)
            r3.startActivity(r4)
        L88:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.fDjfE5.changePinSuccrss(java.lang.Object):void");
    }

    @Override // vUK9P3.vj.teUXU7.goLTf9.tJlY52, android.app.Activity, android.view.Window.Callback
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
    @Override // vUK9P3.vj.teUXU7.goLTf9.tJlY52, vUK9P3.cpB543.pWL1t3.goLTf9.sz3kN1, vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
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
            r2.initIntent()
            super.onCreate(r3)
            r2.setTitle()
            r2.phlXg1()
            r2.initModel()
            r2.lNRRb5()
            vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.getInstance()
            java.lang.String r3 = "DDeYB"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            java.lang.String r3 = vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.getStringValue(r3)
            r2.ivStr = r3
            javax.crypto.spec.IvParameterSpec r3 = new javax.crypto.spec.IvParameterSpec
            java.lang.String r0 = r2.ivStr
            r1 = 0
            byte[] r0 = android.util.Base64.decode(r0, r1)
            r3.<init>(r0)
            r2.iv = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.fDjfE5.onCreate(android.os.Bundle):void");
    }

    @Override // vUK9P3.vj.teUXU7.goLTf9.tJlY52, vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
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
    @Override // vUK9P3.vj.teUXU7.daLbx7.n9nG84.tAnt95
    public void onInput() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.fDjfE5.onInput():void");
    }

    @Override // vUK9P3.vj.teUXU7.goLTf9.tJlY52, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        yUUEw2.sOWpc8(this);
        super.onPause();
    }

    @Override // vUK9P3.vj.teUXU7.goLTf9.tJlY52, vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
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
    @Override // vUK9P3.vj.teUXU7.daLbx7.n9nG84.tAnt95
    public void onSucess(java.lang.String r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r3 = r2.hasSet
            if (r3 != 0) goto L2e
            r3 = 1
            r2.hasSet = r3
            T extends androidx.databinding.ViewDataBinding r3 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.x72Xl5 r3 = (vUK9P3.vj.teUXU7.yU6WQ2.x72Xl5) r3
            vUK9P3.vj.teUXU7.daLbx7.n9nG84 r3 = r3.pinSet
            java.lang.String r3 = r3.getPin()
            r2.oldPwd = r3
            T extends androidx.databinding.ViewDataBinding r3 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.x72Xl5 r3 = (vUK9P3.vj.teUXU7.yU6WQ2.x72Xl5) r3
            android.widget.TextView r3 = r3.tipSetPwd
            r0 = 2131821116(0x7f11023c, float:1.9274966E38)
            r3.setText(r0)
            T extends androidx.databinding.ViewDataBinding r3 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.x72Xl5 r3 = (vUK9P3.vj.teUXU7.yU6WQ2.x72Xl5) r3
            vUK9P3.vj.teUXU7.daLbx7.n9nG84 r3 = r3.pinSet
            r3.cleanPin()
            goto L5f
        L2e:
            T extends androidx.databinding.ViewDataBinding r3 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.x72Xl5 r3 = (vUK9P3.vj.teUXU7.yU6WQ2.x72Xl5) r3
            vUK9P3.vj.teUXU7.daLbx7.n9nG84 r3 = r3.pinSet
            java.lang.String r3 = r3.getPin()
            r2.newPwd = r3
            java.lang.String r0 = r2.oldPwd
            if (r0 == 0) goto L52
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L52
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.nEiy57 r3 = r2.changePinModel
            java.lang.String r0 = r2.pin
            java.lang.String r1 = r2.newPwd
            r3.changePin(r0, r1)
            java.lang.String r3 = r2.newPwd
            r2.pinSave = r3
            goto L5f
        L52:
            r3 = 2131821306(0x7f1102fa, float:1.9275351E38)
            java.lang.String r3 = r2.getString(r3)
            r2.sF5qg6(r3)
            r2.clean()
        L5f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.fDjfE5.onSucess(java.lang.String):void");
    }

    @Override // vUK9P3.vj.teUXU7.goLTf9.tJlY52, android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zDBRgU4 = jcUT21.dBRgU4(motionEvent);
        return !zDBRgU4 ? super.onTouchEvent(motionEvent) : zDBRgU4;
    }
}
