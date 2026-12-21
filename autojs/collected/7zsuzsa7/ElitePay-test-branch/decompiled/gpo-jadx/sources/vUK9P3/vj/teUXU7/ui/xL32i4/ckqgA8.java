package vUK9P3.vj.teUXU7.ui.xL32i4;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.view.MotionEvent;
import android.widget.ProgressBar;
import android.widget.TextView;
import java.io.OutputStream;
import java.util.UUID;
import ucu082.bbvhp7.ptVfJ6.yUUEw2;
import ucu082.yVE3a9.jcUT21;

/* JADX INFO: loaded from: classes2.dex */
public class ckqgA8 extends zoLK42 {
    private static final UUID uuid;
    private BluetoothAdapter bluetoothAdapter;
    private BluetoothSocket bluetoothSocket;
    BluetoothDevice device;
    private byte[] imageData;
    private boolean isConnection;
    private OutputStream outputStream;
    private ProgressBar pb_bar;
    private TextView tv_connection;
    private TextView tv_device;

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
            java.lang.String r0 = "DDef6"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.util.UUID r0 = java.util.UUID.fromString(r0)
            vUK9P3.vj.teUXU7.ui.xL32i4.ckqgA8.uuid = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckqgA8.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ckqgA8() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            android.bluetooth.BluetoothAdapter r0 = android.bluetooth.BluetoothAdapter.getDefaultAdapter()
            r1.bluetoothAdapter = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckqgA8.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$000(vUK9P3.vj.teUXU7.ui.xL32i4.ckqgA8 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.t19Kx0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckqgA8.access$000(vUK9P3.vj.teUXU7.ui.xL32i4.ckqgA8):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ android.widget.ProgressBar access$100(vUK9P3.vj.teUXU7.ui.xL32i4.ckqgA8 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.ProgressBar r1 = r1.pb_bar
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckqgA8.access$100(vUK9P3.vj.teUXU7.ui.xL32i4.ckqgA8):android.widget.ProgressBar");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ boolean access$200(vUK9P3.vj.teUXU7.ui.xL32i4.ckqgA8 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r1 = r1.isConnection
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckqgA8.access$200(vUK9P3.vj.teUXU7.ui.xL32i4.ckqgA8):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void dyMJe5(boolean r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.ProgressBar r0 = r2.pb_bar
            r1 = 8
            r0.setVisibility(r1)
            android.widget.TextView r0 = r2.tv_connection
            if (r3 == 0) goto L17
            java.lang.String r1 = "DDefX"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            goto L1d
        L17:
            java.lang.String r1 = "DDefH"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
        L1d:
            r0.setText(r1)
            if (r3 == 0) goto L41
            android.widget.TextView r3 = r2.tv_connection
            android.content.res.Resources r0 = r2.getResources()
            r1 = 2131034149(0x7f050025, float:1.7678807E38)
            int r0 = r0.getColor(r1)
            r3.setTextColor(r0)
            android.widget.TextView r3 = r2.btnNext
            r0 = 1
            r3.setClickable(r0)
            android.widget.TextView r3 = r2.btnNext
            r0 = 2131165385(0x7f0700c9, float:1.7944986E38)
            r3.setBackgroundResource(r0)
            goto L5f
        L41:
            android.widget.TextView r3 = r2.tv_connection
            android.content.res.Resources r0 = r2.getResources()
            r1 = 2131034231(0x7f050077, float:1.7678974E38)
            int r0 = r0.getColor(r1)
            r3.setTextColor(r0)
            android.widget.TextView r3 = r2.btnNext
            r0 = 2131165388(0x7f0700cc, float:1.7944992E38)
            r3.setBackgroundResource(r0)
            android.widget.TextView r3 = r2.btnNext
            r0 = 0
            r3.setClickable(r0)
        L5f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckqgA8.dyMJe5(boolean):void");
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
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.TextView r0 = r2.btnNext
            java.lang.String r1 = "DDefr"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.setText(r1)
            android.widget.TextView r0 = r2.title
            r0.setText(r1)
            r0 = 2131297706(0x7f0905aa, float:1.8213364E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r2.tv_connection = r0
            r0 = 2131297716(0x7f0905b4, float:1.8213385E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r2.tv_device = r0
            r0 = 2131297208(0x7f0903b8, float:1.8212354E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.ProgressBar r0 = (android.widget.ProgressBar) r0
            r2.pb_bar = r0
            android.bluetooth.BluetoothDevice r0 = r2.device
            java.lang.String r0 = r0.getName()
            if (r0 != 0) goto L45
            android.bluetooth.BluetoothDevice r0 = r2.device
            java.lang.String r0 = r0.getAddress()
            goto L4b
        L45:
            android.bluetooth.BluetoothDevice r0 = r2.device
            java.lang.String r0 = r0.getName()
        L4b:
            android.widget.TextView r1 = r2.tv_device
            r1.setText(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckqgA8.dzBDh8():void");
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
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.TextView r0 = r2.tv_connection
            vUK9P3.vj.teUXU7.ui.xL32i4.ckqgA8$2 r1 = new vUK9P3.vj.teUXU7.ui.xL32i4.ckqgA8$2
            r1.<init>(r2)
            r0.setOnClickListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckqgA8.lNRRb5():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void rfot80() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Intent r0 = r2.getIntent()
            java.lang.String r1 = "DDef5"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.io.Serializable r1 = r0.getSerializableExtra(r1)
            byte[] r1 = (byte[]) r1
            r2.imageData = r1
            java.lang.String r1 = "DDef9"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            android.os.Parcelable r0 = r0.getParcelableExtra(r1)
            android.bluetooth.BluetoothDevice r0 = (android.bluetooth.BluetoothDevice) r0
            r2.device = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckqgA8.rfot80():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void t19Kx0() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.bluetooth.BluetoothAdapter r0 = r2.bluetoothAdapter
            boolean r0 = r0.isDiscovering()
            if (r0 == 0) goto L12
            android.bluetooth.BluetoothAdapter r0 = r2.bluetoothAdapter
            r0.cancelDiscovery()
        L12:
            android.bluetooth.BluetoothDevice r0 = r2.device     // Catch: java.lang.Exception -> L36
            java.util.UUID r1 = vUK9P3.vj.teUXU7.ui.xL32i4.ckqgA8.uuid     // Catch: java.lang.Exception -> L36
            android.bluetooth.BluetoothSocket r0 = r0.createRfcommSocketToServiceRecord(r1)     // Catch: java.lang.Exception -> L36
            r2.bluetoothSocket = r0     // Catch: java.lang.Exception -> L36
            r0.connect()     // Catch: java.lang.Exception -> L36
            android.bluetooth.BluetoothSocket r0 = r2.bluetoothSocket     // Catch: java.lang.Exception -> L36
            java.io.OutputStream r0 = r0.getOutputStream()     // Catch: java.lang.Exception -> L36
            r2.outputStream = r0     // Catch: java.lang.Exception -> L36
            vUK9P3.vj.teUXU7.kGX9x2.z0TE32.rA1OB9(r0)     // Catch: java.lang.Exception -> L36
            android.bluetooth.BluetoothSocket r0 = r2.bluetoothSocket     // Catch: java.lang.Exception -> L36
            boolean r0 = r0.isConnected()     // Catch: java.lang.Exception -> L36
            r2.isConnection = r0     // Catch: java.lang.Exception -> L36
            r2.dyMJe5(r0)     // Catch: java.lang.Exception -> L36
            goto L3a
        L36:
            r0 = 0
            r2.dyMJe5(r0)
        L3a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckqgA8.t19Kx0():void");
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
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.btnBottomOnclick()
            byte[] r0 = vUK9P3.vj.teUXU7.kGX9x2.z0TE32.ALIGN_LEFT
            vUK9P3.vj.teUXU7.kGX9x2.z0TE32.eM8V95(r0)
            byte[] r0 = r1.imageData
            vUK9P3.vj.teUXU7.kGX9x2.z0TE32.eM8V95(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckqgA8.btnBottomOnclick():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void disconnect() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.String r1 = "DDefK"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.println(r1)
            android.bluetooth.BluetoothSocket r0 = r2.bluetoothSocket     // Catch: java.io.IOException -> L1d
            r0.close()     // Catch: java.io.IOException -> L1d
            java.io.OutputStream r0 = r2.outputStream     // Catch: java.io.IOException -> L1d
            if (r0 == 0) goto L21
            r0.close()     // Catch: java.io.IOException -> L1d
            goto L21
        L1d:
            r0 = move-exception
            r0.printStackTrace()
        L21:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckqgA8.disconnect():void");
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
            r1.rfot80()
            super.onCreate(r2)
            android.bluetooth.BluetoothDevice r2 = r1.device
            if (r2 != 0) goto L13
            return
        L13:
            r1.dzBDh8()
            r1.lNRRb5()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckqgA8.onCreate(android.os.Bundle):void");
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
            r1.disconnect()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckqgA8.onDestroy():void");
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
    @Override // vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        /*
            r4 = this;
            ucu082.bbvhp7.ptVfJ6.yUUEw2.cCriL3(r4)
            goto L8
        L4:
            r0 = 1
            if (r0 == 0) goto L4
            goto L8
        L8:
            super.onResume()
            android.widget.ProgressBar r0 = r4.pb_bar
            r1 = 0
            r0.setVisibility(r1)
            android.os.Handler r0 = new android.os.Handler
            r0.<init>()
            vUK9P3.vj.teUXU7.ui.xL32i4.ckqgA8$1 r1 = new vUK9P3.vj.teUXU7.ui.xL32i4.ckqgA8$1
            r1.<init>(r4)
            r2 = 500(0x1f4, double:2.47E-321)
            r0.postDelayed(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckqgA8.onResume():void");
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
            r0 = 2131492976(0x7f0c0070, float:1.860942E38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckqgA8.setContentId():int");
    }
}
