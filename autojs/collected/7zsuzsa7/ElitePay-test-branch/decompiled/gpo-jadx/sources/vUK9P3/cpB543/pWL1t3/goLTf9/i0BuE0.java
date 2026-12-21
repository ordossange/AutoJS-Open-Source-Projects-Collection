package vUK9P3.cpB543.pWL1t3.goLTf9;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.widget.RelativeLayout;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import vUK9P3.cpB543.pWL1t3.goLTf9.jsEqB5;
import vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1;
import vUK9P3.cpB543.pWL1t3.latz87.h5N1O4;
import vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3;
import vUK9P3.rXk2j6.r1OjN7.y1FjP7;

/* JADX INFO: loaded from: classes.dex */
public abstract class i0BuE0 extends RxAppCompatActivity implements h5N1O4.cwnSl9, jsEqB5.ux70Z2 {
    private static final long DIALOG_COOLDOWN_MS = 5000;
    private static long lastDialogTime;
    public String TAG;
    private r1coW5 locationReceiver;
    protected Context mContext;
    protected kOZnw1 mDialog;
    protected jsEqB5 mHandler;
    private h5N1O4.cwnSl9 mPermissionCallBack;
    private String[] mPermissions;
    private int mRequestCode;
    private y1FjP7 notchScreenManager;
    protected vvj7Y3 preferencesHelper;
    private RelativeLayout rl_title;

    private class r1coW5 extends BroadcastReceiver {
        final /* synthetic */ i0BuE0 this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private r1coW5(vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0 r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.this$0 = r2
                r1.<init>()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.r1coW5.<init>(vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ r1coW5(vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0 r2, vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.AnonymousClass1 r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.r1coW5.<init>(vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0, vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.content.BroadcastReceiver
        public void onReceive(android.content.Context r2, android.content.Intent r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r2 = r3.getAction()
                java.lang.String r3 = "nGr"
                java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
                boolean r2 = r2.equals(r3)
                if (r2 == 0) goto L1a
                vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0 r2 = r1.this$0
                vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.access$100(r2)
            L1a:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.r1coW5.onReceive(android.content.Context, android.content.Intent):void");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public i0BuE0() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            vUK9P3.rXk2j6.r1OjN7.y1FjP7 r0 = vUK9P3.rXk2j6.r1OjN7.y1FjP7.getInstance()
            r1.notchScreenManager = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$100(vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.sduJb7()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.access$100(vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.String bNnZc9() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r3.mContext
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "nGX"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            int r1 = r0.lastIndexOf(r1)
            int r1 = r1 + 1
            java.lang.String r2 = "nGH"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            int r2 = r0.indexOf(r2)
            java.lang.String r0 = r0.substring(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.bNnZc9():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void eLfrn7() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0$r1coW5 r0 = new vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0$r1coW5
            r1 = 0
            r0.<init>(r2, r1)
            r2.locationReceiver = r0
            android.content.IntentFilter r0 = new android.content.IntentFilter
            java.lang.String r1 = "nGK"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.<init>(r1)
            vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0$r1coW5 r1 = r2.locationReceiver
            ucu082.mj6HR6.nrIo57.registerReceiver(r2, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.eLfrn7():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void sduJb7() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.lastDialogTime
            long r0 = r0 - r2
            r2 = 5000(0x1388, double:2.4703E-320)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L15
            r4.checkLocationStatus()
        L15:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.sduJb7():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void wX3Jw6() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0$r1coW5 r0 = r1.locationReceiver
            if (r0 == 0) goto Lf
            ucu082.mj6HR6.nrIo57.unregisterReceiver(r1, r0)
            r0 = 0
            r1.locationReceiver = r0
        Lf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.wX3Jw6():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(android.content.Context r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3 r0 = vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3.getInstance()
            vUK9P3.x7n5I1.bWqvP0.bZ9BS2 r1 = vUK9P3.x7n5I1.bWqvP0.bZ9BS2.getInstance()
            r0.init(r1)
            java.lang.String r0 = "nGJ"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r0 = vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3.getStringValue(r0)
            android.content.Context r3 = vUK9P3.cpB543.pWL1t3.zQOAa7.iMqj17.attachBaseContext(r3, r0)
            super.attachBaseContext(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.attachBaseContext(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void checkLocationStatus() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = vUK9P3.cpB543.pWL1t3.zQOAa7.zjL5b5.isLocationEnabled(r1)
            if (r0 != 0) goto Le
            vUK9P3.cpB543.pWL1t3.zQOAa7.zjL5b5.jzDrj3(r1)
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.checkLocationStatus():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final boolean dismissDialog() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r0 = r1.mDialog
            if (r0 == 0) goto L16
            boolean r0 = r0.isShowing()
            if (r0 == 0) goto L16
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r0 = r1.mDialog
            r0.dismiss()
            r0 = 1
            return r0
        L16:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.dismissDialog():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected java.lang.String getDialogConfirmText() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "nG4"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.getDialogConfirmText():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected java.lang.String getDialogTitle() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "nGw"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.getDialogTitle():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getPhoneWidth() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.res.Resources r0 = r1.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r0 = r0.widthPixels
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.getPhoneWidth():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.cpB543.pWL1t3.goLTf9.jsEqB5.ux70Z2
    public void handleMsg(android.os.Message r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.handleMsg(android.os.Message):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void initDataView() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.initDataView():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.fragment.app.FragmentActivity, android.view.ComponentActivity, android.app.Activity
    public void onActivityResult(int r2, int r3, android.content.Intent r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onActivityResult(r2, r3, r4)
            r3 = 16061(0x3ebd, float:2.2506E-41)
            if (r2 != r3) goto L23
            java.lang.String[] r2 = r1.mPermissions
            boolean r2 = vUK9P3.cpB543.pWL1t3.latz87.h5N1O4.mLDGr0(r1, r2)
            if (r2 == 0) goto L1c
            int r2 = r1.mRequestCode
            java.lang.String[] r3 = r1.mPermissions
            r1.onEasyPermissionGranted(r2, r3)
            goto L23
        L1c:
            int r2 = r1.mRequestCode
            java.lang.String[] r3 = r1.mPermissions
            r1.onEasyPermissionDenied(r2, r3)
        L23:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.onActivityResult(int, int, android.content.Intent):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(android.os.Bundle r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onCreate(r3)
            r2.mContext = r2
            vUK9P3.cpB543.pWL1t3.goLTf9.jsEqB5 r3 = new vUK9P3.cpB543.pWL1t3.goLTf9.jsEqB5
            r3.<init>(r2)
            r2.mHandler = r3
            vUK9P3.x7n5I1.bWqvP0.bZ9BS2 r3 = vUK9P3.x7n5I1.bWqvP0.bZ9BS2.getInstance()
            r3.addActivity(r2)
            vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3 r3 = vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3.getInstance()
            r2.preferencesHelper = r3
            r3.init(r2)
            r2.setLayoutId()
            r2.initDataView()
            java.lang.String r3 = r2.bNnZc9()
            r2.TAG = r3
            int r3 = vUK9P3.cpB543.pWL1t3.R.layout.activity_base
            r2.setContentView(r3)
            r2.eLfrn7()
            me.acTbh1.pJPvL9.yGavH8 r3 = me.acTbh1.pJPvL9.yGavH8.getInstance()
            r0 = 1
            r3.setBaseOnWidth(r0)
            vUK9P3.rXk2j6.r1OjN7.y1FjP7 r3 = r2.notchScreenManager
            r3.setDisplayInNotch(r2)
            vUK9P3.rXk2j6.r1OjN7.y1FjP7 r3 = vUK9P3.rXk2j6.r1OjN7.y1FjP7.getInstance()
            vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0$1 r1 = new vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0$1
            r1.<init>(r2)
            r3.getNotchInfo(r2, r1)
            vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0$2 r3 = new vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0$2
            r3.<init>(r2)
            vUK9P3.x7n5I1.bWqvP0.zQOAa7.gwRMI7.getCurrentLocation(r2, r3)
            r3 = 0
            vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.bZWZm8(r2, r3, r0)
            vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.mBLAL5(r3, r2)
            r2.onCreateAfter()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.onCreate(android.os.Bundle):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void onCreateAfter() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.onCreateAfter():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onDestroy()
            r1.wX3Jw6()
            vUK9P3.x7n5I1.bWqvP0.bZ9BS2 r0 = vUK9P3.x7n5I1.bWqvP0.bZ9BS2.getInstance()
            r0.removeActivity(r1)
            r1.dismissDialog()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.onDestroy():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.cpB543.pWL1t3.latz87.h5N1O4.cwnSl9
    public void onEasyPermissionDenied(int r2, java.lang.String... r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.onEasyPermissionDenied(int, java.lang.String[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.cpB543.pWL1t3.latz87.h5N1O4.cwnSl9
    public void onEasyPermissionGranted(int r2, java.lang.String... r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cpB543.pWL1t3.latz87.h5N1O4$cwnSl9 r0 = r1.mPermissionCallBack
            if (r0 == 0) goto Lc
            r0.onEasyPermissionGranted(r2, r3)
        Lc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.onEasyPermissionGranted(int, java.lang.String[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.fragment.app.FragmentActivity, android.view.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int r2, java.lang.String[] r3, int[] r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onRequestPermissionsResult(r2, r3, r4)
            vUK9P3.cpB543.pWL1t3.latz87.h5N1O4.onRequestPermissionsResult(r1, r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.onRequestPermissionsResult(int, java.lang.String[], int[]):void");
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
    protected void onResume() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onResume()
            r1.sduJb7()
            vUK9P3.cpB543.pWL1t3.zQOAa7.zjL5b5.wAedi2(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.onResume():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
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
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.onStart():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void requestPermission(int r2, java.lang.String[] r3, java.lang.String r4, vUK9P3.cpB543.pWL1t3.latz87.h5N1O4.cwnSl9 r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mRequestCode = r2
            r1.mPermissionCallBack = r5
            r1.mPermissions = r3
            vUK9P3.cpB543.pWL1t3.latz87.h5N1O4 r5 = vUK9P3.cpB543.pWL1t3.latz87.h5N1O4.with(r1)
            vUK9P3.cpB543.pWL1t3.latz87.h5N1O4 r2 = r5.addRequestCode(r2)
            vUK9P3.cpB543.pWL1t3.latz87.h5N1O4 r2 = r2.permissions(r3)
            vUK9P3.cpB543.pWL1t3.latz87.h5N1O4 r2 = r2.rationale(r4)
            r2.request()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.requestPermission(int, java.lang.String[], java.lang.String, vUK9P3.cpB543.pWL1t3.latz87.h5N1O4$cwnSl9):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void sF5qg6(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.res.Resources r0 = r1.getResources()
            java.lang.String r2 = r0.getString(r2)
            r1.sF5qg6(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.sF5qg6(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void sF5qg6(java.lang.String r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.Toast r0 = new android.widget.Toast
            r0.<init>(r3)
            int r1 = vUK9P3.cpB543.pWL1t3.R.layout.view_custom_toast
            r2 = 0
            android.view.View r1 = android.view.View.inflate(r3, r1, r2)
            r0.setView(r1)
            int r2 = vUK9P3.cpB543.pWL1t3.R.id.toast_text
            android.view.View r1 = r1.findViewById(r2)
            android.widget.TextView r1 = (android.widget.TextView) r1
            r1.setText(r4)
            r4 = 0
            r0.setDuration(r4)
            r0.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.sF5qg6(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void sF5qg6(java.lang.String r4, boolean r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.Toast r0 = new android.widget.Toast
            r0.<init>(r3)
            int r1 = vUK9P3.cpB543.pWL1t3.R.layout.view_custom_toast
            r2 = 0
            android.view.View r1 = android.view.View.inflate(r3, r1, r2)
            r0.setView(r1)
            int r2 = vUK9P3.cpB543.pWL1t3.R.id.toast_text
            android.view.View r1 = r1.findViewById(r2)
            android.widget.TextView r1 = (android.widget.TextView) r1
            r1.setText(r4)
            r4 = 0
            if (r5 == 0) goto L27
            r5 = 17
            r0.setGravity(r5, r4, r4)
        L27:
            r0.setDuration(r4)
            r0.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.sF5qg6(java.lang.String, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void sF5qg6(java.lang.String r4, boolean r5, boolean r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.Toast r0 = new android.widget.Toast
            r0.<init>(r3)
            int r1 = vUK9P3.cpB543.pWL1t3.R.layout.view_custom_toast
            r2 = 0
            android.view.View r1 = android.view.View.inflate(r3, r1, r2)
            r0.setView(r1)
            int r2 = vUK9P3.cpB543.pWL1t3.R.id.toast_text
            android.view.View r1 = r1.findViewById(r2)
            android.widget.TextView r1 = (android.widget.TextView) r1
            r1.setText(r4)
            if (r5 == 0) goto L27
            r4 = 17
            r5 = 0
            r0.setGravity(r4, r5, r5)
        L27:
            if (r6 == 0) goto L2d
            r4 = 1
            r0.setDuration(r4)
        L2d:
            r0.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.sF5qg6(java.lang.String, boolean, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setLayoutId() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.setLayoutId():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void showAlertDialog(java.lang.String r4, android.view.View.OnClickListener r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.isFinishing()
            if (r0 == 0) goto Lc
            return
        Lc:
            r3.dismissDialog()
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r0 = new vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1
            android.content.Context r1 = r3.mContext
            r2 = 2
            r0.<init>(r1, r2, r4, r5)
            r3.mDialog = r0
            r0.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.showAlertDialog(java.lang.String, android.view.View$OnClickListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void showAlertDialog(java.lang.String r4, java.lang.String r5, java.lang.String r6, android.view.View.OnClickListener r7) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.isFinishing()
            if (r0 == 0) goto Lc
            return
        Lc:
            r3.dismissDialog()
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r0 = new vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1
            android.content.Context r1 = r3.mContext
            r2 = 2
            r0.<init>(r1, r2, r4, r7)
            r3.mDialog = r0
            boolean r4 = android.text.TextUtils.isEmpty(r5)
            if (r4 == 0) goto L23
            java.lang.String r5 = r3.getDialogConfirmText()
        L23:
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r4 = r3.mDialog
            r4.setConfirmText(r5)
            boolean r4 = android.text.TextUtils.isEmpty(r6)
            if (r4 != 0) goto L33
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r4 = r3.mDialog
            r4.setCancelText(r6)
        L33:
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r4 = r3.mDialog
            r4.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.showAlertDialog(java.lang.String, java.lang.String, java.lang.String, android.view.View$OnClickListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void showInfoDialog(int r3, int r4, int r5, android.view.View.OnClickListener r6) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "nG1"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r1 = -1
            if (r3 != r1) goto L10
            r3 = r0
            goto L14
        L10:
            java.lang.String r3 = r2.getString(r3)
        L14:
            if (r4 != r1) goto L18
            r4 = r0
            goto L1c
        L18:
            java.lang.String r4 = r2.getString(r4)
        L1c:
            if (r5 != r1) goto L1f
            goto L23
        L1f:
            java.lang.String r0 = r2.getString(r5)
        L23:
            r2.showInfoDialog(r3, r4, r0, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.showInfoDialog(int, int, int, android.view.View$OnClickListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void showInfoDialog(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0$3 r0 = new vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0$3
            r0.<init>(r1)
            r1.showInfoDialog(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.showInfoDialog(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void showInfoDialog(java.lang.String r3, android.view.View.OnClickListener r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r2.getDialogConfirmText()
            java.lang.String r1 = "nGR"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r2.showInfoDialog(r3, r0, r1, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.showInfoDialog(java.lang.String, android.view.View$OnClickListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void showInfoDialog(java.lang.String r4, java.lang.String r5, java.lang.String r6, android.view.View.OnClickListener r7) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.isFinishing()
            if (r0 == 0) goto Lc
            return
        Lc:
            r3.dismissDialog()
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r0 = new vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1
            android.content.Context r1 = r3.mContext
            r2 = 1
            r0.<init>(r1, r2, r4, r7)
            java.lang.String r4 = r3.getDialogTitle()
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r4 = r0.setDialogTitle(r4)
            r3.mDialog = r4
            boolean r4 = android.text.TextUtils.isEmpty(r5)
            if (r4 == 0) goto L2b
            java.lang.String r5 = r3.getDialogConfirmText()
        L2b:
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r4 = r3.mDialog
            r4.setConfirmText(r5)
            boolean r4 = android.text.TextUtils.isEmpty(r6)
            if (r4 != 0) goto L3b
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r4 = r3.mDialog
            r4.setCancelText(r6)
        L3b:
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r4 = r3.mDialog
            r4.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.showInfoDialog(java.lang.String, java.lang.String, java.lang.String, android.view.View$OnClickListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean showTitleBar() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0.showTitleBar():boolean");
    }
}
