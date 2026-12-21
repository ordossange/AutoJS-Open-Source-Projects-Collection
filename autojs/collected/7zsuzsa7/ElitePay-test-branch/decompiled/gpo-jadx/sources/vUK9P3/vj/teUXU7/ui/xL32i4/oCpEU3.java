package vUK9P3.vj.teUXU7.ui.xL32i4;

import android.view.MotionEvent;
import android.widget.ImageView;
import io.reactivex.disposables.Disposable;
import ucu082.bbvhp7.ptVfJ6.yUUEw2;
import ucu082.yVE3a9.jcUT21;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sOfDn7;
import vUK9P3.vj.teUXU7.uGmoy8.dQ5yj1;

/* JADX INFO: loaded from: classes2.dex */
public class oCpEU3 extends zoLK42 implements sOfDn7.vuWEz3 {
    private String accountName;
    private String alternateMobile;
    private String amount;
    private int i;
    private String idNumber;
    private String idType;
    private ImageView iv_test1;
    private ImageView iv_test2;
    private int loopCount;
    private String mobile;
    private sOfDn7 queryRemitModel;
    private Disposable subscribe;
    private dQ5yj1 transactionDeail;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public oCpEU3() {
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
            r1.i = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.oCpEU3.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void dNJYn2() {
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
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.azwDp0> r2 = vUK9P3.vj.teUXU7.ui.xL32i4.azwDp0.class
            r0.<init>(r1, r2)
            java.lang.String r1 = "DDeL8"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r2 = r3.mobile
            r0.putExtra(r1, r2)
            java.lang.String r1 = "DDeLe"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r2 = r3.amount
            r0.putExtra(r1, r2)
            java.lang.String r1 = "DDeLm"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r2 = r3.idNumber
            r0.putExtra(r1, r2)
            java.lang.String r1 = "DDeLI"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r2 = r3.idType
            r0.putExtra(r1, r2)
            java.lang.String r1 = "DDeL0"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r2 = r3.accountName
            r0.putExtra(r1, r2)
            r3.startActivity(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.oCpEU3.dNJYn2():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void disposed() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.disposables.Disposable r0 = r2.subscribe
            boolean r0 = r0.isDisposed()
            if (r0 != 0) goto L21
            io.reactivex.disposables.Disposable r0 = r2.subscribe
            r0.dispose()
            java.lang.String r0 = "DDe0P"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = "DDe0B"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            android.util.Log.e(r0, r1)
        L21:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.oCpEU3.disposed():void");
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
            java.lang.String r1 = "DDe0j"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.io.Serializable r1 = r0.getSerializableExtra(r1)
            vUK9P3.vj.teUXU7.uGmoy8.dQ5yj1 r1 = (vUK9P3.vj.teUXU7.uGmoy8.dQ5yj1) r1
            r2.transactionDeail = r1
            java.lang.String r1 = "DDe0b"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r1 = r0.getStringExtra(r1)
            r2.mobile = r1
            java.lang.String r1 = "DDe0N"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r1 = r0.getStringExtra(r1)
            r2.amount = r1
            java.lang.String r1 = "DDeLs"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r1 = r0.getStringExtra(r1)
            r2.idNumber = r1
            java.lang.String r1 = "DDeLn"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r1 = r0.getStringExtra(r1)
            r2.idType = r1
            java.lang.String r1 = "DDeLD"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r1 = r0.getStringExtra(r1)
            r2.accountName = r1
            java.lang.String r1 = "DDeL7"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r0 = r0.getStringExtra(r1)
            r2.alternateMobile = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.oCpEU3.initIntent():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void lY80C4() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r5.subscribe = r0
            r0 = 30
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.SECONDS
            r3 = 5
            io.reactivex.Observable r0 = io.reactivex.Observable.interval(r3, r0, r2)
            io.reactivex.Scheduler r1 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r0 = r0.subscribeOn(r1)
            vUK9P3.vj.teUXU7.ui.xL32i4.oCpEU3$$w5EQ72 r1 = new vUK9P3.vj.teUXU7.ui.xL32i4.oCpEU3$$w5EQ72
            r1.<init>(r5)
            io.reactivex.disposables.Disposable r0 = r0.subscribe(r1)
            r5.subscribe = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.oCpEU3.lY80C4():void");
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
    /* JADX INFO: renamed from: lambda$loopStatus$0$com-vj-gcashperaoutlet-ui-activity-WaitingConfimActivity, reason: not valid java name */
    /* synthetic */ void m1850x12ae28d5(java.lang.Long r4) throws java.lang.Exception {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.uGmoy8.dQ5yj1 r4 = r3.transactionDeail
            if (r4 == 0) goto L46
            int r0 = r3.loopCount
            r1 = 9
            if (r0 > r1) goto L40
            int r0 = r0 + 1
            r3.loopCount = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sOfDn7 r0 = r3.queryRemitModel
            java.lang.String r4 = r4.getCustomerPlaintextMobile()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            vUK9P3.vj.teUXU7.uGmoy8.dQ5yj1 r2 = r3.transactionDeail
            int r2 = r2.getCustomerId()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = "DDeLL"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            vUK9P3.vj.teUXU7.uGmoy8.dQ5yj1 r2 = r3.transactionDeail
            java.lang.String r2 = r2.getOrderNo()
            r0.queryECRemit(r4, r1, r2)
            goto L46
        L40:
            r3.disposed()
            r3.dNJYn2()
        L46:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.oCpEU3.m1850x12ae28d5(java.lang.Long):void");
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
            android.widget.TextView r2 = r1.btnNext
            r0 = 8
            r2.setVisibility(r0)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sOfDn7 r2 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sOfDn7
            r2.<init>(r1)
            r1.queryRemitModel = r2
            r1.lY80C4()
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sOfDn7 r2 = r1.queryRemitModel
            r2.setQueryECRemitListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.oCpEU3.onCreate(android.os.Bundle):void");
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
            r2 = this;
            ucu082.bbvhp7.ptVfJ6.yUUEw2.bOR6l3(r2)
            goto L8
        L4:
            r0 = 1
            if (r0 == 0) goto L4
            goto L8
        L8:
            super.onDestroy()
            java.lang.String r0 = "DDeLt"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = "DDeLx"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            android.util.Log.e(r0, r1)
            r2.disposed()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.oCpEU3.onDestroy():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        /*
            r1 = this;
            ucu082.bbvhp7.ptVfJ6.yUUEw2.sOWpc8(r1)
            goto L8
        L4:
            r0 = 1
            if (r0 == 0) goto L4
            goto L8
        L8:
            super.onPause()
            r1.disposed()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.oCpEU3.onPause():void");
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
            r0 = 0
            r1.loopCount = r0
            r1.i = r0
            r1.lY80C4()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.oCpEU3.onRestart():void");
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
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sOfDn7.vuWEz3
    public void queryECRemitSuccessful(vUK9P3.vj.teUXU7.uGmoy8.dQ5yj1 r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DDeL2"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r4.getStatus()
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L25
            java.lang.String r0 = "DDeLT"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r4.getStatus()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L50
        L25:
            int r0 = r3.i
            r1 = 1
            int r0 = r0 + r1
            r3.i = r0
            if (r0 != r1) goto L50
            r3.disposed()
            android.content.Intent r0 = new android.content.Intent
            android.content.Context r1 = r3.mContext
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.ixuFU9> r2 = vUK9P3.vj.teUXU7.ui.xL32i4.ixuFU9.class
            r0.<init>(r1, r2)
            java.lang.String r1 = "DDeLY"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.putExtra(r1, r4)
            java.lang.String r4 = "DDeLE"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            java.lang.String r1 = r3.alternateMobile
            r0.putExtra(r4, r1)
            r3.startActivity(r0)
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.oCpEU3.queryECRemitSuccessful(vUK9P3.vj.teUXU7.uGmoy8.dQ5yj1):void");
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
            r0 = 2131493056(0x7f0c00c0, float:1.8609581E38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.oCpEU3.setContentId():int");
    }
}
